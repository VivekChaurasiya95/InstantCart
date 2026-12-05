package in.swiggy.android.widget.instamart.item.grid.viewModel;

import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.Variation;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public final class v1 implements in.swiggy.dls.im.componentkit.items.d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w1 f74341a;

    public v1(w1 w1Var) {
        this.f74341a = w1Var;
    }

    @Override // in.swiggy.dls.im.componentkit.items.d1
    public final void k() {
        String itemId;
        w1 w1Var = this.f74341a;
        Variation variation = w1Var.s;
        if (variation == null) {
            InstamartProduct instamartProductN1 = w1Var.N1();
            if (!in.swiggy.android.dagger.n0.A(instamartProductN1)) {
                Iterator<T> it = instamartProductN1.getVariations().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        variation = instamartProductN1.getVariations().get(0);
                        break;
                    }
                    Variation variation2 = (Variation) it.next();
                    if (variation2.isListingVariant()) {
                        variation = variation2;
                        break;
                    }
                }
            } else {
                variation = null;
            }
        }
        in.swiggy.android.widget.instamart.item.kit.analytics.b bVar = w1Var.T0().f74132j;
        if (variation == null || (itemId = variation.getItemId()) == null) {
            itemId = "";
        }
        bVar.c(itemId, w1Var.E);
    }

    @Override // in.swiggy.dls.im.componentkit.items.d1
    public final void o() {
        String itemId;
        w1 w1Var = this.f74341a;
        Variation variation = w1Var.s;
        if (variation == null) {
            InstamartProduct instamartProductN1 = w1Var.N1();
            if (!in.swiggy.android.dagger.n0.A(instamartProductN1)) {
                Iterator<T> it = instamartProductN1.getVariations().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        variation = instamartProductN1.getVariations().get(0);
                        break;
                    }
                    Variation variation2 = (Variation) it.next();
                    if (variation2.isListingVariant()) {
                        variation = variation2;
                        break;
                    }
                }
            } else {
                variation = null;
            }
        }
        in.swiggy.android.widget.instamart.item.kit.analytics.b bVar = w1Var.T0().f74132j;
        if (variation == null || (itemId = variation.getItemId()) == null) {
            itemId = "";
        }
        bVar.b(itemId, w1Var.E);
    }
}
