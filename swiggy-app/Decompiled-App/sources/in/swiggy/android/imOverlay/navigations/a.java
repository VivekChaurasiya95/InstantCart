package in.swiggy.android.imOverlay.navigations;

import androidx.lifecycle.LifecycleOwnerKt;
import in.swiggy.android.imOverlay.databinding.b;
import in.swiggy.android.imOverlay.ui.MiniOverlayFragment;
import in.swiggy.android.imOverlay.viewmodels.g;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MiniOverlayFragment f52670a;
    public final g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f52671c;

    public a(MiniOverlayFragment miniOverlayFragment, g gVar, b bVar) {
        gVar.getClass();
        bVar.getClass();
        this.f52670a = miniOverlayFragment;
        this.b = gVar;
        this.f52671c = bVar;
    }

    public final void a() {
        n.w(LifecycleOwnerKt.getLifecycleScope(this.f52670a), null, null, new MiniOverlayFragmentService$listenPDPEvents$1(this, null), 3);
    }
}
