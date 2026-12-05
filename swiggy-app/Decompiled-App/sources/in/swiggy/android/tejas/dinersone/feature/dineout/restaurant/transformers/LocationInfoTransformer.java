package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import com.swiggy.gandalf.widgets.v2.AdditionalInfo;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.presentation.dinersone.v1.City;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.AdditionalInfoData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.LocationInfo;
import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B5\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0013R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0014R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0015¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/LocationInfoTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/LocationInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/LocationInfo;", "Lcom/swiggy/presentation/dinersone/v1/City;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/City;", "cityTransformer", "Lin/swiggy/android/tejas/commons/transformers/g;", "textInfoV2Transformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/AdditionalInfoDataTransformer;", "additionalInfoTransformer", "Lin/swiggy/android/tejas/commons/listing/analytics/transformer/AnalyticsTransformer;", "analyticsTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/g;Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/AdditionalInfoDataTransformer;Lin/swiggy/android/tejas/commons/listing/analytics/transformer/AnalyticsTransformer;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/LocationInfo;)Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/LocationInfo;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/commons/transformers/g;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/AdditionalInfoDataTransformer;", "Lin/swiggy/android/tejas/commons/listing/analytics/transformer/AnalyticsTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LocationInfoTransformer implements c {

    @NotNull
    private final AdditionalInfoDataTransformer additionalInfoTransformer;

    @NotNull
    private final AnalyticsTransformer analyticsTransformer;

    @NotNull
    private final c cityTransformer;

    @NotNull
    private final g textInfoV2Transformer;

    public LocationInfoTransformer(@NotNull c cVar, @NotNull g gVar, @NotNull AdditionalInfoDataTransformer additionalInfoDataTransformer, @NotNull AnalyticsTransformer analyticsTransformer) {
        cVar.getClass();
        gVar.getClass();
        additionalInfoDataTransformer.getClass();
        analyticsTransformer.getClass();
        this.cityTransformer = cVar;
        this.textInfoV2Transformer = gVar;
        this.additionalInfoTransformer = additionalInfoDataTransformer;
        this.analyticsTransformer = analyticsTransformer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public LocationInfo transform(@NotNull com.swiggy.presentation.dinersone.v1.LocationInfo t) {
        t.getClass();
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (Intrinsics.e(t, new com.swiggy.presentation.dinersone.v1.LocationInfo(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143, null))) {
            return null;
        }
        String distance_string = t.getDistance_string();
        String address = t.getAddress();
        String formatted_address = t.getFormatted_address();
        String navigation_url = t.getNavigation_url();
        String lat = t.getLat();
        String str = t.getLong();
        String landmark_name = t.getLandmark_name();
        c cVar = this.cityTransformer;
        City city = t.getCity();
        if (city == null) {
            city = new City(objArr3 == true ? 1 : 0, objArr2 == true ? 1 : 0, 3, objArr == true ? 1 : 0);
        }
        in.swiggy.android.tejas.commons.feature.dineout.widgets.model.City city2 = (in.swiggy.android.tejas.commons.feature.dineout.widgets.model.City) cVar.transform(city);
        g gVar = this.textInfoV2Transformer;
        TextInfo text = t.getText();
        if (text == null) {
            text = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2Transform = gVar.transform(text);
        g gVar2 = this.textInfoV2Transformer;
        TextInfo subtext = t.getSubtext();
        if (subtext == null) {
            subtext = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2Transform2 = gVar2.transform(subtext);
        String icon_url = t.getIcon_url();
        AdditionalInfoDataTransformer additionalInfoDataTransformer = this.additionalInfoTransformer;
        AdditionalInfo additional_info = t.getAdditional_info();
        if (additional_info == null) {
            additional_info = new AdditionalInfo(null, null, null, null, 15, null);
        }
        AdditionalInfoData additionalInfoDataTransform = additionalInfoDataTransformer.transform(additional_info);
        AnalyticsTransformer analyticsTransformer = this.analyticsTransformer;
        Analytics analytics = t.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new LocationInfo(distance_string, address, formatted_address, navigation_url, lat, str, landmark_name, city2, textInfoV2Transform, textInfoV2Transform2, icon_url, additionalInfoDataTransform, analyticsTransformer.transform(analytics));
    }
}
