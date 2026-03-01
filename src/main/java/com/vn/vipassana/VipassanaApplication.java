package com.vn.vipassana;

import com.vn.vipassana.common.entity.*;
import com.vn.vipassana.domain.customer.repository.*;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

import javax.crypto.SecretKey;
import java.util.*;
import java.util.Map.Entry;

@SpringBootApplication
public class VipassanaApplication {
    @Autowired
    private NguoiDungRepository nguoidungRepository;
    @Autowired
    private MenuRepository menuRepository;
    @Autowired
    private ClientRepository clientRepository;
    @Autowired
    private TinhRepository tinhRepository;
    @Autowired
    private PhuongXaRepository phuongXaRepository;
    @Autowired
    private DonViRepository donViRepository;

    public static void main(String[] args) {
        SpringApplication.run(VipassanaApplication.class, args);
    }

    @EventListener(ApplicationReadyEvent.class)
    public void runAfterStartup() {

        Client client = new Client();
        SecretKey secretKey = Keys.secretKeyFor(SignatureAlgorithm.HS256);
        String secret = Base64.getEncoder().encodeToString(secretKey.getEncoded());
        client.setUuid(UUID.randomUUID().toString());
        client.setSecret(secret);
        client = clientRepository.save(client);
        System.out.println("client >>>" + client.toString());

        // Load dữ liệu tỉnh và phường xã
        if (tinhRepository.count() == 0) {
            initializeTinhData();
        }

        // Load dữ liệu đơn vị
        if (donViRepository.count() == 0) {
            initializeDonViData();
        }
    }

