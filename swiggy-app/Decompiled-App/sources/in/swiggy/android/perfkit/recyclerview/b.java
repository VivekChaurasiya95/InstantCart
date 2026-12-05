package in.swiggy.android.perfkit.recyclerview;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f62010a;
    public final String b;

    public b(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f62010a = str;
        this.b = str2;
    }

    public final String a() {
        return this.b;
    }

    public final String b() {
        return this.f62010a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f62010a, bVar.f62010a) && Intrinsics.e(this.b, bVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f62010a.hashCode() * 31);
    }

    public final String toString() {
        return l.q("ScreenKey(screenName=", this.f62010a, ", deepLink=", this.b, ")");
    }
}
