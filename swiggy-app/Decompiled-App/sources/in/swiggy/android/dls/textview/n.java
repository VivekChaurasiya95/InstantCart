package in.swiggy.android.dls.textview;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f45218a;
    public final Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f45219c;

    public n(Drawable drawable, Integer num, boolean z) {
        this.f45218a = drawable;
        this.b = num;
        this.f45219c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.f45218a, nVar.f45218a) && Intrinsics.e(this.b, nVar.b) && this.f45219c == nVar.f45219c;
    }

    public final int hashCode() {
        int iHashCode = this.f45218a.hashCode() * 31;
        Integer num = this.b;
        return Boolean.hashCode(this.f45219c) + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageSpan(drawable=");
        sb.append(this.f45218a);
        sb.append(", tint=");
        sb.append(this.b);
        sb.append(", renderBitmapAsItIs=");
        return defpackage.w.q(sb, this.f45219c, ")");
    }

    public /* synthetic */ n(Drawable drawable, Integer num, int i2) {
        this(drawable, (i2 & 2) != 0 ? null : num, false);
    }
}
