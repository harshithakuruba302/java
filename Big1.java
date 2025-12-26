class Big1{
public static void main(String[] args){
int[] values={2,5,1,10,8,7};
int min=values[0];
for(int i=1;i<values.length;i++){
if(values[i]<min){
min=values[i];
}
}
System.out.println(min);
}
}