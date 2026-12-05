package in.swiggy.android.dls.onelabel;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f45182a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f45183c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f45184d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f45185e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f45186f;

    public f(int i2, int i3, int i4, String str, String str2, boolean z) {
        str.getClass();
        this.f45182a = str;
        this.b = str2;
        this.f45183c = i2;
        this.f45184d = i3;
        this.f45185e = i4;
        this.f45186f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f45182a, fVar.f45182a) && Intrinsics.e(this.b, fVar.b) && this.f45183c == fVar.f45183c && this.f45184d == fVar.f45184d && this.f45185e == fVar.f45185e && this.f45186f == fVar.f45186f;
    }

    public final int hashCode() {
        int iHashCode = this.f45182a.hashCode() * 31;
        String str = this.b;
        return Boolean.hashCode(this.f45186f) + l.b(this.f45185e, l.b(this.f45184d, l.b(this.f45183c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("OneLabelInfo(title=", this.f45182a, ", description=", this.b, ", iconResourceId=");
        l.B(this.f45183c, this.f45184d, ", iconHeight=", ", backgroundResourceId=", sbW);
        sbW.append(this.f45185e);
        sbW.append(", enableTitleTextResizing=");
        sbW.append(this.f45186f);
        sbW.append(")");
        return sbW.toString();
    }
}
