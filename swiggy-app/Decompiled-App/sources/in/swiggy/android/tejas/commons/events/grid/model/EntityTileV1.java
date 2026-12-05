package in.swiggy.android.tejas.commons.events.grid.model;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 %2\u00020\u0001:\u0001%BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003JE\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006&"}, d2 = {"Lin/swiggy/android/tejas/commons/events/grid/model/EntityTileV1;", "", "tileType", "Lin/swiggy/android/tejas/commons/events/grid/model/TileTypeV1;", "tileMediaSection", "Lin/swiggy/android/tejas/commons/events/grid/model/TileMediaSectionV1;", "captionSection", "Lin/swiggy/android/tejas/commons/events/grid/model/TileCaptionSectionV1;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "analyticsInfo", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "<init>", "(Lin/swiggy/android/tejas/commons/events/grid/model/TileTypeV1;Lin/swiggy/android/tejas/commons/events/grid/model/TileMediaSectionV1;Lin/swiggy/android/tejas/commons/events/grid/model/TileCaptionSectionV1;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;)V", "getTileType", "()Lin/swiggy/android/tejas/commons/events/grid/model/TileTypeV1;", "getTileMediaSection", "()Lin/swiggy/android/tejas/commons/events/grid/model/TileMediaSectionV1;", "getCaptionSection", "()Lin/swiggy/android/tejas/commons/events/grid/model/TileCaptionSectionV1;", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getAnalyticsInfo", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class EntityTileV1 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final EntityTileV1 DEFAULT = new EntityTileV1(null, null, null, null, null, 31, null);
    private final AnalyticsData analyticsInfo;
    private final TileCaptionSectionV1 captionSection;
    private final CTA cta;
    private final TileMediaSectionV1 tileMediaSection;
    private final TileTypeV1 tileType;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lin/swiggy/android/tejas/commons/events/grid/model/EntityTileV1$Companion;", "", "<init>", "()V", "DEFAULT", "Lin/swiggy/android/tejas/commons/events/grid/model/EntityTileV1;", "getDEFAULT", "()Lin/swiggy/android/tejas/commons/events/grid/model/EntityTileV1;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final EntityTileV1 getDEFAULT() {
            return EntityTileV1.DEFAULT;
        }

        private Companion() {
        }
    }

    public /* synthetic */ EntityTileV1(TileTypeV1 tileTypeV1, TileMediaSectionV1 tileMediaSectionV1, TileCaptionSectionV1 tileCaptionSectionV1, CTA cta, AnalyticsData analyticsData, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : tileTypeV1, (i2 & 2) != 0 ? null : tileMediaSectionV1, (i2 & 4) != 0 ? null : tileCaptionSectionV1, (i2 & 8) != 0 ? null : cta, (i2 & 16) != 0 ? null : analyticsData);
    }

    public static /* synthetic */ EntityTileV1 copy$default(EntityTileV1 entityTileV1, TileTypeV1 tileTypeV1, TileMediaSectionV1 tileMediaSectionV1, TileCaptionSectionV1 tileCaptionSectionV1, CTA cta, AnalyticsData analyticsData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            tileTypeV1 = entityTileV1.tileType;
        }
        if ((i2 & 2) != 0) {
            tileMediaSectionV1 = entityTileV1.tileMediaSection;
        }
        if ((i2 & 4) != 0) {
            tileCaptionSectionV1 = entityTileV1.captionSection;
        }
        if ((i2 & 8) != 0) {
            cta = entityTileV1.cta;
        }
        if ((i2 & 16) != 0) {
            analyticsData = entityTileV1.analyticsInfo;
        }
        AnalyticsData analyticsData2 = analyticsData;
        TileCaptionSectionV1 tileCaptionSectionV2 = tileCaptionSectionV1;
        return entityTileV1.copy(tileTypeV1, tileMediaSectionV1, tileCaptionSectionV2, cta, analyticsData2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TileTypeV1 getTileType() {
        return this.tileType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TileMediaSectionV1 getTileMediaSection() {
        return this.tileMediaSection;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TileCaptionSectionV1 getCaptionSection() {
        return this.captionSection;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final AnalyticsData getAnalyticsInfo() {
        return this.analyticsInfo;
    }

    @NotNull
    public final EntityTileV1 copy(TileTypeV1 tileType, TileMediaSectionV1 tileMediaSection, TileCaptionSectionV1 captionSection, CTA cta, AnalyticsData analyticsInfo) {
        return new EntityTileV1(tileType, tileMediaSection, captionSection, cta, analyticsInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntityTileV1)) {
            return false;
        }
        EntityTileV1 entityTileV1 = (EntityTileV1) other;
        return this.tileType == entityTileV1.tileType && Intrinsics.e(this.tileMediaSection, entityTileV1.tileMediaSection) && Intrinsics.e(this.captionSection, entityTileV1.captionSection) && Intrinsics.e(this.cta, entityTileV1.cta) && Intrinsics.e(this.analyticsInfo, entityTileV1.analyticsInfo);
    }

    public final AnalyticsData getAnalyticsInfo() {
        return this.analyticsInfo;
    }

    public final TileCaptionSectionV1 getCaptionSection() {
        return this.captionSection;
    }

    public final CTA getCta() {
        return this.cta;
    }

    public final TileMediaSectionV1 getTileMediaSection() {
        return this.tileMediaSection;
    }

    public final TileTypeV1 getTileType() {
        return this.tileType;
    }

    public int hashCode() {
        TileTypeV1 tileTypeV1 = this.tileType;
        int iHashCode = (tileTypeV1 == null ? 0 : tileTypeV1.hashCode()) * 31;
        TileMediaSectionV1 tileMediaSectionV1 = this.tileMediaSection;
        int iHashCode2 = (iHashCode + (tileMediaSectionV1 == null ? 0 : tileMediaSectionV1.hashCode())) * 31;
        TileCaptionSectionV1 tileCaptionSectionV1 = this.captionSection;
        int iHashCode3 = (iHashCode2 + (tileCaptionSectionV1 == null ? 0 : tileCaptionSectionV1.hashCode())) * 31;
        CTA cta = this.cta;
        int iHashCode4 = (iHashCode3 + (cta == null ? 0 : cta.hashCode())) * 31;
        AnalyticsData analyticsData = this.analyticsInfo;
        return iHashCode4 + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        TileTypeV1 tileTypeV1 = this.tileType;
        TileMediaSectionV1 tileMediaSectionV1 = this.tileMediaSection;
        TileCaptionSectionV1 tileCaptionSectionV1 = this.captionSection;
        CTA cta = this.cta;
        AnalyticsData analyticsData = this.analyticsInfo;
        StringBuilder sb = new StringBuilder("EntityTileV1(tileType=");
        sb.append(tileTypeV1);
        sb.append(", tileMediaSection=");
        sb.append(tileMediaSectionV1);
        sb.append(", captionSection=");
        sb.append(tileCaptionSectionV1);
        sb.append(", cta=");
        sb.append(cta);
        sb.append(", analyticsInfo=");
        return x0.m(sb, analyticsData, ")");
    }

    public EntityTileV1(TileTypeV1 tileTypeV1, TileMediaSectionV1 tileMediaSectionV1, TileCaptionSectionV1 tileCaptionSectionV1, CTA cta, AnalyticsData analyticsData) {
        this.tileType = tileTypeV1;
        this.tileMediaSection = tileMediaSectionV1;
        this.captionSection = tileCaptionSectionV1;
        this.cta = cta;
        this.analyticsInfo = analyticsData;
    }

    public EntityTileV1() {
        this(null, null, null, null, null, 31, null);
    }
}
