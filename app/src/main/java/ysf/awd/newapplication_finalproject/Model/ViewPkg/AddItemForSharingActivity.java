package ysf.awd.newapplication_finalproject.Model.ViewPkg;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

import ysf.awd.newapplication_finalproject.R;

public class AddItemForSharingActivity extends AppCompatActivity {

    private TextInputEditText etItemName, etItemDescription;
    private Spinner spinnerItemCategory;
    private Button btnShareItem, btnCancelItem;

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
        String itemName = etItemName.getText() != null ? etItemName.getText().toString().trim() : "";
        String itemDesc = etItemDescription.getText() != null ? etItemDescription.getText().toString().trim() : "";
        String category = spinnerItemCategory.getSelectedItem() != null ? spinnerItemCategory.getSelectedItem().toString() : "";

        if (TextUtils.isEmpty(itemName)) {
            etItemName.setError("Please enter item name");
            etItemName.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(itemDesc)) {
            etItemDescription.setError("Please enter item description");
            etItemDescription.requestFocus();
            return;
        }

        Toast.makeText(this, "Item '" + itemName + "' shared successfully in " + category, Toast.LENGTH_LONG).show();
        finish();
    }
}
