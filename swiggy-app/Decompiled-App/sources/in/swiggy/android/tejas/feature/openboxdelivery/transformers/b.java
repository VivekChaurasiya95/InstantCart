package in.swiggy.android.tejas.feature.openboxdelivery.transformers;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.StylizedText;
import com.swiggy.gandalf.widgets.v2.TrackOrderOTPVerification;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.cta.transformer.CtaTransformer;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {

    @NotNull
    private final AnalyticsTransformer analyticsTransformer;

    @NotNull
    private final CtaTransformer ctaTransformer;

    @NotNull
    private final a stylizedTextTransformer;

    public b(CtaTransformer ctaTransformer, AnalyticsTransformer analyticsTransformer, a aVar) {
        this.ctaTransformer = ctaTransformer;
        this.analyticsTransformer = analyticsTransformer;
        this.stylizedTextTransformer = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x012c  */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final in.swiggy.android.tejas.feature.openboxdelivery.models.b transform(TrackOrderOTPVerification.TrackOrderOTPItem trackOrderOTPItem) {
        String lowerCase;
        in.swiggy.android.tejas.feature.openboxdelivery.models.a aVar;
        trackOrderOTPItem.getClass();
        String item_id = trackOrderOTPItem.getItem_id();
        a aVar2 = this.stylizedTextTransformer;
        StylizedText title = trackOrderOTPItem.getTitle();
        if (title == null) {
            title = new StylizedText(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
        }
        aVar2.getClass();
        in.swiggy.android.tejas.feature.openboxdelivery.models.StylizedText stylizedTextA = a.a(title);
        a aVar3 = this.stylizedTextTransformer;
        StylizedText subtitle = trackOrderOTPItem.getSubtitle();
        if (subtitle == null) {
            subtitle = new StylizedText(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
        }
        aVar3.getClass();
        in.swiggy.android.tejas.feature.openboxdelivery.models.StylizedText stylizedTextA2 = a.a(subtitle);
        a aVar4 = this.stylizedTextTransformer;
        StylizedText otp = trackOrderOTPItem.getOtp();
        if (otp == null) {
            otp = new StylizedText(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
        }
        aVar4.getClass();
        in.swiggy.android.tejas.feature.openboxdelivery.models.StylizedText stylizedTextA3 = a.a(otp);
        String item_image_id = trackOrderOTPItem.getItem_image_id();
        String background_image_id = trackOrderOTPItem.getBackground_image_id();
        AnalyticsTransformer analyticsTransformer = this.analyticsTransformer;
        Analytics analytics_context = trackOrderOTPItem.getAnalytics_context();
        if (analytics_context == null) {
            analytics_context = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsDataTransform = analyticsTransformer.transform(analytics_context);
        CtaTransformer ctaTransformer = this.ctaTransformer;
        Cta cta_link = trackOrderOTPItem.getCta_link();
        if (cta_link == null) {
            cta_link = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA ctaTransform = ctaTransformer.transform(cta_link);
        in.swiggy.android.tejas.feature.openboxdelivery.models.a.C0117a c0117a = in.swiggy.android.tejas.feature.openboxdelivery.models.a.Companion;
        String otp_status = trackOrderOTPItem.getOtp_status();
        c0117a.getClass();
        if (otp_status != null) {
            lowerCase = otp_status.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        } else {
            lowerCase = null;
        }
        if (lowerCase == null) {
            aVar = in.swiggy.android.tejas.feature.openboxdelivery.models.a.c.INSTANCE;
        } else {
            int iHashCode = lowerCase.hashCode();
            if (iHashCode != -1994383672) {
                if (iHashCode != -608496514) {
                    if (iHashCode == -468155295 && lowerCase.equals("unverified")) {
                        aVar = in.swiggy.android.tejas.feature.openboxdelivery.models.a.d.INSTANCE;
                    } else {
                        aVar = in.swiggy.android.tejas.feature.openboxdelivery.models.a.c.INSTANCE;
                    }
                } else if (lowerCase.equals("rejected")) {
                    aVar = in.swiggy.android.tejas.feature.openboxdelivery.models.a.b.INSTANCE;
                } else {
                    aVar = in.swiggy.android.tejas.feature.openboxdelivery.models.a.c.INSTANCE;
                }
            } else if (lowerCase.equals("verified")) {
                aVar = in.swiggy.android.tejas.feature.openboxdelivery.models.a.e.INSTANCE;
            } else {
                aVar = in.swiggy.android.tejas.feature.openboxdelivery.models.a.c.INSTANCE;
            }
        }
        return new in.swiggy.android.tejas.feature.openboxdelivery.models.b(item_id, stylizedTextA, stylizedTextA2, stylizedTextA3, item_image_id, background_image_id, analyticsDataTransform, ctaTransform, aVar, trackOrderOTPItem.getShow_item_divider());
    }
}
