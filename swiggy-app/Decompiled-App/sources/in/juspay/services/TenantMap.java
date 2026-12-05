package in.juspay.services;

import in.juspay.hypersdk.core.Constants;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'GLOBAL' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lin/juspay/services/TenantMap;", "", "tenant", "", "releaseConfigTemplateUrl", "logsEndPoints", "Lorg/json/JSONObject;", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V", "getLogsEndPoints", "()Lorg/json/JSONObject;", "getReleaseConfigTemplateUrl", "()Ljava/lang/String;", "getTenant", "GLOBAL", "DEFAULT", "hyper-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TenantMap {
    private static final /* synthetic */ TenantMap[] $VALUES;
    public static final TenantMap DEFAULT;
    public static final TenantMap GLOBAL;
    private final JSONObject logsEndPoints;

    @NotNull
    private final String releaseConfigTemplateUrl;

    @NotNull
    private final String tenant;

    private static final /* synthetic */ TenantMap[] $values() {
        return new TenantMap[]{GLOBAL, DEFAULT};
    }

    static {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("sandboxLogUrl", "https://debug.logs.juspay.net/godel/analytics");
        jSONObject.put("prodLogUrl", "https://logs.juspay.io/godel/analytics");
        GLOBAL = new TenantMap("GLOBAL", 0, "juspayglobal", "https://payments.%sjuspay.io/hyper/bundles/in.juspay.merchants/%s/android/%s/release-config-v2.json?toss=%s", jSONObject);
        DEFAULT = new TenantMap("DEFAULT", 1, "juspay", Constants.RELEASE_CONFIG_TEMPLATE_URL, null);
        $VALUES = $values();
    }

    private TenantMap(String str, int i2, String str2, String str3, JSONObject jSONObject) {
        super(str, i2);
        this.tenant = str2;
        this.releaseConfigTemplateUrl = str3;
        this.logsEndPoints = jSONObject;
    }

    public static TenantMap valueOf(String str) {
        return (TenantMap) Enum.valueOf(TenantMap.class, str);
    }

    public static TenantMap[] values() {
        return (TenantMap[]) $VALUES.clone();
    }

    public final JSONObject getLogsEndPoints() {
        return this.logsEndPoints;
    }

    @NotNull
    public final String getReleaseConfigTemplateUrl() {
        return this.releaseConfigTemplateUrl;
    }

    @NotNull
    public final String getTenant() {
        return this.tenant;
    }
}
