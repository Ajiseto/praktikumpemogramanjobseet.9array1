 JOBSHEET 9 - CASE STUDY: Array 1 WITH GIT AND GITHUB

## Student Identity

- Name: Adjie seto hidayatullah
- Student ID (NIM): 264107020225
- Class / No. Attendance : TI-1I / 01

---

1. Objectives
• Students will be able to understand the concept of a 1-dimensional array, as well as how to declare, initialize, and access its elements in the Java programming language.
• Students will be able to create programs that utilize 1-dimensional arrays to store and process data, including the use of `for` and `foreach` loops.
• Students will be able to perform arithmetic operations on array elements, such as calculating the total, average, maximum value, and minimum value.
• Students will be able to implement basic searching and sorting algorithms on 1-dimensional arrays.
• Students will be able to apply 1-dimensional arrays to solve case studies relevant to campus life and everyday situations.

2. Theoretical Background
2.1. What is an Array?
An array is a data structure that stores a collection of data of the same type, arranged sequentially within a single variable. Instead of creating separate variables for each piece of data (e.g., `value1`, `value2`, `value3`, ..., `value10`), an array allows all such data to be stored in one variable and accessed using an index. In Java, arrays are homogeneous (all elements must be of the same type) and have a fixed size—the size cannot be increased or decreased once the array has been instantiated.
Internally, array elements are stored contiguously in memory, allowing the computer to access any element directly via its index without needing to traverse preceding elements one by one. This is one of the reasons why accessing an array element (e.g., `value[5]`) is extremely fast compared to other data structures where elements are not stored sequentially.

3. Laboratory Work

3.1. Experiment 1: Declaring, Initializing, Populating, and Displaying Array Elements

```java
public class Arraybilangan01 {
    public static void main(String[] args) {
        int[] bil = new int [4];
        
        bil[0] = 5;
        bil[1] = 13;
        bil[2] = -7;
        bil[3] = 17;

        for (int i = 0; i < bil.length; i++) {
            System.out.println("bil[" + i + "] = " + bil[i]);
        }
        for (int nilai : bil) {
            System.out.println(nilai);
        }
        System.out.println(java.util.Arrays.toString(bil));

    }  
}
```
program results
bil[0] = 5
bil[1] = 13
bil[2] = -7
bil[3] = 17
5
13
-7
17
[5, 13, -7, 17]

Experiment 1 Questions
1. If the values ​​of the elements in the array `bil` are changed to 5.0, 12867, 7.5, and 2000000, what happens? Why does this occur?
The program will encounter a compilation error because the array `bil` uses the `int` data type, while the numbers 5.0 and 7.5 are of the `double` type.Java does not allow `double` values ​​to be assigned directly to `int` variables, as this could result in the loss of decimal values.

2. Modify the program code above by initializing the array elements at the time of declaration (without using `new int[4]` or assigning values ​​one by one).
```java
public class ArrayBilangan {
    public static void main(String[] args) {

        int[] bil = {5, 13, -7, 17};

        for (int i = 0; i < bil.length; i++) {
            System.out.println("bil[" + i + "] = " + bil[i]);
        }
    }
}
```
3. Change the output statement in step 4 to the following: `System.out.println("bil[" + i + "] = " + bil[i] + ", double = " + (bil[i] * 2));`. What is the program's output? Explain the purpose of this statement.
bil[0] = 5, double = 10
bil[1] = 13, double = 26
bil[2] = -7, double = -14
bil[3] = 17, double = 34
- `bil[i]` is used to display the value of an array element.
- `bil[i] * 2` is used to multiply each array value by 2.
- The loop runs a number of times equal to the number of elements in the array.

4. If the condition in the `for` loop above is changed to `i <= 4`, what is the program's output? Why does this happen?
The program will encounter an `ArrayIndexOutOfBoundsException` error.This happens because the array contains only 4 elements, with indices ranging from 0 to 3. When `i` equals 4, the program attempts to access an index that does not exist.

