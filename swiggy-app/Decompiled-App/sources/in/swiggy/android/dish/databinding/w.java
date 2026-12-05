package in.swiggy.android.dish.databinding;

import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.textview.MaterialTextView;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.dish.views.CustomDishRatingBar;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.menuitem.HorizontalMenuItemRating;
import in.swiggy.dls.componentkit.menuitem.rating.MenuItemRating;
import in.swiggy.dls.componentkit.ratingbar.SwiggyRatingBar;

/* JADX INFO: loaded from: classes6.dex */
public final class w extends androidx.databinding.z {
    public final MaterialTextView A;
    public final DlsTextView B;
    public in.swiggy.android.menucommons.viewmodel.b C;
    public long D;
    public final CustomDishRatingBar w;
    public final ConstraintLayout x;
    public final HorizontalMenuItemRating y;
    public final MenuItemRating z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, null, null);
        CustomDishRatingBar customDishRatingBar = (CustomDishRatingBar) objArrX[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[3];
        HorizontalMenuItemRating horizontalMenuItemRating = (HorizontalMenuItemRating) objArrX[1];
        MenuItemRating menuItemRating = (MenuItemRating) objArrX[2];
        MaterialTextView materialTextView = (MaterialTextView) objArrX[5];
        DlsTextView dlsTextView = (DlsTextView) objArrX[6];
        this.w = customDishRatingBar;
        this.x = constraintLayout;
        this.y = horizontalMenuItemRating;
        this.z = menuItemRating;
        this.A = materialTextView;
        this.B = dlsTextView;
        this.D = -1L;
        customDishRatingBar.setTag(null);
        constraintLayout.setTag(null);
        horizontalMenuItemRating.setTag(null);
        menuItemRating.setTag(null);
        ((CardView) objArrX[0]).setTag(null);
        materialTextView.setTag(null);
        dlsTextView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.menucommons.viewmodel.b) obj);
        return true;
    }

    public final void Z(in.swiggy.android.menucommons.viewmodel.b bVar) {
        this.C = bVar;
        synchronized (this) {
            this.D |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        in.swiggy.dls.componentkit.menuitem.z zVar;
        String str;
        boolean z;
        boolean z2;
        boolean z3;
        float fFloor;
        in.swiggy.dls.componentkit.menuitem.rating.e eVar;
        long j4;
        int i2;
        boolean z4;
        synchronized (this) {
            j2 = this.D;
            j3 = 0;
            this.D = 0L;
        }
        in.swiggy.android.menucommons.viewmodel.b bVar = this.C;
        long j5 = 3;
        long j6 = j2 & 3;
        String str2 = null;
        boolean z5 = false;
        if (j6 != 0) {
            if (bVar != null) {
                str2 = bVar.f56162e;
                eVar = bVar.f56167j;
                str = bVar.f56160c;
                float f2 = bVar.b;
                double d2 = f2 % 1.0f;
                if (FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE <= d2 && d2 <= 0.2d) {
                    fFloor = (float) Math.floor(f2);
                } else if (0.3d > d2 || d2 > 0.7d) {
                    fFloor = (0.8d > d2 || d2 > 0.9d) ? f2 : ((float) Math.floor(f2)) + 1.0f;
                } else {
                    fFloor = ((float) Math.floor(f2)) + 0.5f;
                }
                z = bVar.f56166i;
                z2 = bVar.f56165h;
                zVar = bVar.f56164g;
                z4 = bVar.f56163f;
            } else {
                zVar = null;
                str = null;
                z = false;
                z4 = false;
                z2 = false;
                fFloor = 0.0f;
                eVar = null;
            }
            z3 = !z4;
            if (j6 != 0) {
                j2 = !z4 ? j2 | 32 : j2 | 16;
            }
        } else {
            j3 = 0;
            j5 = 3;
            zVar = null;
            str = null;
            z = false;
            z2 = false;
            z3 = false;
            fFloor = 0.0f;
            eVar = null;
        }
        if ((j2 & 2) != j3) {
            i2 = in.swiggy.android.dls.f.textAppearanceBody2Medium;
            j4 = 2;
        } else {
            j4 = 2;
            i2 = 0;
        }
        boolean z6 = ((j2 & 32) == j3 || bVar == null) ? false : bVar.f56161d;
        long j7 = j2 & j5;
        if (j7 != j3) {
            if (!z3) {
                z6 = false;
            }
            if (j7 != j3) {
                j2 = z6 ? j2 | 8 : j2 | 4;
            }
        } else {
            z6 = false;
        }
        boolean z7 = (j2 & 8) != j3 ? !z : false;
        long j8 = j2 & j5;
        if (j8 != j3 && z6) {
            z5 = z7;
        }
        if (j8 != j3) {
            SwiggyRatingBar.j(this.w, fFloor);
            com.facebook.appevents.c.z0(this.x, z5);
            com.facebook.appevents.c.z0(this.y, z2);
            this.y.setDataModel(zVar);
            com.facebook.appevents.c.z0(this.z, z);
            this.z.setDataModel(eVar);
            com.bumptech.glide.d.y0(this.A, str);
            com.bumptech.glide.d.y0(this.B, str2);
        }
        if ((j2 & j4) != j3) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.y(this.A, i2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 2L;
        }
        C();
    }
}
