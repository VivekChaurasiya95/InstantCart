package in.swiggy.android.screenshotcapture.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f63334a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f63335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f63336d;

    public e(long j2, String str, int i2, int i3) {
        str.getClass();
        this.f63334a = str;
        this.b = j2;
        this.f63335c = i2;
        this.f63336d = i3;
    }

    public final long a() {
        return this.b;
    }

    public final int b() {
        return this.f63336d;
    }

    public final int c() {
        return this.f63335c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f63334a, eVar.f63334a) && this.b == eVar.b && this.f63335c == eVar.f63335c && this.f63336d == eVar.f63336d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f63336d) + androidx.camera.camera2.internal.l.b(this.f63335c, androidx.camera.camera2.internal.l.c(this.f63334a.hashCode() * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sbO = androidx.compose.ui.unit.a.o(this.b, "Success(screenshotId=", this.f63334a, ", fileSizeBytes=");
        androidx.compose.ui.unit.a.r(this.f63335c, this.f63336d, ", widthPx=", ", heightPx=", sbO);
        sbO.append(")");
        return sbO.toString();
    }
}
