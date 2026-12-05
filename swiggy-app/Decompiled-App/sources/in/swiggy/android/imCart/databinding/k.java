package in.swiggy.android.imCart.databinding;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.addbutton.UnavailableItemButtonV2;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class k implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f52327a;
    public final AddItemButtonV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final UnavailableItemButtonV2 f52328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageCard f52329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MaterialCardView f52330e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AppCompatImageView f52331f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final DlsTextView f52332g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final DlsTextView f52333h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final DlsTextView f52334i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final DlsStrikethroughTextView f52335j;

    public k(ViewGroup viewGroup, AddItemButtonV2 addItemButtonV2, UnavailableItemButtonV2 unavailableItemButtonV2, ImageCard imageCard, MaterialCardView materialCardView, AppCompatImageView appCompatImageView, DlsTextView dlsTextView, DlsTextView dlsTextView2, DlsTextView dlsTextView3, DlsStrikethroughTextView dlsStrikethroughTextView) {
        this.f52327a = viewGroup;
        this.b = addItemButtonV2;
        this.f52328c = unavailableItemButtonV2;
        this.f52329d = imageCard;
        this.f52330e = materialCardView;
        this.f52331f = appCompatImageView;
        this.f52332g = dlsTextView;
        this.f52333h = dlsTextView2;
        this.f52334i = dlsTextView3;
        this.f52335j = dlsStrikethroughTextView;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f52327a;
    }
}
