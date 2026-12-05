package in.swiggy.android.widget.rig.compose.factory;

import androidx.appcompat.widget.a1;
import in.swiggy.android.widget.rig.compose.kit.o1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77572a;
    public final in.swiggy.android.widget.compose.kit.h0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f77573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o1 f77574d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f77575e;

    public r(String str, in.swiggy.android.widget.compose.kit.h0 h0Var, Function0 function0, o1 o1Var, Integer num) {
        this.f77572a = str;
        this.b = h0Var;
        this.f77573c = function0;
        this.f77574d = o1Var;
        this.f77575e = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (this.f77572a.equals(rVar.f77572a) && this.b == rVar.b && this.f77573c.equals(rVar.f77573c) && this.f77574d.equals(rVar.f77574d) && Intrinsics.e(this.f77575e, rVar.f77575e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f77574d.hashCode() + androidx.activity.a.e(this.f77573c, (this.b.hashCode() + (this.f77572a.hashCode() * 31)) * 31, 31)) * 31;
        Integer num = this.f77575e;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CompactChildOccurrence(key=");
        sb.append(this.f77572a);
        sb.append(", itemSlot=");
        sb.append(this.b);
        sb.append(", directContext=");
        sb.append(this.f77573c);
        sb.append(", measurement=");
        sb.append(this.f77574d);
        sb.append(", calculatedHeightDp=");
        return a1.l(sb, this.f77575e, ")");
    }
}
