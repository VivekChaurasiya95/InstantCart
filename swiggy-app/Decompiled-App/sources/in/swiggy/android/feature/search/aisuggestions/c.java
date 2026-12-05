package in.swiggy.android.feature.search.aisuggestions;

import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.mxn.grid.nativemxn.u;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuItemEntity;
import in.swiggy.android.tejas.im.feedback.data.IMFeedbackEntity;
import in.swiggy.android.tejas.im.feedback.data.ViewType;
import in.swiggy.android.viewmodelfactoryutils.e;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.collections.x;
import kotlin.collections.x0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50173a = 1;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f50174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f50175d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f50176e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f50177f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f50178g;

    public c(d0 d0Var, in.swiggy.android.analytics.interfaces.a aVar, k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar2, String str) {
        d0Var.getClass();
        aVar.getClass();
        kVar.getClass();
        cVar.getClass();
        kVar2.getClass();
        str.getClass();
        this.f50174c = d0Var;
        this.f50175d = aVar;
        this.f50176e = kVar;
        this.f50177f = cVar;
        this.f50178g = kVar2;
        this.b = str;
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.e
    public final Set a() {
        switch (this.f50173a) {
            case 0:
                return x0.b(q.a(in.swiggy.android.tejas.feature.listing.aisuggestions.model.c.class));
            default:
                return x.U(new kotlin.reflect.c[]{q.a(in.swiggy.android.tejas.feature.listing.unserviceability.model.b.class), q.a(IMFeedbackEntity.class), q.a(MartMenuItemEntity.class), q.a(in.swiggy.android.tejas.feature.listing.instamartheader.model.b.class), q.a(in.swiggy.android.tejas.feature.listing.didyoumean.model.a.class)});
        }
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.e
    public final in.swiggy.android.mvvm.base.a c(int i2, ListingCardEntity listingCardEntity, List list, HashMap map, BusinessLine businessLine, Function0 function0, HashMap map2) {
        String subText;
        String text;
        int i3;
        HashMap map3 = map2;
        int i4 = this.f50173a;
        Object obj = this.f50175d;
        Object obj2 = this.f50176e;
        Object obj3 = this.f50177f;
        Object obj4 = this.f50178g;
        Object obj5 = this.f50174c;
        AnalyticsData analyticsDataCopyWithExtraParams = null;
        listingCardEntity.getClass();
        list.getClass();
        businessLine.getClass();
        switch (i4) {
            case 0:
                if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.aisuggestions.model.c)) {
                    return null;
                }
                String str = this.b;
                b bVar = new b((in.swiggy.android.tejas.feature.listing.aisuggestions.model.c) listingCardEntity, i2, str, (in.swiggy.android.analytics.interfaces.a) obj, (k) obj2, (in.swiggy.android.commons.utils.contextservice.c) obj3, (in.swiggy.android.mvvm.services.k) obj4, ((d0) obj5).e(businessLine, null, str));
                if (bVar.f50171e.isEmpty()) {
                    return null;
                }
                return bVar;
            default:
                if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.unserviceability.model.b) {
                    in.swiggy.android.instamartcommons.viewmodels.a aVar = new in.swiggy.android.instamartcommons.viewmodels.a((in.swiggy.android.tejas.feature.listing.unserviceability.model.b) listingCardEntity);
                    ((dagger.b) obj5).injectMembers(aVar);
                    return aVar;
                }
                boolean z = false;
                if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.didyoumean.model.a) {
                    in.swiggy.android.tejas.feature.listing.didyoumean.model.a aVar2 = (in.swiggy.android.tejas.feature.listing.didyoumean.model.a) listingCardEntity;
                    AnalyticsData analyticsData = aVar2.getAnalyticsData();
                    if (analyticsData != null) {
                        analyticsData.setPosition(Integer.valueOf(i2 + 1));
                    }
                    AnalyticsData analyticsData2 = aVar2.getAnalyticsData();
                    RequestContextMetadata contextMetadata = aVar2.getContextMetadata();
                    String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                    String widgetId = aVar2.getWidgetId();
                    AnalyticsData analyticsData3 = aVar2.getAnalyticsData();
                    Map<String, String> extraData = analyticsData3 != null ? analyticsData3.getExtraData() : null;
                    if (analyticsData2 != null) {
                        if (requestId == null) {
                            requestId = "null";
                        }
                        Pair pair = new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, requestId);
                        if (widgetId == null) {
                            widgetId = "null";
                        }
                        LinkedHashMap linkedHashMapI = p0.i(pair, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, widgetId));
                        Map<? extends String, ? extends String> mapC = map3;
                        if (map3 == null) {
                            mapC = p0.c();
                        }
                        linkedHashMapI.putAll(mapC);
                        if (extraData == null) {
                            extraData = p0.c();
                        }
                        linkedHashMapI.putAll(extraData);
                        analyticsDataCopyWithExtraParams = analyticsData2.copyWithExtraParams(linkedHashMapI);
                    }
                    in.swiggy.android.searchresults.didyoumean.a aVar3 = new in.swiggy.android.searchresults.didyoumean.a(analyticsDataCopyWithExtraParams, businessLine);
                    if (businessLine != BusinessLine.Instamart ? !((i3 = i2 - 1) < 0 || i3 >= list.size() || !(list.get(i3) instanceof u)) : i2 == 0) {
                        z = true;
                    }
                    aVar3.s = z;
                    ((dagger.b) obj4).injectMembers(aVar3);
                    aVar3.b(aVar2);
                    return aVar3;
                }
                if (!(listingCardEntity instanceof IMFeedbackEntity)) {
                    if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.instamartheader.model.b)) {
                        return null;
                    }
                    in.swiggy.android.feature.search.instamart.b bVar2 = new in.swiggy.android.feature.search.instamart.b((in.swiggy.android.tejas.feature.listing.instamartheader.model.b) listingCardEntity);
                    ((dagger.b) obj).injectMembers(bVar2);
                    return bVar2;
                }
                IMFeedbackEntity iMFeedbackEntity = (IMFeedbackEntity) listingCardEntity;
                if (iMFeedbackEntity.getData().getType() == ViewType.VIEW_TYPE_SUGGEST_PRODUCT) {
                    in.swiggy.android.searchresults.instamartfeedback.b bVar3 = new in.swiggy.android.searchresults.instamartfeedback.b(iMFeedbackEntity, function0, this.b);
                    ((dagger.b) obj3).injectMembers(bVar3);
                    IMFeedbackEntity iMFeedbackEntity2 = bVar3.f64036d;
                    String title = iMFeedbackEntity2.getData().getTitle();
                    if (title != null) {
                        bVar3.f64045m.f(title);
                    }
                    String description = iMFeedbackEntity2.getData().getDescription();
                    if (description == null) {
                        return bVar3;
                    }
                    bVar3.n.f(description);
                    return bVar3;
                }
                in.swiggy.android.instamart_widgets.instamartfeedback.c cVar = (in.swiggy.android.instamart_widgets.instamartfeedback.c) CollectionsKt.V((Set) obj2);
                if (cVar == null) {
                    return null;
                }
                in.swiggy.android.instamart_widgets.instamartfeedback.b bVar4 = new in.swiggy.android.instamart_widgets.instamartfeedback.b(iMFeedbackEntity, function0, map3);
                cVar.f54685a.injectMembers(bVar4);
                IMFeedbackEntity iMFeedbackEntity3 = bVar4.f54675d;
                String header = iMFeedbackEntity3.getData().getHeader();
                if (header != null) {
                    int length = header.length();
                    int i5 = 0;
                    while (true) {
                        if (i5 >= length) {
                            i5 = -1;
                        } else if (header.charAt(i5) != '\"') {
                            i5++;
                        }
                    }
                    if (i5 != -1) {
                        in.swiggy.android.dls.span.e eVar = new in.swiggy.android.dls.span.e();
                        eVar.i(header.substring(0, i5));
                        eVar.h(TextStyleV2.BODY1_NEUTRAL_REGULAR);
                        eVar.i(header.substring(i5, header.length()));
                        eVar.h(TextStyleV2.BODY1_NEUTRAL_BOLD);
                        bVar4.f54684m.f(eVar);
                    }
                }
                String title2 = iMFeedbackEntity3.getData().getTitle();
                if (title2 != null) {
                    bVar4.n.f(title2);
                }
                String description2 = iMFeedbackEntity3.getData().getDescription();
                if (description2 != null) {
                    bVar4.o.f(description2);
                }
                CTA cta = iMFeedbackEntity3.getData().getCta();
                if (cta != null && (text = cta.getText()) != null) {
                    bVar4.p.f(text);
                }
                CTA cta2 = iMFeedbackEntity3.getData().getCta();
                if (cta2 != null && (subText = cta2.getSubText()) != null) {
                    bVar4.q.f(subText);
                }
                String title3 = iMFeedbackEntity3.getData().getPostFeedbackCard().getTitle();
                if (title3 != null) {
                    bVar4.r.f(title3);
                }
                String titleIcon = iMFeedbackEntity3.getData().getPostFeedbackCard().getTitleIcon();
                if (titleIcon != null) {
                    bVar4.v.f(titleIcon);
                }
                String description3 = iMFeedbackEntity3.getData().getPostFeedbackCard().getDescription();
                if (description3 != null) {
                    bVar4.s.f(description3);
                }
                j jVar = bVar4.f54679h;
                if (jVar == null) {
                    Intrinsics.l("dlsImageUrlBuilder");
                    throw null;
                }
                BusinessLine businessLine2 = BusinessLine.Instamart;
                bVar4.N = j.a(jVar, businessLine2, Integer.valueOf(bVar4.R3().n(g.dimen_94dp)), Integer.valueOf(bVar4.R3().n(g.dimen_92dp)), false, false, 992);
                j jVar2 = bVar4.f54679h;
                if (jVar2 == null) {
                    Intrinsics.l("dlsImageUrlBuilder");
                    throw null;
                }
                bVar4.O = j.a(jVar2, businessLine2, Integer.valueOf(bVar4.R3().n(g.dimen_20dp)), Integer.valueOf(bVar4.R3().n(g.dimen_20dp)), false, false, 992);
                j jVar3 = bVar4.f54679h;
                if (jVar3 == null) {
                    Intrinsics.l("dlsImageUrlBuilder");
                    throw null;
                }
                bVar4.P = j.a(jVar3, businessLine2, Integer.valueOf(bVar4.R3().n(g.dimen_94dp)), Integer.valueOf(bVar4.R3().n(g.dimen_94dp)), false, false, 992);
                String image = iMFeedbackEntity3.getData().getImage();
                if (image != null) {
                    bVar4.t.f(image);
                }
                String image2 = iMFeedbackEntity3.getData().getPostFeedbackCard().getImage();
                if (image2 != null) {
                    bVar4.u.f(image2);
                }
                return bVar4;
        }
    }

    public c(dagger.b bVar, dagger.b bVar2, Set set, dagger.b bVar3, dagger.b bVar4, String str) {
        bVar.getClass();
        bVar2.getClass();
        bVar3.getClass();
        bVar4.getClass();
        str.getClass();
        this.f50174c = bVar;
        this.f50175d = bVar2;
        this.f50176e = set;
        this.f50177f = bVar3;
        this.f50178g = bVar4;
        this.b = str;
    }
}
