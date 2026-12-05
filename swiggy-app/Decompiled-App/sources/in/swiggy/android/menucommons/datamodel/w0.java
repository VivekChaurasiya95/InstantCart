package in.swiggy.android.menucommons.datamodel;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class w0 extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f56111a;
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f56112c;

    public w0(String str, Function0 function0, Function0 function1) {
        str.getClass();
        this.f56111a = str;
        this.b = function0;
        this.f56112c = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) obj;
        return Intrinsics.e(this.f56111a, w0Var.f56111a) && this.b.equals(w0Var.b) && this.f56112c.equals(w0Var.f56112c);
    }

    public final int hashCode() {
        return this.f56112c.hashCode() + androidx.activity.a.e(this.b, this.f56111a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShowMroCartReplaceForGroupOrder(restaurantId=");
        sb.append(this.f56111a);
        sb.append(", refreshMenu=");
        sb.append(this.b);
        sb.append(", onConfirm=");
        return com.swiggy.assure.v1.x0.o(sb, this.f56112c, ")");
    }
}
