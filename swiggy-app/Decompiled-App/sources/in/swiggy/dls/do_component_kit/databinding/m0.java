package in.swiggy.dls.do_component_kit.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class m0 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f82653a;
    public final DlsTextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f82654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DlsTextView f82655d;

    public m0(ViewGroup viewGroup, DlsTextView dlsTextView, ImageView imageView, DlsTextView dlsTextView2) {
        this.f82653a = viewGroup;
        this.b = dlsTextView;
        this.f82654c = imageView;
        this.f82655d = dlsTextView2;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f82653a;
    }
}
