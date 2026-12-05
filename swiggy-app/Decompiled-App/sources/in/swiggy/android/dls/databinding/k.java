package in.swiggy.android.dls.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class k implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f45004a;
    public final ImageView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DlsTextView f45005c;

    public k(ViewGroup viewGroup, ImageView imageView, DlsTextView dlsTextView) {
        this.f45004a = viewGroup;
        this.b = imageView;
        this.f45005c = dlsTextView;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f45004a;
    }
}
