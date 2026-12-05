package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.a;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface zzdk extends IInterface {
    void beginAdUnitExposure(String str, long j2) throws RemoteException;

    void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException;

    void clearMeasurementEnabled(long j2) throws RemoteException;

    void endAdUnitExposure(String str, long j2) throws RemoteException;

    void generateEventId(zzdl zzdlVar) throws RemoteException;

    void getAppInstanceId(zzdl zzdlVar) throws RemoteException;

    void getCachedAppInstanceId(zzdl zzdlVar) throws RemoteException;

    void getConditionalUserProperties(String str, String str2, zzdl zzdlVar) throws RemoteException;

    void getCurrentScreenClass(zzdl zzdlVar) throws RemoteException;

    void getCurrentScreenName(zzdl zzdlVar) throws RemoteException;

    void getGmpAppId(zzdl zzdlVar) throws RemoteException;

    void getMaxUserProperties(String str, zzdl zzdlVar) throws RemoteException;

    void getSessionId(zzdl zzdlVar) throws RemoteException;

    void getTestFlag(zzdl zzdlVar, int i2) throws RemoteException;

    void getUserProperties(String str, String str2, boolean z, zzdl zzdlVar) throws RemoteException;

    void initForTests(Map map) throws RemoteException;

    void initialize(a aVar, zzdt zzdtVar, long j2) throws RemoteException;

    void isDataCollectionEnabled(zzdl zzdlVar) throws RemoteException;

    void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j2) throws RemoteException;

    void logEventAndBundle(String str, String str2, Bundle bundle, zzdl zzdlVar, long j2) throws RemoteException;

    void logHealthData(int i2, String str, a aVar, a aVar2, a aVar3) throws RemoteException;

    void onActivityCreated(a aVar, Bundle bundle, long j2) throws RemoteException;

    void onActivityDestroyed(a aVar, long j2) throws RemoteException;

    void onActivityPaused(a aVar, long j2) throws RemoteException;

    void onActivityResumed(a aVar, long j2) throws RemoteException;

    void onActivitySaveInstanceState(a aVar, zzdl zzdlVar, long j2) throws RemoteException;

    void onActivityStarted(a aVar, long j2) throws RemoteException;

    void onActivityStopped(a aVar, long j2) throws RemoteException;

    void performAction(Bundle bundle, zzdl zzdlVar, long j2) throws RemoteException;

    void registerOnMeasurementEventListener(zzdq zzdqVar) throws RemoteException;

    void resetAnalyticsData(long j2) throws RemoteException;

    void setConditionalUserProperty(Bundle bundle, long j2) throws RemoteException;

    void setConsent(Bundle bundle, long j2) throws RemoteException;

    void setConsentThirdParty(Bundle bundle, long j2) throws RemoteException;

    void setCurrentScreen(a aVar, String str, String str2, long j2) throws RemoteException;

    void setDataCollectionEnabled(boolean z) throws RemoteException;

    void setDefaultEventParameters(Bundle bundle) throws RemoteException;

    void setDefaultEventParametersWithBackfill(Bundle bundle) throws RemoteException;

    void setEventInterceptor(zzdq zzdqVar) throws RemoteException;

    void setInstanceIdProvider(zzdr zzdrVar) throws RemoteException;

    void setMeasurementEnabled(boolean z, long j2) throws RemoteException;

    void setMinimumSessionDuration(long j2) throws RemoteException;

    void setSessionTimeoutDuration(long j2) throws RemoteException;

    void setSgtmDebugInfo(Intent intent) throws RemoteException;

    void setUserId(String str, long j2) throws RemoteException;

    void setUserProperty(String str, String str2, a aVar, boolean z, long j2) throws RemoteException;

    void unregisterOnMeasurementEventListener(zzdq zzdqVar) throws RemoteException;
}
