package in.swiggy.android.widget.dish.compose.kit;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.feature.dishfirst.a f70940a;
    public final DishFirstCartMutation b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f70941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f70942d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f70943e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f70944f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f70945g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function1 f70946h;

    public /* synthetic */ r(in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, DishFirstCartMutation dishFirstCartMutation, String str, Function0 function0, in.swiggy.android.widget.grid.dish.first.compose.factory.i iVar, in.swiggy.android.widget.page.section.navigator.compose.factory.a aVar2, int i2) {
        this(aVar, dishFirstCartMutation, str, (i2 & 8) != 0, true, (i2 & 32) != 0 ? new in.swiggy.android.track.v4.service.a0(29) : function0, (i2 & 64) != 0 ? new q(0) : iVar, (i2 & 128) != 0 ? new in.swiggy.android.widget.didyoumean.v3.compose.factory.a(16) : aVar2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Intrinsics.e(this.f70940a, rVar.f70940a) && this.b == rVar.b && Intrinsics.e(this.f70941c, rVar.f70941c) && this.f70942d == rVar.f70942d && this.f70943e == rVar.f70943e && Intrinsics.e(this.f70944f, rVar.f70944f) && Intrinsics.e(this.f70945g, rVar.f70945g) && Intrinsics.e(this.f70946h, rVar.f70946h);
    }

    public final int hashCode() {
        return this.f70946h.hashCode() + androidx.activity.a.e(this.f70945g, androidx.activity.a.e(this.f70944f, defpackage.w.c(defpackage.w.c(defpackage.w.b((this.b.hashCode() + (this.f70940a.hashCode() * 31)) * 31, 31, this.f70941c), 31, this.f70942d), 31, this.f70943e), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DishFirstCartMutationRequest(item=");
        sb.append(this.f70940a);
        sb.append(", mutation=");
        sb.append(this.b);
        sb.append(", dietaryFilterClassifier=");
        androidx.compose.ui.unit.a.A(sb, this.f70941c, ", setCartRequestContext=", this.f70942d, ", valueMealGuardEnabled=");
        sb.append(this.f70943e);
        sb.append(", onAccepted=");
        sb.append(this.f70944f);
        sb.append(", onDispatched=");
        sb.append(this.f70945g);
        sb.append(", onRegularItemIncremented=");
        sb.append(this.f70946h);
        sb.append(")");
        return sb.toString();
    }

    public r(in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, DishFirstCartMutation dishFirstCartMutation, String str, boolean z, boolean z2, Function0 function0, Function0 function1, Function1 function2) {
        aVar.getClass();
        dishFirstCartMutation.getClass();
        str.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        this.f70940a = aVar;
        this.b = dishFirstCartMutation;
        this.f70941c = str;
        this.f70942d = z;
        this.f70943e = z2;
        this.f70944f = function0;
        this.f70945g = function1;
        this.f70946h = function2;
    }
}