5. What are the differences between displaying an array using a `for` loop, a `foreach` loop, and `Arrays.toString()` (as shown in step 5)? 
For loop	Accesses elements using an index and can modify the contents of an array.
Foreach loop	Reads each element of an array in a simpler way.
Arrays.toString()	Displays the entire contents of an array in a single line.

Usage:
- A for loop is used when the index is required.
- A foreach loop is used when you only need to read or display data.
- Arrays.toString() is used to display the contents of an array directly.

3.2. Experiment 2: SIAKAD Case Study — Inputting Student Grades and Graduation Status
import java.util.Scanner;

```java
public class Arraynilai {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] nilaiakhir = new int[10];

    for (int i = 0; i < nilaiakhir.length; i++){
        System.out.println("Masukkan  nilai mahasiswa ke-" + (i+1) + " :");
        nilaiakhir[i] = sc.nextInt();
    }

    for (int i =0; i < nilaiakhir.length; i++){
        String status = (nilaiakhir[i] > 70) ? "Lulus" : "Tidak Lulus";
        System.out.println("Mahasiswa ke-" + (i+1) + ": " + nilaiakhir[i] + " - " + status);
    }
    sc.close();
  }
}
```
program results
Masukkan  nilai mahasiswa ke-1 :
70
Masukkan  nilai mahasiswa ke-2 :
78
Masukkan  nilai mahasiswa ke-3 :
89
Masukkan  nilai mahasiswa ke-4 :
87
Masukkan  nilai mahasiswa ke-5 :
78
Masukkan  nilai mahasiswa ke-6 :
77 
Masukkan  nilai mahasiswa ke-7 :
71
Masukkan  nilai mahasiswa ke-8 :
68
Masukkan  nilai mahasiswa ke-9 :
66
Masukkan  nilai mahasiswa ke-10 :
63
Mahasiswa ke-1: 70 - Tidak Lulus
Mahasiswa ke-2: 78 - Lulus
Mahasiswa ke-3: 89 - Lulus
Mahasiswa ke-4: 87 - Lulus
Mahasiswa ke-5: 78 - Lulus
Mahasiswa ke-6: 77 - Lulus
Mahasiswa ke-7: 71 - Lulus
Mahasiswa ke-8: 68 - Tidak Lulus
Mahasiswa ke-9: 66 - Tidak Lulus
Mahasiswa ke-10: 63 - Tidak Lulus

Experiment 2 Questions
1. What is the meaning of the condition `i < nilaiAkhir.length` in the loop above?
This condition is used to ensure that the loop continues to run as long as the value of i remains less than the number of elements in the array.

2. Modify the program so that it only displays the scores of students who passed (score > 70), while excluding those who did not pass. Explain the program's execution flow.
```java
for (int i = 0; i < nilaiAkhir.length; i++) {

    if (nilaiAkhir[i] > 70) {
        System.out.println("Mahasiswa ke-" + (i + 1)
                + ": " + nilaiAkhir[i] + " (LULUS)");
    }

}
```
The program checks each student's grade using an `if` condition. If the grade is greater than 70, the student is displayed as PASSED. Otherwise, the student's data is not displayed.

3. Change the loops in steps 4 and 5 from `for` loops to `foreach` loops. Can the entire program be converted to use `foreach` loops? Explain which parts can or cannot be converted, and provide your reasoning.
Not all parts can be modified directly.
Example of foreach for input:
```java
for (int nilai : nilaiAkhir) {
    System.out.println(nilai);
}
```
A `foreach` loop is suitable for reading and displaying elements. However, it is not appropriate for directly assigning values ​​to an array, as the value variable only receives a copy of the element's value rather than providing access to modify the actual array element.
Therefore, a `for` loop is more suitable for input operations based on indices.

4. Modify the program to also calculate and display the total number of students who passed and the total number of students who did not pass at the end of the program.
int lulus = 0;
int tidakLulus = 0;
Example of foreach for input:

