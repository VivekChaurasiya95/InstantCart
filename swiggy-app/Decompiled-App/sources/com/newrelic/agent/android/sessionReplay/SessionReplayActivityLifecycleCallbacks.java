package com.newrelic.agent.android.sessionReplay;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.u;
import com.facebook.appevents.iap.t;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.sessionReplay.models.RecordedTouchData;
import com.newrelic.agent.android.sessionReplay.touch.OnTouchRecordedListener;
import com.newrelic.agent.android.sessionReplay.touch.SemanticsNodeTouchHandler;
import com.newrelic.agent.android.sessionReplay.touch.TouchTracker;
import com.newrelic.agent.android.sessionReplay.touch.ViewTouchHandler;
import com.newrelic.agent.android.util.ComposeChecker;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public class SessionReplayActivityLifecycleCallbacks implements Application.ActivityLifecycleCallbacks {
    private static final AgentLog log = AgentLogManager.getAgentLog();
    private final float density;
    private final SessionReplayModeManager modeManager;
    private final OnTouchRecordedListener onTouchRecordedListener;
    private int currentTouchId = -1;
    private TouchTracker currentTouchTracker = null;
    SessionReplayConfiguration sessionReplayConfiguration = AgentConfiguration.getInstance().getSessionReplayConfiguration();
    private final ViewTouchHandler viewTouchHandler = new ViewTouchHandler(this.sessionReplayConfiguration);
    private final SemanticsNodeTouchHandler semanticsNodeTouchHandler = new SemanticsNodeTouchHandler(this.sessionReplayConfiguration);

    public SessionReplayActivityLifecycleCallbacks(OnTouchRecordedListener onTouchRecordedListener, Application application, SessionReplayModeManager sessionReplayModeManager) {
        this.onTouchRecordedListener = onTouchRecordedListener;
        this.density = application.getApplicationContext().getResources().getDisplayMetrics().density;
        this.modeManager = sessionReplayModeManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getPixel(float f2) {
        return f2 / this.density;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onActivityResumed$0(View view, boolean z) {
        setupTouchInterceptorForWindow(view);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NonNull Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPrePaused(@NonNull Activity activity) {
        super.onActivityPrePaused(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NonNull Activity activity) {
        log.debug("onActivityResumed: ".concat(activity.getClass().getSimpleName()));
        curtains.a.a().add(new com.mixpanel.android.sessionreplay.e(this, 1));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NonNull Activity activity) {
    }

    public void setupTouchInterceptorForWindow(final View view) {
        final boolean zIsMaskAllUserTouches = this.sessionReplayConfiguration.isMaskAllUserTouches();
        AgentLog agentLog = log;
        agentLog.debug("setupTouchInterceptorForWindow called");
        if (Windows.getWindowType(view) == Windows.WindowType.POPUP_WINDOW) {
            return;
        }
        Window phoneWindowForView = Windows.getPhoneWindowForView(view);
        if (phoneWindowForView == null) {
            agentLog.debug("Window is null for view: ".concat(view.getClass().getSimpleName()));
            return;
        }
        Lazy lazy = curtains.internal.f.f27337d;
        if (!((CopyOnWriteArrayList) t.B(phoneWindowForView).b).isEmpty()) {
            agentLog.debug("Touch interceptor already exists for this window, skipping setup");
            return;
        }
        agentLog.debug("Adding new touch interceptor for window");
        ((CopyOnWriteArrayList) t.B(phoneWindowForView).b).add(new curtains.f() { // from class: com.newrelic.agent.android.sessionReplay.SessionReplayActivityLifecycleCallbacks.1
            @Override // curtains.f
            @NonNull
            public curtains.d intercept(@NonNull MotionEvent motionEvent, @NonNull Function1<? super MotionEvent, ? extends curtains.d> function1) {
                onTouchEvent(motionEvent);
                return (curtains.d) function1.invoke(motionEvent);
            }

            /* JADX WARN: Code duplicated, block: B:18:0x007c  */
            public void onTouchEvent(@NonNull MotionEvent motionEvent) {
                int viewStableId;
                long jCurrentTimeMillis = System.currentTimeMillis();
                MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
                motionEvent.getPointerCoords(0, pointerCoords);
                if (motionEvent.getActionMasked() != 0) {
                    if (motionEvent.getActionMasked() == 2) {
                        if (SessionReplayActivityLifecycleCallbacks.this.currentTouchTracker != null) {
                            SessionReplayActivityLifecycleCallbacks.this.currentTouchTracker.addMoveTouch(new RecordedTouchData(2, SessionReplayActivityLifecycleCallbacks.this.currentTouchId, SessionReplayActivityLifecycleCallbacks.this.getPixel(pointerCoords.x), SessionReplayActivityLifecycleCallbacks.this.getPixel(pointerCoords.y), jCurrentTimeMillis));
                            return;
                        }
                        return;
                    }
                    if (motionEvent.getActionMasked() != 1 || SessionReplayActivityLifecycleCallbacks.this.currentTouchTracker == null) {
                        return;
                    }
                    SessionReplayActivityLifecycleCallbacks.log.audit("Adding End Event");
                    SessionReplayActivityLifecycleCallbacks.this.currentTouchTracker.addEndTouch(new RecordedTouchData(1, SessionReplayActivityLifecycleCallbacks.this.currentTouchId, SessionReplayActivityLifecycleCallbacks.this.getPixel(pointerCoords.x), SessionReplayActivityLifecycleCallbacks.this.getPixel(pointerCoords.y), jCurrentTimeMillis));
                    SessionReplayActivityLifecycleCallbacks.log.audit("Calling onTouchRecorded for touch tracker: " + System.identityHashCode(SessionReplayActivityLifecycleCallbacks.this.currentTouchTracker));
                    if (SessionReplayActivityLifecycleCallbacks.this.modeManager.getCurrentMode() != SessionReplayMode.OFF) {
                        SessionReplayActivityLifecycleCallbacks.this.onTouchRecordedListener.onTouchRecorded(SessionReplayActivityLifecycleCallbacks.this.currentTouchTracker);
                    }
                    SessionReplayActivityLifecycleCallbacks.this.currentTouchTracker = null;
                    SessionReplayActivityLifecycleCallbacks.this.currentTouchId = -1;
                    return;
                }
                Object objFindViewAtCoords = SessionReplayActivityLifecycleCallbacks.this.viewTouchHandler.findViewAtCoords(view, (int) pointerCoords.x, (int) pointerCoords.y);
                if (objFindViewAtCoords instanceof View) {
                    View view2 = (View) objFindViewAtCoords;
                    ViewParent parent = view2.getParent();
                    if (parent != null && ComposeChecker.isComposeUsed(view2.getContext()) && ((parent instanceof u) || (parent instanceof ComposeView))) {
                        Object composeSemanticsNode = SessionReplayActivityLifecycleCallbacks.this.semanticsNodeTouchHandler.getComposeSemanticsNode(view2, (int) pointerCoords.x, (int) pointerCoords.y);
                        if (composeSemanticsNode instanceof androidx.compose.ui.semantics.t) {
                            viewStableId = SessionReplayActivityLifecycleCallbacks.this.semanticsNodeTouchHandler.getSemanticsNodeStableId((androidx.compose.ui.semantics.t) composeSemanticsNode);
                        } else {
                            viewStableId = -1;
                        }
                    } else {
                        viewStableId = SessionReplayActivityLifecycleCallbacks.this.viewTouchHandler.getViewStableId(SessionReplayActivityLifecycleCallbacks.this.viewTouchHandler.getMaskedViewIfNeeded(view2, zIsMaskAllUserTouches));
                    }
                } else {
                    viewStableId = -1;
                }
                if (SessionReplayActivityLifecycleCallbacks.this.currentTouchTracker != null || viewStableId == -1) {
                    if (viewStableId == -1) {
                        SessionReplayActivityLifecycleCallbacks.log.debug("TOUCH LOST: Unable to find originating View.");
                    }
                } else {
                    SessionReplayActivityLifecycleCallbacks.log.audit("Adding Start Event");
                    SessionReplayActivityLifecycleCallbacks.this.currentTouchId = viewStableId;
                    SessionReplayActivityLifecycleCallbacks.this.currentTouchTracker = new TouchTracker(new RecordedTouchData(0, SessionReplayActivityLifecycleCallbacks.this.currentTouchId, SessionReplayActivityLifecycleCallbacks.this.getPixel(pointerCoords.x), SessionReplayActivityLifecycleCallbacks.this.getPixel(pointerCoords.y), jCurrentTimeMillis));
                }
            }
        });
        agentLog.debug("Touch interceptor successfully added");
    }
}
