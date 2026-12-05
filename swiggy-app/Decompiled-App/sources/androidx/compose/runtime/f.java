package androidx.compose.runtime;

import android.content.pm.ShortcutManager;
import android.view.autofill.AutofillValue;
import android.view.contentcapture.ContentCaptureSession;
import android.window.SplashScreenView;
import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements h, j2, androidx.databinding.e, androidx.transition.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6519a;

    public /* synthetic */ f(int i2) {
        this.f6519a = i2;
    }

    public static /* bridge */ /* synthetic */ ShortcutManager b(Object obj) {
        return (ShortcutManager) obj;
    }

    public static /* bridge */ /* synthetic */ AutofillValue c(Object obj) {
        return (AutofillValue) obj;
    }

    public static /* bridge */ /* synthetic */ ContentCaptureSession d(Object obj) {
        return (ContentCaptureSession) obj;
    }

    public static /* bridge */ /* synthetic */ SplashScreenView f(Object obj) {
        return (SplashScreenView) obj;
    }

    public static /* synthetic */ void h(String str, int i2, int i3, Object obj) {
        throw new IllegalStateException(str + i2 + obj + i3);
    }

    public static /* synthetic */ void i(String str, int i2, Object obj) {
        throw new IllegalArgumentException(str + i2 + obj);
    }

    public static /* synthetic */ void j(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3 + obj4);
    }

    public static /* bridge */ /* synthetic */ boolean k(Object obj) {
        return obj instanceof SplashScreenView;
    }

    public static /* bridge */ /* synthetic */ Class n() {
        return ShortcutManager.class;
    }

    @Override // androidx.transition.u
    public void a(androidx.transition.t tVar, androidx.transition.v vVar) {
        switch (this.f6519a) {
            case 23:
                tVar.b(vVar);
                break;
            case 24:
                tVar.c(vVar);
                break;
            case 25:
                tVar.g(vVar);
                break;
            case 26:
                tVar.a();
                break;
            default:
                tVar.d();
                break;
        }
    }

    @Override // androidx.compose.runtime.h
    public void cancel() {
    }

    @Override // androidx.compose.runtime.j2
    public boolean e() {
        return false;
    }

    @Override // androidx.databinding.e
    public androidx.databinding.d0 m(androidx.databinding.z zVar, int i2, ReferenceQueue referenceQueue) {
        referenceQueue.getClass();
        return new androidx.databinding.a0(zVar, i2, referenceQueue).f10112c;
    }
}
