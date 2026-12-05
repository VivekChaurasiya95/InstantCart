package com.newrelic.agent.android.rum;

import android.app.Application;
import android.content.Intent;
import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class AppTracer {
    private static final AtomicReference<AppTracer> instance = new AtomicReference<>(new AppTracer());
    private static Long contentProviderStartedTime = 0L;
    private static Long processStartTime = 0L;
    private static Long appOnCreateTime = 0L;
    private static Long appOnCreateEndTime = 0L;
    private static Long firstDrawTime = 0L;
    private static Long firstActivityCreatedTime = 0L;
    private static Long firstActivityStartTime = 0L;
    private static Long firstActivityResumeTime = 0L;
    private static Long lastAppPauseTime = 0L;
    private static String firstActivityName = null;
    private static String firstActivityReferrer = null;
    private static Intent firstActivityIntent = null;
    private static Boolean isColdStart = null;
    private static Boolean currentAppLaunchProcessed = Boolean.TRUE;
    private static Boolean isFirstPostExecuted = Boolean.FALSE;

    public static AppTracer getInstance() {
        return instance.get();
    }

    public Long getAppOnCreateEndTime() {
        return appOnCreateEndTime;
    }

    public Long getAppOnCreateTime() {
        return appOnCreateTime;
    }

    public Long getContentProviderStartedTime() {
        return contentProviderStartedTime;
    }

    public Boolean getCurrentAppLaunchProcessed() {
        return currentAppLaunchProcessed;
    }

    public Long getFirstActivityCreatedTime() {
        return firstActivityCreatedTime;
    }

    public Intent getFirstActivityIntent() {
        return firstActivityIntent;
    }

    public String getFirstActivityName() {
        return firstActivityName;
    }

    public String getFirstActivityReferrer() {
        return firstActivityReferrer;
    }

    public Long getFirstActivityResumeTime() {
        return firstActivityResumeTime;
    }

    public Long getFirstActivityStartTime() {
        return firstActivityStartTime;
    }

    public Long getFirstDrawTime() {
        return firstDrawTime;
    }

    public Boolean getFirstPostExecuted() {
        return isFirstPostExecuted;
    }

    public Long getLastAppPauseTime() {
        return lastAppPauseTime;
    }

    public Long getProcessStartTime() {
        Long l2 = processStartTime;
        return (l2 == null || l2.longValue() <= 0) ? contentProviderStartedTime : processStartTime;
    }

    public boolean isColdStart() {
        return isColdStart.booleanValue();
    }

    public void onAppLaunchListener(Application application) {
        appOnCreateEndTime = Long.valueOf(SystemClock.uptimeMillis());
    }

    public void setAppOnCreateEndTime(Long l2) {
        appOnCreateEndTime = l2;
    }

    public void setAppOnCreateTime(Long l2) {
        appOnCreateTime = l2;
    }

    public void setContentProviderStartedTime(Long l2) {
        contentProviderStartedTime = l2;
    }

    public void setCurrentAppLaunchProcessed(Boolean bool) {
        currentAppLaunchProcessed = bool;
    }

    public void setFirstActivityCreatedTime(Long l2) {
        firstActivityCreatedTime = l2;
    }

    public void setFirstActivityIntent(Intent intent) {
        firstActivityIntent = intent;
    }

    public void setFirstActivityName(String str) {
        firstActivityName = str;
    }

    public void setFirstActivityReferrer(String str) {
        firstActivityReferrer = str;
    }

    public void setFirstActivityResumeTime(Long l2) {
        firstActivityResumeTime = l2;
    }

    public void setFirstActivityStartTime(Long l2) {
        firstActivityStartTime = l2;
    }

    public void setFirstDrawTime(Long l2) {
        firstDrawTime = l2;
    }

    public void setFirstPostExecuted(Boolean bool) {
        isFirstPostExecuted = bool;
    }

    public void setIsColdStart(boolean z) {
        isColdStart = Boolean.valueOf(z);
    }

    public void setLastAppPauseTime(Long l2) {
        lastAppPauseTime = l2;
    }

    public void setProcessStartTime(Long l2) {
        processStartTime = l2;
    }

    public void start() {
        appOnCreateTime = Long.valueOf(SystemClock.uptimeMillis());
    }
}
