package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class k1 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f80562a;
    public final DlsTextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f80563c;

    public k1(ViewGroup viewGroup, DlsTextView dlsTextView, View view) {
        this.f80562a = viewGroup;
        this.b = dlsTextView;
        this.f80563c = view;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80562a;
    }
}
