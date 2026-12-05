package in.swiggy.android.tejas.im.feature.model.cartdata;

import androidx.activity.a;
import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import com.swiggy.gandalf.widgets.v2.h;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0086\b\u0018\u00002\u00020\u0001Bm\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003Jt\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010(J\u0013\u0010)\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u0007HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u001a\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u001b\u0010\u0017R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u001e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006-"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/Meta;", "", "type", "", "freebie", "", "storeId", "", "docId", "itemType", "noOfPagesPerCopy", "adTrackingId", "customisationDetails", "", "Lin/swiggy/android/tejas/im/feature/model/cartdata/PostCustomisationDetails;", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;)V", "getType", "()Ljava/lang/String;", "getFreebie", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getStoreId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDocId", "getItemType", "getNoOfPagesPerCopy", "getAdTrackingId", "getCustomisationDetails", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;)Lin/swiggy/android/tejas/im/feature/model/cartdata/Meta;", "equals", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Meta {

    @SerializedName("adTrackingId")
    private final String adTrackingId;

    @SerializedName("customisationDetails")
    private final List<PostCustomisationDetails> customisationDetails;

    @SerializedName("docId")
    private final String docId;

    @SerializedName("freebie")
    private final Boolean freebie;

    @SerializedName("itemType")
    private final String itemType;

    @SerializedName("noOfPagesPerCopy")
    private final Integer noOfPagesPerCopy;

    @SerializedName("storeId")
    private final Integer storeId;

    @SerializedName("type")
    private final String type;

    public /* synthetic */ Meta(String str, Boolean bool, Integer num, String str2, String str3, Integer num2, String str4, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : bool, (i2 & 4) != 0 ? null : num, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? null : str3, (i2 & 32) != 0 ? null : num2, (i2 & 64) != 0 ? null : str4, (i2 & 128) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Meta copy$default(Meta meta, String str, Boolean bool, Integer num, String str2, String str3, Integer num2, String str4, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = meta.type;
        }
        if ((i2 & 2) != 0) {
            bool = meta.freebie;
        }
        if ((i2 & 4) != 0) {
            num = meta.storeId;
        }
        if ((i2 & 8) != 0) {
            str2 = meta.docId;
        }
        if ((i2 & 16) != 0) {
            str3 = meta.itemType;
        }
        if ((i2 & 32) != 0) {
            num2 = meta.noOfPagesPerCopy;
        }
        if ((i2 & 64) != 0) {
            str4 = meta.adTrackingId;
        }
        if ((i2 & 128) != 0) {
            list = meta.customisationDetails;
        }
        String str5 = str4;
        List list2 = list;
        String str6 = str3;
        Integer num3 = num2;
        return meta.copy(str, bool, num, str2, str6, num3, str5, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getFreebie() {
        return this.freebie;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getStoreId() {
        return this.storeId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDocId() {
        return this.docId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getItemType() {
        return this.itemType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getNoOfPagesPerCopy() {
        return this.noOfPagesPerCopy;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAdTrackingId() {
        return this.adTrackingId;
    }

    public final List<PostCustomisationDetails> component8() {
        return this.customisationDetails;
    }

    @NotNull
    public final Meta copy(String type, Boolean freebie, Integer storeId, String docId, String itemType, Integer noOfPagesPerCopy, String adTrackingId, List<PostCustomisationDetails> customisationDetails) {
        return new Meta(type, freebie, storeId, docId, itemType, noOfPagesPerCopy, adTrackingId, customisationDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Meta)) {
            return false;
        }
        Meta meta = (Meta) other;
        return Intrinsics.e(this.type, meta.type) && Intrinsics.e(this.freebie, meta.freebie) && Intrinsics.e(this.storeId, meta.storeId) && Intrinsics.e(this.docId, meta.docId) && Intrinsics.e(this.itemType, meta.itemType) && Intrinsics.e(this.noOfPagesPerCopy, meta.noOfPagesPerCopy) && Intrinsics.e(this.adTrackingId, meta.adTrackingId) && Intrinsics.e(this.customisationDetails, meta.customisationDetails);
    }

    public final String getAdTrackingId() {
        return this.adTrackingId;
    }

    public final List<PostCustomisationDetails> getCustomisationDetails() {
        return this.customisationDetails;
    }

    public final String getDocId() {
        return this.docId;
    }

    public final Boolean getFreebie() {
        return this.freebie;
    }

    public final String getItemType() {
        return this.itemType;
    }

    public final Integer getNoOfPagesPerCopy() {
        return this.noOfPagesPerCopy;
    }

    public final Integer getStoreId() {
        return this.storeId;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.freebie;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.storeId;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.docId;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.itemType;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.noOfPagesPerCopy;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.adTrackingId;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<PostCustomisationDetails> list = this.customisationDetails;
        return iHashCode7 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.type;
        Boolean bool = this.freebie;
        Integer num = this.storeId;
        String str2 = this.docId;
        String str3 = this.itemType;
        Integer num2 = this.noOfPagesPerCopy;
        String str4 = this.adTrackingId;
        List<PostCustomisationDetails> list = this.customisationDetails;
        StringBuilder sb = new StringBuilder("Meta(type=");
        sb.append(str);
        sb.append(", freebie=");
        sb.append(bool);
        sb.append(", storeId=");
        a1.y(num, ", docId=", str2, ", itemType=", sb);
        a.y(num2, str3, ", noOfPagesPerCopy=", ", adTrackingId=", sb);
        return h.q(sb, str4, ", customisationDetails=", list, ")");
    }

    public Meta(String str, Boolean bool, Integer num, String str2, String str3, Integer num2, String str4, List<PostCustomisationDetails> list) {
        this.type = str;
        this.freebie = bool;
        this.storeId = num;
        this.docId = str2;
        this.itemType = str3;
        this.noOfPagesPerCopy = num2;
        this.adTrackingId = str4;
        this.customisationDetails = list;
    }

    public Meta() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }
}
