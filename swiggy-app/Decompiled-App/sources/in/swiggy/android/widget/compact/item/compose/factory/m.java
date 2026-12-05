package in.swiggy.android.widget.compact.item.compose.factory;

import androidx.appcompat.widget.h3;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.compose.kit.h0;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.operators.flowable.a0;
import java.util.Map;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h3 f69691a;
    public final in.swiggy.android.mndutils.n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f69692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dochatbot.databinding.b f69693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f69694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.floatingwidget.view.a f69695f;

    public m(h3 h3Var, in.swiggy.android.mndutils.n nVar, j jVar, in.swiggy.android.dochatbot.databinding.b bVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.mxn.feature.floatingwidget.view.a aVar2) {
        aVar.getClass();
        this.f69691a = h3Var;
        this.b = nVar;
        this.f69692c = jVar;
        this.f69693d = bVar;
        this.f69694e = aVar;
        this.f69695f = aVar2;
    }

    public final a a(h hVar) {
        AnalyticsData analyticsDataCopy$default;
        io.reactivex.disposables.b bVarL;
        AnalyticsData analyticsData = hVar.f69675d;
        if (analyticsData != null) {
            Map<String, String> extraData = analyticsData.getExtraData();
            analyticsDataCopy$default = AnalyticsData.copy$default(analyticsData, null, null, null, null, null, null, null, extraData != null ? p0.o(extraData) : null, 127, null);
        } else {
            analyticsDataCopy$default = null;
        }
        Map map = hVar.f69681j;
        Map mapO = map != null ? p0.o(map) : null;
        String str = hVar.f69673a;
        ListingMenuItem listingMenuItem = hVar.b;
        Restaurant restaurant = hVar.f69674c;
        in.swiggy.android.analytics.attribution.b bVar = hVar.f69676e;
        int i2 = hVar.f69677f;
        String str2 = hVar.f69678g;
        String str3 = hVar.f69679h;
        String str4 = hVar.f69680i;
        RequestContextMetadata requestContextMetadata = hVar.f69682k;
        String str5 = hVar.f69683l;
        String str6 = hVar.f69684m;
        boolean z = hVar.n;
        boolean z2 = hVar.o;
        e eVar = hVar.p;
        restaurant.getClass();
        h hVar2 = new h(str, listingMenuItem, restaurant, analyticsDataCopy$default, bVar, i2, str2, str3, str4, mapO, requestContextMetadata, str5, str6, z, z2, eVar);
        in.swiggy.android.analytics.interfaces.a aVar = this.f69694e;
        in.swiggy.android.mxn.feature.floatingwidget.view.a aVar2 = this.f69695f;
        h3 h3Var = this.f69691a;
        in.swiggy.android.mndutils.n nVar = this.b;
        b bVar2 = new b(hVar2, h3Var, nVar, this.f69692c, this.f69693d, aVar, aVar2);
        if (!bVar2.f69666j && bVar2.f69665i == null) {
            final int i3 = 0;
            bVar2.c(false);
            String str7 = listingMenuItem.getMenuItem().mId;
            String str8 = (str7 == null || StringsKt.T(str7)) ? null : str7;
            if (str8 == null) {
                bVarL = EmptyDisposable.INSTANCE;
            } else {
                CompactItemComposeViewModel$init$1 compactItemComposeViewModel$init$1 = new CompactItemComposeViewModel$init$1(0, bVar2, b.class, "onMenuItemChanged", "onMenuItemChanged()V", 0);
                final in.swiggy.android.viewmodels.g gVar = new in.swiggy.android.viewmodels.g(9);
                a0 a0VarI = nVar.d(restaurant).subscribeMenuItemChanged(str8).i(io.reactivex.android.schedulers.b.a());
                final k kVar = new k(compactItemComposeViewModel$init$1);
                final int i4 = 1;
                bVarL = a0VarI.l(new io.reactivex.functions.b() { // from class: in.swiggy.android.widget.compact.item.compose.factory.l
                    @Override // io.reactivex.functions.b
                    public final void accept(Object obj) {
                        int i5 = i3;
                        Function1 function1 = kVar;
                        switch (i5) {
                            case 0:
                                ((k) function1).invoke(obj);
                                break;
                            default:
                                ((in.swiggy.android.viewmodels.g) function1).invoke(obj);
                                break;
                        }
                    }
                }, new io.reactivex.functions.b() { // from class: in.swiggy.android.widget.compact.item.compose.factory.l
                    @Override // io.reactivex.functions.b
                    public final void accept(Object obj) {
                        int i5 = i4;
                        Function1 function1 = gVar;
                        switch (i5) {
                            case 0:
                                ((k) function1).invoke(obj);
                                break;
                            default:
                                ((in.swiggy.android.viewmodels.g) function1).invoke(obj);
                                break;
                        }
                    }
                });
            }
            bVar2.f69665i = bVarL;
        }
        return new a(new h0(bVar2.f69664h, new DefaultCompactItemChildSlotFactory$create$1(1, bVar2, b.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new in.swiggy.android.track.v4.service.a0(17), new DefaultCompactItemChildSlotFactory$create$3(0, bVar2, b.class, "release", "release()V", 0)), new DefaultCompactItemChildSlotFactory$create$4(0, bVar2, b.class, "directContext", "directContext()Ljava/lang/String;", 0));
    }
}
