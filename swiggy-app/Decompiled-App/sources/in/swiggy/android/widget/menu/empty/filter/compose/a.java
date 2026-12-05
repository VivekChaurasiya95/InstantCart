package in.swiggy.android.widget.menu.empty.filter.compose;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75157a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75158c;

    public a(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.f75157a = str;
        this.b = str2;
        this.f75158c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f75157a, aVar.f75157a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f75158c, aVar.f75158c);
    }

    public final int hashCode() {
        int iB = w.b(this.f75157a.hashCode() * 31, 31, this.b);
        String str = this.f75158c;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return l.v(w.w("MenuEmptyFilterCopy(title=", this.f75157a, ", subtitle=", this.b, ", buttonLabel="), this.f75158c, ")");
    }
}
