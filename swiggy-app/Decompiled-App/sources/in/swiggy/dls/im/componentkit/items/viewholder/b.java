package in.swiggy.dls.im.componentkit.items.viewholder;

import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.w1;
import in.swiggy.dls.im.componentkit.image.ZoomableImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends w1 {
    public final in.swiggy.android.clusterwidget.databinding.g u;
    public final boolean v;
    public final in.swiggy.dls.componentkit.restaurantlist.usecase.a w;

    public b(in.swiggy.android.clusterwidget.databinding.g gVar, boolean z) {
        super((CoordinatorLayout) gVar.b);
        this.u = gVar;
        this.v = z;
        ((ZoomableImageView) gVar.f31141c).setOnTouchListener(new in.swiggy.android.commonsui.view.otp.a(this, 15));
        this.w = new in.swiggy.dls.componentkit.restaurantlist.usecase.a(8);
    }
}
