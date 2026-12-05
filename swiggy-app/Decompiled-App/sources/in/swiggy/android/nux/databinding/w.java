package in.swiggy.android.nux.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.LifecycleOwner;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class w extends androidx.databinding.z {
    public static final androidx.work.impl.model.z E;
    public v A;
    public v B;
    public v C;
    public long D;
    public final f w;
    public final f x;
    public final f y;
    public in.swiggy.android.nux.viewmodels.loginsignup.n z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(4);
        E = zVar;
        int i2 = in.swiggy.android.nux.g.button_otp_request_mode;
        zVar.Q(0, new String[]{"button_otp_request_mode", "button_otp_request_mode", "button_otp_request_mode"}, new int[]{1, 2, 3}, new int[]{i2, i2, i2});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(androidx.databinding.g gVar, View view) {
        super(10, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, E, null);
        f fVar = (f) objArrX[2];
        f fVar2 = (f) objArrX[1];
        f fVar3 = (f) objArrX[3];
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        this.w = fVar;
        this.x = fVar2;
        this.y = fVar3;
        this.D = -1L;
        if (fVar != null) {
            fVar.f10148k = this;
        }
        if (fVar2 != null) {
            fVar2.f10148k = this;
        }
        if (fVar3 != null) {
            fVar3.f10148k = this;
        }
        linearLayout.setTag(null);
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
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 512;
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
        this.y.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.nux.viewmodels.loginsignup.n) obj);
        return true;
    }

    public final void Z(in.swiggy.android.nux.viewmodels.loginsignup.n nVar) {
        R(2, nVar);
        this.z = nVar;
        synchronized (this) {
            this.D |= 4;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0035  */
    /* JADX WARN: Code duplicated, block: B:45:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0095  */
    /* JADX WARN: Code duplicated, block: B:47:0x0098  */
    /* JADX WARN: Code duplicated, block: B:50:0x009f  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00db A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f2  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        v vVar;
        v vVar2;
        boolean z5;
        boolean z6;
        v vVar3;
        v vVar4;
        boolean z7;
        boolean z8;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        ObservableBoolean observableBoolean3;
        ObservableBoolean observableBoolean4;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.nux.viewmodels.loginsignup.n nVar = this.z;
        if ((2028 & j2) != 0) {
            if ((j2 & 1036) == 0) {
                z3 = false;
            } else {
                ObservableBoolean observableBoolean5 = nVar != null ? nVar.k2 : null;
                R(3, observableBoolean5);
                if (observableBoolean5 != null) {
                    z3 = observableBoolean5.b;
                } else {
                    z3 = false;
                }
            }
            if ((j2 & 1028) == 0 || nVar == null) {
                j4 = 1540;
                vVar4 = null;
                vVar = null;
                vVar2 = null;
            } else {
                vVar4 = this.A;
                if (vVar4 == null) {
                    j4 = 1540;
                    vVar4 = new v(2);
                    this.A = vVar4;
                } else {
                    j4 = 1540;
                }
                vVar4.b = nVar;
                vVar = this.B;
                if (vVar == null) {
                    vVar = new v(0);
                    this.B = vVar;
                }
                vVar.b = nVar;
                vVar2 = this.C;
                if (vVar2 == null) {
                    vVar2 = new v(1);
                    this.C = vVar2;
                }
                vVar2.b = nVar;
            }
            if ((j2 & 1060) != 0) {
                ObservableBoolean observableBoolean6 = nVar != null ? nVar.x2 : null;
                j5 = 1284;
                R(5, observableBoolean6);
                z7 = observableBoolean6 != null ? observableBoolean6.b : false;
                if ((j2 & 1092) == 0) {
                    z5 = false;
                } else {
                    if (nVar != null) {
                        observableBoolean4 = nVar.j2;
                    } else {
                        observableBoolean4 = null;
                    }
                    R(6, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z5 = observableBoolean4.b;
                    } else {
                        z5 = false;
                    }
                }
                if ((j2 & 1156) != 0) {
                    if (nVar != null) {
                        observableBoolean3 = nVar.w2;
                    } else {
                        observableBoolean3 = null;
                    }
                    j3 = 1156;
                    R(7, observableBoolean3);
                    z6 = observableBoolean3 != null ? observableBoolean3.b : false;
                    if ((j2 & j5) == 0) {
                        z8 = false;
                    } else {
                        if (nVar != null) {
                            observableBoolean2 = nVar.y2;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(8, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z8 = observableBoolean2.b;
                        } else {
                            z8 = false;
                        }
                    }
                    if ((j2 & j4) == 0) {
                        z = z7;
                        z2 = z8;
                        vVar3 = vVar4;
                        z4 = false;
                    } else {
                        if (nVar != null) {
                            observableBoolean = nVar.l2;
                        } else {
                            observableBoolean = null;
                        }
                        R(9, observableBoolean);
                        if (observableBoolean != null) {
                            v vVar5 = vVar4;
                            z4 = observableBoolean.b;
                            z = z7;
                            z2 = z8;
                            vVar3 = vVar5;
                        } else {
                            z = z7;
                            z2 = z8;
                            vVar3 = vVar4;
                            z4 = false;
                        }
                    }
                } else {
                    j3 = 1156;
                }
                if ((j2 & j5) == 0) {
                    z8 = false;
                } else {
                    if (nVar != null) {
                        observableBoolean2 = nVar.y2;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(8, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z8 = observableBoolean2.b;
                    } else {
                        z8 = false;
                    }
                }
                if ((j2 & j4) == 0) {
                    z = z7;
                    z2 = z8;
                    vVar3 = vVar4;
                    z4 = false;
                } else {
                    if (nVar != null) {
                        observableBoolean = nVar.l2;
                    } else {
                        observableBoolean = null;
                    }
                    R(9, observableBoolean);
                    if (observableBoolean != null) {
                        v vVar6 = vVar4;
                        z4 = observableBoolean.b;
                        z = z7;
                        z2 = z8;
                        vVar3 = vVar6;
                    } else {
                        z = z7;
                        z2 = z8;
                        vVar3 = vVar4;
                        z4 = false;
                    }
                }
            } else {
                j5 = 1284;
            }
            if ((j2 & 1092) == 0) {
                z5 = false;
            } else {
                if (nVar != null) {
                    observableBoolean4 = nVar.j2;
                } else {
                    observableBoolean4 = null;
                }
                R(6, observableBoolean4);
                if (observableBoolean4 != null) {
                    z5 = observableBoolean4.b;
                } else {
                    z5 = false;
                }
            }
            if ((j2 & 1156) != 0) {
                if (nVar != null) {
                    observableBoolean3 = nVar.w2;
                } else {
                    observableBoolean3 = null;
                }
                j3 = 1156;
                R(7, observableBoolean3);
                if (observableBoolean3 != null) {
                }
                if ((j2 & j5) == 0) {
                    z8 = false;
                } else {
                    if (nVar != null) {
                        observableBoolean2 = nVar.y2;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(8, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z8 = observableBoolean2.b;
                    } else {
                        z8 = false;
                    }
                }
                if ((j2 & j4) == 0) {
                    z = z7;
                    z2 = z8;
                    vVar3 = vVar4;
                    z4 = false;
                } else {
                    if (nVar != null) {
                        observableBoolean = nVar.l2;
                    } else {
                        observableBoolean = null;
                    }
                    R(9, observableBoolean);
                    if (observableBoolean != null) {
                        v vVar7 = vVar4;
                        z4 = observableBoolean.b;
                        z = z7;
                        z2 = z8;
                        vVar3 = vVar7;
                    } else {
                        z = z7;
                        z2 = z8;
                        vVar3 = vVar4;
                        z4 = false;
                    }
                }
            } else {
                j3 = 1156;
            }
            if ((j2 & j5) == 0) {
                z8 = false;
            } else {
                if (nVar != null) {
                    observableBoolean2 = nVar.y2;
                } else {
                    observableBoolean2 = null;
                }
                R(8, observableBoolean2);
                if (observableBoolean2 != null) {
                    z8 = observableBoolean2.b;
                } else {
                    z8 = false;
                }
            }
            if ((j2 & j4) == 0) {
                z = z7;
                z2 = z8;
                vVar3 = vVar4;
                z4 = false;
            } else {
                if (nVar != null) {
                    observableBoolean = nVar.l2;
                } else {
                    observableBoolean = null;
                }
                R(9, observableBoolean);
                if (observableBoolean != null) {
                    v vVar8 = vVar4;
                    z4 = observableBoolean.b;
                    z = z7;
                    z2 = z8;
                    vVar3 = vVar8;
                } else {
                    z = z7;
                    z2 = z8;
                    vVar3 = vVar4;
                    z4 = false;
                }
            }
        } else {
            j3 = 1156;
            j4 = 1540;
            j5 = 1284;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            vVar = null;
            vVar2 = null;
            z5 = false;
            z6 = false;
            vVar3 = null;
        }
        if ((j2 & j5) != 0) {
            com.facebook.appevents.c.z0(this.w.f10142e, z2);
        }
        if ((j2 & 1028) != 0) {
            this.w.Z(vVar2);
            this.x.Z(vVar);
            this.y.Z(vVar3);
        }
        if ((j2 & 1036) != 0) {
            this.w.a0(z3);
        }
        if ((FileUtils.ONE_KB & j2) != 0) {
            this.w.c0(com.bumptech.glide.e.q(this.f10142e.getContext(), in.swiggy.android.nux.e.ic_call));
            this.w.d0("call");
            this.x.c0(com.bumptech.glide.e.q(this.f10142e.getContext(), in.swiggy.android.nux.e.ic_sms));
            this.x.d0("sms");
            this.y.c0(com.bumptech.glide.e.q(this.f10142e.getContext(), in.swiggy.android.nux.e.ic_whatsapp));
            this.y.d0("whatsapp");
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.z0(this.x.f10142e, z6);
        }
        if ((j2 & 1092) != 0) {
            this.x.a0(z5);
        }
        if ((j2 & 1060) != 0) {
            com.facebook.appevents.c.z0(this.y.f10142e, z);
        }
        if ((j2 & j4) != 0) {
            this.y.a0(z4);
        }
        this.x.h();
        this.w.h();
        this.y.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.D != 0) {
                    return true;
                }
                return this.x.p() || this.w.p() || this.y.p();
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
        this.x.t();
        this.w.t();
        this.y.t();
        C();
    }
}
