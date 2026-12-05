package in.swiggy.android.dobookinglist.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.g;
import androidx.databinding.q;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import com.bumptech.glide.d;
import com.facebook.shimmer.ShimmerFrameLayout;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dodineoutwidgets.e;
import in.swiggy.android.mndutils.databinding.c;
import in.swiggy.android.mndutils.k;
import in.swiggy.android.view.DineoutToolbar;
import java.util.HashMap;
import kotlin.jvm.internal.u;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends z {
    public static final androidx.work.impl.model.z J;
    public static final SparseIntArray K;
    public final c A;
    public final ShimmerFrameLayout B;
    public final DlsTextView C;
    public final View D;
    public final DineoutToolbar E;
    public in.swiggy.android.dobookinglist.viewmodels.a F;
    public in.swiggy.android.doutils.viewmodels.a G;
    public final LinearLayout H;
    public long I;
    public final ConstraintLayout w;
    public final SwiggyCommonRecyclerView x;
    public final in.swiggy.android.dodineoutwidgets.databinding.c y;
    public final View z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(11);
        J = zVar;
        zVar.Q(0, new String[]{"dineout_error_layout"}, new int[]{7}, new int[]{e.dineout_error_layout});
        zVar.Q(4, new String[]{"dineout_scenes_error_layout"}, new int[]{8}, new int[]{k.dineout_scenes_error_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dobookinglist.b.dineout_rdp_shimmer, 6);
        sparseIntArray.put(in.swiggy.android.dobookinglist.b.sticky_toolbar_container, 9);
        sparseIntArray.put(in.swiggy.android.dobookinglist.b.sticky_shadow, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, View view) {
        super(11, view, gVar);
        Object[] objArrX = z.x(gVar, view, 11, J, K);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[1];
        in.swiggy.android.dodineoutwidgets.databinding.c cVar = (in.swiggy.android.dodineoutwidgets.databinding.c) objArrX[7];
        View view2 = (View) objArrX[6];
        c cVar2 = (c) objArrX[8];
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[5];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        View view3 = (View) objArrX[10];
        DineoutToolbar dineoutToolbar = (DineoutToolbar) objArrX[2];
        this.w = constraintLayout;
        this.x = swiggyCommonRecyclerView;
        this.y = cVar;
        this.z = view2;
        this.A = cVar2;
        this.B = shimmerFrameLayout;
        this.C = dlsTextView;
        this.D = view3;
        this.E = dineoutToolbar;
        this.I = -1L;
        constraintLayout.setTag(null);
        swiggyCommonRecyclerView.setTag(null);
        if (cVar != null) {
            cVar.f10148k = this;
        }
        if (cVar2 != null) {
            cVar2.f10148k = this;
        }
        shimmerFrameLayout.setTag(null);
        dlsTextView.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrX[4];
        this.H = linearLayout;
        linearLayout.setTag(null);
        dineoutToolbar.setTag(null);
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
                    this.I |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= FileUtils.ONE_KB;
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
        this.A.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            if (56 != i2) {
                return false;
            }
            Z((in.swiggy.android.doutils.viewmodels.a) obj);
            return true;
        }
        this.F = (in.swiggy.android.dobookinglist.viewmodels.a) obj;
        synchronized (this) {
            this.I |= 2048;
        }
        c(225);
        C();
        return true;
    }

    public final void Z(in.swiggy.android.doutils.viewmodels.a aVar) {
        this.G = aVar;
        synchronized (this) {
            this.I |= 4096;
        }
        c(56);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x013b  */
    /* JADX WARN: Code duplicated, block: B:103:0x0143 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x0146  */
    /* JADX WARN: Code duplicated, block: B:108:0x014a  */
    /* JADX WARN: Code duplicated, block: B:109:0x014c  */
    /* JADX WARN: Code duplicated, block: B:112:0x0156  */
    /* JADX WARN: Code duplicated, block: B:113:0x0164  */
    /* JADX WARN: Code duplicated, block: B:116:0x016c  */
    /* JADX WARN: Code duplicated, block: B:119:0x0179  */
    /* JADX WARN: Code duplicated, block: B:122:0x0184  */
    /* JADX WARN: Code duplicated, block: B:125:0x018f  */
    /* JADX WARN: Code duplicated, block: B:128:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:130:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:132:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:135:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:138:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:140:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:141:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:145:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:148:0x0206  */
    /* JADX WARN: Code duplicated, block: B:16:0x0040  */
    /* JADX WARN: Code duplicated, block: B:39:0x0087  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:89:0x011d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x011f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0122  */
    /* JADX WARN: Code duplicated, block: B:94:0x0129  */
    /* JADX WARN: Code duplicated, block: B:95:0x012c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0136  */
    /* JADX WARN: Code duplicated, block: B:99:0x0139  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        int i2;
        int i3;
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        String str2;
        q qVar;
        HashMap map;
        long j7;
        boolean z4;
        boolean z5;
        long j8;
        int i4;
        ObservableBoolean observableBoolean;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        synchronized (this) {
            j2 = this.I;
            this.I = 0L;
        }
        in.swiggy.android.dobookinglist.viewmodels.a aVar = this.F;
        in.swiggy.android.doutils.viewmodels.a aVar2 = this.G;
        if ((11231 & j2) != 0) {
            if ((j2 & 10241) == 0) {
                str = null;
            } else {
                ObservableField observableField = aVar != null ? aVar.f45363g : null;
                R(0, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 10306) != 0) {
                j4 = 10240;
                if (aVar != null) {
                    observableInt = aVar.n;
                    observableInt2 = aVar.f45369m;
                } else {
                    observableInt = null;
                    observableInt2 = null;
                }
                R(1, observableInt);
                j5 = 10752;
                R(6, observableInt2);
                i2 = observableInt != null ? observableInt.b : 0;
                i3 = observableInt2 != null ? observableInt2.b : 0;
            } else {
                j4 = 10240;
                j5 = 10752;
                i2 = 0;
                i3 = 0;
            }
            if ((j2 & 10244) == 0) {
                str2 = null;
            } else {
                ObservableField observableField2 = aVar != null ? aVar.f45362f : null;
                R(2, observableField2);
                if (observableField2 != null) {
                    str2 = (String) observableField2.e();
                } else {
                    str2 = null;
                }
            }
            long j9 = j2 & 10264;
            j6 = 10496;
            if (j9 != 0) {
                ObservableBoolean observableBoolean2 = aVar != null ? aVar.f45365i : null;
                R(3, observableBoolean2);
                z3 = observableBoolean2 != null ? observableBoolean2.b : false;
                if (j9 != 0) {
                    j2 = z3 ? j2 | 163840 : j2 | 81920;
                }
            } else {
                z3 = false;
            }
            if ((j2 & 10368) == 0) {
                z = false;
            } else {
                ObservableBoolean observableBoolean3 = aVar != null ? aVar.f45366j : null;
                R(7, observableBoolean3);
                if (observableBoolean3 != null) {
                    z = observableBoolean3.b;
                } else {
                    z = false;
                }
            }
            if ((j2 & 10496) != 0) {
                qVar = aVar != null ? aVar.f45364h : null;
                T(8, qVar);
            } else {
                qVar = null;
            }
            if ((j2 & j5) != 0) {
                ObservableBoolean observableBoolean4 = aVar != null ? aVar.f45367k : null;
                j3 = 10368;
                R(9, observableBoolean4);
                if (observableBoolean4 != null) {
                    z2 = observableBoolean4.b;
                }
                if ((j2 & j4) == 0 && aVar != null) {
                    map = aVar.o;
                }
                j7 = 12288 & j2;
                if ((j2 & 163840) != 0) {
                    if (aVar != null) {
                        observableBoolean = aVar.f45368l;
                    } else {
                        observableBoolean = null;
                    }
                    R(4, observableBoolean);
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                    } else {
                        z4 = false;
                    }
                    if ((j2 & 131072) != 0) {
                        z5 = !z4;
                    } else {
                        z5 = false;
                    }
                } else {
                    z4 = false;
                    z5 = false;
                }
                j8 = j2 & 10264;
                if (j8 != 0) {
                    if (!z3) {
                        z4 = false;
                    }
                    if (!z3) {
                        z5 = false;
                    }
                } else {
                    z4 = false;
                    z5 = false;
                }
                if ((j2 & 8192) != 0) {
                    u.h(this.w, false, true, false);
                    u.f(this.E, true, false);
                }
                if ((j2 & j5) != 0) {
                    com.facebook.appevents.c.z0(this.x, z2);
                }
                if ((j2 & 10242) != 0) {
                    in.swiggy.android.mvvm.bindingadapters.b.B0(this.x, i2);
                }
                if ((j2 & j6) != 0) {
                    in.swiggy.android.mvvm.bindingadapters.b.M0(this.x, qVar);
                }
                if ((j2 & j4) != 0) {
                    in.swiggy.android.mvvm.bindingadapters.b.K0(this.x, map, true, false, null, null, 0, 0, null, false, null);
                }
                if ((j2 & 10306) != 0) {
                    in.swiggy.android.foodcartcommons.services.c.R(this.x, i2, i3);
                }
                if (j8 != 0) {
                    com.facebook.appevents.c.z0(this.y.f10142e, z5);
                    com.facebook.appevents.c.z0(this.H, z4);
                }
                if (j7 != 0) {
                    this.y.Z(aVar2);
                    this.A.a0(aVar2);
                }
                if ((j2 & 10248) != 0) {
                    com.facebook.appevents.c.z0(this.A.f10142e, z3);
                }
                if ((j2 & j3) != 0) {
                    ShimmerFrameLayout shimmerFrameLayout = this.B;
                    shimmerFrameLayout.getClass();
                    if (z) {
                        i4 = 0;
                    } else {
                        i4 = 8;
                    }
                    shimmerFrameLayout.setVisibility(i4);
                    in.swiggy.android.discovery.b.S(this.B, z);
                }
                if ((j2 & 10244) != 0) {
                    d.y0(this.C, str2);
                }
                if ((j2 & 10241) != 0) {
                    this.E.setTitle(str);
                }
                this.y.h();
                this.A.h();
            }
            j3 = 10368;
            z2 = false;
            if ((j2 & j4) == 0) {
            }
            j7 = 12288 & j2;
            if ((j2 & 163840) != 0) {
                if (aVar != null) {
                    observableBoolean = aVar.f45368l;
                } else {
                    observableBoolean = null;
                }
                R(4, observableBoolean);
                if (observableBoolean != null) {
                    z4 = observableBoolean.b;
                } else {
                    z4 = false;
                }
                if ((j2 & 131072) != 0) {
                    z5 = !z4;
                } else {
                    z5 = false;
                }
            } else {
                z4 = false;
                z5 = false;
            }
            j8 = j2 & 10264;
            if (j8 != 0) {
                if (!z3) {
                    z4 = false;
                }
                if (!z3) {
                    z5 = false;
                }
            } else {
                z4 = false;
                z5 = false;
            }
            if ((j2 & 8192) != 0) {
                u.h(this.w, false, true, false);
                u.f(this.E, true, false);
            }
            if ((j2 & j5) != 0) {
                com.facebook.appevents.c.z0(this.x, z2);
            }
            if ((j2 & 10242) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.B0(this.x, i2);
            }
            if ((j2 & j6) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.M0(this.x, qVar);
            }
            if ((j2 & j4) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.K0(this.x, map, true, false, null, null, 0, 0, null, false, null);
            }
            if ((j2 & 10306) != 0) {
                in.swiggy.android.foodcartcommons.services.c.R(this.x, i2, i3);
            }
            if (j8 != 0) {
                com.facebook.appevents.c.z0(this.y.f10142e, z5);
                com.facebook.appevents.c.z0(this.H, z4);
            }
            if (j7 != 0) {
                this.y.Z(aVar2);
                this.A.a0(aVar2);
            }
            if ((j2 & 10248) != 0) {
                com.facebook.appevents.c.z0(this.A.f10142e, z3);
            }
            if ((j2 & j3) != 0) {
                ShimmerFrameLayout shimmerFrameLayout2 = this.B;
                shimmerFrameLayout2.getClass();
                if (z) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                shimmerFrameLayout2.setVisibility(i4);
                in.swiggy.android.discovery.b.S(this.B, z);
            }
            if ((j2 & 10244) != 0) {
                d.y0(this.C, str2);
            }
            if ((j2 & 10241) != 0) {
                this.E.setTitle(str);
            }
            this.y.h();
            this.A.h();
        }
        j3 = 10368;
        j4 = 10240;
        j5 = 10752;
        j6 = 10496;
        i2 = 0;
        i3 = 0;
        z = false;
        z2 = false;
        z3 = false;
        str = null;
        str2 = null;
        qVar = null;
        map = null;
        j7 = 12288 & j2;
        if ((j2 & 163840) != 0) {
            if (aVar != null) {
                observableBoolean = aVar.f45368l;
            } else {
                observableBoolean = null;
            }
            R(4, observableBoolean);
            if (observableBoolean != null) {
                z4 = observableBoolean.b;
            } else {
                z4 = false;
            }
            if ((j2 & 131072) != 0) {
                z5 = !z4;
            } else {
                z5 = false;
            }
        } else {
            z4 = false;
            z5 = false;
        }
        j8 = j2 & 10264;
        if (j8 != 0) {
            if (!z3) {
                z4 = false;
            }
            if (!z3) {
                z5 = false;
            }
        } else {
            z4 = false;
            z5 = false;
        }
        if ((j2 & 8192) != 0) {
            u.h(this.w, false, true, false);
            u.f(this.E, true, false);
        }
        if ((j2 & j5) != 0) {
            com.facebook.appevents.c.z0(this.x, z2);
        }
        if ((j2 & 10242) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.B0(this.x, i2);
        }
        if ((j2 & j6) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.x, qVar);
        }
        if ((j2 & j4) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.x, map, true, false, null, null, 0, 0, null, false, null);
        }
        if ((j2 & 10306) != 0) {
            in.swiggy.android.foodcartcommons.services.c.R(this.x, i2, i3);
        }
        if (j8 != 0) {
            com.facebook.appevents.c.z0(this.y.f10142e, z5);
            com.facebook.appevents.c.z0(this.H, z4);
        }
        if (j7 != 0) {
            this.y.Z(aVar2);
            this.A.a0(aVar2);
        }
        if ((j2 & 10248) != 0) {
            com.facebook.appevents.c.z0(this.A.f10142e, z3);
        }
        if ((j2 & j3) != 0) {
            ShimmerFrameLayout shimmerFrameLayout3 = this.B;
            shimmerFrameLayout3.getClass();
            if (z) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            shimmerFrameLayout3.setVisibility(i4);
            in.swiggy.android.discovery.b.S(this.B, z);
        }
        if ((j2 & 10244) != 0) {
            d.y0(this.C, str2);
        }
        if ((j2 & 10241) != 0) {
            this.E.setTitle(str);
        }
        this.y.h();
        this.A.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.I != 0) {
                    return true;
                }
                return this.y.p() || this.A.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.I = 8192L;
        }
        this.y.t();
        this.A.t();
        C();
    }
}
