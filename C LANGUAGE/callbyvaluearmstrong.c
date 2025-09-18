#include<stdio.h>
int armstrong(int);
int main(){
    int n;
    printf("Enter the No: ");
    scanf("%d",&n);
    if(armstrong(n)){
    printf("Entered No. is Armstrong No.");
   }
   else{
    printf("Entered No. is Not Armstrong No.");
   }
    return 0;
}
int armstrong(int n){
    int x,d,sum=0;
    x=n;
    while(n>0){
        d=n%10;
        sum=sum+d*d*d;
        n=n/10;
    }
    return(sum==x);
}