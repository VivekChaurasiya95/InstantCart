package in.swiggy.android.tejas.payment.model.payment.models;

import com.bumptech.glide.d;
import com.phonepe.intent.sdk.api.PhonePe;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final a INSTANCE = new a();

    private a() {
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00a2 A[RETURN] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String a(String str, String str2) {
        if (d.a0(str) || str == null) {
            return "none";
        }
        switch (str.hashCode()) {
            case -2064821440:
                if (!str.equals("Juspay")) {
                    return "none";
                }
                if (Intrinsics.e(str2, "NEW_FOOD_CARD")) {
                    return "NEW_FOOD_CARD";
                }
                return Intrinsics.e(str2, "NEW_CARD") ? "NEW_CARD" : "Juspay";
            case -1941875981:
                if (str.equals("PAYPAL")) {
                    return str;
                }
                return "none";
            case -1905312150:
                if (str.equals("DISMISS")) {
                    return str;
                }
                return "none";
            case -1843694700:
                if (str.equals("SODEXO")) {
                    return str;
                }
                return "none";
            case -1395981252:
                if (str.equals("UPICollect")) {
                    return "NEW_VPA".equals(str2) ? "NEW_VPA" : "UPICollect";
                }
                return "none";
            case -1040489500:
                if (str.equals("AmazonPay")) {
                    return str;
                }
                return "none";
            case -1007616780:
                if (str.equals("SwiggyPay")) {
                    return str;
                }
                return "none";
            case -785006023:
                if (str.equals("PayLater_Lazypay")) {
                    return str;
                }
                return "none";
            case -573859999:
                if (str.equals("Juspay-NB")) {
                    return str;
                }
                return "none";
            case -284113991:
                if (str.equals("Mobikwik-SSO")) {
                    return str;
                }
                return "none";
            case 2092883:
                if (str.equals("Cash")) {
                    return str;
                }
                return "none";
            case 77867656:
                if (str.equals("RETRY")) {
                    return str;
                }
                return "none";
            case 1069169635:
                if (str.equals(PhonePe.TAG)) {
                    return str;
                }
                return "none";
            case 1177587491:
                if (str.equals("PayTM-SSO")) {
                    return str;
                }
                return "none";
            case 1234430282:
                if (str.equals("UPIIntent")) {
                    return str;
                }
                return "none";
            default:
                return "none";
        }
    }
}
