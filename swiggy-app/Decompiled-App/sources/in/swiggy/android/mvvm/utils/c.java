package in.swiggy.android.mvvm.utils;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.navigation.fragment.NavHostFragment;
import in.swiggy.android.track.remindNudge.RemindNudgeBottomSheetFragment;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.reflect.k;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements kotlin.properties.d, LifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RemindNudgeBottomSheetFragment f57951a;
    public Object b;

    public c(RemindNudgeBottomSheetFragment remindNudgeBottomSheetFragment) {
        this.f57951a = remindNudgeBottomSheetFragment;
        remindNudgeBottomSheetFragment.getLifecycle().addObserver(this);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0054  */
    /* JADX WARN: Code duplicated, block: B:14:0x005b  */
    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    private final void create() {
        Object obj;
        boolean zIsInstance;
        RemindNudgeBottomSheetFragment remindNudgeBottomSheetFragment = this.f57951a;
        remindNudgeBottomSheetFragment.getViewLifecycleOwnerLiveData().observe(remindNudgeBottomSheetFragment, new androidx.compose.runtime.livedata.a(this, 4));
        Fragment parentFragment = remindNudgeBottomSheetFragment.getParentFragment();
        if (parentFragment == null) {
            FragmentActivity fragmentActivityRequireActivity = remindNudgeBottomSheetFragment.requireActivity();
            fragmentActivityRequireActivity.getClass();
            obj = fragmentActivityRequireActivity;
        } else if (parentFragment instanceof NavHostFragment) {
            NavHostFragment navHostFragment = (NavHostFragment) parentFragment;
            if (navHostFragment.getChildFragmentManager().getFragments().isEmpty()) {
                zIsInstance = in.swiggy.android.track.remindNudge.b.class.isInstance(parentFragment);
                obj = parentFragment;
                if (!zIsInstance) {
                    FragmentActivity fragmentActivityRequireActivity2 = parentFragment.requireActivity();
                    fragmentActivityRequireActivity2.getClass();
                    obj = fragmentActivityRequireActivity2;
                }
            } else {
                List<Fragment> fragments = navHostFragment.getChildFragmentManager().getFragments();
                fragments.getClass();
                if (in.swiggy.android.track.remindNudge.b.class.isInstance(CollectionsKt.U(fragments))) {
                    List<Fragment> fragments2 = navHostFragment.getChildFragmentManager().getFragments();
                    fragments2.getClass();
                    Object objU = CollectionsKt.U(fragments2);
                    objU.getClass();
                    obj = objU;
                } else {
                    zIsInstance = in.swiggy.android.track.remindNudge.b.class.isInstance(parentFragment);
                    obj = parentFragment;
                    if (!zIsInstance) {
                        FragmentActivity fragmentActivityRequireActivity3 = parentFragment.requireActivity();
                        fragmentActivityRequireActivity3.getClass();
                        obj = fragmentActivityRequireActivity3;
                    }
                }
            }
        } else {
            zIsInstance = in.swiggy.android.track.remindNudge.b.class.isInstance(parentFragment);
            obj = parentFragment;
            if (!zIsInstance) {
                FragmentActivity fragmentActivityRequireActivity4 = parentFragment.requireActivity();
                fragmentActivityRequireActivity4.getClass();
                obj = fragmentActivityRequireActivity4;
            }
        }
        this.b = obj;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestroy() {
        this.b = null;
    }

    @Override // kotlin.properties.d
    public final Object getValue(Object obj, k kVar) {
        obj.getClass();
        kVar.getClass();
        Object obj2 = this.b;
        if (obj2 != null) {
            return obj2;
        }
        defpackage.e.f("Should never call as lifecycle is already destroyed");
        return null;
    }
}
