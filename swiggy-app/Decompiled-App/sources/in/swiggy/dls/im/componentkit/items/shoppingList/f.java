package in.swiggy.dls.im.componentkit.items.shoppingList;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f84017a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f84018c;

    public f(Function1 function1, boolean z, boolean z2) {
        this.f84017a = z;
        this.b = z2;
        this.f84018c = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f84017a == fVar.f84017a && this.b == fVar.b && this.f84018c.equals(fVar.f84018c);
    }

    public final int hashCode() {
        return this.f84018c.hashCode() + w.c(Boolean.hashCode(this.f84017a) * 31, 31, this.b);
    }

    public final String toString() {
        return androidx.activity.a.q(x0.q("ShoppingListItemCheckDataModel(showCheckBox=", ", checked=", ", onCheckChange=", this.f84017a, this.b), this.f84018c, ")");
    }
}
