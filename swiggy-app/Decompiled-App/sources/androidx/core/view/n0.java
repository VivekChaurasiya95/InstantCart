package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class n0 implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k2 f9976a = null;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x f9977c;

    public n0(View view, x xVar) {
        this.b = view;
        this.f9977c = xVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        k2 k2VarH = k2.h(view, windowInsets);
        int i2 = Build.VERSION.SDK_INT;
        x xVar = this.f9977c;
        if (i2 < 30) {
            o0.a(windowInsets, this.b);
            if (k2VarH.equals(this.f9976a)) {
                return xVar.h(view, k2VarH).g();
            }
        }
        this.f9976a = k2VarH;
        k2 k2VarH2 = xVar.h(view, k2VarH);
        if (i2 >= 30) {
            return k2VarH2.g();
        }
        WeakHashMap weakHashMap = x0.f10008a;
        m0.c(view);
        return k2VarH2.g();
    }
}
