package in.swiggy.android.dls.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.a11y.UntouchableView;
import in.swiggy.android.dls.addbutton.QuantityTextSwitcher;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f44964a;
    public final ConstraintLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final QuantityTextSwitcher f44965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final UntouchableView f44966d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageView f44967e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f44968f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final DlsTextView f44969g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ImageView f44970h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f44971i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ViewStub f44972j;

    public a(ViewGroup viewGroup, ConstraintLayout constraintLayout, QuantityTextSwitcher quantityTextSwitcher, UntouchableView untouchableView, ImageView imageView, View view, DlsTextView dlsTextView, ImageView imageView2, View view2, ViewStub viewStub) {
        this.f44964a = viewGroup;
        this.b = constraintLayout;
        this.f44965c = quantityTextSwitcher;
        this.f44966d = untouchableView;
        this.f44967e = imageView;
        this.f44968f = view;
        this.f44969g = dlsTextView;
        this.f44970h = imageView2;
        this.f44971i = view2;
        this.f44972j = viewStub;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f44964a;
    }
}
