package programs;

public class Punctuation {
    public static void main(String[] args) {
        String str="hi,hello!!how are you?";
        int count=0;
        for(int i=0;i<str.length();i++)
        {
            char ch=str.charAt(i);
            if(ch=='!'||ch==','||ch=='.'||ch=='"'||ch=='/'||ch=='('||ch==')'||ch=='?'||ch==';'||ch==':'||ch=='\'')
            {
         count++;
            }}
            System.out.println("Total Puntuations: "+count);


    }
}
