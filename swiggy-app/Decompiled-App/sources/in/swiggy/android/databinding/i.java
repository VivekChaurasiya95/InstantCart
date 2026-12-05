package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends androidx.databinding.z {
    public static final androidx.work.impl.model.z E;
    public static final SparseIntArray F;
    public final ConstraintLayout A;
    public final n1 B;
    public in.swiggy.android.discovery.reorder.u C;
    public long D;
    public final AppCompatImageView w;
    public final in.swiggy.android.foodcartcommons.databinding.a x;
    public final DlsTextView y;
    public final RecyclerView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(7);
        E = zVar;
        zVar.Q(0, new String[]{"item_searchbar_on_reorder", "food_cart_crouton_wrapper"}, new int[]{4, 5}, new int[]{in.swiggy.android.t.item_searchbar_on_reorder, in.swiggy.android.foodcartcommons.d.food_cart_crouton_wrapper});
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.title, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(androidx.databinding.g gVar, View view) {
        super(9, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, E, F);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        in.swiggy.android.foodcartcommons.databinding.a aVar = (in.swiggy.android.foodcartcommons.databinding.a) objArrX[5];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        RecyclerView recyclerView = (RecyclerView) objArrX[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        n1 n1Var = (n1) objArrX[4];
        this.w = appCompatImageView;
        this.x = aVar;
        this.y = dlsTextView;
        this.z = recyclerView;
        this.A = constraintLayout;
        this.B = n1Var;
        this.D = -1L;
        appCompatImageView.setTag(null);
        if (aVar != null) {
            aVar.f10148k = this;
        }
        dlsTextView.setTag(null);
        recyclerView.setTag(null);
        constraintLayout.setTag(null);
        if (n1Var != null) {
            n1Var.f10148k = this;
        }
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
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.B.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.C = (in.swiggy.android.discovery.reorder.u) obj;
        synchronized (this) {
            this.D |= 512;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0137  */
    /* JADX WARN: Code duplicated, block: B:102:0x013c  */
    /* JADX WARN: Code duplicated, block: B:105:0x0145  */
    /* JADX WARN: Code duplicated, block: B:107:0x0153  */
    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    /* JADX WARN: Code duplicated, block: B:36:0x006d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x006f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0072  */
    /* JADX WARN: Code duplicated, block: B:41:0x007b  */
    /* JADX WARN: Code duplicated, block: B:42:0x007e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0081 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x0083  */
    /* JADX WARN: Code duplicated, block: B:47:0x0088  */
    /* JADX WARN: Code duplicated, block: B:50:0x008e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0090 A[PHI: r2
  0x0090: PHI (r2v10 long) = (r2v0 long), (r2v11 long) binds: [B:35:0x006b, B:48:0x008b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:92:0x0121 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0123  */
    /* JADX WARN: Code duplicated, block: B:94:0x0126  */
    /* JADX WARN: Code duplicated, block: B:96:0x012d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0135 A[DONT_INVERT] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [in.swiggy.android.commonsui.bindingadapters.h] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [dagger.a] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [in.swiggy.android.feature.search.j0] */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v6, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v2, types: [in.swiggy.android.listingkit.interfaces.l] */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8, types: [androidx.databinding.q] */
    /* JADX WARN: Type inference failed for: r37v0 */
    /* JADX WARN: Type inference failed for: r37v1, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r37v2 */
    /* JADX WARN: Type inference failed for: r47v0, types: [androidx.databinding.z, in.swiggy.android.databinding.i] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r9v23 */
    @Override // androidx.databinding.z
    public final void g() throws Throwable {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        ?? r5;
        in.swiggy.android.feature.landing.viewmodel.k0 k0VarS3;
        ?? r10;
        ?? r13;
        ?? r14;
        ?? r15;
        ?? r37;
        boolean z;
        int i2;
        boolean z2;
        int i3;
        boolean z3;
        int i4;
        Throwable th;
        Object objB;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        ?? r16;
        long j7;
        ?? r4;
        ?? r17;
        Object obj5;
        ?? r12;
        ?? r11;
        Object obj6;
        Object obj7;
        long j8;
        ObservableBoolean observableBoolean;
        boolean z4;
        long j9;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.discovery.reorder.u uVar = this.C;
        long j10 = 1552;
        if ((2037 & j2) != 0) {
            if ((j2 & 1537) == 0) {
                i4 = 0;
            } else {
                ObservableInt observableInt = uVar != null ? uVar.H : null;
                R(0, observableInt);
                if (observableInt != null) {
                    i4 = observableInt.b;
                } else {
                    i4 = 0;
                }
            }
            if ((j2 & 1796) != 0) {
                k0VarS3 = uVar != null ? uVar.S3() : null;
                th = null;
                if ((j2 & 1540) != 0) {
                    j4 = 1664;
                    ObservableBoolean observableBoolean2 = k0VarS3 != null ? k0VarS3.k2 : null;
                    R(2, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z2 = observableBoolean2.b;
                    }
                    j8 = j2 & 1792;
                    j5 = 1600;
                    if (j8 == 0) {
                        i3 = 0;
                    } else {
                        if (k0VarS3 != null) {
                            observableBoolean = k0VarS3.L;
                        } else {
                            observableBoolean = null;
                        }
                        R(8, observableBoolean);
                        if (observableBoolean != null) {
                            z4 = observableBoolean.b;
                        } else {
                            z4 = false;
                        }
                        if (j8 != 0) {
                            if (z4) {
                                j9 = 4096;
                            } else {
                                j9 = 2048;
                            }
                            j2 |= j9;
                        }
                        if (z4) {
                            i3 = 0;
                        } else {
                            i3 = -2;
                        }
                    }
                } else {
                    j4 = 1664;
                }
                z2 = false;
                j8 = j2 & 1792;
                j5 = 1600;
                if (j8 == 0) {
                    i3 = 0;
                } else {
                    if (k0VarS3 != null) {
                        observableBoolean = k0VarS3.L;
                    } else {
                        observableBoolean = null;
                    }
                    R(8, observableBoolean);
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                    } else {
                        z4 = false;
                    }
                    if (j8 != 0) {
                        if (z4) {
                            j9 = 4096;
                        } else {
                            j9 = 2048;
                        }
                        j2 |= j9;
                    }
                    if (z4) {
                        i3 = 0;
                    } else {
                        i3 = -2;
                    }
                }
            } else {
                th = null;
                j4 = 1664;
                j5 = 1600;
                z2 = false;
                i3 = 0;
                k0VarS3 = null;
            }
            if ((j2 & 1536) != 0) {
                if (uVar != null) {
                    in.swiggy.android.discovery.reorder.s sVar = uVar.C;
                    in.swiggy.android.listingkit.f fVar = uVar.E;
                    j6 = 1568;
                    dagger.a aVar = uVar.r;
                    obj7 = sVar;
                    obj6 = fVar;
                    r11 = aVar;
                    if (aVar == null) {
                        Intrinsics.l("searchViewProvider");
                        throw th;
                    }
                } else {
                    j6 = 1568;
                    Throwable th2 = th;
                    Throwable th3 = th2;
                    r11 = th3;
                    obj7 = th2;
                    obj6 = th3;
                }
                ?? r18 = r11 != 0 ? (in.swiggy.android.feature.search.j0) r11.get() : th;
                if (r18 != 0) {
                    obj2 = obj7;
                    obj = obj6;
                    objB = r18.b();
                } else {
                    objB = th;
                    obj2 = obj7;
                    obj = obj6;
                }
            } else {
                j6 = 1568;
                Throwable th4 = th;
                Throwable th5 = th4;
                objB = th5;
                obj2 = th4;
                obj = th5;
            }
            if ((j2 & 1552) != 0) {
                if (uVar != null) {
                    r12 = uVar.G;
                    obj5 = uVar.z;
                } else {
                    Throwable th6 = th;
                    obj5 = th6;
                    r12 = th6;
                }
                R(4, r12);
                if (r12 != 0) {
                    z3 = r12.b;
                    obj3 = obj5;
                } else {
                    z3 = false;
                    obj3 = obj5;
                }
            } else {
                j10 = 1552;
                z3 = false;
                obj3 = th;
            }
            if ((j2 & j6) != 0) {
                ?? r19 = uVar != null ? uVar.u : th;
                j3 = 1536;
                R(5, r19);
                if (r19 != 0) {
                    obj4 = (String) r19.e();
                }
                if ((j2 & j5) != 0) {
                    if (uVar != null) {
                        r17 = uVar.s;
                    } else {
                        r17 = th;
                    }
                    T(6, r17);
                    r16 = r17;
                } else {
                    r16 = th;
                }
                if ((j2 & j4) != 0) {
                    if (uVar != null) {
                        r4 = uVar.t;
                    } else {
                        r4 = th;
                    }
                    j7 = j2;
                    R(7, r4);
                    if (r4 != 0) {
                        i2 = i4;
                        z = r4.b;
                        j2 = j7;
                    }
                    r37 = objB;
                    r5 = obj2;
                    r10 = obj;
                    r13 = obj3;
                    r14 = obj4;
                    r15 = r16;
                } else {
                    j7 = j2;
                }
                i2 = i4;
                j2 = j7;
                z = false;
                r37 = objB;
                r5 = obj2;
                r10 = obj;
                r13 = obj3;
                r14 = obj4;
                r15 = r16;
            } else {
                j3 = 1536;
            }
            obj4 = th;
            if ((j2 & j5) != 0) {
                if (uVar != null) {
                    r17 = uVar.s;
                } else {
                    r17 = th;
                }
                T(6, r17);
                r16 = r17;
            } else {
                r16 = th;
            }
            if ((j2 & j4) != 0) {
                if (uVar != null) {
                    r4 = uVar.t;
                } else {
                    r4 = th;
                }
                j7 = j2;
                R(7, r4);
                if (r4 != 0) {
                    i2 = i4;
                    z = r4.b;
                    j2 = j7;
                }
                r37 = objB;
                r5 = obj2;
                r10 = obj;
                r13 = obj3;
                r14 = obj4;
                r15 = r16;
            } else {
                j7 = j2;
            }
            i2 = i4;
            j2 = j7;
            z = false;
            r37 = objB;
            r5 = obj2;
            r10 = obj;
            r13 = obj3;
            r14 = obj4;
            r15 = r16;
        } else {
            j10 = 1552;
            j3 = 1536;
            j4 = 1664;
            j5 = 1600;
            j6 = 1568;
            r5 = 0;
            k0VarS3 = null;
            r10 = 0;
            r13 = 0;
            r14 = 0;
            r15 = 0;
            r37 = 0;
            z = false;
            i2 = 0;
            z2 = false;
            i3 = 0;
            z3 = false;
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.o0(this.w, r5);
            this.x.Z(k0VarS3);
            in.swiggy.android.commonsui.bindingadapters.g.o0(this.z, r10);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.z, r37, true, false, null, null, 0, 0, null, false, null);
            this.B.Z(uVar);
        }
        if ((j2 & 1792) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.R(this.x.f10142e, i3);
        }
        if ((j2 & 1540) != 0) {
            com.facebook.appevents.c.z0(this.x.f10142e, z2);
        }
        if ((j2 & j6) != 0) {
            com.bumptech.glide.d.y0(this.y, r14);
        }
        if ((j2 & j4) != 0) {
            com.facebook.appevents.c.z0(this.y, z);
        }
        if ((FileUtils.ONE_KB & j2) != 0) {
            in.swiggy.android.g.a(this.z);
            kotlin.jvm.internal.u.h(this.A, true, false, false);
        }
        if ((j2 & 1537) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.B0(this.z, i2);
        }
        if ((j2 & j5) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.z, r15);
        }
        if ((j2 & j10) != 0) {
            in.swiggy.android.mxn.bindingadapters.w.u(this.z, r13, z3);
        }
        this.B.h();
        this.x.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.D != 0) {
                    return true;
                }
                return this.B.p() || this.x.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = FileUtils.ONE_KB;
        }
        this.B.t();
        this.x.t();
        C();
    }
}
