package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class d2 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f80428a;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f80429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FrameLayout f80430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DlsTextView f80431e;

    public d2(ViewGroup viewGroup, View view, AppCompatImageView appCompatImageView, FrameLayout frameLayout, DlsTextView dlsTextView) {
        this.f80428a = viewGroup;
        this.b = view;
        this.f80429c = appCompatImageView;
        this.f80430d = frameLayout;
        this.f80431e = dlsTextView;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80428a;
    }
}
