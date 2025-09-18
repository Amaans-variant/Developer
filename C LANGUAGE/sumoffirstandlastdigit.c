#include<stdio.h>
int main(){
    int ld,fd,n;
    printf("Enter the No. : ");
    scanf("%d",&n);
    ld=n%10;
    while(n>=10){
            n=n/10;
    }
    fd=n;
    printf("Sum of first and last digit is: %d",fd+ld);
    return 0;
}