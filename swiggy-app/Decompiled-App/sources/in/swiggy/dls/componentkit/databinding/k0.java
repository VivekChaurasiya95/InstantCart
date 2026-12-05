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
public final class k0 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f80550a;
    public final AddItemButtonV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f80551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f80552d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageCard f80553e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AppCompatImageView f80554f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f80555g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final DlsTextView f80556h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final DlsStrikethroughTextView f80557i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AppCompatImageView f80558j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final DlsTextView f80559k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final DishTagItem f80560l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final UnavailableItemButton f80561m;
    public final t2 n;

    public k0(ViewGroup viewGroup, AddItemButtonV2 addItemButtonV2, AppCompatImageView appCompatImageView, View view, ImageCard imageCard, AppCompatImageView appCompatImageView2, View view2, DlsTextView dlsTextView, DlsStrikethroughTextView dlsStrikethroughTextView, AppCompatImageView appCompatImageView3, DlsTextView dlsTextView2, DishTagItem dishTagItem, UnavailableItemButton unavailableItemButton, t2 t2Var) {
        this.f80550a = viewGroup;
        this.b = addItemButtonV2;
        this.f80551c = appCompatImageView;
        this.f80552d = view;
        this.f80553e = imageCard;
        this.f80554f = appCompatImageView2;
        this.f80555g = view2;
        this.f80556h = dlsTextView;
        this.f80557i = dlsStrikethroughTextView;
        this.f80558j = appCompatImageView3;
        this.f80559k = dlsTextView2;
        this.f80560l = dishTagItem;
        this.f80561m = unavailableItemButton;
        this.n = t2Var;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80550a;
    }
}
