package in.swiggy.android.blpathways.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f30565a;
    public final AppCompatImageView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FrameLayout f30566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MaterialTextView f30567d;

    public i(ViewGroup viewGroup, AppCompatImageView appCompatImageView, FrameLayout frameLayout, MaterialTextView materialTextView) {
        this.f30565a = viewGroup;
        this.b = appCompatImageView;
        this.f30566c = frameLayout;
        this.f30567d = materialTextView;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f30565a;
    }
}
