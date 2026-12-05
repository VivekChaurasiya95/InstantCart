package androidx.compose.foundation.lazy;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.compose.screen.host.s0;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.widget.dish.compose.kit.j0;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4099a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4100c;

    public /* synthetic */ m(int i2, int i3, Function1 function1) {
        this.f4099a = 8;
        this.f4100c = function1;
        this.b = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f4099a;
        int i3 = this.b;
        Object obj3 = this.f4100c;
        switch (i2) {
            case 0:
                n nVar = (n) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.compose.foundation.lazy.layout.m mVarB = nVar.b.f3898a.b(i3);
                    ((i) mVarB.f4025c).f3895c.invoke(nVar.f4102c, Integer.valueOf(i3 - mVarB.f4024a), i0Var, 0);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                androidx.compose.foundation.lazy.grid.i iVar = (androidx.compose.foundation.lazy.grid.i) obj3;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    androidx.compose.foundation.lazy.layout.m mVarB2 = iVar.b.b.b(i3);
                    ((androidx.compose.foundation.lazy.grid.g) mVarB2.f4025c).f3810d.invoke(androidx.compose.foundation.lazy.grid.j.f3816a, Integer.valueOf(i3 - mVarB2.f4024a), i0Var2, 6);
                } else {
                    i0Var2.c0();
                }
                break;
            case 2:
                androidx.compose.foundation.lazy.staggeredgrid.e eVar = (androidx.compose.foundation.lazy.staggeredgrid.e) obj3;
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    androidx.compose.foundation.lazy.layout.m mVarB3 = eVar.b.f4156a.b(i3);
                    ((androidx.compose.foundation.lazy.staggeredgrid.c) mVarB3.f4025c).f4155c.invoke(androidx.compose.foundation.lazy.staggeredgrid.f.f4159a, Integer.valueOf(i3 - mVarB3.f4024a), i0Var3, 6);
                } else {
                    i0Var3.c0();
                }
                break;
            case 3:
                androidx.compose.foundation.pager.w wVar = (androidx.compose.foundation.pager.w) obj3;
                androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar4;
                if (i0Var4.Z(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    androidx.compose.foundation.lazy.layout.m mVarB4 = wVar.b.h().b(i3);
                    ((androidx.compose.foundation.pager.r) mVarB4.f4025c).b.invoke(androidx.compose.foundation.pager.a0.f4350a, Integer.valueOf(i3 - mVarB4.f4024a), i0Var4, 0);
                } else {
                    i0Var4.c0();
                }
                break;
            case 4:
                ((Integer) obj2).getClass();
                ((androidx.navigation3.runtime.g) obj3).a((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                in.swiggy.address.v5.ui.map.n.a((in.swiggy.address.v5.ui.l) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.cartcrouton.c.e((in.swiggy.dls.componentkit.basecrouton.models.i) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                s0.h((in.swiggy.android.widget.menu.header.compose.kit.a) obj3, androidx.compose.ui.n.b, true, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                org.slf4j.helpers.g.g((Function1) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1), i3);
                break;
            case 9:
                ((Integer) obj2).intValue();
                in.swiggy.android.composer.feature.shoppingList.ui.a.a((Icon) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 10:
                in.swiggy.android.discovery.backToTop.c cVar = (in.swiggy.android.discovery.backToTop.c) obj3;
                in.swiggy.android.tejas.feature.home.model.b bVar = (in.swiggy.android.tejas.feature.home.model.b) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                bVar.getClass();
                in.swiggy.android.discovery.contextualtrigger.triggers.l lVar = cVar.f41646d;
                ObservableBoolean observableBoolean = cVar.n;
                Boolean bool = (Boolean) lVar.f41757d.getValue();
                if ((bool != null ? bool.booleanValue() : false) || cVar.f41647e.f84537m.b || bVar.c() == -1 || cVar.q || i3 - iIntValue5 < bVar.c()) {
                    observableBoolean.f(false);
                } else {
                    if (!observableBoolean.b) {
                        in.swiggy.android.tejas.feature.home.model.b bVar2 = cVar.p;
                        Integer num = cVar.o;
                        in.swiggy.android.composer.feature.referral.ui.e0 e0Var = new in.swiggy.android.composer.feature.referral.ui.e0(cVar, i3, bVar, 5);
                        if (bVar2 != null && num != null) {
                            e0Var.invoke(bVar2, num);
                        }
                    }
                    observableBoolean.f(true);
                }
                break;
            case 11:
                ((Integer) obj2).getClass();
                in.swiggy.android.dls.compose.inputfield.core.s.b((in.swiggy.android.dls.compose.inputfield.model.l) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 12:
                ((Integer) obj2).getClass();
                in.swiggy.android.nudge.callout.compose.internal.d.d((DoTextInfoV2) obj3, i3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(49));
                break;
            case 13:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.widget.background.layout.compose.f) obj3).g((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 14:
                ((Integer) obj2).intValue();
                in.swiggy.android.widget.compact.item.compose.h.g((in.swiggy.android.widget.compact.item.compose.kit.i) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 15:
                ((Integer) obj2).intValue();
                in.swiggy.android.widget.compact.item.v2.compose.g.f((in.swiggy.android.widget.compact.item.v2.compose.kit.j) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 16:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.deal.and.offer.compose.r.l((in.swiggy.android.widget.deal.and.offer.compose.kit.o) obj3, i3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 17:
                ((Integer) obj2).intValue();
                com.facebook.appevents.iap.t.j((j0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 18:
                ((Integer) obj2).intValue();
                in.swiggy.android.widget.grid.dish.first.compose.s0.c((in.swiggy.android.widget.grid.dish.first.compose.kit.b0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((Integer) obj2).intValue();
                in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.g.d((in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.kit.h) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 20:
                ((Integer) obj2).getClass();
                com.facebook.appevents.iap.t.f((in.swiggy.android.widget.label.compose.f) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 21:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.widget.meals.compose.factory.g) obj3).b((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 22:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.menu.cross.sell.compose.i.k((in.swiggy.android.widget.menu.cross.sell.compose.kit.m) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 23:
                ((Integer) obj2).intValue();
                in.swiggy.android.listingkit.e.d((in.swiggy.android.widget.menu.freebie.compose.kit.a) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 24:
                ((Integer) obj2).intValue();
                in.swiggy.android.widget.stacked.widget.compose.v.p((Float) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                androidx.transition.h.p((in.swiggy.android.widget.staggered.grid.compose.kit.h) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ m(in.swiggy.android.dls.compose.inputfield.model.l lVar, int i2) {
        this.f4099a = 11;
        this.f4100c = lVar;
        this.b = i2;
    }

    public /* synthetic */ m(in.swiggy.android.widget.menu.header.compose.kit.a aVar, int i2) {
        this.f4099a = 7;
        this.f4100c = aVar;
        this.b = i2;
    }

    public /* synthetic */ m(Object obj, int i2, int i3) {
        this.f4099a = i3;
        this.f4100c = obj;
        this.b = i2;
    }

    public /* synthetic */ m(Object obj, int i2, int i3, int i4) {
        this.f4099a = i4;
        this.f4100c = obj;
        this.b = i2;
    }
}
