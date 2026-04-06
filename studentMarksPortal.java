import java.util.*;
public class studentMarksPortal{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a Number how many subjects you Have To Enter : #");
			int s = sc.nextInt(); //noOfSubjects s
			while(true){
				if(s<0 || s>10){
					System.out.println("You can Enter only 10 subjects only...");
					System.out.println("please try again....");
				}else{
					break;
				}
			}
			String[] arr = new String[s];
			for(int j=0; j<s; j++){
				while(true){
				System.out.print("enter the subject"+(j+1)+ " name: ");
				arr[j] = sc.next(); //subjectName sn
				if(arr[j].trim().isEmpty()){
					System.out.println("please enter the Subject Name....");
					System.out.println("please try again....");
				}else{
					break;
				}
				}
			}
		System.out.print("enter the no of Students:  ");
		int n = sc.nextInt();
		for(int i=0; i<n; i++){
			while(true){
			System.out.print("enter the name of the student:  ");
			String name = sc.next();
			if(name.trim().isEmpty()){
				System.out.println("please enter the name of the student....");
			}else{
				break;
			}
			}
			while(true){
			System.out.println("enter the age of the student:  ");
			int age = sc.nextInt();
			if(age<5){
				System.out.println("please enter the student age correctly below 5years can't be entered");
				System.out.println("please try again...");
			}else if(age>25){
				System.out.println("please enter the age correctly above 25Year's doesn't consider as Student...");
				System.out.println("please try again...");
			}else{
				break;
			}
			}
			int total = 0;
			for(int j=0; j<arr.length; j++ ){
				System.out.print("Enter the marks of subject "+ arr[j]+" : ");
				int marks = sc.nextInt();
				while(true){
					if(marks<=0 || marks>100){
						System.out.println("please enter the marks in between 0-100 only...");
						System.out.println("please try again");
					}else{
						break;
					}
				}
				total += marks;
			}
			double percentage = (total/(s*100.00))*100.00;
			
			System.out.println("Student total marks = "+total+" /"+ (s*100));
			System.out.printf("Percentage of the Student = " + "%.2f%%\n",percentage);
			System.out.println();
			
		}
	}
}