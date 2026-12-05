package in.swiggy.android.dls;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f43904a;
    public final String b;

    public a(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f43904a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f43904a, aVar.f43904a) && Intrinsics.e(this.b, aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f43904a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("ComponentAccessibilityInfo(contentDescription=", this.f43904a, ", actionLabel=", this.b, ")");
    }
}
