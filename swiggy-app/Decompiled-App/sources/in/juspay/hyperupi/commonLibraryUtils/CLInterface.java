package in.juspay.hyperupi.commonLibraryUtils;

import android.content.Context;
import android.util.Base64;
import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Constants;
import com.payu.threedsbase.constants.APIConstants;
import defpackage.w;
import in.juspay.hyper.constants.Labels;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hyper.constants.LogSubCategory;
import in.juspay.hyper.core.BridgeComponents;
import in.juspay.hyper.core.ExecutorManager;
import in.juspay.hyper.core.JsCallback;
import in.juspay.hyper.core.TrackerInterface;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.Security;
import java.util.Collection;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.x;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b5\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001:\u0001bB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u001e\u001a\u00020\u001fJ$\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010#\u001a\u0004\u0018\u00010!2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0006J\u0010\u0010$\u001a\u00020\u00062\b\u0010%\u001a\u0004\u0018\u00010\u0006J\u001e\u0010&\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\u000eJ\u001a\u0010+\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020\u00062\b\u0010-\u001a\u0004\u0018\u00010\u0006H\u0002J\u0006\u0010.\u001a\u00020\u001fJ\u0006\u0010/\u001a\u00020\u0006J\u001c\u00100\u001a\u0004\u0018\u00010\u00062\b\u00101\u001a\u0004\u0018\u00010\u00062\b\u00102\u001a\u0004\u0018\u00010\u0006J0\u00103\u001a\u00020\u001f2\b\u00104\u001a\u0004\u0018\u00010\u00062\b\u00105\u001a\u0004\u0018\u00010\u00062\b\u00106\u001a\u0004\u0018\u00010\u00062\b\u0010-\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u00107\u001a\u00020\u0006H\u0016J\u0012\u00108\u001a\u0004\u0018\u00010\u00062\b\u0010-\u001a\u0004\u0018\u00010\u0006J\u001a\u00109\u001a\u0004\u0018\u00010\u00062\b\u0010-\u001a\u0004\u0018\u00010\u00062\u0006\u0010:\u001a\u00020\u0006J&\u0010;\u001a\u00020\u001f2\b\u0010<\u001a\u0004\u0018\u00010\u00062\b\u00105\u001a\u0004\u0018\u00010\u00062\b\u0010-\u001a\u0004\u0018\u00010\u0006H\u0016Jb\u0010=\u001a\u00020\u001f2\b\u0010>\u001a\u0004\u0018\u00010\u00062\b\u0010?\u001a\u0004\u0018\u00010\u00062\b\u0010@\u001a\u0004\u0018\u00010\u00062\b\u0010A\u001a\u0004\u0018\u00010\u00062\b\u0010B\u001a\u0004\u0018\u00010\u00062\b\u0010C\u001a\u0004\u0018\u00010\u00062\b\u00101\u001a\u0004\u0018\u00010\u00062\b\u0010D\u001a\u0004\u0018\u00010\u00062\b\u0010-\u001a\u0004\u0018\u00010\u0006H\u0016J0\u0010E\u001a\u00020\u001f2\b\u00104\u001a\u0004\u0018\u00010\u00062\b\u00105\u001a\u0004\u0018\u00010\u00062\b\u00106\u001a\u0004\u0018\u00010\u00062\b\u0010-\u001a\u0004\u0018\u00010\u0006H\u0016J\u0010\u0010F\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020\u0006H\u0016J\u001a\u0010G\u001a\u00020\u001f2\b\b\u0002\u0010)\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020(H&J0\u0010H\u001a\u00020\u001f2\b\u00104\u001a\u0004\u0018\u00010\u00062\b\u00105\u001a\u0004\u0018\u00010\u00062\b\u00106\u001a\u0004\u0018\u00010\u00062\b\u0010-\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010I\u001a\u00020\u001f2\b\u0010-\u001a\u0004\u0018\u00010\u0006H\u0016J0\u0010J\u001a\u00020\u001f2\b\u00104\u001a\u0004\u0018\u00010\u00062\b\u00105\u001a\u0004\u0018\u00010\u00062\b\u00106\u001a\u0004\u0018\u00010\u00062\b\u0010-\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010K\u001a\u00020\u001f2\b\u0010-\u001a\u0004\u0018\u00010\u0006H\u0016J0\u0010L\u001a\u0004\u0018\u00010\u00062\b\u0010M\u001a\u0004\u0018\u00010\u00062\b\u0010N\u001a\u0004\u0018\u00010\u00062\b\u00102\u001a\u0004\u0018\u00010\u00062\b\u00105\u001a\u0004\u0018\u00010\u0006J:\u0010O\u001a\u00020\u001f2\b\u0010P\u001a\u0004\u0018\u00010\u00062\b\u00104\u001a\u0004\u0018\u00010\u00062\b\u00105\u001a\u0004\u0018\u00010\u00062\b\u0010Q\u001a\u0004\u0018\u00010\u00062\b\u0010-\u001a\u0004\u0018\u00010\u0006H\u0016J:\u0010R\u001a\u00020\u001f2\b\u00104\u001a\u0004\u0018\u00010\u00062\b\u00105\u001a\u0004\u0018\u00010\u00062\b\u00106\u001a\u0004\u0018\u00010\u00062\b\u0010S\u001a\u0004\u0018\u00010\u00062\b\u0010-\u001a\u0004\u0018\u00010\u0006H\u0016J:\u0010T\u001a\u00020\u001f2\b\u00104\u001a\u0004\u0018\u00010\u00062\b\u00105\u001a\u0004\u0018\u00010\u00062\b\u00106\u001a\u0004\u0018\u00010\u00062\b\u0010U\u001a\u0004\u0018\u00010\u00062\b\u0010-\u001a\u0004\u0018\u00010\u0006H\u0016J:\u0010V\u001a\u00020\u001f2\b\u00104\u001a\u0004\u0018\u00010\u00062\b\u00105\u001a\u0004\u0018\u00010\u00062\b\u00106\u001a\u0004\u0018\u00010\u00062\b\u0010S\u001a\u0004\u0018\u00010\u00062\b\u0010-\u001a\u0004\u0018\u00010\u0006H\u0016J:\u0010W\u001a\u00020\u001f2\b\u00104\u001a\u0004\u0018\u00010\u00062\b\u00105\u001a\u0004\u0018\u00010\u00062\b\u00106\u001a\u0004\u0018\u00010\u00062\b\u0010U\u001a\u0004\u0018\u00010\u00062\b\u0010-\u001a\u0004\u0018\u00010\u0006H\u0016J:\u0010X\u001a\u00020\u001f2\b\u00104\u001a\u0004\u0018\u00010\u00062\b\u00105\u001a\u0004\u0018\u00010\u00062\b\u0010P\u001a\u0004\u0018\u00010\u00062\b\u0010Y\u001a\u0004\u0018\u00010\u00062\b\u0010-\u001a\u0004\u0018\u00010\u0006H\u0016J \u0010Z\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\u000eH\u0002J\u0018\u0010[\u001a\u00020!2\u0006\u0010\\\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u0006J\u000e\u0010]\u001a\u00020^2\u0006\u0010\"\u001a\u00020\u0001J0\u0010_\u001a\u00020\u001f2\b\u00104\u001a\u0004\u0018\u00010\u00062\b\u00105\u001a\u0004\u0018\u00010\u00062\b\u00106\u001a\u0004\u0018\u00010\u00062\b\u0010-\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010`\u001a\u0004\u0018\u00010\u00012\b\u0010a\u001a\u0004\u0018\u00010\u0001R\u0014\u0010\u0005\u001a\u00020\u0006X\u0084D¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\nX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0006X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\b\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0006X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\b\"\u0004\b\u001d\u0010\u0016¨\u0006c"}, d2 = {"Lin/juspay/hyperupi/commonLibraryUtils/CLInterface;", "", "bridgeComponents", "Lin/juspay/hyper/core/BridgeComponents;", "(Lin/juspay/hyper/core/BridgeComponents;)V", "LOG_TAG", "", "getLOG_TAG", "()Ljava/lang/String;", LogCategory.CONTEXT, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "lock", "", "getLock", "()Z", "setLock", "(Z)V", "message", "getMessage", "setMessage", "(Ljava/lang/String;)V", "position", "", "provider", "Ljava/security/Provider;", "random", "getRandom", "setRandom", "addProviderBack", "", "aesEncrypt", "", "array", "array2", "decodeNPCIXmlKeys", "nPCIXmlKeys", "executeAndSendCLCallback", "clTask", "Lin/juspay/hyperupi/commonLibraryUtils/CLInterface$CLTask;", "triggerCallback", "isSuccess", "fallbackResponse", "fnName", "callback", "findAndRemoveProvider", "generateRandom", "generateTrustCred", CLConstants.INPUT_TRUST, CLConstants.SHARED_PREFERENCE_ITEM_TOKEN, "getBalance", "mobileNumber", CLConstants.SALT_FIELD_DEVICE_ID, "accountReferenceId", "getCLVersion", "getCallbackString", "getCallbackStringWithResult", APIConstants.PAYMENT_API_RESULT, "getChallenge", "type", "getCredentials", CLConstants.INPUT_CODE, "listKeyPayload", "credAllowed", CLConstants.INPUT_CONFIGURATION, CLConstants.INPUT_SALT, CLConstants.INPUT_PAY_INFO, CLConstants.INPUT_LANGUAGE_PREFERENCE, "getUPILiteBalance", "getVersionFromCL", "handleInit", "isBound", "isDeviceSupported", "isUpiLiteBound", "isUpiLiteSupported", "populateHMAC", "appId", Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE, "registerApp", AnalyticsAttribute.APP_NAME_ATTRIBUTE, "hmac", "registerState", "riskParams", "registerUPILiteOnboarding", "xmlPayload", "registerUPILiteState", "registerVaultOnboarding", "removeBioAuthData", "bioAuthRef", "sendCLCallback", "sha256", "paramString", "toJSONArray", "Lorg/json/JSONArray;", "unBindDevice", "wrap", "o", "CLTask", "hyper-upi-cl-utils_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class CLInterface {

    @NotNull
    private final String LOG_TAG;

    @NotNull
    private final BridgeComponents bridgeComponents;

    @NotNull
    private final Context context;
    private boolean lock;

    @NotNull
    private String message;
    private int position;
    private Provider provider;
    private String random;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lin/juspay/hyperupi/commonLibraryUtils/CLInterface$CLTask;", "", "runOnMainThread", "", "getRunOnMainThread", "()Z", "runOnInit", "", "hyper-upi-cl-utils_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public interface CLTask {

        @Metadata(k = 3, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class DefaultImpls {
            public static boolean getRunOnMainThread(@NotNull CLTask cLTask) {
                return false;
            }
        }

        boolean getRunOnMainThread();

        String runOnInit();
    }

    public CLInterface(@NotNull BridgeComponents bridgeComponents) {
        bridgeComponents.getClass();
        this.bridgeComponents = bridgeComponents;
        this.context = bridgeComponents.getContext();
        this.lock = true;
        this.position = -1;
        this.LOG_TAG = "CL";
        this.message = "METHOD_NOT_FOUND";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void executeAndSendCLCallback$lambda$1(CLInterface cLInterface, CLTask cLTask, boolean z, boolean z2) {
        cLInterface.getClass();
        cLTask.getClass();
        cLInterface.sendCLCallback(cLTask, z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void executeAndSendCLCallback$lambda$2(CLInterface cLInterface, CLTask cLTask, boolean z, boolean z2) {
        cLInterface.getClass();
        cLTask.getClass();
        cLInterface.sendCLCallback(cLTask, z, z2);
    }

    private final void fallbackResponse(String fnName, String callback) {
        JsCallback jsCallback;
        TrackerInterface trackerInterface = this.bridgeComponents.getTrackerInterface();
        String str = this.LOG_TAG;
        StringBuilder sbZ = l.z(fnName, ComposeSessionReplayConstants.Formats.COLON_SPACE);
        sbZ.append(this.message);
        trackerInterface.trackAction(str, LogCategory.API_CALL, LogSubCategory.ApiCall.SDK, Labels.System.CL_INTERFACE, sbZ.toString());
        String callbackStringWithResult = getCallbackStringWithResult(callback, this.message);
        if (callbackStringWithResult == null || (jsCallback = this.bridgeComponents.getJsCallback()) == null) {
            return;
        }
        jsCallback.addJsToWebView(callbackStringWithResult);
    }

    public static /* synthetic */ void handleInit$default(CLInterface cLInterface, boolean z, CLTask cLTask, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: handleInit");
            return;
        }
        if ((i2 & 1) != 0) {
            z = true;
        }
        cLInterface.handleInit(z, cLTask);
    }

    private final void sendCLCallback(CLTask clTask, boolean triggerCallback, boolean isSuccess) {
        JsCallback jsCallback;
        String strRunOnInit = clTask.runOnInit();
        addProviderBack();
        if ((!triggerCallback && isSuccess) || strRunOnInit == null || (jsCallback = this.bridgeComponents.getJsCallback()) == null) {
            return;
        }
        jsCallback.addJsToWebView(strRunOnInit);
    }

    public final void addProviderBack() {
        Provider provider;
        int i2 = this.position;
        if (i2 == -1 || (provider = this.provider) == null) {
            return;
        }
        Security.insertProviderAt(provider, i2);
    }

    @NotNull
    public final byte[] aesEncrypt(byte[] array, byte[] array2, String random) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(array2, CLConstants.AES_KEY_VAULT_KEY);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(Base64.decode(random, 2));
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, secretKeySpec, ivParameterSpec);
        byte[] bArrDoFinal = cipher.doFinal(array);
        bArrDoFinal.getClass();
        return bArrDoFinal;
    }

    @NotNull
    public final String decodeNPCIXmlKeys(String nPCIXmlKeys) {
        byte[] bArrDecode = Base64.decode(nPCIXmlKeys, 2);
        bArrDecode.getClass();
        return new String(bArrDecode, Charsets.UTF_8);
    }

    public final void executeAndSendCLCallback(@NotNull final CLTask clTask, final boolean triggerCallback, final boolean isSuccess) {
        clTask.getClass();
        if (clTask.getRunOnMainThread()) {
            final int i2 = 0;
            ExecutorManager.runOnMainThread(new Runnable(this) { // from class: in.juspay.hyperupi.commonLibraryUtils.a
                public final /* synthetic */ CLInterface b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i3 = i2;
                    boolean z = isSuccess;
                    boolean z2 = triggerCallback;
                    CLInterface.CLTask cLTask = clTask;
                    CLInterface cLInterface = this.b;
                    switch (i3) {
                        case 0:
                            CLInterface.executeAndSendCLCallback$lambda$1(cLInterface, cLTask, z2, z);
                            break;
                        default:
                            CLInterface.executeAndSendCLCallback$lambda$2(cLInterface, cLTask, z2, z);
                            break;
                    }
                }
            });
        } else {
            final int i3 = 1;
            ExecutorManager.runOnBackgroundThread(new Runnable(this) { // from class: in.juspay.hyperupi.commonLibraryUtils.a
                public final /* synthetic */ CLInterface b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i4 = i3;
                    boolean z = isSuccess;
                    boolean z2 = triggerCallback;
                    CLInterface.CLTask cLTask = clTask;
                    CLInterface cLInterface = this.b;
                    switch (i4) {
                        case 0:
                            CLInterface.executeAndSendCLCallback$lambda$1(cLInterface, cLTask, z2, z);
                            break;
                        default:
                            CLInterface.executeAndSendCLCallback$lambda$2(cLInterface, cLTask, z2, z);
                            break;
                    }
                }
            });
        }
    }

    public final void findAndRemoveProvider() {
        if (this.provider == null) {
            Provider[] providers = Security.getProviders();
            providers.getClass();
            int length = providers.length;
            for (int i2 = 0; i2 < length; i2++) {
                if (Intrinsics.e(providers[i2].getName(), "SC")) {
                    this.position = i2;
                    break;
                }
            }
        }
        if (this.position != -1) {
            this.provider = Security.getProvider("SC");
            Security.removeProvider("SC");
        }
    }

    @NotNull
    public final String generateRandom() {
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        String strEncodeToString = Base64.encodeToString(bArr, 2);
        this.random = strEncodeToString;
        strEncodeToString.getClass();
        return strEncodeToString;
    }

    public final String generateTrustCred(String trust, String token) {
        try {
            byte[] bArrDecode = Base64.decode(token, 2);
            if (trust == null) {
                trust = "null";
            }
            return Base64.encodeToString(aesEncrypt(sha256(trust, this.random), bArrDecode, this.random), 2);
        } catch (Exception e2) {
            this.bridgeComponents.getTrackerInterface().trackAndLogException(this.LOG_TAG, LogCategory.API_CALL, LogSubCategory.ApiCall.SDK, Labels.System.CL_INTERFACE, "Exception in generateTrustCred", e2);
            return null;
        }
    }

    public void getBalance(String mobileNumber, String deviceId, String accountReferenceId, String callback) {
        fallbackResponse("getBalance", callback);
    }

    @NotNull
    public String getCLVersion() {
        fallbackResponse("getCLVersion", null);
        return this.message;
    }

    public final String getCallbackString(String callback) {
        if (callback != null) {
            return w.D("window.callUICallback(\"", callback, "\")");
        }
        return null;
    }

    public final String getCallbackStringWithResult(String callback, @NotNull String result) {
        result.getClass();
        if (callback == null) {
            return null;
        }
        byte[] bytes = result.getBytes(Charsets.UTF_8);
        bytes.getClass();
        return l.q("window.callUICallback(\"", callback, "\", \"", Base64.encodeToString(bytes, 2), "\");");
    }

    public void getChallenge(String type, String deviceId, String callback) {
        fallbackResponse("getChallenge", callback);
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    public void getCredentials(String keyCode, String listKeyPayload, String credAllowed, String configuration, String salt, String payInfo, String trust, String languagePref, String callback) {
        fallbackResponse("getCredentials", callback);
    }

    @NotNull
    public final String getLOG_TAG() {
        return this.LOG_TAG;
    }

    public final boolean getLock() {
        return this.lock;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public final String getRandom() {
        return this.random;
    }

    public void getUPILiteBalance(String mobileNumber, String deviceId, String accountReferenceId, String callback) {
        fallbackResponse("getUPILiteBalance", callback);
    }

    public void getVersionFromCL(@NotNull String callback) {
        callback.getClass();
        fallbackResponse("getVersionFromCL", callback);
    }

    public abstract void handleInit(boolean triggerCallback, @NotNull CLTask clTask);

    public void isBound(String mobileNumber, String deviceId, String accountReferenceId, String callback) {
        fallbackResponse("isBound", callback);
    }

    public void isDeviceSupported(String callback) {
        fallbackResponse("isDeviceSupported", callback);
    }

    public void isUpiLiteBound(String mobileNumber, String deviceId, String accountReferenceId, String callback) {
        fallbackResponse("isUpiLiteBound", callback);
    }

    public void isUpiLiteSupported(String callback) {
        fallbackResponse("isUpiLiteSupported", callback);
    }

    public final String populateHMAC(String appId, String mobile, String token, String deviceId) {
        try {
            return Base64.encodeToString(aesEncrypt(sha256(appId + '|' + mobile + '|' + deviceId, this.random), Base64.decode(token, 2), this.random), 2);
        } catch (Exception e2) {
            this.bridgeComponents.getTrackerInterface().trackAndLogException(this.LOG_TAG, LogCategory.API_CALL, LogSubCategory.ApiCall.SDK, Labels.System.CL_INTERFACE, "Exception in populateHMAC", e2);
            return null;
        }
    }

    public void registerApp(String appName, String mobileNumber, String deviceId, String hmac, String callback) {
        fallbackResponse("registerApp", callback);
    }

    public void registerState(String mobileNumber, String deviceId, String accountReferenceId, String riskParams, String callback) {
        fallbackResponse("registerState", callback);
    }

    public void registerUPILiteOnboarding(String mobileNumber, String deviceId, String accountReferenceId, String xmlPayload, String callback) {
        fallbackResponse("registerUPILiteOnboarding", callback);
    }

    public void registerUPILiteState(String mobileNumber, String deviceId, String accountReferenceId, String riskParams, String callback) {
        fallbackResponse("registerUPILiteState", callback);
    }

    public void registerVaultOnboarding(String mobileNumber, String deviceId, String accountReferenceId, String xmlPayload, String callback) {
        fallbackResponse("registerVaultOnboarding", callback);
    }

    public void removeBioAuthData(String mobileNumber, String deviceId, String appName, String bioAuthRef, String callback) {
        fallbackResponse("removeBioAuthData", callback);
    }

    public final void setLock(boolean z) {
        this.lock = z;
    }

    public final void setMessage(@NotNull String str) {
        str.getClass();
        this.message = str;
    }

    public final void setRandom(String str) {
        this.random = str;
    }

    @NotNull
    public final byte[] sha256(@NotNull String paramString, String random) throws Exception {
        paramString.getClass();
        byte[] bArrDecode = Base64.decode(random, 2);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.update(bArrDecode);
        Charset charset = StandardCharsets.UTF_8;
        charset.getClass();
        byte[] bytes = paramString.getBytes(charset);
        bytes.getClass();
        byte[] bArrDigest = messageDigest.digest(bytes);
        bArrDigest.getClass();
        return bArrDigest;
    }

    @NotNull
    public final JSONArray toJSONArray(@NotNull Object array) throws JSONException {
        array.getClass();
        JSONArray jSONArray = new JSONArray();
        if (!array.getClass().isArray()) {
            throw new JSONException("Not a primitive array: " + array.getClass());
        }
        int length = Array.getLength(array);
        for (int i2 = 0; i2 < length; i2++) {
            jSONArray.put(wrap(Array.get(array, i2)));
        }
        return jSONArray;
    }

    public void unBindDevice(String mobileNumber, String deviceId, String accountReferenceId, String callback) {
        fallbackResponse("unBindDevice", callback);
    }

    public final Object wrap(Object o) {
        Package r0;
        String name;
        if (o == null) {
            return JSONObject.NULL;
        }
        if ((o instanceof JSONArray) || (o instanceof JSONObject) || o.equals(JSONObject.NULL)) {
            return o;
        }
        try {
            if (o instanceof Collection) {
                return new JSONArray((Collection) o);
            }
            if (o.getClass().isArray()) {
                return toJSONArray(o);
            }
            if (o instanceof Map) {
                return new JSONObject((Map) o);
            }
            if ((o instanceof Boolean) || (o instanceof Byte) || (o instanceof Character) || (o instanceof Double) || (o instanceof Float) || (o instanceof Integer) || (o instanceof Long) || (o instanceof Short) || (o instanceof String)) {
                return o;
            }
            if (o.getClass().getPackage() == null || (r0 = o.getClass().getPackage()) == null || (name = r0.getName()) == null || !x.x(name, "java.", false)) {
                return null;
            }
            return o.toString();
        } catch (Exception e2) {
            this.bridgeComponents.getTrackerInterface().trackAndLogException(this.LOG_TAG, LogCategory.API_CALL, LogSubCategory.ApiCall.SDK, Labels.System.CL_INTERFACE, "Exception in wrap", e2);
            return null;
        }
    }
}
