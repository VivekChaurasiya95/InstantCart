package androidx.compose.ui.graphics.painter;

import androidx.appcompat.app.v;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.drawscope.d;
import androidx.compose.ui.graphics.j;
import androidx.compose.ui.graphics.q;
import androidx.compose.ui.graphics.y;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f7211a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b0 f7212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f7213d = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LayoutDirection f7214e = LayoutDirection.Ltr;

    public static /* synthetic */ void h(c cVar, d dVar, long j2, q qVar, int i2) {
        if ((i2 & 4) != 0) {
            qVar = null;
        }
        cVar.e(dVar, j2, 1.0f, qVar);
    }

    public boolean a(float f2) {
        return false;
    }

    public boolean c(b0 b0Var) {
        return false;
    }

    public final void e(d dVar, long j2, float f2, b0 b0Var) {
        if (this.f7213d != f2) {
            if (!a(f2)) {
                j jVarB = this.f7211a;
                if (f2 == 1.0f) {
                    if (jVarB != null) {
                        jVarB.c(f2);
                    }
                    this.b = false;
                } else {
                    if (jVarB == null) {
                        jVarB = com.facebook.appevents.c.b();
                        this.f7211a = jVarB;
                    }
                    jVarB.c(f2);
                    this.b = true;
                }
            }
            this.f7213d = f2;
        }
        if (!Intrinsics.e(this.f7212c, b0Var)) {
            if (!c(b0Var)) {
                j jVarB2 = this.f7211a;
                if (b0Var == null) {
                    if (jVarB2 != null) {
                        jVarB2.f(null);
                    }
                    this.b = false;
                } else {
                    if (jVarB2 == null) {
                        jVarB2 = com.facebook.appevents.c.b();
                        this.f7211a = jVarB2;
                    }
                    jVarB2.f(b0Var);
                    this.b = true;
                }
            }
            this.f7212c = b0Var;
        }
        LayoutDirection layoutDirection = dVar.getLayoutDirection();
        if (this.f7214e != layoutDirection) {
            d(layoutDirection);
            this.f7214e = layoutDirection;
        }
        int i2 = (int) (j2 >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar.h() >> 32)) - Float.intBitsToFloat(i2);
        int i3 = (int) (j2 & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (dVar.h() & 4294967295L)) - Float.intBitsToFloat(i3);
        ((v) dVar.x0().b).q(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fIntBitsToFloat, fIntBitsToFloat2);
        if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            try {
                if (Float.intBitsToFloat(i2) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && Float.intBitsToFloat(i3) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    if (this.b) {
                        float fIntBitsToFloat3 = Float.intBitsToFloat(i2);
                        androidx.compose.ui.geometry.c cVarA = u.a(0L, (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i3))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat3) << 32));
                        y yVarK = dVar.x0().k();
                        j jVarB3 = this.f7211a;
                        if (jVarB3 == null) {
                            jVarB3 = com.facebook.appevents.c.b();
                            this.f7211a = jVarB3;
                        }
                        try {
                            yVarK.n(cVarA, jVarB3);
                            j(dVar);
                            yVarK.a();
                        } catch (Throwable th) {
                            yVarK.a();
                            throw th;
                        }
                    } else {
                        j(dVar);
                    }
                }
            } catch (Throwable th2) {
                ((v) dVar.x0().b).q(-0.0f, -0.0f, -fIntBitsToFloat, -fIntBitsToFloat2);
                throw th2;
            }
        }
        ((v) dVar.x0().b).q(-0.0f, -0.0f, -fIntBitsToFloat, -fIntBitsToFloat2);
    }

    public abstract long i();

    public abstract void j(d dVar);

    public void d(LayoutDirection layoutDirection) {
    }
}
