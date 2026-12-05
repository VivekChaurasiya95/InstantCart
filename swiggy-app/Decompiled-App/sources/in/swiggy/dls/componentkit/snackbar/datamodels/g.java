package in.swiggy.dls.componentkit.snackbar.datamodels;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82056a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f82057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f82058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f82059e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dls.a f82060f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f f82061g;

    public /* synthetic */ g(String str, e eVar, e eVar2, long j2, boolean z, in.swiggy.android.dls.a aVar, int i2) {
        this(str, (i2 & 2) != 0 ? null : eVar, (i2 & 4) != 0 ? null : eVar2, j2, (i2 & 16) != 0 ? false : z, aVar, (f) null);
    }

    public static g a(g gVar, e eVar, in.swiggy.android.dls.a aVar, int i2) {
        String str = gVar.f82056a;
        e eVar2 = gVar.b;
        long j2 = gVar.f82058d;
        boolean z = gVar.f82059e;
        if ((i2 & 32) != 0) {
            aVar = gVar.f82060f;
        }
        f fVar = gVar.f82061g;
        gVar.getClass();
        str.getClass();
        return new g(str, eVar2, eVar, j2, z, aVar, fVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f82056a, gVar.f82056a) && Intrinsics.e(this.b, gVar.b) && Intrinsics.e(this.f82057c, gVar.f82057c) && this.f82058d == gVar.f82058d && this.f82059e == gVar.f82059e && Intrinsics.e(this.f82060f, gVar.f82060f) && Intrinsics.e(this.f82061g, gVar.f82061g);
    }

    public final int hashCode() {
        int iHashCode = this.f82056a.hashCode() * 31;
        e eVar = this.b;
        int iHashCode2 = (iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31;
        e eVar2 = this.f82057c;
        int iC = w.c(l.c((iHashCode2 + (eVar2 == null ? 0 : eVar2.hashCode())) * 31, 31, this.f82058d), 31, this.f82059e);
        in.swiggy.android.dls.a aVar = this.f82060f;
        int iHashCode3 = (iC + (aVar == null ? 0 : aVar.hashCode())) * 31;
        f fVar = this.f82061g;
        return iHashCode3 + (fVar != null ? fVar.hashCode() : 0);
    }

    public final String toString() {
        return "SnackbarDataModel(title=" + this.f82056a + ", lhsCtaData=" + this.b + ", rhsCtaData=" + this.f82057c + ", dismissTimeInMillis=" + this.f82058d + ", allowTextWrapping=" + this.f82059e + ", componentAccessibilityInfo=" + this.f82060f + ", snackbarAdditionalUIData=" + this.f82061g + ")";
    }

    public g(String str, e eVar, e eVar2, long j2, boolean z, in.swiggy.android.dls.a aVar, f fVar) {
        str.getClass();
        this.f82056a = str;
        this.b = eVar;
        this.f82057c = eVar2;
        this.f82058d = j2;
        this.f82059e = z;
        this.f82060f = aVar;
        this.f82061g = fVar;
    }
}
