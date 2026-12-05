package in.swiggy.android.widget.menu.cross.sell.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75106a;
    public final String b;

    public j(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f75106a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f75106a, jVar.f75106a) && Intrinsics.e(this.b, jVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f75106a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("DishImages(firstImageId=", this.f75106a, ", secondImageId=", this.b, ")");
    }
}
