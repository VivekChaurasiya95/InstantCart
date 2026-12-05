package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.menuitem.CustomAddItemButton;
import in.swiggy.dls.componentkit.menuitem.HorizontalMenuItemRating;
import in.swiggy.dls.componentkit.menuitem.SvgRatingBar;
import in.swiggy.dls.componentkit.menuitem.dishtagitem.DishTagItem;
import in.swiggy.dls.componentkit.view.RoundedFrameLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class w implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f80764a;
    public final RoundedFrameLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CardContainer f80765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CustomAddItemButton f80766d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DishTagItem f80767e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AppCompatImageView f80768f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final DlsTextView f80769g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ImageCard f80770h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final DlsTextView f80771i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AppCompatTextView f80772j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AppCompatTextView f80773k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final DlsStrikethroughTextView f80774l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final AppCompatImageView f80775m;
    public final AppCompatImageView n;
    public final SvgRatingBar o;
    public final LinearLayout p;
    public final HorizontalMenuItemRating q;
    public final DlsTextView r;

    public w(ViewGroup viewGroup, RoundedFrameLayout roundedFrameLayout, CardContainer cardContainer, CustomAddItemButton customAddItemButton, DishTagItem dishTagItem, AppCompatImageView appCompatImageView, DlsTextView dlsTextView, ImageCard imageCard, DlsTextView dlsTextView2, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, DlsStrikethroughTextView dlsStrikethroughTextView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, SvgRatingBar svgRatingBar, LinearLayout linearLayout, HorizontalMenuItemRating horizontalMenuItemRating, DlsTextView dlsTextView3) {
        this.f80764a = viewGroup;
        this.b = roundedFrameLayout;
        this.f80765c = cardContainer;
        this.f80766d = customAddItemButton;
        this.f80767e = dishTagItem;
        this.f80768f = appCompatImageView;
        this.f80769g = dlsTextView;
        this.f80770h = imageCard;
        this.f80771i = dlsTextView2;
        this.f80772j = appCompatTextView;
        this.f80773k = appCompatTextView2;
        this.f80774l = dlsStrikethroughTextView;
        this.f80775m = appCompatImageView2;
        this.n = appCompatImageView3;
        this.o = svgRatingBar;
        this.p = linearLayout;
        this.q = horizontalMenuItemRating;
        this.r = dlsTextView3;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80764a;
    }
}
