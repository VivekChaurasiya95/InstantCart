package in.swiggy.android.composer.feature.shoppingList.data;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.y2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f38902a;
    public final y2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f38903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f38904d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f38905e;

    public c(ArrayList arrayList, h1 h1Var, Function0 function0, Function1 function1, Function1 function2) {
        arrayList.getClass();
        h1Var.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        this.f38902a = arrayList;
        this.b = h1Var;
        this.f38903c = function0;
        this.f38904d = function1;
        this.f38905e = function2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f38902a, cVar.f38902a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f38903c, cVar.f38903c) && Intrinsics.e(this.f38904d, cVar.f38904d) && Intrinsics.e(this.f38905e, cVar.f38905e);
    }

    public final int hashCode() {
        return this.f38905e.hashCode() + androidx.activity.a.b(androidx.activity.a.e(this.f38903c, (this.b.hashCode() + (this.f38902a.hashCode() * 31)) * 31, 31), 31, this.f38904d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShoppingListScreenData(listItems=");
        sb.append(this.f38902a);
        sb.append(", focusIndex=");
        sb.append(this.b);
        sb.append(", onBackPress=");
        sb.append(this.f38903c);
        sb.append(", showSnackBar=");
        sb.append(this.f38904d);
        sb.append(", openShoppingListResults=");
        return androidx.activity.a.q(sb, this.f38905e, ")");
    }
}
