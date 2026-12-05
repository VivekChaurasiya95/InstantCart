package in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory;

import in.swiggy.android.mndutils.m;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.grid.dish.first.compose.b0;
import io.reactivex.internal.operators.flowable.a0;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.Map;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.accounts.fragmentservices.impl.e f73387a;
    public final m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f73388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.dineout.entityTile.ui.g f73389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f73390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.floatingwidget.view.a f73391f;

    public d(in.swiggy.android.accounts.fragmentservices.impl.e eVar, m mVar, a aVar, in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.android.mxn.feature.floatingwidget.view.a aVar3) {
        aVar2.getClass();
        this.f73387a = eVar;
        this.b = mVar;
        this.f73388c = aVar;
        this.f73389d = gVar;
        this.f73390e = aVar2;
        this.f73391f = aVar3;
    }

    public final e a(h hVar) {
        AnalyticsData analyticsDataCopy$default;
        AnalyticsData analyticsDataCopy$default2;
        AnalyticsData analyticsData = hVar.f73410e;
        if (analyticsData != null) {
            Map<String, String> extraData = analyticsData.getExtraData();
            analyticsDataCopy$default = AnalyticsData.copy$default(analyticsData, null, null, null, null, null, null, null, extraData != null ? p0.o(extraData) : null, 127, null);
        } else {
            analyticsDataCopy$default = null;
        }
        AnalyticsData analyticsData2 = hVar.f73411f;
        if (analyticsData2 != null) {
            Map<String, String> extraData2 = analyticsData2.getExtraData();
            analyticsDataCopy$default2 = AnalyticsData.copy$default(analyticsData2, null, null, null, null, null, null, null, extraData2 != null ? p0.o(extraData2) : null, 127, null);
        } else {
            analyticsDataCopy$default2 = null;
        }
        Map map = hVar.f73417l;
        Map mapO = map != null ? p0.o(map) : null;
        String str = hVar.f73407a;
        int i2 = hVar.b;
        ListingMenuItem listingMenuItem = hVar.f73408c;
        Restaurant restaurant = hVar.f73409d;
        in.swiggy.android.analytics.attribution.b bVar = hVar.f73412g;
        String str2 = hVar.f73413h;
        String str3 = hVar.f73414i;
        String str4 = hVar.f73415j;
        String str5 = hVar.f73416k;
        RequestContextMetadata requestContextMetadata = hVar.f73418m;
        String str6 = hVar.n;
        String str7 = hVar.o;
        g gVar = hVar.p;
        restaurant.getClass();
        h hVar2 = new h(str, i2, listingMenuItem, restaurant, analyticsDataCopy$default, analyticsDataCopy$default2, bVar, str2, str3, str4, str5, mapO, requestContextMetadata, str6, str7, gVar);
        in.swiggy.android.analytics.interfaces.a aVar = this.f73390e;
        in.swiggy.android.mxn.feature.floatingwidget.view.a aVar2 = this.f73391f;
        in.swiggy.android.accounts.fragmentservices.impl.e eVar = this.f73387a;
        m mVar = this.b;
        f fVar = new f(hVar2, eVar, mVar, this.f73388c, this.f73389d, aVar, aVar2);
        if (!fVar.f73404l && fVar.f73402j == null && fVar.f73403k == null) {
            fVar.e();
            HorizontalRxDishRevampedToingItemComposeViewModel$init$1 horizontalRxDishRevampedToingItemComposeViewModel$init$1 = new HorizontalRxDishRevampedToingItemComposeViewModel$init$1(0, fVar, f.class, "onCartChanged", "onCartChanged()V", 0);
            final b0 b0Var = new b0(13);
            a0 a0VarI = mVar.m(restaurant).subscribeToCartItemChanged().i(io.reactivex.android.schedulers.b.a());
            final int i3 = 1;
            final b bVar2 = new b(1, horizontalRxDishRevampedToingItemComposeViewModel$init$1);
            final int i4 = 2;
            io.reactivex.functions.b bVar3 = new io.reactivex.functions.b() { // from class: in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.c
                @Override // io.reactivex.functions.b
                public final void accept(Object obj) {
                    int i5 = i4;
                    Function1 function1 = bVar2;
                    switch (i5) {
                        case 0:
                            ((b) function1).invoke(obj);
                            break;
                        case 1:
                            ((b0) function1).invoke(obj);
                            break;
                        case 2:
                            ((b) function1).invoke(obj);
                            break;
                        default:
                            ((b0) function1).invoke(obj);
                            break;
                    }
                }
            };
            final int i5 = 3;
            fVar.f73402j = (LambdaSubscriber) a0VarI.l(bVar3, new io.reactivex.functions.b() { // from class: in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.c
                @Override // io.reactivex.functions.b
                public final void accept(Object obj) {
                    int i6 = i5;
                    Function1 function1 = b0Var;
                    switch (i6) {
                        case 0:
                            ((b) function1).invoke(obj);
                            break;
                        case 1:
                            ((b0) function1).invoke(obj);
                            break;
                        case 2:
                            ((b) function1).invoke(obj);
                            break;
                        default:
                            ((b0) function1).invoke(obj);
                            break;
                    }
                }
            });
            String str8 = listingMenuItem.getMenuItem().mId;
            if (str8 == null) {
                str8 = "";
            }
            String str9 = str8;
            HorizontalRxDishRevampedToingItemComposeViewModel$init$3 horizontalRxDishRevampedToingItemComposeViewModel$init$3 = new HorizontalRxDishRevampedToingItemComposeViewModel$init$3(0, fVar, f.class, "onMenuItemChanged", "onMenuItemChanged()V", 0);
            final b0 b0Var2 = new b0(14);
            a0 a0VarI2 = mVar.m(restaurant).subscribeMenuItemChanged(str9).i(io.reactivex.android.schedulers.b.a());
            final int i6 = 0;
            final b bVar4 = new b(0, horizontalRxDishRevampedToingItemComposeViewModel$init$3);
            fVar.f73403k = (LambdaSubscriber) a0VarI2.l(new io.reactivex.functions.b() { // from class: in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.c
                @Override // io.reactivex.functions.b
                public final void accept(Object obj) {
                    int i7 = i6;
                    Function1 function1 = bVar4;
                    switch (i7) {
                        case 0:
                            ((b) function1).invoke(obj);
                            break;
                        case 1:
                            ((b0) function1).invoke(obj);
                            break;
                        case 2:
                            ((b) function1).invoke(obj);
                            break;
                        default:
                            ((b0) function1).invoke(obj);
                            break;
                    }
                }
            }, new io.reactivex.functions.b() { // from class: in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.c
                @Override // io.reactivex.functions.b
                public final void accept(Object obj) {
                    int i7 = i3;
                    Function1 function1 = b0Var2;
                    switch (i7) {
                        case 0:
                            ((b) function1).invoke(obj);
                            break;
                        case 1:
                            ((b0) function1).invoke(obj);
                            break;
                        case 2:
                            ((b) function1).invoke(obj);
                            break;
                        default:
                            ((b0) function1).invoke(obj);
                            break;
                    }
                }
            });
        }
        return new e(new h0(fVar.f73401i, new DefaultHorizontalRxDishRevampedToingItemChildSlotFactory$create$1(1, fVar, f.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new DefaultHorizontalRxDishRevampedToingItemChildSlotFactory$create$2(0, fVar, f.class, "onImpression", "onImpression()V", 0), new DefaultHorizontalRxDishRevampedToingItemChildSlotFactory$create$3(0, fVar, f.class, "release", "release()V", 0)), str, new DefaultHorizontalRxDishRevampedToingItemChildSlotFactory$create$4(0, fVar, f.class, "currentDirectContext", "currentDirectContext()Ljava/lang/String;", 0));
    }
}
