#include<stdio.h>
int main (){
    int n,i,m=1;
    printf("Enter the No. : ");
    scanf("%d",&n);
    for(i=1; i<=10; i++)
    printf("%d*%d=%d\n",i,n,(i*n));
    return 0;
}