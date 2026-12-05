package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class g6 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z I;
    public static final SparseIntArray J;
    public final View A;
    public final RecyclerView B;
    public final ConstraintLayout C;
    public final i6 D;
    public final ComposeView E;
    public in.swiggy.android.feature.rating.sampling.viewmodel.c F;
    public e6 G;
    public long H;
    public final DlsIcon w;
    public final DlsTextView x;
    public final DlsTextView y;
    public final f6 z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(12);
        I = zVar;
        zVar.Q(0, new String[]{"rating_shimmer_layout", "rating_sample_error_layout"}, new int[]{7, 8}, new int[]{in.swiggy.android.commonapp.i.rating_shimmer_layout, in.swiggy.android.commonapp.i.rating_sample_error_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.header, 9);
        sparseIntArray.put(in.swiggy.android.commonapp.h.fake_shadow, 10);
        sparseIntArray.put(in.swiggy.android.commonapp.h.submit_button_container, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g6(androidx.databinding.g gVar, View view) {
        super(10, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 12, I, J);
        DlsIcon dlsIcon = (DlsIcon) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        f6 f6Var = (f6) objArrX[8];
        View view2 = (View) objArrX[10];
        RecyclerView recyclerView = (RecyclerView) objArrX[5];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[4];
        i6 i6Var = (i6) objArrX[7];
        ComposeView composeView = (ComposeView) objArrX[6];
        this.w = dlsIcon;
        this.x = dlsTextView;
        this.y = dlsTextView2;
        this.z = f6Var;
        this.A = view2;
        this.B = recyclerView;
        this.C = constraintLayout2;
        this.D = i6Var;
        this.E = composeView;
        this.H = -1L;
        dlsIcon.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        if (f6Var != null) {
            f6Var.f10148k = this;
        }
        recyclerView.setTag(null);
        constraintLayout.setTag(null);
        constraintLayout2.setTag(null);
        if (i6Var != null) {
            i6Var.f10148k = this;
        }
        composeView.setTag(null);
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
                    this.H |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 512;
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
        this.D.J(lifecycleOwner);
        this.z.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.F = (in.swiggy.android.feature.rating.sampling.viewmodel.c) obj;
        synchronized (this) {
            this.H |= FileUtils.ONE_KB;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0130 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x0132  */
    /* JADX WARN: Code duplicated, block: B:103:0x0137  */
    /* JADX WARN: Code duplicated, block: B:106:0x0141  */
    /* JADX WARN: Code duplicated, block: B:107:0x0144  */
    /* JADX WARN: Code duplicated, block: B:109:0x0147 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x0149  */
    /* JADX WARN: Code duplicated, block: B:112:0x014e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0154  */
    /* JADX WARN: Code duplicated, block: B:115:0x0156  */
    /* JADX WARN: Code duplicated, block: B:117:0x015b  */
    /* JADX WARN: Code duplicated, block: B:135:0x019f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:140:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:142:0x01a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:143:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:145:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:148:0x01bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:149:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:151:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:153:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:154:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:156:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:157:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:159:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:162:0x01df  */
    /* JADX WARN: Code duplicated, block: B:163:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:166:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:169:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:16:0x0047  */
    /* JADX WARN: Code duplicated, block: B:172:0x020a  */
    /* JADX WARN: Code duplicated, block: B:175:0x0215  */
    /* JADX WARN: Code duplicated, block: B:178:0x0220  */
    /* JADX WARN: Code duplicated, block: B:181:0x0233  */
    /* JADX WARN: Code duplicated, block: B:184:0x0260  */
    /* JADX WARN: Code duplicated, block: B:187:0x026b  */
    /* JADX WARN: Code duplicated, block: B:190:0x0278  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:86:0x0103  */
    /* JADX WARN: Code duplicated, block: B:88:0x010b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0115 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x0117  */
    /* JADX WARN: Code duplicated, block: B:93:0x011a  */
    /* JADX WARN: Code duplicated, block: B:96:0x0121  */
    /* JADX WARN: Code duplicated, block: B:97:0x0128  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        String str;
        e6 e6Var;
        String str2;
        androidx.databinding.q qVar;
        kotlinx.coroutines.flow.q0 q0Var;
        int i2;
        int i3;
        int i4;
        boolean z;
        boolean z2;
        boolean z3;
        long j4;
        int i5;
        int i6;
        int i7;
        long j5;
        long j6;
        int i8;
        long j7;
        ObservableBoolean observableBoolean;
        boolean z4;
        long j8;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.H;
            this.H = 0L;
        }
        in.swiggy.android.feature.rating.sampling.viewmodel.c cVar = this.F;
        long j9 = 3200;
        if ((4083 & j2) != 0) {
            if ((j2 & 3073) == 0) {
                str = null;
            } else {
                ObservableField observableField2 = cVar != null ? cVar.f49969k : null;
                R(0, observableField2);
                if (observableField2 != null) {
                    str = (String) observableField2.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 3138) != 0) {
                ObservableBoolean observableBoolean2 = cVar != null ? cVar.p : null;
                R(1, observableBoolean2);
                boolean z5 = observableBoolean2 != null ? observableBoolean2.b : false;
                if ((j2 & 3074) != 0) {
                    j2 |= z5 ? 8192L : 4096L;
                }
                i8 = ((j2 & 3074) == 0 || z5) ? 0 : 8;
                z = !z5;
                if ((j2 & 3138) != 0) {
                    j2 = !z5 ? j2 | 10485760 : j2 | 5242880;
                }
            } else {
                i8 = 0;
                z = false;
            }
            if ((j2 & 3072) == 0 || cVar == null) {
                e6Var = null;
            } else {
                e6Var = this.G;
                if (e6Var == null) {
                    e6Var = new e6(1);
                    this.G = e6Var;
                }
                e6Var.b = cVar;
            }
            long j10 = j2 & 3088;
            if (j10 != 0) {
                ObservableBoolean observableBoolean3 = cVar != null ? cVar.f49971m : null;
                j3 = 3328;
                R(4, observableBoolean3);
                boolean z6 = observableBoolean3 != null ? observableBoolean3.b : false;
                if (j10 != 0) {
                    j2 |= z6 ? 32768L : 16384L;
                }
                if (!z6) {
                    i3 = 8;
                }
                if ((j2 & 3104) == 0) {
                    str2 = null;
                } else {
                    if (cVar != null) {
                        observableField = cVar.f49970l;
                    } else {
                        observableField = null;
                    }
                    R(5, observableField);
                    if (observableField != null) {
                        str2 = (String) observableField.e();
                    } else {
                        str2 = null;
                    }
                }
                if ((j2 & 3200) != 0) {
                    if (cVar != null) {
                        qVar = cVar.r;
                    } else {
                        qVar = null;
                    }
                    T(7, qVar);
                } else {
                    qVar = null;
                }
                if ((j2 & j3) != 0) {
                    if (cVar != null) {
                        q0Var = cVar.s;
                    } else {
                        q0Var = null;
                    }
                    androidx.databinding.b0.a(this, 8, q0Var);
                    if (q0Var != null) {
                    }
                } else {
                    q0Var = null;
                }
                j7 = j2 & 3584;
                if (j7 != 0) {
                    if (cVar != null) {
                        observableBoolean = cVar.n;
                    } else {
                        observableBoolean = null;
                    }
                    R(9, observableBoolean);
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                    } else {
                        z4 = false;
                    }
                    if (j7 != 0) {
                        if (z4) {
                            j8 = 131072;
                        } else {
                            j8 = 65536;
                        }
                        j2 |= j8;
                    }
                    if (z4) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    i4 = i8;
                } else {
                    i4 = i8;
                    i2 = 0;
                }
            } else {
                j3 = 3328;
            }
            i3 = 0;
            if ((j2 & 3104) == 0) {
                str2 = null;
            } else {
                if (cVar != null) {
                    observableField = cVar.f49970l;
                } else {
                    observableField = null;
                }
                R(5, observableField);
                if (observableField != null) {
                    str2 = (String) observableField.e();
                } else {
                    str2 = null;
                }
            }
            if ((j2 & 3200) != 0) {
                if (cVar != null) {
                    qVar = cVar.r;
                } else {
                    qVar = null;
                }
                T(7, qVar);
            } else {
                qVar = null;
            }
            if ((j2 & j3) != 0) {
                if (cVar != null) {
                    q0Var = cVar.s;
                } else {
                    q0Var = null;
                }
                androidx.databinding.b0.a(this, 8, q0Var);
                if (q0Var != null) {
                }
            } else {
                q0Var = null;
            }
            j7 = j2 & 3584;
            if (j7 != 0) {
                if (cVar != null) {
                    observableBoolean = cVar.n;
                } else {
                    observableBoolean = null;
                }
                R(9, observableBoolean);
                if (observableBoolean != null) {
                    z4 = observableBoolean.b;
                } else {
                    z4 = false;
                }
                if (j7 != 0) {
                    if (z4) {
                        j8 = 131072;
                    } else {
                        j8 = 65536;
                    }
                    j2 |= j8;
                }
                if (z4) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                i4 = i8;
            } else {
                i4 = i8;
                i2 = 0;
            }
        } else {
            j9 = 3200;
            j3 = 3328;
            str = null;
            e6Var = null;
            str2 = null;
            qVar = null;
            q0Var = null;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            z = false;
        }
        if ((j2 & 10485760) != 0) {
            ObservableBoolean observableBoolean4 = cVar != null ? cVar.q : null;
            R(6, observableBoolean4);
            z2 = observableBoolean4 != null ? observableBoolean4.b : false;
            z3 = (j2 & 2097152) != 0 ? !z2 : false;
            j4 = j2 & 3138;
            if (j4 != 0) {
                if (!z) {
                    z3 = false;
                }
                if (!z) {
                    z2 = false;
                }
                if (j4 != 0) {
                    if (z3) {
                        j6 = 524288;
                    } else {
                        j6 = 262144;
                    }
                    j2 |= j6;
                }
                if ((j2 & 3138) != 0) {
                    if (z2) {
                        j5 = 33554432;
                    } else {
                        j5 = 16777216;
                    }
                    j2 |= j5;
                }
                if (z3) {
                    i6 = 0;
                } else {
                    i6 = 8;
                }
                if (z2) {
                    i7 = 0;
                } else {
                    i7 = 8;
                }
                i5 = i7;
            } else {
                i5 = 0;
                i6 = 0;
            }
            if ((j2 & 3072) != 0) {
                com.facebook.appevents.c.o0(this.w, e6Var);
                this.z.Z(cVar);
            }
            if ((j2 & 3073) != 0) {
                com.bumptech.glide.d.y0(this.x, str);
            }
            if ((j2 & 3088) != 0) {
                kotlin.jvm.internal.m.d(this.x, i3);
            }
            if ((j2 & 3104) != 0) {
                com.bumptech.glide.d.y0(this.y, str2);
            }
            if ((j2 & 3584) != 0) {
                kotlin.jvm.internal.m.d(this.y, i2);
            }
            if ((j2 & 3138) != 0) {
                kotlin.jvm.internal.m.d(this.z.f10142e, i5);
                kotlin.jvm.internal.m.d(this.C, i6);
            }
            if ((2048 & j2) != 0) {
                in.swiggy.android.commonsui.bindingadapters.g.u0(this.B, true);
                com.facebook.appevents.c.n0(this.B, true);
                in.swiggy.android.mvvm.bindingadapters.b.K0(this.B, androidx.camera.core.impl.utils.p.G(), true, false, null, null, 0, 0, null, false, null);
            }
            if ((j2 & j9) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.M0(this.B, qVar);
            }
            if ((j2 & 3074) != 0) {
                kotlin.jvm.internal.m.d(this.D.f10142e, i4);
            }
            if ((j2 & j3) != 0) {
                in.swiggy.android.widget.multisizemxn.item.n.J(this.E, q0Var);
            }
            this.D.h();
            this.z.h();
        }
        z2 = false;
        j4 = j2 & 3138;
        if (j4 != 0) {
            if (!z) {
                z3 = false;
            }
            if (!z) {
                z2 = false;
            }
            if (j4 != 0) {
                if (z3) {
                    j6 = 524288;
                } else {
                    j6 = 262144;
                }
                j2 |= j6;
            }
            if ((j2 & 3138) != 0) {
                if (z2) {
                    j5 = 33554432;
                } else {
                    j5 = 16777216;
                }
                j2 |= j5;
            }
            if (z3) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            if (z2) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            i5 = i7;
        } else {
            i5 = 0;
            i6 = 0;
        }
        if ((j2 & 3072) != 0) {
            com.facebook.appevents.c.o0(this.w, e6Var);
            this.z.Z(cVar);
        }
        if ((j2 & 3073) != 0) {
            com.bumptech.glide.d.y0(this.x, str);
        }
        if ((j2 & 3088) != 0) {
            kotlin.jvm.internal.m.d(this.x, i3);
        }
        if ((j2 & 3104) != 0) {
            com.bumptech.glide.d.y0(this.y, str2);
        }
        if ((j2 & 3584) != 0) {
            kotlin.jvm.internal.m.d(this.y, i2);
        }
        if ((j2 & 3138) != 0) {
            kotlin.jvm.internal.m.d(this.z.f10142e, i5);
            kotlin.jvm.internal.m.d(this.C, i6);
        }
        if ((2048 & j2) != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.u0(this.B, true);
            com.facebook.appevents.c.n0(this.B, true);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.B, androidx.camera.core.impl.utils.p.G(), true, false, null, null, 0, 0, null, false, null);
        }
        if ((j2 & j9) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.B, qVar);
        }
        if ((j2 & 3074) != 0) {
            kotlin.jvm.internal.m.d(this.D.f10142e, i4);
        }
        if ((j2 & j3) != 0) {
            in.swiggy.android.widget.multisizemxn.item.n.J(this.E, q0Var);
        }
        this.D.h();
        this.z.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.H != 0) {
                    return true;
                }
                return this.D.p() || this.z.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.H = 2048L;
        }
        this.D.t();
        this.z.t();
        C();
    }
}
