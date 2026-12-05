package in.swiggy.android.compose.instamart.giftcard.customization.ui;

import androidx.compose.foundation.lazy.grid.y;
import androidx.compose.ui.q;
import in.swiggy.android.compose.screen.host.kc;
import in.swiggy.android.widget.cart.crouton.compose.u;
import in.swiggy.android.widget.restaurant.card.compose.t1;
import in.swiggy.android.widget.restaurant.card.compose.x1;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33257a = 0;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f33258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f33259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f33260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f33261f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f33262g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f33263h;

    public /* synthetic */ e(in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.j jVar, Function0 function0, Function0 function1, boolean z, boolean z2, boolean z3, q qVar, int i2) {
        this.f33260e = jVar;
        this.f33261f = function0;
        this.f33262g = function1;
        this.b = z;
        this.f33258c = z2;
        this.f33259d = z3;
        this.f33263h = qVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f33257a;
        Object obj3 = this.f33263h;
        Object obj4 = this.f33262g;
        Object obj5 = this.f33261f;
        Object obj6 = this.f33260e;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(221193);
                n.f((in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.j) obj6, (Function0) obj5, (Function0) obj4, this.b, this.f33258c, this.f33259d, (q) obj3, (androidx.compose.runtime.m) obj, iT);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(1);
                kc.g((Map) obj6, (Map) obj5, (y) obj4, (List) obj3, this.b, this.f33258c, this.f33259d, (androidx.compose.runtime.m) obj, iT2);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iT3 = androidx.compose.runtime.j.t(196609);
                u.a((in.swiggy.android.widget.cart.crouton.compose.kit.k) obj6, this.b, this.f33258c, (Function0) obj5, (Function0) obj4, (q) obj3, this.f33259d, (androidx.compose.runtime.m) obj, iT3);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT4 = androidx.compose.runtime.j.t(1);
                ((t1) obj6).h((x1) obj5, this.b, this.f33258c, this.f33259d, (in.swiggy.android.widget.compose.kit.y) obj4, (q) obj3, (androidx.compose.runtime.m) obj, iT4);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ e(in.swiggy.android.widget.cart.crouton.compose.kit.k kVar, boolean z, boolean z2, Function0 function0, Function0 function1, q qVar, boolean z3, int i2) {
        this.f33260e = kVar;
        this.b = z;
        this.f33258c = z2;
        this.f33261f = function0;
        this.f33262g = function1;
        this.f33263h = qVar;
        this.f33259d = z3;
    }

    public /* synthetic */ e(t1 t1Var, x1 x1Var, boolean z, boolean z2, boolean z3, in.swiggy.android.widget.compose.kit.y yVar, q qVar, int i2) {
        this.f33260e = t1Var;
        this.f33261f = x1Var;
        this.b = z;
        this.f33258c = z2;
        this.f33259d = z3;
        this.f33262g = yVar;
        this.f33263h = qVar;
    }

    public /* synthetic */ e(Map map, Map map2, y yVar, List list, boolean z, boolean z2, boolean z3, int i2) {
        this.f33260e = map;
        this.f33261f = map2;
        this.f33262g = yVar;
        this.f33263h = list;
        this.b = z;
        this.f33258c = z2;
        this.f33259d = z3;
    }
}
