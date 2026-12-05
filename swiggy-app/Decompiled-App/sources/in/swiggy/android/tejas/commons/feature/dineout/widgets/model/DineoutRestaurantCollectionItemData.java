package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantCollectionItemData;", "", "SmallFlat", "HorizontalSmall", "Large", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantCollectionItemData$HorizontalSmall;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantCollectionItemData$Large;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantCollectionItemData$SmallFlat;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface DineoutRestaurantCollectionItemData {

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantCollectionItemData$Large;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantCollectionItemData;", "data", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantBigTileData;", ComposeSessionReplayConstants.CSS.STYLE, "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantCollectionStyle;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantBigTileData;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantCollectionStyle;)V", "getData", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantBigTileData;", "getStyle", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantCollectionStyle;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Large implements DineoutRestaurantCollectionItemData {

        @NotNull
        private final DineoutRestaurantBigTileData data;
        private final DineoutRestaurantCollectionStyle style;

        public Large(@NotNull DineoutRestaurantBigTileData dineoutRestaurantBigTileData, DineoutRestaurantCollectionStyle dineoutRestaurantCollectionStyle) {
            dineoutRestaurantBigTileData.getClass();
            this.data = dineoutRestaurantBigTileData;
            this.style = dineoutRestaurantCollectionStyle;
        }

        public static /* synthetic */ Large copy$default(Large large, DineoutRestaurantBigTileData dineoutRestaurantBigTileData, DineoutRestaurantCollectionStyle dineoutRestaurantCollectionStyle, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                dineoutRestaurantBigTileData = large.data;
            }
            if ((i2 & 2) != 0) {
                dineoutRestaurantCollectionStyle = large.style;
            }
            return large.copy(dineoutRestaurantBigTileData, dineoutRestaurantCollectionStyle);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DineoutRestaurantBigTileData getData() {
            return this.data;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final DineoutRestaurantCollectionStyle getStyle() {
            return this.style;
        }

        @NotNull
        public final Large copy(@NotNull DineoutRestaurantBigTileData data, DineoutRestaurantCollectionStyle style) {
            data.getClass();
            return new Large(data, style);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Large)) {
                return false;
            }
            Large large = (Large) other;
            return Intrinsics.e(this.data, large.data) && Intrinsics.e(this.style, large.style);
        }

        @NotNull
        public final DineoutRestaurantBigTileData getData() {
            return this.data;
        }

        public final DineoutRestaurantCollectionStyle getStyle() {
            return this.style;
        }

        public int hashCode() {
            int iHashCode = this.data.hashCode() * 31;
            DineoutRestaurantCollectionStyle dineoutRestaurantCollectionStyle = this.style;
            return iHashCode + (dineoutRestaurantCollectionStyle == null ? 0 : dineoutRestaurantCollectionStyle.hashCode());
        }

        @NotNull
        public String toString() {
            return "Large(data=" + this.data + ", style=" + this.style + ")";
        }

        public /* synthetic */ Large(DineoutRestaurantBigTileData dineoutRestaurantBigTileData, DineoutRestaurantCollectionStyle dineoutRestaurantCollectionStyle, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(dineoutRestaurantBigTileData, (i2 & 2) != 0 ? null : dineoutRestaurantCollectionStyle);
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantCollectionItemData$SmallFlat;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantCollectionItemData;", "data", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantSmallFlatTileData;", ComposeSessionReplayConstants.CSS.STYLE, "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantCollectionStyle;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantSmallFlatTileData;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantCollectionStyle;)V", "getData", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantSmallFlatTileData;", "getStyle", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantCollectionStyle;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SmallFlat implements DineoutRestaurantCollectionItemData {

        @NotNull
        private final DineoutRestaurantSmallFlatTileData data;
        private final DineoutRestaurantCollectionStyle style;

        public SmallFlat(@NotNull DineoutRestaurantSmallFlatTileData dineoutRestaurantSmallFlatTileData, DineoutRestaurantCollectionStyle dineoutRestaurantCollectionStyle) {
            dineoutRestaurantSmallFlatTileData.getClass();
            this.data = dineoutRestaurantSmallFlatTileData;
            this.style = dineoutRestaurantCollectionStyle;
        }

        public static /* synthetic */ SmallFlat copy$default(SmallFlat smallFlat, DineoutRestaurantSmallFlatTileData dineoutRestaurantSmallFlatTileData, DineoutRestaurantCollectionStyle dineoutRestaurantCollectionStyle, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                dineoutRestaurantSmallFlatTileData = smallFlat.data;
            }
            if ((i2 & 2) != 0) {
                dineoutRestaurantCollectionStyle = smallFlat.style;
            }
            return smallFlat.copy(dineoutRestaurantSmallFlatTileData, dineoutRestaurantCollectionStyle);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DineoutRestaurantSmallFlatTileData getData() {
            return this.data;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final DineoutRestaurantCollectionStyle getStyle() {
            return this.style;
        }

        @NotNull
        public final SmallFlat copy(@NotNull DineoutRestaurantSmallFlatTileData data, DineoutRestaurantCollectionStyle style) {
            data.getClass();
            return new SmallFlat(data, style);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SmallFlat)) {
                return false;
            }
            SmallFlat smallFlat = (SmallFlat) other;
            return Intrinsics.e(this.data, smallFlat.data) && Intrinsics.e(this.style, smallFlat.style);
        }

        @NotNull
        public final DineoutRestaurantSmallFlatTileData getData() {
            return this.data;
        }

        public final DineoutRestaurantCollectionStyle getStyle() {
            return this.style;
        }

        public int hashCode() {
            int iHashCode = this.data.hashCode() * 31;
            DineoutRestaurantCollectionStyle dineoutRestaurantCollectionStyle = this.style;
            return iHashCode + (dineoutRestaurantCollectionStyle == null ? 0 : dineoutRestaurantCollectionStyle.hashCode());
        }

        @NotNull
        public String toString() {
            return "SmallFlat(data=" + this.data + ", style=" + this.style + ")";
        }

        public /* synthetic */ SmallFlat(DineoutRestaurantSmallFlatTileData dineoutRestaurantSmallFlatTileData, DineoutRestaurantCollectionStyle dineoutRestaurantCollectionStyle, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(dineoutRestaurantSmallFlatTileData, (i2 & 2) != 0 ? null : dineoutRestaurantCollectionStyle);
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantCollectionItemData$HorizontalSmall;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantCollectionItemData;", "data", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantSmallTileData;", "analyticsData", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", ComposeSessionReplayConstants.CSS.STYLE, "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantCollectionStyle;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantSmallTileData;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantCollectionStyle;)V", "getData", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantSmallTileData;", "getAnalyticsData", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "getStyle", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantCollectionStyle;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class HorizontalSmall implements DineoutRestaurantCollectionItemData {
        private final AnalyticsData analyticsData;

        @NotNull
        private final DineoutRestaurantSmallTileData data;
        private final DineoutRestaurantCollectionStyle style;

        public /* synthetic */ HorizontalSmall(DineoutRestaurantSmallTileData dineoutRestaurantSmallTileData, AnalyticsData analyticsData, DineoutRestaurantCollectionStyle dineoutRestaurantCollectionStyle, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(dineoutRestaurantSmallTileData, (i2 & 2) != 0 ? null : analyticsData, (i2 & 4) != 0 ? null : dineoutRestaurantCollectionStyle);
        }

        public static /* synthetic */ HorizontalSmall copy$default(HorizontalSmall horizontalSmall, DineoutRestaurantSmallTileData dineoutRestaurantSmallTileData, AnalyticsData analyticsData, DineoutRestaurantCollectionStyle dineoutRestaurantCollectionStyle, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                dineoutRestaurantSmallTileData = horizontalSmall.data;
            }
            if ((i2 & 2) != 0) {
                analyticsData = horizontalSmall.analyticsData;
            }
            if ((i2 & 4) != 0) {
                dineoutRestaurantCollectionStyle = horizontalSmall.style;
            }
            return horizontalSmall.copy(dineoutRestaurantSmallTileData, analyticsData, dineoutRestaurantCollectionStyle);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DineoutRestaurantSmallTileData getData() {
            return this.data;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final AnalyticsData getAnalyticsData() {
            return this.analyticsData;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final DineoutRestaurantCollectionStyle getStyle() {
            return this.style;
        }

        @NotNull
        public final HorizontalSmall copy(@NotNull DineoutRestaurantSmallTileData data, AnalyticsData analyticsData, DineoutRestaurantCollectionStyle style) {
            data.getClass();
            return new HorizontalSmall(data, analyticsData, style);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HorizontalSmall)) {
                return false;
            }
            HorizontalSmall horizontalSmall = (HorizontalSmall) other;
            return Intrinsics.e(this.data, horizontalSmall.data) && Intrinsics.e(this.analyticsData, horizontalSmall.analyticsData) && Intrinsics.e(this.style, horizontalSmall.style);
        }

        public final AnalyticsData getAnalyticsData() {
            return this.analyticsData;
        }

        @NotNull
        public final DineoutRestaurantSmallTileData getData() {
            return this.data;
        }

        public final DineoutRestaurantCollectionStyle getStyle() {
            return this.style;
        }

        public int hashCode() {
            int iHashCode = this.data.hashCode() * 31;
            AnalyticsData analyticsData = this.analyticsData;
            int iHashCode2 = (iHashCode + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
            DineoutRestaurantCollectionStyle dineoutRestaurantCollectionStyle = this.style;
            return iHashCode2 + (dineoutRestaurantCollectionStyle != null ? dineoutRestaurantCollectionStyle.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HorizontalSmall(data=" + this.data + ", analyticsData=" + this.analyticsData + ", style=" + this.style + ")";
        }

        public HorizontalSmall(@NotNull DineoutRestaurantSmallTileData dineoutRestaurantSmallTileData, AnalyticsData analyticsData, DineoutRestaurantCollectionStyle dineoutRestaurantCollectionStyle) {
            dineoutRestaurantSmallTileData.getClass();
            this.data = dineoutRestaurantSmallTileData;
            this.analyticsData = analyticsData;
            this.style = dineoutRestaurantCollectionStyle;
        }
    }
}
