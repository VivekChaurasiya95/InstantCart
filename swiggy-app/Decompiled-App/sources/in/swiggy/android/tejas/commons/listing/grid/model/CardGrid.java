package in.swiggy.android.tejas.commons.listing.grid.model;

import androidx.compose.ui.unit.a;
import com.google.mlkit.vision.barcode.common.Barcode;
import defpackage.w;
import in.swiggy.android.tejas.commons.container.model.ContainerAnimation;
import in.swiggy.android.tejas.commons.feature.home.grid.model.footer.FooterEntity;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0099\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u001a\u0010\u001bJ\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0005HÆ\u0003J\t\u00106\u001a\u00020\u0007HÆ\u0003J\t\u00107\u001a\u00020\tHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u00109\u001a\u00020\rHÆ\u0003J\t\u0010:\u001a\u00020\u000fHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\t\u0010=\u001a\u00020\u000fHÆ\u0003J\t\u0010>\u001a\u00020\u000fHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\tHÆ\u0003J£\u0001\u0010B\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u000f2\b\b\u0002\u0010\u0015\u001a\u00020\u000f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010C\u001a\u00020\u000f2\b\u0010D\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010E\u001a\u00020FHÖ\u0001J\t\u0010G\u001a\u00020\tHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010*R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u0014\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b/\u0010*R\u0011\u0010\u0015\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010*R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b0\u0010#R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b3\u0010#¨\u0006H"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/CardGrid;", "", "header", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridHeaderData;", "layout", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridLayout;", "widgetItem", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridWidgetItem;", "id", "", "footer", "Lin/swiggy/android/tejas/commons/feature/home/grid/model/footer/FooterEntity;", "type", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridType;", "isMenuVisitable", "", "analytics", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "animationConfig", "Lin/swiggy/android/tejas/commons/container/model/ContainerAnimation;", "shouldUsePercTracker", "isFrequencyCappingEnabled", "entityType", "frequencyCapping", "Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;", "entityId", "<init>", "(Lin/swiggy/android/tejas/commons/listing/grid/model/GridHeaderData;Lin/swiggy/android/tejas/commons/listing/grid/model/GridLayout;Lin/swiggy/android/tejas/commons/listing/grid/model/GridWidgetItem;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/home/grid/model/footer/FooterEntity;Lin/swiggy/android/tejas/commons/listing/grid/model/GridType;ZLin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Lin/swiggy/android/tejas/commons/container/model/ContainerAnimation;ZZLjava/lang/String;Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;Ljava/lang/String;)V", "getHeader", "()Lin/swiggy/android/tejas/commons/listing/grid/model/GridHeaderData;", "getLayout", "()Lin/swiggy/android/tejas/commons/listing/grid/model/GridLayout;", "getWidgetItem", "()Lin/swiggy/android/tejas/commons/listing/grid/model/GridWidgetItem;", "getId", "()Ljava/lang/String;", "getFooter", "()Lin/swiggy/android/tejas/commons/feature/home/grid/model/footer/FooterEntity;", "getType", "()Lin/swiggy/android/tejas/commons/listing/grid/model/GridType;", "setType", "(Lin/swiggy/android/tejas/commons/listing/grid/model/GridType;)V", "()Z", "getAnalytics", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "getAnimationConfig", "()Lin/swiggy/android/tejas/commons/container/model/ContainerAnimation;", "getShouldUsePercTracker", "getEntityType", "getFrequencyCapping", "()Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;", "getEntityId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CardGrid {
    private final AnalyticsData analytics;
    private final ContainerAnimation animationConfig;
    private final String entityId;
    private final String entityType;
    private final FooterEntity footer;
    private final FrequencyCapping frequencyCapping;
    private final GridHeaderData header;

    @NotNull
    private final String id;
    private final boolean isFrequencyCappingEnabled;
    private final boolean isMenuVisitable;

    @NotNull
    private final GridLayout layout;
    private final boolean shouldUsePercTracker;

    @NotNull
    private GridType type;

    @NotNull
    private final GridWidgetItem widgetItem;

    public /* synthetic */ CardGrid(GridHeaderData gridHeaderData, GridLayout gridLayout, GridWidgetItem gridWidgetItem, String str, FooterEntity footerEntity, GridType gridType, boolean z, AnalyticsData analyticsData, ContainerAnimation containerAnimation, boolean z2, boolean z3, String str2, FrequencyCapping frequencyCapping, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(gridHeaderData, gridLayout, gridWidgetItem, str, (i2 & 16) != 0 ? null : footerEntity, (i2 & 32) != 0 ? GridType.Unmodified.INSTANCE : gridType, (i2 & 64) != 0 ? false : z, (i2 & 128) != 0 ? null : analyticsData, (i2 & 256) != 0 ? null : containerAnimation, (i2 & 512) != 0 ? false : z2, (i2 & 1024) != 0 ? false : z3, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : str2, (i2 & 4096) != 0 ? null : frequencyCapping, (i2 & 8192) != 0 ? null : str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GridHeaderData getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getShouldUsePercTracker() {
        return this.shouldUsePercTracker;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsFrequencyCappingEnabled() {
        return this.isFrequencyCappingEnabled;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getEntityType() {
        return this.entityType;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final FrequencyCapping getFrequencyCapping() {
        return this.frequencyCapping;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getEntityId() {
        return this.entityId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GridLayout getLayout() {
        return this.layout;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final GridWidgetItem getWidgetItem() {
        return this.widgetItem;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final FooterEntity getFooter() {
        return this.footer;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final GridType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsMenuVisitable() {
        return this.isMenuVisitable;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final ContainerAnimation getAnimationConfig() {
        return this.animationConfig;
    }

    @NotNull
    public final CardGrid copy(GridHeaderData header, @NotNull GridLayout layout, @NotNull GridWidgetItem widgetItem, @NotNull String id, FooterEntity footer, @NotNull GridType type, boolean isMenuVisitable, AnalyticsData analytics, ContainerAnimation animationConfig, boolean shouldUsePercTracker, boolean isFrequencyCappingEnabled, String entityType, FrequencyCapping frequencyCapping, String entityId) {
        layout.getClass();
        widgetItem.getClass();
        id.getClass();
        type.getClass();
        return new CardGrid(header, layout, widgetItem, id, footer, type, isMenuVisitable, analytics, animationConfig, shouldUsePercTracker, isFrequencyCappingEnabled, entityType, frequencyCapping, entityId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardGrid)) {
            return false;
        }
        CardGrid cardGrid = (CardGrid) other;
        return Intrinsics.e(this.header, cardGrid.header) && Intrinsics.e(this.layout, cardGrid.layout) && Intrinsics.e(this.widgetItem, cardGrid.widgetItem) && Intrinsics.e(this.id, cardGrid.id) && Intrinsics.e(this.footer, cardGrid.footer) && Intrinsics.e(this.type, cardGrid.type) && this.isMenuVisitable == cardGrid.isMenuVisitable && Intrinsics.e(this.analytics, cardGrid.analytics) && Intrinsics.e(this.animationConfig, cardGrid.animationConfig) && this.shouldUsePercTracker == cardGrid.shouldUsePercTracker && this.isFrequencyCappingEnabled == cardGrid.isFrequencyCappingEnabled && Intrinsics.e(this.entityType, cardGrid.entityType) && Intrinsics.e(this.frequencyCapping, cardGrid.frequencyCapping) && Intrinsics.e(this.entityId, cardGrid.entityId);
    }

    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    public final ContainerAnimation getAnimationConfig() {
        return this.animationConfig;
    }

    public final String getEntityId() {
        return this.entityId;
    }

    public final String getEntityType() {
        return this.entityType;
    }

    public final FooterEntity getFooter() {
        return this.footer;
    }

    public final FrequencyCapping getFrequencyCapping() {
        return this.frequencyCapping;
    }

    public final GridHeaderData getHeader() {
        return this.header;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final GridLayout getLayout() {
        return this.layout;
    }

    public final boolean getShouldUsePercTracker() {
        return this.shouldUsePercTracker;
    }

    @NotNull
    public final GridType getType() {
        return this.type;
    }

    @NotNull
    public final GridWidgetItem getWidgetItem() {
        return this.widgetItem;
    }

    public int hashCode() {
        GridHeaderData gridHeaderData = this.header;
        int iB = w.b((this.widgetItem.hashCode() + ((this.layout.hashCode() + ((gridHeaderData == null ? 0 : gridHeaderData.hashCode()) * 31)) * 31)) * 31, 31, this.id);
        FooterEntity footerEntity = this.footer;
        int iC = w.c((this.type.hashCode() + ((iB + (footerEntity == null ? 0 : footerEntity.hashCode())) * 31)) * 31, 31, this.isMenuVisitable);
        AnalyticsData analyticsData = this.analytics;
        int iHashCode = (iC + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        ContainerAnimation containerAnimation = this.animationConfig;
        int iC2 = w.c(w.c((iHashCode + (containerAnimation == null ? 0 : containerAnimation.hashCode())) * 31, 31, this.shouldUsePercTracker), 31, this.isFrequencyCappingEnabled);
        String str = this.entityType;
        int iHashCode2 = (iC2 + (str == null ? 0 : str.hashCode())) * 31;
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        int iHashCode3 = (iHashCode2 + (frequencyCapping == null ? 0 : frequencyCapping.hashCode())) * 31;
        String str2 = this.entityId;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean isFrequencyCappingEnabled() {
        return this.isFrequencyCappingEnabled;
    }

    public final boolean isMenuVisitable() {
        return this.isMenuVisitable;
    }

    public final void setType(@NotNull GridType gridType) {
        gridType.getClass();
        this.type = gridType;
    }

    @NotNull
    public String toString() {
        GridHeaderData gridHeaderData = this.header;
        GridLayout gridLayout = this.layout;
        GridWidgetItem gridWidgetItem = this.widgetItem;
        String str = this.id;
        FooterEntity footerEntity = this.footer;
        GridType gridType = this.type;
        boolean z = this.isMenuVisitable;
        AnalyticsData analyticsData = this.analytics;
        ContainerAnimation containerAnimation = this.animationConfig;
        boolean z2 = this.shouldUsePercTracker;
        boolean z3 = this.isFrequencyCappingEnabled;
        String str2 = this.entityType;
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        String str3 = this.entityId;
        StringBuilder sb = new StringBuilder("CardGrid(header=");
        sb.append(gridHeaderData);
        sb.append(", layout=");
        sb.append(gridLayout);
        sb.append(", widgetItem=");
        sb.append(gridWidgetItem);
        sb.append(", id=");
        sb.append(str);
        sb.append(", footer=");
        sb.append(footerEntity);
        sb.append(", type=");
        sb.append(gridType);
        sb.append(", isMenuVisitable=");
        sb.append(z);
        sb.append(", analytics=");
        sb.append(analyticsData);
        sb.append(", animationConfig=");
        sb.append(containerAnimation);
        sb.append(", shouldUsePercTracker=");
        sb.append(z2);
        sb.append(", isFrequencyCappingEnabled=");
        a.B(sb, z3, ", entityType=", str2, ", frequencyCapping=");
        sb.append(frequencyCapping);
        sb.append(", entityId=");
        sb.append(str3);
        sb.append(")");
        return sb.toString();
    }

    public CardGrid(GridHeaderData gridHeaderData, @NotNull GridLayout gridLayout, @NotNull GridWidgetItem gridWidgetItem, @NotNull String str, FooterEntity footerEntity, @NotNull GridType gridType, boolean z, AnalyticsData analyticsData, ContainerAnimation containerAnimation, boolean z2, boolean z3, String str2, FrequencyCapping frequencyCapping, String str3) {
        gridLayout.getClass();
        gridWidgetItem.getClass();
        str.getClass();
        gridType.getClass();
        this.header = gridHeaderData;
        this.layout = gridLayout;
        this.widgetItem = gridWidgetItem;
        this.id = str;
        this.footer = footerEntity;
        this.type = gridType;
        this.isMenuVisitable = z;
        this.analytics = analyticsData;
        this.animationConfig = containerAnimation;
        this.shouldUsePercTracker = z2;
        this.isFrequencyCappingEnabled = z3;
        this.entityType = str2;
        this.frequencyCapping = frequencyCapping;
        this.entityId = str3;
    }
}
