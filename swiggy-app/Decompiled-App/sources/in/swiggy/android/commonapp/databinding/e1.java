package in.swiggy.android.commonapp.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class e1 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z D;
    public in.swiggy.android.discovery.usecases.o0 A;
    public int B;
    public long C;
    public final w w;
    public final x0 x;
    public final FrameLayout y;
    public final View z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(5);
        D = zVar;
        zVar.Q(1, new String[]{"discovery_facet_bar", "collection_activity_toolbar_shimmer_layout"}, new int[]{3, 4}, new int[]{in.swiggy.android.commonapp.i.discovery_facet_bar, in.swiggy.android.commonapp.i.collection_activity_toolbar_shimmer_layout});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(androidx.databinding.g gVar, View view) {
        super(7, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, D, null);
        w wVar = (w) objArrX[4];
        x0 x0Var = (x0) objArrX[3];
        FrameLayout frameLayout = (FrameLayout) objArrX[1];
        View view2 = (View) objArrX[2];
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArrX[0];
        this.w = wVar;
        this.x = x0Var;
        this.y = frameLayout;
        this.z = view2;
        this.C = -1L;
        if (wVar != null) {
            wVar.f10148k = this;
        }
        if (x0Var != null) {
            x0Var.f10148k = this;
        }
        frameLayout.setTag(null);
        view2.setTag(null);
        linearLayoutCompat.setTag(null);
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
                    this.C |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 64;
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
        this.x.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            a0((in.swiggy.android.discovery.usecases.o0) obj);
            return true;
        }
        if (79 == i2) {
            Z(((Integer) obj).intValue());
            return true;
        }
        if (224 != i2) {
            return false;
        }
        ((Integer) obj).intValue();
        return true;
    }

    public final void Z(int i2) {
        this.B = i2;
        synchronized (this) {
            this.C |= 256;
        }
        c(79);
        C();
    }

    public final void a0(in.swiggy.android.discovery.usecases.o0 o0Var) {
        this.A = o0Var;
        synchronized (this) {
            this.C |= 128;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    /* JADX WARN: Code duplicated, block: B:29:0x0059  */
    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0066  */
    /* JADX WARN: Code duplicated, block: B:36:0x006f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0073  */
    /* JADX WARN: Code duplicated, block: B:39:0x0076  */
    /* JADX WARN: Code duplicated, block: B:42:0x007d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0084  */
    /* JADX WARN: Code duplicated, block: B:46:0x008b  */
    /* JADX WARN: Code duplicated, block: B:47:0x008e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0095 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0097  */
    /* JADX WARN: Code duplicated, block: B:52:0x0099  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:76:0x00df  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        long j3;
        boolean z2;
        in.swiggy.android.discovery.usecases.y1 y1Var;
        in.swiggy.android.discovery.viewmodels.e eVar;
        in.swiggy.android.feature.search.facets.u uVar;
        boolean z3;
        boolean z4;
        ObservableField observableField;
        Integer num;
        ObservableField observableField2;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.discovery.usecases.o0 o0Var = this.A;
        int i2 = this.B;
        if ((1487 & j2) != 0) {
            in.swiggy.android.discovery.usecases.k1 k1VarO4 = o0Var != null ? o0Var.o4() : null;
            y1Var = k1VarO4 != null ? k1VarO4.C : null;
            if ((j2 & 1153) != 0) {
                j3 = 16384;
                ObservableField observableField3 = y1Var != null ? y1Var.f43029i : null;
                R(0, observableField3);
                eVar = observableField3 != null ? (in.swiggy.android.discovery.viewmodels.e) observableField3.e() : null;
                if ((j2 & 1154) == 0) {
                    uVar = null;
                } else {
                    if (y1Var != null) {
                        observableField2 = y1Var.f43030j;
                    } else {
                        observableField2 = null;
                    }
                    R(1, observableField2);
                    if (observableField2 != null) {
                        uVar = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                    } else {
                        uVar = null;
                    }
                }
                if ((j2 & 1484) != 0) {
                    z = true;
                    if (y1Var != null) {
                        observableField = y1Var.f43033m;
                    } else {
                        observableField = null;
                    }
                    R(2, observableField);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    if (androidx.databinding.z.F(num) == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((j2 & 1220) != 0) {
                        if (z2) {
                            j2 |= 4096;
                        } else {
                            j2 |= 2048;
                        }
                    }
                    if ((j2 & 1420) != 0) {
                        if (z2) {
                            j2 |= j3;
                        } else {
                            j2 |= 8192;
                        }
                    }
                } else {
                    z = true;
                    z2 = false;
                }
            } else {
                j3 = 16384;
            }
            if ((j2 & 1154) == 0) {
                uVar = null;
            } else {
                if (y1Var != null) {
                    observableField2 = y1Var.f43030j;
                } else {
                    observableField2 = null;
                }
                R(1, observableField2);
                if (observableField2 != null) {
                    uVar = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                } else {
                    uVar = null;
                }
            }
            if ((j2 & 1484) != 0) {
                z = true;
                if (y1Var != null) {
                    observableField = y1Var.f43033m;
                } else {
                    observableField = null;
                }
                R(2, observableField);
                if (observableField != null) {
                    num = (Integer) observableField.e();
                } else {
                    num = null;
                }
                if (androidx.databinding.z.F(num) == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((j2 & 1220) != 0) {
                    if (z2) {
                        j2 |= 4096;
                    } else {
                        j2 |= 2048;
                    }
                }
                if ((j2 & 1420) != 0) {
                    if (z2) {
                        j2 |= j3;
                    } else {
                        j2 |= 8192;
                    }
                }
            } else {
                z = true;
                z2 = false;
            }
        } else {
            z = true;
            j3 = 16384;
            z2 = false;
            y1Var = null;
            eVar = null;
            uVar = null;
        }
        boolean z5 = ((j2 & j3) == 0 || i2 != 0) ? false : z;
        if ((4096 & j2) == 0) {
            z3 = false;
        } else {
            ObservableInt observableInt = y1Var != null ? y1Var.f43031k : null;
            R(6, observableInt);
            if ((observableInt != null ? observableInt.b : 0) == 0) {
                z3 = z;
            } else {
                z3 = false;
            }
        }
        if ((j2 & 1220) == 0 || !z2) {
            z3 = false;
        }
        long j4 = j2 & 1420;
        if (j4 != 0) {
            if (!z2) {
                z5 = false;
            }
            if (j4 != 0) {
                j2 = z5 ? j2 | 65536 : j2 | 32768;
            }
        } else {
            z5 = false;
        }
        if ((65536 & j2) != 0) {
            ObservableBoolean observableBooleanH4 = o0Var != null ? o0Var.h4() : null;
            R(3, observableBooleanH4);
            z4 = !(observableBooleanH4 != null ? observableBooleanH4.b : false);
        } else {
            z4 = false;
        }
        long j5 = j2 & 1420;
        boolean z6 = (j5 == 0 || !z5) ? false : z4;
        if ((j2 & 1220) != 0) {
            com.facebook.appevents.c.z0(this.w.f10142e, z3);
        }
        if ((j2 & 1154) != 0) {
            this.w.Z(uVar);
        }
        if ((j2 & 1153) != 0) {
            this.x.Z(eVar);
        }
        if ((j2 & 1156) != 0) {
            com.facebook.appevents.c.z0(this.y, z2);
        }
        if (j5 != 0) {
            com.facebook.appevents.c.z0(this.z, z6);
        }
        this.x.h();
        this.w.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.C != 0) {
                    return true;
                }
                return this.x.p() || this.w.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = FileUtils.ONE_KB;
        }
        this.x.t();
        this.w.t();
        C();
    }
}
