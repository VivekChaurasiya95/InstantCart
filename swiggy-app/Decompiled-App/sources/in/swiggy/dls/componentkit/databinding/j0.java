package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.addbutton.UnavailableItemButton;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.menuitem.dishtagitem.DishTagItem;

/* JADX INFO: loaded from: classes8.dex */
public final class j0 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f80524a;
    public final DlsTextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AddItemButtonV2 f80525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatImageView f80526d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageCard f80527e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AppCompatImageView f80528f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f80529g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final DlsTextView f80530h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final DlsStrikethroughTextView f80531i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AppCompatImageView f80532j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final DlsTextView f80533k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final DishTagItem f80534l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final UnavailableItemButton f80535m;

    public j0(ViewGroup viewGroup, DlsTextView dlsTextView, AddItemButtonV2 addItemButtonV2, AppCompatImageView appCompatImageView, ImageCard imageCard, AppCompatImageView appCompatImageView2, View view, DlsTextView dlsTextView2, DlsStrikethroughTextView dlsStrikethroughTextView, AppCompatImageView appCompatImageView3, DlsTextView dlsTextView3, DishTagItem dishTagItem, UnavailableItemButton unavailableItemButton) {
        this.f80524a = viewGroup;
        this.b = dlsTextView;
        this.f80525c = addItemButtonV2;
        this.f80526d = appCompatImageView;
        this.f80527e = imageCard;
        this.f80528f = appCompatImageView2;
        this.f80529g = view;
        this.f80530h = dlsTextView2;
        this.f80531i = dlsStrikethroughTextView;
        this.f80532j = appCompatImageView3;
        this.f80533k = dlsTextView3;
        this.f80534l = dishTagItem;
        this.f80535m = unavailableItemButton;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80524a;
    }
}
