#include<stdio.h>
int main(){
    int a[10][10],b[10][10],i,j,m,n;
    printf("Enter the dimension of the Matrix: ");
    scanf("%d%d",&m,&n);
  //  for (i=0;i<m;i++){
    //    for (j=0;j<n;j++){
      //      printf("%d",a[i][j]);
        //}
   // }
    printf("Enter the elements of the Matrix is:");
    for (i=0;i<m;i++){
        for(j=0;j<n;j++){
            scanf("%d",&a[i][j]);
        }
    }
    printf("The elements of the Matrix is:\n");
      for (i=0;i<m;i++){
        for (j=0;j<n;j++){
            printf("%d\t",a[i][j]);
        }
        printf("\n");
    }
    //printf("The transpose of the Matrix is:\n");
      for (i=0;i<m;i++){
        for (j=0;j<n;j++){
            b[i][j]=a[i][j];
        }
    }
    printf("The elements of the Matrix is:\n");
      for (i=0;i<n;i++){
        for (j=0;j<m;j++){
            printf("%d\t",b[j][i]);
        }
        printf("\n");
    }
    return 0;
}