# Write your MySQL query statement below
select  if(count(num) = 1, num, null) num
from mynumbers
group by num
order by count(num), num desc limit 1


