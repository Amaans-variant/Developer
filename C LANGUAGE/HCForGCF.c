#include<stdio.h>
int gcf(int,int);
int main(){
    int a,b;
    printf("Enter the Numbers: ");
    scanf("%d%d",&a,&b);
    printf("%d",gcf(a,b));
    return 0;
}
int gcf(int x,int y){
    if(y==0)
    return x;
    else
    return(gcf(y,x%y));
}