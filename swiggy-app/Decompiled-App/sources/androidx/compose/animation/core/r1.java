package androidx.compose.animation.core;

import androidx.compose.foundation.layout.z2;
import androidx.compose.runtime.y2;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.screen.host.uf;
import in.swiggy.android.dls.compose.filterchip.FilterChipShape;
import in.swiggy.android.dls.filterchip.FilterUiSize;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r1 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2645a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f2649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f2650g;

    public /* synthetic */ r1(androidx.compose.runtime.h1 h1Var, androidx.compose.runtime.h1 h1Var2, androidx.compose.runtime.h1 h1Var3, int i2, String str, Function0 function0, int i3) {
        this.f2645a = 5;
        this.f2646c = h1Var;
        this.f2647d = h1Var2;
        this.f2648e = h1Var3;
        this.b = i2;
        this.f2649f = str;
        this.f2650g = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f2645a;
        Object obj3 = this.f2649f;
        Object obj4 = this.f2648e;
        int i3 = this.b;
        Object obj5 = this.f2650g;
        Object obj6 = this.f2647d;
        Object obj7 = this.f2646c;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(i3 | 1);
                u1.a((q1) obj7, (n1) obj6, this.f2648e, this.f2649f, (b0) obj5, (androidx.compose.runtime.m) obj, iT);
                break;
            case 1:
                ((Integer) obj2).getClass();
                z2.b((androidx.compose.ui.q) obj7, (androidx.compose.foundation.layout.g) obj6, (androidx.compose.foundation.layout.j) obj4, (androidx.compose.foundation.layout.z0) obj3, (androidx.compose.runtime.internal.f) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(i3) | 1;
                ((androidx.compose.runtime.internal.f) obj7).j(this.f2648e, this.f2649f, this.f2647d, this.f2650g, (androidx.compose.runtime.m) obj, iT2);
                break;
            case 3:
                ((Integer) obj2).getClass();
                in.swiggy.android.dish.dishviewmodels.h0.j((androidx.compose.ui.q) obj7, (androidx.compose.foundation.lazy.d0) obj6, (List) obj4, (String) obj3, (in.swiggy.address.requestAddress.actionHandler.a) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                uf.f((kotlinx.collections.immutable.b) obj7, (in.swiggy.android.widget.compose.factory.a) obj6, (in.swiggy.android.widget.menu.cross.sell.compose.factory.f) obj4, (in.swiggy.android.widget.compose.kit.h0) obj3, (androidx.compose.ui.q) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                int iT3 = androidx.compose.runtime.j.t(439);
                in.swiggy.android.composer.feature.referral.ui.c.l((androidx.compose.runtime.h1) obj7, (androidx.compose.runtime.h1) obj6, (androidx.compose.runtime.h1) obj4, this.b, (String) obj3, (Function0) obj5, (androidx.compose.runtime.m) obj, iT3);
                break;
            case 6:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.referral.ui.pop.m.b((androidx.compose.ui.q) obj7, (in.swiggy.android.composer.feature.referral.data.b) obj6, (Function2) obj4, (String) obj3, (Function1) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                in.swiggy.android.dls.compose.filterchip.dropdown.n.b((in.swiggy.android.dls.compose.filterchip.dropdown.h) obj7, (FilterUiSize) obj6, (FilterChipShape) obj4, (androidx.compose.ui.q) obj3, (Haptic) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                in.swiggy.android.header_widget.ui.w.a((in.swiggy.android.header_widget.data.a) obj7, (Function0) obj6, (Function1) obj4, (Function0) obj3, (androidx.compose.ui.q) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 9:
                List list = (List) obj3;
                ((Integer) obj2).getClass();
                int iT4 = androidx.compose.runtime.j.t(i3 | 1);
                in.swiggy.android.track.v4.ui.orderinfo.widgets.e.f(iT4, (androidx.compose.runtime.m) obj, (String) obj7, (String) obj6, list, (Function0) obj4, (Function1) obj5);
                break;
            case 10:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.dish.compose.t.m((in.swiggy.android.widget.dish.compose.kit.a0) obj7, (androidx.compose.ui.q) obj6, (Function0) obj4, (Function0) obj3, (Function0) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.dish.first.compose.j.g((String) obj7, (String) obj6, (TextStyleV2) obj4, (TextColor) obj3, (androidx.compose.ui.q) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 12:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.dish.first.compose.t.b((in.swiggy.android.widget.grid.dish.first.compose.kit.m) obj7, (Function0) obj6, (Function0) obj4, (Function0) obj3, (Function0) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 13:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.open.item.v4.compose.i0.b((in.swiggy.android.widget.grid.open.item.v4.compose.kit.j) obj7, (Function1) obj6, (y2) obj4, (Function1) obj3, (androidx.compose.ui.q) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 14:
                ((Integer) obj2).getClass();
                in.swiggy.android.orderdetails.utils.b.c((in.swiggy.android.widget.menu.vertical.item.compose.kit.e) obj7, (androidx.compose.ui.q) obj6, (Function0) obj4, (Function0) obj3, (Function0) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 15:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.rdg.compose.f.a((in.swiggy.android.widget.rdg.compose.kit.j) obj7, (androidx.compose.ui.q) obj6, (in.swiggy.android.widget.compose.kit.k0) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (Function0) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 16:
                ((Integer) obj2).intValue();
                in.swiggy.android.widget.rdg.compose.f.d((in.swiggy.android.widget.rdg.compose.kit.j) obj7, (in.swiggy.android.widget.compose.kit.k0) obj6, (in.swiggy.android.widget.compose.kit.y) obj4, (Function0) obj3, (int[]) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 17:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.widget.restaurant.card.compose.t1) obj7).i((String) obj6, (String) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (androidx.compose.ui.q) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 18:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.rig.compose.q.g((in.swiggy.android.widget.rig.compose.kit.m) obj7, (Function1) obj6, (androidx.compose.ui.q) obj4, (in.swiggy.android.widget.compose.kit.k0) obj3, (Function0) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.rig.compose.c0.s((in.swiggy.android.widget.rig.compose.kit.w) obj7, (Function1) obj6, (androidx.compose.ui.q) obj4, (in.swiggy.android.widget.compose.kit.k0) obj3, (Function0) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 20:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.rig.compose.y0.a((in.swiggy.android.widget.rig.compose.kit.r1) obj7, (Function1) obj6, (androidx.compose.ui.q) obj4, (in.swiggy.android.widget.compose.kit.k0) obj3, (Function0) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 21:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.rig.compose.i1.a((in.swiggy.android.widget.rig.compose.kit.z1) obj7, (Function1) obj6, (androidx.compose.ui.q) obj4, (in.swiggy.android.widget.compose.kit.k0) obj3, (Function0) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 22:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.searchlanding.loading.compose.j.e((in.swiggy.android.widget.searchlanding.loading.compose.f) obj7, (Function1) obj6, (String) obj4, (androidx.compose.ui.q) obj3, (in.swiggy.android.widget.searchlanding.loading.compose.c) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 23:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.searchsuggestion.loading.compose.l.e((in.swiggy.android.widget.searchsuggestion.loading.compose.k) obj7, (Function1) obj6, (String) obj4, (androidx.compose.ui.q) obj3, (in.swiggy.android.widget.searchsuggestion.loading.compose.e) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 24:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.stacked.widget.compose.v.k((in.swiggy.android.widget.stacked.widget.compose.kit.q) obj7, (String) obj6, (in.swiggy.android.widget.compose.kit.y) obj4, (in.swiggy.android.widget.compose.factory.a) obj3, (Float) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.stacked.widget.compose.v.t((in.swiggy.android.widget.stacked.widget.compose.kit.q) obj7, (String) obj6, (in.swiggy.android.widget.compose.kit.y) obj4, (in.swiggy.android.widget.compose.factory.a) obj3, (BusinessLine) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ r1(androidx.compose.runtime.internal.f fVar, Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.f2645a = 2;
        this.f2646c = fVar;
        this.f2648e = obj;
        this.f2649f = obj2;
        this.f2647d = obj3;
        this.f2650g = obj4;
        this.b = i2;
    }

    public /* synthetic */ r1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i2, int i3) {
        this.f2645a = i3;
        this.f2646c = obj;
        this.f2647d = obj2;
        this.f2648e = obj3;
        this.f2649f = obj4;
        this.f2650g = obj5;
        this.b = i2;
    }
}
