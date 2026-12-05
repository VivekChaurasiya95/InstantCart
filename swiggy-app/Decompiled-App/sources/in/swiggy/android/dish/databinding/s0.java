package in.swiggy.android.dish.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class s0 extends androidx.databinding.z {
    public static final SparseIntArray F;
    public final View A;
    public final DlsTextView B;
    public final ConstraintLayout C;
    public in.swiggy.android.widget.restaurant.commons.commons.b D;
    public long E;
    public final ImageView w;
    public final DlsTextView x;
    public final DlsTextView y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dish.g.rating_icon, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 8, null, F);
        ImageView imageView = (ImageView) objArrX[3];
        DlsTextView dlsTextView = (DlsTextView) objArrX[6];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[4];
        View view2 = (View) objArrX[2];
        View view3 = (View) objArrX[5];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.w = imageView;
        this.x = dlsTextView;
        this.y = dlsTextView2;
        this.z = view2;
        this.A = view3;
        this.B = dlsTextView3;
        this.C = constraintLayout;
        this.E = -1L;
        imageView.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        view2.setTag(null);
        view3.setTag(null);
        dlsTextView3.setTag(null);
        constraintLayout.setTag(null);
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
        this.D = (in.swiggy.android.widget.restaurant.commons.commons.b) obj;
        synchronized (this) {
            this.E |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        float dimension;
        boolean z;
        boolean z2;
        String strTrim;
        String string;
        String string2;
        String string3;
        String str;
        String str2;
        String str3;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        in.swiggy.android.widget.restaurant.commons.commons.b bVar = this.D;
        long j3 = j2 & 3;
        boolean z3 = false;
        String str4 = null;
        if (j3 != 0) {
            if (bVar != null) {
                String str5 = bVar.B;
                boolean z4 = bVar.C;
                boolean z5 = bVar.v;
                boolean z6 = bVar.w;
                str = bVar.u;
                str2 = bVar.A;
                str3 = str5;
                z3 = z6;
                z2 = z5;
                z = z4;
            } else {
                z = false;
                z2 = false;
                str2 = null;
                str3 = null;
                str = null;
            }
            if (j3 != 0) {
                j2 |= z3 ? 8L : 4L;
            }
            string = this.x.getResources().getString(in.swiggy.android.dish.j.cost_content_description, str3);
            dimension = this.y.getResources().getDimension(z3 ? in.swiggy.android.commonsui.ui.g.dimen_2dp : in.swiggy.android.commonsui.ui.g.dimen_7dp);
            string2 = this.B.getResources().getString(in.swiggy.android.dish.j.rating_content_description, str);
            string3 = this.y.getResources().getString(in.swiggy.android.dish.j.sla_content_description, str2);
            strTrim = str2 != null ? str2.trim() : null;
            str4 = str3;
        } else {
            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            z = false;
            z2 = false;
            strTrim = null;
            string = null;
            string2 = null;
            string3 = null;
            str = null;
        }
        if ((j2 & 3) != r4) {
            com.facebook.appevents.c.z0(this.w, z3);
            com.bumptech.glide.d.y0(this.x, str4);
            com.facebook.appevents.c.z0(this.x, z);
            kotlin.jvm.internal.m.i0(this.y, dimension);
            com.bumptech.glide.d.y0(this.y, strTrim);
            com.facebook.appevents.c.z0(this.y, z2);
            com.facebook.appevents.c.z0(this.z, z2);
            com.facebook.appevents.c.z0(this.A, z);
            com.bumptech.glide.d.y0(this.B, str);
            if (androidx.databinding.z.p >= 4) {
                this.x.setContentDescription(string);
                this.y.setContentDescription(string3);
                this.B.setContentDescription(string2);
            }
        }
        if ((j2 & 2) != 0) {
            com.facebook.appevents.c.Q(this.C, true);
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
            this.E = 2L;
        }
        C();
    }
}
