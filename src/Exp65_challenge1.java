class Student {
	String name;
	int japaneseScore;
	int mathScore;
	int englishScore;

	void showInfo() {
		System.out.println("名前：" + name + "　国語：" + japaneseScore + "点　数学：" + mathScore + "点　英語：" + englishScore + "点");
	}

	void showAverage() {
		System.out.println("平均点: " + getAverage() + "点");
	}
	
	double getAverage() {
		return (japaneseScore + mathScore + englishScore) / 3.0;
	}
}

public class Exp65_challenge1 {

	public static void main(String[] args) {
		Student student1 = new Student();
		Student student2 = new Student();
		Student student3 = new Student();
		Student student4 = new Student();
		Student student5 = new Student();
		
		student1.name = "今永";
		student1.japaneseScore = 78;
		student1.mathScore = 84;
		student1.englishScore = 72;
		double average1 = (student1.japaneseScore + student1.mathScore + student1.englishScore) / 3.0;
		
		student2.name = "大谷";
		student2.japaneseScore = 66;
		student2.mathScore = 69;
		student2.englishScore = 81;
		double average2 = (student2.japaneseScore + student2.mathScore + student2.englishScore) / 3.0;
		
		student3.name = "岡本";
		student3.japaneseScore = 92;
		student3.mathScore = 88;
		student3.englishScore = 90;
		double average3 = (student3.japaneseScore + student3.mathScore + student3.englishScore) / 3.0;
		
		student4.name = "佐々木";
		student4.japaneseScore = 55;
		student4.mathScore = 64;
		student4.englishScore = 70;
		double average4 = (student4.japaneseScore + student4.mathScore + student4.englishScore) / 3.0;
		
		student5.name = "山本";
		student5.japaneseScore = 84;
		student5.mathScore = 75;
		student5.englishScore = 72;
		double average5 = (student5.japaneseScore + student5.mathScore + student5.englishScore) / 3.0;
		
		System.out.println("名前：" + student1.name);
		System.out.println("国語：" + student1.japaneseScore + "点");
		System.out.println("数学：" + student1.mathScore + "点");
		System.out.println("英語：" + student1.englishScore + "点");
		System.out.println("平均点" + average1 + "点");
		System.out.println();
		
		System.out.println("名前：" + student2.name);
		System.out.println("国語：" + student2.japaneseScore + "点");
		System.out.println("数学：" + student2.mathScore + "点");
		System.out.println("英語：" + student2.englishScore + "点");
		System.out.println("平均点" + average2 + "点");
		System.out.println();
		
		System.out.println("名前：" + student3.name);
		System.out.println("国語：" + student3.japaneseScore + "点");
		System.out.println("数学：" + student3.mathScore + "点");
		System.out.println("英語：" + student3.englishScore + "点");
		System.out.println("平均点" + average3 + "点");
		System.out.println();
		
		System.out.println("名前：" + student4.name);
		System.out.println("国語：" + student4.japaneseScore + "点");
		System.out.println("数学：" + student4.mathScore + "点");
		System.out.println("英語：" + student4.englishScore + "点");
		System.out.println("平均点" + average4 + "点");
		System.out.println();
		
		System.out.println("名前：" + student5.name);
		System.out.println("国語：" + student5.japaneseScore + "点");
		System.out.println("数学：" + student5.mathScore + "点");
		System.out.println("英語：" + student5.englishScore + "点");
		System.out.println("平均点" + average5 + "点");
		
	}

}