    private void initializeTinhData() {
        Map<String, List<String>> tinhPhuongXaData = new LinkedHashMap<>();
        tinhPhuongXaData.put("An Giang", Arrays.asList("Thành phố Long Xuyên", "Thành phố Châu Đốc", "Huyện An Phú", "Huyện Chợ Mối", "Huyện Phú Tân", "Huyện Tân Châu"));
        tinhPhuongXaData.put("Bà Rịa - Vũng Tàu", Arrays.asList("Thành phố Vũng Tàu", "Thành phố Bà Rịa", "Huyện Côn Đảo", "Huyện Long Điền", "Huyện Đất Đỏ", "Huyện Xuyên Mộc"));
        tinhPhuongXaData.put("Bắc Giang", Arrays.asList("Thành phố Bắc Giang", "Huyện Hiệp Hòa", "Huyện Lạng Giang", "Huyện Yên Thế", "Huyện Việt Yên", "Huyện Sơn Động"));
        tinhPhuongXaData.put("Bắc Kạn", Arrays.asList("Thành phố Bắc Kạn", "Huyện Pác Nặm", "Huyện Na Rì", "Huyện Bạch Thông", "Huyện Chợ Đồn"));
        tinhPhuongXaData.put("Bắc Ninh", Arrays.asList("Thành phố Bắc Ninh", "Huyện Yên Phong", "Huyện Tiên Du", "Huyện Từ Sơn", "Huyện Gia Bình"));
        tinhPhuongXaData.put("Bến Tre", Arrays.asList("Thành phố Bến Tre", "Huyện Chợ Lách", "Huyện Mỏ Cày", "Huyện Ba Tri", "Huyện Thạnh Phú"));
        tinhPhuongXaData.put("Bình Dương", Arrays.asList("Thành phố Thủ Dầu Một", "Thành phố Dĩ An", "Thành phố Thuận An", "Huyện Bến Cát", "Huyện Tây Ninh", "Huyện Bàu Bàng"));
        tinhPhuongXaData.put("Bình Phước", Arrays.asList("Thành phố Đồng Xoài", "Thị xã Phước Long", "Huyện Bình Long", "Huyện Lộc Niêm", "Huyện Chơn Thành"));
        tinhPhuongXaData.put("Bình Thuận", Arrays.asList("Thành phố Phan Thiết", "Huyện Tuy Phong", "Huyện Hàm Tân", "Huyện Hàm Thắng", "Huyện Tánh Linh"));
        tinhPhuongXaData.put("Cà Mau", Arrays.asList("Thành phố Cà Mau", "Huyện Đầm Dơi", "Huyện Năm Căn", "Huyện Ngọc Hiển", "Huyện U Minh"));
        tinhPhuongXaData.put("Cao Bằng", Arrays.asList("Thành phố Cao Bằng", "Huyện Bảo Lâm", "Huyện Bảo Lạc", "Huyện Hà Quảng", "Huyện Trùng Kỳ"));
        tinhPhuongXaData.put("Cần Thơ", Arrays.asList("Quận Ninh Kiều", "Quận Cái Răng", "Quận Bình Thủy", "Quận Thốt Nót", "Quận Ô Môn"));
        tinhPhuongXaData.put("Đà Nẵng", Arrays.asList("Quận Hải Châu", "Quận Thanh Khê", "Quận Sơn Trà", "Quận Ngũ Hành Sơn", "Quận Liên Chiểu"));
        tinhPhuongXaData.put("Đắk Lắk", Arrays.asList("Thành phố Buôn Ma Thuột", "Thị xã Buôn Hồ", "Huyện Ea Súp", "Huyện Krông Pắk", "Huyện M'Đrắk"));
        tinhPhuongXaData.put("Đắk Nông", Arrays.asList("Thành phố Gia Nghĩa", "Huyện Đắk Glong", "Huyện Cư Jút", "Huyện Tuy Đức", "Huyện Krông Nô"));
        tinhPhuongXaData.put("Điện Biên", Arrays.asList("Thành phố Điện Biên Phủ", "Huyện Mường Ảng", "Huyện Tuần Giáo", "Huyện Nậm Pồ", "Huyện Phì Tường"));
        tinhPhuongXaData.put("Đồng Nai", Arrays.asList("Thành phố Biên Hòa", "Thị xã Long Khánh", "Huyện Trảng Bom", "Huyện Vĩnh Cửu", "Huyện Tân Phú"));
        tinhPhuongXaData.put("Đồng Tháp", Arrays.asList("Thành phố Cao Lãnh", "Thành phố Sa Đéc", "Huyện Tân Hồng", "Huyện Hồng Ngự", "Huyện Thanh Bình"));
        tinhPhuongXaData.put("Gia Lai", Arrays.asList("Thành phố Pleiku", "Thị xã An Khê", "Huyện Mang Yang", "Huyện Kbang", "Huyện Đa Tẻh"));
        tinhPhuongXaData.put("Hà Giang", Arrays.asList("Thành phố Hà Giang", "Huyện Đồng Văn", "Huyện Mèo Vạc", "Huyện Yên Minh", "Huyện Xín Mần"));
        tinhPhuongXaData.put("Hà Nam", Arrays.asList("Thành phố Phủ Lý", "Huyện Duy Tiên", "Huyện Kim Bảng", "Huyện Lý Nhân", "Huyện Thanh Liêm"));
        tinhPhuongXaData.put("Hà Nội", Arrays.asList("Quận Ba Đình", "Quận Hoàn Kiếm", "Quận Tây Hồ", "Quận Cầu Giấy", "Quận Đống Đa", "Quận Thanh Xuân"));
        tinhPhuongXaData.put("Hà Tĩnh", Arrays.asList("Thành phố Hà Tĩnh", "Huyện Thạch Hà", "Huyện Cẩm Xuyên", "Huyện Kỳ Anh", "Huyện Hương Khê"));
        tinhPhuongXaData.put("Hải Dương", Arrays.asList("Thành phố Hải Dương", "Thị xã Kinh Môn", "Huyện Nam Sách", "Huyện Thanh Hà", "Huyện Tứ Kỳ"));
        tinhPhuongXaData.put("Hải Phòng", Arrays.asList("Quận Hồng Bàng", "Quận Ngô Quyền", "Quận Lê Chân", "Quận Kiến An", "Quận Đô Sơn"));
        tinhPhuongXaData.put("Hòa Bình", Arrays.asList("Thành phố Hòa Bình", "Huyện Lạc Sơn", "Huyện Tân Lạc", "Huyện Yên Thủy", "Huyện Kiến Xương"));
        tinhPhuongXaData.put("Hồ Chí Minh", Arrays.asList("Quận 1", "Quận 2", "Quận 3", "Quận 4", "Quận 5", "Quận 6", "Quận 7", "Quận 8"));
        tinhPhuongXaData.put("Hưng Yên", Arrays.asList("Thành phố Hưng Yên", "Huyện Ân Thi", "Huyện Khoái Châu", "Huyện Mỹ Hào", "Huyện Phù Cừ"));
        tinhPhuongXaData.put("Khánh Hòa", Arrays.asList("Thành phố Nha Trang", "Thành phố Cam Ranh", "Huyện Cam Lâm", "Huyện Khánh Vĩnh", "Huyện Ninh Hòa"));
        tinhPhuongXaData.put("Kiên Giang", Arrays.asList("Thành phố Rạch Giá", "Thành phố Hà Tiên", "Huyện Kiên Lương", "Huyện Hòn Đất", "Huyện Tân Hiệp"));
        tinhPhuongXaData.put("Kon Tum", Arrays.asList("Thành phố Kon Tum", "Huyện Đắk Glei", "Huyện Ngọc Hồi", "Huyện Đắk Tô", "Huyện Tu Mơ Rông"));
        tinhPhuongXaData.put("Lai Châu", Arrays.asList("Thành phố Lai Châu", "Huyện Tam Đường", "Huyện Mường Tè", "Huyện Si Ma Cai", "Huyện Phong Thổ"));
        tinhPhuongXaData.put("Lâm Đồng", Arrays.asList("Thành phố Đà Lạt", "Thành phố Tây Ninh", "Huyện Lâm Hà", "Huyện Đơn Dương", "Huyện Cát Tiên"));
        tinhPhuongXaData.put("Lạng Sơn", Arrays.asList("Thành phố Lạng Sơn", "Huyện Chi Lăng", "Huyện Cao Lộc", "Huyện Văn Lăng", "Huyện Hữu Lũng"));
        tinhPhuongXaData.put("Lào Cai", Arrays.asList("Thành phố Lào Cai", "Huyện Bát Xát", "Huyện Si Ma Cai", "Huyện Bảo Thắng", "Huyện Văn Bàn"));
        tinhPhuongXaData.put("Long An", Arrays.asList("Thành phố Tân An", "Thị xã Kiến Tường", "Huyện Cần Đước", "Huyện Cần Giuộc", "Huyện Mộc Hóa"));
        tinhPhuongXaData.put("Nam Định", Arrays.asList("Thành phố Nam Định", "Huyện Ý Yên", "Huyện Nam Trực", "Huyện Giao Thủy", "Huyện Vũ Quang"));
        tinhPhuongXaData.put("Nghệ An", Arrays.asList("Thành phố Vinh", "Thành phố Cửa Lò", "Huyện Quỳnh Lưu", "Huyện Con Cuông", "Huyện Quế Phong"));
        tinhPhuongXaData.put("Ninh Bình", Arrays.asList("Thành phố Ninh Bình", "Huyện Nho Quan", "Huyện Gia Viễn", "Huyện Hoa Lư", "Huyện Kim Sơn"));
        tinhPhuongXaData.put("Ninh Thuận", Arrays.asList("Thành phố Phan Rang - Tháp Chàm", "Huyện Thuận Bắc", "Huyện Thuận Nam", "Huyện Ninh Phước", "Huyện Ninh Sơn"));
        tinhPhuongXaData.put("Phú Thọ", Arrays.asList("Thành phố Việt Trì", "Huyện Phú Lương", "Huyện Cẩm Khê", "Huyện Thanh Sơn", "Huyện Hạ Hòa"));
        tinhPhuongXaData.put("Phú Yên", Arrays.asList("Thành phố Tuy Hòa", "Huyện Sông Cầu", "Huyện Đông Hòa", "Huyện Tây Hòa", "Huyện Phú Hòa"));
        tinhPhuongXaData.put("Quảng Bình", Arrays.asList("Thành phố Đông Hới", "Huyện Bố Trạch", "Huyện Quảng Trạch", "Huyện Lệ Thủy", "Huyện Minh Hóa"));
        tinhPhuongXaData.put("Quảng Nam", Arrays.asList("Thành phố Hội An", "Thành phố Đà Nẵng", "Huyện Duy Xuyên", "Huyện Thăng Bình", "Huyện Phú Ninh"));
        tinhPhuongXaData.put("Quảng Ngãi", Arrays.asList("Thành phố Quảng Ngãi", "Huyện Bình Sơn", "Huyện Tư Nghĩa", "Huyện Sơn Tịnh", "Huyện Sơn Hà"));
        tinhPhuongXaData.put("Quảng Ninh", Arrays.asList("Thành phố Hạ Long", "Thành phố Cẩm Phả", "Huyện Hải Hà", "Huyện Giang Thầu", "Huyện Bình Liêu"));
        tinhPhuongXaData.put("Quảng Trị", Arrays.asList("Thành phố Đông Hà", "Thị xã Quảng Trị", "Huyện Vĩnh Linh", "Huyện Gio Linh", "Huyện Con Cỏ"));
        tinhPhuongXaData.put("Sóc Trăng", Arrays.asList("Thành phố Sóc Trăng", "Huyện Mỹ Tú", "Huyện Kế Sách", "Huyện Thạnh Trị", "Huyện Vĩnh Chấn"));
        tinhPhuongXaData.put("Sơn La", Arrays.asList("Thành phố Sơn La", "Huyện Quỳnh Nhai", "Huyện Thuận Châu", "Huyện Mộc Châu", "Huyện Sông Mã"));
        tinhPhuongXaData.put("Tây Ninh", Arrays.asList("Thành phố Tây Ninh", "Huyện Châu Thành", "Huyện Trảng Bom", "Huyện Gò Dầu", "Huyện Dương Minh Châu"));
        tinhPhuongXaData.put("Thái Bình", Arrays.asList("Thành phố Thái Bình", "Huyện Thái Thụy", "Huyện Tiền Hải", "Huyện Quỳnh Phụ", "Huyện Hưng Hà"));
        tinhPhuongXaData.put("Thái Nguyên", Arrays.asList("Thành phố Thái Nguyên", "Huyện Đại Từ", "Huyện Phú Lương", "Huyện Võ Nhai", "Huyện Định Hóa"));
        tinhPhuongXaData.put("Thanh Hóa", Arrays.asList("Thành phố Thanh Hóa", "Huyện Bỉm Sơn", "Huyện Như Xuân", "Huyện Hậu Lộc", "Huyện Thạch Thất"));
        tinhPhuongXaData.put("Thừa Thiên Huế", Arrays.asList("Thành phố Huế", "Huyện Phú Vang", "Huyện A Lưới", "Huyện Phong Điền", "Huyện Quảng Điền"));
        tinhPhuongXaData.put("Tiền Giang", Arrays.asList("Thành phố Mỹ Tho", "Thị xã Gò Công", "Huyện Cái Bè", "Huyện Cái Lậy", "Huyện Chợ Gạo"));
        tinhPhuongXaData.put("Tuyên Quang", Arrays.asList("Thành phố Tuyên Quang", "Huyện Chiêm Hóa", "Huyện Sơn Dương", "Huyện Nà Hang", "Huyện Hàm Yên"));
        tinhPhuongXaData.put("Vĩnh Long", Arrays.asList("Thành phố Vĩnh Long", "Huyện Mang Thít", "Huyện Vĩnh Thuận", "Huyện Tam Bình", "Huyện Long Hồ"));
        tinhPhuongXaData.put("Vĩnh Phúc", Arrays.asList("Thành phố Vĩnh Yên", "Huyện Yên Lạc", "Huyện Sông Lô", "Huyện Tam Dương", "Huyện Tam Đảo"));
        tinhPhuongXaData.put("Yên Bái", Arrays.asList("Thành phố Yên Bái", "Huyện Lục Yên", "Huyện Văn Chấn", "Huyện Mù Căng Chải", "Huyện Trấn Yên"));

        for (Entry<String, List<String>> entry : tinhPhuongXaData.entrySet()) {
            String tinhName = entry.getKey();
            List<String> phuongXaNames = entry.getValue();

            // Tạo tỉnh
            Tinh tinh = new Tinh();
            tinh.setMa(UUID.randomUUID().toString());
            tinh.setTenTinh(tinhName);
            tinh = tinhRepository.save(tinh);

            // Tạo phường xã cho tỉnh
            for (String phuongXaName : phuongXaNames) {
                PhuongXa phuongXa = new PhuongXa();
                phuongXa.setMa(UUID.randomUUID().toString());
                phuongXa.setTenPhuongXa(phuongXaName);
                phuongXa.setTinh(tinh);
                phuongXaRepository.save(phuongXa);
            }
        }

        System.out.println("✓ Dữ liệu tỉnh và phường xã đã được load thành công!");
    }

