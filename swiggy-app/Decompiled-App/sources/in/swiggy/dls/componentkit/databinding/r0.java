package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.textview.MaterialTextView;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.menuitem.rating.MenuItemRating;

/* JADX INFO: loaded from: classes8.dex */
public final class r0 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f80671a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MaterialTextView f80672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageCard f80673d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AppCompatTextView f80674e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AppCompatTextView f80675f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ViewStub f80676g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final DlsTextView f80677h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AppCompatImageView f80678i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final MenuItemRating f80679j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final DlsTextView f80680k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final DlsStrikethroughTextView f80681l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final AppCompatImageView f80682m;
    public final DlsTextView n;
    public final ViewStub o;

    public r0(ViewGroup viewGroup, b bVar, MaterialTextView materialTextView, ImageCard imageCard, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, ViewStub viewStub, DlsTextView dlsTextView, AppCompatImageView appCompatImageView, MenuItemRating menuItemRating, DlsTextView dlsTextView2, DlsStrikethroughTextView dlsStrikethroughTextView, AppCompatImageView appCompatImageView2, DlsTextView dlsTextView3, ViewStub viewStub2) {
        this.f80671a = viewGroup;
        this.b = bVar;
        this.f80672c = materialTextView;
        this.f80673d = imageCard;
        this.f80674e = appCompatTextView;
        this.f80675f = appCompatTextView2;
        this.f80676g = viewStub;
        this.f80677h = dlsTextView;
        this.f80678i = appCompatImageView;
        this.f80679j = menuItemRating;
        this.f80680k = dlsTextView2;
        this.f80681l = dlsStrikethroughTextView;
        this.f80682m = appCompatImageView2;
        this.n = dlsTextView3;
        this.o = viewStub2;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80671a;
    }
}
