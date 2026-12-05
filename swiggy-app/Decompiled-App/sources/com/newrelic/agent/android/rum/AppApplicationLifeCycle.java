package com.newrelic.agent.android.rum;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.camera.camera2.internal.i;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.FeatureFlag;
import com.newrelic.agent.android.background.ApplicationStateEvent;
import com.newrelic.agent.android.background.ApplicationStateListener;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.stats.StatsEngine;
import java.io.Closeable;
import java.io.IOException;
import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
public class AppApplicationLifeCycle implements Application.ActivityLifecycleCallbacks, Closeable, ApplicationStateListener {
    private static int activityReferences = 0;
    private static boolean backgroundedBeforeFirstDraw = false;
    private static boolean firstActivityCreated = false;
    private static boolean firstActivityResumed = false;
    private static boolean firstDrawInvoked = false;
    private static boolean isActivityChangingConfig = false;
    private static boolean isBackgrounded = false;
    private static boolean isForegrounded = false;
    private Context context;
    private static AgentConfiguration agentConfiguration = new AgentConfiguration();
    private static final AgentLog log = AgentLogManager.getAgentLog();

    /* JADX INFO: renamed from: com.newrelic.agent.android.rum.AppApplicationLifeCycle$1, reason: invalid class name */
    public class AnonymousClass1 implements ViewTreeObserver.OnDrawListener {
        final /* synthetic */ View val$decorView;

