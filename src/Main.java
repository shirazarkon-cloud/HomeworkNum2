import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

    }
//    1)	יש לכתובת פונקציה שמקבלת מערך של מספרים ומספר נוסף ומחזירה תשובה חיובית אם יש מספר במערך גבוה ממנו

    public static boolean containsLargerNumber(int[] array, int num) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] > num) return true;
        }
        return false;
    }

//    2)	יש לכתוב פונקציה שמקבלת 2 מערכים ומחזירה מערך חדש שהוא שילוב של 2 המערכים
//לדוגמא אם המערך הראשון : [1,8,9] והמערך השני [7,9,6,3] המערך החדש יהיה [1,8,9,7,9,6,3]

    public static int[] combineArrays(int[] array1, int[] array2) {
        int[] array3 = new int[array1.length + array2.length];
        for (int i = 0; i < array1.length; i++) {
            array3[i] = array1[i];
        }
        for (int i = 0; i < array2.length; i++) {
            array3[array1.length + i] = array2[i];
        }
        return array3;
    }

//    3)	כתבו פונקציה המקבלת מערך של מספרים, ומחזירה מערך של מספרים ללא כפילויות.
//    כלומר, אם המערך המקורי הוא {1,4,7,1,8,9,2,1,3,8,0}, המערך המוחזר יהיה {1,4,7,8,9,2,3,0}.

    public static boolean appearedBefore(int[] array, int index)//עם הפונקציה אני בודקת אם המספר כבר הופיע במערך או לא
    {
        int count = 0;
        for (int i = 0; i < index; i++) {
            if (array[index] == array[i]) count++;
        }
        if (count == 0) return false;
        else return true;
    }

    public static int[] removeDuplicates(int[] array) {
        int count = 0;
        for (int i = 0; i < array.length; i++) {
            if (!appearedBefore(array, i)) count++;
        }
        int index = 0;
        int[] array1 = new int[count];
        for (int i = 0; i < array.length; i++) {
            if (!appearedBefore(array, i)) {
                array1[index] = array[i];
                index++;
            }
        }
        return array1;
    }

//    4)	כתבו פונקציה שמקבלת מערך של מספרים שלמים (int[]), ומחזירה מערך של Boolean[] באותו גודל.
//בכל תא במערך המוחזר יהיה:
//true - אם המספר במערך המקורי זוגי
//false - אם המספר אי־זוגי
//דוגמה :
// קלט:
//int[] numbers = {2, 7, 4, 9, 10};
// פלט:
//boolean[] result = {true, false, true, false, true}

    public static boolean[] checkEvenNumbers(int[] array) {
        boolean[] result = new boolean[array.length];
        for (int i = 0; i < array.length; i++) {
            if (array[i] % 2 == 0) result[i] = true;//לא צריך לעשות else כי הברירת מחדל של מערך בוליאני זה false
        }
        return result;
    }


//5)	מערך של מספרים שלמים ייקרא "מערך עולה-יורד" אם מתחילת המערך עד למקום (אינדקס) מסוים איברי המערך הם סדרה עולה,
// וממקום זה ועד לסוף המערך איברי המערך הם סדרה יורדת. המקום הזה נקרא "פסגה". לדוגמה,
// המערך {1,3,6,11,10,9,4,2,0} הוא "מערך עולה-יורד", האינדקס של ה"פסגה" הוא 3.
//    כתבו פונקציה המקבלת מערך של מספרים שלמים ובודקת אם הוא "מערך עולה-יורד". אם כן
//    ה  - פונקציה תחזיר את האינדקס של ה"פסגה". אם לא – הפונקציה תחזיר 1-.

    public static int findPeakIndex(int[] array) {
        if (array.length < 3) return -1;
        int rise = 0, i = 0;
        while (i < array.length - 1 && array[i] < array[i + 1]) {
            rise++;
            i++;
        }
        if (rise == 0) return -1;
        int less = 0;
        for (int j = rise; j < array.length - 1; j++) {
            if (array[j] > array[j + 1]) less++;
        }
        if (rise + less + 1 == array.length && less > 0) return rise;
        else return -1;

    }

    //6) כתבו פונקציה שמקבלת שני פרמטרים: הראשון הוא מערך של מספרים, והשני הוא מספר שלם נוסף,
    // ומחזירה כמה פעמים מופיע המספר הנוסף במערך. לדוגמה, אם המערך הוא [1,5,9,5],
    // והמספר הנוסף הוא 5, הערך המוחזר יהיה 2, כיוון שהמספר 5 מופיע פעמיים במערך.

    public static int countOccurrences(int[] array, int target) {
        int count = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) count++;
        }
        return count;
    }

//    7)כתבו פונקציה המקבלת מערך של מספרים שלמים, ואז מכפילה ב-3 את כל הערכים הנמצאים במיקומים הזוגיים.

    public static void tripleEvenIndices(int[] array) {
        for (int i = 0; i < array.length; i++) {
            if (i % 2 == 0) array[i] = array[i] * 3;
        }

    }

