package androidx.constraintlayout.core;

import androidx.camera.camera2.internal.l;
import androidx.work.impl.model.z;
import com.google.firebase.crashlytics.internal.common.IdManager;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f8974d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f8972a = null;
    public float b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f8973c = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f8975e = false;

    public b(z zVar) {
        this.f8974d = new a(this, zVar);
    }

    public final void a(c cVar, int i2) {
        g gVarJ = cVar.j(i2);
        a aVar = this.f8974d;
        aVar.g(gVarJ, 1.0f);
        aVar.g(cVar.j(i2), -1.0f);
    }

    public final void b(g gVar, g gVar2, g gVar3, int i2) {
        boolean z = false;
        if (i2 != 0) {
            if (i2 < 0) {
                i2 *= -1;
                z = true;
            }
            this.b = i2;
        }
        a aVar = this.f8974d;
        if (z) {
            aVar.g(gVar, 1.0f);
            aVar.g(gVar2, -1.0f);
            aVar.g(gVar3, -1.0f);
        } else {
            aVar.g(gVar, -1.0f);
            aVar.g(gVar2, 1.0f);
            aVar.g(gVar3, 1.0f);
        }
    }

    public final void c(g gVar, g gVar2, g gVar3, int i2) {
        boolean z = false;
        if (i2 != 0) {
            if (i2 < 0) {
                i2 *= -1;
                z = true;
            }
            this.b = i2;
        }
        a aVar = this.f8974d;
        if (z) {
            aVar.g(gVar, 1.0f);
            aVar.g(gVar2, -1.0f);
            aVar.g(gVar3, 1.0f);
        } else {
            aVar.g(gVar, -1.0f);
            aVar.g(gVar2, 1.0f);
            aVar.g(gVar3, -1.0f);
        }
    }

    public g d(boolean[] zArr) {
        return f(zArr, null);
    }

    public boolean e() {
        return this.f8972a == null && this.b == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && this.f8974d.d() == 0;
    }

    public final g f(boolean[] zArr, g gVar) {
        SolverVariable$Type solverVariable$Type;
        a aVar = this.f8974d;
        int iD = aVar.d();
        g gVar2 = null;
        float f2 = 0.0f;
        for (int i2 = 0; i2 < iD; i2++) {
            float f3 = aVar.f(i2);
            if (f3 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                g gVarE = aVar.e(i2);
                if ((zArr == null || !zArr[gVarE.b]) && gVarE != gVar && (((solverVariable$Type = gVarE.f8999i) == SolverVariable$Type.SLACK || solverVariable$Type == SolverVariable$Type.ERROR) && f3 < f2)) {
                    f2 = f3;
                    gVar2 = gVarE;
                }
            }
        }
        return gVar2;
    }

    public final void g(g gVar) {
        g gVar2 = this.f8972a;
        a aVar = this.f8974d;
        if (gVar2 != null) {
            aVar.g(gVar2, -1.0f);
            this.f8972a.f8993c = -1;
            this.f8972a = null;
        }
        float fH = aVar.h(gVar, true) * (-1.0f);
        this.f8972a = gVar;
        if (fH == 1.0f) {
            return;
        }
        this.b /= fH;
        int i2 = aVar.f8969h;
        for (int i3 = 0; i2 != -1 && i3 < aVar.f8963a; i3++) {
            float[] fArr = aVar.f8968g;
            fArr[i2] = fArr[i2] / fH;
            i2 = aVar.f8967f[i2];
        }
    }

    public final void h(c cVar, g gVar, boolean z) {
        if (gVar.f8996f) {
            a aVar = this.f8974d;
            float fC = aVar.c(gVar);
            this.b = (gVar.f8995e * fC) + this.b;
            aVar.h(gVar, z);
            if (z) {
                gVar.b(this);
            }
            if (aVar.d() == 0) {
                this.f8975e = true;
                cVar.b = true;
            }
        }
    }

    public void i(c cVar, b bVar, boolean z) {
        a aVar = this.f8974d;
        aVar.getClass();
        float fC = aVar.c(bVar.f8972a);
        aVar.h(bVar.f8972a, z);
        a aVar2 = bVar.f8974d;
        int iD = aVar2.d();
        for (int i2 = 0; i2 < iD; i2++) {
            g gVarE = aVar2.e(i2);
            aVar.a(gVarE, aVar2.c(gVarE) * fC, z);
        }
        this.b = (bVar.b * fC) + this.b;
        if (z) {
            bVar.f8972a.b(this);
        }
        if (this.f8972a == null || aVar.d() != 0) {
            return;
        }
        this.f8975e = true;
        cVar.b = true;
    }

    public String toString() {
        boolean z;
        String strConcat = (this.f8972a == null ? "0" : "" + this.f8972a).concat(" = ");
        if (this.b != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            StringBuilder sbY = l.y(strConcat);
            sbY.append(this.b);
            strConcat = sbY.toString();
            z = true;
        } else {
            z = false;
        }
        a aVar = this.f8974d;
        int iD = aVar.d();
        for (int i2 = 0; i2 < iD; i2++) {
            g gVarE = aVar.e(i2);
            if (gVarE != null) {
                float f2 = aVar.f(i2);
                if (f2 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    String string = gVarE.toString();
                    if (z) {
                        if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            strConcat = strConcat.concat(" + ");
                        } else {
                            strConcat = strConcat.concat(" - ");
                            f2 *= -1.0f;
                        }
                    } else if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        strConcat = strConcat.concat("- ");
                        f2 *= -1.0f;
                    }
                    strConcat = f2 == 1.0f ? strConcat.concat(string) : strConcat + f2 + " " + string;
                    z = true;
                }
            }
        }
        return !z ? strConcat.concat(IdManager.DEFAULT_VERSION_NAME) : strConcat;
    }
}
