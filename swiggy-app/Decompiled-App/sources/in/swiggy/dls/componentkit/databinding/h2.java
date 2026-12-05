package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes.dex */
public final class h2 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f80510a;
    public final DlsTextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DlsTextView f80511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DlsTextView f80512d;

    public h2(ViewGroup viewGroup, DlsTextView dlsTextView, DlsTextView dlsTextView2, DlsTextView dlsTextView3) {
        this.f80510a = viewGroup;
        this.b = dlsTextView;
        this.f80511c = dlsTextView2;
        this.f80512d = dlsTextView3;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80510a;
    }
}
