package in.juspay.hyperupi.commonLibrary.v21;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import in.juspay.hyper.constants.Labels;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hyper.constants.LogSubCategory;
import in.juspay.hyper.core.BridgeComponents;
import in.juspay.hyper.core.ExecutorManager;
import in.juspay.hyper.core.JsCallback;
import in.juspay.hyper.core.TrackerInterface;
import in.juspay.hyperupi.commonLibraryUtils.CLInterface;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;
import org.npci.upi.security.services.CLRemoteResultReceiver;
import org.npci.upi.security.services.CLServices;
import org.npci.upi.security.services.ServiceConnectionStatusNotifier;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 G2\u00020\u0001:\u0001GB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0013\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014JA\u0010\u0018\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001a\u0010\u0010J7\u0010\u001c\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ7\u0010\u001e\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001e\u0010\u001dJA\u0010 \u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\r2\b\u0010\u001f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b \u0010\u0019JA\u0010\"\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\r2\b\u0010!\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\"\u0010\u0019J7\u0010#\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b#\u0010\u001dJA\u0010%\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\r2\b\u0010$\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b%\u0010\u0019Ji\u0010.\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010\r2\b\u0010'\u001a\u0004\u0018\u00010\r2\b\u0010(\u001a\u0004\u0018\u00010\r2\b\u0010)\u001a\u0004\u0018\u00010\r2\b\u0010*\u001a\u0004\u0018\u00010\r2\b\u0010+\u001a\u0004\u0018\u00010\r2\b\u0010,\u001a\u0004\u0018\u00010\r2\b\u0010-\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b.\u0010/J\u0019\u00100\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b0\u0010\u0010J7\u00101\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b1\u0010\u001dJA\u00102\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\r2\b\u0010\u001f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b2\u0010\u0019JA\u00103\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\r2\b\u0010!\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b3\u0010\u0019J7\u00104\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b4\u0010\u001dJ\u000f\u00105\u001a\u00020\rH\u0016¢\u0006\u0004\b5\u00106J\u0019\u00109\u001a\u00020\u00062\b\u00108\u001a\u0004\u0018\u000107H\u0002¢\u0006\u0004\b9\u0010:J\u0011\u0010;\u001a\u0004\u0018\u000107H\u0002¢\u0006\u0004\b;\u0010<J\u0019\u0010>\u001a\u00020\u00062\b\u0010=\u001a\u0004\u0018\u000107H\u0002¢\u0006\u0004\b>\u0010:JM\u0010B\u001a\u0004\u0018\u00010\r*\u0004\u0018\u0001072\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0016\b\u0002\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\r0?2\u0012\u0010A\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\r0?H\u0002¢\u0006\u0004\bB\u0010CR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010DR\u0018\u0010E\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006H"}, d2 = {"Lin/juspay/hyperupi/commonLibrary/v21/CL21;", "Lin/juspay/hyperupi/commonLibraryUtils/CLInterface;", "Lin/juspay/hyper/core/BridgeComponents;", "bridgeComponents", "<init>", "(Lin/juspay/hyper/core/BridgeComponents;)V", "", "triggerCallback", "Lin/juspay/hyperupi/commonLibraryUtils/CLInterface$CLTask;", "clTask", "", "handleInit", "(ZLin/juspay/hyperupi/commonLibraryUtils/CLInterface$CLTask;)V", "", "callback", "getVersionFromCL", "(Ljava/lang/String;)V", "type", CLConstants.SALT_FIELD_DEVICE_ID, "getChallenge", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", AnalyticsAttribute.APP_NAME_ATTRIBUTE, "mobileNumber", "hmac", "registerApp", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "isDeviceSupported", "accountReferenceId", "isBound", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "unBindDevice", "xmlPayload", "registerVaultOnboarding", "riskParams", "registerState", "getBalance", "bioAuthRef", "removeBioAuthData", CLConstants.INPUT_CODE, "listKeyPayload", "credAllowed", CLConstants.INPUT_CONFIGURATION, CLConstants.INPUT_SALT, CLConstants.INPUT_PAY_INFO, CLConstants.INPUT_TRUST, CLConstants.INPUT_LANGUAGE_PREFERENCE, "getCredentials", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "isUpiLiteSupported", "isUpiLiteBound", "registerUPILiteOnboarding", "registerUPILiteState", "getUPILiteBalance", "getCLVersion", "()Ljava/lang/String;", "Lorg/npci/upi/security/services/CLServices;", "clServices", "setCLInstance", "(Lorg/npci/upi/security/services/CLServices;)Z", "getCLInstance", "()Lorg/npci/upi/security/services/CLServices;", "clInstance", "validateIfCLInstanceIsNull", "Lkotlin/Function1;", "resultMapper", "action", "performAction", "(Lorg/npci/upi/security/services/CLServices;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "Lin/juspay/hyper/core/BridgeComponents;", "orgNpciCLService", "Lorg/npci/upi/security/services/CLServices;", "Companion", "hyper-upi-cl-v21_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class CL21 extends CLInterface {

    @NotNull
    private static final Object IO_LOCK = new Object();

    @NotNull
    private static final Queue<CLInterface.CLTask> clTaskQueue = new LinkedList();
    private static boolean isServiceConnected;

    @SuppressLint({"StaticFieldLeak"})
    private static CLServices npciClServices;

    @NotNull
    private final BridgeComponents bridgeComponents;
    private CLServices orgNpciCLService;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CL21(@NotNull BridgeComponents bridgeComponents) {
        super(bridgeComponents);
        bridgeComponents.getClass();
        this.bridgeComponents = bridgeComponents;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CLServices getCLInstance() {
        CLServices cLServices = npciClServices;
        if (cLServices != null) {
            return cLServices;
        }
        if (this.orgNpciCLService != null) {
            this.bridgeComponents.getTrackerInterface().trackAction("system", "debug", Labels.System.CL_INTERFACE, "Get CL Service Instance From Member", "null");
            return this.orgNpciCLService;
        }
        try {
            CLServices clServicesInstance = CLServices.getClServicesInstance();
            if (clServicesInstance != null) {
                return clServicesInstance;
            }
            this.bridgeComponents.getTrackerInterface().trackAction("system", "debug", Labels.System.CL_INTERFACE, "Get CL Service Instance", "null");
            return null;
        } catch (Exception e2) {
            this.bridgeComponents.getTrackerInterface().trackAndLogException(getLOG_TAG(), LogCategory.API_CALL, LogSubCategory.ApiCall.SDK, Labels.System.CL_INTERFACE, "Exception in getCLInstance : getClServicesInstance function not found", e2);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleInit$lambda$2(final CL21 cl21, final CLInterface.CLTask cLTask, final boolean z) {
        cl21.getClass();
        cLTask.getClass();
        try {
            CLServices.initService(cl21.getContext(), new ServiceConnectionStatusNotifier() { // from class: in.juspay.hyperupi.commonLibrary.v21.CL21$handleInit$1$1
                @Override // org.npci.upi.security.services.ServiceConnectionStatusNotifier
                public void serviceConnected(CLServices clServices) {
                    this.this$0.bridgeComponents.getTrackerInterface().trackAction("system", "debug", Labels.System.CL_INTERFACE, "SERVICE_CONNECTED", "true");
                    CL21.isServiceConnected = true;
                    this.this$0.findAndRemoveProvider();
                    Object obj = CL21.IO_LOCK;
                    CL21 cl22 = this.this$0;
                    CLInterface.CLTask cLTask2 = cLTask;
                    boolean z2 = z;
                    synchronized (obj) {
                        try {
                            if (cl22.setCLInstance(clServices)) {
                                cl22.executeAndSendCLCallback(cLTask2, z2, true);
                            } else {
                                cl22.executeAndSendCLCallback(cLTask2, z2, false);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    while (CL21.clTaskQueue.peek() != null) {
                        CLInterface.CLTask cLTask3 = (CLInterface.CLTask) CL21.clTaskQueue.poll();
                        if (cLTask3 != null) {
                            this.this$0.executeAndSendCLCallback(cLTask3, z, true);
                        }
                    }
                }

                @Override // org.npci.upi.security.services.ServiceConnectionStatusNotifier
                public void serviceDisconnected() {
                    this.this$0.addProviderBack();
                    this.this$0.bridgeComponents.getTrackerInterface().trackAction("system", "debug", Labels.System.CL_INTERFACE, "SERVICE_CONNECTED", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                    LogInstrumentation.e("Error Code : 843", "Description : NPCI Service Disconnected");
                }
            });
        } catch (Exception e2) {
            cl21.bridgeComponents.getTrackerInterface().trackAction("system", "debug", Labels.System.CL_INTERFACE, "SERVICE_INITIATED", "true");
            if (!"Service already initiated".equals(e2.getMessage())) {
                LogInstrumentation.e("NPCICL", "intialiseNPCICL", e2);
                cl21.executeAndSendCLCallback(cLTask, z, false);
                return;
            }
            int i2 = 1;
            if (isServiceConnected && cl21.getCLInstance() != null) {
                cl21.executeAndSendCLCallback(cLTask, z, true);
                return;
            }
            clTaskQueue.add(cLTask);
            final a aVar = new a(cl21, cLTask, z, i2);
            new Timer().schedule(new TimerTask() { // from class: in.juspay.hyperupi.commonLibrary.v21.CL21$handleInit$1$2
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    aVar.run();
                }
            }, 10000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleInit$lambda$2$lambda$1(CL21 cl21, CLInterface.CLTask cLTask, boolean z) {
        cl21.getClass();
        cLTask.getClass();
        synchronized (IO_LOCK) {
            if (cl21.getLock()) {
                clTaskQueue.clear();
                cl21.executeAndSendCLCallback(cLTask, z, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void isDeviceSupported$lambda$5(CL21 cl21, String str) {
        JsCallback jsCallback;
        cl21.getClass();
        String strIsDeviceSupported = CLServices.isDeviceSupported(cl21.getContext());
        TrackerInterface trackerInterface = cl21.bridgeComponents.getTrackerInterface();
        strIsDeviceSupported.getClass();
        trackerInterface.trackAction("system", "debug", Labels.System.CL_INTERFACE, "DEVICE_SUPPORTED", strIsDeviceSupported);
        String callbackStringWithResult = cl21.getCallbackStringWithResult(str, strIsDeviceSupported);
        if (callbackStringWithResult == null || (jsCallback = cl21.bridgeComponents.getJsCallback()) == null) {
            return;
        }
        jsCallback.addJsToWebView(callbackStringWithResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void isUpiLiteSupported$lambda$7(CL21 cl21, String str) {
        JsCallback jsCallback;
        cl21.getClass();
        String str2 = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        String strIsDeviceSupported = CLServices.isDeviceSupported(cl21.getContext());
        TrackerInterface trackerInterface = cl21.bridgeComponents.getTrackerInterface();
        strIsDeviceSupported.getClass();
        trackerInterface.trackAction("system", "debug", Labels.System.CL_INTERFACE, "UPI_LITE_SUPPORTED", strIsDeviceSupported);
        try {
            JSONObject jSONObject = new JSONObject(strIsDeviceSupported);
            String string = jSONObject.getString("isDeviceRooted");
            String string2 = jSONObject.getString("supportedFeatures");
            if (!Boolean.parseBoolean(string)) {
                string2.getClass();
                if (StringsKt.K(string2, "UPI-Lite", false)) {
                    str2 = "true";
                }
            }
        } catch (Exception e2) {
            cl21.bridgeComponents.getTrackerInterface().trackAndLogException(cl21.getLOG_TAG(), LogCategory.API_CALL, LogSubCategory.ApiCall.SDK, Labels.System.CL_INTERFACE, "Exception in isDeviceSupported while parsing JSON", e2);
        }
        String callbackStringWithResult = cl21.getCallbackStringWithResult(str, str2);
        if (callbackStringWithResult == null || (jsCallback = cl21.bridgeComponents.getJsCallback()) == null) {
            return;
        }
        jsCallback.addJsToWebView(callbackStringWithResult);
    }

    private final String performAction(CLServices cLServices, String str, Function1<? super String, String> function1, Function1<? super CLServices, String> function2) {
        String str2;
        return (cLServices == null || (str2 = (String) function1.invoke((String) function2.invoke(cLServices))) == null) ? getCallbackString(str) : str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String performAction$default(CL21 cl21, CLServices cLServices, final String str, Function1 function1, Function1 function2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function1 = new Function1<String, String>() { // from class: in.juspay.hyperupi.commonLibrary.v21.CL21.performAction.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final String invoke(@NotNull String str2) {
                    str2.getClass();
                    return CL21.this.getCallbackStringWithResult(str, str2);
                }
            };
        }
        return cl21.performAction(cLServices, str, function1, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean setCLInstance(CLServices clServices) {
        if (!validateIfCLInstanceIsNull(clServices)) {
            return true;
        }
        try {
            if (!validateIfCLInstanceIsNull(CLServices.getClServicesInstance())) {
                return true;
            }
            CLServices cLServices = this.orgNpciCLService;
            if (cLServices == null) {
                return false;
            }
            cLServices.getClass();
            npciClServices = cLServices;
            return true;
        } catch (Exception e2) {
            this.bridgeComponents.getTrackerInterface().trackAndLogException(getLOG_TAG(), LogCategory.API_CALL, LogSubCategory.ApiCall.SDK, Labels.System.CL_INTERFACE, "Exception in setCLInstance : getClServicesInstance function not found", e2);
            return true;
        }
    }

    private final boolean validateIfCLInstanceIsNull(CLServices clInstance) {
        this.bridgeComponents.getTrackerInterface().trackAction("system", "debug", Labels.System.CL_INTERFACE, "Set CL Service Instance", "true");
        if (clInstance == null) {
            this.bridgeComponents.getTrackerInterface().trackAction("system", "debug", Labels.System.CL_INTERFACE, "Set CL Service Instance", "null");
            return true;
        }
        this.orgNpciCLService = clInstance;
        npciClServices = clInstance;
        setLock(false);
        return false;
    }

    @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface
    public void getBalance(final String mobileNumber, final String deviceId, final String accountReferenceId, final String callback) {
        CLInterface.handleInit$default(this, false, new CLInterface.CLTask() { // from class: in.juspay.hyperupi.commonLibrary.v21.CL21.getBalance.1
            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public boolean getRunOnMainThread() {
                return CLInterface.CLTask.DefaultImpls.getRunOnMainThread(this);
            }

            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public final String runOnInit() {
                CL21 cl21 = CL21.this;
                CLServices cLInstance = cl21.getCLInstance();
                String str = callback;
                final String str2 = mobileNumber;
                final String str3 = deviceId;
                final String str4 = accountReferenceId;
                final CL21 cl22 = CL21.this;
                return CL21.performAction$default(cl21, cLInstance, str, null, new Function1<CLServices, String>() { // from class: in.juspay.hyperupi.commonLibrary.v21.CL21.getBalance.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final String invoke(@NotNull CLServices cLServices) {
                        cLServices.getClass();
                        String balance = cLServices.getBalance(str2, str3, str4);
                        TrackerInterface trackerInterface = cl22.bridgeComponents.getTrackerInterface();
                        balance.getClass();
                        trackerInterface.trackAction("system", "debug", Labels.System.CL_INTERFACE, "LITE_BALANCE", balance);
                        return balance;
                    }
                }, 2, null);
            }
        }, 1, null);
    }

    @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface
    @NotNull
    public String getCLVersion() {
        return "1.8";
    }

    @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface
    public void getChallenge(final String type, final String deviceId, final String callback) {
        CLInterface.handleInit$default(this, false, new CLInterface.CLTask() { // from class: in.juspay.hyperupi.commonLibrary.v21.CL21.getChallenge.1
            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public boolean getRunOnMainThread() {
                return CLInterface.CLTask.DefaultImpls.getRunOnMainThread(this);
            }

            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public final String runOnInit() {
                CL21 cl21 = CL21.this;
                CLServices cLInstance = cl21.getCLInstance();
                String str = callback;
                final String str2 = type;
                final String str3 = deviceId;
                final CL21 cl22 = CL21.this;
                return CL21.performAction$default(cl21, cLInstance, str, null, new Function1<CLServices, String>() { // from class: in.juspay.hyperupi.commonLibrary.v21.CL21.getChallenge.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final String invoke(@NotNull CLServices cLServices) {
                        cLServices.getClass();
                        String challenge = cLServices.getChallenge(str2, str3);
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("type", str2);
                            jSONObject.put(CLConstants.SALT_FIELD_DEVICE_ID, str3);
                            jSONObject.put("challenge", challenge);
                        } catch (JSONException e2) {
                            cl22.bridgeComponents.getTrackerInterface().trackAndLogException(cl22.getLOG_TAG(), LogCategory.API_CALL, LogSubCategory.ApiCall.SDK, Labels.System.CL_INTERFACE, "Exception in getChallenge", e2);
                        }
                        cl22.bridgeComponents.getTrackerInterface().trackAction("system", "debug", Labels.System.CL_INTERFACE, "CHALLENGE", jSONObject);
                        challenge.getClass();
                        return challenge;
                    }
                }, 2, null);
            }
        }, 1, null);
    }

    @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface
    public void getCredentials(final String keyCode, final String listKeyPayload, final String credAllowed, final String configuration, final String salt, final String payInfo, final String trust, final String languagePref, final String callback) {
        final Handler handler = new Handler();
        final CLRemoteResultReceiver cLRemoteResultReceiver = new CLRemoteResultReceiver(new ResultReceiver(handler) { // from class: in.juspay.hyperupi.commonLibrary.v21.CL21$getCredentials$remoteResultReceiver$1
            @Override // android.os.ResultReceiver
            public void onReceiveResult(int resultCode, Bundle resultData) {
                JsCallback jsCallback;
                super.onReceiveResult(resultCode, resultData);
                TrackerInterface trackerInterface = this.this$0.bridgeComponents.getTrackerInterface();
                StringBuilder sb = new StringBuilder();
                sb.append(resultCode);
                sb.append(SafeJsonPrimitive.NULL_CHAR);
                sb.append(resultData);
                sb.append('}');
                trackerInterface.trackAction("system", "debug", Labels.System.CL_INTERFACE, "GET_CREDENTIALS_RESP", sb.toString());
                if (resultData != null) {
                    JSONObject jSONObject = new JSONObject();
                    for (String str : resultData.keySet()) {
                        try {
                            jSONObject.put(str, this.this$0.wrap(resultData.get(str)));
                        } catch (JSONException e2) {
                            this.this$0.bridgeComponents.getTrackerInterface().trackAndLogException(this.this$0.getLOG_TAG(), LogCategory.API_CALL, LogSubCategory.ApiCall.SDK, Labels.System.CL_INTERFACE, "Exception in getCredentials", e2);
                        }
                    }
                    try {
                        jSONObject.put("resultCode", resultCode);
                    } catch (Exception e3) {
                        this.this$0.bridgeComponents.getTrackerInterface().trackAndLogException(this.this$0.getLOG_TAG(), LogCategory.API_CALL, LogSubCategory.ApiCall.SDK, Labels.System.CL_INTERFACE, "Exception in getCredentials", e3);
                    }
                    CL21 cl21 = this.this$0;
                    String str2 = callback;
                    String string = JSONObjectInstrumentation.toString(jSONObject);
                    string.getClass();
                    String callbackStringWithResult = cl21.getCallbackStringWithResult(str2, string);
                    if (callbackStringWithResult == null || (jsCallback = this.this$0.bridgeComponents.getJsCallback()) == null) {
                        return;
                    }
                    jsCallback.addJsToWebView(callbackStringWithResult);
                }
            }
        });
        handleInit(false, new CLInterface.CLTask() { // from class: in.juspay.hyperupi.commonLibrary.v21.CL21.getCredentials.1
            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public boolean getRunOnMainThread() {
                return true;
            }

            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public String runOnInit() {
                CL21 cl21 = CL21.this;
                CLServices cLInstance = cl21.getCLInstance();
                final String str = callback;
                final CL21 cl22 = CL21.this;
                final String str2 = keyCode;
                final String str3 = listKeyPayload;
                final String str4 = credAllowed;
                final String str5 = configuration;
                final String str6 = salt;
                final String str7 = payInfo;
                final String str8 = trust;
                final String str9 = languagePref;
                final CLRemoteResultReceiver cLRemoteResultReceiver2 = cLRemoteResultReceiver;
                return CL21.performAction$default(cl21, cLInstance, str, null, new Function1<CLServices, String>() { // from class: in.juspay.hyperupi.commonLibrary.v21.CL21$getCredentials$1$runOnInit$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final String invoke(@NotNull CLServices cLServices) {
                        JsCallback jsCallback;
                        cLServices.getClass();
                        cl22.bridgeComponents.getTrackerInterface().trackAction("system", "debug", Labels.System.CL_INTERFACE, "NPCI_CL", "OPENED");
                        try {
                            cLServices.getCredential(str2, str3, str4, str5, str6, str7, str8, str9, cLRemoteResultReceiver2);
                            return "";
                        } catch (Exception e2) {
                            cl22.bridgeComponents.getTrackerInterface().trackAndLogException(cl22.getLOG_TAG(), LogCategory.API_CALL, LogSubCategory.ApiCall.SDK, Labels.System.CL_INTERFACE, "Exception in getCredentials", e2);
                            String callbackString = cl22.getCallbackString(str);
                            if (callbackString == null || (jsCallback = cl22.bridgeComponents.getJsCallback()) == null) {
                                return "";
                            }
                            jsCallback.addJsToWebView(callbackString);
                            return "";
                        }
                    }
                }, 2, null);
            }
        });
    }

    @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface
    public void getUPILiteBalance(final String mobileNumber, final String deviceId, final String accountReferenceId, final String callback) {
        CLInterface.handleInit$default(this, false, new CLInterface.CLTask() { // from class: in.juspay.hyperupi.commonLibrary.v21.CL21.getUPILiteBalance.1
            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public boolean getRunOnMainThread() {
                return CLInterface.CLTask.DefaultImpls.getRunOnMainThread(this);
            }

            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public final String runOnInit() {
                CL21 cl21 = CL21.this;
                CLServices cLInstance = cl21.getCLInstance();
                String str = callback;
                final String str2 = mobileNumber;
                final String str3 = deviceId;
                final String str4 = accountReferenceId;
                final CL21 cl22 = CL21.this;
                return CL21.performAction$default(cl21, cLInstance, str, null, new Function1<CLServices, String>() { // from class: in.juspay.hyperupi.commonLibrary.v21.CL21.getUPILiteBalance.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final String invoke(@NotNull CLServices cLServices) {
                        String string;
                        cLServices.getClass();
                        String balance = cLServices.getBalance(str2, str3, str4);
                        try {
                            string = new JSONObject(balance).getString("balance");
                            string.getClass();
                        } catch (JSONException e2) {
                            cl22.bridgeComponents.getTrackerInterface().trackAndLogException(cl22.getLOG_TAG(), LogCategory.API_CALL, LogSubCategory.ApiCall.SDK, Labels.System.CL_INTERFACE, "Exception in getBalance while parsing JSON", e2);
                            string = "null";
                        }
                        TrackerInterface trackerInterface = cl22.bridgeComponents.getTrackerInterface();
                        balance.getClass();
                        trackerInterface.trackAction("system", "debug", Labels.System.CL_INTERFACE, "LITE_BALANCE", balance);
                        return string;
                    }
                }, 2, null);
            }
        }, 1, null);
    }

    @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface
    public void getVersionFromCL(@NotNull final String callback) {
        callback.getClass();
        CLInterface.handleInit$default(this, false, new CLInterface.CLTask() { // from class: in.juspay.hyperupi.commonLibrary.v21.CL21.getVersionFromCL.1
            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public boolean getRunOnMainThread() {
                return CLInterface.CLTask.DefaultImpls.getRunOnMainThread(this);
            }

            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public final String runOnInit() {
                CL21 cl21 = CL21.this;
                CLServices cLInstance = cl21.getCLInstance();
                String str = callback;
                final CL21 cl22 = CL21.this;
                return CL21.performAction$default(cl21, cLInstance, str, null, new Function1<CLServices, String>() { // from class: in.juspay.hyperupi.commonLibrary.v21.CL21.getVersionFromCL.1.1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final String invoke(@NotNull CLServices cLServices) {
                        cLServices.getClass();
                        String clVersion = cLServices.getClVersion();
                        TrackerInterface trackerInterface = cl22.bridgeComponents.getTrackerInterface();
                        clVersion.getClass();
                        trackerInterface.trackAction("system", "debug", Labels.System.CL_INTERFACE, "GET_VERSION_FROM_CL", clVersion);
                        return clVersion;
                    }
                }, 2, null);
            }
        }, 1, null);
    }

    @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface
    public void handleInit(boolean triggerCallback, @NotNull CLInterface.CLTask clTask) {
        clTask.getClass();
        ExecutorManager.runOnMainThread(new a(this, clTask, triggerCallback, 0));
    }

    @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface
    public void isBound(final String mobileNumber, final String deviceId, final String accountReferenceId, final String callback) {
        CLInterface.handleInit$default(this, false, new CLInterface.CLTask() { // from class: in.juspay.hyperupi.commonLibrary.v21.CL21.isBound.1
            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public boolean getRunOnMainThread() {
                return CLInterface.CLTask.DefaultImpls.getRunOnMainThread(this);
            }

            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public final String runOnInit() {
                CL21 cl21 = CL21.this;
                CLServices cLInstance = cl21.getCLInstance();
                String str = callback;
                final String str2 = mobileNumber;
                final String str3 = deviceId;
                final String str4 = accountReferenceId;
                final CL21 cl22 = CL21.this;
                return CL21.performAction$default(cl21, cLInstance, str, null, new Function1<CLServices, String>() { // from class: in.juspay.hyperupi.commonLibrary.v21.CL21.isBound.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final String invoke(@NotNull CLServices cLServices) {
                        cLServices.getClass();
                        String strIsBound = cLServices.isBound(str2, str3, str4);
                        TrackerInterface trackerInterface = cl22.bridgeComponents.getTrackerInterface();
                        strIsBound.getClass();
                        trackerInterface.trackAction("system", "debug", Labels.System.CL_INTERFACE, "UPI_BOUND", strIsBound);
                        return strIsBound;
                    }
                }, 2, null);
            }
        }, 1, null);
    }

    @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface
    public void isDeviceSupported(String callback) {
        ExecutorManager.runOnBackgroundThread(new b(this, callback, 1));
    }

    @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface
    public void isUpiLiteBound(final String mobileNumber, final String deviceId, final String accountReferenceId, final String callback) {
        CLInterface.handleInit$default(this, false, new CLInterface.CLTask() { // from class: in.juspay.hyperupi.commonLibrary.v21.CL21.isUpiLiteBound.1
            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public boolean getRunOnMainThread() {
                return CLInterface.CLTask.DefaultImpls.getRunOnMainThread(this);
            }

            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public final String runOnInit() {
                CL21 cl21 = CL21.this;
                CLServices cLInstance = cl21.getCLInstance();
                String str = callback;
                final String str2 = mobileNumber;
                final String str3 = deviceId;
                final String str4 = accountReferenceId;
                final CL21 cl22 = CL21.this;
                return CL21.performAction$default(cl21, cLInstance, str, null, new Function1<CLServices, String>() { // from class: in.juspay.hyperupi.commonLibrary.v21.CL21.isUpiLiteBound.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final String invoke(@NotNull CLServices cLServices) {
                        cLServices.getClass();
                        String strIsBound = cLServices.isBound(str2, str3, str4);
                        TrackerInterface trackerInterface = cl22.bridgeComponents.getTrackerInterface();
                        strIsBound.getClass();
                        trackerInterface.trackAction("system", "debug", Labels.System.CL_INTERFACE, "UPI_LITE_BOUND", strIsBound);
                        return strIsBound;
                    }
                }, 2, null);
            }
        }, 1, null);
    }

    @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface
    public void isUpiLiteSupported(String callback) {
        ExecutorManager.runOnBackgroundThread(new b(this, callback, 0));
    }

    @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface
    public void registerApp(final String appName, final String mobileNumber, final String deviceId, final String hmac, final String callback) {
        CLInterface.handleInit$default(this, false, new CLInterface.CLTask() { // from class: in.juspay.hyperupi.commonLibrary.v21.CL21.registerApp.1
            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public boolean getRunOnMainThread() {
                return CLInterface.CLTask.DefaultImpls.getRunOnMainThread(this);
            }

            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public final String runOnInit() {
                CL21 cl21 = CL21.this;
                CLServices cLInstance = cl21.getCLInstance();
                String str = callback;
                final String str2 = appName;
                final String str3 = mobileNumber;
                final String str4 = deviceId;
                final String str5 = hmac;
                final CL21 cl22 = CL21.this;
                return CL21.performAction$default(cl21, cLInstance, str, null, new Function1<CLServices, String>() { // from class: in.juspay.hyperupi.commonLibrary.v21.CL21.registerApp.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final String invoke(@NotNull CLServices cLServices) {
                        cLServices.getClass();
                        boolean zRegisterApp = cLServices.registerApp(str2, str3, str4, str5, cl22.getRandom());
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put(AnalyticsAttribute.APP_NAME_ATTRIBUTE, str2);
                            jSONObject.put("mobileNumber", str3);
                            jSONObject.put(CLConstants.SALT_FIELD_DEVICE_ID, str4);
                            jSONObject.put("hmac", str5);
                            jSONObject.put(CLConstants.CRED_SUB_TYPE_MANDATE_REGISTER, zRegisterApp);
                        } catch (JSONException e2) {
                            cl22.bridgeComponents.getTrackerInterface().trackAndLogException(cl22.getLOG_TAG(), LogCategory.API_CALL, LogSubCategory.ApiCall.SDK, Labels.System.CL_INTERFACE, "Exception in registerApp", e2);
                        }
                        cl22.bridgeComponents.getTrackerInterface().trackAction("system", "debug", Labels.System.CL_INTERFACE, "REGISTER_APP", jSONObject);
                        return String.valueOf(zRegisterApp);
                    }
                }, 2, null);
            }
        }, 1, null);
    }

    @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface
    public void registerState(final String mobileNumber, final String deviceId, final String accountReferenceId, final String riskParams, final String callback) {
        CLInterface.handleInit$default(this, false, new CLInterface.CLTask() { // from class: in.juspay.hyperupi.commonLibrary.v21.CL21.registerState.1
            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public boolean getRunOnMainThread() {
                return CLInterface.CLTask.DefaultImpls.getRunOnMainThread(this);
            }

            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public final String runOnInit() {
                CL21 cl21 = CL21.this;
                CLServices cLInstance = cl21.getCLInstance();
                String str = callback;
                final String str2 = mobileNumber;
                final String str3 = deviceId;
                final String str4 = accountReferenceId;
                final String str5 = riskParams;
                final CL21 cl22 = CL21.this;
                return CL21.performAction$default(cl21, cLInstance, str, null, new Function1<CLServices, String>() { // from class: in.juspay.hyperupi.commonLibrary.v21.CL21.registerState.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final String invoke(@NotNull CLServices cLServices) {
                        cLServices.getClass();
                        boolean zRegisterState = cLServices.registerState(str2, str3, str4, str5);
                        cl22.bridgeComponents.getTrackerInterface().trackAction("system", "debug", Labels.System.CL_INTERFACE, "LITE_STATE", Boolean.valueOf(zRegisterState));
                        return String.valueOf(zRegisterState);
                    }
                }, 2, null);
            }
        }, 1, null);
    }

    @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface
    public void registerUPILiteOnboarding(final String mobileNumber, final String deviceId, final String accountReferenceId, final String xmlPayload, final String callback) {
        CLInterface.handleInit$default(this, false, new CLInterface.CLTask() { // from class: in.juspay.hyperupi.commonLibrary.v21.CL21.registerUPILiteOnboarding.1
            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public boolean getRunOnMainThread() {
                return CLInterface.CLTask.DefaultImpls.getRunOnMainThread(this);
            }

            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public final String runOnInit() {
                CL21 cl21 = CL21.this;
                CLServices cLInstance = cl21.getCLInstance();
                String str = callback;
                final String str2 = mobileNumber;
                final String str3 = deviceId;
                final String str4 = accountReferenceId;
                final String str5 = xmlPayload;
                final CL21 cl22 = CL21.this;
                return CL21.performAction$default(cl21, cLInstance, str, null, new Function1<CLServices, String>() { // from class: in.juspay.hyperupi.commonLibrary.v21.CL21.registerUPILiteOnboarding.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final String invoke(@NotNull CLServices cLServices) {
                        cLServices.getClass();
                        boolean zRegisterVaultOnboarding = cLServices.registerVaultOnboarding(str2, str3, str4, str5);
                        cl22.bridgeComponents.getTrackerInterface().trackAction("system", "debug", Labels.System.CL_INTERFACE, "UPI_LITE_ONBOARDING", Boolean.valueOf(zRegisterVaultOnboarding));
                        return String.valueOf(zRegisterVaultOnboarding);
                    }
                }, 2, null);
            }
        }, 1, null);
    }

    @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface
    public void registerUPILiteState(final String mobileNumber, final String deviceId, final String accountReferenceId, final String riskParams, final String callback) {
        CLInterface.handleInit$default(this, false, new CLInterface.CLTask() { // from class: in.juspay.hyperupi.commonLibrary.v21.CL21.registerUPILiteState.1
            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public boolean getRunOnMainThread() {
                return CLInterface.CLTask.DefaultImpls.getRunOnMainThread(this);
            }

            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public final String runOnInit() {
                CL21 cl21 = CL21.this;
                CLServices cLInstance = cl21.getCLInstance();
                String str = callback;
                final String str2 = mobileNumber;
                final String str3 = deviceId;
                final String str4 = accountReferenceId;
                final String str5 = riskParams;
                final CL21 cl22 = CL21.this;
                return CL21.performAction$default(cl21, cLInstance, str, null, new Function1<CLServices, String>() { // from class: in.juspay.hyperupi.commonLibrary.v21.CL21.registerUPILiteState.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final String invoke(@NotNull CLServices cLServices) {
                        cLServices.getClass();
                        boolean zRegisterState = cLServices.registerState(str2, str3, str4, str5);
                        cl22.bridgeComponents.getTrackerInterface().trackAction("system", "debug", Labels.System.CL_INTERFACE, "LITE_STATE", Boolean.valueOf(zRegisterState));
                        return String.valueOf(zRegisterState);
                    }
                }, 2, null);
            }
        }, 1, null);
    }

    @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface
    public void registerVaultOnboarding(final String mobileNumber, final String deviceId, final String accountReferenceId, final String xmlPayload, final String callback) {
        CLInterface.handleInit$default(this, false, new CLInterface.CLTask() { // from class: in.juspay.hyperupi.commonLibrary.v21.CL21.registerVaultOnboarding.1
            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public boolean getRunOnMainThread() {
                return CLInterface.CLTask.DefaultImpls.getRunOnMainThread(this);
            }

            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public final String runOnInit() {
                CL21 cl21 = CL21.this;
                CLServices cLInstance = cl21.getCLInstance();
                String str = callback;
                final String str2 = mobileNumber;
                final String str3 = deviceId;
                final String str4 = accountReferenceId;
                final String str5 = xmlPayload;
                final CL21 cl22 = CL21.this;
                return CL21.performAction$default(cl21, cLInstance, str, null, new Function1<CLServices, String>() { // from class: in.juspay.hyperupi.commonLibrary.v21.CL21.registerVaultOnboarding.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final String invoke(@NotNull CLServices cLServices) {
                        cLServices.getClass();
                        boolean zRegisterVaultOnboarding = cLServices.registerVaultOnboarding(str2, str3, str4, str5);
                        cl22.bridgeComponents.getTrackerInterface().trackAction("system", "debug", Labels.System.CL_INTERFACE, "LITE_ONBOARDING", Boolean.valueOf(zRegisterVaultOnboarding));
                        return String.valueOf(zRegisterVaultOnboarding);
                    }
                }, 2, null);
            }
        }, 1, null);
    }

    @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface
    public void removeBioAuthData(final String mobileNumber, final String deviceId, final String appName, final String bioAuthRef, final String callback) {
        CLInterface.handleInit$default(this, false, new CLInterface.CLTask() { // from class: in.juspay.hyperupi.commonLibrary.v21.CL21.removeBioAuthData.1
            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public boolean getRunOnMainThread() {
                return CLInterface.CLTask.DefaultImpls.getRunOnMainThread(this);
            }

            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public final String runOnInit() {
                CL21 cl21 = CL21.this;
                CLServices cLInstance = cl21.getCLInstance();
                String str = callback;
                final String str2 = mobileNumber;
                final String str3 = deviceId;
                final String str4 = appName;
                final String str5 = bioAuthRef;
                final CL21 cl22 = CL21.this;
                return CL21.performAction$default(cl21, cLInstance, str, null, new Function1<CLServices, String>() { // from class: in.juspay.hyperupi.commonLibrary.v21.CL21.removeBioAuthData.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final String invoke(@NotNull CLServices cLServices) {
                        cLServices.getClass();
                        boolean zRemoveBioAuthData = cLServices.removeBioAuthData(str2, str3, str4, str5);
                        cl22.bridgeComponents.getTrackerInterface().trackAction("system", "debug", Labels.System.CL_INTERFACE, "REMOVE_BIO_AUTH_DATA", Boolean.valueOf(zRemoveBioAuthData));
                        return String.valueOf(zRemoveBioAuthData);
                    }
                }, 2, null);
            }
        }, 1, null);
    }

    @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface
    public void unBindDevice(final String mobileNumber, final String deviceId, final String accountReferenceId, final String callback) {
        CLInterface.handleInit$default(this, false, new CLInterface.CLTask() { // from class: in.juspay.hyperupi.commonLibrary.v21.CL21.unBindDevice.1
            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public boolean getRunOnMainThread() {
                return CLInterface.CLTask.DefaultImpls.getRunOnMainThread(this);
            }

            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public final String runOnInit() {
                CL21 cl21 = CL21.this;
                CLServices cLInstance = cl21.getCLInstance();
                String str = callback;
                final String str2 = mobileNumber;
                final String str3 = deviceId;
                final String str4 = accountReferenceId;
                final CL21 cl22 = CL21.this;
                return CL21.performAction$default(cl21, cLInstance, str, null, new Function1<CLServices, String>() { // from class: in.juspay.hyperupi.commonLibrary.v21.CL21.unBindDevice.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final String invoke(@NotNull CLServices cLServices) {
                        cLServices.getClass();
                        boolean zUnBindDevice = cLServices.unBindDevice(str2, str3, str4);
                        cl22.bridgeComponents.getTrackerInterface().trackAction("system", "debug", Labels.System.CL_INTERFACE, "UPI_LITE_BOUND", Boolean.valueOf(zUnBindDevice));
                        return String.valueOf(zUnBindDevice);
                    }
                }, 2, null);
            }
        }, 1, null);
    }
}
