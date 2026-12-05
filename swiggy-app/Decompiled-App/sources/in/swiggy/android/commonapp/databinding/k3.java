package in.swiggy.android.commonapp.databinding;

import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.dls.imagecard.ImageCard;

/* JADX INFO: loaded from: classes4.dex */
public final class k3 extends j3 {
    public static final androidx.work.impl.model.z C;
    public long B;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(3);
        C = zVar;
        zVar.Q(0, new String[]{"item_dbb_popup_offer_bundles"}, new int[]{2}, new int[]{in.swiggy.android.commonapp.i.item_dbb_popup_offer_bundles});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public k3(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, C, null);
        super(gVar, view, (r3) objArrX[2], (ImageCard) objArrX[1], (LinearLayoutCompat) objArrX[0]);
        this.B = -1L;
        r3 r3Var = this.w;
        if (r3Var != null) {
            r3Var.f10148k = this;
        }
        this.x.setTag(null);
        this.y.setTag(null);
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
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 8;
            }
            return true;
        }
        if (i2 != 4) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.feature.dbbpopup.view.viewmodel.m) obj);
        return true;
    }

    @Override // in.swiggy.android.commonapp.databinding.j3
    public final void Z(in.swiggy.android.feature.dbbpopup.view.viewmodel.m mVar) {
        this.z = mVar;
        synchronized (this) {
            this.B |= 32;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0061  */
    /* JADX WARN: Code duplicated, block: B:28:0x0064  */
    /* JADX WARN: Code duplicated, block: B:31:0x006c  */
    /* JADX WARN: Code duplicated, block: B:32:0x006f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0079  */
    /* JADX WARN: Code duplicated, block: B:38:0x007e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0087  */
    /* JADX WARN: Code duplicated, block: B:42:0x008c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0096  */
    /* JADX WARN: Code duplicated, block: B:47:0x0099  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a0  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        int i2;
        int i3;
        int i4;
        String str;
        in.swiggy.android.dls.imageloading.g gVar;
        in.swiggy.android.dls.imageloading.h hVar;
        in.swiggy.android.dls.bottomhalfcards.c cVar;
        String str2;
        in.swiggy.android.dls.bottomhalfcards.c cVar2;
        ObservableField observableField;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        synchronized (this) {
            j2 = this.B;
            j3 = 0;
            this.B = 0L;
        }
        in.swiggy.android.feature.dbbpopup.view.viewmodel.m mVar = this.z;
        int i5 = 0;
        String str3 = null;
        if ((126 & j2) != 0) {
            if ((j2 & 96) == 0 || mVar == null) {
                j5 = 112;
                cVar2 = null;
                str = null;
                gVar = null;
                hVar = null;
            } else {
                gVar = mVar.v;
                cVar2 = mVar.A;
                str = mVar.t;
                j5 = 112;
                hVar = mVar.u;
            }
            if ((j2 & 98) != j3) {
                ObservableInt observableInt3 = mVar != null ? mVar.f48468e : null;
                j6 = 104;
                R(1, observableInt3);
                if (observableInt3 != null) {
                    i3 = observableInt3.b;
                }
                if ((j2 & 100) == j3) {
                    i4 = 0;
                } else {
                    if (mVar != null) {
                        observableInt2 = mVar.f48469f;
                    } else {
                        observableInt2 = null;
                    }
                    R(2, observableInt2);
                    if (observableInt2 != null) {
                        i4 = observableInt2.b;
                    } else {
                        i4 = 0;
                    }
                }
                if ((j2 & j6) != j3) {
                    if (mVar != null) {
                        observableInt = mVar.w;
                    } else {
                        observableInt = null;
                    }
                    j4 = 100;
                    R(3, observableInt);
                    if (observableInt != null) {
                        i5 = observableInt.b;
                    }
                } else {
                    j4 = 100;
                }
                if ((j2 & j5) != j3) {
                    if (mVar != null) {
                        observableField = mVar.f48475l;
                    } else {
                        observableField = null;
                    }
                    R(4, observableField);
                    if (observableField != null) {
                        str3 = (String) observableField.e();
                    }
                }
                cVar = cVar2;
                i2 = i5;
                str2 = str3;
            } else {
                j6 = 104;
            }
            i3 = 0;
            if ((j2 & 100) == j3) {
                i4 = 0;
            } else {
                if (mVar != null) {
                    observableInt2 = mVar.f48469f;
                } else {
                    observableInt2 = null;
                }
                R(2, observableInt2);
                if (observableInt2 != null) {
                    i4 = observableInt2.b;
                } else {
                    i4 = 0;
                }
            }
            if ((j2 & j6) != j3) {
                if (mVar != null) {
                    observableInt = mVar.w;
                } else {
                    observableInt = null;
                }
                j4 = 100;
                R(3, observableInt);
                if (observableInt != null) {
                    i5 = observableInt.b;
                }
            } else {
                j4 = 100;
            }
            if ((j2 & j5) != j3) {
                if (mVar != null) {
                    observableField = mVar.f48475l;
                } else {
                    observableField = null;
                }
                R(4, observableField);
                if (observableField != null) {
                    str3 = (String) observableField.e();
                }
            }
            cVar = cVar2;
            i2 = i5;
            str2 = str3;
        } else {
            j3 = 0;
            j4 = 100;
            j5 = 112;
            j6 = 104;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            str = null;
            gVar = null;
            hVar = null;
            cVar = null;
            str2 = null;
        }
        if ((j2 & 96) != j3) {
            this.w.Z(mVar);
            in.swiggy.android.instamart_widgets.di.a.u(this.x, gVar, hVar, str);
            this.y.setOnTouchListener(cVar);
        }
        if ((j2 & 98) != j3) {
            kotlin.jvm.internal.m.k0(i3, this.x);
        }
        if ((j2 & j4) != j3) {
            kotlin.jvm.internal.m.c0(i4, this.x);
        }
        if ((j2 & j6) != j3) {
            kotlin.jvm.internal.m.d(this.x, i2);
        }
        if ((j2 & j5) != j3 && androidx.databinding.z.p >= 4) {
            this.y.setContentDescription(str2);
        }
        this.w.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.B != 0) {
                    return true;
                }
                return this.w.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 64L;
        }
        this.w.t();
        C();
    }
}
