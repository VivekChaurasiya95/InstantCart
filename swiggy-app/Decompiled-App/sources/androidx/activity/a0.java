package androidx.activity;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends z {
    @Override // androidx.activity.y, androidx.activity.w, com.bumptech.glide.d
    public void A0(@NotNull o0 o0Var, @NotNull o0 o0Var2, @NotNull Window window, @NotNull View view, boolean z, boolean z2) {
        com.facebook.appevents.cloudbridge.c m2Var;
        o0Var.getClass();
        o0Var2.getClass();
        window.getClass();
        view.getClass();
        com.facebook.appevents.c.b0(window, false);
        WindowManager.LayoutParams attributes = window.getAttributes();
        if ((attributes.flags & 256) != 0 || attributes.width != -2 || attributes.height != -2) {
            window.setStatusBarColor(0);
            window.setNavigationBarColor(0);
            int iA = o0Var.a(z);
            int iA2 = o0Var2.a(z2);
            ViewGroup viewGroup = (ViewGroup) view;
            viewGroup.addView(new androidx.core.view.insets.d(viewGroup.getContext(), kotlin.collections.a0.j(new androidx.core.view.insets.a(2, iA), new androidx.core.view.insets.a(1, iA2), new androidx.core.view.insets.a(4, iA2), new androidx.core.view.insets.a(8, iA2))));
        }
        window.setNavigationBarContrastEnforced(o0Var2.f180c == 0);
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
