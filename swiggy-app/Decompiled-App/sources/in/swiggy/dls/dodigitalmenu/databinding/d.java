package in.swiggy.dls.dodigitalmenu.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.dodigitalmenu.viewmodel.e0;
import in.swiggy.dls.componentkit.textbanner.TextBanner;
import java.util.WeakHashMap;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends z {
    public static final androidx.work.impl.model.z D;
    public static final SparseIntArray E;
    public final View A;
    public e0 B;
    public long C;
    public final ConstraintLayout w;
    public final c x;
    public final View y;
    public final TextBanner z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(6);
        D = zVar;
        zVar.Q(2, new String[]{"digital_menu_facet_bar"}, new int[]{4}, new int[]{in.swiggy.dls.dodigitalmenu.d.digital_menu_facet_bar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.dodigitalmenu.c.filter_separator, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(androidx.databinding.g gVar, View view) {
        super(6, view, gVar);
        Object[] objArrX = z.x(gVar, view, 6, D, E);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[2];
        c cVar = (c) objArrX[4];
        View view2 = (View) objArrX[5];
        TextBanner textBanner = (TextBanner) objArrX[1];
        View view3 = (View) objArrX[3];
        this.w = constraintLayout2;
        this.x = cVar;
        this.y = view2;
        this.z = textBanner;
        this.A = view3;
        this.C = -1L;
        constraintLayout.setTag(null);
        constraintLayout2.setTag(null);
        if (cVar != null) {
            cVar.f10148k = this;
        }
        textBanner.setTag(null);
        view3.setTag(null);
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
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((e0) obj);
        return true;
    }

    public final void Z(e0 e0Var) {
        this.B = e0Var;
        synchronized (this) {
            this.C |= 64;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0153 A[PHI: r2 r8 r37
  0x0153: PHI (r2v2 long) = (r2v1 long), (r2v13 long), (r2v13 long) binds: [B:88:0x011e, B:105:0x014d, B:106:0x014f] A[DONT_GENERATE, DONT_INLINE]
  0x0153: PHI (r8v2 in.swiggy.android.widget_item_textbanner.d) = 
  (r8v1 in.swiggy.android.widget_item_textbanner.d)
  (r8v9 in.swiggy.android.widget_item_textbanner.d)
  (r8v9 in.swiggy.android.widget_item_textbanner.d)
 binds: [B:88:0x011e, B:105:0x014d, B:106:0x014f] A[DONT_GENERATE, DONT_INLINE]
  0x0153: PHI (r37v2 boolean) = (r37v1 boolean), (r37v4 boolean), (r37v4 boolean) binds: [B:88:0x011e, B:105:0x014d, B:106:0x014f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:142:0x01a7 A[PHI: r2
  0x01a7: PHI (r2v5 long) = (r2v4 long), (r2v8 long) binds: [B:130:0x018f, B:139:0x01a1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:156:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:30:0x0065 A[PHI: r2
  0x0065: PHI (r2v26 long) = (r2v0 long), (r2v30 long) binds: [B:18:0x004a, B:27:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:86:0x0116  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        boolean z;
        boolean z2;
        int i2;
        boolean z3;
        boolean z4;
        in.swiggy.android.feature.search.facets.f fVar;
        MutableLiveData mutableLiveData;
        in.swiggy.android.widget_item_textbanner.d dVar;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        int i3;
        float f2;
        float f3;
        in.swiggy.dls.componentkit.textbanner.d dVar2;
        int i4;
        boolean z9;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        e0 e0Var = this.B;
        if ((254 & j2) != 0) {
            if ((j2 & 202) != 0) {
                ObservableField observableField = e0Var != null ? e0Var.r2 : null;
                R(1, observableField);
                fVar = observableField != null ? (in.swiggy.android.feature.search.facets.f) observableField.e() : null;
                long j5 = j2 & 194;
                if (j5 == 0) {
                    i4 = 0;
                } else {
                    boolean z10 = fVar != null;
                    if (j5 != 0) {
                        j2 |= z10 ? 2048L : FileUtils.ONE_KB;
                    }
                    if (z10) {
                        i4 = 0;
                    } else {
                        i4 = 8;
                    }
                }
                z9 = fVar == null;
                if ((j2 & 202) != 0) {
                    j2 = z9 ? j2 | 524288 : j2 | 262144;
                }
            } else {
                i4 = 0;
                z9 = false;
                fVar = null;
            }
            long j6 = j2 & 244;
            if (j6 != 0) {
                ObservableBoolean observableBoolean = e0Var != null ? e0Var.v2 : null;
                R(2, observableBoolean);
                z = observableBoolean != null ? observableBoolean.b : false;
                if (j6 != 0) {
                    j2 = z ? j2 | 512 : j2 | 256;
                }
                z2 = !z;
                if ((j2 & 244) != 0) {
                    j2 = !z ? j2 | 32768 : j2 | 16384;
                }
            } else {
                z = false;
                z2 = false;
            }
            long j7 = j2 & 224;
            j3 = 4194304;
            if (j7 != 0) {
                mutableLiveData = e0Var != null ? e0Var.N2 : null;
                O(5, mutableLiveData);
                dVar = mutableLiveData != null ? (in.swiggy.android.widget_item_textbanner.d) mutableLiveData.getValue() : null;
                z4 = dVar != null;
                if (j7 != 0) {
                    j2 = z4 ? j2 | 8388608 : j2 | 4194304;
                }
            } else {
                z4 = false;
                mutableLiveData = null;
                dVar = null;
            }
            i2 = i4;
            z3 = z9;
            j4 = 16384;
        } else {
            j3 = 4194304;
            j4 = 16384;
            z = false;
            z2 = false;
            i2 = 0;
            z3 = false;
            z4 = false;
            fVar = null;
            mutableLiveData = null;
            dVar = null;
        }
        if ((524288 & j2) == 0) {
            z5 = false;
        } else {
            ObservableBoolean observableBoolean2 = e0Var != null ? e0Var.t2 : null;
            R(3, observableBoolean2);
            if (observableBoolean2 != null) {
                z5 = observableBoolean2.b;
            } else {
                z5 = false;
            }
        }
        if ((j2 & 16896) == 0) {
            z6 = false;
        } else {
            if (e0Var != null) {
                mutableLiveData = e0Var.N2;
            }
            O(5, mutableLiveData);
            if (mutableLiveData != null) {
                dVar = (in.swiggy.android.widget_item_textbanner.d) mutableLiveData.getValue();
            }
            if ((512 & j2) != 0) {
                z4 = dVar != null;
                if ((j2 & 224) != 0) {
                    j2 = z4 ? j2 | 8388608 : j2 | j3;
                }
            }
            if ((j2 & j4) == 0 || dVar != null) {
                z6 = false;
            } else {
                z6 = true;
            }
        }
        long j8 = j2 & 244;
        if (j8 != 0) {
            z7 = z ? z4 : false;
            z8 = z2 ? true : z6;
            if (j8 != 0) {
                j2 |= z7 ? 2097152L : FileUtils.ONE_MB;
            }
            if ((j2 & 244) != 0) {
                j2 |= z8 ? 131072L : 65536L;
            }
        } else {
            z7 = false;
            z8 = false;
        }
        long j9 = j2 & 202;
        if (j9 == 0) {
            i3 = 0;
        } else {
            if (!z3) {
                z5 = false;
            }
            if (j9 != 0) {
                j2 |= z5 ? 8192L : 4096L;
            }
            if (z5) {
                i3 = 0;
            } else {
                i3 = 8;
            }
        }
        in.swiggy.dls.componentkit.textbanner.d dVarA = ((j2 & 8388608) == 0 || dVar == null) ? null : dVar.a();
        if ((2228224 & j2) == 0) {
            f2 = 0.0f;
        } else {
            ObservableFloat observableFloat = e0Var != null ? e0Var.u2 : null;
            R(4, observableFloat);
            if (observableFloat != null) {
                f2 = observableFloat.b;
            } else {
                f2 = 0.0f;
            }
        }
        long j10 = j2 & 244;
        if (j10 != 0) {
            f3 = z8 ? f2 : 0.0f;
            if (!z7) {
                f2 = 0.0f;
            }
        } else {
            f2 = 0.0f;
            f3 = 0.0f;
        }
        long j11 = j2 & 224;
        if (j11 != 0) {
            dVar2 = z4 ? dVarA : null;
        } else {
            dVar2 = null;
        }
        if ((j2 & 194) != 0) {
            kotlin.jvm.internal.m.d(this.w, i2);
            this.x.Z(fVar);
        }
        if (j10 != 0) {
            in.swiggy.android.dodigitalmenu.bindings.d.b(this.w, f3);
            in.swiggy.android.dodigitalmenu.bindings.d.b(this.z, f2);
        }
        if (j11 != 0) {
            TextBanner textBanner = this.z;
            WeakHashMap weakHashMap = in.swiggy.android.dodigitalmenu.bindings.d.f45837a;
            textBanner.getClass();
            if (dVar2 != null) {
                textBanner.setDataModel(dVar2);
            }
        }
        if ((228 & j2) != 0) {
            TextBanner textBanner2 = this.z;
            WeakHashMap weakHashMap2 = in.swiggy.android.dodigitalmenu.bindings.d.f45837a;
            textBanner2.getClass();
            textBanner2.animate().cancel();
            textBanner2.setAlpha(1.0f);
            textBanner2.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            textBanner2.setVisibility(z7 ? 0 : 8);
        }
        if ((j2 & 202) != 0) {
            kotlin.jvm.internal.m.d(this.A, i3);
        }
        this.x.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.C != 0) {
                    return true;
                }
                return this.x.p();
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
        this.x.t();
        C();
    }
}
