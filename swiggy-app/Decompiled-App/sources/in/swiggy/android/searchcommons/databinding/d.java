package in.swiggy.android.searchcommons.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.g;
import androidx.databinding.z;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.searchcommons.m;
import in.swiggy.android.searchcommons.tabs.n;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends z {
    public n A;
    public final View B;
    public c C;
    public c D;
    public long E;
    public final View w;
    public final ConstraintLayout x;
    public final RecyclerView y;
    public final View z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar, View view) {
        super(13, view, gVar);
        Object[] objArrX = z.x(gVar, view, 5, null, null);
        View view2 = (View) objArrX[3];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        RecyclerView recyclerView = (RecyclerView) objArrX[1];
        View view3 = (View) objArrX[4];
        this.w = view2;
        this.x = constraintLayout;
        this.y = recyclerView;
        this.z = view3;
        this.E = -1L;
        view2.setTag(null);
        constraintLayout.setTag(null);
        View view4 = (View) objArrX[2];
        this.B = view4;
        view4.setTag(null);
        recyclerView.setTag(null);
        view3.setTag(null);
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
                    this.E |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 4096;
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
        Z((n) obj);
        return true;
    }

    public final void Z(n nVar) {
        this.A = nVar;
        synchronized (this) {
            this.E |= 8192;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:104:0x016b  */
    /* JADX WARN: Code duplicated, block: B:107:0x0174  */
    /* JADX WARN: Code duplicated, block: B:109:0x0178  */
    /* JADX WARN: Code duplicated, block: B:110:0x017b  */
    /* JADX WARN: Code duplicated, block: B:113:0x0183  */
    /* JADX WARN: Code duplicated, block: B:114:0x0186  */
    /* JADX WARN: Code duplicated, block: B:118:0x018f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x0191  */
    /* JADX WARN: Code duplicated, block: B:121:0x0196  */
    /* JADX WARN: Code duplicated, block: B:124:0x019f  */
    /* JADX WARN: Code duplicated, block: B:125:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:129:0x01ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:130:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:131:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:133:0x01b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:135:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:136:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:139:0x01c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:142:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:144:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:147:0x01e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:148:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:150:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:153:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:154:0x020b  */
    /* JADX WARN: Code duplicated, block: B:16:0x003f  */
    /* JADX WARN: Code duplicated, block: B:177:0x028c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:178:0x028e  */
    /* JADX WARN: Code duplicated, block: B:179:0x0291  */
    /* JADX WARN: Code duplicated, block: B:181:0x0295  */
    /* JADX WARN: Code duplicated, block: B:182:0x0298  */
    /* JADX WARN: Code duplicated, block: B:184:0x029c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:185:0x029e  */
    /* JADX WARN: Code duplicated, block: B:187:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:188:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:30:0x0067  */
    /* JADX WARN: Code duplicated, block: B:32:0x006b  */
    /* JADX WARN: Code duplicated, block: B:33:0x006e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0078  */
    /* JADX WARN: Code duplicated, block: B:39:0x0083  */
    /* JADX WARN: Code duplicated, block: B:42:0x0093  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:49:0x00af  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00da  */
    /* JADX WARN: Code duplicated, block: B:63:0x00df  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:75:0x0100  */
    /* JADX WARN: Code duplicated, block: B:76:0x0103  */
    /* JADX WARN: Code duplicated, block: B:77:0x0105  */
    /* JADX WARN: Code duplicated, block: B:80:0x0119 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x011b  */
    /* JADX WARN: Code duplicated, block: B:83:0x0122  */
    /* JADX WARN: Code duplicated, block: B:86:0x0130  */
    /* JADX WARN: Code duplicated, block: B:87:0x0133  */
    /* JADX WARN: Code duplicated, block: B:89:0x0136  */
    /* JADX WARN: Code duplicated, block: B:90:0x013d  */
    /* JADX WARN: Code duplicated, block: B:93:0x0142  */
    /* JADX WARN: Code duplicated, block: B:94:0x0147  */
    /* JADX WARN: Code duplicated, block: B:98:0x0152 A[ADDED_TO_REGION] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v30, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r10v35 */
    /* JADX WARN: Type inference failed for: r10v36 */
    /* JADX WARN: Type inference failed for: r10v37 */
    /* JADX WARN: Type inference failed for: r10v38 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v2, types: [kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r2v62 */
    /* JADX WARN: Type inference failed for: r2v63, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v70 */
    /* JADX WARN: Type inference failed for: r2v71, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v74 */
    /* JADX WARN: Type inference failed for: r2v75 */
    /* JADX WARN: Type inference failed for: r37v0 */
    /* JADX WARN: Type inference failed for: r37v1 */
    /* JADX WARN: Type inference failed for: r37v18, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r37v2, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r37v20 */
    /* JADX WARN: Type inference failed for: r37v21 */
    /* JADX WARN: Type inference failed for: r37v22 */
    /* JADX WARN: Type inference failed for: r37v23 */
    /* JADX WARN: Type inference failed for: r37v24 */
    /* JADX WARN: Type inference failed for: r37v25 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13, types: [androidx.databinding.q] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r54v2 */
    /* JADX WARN: Type inference failed for: r54v3 */
    /* JADX WARN: Type inference failed for: r54v4 */
    /* JADX WARN: Type inference failed for: r54v5 */
    /* JADX WARN: Type inference failed for: r58v0 */
    /* JADX WARN: Type inference failed for: r58v1, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r58v2 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r69v0, types: [androidx.databinding.z, in.swiggy.android.searchcommons.databinding.d] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [in.swiggy.android.mvvm.recyclerview.adapter.d] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13, types: [in.swiggy.android.searchkit.tabs.a] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        ?? r37;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        ?? r4;
        ?? r7;
        in.swiggy.android.listingkit.f fVar;
        ?? r13;
        ?? r16;
        boolean z;
        int i2;
        boolean z2;
        int i3;
        int i4;
        boolean z3;
        int i5;
        boolean z4;
        int i6;
        boolean zF;
        boolean z5;
        int i7;
        boolean z6;
        ?? r10;
        boolean z7;
        boolean z8;
        boolean z9;
        int iIntValue;
        boolean z10;
        long j9;
        long j10;
        in.swiggy.android.listingkit.f fVar2;
        in.swiggy.android.listingkit.f fVar3;
        ?? r38;
        boolean z11;
        boolean z12;
        int i8;
        ?? r14;
        ?? r11;
        long jLongValue;
        ?? r8;
        boolean zBooleanValue;
        boolean z13;
        boolean z14;
        int i9;
        long j11;
        ?? r3;
        ?? r54;
        ?? r2;
        ?? r55;
        ?? r5;
        ?? r6;
        ?? r9;
        ?? r12;
        ?? r15;
        ?? r17;
        ?? r18;
        ?? r19;
        ?? r110;
        ?? I;
        ?? G;
        ?? D;
        ?? r111;
        ?? r112;
        c cVar;
        c cVar2;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        n nVar = this.A;
        if ((32767 & j2) != 0) {
            if ((j2 & 24577) == 0) {
                i2 = 0;
            } else {
                ObservableInt observableInt = nVar != null ? nVar.C : null;
                R(0, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                } else {
                    i2 = 0;
                }
            }
            if ((j2 & 24578) != 0) {
                fVar2 = null;
                r38 = 0;
                ObservableField observableField = nVar != null ? nVar.R : null;
                R(1, observableField);
                if (observableField != null) {
                    fVar3 = (in.swiggy.android.listingkit.f) observableField.e();
                }
                if ((j2 & 27912) != 0) {
                    j4 = 25088;
                    if (nVar != null) {
                        r18 = nVar.f63566d;
                    } else {
                        r18 = r38;
                    }
                    if ((j2 & 25608) != 0) {
                        if (r18 != 0) {
                            ObservableBoolean observableBooleanF = r18.f();
                            j5 = 1310720;
                            cVar = this.D;
                            cVar2 = cVar;
                            if (cVar == null) {
                                c cVar3 = new c(0);
                                this.D = cVar3;
                                cVar2 = cVar3;
                            }
                            cVar2.b = r18;
                            r112 = observableBooleanF;
                            r111 = cVar2;
                            D = r18.d();
                        } else {
                            j5 = 1310720;
                            ?? r113 = r38;
                            ?? r114 = r113;
                            D = r114;
                            r112 = r113;
                            r111 = r114;
                        }
                        j6 = 24580;
                        R(3, r112);
                        R(10, D);
                        if (r112 != 0) {
                            z12 = r112.b;
                        } else {
                            z12 = false;
                        }
                        if (D != 0) {
                            i8 = D.b;
                            r19 = r111;
                        } else {
                            i8 = 0;
                            r19 = r111;
                        }
                    } else {
                        j5 = 1310720;
                        j6 = 24580;
                        z12 = false;
                        i8 = 0;
                        r19 = r38;
                    }
                    if ((j2 & 24576) != 0 || r18 == 0) {
                        r110 = r38;
                    } else {
                        c cVar4 = this.C;
                        c cVar5 = cVar4;
                        if (cVar4 == null) {
                            c cVar6 = new c(1);
                            this.C = cVar6;
                            cVar5 = cVar6;
                        }
                        cVar5.b = r18;
                        r110 = cVar5;
                    }
                    if ((j2 & 24832) == 0) {
                        i5 = 0;
                    } else {
                        if (r18 != 0) {
                            G = r18.g();
                        } else {
                            G = r38;
                        }
                        R(8, G);
                        if (G != 0) {
                            i5 = G.b;
                        } else {
                            i5 = 0;
                        }
                    }
                    if ((j2 & 26624) == 0) {
                        z11 = false;
                        r11 = r19;
                        r14 = r110;
                    } else {
                        if (r18 != 0) {
                            I = r18.i();
                        } else {
                            I = r38;
                        }
                        R(11, I);
                        if (I != 0) {
                            z11 = I.b;
                            r11 = r19;
                            r14 = r110;
                        } else {
                            z11 = false;
                            r11 = r19;
                            r14 = r110;
                        }
                    }
                } else {
                    j4 = 25088;
                    j5 = 1310720;
                    j6 = 24580;
                    z11 = false;
                    z12 = false;
                    i8 = 0;
                    i5 = 0;
                    ?? r115 = r38;
                    r14 = r115;
                    r11 = r115;
                }
                if ((j2 & 24656) != 0) {
                    if (nVar != null) {
                        ObservableBoolean observableBoolean = nVar.J;
                        r15 = nVar.N;
                        r12 = observableBoolean;
                    } else {
                        ?? r20 = r38;
                        r12 = r20;
                        r15 = r20;
                    }
                    j7 = 24704;
                    R(4, r12);
                    R(6, r15);
                    if (r12 != 0) {
                        z2 = r12.b;
                    } else {
                        z2 = false;
                    }
                    if (r15 != 0) {
                        r17 = (Long) r15.e();
                    } else {
                        r17 = r38;
                    }
                    if (r17 == 0) {
                        jLongValue = r17.longValue();
                    }
                    if ((j2 & 24576) != 0 || nVar == null) {
                        r8 = r38;
                        zBooleanValue = false;
                    } else {
                        zBooleanValue = ((Boolean) nVar.t.getF87262a()).booleanValue();
                        in.swiggy.android.listingkit.c cVar7 = nVar.P;
                        r8 = cVar7;
                        if (cVar7 == null) {
                            Intrinsics.l("analyticsClickHandler");
                            throw r38;
                        }
                    }
                    if ((j2 & 24608) != 0) {
                        j3 = j2;
                        if (nVar != null) {
                            r9 = nVar.Q;
                        } else {
                            r9 = r38;
                        }
                        R(5, r9);
                        z13 = r9 != 0 ? r9.b : false;
                        if ((j3 & j7) != 0) {
                            if (nVar != null) {
                                r6 = nVar.D;
                            } else {
                                r6 = r38;
                            }
                            z14 = z13;
                            R(7, r6);
                            i9 = r6 != 0 ? r6.b : 0;
                            j11 = j3 & j6;
                            if (j11 != 0) {
                                if (nVar != null) {
                                    zF = nVar.f();
                                } else {
                                    zF = false;
                                }
                                if (j11 != 0) {
                                    if (zF) {
                                        j3 |= j5;
                                    } else {
                                        j3 |= 655360;
                                    }
                                }
                            } else {
                                zF = false;
                            }
                            if ((j3 & j4) != 0) {
                                if (nVar != null) {
                                    r5 = nVar.G;
                                } else {
                                    r5 = r38;
                                }
                                T(9, r5);
                                r3 = r5;
                            } else {
                                r3 = r38;
                            }
                            if ((j3 & 28672) != 0) {
                                if (nVar != null) {
                                    r2 = nVar.y;
                                } else {
                                    r2 = r38;
                                }
                                r55 = r3;
                                R(12, r2);
                                r54 = r55;
                                if (r2 != 0) {
                                    boolean z15 = z12;
                                    i3 = r2.b;
                                    j8 = jLongValue;
                                    r16 = r11;
                                    i4 = i9;
                                    z5 = z15;
                                    boolean z16 = z14;
                                    i6 = i8;
                                    z3 = z16;
                                    z4 = zBooleanValue;
                                    z = z11;
                                    r4 = r55;
                                    r7 = r8;
                                    fVar = fVar3;
                                    r13 = r14;
                                    r37 = r38;
                                }
                            } else {
                                r54 = r3;
                            }
                            boolean z17 = z14;
                            i6 = i8;
                            z3 = z17;
                            j8 = jLongValue;
                            z4 = zBooleanValue;
                            r16 = r11;
                            i4 = i9;
                            z = z11;
                            z5 = z12;
                            r4 = r54;
                            i3 = 0;
                            r7 = r8;
                            fVar = fVar3;
                            r13 = r14;
                            r37 = r38;
                        } else {
                            z14 = z13;
                        }
                        j11 = j3 & j6;
                        if (j11 != 0) {
                            if (nVar != null) {
                                zF = nVar.f();
                            } else {
                                zF = false;
                            }
                            if (j11 != 0) {
                                if (zF) {
                                    j3 |= j5;
                                } else {
                                    j3 |= 655360;
                                }
                            }
                        } else {
                            zF = false;
                        }
                        if ((j3 & j4) != 0) {
                            if (nVar != null) {
                                r5 = nVar.G;
                            } else {
                                r5 = r38;
                            }
                            T(9, r5);
                            r3 = r5;
                        } else {
                            r3 = r38;
                        }
                        if ((j3 & 28672) != 0) {
                            if (nVar != null) {
                                r2 = nVar.y;
                            } else {
                                r2 = r38;
                            }
                            r55 = r3;
                            R(12, r2);
                            r54 = r55;
                            if (r2 != 0) {
                                boolean z18 = z12;
                                i3 = r2.b;
                                j8 = jLongValue;
                                r16 = r11;
                                i4 = i9;
                                z5 = z18;
                                boolean z19 = z14;
                                i6 = i8;
                                z3 = z19;
                                z4 = zBooleanValue;
                                z = z11;
                                r4 = r55;
                                r7 = r8;
                                fVar = fVar3;
                                r13 = r14;
                                r37 = r38;
                            }
                        } else {
                            r54 = r3;
                        }
                        boolean z110 = z14;
                        i6 = i8;
                        z3 = z110;
                        j8 = jLongValue;
                        z4 = zBooleanValue;
                        r16 = r11;
                        i4 = i9;
                        z = z11;
                        z5 = z12;
                        r4 = r54;
                        i3 = 0;
                        r7 = r8;
                        fVar = fVar3;
                        r13 = r14;
                        r37 = r38;
                    } else {
                        j3 = j2;
                    }
                    if ((j3 & j7) != 0) {
                        if (nVar != null) {
                            r6 = nVar.D;
                        } else {
                            r6 = r38;
                        }
                        z14 = z13;
                        R(7, r6);
                        if (r6 != 0) {
                        }
                        j11 = j3 & j6;
                        if (j11 != 0) {
                            if (nVar != null) {
                                zF = nVar.f();
                            } else {
                                zF = false;
                            }
                            if (j11 != 0) {
                                if (zF) {
                                    j3 |= j5;
                                } else {
                                    j3 |= 655360;
                                }
                            }
                        } else {
                            zF = false;
                        }
                        if ((j3 & j4) != 0) {
                            if (nVar != null) {
                                r5 = nVar.G;
                            } else {
                                r5 = r38;
                            }
                            T(9, r5);
                            r3 = r5;
                        } else {
                            r3 = r38;
                        }
                        if ((j3 & 28672) != 0) {
                            if (nVar != null) {
                                r2 = nVar.y;
                            } else {
                                r2 = r38;
                            }
                            r55 = r3;
                            R(12, r2);
                            r54 = r55;
                            if (r2 != 0) {
                                boolean z111 = z12;
                                i3 = r2.b;
                                j8 = jLongValue;
                                r16 = r11;
                                i4 = i9;
                                z5 = z111;
                                boolean z112 = z14;
                                i6 = i8;
                                z3 = z112;
                                z4 = zBooleanValue;
                                z = z11;
                                r4 = r55;
                                r7 = r8;
                                fVar = fVar3;
                                r13 = r14;
                                r37 = r38;
                            }
                        } else {
                            r54 = r3;
                        }
                        boolean z113 = z14;
                        i6 = i8;
                        z3 = z113;
                        j8 = jLongValue;
                        z4 = zBooleanValue;
                        r16 = r11;
                        i4 = i9;
                        z = z11;
                        z5 = z12;
                        r4 = r54;
                        i3 = 0;
                        r7 = r8;
                        fVar = fVar3;
                        r13 = r14;
                        r37 = r38;
                    } else {
                        z14 = z13;
                    }
                    j11 = j3 & j6;
                    if (j11 != 0) {
                        if (nVar != null) {
                            zF = nVar.f();
                        } else {
                            zF = false;
                        }
                        if (j11 != 0) {
                            if (zF) {
                                j3 |= j5;
                            } else {
                                j3 |= 655360;
                            }
                        }
                    } else {
                        zF = false;
                    }
                    if ((j3 & j4) != 0) {
                        if (nVar != null) {
                            r5 = nVar.G;
                        } else {
                            r5 = r38;
                        }
                        T(9, r5);
                        r3 = r5;
                    } else {
                        r3 = r38;
                    }
                    if ((j3 & 28672) != 0) {
                        if (nVar != null) {
                            r2 = nVar.y;
                        } else {
                            r2 = r38;
                        }
                        r55 = r3;
                        R(12, r2);
                        r54 = r55;
                        if (r2 != 0) {
                            boolean z114 = z12;
                            i3 = r2.b;
                            j8 = jLongValue;
                            r16 = r11;
                            i4 = i9;
                            z5 = z114;
                            boolean z115 = z14;
                            i6 = i8;
                            z3 = z115;
                            z4 = zBooleanValue;
                            z = z11;
                            r4 = r55;
                            r7 = r8;
                            fVar = fVar3;
                            r13 = r14;
                            r37 = r38;
                        }
                    } else {
                        r54 = r3;
                    }
                    boolean z116 = z14;
                    i6 = i8;
                    z3 = z116;
                    j8 = jLongValue;
                    z4 = zBooleanValue;
                    r16 = r11;
                    i4 = i9;
                    z = z11;
                    z5 = z12;
                    r4 = r54;
                    i3 = 0;
                    r7 = r8;
                    fVar = fVar3;
                    r13 = r14;
                    r37 = r38;
                } else {
                    j7 = 24704;
                    z2 = false;
                }
                jLongValue = 0;
                if ((j2 & 24576) != 0) {
                    r8 = r38;
                    zBooleanValue = false;
                } else {
                    r8 = r38;
                    zBooleanValue = false;
                }
                if ((j2 & 24608) != 0) {
                    j3 = j2;
                    if (nVar != null) {
                        r9 = nVar.Q;
                    } else {
                        r9 = r38;
                    }
                    R(5, r9);
                    if (r9 != 0) {
                    }
                    if ((j3 & j7) != 0) {
                        if (nVar != null) {
                            r6 = nVar.D;
                        } else {
                            r6 = r38;
                        }
                        z14 = z13;
                        R(7, r6);
                        if (r6 != 0) {
                        }
                        j11 = j3 & j6;
                        if (j11 != 0) {
                            if (nVar != null) {
                                zF = nVar.f();
                            } else {
                                zF = false;
                            }
                            if (j11 != 0) {
                                if (zF) {
                                    j3 |= j5;
                                } else {
                                    j3 |= 655360;
                                }
                            }
                        } else {
                            zF = false;
                        }
                        if ((j3 & j4) != 0) {
                            if (nVar != null) {
                                r5 = nVar.G;
                            } else {
                                r5 = r38;
                            }
                            T(9, r5);
                            r3 = r5;
                        } else {
                            r3 = r38;
                        }
                        if ((j3 & 28672) != 0) {
                            if (nVar != null) {
                                r2 = nVar.y;
                            } else {
                                r2 = r38;
                            }
                            r55 = r3;
                            R(12, r2);
                            r54 = r55;
                            if (r2 != 0) {
                                boolean z117 = z12;
                                i3 = r2.b;
                                j8 = jLongValue;
                                r16 = r11;
                                i4 = i9;
                                z5 = z117;
                                boolean z118 = z14;
                                i6 = i8;
                                z3 = z118;
                                z4 = zBooleanValue;
                                z = z11;
                                r4 = r55;
                                r7 = r8;
                                fVar = fVar3;
                                r13 = r14;
                                r37 = r38;
                            }
                        } else {
                            r54 = r3;
                        }
                        boolean z119 = z14;
                        i6 = i8;
                        z3 = z119;
                        j8 = jLongValue;
                        z4 = zBooleanValue;
                        r16 = r11;
                        i4 = i9;
                        z = z11;
                        z5 = z12;
                        r4 = r54;
                        i3 = 0;
                        r7 = r8;
                        fVar = fVar3;
                        r13 = r14;
                        r37 = r38;
                    } else {
                        z14 = z13;
                    }
                    j11 = j3 & j6;
                    if (j11 != 0) {
                        if (nVar != null) {
                            zF = nVar.f();
                        } else {
                            zF = false;
                        }
                        if (j11 != 0) {
                            if (zF) {
                                j3 |= j5;
                            } else {
                                j3 |= 655360;
                            }
                        }
                    } else {
                        zF = false;
                    }
                    if ((j3 & j4) != 0) {
                        if (nVar != null) {
                            r5 = nVar.G;
                        } else {
                            r5 = r38;
                        }
                        T(9, r5);
                        r3 = r5;
                    } else {
                        r3 = r38;
                    }
                    if ((j3 & 28672) != 0) {
                        if (nVar != null) {
                            r2 = nVar.y;
                        } else {
                            r2 = r38;
                        }
                        r55 = r3;
                        R(12, r2);
                        r54 = r55;
                        if (r2 != 0) {
                            boolean z1110 = z12;
                            i3 = r2.b;
                            j8 = jLongValue;
                            r16 = r11;
                            i4 = i9;
                            z5 = z1110;
                            boolean z1111 = z14;
                            i6 = i8;
                            z3 = z1111;
                            z4 = zBooleanValue;
                            z = z11;
                            r4 = r55;
                            r7 = r8;
                            fVar = fVar3;
                            r13 = r14;
                            r37 = r38;
                        }
                    } else {
                        r54 = r3;
                    }
                    boolean z1112 = z14;
                    i6 = i8;
                    z3 = z1112;
                    j8 = jLongValue;
                    z4 = zBooleanValue;
                    r16 = r11;
                    i4 = i9;
                    z = z11;
                    z5 = z12;
                    r4 = r54;
                    i3 = 0;
                    r7 = r8;
                    fVar = fVar3;
                    r13 = r14;
                    r37 = r38;
                } else {
                    j3 = j2;
                }
                if ((j3 & j7) != 0) {
                    if (nVar != null) {
                        r6 = nVar.D;
                    } else {
                        r6 = r38;
                    }
                    z14 = z13;
                    R(7, r6);
                    if (r6 != 0) {
                    }
                    j11 = j3 & j6;
                    if (j11 != 0) {
                        if (nVar != null) {
                            zF = nVar.f();
                        } else {
                            zF = false;
                        }
                        if (j11 != 0) {
                            if (zF) {
                                j3 |= j5;
                            } else {
                                j3 |= 655360;
                            }
                        }
                    } else {
                        zF = false;
                    }
                    if ((j3 & j4) != 0) {
                        if (nVar != null) {
                            r5 = nVar.G;
                        } else {
                            r5 = r38;
                        }
                        T(9, r5);
                        r3 = r5;
                    } else {
                        r3 = r38;
                    }
                    if ((j3 & 28672) != 0) {
                        if (nVar != null) {
                            r2 = nVar.y;
                        } else {
                            r2 = r38;
                        }
                        r55 = r3;
                        R(12, r2);
                        r54 = r55;
                        if (r2 != 0) {
                            boolean z1113 = z12;
                            i3 = r2.b;
                            j8 = jLongValue;
                            r16 = r11;
                            i4 = i9;
                            z5 = z1113;
                            boolean z1114 = z14;
                            i6 = i8;
                            z3 = z1114;
                            z4 = zBooleanValue;
                            z = z11;
                            r4 = r55;
                            r7 = r8;
                            fVar = fVar3;
                            r13 = r14;
                            r37 = r38;
                        }
                    } else {
                        r54 = r3;
                    }
                    boolean z1115 = z14;
                    i6 = i8;
                    z3 = z1115;
                    j8 = jLongValue;
                    z4 = zBooleanValue;
                    r16 = r11;
                    i4 = i9;
                    z = z11;
                    z5 = z12;
                    r4 = r54;
                    i3 = 0;
                    r7 = r8;
                    fVar = fVar3;
                    r13 = r14;
                    r37 = r38;
                } else {
                    z14 = z13;
                }
                j11 = j3 & j6;
                if (j11 != 0) {
                    if (nVar != null) {
                        zF = nVar.f();
                    } else {
                        zF = false;
                    }
                    if (j11 != 0) {
                        if (zF) {
                            j3 |= j5;
                        } else {
                            j3 |= 655360;
                        }
                    }
                } else {
                    zF = false;
                }
                if ((j3 & j4) != 0) {
                    if (nVar != null) {
                        r5 = nVar.G;
                    } else {
                        r5 = r38;
                    }
                    T(9, r5);
                    r3 = r5;
                } else {
                    r3 = r38;
                }
                if ((j3 & 28672) != 0) {
                    if (nVar != null) {
                        r2 = nVar.y;
                    } else {
                        r2 = r38;
                    }
                    r55 = r3;
                    R(12, r2);
                    r54 = r55;
                    if (r2 != 0) {
                        boolean z1116 = z12;
                        i3 = r2.b;
                        j8 = jLongValue;
                        r16 = r11;
                        i4 = i9;
                        z5 = z1116;
                        boolean z1117 = z14;
                        i6 = i8;
                        z3 = z1117;
                        z4 = zBooleanValue;
                        z = z11;
                        r4 = r55;
                        r7 = r8;
                        fVar = fVar3;
                        r13 = r14;
                        r37 = r38;
                    }
                } else {
                    r54 = r3;
                }
                boolean z1118 = z14;
                i6 = i8;
                z3 = z1118;
                j8 = jLongValue;
                z4 = zBooleanValue;
                r16 = r11;
                i4 = i9;
                z = z11;
                z5 = z12;
                r4 = r54;
                i3 = 0;
                r7 = r8;
                fVar = fVar3;
                r13 = r14;
                r37 = r38;
            } else {
                fVar2 = null;
            }
            fVar3 = fVar2;
            r38 = fVar2;
            if ((j2 & 27912) != 0) {
                j4 = 25088;
                if (nVar != null) {
                    r18 = nVar.f63566d;
                } else {
                    r18 = r38;
                }
                if ((j2 & 25608) != 0) {
                    if (r18 != 0) {
                        ObservableBoolean observableBooleanF2 = r18.f();
                        j5 = 1310720;
                        cVar = this.D;
                        cVar2 = cVar;
                        if (cVar == null) {
                            c cVar8 = new c(0);
                            this.D = cVar8;
                            cVar2 = cVar8;
                        }
                        cVar2.b = r18;
                        r112 = observableBooleanF2;
                        r111 = cVar2;
                        D = r18.d();
                    } else {
                        j5 = 1310720;
                        ?? r116 = r38;
                        ?? r117 = r116;
                        D = r117;
                        r112 = r116;
                        r111 = r117;
                    }
                    j6 = 24580;
                    R(3, r112);
                    R(10, D);
                    if (r112 != 0) {
                        z12 = r112.b;
                    } else {
                        z12 = false;
                    }
                    if (D != 0) {
                        i8 = D.b;
                        r19 = r111;
                    } else {
                        i8 = 0;
                        r19 = r111;
                    }
                } else {
                    j5 = 1310720;
                    j6 = 24580;
                    z12 = false;
                    i8 = 0;
                    r19 = r38;
                }
                if ((j2 & 24576) != 0) {
                    r110 = r38;
                } else {
                    r110 = r38;
                }
                if ((j2 & 24832) == 0) {
                    i5 = 0;
                } else {
                    if (r18 != 0) {
                        G = r18.g();
                    } else {
                        G = r38;
                    }
                    R(8, G);
                    if (G != 0) {
                        i5 = G.b;
                    } else {
                        i5 = 0;
                    }
                }
                if ((j2 & 26624) == 0) {
                    z11 = false;
                    r11 = r19;
                    r14 = r110;
                } else {
                    if (r18 != 0) {
                        I = r18.i();
                    } else {
                        I = r38;
                    }
                    R(11, I);
                    if (I != 0) {
                        z11 = I.b;
                        r11 = r19;
                        r14 = r110;
                    } else {
                        z11 = false;
                        r11 = r19;
                        r14 = r110;
                    }
                }
            } else {
                j4 = 25088;
                j5 = 1310720;
                j6 = 24580;
                z11 = false;
                z12 = false;
                i8 = 0;
                i5 = 0;
                ?? r118 = r38;
                r14 = r118;
                r11 = r118;
            }
            if ((j2 & 24656) != 0) {
                if (nVar != null) {
                    ObservableBoolean observableBoolean2 = nVar.J;
                    r15 = nVar.N;
                    r12 = observableBoolean2;
                } else {
                    ?? r21 = r38;
                    r12 = r21;
                    r15 = r21;
                }
                j7 = 24704;
                R(4, r12);
                R(6, r15);
                if (r12 != 0) {
                    z2 = r12.b;
                } else {
                    z2 = false;
                }
                if (r15 != 0) {
                    r17 = (Long) r15.e();
                } else {
                    r17 = r38;
                }
                if (r17 == 0) {
                    jLongValue = r17.longValue();
                }
                if ((j2 & 24576) != 0) {
                    r8 = r38;
                    zBooleanValue = false;
                } else {
                    r8 = r38;
                    zBooleanValue = false;
                }
                if ((j2 & 24608) != 0) {
                    j3 = j2;
                    if (nVar != null) {
                        r9 = nVar.Q;
                    } else {
                        r9 = r38;
                    }
                    R(5, r9);
                    if (r9 != 0) {
                    }
                    if ((j3 & j7) != 0) {
                        if (nVar != null) {
                            r6 = nVar.D;
                        } else {
                            r6 = r38;
                        }
                        z14 = z13;
                        R(7, r6);
                        if (r6 != 0) {
                        }
                        j11 = j3 & j6;
                        if (j11 != 0) {
                            if (nVar != null) {
                                zF = nVar.f();
                            } else {
                                zF = false;
                            }
                            if (j11 != 0) {
                                if (zF) {
                                    j3 |= j5;
                                } else {
                                    j3 |= 655360;
                                }
                            }
                        } else {
                            zF = false;
                        }
                        if ((j3 & j4) != 0) {
                            if (nVar != null) {
                                r5 = nVar.G;
                            } else {
                                r5 = r38;
                            }
                            T(9, r5);
                            r3 = r5;
                        } else {
                            r3 = r38;
                        }
                        if ((j3 & 28672) != 0) {
                            if (nVar != null) {
                                r2 = nVar.y;
                            } else {
                                r2 = r38;
                            }
                            r55 = r3;
                            R(12, r2);
                            r54 = r55;
                            if (r2 != 0) {
                                boolean z1119 = z12;
                                i3 = r2.b;
                                j8 = jLongValue;
                                r16 = r11;
                                i4 = i9;
                                z5 = z1119;
                                boolean z11110 = z14;
                                i6 = i8;
                                z3 = z11110;
                                z4 = zBooleanValue;
                                z = z11;
                                r4 = r55;
                                r7 = r8;
                                fVar = fVar3;
                                r13 = r14;
                                r37 = r38;
                            }
                        } else {
                            r54 = r3;
                        }
                        boolean z11111 = z14;
                        i6 = i8;
                        z3 = z11111;
                        j8 = jLongValue;
                        z4 = zBooleanValue;
                        r16 = r11;
                        i4 = i9;
                        z = z11;
                        z5 = z12;
                        r4 = r54;
                        i3 = 0;
                        r7 = r8;
                        fVar = fVar3;
                        r13 = r14;
                        r37 = r38;
                    } else {
                        z14 = z13;
                    }
                    j11 = j3 & j6;
                    if (j11 != 0) {
                        if (nVar != null) {
                            zF = nVar.f();
                        } else {
                            zF = false;
                        }
                        if (j11 != 0) {
                            if (zF) {
                                j3 |= j5;
                            } else {
                                j3 |= 655360;
                            }
                        }
                    } else {
                        zF = false;
                    }
                    if ((j3 & j4) != 0) {
                        if (nVar != null) {
                            r5 = nVar.G;
                        } else {
                            r5 = r38;
                        }
                        T(9, r5);
                        r3 = r5;
                    } else {
                        r3 = r38;
                    }
                    if ((j3 & 28672) != 0) {
                        if (nVar != null) {
                            r2 = nVar.y;
                        } else {
                            r2 = r38;
                        }
                        r55 = r3;
                        R(12, r2);
                        r54 = r55;
                        if (r2 != 0) {
                            boolean z11112 = z12;
                            i3 = r2.b;
                            j8 = jLongValue;
                            r16 = r11;
                            i4 = i9;
                            z5 = z11112;
                            boolean z11113 = z14;
                            i6 = i8;
                            z3 = z11113;
                            z4 = zBooleanValue;
                            z = z11;
                            r4 = r55;
                            r7 = r8;
                            fVar = fVar3;
                            r13 = r14;
                            r37 = r38;
                        }
                    } else {
                        r54 = r3;
                    }
                    boolean z11114 = z14;
                    i6 = i8;
                    z3 = z11114;
                    j8 = jLongValue;
                    z4 = zBooleanValue;
                    r16 = r11;
                    i4 = i9;
                    z = z11;
                    z5 = z12;
                    r4 = r54;
                    i3 = 0;
                    r7 = r8;
                    fVar = fVar3;
                    r13 = r14;
                    r37 = r38;
                } else {
                    j3 = j2;
                }
                if ((j3 & j7) != 0) {
                    if (nVar != null) {
                        r6 = nVar.D;
                    } else {
                        r6 = r38;
                    }
                    z14 = z13;
                    R(7, r6);
                    if (r6 != 0) {
                    }
                    j11 = j3 & j6;
                    if (j11 != 0) {
                        if (nVar != null) {
                            zF = nVar.f();
                        } else {
                            zF = false;
                        }
                        if (j11 != 0) {
                            if (zF) {
                                j3 |= j5;
                            } else {
                                j3 |= 655360;
                            }
                        }
                    } else {
                        zF = false;
                    }
                    if ((j3 & j4) != 0) {
                        if (nVar != null) {
                            r5 = nVar.G;
                        } else {
                            r5 = r38;
                        }
                        T(9, r5);
                        r3 = r5;
                    } else {
                        r3 = r38;
                    }
                    if ((j3 & 28672) != 0) {
                        if (nVar != null) {
                            r2 = nVar.y;
                        } else {
                            r2 = r38;
                        }
                        r55 = r3;
                        R(12, r2);
                        r54 = r55;
                        if (r2 != 0) {
                            boolean z11115 = z12;
                            i3 = r2.b;
                            j8 = jLongValue;
                            r16 = r11;
                            i4 = i9;
                            z5 = z11115;
                            boolean z11116 = z14;
                            i6 = i8;
                            z3 = z11116;
                            z4 = zBooleanValue;
                            z = z11;
                            r4 = r55;
                            r7 = r8;
                            fVar = fVar3;
                            r13 = r14;
                            r37 = r38;
                        }
                    } else {
                        r54 = r3;
                    }
                    boolean z11117 = z14;
                    i6 = i8;
                    z3 = z11117;
                    j8 = jLongValue;
                    z4 = zBooleanValue;
                    r16 = r11;
                    i4 = i9;
                    z = z11;
                    z5 = z12;
                    r4 = r54;
                    i3 = 0;
                    r7 = r8;
                    fVar = fVar3;
                    r13 = r14;
                    r37 = r38;
                } else {
                    z14 = z13;
                }
                j11 = j3 & j6;
                if (j11 != 0) {
                    if (nVar != null) {
                        zF = nVar.f();
                    } else {
                        zF = false;
                    }
                    if (j11 != 0) {
                        if (zF) {
                            j3 |= j5;
                        } else {
                            j3 |= 655360;
                        }
                    }
                } else {
                    zF = false;
                }
                if ((j3 & j4) != 0) {
                    if (nVar != null) {
                        r5 = nVar.G;
                    } else {
                        r5 = r38;
                    }
                    T(9, r5);
                    r3 = r5;
                } else {
                    r3 = r38;
                }
                if ((j3 & 28672) != 0) {
                    if (nVar != null) {
                        r2 = nVar.y;
                    } else {
                        r2 = r38;
                    }
                    r55 = r3;
                    R(12, r2);
                    r54 = r55;
                    if (r2 != 0) {
                        boolean z11118 = z12;
                        i3 = r2.b;
                        j8 = jLongValue;
                        r16 = r11;
                        i4 = i9;
                        z5 = z11118;
                        boolean z11119 = z14;
                        i6 = i8;
                        z3 = z11119;
                        z4 = zBooleanValue;
                        z = z11;
                        r4 = r55;
                        r7 = r8;
                        fVar = fVar3;
                        r13 = r14;
                        r37 = r38;
                    }
                } else {
                    r54 = r3;
                }
                boolean z111110 = z14;
                i6 = i8;
                z3 = z111110;
                j8 = jLongValue;
                z4 = zBooleanValue;
                r16 = r11;
                i4 = i9;
                z = z11;
                z5 = z12;
                r4 = r54;
                i3 = 0;
                r7 = r8;
                fVar = fVar3;
                r13 = r14;
                r37 = r38;
            } else {
                j7 = 24704;
                z2 = false;
            }
            jLongValue = 0;
            if ((j2 & 24576) != 0) {
                r8 = r38;
                zBooleanValue = false;
            } else {
                r8 = r38;
                zBooleanValue = false;
            }
            if ((j2 & 24608) != 0) {
                j3 = j2;
                if (nVar != null) {
                    r9 = nVar.Q;
                } else {
                    r9 = r38;
                }
                R(5, r9);
                if (r9 != 0) {
                }
                if ((j3 & j7) != 0) {
                    if (nVar != null) {
                        r6 = nVar.D;
                    } else {
                        r6 = r38;
                    }
                    z14 = z13;
                    R(7, r6);
                    if (r6 != 0) {
                    }
                    j11 = j3 & j6;
                    if (j11 != 0) {
                        if (nVar != null) {
                            zF = nVar.f();
                        } else {
                            zF = false;
                        }
                        if (j11 != 0) {
                            if (zF) {
                                j3 |= j5;
                            } else {
                                j3 |= 655360;
                            }
                        }
                    } else {
                        zF = false;
                    }
                    if ((j3 & j4) != 0) {
                        if (nVar != null) {
                            r5 = nVar.G;
                        } else {
                            r5 = r38;
                        }
                        T(9, r5);
                        r3 = r5;
                    } else {
                        r3 = r38;
                    }
                    if ((j3 & 28672) != 0) {
                        if (nVar != null) {
                            r2 = nVar.y;
                        } else {
                            r2 = r38;
                        }
                        r55 = r3;
                        R(12, r2);
                        r54 = r55;
                        if (r2 != 0) {
                            boolean z111111 = z12;
                            i3 = r2.b;
                            j8 = jLongValue;
                            r16 = r11;
                            i4 = i9;
                            z5 = z111111;
                            boolean z111112 = z14;
                            i6 = i8;
                            z3 = z111112;
                            z4 = zBooleanValue;
                            z = z11;
                            r4 = r55;
                            r7 = r8;
                            fVar = fVar3;
                            r13 = r14;
                            r37 = r38;
                        }
                    } else {
                        r54 = r3;
                    }
                    boolean z111113 = z14;
                    i6 = i8;
                    z3 = z111113;
                    j8 = jLongValue;
                    z4 = zBooleanValue;
                    r16 = r11;
                    i4 = i9;
                    z = z11;
                    z5 = z12;
                    r4 = r54;
                    i3 = 0;
                    r7 = r8;
                    fVar = fVar3;
                    r13 = r14;
                    r37 = r38;
                } else {
                    z14 = z13;
                }
                j11 = j3 & j6;
                if (j11 != 0) {
                    if (nVar != null) {
                        zF = nVar.f();
                    } else {
                        zF = false;
                    }
                    if (j11 != 0) {
                        if (zF) {
                            j3 |= j5;
                        } else {
                            j3 |= 655360;
                        }
                    }
                } else {
                    zF = false;
                }
                if ((j3 & j4) != 0) {
                    if (nVar != null) {
                        r5 = nVar.G;
                    } else {
                        r5 = r38;
                    }
                    T(9, r5);
                    r3 = r5;
                } else {
                    r3 = r38;
                }
                if ((j3 & 28672) != 0) {
                    if (nVar != null) {
                        r2 = nVar.y;
                    } else {
                        r2 = r38;
                    }
                    r55 = r3;
                    R(12, r2);
                    r54 = r55;
                    if (r2 != 0) {
                        boolean z111114 = z12;
                        i3 = r2.b;
                        j8 = jLongValue;
                        r16 = r11;
                        i4 = i9;
                        z5 = z111114;
                        boolean z111115 = z14;
                        i6 = i8;
                        z3 = z111115;
                        z4 = zBooleanValue;
                        z = z11;
                        r4 = r55;
                        r7 = r8;
                        fVar = fVar3;
                        r13 = r14;
                        r37 = r38;
                    }
                } else {
                    r54 = r3;
                }
                boolean z111116 = z14;
                i6 = i8;
                z3 = z111116;
                j8 = jLongValue;
                z4 = zBooleanValue;
                r16 = r11;
                i4 = i9;
                z = z11;
                z5 = z12;
                r4 = r54;
                i3 = 0;
                r7 = r8;
                fVar = fVar3;
                r13 = r14;
                r37 = r38;
            } else {
                j3 = j2;
            }
            if ((j3 & j7) != 0) {
                if (nVar != null) {
                    r6 = nVar.D;
                } else {
                    r6 = r38;
                }
                z14 = z13;
                R(7, r6);
                if (r6 != 0) {
                }
                j11 = j3 & j6;
                if (j11 != 0) {
                    if (nVar != null) {
                        zF = nVar.f();
                    } else {
                        zF = false;
                    }
                    if (j11 != 0) {
                        if (zF) {
                            j3 |= j5;
                        } else {
                            j3 |= 655360;
                        }
                    }
                } else {
                    zF = false;
                }
                if ((j3 & j4) != 0) {
                    if (nVar != null) {
                        r5 = nVar.G;
                    } else {
                        r5 = r38;
                    }
                    T(9, r5);
                    r3 = r5;
                } else {
                    r3 = r38;
                }
                if ((j3 & 28672) != 0) {
                    if (nVar != null) {
                        r2 = nVar.y;
                    } else {
                        r2 = r38;
                    }
                    r55 = r3;
                    R(12, r2);
                    r54 = r55;
                    if (r2 != 0) {
                        boolean z111117 = z12;
                        i3 = r2.b;
                        j8 = jLongValue;
                        r16 = r11;
                        i4 = i9;
                        z5 = z111117;
                        boolean z111118 = z14;
                        i6 = i8;
                        z3 = z111118;
                        z4 = zBooleanValue;
                        z = z11;
                        r4 = r55;
                        r7 = r8;
                        fVar = fVar3;
                        r13 = r14;
                        r37 = r38;
                    }
                } else {
                    r54 = r3;
                }
                boolean z111119 = z14;
                i6 = i8;
                z3 = z111119;
                j8 = jLongValue;
                z4 = zBooleanValue;
                r16 = r11;
                i4 = i9;
                z = z11;
                z5 = z12;
                r4 = r54;
                i3 = 0;
                r7 = r8;
                fVar = fVar3;
                r13 = r14;
                r37 = r38;
            } else {
                z14 = z13;
            }
            j11 = j3 & j6;
            if (j11 != 0) {
                if (nVar != null) {
                    zF = nVar.f();
                } else {
                    zF = false;
                }
                if (j11 != 0) {
                    if (zF) {
                        j3 |= j5;
                    } else {
                        j3 |= 655360;
                    }
                }
            } else {
                zF = false;
            }
            if ((j3 & j4) != 0) {
                if (nVar != null) {
                    r5 = nVar.G;
                } else {
                    r5 = r38;
                }
                T(9, r5);
                r3 = r5;
            } else {
                r3 = r38;
            }
            if ((j3 & 28672) != 0) {
                if (nVar != null) {
                    r2 = nVar.y;
                } else {
                    r2 = r38;
                }
                r55 = r3;
                R(12, r2);
                r54 = r55;
                if (r2 != 0) {
                    boolean z1111110 = z12;
                    i3 = r2.b;
                    j8 = jLongValue;
                    r16 = r11;
                    i4 = i9;
                    z5 = z1111110;
                    boolean z1111111 = z14;
                    i6 = i8;
                    z3 = z1111111;
                    z4 = zBooleanValue;
                    z = z11;
                    r4 = r55;
                    r7 = r8;
                    fVar = fVar3;
                    r13 = r14;
                    r37 = r38;
                }
            } else {
                r54 = r3;
            }
            boolean z1111112 = z14;
            i6 = i8;
            z3 = z1111112;
            j8 = jLongValue;
            z4 = zBooleanValue;
            r16 = r11;
            i4 = i9;
            z = z11;
            z5 = z12;
            r4 = r54;
            i3 = 0;
            r7 = r8;
            fVar = fVar3;
            r13 = r14;
            r37 = r38;
        } else {
            j3 = j2;
            r37 = 0;
            j4 = 25088;
            j5 = 1310720;
            j6 = 24580;
            j7 = 24704;
            j8 = 0;
            r4 = 0;
            r7 = 0;
            fVar = null;
            r13 = 0;
            r16 = 0;
            z = false;
            i2 = 0;
            z2 = false;
            i3 = 0;
            i4 = 0;
            z3 = false;
            i5 = 0;
            z4 = false;
            i6 = 0;
            zF = false;
            z5 = false;
        }
        ?? r58 = (j3 & 16384) != 0 ? (HashMap) m.f63498a.getF87262a() : r37;
        if ((j3 & j5) != 0) {
            if ((j3 & 262144) != 0) {
                i7 = i3;
                ?? r119 = nVar != null ? nVar.A : r37;
                z6 = z3;
                R(2, r119);
                boolean z20 = r119 != 0 ? r119.b : false;
                j9 = j3 & FileUtils.ONE_MB;
                z8 = z20;
                if (j9 != 0) {
                    if (nVar != null) {
                        r10 = nVar.w;
                    } else {
                        r10 = r37;
                    }
                    if (r10 != 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (j9 != 0) {
                        if (z7) {
                            j10 = 65536;
                        } else {
                            j10 = 32768;
                        }
                        j3 |= j10;
                    }
                } else {
                    r10 = r37;
                    z7 = false;
                }
            } else {
                i7 = i3;
                z6 = z3;
            }
            j9 = j3 & FileUtils.ONE_MB;
            z8 = z20;
            if (j9 != 0) {
                if (nVar != null) {
                    r10 = nVar.w;
                } else {
                    r10 = r37;
                }
                if (r10 != 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (j9 != 0) {
                    if (z7) {
                        j10 = 65536;
                    } else {
                        j10 = 32768;
                    }
                    j3 |= j10;
                }
            } else {
                r10 = r37;
                z7 = false;
            }
        } else {
            i7 = i3;
            z6 = z3;
            r10 = r37;
            z7 = false;
            z8 = false;
        }
        long j12 = j3 & j6;
        if (j12 != 0) {
            if (!zF) {
                z8 = false;
            }
            z9 = z8;
        } else {
            z9 = false;
        }
        ?? ValueOf = r37;
        if ((j3 & FileUtils.ONE_MB) != 0) {
            ValueOf = Integer.valueOf(z7 ? r10.intValue() : 0);
        }
        if (j12 != 0) {
            iIntValue = zF ? ValueOf.intValue() : 0;
        } else {
            iIntValue = 0;
        }
        if ((j3 & 26624) != 0) {
            com.facebook.appevents.c.z0(this.w, z);
        }
        if ((j3 & 24656) != 0) {
            ConstraintLayout constraintLayout = this.x;
            constraintLayout.getClass();
            androidx.transition.g gVar = new androidx.transition.g();
            gVar.f12134c = j8;
            int id = constraintLayout.getId();
            if (id != 0) {
                gVar.f12136e.add(Integer.valueOf(id));
            }
            ViewParent parent = constraintLayout.getParent();
            parent.getClass();
            androidx.transition.z.a((ViewGroup) parent, gVar);
            constraintLayout.setVisibility(z2 ? 0 : 8);
        }
        if ((j3 & 24576) != 0) {
            com.facebook.appevents.c.z0(this.B, z4);
            com.facebook.appevents.c.X(this.y, r13);
            in.swiggy.android.mvvm.bindingadapters.b.x0(this.y, r7);
        }
        if ((j3 & 24592) != 0) {
            com.facebook.appevents.c.z0(this.y, z2);
        }
        if ((j3 & 24577) != 0) {
            RecyclerView recyclerView = this.y;
            recyclerView.getClass();
            recyclerView.setBackgroundColor(i2);
        }
        if ((j3 & j7) != 0) {
            RecyclerView recyclerView2 = this.y;
            recyclerView2.getClass();
            recyclerView2.setPaddingRelative(i4, recyclerView2.getPaddingTop(), recyclerView2.getPaddingEnd(), recyclerView2.getPaddingBottom());
        }
        if ((j3 & 24832) != 0) {
            RecyclerView recyclerView3 = this.y;
            recyclerView3.getClass();
            if (i5 > 0) {
                recyclerView3.setLayoutAnimation(AnimationUtils.loadLayoutAnimation(recyclerView3.getContext(), i5));
                recyclerView3.startLayoutAnimation();
            }
        }
        if ((j3 & 16384) != 0) {
            in.swiggy.android.g.a(this.y);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.y, r58, false, false, null, null, 0, 0, null, false, null);
        }
        if ((j3 & 24578) != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.o0(this.y, fVar);
        }
        if ((j3 & j4) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.y, r4);
        }
        if ((j3 & 24608) != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.q0(this.y, z6);
        }
        if ((j3 & 28672) != 0) {
            in.swiggy.android.widget.list.expandable.cta.di.a.K(this.y, nVar, i7, false);
        }
        if (j12 != 0) {
            in.swiggy.android.widget.list.expandable.cta.di.a.L(this.y, iIntValue, z9);
        }
        if ((j3 & 24584) != 0) {
            z10 = z5;
            com.facebook.appevents.c.z0(this.z, z10);
        } else {
            z10 = z5;
        }
        if ((j3 & 25608) != 0) {
            View view = this.z;
            view.getClass();
            if (!z10 || i6 <= 0) {
                return;
            }
            int i10 = i6;
            ViewPropertyAnimator viewPropertyAnimatorTranslationX = view.animate().setStartDelay(10L).setDuration((long) (((double) i10) * 1.6d)).setInterpolator(new LinearInterpolator()).translationX(i10);
            viewPropertyAnimatorTranslationX.getClass();
            viewPropertyAnimatorTranslationX.withEndAction(new in.swiggy.android.searchcommons.a(view, i10, r16, 0));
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
            this.E = 16384L;
        }
        C();
    }
}
