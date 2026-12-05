package androidx.compose.animation;

import android.app.Activity;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.camera.camera2.internal.f2;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.lifecycle.LifecycleOwner;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements androidx.compose.runtime.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2704a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2705c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2706d;

    public /* synthetic */ e(int i2, Object obj, Object obj2, Object obj3) {
        this.f2704a = i2;
        this.f2705c = obj;
        this.b = obj2;
        this.f2706d = obj3;
    }

    @Override // androidx.compose.runtime.c0
    public final void dispose() {
        int i2 = this.f2704a;
        Object obj = this.f2706d;
        Object obj2 = this.b;
        Object obj3 = this.f2705c;
        switch (i2) {
            case 0:
                ((SnapshotStateList) obj3).remove(obj2);
                ((l) obj).f2806e.k(obj2);
                break;
            case 1:
                androidx.compose.runtime.saveable.d dVar = (androidx.compose.runtime.saveable.d) obj3;
                androidx.compose.runtime.saveable.i iVar = (androidx.compose.runtime.saveable.i) obj;
                if (dVar.b.k(obj2) == iVar) {
                    Map map = dVar.f6677a;
                    Map mapC = iVar.c();
                    if (!mapC.isEmpty()) {
                        map.put(obj2, mapC);
                    } else {
                        map.remove(obj2);
                    }
                }
                break;
            case 2:
                Activity activity = (Activity) obj3;
                if (activity != null) {
                    in.swiggy.android.perfkit.jankstats.b bVar = in.swiggy.android.perfkit.jankstats.b.f61864a;
                    in.swiggy.android.perfkit.jankstats.b.b(activity, (in.swiggy.android.perfkit.jankstats.d) obj);
                }
                View view = (View) obj2;
                view.getClass();
                View rootView = view.getRootView();
                Object tag = rootView.getTag(androidx.metrics.performance.l.metricsStateHolder);
                if (tag == null) {
                    tag = new androidx.metrics.performance.j();
                    rootView.setTag(androidx.metrics.performance.l.metricsStateHolder, tag);
                }
                f2 f2Var = ((androidx.metrics.performance.j) tag).f10936a;
                if (f2Var != null) {
                    Iterator it = in.swiggy.android.perfmetrics.i.f62129a.iterator();
                    while (it.hasNext()) {
                        f2Var.d0((String) it.next());
                    }
                }
                break;
            case 3:
                AccessibilityManager accessibilityManager = (AccessibilityManager) obj3;
                accessibilityManager.removeAccessibilityStateChangeListener((in.swiggy.android.search.query.compose.k) obj2);
                accessibilityManager.removeTouchExplorationStateChangeListener((in.swiggy.android.search.query.compose.l) obj);
                break;
            case 4:
                com.google.android.exoplayer2.r rVar = (com.google.android.exoplayer2.r) obj3;
                rVar.l((in.swiggy.android.widget.animated.carousel.compose.n) obj2);
                rVar.Q((in.swiggy.android.mxn.feature.home.video.d) obj);
                rVar.release();
                break;
            default:
                ((LifecycleOwner) obj3).getLifecycle().removeObserver((in.swiggy.android.widget.cart.crouton.compose.q) obj2);
                kotlinx.coroutines.g1 g1Var = (kotlinx.coroutines.g1) ((androidx.compose.runtime.h1) obj).getValue();
                if (g1Var != null) {
                    g1Var.e(null);
                }
                break;
        }
    }
}
