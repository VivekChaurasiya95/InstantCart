package com.moengage.pushbase.activities;

import android.app.AlarmManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.camera.camera2.internal.l;
import androidx.fragment.app.FragmentActivity;
import com.moengage.core.exceptions.SdkNotInitializedException;
import com.moengage.core.internal.j;
import com.moengage.core.internal.logger.g;
import com.moengage.core.internal.model.t;
import com.moengage.pushbase.internal.MoEPushReceiver;
import com.moengage.pushbase.internal.fragments.DatePickerFragment;
import com.moengage.pushbase.internal.fragments.TimePickerFragment;
import com.moengage.pushbase.internal.o;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.Calendar;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Keep
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u0006J\u000f\u0010\u001c\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001c\u0010\u0006J\u0017\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u000bH\u0016¢\u0006\u0004\b!\u0010\u0006R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082D¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010%R\u0016\u0010\u0013\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010%R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010%R\u0016\u0010&\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\b\u0010(¨\u0006)"}, d2 = {"Lcom/moengage/pushbase/activities/PushClickDialogTracker;", "Landroidx/fragment/app/FragmentActivity;", "Lcom/moengage/pushbase/internal/listener/a;", "Lcom/moengage/pushbase/internal/listener/c;", "Lcom/moengage/pushbase/internal/listener/b;", "<init>", "()V", "Lcom/moengage/core/internal/model/t;", "sdkInstance", "Landroid/os/Bundle;", "bundle", "", "storePayload", "(Lcom/moengage/core/internal/model/t;Landroid/os/Bundle;)V", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "year", EntityTileTextContainer.MONTH, "day", "onDateSelected", "(III)V", "hourOfDay", "minute", "onTimeSelected", "(II)V", "onTimeDialogCancelled", "onDateDialogCancelled", "", "time", "onItemSelected", "(J)V", "onDialogCancelled", "", "tag", "Ljava/lang/String;", "I", "extras", "Landroid/os/Bundle;", "Lcom/moengage/core/internal/model/t;", "pushbase_defaultRelease"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class PushClickDialogTracker extends FragmentActivity implements com.moengage.pushbase.internal.listener.a, com.moengage.pushbase.internal.listener.c, com.moengage.pushbase.internal.listener.b, TraceFieldInterface {
    public Trace _nr_trace;
    private int day;
    private Bundle extras;
    private int month;
    private t sdkInstance;

    @NotNull
    private final String tag = "PushBase_9.5.0_PushClickDialogTracker";
    private int year;

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onCreate$lambda$0(PushClickDialogTracker pushClickDialogTracker) {
        return l.v(new StringBuilder(), pushClickDialogTracker.tag, " onCreate() : ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onCreate$lambda$1(PushClickDialogTracker pushClickDialogTracker) {
        return l.v(new StringBuilder(), pushClickDialogTracker.tag, " onCreate() : ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onDateDialogCancelled$lambda$11(PushClickDialogTracker pushClickDialogTracker) {
        return l.v(new StringBuilder(), pushClickDialogTracker.tag, " onDateDialogCancelled() : Dialog cancelled finishing activity.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onDateSelected$lambda$2(PushClickDialogTracker pushClickDialogTracker, int i2, int i3, int i4) {
        return pushClickDialogTracker.tag + " onDateSelected() : Selected date: " + i2 + '-' + i3 + '-' + i4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onDateSelected$lambda$3(PushClickDialogTracker pushClickDialogTracker) {
        return l.v(new StringBuilder(), pushClickDialogTracker.tag, " onDateSelected() : ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onItemSelected$lambda$12(PushClickDialogTracker pushClickDialogTracker, long j2) {
        return pushClickDialogTracker.tag + " onItemSelected() : Item selected. Time: " + j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onItemSelected$lambda$13(PushClickDialogTracker pushClickDialogTracker, Bundle bundle) {
        return pushClickDialogTracker.tag + " onTimeSelected() :payload: " + bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onItemSelected$lambda$15(PushClickDialogTracker pushClickDialogTracker) {
        return l.v(new StringBuilder(), pushClickDialogTracker.tag, " onItemSelected() : ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onTimeDialogCancelled$lambda$10(PushClickDialogTracker pushClickDialogTracker) {
        return l.v(new StringBuilder(), pushClickDialogTracker.tag, " onTimeDialogCancelled() : Dialog cancelled finishing activity.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onTimeSelected$lambda$4(PushClickDialogTracker pushClickDialogTracker, int i2, int i3) {
        return pushClickDialogTracker.tag + " onTimeSelected() : Selected time: " + i2 + ':' + i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onTimeSelected$lambda$5(PushClickDialogTracker pushClickDialogTracker, long j2) {
        return pushClickDialogTracker.tag + " onTimeSelected() : Alarm trigger time: " + j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onTimeSelected$lambda$7(PushClickDialogTracker pushClickDialogTracker, Bundle bundle) {
        return pushClickDialogTracker.tag + " onTimeSelected() :payload: " + bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onTimeSelected$lambda$9(PushClickDialogTracker pushClickDialogTracker) {
        return l.v(new StringBuilder(), pushClickDialogTracker.tag, " onTimeSelected() : ");
    }

    private final void storePayload(t sdkInstance, Bundle bundle) {
        sdkInstance.c().f(new d(0, sdkInstance, this, bundle));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void storePayload$lambda$17(t tVar, PushClickDialogTracker pushClickDialogTracker, Bundle bundle) {
        g.a(tVar.a(), 0, null, null, new c(pushClickDialogTracker, bundle, 1), 7);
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
        o.e(pushClickDialogTracker, tVar, new com.moengage.pushbase.internal.d(tVar, 1).i(bundle), 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String storePayload$lambda$17$lambda$16(PushClickDialogTracker pushClickDialogTracker, Bundle bundle) {
        return pushClickDialogTracker.tag + " storePayload(): " + bundle + SafeJsonPrimitive.NULL_CHAR;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        TraceMachine.startTracing("PushClickDialogTracker");
        try {
            TraceMachine.enterMethod(this._nr_trace, "PushClickDialogTracker#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "PushClickDialogTracker#onCreate", null);
        }
        try {
            super.onCreate(savedInstanceState);
            Lazy lazy = g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new a(this, 5), 7);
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
            this.extras = extras;
            j.c(this, extras);
            Bundle bundle = this.extras;
            if (bundle == null) {
                Intrinsics.l("extras");
                throw null;
            }
            in.swiggy.android.widget.grid.meals.view.di.a.B(bundle);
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
            Bundle bundle2 = this.extras;
            if (bundle2 == null) {
                Intrinsics.l("extras");
                throw null;
            }
            t tVarB = o.b(bundle2);
            if (tVarB == null) {
                SdkNotInitializedException sdkNotInitializedException = new SdkNotInitializedException("Instance not initialised.");
                TraceMachine.exitMethod();
                throw sdkNotInitializedException;
            }
            this.sdkInstance = tVarB;
            com.google.android.exoplayer2.text.pgs.c cVar = new com.google.android.exoplayer2.text.pgs.c(tVarB, 15);
            cVar.z(this);
            Bundle bundle3 = this.extras;
            if (bundle3 == null) {
                Intrinsics.l("extras");
                throw null;
            }
            bundle3.putBoolean("moe_re_notify", true);
            Bundle bundle4 = this.extras;
            if (bundle4 == null) {
                Intrinsics.l("extras");
                throw null;
            }
            bundle4.putString("moe_n_r_s", "moe_source_r_l_s");
            Bundle bundle5 = this.extras;
            if (bundle5 == null) {
                Intrinsics.l("extras");
                throw null;
            }
            if (!bundle5.containsKey("moe_action")) {
                finish();
            }
            Bundle bundle6 = this.extras;
            if (bundle6 == null) {
                Intrinsics.l("extras");
                throw null;
            }
            cVar.x(bundle6, this);
        } catch (Throwable th2) {
            Lazy lazy2 = g.f24176c;
            com.moengage.firebase.a.q(1, th2, null, new a(this, 6), 4);
            finish();
        }
        TraceMachine.exitMethod();
    }

    @Override // com.moengage.pushbase.internal.listener.a
    public void onDateDialogCancelled() {
        Lazy lazy = g.f24176c;
        com.moengage.firebase.a.q(0, null, null, new a(this, 0), 7);
        finish();
    }

    @Override // com.moengage.pushbase.internal.listener.a
    public void onDateSelected(final int year, final int month, final int day) {
        try {
            Lazy lazy = g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new Function0() { // from class: com.moengage.pushbase.activities.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PushClickDialogTracker.onDateSelected$lambda$2(this.f24664a, year, month, day);
                }
            }, 7);
            this.year = year;
            this.day = day;
            this.month = month;
            TimePickerFragment timePickerFragment = new TimePickerFragment();
            timePickerFragment.setTimeSelectedListener(this);
            timePickerFragment.show(getSupportFragmentManager(), "timePicker");
        } catch (Throwable th) {
            Lazy lazy2 = g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new a(this, 1), 4);
            finish();
        }
    }

    @Override // com.moengage.pushbase.internal.listener.b
    public void onDialogCancelled() {
        finish();
    }

    @Override // com.moengage.pushbase.internal.listener.b
    public void onItemSelected(long time) {
        try {
            Lazy lazy = g.f24176c;
            int i2 = 0;
            com.moengage.firebase.a.q(0, null, null, new b(this, time, i2), 7);
            if (time == -1) {
                DatePickerFragment datePickerFragment = new DatePickerFragment();
                Bundle bundle = this.extras;
                if (bundle == null) {
                    Intrinsics.l("extras");
                    throw null;
                }
                datePickerFragment.setArguments(bundle);
                datePickerFragment.setDateSelectedListener(this);
                datePickerFragment.show(getSupportFragmentManager(), "datePicker");
                return;
            }
            Intent intent = new Intent(getApplicationContext(), (Class<?>) MoEPushReceiver.class);
            Bundle bundle2 = this.extras;
            if (bundle2 == null) {
                Intrinsics.l("extras");
                throw null;
            }
            Bundle bundleB = com.moengage.core.internal.utils.d.b(bundle2);
            int iN = com.moengage.core.internal.utils.d.n();
            bundleB.putInt("remind_later_alarm_id", iN);
            intent.putExtras(bundleB);
            com.moengage.firebase.a.q(0, null, null, new c(this, bundleB, i2), 7);
            intent.setAction("MOE_ACTION_SHOW_NOTIFICATION");
            Bundle extras = intent.getExtras();
            if (extras != null) {
                t tVar = this.sdkInstance;
                if (tVar == null) {
                    Intrinsics.l("sdkInstance");
                    throw null;
                }
                storePayload(tVar, extras);
            }
            Context applicationContext = getApplicationContext();
            applicationContext.getClass();
            ((AlarmManager) getSystemService("alarm")).set(0, time, com.moengage.core.internal.utils.d.h(applicationContext, iN, intent));
            finish();
        } catch (Throwable th) {
            Lazy lazy2 = g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new a(this, 2), 4);
            finish();
        }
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

    @Override // com.moengage.pushbase.internal.listener.c
    public void onTimeDialogCancelled() {
        Lazy lazy = g.f24176c;
        com.moengage.firebase.a.q(0, null, null, new a(this, 3), 7);
        finish();
    }

    @Override // com.moengage.pushbase.internal.listener.c
    public void onTimeSelected(int hourOfDay, int minute) {
        int i2 = 1;
        try {
            Lazy lazy = g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.storage.database.b(this, hourOfDay, minute, i2), 7);
            Calendar calendar = Calendar.getInstance();
            calendar.set(this.year, this.month, this.day, hourOfDay, minute, 0);
            long timeInMillis = calendar.getTimeInMillis();
            com.moengage.firebase.a.q(0, null, null, new b(this, timeInMillis, i2), 7);
            Intent intent = new Intent(this, (Class<?>) MoEPushReceiver.class);
            Bundle bundle = this.extras;
            if (bundle == null) {
                Intrinsics.l("extras");
                throw null;
            }
            Bundle bundleB = com.moengage.core.internal.utils.d.b(bundle);
            bundleB.remove("moe_action_id");
            bundleB.remove("moe_action");
            com.moengage.firebase.a.q(0, null, null, new c(this, bundleB, 2), 7);
            int iN = com.moengage.core.internal.utils.d.n();
            bundleB.putInt("remind_later_alarm_id", iN);
            intent.putExtras(bundleB);
            intent.setAction("MOE_ACTION_SHOW_NOTIFICATION");
            Bundle extras = getIntent().getExtras();
            if (extras != null) {
                t tVar = this.sdkInstance;
                if (tVar == null) {
                    Intrinsics.l("sdkInstance");
                    throw null;
                }
                storePayload(tVar, extras);
            }
            Context applicationContext = getApplicationContext();
            applicationContext.getClass();
            ((AlarmManager) getSystemService("alarm")).set(0, timeInMillis, com.moengage.core.internal.utils.d.h(applicationContext, iN, intent));
            finish();
        } catch (Throwable th) {
            Lazy lazy2 = g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new a(this, 4), 4);
            finish();
        }
    }
}
