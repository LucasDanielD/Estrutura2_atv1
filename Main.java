//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    System.out.println("Escolha uma questão 1, 2 ,3 ,4 ");
    Scanner sc = new Scanner(System.in);
    int n = -1;
    while (n != 0) {
       n = sc.nextInt();

        switch (n) {
            case 1:
                quest1();
                break;
            case 2:
                quest2();
                break;
            case 3:
                quest3();
                break;
            case 4:
                quest4();
                break;
            case 0:
                break;
            default:
                System.out.println("opção invalida");
                break;
        }
    }



}
public void quest1(){
    char[] alfabeto = "abcdefghijklmnopqrstuvwxyz".toCharArray();
    Scanner sc = new Scanner(System.in);
    //o char tem peso entt nao precisava criar um peso nem um array para o aflabeto, mas foi legal criar
    String palavra = sc.next();

    int[] peso = new int[palavra.length()];

    for(int i = 0; i < palavra.length(); i++) {
        for(int j = 0; j < alfabeto.length; j++){
            if(palavra.charAt(i) == alfabeto[j]){
                peso[i] = j;
            }
        }
    }
    int guarda;
    for(int i = peso.length - 1; i > 0; i-- ){

        for(int j = 0; j  <i; j++){

            if(peso[j] > peso[j + 1]){

                guarda = peso[j];
                peso[j] = peso[j + 1];
                peso[j + 1] = guarda;
            }
        }
    }
    char[] organizada = new char[peso.length];
    for(int h = 0; h < peso.length; h++){
        for(int m = 0; m < alfabeto.length; m++){
            if(peso[h] == m){
                organizada[h] = alfabeto[m];
            }
        }
    }
    for(int i = 0; i < organizada.length; i++){
        System.out.print(organizada[i]);
    }

}
public void quest2(){

        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int[] array = new int[m];
        for(int h = 0; h < m; h++){
            int x = sc.nextInt();
            array[h] = x;
        }
        int n = array.length;

        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (array[j] > array[minIndex]) {
                    minIndex = j;
                }
            }
            // Troca o menor elemento encontrado
            int target = array[minIndex];
            array[minIndex] = array[i];
            array[i] = target;
        }
        for(int i = 0; i < array.length ; i++){
            System.out.print(array[i] + " ");
        }
}
public void quest3(){
    Scanner sc = new Scanner(System.in);
    int m = sc.nextInt();
    int k = sc.nextInt();
    int[] array = new int[m];
    for(int h = 0; h < m; h++){
        int x = sc.nextInt();
        array[h] = x;
    }
    int n = array.length;

    for (int i = 0; i < k; i++) {
        int minIndex = i;
        for (int j = i + 1; j < n; j++) {
            if (array[j] < array[minIndex]) {
                minIndex = j;
            }
        }
        // Troca o menor elemento encontrado
        int target = array[minIndex];
        array[minIndex] = array[i];
        array[i] = target;
    }
    for(int i = 0; i < array.length ; i++){
        System.out.print(array[i] + " ");
    }
}
public void quest4(){
    Scanner sc = new Scanner(System.in);
    int m = sc.nextInt();
    int[] array = new int[m];
    for(int h = 0; h < m; h++){
        int x = sc.nextInt();
        array[h] = x;
    }
    int n = array.length;
    int cont = 0;
    for (int i = 1; i < n; i++) {
        int target = array[i];
        int j = i - 1;

        // Desloca elementos maiores à direita
        while (j >= 0 && array[j] > target) {
            array[j + 1] = array[j];
            j--;
            cont++;
        }
        array[j + 1] = target;
    }
    for(int i = 0; i < array.length ; i++){
        System.out.print(array[i] + " ");
    }
    System.out.println( "\n" +cont);

}




