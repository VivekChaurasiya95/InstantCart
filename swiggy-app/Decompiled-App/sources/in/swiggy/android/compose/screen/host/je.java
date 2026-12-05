package in.swiggy.android.compose.screen.host;

import android.content.res.Resources;
import android.view.View;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.dish.compose.kit.DishBadgeSlotPosition;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class je implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35132a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f35133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f35134d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f35135e;

    public /* synthetic */ je(int i2, in.swiggy.android.widget.compose.kit.y yVar, in.swiggy.android.widget.deal.and.offer.compose.kit.l lVar, List list) {
        this.f35132a = 15;
        this.f35134d = lVar;
        this.f35133c = list;
        this.f35135e = yVar;
        this.b = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f35132a;
        int i3 = this.b;
        Object obj3 = this.f35135e;
        Object obj4 = this.f35134d;
        Object obj5 = this.f35133c;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                s0.n((List) obj5, (Function1) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                ag.g((bg) obj5, (Function0) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                in.swiggy.android.dish.dishviewmodels.s.f((in.swiggy.android.compose.search.result.f0) obj5, (Function1) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 3:
                ((Integer) obj2).intValue();
                in.swiggy.android.composer.feature.referral.ui.e.C((in.swiggy.android.composer.feature.referral.data.e1) obj5, (Function2) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.referral.ui.e.y((Function0) obj5, (String) obj4, (Function2) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 5:
                ((Integer) obj2).intValue();
                in.swiggy.android.composer.feature.referral.ui.pop.o.b((String) obj5, (in.swiggy.android.composer.feature.referral.data.a) obj3, (Function1) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.referral.ui.pop.m.e((in.swiggy.android.composer.feature.referral.data.a) obj5, (Function1) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 7:
                ((Integer) obj2).intValue();
                in.swiggy.android.composer.feature.referral.ui.pop.m.n((in.swiggy.android.composer.feature.referral.data.e1) obj5, (Function2) obj3, (Function1) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 8:
                Function0 function0 = (Function0) obj5;
                Resources resources = (Resources) obj4;
                String string = (String) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function1 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function1);
                    } else {
                        i0Var.w0();
                    }
                    Function2 function2 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
                    Function2 function3 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var, kVarM, function3);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    Function2 function4 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
                    Function1 function5 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var, function5);
                    Function2 function6 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var, qVarD, function6);
                    boolean zG = i0Var.g(function0);
                    Object objU = i0Var.U();
                    if (zG || objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.composer.feature.landing.floatingbottom.d(28, function0);
                        i0Var.t0(objU);
                    }
                    androidx.compose.material.f0.h((Function0) objU, in.swiggy.android.composer.utils.a.d(nVar, "shopping_list_back_button"), false, in.swiggy.android.composer.feature.shoppingList.ui.a.f38915a, i0Var, 24576, 12);
                    androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                    int iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function1);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
                    androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
                    androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
                    androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
                    String string2 = resources.getString(in.swiggy.android.composer.d.shopping_list_header);
                    string2.getClass();
                    com.facebook.appevents.codeless.i.a(string2, in.swiggy.android.composer.utils.a.d(nVar, "shopping_list_header"), androidx.compose.ui.text.b1.b(com.google.android.gms.dynamite.f.q0(i0Var).f44742k, com.google.android.gms.dynamite.f.b0(i0Var).B(), 0L, null, null, 0L, 0, 0L, null, null, 16777214), 0, null, 0, false, i0Var, 0, 248);
                    if (string == null) {
                        string = resources.getString(in.swiggy.android.composer.d.items_added, Integer.valueOf(i3));
                        string.getClass();
                    }
                    com.facebook.appevents.codeless.i.a(string, in.swiggy.android.composer.utils.a.d(nVar, "shopping_list_subheader"), androidx.compose.ui.text.b1.b(com.google.android.gms.dynamite.f.q0(i0Var).o, com.google.android.gms.dynamite.f.b0(i0Var).j(), 0L, null, null, 0L, 0, 0L, null, null, 16777214), 0, null, 0, false, i0Var, 0, 248);
                    i0Var.s(true);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                break;
            case 9:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.dodigitalmenu.ui.compose.g) obj5).d((in.swiggy.android.dodigitalmenu.model.l) obj4, (in.swiggy.dls.do_component_kit.floatingProgressWidget.model.a) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 10:
                ((Integer) obj2).getClass();
                k.a.d((in.swiggy.android.feature.vegmode.l) obj5, (View) obj4, (AppType) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 11:
                String str = (String) obj5;
                TextStyleV2 textStyleV2 = (TextStyleV2) obj4;
                TextColor textColor = (TextColor) obj3;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    com.facebook.internal.x.g(str, textStyleV2, textColor, null, this.b, null, 2, false, null, false, null, null, null, i0Var2, 1572864, 0, 8104);
                } else {
                    i0Var2.c0();
                }
                break;
            case 12:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.animated.carousel.compose.p.a((in.swiggy.android.widget.animated.carousel.compose.kit.n) obj5, (Function1) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 13:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.widget.background.layout.compose.f) obj5).f((in.swiggy.android.widget.background.layout.compose.kit.m) obj4, (in.swiggy.android.widget.compose.kit.k0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 14:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.compact.item.compose.h.h((in.swiggy.android.widget.compact.item.compose.kit.i) obj5, (androidx.compose.foundation.interaction.l) obj3, (Function1) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 15:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.deal.and.offer.compose.r.c((in.swiggy.android.widget.deal.and.offer.compose.kit.l) obj4, (List) obj5, (in.swiggy.android.widget.compose.kit.y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 16:
                ((Integer) obj2).getClass();
                androidx.camera.core.impl.utils.executor.i.e((in.swiggy.android.widget.didyoumean.v3.compose.kit.b) obj5, (androidx.compose.ui.q) obj3, (Function0) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 17:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.discovery.card.compose.k.e((in.swiggy.android.widget.discovery.card.compose.kit.o) obj5, (Function0) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 18:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.discovery.card.compose.k.c((in.swiggy.android.widget.discovery.card.compose.kit.k) obj5, (Function1) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.discovery.facets.compose.q.g((in.swiggy.android.widget.discovery.facets.compose.kit.b) obj5, (Function0) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 20:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.instamart.item.kit.marker.c.a((DishBadgeSlotPosition) obj5, (androidx.compose.ui.q) obj3, (androidx.compose.foundation.layout.g) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(7), this.b);
                break;
            case 21:
                ((Integer) obj2).intValue();
                in.swiggy.android.widget.dish.compose.t.H((in.swiggy.android.widget.dish.compose.kit.x) obj5, (BusinessLine) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 22:
                ((Integer) obj2).getClass();
                com.google.android.play.core.splitinstall.o.h((in.swiggy.android.widget.explore.full.menu.compose.kit.e) obj5, (Function1) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 23:
                ((Integer) obj2).getClass();
                com.payu.otpparser.d.k((androidx.compose.foundation.layout.v) obj5, (in.swiggy.android.widget.grid.compose.g) obj3, (Function1) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 24:
                ((Integer) obj2).getClass();
                in.swiggy.android.discovery.services.b0.b((in.swiggy.android.widget.grid.dinersone.restaurant.compose.kit.d) obj5, (in.swiggy.android.widget.compose.kit.y) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 25:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.restaurant.collection.item.compose.c.c((in.swiggy.android.widget.grid.restaurant.collection.item.compose.f) obj5, (Function0) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 26:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.horizontal.menu.item.compose.f.l((String) obj5, (in.swiggy.android.dls.imageloading.c) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.horizontal.menu.item.compose.f.b((in.swiggy.android.widget.horizontal.menu.item.compose.kit.w) obj5, (Function1) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 28:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.horizontal.menu.item.v2.compose.d.b((in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.u) obj5, (Function1) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.im.cross.sell.compose.f.e((in.swiggy.android.widget.im.cross.sell.compose.kit.d) obj5, (in.swiggy.android.widget.compose.kit.y) obj4, (androidx.compose.runtime.internal.f) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ je(DishBadgeSlotPosition dishBadgeSlotPosition, androidx.compose.ui.q qVar, androidx.compose.foundation.layout.g gVar, int i2, int i3) {
        this.f35132a = 20;
        this.f35133c = dishBadgeSlotPosition;
        this.f35135e = qVar;
        this.f35134d = gVar;
        this.b = i3;
    }

    public /* synthetic */ je(Object obj, Object obj2, Object obj3, int i2, int i3) {
        this.f35132a = i3;
        this.f35133c = obj;
        this.f35134d = obj2;
        this.f35135e = obj3;
        this.b = i2;
    }

    public /* synthetic */ je(Object obj, Object obj2, kotlin.f fVar, int i2, int i3) {
        this.f35132a = i3;
        this.f35133c = obj;
        this.f35135e = obj2;
        this.f35134d = fVar;
        this.b = i2;
    }
}
