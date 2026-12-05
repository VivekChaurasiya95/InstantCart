package in.swiggy.android.tejas.dinersone.feature.dineout.parentcategory.model;

import androidx.appcompat.widget.a1;
import in.swiggy.android.tejas.commons.container.model.ContainerAnimation;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.feature.home.grid.model.footer.FooterEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010%\u001a\u00020\rHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u000fHÆ\u0003J[\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020.HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006/"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/parentcategory/model/ParentCategoryWithTransitionData;", "", "info", "Lin/swiggy/android/tejas/dinersone/feature/dineout/parentcategory/model/CategoryInfo;", "animationConfig", "Lin/swiggy/android/tejas/commons/container/model/ContainerAnimation;", "footer", "Lin/swiggy/android/tejas/commons/feature/home/grid/model/footer/FooterEntity;", "containerStyle", "Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "analytics", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "itemSpacing", "", "dimension", "Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "<init>", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/parentcategory/model/CategoryInfo;Lin/swiggy/android/tejas/commons/container/model/ContainerAnimation;Lin/swiggy/android/tejas/commons/feature/home/grid/model/footer/FooterEntity;Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;FLin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;)V", "getInfo", "()Lin/swiggy/android/tejas/dinersone/feature/dineout/parentcategory/model/CategoryInfo;", "getAnimationConfig", "()Lin/swiggy/android/tejas/commons/container/model/ContainerAnimation;", "getFooter", "()Lin/swiggy/android/tejas/commons/feature/home/grid/model/footer/FooterEntity;", "getContainerStyle", "()Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "getAnalytics", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "getItemSpacing", "()F", "getDimension", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ParentCategoryWithTransitionData {
    private final AnalyticsData analytics;
    private final ContainerAnimation animationConfig;
    private final ContainerStyleV2 containerStyle;
    private final ItemStyle dimension;
    private final FooterEntity footer;
    private final CategoryInfo info;
    private final float itemSpacing;

    public /* synthetic */ ParentCategoryWithTransitionData(CategoryInfo categoryInfo, ContainerAnimation containerAnimation, FooterEntity footerEntity, ContainerStyleV2 containerStyleV2, AnalyticsData analyticsData, float f2, ItemStyle itemStyle, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : categoryInfo, (i2 & 2) != 0 ? null : containerAnimation, (i2 & 4) != 0 ? null : footerEntity, (i2 & 8) != 0 ? null : containerStyleV2, analyticsData, f2, (i2 & 64) != 0 ? null : itemStyle);
    }

    public static /* synthetic */ ParentCategoryWithTransitionData copy$default(ParentCategoryWithTransitionData parentCategoryWithTransitionData, CategoryInfo categoryInfo, ContainerAnimation containerAnimation, FooterEntity footerEntity, ContainerStyleV2 containerStyleV2, AnalyticsData analyticsData, float f2, ItemStyle itemStyle, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            categoryInfo = parentCategoryWithTransitionData.info;
        }
        if ((i2 & 2) != 0) {
            containerAnimation = parentCategoryWithTransitionData.animationConfig;
        }
        if ((i2 & 4) != 0) {
            footerEntity = parentCategoryWithTransitionData.footer;
        }
        if ((i2 & 8) != 0) {
            containerStyleV2 = parentCategoryWithTransitionData.containerStyle;
        }
        if ((i2 & 16) != 0) {
            analyticsData = parentCategoryWithTransitionData.analytics;
        }
        if ((i2 & 32) != 0) {
            f2 = parentCategoryWithTransitionData.itemSpacing;
        }
        if ((i2 & 64) != 0) {
            itemStyle = parentCategoryWithTransitionData.dimension;
        }
        float f3 = f2;
        ItemStyle itemStyle2 = itemStyle;
        AnalyticsData analyticsData2 = analyticsData;
        FooterEntity footerEntity2 = footerEntity;
        return parentCategoryWithTransitionData.copy(categoryInfo, containerAnimation, footerEntity2, containerStyleV2, analyticsData2, f3, itemStyle2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CategoryInfo getInfo() {
        return this.info;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ContainerAnimation getAnimationConfig() {
        return this.animationConfig;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FooterEntity getFooter() {
        return this.footer;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ContainerStyleV2 getContainerStyle() {
        return this.containerStyle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getItemSpacing() {
        return this.itemSpacing;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ItemStyle getDimension() {
        return this.dimension;
    }

    @NotNull
    public final ParentCategoryWithTransitionData copy(CategoryInfo info, ContainerAnimation animationConfig, FooterEntity footer, ContainerStyleV2 containerStyle, AnalyticsData analytics, float itemSpacing, ItemStyle dimension) {
        return new ParentCategoryWithTransitionData(info, animationConfig, footer, containerStyle, analytics, itemSpacing, dimension);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParentCategoryWithTransitionData)) {
            return false;
        }
        ParentCategoryWithTransitionData parentCategoryWithTransitionData = (ParentCategoryWithTransitionData) other;
        return Intrinsics.e(this.info, parentCategoryWithTransitionData.info) && Intrinsics.e(this.animationConfig, parentCategoryWithTransitionData.animationConfig) && Intrinsics.e(this.footer, parentCategoryWithTransitionData.footer) && Intrinsics.e(this.containerStyle, parentCategoryWithTransitionData.containerStyle) && Intrinsics.e(this.analytics, parentCategoryWithTransitionData.analytics) && Float.compare(this.itemSpacing, parentCategoryWithTransitionData.itemSpacing) == 0 && Intrinsics.e(this.dimension, parentCategoryWithTransitionData.dimension);
    }

    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    public final ContainerAnimation getAnimationConfig() {
        return this.animationConfig;
    }

    public final ContainerStyleV2 getContainerStyle() {
        return this.containerStyle;
    }

    public final ItemStyle getDimension() {
        return this.dimension;
    }

    public final FooterEntity getFooter() {
        return this.footer;
    }

    public final CategoryInfo getInfo() {
        return this.info;
    }

    public final float getItemSpacing() {
        return this.itemSpacing;
    }

    public int hashCode() {
        CategoryInfo categoryInfo = this.info;
        int iHashCode = (categoryInfo == null ? 0 : categoryInfo.hashCode()) * 31;
        ContainerAnimation containerAnimation = this.animationConfig;
        int iHashCode2 = (iHashCode + (containerAnimation == null ? 0 : containerAnimation.hashCode())) * 31;
        FooterEntity footerEntity = this.footer;
        int iHashCode3 = (iHashCode2 + (footerEntity == null ? 0 : footerEntity.hashCode())) * 31;
        ContainerStyleV2 containerStyleV2 = this.containerStyle;
        int iHashCode4 = (iHashCode3 + (containerStyleV2 == null ? 0 : containerStyleV2.hashCode())) * 31;
        AnalyticsData analyticsData = this.analytics;
        int iC = a1.c(this.itemSpacing, (iHashCode4 + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31, 31);
        ItemStyle itemStyle = this.dimension;
        return iC + (itemStyle != null ? itemStyle.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ParentCategoryWithTransitionData(info=" + this.info + ", animationConfig=" + this.animationConfig + ", footer=" + this.footer + ", containerStyle=" + this.containerStyle + ", analytics=" + this.analytics + ", itemSpacing=" + this.itemSpacing + ", dimension=" + this.dimension + ")";
    }

    public ParentCategoryWithTransitionData(CategoryInfo categoryInfo, ContainerAnimation containerAnimation, FooterEntity footerEntity, ContainerStyleV2 containerStyleV2, AnalyticsData analyticsData, float f2, ItemStyle itemStyle) {
        this.info = categoryInfo;
        this.animationConfig = containerAnimation;
        this.footer = footerEntity;
        this.containerStyle = containerStyleV2;
        this.analytics = analyticsData;
        this.itemSpacing = f2;
        this.dimension = itemStyle;
    }
}
