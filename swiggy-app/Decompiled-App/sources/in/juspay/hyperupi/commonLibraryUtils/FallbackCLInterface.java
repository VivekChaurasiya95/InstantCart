package in.juspay.hyperupi.commonLibraryUtils;

import in.juspay.hyper.core.BridgeComponents;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lin/juspay/hyperupi/commonLibraryUtils/FallbackCLInterface;", "Lin/juspay/hyperupi/commonLibraryUtils/CLInterface;", "bridgeComponents", "Lin/juspay/hyper/core/BridgeComponents;", "(Lin/juspay/hyper/core/BridgeComponents;)V", "handleInit", "", "triggerCallback", "", "clTask", "Lin/juspay/hyperupi/commonLibraryUtils/CLInterface$CLTask;", "hyper-upi-cl-utils_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FallbackCLInterface extends CLInterface {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FallbackCLInterface(@NotNull BridgeComponents bridgeComponents) {
        super(bridgeComponents);
        bridgeComponents.getClass();
        setMessage("CLASS_NOT_FOUND");
    }

    @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface
    public void handleInit(boolean triggerCallback, @NotNull CLInterface.CLTask clTask) {
        clTask.getClass();
        throw new NotImplementedError("No implementation for fallback instance");
    }
}
