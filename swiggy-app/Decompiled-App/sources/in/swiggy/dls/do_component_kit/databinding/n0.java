package in.swiggy.dls.do_component_kit.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class n0 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f82656a;
    public final DlsTextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f82657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DlsTextView f82658d;

    public n0(ViewGroup viewGroup, DlsTextView dlsTextView, ImageView imageView, DlsTextView dlsTextView2) {
        this.f82656a = viewGroup;
        this.b = dlsTextView;
        this.f82657c = imageView;
        this.f82658d = dlsTextView2;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f82656a;
    }
}
