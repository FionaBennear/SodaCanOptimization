import java.io.*;
class sodacanOptimization
{
    static String getInput(String s) 
    {
        String input = null;
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        if(s!=null&&s.length()>0)
        {
            System.out.print(s+" :: ");
        }
        else
        {
            System.out.print("Enter a string :: ");
        }
        boolean check = false;
        while(check == false)
        {
            try
            {
                input = br.readLine();
                check = true;
            }
            catch(IOException e)
            {
                System.out.println("Unable to read input");
            }
        }
        return input;
    }
    
    static double doubleInput(String s)
    {
        double input = 0;
        boolean check = false;
        while(check == false)
        {
           try
            {
                input = Double.parseDouble(getInput(s));
                check = true;
            }
            catch(NumberFormatException e)
            {
                System.out.println("Not a Number");
            } 
        }
        return input;
    }
    
    public static void main(String args[])
    {
        double V, r, h;
        V = doubleInput("Enter Volume of soda can (in cm)");
        r = Math.cbrt(V/(2*Math.PI));
        h = V/(Math.PI*r*r);
        
        r = Math.round(r*1000.0)/1000.0;
        h= Math.round(h*1000.0)/1000.0;
        
        System.out.println("A radius of "+r+"cm and a height of "+h+"cm will produce a can of volume "+V+"cm with the least metal used");
    }
}