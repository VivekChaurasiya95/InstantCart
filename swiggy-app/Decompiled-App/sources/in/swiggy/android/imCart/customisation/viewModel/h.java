package in.swiggy.android.imCart.customisation.viewModel;

import androidx.camera.camera2.internal.l;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.instamart_base.product.PrebookPriceDetails;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class h implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PrebookPriceDetails f52204a;
    public final ObservableField b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField f52205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f52206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f52207e;

    public h(PrebookPriceDetails prebookPriceDetails) {
        prebookPriceDetails.getClass();
        this.f52204a = prebookPriceDetails;
        this.b = new ObservableField(prebookPriceDetails.getDescription());
        this.f52205c = new ObservableField(l.i((int) prebookPriceDetails.getPrice(), "₹"));
        final int i2 = 0;
        this.f52206d = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imCart.customisation.viewModel.g
            public final /* synthetic */ h b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                h hVar = this.b;
                switch (i3) {
                    case 0:
                        return Boolean.valueOf(((int) hVar.f52204a.getPrice()) != 0);
                    default:
                        return ((Boolean) hVar.f52206d.getF87262a()).booleanValue() ? TextStyleV2.BODY2_NEUTRAL_MEDIUM : TextStyleV2.BODY2_NEUTRAL_BOLD;
                }
            }
        });
        final int i3 = 1;
        this.f52207e = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imCart.customisation.viewModel.g
            public final /* synthetic */ h b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                h hVar = this.b;
                switch (i4) {
                    case 0:
                        return Boolean.valueOf(((int) hVar.f52204a.getPrice()) != 0);
                    default:
                        return ((Boolean) hVar.f52206d.getF87262a()).booleanValue() ? TextStyleV2.BODY2_NEUTRAL_MEDIUM : TextStyleV2.BODY2_NEUTRAL_BOLD;
                }
            }
        });
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
