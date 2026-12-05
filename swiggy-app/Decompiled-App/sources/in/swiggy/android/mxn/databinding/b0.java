package in.swiggy.android.mxn.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.mxn.GridWidgetOutline;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.widget.commons.grid.GridLayoutOrientation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class b0 extends androidx.databinding.z {
    public static final SparseIntArray E;
    public final GridWidgetOutline A;
    public in.swiggy.android.mxn.grid.nativemxn.v B;
    public y C;
    public long D;
    public final androidx.compose.runtime.internal.b w;
    public final LinearLayout x;
    public final androidx.compose.runtime.internal.b y;
    public final RecyclerView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.lite_list_header_stub, 2);
        sparseIntArray.put(in.swiggy.android.mxn.k.grid_footer_stub, 4);
    }

    public b0(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, E);
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[4]);
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[2]);
        RecyclerView recyclerView = (RecyclerView) objArrX[3];
        GridWidgetOutline gridWidgetOutline = (GridWidgetOutline) objArrX[0];
        super(13, view, gVar);
        this.w = bVar;
        this.x = linearLayout;
        this.y = bVar2;
        this.z = recyclerView;
        this.A = gridWidgetOutline;
        this.D = -1L;
        bVar.f6555e = this;
        linearLayout.setTag(null);
        bVar2.f6555e = this;
        recyclerView.setTag(null);
        gridWidgetOutline.setTag(null);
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
                    this.D |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 4096;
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
        Z((in.swiggy.android.mxn.grid.nativemxn.v) obj);
        return true;
    }

    public final void Z(in.swiggy.android.mxn.grid.nativemxn.v vVar) {
        this.B = vVar;
        synchronized (this) {
            this.D |= 8192;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x01be  */
    /* JADX WARN: Code duplicated, block: B:106:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:109:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:110:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:114:0x01d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x01da  */
    /* JADX WARN: Code duplicated, block: B:117:0x01df  */
    /* JADX WARN: Code duplicated, block: B:120:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:121:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:125:0x01f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:128:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:131:0x0204  */
    /* JADX WARN: Code duplicated, block: B:132:0x020b  */
    /* JADX WARN: Code duplicated, block: B:134:0x0240  */
    /* JADX WARN: Code duplicated, block: B:171:0x0370  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:71:0x016d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x016f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0172  */
    /* JADX WARN: Code duplicated, block: B:75:0x0175 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x0177  */
    /* JADX WARN: Code duplicated, block: B:77:0x017a  */
    /* JADX WARN: Code duplicated, block: B:78:0x017d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0184 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x0186  */
    /* JADX WARN: Code duplicated, block: B:84:0x018d  */
    /* JADX WARN: Code duplicated, block: B:87:0x0194  */
    /* JADX WARN: Code duplicated, block: B:88:0x0197  */
    /* JADX WARN: Code duplicated, block: B:92:0x01a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:95:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:98:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:99:0x01b3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        in.swiggy.android.widget.commons.cardheader.g gVar;
        in.swiggy.android.commonsui.analytics.d dVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        y yVar;
        int i9;
        in.swiggy.android.mxn.f fVar;
        boolean z;
        in.swiggy.android.widget.commons.cardheader.b bVar;
        boolean z2;
        int iF;
        boolean z3;
        boolean z4;
        int i10;
        boolean z5;
        boolean z6;
        int i11;
        boolean z7;
        boolean z8;
        boolean z9;
        ArrayList arrayList;
        int i12;
        boolean z10;
        int iF2;
        boolean z11;
        Collection collection;
        ThemeCategories themeCategories;
        y yVar2;
        int i13;
        int i14;
        int i15;
        in.swiggy.android.widget.commons.cardheader.g gVar2;
        in.swiggy.android.commonsui.analytics.d dVar2;
        int i16;
        int i17;
        boolean z12;
        boolean z13;
        in.swiggy.android.mxn.f fVar2;
        boolean z14;
        int i18;
        in.swiggy.android.widget.commons.cardheader.b bVar2;
        int i19;
        int i20;
        boolean z15;
        int i21;
        int i22;
        boolean z16;
        boolean z17;
        ArrayList arrayList2;
        boolean z18;
        long j6;
        int i23;
        boolean z19;
        boolean z20;
        boolean z21;
        int i24;
        boolean z22;
        boolean z23;
        boolean z24;
        ObservableField observableField;
        Integer num;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        ObservableInt observableInt;
        ObservableBoolean observableBoolean3;
        ObservableBoolean observableBoolean4;
        ObservableInt observableInt2;
        ObservableInt observableInt3;
        ObservableBoolean observableBoolean5;
        ObservableBoolean observableBoolean6;
        in.swiggy.android.widget.commons.cardheader.b bVar3;
        in.swiggy.android.widget.commons.cardheader.c cVar;
        int i25;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.mxn.grid.nativemxn.v vVar = this.B;
        if ((32767 & j2) != 0) {
            if ((j2 & 24576) != 0) {
                if (vVar != null) {
                    i14 = vVar.w2;
                    j3 = 26624;
                    dVar2 = (in.swiggy.android.commonsui.analytics.d) vVar.Y3.getF87262a();
                    i16 = vVar.v2;
                    j4 = 25600;
                    i17 = vVar.x2;
                    z12 = vVar.h2;
                    j5 = 25088;
                    z13 = vVar.f2;
                    fVar2 = vVar.U3;
                    i15 = vVar.y2;
                    z14 = vVar.g2;
                    bVar2 = vVar.F4;
                    gVar2 = vVar.Z1;
                    cVar = vVar.i2;
                    bVar3 = vVar.G4;
                } else {
                    j3 = 26624;
                    j4 = 25600;
                    j5 = 25088;
                    bVar3 = null;
                    bVar2 = null;
                    cVar = null;
                    i14 = 0;
                    i15 = 0;
                    gVar2 = null;
                    dVar2 = null;
                    i16 = 0;
                    i17 = 0;
                    z12 = false;
                    z13 = false;
                    fVar2 = null;
                    z14 = false;
                }
                if (cVar != null) {
                    i25 = cVar.f69540c;
                    i13 = cVar.b;
                } else {
                    i25 = 0;
                    i13 = 0;
                }
                i18 = i25;
                if (bVar3 != null) {
                    yVar2 = this.C;
                    if (yVar2 == null) {
                        yVar2 = new y(1);
                        this.C = yVar2;
                    }
                    yVar2.b = bVar3;
                } else {
                    bVar2 = bVar2;
                    yVar2 = null;
                }
            } else {
                j2 = j2;
                j3 = 26624;
                j4 = 25600;
                j5 = 25088;
                yVar2 = null;
                i13 = 0;
                i14 = 0;
                i15 = 0;
                gVar2 = null;
                dVar2 = null;
                i16 = 0;
                i17 = 0;
                z12 = false;
                z13 = false;
                fVar2 = null;
                z14 = false;
                i18 = 0;
                bVar2 = null;
            }
            if ((j2 & 24577) == 0) {
                i19 = 0;
            } else {
                ObservableInt observableInt4 = vVar != null ? vVar.L : null;
                R(0, observableInt4);
                if (observableInt4 != null) {
                    i19 = observableInt4.b;
                } else {
                    i19 = 0;
                }
            }
            if ((j2 & 24750) != 0) {
                if (vVar != null) {
                    observableInt3 = vVar.M;
                    ObservableBoolean observableBoolean7 = vVar.J;
                    ObservableInt observableInt5 = vVar.m3;
                    ObservableBoolean observableBoolean8 = vVar.Y2;
                    ObservableBoolean observableBoolean9 = vVar.V1;
                    arrayList2 = vVar.I;
                    observableBoolean4 = observableBoolean7;
                    observableInt2 = observableInt5;
                    observableBoolean5 = observableBoolean8;
                    observableBoolean6 = observableBoolean9;
                } else {
                    observableBoolean4 = null;
                    observableInt2 = null;
                    observableInt3 = null;
                    observableBoolean5 = null;
                    observableBoolean6 = null;
                    arrayList2 = null;
                }
                i20 = i15;
                R(1, observableInt3);
                R(2, observableBoolean4);
                R(3, observableInt2);
                R(5, observableBoolean5);
                R(7, observableBoolean6);
                i22 = observableInt3 != null ? observableInt3.b : 0;
                z15 = observableBoolean4 != null ? observableBoolean4.b : false;
                i21 = observableInt2 != null ? observableInt2.b : 0;
                z16 = observableBoolean5 != null ? observableBoolean5.b : false;
                z17 = observableBoolean6 != null ? observableBoolean6.b : false;
            } else {
                i19 = i19;
                yVar2 = yVar2;
                i13 = i13;
                i14 = i14;
                i20 = i15;
                z15 = false;
                i21 = 0;
                i22 = 0;
                z16 = false;
                z17 = false;
                arrayList2 = null;
            }
            if ((j2 & 24640) != 0) {
                ObservableInt observableInt6 = vVar != null ? vVar.d2 : null;
                z18 = z15;
                R(6, observableInt6);
                int i26 = observableInt6 != null ? observableInt6.b : 0;
                j6 = j2 & 24592;
                i23 = i26;
                if (j6 != 0) {
                    if (vVar != null) {
                        z19 = vVar.M2;
                    } else {
                        z19 = false;
                    }
                    if (j6 != 0) {
                        if (z19) {
                            j2 |= 65536;
                        } else {
                            j2 |= 32768;
                        }
                    }
                } else {
                    z19 = false;
                }
                if ((j2 & 24832) != 0) {
                    if (vVar != null) {
                        observableBoolean3 = vVar.i4;
                    } else {
                        observableBoolean3 = null;
                    }
                    z9 = z19;
                    R(8, observableBoolean3);
                    z20 = observableBoolean3 != null ? observableBoolean3.b : false;
                    if ((j2 & j5) != 0) {
                        if (vVar != null) {
                            observableInt = vVar.b4;
                        } else {
                            observableInt = null;
                        }
                        z21 = z20;
                        R(9, observableInt);
                        i24 = observableInt != null ? observableInt.b : 0;
                        if ((j2 & j4) != 0) {
                            if (vVar != null) {
                                observableBoolean2 = vVar.a4;
                            } else {
                                observableBoolean2 = null;
                            }
                            i12 = i24;
                            R(10, observableBoolean2);
                            z22 = observableBoolean2 != null ? observableBoolean2.b : false;
                            if ((j2 & j3) != 0) {
                                if (vVar != null) {
                                    observableBoolean = vVar.c2;
                                } else {
                                    observableBoolean = null;
                                }
                                z23 = z22;
                                R(11, observableBoolean);
                                z24 = observableBoolean != null ? observableBoolean.b : false;
                                if ((j2 & 28672) != 0) {
                                    if (vVar != null) {
                                        observableField = vVar.K2;
                                    } else {
                                        observableField = null;
                                    }
                                    z10 = z24;
                                    R(12, observableField);
                                    if (observableField != null) {
                                        num = (Integer) observableField.e();
                                    } else {
                                        num = null;
                                    }
                                    ArrayList arrayList3 = arrayList2;
                                    z6 = z17;
                                    i4 = i23;
                                    z8 = z21;
                                    arrayList = arrayList3;
                                    i5 = i17;
                                    yVar = yVar2;
                                    z4 = z13;
                                    fVar = fVar2;
                                    z = z12;
                                    i9 = i18;
                                    z2 = z16;
                                    i3 = i19;
                                    z3 = z14;
                                    bVar = bVar2;
                                    iF = androidx.databinding.z.F(num);
                                    gVar = gVar2;
                                    i6 = i13;
                                    i10 = i22;
                                    i2 = i20;
                                    i11 = i21;
                                    dVar = dVar2;
                                    i7 = i16;
                                    i8 = i14;
                                    z5 = z18;
                                    z7 = z23;
                                } else {
                                    z10 = z24;
                                    ArrayList arrayList4 = arrayList2;
                                    z6 = z17;
                                    i4 = i23;
                                    z8 = z21;
                                    arrayList = arrayList4;
                                    gVar = gVar2;
                                    i5 = i17;
                                    yVar = yVar2;
                                    i6 = i13;
                                    i10 = i22;
                                    z4 = z13;
                                    fVar = fVar2;
                                    i2 = i20;
                                    i11 = i21;
                                    dVar = dVar2;
                                    i7 = i16;
                                    z = z12;
                                    i9 = i18;
                                    i8 = i14;
                                    z5 = z18;
                                    z7 = z23;
                                    z2 = z16;
                                    i3 = i19;
                                    z3 = z14;
                                    bVar = bVar2;
                                    iF = 0;
                                }
                            } else {
                                z23 = z22;
                            }
                            if ((j2 & 28672) != 0) {
                                if (vVar != null) {
                                    observableField = vVar.K2;
                                } else {
                                    observableField = null;
                                }
                                z10 = z24;
                                R(12, observableField);
                                if (observableField != null) {
                                    num = (Integer) observableField.e();
                                } else {
                                    num = null;
                                }
                                ArrayList arrayList5 = arrayList2;
                                z6 = z17;
                                i4 = i23;
                                z8 = z21;
                                arrayList = arrayList5;
                                i5 = i17;
                                yVar = yVar2;
                                z4 = z13;
                                fVar = fVar2;
                                z = z12;
                                i9 = i18;
                                z2 = z16;
                                i3 = i19;
                                z3 = z14;
                                bVar = bVar2;
                                iF = androidx.databinding.z.F(num);
                                gVar = gVar2;
                                i6 = i13;
                                i10 = i22;
                                i2 = i20;
                                i11 = i21;
                                dVar = dVar2;
                                i7 = i16;
                                i8 = i14;
                                z5 = z18;
                                z7 = z23;
                            } else {
                                z10 = z24;
                                ArrayList arrayList6 = arrayList2;
                                z6 = z17;
                                i4 = i23;
                                z8 = z21;
                                arrayList = arrayList6;
                                gVar = gVar2;
                                i5 = i17;
                                yVar = yVar2;
                                i6 = i13;
                                i10 = i22;
                                z4 = z13;
                                fVar = fVar2;
                                i2 = i20;
                                i11 = i21;
                                dVar = dVar2;
                                i7 = i16;
                                z = z12;
                                i9 = i18;
                                i8 = i14;
                                z5 = z18;
                                z7 = z23;
                                z2 = z16;
                                i3 = i19;
                                z3 = z14;
                                bVar = bVar2;
                                iF = 0;
                            }
                        } else {
                            i12 = i24;
                        }
                        if ((j2 & j3) != 0) {
                            if (vVar != null) {
                                observableBoolean = vVar.c2;
                            } else {
                                observableBoolean = null;
                            }
                            z23 = z22;
                            R(11, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j2 & 28672) != 0) {
                                if (vVar != null) {
                                    observableField = vVar.K2;
                                } else {
                                    observableField = null;
                                }
                                z10 = z24;
                                R(12, observableField);
                                if (observableField != null) {
                                    num = (Integer) observableField.e();
                                } else {
                                    num = null;
                                }
                                ArrayList arrayList7 = arrayList2;
                                z6 = z17;
                                i4 = i23;
                                z8 = z21;
                                arrayList = arrayList7;
                                i5 = i17;
                                yVar = yVar2;
                                z4 = z13;
                                fVar = fVar2;
                                z = z12;
                                i9 = i18;
                                z2 = z16;
                                i3 = i19;
                                z3 = z14;
                                bVar = bVar2;
                                iF = androidx.databinding.z.F(num);
                                gVar = gVar2;
                                i6 = i13;
                                i10 = i22;
                                i2 = i20;
                                i11 = i21;
                                dVar = dVar2;
                                i7 = i16;
                                i8 = i14;
                                z5 = z18;
                                z7 = z23;
                            } else {
                                z10 = z24;
                                ArrayList arrayList8 = arrayList2;
                                z6 = z17;
                                i4 = i23;
                                z8 = z21;
                                arrayList = arrayList8;
                                gVar = gVar2;
                                i5 = i17;
                                yVar = yVar2;
                                i6 = i13;
                                i10 = i22;
                                z4 = z13;
                                fVar = fVar2;
                                i2 = i20;
                                i11 = i21;
                                dVar = dVar2;
                                i7 = i16;
                                z = z12;
                                i9 = i18;
                                i8 = i14;
                                z5 = z18;
                                z7 = z23;
                                z2 = z16;
                                i3 = i19;
                                z3 = z14;
                                bVar = bVar2;
                                iF = 0;
                            }
                        } else {
                            z23 = z22;
                        }
                        if ((j2 & 28672) != 0) {
                            if (vVar != null) {
                                observableField = vVar.K2;
                            } else {
                                observableField = null;
                            }
                            z10 = z24;
                            R(12, observableField);
                            if (observableField != null) {
                                num = (Integer) observableField.e();
                            } else {
                                num = null;
                            }
                            ArrayList arrayList9 = arrayList2;
                            z6 = z17;
                            i4 = i23;
                            z8 = z21;
                            arrayList = arrayList9;
                            i5 = i17;
                            yVar = yVar2;
                            z4 = z13;
                            fVar = fVar2;
                            z = z12;
                            i9 = i18;
                            z2 = z16;
                            i3 = i19;
                            z3 = z14;
                            bVar = bVar2;
                            iF = androidx.databinding.z.F(num);
                            gVar = gVar2;
                            i6 = i13;
                            i10 = i22;
                            i2 = i20;
                            i11 = i21;
                            dVar = dVar2;
                            i7 = i16;
                            i8 = i14;
                            z5 = z18;
                            z7 = z23;
                        } else {
                            z10 = z24;
                            ArrayList arrayList10 = arrayList2;
                            z6 = z17;
                            i4 = i23;
                            z8 = z21;
                            arrayList = arrayList10;
                            gVar = gVar2;
                            i5 = i17;
                            yVar = yVar2;
                            i6 = i13;
                            i10 = i22;
                            z4 = z13;
                            fVar = fVar2;
                            i2 = i20;
                            i11 = i21;
                            dVar = dVar2;
                            i7 = i16;
                            z = z12;
                            i9 = i18;
                            i8 = i14;
                            z5 = z18;
                            z7 = z23;
                            z2 = z16;
                            i3 = i19;
                            z3 = z14;
                            bVar = bVar2;
                            iF = 0;
                        }
                    } else {
                        z21 = z20;
                    }
                    if ((j2 & j4) != 0) {
                        if (vVar != null) {
                            observableBoolean2 = vVar.a4;
                        } else {
                            observableBoolean2 = null;
                        }
                        i12 = i24;
                        R(10, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j2 & j3) != 0) {
                            if (vVar != null) {
                                observableBoolean = vVar.c2;
                            } else {
                                observableBoolean = null;
                            }
                            z23 = z22;
                            R(11, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j2 & 28672) != 0) {
                                if (vVar != null) {
                                    observableField = vVar.K2;
                                } else {
                                    observableField = null;
                                }
                                z10 = z24;
                                R(12, observableField);
                                if (observableField != null) {
                                    num = (Integer) observableField.e();
                                } else {
                                    num = null;
                                }
                                ArrayList arrayList11 = arrayList2;
                                z6 = z17;
                                i4 = i23;
                                z8 = z21;
                                arrayList = arrayList11;
                                i5 = i17;
                                yVar = yVar2;
                                z4 = z13;
                                fVar = fVar2;
                                z = z12;
                                i9 = i18;
                                z2 = z16;
                                i3 = i19;
                                z3 = z14;
                                bVar = bVar2;
                                iF = androidx.databinding.z.F(num);
                                gVar = gVar2;
                                i6 = i13;
                                i10 = i22;
                                i2 = i20;
                                i11 = i21;
                                dVar = dVar2;
                                i7 = i16;
                                i8 = i14;
                                z5 = z18;
                                z7 = z23;
                            } else {
                                z10 = z24;
                                ArrayList arrayList12 = arrayList2;
                                z6 = z17;
                                i4 = i23;
                                z8 = z21;
                                arrayList = arrayList12;
                                gVar = gVar2;
                                i5 = i17;
                                yVar = yVar2;
                                i6 = i13;
                                i10 = i22;
                                z4 = z13;
                                fVar = fVar2;
                                i2 = i20;
                                i11 = i21;
                                dVar = dVar2;
                                i7 = i16;
                                z = z12;
                                i9 = i18;
                                i8 = i14;
                                z5 = z18;
                                z7 = z23;
                                z2 = z16;
                                i3 = i19;
                                z3 = z14;
                                bVar = bVar2;
                                iF = 0;
                            }
                        } else {
                            z23 = z22;
                        }
                        if ((j2 & 28672) != 0) {
                            if (vVar != null) {
                                observableField = vVar.K2;
                            } else {
                                observableField = null;
                            }
                            z10 = z24;
                            R(12, observableField);
                            if (observableField != null) {
                                num = (Integer) observableField.e();
                            } else {
                                num = null;
                            }
                            ArrayList arrayList13 = arrayList2;
                            z6 = z17;
                            i4 = i23;
                            z8 = z21;
                            arrayList = arrayList13;
                            i5 = i17;
                            yVar = yVar2;
                            z4 = z13;
                            fVar = fVar2;
                            z = z12;
                            i9 = i18;
                            z2 = z16;
                            i3 = i19;
                            z3 = z14;
                            bVar = bVar2;
                            iF = androidx.databinding.z.F(num);
                            gVar = gVar2;
                            i6 = i13;
                            i10 = i22;
                            i2 = i20;
                            i11 = i21;
                            dVar = dVar2;
                            i7 = i16;
                            i8 = i14;
                            z5 = z18;
                            z7 = z23;
                        } else {
                            z10 = z24;
                            ArrayList arrayList14 = arrayList2;
                            z6 = z17;
                            i4 = i23;
                            z8 = z21;
                            arrayList = arrayList14;
                            gVar = gVar2;
                            i5 = i17;
                            yVar = yVar2;
                            i6 = i13;
                            i10 = i22;
                            z4 = z13;
                            fVar = fVar2;
                            i2 = i20;
                            i11 = i21;
                            dVar = dVar2;
                            i7 = i16;
                            z = z12;
                            i9 = i18;
                            i8 = i14;
                            z5 = z18;
                            z7 = z23;
                            z2 = z16;
                            i3 = i19;
                            z3 = z14;
                            bVar = bVar2;
                            iF = 0;
                        }
                    } else {
                        i12 = i24;
                    }
                    if ((j2 & j3) != 0) {
                        if (vVar != null) {
                            observableBoolean = vVar.c2;
                        } else {
                            observableBoolean = null;
                        }
                        z23 = z22;
                        R(11, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j2 & 28672) != 0) {
                            if (vVar != null) {
                                observableField = vVar.K2;
                            } else {
                                observableField = null;
                            }
                            z10 = z24;
                            R(12, observableField);
                            if (observableField != null) {
                                num = (Integer) observableField.e();
                            } else {
                                num = null;
                            }
                            ArrayList arrayList15 = arrayList2;
                            z6 = z17;
                            i4 = i23;
                            z8 = z21;
                            arrayList = arrayList15;
                            i5 = i17;
                            yVar = yVar2;
                            z4 = z13;
                            fVar = fVar2;
                            z = z12;
                            i9 = i18;
                            z2 = z16;
                            i3 = i19;
                            z3 = z14;
                            bVar = bVar2;
                            iF = androidx.databinding.z.F(num);
                            gVar = gVar2;
                            i6 = i13;
                            i10 = i22;
                            i2 = i20;
                            i11 = i21;
                            dVar = dVar2;
                            i7 = i16;
                            i8 = i14;
                            z5 = z18;
                            z7 = z23;
                        } else {
                            z10 = z24;
                            ArrayList arrayList16 = arrayList2;
                            z6 = z17;
                            i4 = i23;
                            z8 = z21;
                            arrayList = arrayList16;
                            gVar = gVar2;
                            i5 = i17;
                            yVar = yVar2;
                            i6 = i13;
                            i10 = i22;
                            z4 = z13;
                            fVar = fVar2;
                            i2 = i20;
                            i11 = i21;
                            dVar = dVar2;
                            i7 = i16;
                            z = z12;
                            i9 = i18;
                            i8 = i14;
                            z5 = z18;
                            z7 = z23;
                            z2 = z16;
                            i3 = i19;
                            z3 = z14;
                            bVar = bVar2;
                            iF = 0;
                        }
                    } else {
                        z23 = z22;
                    }
                    if ((j2 & 28672) != 0) {
                        if (vVar != null) {
                            observableField = vVar.K2;
                        } else {
                            observableField = null;
                        }
                        z10 = z24;
                        R(12, observableField);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        ArrayList arrayList17 = arrayList2;
                        z6 = z17;
                        i4 = i23;
                        z8 = z21;
                        arrayList = arrayList17;
                        i5 = i17;
                        yVar = yVar2;
                        z4 = z13;
                        fVar = fVar2;
                        z = z12;
                        i9 = i18;
                        z2 = z16;
                        i3 = i19;
                        z3 = z14;
                        bVar = bVar2;
                        iF = androidx.databinding.z.F(num);
                        gVar = gVar2;
                        i6 = i13;
                        i10 = i22;
                        i2 = i20;
                        i11 = i21;
                        dVar = dVar2;
                        i7 = i16;
                        i8 = i14;
                        z5 = z18;
                        z7 = z23;
                    } else {
                        z10 = z24;
                        ArrayList arrayList18 = arrayList2;
                        z6 = z17;
                        i4 = i23;
                        z8 = z21;
                        arrayList = arrayList18;
                        gVar = gVar2;
                        i5 = i17;
                        yVar = yVar2;
                        i6 = i13;
                        i10 = i22;
                        z4 = z13;
                        fVar = fVar2;
                        i2 = i20;
                        i11 = i21;
                        dVar = dVar2;
                        i7 = i16;
                        z = z12;
                        i9 = i18;
                        i8 = i14;
                        z5 = z18;
                        z7 = z23;
                        z2 = z16;
                        i3 = i19;
                        z3 = z14;
                        bVar = bVar2;
                        iF = 0;
                    }
                } else {
                    z9 = z19;
                }
                if ((j2 & j5) != 0) {
                    if (vVar != null) {
                        observableInt = vVar.b4;
                    } else {
                        observableInt = null;
                    }
                    z21 = z20;
                    R(9, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j2 & j4) != 0) {
                        if (vVar != null) {
                            observableBoolean2 = vVar.a4;
                        } else {
                            observableBoolean2 = null;
                        }
                        i12 = i24;
                        R(10, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j2 & j3) != 0) {
                            if (vVar != null) {
                                observableBoolean = vVar.c2;
                            } else {
                                observableBoolean = null;
                            }
                            z23 = z22;
                            R(11, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j2 & 28672) != 0) {
                                if (vVar != null) {
                                    observableField = vVar.K2;
                                } else {
                                    observableField = null;
                                }
                                z10 = z24;
                                R(12, observableField);
                                if (observableField != null) {
                                    num = (Integer) observableField.e();
                                } else {
                                    num = null;
                                }
                                ArrayList arrayList19 = arrayList2;
                                z6 = z17;
                                i4 = i23;
                                z8 = z21;
                                arrayList = arrayList19;
                                i5 = i17;
                                yVar = yVar2;
                                z4 = z13;
                                fVar = fVar2;
                                z = z12;
                                i9 = i18;
                                z2 = z16;
                                i3 = i19;
                                z3 = z14;
                                bVar = bVar2;
                                iF = androidx.databinding.z.F(num);
                                gVar = gVar2;
                                i6 = i13;
                                i10 = i22;
                                i2 = i20;
                                i11 = i21;
                                dVar = dVar2;
                                i7 = i16;
                                i8 = i14;
                                z5 = z18;
                                z7 = z23;
                            } else {
                                z10 = z24;
                                ArrayList arrayList110 = arrayList2;
                                z6 = z17;
                                i4 = i23;
                                z8 = z21;
                                arrayList = arrayList110;
                                gVar = gVar2;
                                i5 = i17;
                                yVar = yVar2;
                                i6 = i13;
                                i10 = i22;
                                z4 = z13;
                                fVar = fVar2;
                                i2 = i20;
                                i11 = i21;
                                dVar = dVar2;
                                i7 = i16;
                                z = z12;
                                i9 = i18;
                                i8 = i14;
                                z5 = z18;
                                z7 = z23;
                                z2 = z16;
                                i3 = i19;
                                z3 = z14;
                                bVar = bVar2;
                                iF = 0;
                            }
                        } else {
                            z23 = z22;
                        }
                        if ((j2 & 28672) != 0) {
                            if (vVar != null) {
                                observableField = vVar.K2;
                            } else {
                                observableField = null;
                            }
                            z10 = z24;
                            R(12, observableField);
                            if (observableField != null) {
                                num = (Integer) observableField.e();
                            } else {
                                num = null;
                            }
                            ArrayList arrayList111 = arrayList2;
                            z6 = z17;
                            i4 = i23;
                            z8 = z21;
                            arrayList = arrayList111;
                            i5 = i17;
                            yVar = yVar2;
                            z4 = z13;
                            fVar = fVar2;
                            z = z12;
                            i9 = i18;
                            z2 = z16;
                            i3 = i19;
                            z3 = z14;
                            bVar = bVar2;
                            iF = androidx.databinding.z.F(num);
                            gVar = gVar2;
                            i6 = i13;
                            i10 = i22;
                            i2 = i20;
                            i11 = i21;
                            dVar = dVar2;
                            i7 = i16;
                            i8 = i14;
                            z5 = z18;
                            z7 = z23;
                        } else {
                            z10 = z24;
                            ArrayList arrayList112 = arrayList2;
                            z6 = z17;
                            i4 = i23;
                            z8 = z21;
                            arrayList = arrayList112;
                            gVar = gVar2;
                            i5 = i17;
                            yVar = yVar2;
                            i6 = i13;
                            i10 = i22;
                            z4 = z13;
                            fVar = fVar2;
                            i2 = i20;
                            i11 = i21;
                            dVar = dVar2;
                            i7 = i16;
                            z = z12;
                            i9 = i18;
                            i8 = i14;
                            z5 = z18;
                            z7 = z23;
                            z2 = z16;
                            i3 = i19;
                            z3 = z14;
                            bVar = bVar2;
                            iF = 0;
                        }
                    } else {
                        i12 = i24;
                    }
                    if ((j2 & j3) != 0) {
                        if (vVar != null) {
                            observableBoolean = vVar.c2;
                        } else {
                            observableBoolean = null;
                        }
                        z23 = z22;
                        R(11, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j2 & 28672) != 0) {
                            if (vVar != null) {
                                observableField = vVar.K2;
                            } else {
                                observableField = null;
                            }
                            z10 = z24;
                            R(12, observableField);
                            if (observableField != null) {
                                num = (Integer) observableField.e();
                            } else {
                                num = null;
                            }
                            ArrayList arrayList113 = arrayList2;
                            z6 = z17;
                            i4 = i23;
                            z8 = z21;
                            arrayList = arrayList113;
                            i5 = i17;
                            yVar = yVar2;
                            z4 = z13;
                            fVar = fVar2;
                            z = z12;
                            i9 = i18;
                            z2 = z16;
                            i3 = i19;
                            z3 = z14;
                            bVar = bVar2;
                            iF = androidx.databinding.z.F(num);
                            gVar = gVar2;
                            i6 = i13;
                            i10 = i22;
                            i2 = i20;
                            i11 = i21;
                            dVar = dVar2;
                            i7 = i16;
                            i8 = i14;
                            z5 = z18;
                            z7 = z23;
                        } else {
                            z10 = z24;
                            ArrayList arrayList114 = arrayList2;
                            z6 = z17;
                            i4 = i23;
                            z8 = z21;
                            arrayList = arrayList114;
                            gVar = gVar2;
                            i5 = i17;
                            yVar = yVar2;
                            i6 = i13;
                            i10 = i22;
                            z4 = z13;
                            fVar = fVar2;
                            i2 = i20;
                            i11 = i21;
                            dVar = dVar2;
                            i7 = i16;
                            z = z12;
                            i9 = i18;
                            i8 = i14;
                            z5 = z18;
                            z7 = z23;
                            z2 = z16;
                            i3 = i19;
                            z3 = z14;
                            bVar = bVar2;
                            iF = 0;
                        }
                    } else {
                        z23 = z22;
                    }
                    if ((j2 & 28672) != 0) {
                        if (vVar != null) {
                            observableField = vVar.K2;
                        } else {
                            observableField = null;
                        }
                        z10 = z24;
                        R(12, observableField);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        ArrayList arrayList115 = arrayList2;
                        z6 = z17;
                        i4 = i23;
                        z8 = z21;
                        arrayList = arrayList115;
                        i5 = i17;
                        yVar = yVar2;
                        z4 = z13;
                        fVar = fVar2;
                        z = z12;
                        i9 = i18;
                        z2 = z16;
                        i3 = i19;
                        z3 = z14;
                        bVar = bVar2;
                        iF = androidx.databinding.z.F(num);
                        gVar = gVar2;
                        i6 = i13;
                        i10 = i22;
                        i2 = i20;
                        i11 = i21;
                        dVar = dVar2;
                        i7 = i16;
                        i8 = i14;
                        z5 = z18;
                        z7 = z23;
                    } else {
                        z10 = z24;
                        ArrayList arrayList116 = arrayList2;
                        z6 = z17;
                        i4 = i23;
                        z8 = z21;
                        arrayList = arrayList116;
                        gVar = gVar2;
                        i5 = i17;
                        yVar = yVar2;
                        i6 = i13;
                        i10 = i22;
                        z4 = z13;
                        fVar = fVar2;
                        i2 = i20;
                        i11 = i21;
                        dVar = dVar2;
                        i7 = i16;
                        z = z12;
                        i9 = i18;
                        i8 = i14;
                        z5 = z18;
                        z7 = z23;
                        z2 = z16;
                        i3 = i19;
                        z3 = z14;
                        bVar = bVar2;
                        iF = 0;
                    }
                } else {
                    z21 = z20;
                }
                if ((j2 & j4) != 0) {
                    if (vVar != null) {
                        observableBoolean2 = vVar.a4;
                    } else {
                        observableBoolean2 = null;
                    }
                    i12 = i24;
                    R(10, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j2 & j3) != 0) {
                        if (vVar != null) {
                            observableBoolean = vVar.c2;
                        } else {
                            observableBoolean = null;
                        }
                        z23 = z22;
                        R(11, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j2 & 28672) != 0) {
                            if (vVar != null) {
                                observableField = vVar.K2;
                            } else {
                                observableField = null;
                            }
                            z10 = z24;
                            R(12, observableField);
                            if (observableField != null) {
                                num = (Integer) observableField.e();
                            } else {
                                num = null;
                            }
                            ArrayList arrayList117 = arrayList2;
                            z6 = z17;
                            i4 = i23;
                            z8 = z21;
                            arrayList = arrayList117;
                            i5 = i17;
                            yVar = yVar2;
                            z4 = z13;
                            fVar = fVar2;
                            z = z12;
                            i9 = i18;
                            z2 = z16;
                            i3 = i19;
                            z3 = z14;
                            bVar = bVar2;
                            iF = androidx.databinding.z.F(num);
                            gVar = gVar2;
                            i6 = i13;
                            i10 = i22;
                            i2 = i20;
                            i11 = i21;
                            dVar = dVar2;
                            i7 = i16;
                            i8 = i14;
                            z5 = z18;
                            z7 = z23;
                        } else {
                            z10 = z24;
                            ArrayList arrayList118 = arrayList2;
                            z6 = z17;
                            i4 = i23;
                            z8 = z21;
                            arrayList = arrayList118;
                            gVar = gVar2;
                            i5 = i17;
                            yVar = yVar2;
                            i6 = i13;
                            i10 = i22;
                            z4 = z13;
                            fVar = fVar2;
                            i2 = i20;
                            i11 = i21;
                            dVar = dVar2;
                            i7 = i16;
                            z = z12;
                            i9 = i18;
                            i8 = i14;
                            z5 = z18;
                            z7 = z23;
                            z2 = z16;
                            i3 = i19;
                            z3 = z14;
                            bVar = bVar2;
                            iF = 0;
                        }
                    } else {
                        z23 = z22;
                    }
                    if ((j2 & 28672) != 0) {
                        if (vVar != null) {
                            observableField = vVar.K2;
                        } else {
                            observableField = null;
                        }
                        z10 = z24;
                        R(12, observableField);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        ArrayList arrayList119 = arrayList2;
                        z6 = z17;
                        i4 = i23;
                        z8 = z21;
                        arrayList = arrayList119;
                        i5 = i17;
                        yVar = yVar2;
                        z4 = z13;
                        fVar = fVar2;
                        z = z12;
                        i9 = i18;
                        z2 = z16;
                        i3 = i19;
                        z3 = z14;
                        bVar = bVar2;
                        iF = androidx.databinding.z.F(num);
                        gVar = gVar2;
                        i6 = i13;
                        i10 = i22;
                        i2 = i20;
                        i11 = i21;
                        dVar = dVar2;
                        i7 = i16;
                        i8 = i14;
                        z5 = z18;
                        z7 = z23;
                    } else {
                        z10 = z24;
                        ArrayList arrayList1110 = arrayList2;
                        z6 = z17;
                        i4 = i23;
                        z8 = z21;
                        arrayList = arrayList1110;
                        gVar = gVar2;
                        i5 = i17;
                        yVar = yVar2;
                        i6 = i13;
                        i10 = i22;
                        z4 = z13;
                        fVar = fVar2;
                        i2 = i20;
                        i11 = i21;
                        dVar = dVar2;
                        i7 = i16;
                        z = z12;
                        i9 = i18;
                        i8 = i14;
                        z5 = z18;
                        z7 = z23;
                        z2 = z16;
                        i3 = i19;
                        z3 = z14;
                        bVar = bVar2;
                        iF = 0;
                    }
                } else {
                    i12 = i24;
                }
                if ((j2 & j3) != 0) {
                    if (vVar != null) {
                        observableBoolean = vVar.c2;
                    } else {
                        observableBoolean = null;
                    }
                    z23 = z22;
                    R(11, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j2 & 28672) != 0) {
                        if (vVar != null) {
                            observableField = vVar.K2;
                        } else {
                            observableField = null;
                        }
                        z10 = z24;
                        R(12, observableField);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        ArrayList arrayList1111 = arrayList2;
                        z6 = z17;
                        i4 = i23;
                        z8 = z21;
                        arrayList = arrayList1111;
                        i5 = i17;
                        yVar = yVar2;
                        z4 = z13;
                        fVar = fVar2;
                        z = z12;
                        i9 = i18;
                        z2 = z16;
                        i3 = i19;
                        z3 = z14;
                        bVar = bVar2;
                        iF = androidx.databinding.z.F(num);
                        gVar = gVar2;
                        i6 = i13;
                        i10 = i22;
                        i2 = i20;
                        i11 = i21;
                        dVar = dVar2;
                        i7 = i16;
                        i8 = i14;
                        z5 = z18;
                        z7 = z23;
                    } else {
                        z10 = z24;
                        ArrayList arrayList1112 = arrayList2;
                        z6 = z17;
                        i4 = i23;
                        z8 = z21;
                        arrayList = arrayList1112;
                        gVar = gVar2;
                        i5 = i17;
                        yVar = yVar2;
                        i6 = i13;
                        i10 = i22;
                        z4 = z13;
                        fVar = fVar2;
                        i2 = i20;
                        i11 = i21;
                        dVar = dVar2;
                        i7 = i16;
                        z = z12;
                        i9 = i18;
                        i8 = i14;
                        z5 = z18;
                        z7 = z23;
                        z2 = z16;
                        i3 = i19;
                        z3 = z14;
                        bVar = bVar2;
                        iF = 0;
                    }
                } else {
                    z23 = z22;
                }
                if ((j2 & 28672) != 0) {
                    if (vVar != null) {
                        observableField = vVar.K2;
                    } else {
                        observableField = null;
                    }
                    z10 = z24;
                    R(12, observableField);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    ArrayList arrayList1113 = arrayList2;
                    z6 = z17;
                    i4 = i23;
                    z8 = z21;
                    arrayList = arrayList1113;
                    i5 = i17;
                    yVar = yVar2;
                    z4 = z13;
                    fVar = fVar2;
                    z = z12;
                    i9 = i18;
                    z2 = z16;
                    i3 = i19;
                    z3 = z14;
                    bVar = bVar2;
                    iF = androidx.databinding.z.F(num);
                    gVar = gVar2;
                    i6 = i13;
                    i10 = i22;
                    i2 = i20;
                    i11 = i21;
                    dVar = dVar2;
                    i7 = i16;
                    i8 = i14;
                    z5 = z18;
                    z7 = z23;
                } else {
                    z10 = z24;
                    ArrayList arrayList1114 = arrayList2;
                    z6 = z17;
                    i4 = i23;
                    z8 = z21;
                    arrayList = arrayList1114;
                    gVar = gVar2;
                    i5 = i17;
                    yVar = yVar2;
                    i6 = i13;
                    i10 = i22;
                    z4 = z13;
                    fVar = fVar2;
                    i2 = i20;
                    i11 = i21;
                    dVar = dVar2;
                    i7 = i16;
                    z = z12;
                    i9 = i18;
                    i8 = i14;
                    z5 = z18;
                    z7 = z23;
                    z2 = z16;
                    i3 = i19;
                    z3 = z14;
                    bVar = bVar2;
                    iF = 0;
                }
            } else {
                z18 = z15;
            }
            j6 = j2 & 24592;
            i23 = i26;
            if (j6 != 0) {
                if (vVar != null) {
                    z19 = vVar.M2;
                } else {
                    z19 = false;
                }
                if (j6 != 0) {
                    if (z19) {
                        j2 |= 65536;
                    } else {
                        j2 |= 32768;
                    }
                }
            } else {
                z19 = false;
            }
            if ((j2 & 24832) != 0) {
                if (vVar != null) {
                    observableBoolean3 = vVar.i4;
                } else {
                    observableBoolean3 = null;
                }
                z9 = z19;
                R(8, observableBoolean3);
                if (observableBoolean3 != null) {
                }
                if ((j2 & j5) != 0) {
                    if (vVar != null) {
                        observableInt = vVar.b4;
                    } else {
                        observableInt = null;
                    }
                    z21 = z20;
                    R(9, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j2 & j4) != 0) {
                        if (vVar != null) {
                            observableBoolean2 = vVar.a4;
                        } else {
                            observableBoolean2 = null;
                        }
                        i12 = i24;
                        R(10, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j2 & j3) != 0) {
                            if (vVar != null) {
                                observableBoolean = vVar.c2;
                            } else {
                                observableBoolean = null;
                            }
                            z23 = z22;
                            R(11, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j2 & 28672) != 0) {
                                if (vVar != null) {
                                    observableField = vVar.K2;
                                } else {
                                    observableField = null;
                                }
                                z10 = z24;
                                R(12, observableField);
                                if (observableField != null) {
                                    num = (Integer) observableField.e();
                                } else {
                                    num = null;
                                }
                                ArrayList arrayList1115 = arrayList2;
                                z6 = z17;
                                i4 = i23;
                                z8 = z21;
                                arrayList = arrayList1115;
                                i5 = i17;
                                yVar = yVar2;
                                z4 = z13;
                                fVar = fVar2;
                                z = z12;
                                i9 = i18;
                                z2 = z16;
                                i3 = i19;
                                z3 = z14;
                                bVar = bVar2;
                                iF = androidx.databinding.z.F(num);
                                gVar = gVar2;
                                i6 = i13;
                                i10 = i22;
                                i2 = i20;
                                i11 = i21;
                                dVar = dVar2;
                                i7 = i16;
                                i8 = i14;
                                z5 = z18;
                                z7 = z23;
                            } else {
                                z10 = z24;
                                ArrayList arrayList1116 = arrayList2;
                                z6 = z17;
                                i4 = i23;
                                z8 = z21;
                                arrayList = arrayList1116;
                                gVar = gVar2;
                                i5 = i17;
                                yVar = yVar2;
                                i6 = i13;
                                i10 = i22;
                                z4 = z13;
                                fVar = fVar2;
                                i2 = i20;
                                i11 = i21;
                                dVar = dVar2;
                                i7 = i16;
                                z = z12;
                                i9 = i18;
                                i8 = i14;
                                z5 = z18;
                                z7 = z23;
                                z2 = z16;
                                i3 = i19;
                                z3 = z14;
                                bVar = bVar2;
                                iF = 0;
                            }
                        } else {
                            z23 = z22;
                        }
                        if ((j2 & 28672) != 0) {
                            if (vVar != null) {
                                observableField = vVar.K2;
                            } else {
                                observableField = null;
                            }
                            z10 = z24;
                            R(12, observableField);
                            if (observableField != null) {
                                num = (Integer) observableField.e();
                            } else {
                                num = null;
                            }
                            ArrayList arrayList1117 = arrayList2;
                            z6 = z17;
                            i4 = i23;
                            z8 = z21;
                            arrayList = arrayList1117;
                            i5 = i17;
                            yVar = yVar2;
                            z4 = z13;
                            fVar = fVar2;
                            z = z12;
                            i9 = i18;
                            z2 = z16;
                            i3 = i19;
                            z3 = z14;
                            bVar = bVar2;
                            iF = androidx.databinding.z.F(num);
                            gVar = gVar2;
                            i6 = i13;
                            i10 = i22;
                            i2 = i20;
                            i11 = i21;
                            dVar = dVar2;
                            i7 = i16;
                            i8 = i14;
                            z5 = z18;
                            z7 = z23;
                        } else {
                            z10 = z24;
                            ArrayList arrayList1118 = arrayList2;
                            z6 = z17;
                            i4 = i23;
                            z8 = z21;
                            arrayList = arrayList1118;
                            gVar = gVar2;
                            i5 = i17;
                            yVar = yVar2;
                            i6 = i13;
                            i10 = i22;
                            z4 = z13;
                            fVar = fVar2;
                            i2 = i20;
                            i11 = i21;
                            dVar = dVar2;
                            i7 = i16;
                            z = z12;
                            i9 = i18;
                            i8 = i14;
                            z5 = z18;
                            z7 = z23;
                            z2 = z16;
                            i3 = i19;
                            z3 = z14;
                            bVar = bVar2;
                            iF = 0;
                        }
                    } else {
                        i12 = i24;
                    }
                    if ((j2 & j3) != 0) {
                        if (vVar != null) {
                            observableBoolean = vVar.c2;
                        } else {
                            observableBoolean = null;
                        }
                        z23 = z22;
                        R(11, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j2 & 28672) != 0) {
                            if (vVar != null) {
                                observableField = vVar.K2;
                            } else {
                                observableField = null;
                            }
                            z10 = z24;
                            R(12, observableField);
                            if (observableField != null) {
                                num = (Integer) observableField.e();
                            } else {
                                num = null;
                            }
                            ArrayList arrayList1119 = arrayList2;
                            z6 = z17;
                            i4 = i23;
                            z8 = z21;
                            arrayList = arrayList1119;
                            i5 = i17;
                            yVar = yVar2;
                            z4 = z13;
                            fVar = fVar2;
                            z = z12;
                            i9 = i18;
                            z2 = z16;
                            i3 = i19;
                            z3 = z14;
                            bVar = bVar2;
                            iF = androidx.databinding.z.F(num);
                            gVar = gVar2;
                            i6 = i13;
                            i10 = i22;
                            i2 = i20;
                            i11 = i21;
                            dVar = dVar2;
                            i7 = i16;
                            i8 = i14;
                            z5 = z18;
                            z7 = z23;
                        } else {
                            z10 = z24;
                            ArrayList arrayList11110 = arrayList2;
                            z6 = z17;
                            i4 = i23;
                            z8 = z21;
                            arrayList = arrayList11110;
                            gVar = gVar2;
                            i5 = i17;
                            yVar = yVar2;
                            i6 = i13;
                            i10 = i22;
                            z4 = z13;
                            fVar = fVar2;
                            i2 = i20;
                            i11 = i21;
                            dVar = dVar2;
                            i7 = i16;
                            z = z12;
                            i9 = i18;
                            i8 = i14;
                            z5 = z18;
                            z7 = z23;
                            z2 = z16;
                            i3 = i19;
                            z3 = z14;
                            bVar = bVar2;
                            iF = 0;
                        }
                    } else {
                        z23 = z22;
                    }
                    if ((j2 & 28672) != 0) {
                        if (vVar != null) {
                            observableField = vVar.K2;
                        } else {
                            observableField = null;
                        }
                        z10 = z24;
                        R(12, observableField);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        ArrayList arrayList11111 = arrayList2;
                        z6 = z17;
                        i4 = i23;
                        z8 = z21;
                        arrayList = arrayList11111;
                        i5 = i17;
                        yVar = yVar2;
                        z4 = z13;
                        fVar = fVar2;
                        z = z12;
                        i9 = i18;
                        z2 = z16;
                        i3 = i19;
                        z3 = z14;
                        bVar = bVar2;
                        iF = androidx.databinding.z.F(num);
                        gVar = gVar2;
                        i6 = i13;
                        i10 = i22;
                        i2 = i20;
                        i11 = i21;
                        dVar = dVar2;
                        i7 = i16;
                        i8 = i14;
                        z5 = z18;
                        z7 = z23;
                    } else {
                        z10 = z24;
                        ArrayList arrayList11112 = arrayList2;
                        z6 = z17;
                        i4 = i23;
                        z8 = z21;
                        arrayList = arrayList11112;
                        gVar = gVar2;
                        i5 = i17;
                        yVar = yVar2;
                        i6 = i13;
                        i10 = i22;
                        z4 = z13;
                        fVar = fVar2;
                        i2 = i20;
                        i11 = i21;
                        dVar = dVar2;
                        i7 = i16;
                        z = z12;
                        i9 = i18;
                        i8 = i14;
                        z5 = z18;
                        z7 = z23;
                        z2 = z16;
                        i3 = i19;
                        z3 = z14;
                        bVar = bVar2;
                        iF = 0;
                    }
                } else {
                    z21 = z20;
                }
                if ((j2 & j4) != 0) {
                    if (vVar != null) {
                        observableBoolean2 = vVar.a4;
                    } else {
                        observableBoolean2 = null;
                    }
                    i12 = i24;
                    R(10, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j2 & j3) != 0) {
                        if (vVar != null) {
                            observableBoolean = vVar.c2;
                        } else {
                            observableBoolean = null;
                        }
                        z23 = z22;
                        R(11, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j2 & 28672) != 0) {
                            if (vVar != null) {
                                observableField = vVar.K2;
                            } else {
                                observableField = null;
                            }
                            z10 = z24;
                            R(12, observableField);
                            if (observableField != null) {
                                num = (Integer) observableField.e();
                            } else {
                                num = null;
                            }
                            ArrayList arrayList11113 = arrayList2;
                            z6 = z17;
                            i4 = i23;
                            z8 = z21;
                            arrayList = arrayList11113;
                            i5 = i17;
                            yVar = yVar2;
                            z4 = z13;
                            fVar = fVar2;
                            z = z12;
                            i9 = i18;
                            z2 = z16;
                            i3 = i19;
                            z3 = z14;
                            bVar = bVar2;
                            iF = androidx.databinding.z.F(num);
                            gVar = gVar2;
                            i6 = i13;
                            i10 = i22;
                            i2 = i20;
                            i11 = i21;
                            dVar = dVar2;
                            i7 = i16;
                            i8 = i14;
                            z5 = z18;
                            z7 = z23;
                        } else {
                            z10 = z24;
                            ArrayList arrayList11114 = arrayList2;
                            z6 = z17;
                            i4 = i23;
                            z8 = z21;
                            arrayList = arrayList11114;
                            gVar = gVar2;
                            i5 = i17;
                            yVar = yVar2;
                            i6 = i13;
                            i10 = i22;
                            z4 = z13;
                            fVar = fVar2;
                            i2 = i20;
                            i11 = i21;
                            dVar = dVar2;
                            i7 = i16;
                            z = z12;
                            i9 = i18;
                            i8 = i14;
                            z5 = z18;
                            z7 = z23;
                            z2 = z16;
                            i3 = i19;
                            z3 = z14;
                            bVar = bVar2;
                            iF = 0;
                        }
                    } else {
                        z23 = z22;
                    }
                    if ((j2 & 28672) != 0) {
                        if (vVar != null) {
                            observableField = vVar.K2;
                        } else {
                            observableField = null;
                        }
                        z10 = z24;
                        R(12, observableField);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        ArrayList arrayList11115 = arrayList2;
                        z6 = z17;
                        i4 = i23;
                        z8 = z21;
                        arrayList = arrayList11115;
                        i5 = i17;
                        yVar = yVar2;
                        z4 = z13;
                        fVar = fVar2;
                        z = z12;
                        i9 = i18;
                        z2 = z16;
                        i3 = i19;
                        z3 = z14;
                        bVar = bVar2;
                        iF = androidx.databinding.z.F(num);
                        gVar = gVar2;
                        i6 = i13;
                        i10 = i22;
                        i2 = i20;
                        i11 = i21;
                        dVar = dVar2;
                        i7 = i16;
                        i8 = i14;
                        z5 = z18;
                        z7 = z23;
                    } else {
                        z10 = z24;
                        ArrayList arrayList11116 = arrayList2;
                        z6 = z17;
                        i4 = i23;
                        z8 = z21;
                        arrayList = arrayList11116;
                        gVar = gVar2;
                        i5 = i17;
                        yVar = yVar2;
                        i6 = i13;
                        i10 = i22;
                        z4 = z13;
                        fVar = fVar2;
                        i2 = i20;
                        i11 = i21;
                        dVar = dVar2;
                        i7 = i16;
                        z = z12;
                        i9 = i18;
                        i8 = i14;
                        z5 = z18;
                        z7 = z23;
                        z2 = z16;
                        i3 = i19;
                        z3 = z14;
                        bVar = bVar2;
                        iF = 0;
                    }
                } else {
                    i12 = i24;
                }
                if ((j2 & j3) != 0) {
                    if (vVar != null) {
                        observableBoolean = vVar.c2;
                    } else {
                        observableBoolean = null;
                    }
                    z23 = z22;
                    R(11, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j2 & 28672) != 0) {
                        if (vVar != null) {
                            observableField = vVar.K2;
                        } else {
                            observableField = null;
                        }
                        z10 = z24;
                        R(12, observableField);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        ArrayList arrayList11117 = arrayList2;
                        z6 = z17;
                        i4 = i23;
                        z8 = z21;
                        arrayList = arrayList11117;
                        i5 = i17;
                        yVar = yVar2;
                        z4 = z13;
                        fVar = fVar2;
                        z = z12;
                        i9 = i18;
                        z2 = z16;
                        i3 = i19;
                        z3 = z14;
                        bVar = bVar2;
                        iF = androidx.databinding.z.F(num);
                        gVar = gVar2;
                        i6 = i13;
                        i10 = i22;
                        i2 = i20;
                        i11 = i21;
                        dVar = dVar2;
                        i7 = i16;
                        i8 = i14;
                        z5 = z18;
                        z7 = z23;
                    } else {
                        z10 = z24;
                        ArrayList arrayList11118 = arrayList2;
                        z6 = z17;
                        i4 = i23;
                        z8 = z21;
                        arrayList = arrayList11118;
                        gVar = gVar2;
                        i5 = i17;
                        yVar = yVar2;
                        i6 = i13;
                        i10 = i22;
                        z4 = z13;
                        fVar = fVar2;
                        i2 = i20;
                        i11 = i21;
                        dVar = dVar2;
                        i7 = i16;
                        z = z12;
                        i9 = i18;
                        i8 = i14;
                        z5 = z18;
                        z7 = z23;
                        z2 = z16;
                        i3 = i19;
                        z3 = z14;
                        bVar = bVar2;
                        iF = 0;
                    }
                } else {
                    z23 = z22;
                }
                if ((j2 & 28672) != 0) {
                    if (vVar != null) {
                        observableField = vVar.K2;
                    } else {
                        observableField = null;
                    }
                    z10 = z24;
                    R(12, observableField);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    ArrayList arrayList11119 = arrayList2;
                    z6 = z17;
                    i4 = i23;
                    z8 = z21;
                    arrayList = arrayList11119;
                    i5 = i17;
                    yVar = yVar2;
                    z4 = z13;
                    fVar = fVar2;
                    z = z12;
                    i9 = i18;
                    z2 = z16;
                    i3 = i19;
                    z3 = z14;
                    bVar = bVar2;
                    iF = androidx.databinding.z.F(num);
                    gVar = gVar2;
                    i6 = i13;
                    i10 = i22;
                    i2 = i20;
                    i11 = i21;
                    dVar = dVar2;
                    i7 = i16;
                    i8 = i14;
                    z5 = z18;
                    z7 = z23;
                } else {
                    z10 = z24;
                    ArrayList arrayList111110 = arrayList2;
                    z6 = z17;
                    i4 = i23;
                    z8 = z21;
                    arrayList = arrayList111110;
                    gVar = gVar2;
                    i5 = i17;
                    yVar = yVar2;
                    i6 = i13;
                    i10 = i22;
                    z4 = z13;
                    fVar = fVar2;
                    i2 = i20;
                    i11 = i21;
                    dVar = dVar2;
                    i7 = i16;
                    z = z12;
                    i9 = i18;
                    i8 = i14;
                    z5 = z18;
                    z7 = z23;
                    z2 = z16;
                    i3 = i19;
                    z3 = z14;
                    bVar = bVar2;
                    iF = 0;
                }
            } else {
                z9 = z19;
            }
            if ((j2 & j5) != 0) {
                if (vVar != null) {
                    observableInt = vVar.b4;
                } else {
                    observableInt = null;
                }
                z21 = z20;
                R(9, observableInt);
                if (observableInt != null) {
                }
                if ((j2 & j4) != 0) {
                    if (vVar != null) {
                        observableBoolean2 = vVar.a4;
                    } else {
                        observableBoolean2 = null;
                    }
                    i12 = i24;
                    R(10, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j2 & j3) != 0) {
                        if (vVar != null) {
                            observableBoolean = vVar.c2;
                        } else {
                            observableBoolean = null;
                        }
                        z23 = z22;
                        R(11, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j2 & 28672) != 0) {
                            if (vVar != null) {
                                observableField = vVar.K2;
                            } else {
                                observableField = null;
                            }
                            z10 = z24;
                            R(12, observableField);
                            if (observableField != null) {
                                num = (Integer) observableField.e();
                            } else {
                                num = null;
                            }
                            ArrayList arrayList111111 = arrayList2;
                            z6 = z17;
                            i4 = i23;
                            z8 = z21;
                            arrayList = arrayList111111;
                            i5 = i17;
                            yVar = yVar2;
                            z4 = z13;
                            fVar = fVar2;
                            z = z12;
                            i9 = i18;
                            z2 = z16;
                            i3 = i19;
                            z3 = z14;
                            bVar = bVar2;
                            iF = androidx.databinding.z.F(num);
                            gVar = gVar2;
                            i6 = i13;
                            i10 = i22;
                            i2 = i20;
                            i11 = i21;
                            dVar = dVar2;
                            i7 = i16;
                            i8 = i14;
                            z5 = z18;
                            z7 = z23;
                        } else {
                            z10 = z24;
                            ArrayList arrayList111112 = arrayList2;
                            z6 = z17;
                            i4 = i23;
                            z8 = z21;
                            arrayList = arrayList111112;
                            gVar = gVar2;
                            i5 = i17;
                            yVar = yVar2;
                            i6 = i13;
                            i10 = i22;
                            z4 = z13;
                            fVar = fVar2;
                            i2 = i20;
                            i11 = i21;
                            dVar = dVar2;
                            i7 = i16;
                            z = z12;
                            i9 = i18;
                            i8 = i14;
                            z5 = z18;
                            z7 = z23;
                            z2 = z16;
                            i3 = i19;
                            z3 = z14;
                            bVar = bVar2;
                            iF = 0;
                        }
                    } else {
                        z23 = z22;
                    }
                    if ((j2 & 28672) != 0) {
                        if (vVar != null) {
                            observableField = vVar.K2;
                        } else {
                            observableField = null;
                        }
                        z10 = z24;
                        R(12, observableField);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        ArrayList arrayList111113 = arrayList2;
                        z6 = z17;
                        i4 = i23;
                        z8 = z21;
                        arrayList = arrayList111113;
                        i5 = i17;
                        yVar = yVar2;
                        z4 = z13;
                        fVar = fVar2;
                        z = z12;
                        i9 = i18;
                        z2 = z16;
                        i3 = i19;
                        z3 = z14;
                        bVar = bVar2;
                        iF = androidx.databinding.z.F(num);
                        gVar = gVar2;
                        i6 = i13;
                        i10 = i22;
                        i2 = i20;
                        i11 = i21;
                        dVar = dVar2;
                        i7 = i16;
                        i8 = i14;
                        z5 = z18;
                        z7 = z23;
                    } else {
                        z10 = z24;
                        ArrayList arrayList111114 = arrayList2;
                        z6 = z17;
                        i4 = i23;
                        z8 = z21;
                        arrayList = arrayList111114;
                        gVar = gVar2;
                        i5 = i17;
                        yVar = yVar2;
                        i6 = i13;
                        i10 = i22;
                        z4 = z13;
                        fVar = fVar2;
                        i2 = i20;
                        i11 = i21;
                        dVar = dVar2;
                        i7 = i16;
                        z = z12;
                        i9 = i18;
                        i8 = i14;
                        z5 = z18;
                        z7 = z23;
                        z2 = z16;
                        i3 = i19;
                        z3 = z14;
                        bVar = bVar2;
                        iF = 0;
                    }
                } else {
                    i12 = i24;
                }
                if ((j2 & j3) != 0) {
                    if (vVar != null) {
                        observableBoolean = vVar.c2;
                    } else {
                        observableBoolean = null;
                    }
                    z23 = z22;
                    R(11, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j2 & 28672) != 0) {
                        if (vVar != null) {
                            observableField = vVar.K2;
                        } else {
                            observableField = null;
                        }
                        z10 = z24;
                        R(12, observableField);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        ArrayList arrayList111115 = arrayList2;
                        z6 = z17;
                        i4 = i23;
                        z8 = z21;
                        arrayList = arrayList111115;
                        i5 = i17;
                        yVar = yVar2;
                        z4 = z13;
                        fVar = fVar2;
                        z = z12;
                        i9 = i18;
                        z2 = z16;
                        i3 = i19;
                        z3 = z14;
                        bVar = bVar2;
                        iF = androidx.databinding.z.F(num);
                        gVar = gVar2;
                        i6 = i13;
                        i10 = i22;
                        i2 = i20;
                        i11 = i21;
                        dVar = dVar2;
                        i7 = i16;
                        i8 = i14;
                        z5 = z18;
                        z7 = z23;
                    } else {
                        z10 = z24;
                        ArrayList arrayList111116 = arrayList2;
                        z6 = z17;
                        i4 = i23;
                        z8 = z21;
                        arrayList = arrayList111116;
                        gVar = gVar2;
                        i5 = i17;
                        yVar = yVar2;
                        i6 = i13;
                        i10 = i22;
                        z4 = z13;
                        fVar = fVar2;
                        i2 = i20;
                        i11 = i21;
                        dVar = dVar2;
                        i7 = i16;
                        z = z12;
                        i9 = i18;
                        i8 = i14;
                        z5 = z18;
                        z7 = z23;
                        z2 = z16;
                        i3 = i19;
                        z3 = z14;
                        bVar = bVar2;
                        iF = 0;
                    }
                } else {
                    z23 = z22;
                }
                if ((j2 & 28672) != 0) {
                    if (vVar != null) {
                        observableField = vVar.K2;
                    } else {
                        observableField = null;
                    }
                    z10 = z24;
                    R(12, observableField);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    ArrayList arrayList111117 = arrayList2;
                    z6 = z17;
                    i4 = i23;
                    z8 = z21;
                    arrayList = arrayList111117;
                    i5 = i17;
                    yVar = yVar2;
                    z4 = z13;
                    fVar = fVar2;
                    z = z12;
                    i9 = i18;
                    z2 = z16;
                    i3 = i19;
                    z3 = z14;
                    bVar = bVar2;
                    iF = androidx.databinding.z.F(num);
                    gVar = gVar2;
                    i6 = i13;
                    i10 = i22;
                    i2 = i20;
                    i11 = i21;
                    dVar = dVar2;
                    i7 = i16;
                    i8 = i14;
                    z5 = z18;
                    z7 = z23;
                } else {
                    z10 = z24;
                    ArrayList arrayList111118 = arrayList2;
                    z6 = z17;
                    i4 = i23;
                    z8 = z21;
                    arrayList = arrayList111118;
                    gVar = gVar2;
                    i5 = i17;
                    yVar = yVar2;
                    i6 = i13;
                    i10 = i22;
                    z4 = z13;
                    fVar = fVar2;
                    i2 = i20;
                    i11 = i21;
                    dVar = dVar2;
                    i7 = i16;
                    z = z12;
                    i9 = i18;
                    i8 = i14;
                    z5 = z18;
                    z7 = z23;
                    z2 = z16;
                    i3 = i19;
                    z3 = z14;
                    bVar = bVar2;
                    iF = 0;
                }
            } else {
                z21 = z20;
            }
            if ((j2 & j4) != 0) {
                if (vVar != null) {
                    observableBoolean2 = vVar.a4;
                } else {
                    observableBoolean2 = null;
                }
                i12 = i24;
                R(10, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                if ((j2 & j3) != 0) {
                    if (vVar != null) {
                        observableBoolean = vVar.c2;
                    } else {
                        observableBoolean = null;
                    }
                    z23 = z22;
                    R(11, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j2 & 28672) != 0) {
                        if (vVar != null) {
                            observableField = vVar.K2;
                        } else {
                            observableField = null;
                        }
                        z10 = z24;
                        R(12, observableField);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        ArrayList arrayList111119 = arrayList2;
                        z6 = z17;
                        i4 = i23;
                        z8 = z21;
                        arrayList = arrayList111119;
                        i5 = i17;
                        yVar = yVar2;
                        z4 = z13;
                        fVar = fVar2;
                        z = z12;
                        i9 = i18;
                        z2 = z16;
                        i3 = i19;
                        z3 = z14;
                        bVar = bVar2;
                        iF = androidx.databinding.z.F(num);
                        gVar = gVar2;
                        i6 = i13;
                        i10 = i22;
                        i2 = i20;
                        i11 = i21;
                        dVar = dVar2;
                        i7 = i16;
                        i8 = i14;
                        z5 = z18;
                        z7 = z23;
                    } else {
                        z10 = z24;
                        ArrayList arrayList1111110 = arrayList2;
                        z6 = z17;
                        i4 = i23;
                        z8 = z21;
                        arrayList = arrayList1111110;
                        gVar = gVar2;
                        i5 = i17;
                        yVar = yVar2;
                        i6 = i13;
                        i10 = i22;
                        z4 = z13;
                        fVar = fVar2;
                        i2 = i20;
                        i11 = i21;
                        dVar = dVar2;
                        i7 = i16;
                        z = z12;
                        i9 = i18;
                        i8 = i14;
                        z5 = z18;
                        z7 = z23;
                        z2 = z16;
                        i3 = i19;
                        z3 = z14;
                        bVar = bVar2;
                        iF = 0;
                    }
                } else {
                    z23 = z22;
                }
                if ((j2 & 28672) != 0) {
                    if (vVar != null) {
                        observableField = vVar.K2;
                    } else {
                        observableField = null;
                    }
                    z10 = z24;
                    R(12, observableField);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    ArrayList arrayList1111111 = arrayList2;
                    z6 = z17;
                    i4 = i23;
                    z8 = z21;
                    arrayList = arrayList1111111;
                    i5 = i17;
                    yVar = yVar2;
                    z4 = z13;
                    fVar = fVar2;
                    z = z12;
                    i9 = i18;
                    z2 = z16;
                    i3 = i19;
                    z3 = z14;
                    bVar = bVar2;
                    iF = androidx.databinding.z.F(num);
                    gVar = gVar2;
                    i6 = i13;
                    i10 = i22;
                    i2 = i20;
                    i11 = i21;
                    dVar = dVar2;
                    i7 = i16;
                    i8 = i14;
                    z5 = z18;
                    z7 = z23;
                } else {
                    z10 = z24;
                    ArrayList arrayList1111112 = arrayList2;
                    z6 = z17;
                    i4 = i23;
                    z8 = z21;
                    arrayList = arrayList1111112;
                    gVar = gVar2;
                    i5 = i17;
                    yVar = yVar2;
                    i6 = i13;
                    i10 = i22;
                    z4 = z13;
                    fVar = fVar2;
                    i2 = i20;
                    i11 = i21;
                    dVar = dVar2;
                    i7 = i16;
                    z = z12;
                    i9 = i18;
                    i8 = i14;
                    z5 = z18;
                    z7 = z23;
                    z2 = z16;
                    i3 = i19;
                    z3 = z14;
                    bVar = bVar2;
                    iF = 0;
                }
            } else {
                i12 = i24;
            }
            if ((j2 & j3) != 0) {
                if (vVar != null) {
                    observableBoolean = vVar.c2;
                } else {
                    observableBoolean = null;
                }
                z23 = z22;
                R(11, observableBoolean);
                if (observableBoolean != null) {
                }
                if ((j2 & 28672) != 0) {
                    if (vVar != null) {
                        observableField = vVar.K2;
                    } else {
                        observableField = null;
                    }
                    z10 = z24;
                    R(12, observableField);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    ArrayList arrayList1111113 = arrayList2;
                    z6 = z17;
                    i4 = i23;
                    z8 = z21;
                    arrayList = arrayList1111113;
                    i5 = i17;
                    yVar = yVar2;
                    z4 = z13;
                    fVar = fVar2;
                    z = z12;
                    i9 = i18;
                    z2 = z16;
                    i3 = i19;
                    z3 = z14;
                    bVar = bVar2;
                    iF = androidx.databinding.z.F(num);
                    gVar = gVar2;
                    i6 = i13;
                    i10 = i22;
                    i2 = i20;
                    i11 = i21;
                    dVar = dVar2;
                    i7 = i16;
                    i8 = i14;
                    z5 = z18;
                    z7 = z23;
                } else {
                    z10 = z24;
                    ArrayList arrayList1111114 = arrayList2;
                    z6 = z17;
                    i4 = i23;
                    z8 = z21;
                    arrayList = arrayList1111114;
                    gVar = gVar2;
                    i5 = i17;
                    yVar = yVar2;
                    i6 = i13;
                    i10 = i22;
                    z4 = z13;
                    fVar = fVar2;
                    i2 = i20;
                    i11 = i21;
                    dVar = dVar2;
                    i7 = i16;
                    z = z12;
                    i9 = i18;
                    i8 = i14;
                    z5 = z18;
                    z7 = z23;
                    z2 = z16;
                    i3 = i19;
                    z3 = z14;
                    bVar = bVar2;
                    iF = 0;
                }
            } else {
                z23 = z22;
            }
            if ((j2 & 28672) != 0) {
                if (vVar != null) {
                    observableField = vVar.K2;
                } else {
                    observableField = null;
                }
                z10 = z24;
                R(12, observableField);
                if (observableField != null) {
                    num = (Integer) observableField.e();
                } else {
                    num = null;
                }
                ArrayList arrayList1111115 = arrayList2;
                z6 = z17;
                i4 = i23;
                z8 = z21;
                arrayList = arrayList1111115;
                i5 = i17;
                yVar = yVar2;
                z4 = z13;
                fVar = fVar2;
                z = z12;
                i9 = i18;
                z2 = z16;
                i3 = i19;
                z3 = z14;
                bVar = bVar2;
                iF = androidx.databinding.z.F(num);
                gVar = gVar2;
                i6 = i13;
                i10 = i22;
                i2 = i20;
                i11 = i21;
                dVar = dVar2;
                i7 = i16;
                i8 = i14;
                z5 = z18;
                z7 = z23;
            } else {
                z10 = z24;
                ArrayList arrayList1111116 = arrayList2;
                z6 = z17;
                i4 = i23;
                z8 = z21;
                arrayList = arrayList1111116;
                gVar = gVar2;
                i5 = i17;
                yVar = yVar2;
                i6 = i13;
                i10 = i22;
                z4 = z13;
                fVar = fVar2;
                i2 = i20;
                i11 = i21;
                dVar = dVar2;
                i7 = i16;
                z = z12;
                i9 = i18;
                i8 = i14;
                z5 = z18;
                z7 = z23;
                z2 = z16;
                i3 = i19;
                z3 = z14;
                bVar = bVar2;
                iF = 0;
            }
        } else {
            j2 = j2;
            j3 = 26624;
            j4 = 25600;
            j5 = 25088;
            gVar = null;
            dVar = null;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            i8 = 0;
            yVar = null;
            i9 = 0;
            fVar = null;
            z = false;
            bVar = null;
            z2 = false;
            iF = 0;
            z3 = false;
            z4 = false;
            i10 = 0;
            z5 = false;
            z6 = false;
            i11 = 0;
            z7 = false;
            z8 = false;
            z9 = false;
            arrayList = null;
            i12 = 0;
            z10 = false;
        }
        if ((j2 & 32768) != 0) {
            ObservableField observableField2 = vVar != null ? vVar.L2 : null;
            R(4, observableField2);
            iF2 = androidx.databinding.z.F(observableField2 != null ? (Integer) observableField2.e() : null);
        } else {
            iF2 = 0;
        }
        int i27 = ((j2 & 65536) > 0L ? 1 : ((j2 & 65536) == 0L ? 0 : -1));
        long j7 = j2 & 24592;
        if (j7 == 0 || z9) {
            iF2 = 0;
        }
        if (j7 != 0) {
            this.x.setBackgroundColor(iF2);
        }
        if ((j2 & 24576) != 0) {
            if (this.y.m()) {
                ((androidx.databinding.z) this.y.b).N(3, bVar);
            }
            if (this.y.m()) {
                ((androidx.databinding.z) this.y.b).N(169, Boolean.valueOf(z3));
            }
            if (this.y.m()) {
                ((androidx.databinding.z) this.y.b).N(176, Boolean.valueOf(z4));
            }
            if (this.y.m()) {
                ((androidx.databinding.z) this.y.b).N(225, gVar);
            }
            in.swiggy.android.network.interceptors.v.F(this.z, i6);
            in.swiggy.android.network.interceptors.v.A(this.z, i9);
            in.swiggy.android.commonsui.bindingadapters.u.B(this.z, dVar);
            in.swiggy.android.network.interceptors.v.E(this.A, i7);
            in.swiggy.android.network.interceptors.v.F(this.A, i8);
            in.swiggy.android.network.interceptors.v.B(this.A, i5);
            in.swiggy.android.network.interceptors.v.A(this.A, i2);
            this.A.setDataModel(fVar);
            GridWidgetOutline gridWidgetOutline = this.A;
            int i28 = in.swiggy.android.mxn.bindingadapters.c0.f58299a;
            gridWidgetOutline.getClass();
            if (vVar == null) {
                z11 = false;
            } else {
                ViewStub viewStub = (ViewStub) gridWidgetOutline.findViewById(in.swiggy.android.mxn.k.lite_list_header_stub);
                ViewStub viewStub2 = (ViewStub) gridWidgetOutline.findViewById(in.swiggy.android.mxn.k.lite_list_footer_stub);
                Object tag = gridWidgetOutline.getTag(in.swiggy.android.mxn.k.lite_list_header_view_tag);
                View viewInflate = tag instanceof View ? (View) tag : null;
                Object tag2 = gridWidgetOutline.getTag(in.swiggy.android.mxn.k.lite_list_footer_view_tag);
                View viewInflate2 = tag2 instanceof View ? (View) tag2 : null;
                if (vVar.f2) {
                    if (viewInflate == null && viewStub != null && viewStub.getParent() != null) {
                        viewInflate = viewStub.inflate();
                        gridWidgetOutline.setTag(in.swiggy.android.mxn.k.lite_list_header_view_tag, viewInflate);
                    }
                    if (viewInflate != null) {
                        viewInflate.setVisibility(0);
                    }
                } else if (viewInflate != null) {
                    viewInflate.setVisibility(8);
                }
                if (vVar.l3) {
                    if (viewInflate2 == null && viewStub2 != null && viewStub2.getParent() != null) {
                        viewInflate2 = viewStub2.inflate();
                        gridWidgetOutline.setTag(in.swiggy.android.mxn.k.lite_list_footer_view_tag, viewInflate2);
                    }
                    if (viewInflate2 != null) {
                        DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
                        androidx.databinding.z zVarL = androidx.databinding.z.l(viewInflate2);
                        if (zVarL == null) {
                            zVarL = androidx.databinding.h.a(viewInflate2);
                        }
                        if (zVarL != null) {
                            zVarL.N(225, vVar.u2);
                            zVarL.j();
                        }
                        z11 = false;
                        viewInflate2.setVisibility(0);
                    } else {
                        z11 = false;
                    }
                } else {
                    z11 = false;
                    if (viewInflate2 != null) {
                        viewInflate2.setVisibility(8);
                    }
                }
            }
            in.swiggy.android.mxn.bindingadapters.c0.e(this.A, z, vVar, yVar);
        } else {
            z11 = false;
        }
        if ((j2 & j3) != 0 && this.y.m()) {
            ((androidx.databinding.z) this.y.b).N(57, Boolean.valueOf(z10));
        }
        if ((j2 & 24640) != 0) {
            kotlin.jvm.internal.m.d(this.z, i4);
        }
        if ((j2 & 24577) != 0) {
            RecyclerView recyclerView = this.z;
            recyclerView.getClass();
            in.swiggy.android.mvvm.bindingadapters.b.s0(recyclerView, i3);
        }
        if ((j2 & 24832) != 0) {
            RecyclerView recyclerView2 = this.z;
            recyclerView2.getClass();
            in.swiggy.android.mxn.bindingadapters.w.n(recyclerView2, z8);
        }
        if ((j2 & j5) != 0) {
            RecyclerView recyclerView3 = this.z;
            recyclerView3.getClass();
            Object tag3 = recyclerView3.getTag(-221);
            in.swiggy.android.commonsui.analytics.d dVar3 = tag3 instanceof in.swiggy.android.commonsui.analytics.d ? (in.swiggy.android.commonsui.analytics.d) tag3 : null;
            if (dVar3 != null && i12 == 0) {
                dVar3.f32112l.clear();
            }
        }
        if ((j2 & j4) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.z(this.z, z7);
        }
        if ((j2 & 24750) != 0) {
            RecyclerView recyclerView4 = this.z;
            recyclerView4.getClass();
            vVar.getClass();
            arrayList.getClass();
            recyclerView4.setItemAnimator(null);
            recyclerView4.setHasFixedSize(true);
            HashMap mapA = vVar.P0().a();
            int i29 = vVar.p2;
            boolean z25 = vVar.k2;
            boolean z26 = vVar.F2;
            GridLayoutOrientation gridLayoutOrientation = vVar.t2;
            ThemeType themeType = vVar.U;
            boolean zK1 = vVar.k1();
            BusinessLine businessLine = vVar.r;
            if (businessLine == BusinessLine.Dineout) {
                in.swiggy.android.apputils.d0 d0Var = vVar.z3;
                if (d0Var == null) {
                    Intrinsics.l("themeManager");
                    throw null;
                }
                themeCategories = d0Var.i() ? ThemeCategories.THEME_DINEOUT_DARK : ThemeCategories.THEME_DEFAULT;
                collection = null;
            } else {
                collection = null;
                themeCategories = vVar.j3;
            }
            in.swiggy.android.mvvm.bindingadapters.b.L0(recyclerView4, mapA, i29, z25, z26, gridLayoutOrientation, themeType, zK1, businessLine, themeCategories);
            in.swiggy.android.mvvm.bindingadapters.b.x0(recyclerView4, vVar.f4);
            Object tag4 = recyclerView4.getTag(-988010);
            Collection collection2 = tag4 instanceof Collection ? (Collection) tag4 : collection;
            Object tag5 = recyclerView4.getTag(-988011);
            Integer num2 = tag5 instanceof Integer ? (Integer) tag5 : collection;
            int i30 = i11;
            boolean z27 = i30 > -1 ? true : z11;
            ArrayList arrayList20 = arrayList;
            if (collection2 != arrayList20 || (z27 && (num2 == 0 || num2.intValue() != i30))) {
                in.swiggy.android.mvvm.bindingadapters.b.M0(recyclerView4, arrayList20);
                recyclerView4.setTag(-988010, arrayList20);
                recyclerView4.setTag(-988011, Integer.valueOf(i30));
            }
            in.swiggy.android.mxn.bindingadapters.w.t(recyclerView4, vVar.d4);
            in.swiggy.android.mvvm.bindingadapters.b.u0(vVar.H2, recyclerView4, vVar.G2, z6);
            in.swiggy.android.mxn.bindingadapters.w.u(recyclerView4, (in.swiggy.android.listingkit.rv.b) vVar.R3.getF87262a(), z5);
            in.swiggy.android.mxn.bindingadapters.w.v(recyclerView4, arrayList20);
            int size = arrayList20.size();
            in.swiggy.android.commonsui.bindingadapters.x xVar = (in.swiggy.android.commonsui.bindingadapters.x) vVar.h4.getF87262a();
            if (xVar == null || !xVar.a()) {
                in.swiggy.android.commonsui.bindingadapters.g.p0(size, recyclerView4, xVar);
            }
            in.swiggy.android.commonsui.bindingadapters.u.D(recyclerView4, (in.swiggy.android.commonsui.bindingadapters.x) vVar.h4.getF87262a(), Boolean.valueOf(z2), size);
            in.swiggy.android.commonapp.bindingadapters.c.l0(recyclerView4, i10, true);
        }
        if ((j2 & 28672) != 0) {
            this.A.setBackgroundColor(iF);
        }
        androidx.databinding.z zVar = (androidx.databinding.z) this.w.b;
        if (zVar != null) {
            zVar.h();
        }
        androidx.databinding.z zVar2 = (androidx.databinding.z) this.y.b;
        if (zVar2 != null) {
            zVar2.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 16384L;
        }
        C();
    }
}