```java
for (int i = 0; i < nilaiAkhir.length; i++) {

    if (nilaiAkhir[i] > 70) {
        lulus++;
    } else {
        tidakLulus++;
    }

}

System.out.println("Jumlah mahasiswa lulus: " + lulus);
System.out.println("Jumlah mahasiswa tidak lulus: " + tidakLulus);

```
3.3. Experiment 3: Arithmetic Operations on Arrays — Total, Average, Highest and Lowest Values

```java
import java.util.Scanner;
public class Arrayrata {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int [] nilaimhs = new int [10];
        int total = 0;
        double rata;

        for (int i =0; i < nilaimhs.length; i++){
            System.out.println("Masukkan nilai mahasiswa ke-" + (i+1) + " :");
            nilaimhs[i] = sc.nextInt();
            total += nilaimhs[i];
        }
          rata= (double) total / nilaimhs.length;
          System.out.println("total nilai: " + total);
          System.out.println("rata-rata: " + rata);
        
        int nilaitertinggi =nilaimhs[0];
        int nilaiterrendah = nilaimhs[0];
        for (int i = 1; i < nilaimhs.length; i++){
            if (nilaimhs[i] > nilaitertinggi){
                nilaitertinggi = nilaimhs[i];
            }
            if (nilaimhs[i] < nilaiterrendah){
                nilaiterrendah = nilaimhs[i];
            }
        }
          System.out.println("nilai tertinggi: " + nilaitertinggi);
          System.out.println("nilai terendah: " + nilaiterrendah);

          
          sc.close();
        } 
        
      }
    
```
program results
Masukkan nilai mahasiswa ke-1 :
65
Masukkan nilai mahasiswa ke-2 :
76
Masukkan nilai mahasiswa ke-3 :
87
Masukkan nilai mahasiswa ke-4 :
56
Masukkan nilai mahasiswa ke-5 :
45
Masukkan nilai mahasiswa ke-6 :
76
Masukkan nilai mahasiswa ke-7 :
87
Masukkan nilai mahasiswa ke-8 :
99
Masukkan nilai mahasiswa ke-9 :
87
Masukkan nilai mahasiswa ke-10 :
65
total nilai: 743
rata-rata: 74.3
nilai tertinggi: 99
nilai terendah: 45

Experiment 3 Questions
1. Modify the program code above so that it displays the number of students who passed—that is, students with a score greater than 70 (> 70).
```java
int jumlahLulus = 0;

for (int i = 0; i < nilaiMhs.length; i++) {

    if (nilaiMhs[i] > 70) {
        jumlahLulus++;
    }

}
```

System.out.println("Jumlah mahasiswa lulus: " + jumlahLulus);
2. Modify the program above so that it accepts the number of array elements based on user input (instead of being fixed at 10), while still correctly calculating the total, average, highest score, and lowest score.
```java
Scanner input = new Scanner(System.in);

System.out.print("Masukkan jumlah mahasiswa: ");
int jumlah = input.nextInt();

int[] nilaiMhs = new int[jumlah];

int total = 0;

for (int i = 0; i < nilaiMhs.length; i++) {

    System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
    nilaiMhs[i] = input.nextInt();

    total += nilaiMhs[i];
}

double rata2 = (double) total / nilaiMhs.length;

int tertinggi = nilaiMhs[0];
int terendah = nilaiMhs[0];

for (int i = 1; i < nilaiMhs.length; i++) {

    if (nilaiMhs[i] > tertinggi) {
        tertinggi = nilaiMhs[i];
    }

    if (nilaiMhs[i] < terendah) {
        terendah = nilaiMhs[i];
    }
}

System.out.println("Total nilai: " + total);
System.out.println("Rata-rata: " + rata2);
System.out.println("Nilai tertinggi: " + tertinggi);
System.out.println("Nilai terendah: " + terendah);
```

