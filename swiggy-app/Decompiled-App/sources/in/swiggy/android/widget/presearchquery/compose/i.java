package in.swiggy.android.widget.presearchquery.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76219a;
    public final String b;

    public i(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f76219a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f76219a, iVar.f76219a) && Intrinsics.e(this.b, iVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f76219a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("PreSearchQueryAccessibility(contentDescription=", this.f76219a, ", actionLabel=", this.b, ")");
    }
}
