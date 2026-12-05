package in.swiggy.android.feature.homevideopopup;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import coil.request.o;
import com.google.android.exoplayer2.e0;
import com.google.android.exoplayer2.v0;
import com.google.android.exoplayer2.x0;
import in.swiggy.android.commonsui.exoplayer.f;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements LifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f49130a;
    public final in.swiggy.android.customisationsheets.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e0 f49131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public f f49132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f49133e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f49134f;

    public d(o oVar, in.swiggy.android.customisationsheets.analytics.interfaces.a aVar) {
        oVar.getClass();
        this.f49130a = oVar;
        this.b = aVar;
        this.f49133e = true;
        this.f49134f = "";
    }

    public final String a() {
        v0 v0Var;
        e0 e0Var = this.f49131c;
        if (e0Var == null) {
            Intrinsics.l("player");
            throw null;
        }
        x0 x0VarI = e0Var.i();
        Object obj = (x0VarI == null || (v0Var = x0VarI.b) == null) ? null : v0Var.f19776f;
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        f fVar = this.f49132d;
        if (fVar != null) {
            fVar.a();
        }
        this.f49132d = null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        e0 e0Var = this.f49131c;
        if (e0Var == null) {
            Intrinsics.l("player");
            throw null;
        }
        this.f49133e = e0Var.H();
        e0 e0Var2 = this.f49131c;
        if (e0Var2 != null) {
            e0Var2.v(false);
        } else {
            Intrinsics.l("player");
            throw null;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        e0 e0Var = this.f49131c;
        if (e0Var != null) {
            e0Var.v(this.f49133e);
        } else {
            Intrinsics.l("player");
            throw null;
        }
    }
}
