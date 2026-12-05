package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class t2 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f80721a;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f80722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DlsTextView f80723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DlsTextView f80724e;

    public t2(ConstraintLayout constraintLayout, View view, AppCompatImageView appCompatImageView, DlsTextView dlsTextView, DlsTextView dlsTextView2) {
        this.f80721a = constraintLayout;
        this.b = view;
        this.f80722c = appCompatImageView;
        this.f80723d = dlsTextView;
        this.f80724e = dlsTextView2;
    }

    public static t2 a(View view) {
        int i2 = in.swiggy.dls.componentkit.g.divider;
        View viewU = com.facebook.appevents.c.u(view, i2);
        if (viewU != null) {
            i2 = in.swiggy.dls.componentkit.g.iv_lock_icon;
            AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(view, i2);
            if (appCompatImageView != null) {
                i2 = in.swiggy.dls.componentkit.g.movMessage;
                DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(view, i2);
                if (dlsTextView != null) {
                    i2 = in.swiggy.dls.componentkit.g.priceValue;
                    DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(view, i2);
                    if (dlsTextView2 != null) {
                        return new t2((ConstraintLayout) view, viewU, appCompatImageView, dlsTextView, dlsTextView2);
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
        return null;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80721a;
    }
}
