import java.util.*;

/* Riddle ADT */
class Riddle {
    String question;
    String answer;
    String jumble;

    Riddle(String q, String a, String j) {
        question = q;
        answer = a;
        jumble = j;
    }
}

/* Singly Linked List implementation for riddles */
class RiddleList {
    class Node {
        Riddle data;
        Node next;

        Node(Riddle r) {
            data = r;
            next = null;
        }
    }

    Node head;

    void add(Riddle r) {
        Node newNode = new Node(r);
        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;
        while (temp.next != null)
            temp = temp.next;

        temp.next = newNode;
    }

    List<Riddle> toArray() {
        List<Riddle> list = new ArrayList<>();
        Node temp = head;
        while (temp != null) {
            list.add(temp.data);
            temp = temp.next;
        }
        return list;
    }
}

/* Sorting Algorithms */
class SortAlgorithms {

    // Bubble Sort
    static void bubbleSort(int[] arr) {
        int n = arr.length;
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-i-1;j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }

    // Selection Sort
    static void selectionSort(int[] arr){
        int n = arr.length;
        for(int i=0;i<n;i++){
            int min=i;
            for(int j=i+1;j<n;j++){
                if(arr[j] < arr[min])
                    min=j;
            }
            int temp=arr[i];
            arr[i]=arr[min];
            arr[min]=temp;
        }
    }

    // Insertion Sort
    static void insertionSort(int[] arr){
        for(int i=1;i<arr.length;i++){
            int key=arr[i];
            int j=i-1;

            while(j>=0 && arr[j]>key){
                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1]=key;
        }
    }
}

/* Searching Algorithms */
class SearchAlgorithms {

    // Linear Search
    static boolean linearSearch(String[] arr, String key){
        for(String s:arr){
            if(s.equalsIgnoreCase(key))
                return true;
        }
        return false;
    }

    // Binary Search
    static boolean binarySearch(String[] arr,String key){
        Arrays.sort(arr);

        int low=0, high=arr.length-1;

        while(low<=high){
            int mid=(low+high)/2;

            int res = key.compareTo(arr[mid]);

            if(res==0)
                return true;
            else if(res>0)
                low=mid+1;
            else
                high=mid-1;
        }

        return false;
    }
}

/* Stack using Linked List */
class StackLL {
    class Node{
        char data;
        Node next;
        Node(char d){data=d;}
    }

    Node top;

    void push(char x){
        Node temp=new Node(x);
        temp.next=top;
        top=temp;
    }

    char pop(){
        char x=top.data;
        top=top.next;
        return x;
    }

    boolean isEmpty(){
        return top==null;
    }
}

/* Infix to Postfix using Stack */
class ExpressionUtil {

    static int precedence(char c){
        switch(c){
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
                return 2;
        }
        return -1;
    }

    static String infixToPostfix(String exp){

        Stack<Character> stack=new Stack<>();
        String result="";

        for(char c:exp.toCharArray()){

            if(Character.isLetterOrDigit(c))
                result+=c;

            else if(c=='(')
                stack.push(c);

            else if(c==')'){
                while(!stack.isEmpty() && stack.peek()!='(')
                    result+=stack.pop();
                stack.pop();
            }

            else{
                while(!stack.isEmpty() && precedence(c)<=precedence(stack.peek()))
                    result+=stack.pop();

                stack.push(c);
            }
        }

        while(!stack.isEmpty())
            result+=stack.pop();

        return result;
    }
}

/* Queue using LinkedList */
class RiddleQueue {
    Queue<Riddle> queue = new LinkedList<>();

    void addRiddle(Riddle r){
        queue.add(r);
    }

    Riddle nextRiddle(){
        return queue.poll();
    }

    boolean isEmpty(){
        return queue.isEmpty();
    }
}

/* Main Game */
public class MysteryRiddleGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        RiddleList list = new RiddleList();

        list.add(new Riddle("Keys but no locks, space but no room?", "KEYBOARD", "OYDKABER"));
        list.add(new Riddle("Tall when young, short when old?", "CANDLE", "DLENAC"));
        list.add(new Riddle("Broken before used?", "EGG", "GEG"));
        list.add(new Riddle("Hands but can't clap?", "CLOCK", "KCOLC"));

        RiddleQueue queue = new RiddleQueue();

        for(Riddle r : list.toArray())
            queue.addRiddle(r);

        int score = 0;

        System.out.println("=== Mystery Riddle Game ===");

        while(!queue.isEmpty()){

            Riddle r = queue.nextRiddle();

            System.out.println("\nRiddle: " + r.question);
            System.out.println("Jumble: " + r.jumble);

            System.out.print("Your Answer: ");
            String guess = sc.nextLine().toUpperCase();

            // Linear Search Example
            String[] ans = {r.answer};

            if(SearchAlgorithms.linearSearch(ans,guess)){
                System.out.println("Correct!");
                score++;
            }
            else{
                System.out.println("Wrong! Correct answer: "+r.answer);
            }
        }

        System.out.println("\nGame Over!");
        System.out.println("Your Score: "+score);

        /* Priority Queue (Heap) Leaderboard Demo */
        PriorityQueue<Integer> leaderboard = new PriorityQueue<>(Collections.reverseOrder());

        leaderboard.add(score);
        leaderboard.add(3);
        leaderboard.add(2);
        leaderboard.add(4);

        System.out.println("\nLeaderboard (Priority Queue):");

        while(!leaderboard.isEmpty())
            System.out.println(leaderboard.poll());

        /* Hashing Example */
        HashMap<String,String> hash = new HashMap<>();
        hash.put("KEYBOARD","Keys but no locks");
        hash.put("CANDLE","Tall when young");

        System.out.println("\nHash Lookup Example:");
        System.out.println(hash.get("KEYBOARD"));

        /* Stack Application */
        System.out.println("\nInfix to Postfix Example:");
        String exp="A+B*C";
        System.out.println(exp+" -> "+ExpressionUtil.infixToPostfix(exp));
    }
}