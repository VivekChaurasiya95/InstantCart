package in.swiggy.android.dodigitalmenu.manager;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends d {
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f45936c;

    public b(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.b = str;
        this.f45936c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f45936c, bVar.f45936c);
    }

    public final int hashCode() {
        return this.f45936c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return l.q("SelectCategory(categoryId=", this.b, ", categoryName=", this.f45936c, ")");
    }
}
