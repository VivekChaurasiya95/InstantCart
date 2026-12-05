package in.swiggy.android.screenshotcapture.internal.recording;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.facebook.appevents.iap.t;
import in.swiggy.android.screenshotcapture.kit.m;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.PropertyReference0;
import kotlinx.coroutines.g1;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f63110a;
    public final in.swiggy.android.screenshotcapture.internal.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.screenshotcapture.internal.config.a f63111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f63112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile h f63113e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f63114f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile String f63115g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f63116h;

    public d(dagger.a aVar, in.swiggy.android.screenshotcapture.internal.a aVar2, in.swiggy.android.screenshotcapture.internal.config.a aVar3) {
        aVar.getClass();
        aVar2.getClass();
        this.f63110a = aVar;
        this.b = aVar2;
        this.f63111c = aVar3;
        this.f63112d = new Handler(Looper.getMainLooper());
        this.f63115g = "unknown";
        this.f63116h = new c(this);
    }

    public final void a(Activity activity) {
        Window window;
        View decorView;
        if (!this.f63114f || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        h hVarB = b();
        if (hVarB.f63125f && hVarB.f63126g == activity) {
            return;
        }
        if (hVarB.f63125f && hVarB.f63126g == activity) {
            return;
        }
        hVarB.a();
        if (!((Boolean) hVarB.f63122c.invoke()).booleanValue() || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        hVarB.f63125f = true;
        int i2 = 0;
        hVarB.f63128i = false;
        hVarB.f63127h = 0L;
        hVarB.f63126g = activity;
        hVarB.f63130k = false;
        Iterator it = curtains.a.b().iterator();
        while (it.hasNext()) {
            Window windowA = curtains.h.a((View) it.next());
            if (windowA != null && hVarB.f63132m.add(windowA)) {
                Lazy lazy = curtains.internal.f.f27337d;
                t.B(windowA).N().add(hVarB.f63131l);
            }
        }
        curtains.a.a().add(hVarB.n);
        decorView.post(new e(hVarB, activity, i2));
        if (hVarB.f63129j) {
            return;
        }
        hVarB.f63129j = true;
        hVarB.f63124e.postDelayed(hVarB.o, ((in.swiggy.android.screenshotcapture.kit.a) ((PropertyReference0) hVarB.f63123d).get()).u);
    }

    public final h b() {
        h hVar = this.f63113e;
        if (hVar != null) {
            return hVar;
        }
        h hVar2 = new h(this.f63110a, new ScreenshotRecordingManager$ensureRecorder$1(1, this, d.class, "resolveScreenName", "resolveScreenName(Landroid/app/Activity;)Ljava/lang/String;", 0), new b(this, 2), new ScreenshotRecordingManager$ensureRecorder$3(this.f63111c, in.swiggy.android.screenshotcapture.internal.config.a.class, "current", "getCurrent()Lin/swiggy/android/screenshotcapture/kit/CaptureConfig;", 0));
        this.f63113e = hVar2;
        in.swiggy.android.screenshotcapture.internal.a aVar = this.b;
        c cVar = this.f63116h;
        aVar.getClass();
        cVar.getClass();
        aVar.b.addIfAbsent(cVar);
        return hVar2;
    }

    public final void c() {
        if (this.f63113e != null) {
            return;
        }
        d(new b(this, 0));
    }

    public final void d(Function0 function0) {
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = this.f63112d;
        if (looperMyLooper == handler.getLooper()) {
            function0.invoke();
        } else {
            handler.post(new androidx.compose.foundation.text.contextmenu.internal.c(9, function0));
        }
    }

    public final void e(final FragmentActivity fragmentActivity, String str) {
        str.getClass();
        this.f63115g = str;
        if (this.f63114f) {
            return;
        }
        this.f63114f = true;
        d(new Function0() { // from class: in.swiggy.android.screenshotcapture.internal.recording.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Activity activity = fragmentActivity;
                d dVar = this;
                if (activity != null) {
                    in.swiggy.android.screenshotcapture.internal.a aVar = dVar.b;
                    aVar.getClass();
                    if (!activity.isFinishing() && !activity.isDestroyed() && aVar.f62997a.get() == null) {
                        aVar.f62997a = new WeakReference(activity);
                    }
                }
                if (dVar.f63114f) {
                    dVar.b();
                    Activity activity2 = (Activity) dVar.b.f62997a.get();
                    if (activity2 == null || activity2.isFinishing() || activity2.isDestroyed()) {
                        activity2 = null;
                    }
                    if (activity2 != null) {
                        dVar.a(activity2);
                    }
                }
                return Unit.f87273a;
            }
        });
    }

    public final void f() {
        if (this.f63114f) {
            this.f63114f = false;
            g1 g1Var = (g1) ((in.swiggy.android.screenshotcapture.internal.b) ((m) this.f63110a.get())).f63009m.getAndSet(null);
            if (g1Var != null) {
                g1Var.e(null);
            }
            d(new b(this, 1));
        }
    }
}
