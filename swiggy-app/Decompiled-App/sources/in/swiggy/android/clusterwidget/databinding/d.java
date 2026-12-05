package in.swiggy.android.clusterwidget.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f31136a;
    public final AppCompatImageView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FrameLayout f31137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ViewStub f31138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ViewStub f31139e;

    public d(ViewGroup viewGroup, AppCompatImageView appCompatImageView, FrameLayout frameLayout, ViewStub viewStub, ViewStub viewStub2) {
        this.f31136a = viewGroup;
        this.b = appCompatImageView;
        this.f31137c = frameLayout;
        this.f31138d = viewStub;
        this.f31139e = viewStub2;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f31136a;
    }
}
