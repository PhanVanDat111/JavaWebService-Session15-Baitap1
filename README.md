# BT5 - Auth API dang ky va dang nhap JSON

## Phan 1 - Phan tich logic

### `@RestController`

- Danh dau class xu ly REST API.
- Gia tri tra ve duoc serialize thanh JSON thay vi render HTML view.

### `@RequestBody`

- Anh xa JSON request body thanh doi tuong Java.
- Rất phu hop cho `username`, `password` khi client mobile/gui JSON len server.

### `ResponseEntity`

- Cho phep kiem soat day du HTTP status, header va body.
- Nhờ do co the tra:
  - `201 Created` khi dang ky thanh cong
  - `409 Conflict` khi username da ton tai
  - `200 OK` khi dang nhap thanh cong
  - `401 Unauthorized` khi sai thong tin dang nhap

## Phan 2 - Thuc thi

Da bo sung:

- `AuthController` voi:
  - `POST /api/auth/register`
  - `POST /api/auth/login`
- DTO:
  - `AuthRequest`
  - `AuthResponse`
- `BCryptPasswordEncoder` de ma hoa password
- `AuthService` de dang ky va xac thuc
- kho user in-memory de demo nhanh
- cau hinh SecurityFilterChain theo huong REST JSON, tat form login va session stateless
