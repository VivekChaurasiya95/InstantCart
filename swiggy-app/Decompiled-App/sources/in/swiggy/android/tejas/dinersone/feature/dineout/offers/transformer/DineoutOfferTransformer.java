package in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer;

import androidx.camera.camera2.internal.l;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.RichText;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.gandalf.widgets.v2.TooltipV2;
import com.swiggy.presentation.dinersone.v1.LogoCtx;
import com.swiggy.presentation.dinersone.v1.TermsAndConditions;
import in.swiggy.android.tejas.commons.feature.dineout.dynamictooltip.DynamicTooltipV2Entity;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.DineoutOffer;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.OfferTermsAndConditions;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.transformers.b;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.b0;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0091\u0001\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0001\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u0001\u0012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u0001\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u001c*\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b \u0010!R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\"R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\"R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\"R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\"R \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\"R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010#R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010$R \u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\"¨\u0006%"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/offers/transformer/DineoutOfferTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/DineoutOffer;", "Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/DineoutOffer;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsTransformer", "Lcom/swiggy/presentation/dinersone/v1/LogoCtx;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LogoCtx;", "logoCtxTransformer", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "ctaTransformer", "Lcom/swiggy/presentation/dinersone/v1/TermsAndConditions;", "Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/OfferTermsAndConditions;", "tncTransformer", "Lcom/swiggy/gandalf/widgets/v2/RichText;", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/TextInfo;", "textInfoTransformer", "Lin/swiggy/android/tejas/commons/transformers/g;", "textInfoV2Transformer", "Lin/swiggy/android/tejas/commons/transformers/b;", "dynamicTooltipTransformer", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "fontTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/g;Lin/swiggy/android/tejas/commons/transformers/b;Lin/swiggy/android/tejas/commons/transformers/c;)V", "", "nullIfBlank", "(Ljava/lang/String;)Ljava/lang/String;", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/DineoutOffer;)Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/DineoutOffer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/commons/transformers/g;", "Lin/swiggy/android/tejas/commons/transformers/b;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineoutOfferTransformer implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c ctaTransformer;

    @NotNull
    private final b dynamicTooltipTransformer;

    @NotNull
    private final c fontTransformer;

    @NotNull
    private final c logoCtxTransformer;

    @NotNull
    private final c textInfoTransformer;

    @NotNull
    private final g textInfoV2Transformer;

    @NotNull
    private final c tncTransformer;

    public DineoutOfferTransformer(@NotNull c cVar, @NotNull c cVar2, @NotNull c cVar3, @NotNull c cVar4, @NotNull c cVar5, @NotNull g gVar, @NotNull b bVar, @NotNull c cVar6) {
        cVar.getClass();
        cVar2.getClass();
        cVar3.getClass();
        cVar4.getClass();
        cVar5.getClass();
        gVar.getClass();
        bVar.getClass();
        cVar6.getClass();
        this.analyticsTransformer = cVar;
        this.logoCtxTransformer = cVar2;
        this.ctaTransformer = cVar3;
        this.tncTransformer = cVar4;
        this.textInfoTransformer = cVar5;
        this.textInfoV2Transformer = gVar;
        this.dynamicTooltipTransformer = bVar;
        this.fontTransformer = cVar6;
    }

    private final String nullIfBlank(String str) {
        if (str == null || StringsKt.T(str)) {
            return null;
        }
        return str;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public DineoutOffer transform(@NotNull com.swiggy.presentation.dinersone.v1.DineoutOffer t) {
        String info;
        TextInfoV2 textInfoV2;
        TextInfo title;
        t.getClass();
        DynamicTooltipV2Entity dynamicTooltipV2EntityTransform = null;
        if (t.equals(new com.swiggy.presentation.dinersone.v1.DineoutOffer(null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 16777215, null))) {
            return null;
        }
        if (StringsKt.T(t.getTitle())) {
            TextInfo text_info = t.getText_info();
            info = text_info != null ? text_info.getInfo() : null;
            if (info == null) {
                info = "";
            }
        } else {
            info = t.getTitle();
        }
        String strP = l.p(info, t.getDescription(), t.getSubtitle(), t.getAdjoining_subtext());
        TextInfo text_info2 = t.getText_info();
        String info2 = text_info2 != null ? text_info2.getInfo() : null;
        if (info2 == null || StringsKt.T(info2)) {
            textInfoV2 = new TextInfoV2(t.getTitle(), "", null, 28);
        } else {
            g gVar = this.textInfoV2Transformer;
            TextInfo text_info3 = t.getText_info();
            if (text_info3 == null) {
                text_info3 = new TextInfo(null, null, null, false, null, null, null, 127, null);
            }
            textInfoV2 = gVar.transform(text_info3);
        }
        TextInfoV2 textInfoV3 = textInfoV2;
        List<LogoCtx> offer_callout = t.getOffer_callout();
        ArrayList arrayList = new ArrayList(b0.q(offer_callout, 10));
        Iterator<T> it = offer_callout.iterator();
        while (it.hasNext()) {
            arrayList.add((in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LogoCtx) this.logoCtxTransformer.transform((LogoCtx) it.next()));
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        TooltipV2 offer_tooltip = t.getOffer_tooltip();
        String info3 = (offer_tooltip == null || (title = offer_tooltip.getTitle()) == null) ? null : title.getInfo();
        if (info3 != null && info3.length() != 0) {
            b bVar = this.dynamicTooltipTransformer;
            TooltipV2 offer_tooltip2 = t.getOffer_tooltip();
            if (offer_tooltip2 == null) {
                offer_tooltip2 = new TooltipV2(null, null, null, null, null, null, null, null, 255, null);
            }
            dynamicTooltipV2EntityTransform = bVar.transform(offer_tooltip2);
        }
        DynamicTooltipV2Entity dynamicTooltipV2Entity = dynamicTooltipV2EntityTransform;
        String strNullIfBlank = nullIfBlank(t.getSubtitle());
        String strNullIfBlank2 = nullIfBlank(t.getDescription());
        String strNullIfBlank3 = nullIfBlank(t.getAdjoining_subtext());
        c cVar = this.textInfoTransformer;
        RichText secondary_subtext = t.getSecondary_subtext();
        if (secondary_subtext == null) {
            secondary_subtext = new RichText(null, null, null, null, null, null, null, 127, null);
        }
        in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.TextInfo textInfo = (in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.TextInfo) cVar.transform(secondary_subtext);
        c cVar2 = this.logoCtxTransformer;
        LogoCtx offer_logo = t.getOffer_logo();
        if (offer_logo == null) {
            offer_logo = new LogoCtx(null, null, null, null, null, null, null, 127, null);
        }
        in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LogoCtx logoCtx = (in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LogoCtx) cVar2.transform(offer_logo);
        c cVar3 = this.ctaTransformer;
        Cta cta = t.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar3.transform(cta);
        c cVar4 = this.tncTransformer;
        TermsAndConditions tnc = t.getTnc();
        if (tnc == null) {
            tnc = new TermsAndConditions(null, null, null, 7, null);
        }
        OfferTermsAndConditions offerTermsAndConditions = (OfferTermsAndConditions) cVar4.transform(tnc);
        c cVar5 = this.analyticsTransformer;
        Analytics analytics = t.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData = (AnalyticsData) cVar5.transform(analytics);
        c cVar6 = this.logoCtxTransformer;
        LogoCtx offer_theme = t.getOffer_theme();
        if (offer_theme == null) {
            offer_theme = new LogoCtx(null, null, null, null, null, null, null, 127, null);
        }
        return new DineoutOffer(strP, textInfoV3, strNullIfBlank, strNullIfBlank2, strNullIfBlank3, textInfo, logoCtx, cta2, offerTermsAndConditions, analyticsData, (in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LogoCtx) cVar6.transform(offer_theme), arrayList2, dynamicTooltipV2Entity, (LabelFont) this.fontTransformer.transform(t.getTitle_font()), (LabelFont) this.fontTransformer.transform(t.getSubtitle_font()));
    }
}
