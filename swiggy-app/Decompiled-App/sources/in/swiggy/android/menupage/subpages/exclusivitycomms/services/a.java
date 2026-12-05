package in.swiggy.android.menupage.subpages.exclusivitycomms.services;

import in.swiggy.android.menupage.subpages.exclusivitycomms.fragment.ExclusivityCommsBottomSheetFragment;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f56597a;

    public a(ExclusivityCommsBottomSheetFragment exclusivityCommsBottomSheetFragment) {
        exclusivityCommsBottomSheetFragment.getClass();
        this.f56597a = new WeakReference(exclusivityCommsBottomSheetFragment);
    }

    public final void a() {
        ExclusivityCommsBottomSheetFragment exclusivityCommsBottomSheetFragment = (ExclusivityCommsBottomSheetFragment) this.f56597a.get();
        if (exclusivityCommsBottomSheetFragment == null) {
            return;
        }
        Boolean boolValueOf = Boolean.valueOf(exclusivityCommsBottomSheetFragment.isRemoving());
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.e(boolValueOf, bool) || Intrinsics.e(Boolean.valueOf(exclusivityCommsBottomSheetFragment.isDetached()), bool) || !exclusivityCommsBottomSheetFragment.isAdded()) {
            return;
        }
        exclusivityCommsBottomSheetFragment.dismissAllowingStateLoss();
    }
}
