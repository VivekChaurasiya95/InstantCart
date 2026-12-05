package in.swiggy.android.dls.compose.filterchip.dropdown;

import androidx.compose.animation.core.d1;
import androidx.compose.animation.p;
import androidx.compose.runtime.i0;
import androidx.compose.ui.layout.j1;
import in.swiggy.android.dls.compose.filterchip.FilterChipShape;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class l implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1 f44236a;
    public final /* synthetic */ h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a f44237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f44238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FilterChipShape f44239e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function0 f44240f;

    public l(Function1 function1, h hVar, in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar, boolean z, FilterChipShape filterChipShape, Function0 function0) {
        this.f44236a = function1;
        this.b = hVar;
        this.f44237c = aVar;
        this.f44238d = z;
        this.f44239e = filterChipShape;
        this.f44240f = function0;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ((Number) obj3).intValue();
        ((p) obj).getClass();
        i0 i0Var = (i0) ((androidx.compose.runtime.m) obj2);
        i0Var.j0(5004770);
        Function1 function1 = this.f44236a;
        boolean zG = i0Var.g(function1);
        Object objU = i0Var.U();
        if (zG || objU == androidx.compose.runtime.l.f6605a) {
            objU = new d1(25, function1);
            i0Var.t0(objU);
        }
        i0Var.s(false);
        com.payu.otpparser.d.h(this.b, this.f44237c, j1.b(androidx.compose.ui.n.b, (Function1) objU), this.f44238d, this.f44239e, this.f44240f, i0Var, 0);
        return Unit.f87273a;
    }
}
