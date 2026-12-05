package in.swiggy.android;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.Window;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.discovery.fragment.DiscoveryFragment;
import in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment;
import in.swiggy.android.feature.collection.CollectionActivity;
import java.lang.ref.WeakReference;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CommonAppApplication f55357a;

    public k(CommonAppApplication commonAppApplication) {
        this.f55357a = commonAppApplication;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        CommonAppApplication commonAppApplication = this.f55357a;
        if (commonAppApplication.W.get()) {
            return;
        }
        Window window = activity.getWindow();
        window.getClass();
        com.facebook.internal.x.N(window, new j(commonAppApplication, 0));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        activity.getClass();
        in.swiggy.android.perfkit.jankstats.b bVar = in.swiggy.android.perfkit.jankstats.b.f61864a;
        String strC = in.swiggy.android.perfkit.jankstats.b.c(activity);
        com.moengage.core.internal.cache.b bVar2 = in.swiggy.android.perfkit.jankstats.b.f61868f;
        bVar2.getClass();
        bVar2.f23997a.remove(strC);
        in.swiggy.android.perfkit.jankstats.b.b.remove(strC);
        CommonAppApplication commonAppApplication = this.f55357a;
        if (Intrinsics.e(commonAppApplication.Q.get(), activity)) {
            commonAppApplication.Q.clear();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        activity.getClass();
        in.swiggy.android.perfkit.jankstats.b bVar = in.swiggy.android.perfkit.jankstats.b.f61864a;
        com.moengage.core.internal.cache.b bVar2 = in.swiggy.android.perfkit.jankstats.b.f61868f;
        String strC = in.swiggy.android.perfkit.jankstats.b.c(activity);
        bVar2.getClass();
        bVar2.f23997a.remove(strC);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        LifecycleOwner lifecycleOwnerC;
        in.swiggy.android.discovery.utils.locationdefaulting.a aVar;
        LifecycleOwner lifecycleOwnerC2;
        activity.getClass();
        in.swiggy.android.perfkit.jankstats.b bVar = in.swiggy.android.perfkit.jankstats.b.f61864a;
        String strC = in.swiggy.android.perfkit.jankstats.b.c(activity);
        com.moengage.core.internal.cache.b bVar2 = in.swiggy.android.perfkit.jankstats.b.f61868f;
        bVar2.getClass();
        bVar2.f23997a.put(strC, new WeakReference(activity));
        in.swiggy.android.perfkit.jankstats.internal.i iVar = in.swiggy.android.perfkit.jankstats.b.f61866d;
        if (iVar != null) {
            in.swiggy.android.perfkit.jankstats.b.e(new androidx.compose.foundation.relocation.f(7, strC, activity, iVar));
        }
        this.f55357a.Q = new WeakReference(activity);
        CommonAppApplication commonAppApplication = this.f55357a;
        Set set = in.swiggy.android.utils.locationdefaulting.b.f68075a;
        set.getClass();
        try {
            if (com.google.android.gms.dynamite.f.f20944j) {
                in.swiggy.android.discovery.utils.locationdefaulting.a aVar2 = activity instanceof in.swiggy.android.discovery.utils.locationdefaulting.a ? (in.swiggy.android.discovery.utils.locationdefaulting.a) activity : null;
                if (aVar2 != null) {
                    aVar2.d1();
                }
                if (activity instanceof in.swiggy.android.discovery.interfaces.h) {
                    Object obj = ((HomeActivity) ((in.swiggy.android.discovery.interfaces.h) activity)).t1().get();
                    obj.getClass();
                    LifecycleOwner lifecycleOwnerC3 = ((in.swiggy.android.mvvm.home.services.j) obj).c();
                    if (lifecycleOwnerC3 != null) {
                        if (lifecycleOwnerC3 instanceof in.swiggy.android.discovery.interfaces.j) {
                            in.swiggy.android.discovery.services.y yVarB1 = ((DiscoveryWrapperFragment) ((in.swiggy.android.discovery.interfaces.j) lifecycleOwnerC3)).B1();
                            if (yVarB1 != null && (lifecycleOwnerC2 = yVarB1.c()) != null) {
                                aVar = lifecycleOwnerC2 instanceof in.swiggy.android.discovery.utils.locationdefaulting.a ? (in.swiggy.android.discovery.utils.locationdefaulting.a) lifecycleOwnerC2 : null;
                                if (aVar != null) {
                                    aVar.d1();
                                }
                            }
                        } else {
                            aVar = lifecycleOwnerC3 instanceof in.swiggy.android.discovery.utils.locationdefaulting.a ? (in.swiggy.android.discovery.utils.locationdefaulting.a) lifecycleOwnerC3 : null;
                            if (aVar != null) {
                                aVar.d1();
                            }
                        }
                    }
                } else if (activity instanceof CollectionActivity) {
                    FragmentManager supportFragmentManager = ((CollectionActivity) activity).getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    LifecycleOwner lifecycleOwnerFindFragmentByTag = supportFragmentManager.findFragmentByTag("DisoveryWrapperFragment");
                    FragmentManager supportFragmentManager2 = ((CollectionActivity) activity).getSupportFragmentManager();
                    supportFragmentManager2.getClass();
                    LifecycleOwner lifecycleOwnerFindFragmentByTag2 = supportFragmentManager2.findFragmentByTag("DiscoveryFragment");
                    if (lifecycleOwnerFindFragmentByTag instanceof in.swiggy.android.discovery.interfaces.j) {
                        in.swiggy.android.discovery.services.y yVarB2 = ((DiscoveryWrapperFragment) ((in.swiggy.android.discovery.interfaces.j) lifecycleOwnerFindFragmentByTag)).B1();
                        if (yVarB2 != null && (lifecycleOwnerC = yVarB2.c()) != null) {
                            aVar = lifecycleOwnerC instanceof in.swiggy.android.discovery.utils.locationdefaulting.a ? (in.swiggy.android.discovery.utils.locationdefaulting.a) lifecycleOwnerC : null;
                            if (aVar != null) {
                                aVar.d1();
                            }
                        }
                    } else if (lifecycleOwnerFindFragmentByTag2 instanceof DiscoveryFragment) {
                        ((in.swiggy.android.discovery.utils.locationdefaulting.a) lifecycleOwnerFindFragmentByTag2).d1();
                    } else {
                        dagger.a aVar3 = commonAppApplication.X;
                        if (aVar3 == null) {
                            Intrinsics.l("addressReDefaultingUtil");
                            throw null;
                        }
                        ((in.swiggy.android.utils.locationdefaulting.a) aVar3.get()).n();
                    }
                } else if (set.contains(kotlin.jvm.internal.q.a(activity.getClass()))) {
                    dagger.a aVar4 = commonAppApplication.X;
                    if (aVar4 == null) {
                        Intrinsics.l("addressReDefaultingUtil");
                        throw null;
                    }
                    ((in.swiggy.android.utils.locationdefaulting.a) aVar4.get()).n();
                }
                com.google.android.gms.dynamite.f.f20944j = false;
            }
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("ForegroundCallback", e2);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        activity.getClass();
        bundle.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        activity.getClass();
        this.f55357a.R.incrementAndGet();
        this.f55357a.S = true;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        activity.getClass();
        if (this.f55357a.R.decrementAndGet() <= 0) {
            this.f55357a.R.set(0);
            this.f55357a.S = false;
        }
    }
}
