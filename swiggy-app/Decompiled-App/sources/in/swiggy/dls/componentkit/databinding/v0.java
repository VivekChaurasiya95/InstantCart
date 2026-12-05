package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class v0 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f80748a;
    public final AppCompatImageView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f80749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DlsTextView f80750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f80751e;

    public v0(ViewGroup viewGroup, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, DlsTextView dlsTextView, View view) {
        this.f80748a = viewGroup;
        this.b = appCompatImageView;
        this.f80749c = appCompatImageView2;
        this.f80750d = dlsTextView;
        this.f80751e = view;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80748a;
    }
}