//    8) כתבו פונקציה המקבלת מערך של מספרים שלמים array ומספר שלם נוסף number.
//הפונקציה תחזיר את האינדקס של האיבר שסכום המספרים מתחילת המערך ועד אליו (כולל) גדול מ-number.
// אם אין כזה – הפונקציה תחזיר 1-.
//לדוגמה: עבור המערך
//{3,6,1,8,0,1,5,1,2,2,25} והמספר 12, הערך שיוחזר הוא 3, כיוון ש-3+6+1+8 גדול מ-12.

    public static int findSumThresholdIndex(int[] array, int number) {
        int sum = 0, i = 0;
        while (sum <= number && i < array.length) {
            sum += array[i];
            i++;
        }
        if (sum <= number) return -1;
        return i - 1;
    }

//    9) כתבו פונקציה המקבלת מערך של מספרים array ומספר שלם נוסף number. הפונקציה תחזיר מערך בגודל 3:
//    כאשר הערך של האיבר באינדקס ה-0 הוא כמות המספרים בתוך array הקטנים מ-number;
//    הערך של האיבר באינדקס ה-1 הוא כמות המספרים בתוך array השווים ל-number;
//    הערך של האיבר באינדקס ה-2 הוא כמות המספרים בתוך array הגדולים מ-number.
//לדוגמה, אם array הוא:
//{54,52,87,1,83,76,12,76,12,98,12,6}
//ו-number הוא 50,
//המערך שיוחזר הוא:
//{5,0,7}

    public static int[] countLessEqualGreater(int[] array, int number) {
        int up = 0, less = 0, equal = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] < number) less++;
            else if (array[i] == number) {
                equal++;
            } else up++;
        }
        int[] countArray = {less, equal, up};
        return countArray;
    }

//    10)כתבו פונקציה המקבלת שני מחרוזות ומחזירה תשובה בוליאנית אם שני המחרוזות מתחילות ומסתיימות באותו תו

    public static boolean haveSameFirstAndLastChar(String str1, String str2) {
        if (str1.isEmpty() || str2.isEmpty()) return false;
        if (str1.charAt(0) == str2.charAt(0) && str1.charAt(str1.length() - 1) == str2.charAt(str2.length() - 1))
            return true;
        else return false;
    }

//11)כתבו פונקציה המקבלת מערך של מחרוזות ותו נוסף וצריכה להחזיר את כמות הפעמים שהתו מופיע במערך

    public static int countCharInStrings(String[] strings, char target)
    {
        int count=0;
        for (int i = 0; i < strings.length; i++) {
            if (!strings[i].isEmpty())
            for (int j = 0; j < strings[i].length(); j++) {
              if (strings[i].charAt(j)==target) count++;
            }

        }
        return count;
    }

//13) כתבו פונקציה שמקבלת: מערך של מחרוזות (String[] arr) ומחרוזת לחיפוש (String target)
//הפונקציה תחזיר מספר שלם המציין כמה פעמים המחרוזת מוכלת בתוך התאים של המערך.
//לדוגמא: String[] words = {"dappley", "banana", "apple", "orange", "oapplep"};
//String target = "apple" , הפונקציה תחזיר 3

    public static int countContainingStrings(String[] arr, String target)
    {int count=0;
        if (target.isEmpty()) return 0;
        for (int i = 0; i < arr.length; i++) {
            String current = arr[i];//לא בא לי להרוס להם את המערך המקורי
            while (current.contains(target))
            {count++;
           current= current.replaceFirst(target," ");}
        }
return count;
    }

//    12) יש לכתוב פונקציה שמסובבת מחרוזת (reverse) הפונקציה תקבל מחרוזת ותחזיר מחרוזת הפוכה לדוגמא:
//קלט: "hello"
//פלט: "olleh"
public static String reverseString(String str)
{
  String str1="";
    for (int i = str.length()-1; i >=0; i--) {
        str1+=str.charAt(i);
    }
    return str1;
}

//13) כתבו פונקציה שמחברת שתי מחרוזות לסירוגין
// (יוצרת מחרוזת חדשה פעם תו מהמחרוזת ה1 ופעם מהמחרוזת ה2) הפונקציה תקבל 2 מחרוזת ותחזיר מחרוזת משולבת
//    דוגמה:
//    קלט: "abc", "12345"
//    פלט: "a1b2c345"

    public static String mergeStringsAlternately(String str1, String str2)
    { String str3="";
        if(str1.length()>str2.length())
        {int ezer=0;
            for (int i = 0; i < str2.length(); i++) {
                str3+=""+str1.charAt(i)+str2.charAt(i);
                ezer++;
            }
            str3+=str1.substring(ezer);
        }
        else
        {int ezer=0;
            for (int i = 0; i < str1.length(); i++) {
                str3+=""+str1.charAt(i)+str2.charAt(i);
                ezer++;
            }
            str3+=str2.substring(ezer);
        }
        return str3;
    }
