package in.swiggy.dls.im.componentkit.croutons.cart;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: loaded from: classes8.dex */
public final class a0 extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InstamartCartCroutonV2 f83481a;

    public a0(InstamartCartCroutonV2 instamartCartCroutonV2) {
        this.f83481a = instamartCartCroutonV2;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        if (outline != null) {
            view.getClass();
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.f83481a.f83449e);
        }
    }
}
