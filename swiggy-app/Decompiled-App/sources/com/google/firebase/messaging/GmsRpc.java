package com.google.firebase.messaging;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.installations.InstallationTokenResult;
import com.google.firebase.platforminfo.UserAgentPublisher;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
@Instrumented
class GmsRpc {
    static final String CMD_RST = "RST";
    static final String CMD_RST_FULL = "RST_FULL";
    static final String CMD_SYNC = "SYNC";
    static final String ERROR_INSTANCE_ID_RESET = "INSTANCE_ID_RESET";
    static final String ERROR_INTERNAL_SERVER_ERROR = "INTERNAL_SERVER_ERROR";
    static final String ERROR_INTERNAL_SERVER_ERROR_ALT = "InternalServerError";
    static final String ERROR_SERVICE_NOT_AVAILABLE = "SERVICE_NOT_AVAILABLE";
    private static final String EXTRA_DELETE = "delete";
    private static final String EXTRA_ERROR = "error";
    private static final String EXTRA_IID_OPERATION = "iid-operation";
    private static final String EXTRA_REGISTRATION_ID = "registration_id";
    private static final String EXTRA_SCOPE = "scope";
    private static final String EXTRA_SENDER = "sender";
    private static final String EXTRA_SUBTYPE = "subtype";
    private static final String EXTRA_TOPIC = "gcm.topic";
    private static final String EXTRA_UNREGISTERED = "unregistered";
    static final String FIREBASE_IID_HEARTBEAT_TAG = "fire-iid";
    private static final String PARAM_APP_VER_CODE = "app_ver";
    private static final String PARAM_APP_VER_NAME = "app_ver_name";
    private static final String PARAM_CLIENT_VER = "cliv";
    private static final String PARAM_FIREBASE_APP_NAME_HASH = "firebase-app-name-hash";
    private static final String PARAM_FIS_AUTH_TOKEN = "Goog-Firebase-Installations-Auth";
    private static final String PARAM_GMP_APP_ID = "gmp_app_id";
    private static final String PARAM_GMS_VER = "gmsv";
    private static final String PARAM_HEARTBEAT_CODE = "Firebase-Client-Log-Type";
    private static final String PARAM_INSTANCE_ID = "appid";
    private static final String PARAM_OS_VER = "osv";
    private static final String PARAM_USER_AGENT = "Firebase-Client";
    private static final String SCOPE_ALL = "*";
    static final String TAG = "FirebaseMessaging";
    private static final String TOPIC_PREFIX = "/topics/";

    /* JADX INFO: renamed from: app, reason: collision with root package name */
    private final FirebaseApp f23223app;
    private final FirebaseInstallationsApi firebaseInstallations;
    private final Provider<HeartBeatInfo> heartbeatInfo;
    private final Metadata metadata;
    private final com.google.android.gms.cloudmessaging.a rpc;
    private final Provider<UserAgentPublisher> userAgentPublisher;

    public GmsRpc(FirebaseApp firebaseApp, Metadata metadata, Provider<UserAgentPublisher> provider, Provider<HeartBeatInfo> provider2, FirebaseInstallationsApi firebaseInstallationsApi) {
        this(firebaseApp, metadata, new com.google.android.gms.cloudmessaging.a(firebaseApp.getApplicationContext()), provider, provider2, firebaseInstallationsApi);
    }

