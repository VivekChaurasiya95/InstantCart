package in.swiggy.dls.do_component_kit.vouchercard.ui;

import android.view.View;
import in.swiggy.dls.do_component_kit.databinding.o;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f83350a;
    public final /* synthetic */ DetailHalfCardView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f83351c;

    public /* synthetic */ d(DetailHalfCardView detailHalfCardView, View view, int i2) {
        this.f83350a = i2;
        this.b = detailHalfCardView;
        this.f83351c = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f83350a;
        View view = this.f83351c;
        DetailHalfCardView detailHalfCardView = this.b;
        switch (i2) {
            case 0:
                detailHalfCardView.f83324a.E.post(new d(detailHalfCardView, view, 1));
                break;
            default:
                o oVar = detailHalfCardView.f83324a;
                View childAt = oVar.E.getChildAt(0);
                if (childAt != null) {
                    int dimensionPixelSize = detailHalfCardView.getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_16dp);
                    int top = 0;
                    while (view != null && view != childAt) {
                        top += view.getTop();
                        Object parent = view.getParent();
                        view = parent instanceof View ? (View) parent : null;
                    }
                    if (view != childAt) {
                        top = 0;
                    }
                    int i3 = top - dimensionPixelSize;
                    oVar.E.v(i3 >= 0 ? i3 : 0);
                    break;
                }
                break;
        }
    }
}
