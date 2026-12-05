package in.juspay.hyper.core;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lin/juspay/hyper/core/BridgeProcessResponse;", "", "processConsumed", "", "reqPayload", "Lorg/json/JSONObject;", "(ZLorg/json/JSONObject;)V", "getProcessConsumed", "()Z", "getReqPayload", "()Lorg/json/JSONObject;", "hyper_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BridgeProcessResponse {
    private final boolean processConsumed;

    @NotNull
    private final JSONObject reqPayload;

    public BridgeProcessResponse(boolean z, @NotNull JSONObject jSONObject) {
        jSONObject.getClass();
        this.processConsumed = z;
        this.reqPayload = jSONObject;
    }

    public final boolean getProcessConsumed() {
        return this.processConsumed;
    }

    @NotNull
    public final JSONObject getReqPayload() {
        return this.reqPayload;
    }
}
