package in.swiggy.dls.do_component_kit.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class o0 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f82659a;
    public final DlsTextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f82660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinearLayout f82661d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DlsTextView f82662e;

    public o0(ViewGroup viewGroup, DlsTextView dlsTextView, ImageView imageView, LinearLayout linearLayout, DlsTextView dlsTextView2) {
        this.f82659a = viewGroup;
        this.b = dlsTextView;
        this.f82660c = imageView;
        this.f82661d = linearLayout;
        this.f82662e = dlsTextView2;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f82659a;
    }
}
