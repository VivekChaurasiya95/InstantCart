package in.swiggy.android.floatingcta.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f50743a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f50744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f50745d;

    public a(int i2, Integer num, String str, String str2) {
        this.f50743a = i2;
        this.b = str;
        this.f50744c = str2;
        this.f50745d = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f50743a == aVar.f50743a && this.b.equals(aVar.b) && Intrinsics.e(this.f50744c, aVar.f50744c) && Intrinsics.e(this.f50745d, aVar.f50745d);
    }

    public final int hashCode() {
        int iB = w.b(Integer.hashCode(this.f50743a) * 31, 31, this.b);
        String str = this.f50744c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.f50745d;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbN = androidx.compose.ui.unit.a.n(this.f50743a, "FloatingCtaSection(listPosition=", ", anchorName=", this.b, ", anchorId=");
        sbN.append(this.f50744c);
        sbN.append(", anchorItemCount=");
        sbN.append(this.f50745d);
        sbN.append(")");
        return sbN.toString();
    }
}
