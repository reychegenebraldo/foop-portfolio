public class Genebraldo{
    public static void main (String [] args){
        int seconds = 4000;
        int s1 = 85;
        int s2 = 90;
        int s3 = 78;
        int hours = seconds / 3600;
        int minutes = (seconds % 3600) / 60;
        int secondss = seconds % 60;
        
        double average = (s1 + s2 + s3) / 3.0;
        
        boolean isEven = seconds % 2 == 0;
        
        System.out.println(seconds + " seconds = " + hours + " hr " + minutes + " min " + secondss + " sec ");
        System.out.println("Average of " + s1 + ", " + s2 + ", " + s3 + " = " + average);
        System.out.println("Is " + seconds + " even? " + isEven);
    }
}