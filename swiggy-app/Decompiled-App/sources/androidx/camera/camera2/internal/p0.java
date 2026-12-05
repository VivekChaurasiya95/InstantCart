package androidx.camera.camera2.internal;

import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;

/* JADX INFO: loaded from: classes3.dex */
public final class p0 implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f1160a;
    public boolean b = false;

    public p0(q qVar) {
        this.f1160a = qVar;
    }

    @Override // androidx.camera.camera2.internal.w0
    public final com.google.common.util.concurrent.j a(TotalCaptureResult totalCaptureResult) {
        Integer num;
        int iIntValue;
        androidx.camera.core.impl.utils.futures.m mVarC = androidx.camera.core.impl.utils.futures.k.c(Boolean.TRUE);
        if (totalCaptureResult != null && (num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)) != null && ((iIntValue = num.intValue()) == 1 || iIntValue == 2)) {
            in.swiggy.android.instamart_widgets.di.b.s("Camera2CapturePipeline", "TriggerAf? AF mode auto");
            Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
            if (num2 != null && num2.intValue() == 0) {
                in.swiggy.android.instamart_widgets.di.b.s("Camera2CapturePipeline", "Trigger AF");
                this.b = true;
                this.f1160a.f1173h.g(false);
            }
        }
        return mVarC;
    }

    @Override // androidx.camera.camera2.internal.w0
    public final boolean b() {
        return true;
    }

    @Override // androidx.camera.camera2.internal.w0
    public final void c() {
        if (this.b) {
            in.swiggy.android.instamart_widgets.di.b.s("Camera2CapturePipeline", "cancel TriggerAF");
            this.f1160a.f1173h.a(true, false);
        }
    }
}
