package fatec.sp.gov.videoplayer;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnVideo1 = findViewById(R.id.btnVideo1);
        Button btnVideo2 = findViewById(R.id.btnVideo2);
        Button btnVideo3 = findViewById(R.id.btnVideo3);

        // Atualizado para os nomes dos arquivos que você colocou na pasta raw: videoa, videob e videoc
        btnVideo1.setOnClickListener(v -> playLocalVideo(R.raw.videoa));
        btnVideo2.setOnClickListener(v -> playLocalVideo(R.raw.videob));
        btnVideo3.setOnClickListener(v -> playLocalVideo(R.raw.videoc));
    }

    private void playLocalVideo(int resId) {
        Intent intent = new Intent(this, VideoActivity.class);
        intent.putExtra("VIDEO_RES_ID", resId);
        startActivity(intent);
    }
}