package androidx.fragment.app.strictmode;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.ViewGroup;
import androidx.appcompat.app.q;
import androidx.camera.camera2.internal.l;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f10791a = a.f10789c;

    public static a a(Fragment fragment) {
        while (fragment != null) {
            if (fragment.isAdded()) {
                FragmentManager parentFragmentManager = fragment.getParentFragmentManager();
                parentFragmentManager.getClass();
                if (parentFragmentManager.getStrictModePolicy() != null) {
                    a strictModePolicy = parentFragmentManager.getStrictModePolicy();
                    strictModePolicy.getClass();
                    return strictModePolicy;
                }
            }
            fragment = fragment.getParentFragment();
        }
        return f10791a;
    }

    public static void b(a aVar, Violation violation) throws Exception {
        Fragment fragment = violation.f10788a;
        String name = fragment.getClass().getName();
        Set set = aVar.f10790a;
        if (set.contains(FragmentStrictMode$Flag.PENALTY_LOG)) {
            Log.d("FragmentStrictMode", "Policy violation in ".concat(name), violation);
        }
        if (set.contains(FragmentStrictMode$Flag.PENALTY_DEATH)) {
            q qVar = new q(27, name, violation);
            if (!fragment.isAdded()) {
                qVar.run();
                throw null;
            }
            Handler handler = fragment.getParentFragmentManager().getHost().f10731c;
            handler.getClass();
            if (Intrinsics.e(handler.getLooper(), Looper.myLooper())) {
                qVar.run();
                throw null;
            }
            handler.post(qVar);
        }
    }

    public static void c(Violation violation) {
        if (FragmentManager.isLoggingEnabled(3)) {
            Log.d(FragmentManager.TAG, "StrictMode violation in ".concat(violation.f10788a.getClass().getName()), violation);
        }
    }

    public static final void d(Fragment fragment, String str) {
        fragment.getClass();
        str.getClass();
        FragmentReuseViolation fragmentReuseViolation = new FragmentReuseViolation(fragment, "Attempting to reuse fragment " + fragment + " with previous ID " + str);
        c(fragmentReuseViolation);
        a aVarA = a(fragment);
        if (aVarA.f10790a.contains(FragmentStrictMode$Flag.DETECT_FRAGMENT_REUSE) && n(aVarA, fragment.getClass(), FragmentReuseViolation.class)) {
            b(aVarA, fragmentReuseViolation);
        }
    }

    public static final void e(Fragment fragment, ViewGroup viewGroup) throws Exception {
        FragmentTagUsageViolation fragmentTagUsageViolation = new FragmentTagUsageViolation(fragment, "Attempting to use <fragment> tag to add fragment " + fragment + " to container " + viewGroup);
        c(fragmentTagUsageViolation);
        a aVarA = a(fragment);
        if (aVarA.f10790a.contains(FragmentStrictMode$Flag.DETECT_FRAGMENT_TAG_USAGE) && n(aVarA, fragment.getClass(), FragmentTagUsageViolation.class)) {
            b(aVarA, fragmentTagUsageViolation);
        }
    }

    public static final void f(Fragment fragment) {
        GetRetainInstanceUsageViolation getRetainInstanceUsageViolation = new GetRetainInstanceUsageViolation(fragment, "Attempting to get retain instance for fragment " + fragment);
        c(getRetainInstanceUsageViolation);
        a aVarA = a(fragment);
        if (aVarA.f10790a.contains(FragmentStrictMode$Flag.DETECT_RETAIN_INSTANCE_USAGE) && n(aVarA, fragment.getClass(), GetRetainInstanceUsageViolation.class)) {
            b(aVarA, getRetainInstanceUsageViolation);
        }
    }

    public static final void g(Fragment fragment) {
        GetTargetFragmentRequestCodeUsageViolation getTargetFragmentRequestCodeUsageViolation = new GetTargetFragmentRequestCodeUsageViolation(fragment, "Attempting to get target request code from fragment " + fragment);
        c(getTargetFragmentRequestCodeUsageViolation);
        a aVarA = a(fragment);
        if (aVarA.f10790a.contains(FragmentStrictMode$Flag.DETECT_TARGET_FRAGMENT_USAGE) && n(aVarA, fragment.getClass(), GetTargetFragmentRequestCodeUsageViolation.class)) {
            b(aVarA, getTargetFragmentRequestCodeUsageViolation);
        }
    }

    public static final void h(Fragment fragment) {
        GetTargetFragmentUsageViolation getTargetFragmentUsageViolation = new GetTargetFragmentUsageViolation(fragment, "Attempting to get target fragment from fragment " + fragment);
        c(getTargetFragmentUsageViolation);
        a aVarA = a(fragment);
        if (aVarA.f10790a.contains(FragmentStrictMode$Flag.DETECT_TARGET_FRAGMENT_USAGE) && n(aVarA, fragment.getClass(), GetTargetFragmentUsageViolation.class)) {
            b(aVarA, getTargetFragmentUsageViolation);
        }
    }

    public static final void i(Fragment fragment) {
        SetRetainInstanceUsageViolation setRetainInstanceUsageViolation = new SetRetainInstanceUsageViolation(fragment, "Attempting to set retain instance for fragment " + fragment);
        c(setRetainInstanceUsageViolation);
        a aVarA = a(fragment);
        if (aVarA.f10790a.contains(FragmentStrictMode$Flag.DETECT_RETAIN_INSTANCE_USAGE) && n(aVarA, fragment.getClass(), SetRetainInstanceUsageViolation.class)) {
            b(aVarA, setRetainInstanceUsageViolation);
        }
    }

    public static final void j(Fragment fragment, Fragment fragment2, int i2) {
        SetTargetFragmentUsageViolation setTargetFragmentUsageViolation = new SetTargetFragmentUsageViolation(fragment, "Attempting to set target fragment " + fragment2 + " with request code " + i2 + " for fragment " + fragment);
        c(setTargetFragmentUsageViolation);
        a aVarA = a(fragment);
        if (aVarA.f10790a.contains(FragmentStrictMode$Flag.DETECT_TARGET_FRAGMENT_USAGE) && n(aVarA, fragment.getClass(), SetTargetFragmentUsageViolation.class)) {
            b(aVarA, setTargetFragmentUsageViolation);
        }
    }

    public static final void k(Fragment fragment, boolean z) {
        SetUserVisibleHintViolation setUserVisibleHintViolation = new SetUserVisibleHintViolation(fragment, "Attempting to set user visible hint to " + z + " for fragment " + fragment);
        c(setUserVisibleHintViolation);
        a aVarA = a(fragment);
        if (aVarA.f10790a.contains(FragmentStrictMode$Flag.DETECT_SET_USER_VISIBLE_HINT) && n(aVarA, fragment.getClass(), SetUserVisibleHintViolation.class)) {
            b(aVarA, setUserVisibleHintViolation);
        }
    }

    public static final void l(Fragment fragment, ViewGroup viewGroup) {
        fragment.getClass();
        WrongFragmentContainerViolation wrongFragmentContainerViolation = new WrongFragmentContainerViolation(fragment, "Attempting to add fragment " + fragment + " to container " + viewGroup + " which is not a FragmentContainerView");
        c(wrongFragmentContainerViolation);
        a aVarA = a(fragment);
        if (aVarA.f10790a.contains(FragmentStrictMode$Flag.DETECT_WRONG_FRAGMENT_CONTAINER) && n(aVarA, fragment.getClass(), WrongFragmentContainerViolation.class)) {
            b(aVarA, wrongFragmentContainerViolation);
        }
    }

    public static final void m(Fragment fragment, Fragment fragment2, int i2) throws Exception {
        fragment.getClass();
        StringBuilder sb = new StringBuilder("Attempting to nest fragment ");
        sb.append(fragment);
        sb.append(" within the view of parent fragment ");
        sb.append(fragment2);
        sb.append(" via container with ID ");
        WrongNestedHierarchyViolation wrongNestedHierarchyViolation = new WrongNestedHierarchyViolation(fragment, l.r(sb, i2, " without using parent's childFragmentManager"));
        c(wrongNestedHierarchyViolation);
        a aVarA = a(fragment);
        if (aVarA.f10790a.contains(FragmentStrictMode$Flag.DETECT_WRONG_NESTED_HIERARCHY) && n(aVarA, fragment.getClass(), WrongNestedHierarchyViolation.class)) {
            b(aVarA, wrongNestedHierarchyViolation);
        }
    }

    public static boolean n(a aVar, Class cls, Class cls2) {
        Set set = (Set) aVar.b.get(cls.getName());
        if (set == null) {
            return true;
        }
        if (Intrinsics.e(cls2.getSuperclass(), Violation.class) || !CollectionsKt.N(set, cls2.getSuperclass())) {
            return !set.contains(cls2);
        }
        return false;
    }
}
