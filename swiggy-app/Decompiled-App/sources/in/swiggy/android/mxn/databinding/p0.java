package in.swiggy.android.mxn.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.LifecycleOwner;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class p0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z J;
    public static final SparseIntArray K;
    public final DlsTextView A;
    public final View B;
    public final DlsTextView C;
    public final DlsTextView D;
    public final DlsTextView E;
    public final DlsTextView F;
    public in.swiggy.android.mxn.feature.home.stores.a G;
    public in.swiggy.android.imshoppinglist.shoppingListV2.popup.g H;
    public long I;
    public final MaterialCardView w;
    public final ImageView x;
    public final q0 y;
    public final ConstraintLayout z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(13);
        J = zVar;
        zVar.Q(4, new String[]{"grid_store_offer"}, new int[]{10}, new int[]{in.swiggy.android.mxn.l.grid_store_offer});
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.image_container, 11);
        sparseIntArray.put(in.swiggy.android.mxn.k.image_card, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 13, J, K);
        MaterialCardView materialCardView = (MaterialCardView) objArrX[2];
        ImageView imageView = (ImageView) objArrX[1];
        q0 q0Var = (q0) objArrX[10];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[6];
        View view2 = (View) objArrX[9];
        LinearLayout linearLayout = (LinearLayout) objArrX[4];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[7];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[8];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[5];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[3];
        this.w = materialCardView;
        this.x = imageView;
        this.y = q0Var;
        this.z = constraintLayout;
        this.A = dlsTextView;
        this.B = view2;
        this.C = dlsTextView2;
        this.D = dlsTextView3;
        this.E = dlsTextView4;
        this.F = dlsTextView5;
        this.I = -1L;
        materialCardView.setTag(null);
        imageView.setTag(null);
        if (q0Var != null) {
            q0Var.f10148k = this;
        }
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
        view2.setTag(null);
        linearLayout.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        dlsTextView4.setTag(null);
        dlsTextView5.setTag(null);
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
                this.I |= 1;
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
            this.I |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.G = (in.swiggy.android.mxn.feature.home.stores.a) obj;
        synchronized (this) {
            this.I |= 4;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        boolean z;
        boolean z2;
        int i2;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        in.swiggy.android.imshoppinglist.shoppingListV2.popup.g gVar;
        int i3;
        String str6;
        synchronized (this) {
            j2 = this.I;
            j3 = 0;
            this.I = 0L;
        }
        in.swiggy.android.mxn.feature.home.stores.a aVar = this.G;
        long j4 = 13 & j2;
        long j5 = 12;
        String str7 = null;
        if (j4 != 0) {
            if ((j2 & 12) == 0 || aVar == null) {
                j3 = 0;
                z2 = false;
                i2 = 0;
                str6 = null;
                str = null;
                str2 = null;
                str3 = null;
                str4 = null;
                str5 = null;
                gVar = null;
            } else {
                str2 = aVar.D;
                str3 = aVar.F;
                str4 = aVar.O;
                str5 = aVar.E;
                gVar = this.H;
                if (gVar == null) {
                    gVar = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(28);
                    this.H = gVar;
                }
                gVar.b = aVar;
                str6 = aVar.B;
                str = aVar.C;
                z2 = aVar.N;
                i2 = aVar.x;
            }
            ObservableBoolean observableBoolean = aVar != null ? aVar.G : null;
            R(0, observableBoolean);
            if (observableBoolean != null) {
                boolean z3 = observableBoolean.b;
                str7 = str6;
                z = z3;
            } else {
                str7 = str6;
                z = false;
            }
        } else {
            j3 = 0;
            j5 = 12;
            z = false;
            z2 = false;
            i2 = 0;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            gVar = null;
        }
        if ((j2 & j5) != j3) {
            com.facebook.appevents.c.z0(this.w, z2);
            com.google.android.play.core.splitinstall.l.K(this.x, str7, BucketKey$BucketKeyValue.MODERATE_HIGH);
            this.y.Z(aVar);
            com.facebook.appevents.c.l0(this.z, i2);
            com.facebook.appevents.c.o0(this.z, gVar);
            DlsTextView dlsTextView = this.A;
            int i4 = in.swiggy.android.mxn.bindingadapters.w.f58362a;
            dlsTextView.getClass();
            str5.getClass();
            if (str5.length() == 0) {
                dlsTextView.setVisibility(8);
                i3 = 0;
            } else {
                i3 = 0;
                dlsTextView.setVisibility(0);
                dlsTextView.setText(str5);
            }
            DlsTextView dlsTextView2 = this.C;
            dlsTextView2.getClass();
            str3.getClass();
            if (str3.length() == 0) {
                dlsTextView2.setVisibility(8);
            } else {
                dlsTextView2.setVisibility(i3);
                dlsTextView2.setText(str3);
            }
            com.bumptech.glide.d.y0(this.D, str4);
            com.bumptech.glide.d.y0(this.E, str2);
            com.bumptech.glide.d.y0(this.F, str);
            com.facebook.appevents.c.z0(this.F, z2);
        }
        if ((j2 & 8) != j3) {
            ImageView imageView = this.x;
            in.swiggy.android.widget.rxcards.viewmodels.rig.o.X(imageView, androidx.databinding.z.n(imageView, in.swiggy.android.commonsui.ui.f.default_image_overlay_color));
        }
        if (j4 != 0) {
            com.facebook.appevents.c.z0(this.y.f10142e, z);
            com.facebook.appevents.c.z0(this.B, z);
        }
        this.y.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.I != 0) {
                    return true;
                }
                return this.y.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.I = 8L;
        }
        this.y.t();
        C();
    }
}
