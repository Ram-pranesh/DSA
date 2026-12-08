# Write your MySQL query statement below
select * from Users
where mail REGEXP '^[A-Za-z][A-Za-z0-9._-]*@leetcode\\.com$' 
and mail like binary '%@leetcode.com'