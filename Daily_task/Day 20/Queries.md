# SQL Reporting Queries for E-Commerce Sample Database

## 1. Customers with No Orders (LEFT JOIN + IS NULL)

```sql
SELECT c.CustomerID, c.CustomerName
FROM Customers c
LEFT JOIN Orders o
ON c.CustomerID = o.CustomerID
WHERE o.OrderID IS NULL;
```

---

## 2. Revenue per Category

```sql
SELECT c.CategoryName,
       SUM(od.Quantity * od.UnitPrice) AS TotalRevenue
FROM Categories c
JOIN Products p
ON c.CategoryID = p.CategoryID
JOIN OrderDetails od
ON p.ProductID = od.ProductID
GROUP BY c.CategoryName;
```

---

## 3. Categories with Average Order Value Greater than 1000 (HAVING)

```sql
SELECT c.CategoryName,
       AVG(od.Quantity * od.UnitPrice) AS AvgOrderValue
FROM Categories c
JOIN Products p
ON c.CategoryID = p.CategoryID
JOIN OrderDetails od
ON p.ProductID = od.ProductID
GROUP BY c.CategoryName
HAVING AVG(od.Quantity * od.UnitPrice) > 1000;
```

---

## 4. Employee–Manager Pairs (Self Join)

```sql
SELECT e.EmployeeName AS Employee,
       m.EmployeeName AS Manager
FROM Employees e
LEFT JOIN Employees m
ON e.ManagerID = m.EmployeeID;
```

---

## 5. Full List of Products and Suppliers (UNION)

```sql
SELECT ProductName AS Name, 'Product' AS Type
FROM Products

UNION

SELECT SupplierName AS Name, 'Supplier' AS Type
FROM Suppliers;
```

---

## 6. Total Orders per Customer

```sql
SELECT c.CustomerName,
       COUNT(o.OrderID) AS TotalOrders
FROM Customers c
LEFT JOIN Orders o
ON c.CustomerID = o.CustomerID
GROUP BY c.CustomerName;
```

---

## 7. Top 5 Best-Selling Products

```sql
SELECT p.ProductName,
       SUM(od.Quantity) AS TotalSold
FROM Products p
JOIN OrderDetails od
ON p.ProductID = od.ProductID
GROUP BY p.ProductName
ORDER BY TotalSold DESC
LIMIT 5;
```

---

## 8. Monthly Sales Report

```sql
SELECT MONTH(OrderDate) AS Month,
       SUM(TotalAmount) AS TotalSales
FROM Orders
GROUP BY MONTH(OrderDate)
ORDER BY Month;
```

---

## 9. Suppliers and Number of Products Supplied

```sql
SELECT s.SupplierName,
       COUNT(p.ProductID) AS ProductCount
FROM Suppliers s
LEFT JOIN Products p
ON s.SupplierID = p.SupplierID
GROUP BY s.SupplierName;
```

---

## 10. Customers Whose Total Purchase Exceeds 5000

```sql
SELECT c.CustomerName,
       SUM(o.TotalAmount) AS TotalPurchase
FROM Customers c
JOIN Orders o
ON c.CustomerID = o.CustomerID
GROUP BY c.CustomerName
HAVING SUM(o.TotalAmount) > 5000;
```
