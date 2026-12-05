package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class s1 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f80695a;
    public final ImageButton b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageButton f80696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DlsTextView f80697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DlsTextView f80698e;

    public s1(ViewGroup viewGroup, ImageButton imageButton, ImageButton imageButton2, DlsTextView dlsTextView, DlsTextView dlsTextView2) {
        this.f80695a = viewGroup;
        this.b = imageButton;
        this.f80696c = imageButton2;
        this.f80697d = dlsTextView;
        this.f80698e = dlsTextView2;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80695a;
    }
}
