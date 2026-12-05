package in.swiggy.android.screenshotcapture.internal.recording;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.Window;
import com.facebook.appevents.iap.t;
import in.swiggy.android.screenshotcapture.kit.m;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.g1;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f63121a;
    public final Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f63122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f63123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f63124e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f63125f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile Activity f63126g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f63127h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f63128i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f63129j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile boolean f63130k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final g f63131l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Set f63132m;
    public final com.mixpanel.android.sessionreplay.e n;
    public final f o;

    public h(dagger.a aVar, Function1 function1, b bVar, Function0 function0) {
        aVar.getClass();
        this.f63121a = aVar;
        this.b = function1;
        this.f63122c = bVar;
        this.f63123d = function0;
        this.f63124e = new Handler(Looper.getMainLooper());
        this.f63131l = new g(this);
        this.f63132m = Collections.newSetFromMap(new WeakHashMap());
        this.n = new com.mixpanel.android.sessionreplay.e(this, 2);
        this.o = new f(this);
    }

    public final void a() {
        if (this.f63125f) {
            g1 g1Var = (g1) ((in.swiggy.android.screenshotcapture.internal.b) ((m) this.f63121a.get())).f63009m.getAndSet(null);
            if (g1Var != null) {
                g1Var.e(null);
            }
            this.f63125f = false;
            if (this.f63129j) {
                this.f63129j = false;
                this.f63124e.removeCallbacks(this.o);
            }
            curtains.a.a().remove(this.n);
            Set<Window> set = this.f63132m;
            set.getClass();
            for (Window window : set) {
                window.getClass();
                Lazy lazy = curtains.h.f27330a;
                Lazy lazy2 = curtains.internal.f.f27337d;
                t.B(window).N().remove(this.f63131l);
            }
            this.f63132m.clear();
            this.f63130k = false;
            this.f63126g = null;
        }
    }
}
