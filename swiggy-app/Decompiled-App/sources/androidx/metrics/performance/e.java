package androidx.metrics.performance;

import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.camera.camera2.internal.f2;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.payment.services.eligibility.a f10921a;
    public final g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f10923d;

    public e(Window window, in.swiggy.android.payment.services.eligibility.a aVar) {
        this.f10921a = aVar;
        View viewPeekDecorView = window.peekDecorView();
        if (viewPeekDecorView == null) {
            defpackage.e.f("window.peekDecorView() is null: JankStats can only be created with a Window that has a non-null DecorView");
            throw null;
        }
        View rootView = viewPeekDecorView.getRootView();
        Object tag = rootView.getTag(l.metricsStateHolder);
        if (tag == null) {
            tag = new j();
            rootView.setTag(l.metricsStateHolder, tag);
        }
        j jVar = (j) tag;
        if (jVar.f10936a == null) {
            f2 f2Var = new f2();
            f2Var.f1067a = new ArrayList();
            f2Var.b = new ArrayList();
            f2Var.f1068c = new ArrayList();
            f2Var.f1069d = new ArrayList();
            f2Var.f1070e = new ArrayList();
            f2Var.f1071f = new ArrayList();
            jVar.f10936a = f2Var;
        }
        int i2 = Build.VERSION.SDK_INT;
        g iVar = i2 >= 31 ? new i(this, viewPeekDecorView, window) : i2 >= 26 ? new h(this, viewPeekDecorView, window) : new g(this, viewPeekDecorView, window);
        this.b = iVar;
        iVar.f10929e.getDecorView().post(new androidx.camera.camera2.interop.a(true, (Object) iVar, (int) (1 == true ? 1 : 0)));
        this.f10922c = true;
        this.f10923d = 2.0f;
    }
}
