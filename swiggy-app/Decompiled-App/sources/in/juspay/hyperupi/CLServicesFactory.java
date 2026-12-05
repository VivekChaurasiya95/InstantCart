package in.juspay.hyperupi;

import in.juspay.hyper.constants.Labels;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hyper.constants.LogSubCategory;
import in.juspay.hyper.core.BridgeComponents;
import in.juspay.hyperupi.commonLibrary.v18.CL18;
import in.juspay.hyperupi.commonLibrary.v21.CL21;
import in.juspay.hyperupi.commonLibraryUtils.CLInterface;
import in.juspay.hyperupi.commonLibraryUtils.FallbackCLInterface;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.services.CLServices;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lin/juspay/hyperupi/CLServicesFactory;", "", "bridgeComponents", "Lin/juspay/hyper/core/BridgeComponents;", "(Lin/juspay/hyper/core/BridgeComponents;)V", "createInstance", "Lin/juspay/hyperupi/commonLibraryUtils/CLInterface;", "hyper-upi_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CLServicesFactory {

    @NotNull
    private final BridgeComponents bridgeComponents;

    public CLServicesFactory(@NotNull BridgeComponents bridgeComponents) {
        bridgeComponents.getClass();
        this.bridgeComponents = bridgeComponents;
    }

    @NotNull
    public final CLInterface createInstance() {
        try {
            int i2 = CLServices.f90810a;
            CLServices.class.getDeclaredMethod("getClVersion", null);
            return new CL21(this.bridgeComponents);
        } catch (ClassNotFoundException e2) {
            this.bridgeComponents.getTrackerInterface().trackAndLogException("CL", LogCategory.API_CALL, LogSubCategory.ApiCall.SDK, Labels.System.CL_INTERFACE, "CL Dependencies are missing", e2);
            return new FallbackCLInterface(this.bridgeComponents);
        } catch (NoSuchMethodException unused) {
            this.bridgeComponents.getTrackerInterface().trackAction("system", "debug", Labels.System.CL_INTERFACE, "CL", "getClVersion method doesn't exist.");
            return new CL18(this.bridgeComponents);
        } catch (Exception e3) {
            this.bridgeComponents.getTrackerInterface().trackAndLogException("CL", LogCategory.API_CALL, LogSubCategory.ApiCall.SDK, Labels.System.CL_INTERFACE, "Exception in getting CL object", e3);
            return new FallbackCLInterface(this.bridgeComponents);
        }
    }
}
