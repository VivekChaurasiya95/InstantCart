package in.swiggy.android.widget.menu.filter.badge.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class r implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75280a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75281c;

    public r(String str, int i2, String str2) {
        str.getClass();
        str2.getClass();
        this.f75280a = str;
        this.b = i2;
        this.f75281c = str2;
    }

    @Override // in.swiggy.android.widget.menu.filter.badge.compose.kit.t
    public final String a() {
        return this.f75280a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Intrinsics.e(this.f75280a, rVar.f75280a) && this.b == rVar.b && Intrinsics.e(this.f75281c, rVar.f75281c);
    }

    public final int hashCode() {
        return this.f75281c.hashCode() + androidx.camera.camera2.internal.l.b(this.b, this.f75280a.hashCode() * 31, 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(androidx.activity.a.r(this.b, "RichImage(filterId=", this.f75280a, ", chipIndex=", ", assetId="), this.f75281c, ")");
    }
}
