package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;

/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Range f1451f = new Range(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Size f1452a;
    public final androidx.camera.core.w b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Range f1453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e0 f1454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f1455e;

    public g(Size size, androidx.camera.core.w wVar, Range range, e0 e0Var, boolean z) {
        this.f1452a = size;
        this.b = wVar;
        this.f1453c = range;
        this.f1454d = e0Var;
        this.f1455e = z;
    }

    public final androidx.camera.core.imagecapture.k a() {
        androidx.camera.core.imagecapture.k kVar = new androidx.camera.core.imagecapture.k(3);
        kVar.f1365c = this.f1452a;
        kVar.f1366d = this.b;
        kVar.f1367e = this.f1453c;
        kVar.b = this.f1454d;
        kVar.f1368f = Boolean.valueOf(this.f1455e);
        return kVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.f1452a.equals(gVar.f1452a) && this.b.equals(gVar.b) && this.f1453c.equals(gVar.f1453c)) {
                e0 e0Var = gVar.f1454d;
                e0 e0Var2 = this.f1454d;
                if (e0Var2 != null ? e0Var2.equals(e0Var) : e0Var == null) {
                    if (this.f1455e == gVar.f1455e) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((this.f1452a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.f1453c.hashCode()) * 1000003;
        e0 e0Var = this.f1454d;
        return (this.f1455e ? 1231 : 1237) ^ ((iHashCode ^ (e0Var == null ? 0 : e0Var.hashCode())) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StreamSpec{resolution=");
        sb.append(this.f1452a);
        sb.append(", dynamicRange=");
        sb.append(this.b);
        sb.append(", expectedFrameRateRange=");
        sb.append(this.f1453c);
        sb.append(", implementationOptions=");
        sb.append(this.f1454d);
        sb.append(", zslDisabled=");
        return defpackage.w.q(sb, this.f1455e, "}");
    }
}
