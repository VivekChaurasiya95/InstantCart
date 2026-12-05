package androidx.camera.camera2.internal;

import android.graphics.PointF;
import android.graphics.Rect;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import android.os.Build;
import android.util.Log;
import android.util.Rational;
import androidx.camera.camera2.internal.compat.quirk.AfRegionFlipHorizontallyQuirk;
import androidx.camera.core.CameraControl$OperationCanceledException;
import androidx.camera.core.impl.Config$OptionPriority;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes3.dex */
public final class a2 {
    public static final MeteringRectangle[] u = new MeteringRectangle[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f919a;
    public final androidx.camera.core.impl.utils.executor.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.camera.core.impl.utils.executor.d f920c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.gms.auth.api.signin.internal.h f923f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ScheduledFuture f926i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ScheduledFuture f927j;
    public MeteringRectangle[] o;
    public MeteringRectangle[] p;
    public MeteringRectangle[] q;
    public androidx.concurrent.futures.j r;
    public boolean s;
    public x1 t;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f921d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Rational f922e = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f924g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Integer f925h = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f928k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f929l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f930m = 1;
    public y1 n = null;

    public a2(q qVar, androidx.camera.core.impl.utils.executor.d dVar, androidx.camera.core.impl.utils.executor.k kVar, androidx.camera.core.impl.f1 f1Var) {
        MeteringRectangle[] meteringRectangleArr = u;
        this.o = meteringRectangleArr;
        this.p = meteringRectangleArr;
        this.q = meteringRectangleArr;
        this.r = null;
        this.s = false;
        this.t = null;
        this.f919a = qVar;
        this.b = kVar;
        this.f920c = dVar;
        this.f923f = new com.google.android.gms.auth.api.signin.internal.h(f1Var, 6);
    }

    public final void a(boolean z, boolean z2) {
        if (this.f921d) {
            d1 d1Var = new d1();
            d1Var.f1048c = true;
            d1Var.f1047a = this.f930m;
            androidx.camera.core.impl.v0 v0VarJ = androidx.camera.core.impl.v0.j();
            if (z) {
                v0VarJ.r(androidx.camera.camera2.impl.b.q0(CaptureRequest.CONTROL_AF_TRIGGER), 2);
            }
            if (z2) {
                v0VarJ.r(androidx.camera.camera2.impl.b.q0(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER), 2);
            }
            d1Var.c(new androidx.camera.camera2.impl.b(androidx.camera.core.impl.a1.b(v0VarJ), 7));
            this.f919a.w(Collections.singletonList(d1Var.d()));
        }
    }

    public final void b() {
        q qVar = this.f919a;
        ((HashSet) qVar.b.b).remove(null);
        ((HashSet) qVar.b.b).remove(this.n);
        androidx.concurrent.futures.j jVar = this.r;
        if (jVar != null) {
            jVar.d(new CameraControl$OperationCanceledException("Cancelled by cancelFocusAndMetering()"));
            this.r = null;
        }
        ScheduledFuture scheduledFuture = this.f926i;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f926i = null;
        }
        ScheduledFuture scheduledFuture2 = this.f927j;
        if (scheduledFuture2 != null) {
            scheduledFuture2.cancel(true);
            this.f927j = null;
        }
        if (this.o.length > 0) {
            a(true, false);
        }
        MeteringRectangle[] meteringRectangleArr = u;
        this.o = meteringRectangleArr;
        this.p = meteringRectangleArr;
        this.q = meteringRectangleArr;
        this.f924g = false;
        qVar.x();
    }

    public final com.google.common.util.concurrent.j c(boolean z) {
        int i2 = Build.VERSION.SDK_INT;
        androidx.camera.core.impl.utils.futures.m mVar = androidx.camera.core.impl.utils.futures.m.f1593c;
        if (i2 < 28) {
            Log.d("FocusMeteringControl", "CONTROL_AE_MODE_ON_EXTERNAL_FLASH is not supported in API " + i2);
            return mVar;
        }
        if (q.q(this.f919a.f1170e, 5) != 5) {
            Log.d("FocusMeteringControl", "CONTROL_AE_MODE_ON_EXTERNAL_FLASH is not supported in this device");
            return mVar;
        }
        Log.d("FocusMeteringControl", "enableExternalFlashAeMode: CONTROL_AE_MODE_ON_EXTERNAL_FLASH supported");
        androidx.concurrent.futures.j jVar = new androidx.concurrent.futures.j();
        jVar.f8881c = new androidx.concurrent.futures.o();
        androidx.concurrent.futures.m mVar2 = new androidx.concurrent.futures.m(jVar);
        jVar.b = mVar2;
        jVar.f8880a = l.class;
        try {
            this.b.execute(new w1(this, z, jVar, 0));
            jVar.f8880a = "enableExternalFlashAeMode";
            return mVar2;
        } catch (Exception e2) {
            mVar2.a(e2);
            return mVar2;
        }
    }

