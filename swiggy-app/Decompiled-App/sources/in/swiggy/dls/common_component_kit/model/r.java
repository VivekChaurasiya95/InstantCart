package in.swiggy.dls.common_component_kit.model;

import in.swiggy.android.dagger.n0;

/* JADX INFO: loaded from: classes8.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DoTextInfoV2 f79680a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DoTextInfoV2 f79681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DoTextInfoV2 f79682d;

    public r(DoTextInfoV2 doTextInfoV2, int i2, DoTextInfoV2 doTextInfoV3, DoTextInfoV2 doTextInfoV4) {
        this.f79680a = doTextInfoV2;
        this.b = i2;
        this.f79681c = doTextInfoV3;
        this.f79682d = doTextInfoV4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f79680a.equals(rVar.f79680a) && this.b == rVar.b && this.f79681c.equals(rVar.f79681c) && this.f79682d.equals(rVar.f79682d);
    }

    public final int hashCode() {
        return this.f79682d.hashCode() + n0.a(this.f79681c, androidx.camera.camera2.internal.l.b(this.b, this.f79680a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "TextWithLimiterInternal(text=" + this.f79680a + ", maxConciseLines=" + this.b + ", expandOption=" + this.f79681c + ", collapseOption=" + this.f79682d + ")";
    }
}
