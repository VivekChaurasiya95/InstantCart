package in.swiggy.dls.giftstore_component_kit.product_item.view;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.exoplayer2.ui.PlayerView;
import in.swiggy.dls.im.componentkit.items.j1;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ProductCardView f83416a;

    public a(ProductCardView productCardView) {
        this.f83416a = productCardView;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner lifecycleOwner) {
        Lifecycle lifecycle;
        lifecycleOwner.getClass();
        ProductCardView productCardView = this.f83416a;
        productCardView.u = false;
        LifecycleOwner lifecycleOwner2 = productCardView.t;
        if (lifecycleOwner2 != null && (lifecycle = lifecycleOwner2.getLifecycle()) != null) {
            lifecycle.removeObserver(productCardView.v);
        }
        productCardView.t = null;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onPause(LifecycleOwner lifecycleOwner) {
        PlayerView playerView;
        lifecycleOwner.getClass();
        ProductCardView productCardView = this.f83416a;
        if (productCardView.f83409g == null || (playerView = productCardView.f83408f) == null || playerView.getVisibility() != 0) {
            productCardView.u = false;
            return;
        }
        productCardView.u = true;
        j1 j1Var = productCardView.f83409g;
        if (j1Var != null) {
            j1Var.f();
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getClass();
        ProductCardView productCardView = this.f83416a;
        if (productCardView.u) {
            j1 j1Var = productCardView.f83409g;
            if (j1Var != null) {
                j1Var.d();
            }
            productCardView.u = false;
        }
    }
}
