package in.swiggy.android.tejas.commons.oldapi.models.menu;

import com.appsflyer.internal.k;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.util.Constants;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.SocialMarkerType;
import java.io.Serializable;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0016\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\"\u0010\u000e\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0013\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\fR\u0016\u0010\u0014\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\fR\"\u0010\u0015\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\f\u001a\u0004\b\u0016\u0010\u0010\"\u0004\b\u0017\u0010\u0012R\"\u0010\u0018\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001d\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\f\u001a\u0004\b\u001e\u0010\u0010\"\u0004\b\u001f\u0010\u0012R$\u0010!\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b(\u0010)R$\u0010+\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00101\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010\f\u001a\u0004\b2\u0010\u0010\"\u0004\b3\u0010\u0012¨\u00064"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/menu/Variation;", "Ljava/io/Serializable;", "<init>", "()V", "", "mName", "Ljava/lang/String;", "", "mPrice", "D", "", "mIsDefault", "Z", "mId", "mIsVeg", "b", "()Z", "j", "(Z)V", "mIsInStock", "mIsEnabled", "mSelected", "getMSelected", "k", "socialMarkerText", "c", "()Ljava/lang/String;", "m", "(Ljava/lang/String;)V", "isPreSelected", "g", "l", "Lin/swiggy/android/tejas/commons/oldapi/models/menu/MenuAttributes;", "itemAttributes", "Lin/swiggy/android/tejas/commons/oldapi/models/menu/MenuAttributes;", "getItemAttributes", "()Lin/swiggy/android/tejas/commons/oldapi/models/menu/MenuAttributes;", "i", "(Lin/swiggy/android/tejas/commons/oldapi/models/menu/MenuAttributes;)V", "Lin/swiggy/android/tejas/commons/oldapi/models/menu/VariationIdentifier;", "mDependentVariation", "Lin/swiggy/android/tejas/commons/oldapi/models/menu/VariationIdentifier;", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/SocialMarkerType;", "socialMarkerType", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/SocialMarkerType;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/SocialMarkerType;", "n", "(Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/SocialMarkerType;)V", "isAvailable", "f", "h", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Variation implements Serializable {

    @SerializedName("isPreSelected")
    private boolean isPreSelected;

    @SerializedName(Constants.SessionReplay.OFFLINE_KEY_ATTRIBUTES)
    private MenuAttributes itemAttributes;

    @SerializedName("default_dependent_variant")
    public VariationIdentifier mDependentVariation;

    @SerializedName("id")
    public String mId;

    @SerializedName("default")
    public boolean mIsDefault;

    @SerializedName("isVeg")
    private boolean mIsVeg;

    @SerializedName("name")
    public String mName;

    @SerializedName("price")
    public double mPrice;

    @SerializedName("selected")
    private boolean mSelected;

    @SerializedName("social_marker_type")
    private SocialMarkerType socialMarkerType;

    @SerializedName("inStock")
    public boolean mIsInStock = true;

    @SerializedName("isEnabled")
    public boolean mIsEnabled = true;

    @SerializedName("socialMarkerText")
    @NotNull
    private String socialMarkerText = "";
    private boolean isAvailable = true;

    public final String a() {
        return s.y(this.mPrice / 100.0d);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getMIsVeg() {
        return this.mIsVeg;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getSocialMarkerText() {
        return this.socialMarkerText;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final SocialMarkerType getSocialMarkerType() {
        return this.socialMarkerType;
    }

    public final String e() {
        String strS = MenuItem.s(this.itemAttributes, this.mIsVeg);
        strS.getClass();
        return strS;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsAvailable() {
        return this.isAvailable;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getIsPreSelected() {
        return this.isPreSelected;
    }

    public final void h(boolean z) {
        this.isAvailable = z;
    }

    public final void i(MenuAttributes menuAttributes) {
        this.itemAttributes = menuAttributes;
    }

    public final void j(boolean z) {
        this.mIsVeg = z;
    }

    public final void k(boolean z) {
        this.mSelected = z;
    }

    public final void l(boolean z) {
        this.isPreSelected = z;
    }

    public final void m(String str) {
        str.getClass();
        this.socialMarkerText = str;
    }

    public final void n(SocialMarkerType socialMarkerType) {
        this.socialMarkerType = socialMarkerType;
    }

    public final String toString() {
        String str = this.mName;
        double d2 = this.mPrice;
        boolean z = this.mIsDefault;
        String str2 = this.mId;
        boolean z2 = this.mIsVeg;
        boolean z3 = this.mIsInStock;
        boolean z4 = this.mIsEnabled;
        boolean z5 = this.mSelected;
        MenuAttributes menuAttributes = this.itemAttributes;
        StringBuilder sbL = k.l("Variation{mName='", str, d2, "', mPrice='");
        sbL.append("', mIsDefault=");
        sbL.append(z);
        sbL.append(", mId='");
        sbL.append(str2);
        sbL.append("', mIsVeg='");
        sbL.append(z2);
        sbL.append("', mIsInStock='");
        sbL.append(z3);
        sbL.append("', mIsEnabled='");
        sbL.append(z4);
        sbL.append("', mSelected='");
        sbL.append(z5);
        sbL.append("', itemAttributes='");
        sbL.append(menuAttributes);
        sbL.append("'}");
        return sbL.toString();
    }
}
