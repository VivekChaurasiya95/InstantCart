package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class c8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34737a;
    public final MenuBrandPageMediaType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f34739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f34740e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f34741f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f34742g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f34743h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f34744i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f34745j;

    public /* synthetic */ c8(String str, MenuBrandPageMediaType menuBrandPageMediaType, String str2, String str3, String str4, long j2, long j3, int i2) {
        this(str, menuBrandPageMediaType, str2, (i2 & 8) != 0 ? "" : str3, str4, j2, j3, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false);
    }

    public static c8 a(c8 c8Var, long j2, long j3, float f2, int i2) {
        String str = c8Var.f34737a;
        MenuBrandPageMediaType menuBrandPageMediaType = c8Var.b;
        String str2 = c8Var.f34738c;
        String str3 = c8Var.f34739d;
        String str4 = c8Var.f34740e;
        long j4 = c8Var.f34741f;
        long j5 = (i2 & 64) != 0 ? c8Var.f34742g : j2;
        long j6 = (i2 & 128) != 0 ? c8Var.f34743h : j3;
        float f3 = (i2 & 256) != 0 ? c8Var.f34744i : f2;
        boolean z = (i2 & 512) != 0 ? c8Var.f34745j : true;
        c8Var.getClass();
        str.getClass();
        menuBrandPageMediaType.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        return new c8(str, menuBrandPageMediaType, str2, str3, str4, j4, j5, j6, f3, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c8)) {
            return false;
        }
        c8 c8Var = (c8) obj;
        return Intrinsics.e(this.f34737a, c8Var.f34737a) && this.b == c8Var.b && Intrinsics.e(this.f34738c, c8Var.f34738c) && Intrinsics.e(this.f34739d, c8Var.f34739d) && Intrinsics.e(this.f34740e, c8Var.f34740e) && this.f34741f == c8Var.f34741f && this.f34742g == c8Var.f34742g && this.f34743h == c8Var.f34743h && Float.compare(this.f34744i, c8Var.f34744i) == 0 && this.f34745j == c8Var.f34745j;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f34745j) + androidx.appcompat.widget.a1.c(this.f34744i, androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(defpackage.w.b(defpackage.w.b(defpackage.w.b((this.b.hashCode() + (this.f34737a.hashCode() * 31)) * 31, 31, this.f34738c), 31, this.f34739d), 31, this.f34740e), 31, this.f34741f), 31, this.f34742g), 31, this.f34743h), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MenuBrandPageStory(id=");
        sb.append(this.f34737a);
        sb.append(", mediaType=");
        sb.append(this.b);
        sb.append(", mediaId=");
        androidx.compose.ui.unit.a.z(sb, this.f34738c, ", thumbnailId=", this.f34739d, ", accessibilityText=");
        com.appsflyer.internal.k.r(this.f34741f, this.f34740e, ", configuredMaxDurationMs=", sb);
        androidx.camera.camera2.internal.l.C(this.f34742g, ", durationMs=", ", seenDurationMs=", sb);
        sb.append(this.f34743h);
        sb.append(", progress=");
        sb.append(this.f34744i);
        return com.airbnb.lottie.compose.a.q(sb, ", isAssetReady=", this.f34745j, ")");
    }

    public c8(String str, MenuBrandPageMediaType menuBrandPageMediaType, String str2, String str3, String str4, long j2, long j3, long j4, float f2, boolean z) {
        menuBrandPageMediaType.getClass();
        str3.getClass();
        this.f34737a = str;
        this.b = menuBrandPageMediaType;
        this.f34738c = str2;
        this.f34739d = str3;
        this.f34740e = str4;
        this.f34741f = j2;
        this.f34742g = j3;
        this.f34743h = j4;
        this.f34744i = f2;
        this.f34745j = z;
    }
}