    private static String base64UrlSafe(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    private Task<String> extractResponseWhenComplete(Task<Bundle> task) {
        return task.i(new androidx.arch.core.executor.a(1), new o(this, 0));
    }

    private String getHashedFirebaseAppName() {
        try {
            return base64UrlSafe(MessageDigest.getInstance("SHA-1").digest(this.f23223app.getName().getBytes()));
        } catch (NoSuchAlgorithmException unused) {
            return "[HASH-ERROR]";
        }
    }

    private String handleResponse(Bundle bundle) throws IOException {
        if (bundle == null) {
            kotlinx.io.a.B(ERROR_SERVICE_NOT_AVAILABLE);
            return null;
        }
        String string = bundle.getString(EXTRA_REGISTRATION_ID);
        if (string != null) {
            return string;
        }
        String string2 = bundle.getString(EXTRA_UNREGISTERED);
        if (string2 != null) {
            return string2;
        }
        String string3 = bundle.getString("error");
        if (CMD_RST.equals(string3)) {
            kotlinx.io.a.B(ERROR_INSTANCE_ID_RESET);
            return null;
        }
        if (string3 != null) {
            kotlinx.io.a.B(string3);
            return null;
        }
        LogInstrumentation.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
        kotlinx.io.a.B(ERROR_SERVICE_NOT_AVAILABLE);
        return null;
    }

    public static boolean isErrorMessageForRetryableError(String str) {
        return ERROR_SERVICE_NOT_AVAILABLE.equals(str) || ERROR_INTERNAL_SERVER_ERROR.equals(str) || ERROR_INTERNAL_SERVER_ERROR_ALT.equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$extractResponseWhenComplete$0(Task task) throws Exception {
        return handleResponse((Bundle) task.o());
    }

    private void setDefaultAttributesToBundle(String str, String str2, Bundle bundle) throws ExecutionException, InterruptedException {
        HeartBeatInfo.HeartBeat heartBeatCode;
        bundle.putString("scope", str2);
        bundle.putString(EXTRA_SENDER, str);
        bundle.putString("subtype", str);
        bundle.putString(PARAM_GMP_APP_ID, this.f23223app.getOptions().getApplicationId());
        bundle.putString(PARAM_GMS_VER, Integer.toString(this.metadata.getGmsVersionCode()));
        bundle.putString(PARAM_OS_VER, Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString(PARAM_APP_VER_CODE, this.metadata.getAppVersionCode());
        bundle.putString(PARAM_APP_VER_NAME, this.metadata.getAppVersionName());
        bundle.putString(PARAM_FIREBASE_APP_NAME_HASH, getHashedFirebaseAppName());
        try {
            String token = ((InstallationTokenResult) com.bumptech.glide.d.v(this.firebaseInstallations.getToken(false))).getToken();
            if (TextUtils.isEmpty(token)) {
                LogInstrumentation.w("FirebaseMessaging", "FIS auth token is empty");
            } else {
                bundle.putString(PARAM_FIS_AUTH_TOKEN, token);
            }
        } catch (InterruptedException e2) {
            e = e2;
            LogInstrumentation.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        } catch (ExecutionException e3) {
            e = e3;
            LogInstrumentation.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) com.bumptech.glide.d.v(this.firebaseInstallations.getId()));
        bundle.putString(PARAM_CLIENT_VER, "fcm-24.0.0");
        HeartBeatInfo heartBeatInfo = this.heartbeatInfo.get();
        UserAgentPublisher userAgentPublisher = this.userAgentPublisher.get();
        if (heartBeatInfo == null || userAgentPublisher == null || (heartBeatCode = heartBeatInfo.getHeartBeatCode(FIREBASE_IID_HEARTBEAT_TAG)) == HeartBeatInfo.HeartBeat.NONE) {
            return;
        }
        bundle.putString(PARAM_HEARTBEAT_CODE, Integer.toString(heartBeatCode.getCode()));
        bundle.putString(PARAM_USER_AGENT, userAgentPublisher.getUserAgent());
    }

    private Task<Bundle> startRpc(String str, String str2, Bundle bundle) {
        int i2;
        try {
            setDefaultAttributesToBundle(str, str2, bundle);
            com.google.android.gms.cloudmessaging.a aVar = this.rpc;
            com.google.android.gms.cloudmessaging.f fVar = com.google.android.gms.cloudmessaging.f.f20539c;
            com.google.android.gms.cloudmessaging.m mVar = aVar.f20530c;
            if (mVar.a() < 12000000) {
                return mVar.b() != 0 ? aVar.a(bundle).l(fVar, new com.airbnb.lottie.network.f(9, aVar, bundle)) : com.bumptech.glide.d.I(new IOException("MISSING_INSTANCEID_SERVICE"));
            }
            com.google.android.gms.cloudmessaging.l lVarI = com.google.android.gms.cloudmessaging.l.i(aVar.b);
            synchronized (lVarI) {
                i2 = lVarI.b;
                lVarI.b = i2 + 1;
            }
            return lVarI.j(new com.google.android.gms.cloudmessaging.k(i2, 1, bundle, 1)).i(fVar, com.google.android.gms.cloudmessaging.c.b);
        } catch (InterruptedException | ExecutionException e2) {
            return com.bumptech.glide.d.I(e2);
        }
    }

    public Task<?> deleteToken() {
        return extractResponseWhenComplete(startRpc(Metadata.getDefaultSenderId(this.f23223app), "*", com.airbnb.lottie.compose.a.b(EXTRA_DELETE, "1")));
    }

    public Task<CloudMessage> getProxyNotificationData() {
        int i2;
        com.google.android.gms.cloudmessaging.a aVar = this.rpc;
        if (aVar.f20530c.a() < 241100000) {
            return com.bumptech.glide.d.I(new IOException(ERROR_SERVICE_NOT_AVAILABLE));
        }
        com.google.android.gms.cloudmessaging.l lVarI = com.google.android.gms.cloudmessaging.l.i(aVar.b);
        Bundle bundle = Bundle.EMPTY;
        synchronized (lVarI) {
            i2 = lVarI.b;
            lVarI.b = i2 + 1;
        }
        return lVarI.j(new com.google.android.gms.cloudmessaging.k(i2, 5, bundle, 1)).i(com.google.android.gms.cloudmessaging.f.f20539c, com.google.android.gms.cloudmessaging.c.f20536c);
    }

    public Task<String> getToken() {
        return extractResponseWhenComplete(startRpc(Metadata.getDefaultSenderId(this.f23223app), "*", new Bundle()));
    }

    public Task<Void> setRetainProxiedNotifications(boolean z) {
        int i2;
        com.google.android.gms.cloudmessaging.a aVar = this.rpc;
        if (aVar.f20530c.a() < 241100000) {
            return com.bumptech.glide.d.I(new IOException(ERROR_SERVICE_NOT_AVAILABLE));
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("proxy_retention", z);
        com.google.android.gms.cloudmessaging.l lVarI = com.google.android.gms.cloudmessaging.l.i(aVar.b);
        synchronized (lVarI) {
            i2 = lVarI.b;
            lVarI.b = i2 + 1;
        }
        return lVarI.j(new com.google.android.gms.cloudmessaging.k(i2, 4, bundle, 0));
    }

    public Task<?> subscribeToTopic(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(EXTRA_TOPIC, TOPIC_PREFIX + str2);
        return extractResponseWhenComplete(startRpc(str, TOPIC_PREFIX + str2, bundle));
    }

    public Task<?> unsubscribeFromTopic(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(EXTRA_TOPIC, TOPIC_PREFIX + str2);
        bundle.putString(EXTRA_DELETE, "1");
        return extractResponseWhenComplete(startRpc(str, TOPIC_PREFIX + str2, bundle));
    }

    public GmsRpc(FirebaseApp firebaseApp, Metadata metadata, com.google.android.gms.cloudmessaging.a aVar, Provider<UserAgentPublisher> provider, Provider<HeartBeatInfo> provider2, FirebaseInstallationsApi firebaseInstallationsApi) {
        this.f23223app = firebaseApp;
        this.metadata = metadata;
        this.rpc = aVar;
        this.userAgentPublisher = provider;
        this.heartbeatInfo = provider2;
        this.firebaseInstallations = firebaseInstallationsApi;
    }
}
