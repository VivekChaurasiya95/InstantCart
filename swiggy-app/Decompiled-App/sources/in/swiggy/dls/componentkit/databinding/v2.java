package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import in.swiggy.android.dls.addbutton.AddItemButton;
import in.swiggy.android.dls.addbutton.UnavailableItemButton;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class v2 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f80752a;
    public final ConstraintLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f80753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatImageView f80754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AddItemButton f80755e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Guideline f80756f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ImageCard f80757g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final DlsTextView f80758h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final DlsTextView f80759i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final DlsTextView f80760j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final DlsStrikethroughTextView f80761k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final DlsTextView f80762l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final UnavailableItemButton f80763m;

    public v2(ViewGroup viewGroup, ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AddItemButton addItemButton, Guideline guideline, ImageCard imageCard, DlsTextView dlsTextView, DlsTextView dlsTextView2, DlsTextView dlsTextView3, DlsStrikethroughTextView dlsStrikethroughTextView, DlsTextView dlsTextView4, UnavailableItemButton unavailableItemButton) {
        this.f80752a = viewGroup;
        this.b = constraintLayout;
        this.f80753c = appCompatImageView;
        this.f80754d = appCompatImageView2;
        this.f80755e = addItemButton;
        this.f80756f = guideline;
        this.f80757g = imageCard;
        this.f80758h = dlsTextView;
        this.f80759i = dlsTextView2;
        this.f80760j = dlsTextView3;
        this.f80761k = dlsStrikethroughTextView;
        this.f80762l = dlsTextView4;
        this.f80763m = unavailableItemButton;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80752a;
    }
}
