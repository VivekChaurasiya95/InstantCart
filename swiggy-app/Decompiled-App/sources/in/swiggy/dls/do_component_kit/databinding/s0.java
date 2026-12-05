package in.swiggy.dls.do_component_kit.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class s0 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f82663a;
    public final DlsTextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f82664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DlsTextView f82665d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DlsTextView f82666e;

    public s0(ViewGroup viewGroup, DlsTextView dlsTextView, ImageView imageView, DlsTextView dlsTextView2, DlsTextView dlsTextView3) {
        this.f82663a = viewGroup;
        this.b = dlsTextView;
        this.f82664c = imageView;
        this.f82665d = dlsTextView2;
        this.f82666e = dlsTextView3;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f82663a;
    }
}
