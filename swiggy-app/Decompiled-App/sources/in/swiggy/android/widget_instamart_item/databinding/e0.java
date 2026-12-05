package in.swiggy.android.widget_instamart_item.databinding;

import android.view.View;
import android.view.ViewGroup;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.im.componentkit.items.DiscountRibbon;

/* JADX INFO: loaded from: classes8.dex */
public final class e0 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f79069a;
    public final DlsStrikethroughTextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AddItemButtonV2 f79070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DlsTextView f79071d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageCard f79072e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CardContainer f79073f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final DlsTextView f79074g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final DiscountRibbon f79075h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final DlsTextView f79076i;

    public e0(ViewGroup viewGroup, DlsStrikethroughTextView dlsStrikethroughTextView, AddItemButtonV2 addItemButtonV2, DlsTextView dlsTextView, ImageCard imageCard, CardContainer cardContainer, DlsTextView dlsTextView2, DiscountRibbon discountRibbon, DlsTextView dlsTextView3) {
        this.f79069a = viewGroup;
        this.b = dlsStrikethroughTextView;
        this.f79070c = addItemButtonV2;
        this.f79071d = dlsTextView;
        this.f79072e = imageCard;
        this.f79073f = cardContainer;
        this.f79074g = dlsTextView2;
        this.f79075h = discountRibbon;
        this.f79076i = dlsTextView3;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f79069a;
    }
}
