package in.swiggy.android.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.dls.componentkit.menuitem.HorizontalMenuItem;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class x0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z E;
    public final LinearLayout A;
    public final MaterialCardView B;
    public in.swiggy.android.restaurantlistingpage.repeatitems.g C;
    public long D;
    public final HorizontalMenuItem w;
    public final ConstraintLayout x;
    public final in.swiggy.android.dish.databinding.f0 y;
    public final in.swiggy.android.dish.databinding.g0 z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(6);
        E = zVar;
        zVar.Q(2, new String[]{"layout_horizontal_view_info_restaurant", "layout_horizontal_view_info_restaurant_v2"}, new int[]{4, 5}, new int[]{in.swiggy.android.dish.h.layout_horizontal_view_info_restaurant, in.swiggy.android.dish.h.layout_horizontal_view_info_restaurant_v2});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(androidx.databinding.g gVar, View view) {
        super(9, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, E, null);
        HorizontalMenuItem horizontalMenuItem = (HorizontalMenuItem) objArrX[3];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[2];
        in.swiggy.android.dish.databinding.f0 f0Var = (in.swiggy.android.dish.databinding.f0) objArrX[4];
        in.swiggy.android.dish.databinding.g0 g0Var = (in.swiggy.android.dish.databinding.g0) objArrX[5];
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        MaterialCardView materialCardView = (MaterialCardView) objArrX[0];
        this.w = horizontalMenuItem;
        this.x = constraintLayout;
        this.y = f0Var;
        this.z = g0Var;
        this.A = linearLayout;
        this.B = materialCardView;
        this.D = -1L;
        horizontalMenuItem.setTag(null);
        constraintLayout.setTag(null);
        if (f0Var != null) {
            f0Var.f10148k = this;
        }
        if (g0Var != null) {
            g0Var.f10148k = this;
        }
        linearLayout.setTag(null);
        materialCardView.setTag(null);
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
        this.y.J(lifecycleOwner);
        this.z.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.C = (in.swiggy.android.restaurantlistingpage.repeatitems.g) obj;
        synchronized (this) {
            this.D |= 512;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008a  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:77:0x0103 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x0105  */
    /* JADX WARN: Code duplicated, block: B:80:0x010a  */
    /* JADX WARN: Code duplicated, block: B:83:0x0113  */
    /* JADX WARN: Code duplicated, block: B:84:0x0116  */
    /* JADX WARN: Code duplicated, block: B:88:0x011f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0121  */
    /* JADX WARN: Code duplicated, block: B:90:0x0124  */
    /* JADX WARN: Code duplicated, block: B:93:0x012d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0135  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [com.google.android.material.shape.o] */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13, types: [androidx.databinding.ObservableFloat, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r40v0, types: [androidx.databinding.z, in.swiggy.android.databinding.x0] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        float f2;
        in.swiggy.dls.componentkit.menuitem.j jVar;
        in.swiggy.android.widget.restaurant.commons.k kVar;
        Function0 function0;
        ?? r12;
        int i2;
        int i3;
        int i4;
        boolean z;
        int i5;
        boolean z2;
        int i6;
        int i7;
        int i8;
        Function0 function1;
        boolean z3;
        Object obj;
        int iF;
        ?? r0;
        ?? r15;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.restaurantlistingpage.repeatitems.g gVar = this.C;
        long j9 = 2029 & j2;
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j9 != 0) {
            if ((j2 & 1536) != 0) {
                if (gVar != null) {
                    jVar = gVar.E;
                    function1 = null;
                    if (jVar == null) {
                        Intrinsics.l("model");
                        throw null;
                    }
                    i5 = gVar.T;
                    j5 = 1792;
                    z2 = gVar.W;
                    i6 = gVar.S;
                    j6 = 1664;
                    kVar = gVar.z;
                    if (kVar == null) {
                        Intrinsics.l("restaurantDetailsDataModel");
                        throw null;
                    }
                } else {
                    function1 = null;
                    j5 = 1792;
                    j6 = 1664;
                    i5 = 0;
                    z2 = false;
                    i6 = 0;
                    jVar = null;
                    kVar = null;
                }
                z3 = !z2;
                j7 = 1600;
                function0 = kVar != null ? kVar.b : function1;
            } else {
                function1 = null;
                j5 = 1792;
                j6 = 1664;
                j7 = 1600;
                i5 = 0;
                z2 = false;
                i6 = 0;
                z3 = false;
                jVar = null;
                kVar = null;
                function0 = null;
            }
            if ((j2 & 1537) == 0) {
                obj = function1;
            } else {
                ?? r13 = gVar != null ? gVar.V : function1;
                R(0, r13);
                if (r13 != 0) {
                    obj = (com.google.android.material.shape.o) r13.e();
                } else {
                    obj = function1;
                }
            }
            if ((j2 & 1540) != 0) {
                ?? r4 = gVar != null ? gVar.F : function1;
                j8 = 1568;
                R(2, r4);
                iF = androidx.databinding.z.F(r4 != 0 ? (Integer) r4.e() : function1);
            } else {
                j8 = 1568;
                iF = 0;
            }
            if ((j2 & 1544) != 0) {
                ?? r14 = gVar != null ? gVar.U : function1;
                R(3, r14);
                if (r14 != 0) {
                    f3 = r14.b;
                }
            }
            if ((j2 & j8) == 0) {
                i7 = 0;
            } else {
                ?? r16 = gVar != null ? gVar.P : function1;
                R(5, r16);
                if (r16 != 0) {
                    i7 = r16.b;
                } else {
                    i7 = 0;
                }
            }
            if ((j2 & j7) != 0) {
                ?? r17 = gVar != null ? gVar.N : function1;
                j4 = 1544;
                R(6, r17);
                i8 = r17 != 0 ? r17.b : 0;
                if ((j2 & j6) != 0) {
                    if (gVar != null) {
                        r15 = gVar.O;
                    } else {
                        r15 = function1;
                    }
                    j3 = j2;
                    R(7, r15);
                    i3 = r15 != 0 ? r15.b : 0;
                    if ((j3 & j5) == 0) {
                        i2 = iF;
                        z = z3;
                        f2 = f3;
                        i4 = 0;
                        r12 = obj;
                    } else {
                        if (gVar != null) {
                            r0 = gVar.M;
                        } else {
                            r0 = function1;
                        }
                        R(8, r0);
                        if (r0 != 0) {
                            i4 = r0.b;
                            i2 = iF;
                            z = z3;
                            f2 = f3;
                            r12 = obj;
                        } else {
                            i2 = iF;
                            z = z3;
                            f2 = f3;
                            i4 = 0;
                            r12 = obj;
                        }
                    }
                } else {
                    j3 = j2;
                }
                if ((j3 & j5) == 0) {
                    i2 = iF;
                    z = z3;
                    f2 = f3;
                    i4 = 0;
                    r12 = obj;
                } else {
                    if (gVar != null) {
                        r0 = gVar.M;
                    } else {
                        r0 = function1;
                    }
                    R(8, r0);
                    if (r0 != 0) {
                        i4 = r0.b;
                        i2 = iF;
                        z = z3;
                        f2 = f3;
                        r12 = obj;
                    } else {
                        i2 = iF;
                        z = z3;
                        f2 = f3;
                        i4 = 0;
                        r12 = obj;
                    }
                }
            } else {
                j4 = 1544;
            }
            if ((j2 & j6) != 0) {
                if (gVar != null) {
                    r15 = gVar.O;
                } else {
                    r15 = function1;
                }
                j3 = j2;
                R(7, r15);
                if (r15 != 0) {
                }
                if ((j3 & j5) == 0) {
                    i2 = iF;
                    z = z3;
                    f2 = f3;
                    i4 = 0;
                    r12 = obj;
                } else {
                    if (gVar != null) {
                        r0 = gVar.M;
                    } else {
                        r0 = function1;
                    }
                    R(8, r0);
                    if (r0 != 0) {
                        i4 = r0.b;
                        i2 = iF;
                        z = z3;
                        f2 = f3;
                        r12 = obj;
                    } else {
                        i2 = iF;
                        z = z3;
                        f2 = f3;
                        i4 = 0;
                        r12 = obj;
                    }
                }
            } else {
                j3 = j2;
            }
            if ((j3 & j5) == 0) {
                i2 = iF;
                z = z3;
                f2 = f3;
                i4 = 0;
                r12 = obj;
            } else {
                if (gVar != null) {
                    r0 = gVar.M;
                } else {
                    r0 = function1;
                }
                R(8, r0);
                if (r0 != 0) {
                    i4 = r0.b;
                    i2 = iF;
                    z = z3;
                    f2 = f3;
                    r12 = obj;
                } else {
                    i2 = iF;
                    z = z3;
                    f2 = f3;
                    i4 = 0;
                    r12 = obj;
                }
            }
        } else {
            j3 = j2;
            j4 = 1544;
            j5 = 1792;
            j6 = 1664;
            j7 = 1600;
            j8 = 1568;
            f2 = 0.0f;
            jVar = null;
            kVar = null;
            function0 = null;
            r12 = 0;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            z = false;
            i5 = 0;
            z2 = false;
            i6 = 0;
            i7 = 0;
            i8 = 0;
        }
        if ((j3 & 1536) != 0) {
            this.w.setDataModel(jVar);
            com.facebook.appevents.c.o0(this.x, function0);
            com.facebook.appevents.c.z0(this.y.f10142e, z);
            this.y.Z(kVar);
            com.facebook.appevents.c.z0(this.z.f10142e, z2);
            this.z.Z(kVar);
            androidx.compose.foundation.text.contextmenu.internal.z.a0(this.B, i6, i5);
        }
        if ((j3 & 1540) != 0) {
            this.w.setQuantity(i2);
        }
        if ((j3 & j6) != 0) {
            kotlin.jvm.internal.m.i0(this.A, i3);
        }
        if ((j3 & j5) != 0) {
            kotlin.jvm.internal.m.j0(this.A, i4);
        }
        if ((j3 & j8) != 0) {
            kotlin.jvm.internal.m.f0(this.A, i7);
        }
        if ((j3 & j7) != 0) {
            kotlin.jvm.internal.m.e0(this.A, i8);
        }
        if ((j3 & j4) != 0) {
            this.B.setCardElevation(f2);
        }
        if ((j3 & 1537) != 0) {
            org.slf4j.helpers.g.n0(this.B, r12);
        }
        this.y.h();
        this.z.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.D != 0) {
                    return true;
                }
                return this.y.p() || this.z.p();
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
        this.y.t();
        this.z.t();
        C();
    }
}
