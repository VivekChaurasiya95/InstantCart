package in.swiggy.android.searchcommons.databinding;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.g;
import androidx.databinding.q;
import androidx.databinding.z;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.searchcommons.m;
import in.swiggy.android.searchcommons.tabs.n;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends z {
    public long A;
    public final ConstraintLayout w;
    public final RecyclerView x;
    public n y;
    public Drawable z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, View view) {
        super(7, view, gVar);
        Object[] objArrX = z.x(gVar, view, 2, null, null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        RecyclerView recyclerView = (RecyclerView) objArrX[1];
        this.w = constraintLayout;
        this.x = recyclerView;
        this.A = -1L;
        constraintLayout.setTag(null);
        recyclerView.setTag(null);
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
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (154 == i2) {
            Z((Drawable) obj);
            return true;
        }
        if (225 != i2) {
            return false;
        }
        a0((n) obj);
        return true;
    }

    public final void Z(Drawable drawable) {
        this.z = drawable;
        synchronized (this) {
            this.A |= 128;
        }
        c(154);
        C();
    }

    public final void a0(n nVar) {
        this.y = nVar;
        synchronized (this) {
            this.A |= 256;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:88:0x0105  */
    /* JADX WARN: Code duplicated, block: B:89:0x0108  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        in.swiggy.android.listingkit.c cVar;
        in.swiggy.android.listingkit.f fVar;
        Integer num;
        q qVar;
        Drawable drawable;
        boolean z;
        boolean z2;
        boolean z3;
        int i2;
        boolean z4;
        ObservableInt observableInt;
        ObservableBoolean observableBoolean;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        Drawable drawable2 = this.z;
        n nVar = this.y;
        if ((895 & j2) != 0) {
            if ((j2 & 769) == 0) {
                fVar = null;
            } else {
                ObservableField observableField = nVar != null ? nVar.R : null;
                R(0, observableField);
                if (observableField != null) {
                    fVar = (in.swiggy.android.listingkit.f) observableField.e();
                } else {
                    fVar = null;
                }
            }
            if ((j2 & 768) == 0 || nVar == null) {
                cVar = null;
            } else {
                cVar = nVar.P;
                if (cVar == null) {
                    Intrinsics.l("analyticsClickHandler");
                    throw null;
                }
            }
            long j7 = j2 & 770;
            j4 = 832;
            if (j7 != 0) {
                if (nVar != null) {
                    observableBoolean = nVar.A;
                    num = nVar.w;
                } else {
                    observableBoolean = null;
                    num = null;
                }
                R(1, observableBoolean);
                z = observableBoolean != null ? observableBoolean.b : false;
                z4 = num != null;
                if (j7 != 0) {
                    j2 |= z4 ? 2048L : FileUtils.ONE_KB;
                }
            } else {
                num = null;
                z = false;
                z4 = false;
            }
            j5 = 800;
            if ((j2 & 772) == 0) {
                z2 = false;
            } else {
                ObservableBoolean observableBoolean2 = nVar != null ? nVar.K : null;
                R(2, observableBoolean2);
                if (observableBoolean2 != null) {
                    z2 = observableBoolean2.b;
                } else {
                    z2 = false;
                }
            }
            if ((j2 & 776) != 0) {
                qVar = nVar != null ? nVar.G : null;
                j6 = 784;
                T(3, qVar);
            } else {
                j6 = 784;
                qVar = null;
            }
            if ((j2 & j6) == 0) {
                drawable = null;
            } else {
                ObservableField observableField2 = nVar != null ? nVar.L : null;
                R(4, observableField2);
                if (observableField2 != null) {
                    drawable = (Drawable) observableField2.e();
                } else {
                    drawable = null;
                }
            }
            if ((j2 & 800) != 0) {
                ObservableBoolean observableBoolean3 = nVar != null ? nVar.Q : null;
                j3 = 776;
                R(5, observableBoolean3);
                z3 = observableBoolean3 != null ? observableBoolean3.b : false;
                if ((j2 & 832) == 0) {
                    i2 = 0;
                } else {
                    if (nVar != null) {
                        observableInt = nVar.y;
                    } else {
                        observableInt = null;
                    }
                    R(6, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                    } else {
                        i2 = 0;
                    }
                }
            } else {
                j3 = 776;
            }
            if ((j2 & 832) == 0) {
                i2 = 0;
            } else {
                if (nVar != null) {
                    observableInt = nVar.y;
                } else {
                    observableInt = null;
                }
                R(6, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                } else {
                    i2 = 0;
                }
            }
        } else {
            j3 = 776;
            j4 = 832;
            j5 = 800;
            j6 = 784;
            cVar = null;
            fVar = null;
            num = null;
            qVar = null;
            drawable = null;
            z = false;
            z2 = false;
            z3 = false;
            i2 = 0;
            z4 = false;
        }
        long j8 = j2 & 512;
        HashMap map = j8 != 0 ? (HashMap) m.f63498a.getF87262a() : null;
        long j9 = j2 & 770;
        int iIntValue = (j9 == 0 || !z4) ? 0 : num.intValue();
        if ((j2 & 640) != 0) {
            this.w.setBackground(drawable2);
        }
        if ((j2 & 772) != 0) {
            com.facebook.appevents.c.z0(this.w, z2);
        }
        if ((j2 & j6) != 0) {
            this.x.setBackground(drawable);
        }
        if (j8 != 0) {
            in.swiggy.android.g.a(this.x);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.x, map, true, false, null, null, 0, 0, null, false, null);
        }
        if ((j2 & 769) != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.o0(this.x, fVar);
        }
        if ((j2 & 768) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.x0(this.x, cVar);
        }
        if ((j2 & j3) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.x, qVar);
        }
        if ((j2 & j5) != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.q0(this.x, z3);
        }
        if ((j2 & j4) != 0) {
            in.swiggy.android.widget.list.expandable.cta.di.a.K(this.x, nVar, i2, true);
        }
        if (j9 != 0) {
            in.swiggy.android.widget.list.expandable.cta.di.a.L(this.x, iIntValue, z);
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
            this.A = 512L;
        }
        C();
    }
}
