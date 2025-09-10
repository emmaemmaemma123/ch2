public class Time{
public static void main(String [] args){

    int hour = 17;
    int minute = 25;
    int second = 30;

    int hour1 = 19;
    int minute1 = 1;
    int second1 = 48;
    
    int secondsinday = 24 * 3600;
    int timesincemidnight = hour * 3600 + minute * 60 + second;
    int secondspast = timesincemidnight - hour1 * 3600 + minute1 * 60 + second1;
    
    System.out.println("Number of seconds since midnight: " + timesincemidnight);
    System.out.println("Number of seconds past: " + secondspast);
    
}
}