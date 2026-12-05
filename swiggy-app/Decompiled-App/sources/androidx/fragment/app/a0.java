package androidx.fragment.app;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a0 implements androidx.savedstate.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10676a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a0(Object obj, int i2) {
        this.f10676a = i2;
        this.b = obj;
    }

    @Override // androidx.savedstate.e
    public final Bundle saveState() {
        int i2 = this.f10676a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                FragmentActivity fragmentActivity = (FragmentActivity) obj;
                String str = FragmentActivity.LIFECYCLE_TAG;
                fragmentActivity.markFragmentsCreated();
                fragmentActivity.mFragmentLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
                return new Bundle();
            default:
                return ((FragmentManager) obj).lambda$attachController$4();
        }
    }
}
