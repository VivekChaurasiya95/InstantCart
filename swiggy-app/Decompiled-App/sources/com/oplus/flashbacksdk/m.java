package com.oplus.flashbacksdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import com.google.android.gms.measurement.internal.v;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.HashMap;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final class m {
    public static int p;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f25086e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f25087f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p f25088g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Context f25093l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final FlashViews f25094m;
    public final boolean n;
    public static final Handler o = new Handler(Looper.getMainLooper());
    public static final Lazy q = LazyKt.lazy(FlashViewsManager$Companion$FEATURE$2.b);
    public static final Lazy r = LazyKt.lazy(FlashViewsManager$Companion$SETTINGS_FLASH_VIEWS_ENABLE$2.b);
    public static final Lazy s = LazyKt.lazy(FlashViewsManager$Companion$AOD_FEATURE$2.b);
    public static final Lazy t = LazyKt.lazy(FlashViewsManager$Companion$AOD_SCENE_FEATURE$2.b);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f25083a = new Object();
    public final Object b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedList f25084c = new LinkedList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f25089h = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k f25090i = new k(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final l f25091j = new l(this);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final j f25092k = new j(this);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f25085d = true;

    public m(Context context, FlashViews flashViews, boolean z, v vVar) throws PackageManager.NameNotFoundException {
        this.f25093l = context;
        this.f25094m = flashViews;
        this.n = z;
        p = (p + 1) % 16;
        new Thread(new i(this), "FlashViewSdk@" + p).start();
        if (this.f25085d && !this.f25086e) {
            Intent intent = new Intent();
            Lazy lazy = q.f25097a;
            intent.setPackage((String) lazy.getF87262a());
            intent.setAction((String) q.b.getF87262a());
            intent.setComponent(new ComponentName((String) lazy.getF87262a(), (String) q.f25098c.getF87262a()));
            intent.putExtra(AnalyticsAttribute.APP_NAME_ATTRIBUTE, this.f25093l.getPackageName());
            intent.putExtra("appVersionName", this.f25093l.getPackageManager().getPackageInfo(this.f25093l.getPackageName(), 0).versionName);
            if (Build.VERSION.SDK_INT >= 28) {
                PackageInfo packageInfo = this.f25093l.getPackageManager().getPackageInfo(this.f25093l.getPackageName(), 0);
                packageInfo.getClass();
                intent.putExtra("appVersionCode", String.valueOf(packageInfo.getLongVersionCode()));
            }
            Context context2 = this.f25093l;
            if (this.f25086e) {
                return;
            }
            try {
                context2.bindService(intent, this.f25092k, 1);
            } catch (Throwable th) {
                LogInstrumentation.e("FlashViews", "Service bind failed: " + th);
            }
        }
    }

    public final void a() {
        if (this.f25085d) {
            p pVar = this.f25088g;
            if (pVar != null) {
                l lVar = this.f25091j;
                n nVar = (n) pVar;
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.oplus.flashbacksdk.IViewsService");
                    if (lVar == null) {
                        lVar = null;
                    }
                    parcelObtain.writeStrongBinder(lVar);
                    if (!nVar.f25095a.transact(4, parcelObtain, null, 1)) {
                        int i2 = o.f25096a;
                    }
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }
            g(this.f25093l, false);
        }
    }

    public final boolean b() {
        return this.f25087f;
    }

    public final void c(Function0 function0) {
        synchronized (this.b) {
            if (!this.f25086e && this.f25084c.size() >= 999) {
                LogInstrumentation.w("FlashViews", "too much view actions waiting to be executed, ignore!");
            } else {
                this.f25084c.add(function0);
                this.b.notify();
            }
        }
    }

    public final void d(String str) {
        if (!this.f25085d) {
            androidx.compose.ui.unit.a.v("service is not init, setContentText(", str, ") failed!", "FlashViews");
            return;
        }
        if (str.length() > 32) {
            androidx.compose.ui.unit.a.v("setContentText(", str, ") failed, for text over length!", "FlashViews");
            return;
        }
        FlashViewsManager$TextAction flashViewsManager$TextAction = new FlashViewsManager$TextAction();
        flashViewsManager$TextAction.f25076a = 6;
        flashViewsManager$TextAction.b = str;
        if (this.f25085d) {
            c(new FlashViewsManager$addViewAction$1(this, flashViewsManager$TextAction));
        }
    }

    public final void e(String str) {
        if (!this.f25085d) {
            androidx.compose.ui.unit.a.v("service is not init, setTitle(", str, ") failed!", "FlashViews");
            return;
        }
        if (str.length() > 16) {
            androidx.compose.ui.unit.a.v("setTitle(", str, ") failed, for text over length!", "FlashViews");
            return;
        }
        FlashViewsManager$TextAction flashViewsManager$TextAction = new FlashViewsManager$TextAction();
        flashViewsManager$TextAction.f25076a = 5;
        flashViewsManager$TextAction.b = str;
        if (this.f25085d) {
            c(new FlashViewsManager$addViewAction$1(this, flashViewsManager$TextAction));
        }
    }

    public final void f() {
        if (this.f25085d) {
            c(new Function0<Object>() { // from class: com.oplus.flashbacksdk.FlashViewsManager$showViews$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    m mVar = this.b;
                    p pVar = mVar.f25088g;
                    if (pVar == null) {
                        return Integer.valueOf(LogInstrumentation.e("FlashViews", "service already bind but is null."));
                    }
                    l lVar = mVar.f25091j;
                    n nVar = (n) pVar;
                    Parcel parcelObtain = Parcel.obtain();
                    try {
                        parcelObtain.writeInterfaceToken("com.oplus.flashbacksdk.IViewsService");
                        if (lVar == null) {
                            lVar = null;
                        }
                        parcelObtain.writeStrongBinder(lVar);
                        if (!nVar.f25095a.transact(2, parcelObtain, null, 1)) {
                            int i2 = o.f25096a;
                        }
                        return Unit.f87273a;
                    } finally {
                        parcelObtain.recycle();
                    }
                }
            });
        }
    }

    public final void g(Context context, boolean z) {
        this.f25087f = true;
        if (this.f25086e || z) {
            this.f25086e = false;
            this.f25085d = false;
            try {
                LogInstrumentation.d("FlashViews", "unbindService");
                context.unbindService(this.f25092k);
            } catch (Throwable th) {
                LogInstrumentation.e("FlashViews", "unbindService failed: " + th);
            }
            synchronized (this.b) {
                this.b.notify();
            }
        }
    }
}
