package in.swiggy.android.blpathways.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f30549a;
    public final AppCompatImageView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ViewStub f30550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ViewStub f30551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MaterialTextView f30552e;

    public b(ViewGroup viewGroup, AppCompatImageView appCompatImageView, ViewStub viewStub, ViewStub viewStub2, MaterialTextView materialTextView) {
        this.f30549a = viewGroup;
        this.b = appCompatImageView;
        this.f30550c = viewStub;
        this.f30551d = viewStub2;
        this.f30552e = materialTextView;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f30549a;
    }
}
