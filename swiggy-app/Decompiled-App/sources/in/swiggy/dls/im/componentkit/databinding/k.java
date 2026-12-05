package in.swiggy.dls.im.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class k implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f83668a;
    public final DlsTextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FrameLayout f83669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DlsIcon f83670d;

    public k(ViewGroup viewGroup, DlsTextView dlsTextView, FrameLayout frameLayout, DlsIcon dlsIcon) {
        this.f83668a = viewGroup;
        this.b = dlsTextView;
        this.f83669c = frameLayout;
        this.f83670d = dlsIcon;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f83668a;
    }
}
