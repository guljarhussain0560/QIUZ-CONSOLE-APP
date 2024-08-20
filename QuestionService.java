import java.util.Scanner;

public class QuestionService {
    Question[] questions = new Question[5];
    String selection[] = new String[5];

    public QuestionService() {
        questions[0] = new Question(1, "what language learning?", "java", "cpp", "csharp", "c", "java");
        questions[1] = new Question(2, "capital of india?", "mumbai", "delhi", "kolkata", "guwahati", "delhi");
        questions[2] = new Question(3, "capital of assam?", "silchar", "guwahati", "karimganj", "jorhat", "guwahati");
        questions[3] = new Question(4, "below metal is? ", "sand", "copper", "stone", "brick", "copper");
        questions[4] = new Question(5, "8 plus 2 is ?", "8", "5", "3", "10", "10");
    }

    public void playQuiz() {
        int i = 0;
        for( Question q : questions)
        {
            System.out.println("Question no. " + q.getId());
            System.out.println(q.getQuestion());
            System.out.println(q.getOpt1());
            System.out.println(q.getOpt2());
            System.out.println(q.getOpt3());
            System.out.println(q.getOpt4());
            System.out.println();
            System.out.println("enter answer ");
            Scanner sc = new Scanner(System.in);
            selection[i] = sc.nextLine();
            i++; 
            System.out.println();
        }
       for(String s : selection)
       {
        System.out.println(s);
       }
    }

    public void printScore()
    {
        int score = 0;
        for (int i = 0; i < questions.length; i++) {
            Question que = questions[i];
            String actualAnswer = que.getAnswer();
            String userAnswer = selection[i];

            if(actualAnswer.equals(userAnswer))
            {
                score++;
            }
            
        }

        System.out.println("total score is : " + score);
    }

}
