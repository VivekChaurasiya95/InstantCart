package in.swiggy.android.widget.compact.item.v2.compose.factory;

import in.swiggy.android.widget.compose.kit.h0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h0 f69748a;
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f69749c;

    public a(h0 h0Var, Function0 function0, int i2) {
        this.f69748a = h0Var;
        this.b = function0;
        this.f69749c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f69748a == aVar.f69748a && this.b.equals(aVar.b) && this.f69749c == aVar.f69749c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f69749c) + androidx.activity.a.e(this.b, this.f69748a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CompactItemV2ChildSlot(itemSlot=");
        sb.append(this.f69748a);
        sb.append(", directContext=");
        sb.append(this.b);
        sb.append(", calculatedHeightDp=");
        return androidx.camera.camera2.internal.l.r(sb, this.f69749c, ")");
    }
}
