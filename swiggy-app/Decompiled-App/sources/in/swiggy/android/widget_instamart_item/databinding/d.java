package in.swiggy.android.widget_instamart_item.databinding;

import android.view.View;
import android.widget.FrameLayout;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.widget.instamart.item.component.BxGyFreebieComponent;
import in.swiggy.android.widget.instamart.item.component.OfferFreebieDescriptionView;
import in.swiggy.dls.im.componentkit.items.selectButton.SelectableButton;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BxGyFreebieComponent f79043a;
    public final SelectableButton b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final OfferFreebieDescriptionView f79044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FrameLayout f79045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DlsIcon f79046e;

    public d(BxGyFreebieComponent bxGyFreebieComponent, SelectableButton selectableButton, OfferFreebieDescriptionView offerFreebieDescriptionView, FrameLayout frameLayout, DlsIcon dlsIcon) {
        this.f79043a = bxGyFreebieComponent;
        this.b = selectableButton;
        this.f79044c = offerFreebieDescriptionView;
        this.f79045d = frameLayout;
        this.f79046e = dlsIcon;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f79043a;
    }
}
