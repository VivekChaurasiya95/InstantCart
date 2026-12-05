package in.swiggy.dls.componentkit.tabs;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends g implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82135a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f82136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f82137d;

    public f(String str, int i2, int i3, int i4) {
        this.f82135a = str;
        this.b = i2;
        this.f82136c = i3;
        this.f82137d = i4;
    }

    @Override // in.swiggy.dls.componentkit.tabs.c
    public final int a() {
        return this.f82137d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f82135a, fVar.f82135a) && this.b == fVar.b && this.f82136c == fVar.f82136c && this.f82137d == fVar.f82137d;
    }

    public final int hashCode() {
        String str = this.f82135a;
        return Integer.hashCode(this.f82137d) + androidx.camera.camera2.internal.l.b(this.f82136c, androidx.camera.camera2.internal.l.b(this.b, (str == null ? 0 : str.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.h(this.f82136c, this.f82137d, ", placeholder=", ")", androidx.activity.a.r(this.b, "Lottie(url=", this.f82135a, ", repeatCount=", ", repeatMode="));
    }
}
