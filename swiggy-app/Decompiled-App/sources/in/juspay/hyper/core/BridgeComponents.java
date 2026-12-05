package in.juspay.hyper.core;

import android.app.Activity;
import android.content.Context;
import com.payu.threeDS2.constants.LoggingConstants;
import in.juspay.hyper.bridge.HyperBridge;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u001fH&J\u0018\u00103\u001a\u0002012\u0006\u00104\u001a\u00020\u000b2\u0006\u00105\u001a\u000206H&R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u0004\u0018\u00010\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0016\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u0004\u0018\u00010\u001bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0012\u0010\u001e\u001a\u00020\u001fX¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0012\u0010\"\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\rR\u0012\u0010$\u001a\u00020%X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0012\u0010(\u001a\u00020)X¦\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0012\u0010,\u001a\u00020-X¦\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u00067"}, d2 = {"Lin/juspay/hyper/core/BridgeComponents;", "", "activity", "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "callbackInvoker", "Lin/juspay/hyper/core/CallbackInvoker;", "getCallbackInvoker", "()Lin/juspay/hyper/core/CallbackInvoker;", "clientId", "", "getClientId", "()Ljava/lang/String;", LogCategory.CONTEXT, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "fileProviderInterface", "Lin/juspay/hyper/core/FileProviderInterface;", "getFileProviderInterface", "()Lin/juspay/hyper/core/FileProviderInterface;", "fragmentHooks", "Lin/juspay/hyper/core/FragmentHooks;", "getFragmentHooks", "()Lin/juspay/hyper/core/FragmentHooks;", "jsCallback", "Lin/juspay/hyper/core/JsCallback;", "getJsCallback", "()Lin/juspay/hyper/core/JsCallback;", "sdkConfig", "Lorg/json/JSONObject;", "getSdkConfig", "()Lorg/json/JSONObject;", PaymentConstants.SDK_NAME, "getSdkName", "sessionInfoInterface", "Lin/juspay/hyper/core/SessionInfoInterface;", "getSessionInfoInterface", "()Lin/juspay/hyper/core/SessionInfoInterface;", "trackerInterface", "Lin/juspay/hyper/core/TrackerInterface;", "getTrackerInterface", "()Lin/juspay/hyper/core/TrackerInterface;", "workspace", "Lin/juspay/hyper/core/IWorkspace;", "getWorkspace", "()Lin/juspay/hyper/core/IWorkspace;", "invokeMerchantCallback", "", LoggingConstants.THREE_DS_EVENT, "registerService", PaymentConstants.SERVICE, "bridge", "Lin/juspay/hyper/bridge/HyperBridge;", "hyper_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface BridgeComponents {
    Activity getActivity();

    @NotNull
    CallbackInvoker getCallbackInvoker();

    String getClientId();

    @NotNull
    Context getContext();

    @NotNull
    FileProviderInterface getFileProviderInterface();

    @NotNull
    FragmentHooks getFragmentHooks();

    JsCallback getJsCallback();

    @NotNull
    JSONObject getSdkConfig();

    @NotNull
    String getSdkName();

    @NotNull
    SessionInfoInterface getSessionInfoInterface();

    @NotNull
    TrackerInterface getTrackerInterface();

    @NotNull
    IWorkspace getWorkspace();

    void invokeMerchantCallback(@NotNull JSONObject event);

    void registerService(@NotNull String service, @NotNull HyperBridge bridge);
}
