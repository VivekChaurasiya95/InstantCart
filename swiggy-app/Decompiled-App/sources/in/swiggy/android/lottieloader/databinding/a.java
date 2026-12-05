package in.swiggy.android.lottieloader.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.g;
import androidx.databinding.z;
import com.bumptech.glide.d;
import com.bumptech.glide.e;
import com.google.android.gms.common.wrappers.b;
import in.swiggy.android.commonsui.bindingadapters.u;
import in.swiggy.android.commonsui.ui.h;
import in.swiggy.android.commonsui.view.shimmer.ShimmerFrameLayout;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.lottieloader.l;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends z {
    public l A;
    public Boolean B;
    public Boolean C;
    public long D;
    public final ShimmerFrameLayout w;
    public final DLSLottieAnimationView x;
    public final DlsTextView y;
    public final DLSLottieAnimationView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar, View view) {
        super(8, view, gVar);
        Object[] objArrX = z.x(gVar, view, 5, null, null);
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[3];
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[2];
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        DLSLottieAnimationView dLSLottieAnimationView2 = (DLSLottieAnimationView) objArrX[1];
        this.w = shimmerFrameLayout;
        this.x = dLSLottieAnimationView;
        this.y = dlsTextView;
        this.z = dLSLottieAnimationView2;
        this.D = -1L;
        shimmerFrameLayout.setTag(null);
        linearLayout.setTag(null);
        dLSLottieAnimationView.setTag(null);
        dlsTextView.setTag(null);
        dLSLottieAnimationView2.setTag(null);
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
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            c0((l) obj);
            return true;
        }
        if (148 == i2) {
            Z((Boolean) obj);
            return true;
        }
        if (149 != i2) {
            return false;
        }
        a0((Boolean) obj);
        return true;
    }

    public final void Z(Boolean bool) {
        this.B = bool;
        synchronized (this) {
            this.D |= 512;
        }
        c(148);
        C();
    }

    public final void a0(Boolean bool) {
        this.C = bool;
        synchronized (this) {
            this.D |= FileUtils.ONE_KB;
        }
        c(149);
        C();
    }

    public final void c0(l lVar) {
        this.A = lVar;
        synchronized (this) {
            this.D |= 256;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0077  */
    /* JADX WARN: Code duplicated, block: B:44:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:50:0x00af  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00df  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:82:0x010c  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        String str;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int iF;
        int iF2;
        String str2;
        boolean z5;
        ObservableField observableField;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        ObservableBoolean observableBoolean3;
        ObservableField observableField2;
        ObservableField observableField3;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        l lVar = this.A;
        Boolean bool = this.B;
        Boolean bool2 = this.C;
        long j6 = 2312;
        String str3 = null;
        if ((4095 & j2) != 0) {
            if ((j2 & 2337) != 0) {
                if (lVar != null) {
                    observableField2 = lVar.f55617g;
                    j4 = 2432;
                    observableField3 = lVar.f55619i;
                } else {
                    j4 = 2432;
                    observableField2 = null;
                    observableField3 = null;
                }
                R(0, observableField2);
                R(5, observableField3);
                str3 = observableField2 != null ? (String) observableField2.e() : null;
                iF2 = z.F(observableField3 != null ? (Integer) observableField3.e() : null);
            } else {
                j4 = 2432;
                iF2 = 0;
                str3 = null;
            }
            if ((j2 & 2306) == 0) {
                z2 = false;
            } else {
                ObservableBoolean observableBoolean4 = lVar != null ? lVar.n : null;
                R(1, observableBoolean4);
                if (observableBoolean4 != null) {
                    z2 = observableBoolean4.b;
                } else {
                    z2 = false;
                }
            }
            if ((j2 & 2308) != 0) {
                ObservableField observableField4 = lVar != null ? lVar.q : null;
                j5 = 2368;
                R(2, observableField4);
                if (observableField4 != null) {
                    str2 = (String) observableField4.e();
                }
                if ((j2 & 2312) == 0) {
                    z3 = false;
                } else {
                    if (lVar != null) {
                        observableBoolean3 = lVar.f55621k;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(3, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z3 = observableBoolean3.b;
                    } else {
                        z3 = false;
                    }
                }
                if ((j2 & 2320) != 0) {
                    if (lVar != null) {
                        observableBoolean2 = lVar.f55620j;
                    } else {
                        observableBoolean2 = null;
                    }
                    j3 = 2320;
                    R(4, observableBoolean2);
                    z4 = observableBoolean2 != null ? observableBoolean2.b : false;
                    if ((j2 & j5) == 0) {
                        z5 = false;
                    } else {
                        if (lVar != null) {
                            observableBoolean = lVar.f55622l;
                        } else {
                            observableBoolean = null;
                        }
                        R(6, observableBoolean);
                        if (observableBoolean != null) {
                            z5 = observableBoolean.b;
                        } else {
                            z5 = false;
                        }
                    }
                    if ((j2 & j4) != 0) {
                        if (lVar != null) {
                            observableField = lVar.f55618h;
                        } else {
                            observableField = null;
                        }
                        R(7, observableField);
                        iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                    } else {
                        iF = 0;
                    }
                    str = str2;
                    z = z5;
                } else {
                    j3 = 2320;
                }
                if ((j2 & j5) == 0) {
                    z5 = false;
                } else {
                    if (lVar != null) {
                        observableBoolean = lVar.f55622l;
                    } else {
                        observableBoolean = null;
                    }
                    R(6, observableBoolean);
                    if (observableBoolean != null) {
                        z5 = observableBoolean.b;
                    } else {
                        z5 = false;
                    }
                }
                if ((j2 & j4) != 0) {
                    if (lVar != null) {
                        observableField = lVar.f55618h;
                    } else {
                        observableField = null;
                    }
                    R(7, observableField);
                    iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                } else {
                    iF = 0;
                }
                str = str2;
                z = z5;
            } else {
                j5 = 2368;
            }
            str2 = null;
            if ((j2 & 2312) == 0) {
                z3 = false;
            } else {
                if (lVar != null) {
                    observableBoolean3 = lVar.f55621k;
                } else {
                    observableBoolean3 = null;
                }
                R(3, observableBoolean3);
                if (observableBoolean3 != null) {
                    z3 = observableBoolean3.b;
                } else {
                    z3 = false;
                }
            }
            if ((j2 & 2320) != 0) {
                if (lVar != null) {
                    observableBoolean2 = lVar.f55620j;
                } else {
                    observableBoolean2 = null;
                }
                j3 = 2320;
                R(4, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                if ((j2 & j5) == 0) {
                    z5 = false;
                } else {
                    if (lVar != null) {
                        observableBoolean = lVar.f55622l;
                    } else {
                        observableBoolean = null;
                    }
                    R(6, observableBoolean);
                    if (observableBoolean != null) {
                        z5 = observableBoolean.b;
                    } else {
                        z5 = false;
                    }
                }
                if ((j2 & j4) != 0) {
                    if (lVar != null) {
                        observableField = lVar.f55618h;
                    } else {
                        observableField = null;
                    }
                    R(7, observableField);
                    iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                } else {
                    iF = 0;
                }
                str = str2;
                z = z5;
            } else {
                j3 = 2320;
            }
            if ((j2 & j5) == 0) {
                z5 = false;
            } else {
                if (lVar != null) {
                    observableBoolean = lVar.f55622l;
                } else {
                    observableBoolean = null;
                }
                R(6, observableBoolean);
                if (observableBoolean != null) {
                    z5 = observableBoolean.b;
                } else {
                    z5 = false;
                }
            }
            if ((j2 & j4) != 0) {
                if (lVar != null) {
                    observableField = lVar.f55618h;
                } else {
                    observableField = null;
                }
                R(7, observableField);
                iF = z.F(observableField != null ? (Integer) observableField.e() : null);
            } else {
                iF = 0;
            }
            str = str2;
            z = z5;
        } else {
            j3 = 2320;
            j6 = 2312;
            j4 = 2432;
            j5 = 2368;
            str = null;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            iF = 0;
            iF2 = 0;
        }
        long j7 = 3840 & j2;
        if ((j2 & j5) != 0) {
            b.e(this.w, z);
        }
        if ((2048 & j2) != 0) {
            this.w.setContentLoading(true);
        }
        if ((j2 & 2306) != 0) {
            this.w.setClearAnimationListeners(z2);
        }
        if ((j2 & j6) != 0) {
            b.e(this.x, z3);
        }
        if ((j2 & j4) != 0) {
            DLSLottieAnimationView dLSLottieAnimationView = this.x;
            dLSLottieAnimationView.getClass();
            if (iF > 0) {
                dLSLottieAnimationView.setAnimation(iF);
            }
        }
        if ((2336 & j2) != 0) {
            DLSLottieAnimationView dLSLottieAnimationView2 = this.x;
            u.v(dLSLottieAnimationView2, null, iF2, 0, e.q(dLSLottieAnimationView2.getContext(), h.image_placeholder), "LottieLoaderViewModel", null, null, null, null, null, null);
        }
        if ((j2 & 2308) != 0) {
            d.y0(this.y, str);
        }
        if ((j2 & j3) != 0) {
            b.e(this.z, z4);
        }
        if ((j2 & 2337) != 0) {
            DLSLottieAnimationView dLSLottieAnimationView3 = this.z;
            u.v(dLSLottieAnimationView3, str3, iF2, 0, e.q(dLSLottieAnimationView3.getContext(), h.image_placeholder), "LottieLoaderViewModel", null, null, null, null, null, null);
        }
        if (j7 != 0) {
            in.swiggy.android.widgetlist.menufooter.di.a.k(this.z, lVar, bool, bool2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 2048L;
        }
        C();
    }
}
