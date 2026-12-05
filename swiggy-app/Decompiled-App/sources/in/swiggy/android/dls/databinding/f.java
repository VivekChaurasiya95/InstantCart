package in.swiggy.android.dls.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f44988a;
    public final AppCompatImageView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DlsTextView f44989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinearLayout f44990d;

    public f(ViewGroup viewGroup, AppCompatImageView appCompatImageView, DlsTextView dlsTextView, LinearLayout linearLayout) {
        this.f44988a = viewGroup;
        this.b = appCompatImageView;
        this.f44989c = dlsTextView;
        this.f44990d = linearLayout;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f44988a;
    }
}
