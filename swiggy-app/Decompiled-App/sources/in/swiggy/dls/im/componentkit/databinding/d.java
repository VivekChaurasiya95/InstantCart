package in.swiggy.dls.im.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f83630a;
    public final LinearLayoutCompat b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MaterialTextView f83631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatImageView f83632d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AppCompatImageView f83633e;

    public d(ViewGroup viewGroup, LinearLayoutCompat linearLayoutCompat, MaterialTextView materialTextView, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2) {
        this.f83630a = viewGroup;
        this.b = linearLayoutCompat;
        this.f83631c = materialTextView;
        this.f83632d = appCompatImageView;
        this.f83633e = appCompatImageView2;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f83630a;
    }
}
