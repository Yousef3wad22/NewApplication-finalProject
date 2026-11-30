package ysf.awd.newapplication_finalproject.Model.ViewPkg;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import ysf.awd.newapplication_finalproject.Model.AppDataBase;
import ysf.awd.newapplication_finalproject.Model.Model.MyUserTable.MyUser;
import ysf.awd.newapplication_finalproject.Model.viewmodel.UserViewModel;
import ysf.awd.newapplication_finalproject.R;

public class RegisterActivity extends AppCompatActivity {
    private EditText etFullName;
    private EditText etEmail;
    private EditText etPhone;
    private EditText etPassword;
    private Button btnRegister;

    private UserViewModel userViewModel;

//    public static boolean isValidEmail(String email){
//        if (TextUtils.isEmpty(email)){
//            return false;
//        }
//        return Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches();
//
//    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);
        userViewModel=new ViewModelProvider(this).get(UserViewModel.class);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etFullName = findViewById(R.id.etFullName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        etPassword = findViewById(R.id.etPassword);
        btnRegister = findViewById(R.id.btnRegister);


        btnRegister.setOnClickListener(v -> saveUser());
    }


     //تقوم بتجميع النصوص التي أدخلها المستعمل في حقول الشاشة مع حذف المسافات الزائدة من البداية والنهاية باستخدام .trim():
    private void saveUser() {
        String fullName = etFullName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
//,تفحص هل يوجد أي حقل فارغ. إذا كان هناك حقل فارغ، تُظهر رسالة تنبيه للمستعمل (Toast) وتوقف تنفيذ العملية (return):
        if (fullName.isEmpty() || email.isEmpty() || phone.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }
        boolean isValid=true;
        // فحص البريد الإلكتروني
        if (TextUtils.isEmpty(email)) {
            etEmail.setError("الرجاء إدخال البريد الإلكتروني");
            etEmail.requestFocus();
            isValid = false;
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("صيغة البريد الإلكتروني غير صحيحة");
            etEmail.requestFocus();
            isValid = false;
        } else {
            etEmail.setError(null);
        }
        // فحص كلمة المرور
        if (TextUtils.isEmpty(password)) {
            etPassword.setError("الرجاء إدخال كلمة المرور");
            etPassword.requestFocus();
            isValid = false;
        } else if (password.length() < 6) {
            etPassword.setError("كلمة المرور يجب أن تتكون من 6 خانات على الأقل");
            etPassword.requestFocus();
            isValid = false;
        } else {
            etPassword.setError(null);
        }



//نشئ كائناً جديداً من فئة MyUser وتُدخل فيه البيانات التي قرأتها من الشاشة:
        MyUser myUser = new MyUser();
        myUser.setFullName(fullName);
        myUser.setEmail(email);
        myUser.setPhone(phone);
        myUser.setPassw(password);


        userViewModel.registerUser(myUser);
        if (isValid==true) {
            //تظهر رسالة للمستعمل تؤكد نجاح عملية التسجيل، ثم تُغلق شاشة التسجيل وتعود للشاشة السابقة عبر الدالة finish():
            Toast.makeText(this, "User registered successfully", Toast.LENGTH_SHORT).show();
            finish();
        }
    }




    }
