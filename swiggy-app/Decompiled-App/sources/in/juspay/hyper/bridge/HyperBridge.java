package in.juspay.hyper.bridge;

import android.content.Intent;
import in.juspay.hyper.constants.Labels;
import in.juspay.hyper.core.BridgeComponents;
import in.juspay.hyper.core.BridgeProcessResponse;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\n\b&\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ)\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00060\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lin/juspay/hyper/bridge/HyperBridge;", "Lin/juspay/hyper/bridge/HBridge;", "Lin/juspay/hyper/core/BridgeComponents;", "bridgeComponents", "<init>", "(Lin/juspay/hyper/core/BridgeComponents;)V", "", "reset", "()V", Labels.HyperSdk.TERMINATE, "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "", "onActivityResult", "(IILandroid/content/Intent;)Z", "Lorg/json/JSONObject;", PaymentConstants.PAYLOAD, "Lkotlin/Function1;", "merchantCallback", "Lin/juspay/hyper/core/BridgeProcessResponse;", Labels.HyperSdk.PROCESS, "(Lorg/json/JSONObject;Lkotlin/jvm/functions/Function1;)Lin/juspay/hyper/core/BridgeProcessResponse;", "", "", "permissions", "", "grantResults", "onRequestPermissionResult", "(I[Ljava/lang/String;[I)Z", "Lin/juspay/hyper/core/BridgeComponents;", "getBridgeComponents", "()Lin/juspay/hyper/core/BridgeComponents;", "getInterfaceName", "()Ljava/lang/String;", "interfaceName", "hyper_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class HyperBridge implements HBridge {

    @NotNull
    private final BridgeComponents bridgeComponents;

    public HyperBridge(@NotNull BridgeComponents bridgeComponents) {
        bridgeComponents.getClass();
        this.bridgeComponents = bridgeComponents;
    }

    @NotNull
    public final BridgeComponents getBridgeComponents() {
        return this.bridgeComponents;
    }

    @Override // in.juspay.hyper.bridge.HBridge
    @NotNull
    public String getInterfaceName() {
        return getClass().getSimpleName();
    }

    public boolean onActivityResult(int requestCode, int resultCode, Intent data) {
        return false;
    }

    public boolean onRequestPermissionResult(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) {
        permissions.getClass();
        grantResults.getClass();
        return false;
    }

    @NotNull
    public BridgeProcessResponse process(@NotNull JSONObject payload, @NotNull Function1<? super JSONObject, Unit> merchantCallback) {
        payload.getClass();
        merchantCallback.getClass();
        return new BridgeProcessResponse(false, payload);
    }

    public void reset() {
    }

    public void terminate() {
    }
}
