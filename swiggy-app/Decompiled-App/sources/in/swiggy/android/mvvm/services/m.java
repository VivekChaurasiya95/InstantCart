package in.swiggy.android.mvvm.services;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;

/* JADX INFO: loaded from: classes.dex */
public interface m extends h {
    void C(Intent intent, int i2);

    void G0(int i2, String str);

    void I0();

    default void L0() {
    }

    AppCompatActivity a0();

    void c(String str);

    void f(int i2);

    void g0(int i2);

    void g1(int i2);

    Activity getActivity();

    FragmentManager getSupportFragmentManager();

    View i0();

    void l1();

    void q0(Intent intent);

    void startActivity(Intent intent);
}
