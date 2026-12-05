package in.swiggy.android.dodigitalmenu.ui.bottomsheet.screen;

import androidx.compose.animation.p;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.z;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.z2;
import androidx.compose.ui.draw.h;
import androidx.compose.ui.j;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import com.facebook.internal.x;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.AnimatedCarouselCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.track.v4.data.trackactions.g;
import in.swiggy.android.widget.dish.compose.kit.n0;
import in.swiggy.android.widget.dish.compose.kit.u;
import in.swiggy.dls.dodigitalmenu.f;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46102a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f46103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f46104d;

    public /* synthetic */ b(int i2, h1 h1Var, g gVar) {
        this.f46102a = 1;
        this.f46103c = gVar;
        this.b = i2;
        this.f46104d = h1Var;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i2 = this.f46102a;
        int i3 = this.b;
        Object obj4 = this.f46104d;
        Object obj5 = this.f46103c;
        switch (i2) {
            case 0:
                in.swiggy.android.dodigitalmenu.ui.bottomsheet.state.a aVar = (in.swiggy.android.dodigitalmenu.ui.bottomsheet.state.a) obj5;
                String str = (String) obj4;
                m mVar = (m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((j2) obj).getClass();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 17) != 16)) {
                    if (aVar.f46108e) {
                        i0Var.j0(-886939180);
                    } else {
                        i0Var.j0(-877054489);
                        x.g(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, f.confirm_pin), TextStyleV2.BODY1_NEUTRAL_BOLD, str.length() == i3 ? TextColor.TEXT_COLOR_BUTTON_PRIMARY : TextColor.TEXT_COLOR_DISABLED, null, 0, null, 0, false, null, false, null, null, null, i0Var, 48, 0, 8184);
                    }
                    i0Var.s(false);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                g gVar = (g) obj5;
                h1 h1Var = (h1) obj4;
                m mVar2 = (m) obj2;
                ((Integer) obj3).getClass();
                ((p) obj).getClass();
                a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, mVar2, 0);
                i0 i0Var2 = (i0) mVar2;
                int iHashCode = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                n nVar = n.b;
                q qVarD = j.d(mVar2, nVar);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                i0 i0Var3 = (i0) mVar2;
                i0Var3.n0();
                if (i0Var3.S) {
                    i0Var3.l(function0);
                } else {
                    i0Var3.w0();
                }
                androidx.compose.runtime.j.r(mVar2, a0VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(mVar2, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(mVar2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(mVar2, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(mVar2, qVarD, androidx.compose.ui.node.f.f7794d);
                Object objU = i0Var3.U();
                w0 w0Var = l.f6605a;
                if (objU == w0Var) {
                    objU = androidx.camera.camera2.internal.l.e(i0Var3);
                }
                androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
                boolean zI = i0Var3.i(gVar);
                Object objU2 = i0Var3.U();
                if (zI || objU2 == w0Var) {
                    objU2 = new in.swiggy.android.track.v4.ui.orderinfo.widgets.c(1, h1Var, gVar);
                    i0Var3.t0(objU2);
                }
                q qVarI = androidx.compose.foundation.p.i(nVar, lVar, null, false, null, null, (Function0) objU2, 28);
                i0Var3.j0(1043118094);
                z2 z2Var = e0.f44707a;
                d0 d0Var = (d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var3, false, (d0) i0Var3.k(z2Var), 1043118094, z2Var);
                i0Var3.s(false);
                d0Var.getClass();
                q qVarO = k.o(qVarI, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
                TextColor textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                x.g(in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.track.n.track_actions_more_items, new Object[]{Integer.valueOf(i3)}, mVar2), TextStyleV2.BODY3_NEUTRAL_REGULAR, textColor, h.a(qVarO, new androidx.compose.foundation.text.c(androidx.compose.ui.text.android.k.e(textColor, mVar2), 19)), 0, null, 0, false, null, false, null, null, null, mVar2, 432, 0, 8176);
                i0Var3.s(true);
                break;
            case 2:
                AnimatedCarouselCardEntity animatedCarouselCardEntity = (AnimatedCarouselCardEntity) obj4;
                MenuItemV2Entity menuItemV2Entity = (MenuItemV2Entity) obj;
                double dDoubleValue = ((Double) obj2).doubleValue();
                Double d2 = (Double) obj3;
                d2.getClass();
                menuItemV2Entity.getClass();
                Function1 function1 = ((in.swiggy.android.widget.compose.kit.h) obj5).p;
                MenuItem menuItem = menuItemV2Entity.getData().getMenuItem();
                if (menuItem.mIsMealItem) {
                    menuItem.mPrice = dDoubleValue;
                    menuItem.mFinalPrice = d2;
                }
                Restaurant restaurant = menuItemV2Entity.getData().getRestaurant();
                String str2 = menuItemV2Entity.getData().getMenuItem().mId;
                function1.invoke(new n0(menuItem, restaurant, (AnalyticsData) null, (in.swiggy.android.tejas.commons.feature.dishfirst.a) null, new u(str2 == null ? "" : str2, animatedCarouselCardEntity.getWidgetId(), (String) null, this.b, 0, false, menuItemV2Entity.getData().getMenuItem().mName, 112), 24));
                break;
            default:
                in.swiggy.android.widget.compose.kit.m mVar3 = (in.swiggy.android.widget.compose.kit.m) obj5;
                AnalyticsData analyticsData = (AnalyticsData) obj4;
                MenuItemV2Entity menuItemV2Entity2 = (MenuItemV2Entity) obj;
                double dDoubleValue2 = ((Double) obj2).doubleValue();
                Double d3 = (Double) obj3;
                d3.getClass();
                menuItemV2Entity2.getClass();
                Function1 function2 = mVar3.f69926a.p;
                MenuItem menuItem2 = menuItemV2Entity2.getData().getMenuItem();
                if (menuItem2.mIsMealItem) {
                    menuItem2.mPrice = dDoubleValue2;
                    menuItem2.mFinalPrice = d3;
                }
                Restaurant restaurant2 = menuItemV2Entity2.getData().getRestaurant();
                String str3 = menuItemV2Entity2.getData().getMenuItem().mId;
                function2.invoke(new n0(menuItem2, restaurant2, analyticsData, (in.swiggy.android.tejas.commons.feature.dishfirst.a) null, new u(str3 == null ? "" : str3, mVar3.b.getData().getId(), (String) null, this.b, 0, false, menuItemV2Entity2.getData().getMenuItem().mName, 112), 24));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ b(Object obj, Object obj2, int i2, int i3) {
        this.f46102a = i3;
        this.f46103c = obj;
        this.f46104d = obj2;
        this.b = i2;
    }
}
