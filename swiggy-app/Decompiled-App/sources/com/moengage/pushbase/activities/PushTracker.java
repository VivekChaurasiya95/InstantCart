package com.moengage.pushbase.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.camera.camera2.internal.l;
import androidx.fragment.app.FragmentActivity;
import com.moengage.core.exceptions.SdkNotInitializedException;
import com.moengage.core.internal.data.reports.ReportSyncTriggerPoint;
import com.moengage.core.internal.data.reports.r;
import com.moengage.core.internal.j;
import com.moengage.core.internal.logger.g;
import com.moengage.core.internal.model.t;
import com.moengage.pushbase.internal.o;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Keep
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/moengage/pushbase/activities/PushTracker;", "Landroidx/fragment/app/FragmentActivity;", "<init>", "()V", "tag", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "pushbase_defaultRelease"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class PushTracker extends FragmentActivity implements TraceFieldInterface {
    public Trace _nr_trace;

    @NotNull
    private final String tag = "PushBase_9.5.0_PushTracker";

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onCreate$lambda$0(PushTracker pushTracker) {
        return l.v(new StringBuilder(), pushTracker.tag, " onCreate() : ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onCreate$lambda$1(PushTracker pushTracker) {
        return l.v(new StringBuilder(), pushTracker.tag, " onCreate() : Completed execution");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onCreate$lambda$2(PushTracker pushTracker) {
        return l.v(new StringBuilder(), pushTracker.tag, " onCreate() : ");
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        TraceMachine.startTracing("PushTracker");
        try {
            TraceMachine.enterMethod(this._nr_trace, "PushTracker#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "PushTracker#onCreate", null);
        }
        final int i2 = 1;
        try {
            super.onCreate(savedInstanceState);
            Lazy lazy = g.f24176c;
            final int i3 = 0;
            com.moengage.firebase.a.q(0, null, null, new Function0(this) { // from class: com.moengage.pushbase.activities.f
                public final /* synthetic */ PushTracker b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i4 = i3;
                    PushTracker pushTracker = this.b;
                    switch (i4) {
                        case 0:
                            return PushTracker.onCreate$lambda$0(pushTracker);
                        case 1:
                            return PushTracker.onCreate$lambda$1(pushTracker);
                        default:
                            return PushTracker.onCreate$lambda$2(pushTracker);
                    }
                }
            }, 7);
            Intent intent = getIntent();
            if (intent == null) {
                IllegalStateException illegalStateException = new IllegalStateException("Intent cannot be null");
                TraceMachine.exitMethod();
                throw illegalStateException;
            }
            Bundle extras = intent.getExtras();
            if (extras == null) {
                IllegalStateException illegalStateException2 = new IllegalStateException("Intent extras cannot be empty");
                TraceMachine.exitMethod();
                throw illegalStateException2;
            }
            j.c(this, extras);
            in.swiggy.android.widget.grid.meals.view.di.a.B(extras);
            if (o.f24705a == null) {
                synchronized (o.class) {
                    try {
                        o oVar = o.f24705a;
                        if (oVar == null) {
                            oVar = new o();
                        }
                        o.f24705a = oVar;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            t tVarB = o.b(extras);
            if (tVarB == null) {
                SdkNotInitializedException sdkNotInitializedException = new SdkNotInitializedException("Instance not initialised.");
                TraceMachine.exitMethod();
                throw sdkNotInitializedException;
            }
            boolean zContainsKey = extras.containsKey("gcm_webUrl");
            com.google.android.exoplayer2.text.pgs.c cVar = new com.google.android.exoplayer2.text.pgs.c(tVarB, 15);
            cVar.z(this);
            getApplicationContext().getClass();
            if (extras.containsKey("moe_inapp") || extras.containsKey("moe_inapp_cid")) {
                int i4 = com.moengage.core.internal.inapp.a.f24128a;
            }
            cVar.x(extras, this);
            if (zContainsKey) {
                Context applicationContext = getApplicationContext();
                applicationContext.getClass();
                ReportSyncTriggerPoint reportSyncTriggerPoint = ReportSyncTriggerPoint.PUSH_NOTIFICATION_DEEPLINK;
                reportSyncTriggerPoint.getClass();
                r.b(applicationContext, tVarB, reportSyncTriggerPoint, true);
            }
            finish();
            g.a(tVarB.a(), 0, null, null, new Function0(this) { // from class: com.moengage.pushbase.activities.f
                public final /* synthetic */ PushTracker b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i5 = i2;
                    PushTracker pushTracker = this.b;
                    switch (i5) {
                        case 0:
                            return PushTracker.onCreate$lambda$0(pushTracker);
                        case 1:
                            return PushTracker.onCreate$lambda$1(pushTracker);
                        default:
                            return PushTracker.onCreate$lambda$2(pushTracker);
                    }
                }
            }, 7);
        } catch (Throwable th2) {
            Lazy lazy2 = g.f24176c;
            final int i5 = 2;
            com.moengage.firebase.a.q(1, th2, null, new Function0(this) { // from class: com.moengage.pushbase.activities.f
                public final /* synthetic */ PushTracker b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i6 = i5;
                    PushTracker pushTracker = this.b;
                    switch (i6) {
                        case 0:
                            return PushTracker.onCreate$lambda$0(pushTracker);
                        case 1:
                            return PushTracker.onCreate$lambda$1(pushTracker);
                        default:
                            return PushTracker.onCreate$lambda$2(pushTracker);
                    }
                }
            }, 4);
        }
        finish();
        TraceMachine.exitMethod();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped(isChangingConfigurations());
    }
}
