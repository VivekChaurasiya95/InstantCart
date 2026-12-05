package in.swiggy.android.dish.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.dls.addbutton.AddItemButton;
import in.swiggy.android.dls.addbutton.UnavailableItemButton;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class z extends androidx.databinding.z {
    public static final androidx.work.impl.model.z G;
    public static final SparseIntArray H;
    public final DlsTextView A;
    public final DlsStrikethroughTextView B;
    public final DlsTextView C;
    public final UnavailableItemButton D;
    public in.swiggy.android.dish.dishviewmodels.j E;
    public long F;
    public final AddItemButton w;
    public final DlsTextView x;
    public final a0 y;
    public final ConstraintLayout z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(10);
        G = zVar;
        zVar.Q(0, new String[]{"layout_dish_v4_header_layout"}, new int[]{7}, new int[]{in.swiggy.android.dish.h.layout_dish_v4_header_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dish.g.title_guideline, 8);
        sparseIntArray.put(in.swiggy.android.dish.g.button_barrier, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 10, G, H);
        AddItemButton addItemButton = (AddItemButton) objArrX[3];
        DlsTextView dlsTextView = (DlsTextView) objArrX[6];
        a0 a0Var = (a0) objArrX[7];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[4];
        DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) objArrX[5];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[1];
        UnavailableItemButton unavailableItemButton = (UnavailableItemButton) objArrX[2];
        this.w = addItemButton;
        this.x = dlsTextView;
        this.y = a0Var;
        this.z = constraintLayout;
        this.A = dlsTextView2;
        this.B = dlsStrikethroughTextView;
        this.C = dlsTextView3;
        this.D = unavailableItemButton;
        this.F = -1L;
        addItemButton.setTag(null);
        dlsTextView.setTag(null);
        if (a0Var != null) {
            a0Var.f10148k = this;
        }
        constraintLayout.setTag(null);
        dlsTextView2.setTag(null);
        dlsStrikethroughTextView.setTag(null);
        dlsTextView3.setTag(null);
        unavailableItemButton.setTag(null);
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
                this.F |= 1;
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
            this.F |= 2;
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
        Z((in.swiggy.android.dish.dishviewmodels.j) obj);
        return true;
    }

    public final void Z(in.swiggy.android.dish.dishviewmodels.j jVar) {
        this.E = jVar;
        synchronized (this) {
            this.F |= 4;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0107 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x010a  */
    /* JADX WARN: Code duplicated, block: B:47:0x010f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0117  */
    /* JADX WARN: Code duplicated, block: B:51:0x011d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0167  */
    /* JADX WARN: Code duplicated, block: B:56:0x017e  */
    /* JADX WARN: Code duplicated, block: B:59:0x018d  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        int i2;
        long j4;
        int i3;
        boolean z;
        boolean z2;
        int i4;
        boolean z3;
        long j5;
        String str;
        String str2;
        in.swiggy.android.dish.dishviewmodels.n nVar;
        String str3;
        String str4;
        in.swiggy.android.dls.addbutton.f fVar;
        String str5;
        String str6;
        String str7;
        boolean z4;
        boolean z5;
        long j6;
        boolean z6;
        String str8;
        String str9;
        String str10;
        boolean z7;
        int i5;
        int i6;
        String str11;
        boolean z8;
        String str12;
        boolean z9;
        String str13;
        in.swiggy.android.dish.dishviewmodels.n nVar2;
        String str14;
        String str15;
        in.swiggy.android.dls.addbutton.f fVar2;
        String str16;
        String str17;
        boolean z10;
        int i7;
        int i8;
        synchronized (this) {
            j2 = this.F;
            j3 = 0;
            this.F = 0L;
        }
        in.swiggy.android.dish.dishviewmodels.j jVar = this.E;
        long j7 = 13;
        long j8 = 12;
        if ((j2 & 13) != 0) {
            long j9 = j2 & 12;
            if (j9 != 0) {
                if (jVar != null) {
                    String str18 = jVar.f43584f;
                    String str19 = jVar.r;
                    in.swiggy.android.dish.dishviewmodels.n nVar3 = jVar.f43590l;
                    String str20 = jVar.f43585g;
                    String str21 = jVar.s;
                    j4 = 160;
                    in.swiggy.android.dls.addbutton.f fVar3 = jVar.u;
                    String str22 = jVar.f43588j;
                    String str23 = jVar.p;
                    boolean z11 = jVar.f43587i;
                    int i9 = jVar.f43582d;
                    int i10 = jVar.f43583e;
                    boolean z12 = jVar.t;
                    boolean z13 = jVar.f43586h;
                    str12 = jVar.q;
                    z8 = z12;
                    str11 = str18;
                    i8 = i10;
                    i7 = i9;
                    z10 = z11;
                    str17 = str23;
                    str16 = str22;
                    fVar2 = fVar3;
                    str15 = str21;
                    str14 = str20;
                    nVar2 = nVar3;
                    str13 = str19;
                    z9 = z13;
                } else {
                    j4 = 160;
                    z8 = false;
                    str12 = null;
                    z9 = false;
                    str13 = null;
                    nVar2 = null;
                    str14 = null;
                    str15 = null;
                    fVar2 = null;
                    str16 = null;
                    str17 = null;
                    z10 = false;
                    i7 = 0;
                    i8 = 0;
                    str11 = null;
                }
                if (j9 != 0) {
                    j2 = z10 ? j2 | j4 : j2 | 80;
                }
                nVar = nVar2;
                z2 = z9;
                z = z8;
                String str24 = str13;
                str9 = str12;
                j2 = j2;
                i6 = i8;
                i5 = i7;
                z7 = z10;
                str10 = str17;
                str5 = str16;
                fVar = fVar2;
                str4 = str15;
                str3 = str14;
                str2 = str24;
            } else {
                j3 = 0;
                j7 = 13;
                j8 = 12;
                j4 = 160;
                z = false;
                str9 = null;
                z2 = false;
                str2 = null;
                nVar = null;
                str3 = null;
                str4 = null;
                fVar = null;
                str5 = null;
                str10 = null;
                z7 = false;
                i5 = 0;
                i6 = 0;
                str11 = null;
            }
            j5 = j2;
            ObservableInt observableInt = jVar != null ? jVar.b : null;
            R(0, observableInt);
            i3 = observableInt != null ? observableInt.b : 0;
            z3 = z7;
            i2 = i5;
            i4 = i6;
            str7 = str9;
            str = str10;
            str6 = str11;
        } else {
            j3 = 0;
            j7 = 13;
            j8 = 12;
            i2 = 0;
            j4 = 160;
            i3 = 0;
            z = false;
            z2 = false;
            i4 = 0;
            z3 = false;
            j5 = j2;
            str = null;
            str2 = null;
            nVar = null;
            str3 = null;
            str4 = null;
            fVar = null;
            str5 = null;
            str6 = null;
            str7 = null;
        }
        if ((j5 & j4) != j3) {
            z4 = jVar != null ? jVar.f43589k : false;
            z5 = (j5 & 32) != j3 ? !z4 : false;
            j6 = j5 & j8;
            if (j6 != j3) {
                if (!z3) {
                    z5 = false;
                }
                if (!z3) {
                    z4 = false;
                }
                z6 = z5;
            } else {
                z4 = false;
                z6 = false;
            }
            if (j6 != j3) {
                str8 = str4;
                com.facebook.appevents.c.z0(this.w, z4);
                this.w.setDataModel(fVar);
                com.bumptech.glide.d.y0(this.x, str3);
                com.facebook.appevents.c.z0(this.x, z2);
                this.y.c0(nVar);
                in.swiggy.android.network.interceptors.v.F(this.z, i2);
                in.swiggy.android.network.interceptors.v.A(this.z, i4);
                com.bumptech.glide.d.y0(this.A, str);
                com.bumptech.glide.d.y0(this.B, str2);
                com.facebook.appevents.c.z0(this.B, z);
                com.bumptech.glide.d.y0(this.C, str6);
                com.facebook.appevents.c.z0(this.D, z6);
                this.D.setLabel(str5);
                if (androidx.databinding.z.p >= 4) {
                    this.x.setContentDescription(str3);
                    this.A.setContentDescription(str7);
                    this.B.setContentDescription(str8);
                }
            }
            if ((j5 & j7) != j3) {
                this.w.o(i3);
            }
            if ((j5 & 8) != j3) {
                com.facebook.appevents.c.Q(this.x, true);
            }
            this.y.h();
        }
        z4 = false;
        j6 = j5 & j8;
        if (j6 != j3) {
            if (!z3) {
                z5 = false;
            }
            if (!z3) {
                z4 = false;
            }
            z6 = z5;
        } else {
            z4 = false;
            z6 = false;
        }
        if (j6 != j3) {
            str8 = str4;
            com.facebook.appevents.c.z0(this.w, z4);
            this.w.setDataModel(fVar);
            com.bumptech.glide.d.y0(this.x, str3);
            com.facebook.appevents.c.z0(this.x, z2);
            this.y.c0(nVar);
            in.swiggy.android.network.interceptors.v.F(this.z, i2);
            in.swiggy.android.network.interceptors.v.A(this.z, i4);
            com.bumptech.glide.d.y0(this.A, str);
            com.bumptech.glide.d.y0(this.B, str2);
            com.facebook.appevents.c.z0(this.B, z);
            com.bumptech.glide.d.y0(this.C, str6);
            com.facebook.appevents.c.z0(this.D, z6);
            this.D.setLabel(str5);
            if (androidx.databinding.z.p >= 4) {
                this.x.setContentDescription(str3);
                this.A.setContentDescription(str7);
                this.B.setContentDescription(str8);
            }
        }
        if ((j5 & j7) != j3) {
            this.w.o(i3);
        }
        if ((j5 & 8) != j3) {
            com.facebook.appevents.c.Q(this.x, true);
        }
        this.y.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.F != 0) {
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
            this.F = 8L;
        }
        this.y.t();
        C();
    }
}
