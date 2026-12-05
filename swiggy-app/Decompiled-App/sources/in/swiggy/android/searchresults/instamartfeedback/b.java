package in.swiggy.android.searchresults.instamartfeedback;

import androidx.databinding.ObservableField;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.instamart.repository.k;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RibbonData;
import in.swiggy.android.tejas.im.feedback.data.IMFeedback;
import in.swiggy.android.tejas.im.feedback.data.IMFeedbackEntity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IMFeedbackEntity f64036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f64037e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f64038f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public j f64039g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public dagger.a f64040h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f64041i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public k f64042j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f64043k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f64044l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f64045m;
    public final ObservableField n;
    public final Lazy o;
    public final String p;

    public b(IMFeedbackEntity iMFeedbackEntity, Function0 function0, String str) {
        iMFeedbackEntity.getClass();
        str.getClass();
        this.f64036d = iMFeedbackEntity;
        this.f64037e = function0;
        this.f64038f = str;
        final int i2 = 0;
        this.f64044l = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.searchresults.instamartfeedback.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String screenName;
                String clickObjectName;
                String impressionObjectName;
                String value;
                ArrayList arrayList;
                Map<String, String> extraData;
                int i3 = i2;
                b bVar = this.b;
                switch (i3) {
                    case 0:
                        IMFeedbackEntity iMFeedbackEntity2 = bVar.f64036d;
                        AnalyticsData analyticsData = iMFeedbackEntity2.getAnalyticsData();
                        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
                            screenName = bVar.f64038f;
                        }
                        String str2 = screenName;
                        AnalyticsData analyticsData2 = iMFeedbackEntity2.getAnalyticsData();
                        if (analyticsData2 == null || (clickObjectName = analyticsData2.getClickObjectName()) == null) {
                            clickObjectName = "click-assortment-suggestion-banner";
                        }
                        String str3 = clickObjectName;
                        AnalyticsData analyticsData3 = iMFeedbackEntity2.getAnalyticsData();
                        if (analyticsData3 == null || (impressionObjectName = analyticsData3.getImpressionObjectName()) == null) {
                            impressionObjectName = "impression-assortment-suggestion-banner";
                        }
                        String str4 = impressionObjectName;
                        AnalyticsData analyticsData4 = iMFeedbackEntity2.getAnalyticsData();
                        if (analyticsData4 == null || (value = analyticsData4.getValue()) == null) {
                            Function0 function1 = bVar.f64037e;
                            String str5 = "";
                            if (function1 != null && (arrayList = (ArrayList) function1.invoke()) != null) {
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    String str6 = (String) ((HashMap) it.next()).get("l1NodeVal");
                                    if (str6 != null) {
                                        str5 = str6;
                                    }
                                }
                            }
                            value = str5;
                        }
                        String str7 = value;
                        k kVar = bVar.f64042j;
                        if (kVar == null) {
                            Intrinsics.l("storeIdRepository");
                            throw null;
                        }
                        LinkedHashMap linkedHashMapI = p0.i(new Pair("storeId", String.valueOf(kVar.f(StoreType.PRIMARY))), new Pair("bl", "IM"));
                        AnalyticsData analyticsData5 = iMFeedbackEntity2.getAnalyticsData();
                        if (analyticsData5 != null && (extraData = analyticsData5.getExtraData()) != null) {
                            linkedHashMapI.putAll(extraData);
                        }
                        return new AnalyticsData(str2, str7, null, str4, str3, null, null, linkedHashMapI, 100, null);
                    default:
                        j jVar = bVar.f64039g;
                        if (jVar != null) {
                            return j.a(jVar, BusinessLine.Instamart, null, null, false, false, RibbonData.CONTENT_MODE_TEXT);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                }
            }
        });
        this.f64045m = new ObservableField("");
        this.n = new ObservableField("");
        final int i3 = 1;
        this.o = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.searchresults.instamartfeedback.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String screenName;
                String clickObjectName;
                String impressionObjectName;
                String value;
                ArrayList arrayList;
                Map<String, String> extraData;
                int i4 = i3;
                b bVar = this.b;
                switch (i4) {
                    case 0:
                        IMFeedbackEntity iMFeedbackEntity2 = bVar.f64036d;
                        AnalyticsData analyticsData = iMFeedbackEntity2.getAnalyticsData();
                        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
                            screenName = bVar.f64038f;
                        }
                        String str2 = screenName;
                        AnalyticsData analyticsData2 = iMFeedbackEntity2.getAnalyticsData();
                        if (analyticsData2 == null || (clickObjectName = analyticsData2.getClickObjectName()) == null) {
                            clickObjectName = "click-assortment-suggestion-banner";
                        }
                        String str3 = clickObjectName;
                        AnalyticsData analyticsData3 = iMFeedbackEntity2.getAnalyticsData();
                        if (analyticsData3 == null || (impressionObjectName = analyticsData3.getImpressionObjectName()) == null) {
                            impressionObjectName = "impression-assortment-suggestion-banner";
                        }
                        String str4 = impressionObjectName;
                        AnalyticsData analyticsData4 = iMFeedbackEntity2.getAnalyticsData();
                        if (analyticsData4 == null || (value = analyticsData4.getValue()) == null) {
                            Function0 function1 = bVar.f64037e;
                            String str5 = "";
                            if (function1 != null && (arrayList = (ArrayList) function1.invoke()) != null) {
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    String str6 = (String) ((HashMap) it.next()).get("l1NodeVal");
                                    if (str6 != null) {
                                        str5 = str6;
                                    }
                                }
                            }
                            value = str5;
                        }
                        String str7 = value;
                        k kVar = bVar.f64042j;
                        if (kVar == null) {
                            Intrinsics.l("storeIdRepository");
                            throw null;
                        }
                        LinkedHashMap linkedHashMapI = p0.i(new Pair("storeId", String.valueOf(kVar.f(StoreType.PRIMARY))), new Pair("bl", "IM"));
                        AnalyticsData analyticsData5 = iMFeedbackEntity2.getAnalyticsData();
                        if (analyticsData5 != null && (extraData = analyticsData5.getExtraData()) != null) {
                            linkedHashMapI.putAll(extraData);
                        }
                        return new AnalyticsData(str2, str7, null, str4, str3, null, null, linkedHashMapI, 100, null);
                    default:
                        j jVar = bVar.f64039g;
                        if (jVar != null) {
                            return j.a(jVar, BusinessLine.Instamart, null, null, false, false, RibbonData.CONTENT_MODE_TEXT);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                }
            }
        });
        this.p = iMFeedbackEntity.getData().getImage();
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        if (this.f64043k) {
            return;
        }
        n();
        this.f64043k = true;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f64041i;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return (AnalyticsData) this.f64044l.getF87262a();
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.d
    public final void onClick() {
        super.onClick();
        dagger.a aVar = this.f64040h;
        if (aVar != null) {
            ((in.swiggy.android.listingkit.interfaces.k) aVar.get()).c(p0.e(new Pair("im_feedback_data", IMFeedback.a(this.f64036d.getData(), AnalyticsData.copy$default(l(), null, null, null, null, "click-enter-suggestion", null, null, null, 239, null)))), "IM_FEEDBACK_CARD", null);
        } else {
            Intrinsics.l("clickActionDelegate");
            throw null;
        }
    }
}
