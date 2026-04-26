//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
// პირველი ამოცანა .
        int i = 1;
        int j = 3;
        while (i <= 10) {
            System.out.println("\"" + j + "*" + i + "=" + j * i + "\"");
            i++;

            //მეორე ამოცანა
            String text = "რომელმან შეჰქმნა სამყარო, ძალითა მით ძლიერითა";
            if (text.length() % 2 == 0) {
                System.out.println( "\"" + "ლუწი" + "\"" );
            } else {
                System.out.println( "\"" + "კენტი" + "\"");
            }
        }
        //მესამე ამოცანა
        int [] bonus = {100, 200, 300, 400, 500, 600, 700, 800};
        for (int i = 0; i < bonus.length; i++){
            if (i == 4)
                continue;
            System.out.println(bonus[i]);
        }

        //მეოთხე ამოცანა
        String text = "ყველაფერი კარგად იქნება";
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            char z = text.charAt(i);
            if (z == 'ა' || z == 'ე' || z == 'ი' || z == 'ო' || z == 'უ'){
                count++;
            }

        }
        System.out.println("ხმოვნების რაოდენობა ამ წინადადებაში არის : "  +  count);
    }
    //მეხუთე ამოცანა
    String text = "ტესტირება კომპლექსური საკითხია";
    int count = 0;
    int i = 0;

        while (i < text.length()) {
        char z = text.charAt(i);

        if (z != ' ' && z != 'ა' && z != 'ე' && z != 'ი' && z != 'ო' && z != 'უ' ) {
            count++;
        }

        i++;
    }

        System.out.println("თანხმოვნების რაოდენობა ამ წინადადებაში არის: " + count);
}


