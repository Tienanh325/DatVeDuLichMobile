package com.example.baitaplon;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import com.example.baitaplon.utils.UserManager;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class LoginActivity extends AppCompatActivity {

    private boolean isLoginMode = true;
    private TextView tvTitle, tvSwitchMode;
    private TextInputLayout tilAccount, tilPassword, tilConfirmPassword, tilFullName, tilPhone;
    private TextInputEditText etAccount, etPassword, etConfirmPassword, etFullName, etPhone;
    private Button btnSubmit;
    private com.example.baitaplon.database.DatabaseHelper dbHelper;
    private final ExecutorService executorService = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Check login status first
        UserManager userManager = UserManager.getInstance(this);
        if (userManager.isLoggedIn()) {
            com.example.baitaplon.models.User user = userManager.getUser();
            if (user != null && user.isAdmin()) {
                startActivity(new Intent(this, AdminDashboardActivity.class));
            } else {
                startActivity(new Intent(this, MainActivity.class));
            }
            finish();
            return;
        }

        setContentView(R.layout.activity_login);

        dbHelper = com.example.baitaplon.database.DatabaseHelper.getInstance(this);

        tvTitle = findViewById(R.id.tvTitle);
        tvSwitchMode = findViewById(R.id.tvSwitchMode);
        tilAccount = findViewById(R.id.tilAccount);
        tilPassword = findViewById(R.id.tilPassword);
        tilConfirmPassword = findViewById(R.id.tilConfirmPassword);
        tilFullName = findViewById(R.id.tilFullName);
        tilPhone = findViewById(R.id.tilPhone);

        etAccount = findViewById(R.id.etAccount);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        etFullName = findViewById(R.id.etFullName);
        etPhone = findViewById(R.id.etPhone);
        btnSubmit = findViewById(R.id.btnSubmit);

        tvSwitchMode.setOnClickListener(v -> {
            isLoginMode = !isLoginMode;
            updateUI();
        });

        btnSubmit.setOnClickListener(v -> handleLogin());
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executorService.shutdown();
    }

    private void updateUI() {
        if (isLoginMode) {
            tvTitle.setText(R.string.login_welcome);
            btnSubmit.setText(R.string.login_button);
            tvSwitchMode.setText(R.string.login_no_account);
            tilAccount.setHint("Số điện thoại hoặc Email");
            tilPassword.setHint(getString(R.string.login_password_hint));
            tilConfirmPassword.setVisibility(View.GONE);
            tilFullName.setVisibility(View.GONE);
            tilPhone.setVisibility(View.GONE);
        } else {
            tvTitle.setText(R.string.register_button);
            btnSubmit.setText(R.string.register_button);
            tvSwitchMode.setText(R.string.login_have_account);
            tilAccount.setHint("Email");
            tilPassword.setHint("Mật khẩu");
            tilConfirmPassword.setVisibility(View.VISIBLE);
            tilFullName.setVisibility(View.VISIBLE);
            tilPhone.setVisibility(View.VISIBLE);
        }
    }

    private void handleLogin() {
        if (isLoginMode) {
            String account = etAccount.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (account.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
                return;
            }

            // Kiểm tra tài khoản Admin mặc định
            if (account.equalsIgnoreCase("Admin@gmail.com") && password.equals("Admin123")) {
                com.example.baitaplon.models.User adminUser = new com.example.baitaplon.models.User();
                adminUser.setId("admin_001");
                adminUser.setName("Quản trị viên");
                adminUser.setEmail("Admin@gmail.com");
                adminUser.setPhone("0000000000");
                adminUser.setRole("admin");
                adminUser.setMemberLevel("Admin");
                
                com.example.baitaplon.utils.UserManager.getInstance(this).saveUser(adminUser);

                Toast.makeText(this, "Đăng nhập Admin thành công", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(this, AdminDashboardActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
                return;
            }

            executorService.execute(() -> {
                android.database.Cursor cursor = dbHelper.getUserByAccount(account, password);
                if (cursor != null && cursor.moveToFirst()) {
                    // Get user data from database
                    int idIdx = cursor.getColumnIndex(com.example.baitaplon.database.DatabaseHelper.COLUMN_ID);
                    int nameIdx = cursor.getColumnIndex(com.example.baitaplon.database.DatabaseHelper.COLUMN_USER_NAME);
                    int emailIdx = cursor.getColumnIndex(com.example.baitaplon.database.DatabaseHelper.COLUMN_USER_EMAIL);
                    int phoneIdx = cursor.getColumnIndex(com.example.baitaplon.database.DatabaseHelper.COLUMN_USER_PHONE);
                    int roleIdx = cursor.getColumnIndex(com.example.baitaplon.database.DatabaseHelper.COLUMN_USER_ROLE);

                    String id = idIdx != -1 ? cursor.getString(idIdx) : "";
                    String name = nameIdx != -1 ? cursor.getString(nameIdx) : "";
                    String email = emailIdx != -1 ? cursor.getString(emailIdx) : "";
                    String phone = phoneIdx != -1 ? cursor.getString(phoneIdx) : "";
                    String role = roleIdx != -1 ? cursor.getString(roleIdx) : "user";
                    cursor.close();

                    // Save to UserManager
                    com.example.baitaplon.models.User user = new com.example.baitaplon.models.User();
                    user.setId(id);
                    user.setName(name);
                    user.setEmail(email);
                    user.setPhone(phone);
                    user.setRole(role);
                    user.setMemberLevel("Bronze");
                    
                    runOnUiThread(() -> {
                        com.example.baitaplon.utils.UserManager.getInstance(this).saveUser(user);

                        Toast.makeText(this, "Đăng nhập thành công", Toast.LENGTH_SHORT).show();
                        if (user.isAdmin()) {
                            startActivity(new Intent(this, AdminDashboardActivity.class));
                        } else {
                            startActivity(new Intent(this, MainActivity.class));
                        }
                        finish();
                    });
                } else {
                    if (cursor != null) cursor.close();
                    runOnUiThread(() -> Toast.makeText(this, "Sai tài khoản hoặc mật khẩu", Toast.LENGTH_SHORT).show());
                }
            });
        } else {
            // Registration mode logic
            String fullName = etFullName.getText().toString().trim();
            String email = etAccount.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            String confirmPassword = etConfirmPassword.getText().toString().trim();

            if (fullName.isEmpty() || email.isEmpty() || phone.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Vui lòng điền đầy đủ thông tin", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!password.equals(confirmPassword)) {
                etConfirmPassword.setError("Mật khẩu không khớp");
                return;
            }

            executorService.execute(() -> {
                if (dbHelper.checkEmailExists(email)) {
                    runOnUiThread(() -> etAccount.setError("Email đã được sử dụng"));
                    return;
                }
                if (dbHelper.checkPhoneExists(phone)) {
                    runOnUiThread(() -> etPhone.setError("Số điện thoại đã được sử dụng"));
                    return;
                }

                long id = dbHelper.registerUser(fullName, email, phone, password);
                runOnUiThread(() -> {
                    if (id > 0) {
                        Toast.makeText(this, "Đăng ký thành công! Vui lòng đăng nhập", Toast.LENGTH_SHORT).show();
                        isLoginMode = true;
                        updateUI();
                    } else {
                        Toast.makeText(this, "Đăng ký thất bại hoặc tài khoản đã tồn tại", Toast.LENGTH_SHORT).show();
                    }
                });
            });
        }
    }
}