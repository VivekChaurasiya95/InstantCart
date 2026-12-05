package in.swiggy.android.feature.explicitSignals.helpers;

import android.content.SharedPreferences;
import android.net.Uri;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableInt;
import com.payu.threedsbase.constants.APIConstants;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.commons.utils.f;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.h;
import in.swiggy.android.dash.tracking.cards.viewmodels.l;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.mndutils.model.FtuePopupDataItem;
import in.swiggy.android.mxn.grid.nativemxn.u;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.widget.restaurant.commons.services.i;
import in.swiggy.android.widget.rxcards.kit.contracts.g;
import in.swiggy.android.widget.rxcards.viewmodels.p;
import in.swiggy.dls.componentkit.snackbar.datamodels.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.f0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f48664a;
    public final i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableArrayList f48665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f48666d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f48667e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f48668f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f48669g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f48670h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d0 f48671i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.mndutils.explicitSignals.helpers.a f48672j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Map f48673k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f48674l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final HashMap f48675m;
    public int n;
    public g o;
    public in.swiggy.android.feature.explicitSignals.viewmodels.d p;

    public d(SharedPreferences sharedPreferences, i iVar, ObservableArrayList observableArrayList, k kVar, String str, in.swiggy.android.mvvm.services.k kVar2, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.analytics.interfaces.a aVar, d0 d0Var, in.swiggy.android.mndutils.explicitSignals.helpers.a aVar2, androidx.collection.g gVar, in.swiggy.android.repositories.interfaces.a aVar3) {
        sharedPreferences.getClass();
        iVar.getClass();
        observableArrayList.getClass();
        kVar.getClass();
        str.getClass();
        kVar2.getClass();
        cVar.getClass();
        aVar.getClass();
        d0Var.getClass();
        this.f48664a = sharedPreferences;
        this.b = iVar;
        this.f48665c = observableArrayList;
        this.f48666d = kVar;
        this.f48667e = str;
        this.f48668f = kVar2;
        this.f48669g = cVar;
        this.f48670h = aVar;
        this.f48671i = d0Var;
        this.f48672j = aVar2;
        this.f48673k = gVar;
        this.f48674l = aVar3;
        this.f48675m = new HashMap();
        this.n = -1;
        kotlinx.coroutines.flow.i.o(new q(iVar.f77251k, new ExplicitSignalUseCase$1(this, null), 3), d0Var);
    }

    public final void a(in.swiggy.android.feature.explicitSignals.viewmodels.d dVar) {
        ArrayList arrayList;
        dVar.getClass();
        u uVarI = i(new a(dVar, 2));
        if (uVarI == null || (arrayList = uVarI.I) == null) {
            arrayList = this.f48665c;
        }
        arrayList.remove(dVar);
        g(uVarI);
        this.f48675m.remove(dVar.f48687a.getData().mId);
    }

    public final void b(in.swiggy.android.tejas.feature.menu.explicitsignals.d dVar, g gVar) {
        dVar.getClass();
        gVar.getClass();
        f(dVar, new in.swiggy.android.feature.collection.compose.b(1, dVar, this, gVar), new l(28, this, gVar));
    }

    public final void c() {
        in.swiggy.android.feature.explicitSignals.viewmodels.d dVar = this.p;
        if (dVar != null) {
            if (i(new a(dVar, 4)) != null) {
                in.swiggy.android.analytics.interfaces.a aVar = dVar.f48689d;
                aVar.d(aVar.v(dVar.b, dVar.f48691f, "click-submit-feedback", dVar.f48687a.getData().mId, dVar.b()));
                dVar.c();
                return;
            }
            return;
        }
        in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) this.f48665c.get(this.n);
        if (aVar2 instanceof in.swiggy.android.feature.explicitSignals.viewmodels.d) {
            in.swiggy.android.feature.explicitSignals.viewmodels.d dVar2 = (in.swiggy.android.feature.explicitSignals.viewmodels.d) aVar2;
            in.swiggy.android.analytics.interfaces.a aVar3 = dVar2.f48689d;
            aVar3.d(aVar3.v(dVar2.b, dVar2.f48691f, "click-submit-feedback", dVar2.f48687a.getData().mId, dVar2.b()));
            dVar2.c();
        }
    }

    public final List d() {
        int i2 = in.swiggy.android.foodcommons.i.ftue_title_1;
        in.swiggy.android.mvvm.services.k kVar = this.f48668f;
        return a0.j(new FtuePopupDataItem(kVar.getString(i2), Integer.valueOf(in.swiggy.android.foodcommons.d.ic_cross_red)), new FtuePopupDataItem(kVar.getString(in.swiggy.android.foodcommons.i.ftue_title_2), Integer.valueOf(in.swiggy.android.foodcommons.d.ic_stars_red)), new FtuePopupDataItem(kVar.getString(in.swiggy.android.foodcommons.i.ftue_title_3), Integer.valueOf(in.swiggy.android.foodcommons.d.ic_profile_red)));
    }

    public final void e(g gVar) {
        ArrayList arrayList;
        in.swiggy.android.widget.commons.grid.a aVar;
        in.swiggy.android.tejas.feature.home.grid.model.favourite.a aVarD;
        CardGrid cardGrid;
        gVar.getClass();
        u uVarI = i(new in.swiggy.android.dodigitalmenu.navigator.b(gVar, 18));
        ObservableArrayList observableArrayList = this.f48665c;
        if (uVarI == null || (arrayList = uVarI.I) == null) {
            arrayList = observableArrayList;
        }
        p pVar = (p) gVar;
        this.f48675m.put(pVar.f78003h.mId, gVar);
        int iIndexOf = arrayList.indexOf(gVar);
        int iIntValue = -1;
        if (iIndexOf > -1) {
            this.o = gVar;
            RestaurantEntity restaurantEntity = pVar.f77997a;
            GridWidgetItem widgetItem = (uVarI == null || (cardGrid = uVarI.G) == null) ? null : cardGrid.getWidgetItem();
            in.swiggy.android.tejas.feature.home.grid.model.favourite.b bVar = widgetItem instanceof in.swiggy.android.tejas.feature.home.grid.model.favourite.b ? (in.swiggy.android.tejas.feature.home.grid.model.favourite.b) widgetItem : null;
            int iA = (bVar == null || (aVarD = bVar.d()) == null) ? iIndexOf : aVarD.a() + iIndexOf;
            in.swiggy.android.listingkit.handlers.c cVar = pVar.v;
            if (uVarI != null && (aVar = uVarI.I2) != null) {
                int iG = aVar.g();
                Integer numValueOf = iG > 0 ? Integer.valueOf(iG) : null;
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                }
            }
            in.swiggy.android.feature.explicitSignals.viewmodels.d dVar = new in.swiggy.android.feature.explicitSignals.viewmodels.d(restaurantEntity, iA, this.b, this.f48670h, this.f48668f, this.f48667e, cVar, iIntValue);
            arrayList.remove(iIndexOf);
            arrayList.add(iIndexOf, dVar);
            g(uVarI);
            SharedPreferences sharedPreferences = this.f48664a;
            int i2 = sharedPreferences.getInt("FtuePopupShowCount", 0);
            if (i2 >= 1) {
                return;
            }
            sharedPreferences.edit().putInt("FtuePopupShowCount", i2 + 1).apply();
            in.swiggy.android.mndutils.explicitSignals.helpers.a aVar2 = this.f48672j;
            if (aVar2 != null) {
                aVar2.G2(this.f48667e, observableArrayList.indexOf(this.o), d());
            }
        }
    }

    public final void f(in.swiggy.android.tejas.feature.menu.explicitsignals.d dVar, Function0 function0, Function0 function1) {
        dVar.getClass();
        i iVar = this.b;
        iVar.getClass();
        kotlinx.coroutines.flow.i.o(new q(kotlinx.coroutines.flow.i.n(iVar.b.a(dVar), f.b().R0()), new ExplicitSignalUseCase$markDislike$1(function0, this, dVar, function1, null), 3), this.f48671i);
    }

    public final void g(u uVar) {
        if (uVar == null) {
            return;
        }
        if (uVar.I.isEmpty()) {
            this.f48665c.remove(uVar);
        } else {
            ObservableInt observableInt = uVar.m3;
            observableInt.f(observableInt.b + 1);
        }
    }

    public final void h(int i2, String str) {
        ArrayList arrayList;
        str.getClass();
        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) CollectionsKt.W(i2, k());
        u uVarI = i(new c(aVar, 0));
        if (uVarI == null || (arrayList = uVarI.I) == null) {
            arrayList = this.f48665c;
        }
        if (uVarI != null) {
            i2 = CollectionsKt.X(arrayList, aVar);
        }
        if (i2 <= -1 || i2 >= arrayList.size()) {
            w.d("Invalid hidden Rx pos");
            return;
        }
        arrayList.remove(i2);
        HashMap map = this.f48675m;
        in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) map.get(str);
        if (aVar2 != null) {
            arrayList.add(i2, aVar2);
            map.remove(str);
        }
        g(uVarI);
    }

    public final u i(Function1 function1) {
        Object next;
        Iterator it = j().iterator();
        while (it.hasNext()) {
            next = it.next();
            ArrayList arrayList = ((u) next).I;
            if (arrayList == null || !arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (((Boolean) function1.invoke(it2.next())).booleanValue()) {
                        return (u) next;
                    }
                }
            }
        }
        next = null;
        return (u) next;
    }

    public final ArrayList j() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.f48665c) {
            if (obj instanceof u) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            GridWidgetItem widgetItem = ((u) obj2).G.getWidgetItem();
            in.swiggy.android.tejas.feature.home.grid.model.favourite.b bVar = widgetItem instanceof in.swiggy.android.tejas.feature.home.grid.model.favourite.b ? (in.swiggy.android.tejas.feature.home.grid.model.favourite.b) widgetItem : null;
            if ((bVar != null ? bVar.getWidgetType() : null) == WidgetType.WIDGET_TYPE_BIG_RX_CARD_GRID) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    public final ArrayList k() {
        ArrayList arrayListJ = j();
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListJ.iterator();
        while (it.hasNext()) {
            f0.u(((u) it.next()).I, arrayList);
        }
        return CollectionsKt.j0(arrayList, this.f48665c);
    }

    public final void l(in.swiggy.android.feature.explicitSignals.viewmodels.d dVar) {
        ArrayList arrayList;
        String str;
        dVar.getClass();
        u uVarI = i(new a(dVar, 0));
        if (uVarI == null || (arrayList = uVarI.I) == null) {
            arrayList = this.f48665c;
        }
        int iIndexOf = arrayList.indexOf(dVar);
        if (iIndexOf > -1) {
            this.p = uVarI != null ? dVar : null;
            this.n = iIndexOf;
            Uri.Builder builder = new Uri.Builder();
            Uri.Builder builderAppendQueryParameter = builder.scheme("swiggy").authority("externalWidget").appendQueryParameter("banner_type", "WEBVIEW").appendQueryParameter(APIConstants.BIN_INFO_CARD_TYPE, "HALF_CARD");
            RestaurantEntity restaurantEntity = dVar.f48687a;
            restaurantEntity.getClass();
            Uri.Builder builderAppendQueryParameter2 = new Uri.Builder().scheme("https").authority("webviews.swiggy.com").appendPath("feedback").appendPath("hide_signal_feedback.html").appendQueryParameter("restaurant_name", restaurantEntity.getData().mName).appendQueryParameter(CollectionLinkProcessor.QUERY_PARAM_REST_ID, restaurantEntity.getData().mId).appendQueryParameter(LogCategory.CONTEXT, "HideRestaurantSignalFeedback").appendQueryParameter(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, restaurantEntity.getWidgetId());
            RequestContextMetadata contextMetadata = restaurantEntity.getContextMetadata();
            Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, contextMetadata != null ? contextMetadata.getRequestId() : null);
            Map map = this.f48673k;
            if (map == null || (str = (String) map.get("collection_id")) == null) {
                str = "";
            }
            String string = builderAppendQueryParameter3.appendQueryParameter("collection_id", str).appendQueryParameter("background_transparency", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT).appendQueryParameter("pageType", this.f48667e).build().toString();
            string.getClass();
            builderAppendQueryParameter.appendQueryParameter(PaymentConstants.URL, string);
            String string2 = builder.build().toString();
            string2.getClass();
            k.v(this.f48666d, "deeplink", string2, null, 4);
        }
    }

    public final void m(String str) {
        str.getClass();
        int i2 = in.swiggy.android.foodcommons.d.ic_hide_error_info;
        in.swiggy.android.mvvm.services.k kVar = this.f48668f;
        in.swiggy.dls.componentkit.snackbar.datamodels.g gVar = new in.swiggy.dls.componentkit.snackbar.datamodels.g(str, (e) new in.swiggy.dls.componentkit.snackbar.datamodels.b(kVar.f(i2), null), (e) new in.swiggy.dls.componentkit.snackbar.datamodels.b(kVar.f(h.ic_close_icon_explicit_signal), new b(this, 0)), ((in.swiggy.android.commons.utils.contextservice.b) this.f48669g).H() ? 10000L : 4000L, false, new in.swiggy.android.dls.a(str, kVar.getString(in.swiggy.android.foodcommons.i.close_snackbar)), 80);
        in.swiggy.android.mndutils.explicitSignals.helpers.a aVar = this.f48672j;
        if (aVar != null) {
            aVar.t3(gVar);
        }
    }

    public final void n(g gVar) {
        String collectionId;
        gVar.getClass();
        RestaurantEntity restaurantEntity = ((p) gVar).f77997a;
        String str = restaurantEntity.getData().mId;
        str.getClass();
        boolean z = restaurantEntity.getData().isPromoted;
        Uri.Builder builderAuthority = new Uri.Builder().scheme("swiggy").authority("collectionV2");
        in.swiggy.android.apputils.models.b bVarB = this.b.b();
        if (bVarB == null || (collectionId = bVarB.getCollectionId()) == null) {
            collectionId = "75256";
        }
        String string = builderAuthority.appendQueryParameter("collection_id", collectionId).appendQueryParameter(CollectionLinkProcessor.QUERY_PARAM_ANCHOR_REST_ID, str).appendQueryParameter(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, String.valueOf(z)).build().toString();
        string.getClass();
        k.v(this.f48666d, "deeplink", string, null, 4);
    }

    public final void o(in.swiggy.android.tejas.feature.menu.explicitsignals.d dVar, in.swiggy.android.feature.explicitSignals.viewmodels.d dVar2) {
        ArrayList arrayList;
        dVar2.getClass();
        u uVarI = i(new a(dVar2, 3));
        if (uVarI == null || (arrayList = uVarI.I) == null) {
            arrayList = this.f48665c;
        }
        int iIndexOf = arrayList.indexOf(dVar2);
        if (iIndexOf > -1) {
            f(dVar, new com.moengage.richnotification.internal.b(uVarI, this, iIndexOf, dVar2, 7), new b(this, 2));
        }
    }
}