3. Why is `(double) total / nilaiMhs.length` used for the average calculation, rather than simply `total / nilaiMhs.length`? Explain!
Because the `int` data type only yields whole numbers.
By using `(double)`, the result of a division can include decimals, making the average more accurate.

Example:
still correctly calculating the total, average, highest score, and lowest score.

```java
int total = 455;
int jumlah = 10;

System.out.println(total / jumlah);
System.out.println((double) total / jumlah);
```
45
45.5

3.4. Experiment 4: Simple Searching and Sorting
```java
import java.util.Scanner;

public class searchnilai {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        
        int[] nilai = {78,65,90,55,88,72};
        int key = 90;
        boolean ditemukan = false;

        for (int i = 0; i < nilai.length; i++){
            if (nilai[i] == key){
                System.out.println("nilai " + key + " ditemukan pada index ke-" + i);
                ditemukan = true;
                break;
            }
        }
        if (!ditemukan){
            System.out.println("nilai " + key + " tidak ditemukan");
        }  
        
        sc.close();
    }

}
```
```java
import java.util.Arrays;

public class Sortnilai {
    public static void main(String[] args) {
        
        int[] nilai = {78,65,90,55,88,72};
        for (int i = 0; i < nilai.length; i++){
            for (int j = 0; j < nilai.length - 1; j++){
                if (nilai[j] > nilai[j + 1]){
                    int temp = nilai[j];
                    nilai[j] = nilai[j + 1];
                    nilai[j + 1] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(nilai)); 
    }
   

}
```
Experiment 4 Questions
1. Explain the purpose of the `break;` statement in the code provided in Part A above.
`break` is used to stop a loop once the sought-after value has been found.As a result, the program does not need to check the remaining elements.

2. Modify the code in Part A so that it accepts user input for the number of elements in an array, the array contents, and a specific value (key) to search for; then, have the program output the index position of that value (key).
```java
import java.util.Scanner;

public class SearchNilai {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah elemen: ");
        int jumlah = input.nextInt();

        int[] nilai = new int[jumlah];

        for (int i = 0; i < nilai.length; i++) {
            System.out.print("Masukkan nilai ke-" + (i + 1) + ": ");
            nilai[i] = input.nextInt();
        }

        System.out.print("Masukkan nilai yang dicari: ");
        int key = input.nextInt();

        boolean ditemukan = false;

        for (int i = 0; i < nilai.length; i++) {

            if (nilai[i] == key) {
                System.out.println("Nilai ditemukan pada indeks ke-" + i);
                ditemukan = true;
                break;
            }
        }

        if (!ditemukan) {
            System.out.println("Nilai " + key + " tidak ditemukan.");
        }
    }
}
```

3. Modify the program in Part A to display a more informative message—such as "The searched value was not found"—if the specified value (key) does not exist within the array.
```java
if (!ditemukan) {
    System.out.println("Maaf, nilai " + key
            + " tidak ditemukan dalam data mahasiswa.");
}
```

4. Explain, step-by-step, how the bubble sort algorithm in Part B works, using the provided test data.
78, 65, 90, 55, 88, 72

Results for each round:
Round	Result
Initial	78, 65, 90, 55, 88, 72
1	65, 78, 55, 88, 72, 90
2	65, 55, 78, 72, 88, 90
3	55, 65, 72, 78, 88, 90
4	55, 65, 72, 78, 88, 90

Final result:

[55, 65, 72, 78, 88, 90]

5. Modify the program in Part B so that it sorts the array in descending order (from largest to smallest) instead of ascending order (from smallest to largest).
```java
import java.util.Arrays;

public class SortNilai {
    public static void main(String[] args) {

        int[] nilai = {78, 65, 90, 55, 88, 72};

        for (int i = 0; i < nilai.length - 1; i++) {

            for (int j = 0; j < nilai.length - 1 - i; j++) {

                if (nilai[j] < nilai[j + 1]) {

                    int temp = nilai[j];
                    nilai[j] = nilai[j + 1];
                    nilai[j + 1] = temp;

                }
            }
        }

        System.out.println(Arrays.toString(nilai));
    }
}
```
[90, 88, 78, 72, 65, 55]

