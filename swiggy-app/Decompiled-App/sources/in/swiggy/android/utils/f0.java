package in.swiggy.android.utils;

import android.os.Build;
import android.view.View;
import androidx.activity.m0;
import androidx.camera.camera2.internal.s0;
import androidx.core.view.o0;
import androidx.core.view.p2;
import androidx.core.view.x0;
import dagger.android.support.DaggerAppCompatActivity;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes7.dex */
public abstract class f0 {
    public static final void a(View view, View view2, int i2) {
        view.getClass();
        view2.getClass();
        s0 s0Var = new s0(view2, i2, 3);
        WeakHashMap weakHashMap = x0.f10008a;
        o0.m(view, s0Var);
    }

    public static final void b(DaggerAppCompatActivity daggerAppCompatActivity, boolean z) {
        androidx.activity.u.a(daggerAppCompatActivity, z ? new androidx.activity.o0(0, 0, 2, new m0(1)) : new androidx.activity.o0(0, 0, 1, new m0(false)), z ? new androidx.activity.o0(0, 0, 2, new m0(1)) : new androidx.activity.o0(0, 0, 1, new m0(false)));
        if (Build.VERSION.SDK_INT >= 29) {
            daggerAppCompatActivity.getWindow().setNavigationBarContrastEnforced(false);
        }
        p2 p2VarH = x0.h(daggerAppCompatActivity.getWindow().getDecorView());
        if (p2VarH != null) {
            boolean z2 = !z;
            p2VarH.a(z2);
            p2VarH.f9986a.Y(z2);
        }
    }
}
