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

/* JADX INFO: loaded from: classes8.dex */
public final class j extends k {
    public final /* synthetic */ v b2;
    public LambdaSubscriber c2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, in.swiggy.android.mvvm.services.k kVar, IFeatureFlags iFeatureFlags, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.cartkit.interfaces.a aVar2, in.swiggy.android.dishkit.interfaces.a aVar3, in.swiggy.android.listingkit.interfaces.k kVar2, ICartServiceProvider iCartServiceProvider, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.b bVar, in.swiggy.android.commons.utils.contextservice.c cVar, boolean z, io.reactivex.internal.disposables.a aVar4, in.swiggy.android.listingkit.handlers.c cVar2, in.swiggy.android.analytics.interfaces.a aVar5, String str, String str2, String str3, AnalyticsData analyticsData, Integer num, Integer num2, in.swiggy.android.widgetitem.dishfirst.analytics.a aVar6, in.swiggy.android.differentialapps.b bVar2, AppType appType, c0 c0Var, in.swiggy.dls.componentkit.menuitem.usecase.b bVar3, in.swiggy.android.apputils.usecase.d dVar, in.swiggy.android.commons.utils.a aVar7, boolean z2) {
        super(aVar, kVar, iFeatureFlags, iVar, jVar, aVar2, aVar3, kVar2, iCartServiceProvider, sharedPreferences, bVar, cVar, z, aVar4, cVar2, aVar5, str, str2, str3, analyticsData, num, num2, aVar6, bVar2, appType, c0Var, bVar3, dVar, aVar7, z2);
        cVar.getClass();
        aVar5.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        aVar6.getClass();
        appType.getClass();
        this.b2 = new v(aVar, iVar, jVar, iCartServiceProvider, aVar4, z2, true, iFeatureFlags);
    }

    @Override // in.swiggy.android.widgetitem.dishfirst.o
    public final in.swiggy.dls.componentkit.menuitem.c0 P0() {
        v vVar = this.b2;
        vVar.f79511e.f(vVar.a());
        return super.P0();
    }

    @Override // in.swiggy.android.widgetitem.dishfirst.o
    public final in.swiggy.dls.componentkit.srp.d d1() {
        v vVar = this.b2;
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
        io.reactivex.disposables.b bVarL = U0().subscribeToCartItemChanged().i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.widget_item_dinersone_restaurant_kit.c(new in.swiggy.android.widget.menu.header.compose.a0(this, 22), 6), new in.swiggy.android.widget_item_dinersone_restaurant_kit.c(new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(this, 17), 7));
        this.c2 = (LambdaSubscriber) bVarL;
        this.f79505m.b(bVarL);
        super.init();
    }

    @Override // in.swiggy.android.widgetitem.dishfirst.o
    public final boolean u1() {
        return false;
    }
}
