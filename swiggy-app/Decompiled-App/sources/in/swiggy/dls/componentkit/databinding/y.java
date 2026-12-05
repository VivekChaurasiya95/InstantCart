package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class y implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f80803a;
    public final MaterialTextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f80804c;

    public y(ViewGroup viewGroup, MaterialTextView materialTextView, AppCompatImageView appCompatImageView) {
        this.f80803a = viewGroup;
        this.b = materialTextView;
        this.f80804c = appCompatImageView;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80803a;
    }
}
