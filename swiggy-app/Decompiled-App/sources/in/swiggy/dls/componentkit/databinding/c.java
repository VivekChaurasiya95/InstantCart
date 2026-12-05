package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes.dex */
public final class c implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f80361a;
    public final DlsIcon b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f80362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DlsIcon f80363d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AppCompatImageView f80364e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f80365f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f80366g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final DlsIcon f80367h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinearLayout f80368i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final DlsTextView f80369j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final DlsTextView f80370k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final DlsTextView f80371l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final AppCompatImageView f80372m;
    public final ViewStub n;
    public final DlsTextView o;

    public c(ViewGroup viewGroup, DlsIcon dlsIcon, View view, DlsIcon dlsIcon2, AppCompatImageView appCompatImageView, View view2, View view3, DlsIcon dlsIcon3, LinearLayout linearLayout, DlsTextView dlsTextView, DlsTextView dlsTextView2, DlsTextView dlsTextView3, AppCompatImageView appCompatImageView2, ViewStub viewStub, DlsTextView dlsTextView4) {
        this.f80361a = viewGroup;
        this.b = dlsIcon;
        this.f80362c = view;
        this.f80363d = dlsIcon2;
        this.f80364e = appCompatImageView;
        this.f80365f = view2;
        this.f80366g = view3;
        this.f80367h = dlsIcon3;
        this.f80368i = linearLayout;
        this.f80369j = dlsTextView;
        this.f80370k = dlsTextView2;
        this.f80371l = dlsTextView3;
        this.f80372m = appCompatImageView2;
        this.n = viewStub;
        this.o = dlsTextView4;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80361a;
    }
}
