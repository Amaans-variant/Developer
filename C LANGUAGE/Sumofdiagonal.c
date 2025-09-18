#include<stdio.h>
int main(){
    int a[10][10],i,j,m,n,s1,s2;;
    printf("Enter the dimension of the Matrix: ");
    scanf("%d%d",&m,&n);
    printf("Enter the elements of the Matrix:\n");
    for(i=0;i<m;i++){
        for(j=0;j<n;j++){
            scanf("%d",&a[i][j]);
        }
    }
    printf("The Elements of the Matrix is \n");
    for(i=0;i<m;i++){
        for(j=0;j<n;j++){
           // scanf("%d",&a[i][j]);
           printf("%d\t",a[i][j]);
        }
        printf("\n");
    }
    if(m==n){
        for(i=0;i<m;i++){
            
            s1=s1+a[i][i];
            s2=s2+a[i][m-1-i];
        }
        printf("The sum of the diagonal elements is: %d",s1+s2);
    }//else{
   //     printf("Wrong input");
 //   }




    return 0;
}