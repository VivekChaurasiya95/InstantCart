package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.dls.componentkit.menuitem.HorizontalDishItemCompact;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class z0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z C;
    public static final SparseIntArray D;
    public in.swiggy.android.restaurantlistingpage.repeatitems.b A;
    public long B;
    public final View w;
    public final HorizontalDishItemCompact x;
    public final in.swiggy.android.dish.databinding.i0 y;
    public final MaterialCardView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(5);
        C = zVar;
        zVar.Q(1, new String[]{"layout_repeat_view_restaurant_compact"}, new int[]{3}, new int[]{in.swiggy.android.dish.h.layout_repeat_view_restaurant_compact});
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.divider, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(androidx.databinding.g gVar, View view) {
        super(8, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, C, D);
        View view2 = (View) objArrX[4];
        HorizontalDishItemCompact horizontalDishItemCompact = (HorizontalDishItemCompact) objArrX[2];
        in.swiggy.android.dish.databinding.i0 i0Var = (in.swiggy.android.dish.databinding.i0) objArrX[3];
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        MaterialCardView materialCardView = (MaterialCardView) objArrX[0];
        this.w = view2;
        this.x = horizontalDishItemCompact;
        this.y = i0Var;
        this.z = materialCardView;
        this.B = -1L;
        horizontalDishItemCompact.setTag(null);
        if (i0Var != null) {
            i0Var.f10148k = this;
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
                    this.B |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 128;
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
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.A = (in.swiggy.android.restaurantlistingpage.repeatitems.b) obj;
        synchronized (this) {
            this.B |= 256;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007f  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:79:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:82:0x0105  */
    /* JADX WARN: Code duplicated, block: B:83:0x0108  */
    /* JADX WARN: Code duplicated, block: B:86:0x010f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0111  */
    /* JADX WARN: Code duplicated, block: B:88:0x0114  */
    /* JADX WARN: Code duplicated, block: B:91:0x011c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0126  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [com.google.android.material.shape.o] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13, types: [androidx.databinding.ObservableFloat, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r38v0, types: [androidx.databinding.z, in.swiggy.android.databinding.z0] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        float f2;
        in.swiggy.dls.componentkit.menuitem.j jVar;
        in.swiggy.android.widget.restaurant.commons.k kVar;
        Function0 function0;
        ?? r10;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        Function0 function1;
        int i9;
        in.swiggy.dls.componentkit.menuitem.j jVar2;
        Object obj;
        int iF;
        ?? r0;
        ?? r13;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.restaurantlistingpage.repeatitems.b bVar = this.A;
        long j7 = 991 & j2;
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j7 != 0) {
            if ((j2 & 768) != 0) {
                if (bVar != null) {
                    jVar2 = bVar.E;
                    function1 = null;
                    if (jVar2 == null) {
                        Intrinsics.l("model");
                        throw null;
                    }
                    i4 = bVar.T;
                    j4 = 896;
                    i9 = bVar.S;
                    kVar = bVar.z;
                    if (kVar == null) {
                        Intrinsics.l("restaurantDetailsDataModel");
                        throw null;
                    }
                } else {
                    function1 = null;
                    j4 = 896;
                    i4 = 0;
                    i9 = 0;
                    jVar2 = null;
                    kVar = null;
                }
                j5 = 832;
                function0 = kVar != null ? kVar.b : function1;
            } else {
                function1 = null;
                j4 = 896;
                j5 = 832;
                i4 = 0;
                i9 = 0;
                jVar2 = null;
                kVar = null;
                function0 = null;
            }
            if ((j2 & 769) == 0) {
                obj = function1;
            } else {
                ?? r11 = bVar != null ? bVar.V : function1;
                R(0, r11);
                if (r11 != 0) {
                    obj = (com.google.android.material.shape.o) r11.e();
                } else {
                    obj = function1;
                }
            }
            if ((j2 & 770) != 0) {
                ?? r4 = bVar != null ? bVar.F : function1;
                j6 = 784;
                R(1, r4);
                iF = androidx.databinding.z.F(r4 != 0 ? (Integer) r4.e() : function1);
            } else {
                j6 = 784;
                iF = 0;
            }
            if ((j2 & 772) != 0) {
                ?? r12 = bVar != null ? bVar.U : function1;
                R(2, r12);
                if (r12 != 0) {
                    f3 = r12.b;
                }
            }
            if ((j2 & 776) == 0) {
                i6 = 0;
            } else {
                ?? r14 = bVar != null ? bVar.P : function1;
                R(3, r14);
                if (r14 != 0) {
                    i6 = r14.b;
                } else {
                    i6 = 0;
                }
            }
            if ((j2 & j6) != 0) {
                ?? r15 = bVar != null ? bVar.N : function1;
                j3 = 776;
                R(4, r15);
                i7 = r15 != 0 ? r15.b : 0;
                if ((j2 & j5) == 0) {
                    i8 = 0;
                } else {
                    if (bVar != null) {
                        r13 = bVar.O;
                    } else {
                        r13 = function1;
                    }
                    R(6, r13);
                    if (r13 != 0) {
                        i8 = r13.b;
                    } else {
                        i8 = 0;
                    }
                }
                if ((j2 & j4) == 0) {
                    i2 = iF;
                    i3 = i9;
                    f2 = f3;
                    jVar = jVar2;
                    i5 = 0;
                    r10 = obj;
                } else {
                    if (bVar != null) {
                        r0 = bVar.M;
                    } else {
                        r0 = function1;
                    }
                    R(7, r0);
                    if (r0 != 0) {
                        in.swiggy.dls.componentkit.menuitem.j jVar3 = jVar2;
                        i5 = r0.b;
                        i2 = iF;
                        i3 = i9;
                        jVar = jVar3;
                        f2 = f3;
                        r10 = obj;
                    } else {
                        i2 = iF;
                        i3 = i9;
                        f2 = f3;
                        jVar = jVar2;
                        i5 = 0;
                        r10 = obj;
                    }
                }
            } else {
                j3 = 776;
            }
            if ((j2 & j5) == 0) {
                i8 = 0;
            } else {
                if (bVar != null) {
                    r13 = bVar.O;
                } else {
                    r13 = function1;
                }
                R(6, r13);
                if (r13 != 0) {
                    i8 = r13.b;
                } else {
                    i8 = 0;
                }
            }
            if ((j2 & j4) == 0) {
                i2 = iF;
                i3 = i9;
                f2 = f3;
                jVar = jVar2;
                i5 = 0;
                r10 = obj;
            } else {
                if (bVar != null) {
                    r0 = bVar.M;
                } else {
                    r0 = function1;
                }
                R(7, r0);
                if (r0 != 0) {
                    in.swiggy.dls.componentkit.menuitem.j jVar4 = jVar2;
                    i5 = r0.b;
                    i2 = iF;
                    i3 = i9;
                    jVar = jVar4;
                    f2 = f3;
                    r10 = obj;
                } else {
                    i2 = iF;
                    i3 = i9;
                    f2 = f3;
                    jVar = jVar2;
                    i5 = 0;
                    r10 = obj;
                }
            }
        } else {
            j3 = 776;
            j4 = 896;
            j5 = 832;
            j6 = 784;
            f2 = 0.0f;
            jVar = null;
            kVar = null;
            function0 = null;
            r10 = 0;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            i8 = 0;
        }
        if ((j2 & 768) != 0) {
            this.x.setDataModel(jVar);
            com.facebook.appevents.c.o0(this.y.f10142e, function0);
            this.y.Z(kVar);
            androidx.compose.foundation.text.contextmenu.internal.z.a0(this.z, i3, i4);
        }
        if ((j2 & 770) != 0) {
            this.x.setQuantity(i2);
        }
        if ((j2 & 772) != 0) {
            this.z.setCardElevation(f2);
        }
        if ((j2 & j5) != 0) {
            kotlin.jvm.internal.m.i0(this.z, i8);
        }
        if ((j2 & j4) != 0) {
            kotlin.jvm.internal.m.j0(this.z, i5);
        }
        if ((j2 & j3) != 0) {
            kotlin.jvm.internal.m.f0(this.z, i6);
        }
        if ((j2 & j6) != 0) {
            kotlin.jvm.internal.m.e0(this.z, i7);
        }
        if ((j2 & 769) != 0) {
            org.slf4j.helpers.g.n0(this.z, r10);
        }
        this.y.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.B != 0) {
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
            this.B = 512L;
        }
        this.y.t();
        C();
    }
}
