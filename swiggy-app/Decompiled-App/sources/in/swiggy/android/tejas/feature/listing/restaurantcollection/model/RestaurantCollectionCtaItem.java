package in.swiggy.android.tejas.feature.listing.restaurantcollection.model;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGEntity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0005\u001a\u0004\b\u0014\u0010\u0007R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/tejas/feature/listing/restaurantcollection/model/RestaurantCollectionCtaItem;", "Ljava/io/Serializable;", "", "Lin/swiggy/android/tejas/feature/listing/rig/model/RIGEntity;", "dishGroup", "Ljava/util/List;", "c", "()Ljava/util/List;", "Lin/swiggy/android/tejas/commons/feature/listing/label/model/LabelEntity;", EntityTileTextContainer.TITLE, "Lin/swiggy/android/tejas/commons/feature/listing/label/model/LabelEntity;", "e", "()Lin/swiggy/android/tejas/commons/feature/listing/label/model/LabelEntity;", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "b", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "", "images", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsData", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "a", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class RestaurantCollectionCtaItem implements Serializable {

    @SerializedName("analyticsData")
    private final AnalyticsData analyticsData;

    @SerializedName("cta")
    private final CTA cta;

    @SerializedName("dishGroup")
    @NotNull
    private final List<RIGEntity> dishGroup;

    @SerializedName("images")
    @NotNull
    private final List<String> images;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final LabelEntity title;

    public RestaurantCollectionCtaItem(ArrayList arrayList, LabelEntity labelEntity, CTA cta, List list, AnalyticsData analyticsData) {
        list.getClass();
        this.dishGroup = arrayList;
        this.title = labelEntity;
        this.cta = cta;
        this.images = list;
        this.analyticsData = analyticsData;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getDishGroup() {
        return this.dishGroup;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final List getImages() {
        return this.images;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final LabelEntity getTitle() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RestaurantCollectionCtaItem)) {
            return false;
        }
        RestaurantCollectionCtaItem restaurantCollectionCtaItem = (RestaurantCollectionCtaItem) obj;
        return Intrinsics.e(this.dishGroup, restaurantCollectionCtaItem.dishGroup) && Intrinsics.e(this.title, restaurantCollectionCtaItem.title) && Intrinsics.e(this.cta, restaurantCollectionCtaItem.cta) && Intrinsics.e(this.images, restaurantCollectionCtaItem.images) && Intrinsics.e(this.analyticsData, restaurantCollectionCtaItem.analyticsData);
    }

    public final int hashCode() {
        int iHashCode = this.dishGroup.hashCode() * 31;
        LabelEntity labelEntity = this.title;
        int iHashCode2 = (iHashCode + (labelEntity == null ? 0 : labelEntity.hashCode())) * 31;
        CTA cta = this.cta;
        int iD = l.d((iHashCode2 + (cta == null ? 0 : cta.hashCode())) * 31, 31, this.images);
        AnalyticsData analyticsData = this.analyticsData;
        return iD + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    public final String toString() {
        List<RIGEntity> list = this.dishGroup;
        LabelEntity labelEntity = this.title;
        CTA cta = this.cta;
        List<String> list2 = this.images;
        AnalyticsData analyticsData = this.analyticsData;
        StringBuilder sb = new StringBuilder("RestaurantCollectionCtaItem(dishGroup=");
        sb.append(list);
        sb.append(", title=");
        sb.append(labelEntity);
        sb.append(", cta=");
        sb.append(cta);
        sb.append(", images=");
        sb.append(list2);
        sb.append(", analyticsData=");
        return x0.m(sb, analyticsData, ")");
    }
}
