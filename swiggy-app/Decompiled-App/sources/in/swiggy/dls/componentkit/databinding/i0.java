package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class i0 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f80521a;
    public final DlsTextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DlsTextView f80522c;

    public i0(ViewGroup viewGroup, DlsTextView dlsTextView, DlsTextView dlsTextView2) {
        this.f80521a = viewGroup;
        this.b = dlsTextView;
        this.f80522c = dlsTextView2;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80521a;
    }
}
