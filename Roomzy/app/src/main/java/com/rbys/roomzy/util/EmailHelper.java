package com.rbys.roomzy.util;

import java.util.Properties;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import android.os.Handler;
import android.os.Looper;

public class EmailHelper {

    public static String SENDER_EMAIL = "2324802010254@student.tdmu.edu.vn";
    public static final String SENDER_APP_PASSWORD = "oxczjxtywlfxflry";

    private static final ExecutorService executor = Executors.newSingleThreadExecutor();
    private static final Handler mainHandler = new Handler(Looper.getMainLooper());

    public interface EmailCallback {
        void onSuccess();

        void onError(String errorMessage);
    }

    public static void sendOtpEmail(String recipientEmail, String otpCode, EmailCallback callback) {
        if (SENDER_EMAIL == null || SENDER_EMAIL.trim().isEmpty()) {
            callback.onError("Chưa cấu hình địa chỉ Gmail người gửi trong EmailHelper!");
            return;
        }

        executor.execute(() -> {
            try {
                Properties props = new Properties();
                props.put("mail.smtp.host", "smtp.gmail.com");
                props.put("mail.smtp.socketFactory.port", "465");
                props.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
                props.put("mail.smtp.auth", "true");
                props.put("mail.smtp.port", "465");

                Session session = Session.getInstance(props, new Authenticator() {
                    @Override
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(SENDER_EMAIL.trim(), SENDER_APP_PASSWORD.trim());
                    }
                });

                MimeMessage message = new MimeMessage(session);
                message.setFrom(new InternetAddress(SENDER_EMAIL.trim(), "Roomzy - Quản Lý Phòng Trọ"));
                message.setRecipient(Message.RecipientType.TO, new InternetAddress(recipientEmail.trim()));
                message.setSubject("Mã xác thực OTP khôi phục mật khẩu Roomzy", "UTF-8");

                String htmlContent = "<div style=\"font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; max-width: 520px; margin: 0 auto; padding: 28px; border: 1px solid #e2e8f0; border-radius: 16px; background-color: #ffffff;\">"
                        + "<div style=\"text-align: center; margin-bottom: 24px;\">"
                        + "<h2 style=\"color: #1976D2; margin: 0; font-size: 26px; font-weight: bold;\">Roomzy</h2>"
                        + "<p style=\"color: #64748b; font-size: 13px; margin: 6px 0 0 0;\">Hệ thống quản lý phòng trọ thông minh</p>"
                        + "</div>"
                        + "<div style=\"border-top: 1px solid #f1f5f9; padding-top: 20px;\">"
                        + "<p style=\"color: #334155; font-size: 15px; line-height: 1.6;\">Xin chào,</p>"
                        + "<p style=\"color: #334155; font-size: 15px; line-height: 1.6;\">Bạn vừa yêu cầu mã xác thực OTP để khôi phục mật khẩu tài khoản trên hệ thống Roomzy.</p>"
                        + "<div style=\"text-align: center; margin: 28px 0;\">"
                        + "<span style=\"display: inline-block; font-size: 34px; font-weight: bold; letter-spacing: 10px; color: #1976D2; background-color: #e0f2fe; padding: 14px 28px; border-radius: 10px; border: 2px dashed #0284c7;\">"
                        + otpCode + "</span>"
                        + "</div>"
                        + "<p style=\"color: #e11d48; font-size: 13px; margin-top: 16px;\">⏰ Mã xác thực có hiệu lực trong vòng <b>5 phút</b>. Vui lòng không tiết lộ mã này cho bất kỳ ai.</p>"
                        + "</div>"
                        + "<hr style=\"border: none; border-top: 1px solid #f1f5f9; margin: 24px 0 16px 0;\" />"
                        + "<p style=\"color: #94a3b8; font-size: 12px; text-align: center; margin: 0;\">Nếu bạn không gửi yêu cầu này, vui lòng bỏ qua email hoặc đổi mật khẩu để bảo vệ tài khoản.</p>"
                        + "</div>";

                message.setContent(htmlContent, "text/html; charset=UTF-8");

                Transport.send(message);

                mainHandler.post(callback::onSuccess);
            } catch (Exception e) {
                e.printStackTrace();
                String err = e.getMessage() != null ? e.getMessage() : e.toString();
                mainHandler.post(() -> callback.onError(err));
            }
        });
    }
}
