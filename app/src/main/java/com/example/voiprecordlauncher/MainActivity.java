package com.example.voiprecordlauncher;

import android.app.Activity;
import android.os.Bundle;

import android.view.View;


import android.widget.Button;
import android.widget.Toast;

import java.io.DataOutputStream;

public class MainActivity extends Activity {

    private Button button;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);
        button = (Button) findViewById(R.id.button);
        button.setOnClickListener(v -> {
            if(disableSELinux()) {
                Toast.makeText(MainActivity.this, "启动成功", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(MainActivity.this, "启动失败", Toast.LENGTH_SHORT).show();
            }
        });

    }
    public static boolean disableSELinux() {
        Process process = null;
        try {
            // 获取 root shell
            process = Runtime.getRuntime().exec("su");
            DataOutputStream os = new DataOutputStream(process.getOutputStream());

            // 执行 setenforce 0
            os.writeBytes("setenforce 0\n");
            os.flush();

            // 退出 su
            os.writeBytes("exit\n");
            os.flush();

            process.waitFor();
            return process.exitValue() == 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            if (process != null) {
                process.destroy();
            }
        }
    }
}