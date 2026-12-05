package in.swiggy.dls.dodigitalmenu.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.dodigitalmenu.viewmodel.e0;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends z {
    public static final androidx.work.impl.model.z G;
    public static final SparseIntArray H;
    public final b A;
    public final FrameLayout B;
    public final androidx.compose.runtime.internal.b C;
    public e0 D;
    public in.swiggy.android.doutils.viewmodels.a E;
    public long F;
    public final ComposeView w;
    public final ComposeView x;
    public final androidx.compose.runtime.internal.b y;
    public final androidx.compose.runtime.internal.b z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(8);
        G = zVar;
        zVar.Q(0, new String[]{"digital_menu_error_layout_v2"}, new int[]{3}, new int[]{in.swiggy.dls.dodigitalmenu.d.digital_menu_error_layout_v2});
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.dodigitalmenu.c.content_view_stub, 1);
        sparseIntArray.put(in.swiggy.dls.dodigitalmenu.c.context_trigger_view_stub, 4);
        sparseIntArray.put(in.swiggy.dls.dodigitalmenu.c.compose_chips, 5);
        sparseIntArray.put(in.swiggy.dls.dodigitalmenu.c.compose_bottom_bar, 6);
        sparseIntArray.put(in.swiggy.dls.dodigitalmenu.c.toolbar_and_menu_view_stub, 7);
    }

    public e(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 8, G, H);
        ComposeView composeView = (ComposeView) objArrX[6];
        ComposeView composeView2 = (ComposeView) objArrX[5];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[1]);
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[4]);
        b bVar3 = (b) objArrX[3];
        FrameLayout frameLayout = (FrameLayout) objArrX[2];
        androidx.compose.runtime.internal.b bVar4 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[7]);
        super(4, view, gVar);
        this.w = composeView;
        this.x = composeView2;
        this.y = bVar;
        this.z = bVar2;
        this.A = bVar3;
        this.B = frameLayout;
        this.C = bVar4;
        this.F = -1L;
        bVar.f6555e = this;
        bVar2.f6555e = this;
        if (bVar3 != null) {
            bVar3.f10148k = this;
        }
        ((ConstraintLayout) objArrX[0]).setTag(null);
        frameLayout.setTag(null);
        bVar4.f6555e = this;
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
                this.F |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.F |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.F |= 4;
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
            this.F |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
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
        this.D = (e0) obj;
        synchronized (this) {
            this.F |= 16;
        }
        c(225);
        C();
        return true;
    }

    public final void Z(in.swiggy.android.doutils.viewmodels.a aVar) {
        this.E = aVar;
        synchronized (this) {
            this.F |= 32;
        }
        c(56);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0048 A[PHI: r2
  0x0048: PHI (r2v5 long) = (r2v0 long), (r2v14 long) binds: [B:9:0x0024, B:22:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0081  */
    /* JADX WARN: Code duplicated, block: B:53:0x0089  */
    /* JADX WARN: Code duplicated, block: B:56:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x0099  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a3  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        int i2;
        int i3;
        int i4;
        long j5;
        MutableLiveData mutableLiveData;
        boolean zG;
        long j6;
        synchronized (this) {
            j2 = this.F;
            this.F = 0L;
        }
        e0 e0Var = this.D;
        in.swiggy.android.doutils.viewmodels.a aVar = this.E;
        int i5 = 0;
        if ((94 & j2) != 0) {
            long j7 = j2 & 82;
            j3 = 0;
            if (j7 == 0) {
                i4 = 0;
            } else {
                ObservableBoolean observableBoolean = e0Var != null ? e0Var.q2 : null;
                R(1, observableBoolean);
                boolean z = observableBoolean != null ? observableBoolean.b : false;
                if (j7 != 0) {
                    j2 |= z ? FileUtils.ONE_KB : 512L;
                }
                if (z) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
            }
            long j8 = j2 & 84;
            if (j8 != 0) {
                ObservableBoolean observableBoolean2 = e0Var != null ? e0Var.m2 : null;
                j4 = 88;
                R(2, observableBoolean2);
                boolean z2 = observableBoolean2 != null ? observableBoolean2.b : false;
                if (j8 != 0) {
                    j2 |= z2 ? 256L : 128L;
                }
                if (!z2) {
                    i3 = 8;
                }
                j5 = j2 & j4;
                if (j5 != 0) {
                    if (e0Var != null) {
                        mutableLiveData = e0Var.U2;
                    } else {
                        mutableLiveData = null;
                    }
                    O(3, mutableLiveData);
                    zG = z.G(mutableLiveData != null ? (Boolean) mutableLiveData.getValue() : null);
                    if (j5 != 0) {
                        if (zG) {
                            j6 = 4096;
                        } else {
                            j6 = 2048;
                        }
                        j2 |= j6;
                    }
                    if (!zG) {
                        i5 = 8;
                    }
                }
                i2 = i5;
                i5 = i4;
            } else {
                j4 = 88;
            }
            i3 = 0;
            j5 = j2 & j4;
            if (j5 != 0) {
                if (e0Var != null) {
                    mutableLiveData = e0Var.U2;
                } else {
                    mutableLiveData = null;
                }
                O(3, mutableLiveData);
                zG = z.G(mutableLiveData != null ? (Boolean) mutableLiveData.getValue() : null);
                if (j5 != 0) {
                    if (zG) {
                        j6 = 4096;
                    } else {
                        j6 = 2048;
                    }
                    j2 |= j6;
                }
                if (!zG) {
                    i5 = 8;
                }
            }
            i2 = i5;
            i5 = i4;
        } else {
            j3 = 0;
            j4 = 88;
            i2 = 0;
            i3 = 0;
        }
        long j9 = 96 & j2;
        if ((j2 & 82) != j3 && !this.y.m()) {
            kotlin.jvm.internal.m.d((ViewStub) this.y.f6552a, i5);
        }
        if ((j2 & 84) != j3) {
            kotlin.jvm.internal.m.d(this.A.f10142e, i3);
        }
        if (j9 != j3) {
            this.A.Z(aVar);
        }
        if ((j2 & j4) != j3) {
            kotlin.jvm.internal.m.d(this.B, i2);
        }
        this.A.h();
        z zVar = (z) this.y.b;
        if (zVar != null) {
            zVar.h();
        }
        z zVar2 = (z) this.z.b;
        if (zVar2 != null) {
            zVar2.h();
        }
        z zVar3 = (z) this.C.b;
        if (zVar3 != null) {
            zVar3.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.F != 0) {
                    return true;
                }
                return this.A.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.F = 64L;
        }
        this.A.t();
        C();
    }
}
