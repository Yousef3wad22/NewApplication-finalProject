package ysf.awd.newapplication_finalproject.Model.ViewPkg;

import android.content.DialogInterface;
import android.content.Intent;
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
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

import ysf.awd.newapplication_finalproject.R;

public class AddItemForSharingActivity extends AppCompatActivity {

    private TextInputEditText etItemName, etItemDescription;
    private Spinner spinnerItemCategory;
    private Button btnShareItem;
    private Button btnCancelItem;
    private Button btnCapturePhoto;
    private ImageView imgItemPhoto;
    private ActivityResultLauncher<Intent> cameraLauncher;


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
        imgItemPhoto = findViewById(R.id.imgItemPhoto);


        // Setup Category Spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item,
                new String[]{"Household Items", "Electronics", "Garden & Tools", "Books", "Kids Toys", "Other"});
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerItemCategory.setAdapter(adapter);

        btnShareItem.setOnClickListener(v -> shareItem());
        btnCancelItem.setOnClickListener(v -> finish());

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
}
