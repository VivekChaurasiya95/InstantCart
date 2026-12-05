package androidx.camera.camera2.internal;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.core.CameraControl$OperationCanceledException;
import androidx.lifecycle.MutableLiveData;

/* JADX INFO: loaded from: classes3.dex */
public final class p2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f1162a;
    public final MutableLiveData b = new MutableLiveData(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f1163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.camera.core.impl.utils.executor.k f1164d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1165e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.concurrent.futures.j f1166f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1167g;

    public p2(q qVar, androidx.camera.camera2.internal.compat.l lVar, androidx.camera.core.impl.utils.executor.k kVar) {
        this.f1162a = qVar;
        this.f1164d = kVar;
        this.f1163c = in.swiggy.android.instamart_widgets.di.a.s(new n0(lVar));
        qVar.m(new p() { // from class: androidx.camera.camera2.internal.o2
            @Override // androidx.camera.camera2.internal.p
            public final boolean a(TotalCaptureResult totalCaptureResult) {
                p2 p2Var = this.f1159a;
                if (p2Var.f1166f != null) {
                    Integer num = (Integer) totalCaptureResult.getRequest().get(CaptureRequest.FLASH_MODE);
                    if ((num != null && num.intValue() == 2) == p2Var.f1167g) {
                        p2Var.f1166f.b(null);
                        p2Var.f1166f = null;
                    }
                }
                return false;
            }
        });
    }

    public static void b(MutableLiveData mutableLiveData, Integer num) {
        if (in.swiggy.android.nux.fragments.b.R()) {
            mutableLiveData.setValue(num);
        } else {
            mutableLiveData.postValue(num);
        }
    }

    public final void a(androidx.concurrent.futures.j jVar, boolean z) {
        if (!this.f1163c) {
            if (jVar != null) {
                jVar.d(new IllegalStateException("No flash unit"));
                return;
            }
            return;
        }
        boolean z2 = this.f1165e;
        MutableLiveData mutableLiveData = this.b;
        if (!z2) {
            b(mutableLiveData, 0);
            if (jVar != null) {
                jVar.d(new CameraControl$OperationCanceledException("Camera is not active."));
                return;
            }
            return;
        }
        this.f1167g = z;
        this.f1162a.o(z);
        b(mutableLiveData, Integer.valueOf(z ? 1 : 0));
        androidx.concurrent.futures.j jVar2 = this.f1166f;
        if (jVar2 != null) {
            jVar2.d(new CameraControl$OperationCanceledException("There is a new enableTorch being set"));
        }
        this.f1166f = jVar;
    }
}
