import java.util.Scanner;

public class Exp65_challenge3 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.println("新規学生の情報を入力してください");

		System.out.print("名前:");
		String name = scanner.next();

		System.out.print("国語:");
		int japanese = scanner.nextInt();

		System.out.print("数学:");
		int math = scanner.nextInt();

		System.out.print("英語:");
		int english = scanner.nextInt();

		Student student1 = new Student();
		Student student2 = new Student();
		Student student3 = new Student();
		Student student4 = new Student();
		Student student5 = new Student();
		Student student6 = new Student();

		student1.name = "今永";
		student1.japaneseScore = 78;
		student1.mathScore = 84;
		student1.englishScore = 72;

		student2.name = "大谷";
		student2.japaneseScore = 66;
		student2.mathScore = 69;
		student2.englishScore = 81;

		student3.name = "岡本";
		student3.japaneseScore = 92;
		student3.mathScore = 88;
		student3.englishScore = 90;

		student4.name = "佐々木";
		student4.japaneseScore = 55;
		student4.mathScore = 64;
		student4.englishScore = 70;

		student5.name = "山本";
		student5.japaneseScore = 84;
		student5.mathScore = 75;
		student5.englishScore = 72;

		student6.name = name;
		student6.japaneseScore = japanese;
		student6.mathScore = math;
		student6.englishScore = english;

		student1.showInfo();
		student1.showAverage();
		System.out.println();

		student2.showInfo();
		student2.showAverage();
		System.out.println();

		student3.showInfo();
		student3.showAverage();
		System.out.println();

		student4.showInfo();
		student4.showAverage();
		System.out.println();

		student5.showInfo();
		student5.showAverage();
		System.out.println();

		student6.showInfo();
		student6.showAverage();
	}

}
