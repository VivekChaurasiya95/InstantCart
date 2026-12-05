package in.swiggy.android.dls.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class l implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f45006a;
    public final DlsTextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f45007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DlsTextView f45008d;

    public l(ViewGroup viewGroup, DlsTextView dlsTextView, ImageView imageView, DlsTextView dlsTextView2) {
        this.f45006a = viewGroup;
        this.b = dlsTextView;
        this.f45007c = imageView;
        this.f45008d = dlsTextView2;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f45006a;
    }
}
