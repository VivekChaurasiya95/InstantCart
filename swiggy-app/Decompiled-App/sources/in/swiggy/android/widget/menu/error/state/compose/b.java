package in.swiggy.android.widget.menu.error.state.compose;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75164a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f75166d;

    public b(String str, String str2, String str3, int i2) {
        str2.getClass();
        this.f75164a = str;
        this.b = str2;
        this.f75165c = str3;
        this.f75166d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f75164a, bVar.f75164a) && Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f75165c, bVar.f75165c) && this.f75166d == bVar.f75166d;
    }

    public final int hashCode() {
        String str = this.f75164a;
        int iB = w.b((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
        String str2 = this.f75165c;
        return Integer.hashCode(this.f75166d) + ((iB + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("MenuErrorStateData(title=", this.f75164a, ", message=", this.b, ", actionLabel=");
        sbW.append(this.f75165c);
        sbW.append(", illustrationResId=");
        sbW.append(this.f75166d);
        sbW.append(")");
        return sbW.toString();
    }
}
