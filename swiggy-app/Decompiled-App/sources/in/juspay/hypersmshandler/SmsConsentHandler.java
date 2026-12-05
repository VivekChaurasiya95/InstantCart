package in.juspay.hypersmshandler;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p001authapiphone.zzab;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.concurrency.b;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hyper.constants.LogSubCategory;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lin/juspay/hypersmshandler/SmsConsentHandler;", "Landroid/content/BroadcastReceiver;", "Companion", "hyper-sms-handler_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class SmsConsentHandler extends BroadcastReceiver {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ExecutorService f27715e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SmsComponents f27716a;
    public Intent b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f27717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Runnable f27718d;

    static {
        new Companion(0);
        f27715e = Executors.newSingleThreadExecutor();
    }

    public SmsConsentHandler(SmsComponents smsComponents) {
        smsComponents.getClass();
        this.f27716a = smsComponents;
        this.f27717c = smsComponents.getContext();
        f27715e.execute(new a(this, 0));
    }

    public static final void a(SmsConsentHandler smsConsentHandler) {
        smsConsentHandler.getClass();
        smsConsentHandler.b();
        IntentFilter intentFilter = new IntentFilter("com.google.android.gms.auth.api.phone.SMS_RETRIEVED");
        int i2 = Build.VERSION.SDK_INT;
        Context context = smsConsentHandler.f27717c;
        if (i2 >= 33) {
            context.registerReceiver(smsConsentHandler, intentFilter, 2);
        } else {
            context.registerReceiver(smsConsentHandler, intentFilter);
        }
    }

    public abstract void a();

    public final void b() {
        final Tracker tracker = this.f27716a.getTracker();
        Task<Void> taskStartSmsUserConsent = new zzab(this.f27717c).startSmsUserConsent(null);
        taskStartSmsUserConsent.getClass();
        taskStartSmsUserConsent.g(new app.rive.runtime.kotlin.a(3, new Function1<Void, Unit>() { // from class: in.juspay.hypersmshandler.SmsConsentHandler$startListener$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                tracker.trackAction("system", "debug", "sms_consent", "sms_consent_listener", "SmsConsent listener started successfully");
                return Unit.f87273a;
            }
        }));
        taskStartSmsUserConsent.d(new b(tracker, 6));
    }

    public final void c() {
        f27715e.execute(new a(this, 1));
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Bundle extras;
        context.getClass();
        intent.getClass();
        try {
            if ("com.google.android.gms.auth.api.phone.SMS_RETRIEVED".equals(intent.getAction()) && (extras = intent.getExtras()) != null) {
                Status status = (Status) extras.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS");
                int i2 = status != null ? status.f20591a : 16;
                if (i2 != 0) {
                    if (i2 != 15) {
                        return;
                    }
                    a();
                } else {
                    this.b = (Intent) extras.getParcelable("com.google.android.gms.auth.api.phone.EXTRA_CONSENT_INTENT");
                    Runnable runnable = this.f27718d;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
            }
        } catch (Exception e2) {
            this.f27716a.getTracker().trackAndLogException("SmsConsentHandler", "lifecycle", "system", "broadcast_receiver", "SmsConsentHandler onReceive exception", e2);
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lin/juspay/hypersmshandler/SmsConsentHandler$Companion;", "", "()V", "LOG_TAG", "", "smsConsentPool", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "hyper-sms-handler_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        private Companion() {
        }
    }

    public static final void a(Function1 function1, Object obj) {
        function1.getClass();
        function1.invoke(obj);
    }

    public static final void a(Tracker tracker, Exception exc) {
        tracker.getClass();
        exc.getClass();
        tracker.trackAndLogException("SmsConsentHandler", LogCategory.API_CALL, LogSubCategory.ApiCall.SDK, "sms_consent", "SmsConsent listener failed to start", exc);
    }

    public static final void b(SmsConsentHandler smsConsentHandler) {
        smsConsentHandler.getClass();
        try {
            smsConsentHandler.f27717c.unregisterReceiver(smsConsentHandler);
        } catch (Exception unused) {
        }
    }
}
