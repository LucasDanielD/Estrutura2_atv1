#include <iostream>
#include <string>
#include <vector>
#include <utility> // Para std::swap

using namespace std;

void quest1() {
    string palavra;
    cout << "Digite a string: ";
    cin >> palavra;

    // Bubble Sort direto nos caracteres da string, sem arrays auxiliares
    int n = palavra.length();
    for (int i = 0; i < n - 1; i++) {
        for (int j = 0; j < n - 1 - i; j++) {
            if (palavra[j] > palavra[j + 1]) {
                swap(palavra[j], palavra[j + 1]);
            }
        }
    }
    cout << palavra << "\n";
}

void quest2() {
    int m;
    cout << "Tamanho do vetor: ";
    cin >> m;
    vector<int> array(m);

    for (int h = 0; h < m; h++) {
        cin >> array[h];
    }

    // Selection Sort Decrescente
    for (int i = 0; i < m - 1; i++) {
        int maxIndex = i;
        for (int j = i + 1; j < m; j++) {
            if (array[j] > array[maxIndex]) {
                maxIndex = j;
            }
        }
        swap(array[maxIndex], array[i]);
    }

    for (int num : array) {
        cout << num << " ";
    }
    cout << "\n";
}

void quest3() {
    int m, k;
    cout << "Tamanho do vetor e k trocas: ";
    cin >> m >> k;
    vector<int> array(m);

    for (int h = 0; h < m; h++) {
        cin >> array[h];
    }

    // Selection Sort Parcial (k iterações)
    for (int i = 0; i < k; i++) {
        int minIndex = i;
        for (int j = i + 1; j < m; j++) {
            if (array[j] < array[minIndex]) {
                minIndex = j;
            }
        }
        swap(array[minIndex], array[i]);
    }

    for (int num : array) {
        cout << num << " ";
    }
    cout << "\n";
}

void quest4() {
    int m;
    cout << "Tamanho do vetor: ";
    cin >> m;
    vector<int> array(m);

    for (int h = 0; h < m; h++) {
        cin >> array[h];
    }

    int cont = 0;
    // Insertion Sort
    for (int i = 1; i < m; i++) {
        int target = array[i];
        int j = i - 1;

        while (j >= 0 && array[j] > target) {
            array[j + 1] = array[j];
            j--;
            cont++; // Conta os deslocamentos
        }
        array[j + 1] = target;
    }

    for (int num : array) {
        cout << num << " ";
    }
    cout << "\nDeslocamentos: " << cont << "\n";
}

int main() {
    int n = -1;
    while (n != 0) {
        cout << "\nEscolha uma questao (1, 2, 3, 4) ou 0 para sair: ";
        cin >> n;

        switch (n) {
            case 1: quest1(); break;
            case 2: quest2(); break;
            case 3: quest3(); break;
            case 4: quest4(); break;
            case 0: break;
            default: cout << "Opcao invalida\n"; break;
        }
    }
    return 0;
}