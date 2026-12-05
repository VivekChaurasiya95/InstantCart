package in.swiggy.android.doeventdetail.ui;

import android.content.Context;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.animation.core.v1;
import in.swiggy.android.doutils.l;
import in.swiggy.android.view.DineoutToolbar;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends v1 {
    public void w() {
        int i2 = in.swiggy.android.commonsui.ui.h.share_20dp;
        Toolbar toolbar = (Toolbar) this.b;
        boolean z = toolbar instanceof DineoutToolbar;
        DineoutToolbar dineoutToolbar = z ? (DineoutToolbar) toolbar : null;
        if (dineoutToolbar != null) {
            dineoutToolbar.D(i2);
        }
        int i3 = in.swiggy.android.dls.i.dls_generic_nav_arrow_back_20dp;
        DineoutToolbar dineoutToolbar2 = z ? (DineoutToolbar) toolbar : null;
        if (dineoutToolbar2 != null) {
            dineoutToolbar2.C(i3);
        }
        int i4 = in.swiggy.android.doutils.i.bg_round_dineout_v2_toolbar_icon;
        DineoutToolbar dineoutToolbar3 = toolbar instanceof DineoutToolbar ? (DineoutToolbar) toolbar : null;
        if (dineoutToolbar3 != null) {
            dineoutToolbar3.setNavigationUpImageBg(i4);
        }
        DineoutToolbar dineoutToolbar4 = z ? (DineoutToolbar) toolbar : null;
        if (dineoutToolbar4 != null) {
            dineoutToolbar4.setShareBg(i4);
        }
        DineoutToolbar dineoutToolbar5 = z ? (DineoutToolbar) toolbar : null;
        if (dineoutToolbar5 != null) {
            dineoutToolbar5.setFavoriteBg(i4);
        }
        DineoutToolbar dineoutToolbar6 = z ? (DineoutToolbar) toolbar : null;
        if (dineoutToolbar6 != null) {
            Context context = toolbar.getContext();
            context.getClass();
            dineoutToolbar6.setToolbarIconTint(in.swiggy.android.widget.instamart.grid.di.a.l(context, in.swiggy.android.dls.f.textColorHighestEmphasis));
        }
        int i5 = l.dineout_fav_v2_webp;
        int i6 = l.dineout_fav_v2_reverse_webp;
        DineoutToolbar dineoutToolbar7 = z ? (DineoutToolbar) toolbar : null;
        if (dineoutToolbar7 != null) {
            dineoutToolbar7.A(i5, i6);
        }
    }

    public void x(boolean z) {
        DineoutToolbar dineoutToolbar;
        Toolbar toolbar = (Toolbar) this.b;
        if (z) {
            dineoutToolbar = toolbar instanceof DineoutToolbar ? (DineoutToolbar) toolbar : null;
            if (dineoutToolbar != null) {
                dineoutToolbar.D(in.swiggy.android.commonsui.ui.h.share_20dp);
                dineoutToolbar.C(in.swiggy.android.dls.i.dls_generic_nav_arrow_back_20dp);
                dineoutToolbar.setNavigationUpImageBg(in.swiggy.android.doutils.i.bg_round_drak);
                dineoutToolbar.setShareBg(in.swiggy.android.doutils.i.bg_round_drak);
                return;
            }
            return;
        }
        dineoutToolbar = toolbar instanceof DineoutToolbar ? (DineoutToolbar) toolbar : null;
        if (dineoutToolbar != null) {
            dineoutToolbar.D(in.swiggy.android.commonsui.ui.h.share_20dp);
            dineoutToolbar.C(in.swiggy.android.dls.i.dls_generic_nav_arrow_back_20dp);
            dineoutToolbar.setShareBg(in.swiggy.android.doutils.i.bg_round_image);
            dineoutToolbar.setNavigationUpImageBg(in.swiggy.android.doutils.i.bg_round_image);
            dineoutToolbar.setFavoriteBg(in.swiggy.android.doutils.i.bg_round_image);
        }
    }

    public void y(boolean z) {
        DineoutToolbar dineoutToolbar;
        x(z);
        Toolbar toolbar = (Toolbar) this.b;
        if (z) {
            dineoutToolbar = toolbar instanceof DineoutToolbar ? (DineoutToolbar) toolbar : null;
            if (dineoutToolbar != null) {
                dineoutToolbar.y();
                return;
            }
            return;
        }
        dineoutToolbar = toolbar instanceof DineoutToolbar ? (DineoutToolbar) toolbar : null;
        if (dineoutToolbar != null) {
            dineoutToolbar.B();
        }
    }
}
