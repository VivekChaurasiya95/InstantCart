package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.textview.MaterialTextView;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class s0 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f80683a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MaterialTextView f80684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageCard f80685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AppCompatTextView f80686e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AppCompatTextView f80687f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ViewStub f80688g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final DlsTextView f80689h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ViewStub f80690i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final DlsTextView f80691j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final DlsStrikethroughTextView f80692k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AppCompatImageView f80693l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final DlsTextView f80694m;
    public final ViewStub n;

    public s0(ViewGroup viewGroup, b bVar, MaterialTextView materialTextView, ImageCard imageCard, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, ViewStub viewStub, DlsTextView dlsTextView, ViewStub viewStub2, DlsTextView dlsTextView2, DlsStrikethroughTextView dlsStrikethroughTextView, AppCompatImageView appCompatImageView, DlsTextView dlsTextView3, ViewStub viewStub3) {
        this.f80683a = viewGroup;
        this.b = bVar;
        this.f80684c = materialTextView;
        this.f80685d = imageCard;
        this.f80686e = appCompatTextView;
        this.f80687f = appCompatTextView2;
        this.f80688g = viewStub;
        this.f80689h = dlsTextView;
        this.f80690i = viewStub2;
        this.f80691j = dlsTextView2;
        this.f80692k = dlsStrikethroughTextView;
        this.f80693l = appCompatImageView;
        this.f80694m = dlsTextView3;
        this.n = viewStub3;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80683a;
    }
}
