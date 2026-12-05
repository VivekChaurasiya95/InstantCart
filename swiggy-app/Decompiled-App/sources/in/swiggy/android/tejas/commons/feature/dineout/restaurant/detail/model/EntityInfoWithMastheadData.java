package in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model;

import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010%\u001a\u00020\fHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0010HÆ\u0003J]\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u0006/"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/EntityInfoWithMastheadData;", "", "entityId", "", "info", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/EntityShortInfoData;", "mediaFiles", "", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;", "galleryCta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "cornerRadius", "Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "autoScrollConfig", "Lin/swiggy/android/tejas/commons/home/model/AutoscrollConfig;", "analyticsInfo", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/EntityShortInfoData;Ljava/util/List;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;Lin/swiggy/android/tejas/commons/home/model/AutoscrollConfig;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;)V", "getEntityId", "()Ljava/lang/String;", "getInfo", "()Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/EntityShortInfoData;", "getMediaFiles", "()Ljava/util/List;", "getGalleryCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getCornerRadius", "()Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "getAutoScrollConfig", "()Lin/swiggy/android/tejas/commons/home/model/AutoscrollConfig;", "getAnalyticsInfo", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class EntityInfoWithMastheadData {
    private final AnalyticsData analyticsInfo;
    private final AutoscrollConfig autoScrollConfig;

    @NotNull
    private final CornerRadius cornerRadius;

    @NotNull
    private final String entityId;
    private final CTA galleryCta;
    private final EntityShortInfoData info;

    @NotNull
    private final List<Media> mediaFiles;

    public EntityInfoWithMastheadData(@NotNull String str, EntityShortInfoData entityShortInfoData, @NotNull List<Media> list, CTA cta, @NotNull CornerRadius cornerRadius, AutoscrollConfig autoscrollConfig, AnalyticsData analyticsData) {
        str.getClass();
        list.getClass();
        cornerRadius.getClass();
        this.entityId = str;
        this.info = entityShortInfoData;
        this.mediaFiles = list;
        this.galleryCta = cta;
        this.cornerRadius = cornerRadius;
        this.autoScrollConfig = autoscrollConfig;
        this.analyticsInfo = analyticsData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EntityInfoWithMastheadData copy$default(EntityInfoWithMastheadData entityInfoWithMastheadData, String str, EntityShortInfoData entityShortInfoData, List list, CTA cta, CornerRadius cornerRadius, AutoscrollConfig autoscrollConfig, AnalyticsData analyticsData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = entityInfoWithMastheadData.entityId;
        }
        if ((i2 & 2) != 0) {
            entityShortInfoData = entityInfoWithMastheadData.info;
        }
        if ((i2 & 4) != 0) {
            list = entityInfoWithMastheadData.mediaFiles;
        }
        if ((i2 & 8) != 0) {
            cta = entityInfoWithMastheadData.galleryCta;
        }
        if ((i2 & 16) != 0) {
            cornerRadius = entityInfoWithMastheadData.cornerRadius;
        }
        if ((i2 & 32) != 0) {
            autoscrollConfig = entityInfoWithMastheadData.autoScrollConfig;
        }
        if ((i2 & 64) != 0) {
            analyticsData = entityInfoWithMastheadData.analyticsInfo;
        }
        AutoscrollConfig autoscrollConfig2 = autoscrollConfig;
        AnalyticsData analyticsData2 = analyticsData;
        CornerRadius cornerRadius2 = cornerRadius;
        List list2 = list;
        return entityInfoWithMastheadData.copy(str, entityShortInfoData, list2, cta, cornerRadius2, autoscrollConfig2, analyticsData2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEntityId() {
        return this.entityId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final EntityShortInfoData getInfo() {
        return this.info;
    }

    @NotNull
    public final List<Media> component3() {
        return this.mediaFiles;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CTA getGalleryCta() {
        return this.galleryCta;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CornerRadius getCornerRadius() {
        return this.cornerRadius;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AutoscrollConfig getAutoScrollConfig() {
        return this.autoScrollConfig;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final AnalyticsData getAnalyticsInfo() {
        return this.analyticsInfo;
    }

    @NotNull
    public final EntityInfoWithMastheadData copy(@NotNull String entityId, EntityShortInfoData info, @NotNull List<Media> mediaFiles, CTA galleryCta, @NotNull CornerRadius cornerRadius, AutoscrollConfig autoScrollConfig, AnalyticsData analyticsInfo) {
        entityId.getClass();
        mediaFiles.getClass();
        cornerRadius.getClass();
        return new EntityInfoWithMastheadData(entityId, info, mediaFiles, galleryCta, cornerRadius, autoScrollConfig, analyticsInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntityInfoWithMastheadData)) {
            return false;
        }
        EntityInfoWithMastheadData entityInfoWithMastheadData = (EntityInfoWithMastheadData) other;
        return Intrinsics.e(this.entityId, entityInfoWithMastheadData.entityId) && Intrinsics.e(this.info, entityInfoWithMastheadData.info) && Intrinsics.e(this.mediaFiles, entityInfoWithMastheadData.mediaFiles) && Intrinsics.e(this.galleryCta, entityInfoWithMastheadData.galleryCta) && Intrinsics.e(this.cornerRadius, entityInfoWithMastheadData.cornerRadius) && Intrinsics.e(this.autoScrollConfig, entityInfoWithMastheadData.autoScrollConfig) && Intrinsics.e(this.analyticsInfo, entityInfoWithMastheadData.analyticsInfo);
    }

    public final AnalyticsData getAnalyticsInfo() {
        return this.analyticsInfo;
    }

    public final AutoscrollConfig getAutoScrollConfig() {
        return this.autoScrollConfig;
    }

    @NotNull
    public final CornerRadius getCornerRadius() {
        return this.cornerRadius;
    }

    @NotNull
    public final String getEntityId() {
        return this.entityId;
    }

    public final CTA getGalleryCta() {
        return this.galleryCta;
    }

    public final EntityShortInfoData getInfo() {
        return this.info;
    }

    @NotNull
    public final List<Media> getMediaFiles() {
        return this.mediaFiles;
    }

    public int hashCode() {
        int iHashCode = this.entityId.hashCode() * 31;
        EntityShortInfoData entityShortInfoData = this.info;
        int iD = l.d((iHashCode + (entityShortInfoData == null ? 0 : entityShortInfoData.hashCode())) * 31, 31, this.mediaFiles);
        CTA cta = this.galleryCta;
        int iHashCode2 = (this.cornerRadius.hashCode() + ((iD + (cta == null ? 0 : cta.hashCode())) * 31)) * 31;
        AutoscrollConfig autoscrollConfig = this.autoScrollConfig;
        int iHashCode3 = (iHashCode2 + (autoscrollConfig == null ? 0 : autoscrollConfig.hashCode())) * 31;
        AnalyticsData analyticsData = this.analyticsInfo;
        return iHashCode3 + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.entityId;
        EntityShortInfoData entityShortInfoData = this.info;
        List<Media> list = this.mediaFiles;
        CTA cta = this.galleryCta;
        CornerRadius cornerRadius = this.cornerRadius;
        AutoscrollConfig autoscrollConfig = this.autoScrollConfig;
        AnalyticsData analyticsData = this.analyticsInfo;
        StringBuilder sb = new StringBuilder("EntityInfoWithMastheadData(entityId=");
        sb.append(str);
        sb.append(", info=");
        sb.append(entityShortInfoData);
        sb.append(", mediaFiles=");
        sb.append(list);
        sb.append(", galleryCta=");
        sb.append(cta);
        sb.append(", cornerRadius=");
        sb.append(cornerRadius);
        sb.append(", autoScrollConfig=");
        sb.append(autoscrollConfig);
        sb.append(", analyticsInfo=");
        return x0.m(sb, analyticsData, ")");
    }
}
