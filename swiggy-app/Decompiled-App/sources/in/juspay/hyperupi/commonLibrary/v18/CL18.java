package in.juspay.hyperupi.commonLibrary.v18;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import androidx.camera.camera2.internal.compat.c;
import androidx.camera.camera2.internal.w1;
import androidx.fragment.app.e;
import com.moengage.campaigns.core.internal.ulink.d;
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
import in.juspay.hypersdk.core.r0;
import in.juspay.hyperupi.commonLibraryUtils.CLInterface;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;
import org.npci.upi.security.services.CLRemoteResultReceiver;
import org.npci.upi.security.services.CLServices;
import org.npci.upi.security.services.ServiceConnectionStatusNotifier;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 @2\u00020\u0001:\u0001@B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0015\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016JA\u0010\u001a\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001c\u0010\u0010J7\u0010\u001e\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ7\u0010 \u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b \u0010\u001fJA\u0010\"\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\r2\b\u0010!\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\"\u0010\u001bJA\u0010$\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\r2\b\u0010#\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b$\u0010\u001bJ7\u0010%\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b%\u0010\u001fJi\u0010.\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010\r2\b\u0010'\u001a\u0004\u0018\u00010\r2\b\u0010(\u001a\u0004\u0018\u00010\r2\b\u0010)\u001a\u0004\u0018\u00010\r2\b\u0010*\u001a\u0004\u0018\u00010\r2\b\u0010+\u001a\u0004\u0018\u00010\r2\b\u0010,\u001a\u0004\u0018\u00010\r2\b\u0010-\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b.\u0010/J\u0019\u00102\u001a\u00020\u00062\b\u00101\u001a\u0004\u0018\u000100H\u0002¢\u0006\u0004\b2\u00103J\u0011\u00104\u001a\u0004\u0018\u000100H\u0002¢\u0006\u0004\b4\u00105J\u0019\u00107\u001a\u00020\u00062\b\u00106\u001a\u0004\u0018\u000100H\u0002¢\u0006\u0004\b7\u00103JM\u0010;\u001a\u0004\u0018\u00010\r*\u0004\u0018\u0001002\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0016\b\u0002\u00109\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\r082\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\r08H\u0002¢\u0006\u0004\b;\u0010<R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010=R\u0018\u0010>\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006A"}, d2 = {"Lin/juspay/hyperupi/commonLibrary/v18/CL18;", "Lin/juspay/hyperupi/commonLibraryUtils/CLInterface;", "Lin/juspay/hyper/core/BridgeComponents;", "bridgeComponents", "<init>", "(Lin/juspay/hyper/core/BridgeComponents;)V", "", "triggerCallback", "Lin/juspay/hyperupi/commonLibraryUtils/CLInterface$CLTask;", "clTask", "", "handleInit", "(ZLin/juspay/hyperupi/commonLibraryUtils/CLInterface$CLTask;)V", "", "callback", "getVersionFromCL", "(Ljava/lang/String;)V", "getCLVersion", "()Ljava/lang/String;", "type", CLConstants.SALT_FIELD_DEVICE_ID, "getChallenge", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", AnalyticsAttribute.APP_NAME_ATTRIBUTE, "mobileNumber", "hmac", "registerApp", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "isUpiLiteSupported", "accountReferenceId", "isUpiLiteBound", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "unBindDevice", "xmlPayload", "registerUPILiteOnboarding", "riskParams", "registerUPILiteState", "getUPILiteBalance", CLConstants.INPUT_CODE, "listKeyPayload", "credAllowed", CLConstants.INPUT_CONFIGURATION, CLConstants.INPUT_SALT, CLConstants.INPUT_PAY_INFO, CLConstants.INPUT_TRUST, CLConstants.INPUT_LANGUAGE_PREFERENCE, "getCredentials", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lorg/npci/upi/security/services/CLServices;", "clServices", "setCLInstance", "(Lorg/npci/upi/security/services/CLServices;)Z", "getCLInstance", "()Lorg/npci/upi/security/services/CLServices;", "clInstance", "validateIfCLInstanceIsNull", "Lkotlin/Function1;", "resultMapper", "action", "performAction", "(Lorg/npci/upi/security/services/CLServices;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "Lin/juspay/hyper/core/BridgeComponents;", "orgNpciCLService", "Lorg/npci/upi/security/services/CLServices;", "Companion", "hyper-upi-cl-v18_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class CL18 extends CLInterface {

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

    /* JADX INFO: renamed from: in.juspay.hyperupi.commonLibrary.v18.CL18$handleInit$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, d2 = {"in/juspay/hyperupi/commonLibrary/v18/CL18$handleInit$1", "Lorg/npci/upi/security/services/ServiceConnectionStatusNotifier;", "serviceConnected", "", "clServices", "Lorg/npci/upi/security/services/CLServices;", "serviceDisconnected", "hyper-upi-cl-v18_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @Instrumented
    public static final class AnonymousClass1 implements ServiceConnectionStatusNotifier {
        final /* synthetic */ CLInterface.CLTask $clTask;
        final /* synthetic */ boolean $triggerCallback;

        public AnonymousClass1(boolean z, CLInterface.CLTask cLTask) {
            this.$triggerCallback = z;
            this.$clTask = cLTask;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void serviceConnected$lambda$1(CL18 cl18, boolean z, CLServices cLServices, CLInterface.CLTask cLTask) {
            cl18.getClass();
            cLTask.getClass();
            cl18.findAndRemoveProvider();
            synchronized (CL18.IO_LOCK) {
                try {
                    if (cl18.setCLInstance(cLServices)) {
                        cl18.executeAndSendCLCallback(cLTask, z, true);
                    } else {
                        cl18.executeAndSendCLCallback(cLTask, z, false);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            while (CL18.clTaskQueue.peek() != null) {
                CLInterface.CLTask cLTask2 = (CLInterface.CLTask) CL18.clTaskQueue.poll();
                if (cLTask2 != null) {
                    cl18.executeAndSendCLCallback(cLTask2, z, true);
                }
            }
        }

        @Override // org.npci.upi.security.services.ServiceConnectionStatusNotifier
        public void serviceConnected(CLServices clServices) {
            CL18.this.bridgeComponents.getTrackerInterface().trackAction("system", "debug", Labels.System.CL_INTERFACE, "SERVICE_CONNECTED", "true");
            CL18.isServiceConnected = true;
            ExecutorManager.runOnBackgroundThread(new e(CL18.this, this.$triggerCallback, clServices, this.$clTask));
        }

        @Override // org.npci.upi.security.services.ServiceConnectionStatusNotifier
        public void serviceDisconnected() {
            CL18.this.addProviderBack();
            CL18.this.bridgeComponents.getTrackerInterface().trackAction("system", "debug", Labels.System.CL_INTERFACE, "SERVICE_CONNECTED", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
            LogInstrumentation.e("Error Code : 843", "Description : NPCI Service Disconnected");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CL18(@NotNull BridgeComponents bridgeComponents) {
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
    public static final void getChallenge$lambda$4(final CL18 cl18, final String str, final String str2, final String str3) {
        cl18.getClass();
        CLInterface.handleInit$default(cl18, false, new CLInterface.CLTask() { // from class: in.juspay.hyperupi.commonLibrary.v18.CL18$getChallenge$1$1
            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public boolean getRunOnMainThread() {
                return CLInterface.CLTask.DefaultImpls.getRunOnMainThread(this);
            }

            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public final String runOnInit() {
                CL18 cl19 = this.this$0;
                CLServices cLInstance = cl19.getCLInstance();
                String str4 = str;
                final String str5 = str2;
                final String str6 = str3;
                final CL18 cl110 = this.this$0;
                return CL18.performAction$default(cl19, cLInstance, str4, null, new Function1<CLServices, String>() { // from class: in.juspay.hyperupi.commonLibrary.v18.CL18$getChallenge$1$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final String invoke(@NotNull CLServices cLServices) {
                        cLServices.getClass();
                        String challenge = cLServices.getChallenge(str5, str6);
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("type", str5);
                            jSONObject.put(CLConstants.SALT_FIELD_DEVICE_ID, str6);
                            jSONObject.put("challenge", challenge);
                        } catch (JSONException e2) {
                            cl110.bridgeComponents.getTrackerInterface().trackAndLogException(cl110.getLOG_TAG(), LogCategory.API_CALL, LogSubCategory.ApiCall.SDK, Labels.System.CL_INTERFACE, "Exception in getChallenge", e2);
                        }
                        cl110.bridgeComponents.getTrackerInterface().trackAction("system", "debug", Labels.System.CL_INTERFACE, "CHALLENGE", jSONObject);
                        challenge.getClass();
                        return challenge;
                    }
                }, 2, null);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getCredentials$lambda$12(final CL18 cl18, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9, final CLRemoteResultReceiver cLRemoteResultReceiver) {
        cl18.getClass();
        cLRemoteResultReceiver.getClass();
        cl18.handleInit(false, new CLInterface.CLTask() { // from class: in.juspay.hyperupi.commonLibrary.v18.CL18$getCredentials$1$1
            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public boolean getRunOnMainThread() {
                return true;
            }

            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public String runOnInit() {
                CL18 cl19 = this.this$0;
                CLServices cLInstance = cl19.getCLInstance();
                final String str10 = str;
                final CL18 cl110 = this.this$0;
                final String str11 = str2;
                final String str12 = str3;
                final String str13 = str4;
                final String str14 = str5;
                final String str15 = str6;
                final String str16 = str7;
                final String str17 = str8;
                final String str18 = str9;
                final CLRemoteResultReceiver cLRemoteResultReceiver2 = cLRemoteResultReceiver;
                return CL18.performAction$default(cl19, cLInstance, str10, null, new Function1<CLServices, String>() { // from class: in.juspay.hyperupi.commonLibrary.v18.CL18$getCredentials$1$1$runOnInit$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final String invoke(@NotNull CLServices cLServices) {
                        JsCallback jsCallback;
                        cLServices.getClass();
                        cl110.bridgeComponents.getTrackerInterface().trackAction("system", "debug", Labels.System.CL_INTERFACE, "NPCI_CL", "OPENED");
                        try {
                            cLServices.getCredential(str11, str12, str13, str14, str15, str16, str17, str18, cLRemoteResultReceiver2);
                            return "";
                        } catch (Exception e2) {
                            cl110.bridgeComponents.getTrackerInterface().trackAndLogException(cl110.getLOG_TAG(), LogCategory.API_CALL, LogSubCategory.ApiCall.SDK, Labels.System.CL_INTERFACE, "Exception in getCredentials", e2);
                            String callbackString = cl110.getCallbackString(str10);
                            if (callbackString == null || (jsCallback = cl110.bridgeComponents.getJsCallback()) == null) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getUPILiteBalance$lambda$11(final CL18 cl18, final String str, final String str2, final String str3, final String str4) {
        cl18.getClass();
        CLInterface.handleInit$default(cl18, false, new CLInterface.CLTask() { // from class: in.juspay.hyperupi.commonLibrary.v18.CL18$getUPILiteBalance$1$1
            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public boolean getRunOnMainThread() {
                return CLInterface.CLTask.DefaultImpls.getRunOnMainThread(this);
            }

            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public final String runOnInit() {
                CL18 cl19 = this.this$0;
                CLServices cLInstance = cl19.getCLInstance();
                String str5 = str;
                final String str6 = str2;
                final String str7 = str3;
                final String str8 = str4;
                final CL18 cl110 = this.this$0;
                return CL18.performAction$default(cl19, cLInstance, str5, null, new Function1<CLServices, String>() { // from class: in.juspay.hyperupi.commonLibrary.v18.CL18$getUPILiteBalance$1$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final String invoke(@NotNull CLServices cLServices) {
                        cLServices.getClass();
                        String uPILiteBalance = cLServices.getUPILiteBalance(str6, str7, str8);
                        TrackerInterface trackerInterface = cl110.bridgeComponents.getTrackerInterface();
                        uPILiteBalance.getClass();
                        trackerInterface.trackAction("system", "debug", Labels.System.CL_INTERFACE, "LITE_BALANCE", uPILiteBalance);
                        return uPILiteBalance;
                    }
                }, 2, null);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleInit$lambda$1(CL18 cl18, CLInterface.CLTask cLTask, boolean z) {
        cl18.getClass();
        cLTask.getClass();
        synchronized (IO_LOCK) {
            if (cl18.getLock()) {
                clTaskQueue.clear();
                cl18.executeAndSendCLCallback(cLTask, z, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void isUpiLiteBound$lambda$7(final CL18 cl18, final String str, final String str2, final String str3, final String str4) {
        cl18.getClass();
        CLInterface.handleInit$default(cl18, false, new CLInterface.CLTask() { // from class: in.juspay.hyperupi.commonLibrary.v18.CL18$isUpiLiteBound$1$1
            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public boolean getRunOnMainThread() {
                return CLInterface.CLTask.DefaultImpls.getRunOnMainThread(this);
            }

            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public final String runOnInit() {
                CL18 cl19 = this.this$0;
                CLServices cLInstance = cl19.getCLInstance();
                String str5 = str;
                final String str6 = str2;
                final String str7 = str3;
                final String str8 = str4;
                final CL18 cl110 = this.this$0;
                return CL18.performAction$default(cl19, cLInstance, str5, null, new Function1<CLServices, String>() { // from class: in.juspay.hyperupi.commonLibrary.v18.CL18$isUpiLiteBound$1$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final String invoke(@NotNull CLServices cLServices) {
                        cLServices.getClass();
                        String strIsUpiLiteBound = cLServices.isUpiLiteBound(str6, str7, str8);
                        TrackerInterface trackerInterface = cl110.bridgeComponents.getTrackerInterface();
                        strIsUpiLiteBound.getClass();
                        trackerInterface.trackAction("system", "debug", Labels.System.CL_INTERFACE, "UPI_BOUND", strIsUpiLiteBound);
                        return strIsUpiLiteBound;
                    }
                }, 2, null);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void isUpiLiteSupported$lambda$6(final CL18 cl18, final String str) {
        cl18.getClass();
        CLInterface.handleInit$default(cl18, false, new CLInterface.CLTask() { // from class: in.juspay.hyperupi.commonLibrary.v18.CL18$isUpiLiteSupported$1$1
            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public boolean getRunOnMainThread() {
                return CLInterface.CLTask.DefaultImpls.getRunOnMainThread(this);
            }

            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public final String runOnInit() {
                CL18 cl19 = this.this$0;
                CLServices cLInstance = cl19.getCLInstance();
                String str2 = str;
                final CL18 cl110 = this.this$0;
                return CL18.performAction$default(cl19, cLInstance, str2, null, new Function1<CLServices, String>() { // from class: in.juspay.hyperupi.commonLibrary.v18.CL18$isUpiLiteSupported$1$1.1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final String invoke(@NotNull CLServices cLServices) {
                        cLServices.getClass();
                        boolean zIsUpiLiteSupported = cLServices.isUpiLiteSupported();
                        cl110.bridgeComponents.getTrackerInterface().trackAction("system", "debug", Labels.System.CL_INTERFACE, "UPI_SUPPORTED", Boolean.valueOf(zIsUpiLiteSupported));
                        return String.valueOf(zIsUpiLiteSupported);
                    }
                }, 2, null);
            }
        }, 1, null);
    }

    private final String performAction(CLServices cLServices, String str, Function1<? super String, String> function1, Function1<? super CLServices, String> function2) {
        String str2;
        return (cLServices == null || (str2 = (String) function1.invoke((String) function2.invoke(cLServices))) == null) ? getCallbackString(str) : str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String performAction$default(CL18 cl18, CLServices cLServices, final String str, Function1 function1, Function1 function2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function1 = new Function1<String, String>() { // from class: in.juspay.hyperupi.commonLibrary.v18.CL18.performAction.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final String invoke(@NotNull String str2) {
                    str2.getClass();
                    return CL18.this.getCallbackStringWithResult(str, str2);
                }
            };
        }
        return cl18.performAction(cLServices, str, function1, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerApp$lambda$5(final CL18 cl18, final String str, final String str2, final String str3, final String str4, final String str5) {
        cl18.getClass();
        CLInterface.handleInit$default(cl18, false, new CLInterface.CLTask() { // from class: in.juspay.hyperupi.commonLibrary.v18.CL18$registerApp$1$1
            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public boolean getRunOnMainThread() {
                return CLInterface.CLTask.DefaultImpls.getRunOnMainThread(this);
            }

            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public final String runOnInit() {
                CL18 cl19 = this.this$0;
                CLServices cLInstance = cl19.getCLInstance();
                String str6 = str;
                final String str7 = str2;
                final String str8 = str3;
                final String str9 = str4;
                final String str10 = str5;
                final CL18 cl110 = this.this$0;
                return CL18.performAction$default(cl19, cLInstance, str6, null, new Function1<CLServices, String>() { // from class: in.juspay.hyperupi.commonLibrary.v18.CL18$registerApp$1$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final String invoke(@NotNull CLServices cLServices) {
                        cLServices.getClass();
                        boolean zRegisterApp = cLServices.registerApp(str7, str8, str9, str10, cl110.getRandom());
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put(AnalyticsAttribute.APP_NAME_ATTRIBUTE, str7);
                            jSONObject.put("mobileNumber", str8);
                            jSONObject.put(CLConstants.SALT_FIELD_DEVICE_ID, str9);
                            jSONObject.put("hmac", str10);
                            jSONObject.put(CLConstants.CRED_SUB_TYPE_MANDATE_REGISTER, zRegisterApp);
                        } catch (JSONException e2) {
                            cl110.bridgeComponents.getTrackerInterface().trackAndLogException(cl110.getLOG_TAG(), LogCategory.API_CALL, LogSubCategory.ApiCall.SDK, Labels.System.CL_INTERFACE, "Exception in registerApp", e2);
                        }
                        cl110.bridgeComponents.getTrackerInterface().trackAction("system", "debug", Labels.System.CL_INTERFACE, "REGISTER_APP", jSONObject);
                        return String.valueOf(zRegisterApp);
                    }
                }, 2, null);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerUPILiteOnboarding$lambda$9(final CL18 cl18, final String str, final String str2, final String str3, final String str4, final String str5) {
        cl18.getClass();
        CLInterface.handleInit$default(cl18, false, new CLInterface.CLTask() { // from class: in.juspay.hyperupi.commonLibrary.v18.CL18$registerUPILiteOnboarding$1$1
            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public boolean getRunOnMainThread() {
                return CLInterface.CLTask.DefaultImpls.getRunOnMainThread(this);
            }

            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public final String runOnInit() {
                CL18 cl19 = this.this$0;
                CLServices cLInstance = cl19.getCLInstance();
                String str6 = str;
                final String str7 = str2;
                final String str8 = str3;
                final String str9 = str4;
                final String str10 = str5;
                final CL18 cl110 = this.this$0;
                return CL18.performAction$default(cl19, cLInstance, str6, null, new Function1<CLServices, String>() { // from class: in.juspay.hyperupi.commonLibrary.v18.CL18$registerUPILiteOnboarding$1$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final String invoke(@NotNull CLServices cLServices) {
                        cLServices.getClass();
                        boolean zRegisterUPILiteOnboarding = cLServices.registerUPILiteOnboarding(str7, str8, str9, str10);
                        cl110.bridgeComponents.getTrackerInterface().trackAction("system", "debug", Labels.System.CL_INTERFACE, "LITE_ONBOARDING", Boolean.valueOf(zRegisterUPILiteOnboarding));
                        return String.valueOf(zRegisterUPILiteOnboarding);
                    }
                }, 2, null);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerUPILiteState$lambda$10(final CL18 cl18, final String str, final String str2, final String str3, final String str4, final String str5) {
        cl18.getClass();
        CLInterface.handleInit$default(cl18, false, new CLInterface.CLTask() { // from class: in.juspay.hyperupi.commonLibrary.v18.CL18$registerUPILiteState$1$1
            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public boolean getRunOnMainThread() {
                return CLInterface.CLTask.DefaultImpls.getRunOnMainThread(this);
            }

            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public final String runOnInit() {
                CL18 cl19 = this.this$0;
                CLServices cLInstance = cl19.getCLInstance();
                String str6 = str;
                final String str7 = str2;
                final String str8 = str3;
                final String str9 = str4;
                final String str10 = str5;
                final CL18 cl110 = this.this$0;
                return CL18.performAction$default(cl19, cLInstance, str6, null, new Function1<CLServices, String>() { // from class: in.juspay.hyperupi.commonLibrary.v18.CL18$registerUPILiteState$1$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final String invoke(@NotNull CLServices cLServices) {
                        cLServices.getClass();
                        boolean zRegisterUPILiteState = cLServices.registerUPILiteState(str7, str8, str9, str10);
                        cl110.bridgeComponents.getTrackerInterface().trackAction("system", "debug", Labels.System.CL_INTERFACE, "LITE_STATE", Boolean.valueOf(zRegisterUPILiteState));
                        return String.valueOf(zRegisterUPILiteState);
                    }
                }, 2, null);
            }
        }, 1, null);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void unBindDevice$lambda$8(final CL18 cl18, final String str, final String str2, final String str3, final String str4) {
        cl18.getClass();
        CLInterface.handleInit$default(cl18, false, new CLInterface.CLTask() { // from class: in.juspay.hyperupi.commonLibrary.v18.CL18$unBindDevice$1$1
            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public boolean getRunOnMainThread() {
                return CLInterface.CLTask.DefaultImpls.getRunOnMainThread(this);
            }

            @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface.CLTask
            public final String runOnInit() {
                CL18 cl19 = this.this$0;
                CLServices cLInstance = cl19.getCLInstance();
                String str5 = str;
                final String str6 = str2;
                final String str7 = str3;
                final String str8 = str4;
                final CL18 cl110 = this.this$0;
                return CL18.performAction$default(cl19, cLInstance, str5, null, new Function1<CLServices, String>() { // from class: in.juspay.hyperupi.commonLibrary.v18.CL18$unBindDevice$1$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final String invoke(@NotNull CLServices cLServices) {
                        cLServices.getClass();
                        boolean zUnBindDevice = cLServices.unBindDevice(str6, str7, str8);
                        cl110.bridgeComponents.getTrackerInterface().trackAction("system", "debug", Labels.System.CL_INTERFACE, "UPI_LITE_BOUND", Boolean.valueOf(zUnBindDevice));
                        return String.valueOf(zUnBindDevice);
                    }
                }, 2, null);
            }
        }, 1, null);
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
    @NotNull
    public String getCLVersion() {
        return "1.8";
    }

    @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface
    public void getChallenge(String type, String deviceId, String callback) {
        ExecutorManager.runOnBackgroundThread(new c(this, callback, type, deviceId, 16));
    }

    @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface
    public void getCredentials(String keyCode, String listKeyPayload, String credAllowed, String configuration, String salt, String payInfo, String trust, String languagePref, final String callback) {
        final Handler handler = new Handler();
        ExecutorManager.runOnMainThread(new r0(this, callback, keyCode, listKeyPayload, credAllowed, configuration, salt, payInfo, trust, languagePref, new CLRemoteResultReceiver(new ResultReceiver(handler) { // from class: in.juspay.hyperupi.commonLibrary.v18.CL18$getCredentials$remoteResultReceiver$1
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
                    CL18 cl18 = this.this$0;
                    String str2 = callback;
                    String string = JSONObjectInstrumentation.toString(jSONObject);
                    string.getClass();
                    String callbackStringWithResult = cl18.getCallbackStringWithResult(str2, string);
                    if (callbackStringWithResult == null || (jsCallback = this.this$0.bridgeComponents.getJsCallback()) == null) {
                        return;
                    }
                    jsCallback.addJsToWebView(callbackStringWithResult);
                }
            }
        })));
    }

    @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface
    public void getUPILiteBalance(String mobileNumber, String deviceId, String accountReferenceId, String callback) {
        ExecutorManager.runOnBackgroundThread(new b(this, callback, mobileNumber, deviceId, accountReferenceId, 0));
    }

    @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface
    public void getVersionFromCL(@NotNull String callback) {
        JsCallback jsCallback;
        callback.getClass();
        String callbackStringWithResult = getCallbackStringWithResult(callback, "1.8");
        if (callbackStringWithResult == null || (jsCallback = this.bridgeComponents.getJsCallback()) == null) {
            return;
        }
        jsCallback.addJsToWebView(callbackStringWithResult);
    }

    @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface
    public void handleInit(boolean triggerCallback, @NotNull CLInterface.CLTask clTask) {
        clTask.getClass();
        try {
            CLServices.initService(getContext(), new AnonymousClass1(triggerCallback, clTask));
        } catch (Exception e2) {
            this.bridgeComponents.getTrackerInterface().trackAction("system", "debug", Labels.System.CL_INTERFACE, "SERVICE_INITIATED", "true");
            LogInstrumentation.e("NPCICL", "handleInit Exception", e2);
            if (!"Service already initiated".equals(e2.getMessage())) {
                LogInstrumentation.e("NPCICL", "intialiseNPCICL", e2);
                executeAndSendCLCallback(clTask, triggerCallback, false);
            } else {
                if (isServiceConnected && getCLInstance() != null) {
                    executeAndSendCLCallback(clTask, triggerCallback, true);
                    return;
                }
                clTaskQueue.add(clTask);
                final w1 w1Var = new w1(this, clTask, triggerCallback, 3);
                new Timer().schedule(new TimerTask() { // from class: in.juspay.hyperupi.commonLibrary.v18.CL18.handleInit.2
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        w1Var.run();
                    }
                }, 10000L);
            }
        }
    }

    @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface
    public void isUpiLiteBound(String mobileNumber, String deviceId, String accountReferenceId, String callback) {
        ExecutorManager.runOnBackgroundThread(new b(this, callback, mobileNumber, deviceId, accountReferenceId, 1));
    }

    @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface
    public void isUpiLiteSupported(String callback) {
        ExecutorManager.runOnBackgroundThread(new d(22, this, callback));
    }

    @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface
    public void registerApp(String appName, String mobileNumber, String deviceId, String hmac, String callback) {
        ExecutorManager.runOnBackgroundThread(new a(this, callback, appName, mobileNumber, deviceId, hmac, 0));
    }

    @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface
    public void registerUPILiteOnboarding(String mobileNumber, String deviceId, String accountReferenceId, String xmlPayload, String callback) {
        ExecutorManager.runOnBackgroundThread(new a(this, callback, mobileNumber, deviceId, accountReferenceId, xmlPayload, 1));
    }

    @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface
    public void registerUPILiteState(String mobileNumber, String deviceId, String accountReferenceId, String riskParams, String callback) {
        ExecutorManager.runOnBackgroundThread(new a(this, callback, mobileNumber, deviceId, accountReferenceId, riskParams, 2));
    }

    @Override // in.juspay.hyperupi.commonLibraryUtils.CLInterface
    public void unBindDevice(String mobileNumber, String deviceId, String accountReferenceId, String callback) {
        ExecutorManager.runOnBackgroundThread(new b(this, callback, mobileNumber, deviceId, accountReferenceId, 2));
    }
}