    public final List d(List list, int i2, Rational rational, Rect rect, int i3) {
        if (list.isEmpty() || i2 == 0) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        Rational rational2 = new Rational(rect.width(), rect.height());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            androidx.camera.core.c1 c1Var = (androidx.camera.core.c1) it.next();
            if (arrayList.size() == i2) {
                break;
            }
            float f2 = c1Var.f1314a;
            if (f2 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f2 <= 1.0f) {
                float f3 = c1Var.b;
                if (f3 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f3 <= 1.0f) {
                    Rational rational3 = c1Var.f1315c;
                    if (rational3 == null) {
                        rational3 = rational;
                    }
                    PointF pointF = (i3 == 1 && ((androidx.camera.core.impl.f1) this.f923f.b).a(AfRegionFlipHorizontallyQuirk.class)) ? new PointF(1.0f - f2, f3) : new PointF(f2, f3);
                    if (!rational3.equals(rational2)) {
                        if (rational3.compareTo(rational2) > 0) {
                            float fDoubleValue = (float) (rational3.doubleValue() / rational2.doubleValue());
                            pointF.y = (1.0f / fDoubleValue) * (((float) ((((double) fDoubleValue) - 1.0d) / 2.0d)) + pointF.y);
                        } else {
                            float fDoubleValue2 = (float) (rational2.doubleValue() / rational3.doubleValue());
                            pointF.x = (1.0f / fDoubleValue2) * (((float) ((((double) fDoubleValue2) - 1.0d) / 2.0d)) + pointF.x);
                        }
                    }
                    int iWidth = (int) ((pointF.x * rect.width()) + rect.left);
                    int iHeight = (int) ((pointF.y * rect.height()) + rect.top);
                    int iWidth2 = ((int) (rect.width() * 0.15f)) / 2;
                    int iHeight2 = ((int) (0.15f * rect.height())) / 2;
                    Rect rect2 = new Rect(iWidth - iWidth2, iHeight - iHeight2, iWidth + iWidth2, iHeight + iHeight2);
                    rect2.left = Math.min(Math.max(rect2.left, rect.left), rect.right);
                    rect2.right = Math.min(Math.max(rect2.right, rect.left), rect.right);
                    rect2.top = Math.min(Math.max(rect2.top, rect.top), rect.bottom);
                    rect2.bottom = Math.min(Math.max(rect2.bottom, rect.top), rect.bottom);
                    MeteringRectangle meteringRectangle = new MeteringRectangle(rect2, 1000);
                    if (meteringRectangle.getWidth() != 0 && meteringRectangle.getHeight() != 0) {
                        arrayList.add(meteringRectangle);
                    }
                }
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final androidx.concurrent.futures.m e() {
        androidx.concurrent.futures.j jVar = new androidx.concurrent.futures.j();
        jVar.f8881c = new androidx.concurrent.futures.o();
        androidx.concurrent.futures.m mVar = new androidx.concurrent.futures.m(jVar);
        jVar.b = mVar;
        jVar.f8880a = l.class;
        try {
            this.b.execute(new k(8, this, jVar));
            jVar.f8880a = "triggerAePrecapture";
            return mVar;
        } catch (Exception e2) {
            mVar.a(e2);
            return mVar;
        }
    }

    public final void f(androidx.concurrent.futures.j jVar) {
        in.swiggy.android.instamart_widgets.di.b.s("FocusMeteringControl", "triggerAePrecapture");
        if (!this.f921d) {
            jVar.d(new CameraControl$OperationCanceledException("Camera is not active."));
            return;
        }
        d1 d1Var = new d1();
        d1Var.f1047a = this.f930m;
        d1Var.f1048c = true;
        androidx.camera.core.impl.v0 v0VarJ = androidx.camera.core.impl.v0.j();
        v0VarJ.r(androidx.camera.camera2.impl.b.q0(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER), 1);
        d1Var.c(new androidx.camera.camera2.impl.b(androidx.camera.core.impl.a1.b(v0VarJ), 7));
        d1Var.b(new u0(jVar, 1));
        this.f919a.w(Collections.singletonList(d1Var.d()));
    }

    public final void g(boolean z) {
        if (this.f921d) {
            d1 d1Var = new d1();
            d1Var.f1047a = this.f930m;
            d1Var.f1048c = true;
            androidx.camera.core.impl.v0 v0VarJ = androidx.camera.core.impl.v0.j();
            v0VarJ.r(androidx.camera.camera2.impl.b.q0(CaptureRequest.CONTROL_AF_TRIGGER), 1);
            if (z) {
                CaptureRequest.Key key = CaptureRequest.CONTROL_AE_MODE;
                Integer numValueOf = Integer.valueOf(q.q(this.f919a.f1170e, 1));
                v0VarJ.p(androidx.camera.camera2.impl.b.q0(key), Config$OptionPriority.HIGH_PRIORITY_REQUIRED, numValueOf);
            }
            d1Var.c(new androidx.camera.camera2.impl.b(androidx.camera.core.impl.a1.b(v0VarJ), 7));
            d1Var.b(new z1(0));
            this.f919a.w(Collections.singletonList(d1Var.d()));
        }
    }
}
