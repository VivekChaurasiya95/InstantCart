package coil.util;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Unit;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13429a;
    public final WeakReference b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final coil.network.d f13430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f13431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f13432e;

    public m(coil.g gVar, Context context) {
        coil.network.d aVar;
        this.f13429a = context;
        this.b = new WeakReference(gVar);
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
        if (connectivityManager == null || androidx.compose.ui.graphics.b.a(context, "android.permission.ACCESS_NETWORK_STATE") != 0) {
            aVar = new in.swiggy.android.discovery.sheets.a(15);
        } else {
            try {
                aVar = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(connectivityManager, this);
            } catch (Exception unused) {
                aVar = new in.swiggy.android.discovery.sheets.a(15);
            }
        }
        this.f13430c = aVar;
        this.f13431d = aVar.d();
        this.f13432e = new AtomicBoolean(false);
        this.f13429a.registerComponentCallbacks(this);
    }

    public final void a() {
        if (this.f13432e.getAndSet(true)) {
            return;
        }
        this.f13429a.unregisterComponentCallbacks(this);
        this.f13430c.shutdown();
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        if (((coil.g) this.b.get()) == null) {
            a();
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        onTrimMemory(80);
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i2) {
        Unit unit;
        coil.memory.b bVar;
        coil.g gVar = (coil.g) this.b.get();
        if (gVar == null) {
            unit = null;
        } else {
            Lazy lazy = gVar.b;
            if (lazy != null && (bVar = (coil.memory.b) lazy.getF87262a()) != null) {
                bVar.f13293a.c(i2);
                coil.memory.f fVar = bVar.b;
                synchronized (fVar) {
                    if (i2 >= 10 && i2 != 20) {
                        fVar.a();
                    }
                }
            }
            unit = Unit.f87273a;
        }
        if (unit == null) {
            a();
        }
    }
}
