package in.swiggy.dls.componentkit.reels;

import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.v0;
import androidx.recyclerview.widget.w1;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends v0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f81673d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.recyclerview.widget.d f81674e = new androidx.recyclerview.widget.d(this, new in.swiggy.android.dls.filterchip.dropdown.c(5));

    public d(Function0 function0) {
        this.f81673d = function0;
    }

    @Override // androidx.recyclerview.widget.v0
    public final int e() {
        return this.f81674e.f11413f.size() == 0 ? 0 : Integer.MAX_VALUE;
    }

    @Override // androidx.recyclerview.widget.v0
    public final void n(w1 w1Var, int i2) {
        androidx.recyclerview.widget.d dVar = this.f81674e;
        a aVar = (a) dVar.f11413f.get(i2 % dVar.f11413f.size());
        OfferView offerView = (OfferView) ((c) w1Var).u.f30564c;
        aVar.getClass();
        offerView.setDataModel(aVar);
    }

    @Override // androidx.recyclerview.widget.v0
    public final w1 p(int i2, ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(in.swiggy.dls.componentkit.i.dls_ck_item_offer_view, viewGroup, false);
        if (viewInflate == null) {
            com.google.gson.internal.c.s("rootView");
            return null;
        }
        OfferView offerView = (OfferView) viewInflate;
        in.swiggy.android.blpathways.databinding.h hVar = new in.swiggy.android.blpathways.databinding.h(offerView, offerView, 3);
        offerView.setOnTouchListener(new View.OnTouchListener() { // from class: in.swiggy.dls.componentkit.reels.b
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                ((ReelView$updateUI$adapter$1) this.f81672a.f81673d).invoke();
                return false;
            }
        });
        return new c(hVar);
    }
}
