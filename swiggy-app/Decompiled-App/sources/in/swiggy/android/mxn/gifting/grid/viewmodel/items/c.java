package in.swiggy.android.mxn.gifting.grid.viewmodel.items;

import androidx.databinding.ObservableInt;
import com.google.android.exoplayer2.util.k;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.tejas.giftStore.models.ProductCardWidgetDataModel;
import in.swiggy.android.widget.commons.d;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f59339a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableInt f59340c;

    public c(ProductCardWidgetDataModel productCardWidgetDataModel, int i2, k kVar) {
        this.f59339a = productCardWidgetDataModel;
        this.b = kVar;
        this.f59340c = new ObservableInt(i2);
    }

    public final void n() {
        k kVar = this.b;
        if (kVar.f19716a) {
            return;
        }
        kVar.f19716a = true;
        kVar.e(EventType.IMPRESSION, null);
    }
}
