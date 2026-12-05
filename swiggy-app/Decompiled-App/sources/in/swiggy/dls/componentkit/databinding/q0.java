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
public final class q0 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f80637a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MaterialTextView f80638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageCard f80639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AppCompatTextView f80640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AppCompatTextView f80641f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final DlsTextView f80642g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ViewStub f80643h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final DlsTextView f80644i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final DlsStrikethroughTextView f80645j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AppCompatImageView f80646k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final DlsTextView f80647l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ViewStub f80648m;

    public q0(ViewGroup viewGroup, b bVar, MaterialTextView materialTextView, ImageCard imageCard, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, DlsTextView dlsTextView, ViewStub viewStub, DlsTextView dlsTextView2, DlsStrikethroughTextView dlsStrikethroughTextView, AppCompatImageView appCompatImageView, DlsTextView dlsTextView3, ViewStub viewStub2) {
        this.f80637a = viewGroup;
        this.b = bVar;
        this.f80638c = materialTextView;
        this.f80639d = imageCard;
        this.f80640e = appCompatTextView;
        this.f80641f = appCompatTextView2;
        this.f80642g = dlsTextView;
        this.f80643h = viewStub;
        this.f80644i = dlsTextView2;
        this.f80645j = dlsStrikethroughTextView;
        this.f80646k = appCompatImageView;
        this.f80647l = dlsTextView3;
        this.f80648m = viewStub2;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80637a;
    }
}
