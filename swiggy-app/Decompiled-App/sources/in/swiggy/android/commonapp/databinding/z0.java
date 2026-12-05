package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;

/* JADX INFO: loaded from: classes4.dex */
public final class z0 extends androidx.databinding.z {
    public static final SparseIntArray D;
    public final androidx.compose.runtime.internal.b A;
    public in.swiggy.android.discovery.pageviewmodels.k B;
    public long C;
    public final androidx.compose.runtime.internal.b w;
    public final androidx.compose.runtime.internal.b x;
    public final androidx.compose.runtime.internal.b y;
    public final androidx.compose.runtime.internal.b z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.theme_drop_layout, 1);
        sparseIntArray.put(in.swiggy.android.commonapp.h.masthead_layout, 2);
        sparseIntArray.put(in.swiggy.android.commonapp.h.generic_layout, 3);
        sparseIntArray.put(in.swiggy.android.commonapp.h.disco, 4);
        sparseIntArray.put(in.swiggy.android.commonapp.h.matchHourFloaty_view_stub, 5);
    }

    public z0(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, null, D);
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[4]);
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[3]);
        androidx.compose.runtime.internal.b bVar3 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[2]);
        androidx.compose.runtime.internal.b bVar4 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[5]);
        androidx.compose.runtime.internal.b bVar5 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[1]);
        super(6, view, gVar);
        this.w = bVar;
        this.x = bVar2;
        this.y = bVar3;
        this.z = bVar4;
        this.A = bVar5;
        this.C = -1L;
        bVar.f6555e = this;
        frameLayout.setTag(null);
        bVar2.f6555e = this;
        bVar3.f6555e = this;
        bVar4.f6555e = this;
        bVar5.f6555e = this;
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
                this.C |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 16;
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
            this.C |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.B = (in.swiggy.android.discovery.pageviewmodels.k) obj;
        synchronized (this) {
            this.C |= 64;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0123  */
    /* JADX WARN: Code duplicated, block: B:103:0x0134  */
    /* JADX WARN: Code duplicated, block: B:106:0x0145  */
    /* JADX WARN: Code duplicated, block: B:109:0x0156  */
    /* JADX WARN: Code duplicated, block: B:112:0x0169  */
    /* JADX WARN: Code duplicated, block: B:115:0x0178  */
    /* JADX WARN: Code duplicated, block: B:119:0x018b  */
    /* JADX WARN: Code duplicated, block: B:124:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:126:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:129:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:132:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:137:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:140:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:143:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:146:0x020a  */
    /* JADX WARN: Code duplicated, block: B:149:0x0215  */
    /* JADX WARN: Code duplicated, block: B:156:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    /* JADX WARN: Code duplicated, block: B:47:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0093  */
    /* JADX WARN: Code duplicated, block: B:54:0x0096  */
    /* JADX WARN: Code duplicated, block: B:56:0x009d  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:76:0x00da  */
    /* JADX WARN: Code duplicated, block: B:78:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:90:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:93:0x0102  */
    /* JADX WARN: Code duplicated, block: B:98:0x0119  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        int i2;
        boolean z;
        int i3;
        in.swiggy.android.discovery.contextualtrigger.triggers.d dVarM4;
        boolean z2;
        int i4;
        boolean z3;
        long j5;
        boolean z4;
        androidx.databinding.z zVar;
        androidx.databinding.z zVar2;
        androidx.databinding.z zVar3;
        androidx.databinding.z zVar4;
        androidx.databinding.z zVar5;
        in.swiggy.android.discovery.usecases.o0 o0VarT4;
        ObservableBoolean observableBooleanH4;
        boolean z5;
        ObservableInt observableInt;
        in.swiggy.matchhours.viewmodel.b bVarM4;
        ObservableBoolean observableBoolean;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.discovery.pageviewmodels.k kVar = this.B;
        if ((255 & j2) != 0) {
            if ((j2 & 193) == 0) {
                i3 = 0;
            } else {
                ObservableInt observableInt2 = kVar != null ? kVar.Q3 : null;
                R(0, observableInt2);
                if (observableInt2 != null) {
                    i3 = observableInt2.b;
                } else {
                    i3 = 0;
                }
            }
            long j6 = j2 & 210;
            if (j6 != 0) {
                ObservableBoolean observableBoolean2 = kVar != null ? kVar.R3 : null;
                R(1, observableBoolean2);
                z = observableBoolean2 != null ? observableBoolean2.b : false;
                if (j6 != 0) {
                    j2 = z ? j2 | 512 : j2 | 256;
                }
            } else {
                z = false;
            }
            if ((j2 & 200) != 0) {
                ObservableInt observableInt3 = kVar != null ? kVar.S3 : null;
                j4 = 224;
                R(3, observableInt3);
                i2 = observableInt3 != null ? observableInt3.b : 0;
                if ((j2 & 192) != 0 || kVar == null) {
                    dVarM4 = null;
                } else {
                    dVarM4 = kVar.m4();
                }
                if ((j2 & 196) != 0) {
                    if (kVar != null) {
                        bVarM4 = kVar.M4();
                    } else {
                        bVarM4 = null;
                    }
                    if (bVarM4 != null) {
                        observableBoolean = bVarM4.f85332a.f85095a;
                    } else {
                        observableBoolean = null;
                    }
                    j3 = 196;
                    R(2, observableBoolean);
                    z2 = observableBoolean != null ? observableBoolean.b : false;
                    if ((j2 & j4) == 0) {
                        if (kVar != null) {
                            observableInt = kVar.T3;
                        } else {
                            observableInt = null;
                        }
                        R(5, observableInt);
                        i4 = observableInt != null ? observableInt.b : 0;
                    }
                    if ((512 & j2) != 0) {
                        if (kVar != null) {
                            o0VarT4 = kVar.t4();
                        } else {
                            o0VarT4 = null;
                        }
                        if (o0VarT4 != null) {
                            observableBooleanH4 = o0VarT4.h4();
                        } else {
                            observableBooleanH4 = null;
                        }
                        R(4, observableBooleanH4);
                        if (observableBooleanH4 != null) {
                            z5 = observableBooleanH4.b;
                        } else {
                            z5 = false;
                        }
                        z3 = !z5;
                    } else {
                        z3 = false;
                    }
                    j5 = j2 & 210;
                    if (j5 == 0 && z) {
                        z4 = z3;
                    } else {
                        z4 = false;
                    }
                    if ((j2 & j4) != 0 && !this.w.m()) {
                        kotlin.jvm.internal.m.d((ViewStub) this.w.f6552a, i4);
                    }
                    if ((j2 & 192) != 0) {
                        if (this.w.m()) {
                            ((androidx.databinding.z) this.w.b).N(225, kVar);
                        }
                        if (this.x.m()) {
                            ((androidx.databinding.z) this.x.b).N(225, kVar);
                        }
                        if (this.y.m()) {
                            ((androidx.databinding.z) this.y.b).N(225, kVar);
                        }
                        if (this.z.m()) {
                            ((androidx.databinding.z) this.z.b).N(63, dVarM4);
                        }
                        if (this.A.m()) {
                            ((androidx.databinding.z) this.A.b).N(225, kVar);
                        }
                    }
                    if ((j2 & 200) != 0 && !this.x.m()) {
                        kotlin.jvm.internal.m.d((ViewStub) this.x.f6552a, i2);
                    }
                    if (j5 != 0 && !this.y.m()) {
                        com.facebook.appevents.c.z0((ViewStub) this.y.f6552a, z4);
                    }
                    if ((j2 & j3) != 0) {
                        if (!this.z.m()) {
                            com.facebook.appevents.c.z0((ViewStub) this.z.f6552a, z2);
                        }
                        if (this.z.m()) {
                            ((androidx.databinding.z) this.z.b).N(96, Boolean.valueOf(z2));
                        }
                    }
                    if ((j2 & 193) != 0 && !this.A.m()) {
                        kotlin.jvm.internal.m.d((ViewStub) this.A.f6552a, i3);
                    }
                    zVar = (androidx.databinding.z) this.w.b;
                    if (zVar != null) {
                        zVar.h();
                    }
                    zVar2 = (androidx.databinding.z) this.x.b;
                    if (zVar2 != null) {
                        zVar2.h();
                    }
                    zVar3 = (androidx.databinding.z) this.y.b;
                    if (zVar3 != null) {
                        zVar3.h();
                    }
                    zVar4 = (androidx.databinding.z) this.z.b;
                    if (zVar4 != null) {
                        zVar4.h();
                    }
                    zVar5 = (androidx.databinding.z) this.A.b;
                    if (zVar5 != null) {
                        zVar5.h();
                    }
                }
                j3 = 196;
                if ((j2 & j4) == 0) {
                    if (kVar != null) {
                        observableInt = kVar.T3;
                    } else {
                        observableInt = null;
                    }
                    R(5, observableInt);
                    if (observableInt != null) {
                    }
                }
                if ((512 & j2) != 0) {
                    if (kVar != null) {
                        o0VarT4 = kVar.t4();
                    } else {
                        o0VarT4 = null;
                    }
                    if (o0VarT4 != null) {
                        observableBooleanH4 = o0VarT4.h4();
                    } else {
                        observableBooleanH4 = null;
                    }
                    R(4, observableBooleanH4);
                    if (observableBooleanH4 != null) {
                        z5 = observableBooleanH4.b;
                    } else {
                        z5 = false;
                    }
                    z3 = !z5;
                } else {
                    z3 = false;
                }
                j5 = j2 & 210;
                if (j5 == 0) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                if ((j2 & j4) != 0) {
                    kotlin.jvm.internal.m.d((ViewStub) this.w.f6552a, i4);
                }
                if ((j2 & 192) != 0) {
                    if (this.w.m()) {
                        ((androidx.databinding.z) this.w.b).N(225, kVar);
                    }
                    if (this.x.m()) {
                        ((androidx.databinding.z) this.x.b).N(225, kVar);
                    }
                    if (this.y.m()) {
                        ((androidx.databinding.z) this.y.b).N(225, kVar);
                    }
                    if (this.z.m()) {
                        ((androidx.databinding.z) this.z.b).N(63, dVarM4);
                    }
                    if (this.A.m()) {
                        ((androidx.databinding.z) this.A.b).N(225, kVar);
                    }
                }
                if ((j2 & 200) != 0) {
                    kotlin.jvm.internal.m.d((ViewStub) this.x.f6552a, i2);
                }
                if (j5 != 0) {
                    com.facebook.appevents.c.z0((ViewStub) this.y.f6552a, z4);
                }
                if ((j2 & j3) != 0) {
                    if (!this.z.m()) {
                        com.facebook.appevents.c.z0((ViewStub) this.z.f6552a, z2);
                    }
                    if (this.z.m()) {
                        ((androidx.databinding.z) this.z.b).N(96, Boolean.valueOf(z2));
                    }
                }
                if ((j2 & 193) != 0) {
                    kotlin.jvm.internal.m.d((ViewStub) this.A.f6552a, i3);
                }
                zVar = (androidx.databinding.z) this.w.b;
                if (zVar != null) {
                    zVar.h();
                }
                zVar2 = (androidx.databinding.z) this.x.b;
                if (zVar2 != null) {
                    zVar2.h();
                }
                zVar3 = (androidx.databinding.z) this.y.b;
                if (zVar3 != null) {
                    zVar3.h();
                }
                zVar4 = (androidx.databinding.z) this.z.b;
                if (zVar4 != null) {
                    zVar4.h();
                }
                zVar5 = (androidx.databinding.z) this.A.b;
                if (zVar5 != null) {
                    zVar5.h();
                }
            }
            j4 = 224;
            if ((j2 & 192) != 0) {
                dVarM4 = null;
            } else {
                dVarM4 = null;
            }
            if ((j2 & 196) != 0) {
                if (kVar != null) {
                    bVarM4 = kVar.M4();
                } else {
                    bVarM4 = null;
                }
                if (bVarM4 != null) {
                    observableBoolean = bVarM4.f85332a.f85095a;
                } else {
                    observableBoolean = null;
                }
                j3 = 196;
                R(2, observableBoolean);
                if (observableBoolean != null) {
                }
                if ((j2 & j4) == 0) {
                    if (kVar != null) {
                        observableInt = kVar.T3;
                    } else {
                        observableInt = null;
                    }
                    R(5, observableInt);
                    if (observableInt != null) {
                    }
                }
                if ((512 & j2) != 0) {
                    if (kVar != null) {
                        o0VarT4 = kVar.t4();
                    } else {
                        o0VarT4 = null;
                    }
                    if (o0VarT4 != null) {
                        observableBooleanH4 = o0VarT4.h4();
                    } else {
                        observableBooleanH4 = null;
                    }
                    R(4, observableBooleanH4);
                    if (observableBooleanH4 != null) {
                        z5 = observableBooleanH4.b;
                    } else {
                        z5 = false;
                    }
                    z3 = !z5;
                } else {
                    z3 = false;
                }
                j5 = j2 & 210;
                if (j5 == 0) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                if ((j2 & j4) != 0) {
                    kotlin.jvm.internal.m.d((ViewStub) this.w.f6552a, i4);
                }
                if ((j2 & 192) != 0) {
                    if (this.w.m()) {
                        ((androidx.databinding.z) this.w.b).N(225, kVar);
                    }
                    if (this.x.m()) {
                        ((androidx.databinding.z) this.x.b).N(225, kVar);
                    }
                    if (this.y.m()) {
                        ((androidx.databinding.z) this.y.b).N(225, kVar);
                    }
                    if (this.z.m()) {
                        ((androidx.databinding.z) this.z.b).N(63, dVarM4);
                    }
                    if (this.A.m()) {
                        ((androidx.databinding.z) this.A.b).N(225, kVar);
                    }
                }
                if ((j2 & 200) != 0) {
                    kotlin.jvm.internal.m.d((ViewStub) this.x.f6552a, i2);
                }
                if (j5 != 0) {
                    com.facebook.appevents.c.z0((ViewStub) this.y.f6552a, z4);
                }
                if ((j2 & j3) != 0) {
                    if (!this.z.m()) {
                        com.facebook.appevents.c.z0((ViewStub) this.z.f6552a, z2);
                    }
                    if (this.z.m()) {
                        ((androidx.databinding.z) this.z.b).N(96, Boolean.valueOf(z2));
                    }
                }
                if ((j2 & 193) != 0) {
                    kotlin.jvm.internal.m.d((ViewStub) this.A.f6552a, i3);
                }
                zVar = (androidx.databinding.z) this.w.b;
                if (zVar != null) {
                    zVar.h();
                }
                zVar2 = (androidx.databinding.z) this.x.b;
                if (zVar2 != null) {
                    zVar2.h();
                }
                zVar3 = (androidx.databinding.z) this.y.b;
                if (zVar3 != null) {
                    zVar3.h();
                }
                zVar4 = (androidx.databinding.z) this.z.b;
                if (zVar4 != null) {
                    zVar4.h();
                }
                zVar5 = (androidx.databinding.z) this.A.b;
                if (zVar5 != null) {
                    zVar5.h();
                }
            }
            j3 = 196;
            if ((j2 & j4) == 0) {
                if (kVar != null) {
                    observableInt = kVar.T3;
                } else {
                    observableInt = null;
                }
                R(5, observableInt);
                if (observableInt != null) {
                }
            }
            if ((512 & j2) != 0) {
                if (kVar != null) {
                    o0VarT4 = kVar.t4();
                } else {
                    o0VarT4 = null;
                }
                if (o0VarT4 != null) {
                    observableBooleanH4 = o0VarT4.h4();
                } else {
                    observableBooleanH4 = null;
                }
                R(4, observableBooleanH4);
                if (observableBooleanH4 != null) {
                    z5 = observableBooleanH4.b;
                } else {
                    z5 = false;
                }
                z3 = !z5;
            } else {
                z3 = false;
            }
            j5 = j2 & 210;
            if (j5 == 0) {
                z4 = false;
            } else {
                z4 = false;
            }
            if ((j2 & j4) != 0) {
                kotlin.jvm.internal.m.d((ViewStub) this.w.f6552a, i4);
            }
            if ((j2 & 192) != 0) {
                if (this.w.m()) {
                    ((androidx.databinding.z) this.w.b).N(225, kVar);
                }
                if (this.x.m()) {
                    ((androidx.databinding.z) this.x.b).N(225, kVar);
                }
                if (this.y.m()) {
                    ((androidx.databinding.z) this.y.b).N(225, kVar);
                }
                if (this.z.m()) {
                    ((androidx.databinding.z) this.z.b).N(63, dVarM4);
                }
                if (this.A.m()) {
                    ((androidx.databinding.z) this.A.b).N(225, kVar);
                }
            }
            if ((j2 & 200) != 0) {
                kotlin.jvm.internal.m.d((ViewStub) this.x.f6552a, i2);
            }
            if (j5 != 0) {
                com.facebook.appevents.c.z0((ViewStub) this.y.f6552a, z4);
            }
            if ((j2 & j3) != 0) {
                if (!this.z.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.z.f6552a, z2);
                }
                if (this.z.m()) {
                    ((androidx.databinding.z) this.z.b).N(96, Boolean.valueOf(z2));
                }
            }
            if ((j2 & 193) != 0) {
                kotlin.jvm.internal.m.d((ViewStub) this.A.f6552a, i3);
            }
            zVar = (androidx.databinding.z) this.w.b;
            if (zVar != null) {
                zVar.h();
            }
            zVar2 = (androidx.databinding.z) this.x.b;
            if (zVar2 != null) {
                zVar2.h();
            }
            zVar3 = (androidx.databinding.z) this.y.b;
            if (zVar3 != null) {
                zVar3.h();
            }
            zVar4 = (androidx.databinding.z) this.z.b;
            if (zVar4 != null) {
                zVar4.h();
            }
            zVar5 = (androidx.databinding.z) this.A.b;
            if (zVar5 != null) {
                zVar5.h();
            }
        }
        j3 = 196;
        j4 = 224;
        i2 = 0;
        z = false;
        i3 = 0;
        dVarM4 = null;
        z2 = false;
        if ((512 & j2) != 0) {
            if (kVar != null) {
                o0VarT4 = kVar.t4();
            } else {
                o0VarT4 = null;
            }
            if (o0VarT4 != null) {
                observableBooleanH4 = o0VarT4.h4();
            } else {
                observableBooleanH4 = null;
            }
            R(4, observableBooleanH4);
            if (observableBooleanH4 != null) {
                z5 = observableBooleanH4.b;
            } else {
                z5 = false;
            }
            z3 = !z5;
        } else {
            z3 = false;
        }
        j5 = j2 & 210;
        if (j5 == 0) {
            z4 = false;
        } else {
            z4 = false;
        }
        if ((j2 & j4) != 0) {
            kotlin.jvm.internal.m.d((ViewStub) this.w.f6552a, i4);
        }
        if ((j2 & 192) != 0) {
            if (this.w.m()) {
                ((androidx.databinding.z) this.w.b).N(225, kVar);
            }
            if (this.x.m()) {
                ((androidx.databinding.z) this.x.b).N(225, kVar);
            }
            if (this.y.m()) {
                ((androidx.databinding.z) this.y.b).N(225, kVar);
            }
            if (this.z.m()) {
                ((androidx.databinding.z) this.z.b).N(63, dVarM4);
            }
            if (this.A.m()) {
                ((androidx.databinding.z) this.A.b).N(225, kVar);
            }
        }
        if ((j2 & 200) != 0) {
            kotlin.jvm.internal.m.d((ViewStub) this.x.f6552a, i2);
        }
        if (j5 != 0) {
            com.facebook.appevents.c.z0((ViewStub) this.y.f6552a, z4);
        }
        if ((j2 & j3) != 0) {
            if (!this.z.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.z.f6552a, z2);
            }
            if (this.z.m()) {
                ((androidx.databinding.z) this.z.b).N(96, Boolean.valueOf(z2));
            }
        }
        if ((j2 & 193) != 0) {
            kotlin.jvm.internal.m.d((ViewStub) this.A.f6552a, i3);
        }
        zVar = (androidx.databinding.z) this.w.b;
        if (zVar != null) {
            zVar.h();
        }
        zVar2 = (androidx.databinding.z) this.x.b;
        if (zVar2 != null) {
            zVar2.h();
        }
        zVar3 = (androidx.databinding.z) this.y.b;
        if (zVar3 != null) {
            zVar3.h();
        }
        zVar4 = (androidx.databinding.z) this.z.b;
        if (zVar4 != null) {
            zVar4.h();
        }
        zVar5 = (androidx.databinding.z) this.A.b;
        if (zVar5 != null) {
            zVar5.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 128L;
        }
        C();
    }
}
