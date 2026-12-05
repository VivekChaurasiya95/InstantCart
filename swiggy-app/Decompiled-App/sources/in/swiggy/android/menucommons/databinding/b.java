package in.swiggy.android.menucommons.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.core.impl.utils.p;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.g;
import androidx.databinding.z;
import com.bumptech.glide.d;
import com.bumptech.glide.e;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.menucommons.c;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends z {
    public final DlsTextView A;
    public final ConstraintLayout B;
    public final DlsTextView C;
    public final DlsTextView D;
    public in.swiggy.android.menucommons.viewmodel.a E;
    public final View F;
    public a G;
    public a H;
    public long I;
    public final AppCompatImageView w;
    public final ConstraintLayout x;
    public final DlsTextView y;
    public final AppCompatImageView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 10, null, null);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[9];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[5];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[6];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[1];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[8];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[7];
        this.w = appCompatImageView;
        this.x = constraintLayout;
        this.y = dlsTextView;
        this.z = appCompatImageView2;
        this.A = dlsTextView2;
        this.B = constraintLayout2;
        this.C = dlsTextView3;
        this.D = dlsTextView4;
        this.I = -1L;
        appCompatImageView.setTag(null);
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
        appCompatImageView2.setTag(null);
        ((CardView) objArrX[0]).setTag(null);
        View view2 = (View) objArrX[4];
        this.F = view2;
        view2.setTag(null);
        dlsTextView2.setTag(null);
        constraintLayout2.setTag(null);
        dlsTextView3.setTag(null);
        dlsTextView4.setTag(null);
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
        Z((in.swiggy.android.menucommons.viewmodel.a) obj);
        return true;
    }

    public final void Z(in.swiggy.android.menucommons.viewmodel.a aVar) {
        this.E = aVar;
        synchronized (this) {
            this.I |= 1;
        }
        c(225);
        C();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        String str;
        boolean z;
        String str2;
        String str3;
        String str4;
        String str5;
        a aVar;
        a aVar2;
        String str6;
        synchronized (this) {
            j2 = this.I;
            this.I = 0L;
        }
        in.swiggy.android.menucommons.viewmodel.a aVar3 = this.E;
        long j3 = j2 & 3;
        boolean z2 = false;
        Object[] objArr = 0;
        if (j3 == 0 || aVar3 == null) {
            str = null;
            z = false;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            aVar = null;
            aVar2 = null;
            str6 = null;
        } else {
            String str7 = aVar3.f56156k;
            boolean z3 = aVar3.f56158m;
            str4 = aVar3.o;
            str5 = aVar3.f56155j;
            aVar = this.G;
            if (aVar == null) {
                aVar = new a(1);
                this.G = aVar;
            }
            aVar.b = aVar3;
            aVar2 = this.H;
            if (aVar2 == null) {
                aVar2 = new a(objArr == true ? 1 : 0);
                this.H = aVar2;
            }
            aVar2.b = aVar3;
            String str8 = aVar3.f56153h;
            str6 = aVar3.p;
            z = aVar3.f56152g;
            str3 = aVar3.f56157l;
            str = str8;
            z2 = z3;
            str2 = str7;
        }
        if (j3 != 0) {
            AppCompatImageView appCompatImageView = this.w;
            p.O(e.q(appCompatImageView.getContext(), c.ic_call_orange), appCompatImageView, str6);
            com.google.android.gms.common.wrappers.b.e(this.x, z2);
            com.facebook.appevents.c.o0(this.x, aVar);
            d.y0(this.y, str);
            AppCompatImageView appCompatImageView2 = this.z;
            p.O(e.q(appCompatImageView2.getContext(), c.user_avatar_default), appCompatImageView2, str4);
            com.google.android.gms.common.wrappers.b.e(this.F, z2);
            d.y0(this.A, str5);
            com.facebook.appevents.c.o0(this.A, aVar2);
            com.google.android.gms.common.wrappers.b.e(this.B, z);
            d.y0(this.C, str3);
            d.y0(this.D, str2);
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
            this.I = 2L;
        }
        C();
    }
}
