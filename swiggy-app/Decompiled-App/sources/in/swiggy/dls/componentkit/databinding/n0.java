package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import in.swiggy.android.dls.onelabel.OneBanner;
import in.swiggy.dls.componentkit.overlay.Overlay;

/* JADX INFO: loaded from: classes8.dex */
public final class n0 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f80596a;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f80597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OneBanner f80598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Overlay f80599e;

    public n0(ViewGroup viewGroup, View view, AppCompatImageView appCompatImageView, OneBanner oneBanner, Overlay overlay) {
        this.f80596a = viewGroup;
        this.b = view;
        this.f80597c = appCompatImageView;
        this.f80598d = oneBanner;
        this.f80599e = overlay;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80596a;
    }
}
