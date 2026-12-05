package in.swiggy.android.imCart.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.imCart.crouton.l;
import in.swiggy.android.imCart.m0;
import in.swiggy.android.imCart.n0;
import in.swiggy.dls.im.componentkit.croutons.cart.InstamartCartCroutonV2;
import in.swiggy.dls.im.componentkit.croutons.cart.g0;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends z {
    public static final androidx.work.impl.model.z C;
    public static final SparseIntArray D;
    public final b A;
    public long B;
    public final InstamartCartCroutonV2 w;
    public final View x;
    public final d y;
    public in.swiggy.android.imCart.crouton.f z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(5);
        C = zVar;
        zVar.Q(0, new String[]{"instamart_cart_generic_toast_layout", "instamart_cart_offer_toast_layout"}, new int[]{2, 3}, new int[]{n0.instamart_cart_generic_toast_layout, n0.instamart_cart_offer_toast_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(m0.shadow_view, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = z.x(gVar, view, 5, C, D);
        InstamartCartCroutonV2 instamartCartCroutonV2 = (InstamartCartCroutonV2) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        View view2 = (View) objArrX[4];
        d dVar = (d) objArrX[3];
        this.w = instamartCartCroutonV2;
        this.x = view2;
        this.y = dVar;
        this.B = -1L;
        instamartCartCroutonV2.setTag(null);
        b bVar = (b) objArrX[2];
        this.A = bVar;
        if (bVar != null) {
            bVar.f10148k = this;
        }
        constraintLayout.setTag(null);
        if (dVar != null) {
            dVar.f10148k = this;
        }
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
                this.B |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 4;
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
            this.B |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.A.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.imCart.crouton.f) obj);
        return true;
    }

    public final void Z(in.swiggy.android.imCart.crouton.f fVar) {
        this.z = fVar;
        synchronized (this) {
            this.B |= 16;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0031  */
    /* JADX WARN: Code duplicated, block: B:43:0x0099 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x009b  */
    /* JADX WARN: Code duplicated, block: B:45:0x009e  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a6  */
    @Override // androidx.databinding.z
    public final void g() throws Throwable {
        long j2;
        long j3;
        long j4;
        long j5;
        int i2;
        in.swiggy.dls.im.componentkit.croutons.cart.f fVar;
        in.swiggy.android.imCart.crouton.j jVar;
        in.swiggy.android.imCart.crouton.d dVar;
        l lVar;
        g0 g0Var;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.B;
            j3 = 0;
            this.B = 0L;
        }
        in.swiggy.android.imCart.crouton.f fVar2 = this.z;
        boolean zBooleanValue = false;
        in.swiggy.dls.im.componentkit.croutons.cart.f fVar3 = null;
        if ((61 & j2) != 0) {
            if ((j2 & 49) == 0) {
                i2 = 0;
            } else {
                ObservableInt observableInt = fVar2 != null ? fVar2.f52115m : null;
                R(0, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                } else {
                    i2 = 0;
                }
            }
            long j6 = j2 & 48;
            if (j6 == 0 || fVar2 == null) {
                j5 = 56;
                jVar = null;
                dVar = null;
                lVar = null;
            } else {
                jVar = (in.swiggy.android.imCart.crouton.j) fVar2.p.getF87262a();
                dVar = fVar2.r;
                j5 = 56;
                lVar = fVar2.o;
            }
            if ((j2 & 60) != j3) {
                in.swiggy.android.imCart.crouton.b bVar = fVar2 != null ? fVar2.t : null;
                if (j6 != 0 && bVar != null) {
                    zBooleanValue = ((Boolean) bVar.p.getF87262a()).booleanValue();
                }
                if ((j2 & 52) != j3) {
                    ObservableField observableField2 = bVar != null ? bVar.t : null;
                    j4 = 52;
                    R(2, observableField2);
                    if (observableField2 != null) {
                        g0Var = (g0) observableField2.e();
                    }
                    if ((j2 & j5) != j3) {
                        if (bVar != null) {
                            observableField = bVar.s;
                        } else {
                            observableField = null;
                        }
                        R(3, observableField);
                        if (observableField != null) {
                            fVar3 = (in.swiggy.dls.im.componentkit.croutons.cart.f) observableField.e();
                        }
                    }
                    fVar = fVar3;
                } else {
                    j4 = 52;
                }
                g0Var = null;
                if ((j2 & j5) != j3) {
                    if (bVar != null) {
                        observableField = bVar.s;
                    } else {
                        observableField = null;
                    }
                    R(3, observableField);
                    if (observableField != null) {
                        fVar3 = (in.swiggy.dls.im.componentkit.croutons.cart.f) observableField.e();
                    }
                }
                fVar = fVar3;
            } else {
                j4 = 52;
                fVar = null;
                g0Var = null;
            }
        } else {
            j3 = 0;
            j4 = 52;
            j5 = 56;
            i2 = 0;
            fVar = null;
            jVar = null;
            dVar = null;
            lVar = null;
            g0Var = null;
        }
        if ((j2 & 48) != j3) {
            this.w.setCartClickListener(dVar);
            this.w.setIsLowEndDevice(zBooleanValue);
            this.A.Z(jVar);
            this.y.a0(lVar);
        }
        if ((j2 & j4) != j3) {
            this.w.setPreNudge(g0Var);
        }
        if ((j2 & j5) != j3) {
            this.w.setDataModel(fVar);
        }
        if ((j2 & 49) != j3) {
            m.e0(this.w, i2);
        }
        if ((j2 & 32) != j3) {
            this.y.Z(Boolean.TRUE);
        }
        this.A.h();
        this.y.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.B != 0) {
                    return true;
                }
                return this.A.p() || this.y.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 32L;
        }
        this.A.t();
        this.y.t();
        C();
    }
}
