package edu.gatech.seclass.sdpencryptor;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText messageEdit;
    private EditText scaleEdit;
    private EditText shiftEdit;
    private TextView outputText;
    private Button encodeButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // apply window insets to root
        View root = findViewById(android.R.id.content);
        ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
            Insets sys = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(sys.left, sys.top, sys.right, sys.bottom);
            return insets;
        });

        messageEdit  = findViewById(R.id.messageTextID);
        scaleEdit    = findViewById(R.id.scaleInputID);
        shiftEdit    = findViewById(R.id.shiftInputID);
        outputText   = findViewById(R.id.encodedTextID);
        encodeButton = findViewById(R.id.encodeButtonID);

        encodeButton.setOnClickListener(v -> {
            messageEdit.setError(null);
            scaleEdit.setError(null);
            shiftEdit.setError(null);
            outputText.setText("");

            boolean hasError = false;
            String msg = messageEdit.getText().toString();

            if (msg.isEmpty() || !msg.matches(".*[A-Za-z0-9].*")) {
                messageEdit.setError("Invalid Message Text");
                hasError = true;
            }

            int scale = 0;
            try {
                scale = Integer.parseInt(scaleEdit.getText().toString());
                if (scale < 0 || scale >= 62 || gcd(scale, 62) != 1) {
                    scaleEdit.setError("Invalid Scale Input");
                    hasError = true;
                }
            } catch (NumberFormatException e) {
                scaleEdit.setError("Invalid Scale Input");
                hasError = true;
            }

            int shift = 0;
            try {
                shift = Integer.parseInt(shiftEdit.getText().toString());
                if (shift < 1 || shift >= 62) {
                    shiftEdit.setError("Invalid Shift Input");
                    hasError = true;
                }
            } catch (NumberFormatException e) {
                shiftEdit.setError("Invalid Shift Input");
                hasError = true;
            }

            if (hasError) {
                return;
            }

            StringBuilder sb = new StringBuilder();
            for (char c : msg.toCharArray()) {
                int x;
                if (c >= '0' && c <= '9') {
                    x = c - '0';
                } else if (c >= 'a' && c <= 'z') {
                    x = 10 + (c - 'a');
                } else if (c >= 'A' && c <= 'Z') {
                    x = 36 + (c - 'A');
                } else {
                    sb.append(c);
                    continue;
                }
                int e = (scale * x + shift) % 62;
                char encoded;
                if (e < 10) {
                    encoded = (char) ('0' + e);
                } else if (e < 36) {
                    encoded = (char) ('a' + (e - 10));
                } else {
                    encoded = (char) ('A' + (e - 36));
                }
                sb.append(encoded);
            }

            outputText.setText(sb.toString());
        });
    }

    private static int gcd(int a, int b) {
        while (b != 0) {
            int tmp = b;
            b = a % b;
            a = tmp;
        }
        return a;
    }
}