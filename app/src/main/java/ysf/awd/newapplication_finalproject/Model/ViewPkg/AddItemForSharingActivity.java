package ysf.awd.newapplication_finalproject.Model.ViewPkg;

import android.Manifest;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

import ysf.awd.newapplication_finalproject.R;

// تعريف كلاس النشاط الخاص بإضافة عنصر للمشاركة
public class AddItemForSharingActivity extends AppCompatActivity {

    // تعريف حقول إدخال اسم ووصف العنصر
    private TextInputEditText etItemName, etItemDescription;
    // تعريف القائمة المنسدلة للتصنيفات
    private Spinner spinnerItemCategory;
    private Button btnShareItem;
    private Button btnCancelItem;
    private Button btnCapturePhoto;
    private ImageView imgItemPhoto;
    private static final int CAMERA_REQUEST = 100;
    private static final int CAMERA_PERMISSION_CODE = 101;
    private Bitmap capturedPhoto = null;


    /**
     * دالة onCreate تُنفذ عند إنشاء النشاط، تقوم بتفعيل وضع EdgeToEdge،
     * ربط عناصر الواجهة، إعداد القائمة المنسدلة للتصنيفات، وتفعيل مستمعي النقر للأزرار.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_item_for_sharing);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etItemName = findViewById(R.id.etItemName);
        etItemDescription = findViewById(R.id.etItemDescription);
        spinnerItemCategory = findViewById(R.id.spinnerItemCategory);
        btnShareItem = findViewById(R.id.btnShareItem);
        btnCancelItem = findViewById(R.id.btnCancelItem);
        btnCapturePhoto = findViewById(R.id.btnCapturePhoto);
        imgItemPhoto = findViewById(R.id.imgItemPhoto);


        // Setup Category Spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item,
                new String[]{"Household Items", "Electronics", "Garden & Tools", "Books", "Kids Toys", "Other"});
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerItemCategory.setAdapter(adapter);

        btnShareItem.setOnClickListener(v -> shareItem());
        btnCancelItem.setOnClickListener(v -> finish());

        View.OnClickListener cameraClickListener = v -> {
            // فحص إذا كان إذن الكاميرا ممنوحاً مسبقاً
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                    != PackageManager.PERMISSION_GRANTED) {
                // طلب الإذن من المستخدم
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.CAMERA}, CAMERA_PERMISSION_CODE);
            } else {
                // الإذن موجود، افتح الكاميرا مباشرة
                openCamera();
            }
        };

        btnCapturePhoto.setOnClickListener(cameraClickListener);
        imgItemPhoto.setOnClickListener(cameraClickListener);
}
    /**
     * دالة shareItem تقوم بالتحقق من صحة المدخلات (اسم العنصر ووصفه)
     * وإظهار رسالة تأكيد نجاح المشاركة ثم إغلاق الشاشة.
     */
    private void shareItem() {
        boolean si = true;
        String itemName = "";
        if (etItemName.getText() != null) {
            itemName = etItemName.getText().toString().trim();
        }

        String itemDesc = "";
        if (etItemDescription.getText() != null) {
            itemDesc = etItemDescription.getText().toString().trim();
        }

        String category = "";
        if (spinnerItemCategory.getSelectedItem() != null) {
            category = spinnerItemCategory.getSelectedItem().toString();
        }

        if (TextUtils.isEmpty(itemName)) {
            etItemName.setError("Please enter item name");
            etItemName.requestFocus();
            si = false;
            return;
        }

        if (TextUtils.isEmpty(itemDesc)) {
            etItemDescription.setError("Please enter item description");
            etItemDescription.requestFocus();
            si = false;
            return;
        }
        if (si == true) {
            // استدعاء الدالة وتمرير المتغيرات إليها
            showYesNoDialog(itemName, category);

    }

    }

    public void showYesNoDialog(String itemName, String category) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Share Item");
        builder.setMessage("Are you sure you want to share '" + itemName + "'?");

        builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                Intent intent = new Intent(AddItemForSharingActivity.this, AddItemForSharingActivity.class);
                startActivity(intent);
                Toast.makeText(AddItemForSharingActivity.this, "Item '" + itemName + "' shared successfully in " + category, Toast.LENGTH_LONG).show();
                finish();
            }

        });

        builder.setNegativeButton("No", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                Toast.makeText(AddItemForSharingActivity.this, "Action cancelled", Toast.LENGTH_SHORT).show();
            }
        });

        // هذا السطر ضروري لإظهار النافذة على الشاشة
        AlertDialog dialog = builder.create(); // بناء شباك الحوار - ديالوغ
        dialog.show(); // عرض الشباك
    }


    // دالة تشغيل تطبيق الكاميرا
    private void openCamera() {
        Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        startActivityForResult(cameraIntent, CAMERA_REQUEST);
    }


    // دالة جاهزة في أندرويد تستقبل رد المستخدم على طلب الإذن (سماح أو رفض)
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        // تنفيذ السلوك الافتراضي للدالة في النظام أولاً
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        // التأكد أن هذا الرد يخص طلب إذن الكاميرا وليس إذناً آخر
        if (requestCode == CAMERA_PERMISSION_CODE) {
            // التأكد أن النتيجة غير فارغة وأن المستخدم ضغط على "سماح" (Allow)
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // فتح الكاميرا مباشرة لأن الإذن تم منحه
                openCamera();
                // في حال قام المستخدم بالضغط على "رفض" (Deny)
            } else {
                // عرض رسالة قصيرة توضح أن إذن الكاميرا مطلوب لالتقاط الصورة
                Toast.makeText(this, "Camera permission is required to take a photo", Toast.LENGTH_SHORT).show();
            }
        }
    }

    // 6. استقبال الصورة وعرضها داخل الـ ImageView
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == CAMERA_REQUEST && resultCode == RESULT_OK && data != null && data.getExtras() != null) {
            capturedPhoto = (Bitmap) data.getExtras().get("data");
            imgItemPhoto.setImageBitmap(capturedPhoto);
            imgItemPhoto.setVisibility(View.VISIBLE); // لإظهار الصورة
        }
    }

}

