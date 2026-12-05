package in.swiggy.android.dish.dishviewmodels;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.swiggylynx.plugin.dinersCart.data.DigitalMenuLayout;
import in.swiggy.android.swiggylynx.plugin.dinersCart.data.RestaurantMenuConfig;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.menu.itemcategory.models.MastheadV2Item;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends in.swiggy.android.mvvm.lifecycle.a implements in.swiggy.android.commonsui.analytics.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.menu.itemcategory.models.a f43547a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.dochatbot.viewmodels.f f43551f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f43553h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.j f43554i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.i f43555j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f43556k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public dagger.a f43557l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.listingkit.interfaces.k f43558m;
    public CTA q;
    public boolean r;
    public final ObservableField b = new ObservableField();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField f43548c = new ObservableField();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableBoolean f43549d = new ObservableBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableInt f43550e = new ObservableInt(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f43552g = new e(this, 1);
    public final Lazy n = LazyKt.lazy(new e(this, 2));
    public final Lazy o = LazyKt.lazy(new e(this, 3));
    public final Lazy p = LazyKt.lazy(new e(this, 0));
    public final e s = new e(this, 4);

    public f(in.swiggy.android.tejas.feature.menu.itemcategory.models.a aVar) {
        this.f43547a = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object F0(f fVar, ContinuationImpl continuationImpl) {
        DigitalMenuMastHeadViewModel$getViewType$1 digitalMenuMastHeadViewModel$getViewType$1;
        if (continuationImpl instanceof DigitalMenuMastHeadViewModel$getViewType$1) {
            digitalMenuMastHeadViewModel$getViewType$1 = (DigitalMenuMastHeadViewModel$getViewType$1) continuationImpl;
            int i2 = digitalMenuMastHeadViewModel$getViewType$1.f43515c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                digitalMenuMastHeadViewModel$getViewType$1.f43515c = i2 - Integer.MIN_VALUE;
            } else {
                digitalMenuMastHeadViewModel$getViewType$1 = new DigitalMenuMastHeadViewModel$getViewType$1(fVar, continuationImpl);
            }
        } else {
            digitalMenuMastHeadViewModel$getViewType$1 = new DigitalMenuMastHeadViewModel$getViewType$1(fVar, continuationImpl);
        }
        Object objA = digitalMenuMastHeadViewModel$getViewType$1.f43514a;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = digitalMenuMastHeadViewModel$getViewType$1.f43515c;
        if (i3 == 0) {
            kotlin.l.b(objA);
            dagger.a aVar = fVar.f43557l;
            if (aVar == null) {
                Intrinsics.l("menuConfigStore");
                throw null;
            }
            in.swiggy.android.swiggylynx.plugin.dinersCart.i iVar = (in.swiggy.android.swiggylynx.plugin.dinersCart.i) aVar.get();
            digitalMenuMastHeadViewModel$getViewType$1.f43515c = 1;
            objA = iVar.a();
            if (objA == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(objA);
        }
        RestaurantMenuConfig restaurantMenuConfig = (RestaurantMenuConfig) objA;
        return Boolean.valueOf((restaurantMenuConfig != null ? restaurantMenuConfig.b : null) == DigitalMenuLayout.MENU_LAYOUT_2X2);
    }

    public final AnalyticsData I0() {
        ArrayList mediaCardList;
        in.swiggy.android.tejas.feature.menu.itemcategory.models.b bVar;
        AnalyticsData analyticsDataA;
        in.swiggy.android.tejas.feature.menu.itemcategory.models.a aVar = this.f43547a;
        MastheadV2Item mastheadV2ItemE = aVar.e();
        if (mastheadV2ItemE != null && (mediaCardList = mastheadV2ItemE.getMediaCardList()) != null && (bVar = (in.swiggy.android.tejas.feature.menu.itemcategory.models.b) CollectionsKt.firstOrNull(mediaCardList)) != null && (analyticsDataA = bVar.a()) != null) {
            return analyticsDataA;
        }
        AnalyticsData analyticsDataA2 = aVar.a();
        if (analyticsDataA2 == null) {
            return null;
        }
        if (Intrinsics.e(analyticsDataA2.getImpressionObjectName(), "impression-image-card") || Intrinsics.e(analyticsDataA2.getClickObjectName(), "click-image-card")) {
            return analyticsDataA2;
        }
        return null;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        if (((Boolean) kotlinx.coroutines.n.z(EmptyCoroutineContext.f87364a, new DigitalMenuMastHeadViewModel$init$1(this, null))).booleanValue()) {
            in.swiggy.android.commons.utils.contextservice.c cVar = this.f43553h;
            if (cVar == null) {
                Intrinsics.l("contextService");
                throw null;
            }
            this.f43550e.f(com.google.android.play.core.appupdate.b.Q(16.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a));
        }
    }

    @Override // in.swiggy.android.commonsui.analytics.a
    public final void n() {
        AnalyticsData analyticsDataI0;
        if (this.r || (analyticsDataI0 = I0()) == null) {
            return;
        }
        Integer position = analyticsDataI0.getPosition();
        int iIntValue = position != null ? position.intValue() : 0;
        in.swiggy.android.analytics.interfaces.a aVar = this.f43556k;
        if (aVar == null) {
            Intrinsics.l("mSwiggyEventHandler");
            throw null;
        }
        String screenName = analyticsDataI0.getScreenName();
        String impressionObjectName = analyticsDataI0.getImpressionObjectName();
        if (impressionObjectName == null) {
            impressionObjectName = "impression-image-card";
        }
        String value = analyticsDataI0.getValue();
        if (value == null) {
            value = "DO-QR-MenuPage-MastHead";
        }
        in.swiggy.android.analytics.gtm.c cVarI = aVar.i(screenName, impressionObjectName, value, String.valueOf(iIntValue), analyticsDataI0.getContext(), analyticsDataI0.getExtraData());
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f43556k;
        if (aVar2 == null) {
            Intrinsics.l("mSwiggyEventHandler");
            throw null;
        }
        aVar2.a(cVarI);
        this.r = true;
    }
}
