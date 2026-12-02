package ysf.awd.newapplication_finalproject.Model.ViewPkg;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import ysf.awd.newapplication_finalproject.Model.AppDataBase;
import ysf.awd.newapplication_finalproject.Model.Model.MySubjectTable.MySubject;
import ysf.awd.newapplication_finalproject.Model.Model.MySubjectTable.MySubjectQuery;
import ysf.awd.newapplication_finalproject.R;

public class MainActivity extends AppCompatActivity {
    private Button btnAddTaskScreen;
    private Spinner spnrOperations;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        //بناء قاعدة بيانات وارجاع مؤشر عليها1
        AppDataBase db = AppDataBase.getDB(getApplicationContext());
        //2 مؤشر لكائن عمليات  لجدول
        MySubjectQuery subjectQuery = db.getMySubjectQuery();
        //3  بناء كائن من نوع الجدول وتحديد قيم الصفات
        MySubject s1 = new MySubject();
        s1.setTitle("Math");
        MySubject s2 = new MySubject();
        s2.title = "Computers";
        //4 اضافة كائن للجدول
        subjectQuery.insert(s1);
        subjectQuery.insert(s2);
        setContentView(R.layout.activity_main);
        // 3 بناء الوسيط وتحديد واجهة تنسيق لمعطى واحد
        ArrayAdapter<String> adapter=new ArrayAdapter <>(getApplicationContext(),
                android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        // 4 data source مصدر معطيات (ممكن ان يكون قائمة من قاعدة بيانات مثلا)
        String[]ar={"قسمة","جمع","طرح","ضرب"};
        // 5 تحديد المعطيات للوسيط
        adapter.addAll(ar);
        // 6 ربط الكائن المرئي بالوسيط
        spnrOperations.setAdapter(adapter);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;

        });
        spnrOperations= findViewById(R.id.spnrOperations);
        btnAddTaskScreen = findViewById(R.id.btnAddTaskScreen);

        spnrOperations.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                // جلب النص الخاص بالعنصر الذي تم اختياره من القائمة
                String selectedOperation = parent.getItemAtPosition(position).toString();

                // عرض رسالة Toast تحتوي على العملية التي تم اختيارها
                Toast.makeText(MainActivity.this, selectedOperation, Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // يمكن تركها فارغة أو كتابة كود في حال لم يتم اختيار أي عنصر
            }
        });


    }
        public void onClick(View view) {
            Intent i = new Intent(MainActivity.this, AddTaskActivity.class);
            startActivity(i);
        }
        public void onClickR(View view) {
            Intent i = new Intent(MainActivity.this, RegisterActivity.class);
            startActivity(i);
        }
    }

