package in.juspay.airborne.network;

import android.content.Context;
import com.newrelic.agent.android.util.Constants;
import in.juspay.airborne.R;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0002\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u0014\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0013H\u0014R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lin/juspay/airborne/network/OTANetUtils;", "Lin/juspay/airborne/network/NetUtils;", "ctx", "Landroid/content/Context;", "clientId", "", "appVersion", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "connectionTimeout", "", "readTimeout", "sslPinningRequired", "", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;IIZ)V", "getClientId", "()Ljava/lang/String;", "getCtx", "()Landroid/content/Context;", "getDefaultSDKHeaders", "", "Companion", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OTANetUtils extends NetUtils {

    @NotNull
    private static String USER_AGENT;
    private static final String agent;

    @NotNull
    private final String appVersion;

    @NotNull
    private final String clientId;

    @NotNull
    private final Context ctx;

    static {
        String property = System.getProperty("http.agent");
        agent = property;
        if (property == null || property.length() == 0) {
            property = "Juspay Express Checkout Android SDK";
        }
        USER_AGENT = property;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OTANetUtils(@NotNull Context context, @NotNull String str, @NotNull String str2) {
        this(context, str, str2, 0, 0, false);
        context.getClass();
        str.getClass();
        str2.getClass();
    }

    @NotNull
    public final String getClientId() {
        return this.clientId;
    }

    @NotNull
    public final Context getCtx() {
        return this.ctx;
    }

    @Override // in.juspay.airborne.network.NetUtils
    @NotNull
    public Map<String, String> getDefaultSDKHeaders() {
        HashMap map = new HashMap();
        map.put(Constants.Network.USER_AGENT_HEADER, USER_AGENT);
        map.put("Accept-Language", "en-US,en;q=0.5");
        map.put("X-Powered-By", "Juspay Airborne Android");
        map.put("X-App-Name", "Airborne");
        String packageName = this.ctx.getPackageName();
        packageName.getClass();
        map.put("Referer", packageName);
        map.put("x-client-id", this.clientId);
        String string = this.ctx.getString(R.string.airborne_version);
        if (string == null) {
            string = "undefined";
        }
        map.put("x-airborne-version", string);
        return map;
    }

    public /* synthetic */ OTANetUtils(Context context, String str, String str2, int i2, int i3, boolean z, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, str2, i2, i3, (i4 & 32) != 0 ? false : z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OTANetUtils(@NotNull Context context, @NotNull String str, @NotNull String str2, int i2, int i3, boolean z) {
        super(i2, i3, z, context);
        context.getClass();
        str.getClass();
        str2.getClass();
        this.ctx = context;
        this.clientId = str;
        this.appVersion = str2;
    }
}
