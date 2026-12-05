package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.a11y.UntouchableView;
import in.swiggy.android.dls.addbutton.QuantityTextSwitcher;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class i implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f80513a;
    public final ConstraintLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final QuantityTextSwitcher f80514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final UntouchableView f80515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageView f80516e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f80517f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final DlsTextView f80518g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ImageView f80519h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f80520i;

    public i(ViewGroup viewGroup, ConstraintLayout constraintLayout, QuantityTextSwitcher quantityTextSwitcher, UntouchableView untouchableView, ImageView imageView, View view, DlsTextView dlsTextView, ImageView imageView2, View view2) {
        this.f80513a = viewGroup;
        this.b = constraintLayout;
        this.f80514c = quantityTextSwitcher;
        this.f80515d = untouchableView;
        this.f80516e = imageView;
        this.f80517f = view;
        this.f80518g = dlsTextView;
        this.f80519h = imageView2;
        this.f80520i = view2;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80513a;
    }
}
