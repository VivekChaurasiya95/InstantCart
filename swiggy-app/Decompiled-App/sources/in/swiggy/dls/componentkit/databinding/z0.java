package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class z0 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f80829a;
    public final DlsTextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DlsTextView f80830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatImageView f80831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConstraintLayout f80832e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f80833f;

    public z0(ViewGroup viewGroup, DlsTextView dlsTextView, DlsTextView dlsTextView2, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout, View view) {
        this.f80829a = viewGroup;
        this.b = dlsTextView;
        this.f80830c = dlsTextView2;
        this.f80831d = appCompatImageView;
        this.f80832e = constraintLayout;
        this.f80833f = view;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80829a;
    }
}
