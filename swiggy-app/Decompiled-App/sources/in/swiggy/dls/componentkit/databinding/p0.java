package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Guideline;
import in.swiggy.android.dls.textview.SpannableTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class p0 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f80612a;
    public final AppCompatImageView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Guideline f80613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SpannableTextView f80614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f80615e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Guideline f80616f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SpannableTextView f80617g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SpannableTextView f80618h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Guideline f80619i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final SpannableTextView f80620j;

    public p0(ViewGroup viewGroup, AppCompatImageView appCompatImageView, Guideline guideline, SpannableTextView spannableTextView, View view, Guideline guideline2, SpannableTextView spannableTextView2, SpannableTextView spannableTextView3, Guideline guideline3, SpannableTextView spannableTextView4) {
        this.f80612a = viewGroup;
        this.b = appCompatImageView;
        this.f80613c = guideline;
        this.f80614d = spannableTextView;
        this.f80615e = view;
        this.f80616f = guideline2;
        this.f80617g = spannableTextView2;
        this.f80618h = spannableTextView3;
        this.f80619i = guideline3;
        this.f80620j = spannableTextView4;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80612a;
    }
}