4. Assignment
Time Allocation: 80 minutes (to be completed at the end of the practical session; may be continued outside of lab hours if not finished)
4.1. Assignment 1 — Student Grade Management
Create a program capable of storing and managing student grades (integers). The program must include features to:
• Input the number of student grades to be entered.
• Enter each student grade one by one.
• Calculate the average of all entered grades.
• Display the highest and lowest grades.
• Display all entered grades, along with their respective pass/fail status (PASS / FAIL).

```java
 import java.util.Scanner;

public class pengelolahannilai {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

  
        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlahMahasiswa = input.nextInt();

      
        if (jumlahMahasiswa <= 0) {
            System.out.println("Jumlah mahasiswa harus lebih dari 0.");
            input.close();
            return;
        }

        int[] daftarNilai = new int[jumlahMahasiswa];
        int totalNilai = 0;

     
        System.out.println("\n--- Input Nilai Mahasiswa ---");
        for (int i = 0; i < jumlahMahasiswa; i++) {
            System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
            daftarNilai[i] = input.nextInt();
            totalNilai += daftarNilai[i];
        }

   
        int nilaiTertinggi = daftarNilai[0];
        int nilaiTerendah = daftarNilai[0];

   
        for (int i = 1; i < jumlahMahasiswa; i++) {
            if (daftarNilai[i] > nilaiTertinggi) {
                nilaiTertinggi = daftarNilai[i];
            }
            if (daftarNilai[i] < nilaiTerendah) {
                nilaiTerendah = daftarNilai[i];
            }
        }

    
        double rataRata = (double) totalNilai / jumlahMahasiswa;

       
        System.out.println("\n=== Hasil Rekapitulasi Nilai ===");
        System.out.printf("Nilai Rata-rata : %.2f\n", rataRata);
        System.out.println("Nilai Tertinggi : " + nilaiTertinggi);
        System.out.println("Nilai Terendah  : " + nilaiTerendah);

       
        System.out.println("\n=== Daftar Nilai & Status Kelulusan ===");
        int batasLulus = 75;
        for (int i = 0; i < jumlahMahasiswa; i++) {
            String status = (daftarNilai[i] >= batasLulus) ? "LULUS" : "TIDAK LULUS";
            System.out.println("Mahasiswa ke-" + (i + 1) + " | Nilai: " + daftarNilai[i] + " | Status: " + status);
        }

        input.close();
    }
}
```
program results
Masukkan jumlah mahasiswa: 3

--- Input Nilai Mahasiswa ---
Masukkan nilai mahasiswa ke-1: 76
Masukkan nilai mahasiswa ke-2: 65
Masukkan nilai mahasiswa ke-3: 76

=== Hasil Rekapitulasi Nilai ===
Nilai Rata-rata : 72,33
Nilai Tertinggi : 76
Nilai Terendah  : 65

=== Daftar Nilai & Status Kelulusan ===
Mahasiswa ke-1 | Nilai: 76 | Status: LULUS
Mahasiswa ke-2 | Nilai: 65 | Status: TIDAK LULUS
Mahasiswa ke-3 | Nilai: 76 | Status: LULUS

