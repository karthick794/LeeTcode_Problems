let nums=[1,20,3,300,400,4,890,2]
var Longest=(num)=>{
const sor=num.sort((a,b)=>a-b)
console.log(sor)
Set1=new Set(num)
let longest=0
for (let i = 0; i < num.length; i++) {
  if (!Set1.has(num[i] - 1)) {
    let count = 0;
    while (Set1.has(num[i] + count)) {
      count++;
    }
    longest = Math.max(longest, count);
  }
}
return longest
}
const result=Longest(nums)
console.log(result)