package androidx.compose.ui.autofill;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.graphics.Rect;
import android.os.Binder;
import android.os.Build;
import android.os.Process;
import android.view.View;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6878a;

    public /* synthetic */ t(Object obj) {
        this.f6878a = obj;
    }

    public void a() {
        ((AutofillManager) this.f6878a).commit();
    }

    public ApplicationInfo b(int i2, String str) {
        return ((Context) this.f6878a).getPackageManager().getApplicationInfo(str, i2);
    }

    public PackageInfo c(int i2, String str) {
        return ((Context) this.f6878a).getPackageManager().getPackageInfo(str, i2);
    }

    public boolean d() {
        String nameForUid;
        Context context = (Context) this.f6878a;
        if (Binder.getCallingUid() == Process.myUid()) {
            return com.google.android.gms.common.wrappers.b.b(context);
        }
        if (!kotlin.jvm.internal.m.H() || (nameForUid = context.getPackageManager().getNameForUid(Binder.getCallingUid())) == null) {
            return false;
        }
        return context.getPackageManager().isInstantApp(nameForUid);
    }

    public void e(androidx.compose.ui.platform.u uVar, int i2, AutofillValue autofillValue) {
        ((AutofillManager) this.f6878a).notifyValueChanged(uVar, i2, autofillValue);
    }

    public void f(androidx.compose.ui.platform.u uVar, int i2, Rect rect) {
        ((AutofillManager) this.f6878a).notifyViewEntered(uVar, i2, rect);
    }

    public void g(androidx.compose.ui.platform.u uVar, int i2) {
        ((AutofillManager) this.f6878a).notifyViewExited(uVar, i2);
    }

    public void h(View view, int i2, boolean z) {
        if (Build.VERSION.SDK_INT >= 27) {
            j.a(view, (AutofillManager) this.f6878a, i2, z);
        }
    }

    public void i(androidx.compose.ui.platform.u uVar, int i2, Rect rect) {
        ((AutofillManager) this.f6878a).requestAutofill(uVar, i2, rect);
    }

    public AutofillId j() {
        return androidx.compose.ui.graphics.a.e(this.f6878a);
    }
}
