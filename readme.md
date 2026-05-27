1. So sánh @PathVariable và @RequestParam

| Tiêu chí                | `@PathVariable`                        | `@RequestParam`                                |
| ----------------------- | -------------------------------------- | ---------------------------------------------- |
| Vị trí trên URL         | Nằm trực tiếp trong đường dẫn URL      | Nằm sau dấu `?` trên URL                       |
| Mục đích sử dụng        | Dùng để xác định một tài nguyên cụ thể | Dùng để lọc, tìm kiếm, sắp xếp hoặc phân trang |
| Ví dụ URL               | `/api/v1/movies/M001`                  | `/api/v1/movies?genre=Sci-Fi`                  |
| Ví dụ trong Spring Boot | `@PathVariable String movieId`         | `@RequestParam String genre`                   |
| Khi nào dùng            | Khi cần lấy đúng một phim theo ID      | Khi cần lọc danh sách phim theo điều kiện      |

2. Tình huống nào dùng loại tham số nào?
   Tình huống A — Xem chi tiết phim

Client gọi:

GET /api/v1/movies/M001

Nên dùng:

@PathVariable

Vì M001 là định danh duy nhất của tài nguyên Movie.
URL /api/v1/movies/M001 có nghĩa là client muốn truy cập trực tiếp vào tài nguyên phim có mã M001.

Ví dụ:

@GetMapping("/{movieId}")
public ResponseEntity<Movie> getMovieById(@PathVariable String movieId)
Tình huống B — Lọc phim theo thể loại

Client gọi:

GET /api/v1/movies?genre=Sci-Fi

Nên dùng:

@RequestParam

Vì genre=Sci-Fi không phải là định danh duy nhất của một bộ phim. Đây chỉ là điều kiện lọc danh sách phim.

Ví dụ:

@GetMapping
public List<Movie> getMovies(@RequestParam(required = false) String genre)
3. Vì sao không nên hoán đổi cho nhau?

Không nên dùng @RequestParam cho ID phim như:

GET /api/v1/movies?movieId=M001

vì movieId là định danh tài nguyên. Theo RESTful API, khi truy cập một tài nguyên cụ thể, ID nên nằm trên đường dẫn URL:

GET /api/v1/movies/M001

Cũng không nên dùng @PathVariable để lọc thể loại như:

GET /api/v1/movies/genre/Sci-Fi

vì genre chỉ là điều kiện tìm kiếm/lọc. Một thể loại có thể có nhiều phim, không đại diện cho một tài nguyên Movie duy nhất.

Thiết kế chuẩn RESTful hơn là:

GET /api/v1/movies/M001

để lấy chi tiết một phim theo ID.

Và:

GET /api/v1/movies?genre=Sci-Fi

để lọc danh sách phim theo thể loại.

Phần 2. Thực thi
1. Thực thi endpoint

| Chức năng                 | HTTP Method | Endpoint                      | Tham số sử dụng | Ý nghĩa                                  |
| ------------------------- | ----------- | ----------------------------- | --------------- | ---------------------------------------- |
| Lấy danh sách tất cả phim | GET         | `/api/v1/movies`              | Không có        | Trả về toàn bộ danh sách phim            |
| Lọc phim theo thể loại    | GET         | `/api/v1/movies?genre=Sci-Fi` | `@RequestParam` | Trả về các phim thuộc thể loại được chọn |
| Xem chi tiết phim         | GET         | `/api/v1/movies/{movieId}`    | `@PathVariable` | Trả về phim có ID cụ thể                 |
