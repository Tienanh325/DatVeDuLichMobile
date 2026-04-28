package com.example.baitaplon;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.baitaplon.utils.UserManager;
import android.util.Patterns;
import android.text.TextUtils;
import com.example.baitaplon.models.User;

public class EditProfileActivity extends AppCompatActivity {

    private EditText edtFullName, edtEmail, edtPhone;
    private TextView avatarLarge;

    private User currentUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        currentUser = UserManager.getInstance(this).getUser();

        initViews();
        loadUserData();

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        findViewById(R.id.btnSaveProfile).setOnClickListener(v -> saveProfile());
    }

    private void initViews() {
        edtFullName = findViewById(R.id.edtFullName);
        edtEmail = findViewById(R.id.edtEmail);
        edtPhone = findViewById(R.id.edtPhone);
        avatarLarge = findViewById(R.id.profileAvatarLarge);
    }

    private void loadUserData() {
        if (currentUser != null) {
            edtFullName.setText(currentUser.getName());
            edtEmail.setText(currentUser.getEmail());
            edtPhone.setText(currentUser.getPhone());
            if (currentUser.getName() != null && !currentUser.getName().isEmpty()) {
                avatarLarge.setText(currentUser.getName().substring(0, 1).toUpperCase());
            }
        }
    }

    private void saveProfile() {
        String name = edtFullName.getText().toString().trim();
        String email = edtEmail.getText().toString().trim();
        String phone = edtPhone.getText().toString().trim();

        // 1. Kiểm tra trống
        if (TextUtils.isEmpty(name)) {
            edtFullName.setError("Vui lòng nhập họ tên");
            edtFullName.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(email)) {
            edtEmail.setError("Vui lòng nhập email");
            edtEmail.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(phone)) {
            edtPhone.setError("Vui lòng nhập số điện thoại");
            edtPhone.requestFocus();
            return;
        }

        // 2. Kiểm tra định dạng Email
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            edtEmail.setError("Email không đúng định dạng");
            edtEmail.requestFocus();
            return;
        }

        // 3. Kiểm tra định dạng số điện thoại (Việt Nam cơ bản)
        if (!phone.matches("(84|0[3|5|7|8|9])+([0-9]{8})\\b") && !phone.matches("\\+84 [0-9]{9}")) {
             edtPhone.setError("Số điện thoại không hợp lệ");
             edtPhone.requestFocus();
             return;
        }

        // 4. Lưu dữ liệu
        currentUser.setName(name);
        currentUser.setEmail(email);
        currentUser.setPhone(phone);
        
        UserManager.getInstance(this).saveUser(currentUser);

        Toast.makeText(this, "Đã lưu thông tin thay đổi thành công", Toast.LENGTH_LONG).show();
        
        // Trả về kết quả để các màn hình khác cập nhật (nếu cần)
        setResult(RESULT_OK);
        finish();
    }
}
