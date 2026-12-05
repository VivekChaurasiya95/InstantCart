package com.moengage.core.internal.repository;

import com.google.mlkit.genai.common.GenAiException;
import com.moengage.core.internal.rest.g;
import com.moengage.core.internal.rest.j;
import com.moengage.core.internal.rest.l;
import com.moengage.core.internal.rest.m;
import com.moengage.core.internal.rest.o;
import com.moengage.core.internal.security.SecurityHandler;
import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.f;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24513a;

    public /* synthetic */ d(int i2) {
        this.f24513a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f24513a) {
            case 0:
                return "Core_ResponseParser parseConfigApiResponse() : ";
            case 1:
                return "Core_CrashTrackerLocalRepositoryImpl deleteExpiredSyncedCrashes(): ";
            case 2:
                return "Core_DataLocalRepositoryImpl hasCustomSyncPendingDeviceAttributes(): ";
            case 3:
                return "Core_DataLocalRepositoryImpl saveFeatureUsageInfo(): ";
            case 4:
                return "Core_DataLocalRepositoryImpl getSyncPendingDeviceAttributes(): ";
            case 5:
                return "Core_DataLocalRepositoryImpl getSyncPendingDeviceAttributes() : Empty Cursor";
            case 6:
                return "Core_DataLocalRepositoryImpl getUsageMetaDataSyncVersion(): ";
            case 7:
                return "Core_DataLocalRepositoryImpl getFeatureUsageInfo(): ";
            case 8:
                return "Core_DataLocalRepositoryImpl updateSyncedDeviceAttributes(): ";
            case 9:
                return "Core_DataLocalRepositoryImpl deleteExpiredCachedDeviceAttributes(): ";
            case 10:
                return "Core_KeyValueStore get() : ";
            case 11:
                return "Core_KeyValueStore put() : ";
            case 12:
                return "Core_KeyValueStore insert() : ";
            case 13:
                return "Core_ApiManager deviceAdd() : ";
            case 14:
                return "Core_ApiManager reportAdd() : ";
            case 15:
                return "Core_ApiManager configApi() : ";
            case 16:
                return new f("authData", q.a(com.moengage.core.internal.rest.e.class), new kotlin.reflect.c[]{q.a(com.moengage.core.internal.rest.d.class)}, new KSerializer[]{com.moengage.core.internal.rest.b.f24524a}, new Annotation[0]);
            case 17:
                return new f("com.moengage.core.internal.rest.NetworkResponse", q.a(g.class), new kotlin.reflect.c[]{q.a(l.class), q.a(o.class)}, new KSerializer[]{j.f24554a, m.f24559a}, new Annotation[0]);
            case 18:
                try {
                    Class.forName("com.moengage.rtt.internal.RttHandleImpl").newInstance().getClass();
                    throw new ClassCastException();
                } catch (Throwable unused) {
                    Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                    com.moengage.firebase.a.q(3, null, null, new d(19), 6);
                    return null;
                }
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                Lazy lazy2 = com.moengage.core.internal.rtt.a.f24562a;
                return "Core_RttManager loadHandler() : Rtt module not found";
            case 20:
                try {
                    Object objNewInstance = Class.forName("com.moengage.core.security.internal.SecurityHandlerImpl").newInstance();
                    objNewInstance.getClass();
                    return (SecurityHandler) objNewInstance;
                } catch (Throwable unused2) {
                    Lazy lazy3 = com.moengage.core.internal.logger.g.f24176c;
                    com.moengage.firebase.a.q(3, null, null, new d(21), 6);
                    return null;
                }
            case 21:
                Lazy lazy4 = com.moengage.core.internal.security.a.f24563a;
                return "Core_SecurityManager loadHandler() : Security module not found";
            case 22:
                return "Core_SdkOperationBlockerManager evaluateAndUpdateInstanceStateBlockers() : ";
            case 23:
                return "Core_SdkOperationBlockerManager evaluateAndUpdateInstanceStateBlocker() : Account is active.";
            case 24:
                return "Core_SdkOperationBlockerManager evaluateAndUpdateInstanceStateBlocker() : Account is suspended.";
            case 25:
                return "Core_SdkOperationBlockerManager evaluateAndUpdateInstanceStateBlocker() : SDK is enabled.";
            case 26:
                return "Core_SdkOperationBlockerManager evaluateAndUpdateInstanceStateBlocker() : SDK is disabled.";
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return "Core_SdkOperationBlockerManager evaluateAndUpdateInstanceStateBlocker() : User state context is valid.";
            case 28:
                return "Core_SdkOperationBlockerManager evaluateAndUpdateInstanceStateBlocker() : User state context is invalid.";
            default:
                return "Core_EncryptionHandler setUpStorage(): ";
        }
    }

    public /* synthetic */ d(Object obj, int i2) {
        this.f24513a = i2;
    }
}
