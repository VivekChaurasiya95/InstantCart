package in.swiggy.android.dodigitalmenu.liveupdate;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.TraceMachine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dodigitalmenu.ui.activity.DoDigitalMenuActivity;
import in.swiggy.android.notificationkit.pushnotification.h;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/dodigitalmenu/liveupdate/DigitalMenuLiveTapActivity;", "Landroid/app/Activity;", "<init>", "()V", "Companion", "in/swiggy/android/dodigitalmenu/liveupdate/e", "do-digital-menu"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class DigitalMenuLiveTapActivity extends Activity implements TraceFieldInterface {

    @NotNull
    public static final e Companion = new e();

    /* JADX WARN: Code duplicated, block: B:8:0x0010  */
    public final void a(Uri uri) {
        Object failure;
        boolean z;
        Object failure2;
        WeakReference weakReference = f.b;
        Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
        boolean z2 = true;
        if (activity == null) {
            activity = null;
        } else {
            in.swiggy.android.swiggylynx.liveupdate.a aVar = com.facebook.appevents.f.f16030c;
            if (!(activity instanceof DoDigitalMenuActivity) && (aVar == null || !(activity instanceof LynxActivity))) {
                activity = null;
            }
        }
        if (activity == null || activity.isFinishing()) {
            activity = null;
        }
        in.swiggy.android.swiggylynx.liveupdate.a aVar2 = com.facebook.appevents.f.f16030c;
        boolean zBooleanValue = false;
        if (activity != null) {
            if (aVar2 != null && ((z = activity instanceof LynxActivity))) {
                LynxActivity lynxActivity = z ? (LynxActivity) activity : null;
                if (lynxActivity != null) {
                    try {
                        k kVar = Result.b;
                        if (lynxActivity.J0().a(new Intent("android.intent.action.VIEW", uri), lynxActivity, true) == null) {
                            z2 = false;
                        }
                        failure2 = Boolean.valueOf(z2);
                    } catch (Throwable th) {
                        k kVar2 = Result.b;
                        failure2 = new Result.Failure(th);
                    }
                    Object obj = Boolean.FALSE;
                    if (failure2 instanceof Result.Failure) {
                        failure2 = obj;
                    }
                    zBooleanValue = ((Boolean) failure2).booleanValue();
                }
            } else if (activity instanceof DoDigitalMenuActivity) {
                DoDigitalMenuActivity doDigitalMenuActivity = (DoDigitalMenuActivity) activity;
                try {
                    k kVar3 = Result.b;
                    in.swiggy.android.deeplink.c cVar = doDigitalMenuActivity.o;
                    if (cVar == null) {
                        Intrinsics.l("deeplinkHandler");
                        throw null;
                    }
                    if (cVar.a(new Intent("android.intent.action.VIEW", uri), doDigitalMenuActivity, true) == null) {
                        z2 = false;
                    }
                    failure = Boolean.valueOf(z2);
                    Object obj2 = Boolean.FALSE;
                    if (failure instanceof Result.Failure) {
                        failure = obj2;
                    }
                    zBooleanValue = ((Boolean) failure).booleanValue();
                } catch (Throwable th2) {
                    k kVar4 = Result.b;
                    failure = new Result.Failure(th2);
                }
            }
        }
        if (zBooleanValue) {
            return;
        }
        startActivity(new Intent("android.intent.action.VIEW", uri).setPackage(getPackageName()).addFlags(268435456));
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        Object failure;
        Object failure2;
        Object failure3;
        TraceMachine.startTracing("DigitalMenuLiveTapActivity");
        try {
            TraceMachine.enterMethod(null, "DigitalMenuLiveTapActivity#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "DigitalMenuLiveTapActivity#onCreate", null);
        }
        super.onCreate(bundle);
        try {
            k kVar = Result.b;
            Intent intent = getIntent();
            intent.getClass();
            failure = Boolean.valueOf(o.w(this, intent));
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            w.l("DMLiveTapActivity", thA);
            Context applicationContext = getApplicationContext();
            applicationContext.getClass();
            com.bumptech.glide.d.H(applicationContext, new h("tap_dispatch", thA.getMessage()));
            failure = Boolean.FALSE;
        }
        if (!((Boolean) failure).booleanValue()) {
            String stringExtra = getIntent().getStringExtra("deeplink");
            if (stringExtra == null) {
                stringExtra = "";
            }
            try {
                failure2 = Uri.parse(stringExtra);
            } catch (Throwable th2) {
                k kVar3 = Result.b;
                failure2 = new Result.Failure(th2);
            }
            Uri uri = (Uri) (failure2 instanceof Result.Failure ? null : failure2);
            if (uri != null) {
                try {
                    if (com.bumptech.glide.f.B(stringExtra)) {
                        Intent intent2 = new Intent("android.intent.action.VIEW", uri);
                        intent2.setComponent(new ComponentName(this, (Class<?>) DoDigitalMenuActivity.class));
                        intent2.addFlags(872415232);
                        startActivity(intent2);
                    } else {
                        a(uri);
                    }
                    overridePendingTransition(0, 0);
                    failure3 = Unit.f87273a;
                } catch (Throwable th3) {
                    k kVar4 = Result.b;
                    failure3 = new Result.Failure(th3);
                }
                Throwable thA2 = Result.a(failure3);
                if (thA2 != null) {
                    w.l("DMLiveTapActivity", thA2);
                    Context applicationContext2 = getApplicationContext();
                    applicationContext2.getClass();
                    com.bumptech.glide.d.H(applicationContext2, new h("forward_dm", thA2.getMessage()));
                }
            }
        }
        finish();
        TraceMachine.exitMethod();
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped(isChangingConfigurations());
    }
}
