package androidx.compose.material;

import androidx.compose.ui.state.ToggleableState;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class y implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6076a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f6077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f6078d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6079e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6080f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f6081g;

    public /* synthetic */ y(List list, int i2, boolean z, String str, Function0 function0, Function2 function2, int i3) {
        this.f6076a = 9;
        this.f6078d = list;
        this.b = i2;
        this.f6077c = z;
        this.f6080f = str;
        this.f6079e = function0;
        this.f6081g = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f6076a;
        int i3 = this.b;
        Object obj3 = this.f6081g;
        Object obj4 = this.f6079e;
        Object obj5 = this.f6080f;
        Object obj6 = this.f6078d;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(i3 | 1);
                f0.o((ToggleableState) obj6, (Function0) obj4, (androidx.compose.ui.q) obj5, this.f6077c, (n0) obj3, (androidx.compose.runtime.m) obj, iT);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(1);
                in.swiggy.android.orderdetails.utils.b.d((in.swiggy.android.atlas.polygon.b) obj6, this.b, this.f6077c, (androidx.compose.ui.graphics.a0) obj4, (androidx.compose.ui.graphics.a0) obj5, (Function1) obj3, (androidx.compose.runtime.m) obj, iT2);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iT3 = androidx.compose.runtime.j.t(i3 | 1);
                in.swiggy.android.compose.screen.host.g4.b((in.swiggy.android.widget.compose.kit.h0) obj6, (in.swiggy.android.widget.compose.factory.a) obj4, (in.swiggy.android.widget.compose.kit.k0) obj3, this.f6077c, (androidx.compose.ui.q) obj5, (androidx.compose.runtime.m) obj, iT3);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iT4 = androidx.compose.runtime.j.t(i3 | 1);
                in.swiggy.android.compose.screen.host.s0.f((in.swiggy.android.compose.screen.host.f5) obj6, this.f6077c, (Function0) obj4, (Function0) obj3, (androidx.compose.ui.q) obj5, (androidx.compose.runtime.m) obj, iT4);
                break;
            case 4:
                ((Integer) obj2).getClass();
                int iT5 = androidx.compose.runtime.j.t(1);
                in.swiggy.android.widget.grid.rxcards.view.di.b.w((androidx.compose.ui.q) obj5, (androidx.compose.ui.graphics.z0) obj6, this.b, this.f6077c, (String) obj4, (Function1) obj3, (androidx.compose.runtime.m) obj, iT5);
                break;
            case 5:
                ((Integer) obj2).getClass();
                int iT6 = androidx.compose.runtime.j.t(i3 | 1);
                in.swiggy.android.instamart.discovery.landing.compose.screen.t1.f((in.swiggy.android.instamart.discovery.landing.compose.screen.g2) obj6, (in.swiggy.android.instamart.discovery.landing.compose.screen.x1) obj4, this.f6077c, (androidx.compose.foundation.lazy.grid.y) obj5, (List) obj3, (androidx.compose.runtime.m) obj, iT6);
                break;
            case 6:
                ((Integer) obj2).getClass();
                int iT7 = androidx.compose.runtime.j.t(1);
                in.swiggy.android.widget.entity.masthead.compose.m.a((in.swiggy.android.widget.entity.masthead.compose.kit.i) obj6, this.b, this.f6077c, (Function0) obj4, (Function0) obj5, (Function0) obj3, (androidx.compose.runtime.m) obj, iT7);
                break;
            case 7:
                ((Integer) obj2).getClass();
                int iT8 = androidx.compose.runtime.j.t(i3 | 1);
                in.swiggy.android.widget.horizontal.menu.item.v2.compose.d.j((in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.u) obj6, this.f6077c, (ArrayList) obj4, (ArrayList) obj3, (androidx.compose.ui.q) obj5, (androidx.compose.runtime.m) obj, iT8);
                break;
            case 8:
                ((Integer) obj2).getClass();
                int iT9 = androidx.compose.runtime.j.t(1);
                in.swiggy.android.widget.rdg.compose.f.c((in.swiggy.android.widget.rdg.compose.kit.h) obj6, this.b, this.f6077c, (Function0) obj4, (in.swiggy.android.widget.compose.kit.k0) obj5, (in.swiggy.android.widget.compose.kit.y) obj3, (androidx.compose.runtime.m) obj, iT9);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT10 = androidx.compose.runtime.j.t(1);
                in.swiggy.android.widget.rig.compose.t0.n((List) obj6, this.b, this.f6077c, (String) obj5, (Function0) obj4, (Function2) obj3, (androidx.compose.runtime.m) obj, iT10);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ y(ToggleableState toggleableState, Function0 function0, androidx.compose.ui.q qVar, boolean z, n0 n0Var, int i2) {
        this.f6076a = 0;
        this.f6078d = toggleableState;
        this.f6079e = function0;
        this.f6080f = qVar;
        this.f6077c = z;
        this.f6081g = n0Var;
        this.b = i2;
    }

    public /* synthetic */ y(in.swiggy.android.instamart.discovery.landing.compose.screen.g2 g2Var, in.swiggy.android.instamart.discovery.landing.compose.screen.x1 x1Var, boolean z, androidx.compose.foundation.lazy.grid.y yVar, List list, int i2) {
        this.f6076a = 5;
        this.f6078d = g2Var;
        this.f6079e = x1Var;
        this.f6077c = z;
        this.f6080f = yVar;
        this.f6081g = list;
        this.b = i2;
    }

    public /* synthetic */ y(in.swiggy.android.widget.compose.kit.h0 h0Var, in.swiggy.android.widget.compose.factory.a aVar, in.swiggy.android.widget.compose.kit.k0 k0Var, boolean z, androidx.compose.ui.q qVar, int i2) {
        this.f6076a = 2;
        this.f6078d = h0Var;
        this.f6079e = aVar;
        this.f6081g = k0Var;
        this.f6077c = z;
        this.f6080f = qVar;
        this.b = i2;
    }

    public /* synthetic */ y(Object obj, int i2, boolean z, Object obj2, Object obj3, Object obj4, int i3, int i4) {
        this.f6076a = i4;
        this.f6078d = obj;
        this.b = i2;
        this.f6077c = z;
        this.f6079e = obj2;
        this.f6080f = obj3;
        this.f6081g = obj4;
    }

    public /* synthetic */ y(Object obj, boolean z, Object obj2, Object obj3, androidx.compose.ui.q qVar, int i2, int i3) {
        this.f6076a = i3;
        this.f6078d = obj;
        this.f6077c = z;
        this.f6079e = obj2;
        this.f6081g = obj3;
        this.f6080f = qVar;
        this.b = i2;
    }

    public /* synthetic */ y(androidx.compose.ui.q qVar, androidx.compose.ui.graphics.z0 z0Var, int i2, boolean z, String str, Function1 function1, int i3) {
        this.f6076a = 4;
        this.f6080f = qVar;
        this.f6078d = z0Var;
        this.b = i2;
        this.f6077c = z;
        this.f6079e = str;
        this.f6081g = function1;
    }
}
