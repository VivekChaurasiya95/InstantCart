package in.swiggy.dls.im.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f83663a;
    public final DlsTextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DlsTextView f83664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatImageView f83665d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinearLayout f83666e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f83667f;

    public j(ViewGroup viewGroup, DlsTextView dlsTextView, DlsTextView dlsTextView2, AppCompatImageView appCompatImageView, LinearLayout linearLayout, View view) {
        this.f83663a = viewGroup;
        this.b = dlsTextView;
        this.f83664c = dlsTextView2;
        this.f83665d = appCompatImageView;
        this.f83666e = linearLayout;
        this.f83667f = view;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f83663a;
    }
}
