package com.newrelic.agent.android.sessionReplay.capture;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.view.Display;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.view.WindowMetrics;
import com.google.android.exoplayer2.video.s;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.sessionReplay.internal.OnFrameTakenListener;
import defpackage.w;
import java.io.Serializable;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class ViewDrawInterceptor {
    private static final long CAPTURE_INTERVAL = 1000;
    private static final long DEBOUNCE_DELAY = 1000;
    private static final AgentLog log = AgentLogManager.getAgentLog();
    private final AgentConfiguration agentConfiguration;
    SessionReplayCapture capture;
    private final OnFrameTakenListener listener;
    private final Map<View, ViewTreeObserver.OnDrawListener> decorViewListeners = Collections.synchronizedMap(new WeakHashMap());
    private long lastCaptureTime = 0;
    private final Debouncer captureDebouncer = new Debouncer(true);

    public ViewDrawInterceptor(OnFrameTakenListener onFrameTakenListener, AgentConfiguration agentConfiguration) {
        this.listener = onFrameTakenListener;
        this.agentConfiguration = agentConfiguration;
        this.capture = new SessionReplayCapture(agentConfiguration);
    }

    private Point getScreenDimensions(Context context) {
        if (Build.VERSION.SDK_INT < 30) {
            return getScreenDimensionsLegacy(context);
        }
        WindowMetrics currentWindowMetrics = ((WindowManager) context.getSystemService("window")).getCurrentWindowMetrics();
        return new Point(currentWindowMetrics.getBounds().width(), currentWindowMetrics.getBounds().height());
    }

    private Point getScreenDimensionsLegacy(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return point;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$Intercept$0(long j2, View[] viewArr) {
        this.lastCaptureTime = j2;
        AgentLog agentLog = log;
        agentLog.debug("Capturing frame");
        if (viewArr == null || viewArr.length == 0) {
            agentLog.warn("decorViews is null or empty, skipping frame capture");
            return;
        }
        View view = viewArr[0];
        if (view == null) {
            agentLog.warn("First decor view is null, skipping frame capture");
            return;
        }
        Context context = view.getContext();
        if (context == null) {
            agentLog.warn("View context is null (view may be detached), skipping frame capture");
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            agentLog.warn("Application context is null, skipping frame capture");
            return;
        }
        float f2 = applicationContext.getResources().getDisplayMetrics().density;
        Point screenDimensions = getScreenDimensions(applicationContext);
        int i2 = (int) (screenDimensions.x / f2);
        int i3 = (int) (screenDimensions.y / f2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        SessionReplayFrame sessionReplayFrame = new SessionReplayFrame(this.capture.capture(viewArr[viewArr.length - 1], this.agentConfiguration), System.currentTimeMillis(), i2, i3);
        agentLog.debug("Frame creation took: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
        this.listener.onFrameTaken(sessionReplayFrame);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void lambda$Intercept$1(View[] viewArr) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        AgentLog agentLog = log;
        StringBuilder sbS = w.s(jCurrentTimeMillis, "onDraw() called at ", " lastCaptureTime: ");
        sbS.append(this.lastCaptureTime);
        sbS.append(" interval: 1000");
        agentLog.debug(sbS.toString());
        this.captureDebouncer.debounce(new s((Object) this, jCurrentTimeMillis, (Serializable) viewArr, 2));
    }

    private void safeObserverRemoval(View view, ViewTreeObserver.OnDrawListener onDrawListener) {
        if (onDrawListener != null && view.getViewTreeObserver().isAlive()) {
            try {
                view.getViewTreeObserver().removeOnDrawListener(onDrawListener);
            } catch (IllegalStateException unused) {
                log.error("Unable to remove onDrawListener!");
            }
        }
    }

    private void stopInterceptAndRemove(View[] viewArr) {
        for (View view : viewArr) {
            ViewTreeObserver.OnDrawListener onDrawListenerRemove = this.decorViewListeners.remove(view);
            if (onDrawListenerRemove != null) {
                safeObserverRemoval(view, onDrawListenerRemove);
            }
        }
    }

    public void Intercept(final View[] viewArr) {
        for (View view : viewArr) {
            ViewTreeObserver.OnDrawListener onDrawListenerRemove = this.decorViewListeners.remove(view);
            if (onDrawListenerRemove != null) {
                safeObserverRemoval(view, onDrawListenerRemove);
            }
            ViewTreeObserver.OnDrawListener onDrawListener = new ViewTreeObserver.OnDrawListener() { // from class: com.newrelic.agent.android.sessionReplay.capture.b
                @Override // android.view.ViewTreeObserver.OnDrawListener
                public final void onDraw() {
                    this.f24926a.lambda$Intercept$1(viewArr);
                }
            };
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                try {
                    viewTreeObserver.addOnDrawListener(onDrawListener);
                    this.decorViewListeners.put(view, onDrawListener);
                } catch (IllegalStateException unused) {
                    log.error("Unable to add onDrawListener!");
                }
            }
        }
    }

    public void removeIntercept(View[] viewArr) {
        stopInterceptAndRemove(viewArr);
    }

    public void stopIntercept() {
        this.captureDebouncer.cancel();
        for (Map.Entry<View, ViewTreeObserver.OnDrawListener> entry : this.decorViewListeners.entrySet()) {
            safeObserverRemoval(entry.getKey(), entry.getValue());
        }
    }
}
