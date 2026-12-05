package in.juspay.hypersdk.utils.network;

import android.content.Context;
import com.newrelic.agent.android.util.Constants;
import in.juspay.airborne.network.NetUtils;
import in.juspay.hyper.core.JuspayCoreLib;
import in.juspay.hypersdk.R;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0016\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0014\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0011H\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\f¨\u0006\u0014"}, d2 = {"Lin/juspay/hypersdk/utils/network/HyperNetUtils;", "Lin/juspay/airborne/network/NetUtils;", "ctx", "Landroid/content/Context;", "connectionTimeout", "", "readTimeout", "(Landroid/content/Context;II)V", "sslPinningRequired", "", "(Landroid/content/Context;IIZ)V", "getConnectionTimeout", "()I", "getCtx", "()Landroid/content/Context;", "getReadTimeout", "getDefaultSDKHeaders", "", "", "Companion", "hyper-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class HyperNetUtils extends NetUtils {

    @NotNull
    private static String USER_AGENT;
    private static final String agent;
    private final int connectionTimeout;

    @NotNull
    private final Context ctx;
    private final int readTimeout;

    static {
        String property = System.getProperty("http.agent");
        agent = property;
        if (property == null || property.length() == 0) {
            property = "Juspay Express Checkout Android SDK";
        }
        USER_AGENT = property;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HyperNetUtils(@NotNull Context context, int i2, int i3, boolean z) {
        super(i2, i3, z, context);
        context.getClass();
        this.ctx = context;
        this.connectionTimeout = i2;
        this.readTimeout = i3;
    }

    public final int getConnectionTimeout() {
        return this.connectionTimeout;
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
        map.put("X-Powered-By", "Juspay EC SDK for Android");
        String string = this.ctx.getString(R.string.godel_app_name);
        string.getClass();
        map.put("X-App-Name", string);
        String packageName = this.ctx.getPackageName();
        packageName.getClass();
        map.put("Referer", packageName);
        map.put("x-multiclient-integration", String.valueOf(JuspayCoreLib.isMultiClientIntegration()));
        return map;
    }

    public final int getReadTimeout() {
        return this.readTimeout;
    }

    public /* synthetic */ HyperNetUtils(Context context, int i2, int i3, boolean z, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, i2, i3, (i4 & 8) != 0 ? false : z);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HyperNetUtils(@NotNull Context context, int i2, int i3) {
        this(context, i2, i3, false);
        context.getClass();
    }
}
