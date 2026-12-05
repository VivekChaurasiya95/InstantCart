package in.juspay.services;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.compose.ui.unit.a;
import in.juspay.hyper.bridge.HyperBridge;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public interface TenantParams {
    default String getBaseContent() {
        return null;
    }

    @NonNull
    List<Class<? extends HyperBridge>> getBridgeClasses();

    @NonNull
    default Map<String, String> getHeaders() {
        return a.p("os", "ANDROID");
    }

    default JSONObject getLogsEndPoint() {
        return null;
    }

    default String getOTAEndPoint() {
        return null;
    }

    String getTenant();
}
