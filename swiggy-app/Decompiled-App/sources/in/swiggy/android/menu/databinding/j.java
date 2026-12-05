package in.swiggy.android.menu.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.menu.header.o0;
import in.swiggy.android.menu.header.q0;
import kotlin.Lazy;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends androidx.databinding.z {
    public static final androidx.work.impl.model.z F;
    public final z A;
    public final u B;
    public final k0 C;
    public in.swiggy.android.menu.header.h0 D;
    public long E;
    public final ConstraintLayout w;
    public final p x;
    public final b y;
    public final q z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(7);
        F = zVar;
        zVar.Q(0, new String[]{"group_order_menu_layout", "menu_header_orderability_info_layout", "menu_header_closing_time_layout", "menu_header_restaurant_info_layout", "menu_header_food_delivery_info_layout", "restaurant_swiggy_one_v4"}, new int[]{1, 2, 3, 4, 5, 6}, new int[]{in.swiggy.android.menu.f.group_order_menu_layout, in.swiggy.android.menu.f.menu_header_orderability_info_layout, in.swiggy.android.menu.f.menu_header_closing_time_layout, in.swiggy.android.menu.f.menu_header_restaurant_info_layout, in.swiggy.android.menu.f.menu_header_food_delivery_info_layout, in.swiggy.android.menu.f.restaurant_swiggy_one_v4});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(androidx.databinding.g gVar, View view) {
        super(13, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, F, null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        p pVar = (p) objArrX[3];
        b bVar = (b) objArrX[1];
        q qVar = (q) objArrX[5];
        z zVar = (z) objArrX[4];
        u uVar = (u) objArrX[2];
        k0 k0Var = (k0) objArrX[6];
        this.w = constraintLayout;
        this.x = pVar;
        this.y = bVar;
        this.z = qVar;
        this.A = zVar;
        this.B = uVar;
        this.C = k0Var;
        this.E = -1L;
        constraintLayout.setTag(null);
        if (pVar != null) {
            pVar.f10148k = this;
        }
        if (bVar != null) {
            bVar.f10148k = this;
        }
        if (qVar != null) {
            qVar.f10148k = this;
        }
        if (zVar != null) {
            zVar.f10148k = this;
        }
        if (uVar != null) {
            uVar.f10148k = this;
        }
        if (k0Var != null) {
            k0Var.f10148k = this;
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
                    this.E |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 4096;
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
        this.B.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
        this.A.J(lifecycleOwner);
        this.z.J(lifecycleOwner);
        this.C.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.menu.header.h0) obj);
        return true;
    }

    public final void Z(in.swiggy.android.menu.header.h0 h0Var) {
        this.D = h0Var;
        synchronized (this) {
            this.E |= 8192;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0181 A[PHI: r14
  0x0181: PHI (r14v2 in.swiggy.android.menu.header.j) = (r14v1 in.swiggy.android.menu.header.j), (r14v4 in.swiggy.android.menu.header.j) binds: [B:94:0x0160, B:104:0x017c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:19:0x005e  */
    /* JADX WARN: Code duplicated, block: B:21:0x0062  */
    /* JADX WARN: Code duplicated, block: B:22:0x006b  */
    /* JADX WARN: Code duplicated, block: B:25:0x007a  */
    /* JADX WARN: Code duplicated, block: B:26:0x007d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0080  */
    /* JADX WARN: Code duplicated, block: B:29:0x0083  */
    /* JADX WARN: Code duplicated, block: B:30:0x0085  */
    /* JADX WARN: Code duplicated, block: B:33:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0094  */
    /* JADX WARN: Code duplicated, block: B:35:0x0097  */
    /* JADX WARN: Code duplicated, block: B:38:0x009d  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:43:0x00af  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00de  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:73:0x0101 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x0103  */
    /* JADX WARN: Code duplicated, block: B:75:0x0108  */
    /* JADX WARN: Code duplicated, block: B:78:0x010d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0110  */
    /* JADX WARN: Code duplicated, block: B:81:0x0113  */
    /* JADX WARN: Code duplicated, block: B:82:0x0118  */
    /* JADX WARN: Code duplicated, block: B:85:0x011d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x011f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0135  */
    /* JADX WARN: Code duplicated, block: B:91:0x0138  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        o0 o0Var;
        boolean z;
        int i2;
        in.swiggy.android.menu.header.v vVar;
        in.swiggy.android.menu.header.a0 a0Var;
        q0 q0Var;
        in.swiggy.android.menu.header.t tVar;
        boolean z2;
        boolean z3;
        in.swiggy.android.menu.header.f0 f0Var;
        ObservableField observableField;
        in.swiggy.android.menu.header.j jVar;
        boolean z4;
        boolean z5;
        boolean z6;
        in.swiggy.android.menu.header.v vVar2;
        in.swiggy.android.menu.header.a0 a0VarV3;
        q0 q0Var2;
        boolean z7;
        boolean z8;
        in.swiggy.android.menu.header.f0 f0Var2;
        ObservableField observableField2;
        in.swiggy.android.menu.header.j jVar2;
        int iF;
        long j8;
        o0 o0VarW3;
        String str;
        boolean zIsEmpty;
        long j9;
        ObservableBoolean observableBoolean;
        ObservableField observableField3;
        Integer num;
        ObservableBoolean observableBoolean2;
        ObservableBoolean observableBoolean3;
        ObservableBoolean observableBoolean4;
        Lazy lazy;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        in.swiggy.android.menu.header.h0 h0Var = this.D;
        if ((24927 & j2) != 0) {
            if ((j2 & 24576) != 0) {
                if (h0Var != null) {
                    a0VarV3 = h0Var.V3();
                    vVar2 = (in.swiggy.android.menu.header.v) h0Var.v2.getF87262a();
                    j4 = 32768;
                    q0Var2 = (q0) h0Var.D2.getF87262a();
                    lazy = h0Var.A2;
                } else {
                    j4 = 32768;
                    vVar2 = null;
                    a0VarV3 = null;
                    q0Var2 = null;
                    lazy = null;
                }
                in.swiggy.android.menu.header.t tVar2 = lazy != null ? (in.swiggy.android.menu.header.t) lazy.getF87262a() : null;
                if ((j2 & 24596) != 0) {
                    j5 = 24586;
                    if (h0Var != null) {
                        observableBoolean3 = h0Var.X;
                        observableBoolean4 = h0Var.A0;
                        j6 = 24832;
                        f0Var2 = h0Var.H2;
                    } else {
                        j6 = 24832;
                        observableBoolean3 = null;
                        observableBoolean4 = null;
                        f0Var2 = null;
                    }
                    R(2, observableBoolean3);
                    R(4, observableBoolean4);
                    if (observableBoolean3 != null) {
                        z7 = observableBoolean3.b;
                    } else {
                        z7 = false;
                    }
                    if (observableBoolean4 != null) {
                        z8 = observableBoolean4.b;
                    } else {
                        z8 = false;
                    }
                } else {
                    j5 = 24586;
                    j6 = 24832;
                    z7 = false;
                    z8 = false;
                    f0Var2 = null;
                }
                if ((j2 & 24585) != 0) {
                    if (h0Var != null) {
                        observableField2 = h0Var.a2;
                    } else {
                        observableField2 = null;
                    }
                    R(3, observableField2);
                    if (observableField2 != null) {
                        jVar2 = (in.swiggy.android.menu.header.j) observableField2.e();
                    } else {
                        jVar2 = null;
                    }
                    j7 = 24640;
                    if (jVar2 != null) {
                        observableBoolean2 = jVar2.H;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(0, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z4 = observableBoolean2.b;
                    } else {
                        z4 = false;
                    }
                } else {
                    j7 = 24640;
                    z4 = false;
                    observableField2 = null;
                    jVar2 = null;
                }
                if ((j2 & j7) != 0) {
                    if (h0Var != null) {
                        observableField3 = h0Var.J;
                    } else {
                        observableField3 = null;
                    }
                    R(6, observableField3);
                    if (observableField3 != null) {
                        num = (Integer) observableField3.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                } else {
                    iF = 0;
                }
                if ((j2 & j6) != 0) {
                    if (h0Var != null) {
                        observableBoolean = h0Var.K;
                    } else {
                        observableBoolean = null;
                    }
                    j3 = j2;
                    R(8, observableBoolean);
                    boolean z9 = observableBoolean != null ? observableBoolean.b : false;
                    j8 = j3 & j5;
                    if (j8 != 0) {
                        if (h0Var != null) {
                            o0VarW3 = h0Var.W3();
                        } else {
                            o0VarW3 = null;
                        }
                        if (o0VarW3 != null) {
                            str = o0VarW3.f55962h;
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            zIsEmpty = str.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        z5 = !zIsEmpty;
                        if (j8 != 0) {
                            if (zIsEmpty) {
                                j9 = j3 | j4;
                            } else {
                                j9 = j3 | 65536;
                            }
                            j3 = j9;
                        }
                        o0Var = o0VarW3;
                    } else {
                        o0Var = null;
                        z5 = false;
                    }
                    jVar = jVar2;
                    observableField = observableField2;
                    f0Var = f0Var2;
                    z3 = z8;
                    z2 = z7;
                    tVar = tVar2;
                    q0Var = q0Var2;
                    a0Var = a0VarV3;
                    vVar = vVar2;
                    i2 = iF;
                    z = z9;
                } else {
                    j3 = j2;
                }
                j8 = j3 & j5;
                if (j8 != 0) {
                    if (h0Var != null) {
                        o0VarW3 = h0Var.W3();
                    } else {
                        o0VarW3 = null;
                    }
                    if (o0VarW3 != null) {
                        str = o0VarW3.f55962h;
                    } else {
                        str = null;
                    }
                    if (str != null) {
                        zIsEmpty = str.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    z5 = !zIsEmpty;
                    if (j8 != 0) {
                        if (zIsEmpty) {
                            j9 = j3 | 65536;
                        } else {
                            j9 = j3 | j4;
                        }
                        j3 = j9;
                    }
                    o0Var = o0VarW3;
                } else {
                    o0Var = null;
                    z5 = false;
                }
                jVar = jVar2;
                observableField = observableField2;
                f0Var = f0Var2;
                z3 = z8;
                z2 = z7;
                tVar = tVar2;
                q0Var = q0Var2;
                a0Var = a0VarV3;
                vVar = vVar2;
                i2 = iF;
                z = z9;
            } else {
                j4 = 32768;
                vVar2 = null;
                a0VarV3 = null;
                q0Var2 = null;
            }
            if ((j2 & 24596) != 0) {
                j5 = 24586;
                if (h0Var != null) {
                    observableBoolean3 = h0Var.X;
                    observableBoolean4 = h0Var.A0;
                    j6 = 24832;
                    f0Var2 = h0Var.H2;
                } else {
                    j6 = 24832;
                    observableBoolean3 = null;
                    observableBoolean4 = null;
                    f0Var2 = null;
                }
                R(2, observableBoolean3);
                R(4, observableBoolean4);
                if (observableBoolean3 != null) {
                    z7 = observableBoolean3.b;
                } else {
                    z7 = false;
                }
                if (observableBoolean4 != null) {
                    z8 = observableBoolean4.b;
                } else {
                    z8 = false;
                }
            } else {
                j5 = 24586;
                j6 = 24832;
                z7 = false;
                z8 = false;
                f0Var2 = null;
            }
            if ((j2 & 24585) != 0) {
                if (h0Var != null) {
                    observableField2 = h0Var.a2;
                } else {
                    observableField2 = null;
                }
                R(3, observableField2);
                if (observableField2 != null) {
                    jVar2 = (in.swiggy.android.menu.header.j) observableField2.e();
                } else {
                    jVar2 = null;
                }
                j7 = 24640;
                if (jVar2 != null) {
                    observableBoolean2 = jVar2.H;
                } else {
                    observableBoolean2 = null;
                }
                R(0, observableBoolean2);
                if (observableBoolean2 != null) {
                    z4 = observableBoolean2.b;
                } else {
                    z4 = false;
                }
            } else {
                j7 = 24640;
                z4 = false;
                observableField2 = null;
                jVar2 = null;
            }
            if ((j2 & j7) != 0) {
                if (h0Var != null) {
                    observableField3 = h0Var.J;
                } else {
                    observableField3 = null;
                }
                R(6, observableField3);
                if (observableField3 != null) {
                    num = (Integer) observableField3.e();
                } else {
                    num = null;
                }
                iF = androidx.databinding.z.F(num);
            } else {
                iF = 0;
            }
            if ((j2 & j6) != 0) {
                if (h0Var != null) {
                    observableBoolean = h0Var.K;
                } else {
                    observableBoolean = null;
                }
                j3 = j2;
                R(8, observableBoolean);
                if (observableBoolean != null) {
                }
                j8 = j3 & j5;
                if (j8 != 0) {
                    if (h0Var != null) {
                        o0VarW3 = h0Var.W3();
                    } else {
                        o0VarW3 = null;
                    }
                    if (o0VarW3 != null) {
                        str = o0VarW3.f55962h;
                    } else {
                        str = null;
                    }
                    if (str != null) {
                        zIsEmpty = str.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    z5 = !zIsEmpty;
                    if (j8 != 0) {
                        if (zIsEmpty) {
                            j9 = j3 | 65536;
                        } else {
                            j9 = j3 | j4;
                        }
                        j3 = j9;
                    }
                    o0Var = o0VarW3;
                } else {
                    o0Var = null;
                    z5 = false;
                }
                jVar = jVar2;
                observableField = observableField2;
                f0Var = f0Var2;
                z3 = z8;
                z2 = z7;
                tVar = tVar2;
                q0Var = q0Var2;
                a0Var = a0VarV3;
                vVar = vVar2;
                i2 = iF;
                z = z9;
            } else {
                j3 = j2;
            }
            j8 = j3 & j5;
            if (j8 != 0) {
                if (h0Var != null) {
                    o0VarW3 = h0Var.W3();
                } else {
                    o0VarW3 = null;
                }
                if (o0VarW3 != null) {
                    str = o0VarW3.f55962h;
                } else {
                    str = null;
                }
                if (str != null) {
                    zIsEmpty = str.isEmpty();
                } else {
                    zIsEmpty = false;
                }
                z5 = !zIsEmpty;
                if (j8 != 0) {
                    if (zIsEmpty) {
                        j9 = j3 | 65536;
                    } else {
                        j9 = j3 | j4;
                    }
                    j3 = j9;
                }
                o0Var = o0VarW3;
            } else {
                o0Var = null;
                z5 = false;
            }
            jVar = jVar2;
            observableField = observableField2;
            f0Var = f0Var2;
            z3 = z8;
            z2 = z7;
            tVar = tVar2;
            q0Var = q0Var2;
            a0Var = a0VarV3;
            vVar = vVar2;
            i2 = iF;
            z = z9;
        } else {
            j3 = j2;
            j4 = 32768;
            j5 = 24586;
            j6 = 24832;
            j7 = 24640;
            o0Var = null;
            z = false;
            i2 = 0;
            vVar = null;
            a0Var = null;
            q0Var = null;
            tVar = null;
            z2 = false;
            z3 = false;
            f0Var = null;
            observableField = null;
            jVar = null;
            z4 = false;
            z5 = false;
        }
        if ((j3 & j4) == 0) {
            z6 = false;
        } else {
            if (h0Var != null) {
                observableField = h0Var.a2;
            }
            R(3, observableField);
            if (observableField != null) {
                jVar = (in.swiggy.android.menu.header.j) observableField.e();
            }
            ObservableBoolean observableBoolean5 = jVar != null ? jVar.G : null;
            R(1, observableBoolean5);
            if (observableBoolean5 != null) {
                z6 = observableBoolean5.b;
            } else {
                z6 = false;
            }
        }
        long j10 = j3 & j5;
        if (j10 == 0) {
            z6 = false;
        } else if (z5) {
            z6 = true;
        }
        if ((j3 & 16384) != 0) {
            com.facebook.appevents.c.R(this.w);
            this.z.a0(true);
            this.z.Z(false);
        }
        if ((j3 & j7) != 0) {
            in.swiggy.android.network.interceptors.v.A(this.w, i2);
        }
        if ((j3 & 24596) != 0) {
            in.swiggy.android.menu.adapter.h.b(this.w, f0Var, z2, z3);
        }
        if ((j3 & 24584) != 0) {
            this.x.Z(jVar);
        }
        if ((j3 & 24585) != 0) {
            com.facebook.appevents.c.z0(this.x.f10142e, z4);
        }
        if ((j3 & 24576) != 0) {
            this.y.Z(vVar);
            this.z.c0(tVar);
            this.A.a0(a0Var);
            this.B.a0(o0Var);
            this.B.Z(tVar);
            this.C.Z(q0Var);
        }
        if (j10 != 0) {
            this.A.Z(Boolean.valueOf(z6));
        }
        if ((j3 & j6) != 0) {
            com.facebook.appevents.c.z0(this.C.f10142e, z);
        }
        this.y.h();
        this.B.h();
        this.x.h();
        this.A.h();
        this.z.h();
        this.C.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.E != 0) {
                    return true;
                }
                return this.y.p() || this.B.p() || this.x.p() || this.A.p() || this.z.p() || this.C.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.E = 16384L;
        }
        this.y.t();
        this.B.t();
        this.x.t();
        this.A.t();
        this.z.t();
        this.C.t();
        C();
    }
}
