package in.swiggy.android.tejas.oldapi.network.responses;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.util.Constants;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.address.model.AddressSortingWeight;
import java.util.List;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes7.dex */
public class m0 {

    @SerializedName("address_sort")
    public AddressSortingWeight addressSortingWeight;

    @SerializedName("communication_subscription_data")
    public in.swiggy.android.tejas.feature.user.c communicationSubscriptionData;

    @SerializedName(RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE)
    public String countryCode;

    @SerializedName("internationalNumber")
    public String internationalNumber;

    @SerializedName("isInternationalNumber")
    public boolean isInternationalSession;

    @SerializedName("addresses")
    public List<Address> mAddresses;

    @SerializedName(PaymentConstants.CUSTOMER_ID)
    public String mCustomerId;

    @SerializedName("email")
    public String mEmail;

    @SerializedName("emailVerified")
    public String mEmailVerified;

    @SerializedName("verified")
    public String mMobileVerified;

    @SerializedName("name")
    public String mName;

    @SerializedName("optional_map")
    public in.swiggy.android.tejas.feature.user.o mOptionalMap;

    @SerializedName(Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE)
    public String mPhoneNumber;

    @SerializedName("referral_code")
    public String mReferralCode;

    @SerializedName("super_data")
    public in.swiggy.android.tejas.feature.user.a0 mSuperData;

    @SerializedName("swiggy_one_abuse_breach")
    public boolean mSwiggyOneAbuseBreach;

    @SerializedName("swiggy_one_device_limit")
    public String mSwiggyOneDeviceLimit;

    @SerializedName(CLConstants.SHARED_PREFERENCE_ITEM_TOKEN)
    public String mToken;

    @SerializedName("newShellAppUser")
    public boolean newShellAppUser;

    @SerializedName("row_presentation_details")
    public List<k0> rowData;

    @SerializedName("unboxing_data")
    public in.swiggy.android.tejas.feature.user.m unBoxingDataResponse;

    public final String toString() {
        StringBuilder sb = new StringBuilder("UserResponseData{mEmail='");
        sb.append(this.mEmail);
        sb.append("', mPhoneNumber='");
        sb.append(this.mPhoneNumber);
        sb.append("', mName='");
        sb.append(this.mName);
        sb.append("', mCustomerId='");
        sb.append(this.mCustomerId);
        sb.append("', mReferralCode='");
        sb.append(this.mReferralCode);
        sb.append("', mAddresses=");
        sb.append(this.mAddresses);
        sb.append(", mtoken=");
        sb.append(this.mToken);
        sb.append(", rowData=");
        return androidx.activity.a.p(sb, this.rowData, '}');
    }
}
