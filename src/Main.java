void main(String[] args) {

    Scanner input = new Scanner(System.in);


    // Question 1
    System.out.println("=====[ Question 1 ]=====");

    System.out.print("Enter a string: ");
    String str1 = input.nextLine();
    int n1 = str1.length();

    for(int i = n1 - 1; i >= 0; i--)
        System.out.print(str1.charAt(i));
    System.out.println();

    // Question 2
    System.out.println("=====[ Question 2 ]=====");

    System.out.print("Enter a string: ");
    String str2 = input.nextLine();
    int vowelsCount = 0;
    for(int i = 0; i < str2.length(); i++)
        if(str2.charAt(i) == 'a' || str2.charAt(i) == 'e' || str2.charAt(i) == 'i' || str2.charAt(i) == 'o' || str2.charAt(i) == 'u')
            vowelsCount++;

    System.out.println("Number of vowels: " + vowelsCount);


    // Question 3
    System.out.println("=====[ Question 3 ]=====");

    System.out.print("Enter a word: ");
    String str3 = input.nextLine();
    int n3 = str3.length();
    boolean palindrome = true;
    for(int i = 0; i < n3 / 2; i++)
        if(str3.charAt(i) != str3.charAt(n3 - i - 1)){
            palindrome = false;
            break;
        }

    if(palindrome)
        System.out.println(str3 + " is a Palindrome");
    else
        System.out.println(str3 + " is NOT a Palindrome");

    //Question 4
    System.out.println("=====[ Question 4 ]=====");

    System.out.print("Enter size of the array: ");
    int n4 = input.nextInt();
    int arr4[] = new int[n4];
    int sum4 = 0;

    System.out.println("Enter elements: ");
    for(int i = 0; i < n4; i++){
        arr4[i] = input.nextInt();
        sum4 += arr4[i];
    }

    System.out.println("Sum: " + sum4);
    System.out.println("Average: " + (double) sum4 / n4);
    input.nextLine();

    //Question 5
    System.out.println("=====[ Question 5 ]=====");

    System.out.println("Enter numbers (if you finish type \"stop\")");
    String input5;
    ArrayList<Integer> arr5 = new ArrayList<>();
    do{
        System.out.print("Enter element: ");
        input5 = input.nextLine();

        if(input5.matches("^-?\\d+$"))
            arr5.add(Integer.parseInt(input5));
    } while (!input5.equalsIgnoreCase("stop"));

    if (!arr5.isEmpty()) {
        int min5 = arr5.getFirst(), max5 = arr5.getFirst();
        for(int num : arr5){
            if (num > max5)
                max5 = num;
            if (num < min5)
                min5 = num;
        }
        System.out.println("Largest: " + max5);
        System.out.println("Smallest: " + min5);
    }

    //Question 6
    System.out.println("=====[ Question 6 ]=====");

    System.out.println("Enter numbers (if you finish type \"stop\")");
    String input6;
    ArrayList<Integer> arr6 = new ArrayList<>();
    do{
        System.out.print("Enter element: ");
        input6 = input.nextLine();

        if(input6.matches("^-?\\d+$"))
            arr6.add(Integer.parseInt(input6));
    } while (!input6.equalsIgnoreCase("stop"));

    int evenCount = 0, oddCount = 0;
    for(int num : arr6){
        if (num % 2 == 0)
            evenCount++;
        else
            oddCount++;
    }
    System.out.println("Even numbers: " + evenCount);
    System.out.println("Odd numbers: " + oddCount);


    //Question 7
    System.out.println("=====[ Question 7 ]=====");

    System.out.println("Enter numbers (if you finish type \"stop\")");
    String input7;
    ArrayList<Integer> arr7 = new ArrayList<>();
    do{
        System.out.print("Enter element: ");
        input7 = input.nextLine();

        if(input7.matches("^-?\\d+$"))
            arr7.add(Integer.parseInt(input7));
    } while (!input7.equalsIgnoreCase("stop"));

    System.out.print("Enter the number to search for: ");
    int key7 = input.nextInt();
    int foundAt7 = -1;
    for (int i = 0; i < arr7.size(); i++)
        if (arr7.get(i) == key7){
            foundAt7 = i;
            break;
        }
    if(foundAt7 != -1)
        System.out.println("Number found at index: " + foundAt7);
    input.nextLine();
    //Question 8
    System.out.println("=====[ Question 8 ]=====");

    System.out.println("Enter numbers (if you finish type \"stop\")");
    String input8;
    ArrayList<Integer> arr8 = new ArrayList<>();
    do{
        System.out.print("Enter element: ");
        input8 = input.nextLine();

        if(input8.matches("^-?\\d+$"))
            arr8.add(Integer.parseInt(input8));
    } while (!input8.equalsIgnoreCase("stop"));

    System.out.print("Enter the number to search for: ");
    int key8 = input.nextInt();
    int appears = 0;
    for (int i = 0; i < arr8.size(); i++)
        if (arr8.get(i) == key8){
            appears++;
        }

    System.out.println(key8 + " appears " + appears);
    input.nextLine();
    //Question 9
    System.out.println("=====[ Question 9 ]=====");

    System.out.println("Enter numbers (if you finish type \"stop\")");
    String input9;
    ArrayList<Integer> arr9 = new ArrayList<>();
    do{
        System.out.print("Enter element: ");
        input9 = input.nextLine();

        if(input9.matches("^-?\\d+$"))
            arr9.add(Integer.parseInt(input9));
    } while (!input9.equalsIgnoreCase("stop"));

    for (int i = arr9.size() - 1; i >= 0; i--)
        System.out.print(arr9.get(i) + " ");
    System.out.println();

    //Question 10
    System.out.println("=====[ Question 10 ]=====");

    System.out.println("Enter numbers (if you finish type \"stop\")");
    String input10;
    ArrayList<Integer> arr10 = new ArrayList<>();
    do{
        System.out.print("Enter element: ");
        input10 = input.nextLine();

        if(input10.matches("^-?\\d+$"))
            arr10.add(Integer.parseInt(input10));
    } while (!input10.equalsIgnoreCase("stop"));

    if (!arr10.isEmpty()) {
        int max10 = arr10.getFirst();
        for(int num : arr10){
            if (num > max10)
                max10 = num;
        }

        arr10.remove((Integer) max10);

        int secondMax10 = arr10.getFirst();
        for(int num : arr10){
            if (num > secondMax10)
                secondMax10 = num;
        }

        System.out.println("Second largest: " + secondMax10);
    }

    //Question 11
    System.out.println("=====[ Question 11 ]=====");

    System.out.println("Enter numbers (if you finish type \"stop\")");
    String input11;
    ArrayList<Integer> arr11 = new ArrayList<>();
    do{
        System.out.print("Enter element: ");
        input11 = input.nextLine();

        if(input11.matches("^-?\\d+$") && !arr11.contains(Integer.parseInt(input11)))
            arr11.add(Integer.parseInt(input11));
    } while (!input11.equalsIgnoreCase("stop"));

    System.out.println("Array without duplicates: ");
    for (int num : arr11) System.out.print(num + " ");
    System.out.println();

    //Question 12
    System.out.println("=====[ Question 12 ]=====");

    System.out.println("Enter numbers (if you finish type \"stop\")");
    String input12;
    ArrayList<Integer> arr12 = new ArrayList<>();
    int zeroCounter = 0;
    do{
        System.out.print("Enter element: ");
        input12 = input.nextLine();

        if(input12.matches("^-?\\d+$")){
            if (Integer.parseInt(input12) == 0)
                zeroCounter++;
            else
                arr12.add(Integer.parseInt(input12));
        }

    } while (!input12.equalsIgnoreCase("stop"));

    for (int i = 0; i < zeroCounter; i++)
        arr12.add(0);

    System.out.println("Array with zeros at the end: ");
    for (int num : arr12) System.out.print(num + " ");




}
