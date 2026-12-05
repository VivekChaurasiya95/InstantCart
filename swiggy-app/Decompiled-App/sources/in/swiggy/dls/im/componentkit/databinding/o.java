package in.swiggy.dls.im.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class o implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f83693a;
    public final DlsTextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout f83694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DlsTextView f83695d;

    public o(ViewGroup viewGroup, DlsTextView dlsTextView, LinearLayout linearLayout, DlsTextView dlsTextView2) {
        this.f83693a = viewGroup;
        this.b = dlsTextView;
        this.f83694c = linearLayout;
        this.f83695d = dlsTextView2;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f83693a;
    }
}
