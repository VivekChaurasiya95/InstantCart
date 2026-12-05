package in.swiggy.android.tejas.feature.google.googlereversegeocode.model;

import com.google.gson.annotations.SerializedName;
import com.payu.threedsbase.constants.APIConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/tejas/feature/google/googlereversegeocode/model/d;", "", "<init>", "()V", "", "status", "Ljava/lang/String;", "getStatus", "()Ljava/lang/String;", "setStatus", "(Ljava/lang/String;)V", "Lin/swiggy/android/tejas/feature/google/googlereversegeocode/model/b;", "googlePlace", "Lin/swiggy/android/tejas/feature/google/googlereversegeocode/model/b;", "getGooglePlace", "()Lin/swiggy/android/tejas/feature/google/googlereversegeocode/model/b;", "setGooglePlace", "(Lin/swiggy/android/tejas/feature/google/googlereversegeocode/model/b;)V", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class d {

    @SerializedName(APIConstants.PAYMENT_API_RESULT)
    private b googlePlace;

    @SerializedName("status")
    private String status;

    @NotNull
    private static final String OK = in.swiggy.android.tejas.oldapi.models.googleplace.c.OK_RESPONSE;

    @NotNull
    private static final String ERROR = "ERROR";

    public final String toString() {
        String strC = m.t().c(this);
        strC.getClass();
        return strC;
    }
}
