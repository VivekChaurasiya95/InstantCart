package in.swiggy.android.activities;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import in.swiggy.android.bottombar.DynamicBottomBar;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v implements Observer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29876a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v(Object obj, int i2) {
        this.f29876a = i2;
        this.b = obj;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Lifecycle lifecycle;
        int i2 = this.f29876a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                HomeActivity homeActivity = (HomeActivity) obj2;
                Boolean bool = (Boolean) obj;
                int i3 = HomeActivity.r2;
                bool.getClass();
                homeActivity.Y0(bool.booleanValue());
                in.swiggy.android.discovery.dynamicbottombar.a aVarI1 = homeActivity.i1();
                boolean zBooleanValue = bool.booleanValue();
                if (!Intrinsics.e(aVarI1.f41801f, bool)) {
                    aVarI1.f41801f = bool;
                    DynamicBottomBar dynamicBottomBarB = aVarI1.b();
                    if (dynamicBottomBarB != null) {
                        dynamicBottomBarB.setForcedDarkMode(zBooleanValue);
                    }
                    break;
                }
                break;
            case 1:
                HomeActivity homeActivity2 = (HomeActivity) obj2;
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                int i4 = HomeActivity.r2;
                if (!zBooleanValue2) {
                    homeActivity2.a1();
                } else {
                    homeActivity2.O1();
                }
                break;
            default:
                in.swiggy.android.mvvm.utils.a aVar = (in.swiggy.android.mvvm.utils.a) obj2;
                LifecycleOwner lifecycleOwner = (LifecycleOwner) obj;
                LifecycleOwner lifecycleOwner2 = aVar.b;
                if (lifecycleOwner2 != null && (lifecycle = lifecycleOwner2.getLifecycle()) != null) {
                    lifecycle.removeObserver(aVar);
                }
                lifecycleOwner.getLifecycle().addObserver(aVar);
                aVar.b = lifecycleOwner;
                break;
        }
    }
}
