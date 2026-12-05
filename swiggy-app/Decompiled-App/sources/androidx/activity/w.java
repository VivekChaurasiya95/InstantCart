package androidx.activity;

import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public class w extends com.bumptech.glide.d {
    @Override // com.bumptech.glide.d
    public void A0(@NotNull o0 o0Var, @NotNull o0 o0Var2, @NotNull Window window, @NotNull View view, boolean z, boolean z2) {
        com.facebook.appevents.cloudbridge.c m2Var;
        o0Var.getClass();
        o0Var2.getClass();
        window.getClass();
        view.getClass();
        com.facebook.appevents.c.b0(window, false);
        window.setStatusBarColor(z ? o0Var.b : o0Var.f179a);
        window.setNavigationBarColor(z2 ? o0Var2.b : o0Var2.f179a);
        androidx.appcompat.app.v vVar = new androidx.appcompat.app.v(view);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 35) {
            m2Var = new o2(window, vVar);
        } else if (i2 >= 30) {
            m2Var = new n2(window, vVar);
        } else {
            m2Var = i2 >= 26 ? new m2(window, vVar) : new l2(window, vVar);
        }
        m2Var.Z(!z);
        m2Var.Y(!z2);
    }
}
