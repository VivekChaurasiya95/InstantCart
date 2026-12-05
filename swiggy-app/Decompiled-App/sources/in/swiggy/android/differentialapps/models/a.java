package in.swiggy.android.differentialapps.models;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f41488a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f41489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f41490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f41491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f41492f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f41493g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f41494h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f41495i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f41496j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f41497k;

    public a(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        this.f41488a = i2;
        this.b = i3;
        this.f41489c = i4;
        this.f41490d = i5;
        this.f41491e = i6;
        this.f41492f = i7;
        this.f41493g = i8;
        this.f41494h = i9;
        this.f41495i = i10;
        this.f41496j = i11;
        this.f41497k = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f41488a == aVar.f41488a && this.b == aVar.b && this.f41489c == aVar.f41489c && this.f41490d == aVar.f41490d && this.f41491e == aVar.f41491e && this.f41492f == aVar.f41492f && this.f41493g == aVar.f41493g && this.f41494h == aVar.f41494h && this.f41495i == aVar.f41495i && this.f41496j == aVar.f41496j && this.f41497k == aVar.f41497k;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f41497k) + l.b(this.f41496j, l.b(this.f41495i, l.b(this.f41494h, l.b(this.f41493g, l.b(this.f41492f, l.b(this.f41491e, l.b(this.f41490d, l.b(this.f41489c, l.b(this.b, Integer.hashCode(this.f41488a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbU = w.u("OnboardingAssets(locationScreenAsset=", ", bigMastHeadImageAsset=", this.f41488a, this.b, ", smallMastHeadImageAsset=");
        l.B(this.f41489c, this.f41490d, ", notificationPermissionAsset=", ", signupAsset=", sbU);
        l.B(this.f41491e, this.f41492f, ", forgotPasswordIllustration=", ", loggedOutAsset=", sbU);
        l.B(this.f41493g, this.f41494h, ", accountMastHeadAsset=", ", referralLoadingLayout=", sbU);
        l.B(this.f41495i, this.f41496j, ", referralErrorScreen=", ", noOrderStateAsset=", sbU);
        return l.r(sbU, this.f41497k, ")");
    }
}
