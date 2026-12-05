package in.swiggy.android.mxn.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;

/* JADX INFO: loaded from: classes6.dex */
public final class j0 extends androidx.databinding.z {
    public static final SparseIntArray F;
    public in.swiggy.android.mxn.instamart.grid.viewModel.marker.d A;
    public final ConstraintLayout B;
    public final View C;
    public in.swiggy.android.imshoppinglist.shoppingListV2.popup.g D;
    public long E;
    public final AppCompatImageView w;
    public final DlsTextView x;
    public final DlsTextView y;
    public final AppCompatImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.iconBarrier, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, null, F);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[2];
        this.w = appCompatImageView;
        this.x = dlsTextView;
        this.y = dlsTextView2;
        this.z = appCompatImageView2;
        this.E = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.B = constraintLayout;
        constraintLayout.setTag(null);
        View view2 = (View) objArrX[5];
        this.C = view2;
        view2.setTag(null);
        appCompatImageView.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        appCompatImageView2.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 1;
            }
            return true;
        }
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.E |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.A = (in.swiggy.android.mxn.instamart.grid.viewModel.marker.d) obj;
        synchronized (this) {
            this.E |= 4;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        boolean z;
        TextColor textColor;
        in.swiggy.android.dls.imageloading.g gVar;
        in.swiggy.android.dls.imageloading.h hVar;
        String str;
        in.swiggy.android.imshoppinglist.databinding.f fVar;
        String str2;
        String str3;
        boolean z2;
        TextColor textColor2;
        String str4;
        int i2;
        in.swiggy.android.imshoppinglist.shoppingListV2.popup.g gVar2;
        boolean z3;
        int i3;
        in.swiggy.android.imshoppinglist.shoppingListV2.popup.g gVar3;
        String str5;
        boolean z4;
        boolean z5;
        synchronized (this) {
            j2 = this.E;
            j3 = 0;
            this.E = 0L;
        }
        in.swiggy.android.mxn.instamart.grid.viewModel.marker.d dVar = this.A;
        long j7 = 12;
        if ((15 & j2) != 0) {
            if ((j2 & 12) != 0) {
                if (dVar != null) {
                    str = dVar.f59851k;
                    gVar = (in.swiggy.android.dls.imageloading.g) dVar.z.getF87262a();
                    hVar = (in.swiggy.android.dls.imageloading.h) dVar.y.getF87262a();
                    j4 = 14;
                    fVar = dVar.A;
                    str2 = (String) dVar.w.getF87262a();
                    j5 = 13;
                    i3 = dVar.f59853m;
                    z5 = dVar.n;
                    gVar3 = this.D;
                    if (gVar3 == null) {
                        gVar3 = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(23);
                        this.D = gVar3;
                    }
                    gVar3.b = dVar;
                    str4 = dVar.f59852l;
                    str5 = (String) dVar.x.getF87262a();
                } else {
                    j4 = 14;
                    j5 = 13;
                    i3 = 0;
                    z5 = false;
                    gVar = null;
                    hVar = null;
                    str = null;
                    fVar = null;
                    str2 = null;
                    gVar3 = null;
                    str4 = null;
                    str5 = null;
                }
                z2 = !z5;
            } else {
                j3 = 0;
                j7 = 12;
                j4 = 14;
                j5 = 13;
                i3 = 0;
                z2 = false;
                gVar = null;
                hVar = null;
                str = null;
                fVar = null;
                str2 = null;
                gVar3 = null;
                str4 = null;
                str5 = null;
            }
            if ((j2 & j5) != j3) {
                ObservableBoolean observableBoolean = dVar != null ? dVar.t : null;
                R(0, observableBoolean);
                z3 = observableBoolean != null ? observableBoolean.b : false;
                z4 = !z3;
            } else {
                z3 = false;
                z4 = false;
            }
            long j8 = j2 & j4;
            if (j8 != j3) {
                ObservableBoolean observableBoolean2 = dVar != null ? dVar.u : null;
                R(1, observableBoolean2);
                boolean z6 = observableBoolean2 != null ? observableBoolean2.b : false;
                if (j8 != j3) {
                    j2 |= z6 ? 160L : 80L;
                }
                TextColor textColor3 = z6 ? TextColor.TEXT_COLOR_BUTTON_SECONDARY : TextColor.TEXT_COLOR_LOW_EMPHASIS;
                j6 = j2;
                textColor = z6 ? TextColor.TEXT_COLOR_BUTTON_SECONDARY : TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                i2 = i3;
                str3 = str5;
                gVar2 = gVar3;
                textColor2 = textColor3;
                z = z4;
            } else {
                j6 = j2;
                i2 = i3;
                str3 = str5;
                z = z4;
                textColor = null;
                gVar2 = gVar3;
                textColor2 = null;
            }
        } else {
            j3 = 0;
            j7 = 12;
            j4 = 14;
            j5 = 13;
            j6 = j2;
            z = false;
            textColor = null;
            gVar = null;
            hVar = null;
            str = null;
            fVar = null;
            str2 = null;
            str3 = null;
            z2 = false;
            textColor2 = null;
            str4 = null;
            i2 = 0;
            gVar2 = null;
            z3 = false;
        }
        if ((j6 & j7) != j3) {
            com.facebook.appevents.c.o0(this.B, gVar2);
            ConstraintLayout constraintLayout = this.B;
            int i4 = in.swiggy.android.mxn.bindingadapters.c0.f58299a;
            constraintLayout.getClass();
            fVar.getClass();
            constraintLayout.post(new in.swiggy.android.imPdp.views.g(16, fVar, constraintLayout));
            kotlin.jvm.internal.m.k0(i2, this.B);
            com.facebook.appevents.c.z0(this.C, z2);
            in.swiggy.android.notificationkit.processors.b.x(this.w, str2, hVar, gVar);
            com.bumptech.glide.d.y0(this.x, str4);
            com.bumptech.glide.d.y0(this.y, str);
            in.swiggy.android.notificationkit.processors.b.x(this.z, str3, hVar, gVar);
        }
        if ((j6 & j5) != j3) {
            com.facebook.appevents.c.z0(this.w, z3);
            com.facebook.appevents.c.z0(this.z, z);
        }
        if ((j6 & j4) != j3) {
            this.x.setTextColor(textColor2);
            this.y.setTextColor(textColor);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.E = 8L;
        }
        C();
    }
}
