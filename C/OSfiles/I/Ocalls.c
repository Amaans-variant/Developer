#include <unistd.h>
int main(){
char c; int a=1, i;
while (a != 0) {
read(0, &a, 3); i=a;
write(1, &i, 3);
write(1, "\n", 1);
}
}