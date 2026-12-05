package androidx.compose.ui.platform;

import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p2 implements LifecycleEventObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8117a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p2(Object obj, int i2) {
        this.f8117a = i2;
        this.b = obj;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        int i2 = this.f8117a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                a aVar = (a) obj;
                if (event == Lifecycle.Event.ON_DESTROY) {
                    aVar.e();
                }
                break;
            case 1:
                androidx.navigation.fragment.g gVar = (androidx.navigation.fragment.g) obj;
                lifecycleOwner.getClass();
                event.getClass();
                if (event == Lifecycle.Event.ON_DESTROY) {
                    Fragment fragment = (Fragment) lifecycleOwner;
                    Object obj2 = null;
                    for (Object obj3 : (Iterable) gVar.b().f11063f.f87960a.getValue()) {
                        if (Intrinsics.e(((androidx.navigation.l) obj3).f11053f, fragment.getTag())) {
                            obj2 = obj3;
                        }
                    }
                    androidx.navigation.l lVar = (androidx.navigation.l) obj2;
                    if (lVar != null) {
                        if (androidx.navigation.fragment.g.n()) {
                            Log.v("FragmentNavigator", "Marking transition complete for entry " + lVar + " due to fragment " + lifecycleOwner + " lifecycle reaching DESTROYED");
                        }
                        gVar.b().c(lVar);
                    }
                }
                break;
            case 2:
                androidx.navigation.internal.h hVar = (androidx.navigation.internal.h) obj;
                lifecycleOwner.getClass();
                event.getClass();
                hVar.p = event.getTargetState();
                if (hVar.f11026c != null) {
                    for (androidx.navigation.l lVar2 : CollectionsKt.G0(hVar.f11029f)) {
                        lVar2.getClass();
                        androidx.navigation.internal.c cVar = lVar2.f11055h;
                        cVar.getClass();
                        androidx.navigation.l lVar3 = cVar.f11001a;
                        Lifecycle.State targetState = event.getTargetState();
                        targetState.getClass();
                        lVar3.f11051d = targetState;
                        cVar.f11003d = event.getTargetState();
                        cVar.b();
                    }
                }
                break;
            default:
                androidx.savedstate.internal.a aVar2 = (androidx.savedstate.internal.a) obj;
                lifecycleOwner.getClass();
                event.getClass();
                if (event == Lifecycle.Event.ON_START) {
                    aVar2.f11937h = true;
                } else if (event == Lifecycle.Event.ON_STOP) {
                    aVar2.f11937h = false;
                }
                break;
        }
    }
}
