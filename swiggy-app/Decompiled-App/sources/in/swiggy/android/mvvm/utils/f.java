package in.swiggy.android.mvvm.utils;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.navigation.fragment.NavHostFragment;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.reflect.k;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements kotlin.properties.d, LifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fragment f57955a;
    public final Class b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f57956c;

    public f(Fragment fragment, Class cls) {
        this.f57955a = fragment;
        this.b = cls;
        fragment.getLifecycle().addObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestroy() {
        this.f57956c = null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x005e  */
    /* JADX WARN: Code duplicated, block: B:16:0x0065  */
    @Override // kotlin.properties.d
    public final Object getValue(Object obj, k kVar) {
        Object obj2;
        boolean zIsInstance;
        obj.getClass();
        kVar.getClass();
        if (this.f57956c == null) {
            Fragment fragment = this.f57955a;
            fragment.getViewLifecycleOwnerLiveData().observe(fragment, new androidx.compose.runtime.livedata.a(this, 5));
            Fragment parentFragment = fragment.getParentFragment();
            if (parentFragment != null) {
                boolean z = parentFragment instanceof NavHostFragment;
                Class cls = this.b;
                if (z) {
                    NavHostFragment navHostFragment = (NavHostFragment) parentFragment;
                    if (navHostFragment.getChildFragmentManager().getFragments().isEmpty()) {
                        zIsInstance = cls.isInstance(parentFragment);
                        obj2 = parentFragment;
                        if (!zIsInstance) {
                            FragmentActivity fragmentActivityRequireActivity = parentFragment.requireActivity();
                            fragmentActivityRequireActivity.getClass();
                            obj2 = fragmentActivityRequireActivity;
                        }
                    } else {
                        List<Fragment> fragments = navHostFragment.getChildFragmentManager().getFragments();
                        fragments.getClass();
                        if (cls.isInstance(CollectionsKt.U(fragments))) {
                            List<Fragment> fragments2 = navHostFragment.getChildFragmentManager().getFragments();
                            fragments2.getClass();
                            Object objU = CollectionsKt.U(fragments2);
                            objU.getClass();
                            obj2 = objU;
                        } else {
                            zIsInstance = cls.isInstance(parentFragment);
                            obj2 = parentFragment;
                            if (!zIsInstance) {
                                FragmentActivity fragmentActivityRequireActivity2 = parentFragment.requireActivity();
                                fragmentActivityRequireActivity2.getClass();
                                obj2 = fragmentActivityRequireActivity2;
                            }
                        }
                    }
                } else {
                    zIsInstance = cls.isInstance(parentFragment);
                    obj2 = parentFragment;
                    if (!zIsInstance) {
                        FragmentActivity fragmentActivityRequireActivity3 = parentFragment.requireActivity();
                        fragmentActivityRequireActivity3.getClass();
                        obj2 = fragmentActivityRequireActivity3;
                    }
                }
            } else {
                FragmentActivity fragmentActivityRequireActivity4 = fragment.requireActivity();
                fragmentActivityRequireActivity4.getClass();
                obj2 = fragmentActivityRequireActivity4;
            }
            this.f57956c = obj2;
        }
        Object obj3 = this.f57956c;
        if (obj3 != null) {
            return obj3;
        }
        defpackage.e.f("Should never call as lifecycle is already destroyed");
        return null;
    }
}
