package in.juspay.hyper.core;

import com.newrelic.agent.android.agentdata.HexAttribute;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0005H&¨\u0006\t"}, d2 = {"Lin/juspay/hyper/core/CallbackInvoker;", "", "invokeCallbackInDUIWebview", "", HexAttribute.HEX_ATTR_METHOD_NAME, "", "argumentJson", "invokeFnInDUIWebview", PayU3DS2Constants.COMMAND, "hyper_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface CallbackInvoker {
    void invokeCallbackInDUIWebview(String methodName, String argumentJson);

    void invokeFnInDUIWebview(@NotNull String command);
}
