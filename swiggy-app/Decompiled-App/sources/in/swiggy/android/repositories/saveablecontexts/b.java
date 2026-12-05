package in.swiggy.android.repositories.saveablecontexts;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import in.swiggy.android.tejas.feature.address.model.Address;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0006\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\nR$\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\b\"\u0004\b\u0012\u0010\nR$\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0014\u0010\b\"\u0004\b\u0015\u0010\nR$\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\nR$\u0010\u001d\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u0010\u0010\b\"\u0004\b\u001c\u0010\nR(\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010 \u001a\u0004\b\u0005\u0010!\"\u0004\b\"\u0010#R$\u0010'\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0006\u001a\u0004\b%\u0010\b\"\u0004\b&\u0010\nR$\u0010+\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0006\u001a\u0004\b)\u0010\b\"\u0004\b*\u0010\nR$\u0010-\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010\u0006\u001a\u0004\b\u001b\u0010\b\"\u0004\b,\u0010\nR$\u00100\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010\u0006\u001a\u0004\b\u0017\u0010\b\"\u0004\b/\u0010\nR$\u00103\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b1\u0010\u0006\u001a\u0004\b1\u0010\b\"\u0004\b2\u0010\nR$\u00105\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b4\u0010\nR$\u00107\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b.\u0010\b\"\u0004\b6\u0010\nR*\u0010>\u001a\n\u0012\u0004\u0012\u000209\u0018\u0001088\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010:\u001a\u0004\b(\u0010;\"\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lin/swiggy/android/repositories/saveablecontexts/b;", "", "<init>", "()V", "", "a", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "name", "b", "h", "setPhoneNumber", "phoneNumber", "c", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "setEmail", "email", "m", "setTid", "tid", "e", "n", "setToken", CLConstants.SHARED_PREFERENCE_ITEM_TOKEN, "f", "setCustomerId", "customerId", "", "Lin/swiggy/android/tejas/feature/address/model/Address;", "Ljava/util/List;", "()Ljava/util/List;", "setAddressList", "(Ljava/util/List;)V", "addressList", "o", "setUserType", "userType", "i", "j", "setReferral", CTAData.TYPE_REFERRAL, "setMobileVerified", "mobileVerified", "k", "setEmailVerified", "emailVerified", "l", "setSwuid", "swuid", "setAuthToken", "authToken", "setSessionId", "sessionId", "Ljava/util/LinkedList;", "Lin/swiggy/android/tejas/feature/google/googlereversegeocode/model/b;", "Ljava/util/LinkedList;", "()Ljava/util/LinkedList;", "setRecentSearches", "(Ljava/util/LinkedList;)V", "recentSearches", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("mName")
    private String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("mPhoneNumber")
    private String phoneNumber;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("mEmail")
    private String email;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("mTid")
    private String tid;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("mToken")
    private String token;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @SerializedName("mCustomerId")
    private String customerId;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @SerializedName("mAddresses")
    @NotNull
    private List<Address> addressList = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @SerializedName("mUserType")
    private String userType;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @SerializedName("mReferral")
    private String referral;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @SerializedName("mMobileVerified")
    private String mobileVerified;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @SerializedName("mEmailVerified")
    private String emailVerified;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @SerializedName("mSwuid")
    private String swuid;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @SerializedName("mAuthToken")
    private String authToken;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @SerializedName("mSessionId")
    private String sessionId;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @SerializedName("mRecentSearches")
    private LinkedList<in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b> recentSearches;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getAddressList() {
        return this.addressList;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getAuthToken() {
        return this.authToken;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getCustomerId() {
        return this.customerId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getEmailVerified() {
        return this.emailVerified;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getMobileVerified() {
        return this.mobileVerified;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final LinkedList getRecentSearches() {
        return this.recentSearches;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getReferral() {
        return this.referral;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getSwuid() {
        return this.swuid;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getTid() {
        return this.tid;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getUserType() {
        return this.userType;
    }

    public final boolean p() {
        return (TextUtils.isEmpty(this.tid) || TextUtils.isEmpty(this.token)) ? false : true;
    }
}
