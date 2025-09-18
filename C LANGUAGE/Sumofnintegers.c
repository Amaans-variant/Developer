#include<stdio.h>
int main(){

    int n,i,av=0;
    printf("Enter the No. : ");
    scanf("%d",&n);
    for (i=1;i<=n;i++){
        av=(av+i);
    }
    printf("%d",av/n);
    return 0;
}