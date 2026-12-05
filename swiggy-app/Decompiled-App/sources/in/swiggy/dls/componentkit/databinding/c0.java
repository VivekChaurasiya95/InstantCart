package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Guideline;
import in.swiggy.android.dls.addbutton.AddItemButton;
import in.swiggy.android.dls.addbutton.UnavailableItemButton;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.menuitem.HorizontalMenuItemRating;
import in.swiggy.dls.componentkit.menuitem.SvgRatingBar;
import in.swiggy.dls.componentkit.menuitem.dishtagitem.DishTagItem;
import in.swiggy.dls.componentkit.menuitem.rating.MenuItemRating;
import in.swiggy.dls.componentkit.view.RoundedFrameLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class c0 implements androidx.viewbinding.a {
    public final DlsTextView A;
    public final ViewStub B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f80373a;
    public final RoundedFrameLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Guideline f80374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CardContainer f80375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DishTagItem f80376e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AppCompatImageView f80377f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AddItemButton f80378g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ViewStub f80379h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final DlsTextView f80380i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ImageCard f80381j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final DlsTextView f80382k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AppCompatTextView f80383l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final AppCompatTextView f80384m;
    public final DlsStrikethroughTextView n;
    public final AppCompatImageView o;
    public final AppCompatImageView p;
    public final UnavailableItemButton q;
    public final ViewStub r;
    public final AppCompatImageView s;
    public final DlsTextView t;
    public final LinearLayout u;
    public final SvgRatingBar v;
    public final LinearLayout w;
    public final HorizontalMenuItemRating x;
    public final MenuItemRating y;
    public final k2 z;

    public c0(ViewGroup viewGroup, RoundedFrameLayout roundedFrameLayout, Guideline guideline, CardContainer cardContainer, DishTagItem dishTagItem, AppCompatImageView appCompatImageView, AddItemButton addItemButton, ViewStub viewStub, DlsTextView dlsTextView, ImageCard imageCard, DlsTextView dlsTextView2, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, DlsStrikethroughTextView dlsStrikethroughTextView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, UnavailableItemButton unavailableItemButton, ViewStub viewStub2, AppCompatImageView appCompatImageView4, DlsTextView dlsTextView3, LinearLayout linearLayout, SvgRatingBar svgRatingBar, LinearLayout linearLayout2, HorizontalMenuItemRating horizontalMenuItemRating, MenuItemRating menuItemRating, k2 k2Var, DlsTextView dlsTextView4, ViewStub viewStub3) {
        this.f80373a = viewGroup;
        this.b = roundedFrameLayout;
        this.f80374c = guideline;
        this.f80375d = cardContainer;
        this.f80376e = dishTagItem;
        this.f80377f = appCompatImageView;
        this.f80378g = addItemButton;
        this.f80379h = viewStub;
        this.f80380i = dlsTextView;
        this.f80381j = imageCard;
        this.f80382k = dlsTextView2;
        this.f80383l = appCompatTextView;
        this.f80384m = appCompatTextView2;
        this.n = dlsStrikethroughTextView;
        this.o = appCompatImageView2;
        this.p = appCompatImageView3;
        this.q = unavailableItemButton;
        this.r = viewStub2;
        this.s = appCompatImageView4;
        this.t = dlsTextView3;
        this.u = linearLayout;
        this.v = svgRatingBar;
        this.w = linearLayout2;
        this.x = horizontalMenuItemRating;
        this.y = menuItemRating;
        this.z = k2Var;
        this.A = dlsTextView4;
        this.B = viewStub3;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80373a;
    }
}
