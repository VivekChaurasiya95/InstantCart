package in.swiggy.android.instamart_widgets.pdp.offerpanel;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.instamart_base.product.AdditionalInfo;
import in.swiggy.android.instamart_base.product.Cta;
import in.swiggy.android.instamart_base.product.OfferPanel;
import in.swiggy.android.instamart_base.product.transformers.ImItemTransformer;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.mndutils.interfaces.p;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public class j implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f54814a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableArrayList f54815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f54816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f54817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public OfferPanel f54818f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p f54819g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f54820h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.j f54821i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.i f54822j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableBoolean f54823k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f54824l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f54825m;
    public final ObservableBoolean n;
    public final ObservableField o;
    public boolean p;
    public String q;

    public j(ArrayList arrayList, List list) {
        list.getClass();
        this.f54814a = list;
        this.b = arrayList;
        this.f54815c = new ObservableArrayList();
        this.f54816d = p0.e(new Pair(e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.instamart_widgets.f.layout_offer_panel_item)), new Pair(g.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.instamart_widgets.f.im_offer_pannel_item_v2)));
        this.f54817e = new ObservableField(new in.swiggy.android.dls.span.e(""));
        final int i2 = 0;
        this.f54823k = new ObservableBoolean(false);
        this.f54824l = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.pdp.offerpanel.h
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                j jVar = this.b;
                switch (i3) {
                    case 0:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = jVar.f54821i;
                        if (jVar2 != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar2, BusinessLine.Instamart, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    default:
                        in.swiggy.android.commonsui.utils.dls.i iVar = jVar.f54822j;
                        if (iVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                }
            }
        });
        final int i3 = 1;
        this.f54825m = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.pdp.offerpanel.h
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                j jVar = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = jVar.f54821i;
                        if (jVar2 != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar2, BusinessLine.Instamart, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    default:
                        in.swiggy.android.commonsui.utils.dls.i iVar = jVar.f54822j;
                        if (iVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                }
            }
        });
        this.n = new ObservableBoolean(false);
        this.o = new ObservableField("");
        this.p = true;
        this.q = "";
    }

    public final void a() {
        Cta cta;
        String link;
        OfferPanel offerPanel = this.f54818f;
        if (offerPanel == null || (cta = offerPanel.getCta()) == null || (link = cta.getLink()) == null) {
            return;
        }
        b(EventType.CLICK);
        p pVar = this.f54819g;
        if (pVar != null) {
            p.d(pVar, link, this.b, 2);
        } else {
            Intrinsics.l("clickActionNavigationService");
            throw null;
        }
    }

    public final void b(EventType eventType) {
        String str;
        String text;
        AdditionalInfo additionalInfo;
        String strC = "";
        int i2 = i.f54813a[eventType.ordinal()];
        if (i2 == 1) {
            str = "impression-cards-banner-offer";
        } else if (i2 != 2) {
            return;
        } else {
            str = "click-cards-banner-offer";
        }
        String str2 = str;
        LinkedHashMap linkedHashMapT = com.airbnb.lottie.compose.a.t("bl", "IM");
        try {
            Pair pair = new Pair("itemId", this.q);
            OfferPanel offerPanel = this.f54818f;
            if (offerPanel == null || (additionalInfo = offerPanel.getAdditionalInfo()) == null || (text = additionalInfo.getText()) == null) {
                text = "";
            }
            strC = in.swiggy.android.tejas.commons.utils.a.a().c(p0.g(pair, new Pair("offers-card-type", text)));
        } catch (Exception unused) {
        }
        String str3 = strC;
        ArrayList arrayList = this.b;
        if (arrayList != null) {
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
        }
        in.swiggy.android.analytics.interfaces.a aVar = this.f54820h;
        if (aVar == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        in.swiggy.android.analytics.gtm.c cVarI = aVar.i("store-item-view-instamart", str2, "-", "-", str3, linkedHashMapT);
        int i3 = i.f54813a[eventType.ordinal()];
        if (i3 == 1) {
            in.swiggy.android.analytics.interfaces.a aVar2 = this.f54820h;
            if (aVar2 != null) {
                aVar2.a(cVarI);
                return;
            } else {
                Intrinsics.l("eventHandler");
                throw null;
            }
        }
        if (i3 != 2) {
            return;
        }
        in.swiggy.android.analytics.interfaces.a aVar3 = this.f54820h;
        if (aVar3 != null) {
            aVar3.d(cVarI);
        } else {
            Intrinsics.l("eventHandler");
            throw null;
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public void init() {
        ObservableArrayList observableArrayList = this.f54815c;
        observableArrayList.clear();
        List list = this.f54814a;
        observableArrayList.addAll(list);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) obj;
            aVar.getClass();
            if (Intrinsics.e(((e) aVar).f54797d.getOfferType(), ImItemTransformer.CBCC_CASHBACK)) {
                arrayList.add(obj);
            }
        }
        in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) CollectionsKt.firstOrNull(arrayList);
        if (aVar2 != null) {
            e eVar = (e) aVar2;
            this.f54818f = eVar.f54797d;
            this.q = eVar.f54796c;
            observableArrayList.remove(aVar2);
        }
        Object objD0 = CollectionsKt.d0(observableArrayList);
        e eVar2 = objD0 instanceof e ? (e) objD0 : null;
        if (eVar2 != null) {
            eVar2.n.f(eVar2.f54803j);
        }
        OfferPanel offerPanel = this.f54818f;
        if (offerPanel != null) {
            String text = offerPanel.getText();
            String subTextColor = offerPanel.getSubTextColor();
            in.swiggy.android.customisationsheets.sheets.viewmodels.h hVar = new in.swiggy.android.customisationsheets.sheets.viewmodels.h(29, this, offerPanel);
            if (text == null || subTextColor == null) {
                return;
            }
            hVar.invoke(text, subTextColor);
        }
    }
}
