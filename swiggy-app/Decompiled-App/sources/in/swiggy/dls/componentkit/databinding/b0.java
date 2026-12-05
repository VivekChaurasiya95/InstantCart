package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.textview.MaterialTextView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class b0 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f80344a;
    public final MaterialTextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DlsTextView f80345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatImageView f80346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConstraintLayout f80347e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f80348f;

    public b0(ViewGroup viewGroup, MaterialTextView materialTextView, DlsTextView dlsTextView, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout, View view) {
        this.f80344a = viewGroup;
        this.b = materialTextView;
        this.f80345c = dlsTextView;
        this.f80346d = appCompatImageView;
        this.f80347e = constraintLayout;
        this.f80348f = view;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80344a;
    }
}
