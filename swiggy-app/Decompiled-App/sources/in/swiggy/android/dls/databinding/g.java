package in.swiggy.android.dls.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f44991a;
    public final AppCompatImageView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout f44992c;

    public g(ViewGroup viewGroup, AppCompatImageView appCompatImageView, LinearLayout linearLayout) {
        this.f44991a = viewGroup;
        this.b = appCompatImageView;
        this.f44992c = linearLayout;
    }

    public static g a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            com.google.gson.internal.c.s("parent");
            return null;
        }
        layoutInflater.inflate(in.swiggy.android.dls.m.layout_dropdown_chip, viewGroup);
        int i2 = in.swiggy.android.dls.k.dropdown_chip_chevron;
        AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
        if (appCompatImageView != null) {
            i2 = in.swiggy.android.dls.k.dropdown_chip_view_container;
            LinearLayout linearLayout = (LinearLayout) com.facebook.appevents.c.u(viewGroup, i2);
            if (linearLayout != null) {
                return new g(viewGroup, appCompatImageView, linearLayout);
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i2)));
        return null;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f44991a;
    }
}
