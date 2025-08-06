import java.util.Scanner;

public class QuestionServices {
    Question questions[]=new Question[2];
    String[] selection = new String[2];

    public QuestionServices(){
        questions[0]= new Question(1,"what is name" , "1","2","3","4","2");
        questions[1]= new Question(2,"what is name" , "1","2","3","4","2");
    }

    public void playQuiz(){
        int i=0;

        for(Question que:questions){
            System.out.println("Q."+ que.getId());
            System.out.println( que.getQuestionText());
            System.out.println( que.getOpt1());
            System.out.println( que.getOpt2());
            System.out.println( que.getOpt3());
            System.out.println( que.getOpt4());
            Scanner sc = new Scanner(System.in);
            selection[i++]=sc.nextLine();
        }

        System.out.println();

        for(String s: selection){          
            System.out.println(s);
        }
    }

    public void printScore(){
        int score=0;

        for(int i=0;i<2;i++){
            if(questions[i].getActAns().equals(selection[i]))
                score++;
        }

        System.out.println("score:" + score);
    }
}
