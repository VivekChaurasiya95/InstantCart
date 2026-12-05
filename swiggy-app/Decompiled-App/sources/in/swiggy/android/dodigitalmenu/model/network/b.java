package in.swiggy.android.dodigitalmenu.model.network;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\"\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\n\u0010\u0015¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/dodigitalmenu/model/network/b;", "", "", "a", "Ljava/lang/String;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Ljava/lang/String;", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "b", "eventDateTime", "c", AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE, "", "Ljava/lang/Integer;", "getCovers", "()Ljava/lang/Integer;", "covers", "", "Lin/swiggy/android/dodigitalmenu/model/network/a;", "e", "Ljava/util/List;", "()Ljava/util/List;", "itemsOrderedDetail", "do-digital-menu"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName(CollectionLinkProcessor.QUERY_PARAM_REST_ID)
    private final String restaurantId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("event_data_and_time")
    private final String eventDateTime;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("event_type")
    private final String eventType;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("covers")
    private final Integer covers;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("items_ordered_detail")
    private final List<a> itemsOrderedDetail;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getEventDateTime() {
        return this.eventDateTime;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getEventType() {
        return this.eventType;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getItemsOrderedDetail() {
        return this.itemsOrderedDetail;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getRestaurantId() {
        return this.restaurantId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.restaurantId, bVar.restaurantId) && Intrinsics.e(this.eventDateTime, bVar.eventDateTime) && Intrinsics.e(this.eventType, bVar.eventType) && Intrinsics.e(this.covers, bVar.covers) && Intrinsics.e(this.itemsOrderedDetail, bVar.itemsOrderedDetail);
    }

    public final int hashCode() {
        String str = this.restaurantId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.eventDateTime;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.eventType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.covers;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        List<a> list = this.itemsOrderedDetail;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        String str = this.restaurantId;
        String str2 = this.eventDateTime;
        String str3 = this.eventType;
        Integer num = this.covers;
        List<a> list = this.itemsOrderedDetail;
        StringBuilder sbW = w.w("DmOrderedItemEvent(restaurantId=", str, ", eventDateTime=", str2, ", eventType=");
        androidx.activity.a.y(num, str3, ", covers=", ", itemsOrderedDetail=", sbW);
        return a1.m(sbW, list, ")");
    }
}
