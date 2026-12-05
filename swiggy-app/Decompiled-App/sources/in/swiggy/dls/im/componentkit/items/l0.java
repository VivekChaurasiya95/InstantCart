package in.swiggy.dls.im.componentkit.items;

import android.view.View;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class l0 implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ OfferFlippingView f83894a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f83895c;

    public l0(OfferFlippingView offerFlippingView, long j2, Function0 function0) {
        this.f83894a = offerFlippingView;
        this.b = j2;
        this.f83895c = function0;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        view.getClass();
        int i10 = OfferFlippingView.f83729l;
        OfferFlippingView offerFlippingView = this.f83894a;
        if (offerFlippingView.e(this.b)) {
            int height = offerFlippingView.getHeight();
            Integer numValueOf = Integer.valueOf(height);
            if (height <= 0) {
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : offerFlippingView.getBinding().f83601c.getHeight();
            if (iIntValue <= 0) {
                return;
            }
            offerFlippingView.f83737i = null;
            offerFlippingView.removeOnLayoutChangeListener(this);
            offerFlippingView.f83738j = true;
            offerFlippingView.f(iIntValue);
            this.f83895c.invoke();
        }
    }
}
