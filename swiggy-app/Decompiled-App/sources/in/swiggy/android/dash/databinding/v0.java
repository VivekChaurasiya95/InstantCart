package in.swiggy.android.dash.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class v0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z H;
    public static final SparseIntArray I;
    public final DlsTextView A;
    public in.swiggy.android.dash.orderdetails.refund.d B;
    public final w0 C;
    public final t0 D;
    public u0 E;
    public u0 F;
    public long G;
    public final View w;
    public final RelativeLayout x;
    public final b y;
    public final b z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(8);
        H = zVar;
        zVar.Q(0, new String[]{"refund_received_message_layout", "refund_not_received_message_layout"}, new int[]{5, 6}, new int[]{in.swiggy.android.dash.i.refund_received_message_layout, in.swiggy.android.dash.i.refund_not_received_message_layout});
        int i2 = in.swiggy.android.dash.i.button_refund_received_layout;
        zVar.Q(1, new String[]{"button_refund_received_layout", "button_refund_received_layout"}, new int[]{3, 4}, new int[]{i2, i2});
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dash.h.divider_view, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(androidx.databinding.g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 8, H, I);
        View view2 = (View) objArrX[7];
        RelativeLayout relativeLayout = (RelativeLayout) objArrX[1];
        b bVar = (b) objArrX[4];
        b bVar2 = (b) objArrX[3];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        this.w = view2;
        this.x = relativeLayout;
        this.y = bVar;
        this.z = bVar2;
        this.A = dlsTextView;
        this.G = -1L;
        relativeLayout.setTag(null);
        w0 w0Var = (w0) objArrX[5];
        this.C = w0Var;
        if (w0Var != null) {
            w0Var.f10148k = this;
        }
        t0 t0Var = (t0) objArrX[6];
        this.D = t0Var;
        if (t0Var != null) {
            t0Var.f10148k = this;
        }
        if (bVar != null) {
            bVar.f10148k = this;
        }
        if (bVar2 != null) {
            bVar2.f10148k = this;
        }
        dlsTextView.setTag(null);
        linearLayout.setTag(null);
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
                this.G |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.G |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.G |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.G |= 8;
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
            this.G |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.z.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
        this.C.J(lifecycleOwner);
        this.D.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.B = (in.swiggy.android.dash.orderdetails.refund.d) obj;
        synchronized (this) {
            this.G |= 32;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x006c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0071  */
    /* JADX WARN: Code duplicated, block: B:38:0x007a  */
    /* JADX WARN: Code duplicated, block: B:39:0x007d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0088  */
    /* JADX WARN: Code duplicated, block: B:45:0x008b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0093  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        boolean z;
        boolean z2;
        u0 u0Var;
        u0 u0Var2;
        String str;
        u0 u0Var3;
        String str2;
        boolean z3;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        synchronized (this) {
            j2 = this.G;
            j3 = 0;
            this.G = 0L;
        }
        in.swiggy.android.dash.orderdetails.refund.d dVar = this.B;
        boolean z4 = false;
        if ((109 & j2) != 0) {
            if ((j2 & 96) == 0 || dVar == null) {
                u0Var3 = null;
                u0Var = null;
                str2 = null;
            } else {
                str2 = dVar.f40854j;
                u0Var3 = this.E;
                if (u0Var3 == null) {
                    u0Var3 = new u0(1);
                    this.E = u0Var3;
                }
                u0Var3.b = dVar;
                u0Var = this.F;
                if (u0Var == null) {
                    u0Var = new u0(0);
                    this.F = u0Var;
                }
                u0Var.b = dVar;
            }
            if ((j2 & 97) != j3) {
                j5 = 104;
                ObservableBoolean observableBoolean3 = dVar != null ? dVar.f40851g : null;
                R(0, observableBoolean3);
                if (observableBoolean3 != null) {
                    z3 = observableBoolean3.b;
                }
                if ((j2 & 100) != j3) {
                    if (dVar != null) {
                        observableBoolean2 = dVar.f40852h;
                    } else {
                        observableBoolean2 = null;
                    }
                    j4 = 100;
                    R(2, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z2 = observableBoolean2.b;
                    }
                    if ((j2 & j5) != j3) {
                        if (dVar != null) {
                            observableBoolean = dVar.f40853i;
                        } else {
                            observableBoolean = null;
                        }
                        R(3, observableBoolean);
                        if (observableBoolean != null) {
                            z4 = observableBoolean.b;
                        }
                    }
                    String str3 = str2;
                    u0Var2 = u0Var3;
                    z = z4;
                    z4 = z3;
                    str = str3;
                } else {
                    j4 = 100;
                }
                z2 = false;
                if ((j2 & j5) != j3) {
                    if (dVar != null) {
                        observableBoolean = dVar.f40853i;
                    } else {
                        observableBoolean = null;
                    }
                    R(3, observableBoolean);
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                    }
                }
                String str4 = str2;
                u0Var2 = u0Var3;
                z = z4;
                z4 = z3;
                str = str4;
            } else {
                j5 = 104;
            }
            z3 = false;
            if ((j2 & 100) != j3) {
                if (dVar != null) {
                    observableBoolean2 = dVar.f40852h;
                } else {
                    observableBoolean2 = null;
                }
                j4 = 100;
                R(2, observableBoolean2);
                if (observableBoolean2 != null) {
                    z2 = observableBoolean2.b;
                }
                if ((j2 & j5) != j3) {
                    if (dVar != null) {
                        observableBoolean = dVar.f40853i;
                    } else {
                        observableBoolean = null;
                    }
                    R(3, observableBoolean);
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                    }
                }
                String str5 = str2;
                u0Var2 = u0Var3;
                z = z4;
                z4 = z3;
                str = str5;
            } else {
                j4 = 100;
            }
            z2 = false;
            if ((j2 & j5) != j3) {
                if (dVar != null) {
                    observableBoolean = dVar.f40853i;
                } else {
                    observableBoolean = null;
                }
                R(3, observableBoolean);
                if (observableBoolean != null) {
                    z4 = observableBoolean.b;
                }
            }
            String str6 = str2;
            u0Var2 = u0Var3;
            z = z4;
            z4 = z3;
            str = str6;
        } else {
            j3 = 0;
            j4 = 100;
            j5 = 104;
            z = false;
            z2 = false;
            u0Var = null;
            u0Var2 = null;
            str = null;
        }
        if ((j2 & 97) != j3) {
            com.google.android.gms.common.wrappers.b.e(this.x, z4);
        }
        if ((j2 & j4) != j3) {
            com.google.android.gms.common.wrappers.b.e(this.C.f10142e, z2);
        }
        if ((j2 & 96) != j3) {
            this.C.getClass();
            this.D.Z(dVar);
            this.y.Z(u0Var);
            this.z.Z(u0Var2);
            com.bumptech.glide.d.y0(this.A, str);
        }
        if ((j2 & j5) != j3) {
            com.google.android.gms.common.wrappers.b.e(this.D.f10142e, z);
        }
        if ((j2 & 64) != j3) {
            this.y.a0(com.bumptech.glide.e.q(this.f10142e.getContext(), in.swiggy.android.dash.g.thumbs_down_orange));
            this.y.c0(this.f10142e.getResources().getString(in.swiggy.android.payment.f.no));
            this.z.a0(com.bumptech.glide.e.q(this.f10142e.getContext(), in.swiggy.android.dash.g.thumbs_up_orange));
            this.z.c0(this.f10142e.getResources().getString(in.swiggy.android.commonsui.ui.n.yes));
        }
        this.z.h();
        this.y.h();
        this.C.h();
        this.D.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.G != 0) {
                    return true;
                }
                return this.z.p() || this.y.p() || this.C.p() || this.D.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = 64L;
        }
        this.z.t();
        this.y.t();
        this.C.t();
        this.D.t();
        C();
    }
}
