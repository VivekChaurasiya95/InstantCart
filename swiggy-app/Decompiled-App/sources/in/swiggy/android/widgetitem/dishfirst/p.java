package in.swiggy.android.widgetitem.dishfirst;

import android.content.SharedPreferences;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes8.dex */
public final class p extends o {
    public final /* synthetic */ v a2;
    public final boolean b2;
    public LambdaSubscriber c2;
    public final Lazy d2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, in.swiggy.android.mvvm.services.k kVar, IFeatureFlags iFeatureFlags, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.cartkit.interfaces.a aVar2, in.swiggy.android.dishkit.interfaces.a aVar3, in.swiggy.android.listingkit.interfaces.k kVar2, ICartServiceProvider iCartServiceProvider, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.b bVar, in.swiggy.android.commons.utils.contextservice.c cVar, boolean z, io.reactivex.internal.disposables.a aVar4, in.swiggy.android.listingkit.handlers.c cVar2, in.swiggy.android.analytics.interfaces.a aVar5, String str, String str2, String str3, AnalyticsData analyticsData, in.swiggy.android.widgetitem.dishfirst.analytics.a aVar6, Integer num, Integer num2, in.swiggy.android.differentialapps.b bVar2, androidx.camera.view.c cVar3, AppType appType, c0 c0Var, in.swiggy.android.widget.griddishfirst.items.factories.a aVar7, in.swiggy.android.widget.griddishfirst.items.factories.b bVar3, in.swiggy.dls.componentkit.menuitem.usecase.b bVar4, in.swiggy.android.apputils.usecase.d dVar, in.swiggy.android.commons.utils.a aVar8, boolean z2, in.swiggy.android.mxn.feature.dynamicwidget.g gVar) {
        super(aVar, kVar, iFeatureFlags, iVar, jVar, aVar2, aVar3, kVar2, iCartServiceProvider, sharedPreferences, bVar, cVar, z, aVar4, cVar2, aVar5, str, str2, str3, analyticsData, null, aVar6, num, num2, bVar2, cVar3, appType, null, null, c0Var, aVar7, bVar3, bVar4, dVar, aVar8, z2, null, gVar, 0, 224);
        cVar.getClass();
        aVar5.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        aVar6.getClass();
        appType.getClass();
        this.a2 = new v(aVar, iVar, jVar, iCartServiceProvider, aVar4, z2, false, iFeatureFlags);
        this.b2 = true;
        this.d2 = LazyKt.lazy(new in.swiggy.android.compose.search.screen.o(kVar, num2, this, z, aVar, 5));
    }

    @Override // in.swiggy.android.widgetitem.dishfirst.o
    public final boolean A1() {
        return this.b2;
    }

    @Override // in.swiggy.android.widgetitem.dishfirst.o
    public final in.swiggy.dls.componentkit.menuitem.c0 P0() {
        v vVar = this.a2;
        vVar.f79511e.f(vVar.a());
        return super.P0();
    }

    @Override // in.swiggy.android.widgetitem.dishfirst.o, in.swiggy.android.listingkit.interfaces.o
    public final int b() {
        return ((Number) this.d2.getF87262a()).intValue();
    }

    @Override // in.swiggy.android.widgetitem.dishfirst.o
    public final in.swiggy.dls.componentkit.srp.d d1() {
        v vVar = this.a2;
        if (!vVar.f79514h) {
            return null;
        }
        boolean zA = vVar.a();
        String str = vVar.f79517k;
        str.getClass();
        return h0.A(str, vVar.f79515i, vVar.f79516j, zA, vVar.b, vVar.f79509c);
    }

    @Override // in.swiggy.android.widgetitem.dishfirst.o, in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        LambdaSubscriber lambdaSubscriber = this.c2;
        if (lambdaSubscriber != null) {
            SubscriptionHelper.cancel(lambdaSubscriber);
        }
        io.reactivex.disposables.b bVarL = U0().subscribeToCartItemChanged().i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.widget_item_dinersone_restaurant_kit.c(new in.swiggy.android.widget.menu.header.compose.a0(this, 23), 14), new in.swiggy.android.widget_item_dinersone_restaurant_kit.c(new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(this, 18), 15));
        this.c2 = (LambdaSubscriber) bVarL;
        this.f79505m.b(bVarL);
        super.init();
    }

    @Override // in.swiggy.android.widgetitem.dishfirst.o
    public final boolean u1() {
        return false;
    }
}
