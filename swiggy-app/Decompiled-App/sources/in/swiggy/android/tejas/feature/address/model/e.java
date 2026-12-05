package in.swiggy.android.tejas.feature.address.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\n¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/feature/address/model/e;", "", "<init>", "()V", "", "nudgeCtaInfo", "Ljava/lang/String;", "getNudgeCtaInfo", "()Ljava/lang/String;", "setNudgeCtaInfo", "(Ljava/lang/String;)V", "nudgeCtaText", "getNudgeCtaText", "setNudgeCtaText", "nudgeCtaAddressEditText", "getNudgeCtaAddressEditText", "setNudgeCtaAddressEditText", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class e {

    @SerializedName(alternate = {"ctaAddressEditText"}, value = "cta_address_edit_text")
    private String nudgeCtaAddressEditText;

    @SerializedName(alternate = {"ctaInfo"}, value = "cta_info")
    private String nudgeCtaInfo;

    @SerializedName(alternate = {"ctaText"}, value = "cta_text")
    private String nudgeCtaText;
}
