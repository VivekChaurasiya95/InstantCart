package in.swiggy.android.widget.discovery.card.compose.kit;

import androidx.appcompat.widget.a1;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70464a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f70465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f70466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f70467e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f70468f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f70469g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f70470h;

    public r(String str, float f2, float f3, float f4, float f5, float f6, boolean z, boolean z2) {
        this.f70464a = str;
        this.b = f2;
        this.f70465c = f3;
        this.f70466d = f4;
        this.f70467e = f5;
        this.f70468f = f6;
        this.f70469g = z;
        this.f70470h = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Intrinsics.e(this.f70464a, rVar.f70464a) && Float.compare(this.b, rVar.b) == 0 && Float.compare(this.f70465c, rVar.f70465c) == 0 && Float.compare(this.f70466d, rVar.f70466d) == 0 && Float.compare(this.f70467e, rVar.f70467e) == 0 && Float.compare(this.f70468f, rVar.f70468f) == 0 && this.f70469g == rVar.f70469g && this.f70470h == rVar.f70470h;
    }

    public final int hashCode() {
        String str = this.f70464a;
        return Boolean.hashCode(this.f70470h) + w.c(a1.c(this.f70468f, a1.c(this.f70467e, a1.c(this.f70466d, a1.c(this.f70465c, a1.c(this.b, (str == null ? 0 : str.hashCode()) * 31, 31), 31), 31), 31), 31), 31, this.f70469g);
    }

    public final String toString() {
        StringBuilder sbJ = com.google.android.gms.internal.ads.a.j("DiscoveryMuteIconUiModel(overlayImageUrl=", this.f70464a, ", widthDp=", this.b, ", heightDp=");
        com.google.android.gms.internal.ads.a.x(sbJ, this.f70465c, ", topMarginDp=", this.f70466d, ", endMarginDp=");
        com.google.android.gms.internal.ads.a.x(sbJ, this.f70467e, ", bottomMarginDp=", this.f70468f, ", isV2=");
        return com.appsflyer.internal.k.k(sbJ, this.f70469g, ", alignBottomEnd=", this.f70470h, ")");
    }
}
