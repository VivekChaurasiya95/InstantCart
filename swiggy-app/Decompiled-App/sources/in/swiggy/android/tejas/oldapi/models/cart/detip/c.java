package in.swiggy.android.tejas.oldapi.models.cart.detip;

import androidx.appcompat.widget.a1;
import com.appsflyer.internal.k;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001a\u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R.\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aj\n\u0012\u0004\u0012\u00020\u001b\u0018\u0001`\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\"\u0010!\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\t\u001a\u0004\b\"\u0010\u000b\"\u0004\b#\u0010\rR\"\u0010$\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010\t\u001a\u0004\b%\u0010\u000b\"\u0004\b&\u0010\r¨\u0006'"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/cart/detip/c;", "", "", RemoteConfigConstants.ExperimentDescriptionFieldKey.EXPERIMENT_ID, "Ljava/lang/String;", "getExperimentId", "()Ljava/lang/String;", "", "customAmount", "D", "getCustomAmount", "()D", "setCustomAmount", "(D)V", "prefixToAmount", "getPrefixToAmount", "", "defaultOptIn", "Z", "getDefaultOptIn", "()Z", "Lin/swiggy/android/tejas/oldapi/models/cart/detip/d;", "tipMessages", "Lin/swiggy/android/tejas/oldapi/models/cart/detip/d;", "getTipMessages", "()Lin/swiggy/android/tejas/oldapi/models/cart/detip/d;", "Ljava/util/ArrayList;", "Lin/swiggy/android/tejas/oldapi/models/cart/detip/e;", "Lkotlin/collections/ArrayList;", "tipOptions", "Ljava/util/ArrayList;", "getTipOptions", "()Ljava/util/ArrayList;", "minTipValue", "getMinTipValue", "setMinTipValue", "maxTipValue", "getMaxTipValue", "setMaxTipValue", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    @SerializedName(RemoteConfigConstants.ExperimentDescriptionFieldKey.EXPERIMENT_ID)
    private final String experimentId = null;

    @SerializedName("customAmount")
    private double customAmount = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;

    @SerializedName("prefixToAmount")
    private final String prefixToAmount = null;

    @SerializedName("defaultOptIn")
    private final boolean defaultOptIn = false;

    @SerializedName("tipMessages")
    private final d tipMessages = null;

    @SerializedName("tipOptions")
    private final ArrayList<e> tipOptions = null;

    @SerializedName("minValidTipAmount")
    private double minTipValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;

    @SerializedName("maxValidTipAmount")
    private double maxTipValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.experimentId, cVar.experimentId) && Double.compare(this.customAmount, cVar.customAmount) == 0 && Intrinsics.e(this.prefixToAmount, cVar.prefixToAmount) && this.defaultOptIn == cVar.defaultOptIn && Intrinsics.e(this.tipMessages, cVar.tipMessages) && Intrinsics.e(this.tipOptions, cVar.tipOptions) && Double.compare(this.minTipValue, cVar.minTipValue) == 0 && Double.compare(this.maxTipValue, cVar.maxTipValue) == 0;
    }

    public final int hashCode() {
        String str = this.experimentId;
        int iB = a1.b(this.customAmount, (str == null ? 0 : str.hashCode()) * 31, 31);
        String str2 = this.prefixToAmount;
        int iC = w.c((iB + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.defaultOptIn);
        d dVar = this.tipMessages;
        int iHashCode = (iC + (dVar == null ? 0 : dVar.hashCode())) * 31;
        ArrayList<e> arrayList = this.tipOptions;
        return Double.hashCode(this.maxTipValue) + a1.b(this.minTipValue, (iHashCode + (arrayList != null ? arrayList.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        String str = this.experimentId;
        double d2 = this.customAmount;
        String str2 = this.prefixToAmount;
        boolean z = this.defaultOptIn;
        d dVar = this.tipMessages;
        ArrayList<e> arrayList = this.tipOptions;
        double d3 = this.minTipValue;
        double d4 = this.maxTipValue;
        StringBuilder sbL = k.l("DETipExperimentData(experimentId=", str, d2, ", customAmount=");
        sbL.append(", prefixToAmount=");
        sbL.append(str2);
        sbL.append(", defaultOptIn=");
        sbL.append(z);
        sbL.append(", tipMessages=");
        sbL.append(dVar);
        sbL.append(", tipOptions=");
        sbL.append(arrayList);
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sbL, ", minTipValue=", d3, ", maxTipValue=");
        return com.airbnb.lottie.compose.a.p(sbL, d4, ")");
    }
}
