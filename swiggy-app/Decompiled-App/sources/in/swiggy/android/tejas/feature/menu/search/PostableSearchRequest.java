package in.swiggy.android.tejas.feature.menu.search;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.payu.threedsbase.constants.APIConstants;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001a\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lin/swiggy/android/tejas/feature/menu/search/PostableSearchRequest;", "Landroid/os/Parcelable;", "", "query", "Ljava/lang/String;", "getQuery", "()Ljava/lang/String;", APIConstants.PAYMENT_API_META_DATA, "getMetaData", "submitAction", "getSubmitAction", "suggestType", "getSuggestType", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "getRestaurantId", "", "sld", "Z", "getSld", "()Z", "trackingId", "getTrackingId", "vegFilter", "Ljava/lang/Boolean;", "getVegFilter", "()Ljava/lang/Boolean;", "Lin/swiggy/android/tejas/feature/menu/FlowContext;", "flowContext", "Lin/swiggy/android/tejas/feature/menu/FlowContext;", "getFlowContext", "()Lin/swiggy/android/tejas/feature/menu/FlowContext;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PostableSearchRequest implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<PostableSearchRequest> CREATOR = new a();

    @SerializedName("flowContext")
    private final FlowContext flowContext;

    @SerializedName(APIConstants.PAYMENT_API_META_DATA)
    private final String metaData;

    @SerializedName("query")
    private final String query;

    @SerializedName("restaurantIdOfAddedItem")
    private final String restaurantId;

    @SerializedName("sldEnabled")
    private final boolean sld;

    @SerializedName("submitAction")
    private final String submitAction;

    @SerializedName("suggestType")
    private final String suggestType;

    @SerializedName("trackingId")
    private final String trackingId;

    @SerializedName("vegFilter")
    private final Boolean vegFilter;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            boolean z2 = false;
            if (parcel.readInt() != 0) {
                z2 = true;
                z = true;
            } else {
                z = true;
            }
            String string6 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0 ? z : false);
            }
            return new PostableSearchRequest(string, string2, string3, string4, string5, z2, string6, boolValueOf, parcel.readInt() != 0 ? FlowContext.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new PostableSearchRequest[i2];
        }
    }

    public PostableSearchRequest(String str, String str2, String str3, String str4, String str5, boolean z, String str6, Boolean bool, FlowContext flowContext) {
        this.query = str;
        this.metaData = str2;
        this.submitAction = str3;
        this.suggestType = str4;
        this.restaurantId = str5;
        this.sld = z;
        this.trackingId = str6;
        this.vegFilter = bool;
        this.flowContext = flowContext;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.query);
        parcel.writeString(this.metaData);
        parcel.writeString(this.submitAction);
        parcel.writeString(this.suggestType);
        parcel.writeString(this.restaurantId);
        parcel.writeInt(this.sld ? 1 : 0);
        parcel.writeString(this.trackingId);
        Boolean bool = this.vegFilter;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool);
        }
        FlowContext flowContext = this.flowContext;
        if (flowContext == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            flowContext.writeToParcel(parcel, i2);
        }
    }

    public PostableSearchRequest() {
        this(null, null, null, null, null, false, null, null, null);
    }
}
