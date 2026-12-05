package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R*\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR*\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR$\u0010#\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0006\u001a\u0004\b$\u0010\b\"\u0004\b%\u0010\nR\"\u0010'\u001a\u00020&8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)\"\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AggregatedDiscountInfo;", "Ljava/io/Serializable;", "<init>", "()V", "", "header", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "e", "(Ljava/lang/String;)V", "subHeader", "getSubHeader", "i", "superDelFee", "getSuperDelFee", "j", "", "headerType", "I", "getHeaderType", "()I", "f", "(I)V", "", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AggregatedDiscountInfoShortDesc;", "shortDescription", "Ljava/util/List;", "c", "()Ljava/util/List;", "h", "(Ljava/util/List;)V", "longDescription", "b", "g", "couponDetailsCTAText", "getCouponDetailsCTAText", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "", "isVisible", "Z", "()Z", "k", "(Z)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AggregatedDiscountInfo implements Serializable {

    @SerializedName("couponDetailsCTAText")
    private String couponDetailsCTAText;

    @SerializedName("header")
    private String header;

    @SerializedName("headerType")
    private int headerType;

    @SerializedName("visible")
    private boolean isVisible = true;

    @SerializedName("descriptionList")
    private List<AggregatedDiscountInfoShortDesc> longDescription;

    @SerializedName("shortDescriptionList")
    private List<AggregatedDiscountInfoShortDesc> shortDescription;

    @SerializedName("subHeader")
    private String subHeader;

    @SerializedName("superFreedel")
    private String superDelFee;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getLongDescription() {
        return this.longDescription;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getShortDescription() {
        return this.shortDescription;
    }

    public final void d(String str) {
        this.couponDetailsCTAText = str;
    }

    public final void e(String str) {
        this.header = str;
    }

    public final void f(int i2) {
        this.headerType = i2;
    }

    public final void g(ArrayList arrayList) {
        this.longDescription = arrayList;
    }

    public final void h(ArrayList arrayList) {
        this.shortDescription = arrayList;
    }

    public final void i(String str) {
        this.subHeader = str;
    }

    public final void j(String str) {
        this.superDelFee = str;
    }

    public final void k(boolean z) {
        this.isVisible = z;
    }

    public final String toString() {
        return androidx.activity.a.j("AggregatedDiscountInfo{mHeader='", this.header, "', shortDescription='", this.shortDescription, "'}");
    }
}
