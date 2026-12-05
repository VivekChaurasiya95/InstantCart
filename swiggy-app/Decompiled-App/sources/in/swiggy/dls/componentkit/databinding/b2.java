package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.onelabel.OneLabel;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.rating.RestaurantRatingComponent;

/* JADX INFO: loaded from: classes8.dex */
public final class b2 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f80349a;
    public final FrameLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.blpathways.databinding.g f80350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ViewStub f80351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DlsTextView f80352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final DlsTextView f80353f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ImageCard f80354g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f80355h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RestaurantRatingComponent f80356i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final OneLabel f80357j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final DlsIcon f80358k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final DlsTextView f80359l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final DlsTextView f80360m;
    public final DlsTextView n;

    public b2(ViewGroup viewGroup, FrameLayout frameLayout, in.swiggy.android.blpathways.databinding.g gVar, ViewStub viewStub, DlsTextView dlsTextView, DlsTextView dlsTextView2, ImageCard imageCard, View view, RestaurantRatingComponent restaurantRatingComponent, OneLabel oneLabel, DlsIcon dlsIcon, DlsTextView dlsTextView3, DlsTextView dlsTextView4, DlsTextView dlsTextView5) {
        this.f80349a = viewGroup;
        this.b = frameLayout;
        this.f80350c = gVar;
        this.f80351d = viewStub;
        this.f80352e = dlsTextView;
        this.f80353f = dlsTextView2;
        this.f80354g = imageCard;
        this.f80355h = view;
        this.f80356i = restaurantRatingComponent;
        this.f80357j = oneLabel;
        this.f80358k = dlsIcon;
        this.f80359l = dlsTextView3;
        this.f80360m = dlsTextView4;
        this.n = dlsTextView5;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80349a;
    }
}
