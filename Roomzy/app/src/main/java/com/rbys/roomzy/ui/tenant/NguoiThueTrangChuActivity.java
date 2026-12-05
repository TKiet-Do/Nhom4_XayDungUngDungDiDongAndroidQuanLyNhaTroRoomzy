package com.rbys.roomzy.ui.tenant;

import com.rbys.roomzy.R;
import com.rbys.roomzy.ui.BaseActivity;
import com.rbys.roomzy.model.*;
import com.rbys.roomzy.data.*;
import com.rbys.roomzy.util.AppFormatUtils;
import com.rbys.roomzy.util.SessionManager;
import com.rbys.roomzy.ui.auth.HoSoCaNhanActivity;
import com.rbys.roomzy.ui.manager.ChiTietHoaDonActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

import java.text.DecimalFormat;
import java.util.List;
import java.util.Locale;

public class NguoiThueTrangChuActivity extends BaseActivity {

    private TextView tvWelcomeTenant, tvRoomInfo, tvRoomStatus;
    private TextView tvLandlordName, tvLandlordPhone;
    private MaterialButton btnCallLandlord, btnSmsLandlord;
    private MaterialCardView cardLatestInvoice, cardRoomDetails, cardRecentFeedback, cardNewInvoiceNotification, cardRegisterRoom;
    private View cardMenuTenantContract, cardMenuTenantInvoices, cardMenuSendFeedback, cardMenuTenantServices;
    private TextView tvPaymentHistoryLink;
    private BottomNavigationView bottomNavTenant;

    private TextView tvLatestInvoiceStatus, tvLatestInvoiceMonth, tvLatestInvoiceTotal, tvLatestInvoiceDetail;
    private MaterialButton btnViewInvoiceDetail;

    private TextView tvRoomRent, tvDepositAmount, tvRoomAreaCapacity, tvContractPeriod, tvRoomAmenities;
    private TextView tvRecentFeedbackStatus, tvRecentFeedbackTitle, tvRecentFeedbackDate;
    private TextView tvServiceRates;
    private ImageButton btnProfile, btnNotification;

    private SessionManager sessionManager;
    private KhachThueDataSource khachThueDataSource;
    private HopDongDataSource hopDongDataSource;
    private PhongTroDataSource phongTroDataSource;
    private DichVuDataSource dichVuDataSource;
    private HoaDonDataSource hoaDonDataSource;
    private PhanHoiDataSource phanHoiDataSource;
    private TaiKhoanDataSource taiKhoanDataSource;

