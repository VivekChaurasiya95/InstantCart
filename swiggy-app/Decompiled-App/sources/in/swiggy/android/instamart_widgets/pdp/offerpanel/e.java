package in.swiggy.android.instamart_widgets.pdp.offerpanel;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.instamart_base.product.AdditionalInfo;
import in.swiggy.android.instamart_base.product.Cta;
import in.swiggy.android.instamart_base.product.OfferPanel;
import in.swiggy.android.listingkit.model.im.EventType;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public class e implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f54795a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f54796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OfferPanel f54797d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f54798e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f54799f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f54800g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f54801h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f54802i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f54803j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.listingkit.interfaces.k f54804k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f54805l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableBoolean f54806m;
    public final ObservableBoolean n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;

    public e(int i2, String str, String str2, OfferPanel offerPanel, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.mvvm.services.k kVar, boolean z, boolean z2) {
        str.getClass();
        str2.getClass();
        offerPanel.getClass();
        aVar.getClass();
        jVar.getClass();
        iVar.getClass();
        kVar.getClass();
        this.f54795a = i2;
        this.b = str;
        this.f54796c = str2;
        this.f54797d = offerPanel;
        this.f54798e = aVar;
        this.f54799f = jVar;
        this.f54800g = iVar;
        this.f54801h = kVar;
        this.f54802i = z;
        this.f54803j = z2;
        this.f54805l = new ObservableField();
        this.f54806m = new ObservableBoolean(z);
        final int i3 = 0;
        this.n = new ObservableBoolean(false);
        final int i4 = 1;
        this.o = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.pdp.offerpanel.b
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                e eVar = this.b;
                switch (i5) {
                    case 0:
                        e eVar2 = this.b;
                        OfferPanel offerPanel2 = eVar2.f54797d;
                        String text = offerPanel2.getText();
                        String textColor = offerPanel2.getTextColor();
                        TextColor textColorG = textColor != null ? in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(textColor, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS) : null;
                        String subText = offerPanel2.getSubText();
                        String subTextColor = offerPanel2.getSubTextColor();
                        TextColor textColorG2 = subTextColor != null ? in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(subTextColor, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS) : null;
                        List<String> icons = offerPanel2.getIcons();
                        in.swiggy.android.dls.imageloading.h hVar = (in.swiggy.android.dls.imageloading.h) eVar2.o.getF87262a();
                        in.swiggy.android.dls.imageloading.g gVar = (in.swiggy.android.dls.imageloading.g) eVar2.p.getF87262a();
                        int i6 = in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp;
                        int i7 = in.swiggy.dls.im.componentkit.b.im_ck_dimen_9dp;
                        CardThemeColor cardThemeColor = CardThemeColor.COLOR_BACKGROUND_PRIMARY;
                        in.swiggy.dls.common_component_kit.view.stackedimageview.a aVar2 = new in.swiggy.dls.common_component_kit.view.stackedimageview.a(icons, hVar, gVar, null, false, i6, i7, 0, new in.swiggy.android.dls.cardcontainer.a(new in.swiggy.android.dls.cardcontainer.k(cardThemeColor, 1.5f), in.swiggy.android.dls.cardcontainer.e.f44049l, in.swiggy.android.dls.cardcontainer.h.f44054a, cardThemeColor, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48), 152);
                        AdditionalInfo additionalInfo = offerPanel2.getAdditionalInfo();
                        String text2 = additionalInfo != null ? additionalInfo.getText() : null;
                        AdditionalInfo additionalInfo2 = offerPanel2.getAdditionalInfo();
                        String textColor2 = additionalInfo2 != null ? additionalInfo2.getTextColor() : null;
                        TextColor textColorG3 = textColor2 != null ? in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(textColor2, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS) : null;
                        Cta cta = offerPanel2.getCta();
                        return new in.swiggy.dls.im.componentkit.items.offerPanel.a(text, textColorG, subText, textColorG2, aVar2, text2, textColorG3, !eVar2.f54803j, new c(offerPanel2), cta != null ? cta.getLink() : null, new OfferPanelItemViewModel$dataModel$2$1$1(1, eVar2, e.class, "onItemClicked", "onItemClicked(Ljava/lang/String;)V", 0));
                    case 1:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = eVar.f54799f;
                        BusinessLine businessLine = BusinessLine.Instamart;
                        in.swiggy.android.mvvm.services.k kVar2 = eVar.f54801h;
                        return in.swiggy.android.commonsui.utils.dls.j.a(jVar2, businessLine, Integer.valueOf(kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_16dp)), Integer.valueOf(kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_16dp)), false, false, 994);
                    default:
                        return in.swiggy.android.commonsui.utils.dls.i.c(eVar.f54800g, in.swiggy.dls.im.componentkit.c.im_ck_placeholder_grey, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                }
            }
        });
        final int i5 = 2;
        this.p = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.pdp.offerpanel.b
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                e eVar = this.b;
                switch (i6) {
                    case 0:
                        e eVar2 = this.b;
                        OfferPanel offerPanel2 = eVar2.f54797d;
                        String text = offerPanel2.getText();
                        String textColor = offerPanel2.getTextColor();
                        TextColor textColorG = textColor != null ? in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(textColor, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS) : null;
                        String subText = offerPanel2.getSubText();
                        String subTextColor = offerPanel2.getSubTextColor();
                        TextColor textColorG2 = subTextColor != null ? in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(subTextColor, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS) : null;
                        List<String> icons = offerPanel2.getIcons();
                        in.swiggy.android.dls.imageloading.h hVar = (in.swiggy.android.dls.imageloading.h) eVar2.o.getF87262a();
                        in.swiggy.android.dls.imageloading.g gVar = (in.swiggy.android.dls.imageloading.g) eVar2.p.getF87262a();
                        int i7 = in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp;
                        int i8 = in.swiggy.dls.im.componentkit.b.im_ck_dimen_9dp;
                        CardThemeColor cardThemeColor = CardThemeColor.COLOR_BACKGROUND_PRIMARY;
                        in.swiggy.dls.common_component_kit.view.stackedimageview.a aVar2 = new in.swiggy.dls.common_component_kit.view.stackedimageview.a(icons, hVar, gVar, null, false, i7, i8, 0, new in.swiggy.android.dls.cardcontainer.a(new in.swiggy.android.dls.cardcontainer.k(cardThemeColor, 1.5f), in.swiggy.android.dls.cardcontainer.e.f44049l, in.swiggy.android.dls.cardcontainer.h.f44054a, cardThemeColor, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48), 152);
                        AdditionalInfo additionalInfo = offerPanel2.getAdditionalInfo();
                        String text2 = additionalInfo != null ? additionalInfo.getText() : null;
                        AdditionalInfo additionalInfo2 = offerPanel2.getAdditionalInfo();
                        String textColor2 = additionalInfo2 != null ? additionalInfo2.getTextColor() : null;
                        TextColor textColorG3 = textColor2 != null ? in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(textColor2, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS) : null;
                        Cta cta = offerPanel2.getCta();
                        return new in.swiggy.dls.im.componentkit.items.offerPanel.a(text, textColorG, subText, textColorG2, aVar2, text2, textColorG3, !eVar2.f54803j, new c(offerPanel2), cta != null ? cta.getLink() : null, new OfferPanelItemViewModel$dataModel$2$1$1(1, eVar2, e.class, "onItemClicked", "onItemClicked(Ljava/lang/String;)V", 0));
                    case 1:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = eVar.f54799f;
                        BusinessLine businessLine = BusinessLine.Instamart;
                        in.swiggy.android.mvvm.services.k kVar2 = eVar.f54801h;
                        return in.swiggy.android.commonsui.utils.dls.j.a(jVar2, businessLine, Integer.valueOf(kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_16dp)), Integer.valueOf(kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_16dp)), false, false, 994);
                    default:
                        return in.swiggy.android.commonsui.utils.dls.i.c(eVar.f54800g, in.swiggy.dls.im.componentkit.c.im_ck_placeholder_grey, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                }
            }
        });
        this.q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.pdp.offerpanel.b
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i3;
                e eVar = this.b;
                switch (i6) {
                    case 0:
                        e eVar2 = this.b;
                        OfferPanel offerPanel2 = eVar2.f54797d;
                        String text = offerPanel2.getText();
                        String textColor = offerPanel2.getTextColor();
                        TextColor textColorG = textColor != null ? in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(textColor, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS) : null;
                        String subText = offerPanel2.getSubText();
                        String subTextColor = offerPanel2.getSubTextColor();
                        TextColor textColorG2 = subTextColor != null ? in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(subTextColor, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS) : null;
                        List<String> icons = offerPanel2.getIcons();
                        in.swiggy.android.dls.imageloading.h hVar = (in.swiggy.android.dls.imageloading.h) eVar2.o.getF87262a();
                        in.swiggy.android.dls.imageloading.g gVar = (in.swiggy.android.dls.imageloading.g) eVar2.p.getF87262a();
                        int i7 = in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp;
                        int i8 = in.swiggy.dls.im.componentkit.b.im_ck_dimen_9dp;
                        CardThemeColor cardThemeColor = CardThemeColor.COLOR_BACKGROUND_PRIMARY;
                        in.swiggy.dls.common_component_kit.view.stackedimageview.a aVar2 = new in.swiggy.dls.common_component_kit.view.stackedimageview.a(icons, hVar, gVar, null, false, i7, i8, 0, new in.swiggy.android.dls.cardcontainer.a(new in.swiggy.android.dls.cardcontainer.k(cardThemeColor, 1.5f), in.swiggy.android.dls.cardcontainer.e.f44049l, in.swiggy.android.dls.cardcontainer.h.f44054a, cardThemeColor, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48), 152);
                        AdditionalInfo additionalInfo = offerPanel2.getAdditionalInfo();
                        String text2 = additionalInfo != null ? additionalInfo.getText() : null;
                        AdditionalInfo additionalInfo2 = offerPanel2.getAdditionalInfo();
                        String textColor2 = additionalInfo2 != null ? additionalInfo2.getTextColor() : null;
                        TextColor textColorG3 = textColor2 != null ? in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(textColor2, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS) : null;
                        Cta cta = offerPanel2.getCta();
                        return new in.swiggy.dls.im.componentkit.items.offerPanel.a(text, textColorG, subText, textColorG2, aVar2, text2, textColorG3, !eVar2.f54803j, new c(offerPanel2), cta != null ? cta.getLink() : null, new OfferPanelItemViewModel$dataModel$2$1$1(1, eVar2, e.class, "onItemClicked", "onItemClicked(Ljava/lang/String;)V", 0));
                    case 1:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = eVar.f54799f;
                        BusinessLine businessLine = BusinessLine.Instamart;
                        in.swiggy.android.mvvm.services.k kVar2 = eVar.f54801h;
                        return in.swiggy.android.commonsui.utils.dls.j.a(jVar2, businessLine, Integer.valueOf(kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_16dp)), Integer.valueOf(kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_16dp)), false, false, 994);
                    default:
                        return in.swiggy.android.commonsui.utils.dls.i.c(eVar.f54800g, in.swiggy.dls.im.componentkit.c.im_ck_placeholder_grey, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                }
            }
        });
    }

    public final void a(EventType eventType) {
        String str;
        String strC;
        String text;
        OfferPanel offerPanel = this.f54797d;
        int i2 = d.f54794a[eventType.ordinal()];
        if (i2 == 1) {
            str = "impression-banner";
        } else if (i2 != 2) {
            return;
        } else {
            str = "click-banner";
        }
        String str2 = str;
        LinkedHashMap linkedHashMapT = com.airbnb.lottie.compose.a.t("bl", "IM");
        try {
            Pair pair = new Pair("itemId", this.f54796c);
            Pair pair2 = new Pair("offerType", offerPanel.getOfferType());
            String text2 = offerPanel.getText();
            if (text2 == null) {
                text2 = "-";
            }
            Pair pair3 = new Pair("offerValue", text2);
            AdditionalInfo additionalInfo = offerPanel.getAdditionalInfo();
            if (additionalInfo == null || (text = additionalInfo.getText()) == null) {
                text = "-";
            }
            strC = in.swiggy.android.tejas.commons.utils.a.a().c(p0.g(pair, pair2, pair3, new Pair("addoff", text)));
        } catch (Exception e2) {
            w.g(e2.getMessage());
            strC = "";
        }
        String str3 = strC;
        String subText = offerPanel.getSubText();
        in.swiggy.android.analytics.gtm.c cVarS = this.f54798e.s(this.b, str2, subText == null ? "-" : subText, this.f54795a, str3, linkedHashMapT);
        int i3 = d.f54794a[eventType.ordinal()];
        in.swiggy.android.analytics.interfaces.a aVar = this.f54798e;
        if (i3 == 1) {
            aVar.a(cVarS);
        } else {
            if (i3 != 2) {
                return;
            }
            aVar.d(cVarS);
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        this.f54806m.f(this.f54802i);
        this.f54805l.f((in.swiggy.dls.im.componentkit.items.offerPanel.a) this.q.getF87262a());
        a(EventType.IMPRESSION);
    }
}
