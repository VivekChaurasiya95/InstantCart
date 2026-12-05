package in.juspay.services;

import android.content.Context;
import android.content.Intent;
import android.view.ViewGroup;
import androidx.annotation.Keep;
import androidx.fragment.app.FragmentActivity;
import in.juspay.hyper.bridge.HyperBridge;
import in.juspay.hyper.constants.Labels;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hypersdk.core.JuspayWebViewConfigurationCallback;
import in.juspay.hypersdk.core.PaymentConstants;
import in.juspay.hypersdk.services.HyperPaymentsServices;
import in.juspay.hypersdk.ui.ActivityLaunchDelegate;
import in.juspay.hypersdk.ui.HyperPaymentsCallback;
import in.juspay.hypersdk.ui.IntentSenderDelegate;
import in.juspay.hypersdk.ui.RequestPermissionDelegate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 B2\u00020\u0001:\u0001BB\u000f\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B\u001f\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\tB!\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\fB\u000f\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fB\u0019\b\u0017\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0010B\u001f\b\u0017\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0011B\u0017\b\u0017\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0002\u0010\u0014B!\b\u0017\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0015B-\b\u0017\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0016J\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0006H\u0002J(\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0007J \u0010\u001c\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0007J\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0007J\b\u0010\"\u001a\u00020#H\u0007J\"\u0010$\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\b\u0010(\u001a\u0004\u0018\u00010)H\u0007J\b\u0010*\u001a\u00020#H\u0007J+\u0010+\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020&2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00060-2\u0006\u0010.\u001a\u00020/H\u0007¢\u0006\u0002\u00100J \u00101\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\u00132\u0006\u00103\u001a\u00020\u001fH\u0007J\u0018\u00101\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u00103\u001a\u00020\u001fH\u0007J\u0010\u00101\u001a\u00020\u001d2\u0006\u00103\u001a\u00020\u001fH\u0007J\u0010\u00104\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u00105\u001a\u00020\u001d2\u0006\u00106\u001a\u000207H\u0007J\u0010\u00108\u001a\u00020\u001d2\u0006\u00109\u001a\u00020:H\u0007J\u0010\u0010;\u001a\u00020\u001d2\u0006\u0010<\u001a\u00020=H\u0007J\u0010\u0010>\u001a\u00020\u001d2\u0006\u0010?\u001a\u00020@H\u0007J\b\u0010A\u001a\u00020\u001dH\u0007J\u0010\u0010A\u001a\u00020\u001d2\u0006\u00103\u001a\u00020\u001fH\u0007R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006C"}, d2 = {"Lin/juspay/services/HyperServices;", "", LogCategory.CONTEXT, "Landroid/content/Context;", "(Landroid/content/Context;)V", "clientId", "", "(Landroid/content/Context;Ljava/lang/String;)V", "tenant", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "tenantParams", "Lin/juspay/services/TenantParams;", "(Landroid/content/Context;Lin/juspay/services/TenantParams;Ljava/lang/String;)V", "activity", "Landroidx/fragment/app/FragmentActivity;", "(Landroidx/fragment/app/FragmentActivity;)V", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;)V", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Ljava/lang/String;)V", "container", "Landroid/view/ViewGroup;", "(Landroidx/fragment/app/FragmentActivity;Landroid/view/ViewGroup;)V", "(Landroidx/fragment/app/FragmentActivity;Landroid/view/ViewGroup;Ljava/lang/String;)V", "(Landroidx/fragment/app/FragmentActivity;Landroid/view/ViewGroup;Lin/juspay/services/TenantParams;Ljava/lang/String;)V", "hyperPaymentServices", "Lin/juspay/hypersdk/services/HyperPaymentsServices;", "getTenant", "Lin/juspay/services/TenantMap;", "tenantName", Labels.HyperSdk.INITIATE, "", "params", "Lorg/json/JSONObject;", "callback", "Lin/juspay/hypersdk/ui/HyperPaymentsCallback;", "isInitialised", "", "onActivityResult", "requestCode", "", "resultCode", "intent", "Landroid/content/Intent;", "onBackPressed", "onRequestPermissionsResult", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", Labels.HyperSdk.PROCESS, "viewGroup", PaymentConstants.PAYLOAD, "resetActivity", "setActivityLaunchDelegate", "activityLaunchDelegate", "Lin/juspay/hypersdk/ui/ActivityLaunchDelegate;", "setIntentSenderDelegate", "intentSenderDelegate", "Lin/juspay/hypersdk/ui/IntentSenderDelegate;", "setRequestPermissionDelegate", "requestPermissionDelegate", "Lin/juspay/hypersdk/ui/RequestPermissionDelegate;", "setWebViewConfigurationCallback", "webViewConfigurationCallback", "Lin/juspay/hypersdk/core/JuspayWebViewConfigurationCallback;", Labels.HyperSdk.TERMINATE, "Companion", "hyper-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class HyperServices {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static TenantParams tenantParams = new TenantParams() { // from class: in.juspay.services.HyperServices$Companion$tenantParams$1
        @Override // in.juspay.services.TenantParams
        @NotNull
        public List<Class<? extends HyperBridge>> getBridgeClasses() {
            return new ArrayList();
        }

        @Override // in.juspay.services.TenantParams
        public JSONObject getLogsEndPoint() {
            TenantMap tenantMap = HyperServices.tenantVal;
            if (tenantMap != null) {
                return tenantMap.getLogsEndPoints();
            }
            Intrinsics.l("tenantVal");
            throw null;
        }

        @Override // in.juspay.services.TenantParams
        @NotNull
        public String getOTAEndPoint() {
            TenantMap tenantMap = HyperServices.tenantVal;
            if (tenantMap != null) {
                return tenantMap.getReleaseConfigTemplateUrl();
            }
            Intrinsics.l("tenantVal");
            throw null;
        }

        @Override // in.juspay.services.TenantParams
        @NotNull
        public String getTenant() {
            TenantMap tenantMap = HyperServices.tenantVal;
            if (tenantMap != null) {
                return tenantMap.getTenant();
            }
            Intrinsics.l("tenantVal");
            throw null;
        }
    };
    private static TenantMap tenantVal;

    @NotNull
    private HyperPaymentsServices hyperPaymentServices;

    @Keep
    public HyperServices(@NotNull Context context, @NotNull String str, @NotNull String str2) {
        context.getClass();
        str.getClass();
        str2.getClass();
        tenantVal = getTenant(str);
        this.hyperPaymentServices = new HyperPaymentsServices(context, tenantParams, str2);
    }

    private final TenantMap getTenant(String tenantName) {
        String lowerCase;
        if (tenantName != null) {
            lowerCase = tenantName.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        } else {
            lowerCase = null;
        }
        return Intrinsics.e(lowerCase, "juspayglobal") ? TenantMap.GLOBAL : TenantMap.DEFAULT;
    }

    @Keep
    @NotNull
    public static final JSONObject getVersions(@NotNull Context context) {
        return INSTANCE.getVersions(context);
    }

    @Keep
    public static final void preFetch(@NotNull Context context, @NotNull JSONObject jSONObject) {
        INSTANCE.preFetch(context, jSONObject);
    }

    @Keep
    public final void initiate(@NotNull FragmentActivity activity, @NotNull ViewGroup container, @NotNull JSONObject params, @NotNull HyperPaymentsCallback callback) {
        activity.getClass();
        container.getClass();
        params.getClass();
        callback.getClass();
        this.hyperPaymentServices.initiate(activity, container, params, callback);
    }

    @Keep
    public final boolean isInitialised() {
        return this.hyperPaymentServices.isInitialised();
    }

    @Keep
    public final void onActivityResult(int requestCode, int resultCode, Intent intent) {
        this.hyperPaymentServices.onActivityResult(requestCode, resultCode, intent);
    }

    @Keep
    public final boolean onBackPressed() {
        return this.hyperPaymentServices.onBackPressed();
    }

    @Keep
    public final void onRequestPermissionsResult(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) {
        permissions.getClass();
        grantResults.getClass();
        this.hyperPaymentServices.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }

    @Keep
    public final void process(@NotNull FragmentActivity activity, @NotNull ViewGroup viewGroup, @NotNull JSONObject payload) {
        activity.getClass();
        viewGroup.getClass();
        payload.getClass();
        this.hyperPaymentServices.process(activity, viewGroup, payload);
    }

    @Keep
    public final void resetActivity(@NotNull FragmentActivity activity) {
        activity.getClass();
        this.hyperPaymentServices.resetActivity(activity);
    }

    @Keep
    public final void setActivityLaunchDelegate(@NotNull ActivityLaunchDelegate activityLaunchDelegate) {
        activityLaunchDelegate.getClass();
        this.hyperPaymentServices.setActivityLaunchDelegate(activityLaunchDelegate);
    }

    @Keep
    public final void setIntentSenderDelegate(@NotNull IntentSenderDelegate intentSenderDelegate) {
        intentSenderDelegate.getClass();
        this.hyperPaymentServices.setIntentSenderDelegate(intentSenderDelegate);
    }

    @Keep
    public final void setRequestPermissionDelegate(@NotNull RequestPermissionDelegate requestPermissionDelegate) {
        requestPermissionDelegate.getClass();
        this.hyperPaymentServices.setRequestPermissionDelegate(requestPermissionDelegate);
    }

    @Keep
    public final void setWebViewConfigurationCallback(@NotNull JuspayWebViewConfigurationCallback webViewConfigurationCallback) {
        webViewConfigurationCallback.getClass();
        this.hyperPaymentServices.setWebViewConfigurationCallback(webViewConfigurationCallback);
    }

    @Keep
    public final void terminate(@NotNull JSONObject payload) {
        payload.getClass();
        this.hyperPaymentServices.terminate(payload);
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\bH\u0007J \u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0004H\u0007J\"\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lin/juspay/services/HyperServices$Companion;", "", "()V", "tenantParams", "Lin/juspay/services/TenantParams;", "tenantVal", "Lin/juspay/services/TenantMap;", "getVersions", "Lorg/json/JSONObject;", LogCategory.CONTEXT, "Landroid/content/Context;", "preFetch", "", PaymentConstants.PAYLOAD, "clientId", "", "hyper-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Keep
        @NotNull
        public final JSONObject getVersions(@NotNull Context context) {
            context.getClass();
            JSONObject versions = HyperPaymentsServices.getVersions(context);
            versions.getClass();
            return versions;
        }

        @Keep
        public final void preFetch(@NotNull Context context, @NotNull JSONObject payload, @NotNull TenantParams tenantParams) {
            context.getClass();
            payload.getClass();
            tenantParams.getClass();
            HyperPaymentsServices.preFetch(context, payload, null, tenantParams);
        }

        private Companion() {
        }

        @Keep
        public final void preFetch(@NotNull Context context, @NotNull JSONObject payload, String clientId) {
            context.getClass();
            payload.getClass();
            HyperPaymentsServices.preFetch(context, payload, clientId);
        }

        @Keep
        public final void preFetch(@NotNull Context context, @NotNull JSONObject payload) {
            context.getClass();
            payload.getClass();
            HyperPaymentsServices.preFetch(context, payload);
        }
    }

    @Keep
    public static final void preFetch(@NotNull Context context, @NotNull JSONObject jSONObject, @NotNull TenantParams tenantParams2) {
        INSTANCE.preFetch(context, jSONObject, tenantParams2);
    }

    @Keep
    public static final void preFetch(@NotNull Context context, @NotNull JSONObject jSONObject, String str) {
        INSTANCE.preFetch(context, jSONObject, str);
    }

    @Keep
    public final void terminate() {
        this.hyperPaymentServices.terminate();
    }

    @Keep
    public final void process(@NotNull FragmentActivity activity, @NotNull JSONObject payload) {
        activity.getClass();
        payload.getClass();
        this.hyperPaymentServices.process(activity, payload);
    }

    @Keep
    public final void process(@NotNull JSONObject payload) {
        payload.getClass();
        this.hyperPaymentServices.process(payload);
    }

    @Keep
    public final void initiate(@NotNull FragmentActivity activity, @NotNull JSONObject params, @NotNull HyperPaymentsCallback callback) {
        activity.getClass();
        params.getClass();
        callback.getClass();
        this.hyperPaymentServices.initiate(activity, params, callback);
    }

    @Keep
    public final void initiate(@NotNull JSONObject params, @NotNull HyperPaymentsCallback callback) {
        params.getClass();
        callback.getClass();
        this.hyperPaymentServices.initiate(params, callback);
    }

    @Keep
    public HyperServices(@NotNull Context context, String str) {
        context.getClass();
        this.hyperPaymentServices = new HyperPaymentsServices(context, (TenantParams) null, str);
    }

    @Keep
    public HyperServices(@NotNull Context context) {
        context.getClass();
        this.hyperPaymentServices = new HyperPaymentsServices(context, (TenantParams) null, (String) null);
    }

    @Keep
    public HyperServices(@NotNull Context context, TenantParams tenantParams2, @NotNull String str) {
        context.getClass();
        str.getClass();
        this.hyperPaymentServices = new HyperPaymentsServices(context, tenantParams2, str);
    }

    public HyperServices(@NotNull FragmentActivity fragmentActivity) {
        fragmentActivity.getClass();
        this.hyperPaymentServices = new HyperPaymentsServices(fragmentActivity);
    }

    @Keep
    public HyperServices(@NotNull FragmentActivity fragmentActivity, String str) {
        fragmentActivity.getClass();
        this.hyperPaymentServices = new HyperPaymentsServices(fragmentActivity, str);
    }

    @Keep
    public HyperServices(@NotNull FragmentActivity fragmentActivity, @NotNull String str, @NotNull String str2) {
        fragmentActivity.getClass();
        str.getClass();
        str2.getClass();
        tenantVal = getTenant(str);
        this.hyperPaymentServices = new HyperPaymentsServices(fragmentActivity, tenantParams, str2);
    }

    @Keep
    public HyperServices(@NotNull FragmentActivity fragmentActivity, @NotNull ViewGroup viewGroup) {
        fragmentActivity.getClass();
        viewGroup.getClass();
        this.hyperPaymentServices = new HyperPaymentsServices(fragmentActivity, viewGroup, (String) null);
    }

    @Keep
    public HyperServices(@NotNull FragmentActivity fragmentActivity, @NotNull ViewGroup viewGroup, String str) {
        fragmentActivity.getClass();
        viewGroup.getClass();
        this.hyperPaymentServices = new HyperPaymentsServices(fragmentActivity, viewGroup, null, str);
    }

    @Keep
    public HyperServices(@NotNull FragmentActivity fragmentActivity, ViewGroup viewGroup, TenantParams tenantParams2, String str) {
        fragmentActivity.getClass();
        this.hyperPaymentServices = new HyperPaymentsServices(fragmentActivity, viewGroup, tenantParams2, str);
    }
}
