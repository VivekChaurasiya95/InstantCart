package in.swiggy.android.dls.databinding;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f45001a;
    public final AppCompatImageView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DlsTextView f45002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatImageView f45003d;

    public j(ViewGroup viewGroup, AppCompatImageView appCompatImageView, DlsTextView dlsTextView, AppCompatImageView appCompatImageView2) {
        this.f45001a = viewGroup;
        this.b = appCompatImageView;
        this.f45002c = dlsTextView;
        this.f45003d = appCompatImageView2;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f45001a;
    }
}
