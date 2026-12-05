package in.swiggy.android.accounts.components.ui.screen;

import androidx.compose.animation.c0;
import androidx.compose.animation.core.w1;
import androidx.compose.animation.f0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.a0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.facebook.internal.x;
import in.swiggy.android.compose.screen.host.c6;
import in.swiggy.android.compose.screen.host.j1;
import in.swiggy.android.compose.screen.host.j7;
import in.swiggy.android.compose.screen.host.kc;
import in.swiggy.android.compose.screen.host.r5;
import in.swiggy.android.compose.screen.host.s5;
import in.swiggy.android.dls.compose.filterchip.FilterChipShape;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k0;
import in.swiggy.android.widget.compose.kit.y;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29492a = 2;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f29493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f29494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f29495e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f29496f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f29497g;

    public /* synthetic */ a(j1 j1Var, in.swiggy.android.widget.compose.factory.a aVar, androidx.compose.ui.q qVar, boolean z, androidx.compose.runtime.internal.f fVar, Function1 function1, int i2) {
        this.f29494d = j1Var;
        this.f29495e = aVar;
        this.f29493c = qVar;
        this.b = z;
        this.f29496f = fVar;
        this.f29497g = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f29492a;
        Object obj3 = this.f29496f;
        Object obj4 = this.f29493c;
        Object obj5 = this.f29495e;
        Object obj6 = this.f29494d;
        Object obj7 = this.f29497g;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                v.h(this.b, (Function0) obj6, (Function0) obj5, (String) obj7, (Function0) obj3, (androidx.compose.ui.q) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 1:
                androidx.compose.ui.q qVar = (androidx.compose.ui.q) obj4;
                in.swiggy.android.contextualtriggerkit.models.a aVar = (in.swiggy.android.contextualtriggerkit.models.a) obj3;
                s5 s5Var = (s5) obj7;
                Function0 function0 = (Function0) obj6;
                Function0 function1 = (Function0) obj5;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(1 & iIntValue, (iIntValue & 3) != 2)) {
                    androidx.compose.ui.q qVarE = n2.e(qVar, 1.0f);
                    androidx.compose.animation.core.s sVar = r5.f35503a;
                    f0 f0VarE = c0.e(androidx.compose.animation.core.c.i(1200, 0, sVar, 2), 2);
                    w1 w1VarI = androidx.compose.animation.core.c.i(1200, 0, sVar, 2);
                    androidx.compose.ui.e eVar = androidx.compose.ui.b.o;
                    f0 f0VarA = f0VarE.a(c0.b(w1VarI, eVar, 12));
                    androidx.compose.animation.core.s sVar2 = r5.b;
                    androidx.compose.animation.o.d(this.b, qVarE, f0VarA, c0.f(androidx.compose.animation.core.c.i(in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST, 0, sVar2, 2), 2).a(c0.k(androidx.compose.animation.core.c.i(in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST, 0, sVar2, 2), eVar, 12)), null, androidx.compose.runtime.internal.g.d(-1025768720, new c6(aVar, s5Var, function0, function1, 1), i0Var), i0Var, 200064, 16);
                } else {
                    i0Var.c0();
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                j7.f((j1) obj6, (in.swiggy.android.widget.compose.factory.a) obj5, (androidx.compose.ui.q) obj4, this.b, (androidx.compose.runtime.internal.f) obj3, (Function1) obj7, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(24641));
                break;
            case 3:
                in.swiggy.android.widget.menu.filter.badge.compose.q qVar2 = (in.swiggy.android.widget.menu.filter.badge.compose.q) obj6;
                final in.swiggy.android.widget.compose.factory.a aVar2 = (in.swiggy.android.widget.compose.factory.a) obj5;
                final k0 k0Var = (k0) obj3;
                final y yVar = (y) obj7;
                final y2 y2Var = (y2) obj4;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (!i0Var2.Z(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    i0Var2.c0();
                } else if (this.b) {
                    i0Var2.j0(-1656918982);
                    final int i3 = 0;
                    androidx.compose.runtime.j.a(in.swiggy.android.widget.menu.filter.badge.compose.r.f75304a.a(qVar2), androidx.compose.runtime.internal.g.d(969652136, new Function2() { // from class: in.swiggy.android.compose.screen.host.ya
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj8, Object obj9) {
                            int i4 = i3;
                            androidx.compose.runtime.y2 y2Var2 = y2Var;
                            androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj8;
                            int iIntValue3 = ((Integer) obj9).intValue();
                            switch (i4) {
                                case 0:
                                    androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar3;
                                    if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                        aVar2.a((in.swiggy.android.widget.compose.kit.c2) y2Var2.getValue(), k0Var, yVar, i0Var3, 4144);
                                    } else {
                                        i0Var3.c0();
                                    }
                                    break;
                                default:
                                    androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar3;
                                    if (i0Var4.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                        aVar2.a((in.swiggy.android.widget.compose.kit.c2) y2Var2.getValue(), k0Var, yVar, i0Var4, 4144);
                                    } else {
                                        i0Var4.c0();
                                    }
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var2), i0Var2, 56);
                    i0Var2.s(false);
                } else if (((c2) y2Var.getValue()) instanceof in.swiggy.android.widget.menu.cross.sell.compose.kit.r) {
                    i0Var2.j0(-1656509813);
                    c2 c2Var = (c2) y2Var.getValue();
                    c2Var.getClass();
                    in.swiggy.android.widget.menu.cross.sell.compose.kit.r rVar = (in.swiggy.android.widget.menu.cross.sell.compose.kit.r) c2Var;
                    y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(rVar.f75150h, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
                    i0Var2.g0(-607607989, rVar.f75145c);
                    final int i4 = 1;
                    kc.e(((Boolean) y2VarCollectAsStateWithLifecycle.getValue()).booleanValue(), androidx.compose.runtime.internal.g.d(1766110913, new Function2() { // from class: in.swiggy.android.compose.screen.host.ya
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj8, Object obj9) {
                            int i5 = i4;
                            androidx.compose.runtime.y2 y2Var2 = y2Var;
                            androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj8;
                            int iIntValue3 = ((Integer) obj9).intValue();
                            switch (i5) {
                                case 0:
                                    androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar3;
                                    if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                        aVar2.a((in.swiggy.android.widget.compose.kit.c2) y2Var2.getValue(), k0Var, yVar, i0Var3, 4144);
                                    } else {
                                        i0Var3.c0();
                                    }
                                    break;
                                default:
                                    androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar3;
                                    if (i0Var4.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                        aVar2.a((in.swiggy.android.widget.compose.kit.c2) y2Var2.getValue(), k0Var, yVar, i0Var4, 4144);
                                    } else {
                                        i0Var4.c0();
                                    }
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var2), i0Var2, 48);
                    i0Var2.s(false);
                    i0Var2.s(false);
                } else {
                    i0Var2.j0(-1655650741);
                    aVar2.a((c2) y2Var.getValue(), k0Var, yVar, i0Var2, 4144);
                    i0Var2.s(false);
                }
                break;
            case 4:
                ((Integer) obj2).getClass();
                com.payu.otpparser.d.h((in.swiggy.android.dls.compose.filterchip.dropdown.h) obj5, (in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a) obj3, (androidx.compose.ui.q) obj4, this.b, (FilterChipShape) obj7, (Function0) obj6, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.horizontal.menu.item.v2.compose.d.d((in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.h) obj5, (in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.g) obj3, this.b, (androidx.compose.foundation.interaction.l) obj7, (Function0) obj6, (androidx.compose.ui.q) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(3073));
                break;
            default:
                String str = (String) obj7;
                TextStyleV2 textStyleV2 = (TextStyleV2) obj6;
                TextColor textColor = (TextColor) obj5;
                androidx.compose.ui.q qVar3 = (androidx.compose.ui.q) obj4;
                a0 a0Var = (a0) obj3;
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                i0 i0Var3 = (i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    x.g(str, textStyleV2, textColor, qVar3, 1, null, 0, false, null, this.b, null, a0Var, null, i0Var3, 24576, 0, 5600);
                } else {
                    i0Var3.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ a(in.swiggy.android.dls.compose.filterchip.dropdown.h hVar, in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar, androidx.compose.ui.q qVar, boolean z, FilterChipShape filterChipShape, Function0 function0, int i2) {
        this.f29495e = hVar;
        this.f29496f = aVar;
        this.f29493c = qVar;
        this.b = z;
        this.f29497g = filterChipShape;
        this.f29494d = function0;
    }

    public /* synthetic */ a(in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.h hVar, in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.g gVar, boolean z, androidx.compose.foundation.interaction.l lVar, Function0 function0, androidx.compose.ui.q qVar, int i2) {
        this.f29495e = hVar;
        this.f29496f = gVar;
        this.b = z;
        this.f29497g = lVar;
        this.f29494d = function0;
        this.f29493c = qVar;
    }

    public /* synthetic */ a(String str, TextStyleV2 textStyleV2, TextColor textColor, androidx.compose.ui.q qVar, boolean z, a0 a0Var) {
        this.f29497g = str;
        this.f29494d = textStyleV2;
        this.f29495e = textColor;
        this.f29493c = qVar;
        this.b = z;
        this.f29496f = a0Var;
    }

    public /* synthetic */ a(boolean z, androidx.compose.ui.q qVar, in.swiggy.android.contextualtriggerkit.models.a aVar, s5 s5Var, Function0 function0, Function0 function1) {
        this.b = z;
        this.f29493c = qVar;
        this.f29496f = aVar;
        this.f29497g = s5Var;
        this.f29494d = function0;
        this.f29495e = function1;
    }

    public /* synthetic */ a(boolean z, in.swiggy.android.widget.menu.filter.badge.compose.q qVar, in.swiggy.android.widget.compose.factory.a aVar, k0 k0Var, y yVar, y2 y2Var) {
        this.b = z;
        this.f29494d = qVar;
        this.f29495e = aVar;
        this.f29496f = k0Var;
        this.f29497g = yVar;
        this.f29493c = y2Var;
    }

    public /* synthetic */ a(boolean z, Function0 function0, Function0 function1, String str, Function0 function2, androidx.compose.ui.q qVar, int i2) {
        this.b = z;
        this.f29494d = function0;
        this.f29495e = function1;
        this.f29497g = str;
        this.f29496f = function2;
        this.f29493c = qVar;
    }
}
