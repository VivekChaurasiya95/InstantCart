package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.presentation.food.v2.Sku;
import com.swiggy.presentation.food.v2.SkuInfo;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuInfoData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B-\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/SkuTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/food/v2/Sku;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/SkuData;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/SkuInfoTransformer;", "skuInfoTransformer", "Lin/swiggy/android/tejas/commons/listing/analytics/transformer/AnalyticsTransformer;", "analyticsTransformer", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "ctaTransformer", "<init>", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/SkuInfoTransformer;Lin/swiggy/android/tejas/commons/listing/analytics/transformer/AnalyticsTransformer;Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/presentation/food/v2/Sku;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/SkuData;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/SkuInfoTransformer;", "Lin/swiggy/android/tejas/commons/listing/analytics/transformer/AnalyticsTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SkuTransformer implements c {

    @NotNull
    private final AnalyticsTransformer analyticsTransformer;

    @NotNull
    private final c ctaTransformer;

    @NotNull
    private final SkuInfoTransformer skuInfoTransformer;

    public SkuTransformer(@NotNull SkuInfoTransformer skuInfoTransformer, @NotNull AnalyticsTransformer analyticsTransformer, @NotNull c cVar) {
        skuInfoTransformer.getClass();
        analyticsTransformer.getClass();
        cVar.getClass();
        this.skuInfoTransformer = skuInfoTransformer;
        this.analyticsTransformer = analyticsTransformer;
        this.ctaTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public SkuData transform(@NotNull Sku t) {
        t.getClass();
        if (Intrinsics.e(t, new Sku(null, null, null, null, 15, null))) {
            return null;
        }
        SkuInfoTransformer skuInfoTransformer = this.skuInfoTransformer;
        SkuInfo info = t.getInfo();
        if (info == null) {
            info = new SkuInfo(null, null, null, null, null, null, null, false, null, null, null, null, null, null, 16383, null);
        }
        SkuInfoData skuInfoDataTransform = skuInfoTransformer.transform(info);
        AnalyticsTransformer analyticsTransformer = this.analyticsTransformer;
        Analytics analytics = t.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsDataTransform = analyticsTransformer.transform(analytics);
        c cVar = this.ctaTransformer;
        Cta primary_cta = t.getPrimary_cta();
        if (primary_cta == null) {
            primary_cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        return new SkuData(skuInfoDataTransform, (CTA) cVar.transform(primary_cta), analyticsDataTransform);
    }
}
