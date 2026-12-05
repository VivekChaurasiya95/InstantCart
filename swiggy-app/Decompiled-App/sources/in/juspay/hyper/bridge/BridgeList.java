package in.juspay.hyper.bridge;

import android.webkit.JavascriptInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tR\u0011\u0010\u0003\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0006¨\u0006\u0011"}, d2 = {"Lin/juspay/hyper/bridge/BridgeList;", "Lin/juspay/hyper/bridge/HBridge;", "()V", "bridgeKeys", "", "getBridgeKeys", "()Ljava/lang/String;", "bridgeList", "", "Lin/juspay/hyper/bridge/HyperBridge;", "getBridgeList", "()Ljava/util/Map;", "interfaceName", "getInterfaceName", "addHyperBridge", "", "bridge", "hyper_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class BridgeList implements HBridge {

    @NotNull
    private final Map<String, HyperBridge> bridgeList = new LinkedHashMap();

    public final void addHyperBridge(@NotNull HyperBridge bridge) {
        bridge.getClass();
        this.bridgeList.put(bridge.getInterfaceName(), bridge);
    }

    @JavascriptInterface
    @NotNull
    public final String getBridgeKeys() {
        String string = JSONArrayInstrumentation.toString(new JSONArray((Collection) this.bridgeList.keySet()));
        string.getClass();
        return string;
    }

    @NotNull
    public final Map<String, HyperBridge> getBridgeList() {
        return this.bridgeList;
    }

    @Override // in.juspay.hyper.bridge.HBridge
    @NotNull
    public String getInterfaceName() {
        return "BridgeList";
    }
}
