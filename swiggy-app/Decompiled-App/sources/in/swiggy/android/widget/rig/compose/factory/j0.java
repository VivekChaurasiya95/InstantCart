package in.swiggy.android.widget.rig.compose.factory;

import androidx.appcompat.widget.a1;
import in.swiggy.android.widget.rig.compose.kit.o1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77516a;
    public final in.swiggy.android.widget.compose.kit.h0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f77517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o1 f77518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f77519e;

    public j0(String str, in.swiggy.android.widget.compose.kit.h0 h0Var, Function0 function0, o1 o1Var, Integer num) {
        this.f77516a = str;
        this.b = h0Var;
        this.f77517c = function0;
        this.f77518d = o1Var;
        this.f77519e = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j0) {
            j0 j0Var = (j0) obj;
            if (this.f77516a.equals(j0Var.f77516a) && this.b == j0Var.b && this.f77517c.equals(j0Var.f77517c) && this.f77518d.equals(j0Var.f77518d) && Intrinsics.e(this.f77519e, j0Var.f77519e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f77518d.hashCode() + androidx.activity.a.e(this.f77517c, (this.b.hashCode() + (this.f77516a.hashCode() * 31)) * 31, 31)) * 31;
        Integer num = this.f77519e;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CompactChildOccurrence(key=");
        sb.append(this.f77516a);
        sb.append(", itemSlot=");
        sb.append(this.b);
        sb.append(", directContext=");
        sb.append(this.f77517c);
        sb.append(", measurement=");
        sb.append(this.f77518d);
        sb.append(", calculatedHeightDp=");
        return a1.l(sb, this.f77519e, ")");
    }
}