    private void initializeDonViData() {
        // Dữ liệu các đơn vị thường dùng trong lĩnh vực thực phẩm/nông sản
        Map<String, String> donViData = new LinkedHashMap<>();
        
        // Đơn vị khối lượng
        donViData.put("Kilogram", "kg");
        donViData.put("Gram", "g");
        donViData.put("Miligram", "mg");
        donViData.put("Tấn", "tấn");
        donViData.put("Yến", "yến");
        donViData.put("Tạ", "tạ");
        
        // Đơn vị thể tích
        donViData.put("Lít", "L");
        donViData.put("Mililít", "ml");
        donViData.put("Mét khối", "m³");
        donViData.put("Xentimét khối", "cm³");
        
        // Đơn vị đếm
        donViData.put("Cái", "cái");
        donViData.put("Chiếc", "chiếc");
        donViData.put("Quả", "quả");
        donViData.put("Trái", "trái");
        donViData.put("Hộp", "hộp");
        donViData.put("Gói", "gói");
        donViData.put("Túi", "túi");
        donViData.put("Chục", "chục");
        donViData.put("Trăm", "trăm");
        donViData.put("Đôi", "đôi");
        donViData.put("Bộ", "bộ");
        
        // Đơn vị đựng
        donViData.put("Thúng", "thúng");
        donViData.put("Giỏ", "giỏ");
        donViData.put("Sọt", "sọt");
        donViData.put("Rổ", "rổ");
        donViData.put("Bó", "bó");
        donViData.put("Bịch", "bịch");
        
        // Đơn vị diện tích (cho các loại cây trồng)
        donViData.put("Mét vuông", "m²");
        donViData.put("Héc ta", "ha");
        donViData.put("Sào", "sào");
        
        // Các đơn vị khác
        donViData.put("Lúa thóc", "thóc");
        donViData.put("Lúa tươi", "tươi");
        donViData.put("Lúa khô", "khô");
        donViData.put("Xô", "xô");
        donViData.put("Chậu", "chậu");
        donViData.put("Đĩa", "đĩa");
        donViData.put("Thìa", "thìa");
        donViData.put("Cốc", "cốc");
        donViData.put("Bầu", "bầu");

        for (Map.Entry<String, String> entry : donViData.entrySet()) {
            DonVi donVi = new DonVi();
            donVi.setMa(UUID.randomUUID().toString());
            donVi.setTenDonVi(entry.getKey());
            donVi.setKyHieu(entry.getValue());
            donViRepository.save(donVi);
        }

        System.out.println("✓ Dữ liệu đơn vị đã được load thành công!");
    }
}