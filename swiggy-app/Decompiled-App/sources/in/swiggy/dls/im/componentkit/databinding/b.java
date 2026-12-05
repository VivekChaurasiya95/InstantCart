package in.swiggy.dls.im.componentkit.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f83609a;
    public final ConstraintLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DlsIcon f83610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f83611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FrameLayout f83612e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ImageCard f83613f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f83614g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final DlsTextView f83615h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final DlsTextView f83616i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final DlsTextView f83617j;

    public b(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, DlsIcon dlsIcon, View view, FrameLayout frameLayout, ImageCard imageCard, View view2, DlsTextView dlsTextView, DlsTextView dlsTextView2, DlsTextView dlsTextView3) {
        this.f83609a = constraintLayout;
        this.b = constraintLayout2;
        this.f83610c = dlsIcon;
        this.f83611d = view;
        this.f83612e = frameLayout;
        this.f83613f = imageCard;
        this.f83614g = view2;
        this.f83615h = dlsTextView;
        this.f83616i = dlsTextView2;
        this.f83617j = dlsTextView3;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f83609a;
    }
}
