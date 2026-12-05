package in.swiggy.localsearch.text;

import androidx.appcompat.widget.a1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Number f85075a;
    public final float b;

    public a(Number number, float f2) {
        number.getClass();
        this.f85075a = number;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f85075a, aVar.f85075a) && Float.compare(this.b, aVar.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.f85075a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RankingModifier(value=");
        sb.append(this.f85075a);
        sb.append(", weight=");
        return a1.k(sb, this.b, ')');
    }

    public /* synthetic */ a(Float f2) {
        this(f2, 1.0f);
    }
}