        public AnonymousClass1(View view) {
            this.val$decorView = view;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onDraw$0(View view, ViewTreeObserver.OnDrawListener onDrawListener) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnDrawListener(onDrawListener);
            }
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            if (AppApplicationLifeCycle.firstDrawInvoked) {
                return;
            }
            try {
                boolean unused = AppApplicationLifeCycle.firstDrawInvoked = true;
                AppTracer.getInstance().setFirstDrawTime(Long.valueOf(SystemClock.uptimeMillis()));
                AppApplicationLifeCycle.sampleColdStart();
                final View view = this.val$decorView;
                view.post(new Runnable() { // from class: com.newrelic.agent.android.rum.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        AppApplicationLifeCycle.AnonymousClass1.lambda$onDraw$0(view, this);
                    }
                });
            } catch (Exception e2) {
                AppApplicationLifeCycle.log.error("App launch time exception in first-frame listener: " + e2);
            }
        }
    }

    private String emptyIfNull(String str) {
        return str == null ? "" : str;
    }

    public static AgentConfiguration getAgentConfiguration() {
        return agentConfiguration;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onColdStartInitiated$0() {
        AppTracer.getInstance().setAppOnCreateEndTime(Long.valueOf(SystemClock.uptimeMillis()));
    }

    private void registerFirstFrameListener(Activity activity) {
        try {
            View decorView = activity.getWindow().getDecorView();
            ViewTreeObserver viewTreeObserver = decorView.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.addOnDrawListener(new AnonymousClass1(decorView));
            }
        } catch (Exception e2) {
            log.error("App launch time exception registering first-frame listener: " + e2);
        }
    }

    public static void sampleColdStart() {
        if (!FeatureFlag.featureEnabled(FeatureFlag.AppStartMetrics)) {
            log.verbose("App launch time feature is not enabled.");
            return;
        }
        AppTracer appTracer = AppTracer.getInstance();
        AppStartUpMetrics appStartUpMetrics = new AppStartUpMetrics();
        if (shouldRecordColdStart(appTracer.isColdStart(), backgroundedBeforeFirstDraw)) {
            StatsEngine.get().sample(MetricNames.APP_LAUNCH_COLD, appStartUpMetrics.getColdStartTime().longValue() / 1000.0f);
        }
        log.debug("App launch time " + appStartUpMetrics.toString());
    }

    public static void setAgentConfiguration(AgentConfiguration agentConfiguration2) {
        agentConfiguration = agentConfiguration2;
    }

    public static boolean shouldRecordColdStart(boolean z, boolean z2) {
        return z && !z2;
    }

    @Override // com.newrelic.agent.android.background.ApplicationStateListener
    public void applicationBackgrounded(ApplicationStateEvent applicationStateEvent) {
        log.debug("App launch time applicationBackgrounded" + new Date().getTime());
    }

    @Override // com.newrelic.agent.android.background.ApplicationStateListener
    public void applicationForegrounded(ApplicationStateEvent applicationStateEvent) {
        log.debug("App launch time applicationForegrounded" + new Date().getTime());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Context context = this.context;
        if (context instanceof Application) {
            ((Application) context).unregisterActivityLifecycleCallbacks(this);
        } else {
            log.warn("Unable to unregister activity lifecycle callbacks: Context is not an Application instance. Context type: ".concat(context != null ? context.getClass().getName() : "null"));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        try {
            AppTracer appTracer = AppTracer.getInstance();
            appTracer.setIsColdStart(bundle == null);
            if (!firstActivityCreated) {
                firstActivityCreated = true;
                appTracer.setFirstActivityCreatedTime(Long.valueOf(SystemClock.uptimeMillis()));
                appTracer.setFirstActivityName(activity.getLocalClassName());
                appTracer.setFirstActivityReferrer(activity.getReferrer() + "");
                appTracer.setFirstActivityIntent(activity.getIntent());
                registerFirstFrameListener(activity);
            }
            log.debug("App launch time onActivityCreated " + new Date().getTime());
        } catch (Exception e2) {
            log.error("App launch time exception: " + e2);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        log.debug("App launch time onActivityDestroyed" + new Date().getTime());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        log.debug("App launch time onActivityPaused" + new Date().getTime());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        try {
            if (!FeatureFlag.featureEnabled(FeatureFlag.AppStartMetrics)) {
                log.verbose("App launch time feature is not enabled.");
                return;
            }
            AgentLog agentLog = log;
            agentLog.debug(activity.getLocalClassName());
            AppTracer appTracer = AppTracer.getInstance();
            if (!isForegrounded) {
                if (firstActivityResumed) {
                    return;
                }
                firstActivityResumed = true;
                appTracer.setFirstActivityResumeTime(Long.valueOf(SystemClock.uptimeMillis()));
                return;
            }
            isForegrounded = false;
            appTracer.setFirstActivityResumeTime(Long.valueOf(SystemClock.uptimeMillis()));
            AppStartUpMetrics appStartUpMetrics = new AppStartUpMetrics();
            StatsEngine.get().sample(MetricNames.APP_LAUNCH_HOT, appStartUpMetrics.getHotStartTime().longValue() / 1000.0f);
            agentLog.debug("App launch time " + appStartUpMetrics.toString());
        } catch (Exception e2) {
            log.error("App launch time exception: " + e2);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        log.debug("App launch time onActivitySaveInstanceState" + new Date().getTime());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        log.debug("App launch time onActivityStarted " + new Date().getTime());
        AppTracer appTracer = AppTracer.getInstance();
        if (appTracer.getFirstActivityStartTime().longValue() == 0) {
            appTracer.setFirstActivityStartTime(Long.valueOf(SystemClock.uptimeMillis()));
        }
        int i2 = activityReferences + 1;
        activityReferences = i2;
        if (i2 == 1 && !isActivityChangingConfig && isBackgrounded) {
            isForegrounded = true;
            isBackgrounded = false;
            appTracer.setFirstActivityStartTime(Long.valueOf(SystemClock.uptimeMillis()));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        log.debug("App launch time onActivityStopped" + new Date().getTime());
        boolean zIsChangingConfigurations = activity.isChangingConfigurations();
        isActivityChangingConfig = zIsChangingConfigurations;
        int i2 = activityReferences - 1;
        activityReferences = i2;
        if (i2 != 0 || zIsChangingConfigurations) {
            return;
        }
        isBackgrounded = true;
        if (firstDrawInvoked) {
            return;
        }
        backgroundedBeforeFirstDraw = true;
    }

    public void onColdStartInitiated(Context context) {
        this.context = context.getApplicationContext();
        AppTracer.getInstance().setAppOnCreateTime(Long.valueOf(SystemClock.uptimeMillis()));
        AppTracer.getInstance().setProcessStartTime(Long.valueOf(Process.getStartUptimeMillis()));
        Context context2 = this.context;
        if (!(context2 instanceof Application)) {
            log.error("Unable to register activity lifecycle callbacks: ApplicationContext is not an Application instance. Context type: ".concat(context2 != null ? context2.getClass().getName() : "null"));
        } else {
            ((Application) context2).registerActivityLifecycleCallbacks(this);
            new Handler(Looper.getMainLooper()).post(new i(17));
        }
    }
}
