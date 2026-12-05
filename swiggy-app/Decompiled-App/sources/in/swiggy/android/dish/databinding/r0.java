package in.swiggy.android.dish.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.imageview.ShapeableImageView;
import in.swiggy.android.dash.databinding.h1;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.view.RoundedFrameLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class r0 extends androidx.databinding.z {
    public static final SparseIntArray J;
    public final DlsTextView A;
    public final AppCompatImageView B;
    public final ShapeableImageView C;
    public final AppCompatImageView D;
    public in.swiggy.android.dish.search.b E;
    public int F;
    public int G;
    public h1 H;
    public long I;
    public final DlsTextView w;
    public final View x;
    public final RoundedFrameLayout y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dish.g.overlay_barrier, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 10, null, J);
        DlsTextView dlsTextView = (DlsTextView) objArrX[8];
        View view2 = (View) objArrX[4];
        RoundedFrameLayout roundedFrameLayout = (RoundedFrameLayout) objArrX[2];
        View view3 = (View) objArrX[5];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[7];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[3];
        ShapeableImageView shapeableImageView = (ShapeableImageView) objArrX[1];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[6];
        this.w = dlsTextView;
        this.x = view2;
        this.y = roundedFrameLayout;
        this.z = view3;
        this.A = dlsTextView2;
        this.B = appCompatImageView;
        this.C = shapeableImageView;
        this.D = appCompatImageView2;
        this.I = -1L;
        dlsTextView.setTag(null);
        view2.setTag(null);
        roundedFrameLayout.setTag(null);
        view3.setTag(null);
        dlsTextView2.setTag(null);
        appCompatImageView.setTag(null);
        shapeableImageView.setTag(null);
        ((MaterialCardView) objArrX[0]).setTag(null);
        appCompatImageView2.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.I |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (91 == i2) {
            Z(((Integer) obj).intValue());
            return true;
        }
        if (225 == i2) {
            c0((in.swiggy.android.dish.search.b) obj);
            return true;
        }
        if (95 != i2) {
            return false;
        }
        a0(((Integer) obj).intValue());
        return true;
    }

    public final void Z(int i2) {
        this.F = i2;
        synchronized (this) {
            this.I |= 2;
        }
        c(91);
        C();
    }

    public final void a0(int i2) {
        this.G = i2;
        synchronized (this) {
            this.I |= 8;
        }
        c(95);
        C();
    }

    public final void c0(in.swiggy.android.dish.search.b bVar) {
        this.E = bVar;
        synchronized (this) {
            this.I |= 4;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        Drawable drawable;
        String str2;
        String str3;
        String str4;
        h1 h1Var;
        boolean zBooleanValue;
        boolean z4;
        String str5;
        Drawable drawable2;
        String str6;
        synchronized (this) {
            j2 = this.I;
            j3 = 0;
            this.I = 0L;
        }
        int i2 = this.F;
        in.swiggy.android.dish.search.b bVar = this.E;
        int i3 = this.G;
        long j5 = 18 & j2;
        boolean zIsEmpty = false;
        int i4 = j5 != 0 ? (i2 * 35) / 100 : 0;
        long j6 = 21 & j2;
        long j7 = 20;
        if (j6 != 0) {
            if ((j2 & 20) != 0) {
                if (bVar != null) {
                    h1Var = this.H;
                    if (h1Var == null) {
                        h1Var = new h1(21);
                        this.H = h1Var;
                    }
                    h1Var.b = bVar;
                    str5 = (String) bVar.r.getF87262a();
                    zBooleanValue = ((Boolean) bVar.t.getF87262a()).booleanValue();
                    drawable2 = bVar.v;
                    str3 = bVar.n;
                    str6 = (String) bVar.s.getF87262a();
                } else {
                    j3 = 0;
                    zBooleanValue = false;
                    str5 = null;
                    drawable2 = null;
                    str3 = null;
                    str6 = null;
                    h1Var = null;
                }
                z4 = !(str6 != null ? str6.isEmpty() : false);
            } else {
                j3 = 0;
                j7 = 20;
                zBooleanValue = false;
                z4 = false;
                str5 = null;
                drawable2 = null;
                str3 = null;
                str6 = null;
                h1Var = null;
            }
            ObservableField observableField = bVar != null ? bVar.p : null;
            R(0, observableField);
            String str7 = observableField != null ? (String) observableField.e() : null;
            zIsEmpty = str7 != null ? str7.isEmpty() : false;
            str = str5;
            z = zIsEmpty;
            drawable = drawable2;
            str2 = str6;
            str4 = str7;
            zIsEmpty = !zIsEmpty;
            z3 = zBooleanValue;
            z2 = z4;
            j4 = j2;
        } else {
            j3 = 0;
            j7 = 20;
            j4 = j2;
            z = false;
            z2 = false;
            z3 = false;
            str = null;
            drawable = null;
            str2 = null;
            str3 = null;
            str4 = null;
            h1Var = null;
        }
        long j8 = j4 & 24;
        if (j6 != 0) {
            com.bumptech.glide.d.y0(this.w, str4);
            com.facebook.appevents.c.z0(this.w, zIsEmpty);
            com.facebook.appevents.c.z0(this.x, zIsEmpty);
            com.facebook.appevents.c.z0(this.z, z);
            com.facebook.appevents.c.z0(this.A, z);
            com.facebook.appevents.c.z0(this.D, z);
        }
        if ((j4 & j7) != j3) {
            com.facebook.appevents.c.z0(this.y, z2);
            com.bumptech.glide.d.y0(this.A, str3);
            com.facebook.appevents.c.z0(this.B, z2);
            AppCompatImageView appCompatImageView = this.B;
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.AGGRESSIVE;
            com.google.android.play.core.splitinstall.l.K(appCompatImageView, str2, bucketKey$BucketKeyValue);
            com.facebook.appevents.c.o0(this.C, h1Var);
            com.google.android.play.core.splitinstall.l.O(this.C, str, Boolean.valueOf(z3), bucketKey$BucketKeyValue);
            this.D.setImageDrawable(drawable);
        }
        if (j5 != 0) {
            com.facebook.appevents.c.k0(this.B, i4);
            kotlin.jvm.internal.m.d0(this.C, i2);
        }
        if (j8 != j3) {
            kotlin.jvm.internal.m.l0(this.C, i3);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.I != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.I = 16L;
        }
        C();
    }
}
