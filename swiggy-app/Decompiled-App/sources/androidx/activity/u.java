package androidx.activity;

import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.Window;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f223a = Color.argb(230, 255, 255, 255);
    public static final int b = Color.argb(128, 27, 27, 27);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static com.bumptech.glide.d f224c;

    public static final void a(ComponentActivity componentActivity, o0 o0Var, o0 o0Var2) {
        componentActivity.getClass();
        View decorView = componentActivity.getWindow().getDecorView();
        decorView.getClass();
        Function1 function1 = o0Var.f181d;
        Resources resources = decorView.getResources();
        resources.getClass();
        boolean zBooleanValue = ((Boolean) function1.invoke(resources)).booleanValue();
        Function1 function2 = o0Var2.f181d;
        Resources resources2 = decorView.getResources();
        resources2.getClass();
        boolean zBooleanValue2 = ((Boolean) function2.invoke(resources2)).booleanValue();
        com.bumptech.glide.d wVar = f224c;
        if (wVar == null) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 35) {
                wVar = new a0();
            } else if (i2 >= 30) {
                wVar = new z();
            } else if (i2 >= 29) {
                wVar = new y();
            } else if (i2 >= 28) {
                wVar = new x();
            } else {
                wVar = i2 >= 26 ? new w() : new v();
            }
            f224c = wVar;
        }
        com.bumptech.glide.d dVar = wVar;
        Window window = componentActivity.getWindow();
        window.getClass();
        dVar.A0(o0Var, o0Var2, window, decorView, zBooleanValue, zBooleanValue2);
        Window window2 = componentActivity.getWindow();
        window2.getClass();
        dVar.t(window2);
    }

    public static void b(ComponentActivity componentActivity) {
        a(componentActivity, new o0(0, 0, 0, new n0(0)), new o0(f223a, b, 0, new n0(0)));
    }
}
