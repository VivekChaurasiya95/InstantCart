package in.swiggy.android.dls.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.a11y.UntouchableView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f44973a;
    public final ConstraintLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final UntouchableView f44974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f44975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f44976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final DlsTextView f44977f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ImageView f44978g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f44979h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ViewStub f44980i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ViewStub f44981j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ViewStub f44982k;

    public b(ViewGroup viewGroup, ConstraintLayout constraintLayout, UntouchableView untouchableView, ImageView imageView, View view, DlsTextView dlsTextView, ImageView imageView2, View view2, ViewStub viewStub, ViewStub viewStub2, ViewStub viewStub3) {
        this.f44973a = viewGroup;
        this.b = constraintLayout;
        this.f44974c = untouchableView;
        this.f44975d = imageView;
        this.f44976e = view;
        this.f44977f = dlsTextView;
        this.f44978g = imageView2;
        this.f44979h = view2;
        this.f44980i = viewStub;
        this.f44981j = viewStub2;
        this.f44982k = viewStub3;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f44973a;
    }
}
