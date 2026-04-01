#include<stdio.h>
struct process {
int id;
int burst;
int at;
};
typedef struct process proc;
int main() {
int n;
printf("enter the number of process: ");
scanf("%d"
, &n);
proc p[n], temp; int i,j;
for(i=0;i<n;i++) {
p[i].id=i;
printf("enter the burst time of process P %d :"
, i);
scanf("%d"
, &p[i].burst);
printf("enter the arrival time of process P %d :"
, i);
scanf("%d"
, &p[i].at);
}
for(i=0;i<n-1;i++) {
for(j=i+1;j<n;j++) {
if(p[j].at < p[i].at) {
temp.id = p[j].id;
temp.burst = p[j].burst;
temp.at = p[j].at;
p[j].id = p[i].id;
p[j].burst = p[i].burst;
p[j].at = p[i].at;
p[i].id = temp.id; p[i].burst = temp.burst;
p[i].at = temp.at;
}}}
int wt=0;
int twt=0;
printf("\n scheduling information \n");
for(i=0;i<n;i++) {
twt = twt+wt;
printf("process id: %d arrival-time %d \t waiting time: %d \n"
,p[i].id,p[i].at,wt );
wt=wt+p[i].burst;
}
printf("\n avg waiting time: %1.2f :"
, ((float)twt/n));
return 0;
}