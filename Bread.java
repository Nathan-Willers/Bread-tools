import java.util.Random;
import java.util.Scanner;
public class Bread{
    public static void main(String[] args) {
        boolean go = true;
        while(go){
            System.out.println(" ");
                //Directory 
            Scanner input = new Scanner(System.in);
            System.out.println("1 - Bread roulette \n2 - Flour dictionary \n3 - To ml \n4 - cups to grams / grams to cups \n5 - Exit");
            int choice = input.nextInt();
            if(choice == 1){
                Roulette();
                }
            else if(choice == 2){Flourdictionary();}
            else if(choice == 3){ToML();}
            else if(choice == 4){ToG();}
            else if(choice == 5){go = false;}
        }
    }
    public static void Roulette(){
        Scanner input = new Scanner(System.in);
        Random rand = new Random();
        System.out.println("1 - All bread \n2 - Soft crust");
            int choice = input.nextInt();
            if(choice == 1){
                String [] all = {"Foccacia \n https://www.bbcgoodfood.com/recipes/focaccia","Peasent \n https://www.bbcgoodfood.com/recipes/easy-white-bread","Pitta \n https://www.bbcgoodfood.com/recipes/pitta-bread","Chilli oil roll \n https://www.bbcgoodfood.com/recipes/easy-bread-rolls","Pretzle rolls \n https://www.bbcgoodfood.com/recipes/easy-bread-rolls","Naan \n https://www.bbcgoodfood.com/recipes/easy-naan-bread","Olive oil swirls \n https://www.bbcgoodfood.com/recipes/olive-bread-swirls", "Baguette\n https://www.bbcgoodfood.com/recipes/crusty-baguettes"};
                System.out.println( all[rand.nextInt(all.length-1)] );
            }
            else if(choice == 2){
                String [] soft = {"Foccacia \n https://www.bbcgoodfood.com/recipes/focaccia","Peasent \n https://www.bbcgoodfood.com/recipes/easy-white-bread","Pitta \n https://www.bbcgoodfood.com/recipes/pitta-bread","Chilli oil roll \n https://www.bbcgoodfood.com/recipes/easy-bread-rolls","Pretzle rolls \n https://www.bbcgoodfood.com/recipes/easy-bread-rolls"};
                System.out.println( soft[rand.nextInt(soft.length-1)] );
            }
    }

    public static void Flourdictionary(){
        System.out.println("UK = US\nPlain = All-purpose\nStrong White Bread flour = Bread flour\nSelf-Raising = Self-Rising");
    }
    
    public static void ToML(){
        Scanner input = new Scanner(System.in);
        System.out.println("1 - tsp \n2 - tbsp\n3 - fl-OZ\n4 - cup");
            int choice = input.nextInt();
            if(choice == 1){
               System.out.println(input.nextInt()*5);
            }
            else if(choice == 2){
                System.out.println(input.nextInt()*15);
            }
            else if(choice == 3){
                System.out.println(input.nextInt()*29.6);    
                }
            else if(choice == 4){
                System.out.println(input.nextInt()*240);
                }
    }

    public static void ToG(){
        Scanner input = new Scanner(System.in);
        System.out.println("1 - cup to grams \n2 - grams to cups");
            int choice = input.nextInt();
            if(choice == 1){
               System.out.println(input.nextInt()*120);
            }
            else if(choice == 2){
                System.out.println(input.nextInt()/120);
            }
    }
}
