package in.swiggy.android.widgets.multisizemxn.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.camera.camera2.internal.w1;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.dash.timeline.list.viewModel.l;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.widget.commons.g;
import in.swiggy.android.widget.multisizemxn.view.GridContainer;
import in.swiggy.android.widget.multisizemxn.view.e;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends z {
    public static final androidx.work.impl.model.z F;
    public static final SparseIntArray G;
    public final LinearLayout A;
    public final LinearLayout B;
    public final GridContainer C;
    public in.swiggy.android.widget_item_dinersone_restaurant.generated.callback.a D;
    public long E;
    public final in.swiggy.android.widget.commons.databinding.c w;
    public final HorizontalScrollView x;
    public final androidx.compose.runtime.internal.b y;
    public in.swiggy.android.widget.multisizemxn.d z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(6);
        F = zVar;
        zVar.Q(0, new String[]{"card_header_dls"}, new int[]{5}, new int[]{g.card_header_dls});
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.widgets.multisizemxn.c.staggered_bg_layout, 1);
    }

    public d(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 6, F, G);
        in.swiggy.android.widget.commons.databinding.c cVar = (in.swiggy.android.widget.commons.databinding.c) objArrX[5];
        HorizontalScrollView horizontalScrollView = (HorizontalScrollView) objArrX[2];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[1]);
        super(4, view, gVar);
        this.w = cVar;
        this.x = horizontalScrollView;
        this.y = bVar;
        this.E = -1L;
        if (cVar != null) {
            cVar.f10148k = this;
        }
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        this.A = linearLayout;
        linearLayout.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArrX[3];
        this.B = linearLayout2;
        linearLayout2.setTag(null);
        GridContainer gridContainer = (GridContainer) objArrX[4];
        this.C = gridContainer;
        gridContainer.setTag(null);
        horizontalScrollView.setTag(null);
        bVar.f6555e = this;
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
        if (i2 != 3) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.E |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.widget.multisizemxn.d) obj);
        return true;
    }

    public final void Z(in.swiggy.android.widget.multisizemxn.d dVar) {
        this.z = dVar;
        synchronized (this) {
            this.E |= 16;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0126 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0128  */
    /* JADX WARN: Code duplicated, block: B:45:0x012d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0136  */
    /* JADX WARN: Code duplicated, block: B:49:0x0159  */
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
        in.swiggy.android.widget.multisizemxn.view.d dVar;
        in.swiggy.android.widget.commons.cardheader.b bVar;
        in.swiggy.android.widget_item_dinersone_restaurant.generated.callback.a aVar;
        e eVar;
        in.swiggy.android.widget.commons.cardheader.g gVar;
        l lVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z;
        boolean z2;
        boolean z3;
        in.swiggy.android.widget_item_dinersone_restaurant.generated.callback.a aVar2;
        in.swiggy.android.widget.commons.cardheader.b bVar2;
        in.swiggy.android.widget.multisizemxn.view.d dVar2;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z4;
        float f5;
        int iF;
        l lVar2;
        boolean z5;
        boolean z6;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.E;
            j3 = 0;
            this.E = 0L;
        }
        in.swiggy.android.widget.multisizemxn.d dVar3 = this.z;
        long j7 = 62 & j2;
        long j8 = 48;
        float f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        boolean z7 = false;
        if (j7 != 0) {
            if ((j2 & 48) == 0 || dVar3 == null) {
                j4 = 52;
                j5 = 50;
                j6 = 56;
                aVar2 = null;
                eVar = null;
                bVar2 = null;
                gVar = null;
                dVar2 = null;
                i13 = 0;
                i14 = 0;
                i4 = 0;
                i5 = 0;
                i6 = 0;
                i7 = 0;
                i15 = 0;
                i16 = 0;
                i17 = 0;
                i18 = 0;
                z4 = false;
            } else {
                int i19 = dVar3.e1;
                int i20 = dVar3.Y;
                int i21 = dVar3.X;
                j4 = 52;
                in.swiggy.android.widget_item_dinersone_restaurant.generated.callback.a aVar3 = this.D;
                if (aVar3 == null) {
                    aVar3 = new in.swiggy.android.widget_item_dinersone_restaurant.generated.callback.a(4);
                    this.D = aVar3;
                }
                aVar3.b = dVar3;
                int i22 = dVar3.V1;
                j5 = 50;
                int i23 = dVar3.Z;
                int i24 = dVar3.W1;
                j6 = 56;
                int i25 = dVar3.c1;
                in.swiggy.android.widget.commons.cardheader.b bVar3 = (in.swiggy.android.widget.commons.cardheader.b) dVar3.h2.getF87262a();
                in.swiggy.android.widget.commons.cardheader.g gVar2 = (in.swiggy.android.widget.commons.cardheader.g) dVar3.g2.getF87262a();
                boolean z8 = dVar3.W;
                e eVar2 = (e) dVar3.C1.getF87262a();
                int i26 = dVar3.X1;
                int i27 = dVar3.c0;
                in.swiggy.android.widget.multisizemxn.view.d dVarF0 = dVar3.F0();
                i14 = dVar3.U1;
                i13 = i26;
                dVar2 = dVarF0;
                z4 = z8;
                gVar = gVar2;
                bVar2 = bVar3;
                i18 = i25;
                i17 = i24;
                i16 = i23;
                eVar = eVar2;
                i15 = i22;
                aVar2 = aVar3;
                i7 = i19;
                i6 = i21;
                i5 = i20;
                i4 = i27;
            }
            if ((j2 & j6) != j3) {
                if (dVar3 != null) {
                    f6 = dVar3.x1;
                    f5 = dVar3.p1;
                    f3 = dVar3.g1;
                    ObservableField observableField2 = dVar3.F;
                    f4 = dVar3.y1;
                    observableField = observableField2;
                } else {
                    f5 = 0.0f;
                    f3 = 0.0f;
                    f4 = 0.0f;
                    observableField = null;
                }
                R(3, observableField);
                iF = z.F(observableField != null ? (Integer) observableField.e() : null);
            } else {
                f5 = 0.0f;
                f3 = 0.0f;
                f4 = 0.0f;
                iF = 0;
            }
            if ((j2 & j5) != j3) {
                if (dVar3 != null) {
                    observableBoolean2 = dVar3.c2;
                    lVar2 = dVar3.b2;
                } else {
                    observableBoolean2 = null;
                    lVar2 = null;
                }
                R(1, observableBoolean2);
                if (observableBoolean2 != null) {
                    z5 = observableBoolean2.b;
                }
                if ((j2 & j4) != j3) {
                    if (dVar3 != null) {
                        observableBoolean = dVar3.Q;
                    } else {
                        observableBoolean = null;
                    }
                    z6 = z5;
                    R(2, observableBoolean);
                    if (observableBoolean != null) {
                        int i28 = i15;
                        aVar = aVar2;
                        bVar = bVar2;
                        i11 = i18;
                        i10 = i17;
                        i9 = i16;
                        i8 = i28;
                        l lVar3 = lVar2;
                        f2 = f6;
                        f6 = f5;
                        lVar = lVar3;
                        i3 = i14;
                        i12 = iF;
                        z3 = z4;
                        z = observableBoolean.b;
                        i2 = i13;
                        dVar = dVar2;
                        z2 = z6;
                    }
                } else {
                    z6 = z5;
                }
                int i29 = i15;
                aVar = aVar2;
                bVar = bVar2;
                i11 = i18;
                i10 = i17;
                i9 = i16;
                i8 = i29;
                l lVar4 = lVar2;
                f2 = f6;
                f6 = f5;
                lVar = lVar4;
                i2 = i13;
                i3 = i14;
                i12 = iF;
                z3 = z4;
                dVar = dVar2;
                z2 = z6;
                z = false;
            } else {
                iF = iF;
                lVar2 = null;
            }
            z5 = false;
            if ((j2 & j4) != j3) {
                if (dVar3 != null) {
                    observableBoolean = dVar3.Q;
                } else {
                    observableBoolean = null;
                }
                z6 = z5;
                R(2, observableBoolean);
                if (observableBoolean != null) {
                    int i210 = i15;
                    aVar = aVar2;
                    bVar = bVar2;
                    i11 = i18;
                    i10 = i17;
                    i9 = i16;
                    i8 = i210;
                    l lVar5 = lVar2;
                    f2 = f6;
                    f6 = f5;
                    lVar = lVar5;
                    i3 = i14;
                    i12 = iF;
                    z3 = z4;
                    z = observableBoolean.b;
                    i2 = i13;
                    dVar = dVar2;
                    z2 = z6;
                }
            } else {
                z6 = z5;
            }
            int i211 = i15;
            aVar = aVar2;
            bVar = bVar2;
            i11 = i18;
            i10 = i17;
            i9 = i16;
            i8 = i211;
            l lVar6 = lVar2;
            f2 = f6;
            f6 = f5;
            lVar = lVar6;
            i2 = i13;
            i3 = i14;
            i12 = iF;
            z3 = z4;
            dVar = dVar2;
            z2 = z6;
            z = false;
        } else {
            j2 = j2;
            j3 = 0;
            j8 = 48;
            j4 = 52;
            j5 = 50;
            j6 = 56;
            f2 = 0.0f;
            f3 = 0.0f;
            f4 = 0.0f;
            dVar = null;
            bVar = null;
            aVar = null;
            eVar = null;
            gVar = null;
            lVar = null;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            i8 = 0;
            i9 = 0;
            i10 = 0;
            i11 = 0;
            i12 = 0;
            z = false;
            z2 = false;
            z3 = false;
        }
        if ((j2 & j8) != j3) {
            int i30 = i4;
            this.w.Z(bVar);
            this.w.a0(0);
            this.w.e0(Boolean.valueOf(z3));
            this.w.f0(gVar);
            LinearLayout linearLayout = this.A;
            linearLayout.getClass();
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            if (layoutParams != null) {
                if (i11 > 0) {
                    layoutParams.width = i11;
                    z7 = true;
                }
                if (i7 > 0) {
                    layoutParams.height = i7;
                    z7 = true;
                }
                if (z7) {
                    linearLayout.setLayoutParams(layoutParams);
                }
            }
            com.facebook.appevents.c.o0(this.B, aVar);
            v.E(this.B, i3);
            v.F(this.B, i8);
            v.B(this.B, i10);
            v.A(this.B, i2);
            this.C.setDataModel(eVar);
            this.C.setAdapter(dVar);
            v.E(this.x, i6);
            v.F(this.x, i5);
            v.B(this.x, i9);
            v.A(this.x, i30);
            if (this.y.m()) {
                ((z) this.y.b).N(225, dVar3);
            }
        }
        if ((j2 & j6) != j3) {
            androidx.compose.foundation.text.contextmenu.internal.z.N(this.A, f2, f4, f6, f3, i12);
        }
        if ((j2 & j5) != j3) {
            HorizontalScrollView horizontalScrollView = this.x;
            horizontalScrollView.getClass();
            lVar.getClass();
            horizontalScrollView.post(new w1(horizontalScrollView, lVar, z2, 9));
        }
        if ((j2 & j4) != j3 && !this.y.m()) {
            com.facebook.appevents.c.z0((ViewStub) this.y.f6552a, z);
        }
        this.w.h();
        z zVar = (z) this.y.b;
        if (zVar != null) {
            zVar.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.E != 0) {
                    return true;
                }
                return this.w.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.E = 32L;
        }
        this.w.t();
        C();
    }
}
