package in.swiggy.android.widget.stackedDiscovery.viewmodels;

import android.widget.ImageView;
import androidx.appcompat.widget.a1;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CTA f78616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BusinessLine f78617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p f78618f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f78619g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.j f78620h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.i f78621i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f78622j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public dagger.a f78623k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f78624l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f78625m;
    public final ObservableBoolean n;
    public final ObservableBoolean o;
    public final ObservableBoolean p;
    public String q;
    public final Lazy r;
    public final Lazy s;

    public b(CTA cta, BusinessLine businessLine, p pVar, Function0 function0) {
        cta.getClass();
        businessLine.getClass();
        pVar.getClass();
        this.f78616d = cta;
        this.f78617e = businessLine;
        this.f78618f = pVar;
        this.f78619g = function0;
        this.f78624l = new ObservableField();
        this.f78625m = new ObservableField();
        this.n = new ObservableBoolean();
        this.o = new ObservableBoolean();
        this.p = new ObservableBoolean();
        this.q = cta.getLink();
        final int i2 = 0;
        this.r = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.stackedDiscovery.viewmodels.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                b bVar = this.b;
                switch (i3) {
                    case 0:
                        in.swiggy.android.commonsui.utils.dls.j jVar = bVar.f78620h;
                        if (jVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar, bVar.f78617e, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    default:
                        in.swiggy.android.commonsui.utils.dls.i iVar = bVar.f78621i;
                        if (iVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                }
            }
        });
        final int i3 = 1;
        this.s = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.stackedDiscovery.viewmodels.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                b bVar = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.android.commonsui.utils.dls.j jVar = bVar.f78620h;
                        if (jVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar, bVar.f78617e, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    default:
                        in.swiggy.android.commonsui.utils.dls.i iVar = bVar.f78621i;
                        if (iVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                }
            }
        });
    }

    public final void R3(CTA cta) {
        List<String> leadingAssetIds;
        cta.getClass();
        this.q = cta.getLink();
        this.f78624l.f(cta.getText());
        CtaMetaInfo meta = cta.getMeta();
        this.f78625m.f((meta == null || (leadingAssetIds = meta.getLeadingAssetIds()) == null) ? null : new in.swiggy.dls.common_component_kit.view.stackedimageview.a(leadingAssetIds, (in.swiggy.android.dls.imageloading.h) this.r.getF87262a(), (in.swiggy.android.dls.imageloading.g) this.s.getF87262a(), ImageView.ScaleType.FIT_CENTER, false, in.swiggy.dls.im.componentkit.b.im_ck_dimen_32dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_14dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_0_5dp, null, 256));
        this.p.f(false);
        this.n.f(false);
        this.o.f(true);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        R3(this.f78616d);
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f78622j;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        LinkedHashMap linkedHashMap;
        Map<String, String> extraData;
        ArrayList arrayList;
        CTA cta = this.f78616d;
        AnalyticsData analytics = cta.getAnalytics();
        if (analytics == null) {
            return null;
        }
        AnalyticsData analytics2 = cta.getAnalytics();
        if (analytics2 == null || (extraData = analytics2.getExtraData()) == null) {
            linkedHashMap = null;
        } else {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(extraData);
            linkedHashMap2.put("bl", "IM");
            dagger.a aVar = this.f78623k;
            if (aVar == null) {
                Intrinsics.l("storeIdRepository");
                throw null;
            }
            Object obj = aVar.get();
            obj.getClass();
            String strF = ((in.swiggy.android.instamart.repository.k) obj).f(StoreType.PRIMARY);
            if (strF == null) {
                strF = "-";
            }
            linkedHashMap2.put("storeId", strF);
            Function0 function0 = this.f78619g;
            if (function0 != null && (arrayList = (ArrayList) function0.invoke()) != null) {
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                linkedHashMap2.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList));
            }
            linkedHashMap = linkedHashMap2;
        }
        return AnalyticsData.copy$default(analytics, null, null, null, null, null, null, null, linkedHashMap, 127, null);
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.d
    public final void onClick() {
        super.onClick();
        ArrayList arrayList = null;
        Function0 function0 = this.f78619g;
        ArrayList arrayList2 = function0 != null ? (ArrayList) function0.invoke() : null;
        CTA cta = this.f78616d;
        AnalyticsData analytics = cta.getAnalytics();
        Map<String, String> extraData = analytics != null ? analytics.getExtraData() : null;
        AnalyticsData analytics2 = cta.getAnalytics();
        String screenName = analytics2 != null ? analytics2.getScreenName() : null;
        BusinessLine businessLine = this.f78617e;
        businessLine.getClass();
        if (businessLine == BusinessLine.Instamart && extraData != null) {
            HashMap mapR = a1.r(extraData);
            if (screenName != null) {
                mapR.put("screenName", screenName);
            }
            ArrayList arrayList3 = new ArrayList();
            if (arrayList2 != null) {
                arrayList3.addAll(arrayList2);
            }
            n0.z(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", mapR);
            mapR.remove("storeId");
            arrayList3.add(mapR);
            arrayList = arrayList3;
        }
        p.d(this.f78618f, this.q, arrayList, 2);
    }
}
