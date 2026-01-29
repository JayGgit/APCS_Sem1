/*
    Lecture note example - Random!!
*/

class LectureRandom{
    public static void main(String args[]) {
        int max = (int)((Math.random() * 80) + 80);
        int min = (int)((Math.random() * 45) + 30);
        System.out.println((int)((Math.random() * (max - min)) + min));
	}
}
