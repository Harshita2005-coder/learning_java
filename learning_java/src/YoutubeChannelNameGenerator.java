import java.util.Scanner;

public class YoutubeChannelNameGenerator {
    public static void main(String[] args) {
        System.out.println("Welcome to Youtube Channel name Generator!!");
        Scanner sc = new Scanner(System.in);
        System.out.println("What is the nickname you want :");
        String nickname= sc.nextLine();
        System.out.println("What is the next name you want to add:");
        String newword= sc.nextLine();
        System.out.println("Your YT channel name would be:" +nickname+ " "+newword);



    }
}
