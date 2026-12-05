package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class x implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f80788a;
    public final MaterialTextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f80789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f80790d;

    public x(ViewGroup viewGroup, MaterialTextView materialTextView, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout) {
        this.f80788a = viewGroup;
        this.b = materialTextView;
        this.f80789c = appCompatImageView;
        this.f80790d = constraintLayout;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80788a;
    }
}
