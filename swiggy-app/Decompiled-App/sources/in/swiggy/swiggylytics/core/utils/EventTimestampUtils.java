package in.swiggy.swiggylytics.core.utils;

import com.payu.threeDS2.constants.LoggingConstants;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/swiggylytics/core/utils/EventTimestampUtils;", "", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EventTimestampUtils {
    public static final long a(int i2) {
        if (i2 <= 0) {
            return -1L;
        }
        return System.currentTimeMillis() - (((long) i2) * 86400000);
    }

    public static final long b(String str) {
        if (str == null || str.length() == 0) {
            return -1L;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject(LoggingConstants.THREE_DS_EVENT);
            if (jSONObjectOptJSONObject == null) {
                return -1L;
            }
            long jC = c(jSONObjectOptJSONObject.opt("client_timestamp"));
            return jC > 0 ? jC : c(jSONObjectOptJSONObject.opt("ts"));
        } catch (Exception unused) {
            return -1L;
        }
    }

    public static long c(Object obj) {
        if (obj == null || obj.equals(JSONObject.NULL)) {
            return -1L;
        }
        if (obj instanceof Number) {
            return ((Number) obj).longValue();
        }
        if (!(obj instanceof String)) {
            try {
                return (long) Double.parseDouble(StringsKt.u0(obj.toString()).toString());
            } catch (Exception unused) {
                return -1L;
            }
        }
        String string = StringsKt.u0((String) obj).toString();
        if (string.length() == 0 || string.equalsIgnoreCase("null")) {
            return -1L;
        }
        try {
            return (long) Double.parseDouble(string);
        } catch (Exception unused2) {
            return -1L;
        }
    }
}
