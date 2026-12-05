package androidx.work.impl.foreground;

import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleService;
import androidx.work.impl.q;
import androidx.work.impl.utils.d;
import androidx.work.r;
import com.google.common.util.concurrent.h;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public class SystemForegroundService extends LifecycleService {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f12590d = r.g("SystemFgService");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f12591a;
    public a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public NotificationManager f12592c;

    public final void a() {
        this.f12592c = (NotificationManager) getApplicationContext().getSystemService("notification");
        a aVar = new a(getApplicationContext());
        this.b = aVar;
        if (aVar.f12601i != null) {
            r.e().c(a.f12593j, "A callback already exists.");
        } else {
            aVar.f12601i = this;
        }
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        a();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.b.f();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final int onStartCommand(Intent intent, int i2, int i3) {
        super.onStartCommand(intent, i2, i3);
        boolean z = this.f12591a;
        boolean z2 = false;
        String str = f12590d;
        if (z) {
            r.e().f(str, "Re-initializing SystemForegroundService after a request to shut-down.");
            this.b.f();
            a();
            this.f12591a = false;
        }
        if (intent == null) {
            return 3;
        }
        a aVar = this.b;
        aVar.getClass();
        String str2 = a.f12593j;
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            r.e().f(str2, "Started foreground service " + intent);
            aVar.b.a(new h(aVar, intent.getStringExtra("KEY_WORKSPEC_ID"), z2, 4));
            aVar.d(intent);
            return 3;
        }
        if ("ACTION_NOTIFY".equals(action)) {
            aVar.d(intent);
            return 3;
        }
        if (!"ACTION_CANCEL_WORK".equals(action)) {
            if (!"ACTION_STOP_FOREGROUND".equals(action)) {
                return 3;
            }
            r.e().f(str2, "Stopping foreground service");
            SystemForegroundService systemForegroundService = aVar.f12601i;
            if (systemForegroundService == null) {
                return 3;
            }
            systemForegroundService.f12591a = true;
            r.e().a(str, "Shutting down.");
            if (Build.VERSION.SDK_INT >= 26) {
                systemForegroundService.stopForeground(true);
            }
            systemForegroundService.stopSelf();
            return 3;
        }
        r.e().f(str2, "Stopping foreground work for " + intent);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return 3;
        }
        q qVar = aVar.f12594a;
        UUID uuidFromString = UUID.fromString(stringExtra);
        qVar.getClass();
        d.c(qVar, uuidFromString);
        return 3;
    }

    @Override // android.app.Service
    public final void onTimeout(int i2) {
        if (Build.VERSION.SDK_INT >= 35) {
            return;
        }
        this.b.g(Barcode.FORMAT_PDF417);
    }

    public final void onTimeout(int i2, int i3) {
        this.b.g(i3);
    }
}
