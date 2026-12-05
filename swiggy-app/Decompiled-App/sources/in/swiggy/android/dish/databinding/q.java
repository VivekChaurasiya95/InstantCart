package in.swiggy.android.dish.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;

/* JADX INFO: loaded from: classes6.dex */
public final class q extends androidx.databinding.z {
    public static final androidx.work.impl.model.z F;
    public static final SparseIntArray G;
    public final androidx.compose.runtime.internal.b A;
    public final d0 B;
    public in.swiggy.android.dish.dishviewmodels.c0 C;
    public p D;
    public long E;
    public final View w;
    public final ConstraintLayout x;
    public final androidx.compose.runtime.internal.b y;
    public final androidx.compose.runtime.internal.b z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(6);
        F = zVar;
        zVar.Q(0, new String[]{"layout_dish_v4_with_image"}, new int[]{5}, new int[]{in.swiggy.android.dish.h.layout_dish_v4_with_image});
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dish.g.layout_gourmet_with_image, 1);
        sparseIntArray.put(in.swiggy.android.dish.g.layout_dish_tab_section, 2);
        sparseIntArray.put(in.swiggy.android.dish.g.layout_dish_tab_small_card, 3);
    }

    public q(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, F, G);
        View view2 = (View) objArrX[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[2]);
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[3]);
        androidx.compose.runtime.internal.b bVar3 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[1]);
        d0 d0Var = (d0) objArrX[5];
        super(6, view, gVar);
        this.w = view2;
        this.x = constraintLayout;
        this.y = bVar;
        this.z = bVar2;
        this.A = bVar3;
        this.B = d0Var;
        this.E = -1L;
        view2.setTag(null);
        constraintLayout.setTag(null);
        bVar.f6555e = this;
        bVar2.f6555e = this;
        bVar3.f6555e = this;
        if (d0Var != null) {
            d0Var.f10148k = this;
        }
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
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 16;
            }
            return true;
        }
        if (i2 != 5) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.E |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.B.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.dish.dishviewmodels.c0) obj);
        return true;
    }

    public final void Z(in.swiggy.android.dish.dishviewmodels.c0 c0Var) {
        this.C = c0Var;
        synchronized (this) {
            this.E |= 64;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:149:0x025f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:151:0x0262  */
    /* JADX WARN: Code duplicated, block: B:154:0x0266  */
    /* JADX WARN: Code duplicated, block: B:156:0x026a  */
    /* JADX WARN: Code duplicated, block: B:159:0x0274  */
    /* JADX WARN: Code duplicated, block: B:162:0x027d  */
    /* JADX WARN: Code duplicated, block: B:163:0x0299  */
    /* JADX WARN: Code duplicated, block: B:166:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:169:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:171:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:173:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:176:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:179:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:182:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:185:0x0308  */
    /* JADX WARN: Code duplicated, block: B:188:0x0319  */
    /* JADX WARN: Code duplicated, block: B:192:0x033f  */
    /* JADX WARN: Code duplicated, block: B:195:0x034c  */
    /* JADX WARN: Code duplicated, block: B:197:0x0354  */
    /* JADX WARN: Code duplicated, block: B:201:0x0375  */
    /* JADX WARN: Code duplicated, block: B:204:0x0380  */
    /* JADX WARN: Code duplicated, block: B:207:0x038b  */
    /* JADX WARN: Code duplicated, block: B:214:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:65:0x0101  */
    /* JADX WARN: Code duplicated, block: B:68:0x0108  */
    /* JADX WARN: Code duplicated, block: B:69:0x010b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0112 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x0114  */
    /* JADX WARN: Code duplicated, block: B:74:0x0117  */
    /* JADX WARN: Code duplicated, block: B:77:0x011f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0126  */
    /* JADX WARN: Code duplicated, block: B:83:0x0147  */
    /* JADX WARN: Code duplicated, block: B:85:0x0151  */
    /* JADX WARN: Code duplicated, block: B:87:0x0156  */
    /* JADX WARN: Code duplicated, block: B:90:0x015f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0174  */
    /* JADX WARN: Code duplicated, block: B:93:0x0183  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        float f2;
        float f3;
        float f4;
        p pVar;
        String str;
        Integer num;
        int i2;
        int i3;
        boolean zL4;
        int iIntValue;
        int iIntValue2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        long j7;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean zM4;
        boolean z8;
        long j8;
        boolean z9;
        boolean z10;
        Integer num2;
        in.swiggy.android.dish.dishviewmodels.t tVar;
        androidx.databinding.z zVar;
        androidx.databinding.z zVar2;
        androidx.databinding.z zVar3;
        boolean z11;
        boolean z12;
        ObservableField observableField;
        in.swiggy.android.widget.commons.i iVar;
        int i4;
        ObservableInt observableInt;
        ObservableBoolean observableBoolean;
        MenuItem menuItem;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        in.swiggy.android.dish.dishviewmodels.c0 c0Var = this.C;
        long j9 = 253 & j2;
        float f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        in.swiggy.android.dish.dishviewmodels.t tVar2 = null;
        if (j9 != 0) {
            long j10 = j2 & 192;
            if (j10 != 0) {
                if (c0Var != null) {
                    menuItem = c0Var.f43692j;
                    j4 = 224;
                    pVar = this.D;
                    if (pVar == null) {
                        pVar = new p(0);
                        this.D = pVar;
                    }
                    pVar.b = c0Var;
                    zL4 = c0Var.l4();
                    j5 = 232;
                    iIntValue = ((Number) c0Var.H2.getF87262a()).intValue();
                    iIntValue2 = ((Number) c0Var.I2.getF87262a()).intValue();
                    j6 = 208;
                    str = c0Var.f43694l;
                } else {
                    j4 = 224;
                    j5 = 232;
                    j6 = 208;
                    zL4 = false;
                    iIntValue = 0;
                    iIntValue2 = 0;
                    menuItem = null;
                    pVar = null;
                    str = null;
                }
                if (j10 != 0) {
                    j2 = zL4 ? j2 | 10240 : j2 | 5120;
                }
                z11 = menuItem != null ? menuItem.mIsInStock : false;
                if ((j2 & 192) != 0) {
                    j2 = z11 ? j2 | 524288 : j2 | 262144;
                }
            } else {
                j4 = 224;
                j5 = 232;
                j6 = 208;
                z11 = false;
                zL4 = false;
                iIntValue = 0;
                iIntValue2 = 0;
                pVar = null;
                str = null;
            }
            long j11 = j2 & 193;
            if (j11 != 0) {
                ObservableBoolean observableBoolean2 = c0Var != null ? c0Var.e2 : null;
                R(0, observableBoolean2);
                z = observableBoolean2 != null ? observableBoolean2.b : false;
                if (j11 != 0) {
                    j2 |= z ? 131072L : 65536L;
                }
                z12 = !z;
                if ((j2 & 193) != 0) {
                    j2 |= !z ? 512L : 256L;
                }
            } else {
                z12 = false;
                z = false;
            }
            if ((j2 & 196) != 0) {
                j3 = 196;
                ObservableField observableField2 = c0Var != null ? c0Var.N2 : null;
                R(2, observableField2);
                if (observableField2 != null) {
                    num = (Integer) observableField2.e();
                }
                if ((j2 & j6) == 0) {
                    z2 = false;
                } else {
                    if (c0Var != null) {
                        observableBoolean = c0Var.C1;
                    } else {
                        observableBoolean = null;
                    }
                    R(4, observableBoolean);
                    if (observableBoolean != null) {
                        z2 = observableBoolean.b;
                    } else {
                        z2 = false;
                    }
                }
                if ((j2 & j5) != 0) {
                    if (c0Var != null) {
                        observableField = c0Var.T2;
                    } else {
                        observableField = null;
                    }
                    R(5, observableField);
                    if (observableField != null) {
                        iVar = (in.swiggy.android.widget.commons.i) observableField.e();
                    } else {
                        iVar = null;
                    }
                    if ((j2 & j4) != 0 || iVar == null) {
                        f3 = 0.0f;
                        f2 = 0.0f;
                        f4 = 0.0f;
                        i4 = 0;
                    } else {
                        f2 = iVar.f69586g;
                        int i5 = iVar.f69583d;
                        f3 = iVar.f69588i;
                        f4 = iVar.f69585f;
                        f5 = iVar.f69587h;
                        i4 = i5;
                    }
                    if (iVar != null) {
                        observableInt = iVar.f69584e;
                    } else {
                        observableInt = null;
                    }
                    int i6 = i4;
                    R(3, observableInt);
                    if (observableInt != null) {
                        z4 = z12;
                        i2 = observableInt.b;
                    } else {
                        z4 = z12;
                        i2 = 0;
                    }
                    z3 = z11;
                    i3 = i6;
                } else {
                    j2 = j2;
                    z4 = z12;
                    iIntValue2 = iIntValue2;
                    f5 = 0.0f;
                    f2 = 0.0f;
                    f3 = 0.0f;
                    i2 = 0;
                    z3 = z11;
                    iIntValue = iIntValue;
                    i3 = 0;
                    zL4 = zL4;
                    pVar = pVar;
                    f4 = 0.0f;
                }
            } else {
                j3 = 196;
            }
            num = null;
            if ((j2 & j6) == 0) {
                z2 = false;
            } else {
                if (c0Var != null) {
                    observableBoolean = c0Var.C1;
                } else {
                    observableBoolean = null;
                }
                R(4, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                } else {
                    z2 = false;
                }
            }
            if ((j2 & j5) != 0) {
                if (c0Var != null) {
                    observableField = c0Var.T2;
                } else {
                    observableField = null;
                }
                R(5, observableField);
                if (observableField != null) {
                    iVar = (in.swiggy.android.widget.commons.i) observableField.e();
                } else {
                    iVar = null;
                }
                if ((j2 & j4) != 0) {
                    f3 = 0.0f;
                    f2 = 0.0f;
                    f4 = 0.0f;
                    i4 = 0;
                } else {
                    f3 = 0.0f;
                    f2 = 0.0f;
                    f4 = 0.0f;
                    i4 = 0;
                }
                if (iVar != null) {
                    observableInt = iVar.f69584e;
                } else {
                    observableInt = null;
                }
                int i7 = i4;
                R(3, observableInt);
                if (observableInt != null) {
                    z4 = z12;
                    i2 = observableInt.b;
                } else {
                    z4 = z12;
                    i2 = 0;
                }
                z3 = z11;
                i3 = i7;
            } else {
                j2 = j2;
                z4 = z12;
                iIntValue2 = iIntValue2;
                f5 = 0.0f;
                f2 = 0.0f;
                f3 = 0.0f;
                i2 = 0;
                z3 = z11;
                iIntValue = iIntValue;
                i3 = 0;
                zL4 = zL4;
                pVar = pVar;
                f4 = 0.0f;
            }
        } else {
            j3 = 196;
            j4 = 224;
            j5 = 232;
            j6 = 208;
            j2 = j2;
            f5 = 0.0f;
            f2 = 0.0f;
            f3 = 0.0f;
            f4 = 0.0f;
            pVar = null;
            str = null;
            num = null;
            i2 = 0;
            i3 = 0;
            zL4 = false;
            iIntValue = 0;
            iIntValue2 = 0;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
        }
        if ((j2 & 131584) != 0) {
            if (c0Var != null) {
                zL4 = c0Var.l4();
            }
            if ((j2 & 192) != 0) {
                j7 = zL4 ? j2 | 10240 : j2 | 5120;
            } else {
                j7 = j2;
            }
            z5 = !zL4;
        } else {
            j7 = j2;
            z5 = false;
        }
        boolean z13 = ((j7 & 524288) == 0 || c0Var == null) ? false : c0Var.r;
        if ((j7 & 193) != 0) {
            boolean z14 = z4 ? z5 : false;
            if (!z) {
                z5 = false;
            }
            z7 = z14;
            z6 = z5;
        } else {
            z6 = false;
            z7 = false;
        }
        long j12 = j7 & 192;
        if (j12 != 0) {
            if (!z3) {
                z13 = false;
            }
            if (j12 != 0) {
                j7 = z13 ? j7 | 32768 : j7 | 16384;
            }
        } else {
            z13 = false;
        }
        in.swiggy.android.dish.dishviewmodels.t tVar3 = ((j7 & 32768) == 0 || c0Var == null) ? null : new in.swiggy.android.dish.dishviewmodels.t(c0Var, 0);
        if ((j7 & 10240) != 0) {
            zM4 = c0Var != null ? c0Var.m4() : false;
            z8 = (j7 & 8192) != 0 ? !zM4 : false;
            j8 = j7 & 192;
            if (j8 != 0) {
                if (zL4 == 0) {
                    zM4 = false;
                }
                if (!zL4) {
                    z8 = false;
                }
                tVar2 = z13 ? tVar3 : null;
                z10 = zM4;
                z9 = z8;
            } else {
                z9 = false;
                z10 = false;
            }
            num2 = num;
            tVar = tVar2;
            if ((j7 & j4) != 0) {
                kotlin.jvm.internal.m.g0(this.w, f5);
                kotlin.jvm.internal.m.j0(this.w, f4);
                kotlin.jvm.internal.m.h0(this.w, f3);
                kotlin.jvm.internal.m.e0(this.w, f2);
                this.w.setBackgroundColor(i3);
            }
            if ((j7 & j6) != 0) {
                com.facebook.appevents.c.z0(this.w, z2);
            }
            if ((j7 & j5) != 0) {
                com.facebook.appevents.c.k0(this.w, i2);
            }
            if (j8 != 0) {
                if (androidx.databinding.z.p >= 4) {
                    this.x.setContentDescription(str);
                }
                ConstraintLayout constraintLayout = this.x;
                constraintLayout.getClass();
                androidx.core.view.x0.o(constraintLayout, new in.swiggy.android.commonsui.bindingadapters.n(0, tVar, pVar));
                if (!this.y.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.y.f6552a, z9);
                }
                if (this.y.m()) {
                    ((androidx.databinding.z) this.y.b).N(225, c0Var);
                }
                if (!this.z.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.z.f6552a, z10);
                }
                if (this.z.m()) {
                    ((androidx.databinding.z) this.z.b).N(225, c0Var);
                }
                if (this.A.m()) {
                    ((androidx.databinding.z) this.A.b).N(225, c0Var);
                }
                kotlin.jvm.internal.m.i0(this.B.f10142e, iIntValue);
                kotlin.jvm.internal.m.f0(this.B.f10142e, iIntValue2);
                this.B.Z(c0Var);
            }
            if ((j7 & j3) != 0) {
                in.swiggy.android.widget.rxcards.viewmodels.rig.o.R(this.x, num2);
            }
            if ((j7 & 193) != 0) {
                if (!this.A.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.A.f6552a, z6);
                }
                com.facebook.appevents.c.z0(this.B.f10142e, z7);
            }
            this.B.h();
            zVar = (androidx.databinding.z) this.y.b;
            if (zVar != null) {
                zVar.h();
            }
            zVar2 = (androidx.databinding.z) this.z.b;
            if (zVar2 != null) {
                zVar2.h();
            }
            zVar3 = (androidx.databinding.z) this.A.b;
            if (zVar3 != null) {
                zVar3.h();
            }
        }
        zM4 = false;
        j8 = j7 & 192;
        if (j8 != 0) {
            if (zL4 == 0) {
                zM4 = false;
            }
            if (!zL4) {
                z8 = false;
            }
            if (z13) {
            }
            z10 = zM4;
            z9 = z8;
        } else {
            z9 = false;
            z10 = false;
        }
        num2 = num;
        tVar = tVar2;
        if ((j7 & j4) != 0) {
            kotlin.jvm.internal.m.g0(this.w, f5);
            kotlin.jvm.internal.m.j0(this.w, f4);
            kotlin.jvm.internal.m.h0(this.w, f3);
            kotlin.jvm.internal.m.e0(this.w, f2);
            this.w.setBackgroundColor(i3);
        }
        if ((j7 & j6) != 0) {
            com.facebook.appevents.c.z0(this.w, z2);
        }
        if ((j7 & j5) != 0) {
            com.facebook.appevents.c.k0(this.w, i2);
        }
        if (j8 != 0) {
            if (androidx.databinding.z.p >= 4) {
                this.x.setContentDescription(str);
            }
            ConstraintLayout constraintLayout2 = this.x;
            constraintLayout2.getClass();
            androidx.core.view.x0.o(constraintLayout2, new in.swiggy.android.commonsui.bindingadapters.n(0, tVar, pVar));
            if (!this.y.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.y.f6552a, z9);
            }
            if (this.y.m()) {
                ((androidx.databinding.z) this.y.b).N(225, c0Var);
            }
            if (!this.z.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.z.f6552a, z10);
            }
            if (this.z.m()) {
                ((androidx.databinding.z) this.z.b).N(225, c0Var);
            }
            if (this.A.m()) {
                ((androidx.databinding.z) this.A.b).N(225, c0Var);
            }
            kotlin.jvm.internal.m.i0(this.B.f10142e, iIntValue);
            kotlin.jvm.internal.m.f0(this.B.f10142e, iIntValue2);
            this.B.Z(c0Var);
        }
        if ((j7 & j3) != 0) {
            in.swiggy.android.widget.rxcards.viewmodels.rig.o.R(this.x, num2);
        }
        if ((j7 & 193) != 0) {
            if (!this.A.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.A.f6552a, z6);
            }
            com.facebook.appevents.c.z0(this.B.f10142e, z7);
        }
        this.B.h();
        zVar = (androidx.databinding.z) this.y.b;
        if (zVar != null) {
            zVar.h();
        }
        zVar2 = (androidx.databinding.z) this.z.b;
        if (zVar2 != null) {
            zVar2.h();
        }
        zVar3 = (androidx.databinding.z) this.A.b;
        if (zVar3 != null) {
            zVar3.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.E != 0) {
                    return true;
                }
                return this.B.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.E = 128L;
        }
        this.B.t();
        C();
    }
}
