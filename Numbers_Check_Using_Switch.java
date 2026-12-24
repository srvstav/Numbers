import java.io.*;
class Membs 
{

  public static void main(String[] args)throws IOException 
  {
     BufferedReader obj=new BufferedReader(new InputStreamReader(System.in));
       int choice=1;
       while(choice==1)
      {
         System.out.println("1.Whole Number");
         System.out.println("2.Natural Number");
         System.out.println("3.Even Number");//&
         System.out.println("4.Odd Number");//&
         System.out.println("5.Prime Number");//&
         System.out.println("6.Rational Number");
         System.out.println("7.Irrational Number");
         System.out.println("8.Buzz Number");//&
         System.out.println("9.Corona Number");//&
         System.out.println("10.Fibonacci Number");
         System.out.println("11.Niven Number");
         System.out.println("12.Emirp Number");
         System.out.println("13.Unique Number");
         System.out.println("14.Perfect Number");
         System.out.println("15.Armstrong Number");
         System.out.println("16.Palindrome Number");
         System.out.println("17.Composite Number");
         System.out.println("18.Tech Number");
         System.out.println("19.Automorphic Number");
         System.out.println("20.Pronic Number");
         System.out.println("21.Robinson/Special Number");
         System.out.println("22.Magic Number");      
         System.out.println("23.Prime Adam Number");
         System.out.println("24.Diserium Number");
         System.out.println("25.Happy Number");
         System.out.println("26.Amicable Number");
         System.out.println("27.Spy Number");
         System.out.println("28.Sunny Number");
         System.out.println("29.Fascinating Number");
         System.out.println("30.Neon Number");
         System.out.println("31.Kaprekar Number");
         System.out.println("32.Bouncy Number");
         System.out.println("33.Odious Number");
         System.out.println("34.Evil Number");
         System.out.println("35.ISBN Number");
         System.out.println("36.Smith Number");
         System.out.println("37.Exit");
         System.out.println("");
         System.out.println("");
         System.out.println("");  
         System.out.print("Enter Your Choice: ");
         int ch=Integer.parseInt(obj.readLine());
          switch(ch)
         {
             case 1:    System.out.println("");
                        System.out.println("");
                        System.out.println("");  

                         break;    
             case 2:
 
                         break;
             case 3:    System.out.println("Enter the Suspected Number :");
                        int e=Integer.parseInt(obj.readLine());
                        if(e%2==0)
                        System.out.println(e+" is an Even Number");
                        else
                        System.out.println(e+" is not an Even Number");  
                        break;
             case 4:    System.out.println("Enter the Suspected Number");
                        int o=Integer.parseInt(obj.readLine());
                        if(o%2!=0)
                        System.out.println(o+" is an Odd Number");
                        else
                        System.out.println(o+" is not an Odd Number");
                        break;
             case 5:    System.out.println("Enter the Suspected Number");
                        int c=0,prime=Integer.parseInt(obj.readLine());
                        for(int i=1;i<prime;i++)
                        { if(prime%i==0)
                            c+=1; }
                        if(c==1)
                        System.out.println(prime+" is a Prime Number");
                        else
                        System.out.println(prime+" is not a Prime Number");
                        break;
             case 6:

                        break;
             case 7:

                        break;
             case 8:    System.out.println("Enter the Suspected Number");
                        int Buzz=Integer.parseInt(obj.readLine());
                        if(Buzz%7==0||Buzz%10==7)
                        System.out.println(Buzz+" is a Buzz Number");
                        else
                        System.out.println(Buzz+" is not a Buzz Number");
                        break;
             case 9:    System.out.println("Enter the Suspected Number:");
                        int n=Integer.parseInt(obj.readLine());int f=0;
                        while(n!=0)
                        {
                         int r=n%10;
                         n/=10;
                         if(r%2==0)
                         f+=1;
                        }
                        if(f==0)
                        System.out.println("It is a Corona Number");
                        else
                        System.out.println("It is not a Corona Number");
                        break;  
             case 10:   System.out.println("Enter the Suspected Number:");
                        break;
             case 11:   System.out.println("Enter the Suspected Number:");
                        int fl=0,niven=Integer.parseInt(obj.readLine());
                        int safe=niven;
                        while(safe!=0)
                        {
                            int sp=niven%10;
                            safe/=10;
                            fl+=sp;
                        }
                        if(niven%fl==0)
                        System.out.println("It is a Niven Number");
                        else
                        System.out.println("It is not a Niven Number");
                        break;
             case 12:   System.out.println("Enter the Suspected Number:");
                        int em=Integer.parseInt(obj.readLine());int rev=0,fla=em;
                        if(em%(em/2)!=0)
                        { while(fla!=0)
                          {
                           int d=fla%10;
                           fla/=10;
                           rev=rev*10+d;
                          }
                         if(rev%(rev/2)!=0)
                         System.out.println("It is an Emirp Number");
                         else
                         System.out.println("It is not an Emirp Number");
                        }
                        else
                        System.out.println("It is not an Emirp Number");
                        break;
             case 13:

                        break;
             case 14:   System.out.println("Enter the Suspected Number:");
                        int add=0,perfect=Integer.parseInt(obj.readLine());
                        for(int i=1;i<perfect;i++)
                        if(perfect%i==0)
                        add+=i;
                        else
                        continue;
                        if(add==perfect)
                        System.out.println("It is a Perfect Number");
                        else
                        System.out.println("It is not a Perfect Number");
                        break;
             case 15:   System.out.println("Enter the Suspected Number:");
                        int arm=Integer.parseInt(obj.readLine());int sumup=0,flag=arm;
                        while(flag!=0)
                        {
                         int d=flag%10;
                         flag=flag/10;
                         sumup+=Math.pow(d,3);
                        }
                        if(sumup==arm)
                        System.out.println("It is an Armstrong Number");
                        else
                        System.out.println("It is not an Armstrong Number");
                        break;
             case 16:   System.out.println("Enter the Suspected Number:");
                        int pal=Integer.parseInt(obj.readLine());int reve=0,flags=pal;
                        while(flags!=0)
                        {
                         int d=flags%10;
                         flags=flags/10;
                         reve=reve*10+d;
                        }
                        if(pal==reve)
                        System.out.println("It is a Palindrome Number");
                        else
                        System.out.println("It is not a Palindrome Number");
                        break;
             case 17:

                        break;
             case 18:
 
                        break;
             case 19:

                        break;
             case 20:

                        break;
             case 21:

                        break;
             case 22:

                        break;
             case 23:

                        break;
             case 24:

                        break;
             case 25:

                        break;
             case 26:

                        break;
             case 27:

                        break;
             case 28:

                        break;
             case 29:

                        break;
             case 30:

                        break;
             case 31:

                        break;
             case 32:

                        break;
             case 33:

                        break;
             case 34:

                        break;
             case 35:
 
                        break;
             case 36:

                        break;
             case 37:   System.exit(0);
             default:System.out.println("Invalid!");
                         break;
           
         }
          System.out.println("");
          System.out.println("");
          System.out.println("if you want to check more,");
          System.out.println("press 1");
          System.out.println("else, press 0");
          int newc=Integer.parseInt(obj.readLine());
          if(newc==1)
          continue;
          else
          System.exit(0);
          continue;



         
    
  }
}}
