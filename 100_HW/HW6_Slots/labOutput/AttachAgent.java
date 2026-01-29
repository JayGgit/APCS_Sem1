import com.sun.tools.attach.VirtualMachine;

public class AttachAgent {
    public static void main(String[] args) throws Exception {
        if (args.length != 2) {
            System.err.println("Usage: java AttachAgent <pid> <agent-jar>");
            System.exit(1);
        }
        String pid = args[0];
        String agentJar = args[1];

        VirtualMachine vm = VirtualMachine.attach(pid);
        try {
            vm.loadAgent(agentJar);
            System.out.println("Agent loaded into PID " + pid);
        } finally {
            vm.detach();
        }
    }
}
