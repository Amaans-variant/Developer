#include<stdio.h>

int swap(int *a, int *b){

    int temp;
    temp = *a;
    *a=*b;
    *b= temp;
}
int main(){
    int a= 10;
    int b= 20;
    swap(&a,&b);
    printf("%d\n%d",a,b);

}
/*
string in c
pointers
arrays
fuctions
tokens 
keywords
leetcode 3516,1304,1317
*/