    private int userId;
    private KhachThue currentTenant;
    private HopDong activeContract;
    private PhongTro currentRoom;
    private HoaDon latestInvoice;
    private String landlordPhoneNumber = "";
    private final DecimalFormat formatter = new DecimalFormat("#,###");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nguoi_thue_trang_chu);

        sessionManager = new SessionManager(this);
        userId = sessionManager.getUserId();

        khachThueDataSource = new KhachThueDataSource(this);
        hopDongDataSource = new HopDongDataSource(this);
        phongTroDataSource = new PhongTroDataSource(this);
        dichVuDataSource = new DichVuDataSource(this);
        hoaDonDataSource = new HoaDonDataSource(this);
        phanHoiDataSource = new PhanHoiDataSource(this);
        taiKhoanDataSource = new TaiKhoanDataSource(this);

        initViews();
        setupListeners();
        setupBottomNav();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (bottomNavTenant != null) {
            bottomNavTenant.setSelectedItemId(R.id.nav_tenant_home);
        }
        loadTenantData();
    }

    private void initViews() {
        tvWelcomeTenant = findViewById(R.id.tvWelcomeTenant);
        tvRoomInfo = findViewById(R.id.tvRoomInfo);
        tvRoomStatus = findViewById(R.id.tvRoomStatus);
        tvLandlordName = findViewById(R.id.tvLandlordName);
        tvLandlordPhone = findViewById(R.id.tvLandlordPhone);
        btnCallLandlord = findViewById(R.id.btnCallLandlord);
        btnSmsLandlord = findViewById(R.id.btnSmsLandlord);
        tvPaymentHistoryLink = findViewById(R.id.tvPaymentHistoryLink);
        bottomNavTenant = findViewById(R.id.bottomNavTenant);

        cardLatestInvoice = findViewById(R.id.cardLatestInvoice);
        cardRoomDetails = findViewById(R.id.cardRoomDetails);
        cardRecentFeedback = findViewById(R.id.cardRecentFeedback);
        cardNewInvoiceNotification = findViewById(R.id.cardNewInvoiceNotification);
        cardRegisterRoom = findViewById(R.id.cardRegisterRoom);

        cardMenuTenantContract = findViewById(R.id.cardMenuTenantContract);
        cardMenuTenantInvoices = findViewById(R.id.cardMenuTenantInvoices);
        cardMenuSendFeedback = findViewById(R.id.cardMenuSendFeedback);
        cardMenuTenantServices = findViewById(R.id.cardMenuTenantServices);

        tvLatestInvoiceStatus = findViewById(R.id.tvLatestInvoiceStatus);
        tvLatestInvoiceMonth = findViewById(R.id.tvLatestInvoiceMonth);
        tvLatestInvoiceTotal = findViewById(R.id.tvLatestInvoiceTotal);
        tvLatestInvoiceDetail = findViewById(R.id.tvLatestInvoiceDetail);
        btnViewInvoiceDetail = findViewById(R.id.btnViewInvoiceDetail);

        tvRoomRent = findViewById(R.id.tvRoomRent);
        tvDepositAmount = findViewById(R.id.tvDepositAmount);
        tvRoomAreaCapacity = findViewById(R.id.tvRoomAreaCapacity);
        tvContractPeriod = findViewById(R.id.tvContractPeriod);
        tvRoomAmenities = findViewById(R.id.tvRoomAmenities);

        tvRecentFeedbackStatus = findViewById(R.id.tvRecentFeedbackStatus);
        tvRecentFeedbackTitle = findViewById(R.id.tvRecentFeedbackTitle);
        tvRecentFeedbackDate = findViewById(R.id.tvRecentFeedbackDate);

        tvServiceRates = findViewById(R.id.tvServiceRates);
        btnProfile = findViewById(R.id.btnProfile);
        btnNotification = findViewById(R.id.btnNotification);

        tvWelcomeTenant.setText("Xin chào, " + sessionManager.getFullName());
    }

    private void loadTenantData() {
        currentTenant = khachThueDataSource.layTheoIdTaiKhoan(userId);
        if (currentTenant == null) {
            String phone = sessionManager.getPhone();
            if (phone != null && !phone.isEmpty()) {
                currentTenant = khachThueDataSource.layTheoSoDienThoai(phone);
                if (currentTenant != null) {
                    khachThueDataSource.lienKetTaiKhoan(currentTenant.getId(), userId);
                }
            }
        }

        if (currentTenant == null) {
            KhachThue newKt = new KhachThue();
            newKt.setIdTaiKhoan(userId);
            String fullName = sessionManager.getFullName();
            newKt.setHoVaTen(fullName != null && !fullName.isEmpty() ? fullName : "Khách thuê");
            String phone = sessionManager.getPhone();
            newKt.setSoDienThoai(phone != null && !phone.isEmpty() ? phone : "0900000000");
            newKt.setSoCccd("079" + String.format(Locale.getDefault(), "%09d", userId));
            newKt.setQueQuan("Chưa cập nhật");
            newKt.setNgaySinh("2000-01-01");
            long newId = khachThueDataSource.them(newKt);
            if (newId > 0) {
                newKt.setId((int) newId);
                currentTenant = newKt;
            }
        }

        if (currentTenant != null) {
            loadRecentFeedback(currentTenant.getId());

            activeContract = hopDongDataSource.layTheoKhachThue(currentTenant.getId());
            // Chỉ dùng hợp đồng HIEU_LUC, không fallback sang hợp đồng đã thanh lý

            if (activeContract != null) {
                if (cardRegisterRoom != null) cardRegisterRoom.setVisibility(View.GONE);
                tvRoomInfo.setText(activeContract.getTenPhong());
                if (cardRoomDetails != null) cardRoomDetails.setVisibility(View.VISIBLE);

                currentRoom = phongTroDataSource.layTheoId(activeContract.getIdPhong());
                if (currentRoom != null) {
                    tvRoomRent.setText(AppFormatUtils.formatCurrency(currentRoom.getGiaThueGoc()) + "/tháng");
                    tvDepositAmount.setText(AppFormatUtils.formatCurrency(activeContract.getTienDatCoc()));
                    tvRoomAreaCapacity.setText(currentRoom.getDienTich() + " m² • Tối đa " + currentRoom.getSucChuaToiDa() + " người");
                    tvContractPeriod.setText(AppFormatUtils.formatDateRange(activeContract.getNgayBatDau(), activeContract.getNgayKetThuc()));
                    String note = currentRoom.getGhiChu();
                    tvRoomAmenities.setText("Tiện nghi: " + (note != null && !note.isEmpty() ? note : "Đang cập nhật"));

                    if (tvRoomStatus != null) {
                        String status = currentRoom.getTrangThai();
                        if ("DANG_THUE".equals(status)) {
                            tvRoomStatus.setText("● Đang thuê");
                            tvRoomStatus.setTextColor(getColor(R.color.status_green_text));
                            tvRoomStatus.setBackgroundResource(R.drawable.bg_status_green);
                        } else if ("SUA_CHUA".equals(status)) {
                            tvRoomStatus.setText("● Đang sửa chữa");
                            tvRoomStatus.setTextColor(getColor(R.color.status_orange_text));
                            tvRoomStatus.setBackgroundResource(R.drawable.bg_status_orange);
                        } else {
                            tvRoomStatus.setText("● Còn trống");
                            tvRoomStatus.setTextColor(getColor(R.color.status_green_text));
                            tvRoomStatus.setBackgroundResource(R.drawable.bg_status_green);
                        }
                    }

                    TaiKhoan landlord = taiKhoanDataSource.layTheoId(currentRoom.getIdQuanLy());
                    if (landlord != null) {
                        tvLandlordName.setText("Chủ trọ: " + landlord.getHoTen());
                        tvLandlordPhone.setText("SĐT: " + landlord.getSoDienThoai());
                        landlordPhoneNumber = landlord.getSoDienThoai();
                    }

                    loadServices(currentRoom.getIdQuanLy());
                }

                loadLatestInvoice(activeContract.getId());
            } else {
                tvRoomInfo.setText("Hiện chưa có hợp đồng thuê phòng hiệu lực");
                if (cardRegisterRoom != null) cardRegisterRoom.setVisibility(View.VISIBLE);
                if (cardLatestInvoice != null) cardLatestInvoice.setVisibility(View.GONE);
                if (cardRoomDetails != null) cardRoomDetails.setVisibility(View.GONE);
            }
        } else {
            tvRoomInfo.setText("Hồ sơ khách thuê đang được quản lý cập nhật");
            if (cardRegisterRoom != null) cardRegisterRoom.setVisibility(View.GONE);
            if (cardLatestInvoice != null) cardLatestInvoice.setVisibility(View.GONE);
            if (cardRoomDetails != null) cardRoomDetails.setVisibility(View.GONE);
        }
    }

    private void loadServices(int managerId) {
        List<DichVu> services = dichVuDataSource.layTatCa(managerId);
        if (services != null && !services.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < services.size(); i++) {
                DichVu dv = services.get(i);
                if (dv == null) continue;
                sb.append("• ").append(dv.getTenDichVu() != null ? dv.getTenDichVu() : "").append(": ")
                  .append(AppFormatUtils.formatCurrency(dv.getDonGia())).append(" / ")
                  .append(dv.getDonViTinh() != null ? dv.getDonViTinh() : "");
                if (i < services.size() - 1) sb.append("\n");
            }
            if (tvServiceRates != null) tvServiceRates.setText(sb.toString());
        }
    }

    private void loadLatestInvoice(int contractId) {
        List<HoaDon> invoices = hoaDonDataSource.layTheoHopDong(contractId);
        if (invoices != null && !invoices.isEmpty()) {
            latestInvoice = invoices.get(0);
            if (cardLatestInvoice != null) cardLatestInvoice.setVisibility(View.VISIBLE);
            boolean isUnpaid = latestInvoice != null && !"DA_THU".equals(latestInvoice.getTrangThaiThanhToan());
            if (cardNewInvoiceNotification != null) cardNewInvoiceNotification.setVisibility(isUnpaid ? View.VISIBLE : View.GONE);
            if (tvLatestInvoiceMonth != null && latestInvoice != null) {
                tvLatestInvoiceMonth.setText("Kỳ cước: " + AppFormatUtils.formatMonth(latestInvoice.getThangNam()));
            }
            if (tvLatestInvoiceTotal != null && latestInvoice != null) {
                tvLatestInvoiceTotal.setText(AppFormatUtils.formatCurrency(latestInvoice.getTongTien()));
            }

            double elecUsage = 0;
            double waterUsage = 0;
            if (latestInvoice != null) {
                List<ChiTietHoaDon> details = hoaDonDataSource.layChiTiet(latestInvoice.getId());
                if (details != null) {
                    for (ChiTietHoaDon ct : details) {
                        if (ct == null) continue;
                        if (ct.getDonViTinh() != null && ct.getDonViTinh().equalsIgnoreCase("kWh")) {
                            elecUsage = ct.getSoLuong();
                        } else if (ct.getDonViTinh() != null && ct.getDonViTinh().toLowerCase().contains("khối")) {
                            waterUsage = ct.getSoLuong();
                        }
                    }
                }
            }
            if (tvLatestInvoiceDetail != null) {
                tvLatestInvoiceDetail.setText("Điện: " + (long) elecUsage + " kWh • Nước: " + (long) waterUsage + " m³");
            }

            if (tvLatestInvoiceStatus != null && latestInvoice != null) {
                if ("DA_THU".equals(latestInvoice.getTrangThaiThanhToan())) {
                    tvLatestInvoiceStatus.setText("ĐÃ THANH TOÁN");
                    tvLatestInvoiceStatus.setTextColor(getColor(R.color.status_green_text));
                    tvLatestInvoiceStatus.setBackgroundResource(R.drawable.bg_status_green);
                } else {
                    tvLatestInvoiceStatus.setText("CHƯA THANH TOÁN");
                    tvLatestInvoiceStatus.setTextColor(getColor(R.color.status_orange_text));
                    tvLatestInvoiceStatus.setBackgroundResource(R.drawable.bg_status_orange);
                }
            }
        } else {
            if (cardLatestInvoice != null) cardLatestInvoice.setVisibility(View.GONE);
        }
    }

    private void loadRecentFeedback(int tenantId) {
        List<PhanHoi> feedbacks = phanHoiDataSource.layTheoKhachThue(tenantId);
        if (feedbacks != null && !feedbacks.isEmpty()) {
            PhanHoi recent = feedbacks.get(0);
            if (recent != null) {
                if (cardRecentFeedback != null) cardRecentFeedback.setVisibility(View.VISIBLE);
                if (tvRecentFeedbackTitle != null) tvRecentFeedbackTitle.setText(recent.getTieuDe());
                if (tvRecentFeedbackDate != null) tvRecentFeedbackDate.setText("Ngày gửi: " + AppFormatUtils.formatDateTime(recent.getNgayGui()));

                String status = recent.getTrangThaiXuLy();
                if (tvRecentFeedbackStatus != null) {
                    if ("HOAN_TAT".equals(status)) {
                        tvRecentFeedbackStatus.setText("ĐÃ XỬ LÝ XONG");
                        tvRecentFeedbackStatus.setTextColor(getColor(R.color.status_green_text));
                        tvRecentFeedbackStatus.setBackgroundResource(R.drawable.bg_status_green);
                    } else if ("DANG_SUA".equals(status)) {
                        tvRecentFeedbackStatus.setText("ĐANG SỬA CHỮA");
                        tvRecentFeedbackStatus.setTextColor(getColor(R.color.status_blue_text));
                        tvRecentFeedbackStatus.setBackgroundResource(R.drawable.bg_status_blue);
                    } else {
                        tvRecentFeedbackStatus.setText("CHỜ TIẾP NHẬN");
                        tvRecentFeedbackStatus.setTextColor(getColor(R.color.status_orange_text));
                        tvRecentFeedbackStatus.setBackgroundResource(R.drawable.bg_status_orange);
                    }
                }
            }
        } else {
            if (cardRecentFeedback != null) cardRecentFeedback.setVisibility(View.GONE);
        }
    }

    private void setupListeners() {
        btnProfile.setOnClickListener(v -> {
            Intent intent = new Intent(this, HoSoCaNhanActivity.class);
            startActivity(intent);
        });

        if (btnCallLandlord != null) {
            btnCallLandlord.setOnClickListener(v -> {
                if (landlordPhoneNumber != null && !landlordPhoneNumber.isEmpty()) {
                    try {
                        Intent intent = new Intent(Intent.ACTION_DIAL);
                        intent.setData(Uri.parse("tel:" + landlordPhoneNumber));
                        startActivity(intent);
                    } catch (Exception e) {
                        Toast.makeText(this, "Không tìm thấy ứng dụng gọi điện trên thiết bị", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(this, "Chưa có số điện thoại của chủ trọ", Toast.LENGTH_SHORT).show();
                }
            });
        }

        if (btnSmsLandlord != null) {
            btnSmsLandlord.setOnClickListener(v -> {
                if (landlordPhoneNumber != null && !landlordPhoneNumber.isEmpty()) {
                    try {
                        Intent intent = new Intent(Intent.ACTION_SENDTO);
                        intent.setData(Uri.parse("smsto:" + landlordPhoneNumber));
                        startActivity(intent);
                    } catch (Exception e) {
                        Toast.makeText(this, "Không tìm thấy ứng dụng nhắn tin trên thiết bị", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(this, "Chưa có số điện thoại của chủ trọ", Toast.LENGTH_SHORT).show();
                }
            });
        }

        if (tvPaymentHistoryLink != null) {
            tvPaymentHistoryLink.setOnClickListener(v -> {
                Intent intent = new Intent(this, NguoiThueHoaDonActivity.class);
                if (activeContract != null) {
                    intent.putExtra("contract_id", activeContract.getId());
                }
                startActivity(intent);
            });
        }

        if (btnNotification != null) {
            btnNotification.setOnClickListener(v -> {
                if (latestInvoice != null) {
                    Intent intent = new Intent(this, ChiTietHoaDonActivity.class);
                    intent.putExtra("invoice_id", latestInvoice.getId());
                    startActivity(intent);
                } else {
                    Intent intent = new Intent(this, NguoiThueHoaDonActivity.class);
                    if (activeContract != null) {
                        intent.putExtra("contract_id", activeContract.getId());
                    }
                    startActivity(intent);
                }
            });
        }

        if (cardNewInvoiceNotification != null) {
            cardNewInvoiceNotification.setOnClickListener(v -> {
                if (latestInvoice != null) {
                    Intent intent = new Intent(this, ChiTietHoaDonActivity.class);
                    intent.putExtra("invoice_id", latestInvoice.getId());
                    startActivity(intent);
                } else {
                    Intent intent = new Intent(this, NguoiThueHoaDonActivity.class);
                    if (activeContract != null) {
                        intent.putExtra("contract_id", activeContract.getId());
                    }
                    startActivity(intent);
                }
            });
        }

        if (btnViewInvoiceDetail != null) {
            btnViewInvoiceDetail.setOnClickListener(v -> {
                if (latestInvoice != null) {
                    Intent intent = new Intent(this, ChiTietHoaDonActivity.class);
                    intent.putExtra("invoice_id", latestInvoice.getId());
                    startActivity(intent);
                } else {
                    Intent intent = new Intent(this, NguoiThueHoaDonActivity.class);
                    if (activeContract != null) {
                        intent.putExtra("contract_id", activeContract.getId());
                    }
                    startActivity(intent);
                }
            });
        }

        if (cardMenuTenantContract != null) {
            cardMenuTenantContract.setOnClickListener(v -> {
                Intent intent = new Intent(this, NguoiThueHopDongActivity.class);
                if (activeContract != null) {
                    intent.putExtra("contract_id", activeContract.getId());
                }
                startActivity(intent);
            });
        }

        if (cardMenuTenantInvoices != null) {
            cardMenuTenantInvoices.setOnClickListener(v -> {
                Intent intent = new Intent(this, NguoiThueHoaDonActivity.class);
                if (activeContract != null) {
                    intent.putExtra("contract_id", activeContract.getId());
                }
                startActivity(intent);
            });
        }

        if (cardRecentFeedback != null) {
            cardRecentFeedback.setOnClickListener(v -> {
                Intent intent = new Intent(this, GuiPhanHoiActivity.class);
                if (currentTenant != null) {
                    intent.putExtra("tenant_id", currentTenant.getId());
                }
                if (activeContract != null) {
                    intent.putExtra("room_id", activeContract.getIdPhong());
                }
                startActivity(intent);
            });
        }

        if (cardMenuSendFeedback != null) {
            cardMenuSendFeedback.setOnClickListener(v -> {
                Intent intent = new Intent(this, GuiPhanHoiActivity.class);
                if (currentTenant != null) {
                    intent.putExtra("tenant_id", currentTenant.getId());
                }
                if (activeContract != null) {
                    intent.putExtra("room_id", activeContract.getIdPhong());
                }
                startActivity(intent);
            });
        }

        if (cardMenuTenantServices != null) {
            cardMenuTenantServices.setOnClickListener(v -> {
                Intent intent = new Intent(this, NguoiThueDichVuActivity.class);
                startActivity(intent);
            });
        }

        if (cardRegisterRoom != null) {
            cardRegisterRoom.setOnClickListener(v -> {
                Intent intent = new Intent(this, DangKyThuePhongActivity.class);
                startActivity(intent);
            });
        }
    }

    private void setupBottomNav() {
        if (bottomNavTenant == null) return;
        bottomNavTenant.setSelectedItemId(R.id.nav_tenant_home);
        bottomNavTenant.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_tenant_home) {
                return true;
            } else if (itemId == R.id.nav_tenant_invoices) {
                Intent intent = new Intent(this, NguoiThueHoaDonActivity.class);
                if (activeContract != null) {
                    intent.putExtra("contract_id", activeContract.getId());
                }
                startActivity(intent);
                return true;
            } else if (itemId == R.id.nav_tenant_contract) {
                Intent intent = new Intent(this, NguoiThueHopDongActivity.class);
                if (activeContract != null) {
                    intent.putExtra("contract_id", activeContract.getId());
                }
                startActivity(intent);
                return true;
            } else if (itemId == R.id.nav_tenant_feedback) {
                Intent intent = new Intent(this, GuiPhanHoiActivity.class);
                if (currentTenant != null) {
                    intent.putExtra("tenant_id", currentTenant.getId());
                }
                if (activeContract != null) {
                    intent.putExtra("room_id", activeContract.getIdPhong());
                }
                startActivity(intent);
                return true;
            } else if (itemId == R.id.nav_tenant_profile) {
                Intent intent = new Intent(this, HoSoCaNhanActivity.class);
                startActivity(intent);
                return true;
            }
            return false;
        });
    }
}
