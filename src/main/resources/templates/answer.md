Vị trí : @PathVariable nằm trong URL,@RequestParam nằm sau ?
Mục đích: @PathVariable định danh tài nguyên cụ thể,@RequestParam chủ yếu lọc,tìm kiếm,phân trang
Bắt buộc: @PathVariable bắt buộc, còn @RequestParam có thể optional
RESTful: @PathVariable hợp để truy ập resources cụ thể,@RequestParam phù hợp cho filter,search
Ví dụ : @PathVariable /movies/M001
@RequestParam /movies?genre=Sci-Fi

Dùng @PathVariable cho định danh tài nguyên vì nó truy cập 1 bộ phim có resouce cụ tể
Dùng @RequestParam cho lọc/tìm kiếm vì nó kp id duy nhất có thể có nhiều genre