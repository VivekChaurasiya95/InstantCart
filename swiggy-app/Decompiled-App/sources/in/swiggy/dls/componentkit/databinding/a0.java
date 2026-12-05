package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import in.swiggy.android.dls.addbutton.AddItemButton;
import in.swiggy.android.dls.addbutton.UnavailableItemButton;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.menuitem.HorizontalMenuItemRating;
import in.swiggy.dls.componentkit.menuitem.SvgRatingBar;

/* JADX INFO: loaded from: classes8.dex */
public final class a0 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f80318a;
    public final CardContainer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f80319c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AddItemButton f80320d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DlsTextView f80321e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ImageCard f80322f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final DlsTextView f80323g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AppCompatTextView f80324h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AppCompatTextView f80325i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final DlsStrikethroughTextView f80326j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AppCompatImageView f80327k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final UnavailableItemButton f80328l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final SvgRatingBar f80329m;
    public final LinearLayout n;
    public final HorizontalMenuItemRating o;
    public final DlsTextView p;

    public a0(ViewGroup viewGroup, CardContainer cardContainer, AppCompatImageView appCompatImageView, AddItemButton addItemButton, DlsTextView dlsTextView, ImageCard imageCard, DlsTextView dlsTextView2, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, DlsStrikethroughTextView dlsStrikethroughTextView, AppCompatImageView appCompatImageView2, UnavailableItemButton unavailableItemButton, SvgRatingBar svgRatingBar, LinearLayout linearLayout, HorizontalMenuItemRating horizontalMenuItemRating, DlsTextView dlsTextView3) {
        this.f80318a = viewGroup;
        this.b = cardContainer;
        this.f80319c = appCompatImageView;
        this.f80320d = addItemButton;
        this.f80321e = dlsTextView;
        this.f80322f = imageCard;
        this.f80323g = dlsTextView2;
        this.f80324h = appCompatTextView;
        this.f80325i = appCompatTextView2;
        this.f80326j = dlsStrikethroughTextView;
        this.f80327k = appCompatImageView2;
        this.f80328l = unavailableItemButton;
        this.f80329m = svgRatingBar;
        this.n = linearLayout;
        this.o = horizontalMenuItemRating;
        this.p = dlsTextView3;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80318a;
    }
}
