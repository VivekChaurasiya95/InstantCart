package in.swiggy.android.dls.databinding;

import android.view.View;
import android.view.ViewGroup;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class n implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f45018a;
    public final DlsTextView b;

    public n(ViewGroup viewGroup, DlsTextView dlsTextView) {
        this.f45018a = viewGroup;
        this.b = dlsTextView;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f45018a;
    }
}
