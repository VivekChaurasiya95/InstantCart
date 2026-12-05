package in.swiggy.android.tejas.oldapi.models.cart.detip;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0010\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\"\u0010\u0013\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u000b\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\"\u0010\u0016\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u000b\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR$\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/cart/detip/a;", "", "", "amount", "D", "a", "()D", "setAmount", "(D)V", "", in.swiggy.android.tejas.commons.oldapi.utils.a.FREEBIE_TYPE_OPTIN, "Z", "b", "()Z", "setOptIn", "(Z)V", "optInBoxVisibility", "getOptInBoxVisibility", "setOptInBoxVisibility", "honorPreSelectedOptions", "getHonorPreSelectedOptions", "setHonorPreSelectedOptions", "addedTipTextVisibility", "getAddedTipTextVisibility", "setAddedTipTextVisibility", "", RemoteConfigConstants.ExperimentDescriptionFieldKey.EXPERIMENT_ID, "Ljava/lang/String;", "getExperimentId", "()Ljava/lang/String;", "setExperimentId", "(Ljava/lang/String;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class a {

    @SerializedName("amount")
    private double amount = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;

    @SerializedName(in.swiggy.android.tejas.commons.oldapi.utils.a.FREEBIE_TYPE_OPTIN)
    private boolean optIn = false;

    @SerializedName("optInBoxVisibility")
    private boolean optInBoxVisibility = false;

    @SerializedName("honorPreSelectedOptions")
    private boolean honorPreSelectedOptions = false;

    @SerializedName("addedTipTextVisibility")
    private boolean addedTipTextVisibility = false;

    @SerializedName(RemoteConfigConstants.ExperimentDescriptionFieldKey.EXPERIMENT_ID)
    private String experimentId = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final double getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getOptIn() {
        return this.optIn;
    }
}
