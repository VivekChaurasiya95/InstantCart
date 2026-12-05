package in.swiggy.android.widget.menu.filter.badge.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class o implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75277a;
    public final String b;

    public o(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f75277a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.e(this.f75277a, oVar.f75277a) && Intrinsics.e(this.b, oVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f75277a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("RegisterRichCandidate(filterId=", this.f75277a, ", assetId=", this.b, ")");
    }
}
