class DesignCourse extends Course{
    @Override
    void calculateGrade(int assignment,int exams){
        double DesignGrade = (0.5* assignment + 0.2 * exams)/2;
        System.out.println("The Grade of Design Course is:"+DesignGrade);
    }
}
class MathematicsCourse extends Course{
    @Override
    void calculateGrade(int assignment,int exams){
    double MathGrade = (2 * assignment + 1.5* exams)/2;
        System.out.println("The Math Grade is:"+MathGrade);
    }
}
class ProgrammingCourse extends Course{
    @Override
    void calculateGrade(int assignment,int exams){
    double ProgrammingGrade = (9 * assignment +  2.3 * exams)/2;
        System.out.println("The Grade of Programming is: "+ProgrammingGrade);
    }
}
public class Course {
    void calculateGrade(int assignment,int exams){

    }
    public static void main(String[] args){
        Course PC = new ProgrammingCourse();   // pc stands for programming course object
        Course MC = new MathematicsCourse();   // mc stands for Mathematics course object
        Course DC = new DesignCourse();   // Dc stands for design course object

        PC.calculateGrade(98,20);
        MC.calculateGrade(76,2);
        DC.calculateGrade(23,25);
    }
}
