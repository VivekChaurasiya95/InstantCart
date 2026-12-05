package in.swiggy.android.instamart_widgets_kit.bindingadapters;

import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements LayoutTransition.TransitionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f54987a;

    public e(RecyclerView recyclerView) {
        this.f54987a = recyclerView;
    }

    @Override // android.animation.LayoutTransition.TransitionListener
    public final void endTransition(LayoutTransition layoutTransition, ViewGroup viewGroup, View view, int i2) {
        layoutTransition.getClass();
        viewGroup.getClass();
        view.getClass();
        if (i2 == 3) {
            this.f54987a.scrollBy(0, 0);
            layoutTransition.removeTransitionListener(this);
            viewGroup.setTag(in.swiggy.android.instamart_widgets_kit.c.cross_sell_collapse_transition_listener, null);
        }
    }

    @Override // android.animation.LayoutTransition.TransitionListener
    public final void startTransition(LayoutTransition layoutTransition, ViewGroup viewGroup, View view, int i2) {
        layoutTransition.getClass();
        viewGroup.getClass();
        view.getClass();
    }
}
