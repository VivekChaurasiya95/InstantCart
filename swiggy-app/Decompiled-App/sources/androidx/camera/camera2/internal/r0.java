package androidx.camera.camera2.internal;

import android.hardware.camera2.CaptureRequest;
import android.media.Image;
import android.media.ImageWriter;
import java.util.ArrayList;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r0 implements androidx.camera.core.impl.utils.futures.a, com.google.android.datatransport.runtime.synchronization.a, com.google.android.exoplayer2.util.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1191a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1193d;

    public /* synthetic */ r0(com.google.android.exoplayer2.n1 n1Var, com.google.android.exoplayer2.n1 n1Var2, int i2) {
        this.f1191a = 2;
        this.b = i2;
        this.f1192c = n1Var;
        this.f1193d = n1Var2;
    }

    @Override // androidx.camera.core.impl.utils.futures.a
    public com.google.common.util.concurrent.j apply(Object obj) {
        androidx.camera.core.x0 x0Var;
        v0 v0Var = (v0) this.f1192c;
        ArrayList<androidx.camera.core.impl.c0> arrayList = (ArrayList) this.f1193d;
        q qVar = v0Var.f1252d;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (androidx.camera.core.impl.c0 c0Var : arrayList) {
            d1 d1Var = new d1(c0Var);
            int i2 = c0Var.f1431c;
            androidx.camera.core.impl.m mVar = null;
            if (i2 == 5) {
                u2 u2Var = qVar.f1177l;
                if (!u2Var.f1242d && !u2Var.f1241c) {
                    try {
                        x0Var = (androidx.camera.core.x0) u2Var.b.G();
                    } catch (NoSuchElementException unused) {
                        in.swiggy.android.instamart_widgets.di.b.u("ZslControlImpl", "dequeueImageFromBuffer no such element");
                        x0Var = null;
                    }
                    if (x0Var != null) {
                        u2 u2Var2 = qVar.f1177l;
                        u2Var2.getClass();
                        Image image = x0Var.getImage();
                        ImageWriter imageWriter = u2Var2.f1248j;
                        if (imageWriter != null && image != null) {
                            try {
                                imageWriter.queueInputImage(image);
                                androidx.camera.core.v0 v0VarT0 = x0Var.T0();
                                if (v0VarT0 instanceof androidx.camera.core.internal.c) {
                                    mVar = ((androidx.camera.core.internal.c) v0VarT0).f1651a;
                                }
                            } catch (IllegalStateException e2) {
                                in.swiggy.android.instamart_widgets.di.b.u("ZslControlImpl", "enqueueImageToImageWriter throws IllegalStateException = " + e2.getMessage());
                            }
                        }
                    }
                }
            }
            if (mVar != null) {
                d1Var.f1053h = mVar;
            } else {
                int i3 = (v0Var.f1250a != 3 || v0Var.f1254f) ? (i2 == -1 || i2 == 5) ? 2 : -1 : 4;
                if (i3 != -1) {
                    d1Var.f1047a = i3;
                }
            }
            androidx.camera.camera2.internal.compat.workaround.a aVar = v0Var.f1253e;
            if (aVar.b && this.b == 0 && aVar.f1032a) {
                androidx.camera.core.impl.v0 v0VarJ = androidx.camera.core.impl.v0.j();
                v0VarJ.r(androidx.camera.camera2.impl.b.q0(CaptureRequest.CONTROL_AE_MODE), 3);
                d1Var.c(new androidx.camera.camera2.impl.b(androidx.camera.core.impl.a1.b(v0VarJ), 7));
            }
            androidx.concurrent.futures.j jVar = new androidx.concurrent.futures.j();
            jVar.f8881c = new androidx.concurrent.futures.o();
            androidx.concurrent.futures.m mVar2 = new androidx.concurrent.futures.m(jVar);
            jVar.b = mVar2;
            jVar.f8880a = l.class;
            try {
                d1Var.b(new u0(jVar, 0));
                jVar.f8880a = "submitStillCapture";
            } catch (Exception e3) {
                mVar2.a(e3);
            }
            arrayList2.add(mVar2);
            arrayList3.add(d1Var.d());
        }
        qVar.w(arrayList3);
        return new androidx.camera.core.impl.utils.futures.n(new ArrayList(arrayList2), true, in.swiggy.android.dodineoutwidgets.di.a.m());
    }

    @Override // com.google.android.datatransport.runtime.synchronization.a
    public Object execute() {
        com.google.android.datatransport.cct.internal.t tVar = (com.google.android.datatransport.cct.internal.t) this.f1192c;
        ((androidx.work.impl.model.z) tVar.f16683d).L((com.google.android.datatransport.runtime.j) this.f1193d, this.b + 1, false);
        return null;
    }

    @Override // com.google.android.exoplayer2.util.h
    public void invoke(Object obj) {
        int i2 = this.f1191a;
        int i3 = this.b;
        Object obj2 = this.f1193d;
        Object obj3 = this.f1192c;
        switch (i2) {
            case 2:
                com.google.android.exoplayer2.m1 m1Var = (com.google.android.exoplayer2.m1) obj;
                m1Var.onPositionDiscontinuity(i3);
                m1Var.onPositionDiscontinuity((com.google.android.exoplayer2.n1) obj3, (com.google.android.exoplayer2.n1) obj2, i3);
                break;
            default:
                ((com.google.android.exoplayer2.analytics.c) obj).onMediaItemTransition((com.google.android.exoplayer2.analytics.a) obj3, (com.google.android.exoplayer2.x0) obj2, i3);
                break;
        }
    }

    public /* synthetic */ r0(Object obj, Object obj2, int i2, int i3) {
        this.f1191a = i3;
        this.f1192c = obj;
        this.f1193d = obj2;
        this.b = i2;
    }
}
