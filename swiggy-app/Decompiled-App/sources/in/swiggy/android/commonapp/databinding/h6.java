package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class h6 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z J;
    public static final SparseIntArray K;
    public final View A;
    public final in.swiggy.android.viewmodelfactoryutils.databinding.a B;
    public final RecyclerView C;
    public final ConstraintLayout D;
    public final ConstraintLayout E;
    public final i6 F;
    public final NormalButton G;
    public in.swiggy.android.feature.rating.viewmodel.f H;
    public long I;
    public final DlsIcon w;
    public final DlsTextView x;
    public final DlsTextView y;
    public final FrameLayout z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(13);
        J = zVar;
        zVar.Q(0, new String[]{"rating_shimmer_layout"}, new int[]{7}, new int[]{in.swiggy.android.commonapp.i.rating_shimmer_layout});
        zVar.Q(6, new String[]{"home_error_instamart_layout"}, new int[]{8}, new int[]{in.swiggy.android.viewmodelfactoryutils.j.home_error_instamart_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.header, 9);
        sparseIntArray.put(in.swiggy.android.commonapp.h.close_button, 10);
        sparseIntArray.put(in.swiggy.android.commonapp.h.fake_shadow, 11);
        sparseIntArray.put(in.swiggy.android.commonapp.h.submit_button_container, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h6(androidx.databinding.g gVar, View view) {
        super(8, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 13, J, K);
        DlsIcon dlsIcon = (DlsIcon) objArrX[10];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        FrameLayout frameLayout = (FrameLayout) objArrX[6];
        View view2 = (View) objArrX[11];
        in.swiggy.android.viewmodelfactoryutils.databinding.a aVar = (in.swiggy.android.viewmodelfactoryutils.databinding.a) objArrX[8];
        RecyclerView recyclerView = (RecyclerView) objArrX[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[3];
        i6 i6Var = (i6) objArrX[7];
        NormalButton normalButton = (NormalButton) objArrX[5];
        this.w = dlsIcon;
        this.x = dlsTextView;
        this.y = dlsTextView2;
        this.z = frameLayout;
        this.A = view2;
        this.B = aVar;
        this.C = recyclerView;
        this.D = constraintLayout;
        this.E = constraintLayout2;
        this.F = i6Var;
        this.G = normalButton;
        this.I = -1L;
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        frameLayout.setTag(null);
        if (aVar != null) {
            aVar.f10148k = this;
        }
        recyclerView.setTag(null);
        constraintLayout.setTag(null);
        constraintLayout2.setTag(null);
        if (i6Var != null) {
            i6Var.f10148k = this;
        }
        normalButton.setTag(null);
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
                    this.I |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 128;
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
        this.F.J(lifecycleOwner);
        this.B.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.feature.rating.viewmodel.f) obj);
        return true;
    }

    public final void Z(in.swiggy.android.feature.rating.viewmodel.f fVar) {
        this.H = fVar;
        synchronized (this) {
            this.I |= 256;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0044  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:81:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:82:0x0101  */
    /* JADX WARN: Code duplicated, block: B:84:0x0104 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x0106  */
    /* JADX WARN: Code duplicated, block: B:86:0x0109  */
    /* JADX WARN: Code duplicated, block: B:88:0x010d  */
    /* JADX WARN: Code duplicated, block: B:89:0x010f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0112  */
    /* JADX WARN: Code duplicated, block: B:93:0x011f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0121  */
    /* JADX WARN: Code duplicated, block: B:96:0x0126  */
    /* JADX WARN: Code duplicated, block: B:99:0x0130  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        in.swiggy.android.viewmodelfactoryutils.d dVarC;
        String str;
        String str2;
        androidx.databinding.q qVar;
        int i2;
        boolean z;
        int i3;
        boolean z2;
        boolean z3;
        boolean z4;
        int i4;
        long j6;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        synchronized (this) {
            j2 = this.I;
            this.I = 0L;
        }
        in.swiggy.android.feature.rating.viewmodel.f fVar = this.H;
        long j7 = 784;
        ObservableBoolean observableBoolean3 = null;
        if ((989 & j2) != 0) {
            if ((j2 & 769) == 0) {
                str = null;
            } else {
                ObservableField observableField = fVar != null ? fVar.w : null;
                R(0, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 836) != 0) {
                ObservableBoolean observableBoolean4 = fVar != null ? fVar.y : null;
                R(2, observableBoolean4);
                boolean z5 = observableBoolean4 != null ? observableBoolean4.b : false;
                if ((j2 & 772) != 0) {
                    j2 |= z5 ? 8192L : 4096L;
                }
                i2 = ((j2 & 772) == 0 || z5) ? 0 : 8;
                z3 = !z5;
                if ((j2 & 836) != 0) {
                    j2 = !z5 ? j2 | 2048 : j2 | FileUtils.ONE_KB;
                }
            } else {
                i2 = 0;
                z3 = false;
            }
            if ((j2 & 768) == 0) {
                dVarC = null;
            } else {
                in.swiggy.android.viewmodelfactoryutils.error.j jVar = fVar != null ? (in.swiggy.android.viewmodelfactoryutils.error.j) fVar.P.getF87262a() : null;
                if (jVar != null) {
                    dVarC = jVar.c();
                } else {
                    dVarC = null;
                }
            }
            if ((j2 & 776) != 0) {
                j3 = 896;
                ObservableField observableField2 = fVar != null ? fVar.x : null;
                R(3, observableField2);
                if (observableField2 != null) {
                    str2 = (String) observableField2.e();
                }
                if ((j2 & 784) != 0) {
                    if (fVar != null) {
                        observableBoolean2 = fVar.t;
                    } else {
                        observableBoolean2 = null;
                    }
                    j4 = 65536;
                    R(4, observableBoolean2);
                    z = observableBoolean2 != null ? observableBoolean2.b : false;
                    j6 = j2 & 832;
                    if (j6 != 0) {
                        if (fVar != null) {
                            observableBoolean = fVar.z;
                        } else {
                            observableBoolean = null;
                        }
                        R(6, observableBoolean);
                        j5 = 131072;
                        if (observableBoolean != null) {
                            z2 = observableBoolean.b;
                        } else {
                            z2 = false;
                        }
                        if (j6 != 0) {
                            if (z2) {
                                j2 |= 131072;
                            } else {
                                j2 |= j4;
                            }
                        }
                        if (z2) {
                            i3 = 0;
                        } else {
                            i3 = 8;
                        }
                    } else {
                        j5 = 131072;
                        observableBoolean = null;
                        i3 = 0;
                        z2 = false;
                    }
                    if ((j2 & j3) != 0) {
                        if (fVar != null) {
                            qVar = fVar.s;
                        } else {
                            qVar = null;
                        }
                        T(7, qVar);
                    } else {
                        qVar = null;
                    }
                    observableBoolean3 = observableBoolean;
                } else {
                    j4 = 65536;
                }
                j6 = j2 & 832;
                if (j6 != 0) {
                    if (fVar != null) {
                        observableBoolean = fVar.z;
                    } else {
                        observableBoolean = null;
                    }
                    R(6, observableBoolean);
                    j5 = 131072;
                    if (observableBoolean != null) {
                        z2 = observableBoolean.b;
                    } else {
                        z2 = false;
                    }
                    if (j6 != 0) {
                        if (z2) {
                            j2 |= 131072;
                        } else {
                            j2 |= j4;
                        }
                    }
                    if (z2) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                } else {
                    j5 = 131072;
                    observableBoolean = null;
                    i3 = 0;
                    z2 = false;
                }
                if ((j2 & j3) != 0) {
                    if (fVar != null) {
                        qVar = fVar.s;
                    } else {
                        qVar = null;
                    }
                    T(7, qVar);
                } else {
                    qVar = null;
                }
                observableBoolean3 = observableBoolean;
            } else {
                j3 = 896;
            }
            str2 = null;
            if ((j2 & 784) != 0) {
                if (fVar != null) {
                    observableBoolean2 = fVar.t;
                } else {
                    observableBoolean2 = null;
                }
                j4 = 65536;
                R(4, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                j6 = j2 & 832;
                if (j6 != 0) {
                    if (fVar != null) {
                        observableBoolean = fVar.z;
                    } else {
                        observableBoolean = null;
                    }
                    R(6, observableBoolean);
                    j5 = 131072;
                    if (observableBoolean != null) {
                        z2 = observableBoolean.b;
                    } else {
                        z2 = false;
                    }
                    if (j6 != 0) {
                        if (z2) {
                            j2 |= 131072;
                        } else {
                            j2 |= j4;
                        }
                    }
                    if (z2) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                } else {
                    j5 = 131072;
                    observableBoolean = null;
                    i3 = 0;
                    z2 = false;
                }
                if ((j2 & j3) != 0) {
                    if (fVar != null) {
                        qVar = fVar.s;
                    } else {
                        qVar = null;
                    }
                    T(7, qVar);
                } else {
                    qVar = null;
                }
                observableBoolean3 = observableBoolean;
            } else {
                j4 = 65536;
            }
            j6 = j2 & 832;
            if (j6 != 0) {
                if (fVar != null) {
                    observableBoolean = fVar.z;
                } else {
                    observableBoolean = null;
                }
                R(6, observableBoolean);
                j5 = 131072;
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                } else {
                    z2 = false;
                }
                if (j6 != 0) {
                    if (z2) {
                        j2 |= 131072;
                    } else {
                        j2 |= j4;
                    }
                }
                if (z2) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
            } else {
                j5 = 131072;
                observableBoolean = null;
                i3 = 0;
                z2 = false;
            }
            if ((j2 & j3) != 0) {
                if (fVar != null) {
                    qVar = fVar.s;
                } else {
                    qVar = null;
                }
                T(7, qVar);
            } else {
                qVar = null;
            }
            observableBoolean3 = observableBoolean;
        } else {
            j7 = 784;
            j3 = 896;
            j4 = 65536;
            j5 = 131072;
            dVarC = null;
            str = null;
            str2 = null;
            qVar = null;
            i2 = 0;
            z = false;
            i3 = 0;
            z2 = false;
            z3 = false;
        }
        if ((j2 & 2048) != 0) {
            ObservableBoolean observableBoolean5 = fVar != null ? fVar.z : observableBoolean3;
            R(6, observableBoolean5);
            if (observableBoolean5 != null) {
                z2 = observableBoolean5.b;
            }
            if ((j2 & 832) != 0) {
                j2 = z2 ? j2 | j5 : j2 | j4;
            }
            z4 = !z2;
        } else {
            z4 = false;
        }
        long j8 = j2 & 836;
        if (j8 != 0) {
            if (!z3) {
                z4 = false;
            }
            if (j8 != 0) {
                j2 |= z4 ? 32768L : 16384L;
            }
            i4 = z4 ? 0 : 8;
        } else {
            i4 = 0;
        }
        if ((j2 & 769) != 0) {
            com.bumptech.glide.d.y0(this.x, str);
        }
        if ((j2 & 776) != 0) {
            com.bumptech.glide.d.y0(this.y, str2);
        }
        if ((j2 & 832) != 0) {
            kotlin.jvm.internal.m.d(this.z, i3);
            this.B.Z(Boolean.valueOf(z2));
        }
        if ((j2 & 768) != 0) {
            this.B.a0(dVarC);
        }
        if ((512 & j2) != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.u0(this.C, true);
            com.facebook.appevents.c.n0(this.C, true);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.C, androidx.camera.core.impl.utils.p.G(), true, false, null, null, 0, 0, null, false, null);
            kotlin.jvm.internal.u.f(this.D, true, true);
            this.G.setButtonType(ButtonType.Primary);
        }
        if ((j2 & j3) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.C, qVar);
        }
        if ((j2 & 836) != 0) {
            kotlin.jvm.internal.m.d(this.E, i4);
        }
        if ((j2 & 772) != 0) {
            kotlin.jvm.internal.m.d(this.F.f10142e, i2);
        }
        if ((j2 & j7) != 0) {
            this.G.setEnabled(z);
        }
        this.F.h();
        this.B.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.I != 0) {
                    return true;
                }
                return this.F.p() || this.B.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.I = 512L;
        }
        this.F.t();
        this.B.t();
        C();
    }
}
