package in.swiggy.android.tejas.feature.listing.repeatitem.model;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.listing.rig.model.SRPOfferVariantType;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\"\u001a\u00020!8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$R\u001a\u0010&\u001a\u00020%8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lin/swiggy/android/tejas/feature/listing/repeatitem/model/HorizontalDishItemEntity;", "Ljava/io/Serializable;", "", "Lin/swiggy/android/tejas/commons/feature/listing/dish/model/ListingMenuItem;", "menuItems", "Ljava/util/List;", "c", "()Ljava/util/List;", "Lin/swiggy/android/tejas/commons/feature/listing/label/model/LabelEntity;", EntityTileTextContainer.TITLE, "Lin/swiggy/android/tejas/commons/feature/listing/label/model/LabelEntity;", "getTitle", "()Lin/swiggy/android/tejas/commons/feature/listing/label/model/LabelEntity;", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "", "horizontalDishCount", "I", "b", "()I", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsData", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "getAnalyticsData", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "", "isMenuVisitable", "Z", "()Z", "Lin/swiggy/android/tejas/feature/listing/rig/model/SRPOfferVariantType;", "dishSrpOfferVariantType", "Lin/swiggy/android/tejas/feature/listing/rig/model/SRPOfferVariantType;", "a", "()Lin/swiggy/android/tejas/feature/listing/rig/model/SRPOfferVariantType;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class HorizontalDishItemEntity implements Serializable {

    @SerializedName("analyticsData")
    private final AnalyticsData analyticsData;

    @SerializedName("cta")
    private final CTA cta;

    @SerializedName("dishSrpOfferVariantType")
    @NotNull
    private final SRPOfferVariantType dishSrpOfferVariantType;

    @SerializedName("horizontalDishCount")
    private final int horizontalDishCount;

    @SerializedName("id")
    private final String id;

    @SerializedName("isMenuVisitable")
    private final boolean isMenuVisitable;

    @SerializedName("menuItems")
    @NotNull
    private final List<ListingMenuItem> menuItems;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final LabelEntity title;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final SRPOfferVariantType getDishSrpOfferVariantType() {
        return this.dishSrpOfferVariantType;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getHorizontalDishCount() {
        return this.horizontalDishCount;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getMenuItems() {
        return this.menuItems;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HorizontalDishItemEntity)) {
            return false;
        }
        HorizontalDishItemEntity horizontalDishItemEntity = (HorizontalDishItemEntity) obj;
        return Intrinsics.e(this.menuItems, horizontalDishItemEntity.menuItems) && Intrinsics.e(this.title, horizontalDishItemEntity.title) && Intrinsics.e(this.cta, horizontalDishItemEntity.cta) && this.horizontalDishCount == horizontalDishItemEntity.horizontalDishCount && Intrinsics.e(this.analyticsData, horizontalDishItemEntity.analyticsData) && Intrinsics.e(this.id, horizontalDishItemEntity.id) && this.isMenuVisitable == horizontalDishItemEntity.isMenuVisitable && this.dishSrpOfferVariantType == horizontalDishItemEntity.dishSrpOfferVariantType;
    }

    public final int hashCode() {
        int iHashCode = this.menuItems.hashCode() * 31;
        LabelEntity labelEntity = this.title;
        int iHashCode2 = (iHashCode + (labelEntity == null ? 0 : labelEntity.hashCode())) * 31;
        CTA cta = this.cta;
        int iB = l.b(this.horizontalDishCount, (iHashCode2 + (cta == null ? 0 : cta.hashCode())) * 31, 31);
        AnalyticsData analyticsData = this.analyticsData;
        int iHashCode3 = (iB + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        String str = this.id;
        return this.dishSrpOfferVariantType.hashCode() + w.c((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31, 31, this.isMenuVisitable);
    }

    public final String toString() {
        return "HorizontalDishItemEntity(menuItems=" + this.menuItems + ", title=" + this.title + ", cta=" + this.cta + ", horizontalDishCount=" + this.horizontalDishCount + ", analyticsData=" + this.analyticsData + ", id=" + this.id + ", isMenuVisitable=" + this.isMenuVisitable + ", dishSrpOfferVariantType=" + this.dishSrpOfferVariantType + ")";
    }
}
