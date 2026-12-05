package in.swiggy.android.mxn.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.mxn.views.CurvedPlateauView;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class b2 extends androidx.databinding.z {
    public static final SparseIntArray B;
    public long A;
    public final CurvedPlateauView w;
    public final SwiggyCommonRecyclerView x;
    public final FrameLayout y;
    public in.swiggy.android.mxn.instamart.pathways.g z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.pathwaySelectionIndicator, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(androidx.databinding.g gVar, View view) {
        super(12, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, B);
        CurvedPlateauView curvedPlateauView = (CurvedPlateauView) objArrX[1];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[2];
        FrameLayout frameLayout = (FrameLayout) objArrX[3];
        this.w = curvedPlateauView;
        this.x = swiggyCommonRecyclerView;
        this.y = frameLayout;
        this.A = -1L;
        curvedPlateauView.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        swiggyCommonRecyclerView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (i2) {
            case 0:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 2048;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.mxn.instamart.pathways.g) obj);
        return true;
    }

    public final void Z(in.swiggy.android.mxn.instamart.pathways.g gVar) {
        this.z = gVar;
        synchronized (this) {
            this.A |= 4096;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0158  */
    /* JADX WARN: Code duplicated, block: B:101:0x015b  */
    /* JADX WARN: Code duplicated, block: B:103:0x015e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0161  */
    /* JADX WARN: Code duplicated, block: B:105:0x0163  */
    /* JADX WARN: Code duplicated, block: B:108:0x016f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x0171  */
    /* JADX WARN: Code duplicated, block: B:110:0x0174  */
    /* JADX WARN: Code duplicated, block: B:112:0x017c  */
    /* JADX WARN: Code duplicated, block: B:115:0x0184 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x0186  */
    /* JADX WARN: Code duplicated, block: B:118:0x018b  */
    /* JADX WARN: Code duplicated, block: B:121:0x0195  */
    /* JADX WARN: Code duplicated, block: B:122:0x019a  */
    /* JADX WARN: Code duplicated, block: B:125:0x01a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:127:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:130:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:131:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    /* JADX WARN: Code duplicated, block: B:175:0x0312  */
    /* JADX WARN: Code duplicated, block: B:94:0x013c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x013e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0147  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v36 */
    /* JADX WARN: Type inference failed for: r0v37, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r0v45, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r0v56 */
    /* JADX WARN: Type inference failed for: r0v57 */
    /* JADX WARN: Type inference failed for: r0v58 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [androidx.dynamicanimation.animation.h] */
    /* JADX WARN: Type inference failed for: r12v7, types: [androidx.dynamicanimation.animation.h] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13, types: [in.swiggy.android.mxn.grid.nativemxn.j] */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v7, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v19, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r15v21 */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r15v23 */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9, types: [androidx.databinding.ObservableFloat, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [androidx.databinding.q] */
    /* JADX WARN: Type inference failed for: r43v0 */
    /* JADX WARN: Type inference failed for: r43v1, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r43v3 */
    /* JADX WARN: Type inference failed for: r43v4 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v9, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r53v0, types: [androidx.databinding.z, in.swiggy.android.mxn.databinding.b2] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [androidx.dynamicanimation.animation.h] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [kotlin.Pair] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // androidx.databinding.z
    public final void g() throws Throwable {
        long j2;
        long j3;
        Throwable th;
        long j4;
        long j5;
        long j6;
        long j7;
        float f2;
        ?? r5;
        ?? r8;
        Object uVar;
        Object obj;
        ?? r43;
        boolean z;
        boolean z2;
        boolean z3;
        int i2;
        int i3;
        int i4;
        boolean z4;
        boolean z5;
        boolean z6;
        int i5;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        int iMin;
        boolean z11;
        Object obj2;
        Object objA;
        int i6;
        boolean z12;
        int i7;
        boolean z13;
        boolean z14;
        boolean z15;
        int i8;
        ?? r3;
        boolean z16;
        ?? r0;
        ?? r15;
        ?? r4;
        ?? r16;
        ?? r1;
        ?? r17;
        ?? r14;
        ?? r6;
        ?? r13;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        final in.swiggy.android.mxn.instamart.pathways.g gVar = this.z;
        long j8 = 16383 & j2;
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j8 != 0) {
            if ((j2 & 12289) == 0) {
                z8 = false;
            } else {
                ObservableBoolean observableBoolean3 = gVar != null ? gVar.D : null;
                R(0, observableBoolean3);
                if (observableBoolean3 != null) {
                    z8 = observableBoolean3.b;
                } else {
                    z8 = false;
                }
            }
            if ((j2 & 12294) != 0) {
                th = null;
                if (gVar != null) {
                    observableBoolean = gVar.w;
                    j4 = 13312;
                    observableBoolean2 = gVar.A;
                    try {
                        in.swiggy.android.commons.utils.contextservice.c cVar = gVar.f59915h;
                        try {
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            int iD = ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d();
                            if (iD > 0) {
                                j5 = 12800;
                                int iN = gVar.R3().n(in.swiggy.android.commonsui.ui.g.dimen_64dp);
                                if (iN > 0) {
                                    int i9 = iD / iN;
                                    if (i9 < 1) {
                                        i9 = 1;
                                    }
                                    int size = gVar.f59918k.size();
                                    if (size < 1) {
                                        size = 1;
                                    }
                                    iMin = Math.min(i9, size);
                                }
                                z11 = gVar.f59912e;
                            }
                            iMin = 1;
                            z11 = gVar.f59912e;
                            j5 = 12800;
                        } catch (Exception unused) {
                        }
                    } catch (Exception unused2) {
                    }
                    iMin = 1;
                    z11 = gVar.f59912e;
                } else {
                    j4 = 13312;
                    j5 = 12800;
                    iMin = 0;
                    z11 = false;
                    observableBoolean = null;
                    observableBoolean2 = null;
                }
                R(1, observableBoolean);
                R(2, observableBoolean2);
                z9 = observableBoolean != null ? observableBoolean.b : false;
                z10 = observableBoolean2 != null ? observableBoolean2.b : false;
            } else {
                th = null;
                j4 = 13312;
                j5 = 12800;
                z9 = false;
                z10 = false;
                iMin = 0;
                z11 = false;
            }
            if ((j2 & 12288) != 0) {
                if (gVar != null) {
                    j6 = 12544;
                    uVar = new androidx.recyclerview.widget.u(gVar, 26);
                    obj2 = gVar.z;
                    in.swiggy.android.mxn.grid.nativemxn.j jVar = gVar.f59916i;
                    r13 = jVar;
                    if (jVar == null) {
                        Intrinsics.l("gridWidgetViewProviderV2");
                        throw th;
                    }
                } else {
                    j6 = 12544;
                    uVar = th;
                    obj2 = uVar;
                    r13 = obj2;
                }
                objA = r13 != 0 ? r13.a() : th;
            } else {
                j6 = 12544;
                uVar = th;
                obj2 = uVar;
                objA = obj2;
            }
            if ((j2 & 12344) != 0) {
                j7 = 14464;
                if (gVar != null) {
                    ObservableBoolean observableBoolean4 = gVar.C;
                    ObservableInt observableInt = gVar.B;
                    r6 = gVar.E;
                    r14 = observableBoolean4;
                    r17 = observableInt;
                } else {
                    Throwable th2 = th;
                    Throwable th3 = th2;
                    r17 = th3;
                    r6 = th2;
                    r14 = th3;
                }
                R(3, r14);
                R(4, r17);
                R(5, r6);
                z12 = r14 != 0 ? r14.b : false;
                i7 = r17 != 0 ? r17.b : 0;
                i6 = r6 != 0 ? r6.b : 0;
            } else {
                j7 = 14464;
                i6 = 0;
                z12 = false;
                i7 = 0;
            }
            if ((j2 & 12352) != 0) {
                ?? r18 = gVar != null ? gVar.y : th;
                z13 = z8;
                R(6, r18);
                z14 = r18 != 0 ? r18.b : false;
                if ((j2 & j7) != 0) {
                    if (gVar != null) {
                        ObservableInt observableInt2 = gVar.f59919l;
                        r1 = gVar.r;
                        r16 = observableInt2;
                    } else {
                        Throwable th4 = th;
                        r16 = th4;
                        r1 = th4;
                    }
                    j3 = j2;
                    R(7, r16);
                    R(11, r1);
                    if (r16 != 0) {
                        i8 = r16.b;
                    } else {
                        i8 = 0;
                    }
                    if (r1 != 0) {
                        z15 = r1.b;
                    } else {
                        z15 = false;
                    }
                } else {
                    z14 = z14;
                    j3 = j2;
                    z15 = false;
                    i8 = 0;
                }
                if ((j3 & j6) != 0) {
                    if (gVar != null) {
                        r4 = gVar.f59918k;
                    } else {
                        r4 = th;
                    }
                    T(8, r4);
                    r3 = r4;
                } else {
                    r3 = th;
                }
                if ((j3 & j5) != 0) {
                    if (gVar != null) {
                        r15 = gVar.p;
                    } else {
                        r15 = th;
                    }
                    z16 = z15;
                    R(9, r15);
                    if (r15 != 0) {
                        f3 = r15.b;
                    }
                } else {
                    z16 = z15;
                }
                if ((j3 & j4) == 0) {
                    i5 = iMin;
                    r43 = objA;
                    i4 = i7;
                    z = z14;
                    z6 = z9;
                    z5 = z10;
                    r5 = r3;
                    i3 = i6;
                    z3 = z16;
                    i2 = i8;
                    z2 = z13;
                    obj = obj2;
                    z4 = z11;
                    f2 = f3;
                    z7 = z12;
                    r8 = th;
                } else {
                    if (gVar != null) {
                        r0 = gVar.o;
                    } else {
                        r0 = th;
                    }
                    R(10, r0);
                    if (r0 != 0) {
                        i5 = iMin;
                        r43 = objA;
                        i4 = i7;
                        z6 = z9;
                        z5 = z10;
                        r5 = r3;
                        i3 = i6;
                        z3 = z16;
                        i2 = i8;
                        z2 = z13;
                        obj = obj2;
                        z4 = z11;
                        f2 = f3;
                        z7 = z12;
                        r8 = (Pair) r0.e();
                        z = z14;
                    } else {
                        i5 = iMin;
                        r43 = objA;
                        i4 = i7;
                        z = z14;
                        z6 = z9;
                        z5 = z10;
                        r5 = r3;
                        i3 = i6;
                        z3 = z16;
                        i2 = i8;
                        z2 = z13;
                        obj = obj2;
                        z4 = z11;
                        f2 = f3;
                        z7 = z12;
                        r8 = th;
                    }
                }
            } else {
                z13 = z8;
            }
            if ((j2 & j7) != 0) {
                if (gVar != null) {
                    ObservableInt observableInt3 = gVar.f59919l;
                    r1 = gVar.r;
                    r16 = observableInt3;
                } else {
                    Throwable th5 = th;
                    r16 = th5;
                    r1 = th5;
                }
                j3 = j2;
                R(7, r16);
                R(11, r1);
                if (r16 != 0) {
                    i8 = r16.b;
                } else {
                    i8 = 0;
                }
                if (r1 != 0) {
                    z15 = r1.b;
                } else {
                    z15 = false;
                }
            } else {
                z14 = z14;
                j3 = j2;
                z15 = false;
                i8 = 0;
            }
            if ((j3 & j6) != 0) {
                if (gVar != null) {
                    r4 = gVar.f59918k;
                } else {
                    r4 = th;
                }
                T(8, r4);
                r3 = r4;
            } else {
                r3 = th;
            }
            if ((j3 & j5) != 0) {
                if (gVar != null) {
                    r15 = gVar.p;
                } else {
                    r15 = th;
                }
                z16 = z15;
                R(9, r15);
                if (r15 != 0) {
                    f3 = r15.b;
                }
            } else {
                z16 = z15;
            }
            if ((j3 & j4) == 0) {
                i5 = iMin;
                r43 = objA;
                i4 = i7;
                z = z14;
                z6 = z9;
                z5 = z10;
                r5 = r3;
                i3 = i6;
                z3 = z16;
                i2 = i8;
                z2 = z13;
                obj = obj2;
                z4 = z11;
                f2 = f3;
                z7 = z12;
                r8 = th;
            } else {
                if (gVar != null) {
                    r0 = gVar.o;
                } else {
                    r0 = th;
                }
                R(10, r0);
                if (r0 != 0) {
                    i5 = iMin;
                    r43 = objA;
                    i4 = i7;
                    z6 = z9;
                    z5 = z10;
                    r5 = r3;
                    i3 = i6;
                    z3 = z16;
                    i2 = i8;
                    z2 = z13;
                    obj = obj2;
                    z4 = z11;
                    f2 = f3;
                    z7 = z12;
                    r8 = (Pair) r0.e();
                    z = z14;
                } else {
                    i5 = iMin;
                    r43 = objA;
                    i4 = i7;
                    z = z14;
                    z6 = z9;
                    z5 = z10;
                    r5 = r3;
                    i3 = i6;
                    z3 = z16;
                    i2 = i8;
                    z2 = z13;
                    obj = obj2;
                    z4 = z11;
                    f2 = f3;
                    z7 = z12;
                    r8 = th;
                }
            }
        } else {
            j3 = j2;
            th = null;
            j4 = 13312;
            j5 = 12800;
            j6 = 12544;
            j7 = 14464;
            f2 = 0.0f;
            r5 = 0;
            r8 = 0;
            uVar = null;
            obj = null;
            r43 = 0;
            z = false;
            z2 = false;
            z3 = false;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            z4 = false;
            z5 = false;
            z6 = false;
            i5 = 0;
            z7 = false;
        }
        if ((j3 & j5) != 0) {
            CurvedPlateauView curvedPlateauView = this.w;
            int i10 = in.swiggy.android.mxn.bindingadapters.w.f58362a;
            curvedPlateauView.getClass();
            Object tag = curvedPlateauView.getTag();
            ?? r12 = tag instanceof androidx.dynamicanimation.animation.h ? (androidx.dynamicanimation.animation.h) tag : th;
            if (r12 != 0) {
                boolean z17 = r12.f10506f;
                ?? r19 = r12;
                if (!z17) {
                    r19 = th;
                }
                if (r19 != 0) {
                    r19.c();
                }
            }
            curvedPlateauView.setUpdateXPosition(f2);
        }
        if ((j3 & 12352) != 0) {
            CurvedPlateauView curvedPlateauView2 = this.w;
            int i11 = in.swiggy.android.mxn.bindingadapters.w.f58362a;
            curvedPlateauView2.getClass();
            curvedPlateauView2.setShowPlateau(z);
        }
        if ((j3 & 12289) != 0) {
            CurvedPlateauView curvedPlateauView3 = this.w;
            int i12 = in.swiggy.android.mxn.bindingadapters.w.f58362a;
            curvedPlateauView3.getClass();
            curvedPlateauView3.setShowLines(z2);
        }
        if ((j3 & 12344) != 0) {
            CurvedPlateauView curvedPlateauView4 = this.w;
            Boolean boolValueOf = Boolean.valueOf(z7);
            int i13 = in.swiggy.android.mxn.bindingadapters.w.f58362a;
            curvedPlateauView4.getClass();
            curvedPlateauView4.setIndicatorColor(i3);
            curvedPlateauView4.setPlateauBackgroundColor(i4);
            curvedPlateauView4.setFilled(boolValueOf.equals(Boolean.TRUE));
            curvedPlateauView4.postInvalidateOnAnimation();
        }
        if ((j3 & j4) != 0) {
            final CurvedPlateauView curvedPlateauView5 = this.w;
            int i14 = in.swiggy.android.mxn.bindingadapters.w.f58362a;
            curvedPlateauView5.getClass();
            if (gVar != null && r8 != 0) {
                Object obj3 = r8.f87263a;
                Object obj4 = r8.b;
                Object tag2 = curvedPlateauView5.getTag();
                ?? r7 = tag2 instanceof androidx.dynamicanimation.animation.h ? (androidx.dynamicanimation.animation.h) tag2 : th;
                if (r7 != 0 && r7.f10506f) {
                    r7.c();
                }
                Number number = (Number) obj4;
                androidx.dynamicanimation.animation.i iVar = new androidx.dynamicanimation.animation.i(number.floatValue());
                iVar.a(0.75f);
                iVar.c(200.0f);
                Number number2 = (Number) obj3;
                androidx.dynamicanimation.animation.h hVar = new androidx.dynamicanimation.animation.h(new androidx.dynamicanimation.animation.g(number2.floatValue()));
                hVar.f10512l = iVar;
                curvedPlateauView5.setTag(hVar);
                final float fFloatValue = (number.floatValue() + number2.floatValue()) / 2.0f;
                final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                hVar.a(new androidx.dynamicanimation.animation.f() { // from class: in.swiggy.android.mxn.bindingadapters.g
                    @Override // androidx.dynamicanimation.animation.f
                    public final void a(float f4) {
                        ((CurvedPlateauView) curvedPlateauView5).setUpdateXPosition(f4);
                        in.swiggy.android.apputils.interfaces.f fVar = gVar;
                        fVar.Z(f4);
                        Ref$BooleanRef ref$BooleanRef2 = ref$BooleanRef;
                        if (ref$BooleanRef2.f87424a || Math.abs(f4 - fFloatValue) > 50.0f) {
                            return;
                        }
                        fVar.Q1();
                        ref$BooleanRef2.f87424a = true;
                    }
                });
                in.swiggy.android.mxn.bindingadapters.h hVar2 = new in.swiggy.android.mxn.bindingadapters.h(curvedPlateauView5, r8, gVar, ref$BooleanRef, 0);
                ArrayList arrayList = hVar.f10510j;
                if (!arrayList.contains(hVar2)) {
                    arrayList.add(hVar2);
                }
                hVar.b(number.floatValue());
            }
        }
        if ((j3 & 12288) != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.o0(this.x, obj);
            in.swiggy.android.mvvm.bindingadapters.b.C0(this.x, uVar);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.x, r43, false, false, null, null, 0, 0, null, false, null);
        }
        if ((j3 & j6) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.x, r5);
        }
        if ((j3 & 12294) != 0) {
            in.swiggy.android.mxn.bindingadapters.w.j(this.x, z4, this.y, z5, z6, i5);
        }
        if ((j3 & 12416) != 0) {
            in.swiggy.android.widget.list.expandable.cta.di.a.K(this.x, gVar, i2, false);
        }
        if ((j3 & j7) != 0) {
            in.swiggy.android.widget.list.expandable.cta.di.a.L(this.x, i2, z3);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.A = 8192L;
        }
        C();
    }
}
