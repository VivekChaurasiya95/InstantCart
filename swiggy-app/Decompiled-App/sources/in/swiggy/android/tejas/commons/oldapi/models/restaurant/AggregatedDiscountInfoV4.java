package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R*\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR*\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AggregatedDiscountInfoV4;", "Ljava/io/Serializable;", "<init>", "()V", "", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AggregatedDiscountInfoV3;", "discountInfosList", "Ljava/util/List;", "a", "()Ljava/util/List;", "c", "(Ljava/util/List;)V", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/OfferComm;", "offerComms", "b", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AggregatedDiscountInfoV4 implements Serializable {

    @SerializedName("discountInfos")
    private List<AggregatedDiscountInfoV3> discountInfosList;

    @SerializedName("offerComms")
    private List<OfferComm> offerComms;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getDiscountInfosList() {
        return this.discountInfosList;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getOfferComms() {
        return this.offerComms;
    }

    public final void c(ArrayList arrayList) {
        this.discountInfosList = arrayList;
    }

    public final void d(ArrayList arrayList) {
        this.offerComms = arrayList;
    }
}
