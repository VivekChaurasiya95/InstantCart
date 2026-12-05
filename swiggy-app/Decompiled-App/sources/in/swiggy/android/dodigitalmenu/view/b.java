package in.swiggy.android.dodigitalmenu.view;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f46281a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IntRange f46282c;

    public b(String str, String str2, IntRange intRange) {
        str.getClass();
        intRange.getClass();
        this.f46281a = str;
        this.b = str2;
        this.f46282c = intRange;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f46281a, bVar.f46281a) && this.b.equals(bVar.b) && Intrinsics.e(this.f46282c, bVar.f46282c);
    }

    public final int hashCode() {
        return this.f46282c.hashCode() + w.b(this.f46281a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbW = w.w("LinkInfo(url=", this.f46281a, ", text=", this.b, ", range=");
        sbW.append(this.f46282c);
        sbW.append(")");
        return sbW.toString();
    }
}
