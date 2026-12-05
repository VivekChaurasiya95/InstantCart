package in.swiggy.android.tejas.feature.user;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/feature/user/c0;", "", "<init>", "()V", "", "superValidFrom", "Ljava/lang/Long;", "getSuperValidFrom", "()Ljava/lang/Long;", "superValidTill", "getSuperValidTill", "superRenewalTriggerDate", "getSuperRenewalTriggerDate", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class c0 {

    @SerializedName("renewal_trigger_date")
    private final Long superRenewalTriggerDate;

    @SerializedName("valid_from")
    private final Long superValidFrom;

    @SerializedName("valid_till")
    private final Long superValidTill;
}
