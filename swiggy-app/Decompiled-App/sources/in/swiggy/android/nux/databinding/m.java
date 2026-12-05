package in.swiggy.android.nux.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageButton;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends androidx.databinding.z {
    public static final androidx.work.impl.model.z E;
    public static final SparseIntArray F;
    public final androidx.compose.runtime.internal.b A;
    public in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e B;
    public i C;
    public long D;
    public final androidx.compose.runtime.internal.b w;
    public final ImageButton x;
    public final d0 y;
    public final ComposeView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(6);
        E = zVar;
        zVar.Q(0, new String[]{"v3_error_layout"}, new int[]{4}, new int[]{in.swiggy.android.nux.g.v3_error_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.nux.f.shimmer_layout, 1);
        sparseIntArray.put(in.swiggy.android.nux.f.fullscreen_error_lyt, 2);
        sparseIntArray.put(in.swiggy.android.nux.f.new_gift_reveal_flow, 5);
    }

    public m(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, E, F);
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[2]);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        ImageButton imageButton = (ImageButton) objArrX[3];
        d0 d0Var = (d0) objArrX[4];
        ComposeView composeView = (ComposeView) objArrX[5];
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[1]);
        super(5, view, gVar);
        this.w = bVar;
        this.x = imageButton;
        this.y = d0Var;
        this.z = composeView;
        this.A = bVar2;
        this.D = -1L;
        bVar.f6555e = this;
        constraintLayout.setTag(null);
        imageButton.setTag(null);
        if (d0Var != null) {
            d0Var.f10148k = this;
        }
        bVar2.f6555e = this;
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
                this.D |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 8;
            }
            return true;
        }
        if (i2 != 4) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.D |= 16;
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
        this.B = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) obj;
        synchronized (this) {
            this.D |= 32;
        }
        c(225);
        C();
        return true;
    }

    public final in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e Z() {
        return this.B;
    }

    /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0085  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:70:0x0101  */
    /* JADX WARN: Code duplicated, block: B:73:0x0112  */
    /* JADX WARN: Code duplicated, block: B:81:0x013c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0157  */
    /* JADX WARN: Code duplicated, block: B:92:0x0184  */
    /* JADX WARN: Code duplicated, block: B:95:0x018f  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        int i2;
        int iF;
        int i3;
        i iVar;
        in.swiggy.android.viewmodelfactoryutils.f fVar;
        Integer num;
        Integer num2;
        boolean z;
        androidx.databinding.z zVar;
        androidx.databinding.z zVar2;
        int i4;
        Integer num3;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar = this.B;
        long j5 = 98;
        if ((119 & j2) != 0) {
            if ((j2 & 96) == 0 || eVar == null) {
                j3 = 112;
                i4 = 0;
                i3 = 0;
                iVar = null;
            } else {
                i4 = eVar.D;
                j3 = 112;
                i3 = eVar.C;
                iVar = this.C;
                if (iVar == null) {
                    iVar = new i(1);
                    this.C = iVar;
                }
                iVar.b = eVar;
            }
            if ((j2 & 97) != 0) {
                j4 = 100;
                fVar = eVar != null ? eVar.V : null;
                R(0, fVar);
            } else {
                j4 = 100;
                fVar = null;
            }
            if ((j2 & 98) == 0) {
                num = null;
            } else {
                ObservableField observableField = eVar != null ? eVar.E : null;
                R(1, observableField);
                if (observableField != null) {
                    num = (Integer) observableField.e();
                } else {
                    num = null;
                }
            }
            if ((j2 & j4) == 0) {
                num3 = null;
            } else {
                ObservableField observableField2 = eVar != null ? eVar.B : null;
                R(2, observableField2);
                if (observableField2 != null) {
                    num3 = (Integer) observableField2.e();
                } else {
                    num3 = null;
                }
            }
            if ((j2 & j3) != 0) {
                ObservableField observableField3 = eVar != null ? eVar.F : null;
                j5 = 98;
                R(4, observableField3);
                iF = androidx.databinding.z.F(observableField3 != null ? (Integer) observableField3.e() : null);
                z = iF == 0;
                num2 = num3;
                i2 = i4;
            } else {
                num2 = num3;
                i2 = i4;
                iF = 0;
            }
            if ((j2 & 96) != 0) {
                if (!this.w.m()) {
                    ((ViewStub) this.w.f6552a).setLayoutResource(i2);
                }
                if (this.w.m()) {
                    ((androidx.databinding.z) this.w.b).N(225, eVar);
                }
                com.facebook.appevents.c.o0(this.x, iVar);
                if (!this.A.m()) {
                    ((ViewStub) this.A.f6552a).setLayoutResource(i3);
                }
                if (this.A.m()) {
                    ((androidx.databinding.z) this.A.b).N(225, eVar);
                }
            }
            if ((j2 & j5) != 0 && !this.w.m()) {
                kotlin.jvm.internal.m.d((ViewStub) this.w.f6552a, num.intValue());
            }
            if ((j2 & j3) != 0) {
                kotlin.jvm.internal.m.d(this.x, iF);
                kotlin.jvm.internal.m.d(this.y.f10142e, iF);
                this.y.Z(Boolean.valueOf(z));
            }
            if ((j2 & 97) != 0) {
                this.y.a0(fVar);
            }
            if ((j2 & j4) != 0 && !this.A.m()) {
                kotlin.jvm.internal.m.d((ViewStub) this.A.f6552a, num2.intValue());
            }
            this.y.h();
            zVar = (androidx.databinding.z) this.w.b;
            if (zVar != null) {
                zVar.h();
            }
            zVar2 = (androidx.databinding.z) this.A.b;
            if (zVar2 != null) {
                zVar2.h();
            }
        }
        j3 = 112;
        j4 = 100;
        i2 = 0;
        iF = 0;
        i3 = 0;
        iVar = null;
        fVar = null;
        num = null;
        num2 = null;
        z = false;
        if ((j2 & 96) != 0) {
            if (!this.w.m()) {
                ((ViewStub) this.w.f6552a).setLayoutResource(i2);
            }
            if (this.w.m()) {
                ((androidx.databinding.z) this.w.b).N(225, eVar);
            }
            com.facebook.appevents.c.o0(this.x, iVar);
            if (!this.A.m()) {
                ((ViewStub) this.A.f6552a).setLayoutResource(i3);
            }
            if (this.A.m()) {
                ((androidx.databinding.z) this.A.b).N(225, eVar);
            }
        }
        if ((j2 & j5) != 0) {
            kotlin.jvm.internal.m.d((ViewStub) this.w.f6552a, num.intValue());
        }
        if ((j2 & j3) != 0) {
            kotlin.jvm.internal.m.d(this.x, iF);
            kotlin.jvm.internal.m.d(this.y.f10142e, iF);
            this.y.Z(Boolean.valueOf(z));
        }
        if ((j2 & 97) != 0) {
            this.y.a0(fVar);
        }
        if ((j2 & j4) != 0) {
            kotlin.jvm.internal.m.d((ViewStub) this.A.f6552a, num2.intValue());
        }
        this.y.h();
        zVar = (androidx.databinding.z) this.w.b;
        if (zVar != null) {
            zVar.h();
        }
        zVar2 = (androidx.databinding.z) this.A.b;
        if (zVar2 != null) {
            zVar2.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.D != 0) {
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
            this.D = 64L;
        }
        this.y.t();
        C();
    }
}
