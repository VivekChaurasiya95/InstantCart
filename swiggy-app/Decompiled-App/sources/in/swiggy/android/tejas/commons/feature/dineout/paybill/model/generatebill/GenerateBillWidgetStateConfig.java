package in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003JE\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillWidgetStateConfig;", "", EntityTileTextContainer.TITLE, "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillWidgetStateDescription;", "floatingProgressButton", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingProgressButtonData;", "navigation", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "analytics", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "<init>", "(Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillWidgetStateDescription;Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingProgressButtonData;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;)V", "getTitle", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getDescription", "()Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillWidgetStateDescription;", "getFloatingProgressButton", "()Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingProgressButtonData;", "getNavigation", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getAnalytics", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GenerateBillWidgetStateConfig {
    private final AnalyticsData analytics;
    private final GenerateBillWidgetStateDescription description;
    private final GenerateBillFloatingProgressButtonData floatingProgressButton;
    private final CTA navigation;
    private final TextInfoV2 title;

    public /* synthetic */ GenerateBillWidgetStateConfig(TextInfoV2 textInfoV2, GenerateBillWidgetStateDescription generateBillWidgetStateDescription, GenerateBillFloatingProgressButtonData generateBillFloatingProgressButtonData, CTA cta, AnalyticsData analyticsData, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(textInfoV2, generateBillWidgetStateDescription, generateBillFloatingProgressButtonData, cta, (i2 & 16) != 0 ? null : analyticsData);
    }

    public static /* synthetic */ GenerateBillWidgetStateConfig copy$default(GenerateBillWidgetStateConfig generateBillWidgetStateConfig, TextInfoV2 textInfoV2, GenerateBillWidgetStateDescription generateBillWidgetStateDescription, GenerateBillFloatingProgressButtonData generateBillFloatingProgressButtonData, CTA cta, AnalyticsData analyticsData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            textInfoV2 = generateBillWidgetStateConfig.title;
        }
        if ((i2 & 2) != 0) {
            generateBillWidgetStateDescription = generateBillWidgetStateConfig.description;
        }
        if ((i2 & 4) != 0) {
            generateBillFloatingProgressButtonData = generateBillWidgetStateConfig.floatingProgressButton;
        }
        if ((i2 & 8) != 0) {
            cta = generateBillWidgetStateConfig.navigation;
        }
        if ((i2 & 16) != 0) {
            analyticsData = generateBillWidgetStateConfig.analytics;
        }
        AnalyticsData analyticsData2 = analyticsData;
        GenerateBillFloatingProgressButtonData generateBillFloatingProgressButtonData2 = generateBillFloatingProgressButtonData;
        return generateBillWidgetStateConfig.copy(textInfoV2, generateBillWidgetStateDescription, generateBillFloatingProgressButtonData2, cta, analyticsData2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextInfoV2 getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GenerateBillWidgetStateDescription getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final GenerateBillFloatingProgressButtonData getFloatingProgressButton() {
        return this.floatingProgressButton;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CTA getNavigation() {
        return this.navigation;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final GenerateBillWidgetStateConfig copy(TextInfoV2 title, GenerateBillWidgetStateDescription description, GenerateBillFloatingProgressButtonData floatingProgressButton, CTA navigation, AnalyticsData analytics) {
        return new GenerateBillWidgetStateConfig(title, description, floatingProgressButton, navigation, analytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenerateBillWidgetStateConfig)) {
            return false;
        }
        GenerateBillWidgetStateConfig generateBillWidgetStateConfig = (GenerateBillWidgetStateConfig) other;
        return Intrinsics.e(this.title, generateBillWidgetStateConfig.title) && Intrinsics.e(this.description, generateBillWidgetStateConfig.description) && Intrinsics.e(this.floatingProgressButton, generateBillWidgetStateConfig.floatingProgressButton) && Intrinsics.e(this.navigation, generateBillWidgetStateConfig.navigation) && Intrinsics.e(this.analytics, generateBillWidgetStateConfig.analytics);
    }

    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    public final GenerateBillWidgetStateDescription getDescription() {
        return this.description;
    }

    public final GenerateBillFloatingProgressButtonData getFloatingProgressButton() {
        return this.floatingProgressButton;
    }

    public final CTA getNavigation() {
        return this.navigation;
    }

    public final TextInfoV2 getTitle() {
        return this.title;
    }

    public int hashCode() {
        TextInfoV2 textInfoV2 = this.title;
        int iHashCode = (textInfoV2 == null ? 0 : textInfoV2.hashCode()) * 31;
        GenerateBillWidgetStateDescription generateBillWidgetStateDescription = this.description;
        int iHashCode2 = (iHashCode + (generateBillWidgetStateDescription == null ? 0 : generateBillWidgetStateDescription.hashCode())) * 31;
        GenerateBillFloatingProgressButtonData generateBillFloatingProgressButtonData = this.floatingProgressButton;
        int iHashCode3 = (iHashCode2 + (generateBillFloatingProgressButtonData == null ? 0 : generateBillFloatingProgressButtonData.hashCode())) * 31;
        CTA cta = this.navigation;
        int iHashCode4 = (iHashCode3 + (cta == null ? 0 : cta.hashCode())) * 31;
        AnalyticsData analyticsData = this.analytics;
        return iHashCode4 + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        TextInfoV2 textInfoV2 = this.title;
        GenerateBillWidgetStateDescription generateBillWidgetStateDescription = this.description;
        GenerateBillFloatingProgressButtonData generateBillFloatingProgressButtonData = this.floatingProgressButton;
        CTA cta = this.navigation;
        AnalyticsData analyticsData = this.analytics;
        StringBuilder sb = new StringBuilder("GenerateBillWidgetStateConfig(title=");
        sb.append(textInfoV2);
        sb.append(", description=");
        sb.append(generateBillWidgetStateDescription);
        sb.append(", floatingProgressButton=");
        sb.append(generateBillFloatingProgressButtonData);
        sb.append(", navigation=");
        sb.append(cta);
        sb.append(", analytics=");
        return x0.m(sb, analyticsData, ")");
    }

    public GenerateBillWidgetStateConfig(TextInfoV2 textInfoV2, GenerateBillWidgetStateDescription generateBillWidgetStateDescription, GenerateBillFloatingProgressButtonData generateBillFloatingProgressButtonData, CTA cta, AnalyticsData analyticsData) {
        this.title = textInfoV2;
        this.description = generateBillWidgetStateDescription;
        this.floatingProgressButton = generateBillFloatingProgressButtonData;
        this.navigation = cta;
        this.analytics = analyticsData;
    }
}
