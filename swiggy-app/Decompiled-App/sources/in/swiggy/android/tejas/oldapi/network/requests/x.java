package in.swiggy.android.tejas.oldapi.network.requests;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.util.Constants;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;

/* JADX INFO: loaded from: classes7.dex */
public class x {

    @SerializedName("address")
    public String mAddress;

    @SerializedName("annotation")
    public String mAddressAnnotationString;

    @SerializedName(EntityTileTextContainer.AREA)
    public String mArea;

    @SerializedName(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY)
    public String mCity;

    @SerializedName(Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE)
    public String mContactMobile;

    @SerializedName("name")
    public String mContactName;

    @SerializedName("flat_no")
    public String mFlatNo;

    @SerializedName(EditReceiverDetailsProcessor.KEY_ADDRESS_ID)
    public String mId;

    @SerializedName("landmark")
    public String mLandmark;

    @SerializedName("lat")
    public double mLatitude;

    @SerializedName("lng")
    public double mLongitude;

    @SerializedName("reverse_geo_code_failed")
    public Boolean mReverseGeoCodeFailed;

    public final String toString() {
        return kotlin.jvm.internal.m.t().c(this);
    }
}
