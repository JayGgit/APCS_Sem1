import java.lang.instrument.Instrumentation;
import java.lang.management.ManagementFactory;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.io.PrintWriter;
import java.io.File;
import java.util.*;

public class SeedInspector {
    public static void agentmain(String agentArgs, Instrumentation inst) throws Exception {
        run(agentArgs, inst);
    }

    public static void premain(String agentArgs, Instrumentation inst) throws Exception {
        run(agentArgs, inst);
    }

    private static void run(String agentArgs, Instrumentation inst) throws Exception {
        String pid = ManagementFactory.getRuntimeMXBean().getName().split("@")[0];
        String outName = "declared_fields_" + pid + ".txt";
        File outFile = new File(outName);

        try (PrintWriter pw = new PrintWriter(outFile)) {
            pw.println("SeedInspector (ints & doubles only) report for PID: " + pid);
            pw.println("Timestamp: " + new Date());
            pw.println();

            // Try to open java.base packages for reflection on Java 9+
            try {
                java.lang.Module javaBase = Object.class.getModule();
                java.lang.Module agentModule = SeedInspector.class.getModule();
                Map<String, Set<java.lang.Module>> extraOpens = new HashMap<>();
                extraOpens.put("java.lang", Set.of(agentModule));
                extraOpens.put("java.util", Set.of(agentModule));
                inst.redefineModule(javaBase,
                        Collections.emptySet(),
                        Collections.emptyMap(),
                        extraOpens,
                        Collections.emptySet(),
                        Collections.emptyMap());
                pw.println("[SeedInspector] Opened java.base/java.lang and java.base/java.util for reflection.");
            } catch (Throwable t) {
                pw.println("[SeedInspector] Warning: could not programmatically open modules: " + t);
            }

            Class<?>[] classes = inst.getAllLoadedClasses();
            pw.println("Total loaded classes: " + classes.length);
            pw.println();

            int classesWithMatches = 0;
            int totalFields = 0;

            for (Class<?> cls : classes) {
                try {
                    // Skip arrays/primitives/null
                    if (cls == null || cls.isArray() || cls.isPrimitive()) continue;

                    // Skip bootstrap/JDK classes: only include classes with a non-null classloader
                    if (cls.getClassLoader() == null) continue;

                    Field[] fields = cls.getDeclaredFields();
                    if (fields == null || fields.length == 0) continue;

                    // Collect only int and double declared fields
                    List<Field> matching = new ArrayList<>();
                    for (Field f : fields) {
                        Class<?> t = f.getType();
                        if (t == int.class || t == double.class) {
                            matching.add(f);
                        }
                    }
                    if (matching.isEmpty()) continue;

                    classesWithMatches++;
                    pw.println("Class: " + cls.getName());
                    for (Field f : matching) {
                        totalFields++;
                        int mods = f.getModifiers();
                        String modStr = Modifier.toString(mods);
                        String typeName = f.getType().getTypeName();
                        String name = f.getName();
                        pw.print("  " + modStr + " " + typeName + " " + name);

                        if (Modifier.isStatic(mods)) {
                            // Try to read static value
                            try {
                                f.setAccessible(true);
                                Object value = f.get(null);
                                if (value == null) {
                                    pw.print(" = null");
                                } else {
                                    pw.print(" = " + value.toString());
                                }
                            } catch (Throwable t) {
                                pw.print(" = <error reading static value: " + t.getClass().getSimpleName() + ">");
                            }
                        } else {
                            pw.print("  (instance field - value not available)");
                        }
                        pw.println();
                    }
                    pw.println();
                } catch (Throwable t) {
                    pw.println("  [Error inspecting class " + cls.getName() + "]: " + t.getClass().getSimpleName() + " - " + t.getMessage());
                }
            }

            pw.println("---- summary ----");
            pw.println("Classes with int/double fields: " + classesWithMatches);
            pw.println("Total int/double fields listed: " + totalFields);
            pw.flush();

            System.out.println("[SeedInspector] Wrote int/double fields report to " + outFile.getAbsolutePath());
        } catch (Throwable t) {
            System.err.println("[SeedInspector] Failed to write report: " + t);
            t.printStackTrace();
        }
    }
}
