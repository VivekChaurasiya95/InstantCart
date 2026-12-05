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
public final class b6 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z I;
    public static final SparseIntArray J;
    public final View A;
    public final in.swiggy.android.viewmodelfactoryutils.databinding.a B;
    public final RecyclerView C;
    public final ConstraintLayout D;
    public final i6 E;
    public final NormalButton F;
    public in.swiggy.android.feature.rating.viewmodel.f G;
    public long H;
    public final DlsIcon w;
    public final DlsTextView x;
    public final DlsTextView y;
    public final FrameLayout z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(13);
        I = zVar;
        zVar.Q(0, new String[]{"rating_shimmer_layout"}, new int[]{7}, new int[]{in.swiggy.android.commonapp.i.rating_shimmer_layout});
        zVar.Q(6, new String[]{"home_error_instamart_layout"}, new int[]{8}, new int[]{in.swiggy.android.viewmodelfactoryutils.j.home_error_instamart_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.header, 9);
        sparseIntArray.put(in.swiggy.android.commonapp.h.close_button, 10);
        sparseIntArray.put(in.swiggy.android.commonapp.h.fake_shadow, 11);
        sparseIntArray.put(in.swiggy.android.commonapp.h.submit_button_container, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(androidx.databinding.g gVar, View view) {
        super(8, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 13, I, J);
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
        this.D = constraintLayout2;
        this.E = i6Var;
        this.F = normalButton;
        this.H = -1L;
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
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.E.J(lifecycleOwner);
        this.B.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.G = (in.swiggy.android.feature.rating.viewmodel.f) obj;
        synchronized (this) {
            this.H |= 256;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0151 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x0153  */
    /* JADX WARN: Code duplicated, block: B:107:0x015a  */
    /* JADX WARN: Code duplicated, block: B:110:0x0162 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x0164  */
    /* JADX WARN: Code duplicated, block: B:112:0x0167  */
    /* JADX WARN: Code duplicated, block: B:114:0x016c  */
    /* JADX WARN: Code duplicated, block: B:117:0x0174 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x0177  */
    /* JADX WARN: Code duplicated, block: B:121:0x017b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x017d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0182  */
    /* JADX WARN: Code duplicated, block: B:126:0x0187  */
    /* JADX WARN: Code duplicated, block: B:128:0x018c  */
    /* JADX WARN: Code duplicated, block: B:131:0x0194  */
    /* JADX WARN: Code duplicated, block: B:134:0x019f  */
    /* JADX WARN: Code duplicated, block: B:137:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:140:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:143:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:146:0x0205  */
    /* JADX WARN: Code duplicated, block: B:149:0x0210  */
    /* JADX WARN: Code duplicated, block: B:152:0x021b  */
    /* JADX WARN: Code duplicated, block: B:155:0x0228  */
    /* JADX WARN: Code duplicated, block: B:43:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00db  */
    /* JADX WARN: Code duplicated, block: B:71:0x00de  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:85:0x0100  */
    /* JADX WARN: Code duplicated, block: B:88:0x0107  */
    /* JADX WARN: Code duplicated, block: B:89:0x010e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0117 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0119  */
    /* JADX WARN: Code duplicated, block: B:96:0x011e  */
    /* JADX WARN: Code duplicated, block: B:98:0x012c  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        boolean z;
        int i2;
        boolean z2;
        int i3;
        boolean z3;
        ObservableBoolean observableBoolean;
        in.swiggy.android.viewmodelfactoryutils.d dVarC;
        String str;
        String str2;
        androidx.databinding.q qVar;
        boolean z4;
        long j6;
        int i4;
        long j7;
        int i5;
        String str3;
        boolean z5;
        long j8;
        int i6;
        ObservableBoolean observableBoolean2;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.H;
            this.H = 0L;
        }
        in.swiggy.android.feature.rating.viewmodel.f fVar = this.G;
        long j9 = 131072;
        if ((1006 & j2) != 0) {
            if ((j2 & 802) != 0) {
                ObservableBoolean observableBoolean3 = fVar != null ? fVar.y : null;
                R(1, observableBoolean3);
                boolean z6 = observableBoolean3 != null ? observableBoolean3.b : false;
                if ((j2 & 770) != 0) {
                    j2 |= z6 ? 8192L : 4096L;
                }
                i5 = ((j2 & 770) == 0 || z6) ? 0 : 8;
                z3 = !z6;
                if ((j2 & 802) != 0) {
                    j2 = !z6 ? j2 | 2048 : j2 | FileUtils.ONE_KB;
                }
            } else {
                i5 = 0;
                z3 = false;
            }
            if ((j2 & 772) == 0) {
                str3 = null;
            } else {
                ObservableField observableField2 = fVar != null ? fVar.v : null;
                R(2, observableField2);
                if (observableField2 != null) {
                    str3 = (String) observableField2.e();
                } else {
                    str3 = null;
                }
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
                j4 = 896;
                ObservableBoolean observableBoolean4 = fVar != null ? fVar.t : null;
                R(3, observableBoolean4);
                if (observableBoolean4 != null) {
                    z5 = observableBoolean4.b;
                }
                j8 = j2 & 800;
                j5 = 832;
                if (j8 != 0) {
                    if (fVar != null) {
                        observableBoolean2 = fVar.z;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(5, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z2 = observableBoolean2.b;
                    } else {
                        z2 = false;
                    }
                    if (j8 != 0) {
                        if (z2) {
                            j2 |= 131072;
                        } else {
                            j2 |= 65536;
                        }
                    }
                    if (z2) {
                        i6 = 0;
                    } else {
                        i6 = 8;
                    }
                } else {
                    i6 = 0;
                    z2 = false;
                    observableBoolean2 = null;
                }
                if ((j2 & 832) != 0) {
                    j3 = 65536;
                    if (fVar != null) {
                        observableField = fVar.u;
                    } else {
                        observableField = null;
                    }
                    R(6, observableField);
                    str2 = observableField != null ? (String) observableField.e() : null;
                    if ((j2 & j4) != 0) {
                        if (fVar != null) {
                            qVar = fVar.s;
                        } else {
                            qVar = null;
                        }
                        j9 = 131072;
                        T(7, qVar);
                        boolean z7 = z5;
                        str = str3;
                        observableBoolean = observableBoolean2;
                        i2 = i6;
                        z = z7;
                        i3 = i5;
                    } else {
                        boolean z8 = z5;
                        str = str3;
                        observableBoolean = observableBoolean2;
                        i2 = i6;
                        z = z8;
                        i3 = i5;
                    }
                    if ((j2 & 2048) != 0) {
                        if (fVar != null) {
                            observableBoolean = fVar.z;
                        }
                        R(5, observableBoolean);
                        if (observableBoolean != null) {
                            z2 = observableBoolean.b;
                        }
                        if ((j2 & 800) != 0) {
                            if (z2) {
                                j2 |= j9;
                            } else {
                                j2 |= j3;
                            }
                        }
                        z4 = !z2;
                    } else {
                        z4 = false;
                    }
                    j6 = j2 & 802;
                    if (j6 != 0) {
                        if (!z3) {
                            z4 = false;
                        }
                        if (j6 != 0) {
                            if (z4) {
                                j7 = 32768;
                            } else {
                                j7 = 16384;
                            }
                            j2 |= j7;
                        }
                        i4 = z4 ? 0 : 8;
                    } else {
                        i4 = 0;
                    }
                    if ((j2 & j5) != 0) {
                        com.bumptech.glide.d.y0(this.x, str2);
                    }
                    if ((j2 & 772) != 0) {
                        com.bumptech.glide.d.y0(this.y, str);
                    }
                    if ((j2 & 800) != 0) {
                        kotlin.jvm.internal.m.d(this.z, i2);
                        kotlin.jvm.internal.m.d(this.B.f10142e, i2);
                        this.B.Z(Boolean.valueOf(z2));
                    }
                    if ((j2 & 768) != 0) {
                        this.B.a0(dVarC);
                    }
                    if ((512 & j2) != 0) {
                        in.swiggy.android.commonsui.bindingadapters.g.u0(this.C, true);
                        com.facebook.appevents.c.n0(this.C, true);
                        in.swiggy.android.mvvm.bindingadapters.b.K0(this.C, androidx.camera.core.impl.utils.p.G(), true, false, null, null, 0, 0, null, false, null);
                        this.F.setButtonType(ButtonType.Primary);
                    }
                    if ((j2 & j4) != 0) {
                        in.swiggy.android.mvvm.bindingadapters.b.M0(this.C, qVar);
                    }
                    if ((j2 & 802) != 0) {
                        kotlin.jvm.internal.m.d(this.D, i4);
                    }
                    if ((j2 & 770) != 0) {
                        kotlin.jvm.internal.m.d(this.E.f10142e, i3);
                    }
                    if ((j2 & 776) != 0) {
                        this.F.setEnabled(z);
                    }
                    this.E.h();
                    this.B.h();
                }
                j3 = 65536;
                if ((j2 & j4) != 0) {
                    if (fVar != null) {
                        qVar = fVar.s;
                    } else {
                        qVar = null;
                    }
                    j9 = 131072;
                    T(7, qVar);
                    boolean z9 = z5;
                    str = str3;
                    observableBoolean = observableBoolean2;
                    i2 = i6;
                    z = z9;
                    i3 = i5;
                } else {
                    boolean z10 = z5;
                    str = str3;
                    observableBoolean = observableBoolean2;
                    i2 = i6;
                    z = z10;
                    i3 = i5;
                }
                if ((j2 & 2048) != 0) {
                    if (fVar != null) {
                        observableBoolean = fVar.z;
                    }
                    R(5, observableBoolean);
                    if (observableBoolean != null) {
                        z2 = observableBoolean.b;
                    }
                    if ((j2 & 800) != 0) {
                        if (z2) {
                            j2 |= j9;
                        } else {
                            j2 |= j3;
                        }
                    }
                    z4 = !z2;
                } else {
                    z4 = false;
                }
                j6 = j2 & 802;
                if (j6 != 0) {
                    if (!z3) {
                        z4 = false;
                    }
                    if (j6 != 0) {
                        if (z4) {
                            j7 = 32768;
                        } else {
                            j7 = 16384;
                        }
                        j2 |= j7;
                    }
                    i4 = z4 ? 0 : 8;
                } else {
                    i4 = 0;
                }
                if ((j2 & j5) != 0) {
                    com.bumptech.glide.d.y0(this.x, str2);
                }
                if ((j2 & 772) != 0) {
                    com.bumptech.glide.d.y0(this.y, str);
                }
                if ((j2 & 800) != 0) {
                    kotlin.jvm.internal.m.d(this.z, i2);
                    kotlin.jvm.internal.m.d(this.B.f10142e, i2);
                    this.B.Z(Boolean.valueOf(z2));
                }
                if ((j2 & 768) != 0) {
                    this.B.a0(dVarC);
                }
                if ((512 & j2) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.g.u0(this.C, true);
                    com.facebook.appevents.c.n0(this.C, true);
                    in.swiggy.android.mvvm.bindingadapters.b.K0(this.C, androidx.camera.core.impl.utils.p.G(), true, false, null, null, 0, 0, null, false, null);
                    this.F.setButtonType(ButtonType.Primary);
                }
                if ((j2 & j4) != 0) {
                    in.swiggy.android.mvvm.bindingadapters.b.M0(this.C, qVar);
                }
                if ((j2 & 802) != 0) {
                    kotlin.jvm.internal.m.d(this.D, i4);
                }
                if ((j2 & 770) != 0) {
                    kotlin.jvm.internal.m.d(this.E.f10142e, i3);
                }
                if ((j2 & 776) != 0) {
                    this.F.setEnabled(z);
                }
                this.E.h();
                this.B.h();
            }
            j4 = 896;
            z5 = false;
            j8 = j2 & 800;
            j5 = 832;
            if (j8 != 0) {
                if (fVar != null) {
                    observableBoolean2 = fVar.z;
                } else {
                    observableBoolean2 = null;
                }
                R(5, observableBoolean2);
                if (observableBoolean2 != null) {
                    z2 = observableBoolean2.b;
                } else {
                    z2 = false;
                }
                if (j8 != 0) {
                    if (z2) {
                        j2 |= 131072;
                    } else {
                        j2 |= 65536;
                    }
                }
                if (z2) {
                    i6 = 0;
                } else {
                    i6 = 8;
                }
            } else {
                i6 = 0;
                z2 = false;
                observableBoolean2 = null;
            }
            if ((j2 & 832) != 0) {
                j3 = 65536;
                if (fVar != null) {
                    observableField = fVar.u;
                } else {
                    observableField = null;
                }
                R(6, observableField);
                if (observableField != null) {
                }
                if ((j2 & j4) != 0) {
                    if (fVar != null) {
                        qVar = fVar.s;
                    } else {
                        qVar = null;
                    }
                    j9 = 131072;
                    T(7, qVar);
                    boolean z11 = z5;
                    str = str3;
                    observableBoolean = observableBoolean2;
                    i2 = i6;
                    z = z11;
                    i3 = i5;
                } else {
                    boolean z12 = z5;
                    str = str3;
                    observableBoolean = observableBoolean2;
                    i2 = i6;
                    z = z12;
                    i3 = i5;
                }
                if ((j2 & 2048) != 0) {
                    if (fVar != null) {
                        observableBoolean = fVar.z;
                    }
                    R(5, observableBoolean);
                    if (observableBoolean != null) {
                        z2 = observableBoolean.b;
                    }
                    if ((j2 & 800) != 0) {
                        if (z2) {
                            j2 |= j9;
                        } else {
                            j2 |= j3;
                        }
                    }
                    z4 = !z2;
                } else {
                    z4 = false;
                }
                j6 = j2 & 802;
                if (j6 != 0) {
                    if (!z3) {
                        z4 = false;
                    }
                    if (j6 != 0) {
                        if (z4) {
                            j7 = 32768;
                        } else {
                            j7 = 16384;
                        }
                        j2 |= j7;
                    }
                    i4 = z4 ? 0 : 8;
                } else {
                    i4 = 0;
                }
                if ((j2 & j5) != 0) {
                    com.bumptech.glide.d.y0(this.x, str2);
                }
                if ((j2 & 772) != 0) {
                    com.bumptech.glide.d.y0(this.y, str);
                }
                if ((j2 & 800) != 0) {
                    kotlin.jvm.internal.m.d(this.z, i2);
                    kotlin.jvm.internal.m.d(this.B.f10142e, i2);
                    this.B.Z(Boolean.valueOf(z2));
                }
                if ((j2 & 768) != 0) {
                    this.B.a0(dVarC);
                }
                if ((512 & j2) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.g.u0(this.C, true);
                    com.facebook.appevents.c.n0(this.C, true);
                    in.swiggy.android.mvvm.bindingadapters.b.K0(this.C, androidx.camera.core.impl.utils.p.G(), true, false, null, null, 0, 0, null, false, null);
                    this.F.setButtonType(ButtonType.Primary);
                }
                if ((j2 & j4) != 0) {
                    in.swiggy.android.mvvm.bindingadapters.b.M0(this.C, qVar);
                }
                if ((j2 & 802) != 0) {
                    kotlin.jvm.internal.m.d(this.D, i4);
                }
                if ((j2 & 770) != 0) {
                    kotlin.jvm.internal.m.d(this.E.f10142e, i3);
                }
                if ((j2 & 776) != 0) {
                    this.F.setEnabled(z);
                }
                this.E.h();
                this.B.h();
            }
            j3 = 65536;
            if ((j2 & j4) != 0) {
                if (fVar != null) {
                    qVar = fVar.s;
                } else {
                    qVar = null;
                }
                j9 = 131072;
                T(7, qVar);
                boolean z13 = z5;
                str = str3;
                observableBoolean = observableBoolean2;
                i2 = i6;
                z = z13;
                i3 = i5;
            } else {
                boolean z14 = z5;
                str = str3;
                observableBoolean = observableBoolean2;
                i2 = i6;
                z = z14;
                i3 = i5;
            }
            if ((j2 & 2048) != 0) {
                if (fVar != null) {
                    observableBoolean = fVar.z;
                }
                R(5, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                }
                if ((j2 & 800) != 0) {
                    if (z2) {
                        j2 |= j9;
                    } else {
                        j2 |= j3;
                    }
                }
                z4 = !z2;
            } else {
                z4 = false;
            }
            j6 = j2 & 802;
            if (j6 != 0) {
                if (!z3) {
                    z4 = false;
                }
                if (j6 != 0) {
                    if (z4) {
                        j7 = 32768;
                    } else {
                        j7 = 16384;
                    }
                    j2 |= j7;
                }
                i4 = z4 ? 0 : 8;
            } else {
                i4 = 0;
            }
            if ((j2 & j5) != 0) {
                com.bumptech.glide.d.y0(this.x, str2);
            }
            if ((j2 & 772) != 0) {
                com.bumptech.glide.d.y0(this.y, str);
            }
            if ((j2 & 800) != 0) {
                kotlin.jvm.internal.m.d(this.z, i2);
                kotlin.jvm.internal.m.d(this.B.f10142e, i2);
                this.B.Z(Boolean.valueOf(z2));
            }
            if ((j2 & 768) != 0) {
                this.B.a0(dVarC);
            }
            if ((512 & j2) != 0) {
                in.swiggy.android.commonsui.bindingadapters.g.u0(this.C, true);
                com.facebook.appevents.c.n0(this.C, true);
                in.swiggy.android.mvvm.bindingadapters.b.K0(this.C, androidx.camera.core.impl.utils.p.G(), true, false, null, null, 0, 0, null, false, null);
                this.F.setButtonType(ButtonType.Primary);
            }
            if ((j2 & j4) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.M0(this.C, qVar);
            }
            if ((j2 & 802) != 0) {
                kotlin.jvm.internal.m.d(this.D, i4);
            }
            if ((j2 & 770) != 0) {
                kotlin.jvm.internal.m.d(this.E.f10142e, i3);
            }
            if ((j2 & 776) != 0) {
                this.F.setEnabled(z);
            }
            this.E.h();
            this.B.h();
        }
        j3 = 65536;
        j4 = 896;
        j5 = 832;
        z = false;
        i2 = 0;
        z2 = false;
        i3 = 0;
        z3 = false;
        observableBoolean = null;
        dVarC = null;
        str = null;
        str2 = null;
        qVar = null;
        if ((j2 & 2048) != 0) {
            if (fVar != null) {
                observableBoolean = fVar.z;
            }
            R(5, observableBoolean);
            if (observableBoolean != null) {
                z2 = observableBoolean.b;
            }
            if ((j2 & 800) != 0) {
                if (z2) {
                    j2 |= j9;
                } else {
                    j2 |= j3;
                }
            }
            z4 = !z2;
        } else {
            z4 = false;
        }
        j6 = j2 & 802;
        if (j6 != 0) {
            if (!z3) {
                z4 = false;
            }
            if (j6 != 0) {
                if (z4) {
                    j7 = 32768;
                } else {
                    j7 = 16384;
                }
                j2 |= j7;
            }
            i4 = z4 ? 0 : 8;
        } else {
            i4 = 0;
        }
        if ((j2 & j5) != 0) {
            com.bumptech.glide.d.y0(this.x, str2);
        }
        if ((j2 & 772) != 0) {
            com.bumptech.glide.d.y0(this.y, str);
        }
        if ((j2 & 800) != 0) {
            kotlin.jvm.internal.m.d(this.z, i2);
            kotlin.jvm.internal.m.d(this.B.f10142e, i2);
            this.B.Z(Boolean.valueOf(z2));
        }
        if ((j2 & 768) != 0) {
            this.B.a0(dVarC);
        }
        if ((512 & j2) != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.u0(this.C, true);
            com.facebook.appevents.c.n0(this.C, true);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.C, androidx.camera.core.impl.utils.p.G(), true, false, null, null, 0, 0, null, false, null);
            this.F.setButtonType(ButtonType.Primary);
        }
        if ((j2 & j4) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.C, qVar);
        }
        if ((j2 & 802) != 0) {
            kotlin.jvm.internal.m.d(this.D, i4);
        }
        if ((j2 & 770) != 0) {
            kotlin.jvm.internal.m.d(this.E.f10142e, i3);
        }
        if ((j2 & 776) != 0) {
            this.F.setEnabled(z);
        }
        this.E.h();
        this.B.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.H != 0) {
                    return true;
                }
                return this.E.p() || this.B.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.H = 512L;
        }
        this.E.t();
        this.B.t();
        C();
    }
}
