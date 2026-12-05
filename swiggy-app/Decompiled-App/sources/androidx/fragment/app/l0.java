package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes3.dex */
public final class l0 implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentStateManager f10746a;
    public final /* synthetic */ m0 b;

    public l0(m0 m0Var, FragmentStateManager fragmentStateManager) {
        this.b = m0Var;
        this.f10746a = fragmentStateManager;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        FragmentStateManager fragmentStateManager = this.f10746a;
        Fragment fragment = fragmentStateManager.getFragment();
        fragmentStateManager.moveToExpectedState();
        k.h((ViewGroup) fragment.mView.getParent(), this.b.f10748a).g();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
