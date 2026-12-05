package androidx.activity;

import android.util.Log;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements LifecycleEventObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f162a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f163c;

    public /* synthetic */ f(int i2, Object obj, Object obj2) {
        this.f162a = i2;
        this.b = obj;
        this.f163c = obj2;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        int i2 = this.f162a;
        Object obj = this.f163c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ComponentActivity.r0((i0) obj2, (ComponentActivity) obj, lifecycleOwner, event);
                break;
            default:
                androidx.navigation.fragment.g gVar = (androidx.navigation.fragment.g) obj2;
                androidx.navigation.l lVar = (androidx.navigation.l) obj;
                lifecycleOwner.getClass();
                event.getClass();
                if (event == Lifecycle.Event.ON_RESUME && ((List) gVar.b().f11062e.f87960a.getValue()).contains(lVar)) {
                    if (androidx.navigation.fragment.g.n()) {
                        Log.v("FragmentNavigator", "Marking transition complete for entry " + lVar + " due to fragment " + lifecycleOwner + " view lifecycle reaching RESUMED");
                    }
                    gVar.b().c(lVar);
                }
                if (event == Lifecycle.Event.ON_DESTROY) {
                    if (androidx.navigation.fragment.g.n()) {
                        Log.v("FragmentNavigator", "Marking transition complete for entry " + lVar + " due to fragment " + lifecycleOwner + " view lifecycle reaching DESTROYED");
                    }
                    gVar.b().c(lVar);
                }
                break;
        }
    }
}
