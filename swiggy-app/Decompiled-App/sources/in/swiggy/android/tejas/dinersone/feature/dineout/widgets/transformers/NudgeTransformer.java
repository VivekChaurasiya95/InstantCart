package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.AutoHide;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.presentation.dinersone.v1.Content;
import com.swiggy.presentation.dinersone.v1.Nudge;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.widgets.model.NudgeContent;
import in.swiggy.android.tejas.commons.widgets.model.NudgeData;
import in.swiggy.android.tejas.commons.widgets.model.NudgeFrequency;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B5\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0001\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0014R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0015¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/NudgeTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/Nudge;", "Lin/swiggy/android/tejas/commons/widgets/model/NudgeData;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/NudgeContentTransformer;", "nudgeContentTransformer", "Lin/swiggy/android/tejas/commons/listing/analytics/transformer/AnalyticsTransformer;", "analyticsTransformer", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "ctaTransformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/NudgeFrequencyTransformer;", "nudgeFrequencyTransformer", "<init>", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/NudgeContentTransformer;Lin/swiggy/android/tejas/commons/listing/analytics/transformer/AnalyticsTransformer;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/NudgeFrequencyTransformer;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/Nudge;)Lin/swiggy/android/tejas/commons/widgets/model/NudgeData;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/NudgeContentTransformer;", "Lin/swiggy/android/tejas/commons/listing/analytics/transformer/AnalyticsTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/NudgeFrequencyTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NudgeTransformer implements c {

    @NotNull
    private final AnalyticsTransformer analyticsTransformer;

    @NotNull
    private final c ctaTransformer;

    @NotNull
    private final NudgeContentTransformer nudgeContentTransformer;

    @NotNull
    private final NudgeFrequencyTransformer nudgeFrequencyTransformer;

    public NudgeTransformer(@NotNull NudgeContentTransformer nudgeContentTransformer, @NotNull AnalyticsTransformer analyticsTransformer, @NotNull c cVar, @NotNull NudgeFrequencyTransformer nudgeFrequencyTransformer) {
        nudgeContentTransformer.getClass();
        analyticsTransformer.getClass();
        cVar.getClass();
        nudgeFrequencyTransformer.getClass();
        this.nudgeContentTransformer = nudgeContentTransformer;
        this.analyticsTransformer = analyticsTransformer;
        this.ctaTransformer = cVar;
        this.nudgeFrequencyTransformer = nudgeFrequencyTransformer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public NudgeData transform(@NotNull Nudge t) {
        t.getClass();
        if (Intrinsics.e(t, new Nudge(null, 0 == true ? 1 : 0, null, null, null, null, null, null, null, 511, null))) {
            return null;
        }
        NudgeContentTransformer nudgeContentTransformer = this.nudgeContentTransformer;
        Content content = t.getContent();
        if (content == null) {
            content = new Content(null, null, null, 7, null);
        }
        NudgeContent nudgeContentTransform = nudgeContentTransformer.transform(content);
        if (nudgeContentTransform == null) {
            return null;
        }
        AnalyticsTransformer analyticsTransformer = this.analyticsTransformer;
        Analytics analytics = t.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsDataTransform = analyticsTransformer.transform(analytics);
        c cVar = this.ctaTransformer;
        Cta cta = t.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar.transform(cta);
        String id = t.getId();
        Nudge.NudgeFrequency frequency_capping = t.getFrequency_capping();
        NudgeFrequency nudgeFrequencyTransform = frequency_capping != null ? this.nudgeFrequencyTransformer.transform(frequency_capping) : null;
        AutoHide auto_hide = t.getAuto_hide();
        in.swiggy.android.tejas.commons.widgets.model.AutoHide autoHide = auto_hide != null ? new in.swiggy.android.tejas.commons.widgets.model.AutoHide(auto_hide.getHide(), auto_hide.getDuration()) : null;
        c cVar2 = this.ctaTransformer;
        Cta secondary_cta = t.getSecondary_cta();
        if (secondary_cta == null) {
            secondary_cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        return new NudgeData(nudgeContentTransform, analyticsDataTransform, cta2, id, nudgeFrequencyTransform, autoHide, (CTA) cVar2.transform(secondary_cta));
    }
}
