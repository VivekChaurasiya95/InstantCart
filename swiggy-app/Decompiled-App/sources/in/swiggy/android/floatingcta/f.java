package in.swiggy.android.floatingcta;

import androidx.appcompat.widget.a1;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f50728a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f50729c;

    public f(String str, String str2, Integer num) {
        this.f50728a = str;
        this.b = str2;
        this.f50729c = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f50728a, fVar.f50728a) && this.b.equals(fVar.b) && Intrinsics.e(this.f50729c, fVar.f50729c);
    }

    public final int hashCode() {
        String str = this.f50728a;
        int iB = w.b((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
        Integer num = this.f50729c;
        return iB + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return a1.l(w.w("SectionAnchor(anchorId=", this.f50728a, ", anchorName=", this.b, ", anchorItemCount="), this.f50729c, ")");
    }
}
