package innerclasspack;
import java.util.Scanner;

abstract class SubmissionAlert{
	public abstract void sendNotification();
}

public class ExamSubmission {
	Scanner sc=new Scanner(System.in);
	SubmissionAlert sa=new SubmissionAlert() {
		
		@Override
		public void sendNotification() {
			
			System.out.println("Exam submitted successfully!!!");
			
		}
	};
	public void submitExam() {
		System.out.println("Do you want to submit the exam(y/n");
		char q=sc.next().charAt(0);
		
		if (q=='y') {
			sa.sendNotification();
		}
	}
	

	public static void main(String[] args) {
		
		ExamSubmission e1=new ExamSubmission();
		e1.submitExam();
		

		


	}

}
