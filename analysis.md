# Gioi 3 - Phan tich Scope va Implicit Object

## 1) Vi sao loi dang nhap phai luu o Request Scope?
- Thong bao loi dang nhap chi co y nghia cho dung lan submit hien tai.
- `request` chi song trong mot vong doi request/response, nen sau khi refresh hoac request moi thi tu mat, dung yeu cau "hien thi 1 lan".
- Neu luu nham vao `session`, loi se "dinh" theo phien nguoi dung: sang trang khac hoac submit lan sau van thay thong bao cu, gay sai UX va kho debug.

## 2) Vi sao `totalViewCount` phai o Application Scope?
- `application` (ServletContext) dung chung cho toan bo ung dung va toan bo user session.
- Bo dem luot xem toan he thong phai la mot gia tri global duy nhat, nen dat o `application` la dung ngu nghia.
- Neu dat o `session`, moi nhan vien se co bo dem rieng:
  - Nhan vien A xem 2 lan co the thay `2`.
  - Nhan vien B moi dang nhap co the thay `0` hoac `1`.
  - Khong phan anh tong luot xem cua ca he thong.

## 3) Race Condition la gi? Vi sao code mau co loi?
Race Condition la tinh huong nhieu luong cung doc/ghi du lieu chia se ma khong dong bo, khien ket qua cuoi cung sai ngau nhien.

Code de loi:
```java
Integer count = (Integer) application.getAttribute("totalViewCount");
if (count == null) count = 0;
count++;
application.setAttribute("totalViewCount", count);
```

Van de:
- Day la chuoi thao tac "doc -> tang -> ghi" khong nguyen tu.
- Neu 2 request chay dong thoi, ca 2 co the cung doc `count = 10`, cung tang thanh `11`, roi cung ghi `11`.
- Ket qua dung phai la `12`, nhung bi mat 1 luot tang (lost update).

## 4) Cach phong tranh da ap dung
Dong bo hoa tai `application` khi tang bien dem:

```java
private void incrementTotalViewCount(ServletContext application) {
    synchronized (application) {
        Integer count = (Integer) application.getAttribute("totalViewCount");
        if (count == null) {
            count = 0;
        }
        count++;
        application.setAttribute("totalViewCount", count);
    }
}
```

- Khoi `synchronized` dam bao moi thoi diem chi mot luong duoc doc/tang/ghi.
- Tranh mat cap nhat khi nhieu nhan vien truy cap `/orders` dong thoi.

## 5) Mapping Scope trong bai trien khai
- `pageScope`: bien `ctx` trong JSP (`<c:set ... scope="page" />`).
- `requestScope`: `loginError`, `orders`.
- `sessionScope`: `loggedUser`, `role`.
- `applicationScope`: `totalViewCount`.
