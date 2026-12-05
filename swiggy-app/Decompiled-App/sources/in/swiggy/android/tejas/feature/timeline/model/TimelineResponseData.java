package in.swiggy.android.tejas.feature.timeline.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.feature.timeline.model.header.HeaderInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR$\u0010\u0013\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u000b\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR*\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010&\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010-\u001a\u0004\u0018\u00010,8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R$\u00103\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b3\u0010\u000b\u001a\u0004\b4\u0010\r\"\u0004\b5\u0010\u000fR$\u00107\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<¨\u0006="}, d2 = {"Lin/swiggy/android/tejas/feature/timeline/model/TimelineResponseData;", "Landroid/os/Parcelable;", "", "updatedAt", "Ljava/lang/Long;", "l", "()Ljava/lang/Long;", "setUpdatedAt", "(Ljava/lang/Long;)V", "", "orderJobId", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "setOrderJobId", "(Ljava/lang/String;)V", "orderId", "f", "setOrderId", "orderGroupId", "e", "setOrderGroupId", "", "Lin/swiggy/android/tejas/feature/timeline/model/TimelineState;", "timelineState", "Ljava/util/List;", "j", "()Ljava/util/List;", "setTimelineState", "(Ljava/util/List;)V", "Lin/swiggy/android/tejas/feature/timeline/model/OrderInfo;", "orderInfo", "Lin/swiggy/android/tejas/feature/timeline/model/OrderInfo;", "g", "()Lin/swiggy/android/tejas/feature/timeline/model/OrderInfo;", "setOrderInfo", "(Lin/swiggy/android/tejas/feature/timeline/model/OrderInfo;)V", "Lin/swiggy/android/tejas/feature/timeline/model/header/HeaderInfo;", "headerInfo", "Lin/swiggy/android/tejas/feature/timeline/model/header/HeaderInfo;", "b", "()Lin/swiggy/android/tejas/feature/timeline/model/header/HeaderInfo;", "setHeaderInfo", "(Lin/swiggy/android/tejas/feature/timeline/model/header/HeaderInfo;)V", "Lin/swiggy/android/tejas/feature/timeline/model/ErrorResponseData;", "errorResponse", "Lin/swiggy/android/tejas/feature/timeline/model/ErrorResponseData;", "a", "()Lin/swiggy/android/tejas/feature/timeline/model/ErrorResponseData;", "setErrorResponse", "(Lin/swiggy/android/tejas/feature/timeline/model/ErrorResponseData;)V", "shareableUrl", "i", "setShareableUrl", "Lin/swiggy/android/tejas/feature/timeline/model/BulletTextDialogueData;", "helpBulletText", "Lin/swiggy/android/tejas/feature/timeline/model/BulletTextDialogueData;", "c", "()Lin/swiggy/android/tejas/feature/timeline/model/BulletTextDialogueData;", "setHelpBulletText", "(Lin/swiggy/android/tejas/feature/timeline/model/BulletTextDialogueData;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TimelineResponseData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<TimelineResponseData> CREATOR = new a();

    @SerializedName("errorResponse")
    private ErrorResponseData errorResponse;

    @SerializedName("etaHeaderInfo")
    private HeaderInfo headerInfo;

    @SerializedName("helpInfo")
    private BulletTextDialogueData helpBulletText;

    @SerializedName("orderGroupId")
    private String orderGroupId;

    @SerializedName("orderId")
    private String orderId;

    @SerializedName("orderInfo")
    private OrderInfo orderInfo;

    @SerializedName("orderJobId")
    private String orderJobId;

    @SerializedName("shareableUrl")
    private String shareableUrl;

    @SerializedName("timelineStages")
    private List<TimelineState> timelineState;

    @SerializedName("updatedAt")
    private Long updatedAt;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            parcel.getClass();
            Long lValueOf = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i2);
                int iA = 0;
                while (iA != i2) {
                    iA = h.a(TimelineState.CREATOR, parcel, arrayList2, iA, 1);
                }
                arrayList = arrayList2;
            }
            return new TimelineResponseData(lValueOf, string, string2, string3, arrayList, parcel.readInt() == 0 ? null : OrderInfo.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : HeaderInfo.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : ErrorResponseData.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readInt() != 0 ? BulletTextDialogueData.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new TimelineResponseData[i2];
        }
    }

    public TimelineResponseData(Long l2, String str, String str2, String str3, ArrayList arrayList, OrderInfo orderInfo, HeaderInfo headerInfo, ErrorResponseData errorResponseData, String str4, BulletTextDialogueData bulletTextDialogueData) {
        this.updatedAt = l2;
        this.orderJobId = str;
        this.orderId = str2;
        this.orderGroupId = str3;
        this.timelineState = arrayList;
        this.orderInfo = orderInfo;
        this.headerInfo = headerInfo;
        this.errorResponse = errorResponseData;
        this.shareableUrl = str4;
        this.helpBulletText = bulletTextDialogueData;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ErrorResponseData getErrorResponse() {
        return this.errorResponse;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final HeaderInfo getHeaderInfo() {
        return this.headerInfo;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final BulletTextDialogueData getHelpBulletText() {
        return this.helpBulletText;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getOrderGroupId() {
        return this.orderGroupId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimelineResponseData)) {
            return false;
        }
        TimelineResponseData timelineResponseData = (TimelineResponseData) obj;
        return Intrinsics.e(this.updatedAt, timelineResponseData.updatedAt) && Intrinsics.e(this.orderJobId, timelineResponseData.orderJobId) && Intrinsics.e(this.orderId, timelineResponseData.orderId) && Intrinsics.e(this.orderGroupId, timelineResponseData.orderGroupId) && Intrinsics.e(this.timelineState, timelineResponseData.timelineState) && Intrinsics.e(this.orderInfo, timelineResponseData.orderInfo) && Intrinsics.e(this.headerInfo, timelineResponseData.headerInfo) && Intrinsics.e(this.errorResponse, timelineResponseData.errorResponse) && Intrinsics.e(this.shareableUrl, timelineResponseData.shareableUrl) && Intrinsics.e(this.helpBulletText, timelineResponseData.helpBulletText);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final OrderInfo getOrderInfo() {
        return this.orderInfo;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getOrderJobId() {
        return this.orderJobId;
    }

    public final int hashCode() {
        Long l2 = this.updatedAt;
        int iHashCode = (l2 == null ? 0 : l2.hashCode()) * 31;
        String str = this.orderJobId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.orderId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.orderGroupId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<TimelineState> list = this.timelineState;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        OrderInfo orderInfo = this.orderInfo;
        int iHashCode6 = (iHashCode5 + (orderInfo == null ? 0 : orderInfo.hashCode())) * 31;
        HeaderInfo headerInfo = this.headerInfo;
        int iHashCode7 = (iHashCode6 + (headerInfo == null ? 0 : headerInfo.hashCode())) * 31;
        ErrorResponseData errorResponseData = this.errorResponse;
        int iHashCode8 = (iHashCode7 + (errorResponseData == null ? 0 : errorResponseData.hashCode())) * 31;
        String str4 = this.shareableUrl;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        BulletTextDialogueData bulletTextDialogueData = this.helpBulletText;
        return iHashCode9 + (bulletTextDialogueData != null ? bulletTextDialogueData.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getShareableUrl() {
        return this.shareableUrl;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final List getTimelineState() {
        return this.timelineState;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final Long getUpdatedAt() {
        return this.updatedAt;
    }

    public final String toString() {
        Long l2 = this.updatedAt;
        String str = this.orderJobId;
        String str2 = this.orderId;
        String str3 = this.orderGroupId;
        List<TimelineState> list = this.timelineState;
        OrderInfo orderInfo = this.orderInfo;
        HeaderInfo headerInfo = this.headerInfo;
        ErrorResponseData errorResponseData = this.errorResponse;
        String str4 = this.shareableUrl;
        BulletTextDialogueData bulletTextDialogueData = this.helpBulletText;
        StringBuilder sb = new StringBuilder("TimelineResponseData(updatedAt=");
        sb.append(l2);
        sb.append(", orderJobId=");
        sb.append(str);
        sb.append(", orderId=");
        androidx.compose.ui.unit.a.z(sb, str2, ", orderGroupId=", str3, ", timelineState=");
        sb.append(list);
        sb.append(", orderInfo=");
        sb.append(orderInfo);
        sb.append(", headerInfo=");
        sb.append(headerInfo);
        sb.append(", errorResponse=");
        sb.append(errorResponseData);
        sb.append(", shareableUrl=");
        sb.append(str4);
        sb.append(", helpBulletText=");
        sb.append(bulletTextDialogueData);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        Long l2 = this.updatedAt;
        if (l2 == null) {
            parcel.writeInt(0);
        } else {
            o6.t(parcel, 1, l2);
        }
        parcel.writeString(this.orderJobId);
        parcel.writeString(this.orderId);
        parcel.writeString(this.orderGroupId);
        List<TimelineState> list = this.timelineState;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            Iterator itN = j4.n(parcel, 1, list);
            while (itN.hasNext()) {
                ((TimelineState) itN.next()).writeToParcel(parcel, i2);
            }
        }
        OrderInfo orderInfo = this.orderInfo;
        if (orderInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            orderInfo.writeToParcel(parcel, i2);
        }
        HeaderInfo headerInfo = this.headerInfo;
        if (headerInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            headerInfo.writeToParcel(parcel, i2);
        }
        ErrorResponseData errorResponseData = this.errorResponse;
        if (errorResponseData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            errorResponseData.writeToParcel(parcel, i2);
        }
        parcel.writeString(this.shareableUrl);
        BulletTextDialogueData bulletTextDialogueData = this.helpBulletText;
        if (bulletTextDialogueData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            bulletTextDialogueData.writeToParcel(parcel, i2);
        }
    }

    public TimelineResponseData() {
        this(null, null, null, null, null, null, null, null, null, null);
    }
}
