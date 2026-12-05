package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class h0 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f80509a;
    public final DlsTextView b;

    public h0(ViewGroup viewGroup, DlsTextView dlsTextView) {
        this.f80509a = viewGroup;
        this.b = dlsTextView;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80509a;
    }
}