4.2. Task 2 — Campus Café Ordering Application
Create a program to manage food and beverage orders at a campus café. The program should provide a predefined menu, allow users to select items via a search feature, record orders, and calculate the total cost.
Café menu (initialize as an array of Strings upon declaration):
String[] menu = {"Nasi Goreng", "Mie Goreng", "Roti Bakar", "Kentang Goreng", "Teh Tarik", "Cappucino", "Chocolate Ice"};
int[] harga = {15000, 13000, 10000, 12000, 8000, 18000, 20000};
The program must include the following features:
• Menu search feature: The user enters the name of the food or beverage they wish to order; the program searches for this name within the menu array using a linear search algorithm. If found, display its price; if not found, inform the user that the item is unavailable.
• Ordering feature: The user specifies the number of items to order and selects the name of each item (which must be validated against the existing menu). Store the ordered items in a separate one-dimensional array, distinct from the main menu array.
• Calculate and display the total cost for all items ordered by the user.
• Display the list of orders along with the total cost, using a clean and easy-to-read format.

```java
import java.util.Scanner;

public class pengelolahannilai {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

  
        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlahMahasiswa = input.nextInt();

      
        if (jumlahMahasiswa <= 0) {
            System.out.println("Jumlah mahasiswa harus lebih dari 0.");
            input.close();
            return;
        }

        int[] daftarNilai = new int[jumlahMahasiswa];
        int totalNilai = 0;

     
        System.out.println("\n--- Input Nilai Mahasiswa ---");
        for (int i = 0; i < jumlahMahasiswa; i++) {
            System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
            daftarNilai[i] = input.nextInt();
            totalNilai += daftarNilai[i];
        }

   
        int nilaiTertinggi = daftarNilai[0];
        int nilaiTerendah = daftarNilai[0];

   
        for (int i = 1; i < jumlahMahasiswa; i++) {
            if (daftarNilai[i] > nilaiTertinggi) {
                nilaiTertinggi = daftarNilai[i];
            }
            if (daftarNilai[i] < nilaiTerendah) {
                nilaiTerendah = daftarNilai[i];
            }
        }

    
        double rataRata = (double) totalNilai / jumlahMahasiswa;

       
        System.out.println("\n=== Hasil Rekapitulasi Nilai ===");
        System.out.printf("Nilai Rata-rata : %.2f\n", rataRata);
        System.out.println("Nilai Tertinggi : " + nilaiTertinggi);
        System.out.println("Nilai Terendah  : " + nilaiTerendah);

       
        System.out.println("\n=== Daftar Nilai & Status Kelulusan ===");
        int batasLulus = 75;
        for (int i = 0; i < jumlahMahasiswa; i++) {
            String status = (daftarNilai[i] >= batasLulus) ? "LULUS" : "TIDAK LULUS";
            System.out.println("Mahasiswa ke-" + (i + 1) + " | Nilai: " + daftarNilai[i] + " | Status: " + status);
        }

        input.close();
    }
}
```
program results
==========================================
      DAFTAR MENU KAFE KAMPUS
==========================================
1. Nasi Goreng     : Rp 15000,-
2. Mie Goreng      : Rp 13000,-
3. Roti Bakar      : Rp 10000,-
4. Kentang Goreng  : Rp 12000,-
5. Teh Tarik       : Rp 8000,-
6. Cappucino       : Rp 18000,-
7. Chocolate Ice   : Rp 20000,-
==========================================

Masukkan nama makanan/minuman yang ingin dicari: nasi goreng
[DITEMUKAN] Menu 'Nasi Goreng' tersedia dengan harga: Rp 15000,-

Masukkan jumlah jenis item yang ingin dipesan: 2

Pesanan ke-1
Masukkan nama menu yang dipilih: nasi goreng
Masukkan jumlah Nasi Goreng yang ingin dipesan: 1

Pesanan ke-2
Masukkan nama menu yang dipilih: teh tarik
Masukkan jumlah Teh Tarik yang ingin dipesan: 1

==========================================
            STRUK PEMESANAN
==========================================
No    | Nama Menu          | Jml   | Subtotal    
------------------------------------------
1     | Nasi Goreng        | 1     | Rp 15000    
2     | Teh Tarik          | 1     | Rp 8000     
------------------------------------------
TOTAL BIAYA: Rp 23000,-
==========================================
Terima kasih telah memesan di Kafe Kampus!