//14) כתבו פונקציה הקולטת מהמשתמש עשרה מספרים, ומדפיסה על המסך את המספרים הגדולים מהממוצע.

    public static void printNumbersAboveAverage()
    {Scanner scanner = new Scanner(System.in);
        int[] numbers=new int[10];
       int sum=0;
        for (int i = 0; i < 10; i++) {
            System.out.println("הכנס מספר");
            numbers[i]= scanner.nextInt();
            sum+=numbers[i];
        }
        double average=sum/10.0;
        for (int i = 0; i < 10; i++) {
            if(numbers[i]>average) System.out.print(numbers[i]+" ");
        }
    }

//    15)יש לכתוב פונקציה שמקבלת מחרוזת ומחזירה את התו שמופיע ראשון פעמיים

    public static char firstRepeatedChar(String str)
    {
        for (int i = 0; i < str.length(); i++) {
            for (int j = i+1; j <str.length() ; j++) {
                if(str.charAt(i)==str.charAt(j)) return str.charAt(i);
            }
        }
        return ' ';
    }
//    16) כתבו פונקציה המקבלת מערך של מחרוזות ובכל תא במערך אם קיים התו 'a' היא מחליפה אותו ב'c'
public static void replaceAWithC(String[] arr)
{
    for (int i = 0; i < arr.length; i++) {
        if(arr[i].contains("a"))arr[i]=arr[i].replace("a","c");
    }
}

//17)כתבו פונקציה שמקבלת מערך של מחרוזות ומחזירה את האינדקס של המחרוזת הקצרה ביותר (מציאת MIN)
public static int findShortestStringIndex(String[] arr)
{   if (arr.length == 0) return -1;
    int strlength=arr[0].length(),indexShort=0;
    for (int i = 1; i < arr.length; i++) {
        if(arr[i].length()<strlength)
        {indexShort=i;strlength = arr[i].length();}
    }
    return indexShort;
}
//18) כתבו פונקציה המקבלת 2 מחרוזת ותו ומחזירה את המחרוזת שיש בה הכי
// הרבה פעמים את התו הזה – אם בשניהם יש אותו דבר יש להחזיר את שרשור 2 המחרוזות

    public static String getStringWithMoreOccurrences(String str1, String str2, char ch)
    {
        int count1=0,count2=0;
        for (int i = 0; i < str1.length(); i++) {
            if(str1.charAt(i)==ch)count1++;
        }
        for (int i = 0; i < str2.length(); i++) {
            if(str2.charAt(i)==ch)count2++;
        }
        if(count1>count2)return str1;
        else if (count2>count1)return str2;
           else return str1+str2;

    }

//    19) כתוב פונקציה שמקבלת מחרוזת
//ומחזירה את התו שמופיע הכי מעט פעמים במחרוזת.
//אם יש כמה תווים עם אותה תדירות — תחזיר את הראשון מביניהם לפי סדר ההופעה.
//לדוגמא: הקלט : "yyabcccddddd" הפלט : a

    public static char findLeastFrequentChar(String str)
    {   int countNow=0,countless=0;
        char ch=str.charAt(0);
        for (int i = 0; i < str.length(); i++) {
            if(str.charAt(i)==str.charAt(0))countless++;
        }
        for (int i = 0; i < str.length(); i++) {
            for (int j = 0; j <str.length() ; j++) {
                if (str.charAt(i)==str.charAt(j))countNow++;
            }
            if(countNow<countless){countless=countNow;ch=str.charAt(i);}
            countNow=0;
        }
        return ch;

    }

//    20) כתבו פונקציה שבודקת אם סיסמא היא חזקה הפונקציה תקבל מחרוזת ותחזיר תשובה חיובית אם זה סיסמא חזקה
//הדרישות של סיסמא חזקה:
//הסיסמא צריכה להיות באורך מינימום 9
//על הסיסמא לכלול רק אחד מהתווים $ ,% ,&, !
//על הסיסמא לכלול 2 מספרים
public static boolean hasMinLength(String password)// האם הסיסמה היא מינימום 9 תווים
{
if(password.length()<9)return  false;
else return true;
}

public static boolean hasSingleSpecialChar(String password)// האם הסיסמה מכילה רק אחד מהתוים
{int count=0;
    for (int i = 0; i < password.length(); i++) {
        if (password.charAt(i) =='!'||password.charAt(i) =='%'||password.charAt(i) =='$'||password.charAt(i) =='&') count++;
    }
    if(count!=1)return  false;
    else return true;
}

public static boolean hasTwoDigits(String password)//האם הסיסמה מכילה לחות שני מספרים
{int count=0;
    for (int i = 0; i < password.length(); i++) {
        if (password.charAt(i) >= '0' && password.charAt(i) <= '9') count++;
    }
if(count<2)return  false;
else return true;
}
    public static boolean isStrongPassword(String password)//הפונקציה הראשית מזמנת את הפונקציות הקטנות
    {
if(hasMinLength(password)&&hasSingleSpecialChar(password)&&hasTwoDigits(password)) return true;
else return false;
    }
}


