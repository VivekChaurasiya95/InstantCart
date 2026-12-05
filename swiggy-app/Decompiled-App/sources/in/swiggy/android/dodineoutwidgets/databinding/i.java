package in.swiggy.android.dodineoutwidgets.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.button.FullWidthButton;
import in.swiggy.dls.do_component_kit.nudgecallout.ui.NudgeCallOutView;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends androidx.databinding.z {
    public static final SparseIntArray N;
    public final NudgeCallOutView A;
    public final FullWidthButton B;
    public final View C;
    public in.swiggy.android.dodineoutwidgets.viewmodels.footer.b D;
    public final ConstraintLayout E;
    public final View F;
    public final AppCompatImageView G;
    public final AppCompatImageView H;
    public final DLSLottieAnimationView I;
    public final DLSLottieAnimationView J;
    public h K;
    public h L;
    public long M;
    public final View w;
    public final View x;
    public final FullWidthButton y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dodineoutwidgets.d.bottom_background, 10);
        sparseIntArray.put(in.swiggy.android.dodineoutwidgets.d.first_button_overlay, 11);
        sparseIntArray.put(in.swiggy.android.dodineoutwidgets.d.second_button_overlay, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(androidx.databinding.g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 13, null, N);
        View view2 = (View) objArrX[10];
        View view3 = (View) objArrX[2];
        FullWidthButton fullWidthButton = (FullWidthButton) objArrX[4];
        View view4 = (View) objArrX[11];
        NudgeCallOutView nudgeCallOutView = (NudgeCallOutView) objArrX[1];
        FullWidthButton fullWidthButton2 = (FullWidthButton) objArrX[6];
        View view5 = (View) objArrX[12];
        this.w = view2;
        this.x = view3;
        this.y = fullWidthButton;
        this.z = view4;
        this.A = nudgeCallOutView;
        this.B = fullWidthButton2;
        this.C = view5;
        this.M = -1L;
        view3.setTag(null);
        fullWidthButton.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.E = constraintLayout;
        constraintLayout.setTag(null);
        View view6 = (View) objArrX[3];
        this.F = view6;
        view6.setTag(null);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[5];
        this.G = appCompatImageView;
        appCompatImageView.setTag(null);
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[7];
        this.H = appCompatImageView2;
        appCompatImageView2.setTag(null);
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[8];
        this.I = dLSLottieAnimationView;
        dLSLottieAnimationView.setTag(null);
        DLSLottieAnimationView dLSLottieAnimationView2 = (DLSLottieAnimationView) objArrX[9];
        this.J = dLSLottieAnimationView2;
        dLSLottieAnimationView2.setTag(null);
        nudgeCallOutView.setTag(null);
        fullWidthButton2.setTag(null);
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
                this.M |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.M |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.M |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.M |= 8;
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
            this.M |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.dodineoutwidgets.viewmodels.footer.b) obj);
        return true;
    }

    public final void Z(in.swiggy.android.dodineoutwidgets.viewmodels.footer.b bVar) {
        this.D = bVar;
        synchronized (this) {
            this.M |= 32;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0055 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0057  */
    /* JADX WARN: Code duplicated, block: B:27:0x005a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0060  */
    /* JADX WARN: Code duplicated, block: B:31:0x0063  */
    /* JADX WARN: Code duplicated, block: B:34:0x006c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x006e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0071  */
    /* JADX WARN: Code duplicated, block: B:39:0x0078  */
    /* JADX WARN: Code duplicated, block: B:40:0x007b  */
    /* JADX WARN: Code duplicated, block: B:42:0x007f  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:67:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:71:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:77:0x0106  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        String str;
        boolean z;
        h hVar;
        ObservableField observableField;
        String str2;
        ObservableField observableField2;
        boolean z2;
        in.swiggy.dls.common_component_kit.model.k kVar;
        boolean z3;
        h hVar2;
        boolean z4;
        String str3;
        String str4;
        boolean z5;
        ObservableField observableField3;
        in.swiggy.android.dodineoutwidgets.viewmodels.footer.f fVar;
        ObservableField observableField4;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        synchronized (this) {
            j2 = this.M;
            this.M = 0L;
        }
        in.swiggy.android.dodineoutwidgets.viewmodels.footer.b bVar = this.D;
        long j7 = 100;
        boolean z6 = false;
        if ((127 & j2) != 0) {
            if ((j2 & 97) != 0) {
                observableField = bVar != null ? bVar.q : null;
                R(0, observableField);
                in.swiggy.android.dodineoutwidgets.viewmodels.footer.f fVar2 = observableField != null ? (in.swiggy.android.dodineoutwidgets.viewmodels.footer.f) observableField.e() : null;
                j4 = 112;
                if (fVar2 != null) {
                    z6 = fVar2.f46788c;
                    str2 = fVar2.f46790e;
                    str4 = fVar2.b;
                } else {
                    str4 = null;
                }
                j5 = 104;
                if ((j2 & 98) == 0) {
                    z2 = false;
                } else {
                    if (bVar != null) {
                        observableBoolean2 = bVar.o;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(1, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z2 = observableBoolean2.b;
                    } else {
                        z2 = false;
                    }
                }
                j6 = 96;
                if ((j2 & 100) != 0) {
                    if (bVar != null) {
                        observableBoolean = bVar.p;
                    } else {
                        observableBoolean = null;
                    }
                    R(2, observableBoolean);
                    if (observableBoolean != null) {
                        z5 = observableBoolean.b;
                    } else {
                        z5 = false;
                    }
                    z3 = !z5;
                } else {
                    z5 = false;
                    z3 = false;
                }
                if ((j2 & 96) != 0 || bVar == null) {
                    hVar = null;
                    hVar2 = null;
                } else {
                    hVar2 = this.K;
                    if (hVar2 == null) {
                        hVar2 = new h(1);
                        this.K = hVar2;
                    }
                    hVar2.b = bVar;
                    hVar = this.L;
                    if (hVar == null) {
                        hVar = new h(0);
                        this.L = hVar;
                    }
                    hVar.b = bVar;
                }
                if ((j2 & 104) == 0) {
                    kVar = null;
                } else {
                    if (bVar != null) {
                        observableField4 = bVar.s;
                    } else {
                        observableField4 = null;
                    }
                    R(3, observableField4);
                    if (observableField4 != null) {
                        kVar = (in.swiggy.dls.common_component_kit.model.k) observableField4.e();
                    } else {
                        kVar = null;
                    }
                }
                if ((j2 & j4) != 0) {
                    if (bVar != null) {
                        observableField3 = bVar.r;
                    } else {
                        observableField3 = null;
                    }
                    R(4, observableField3);
                    if (observableField3 != null) {
                        fVar = (in.swiggy.android.dodineoutwidgets.viewmodels.footer.f) observableField3.e();
                    } else {
                        fVar = null;
                    }
                    j3 = 98;
                    if (fVar != null) {
                        z4 = fVar.f46788c;
                        ObservableField observableField5 = observableField3;
                        str = fVar.f46790e;
                        boolean z7 = z5;
                        kVar = kVar;
                        z = z7;
                        str4 = str4;
                        hVar = hVar;
                        str3 = fVar.b;
                        observableField2 = observableField5;
                    } else {
                        z = z5;
                        observableField2 = observableField3;
                        str = null;
                    }
                } else {
                    j3 = 98;
                    z = z5;
                    str = null;
                    observableField2 = null;
                }
                z4 = false;
                str3 = null;
            } else {
                j4 = 112;
                str4 = null;
                observableField = null;
            }
            str2 = null;
            j5 = 104;
            if ((j2 & 98) == 0) {
                z2 = false;
            } else {
                if (bVar != null) {
                    observableBoolean2 = bVar.o;
                } else {
                    observableBoolean2 = null;
                }
                R(1, observableBoolean2);
                if (observableBoolean2 != null) {
                    z2 = observableBoolean2.b;
                } else {
                    z2 = false;
                }
            }
            j6 = 96;
            if ((j2 & 100) != 0) {
                if (bVar != null) {
                    observableBoolean = bVar.p;
                } else {
                    observableBoolean = null;
                }
                R(2, observableBoolean);
                if (observableBoolean != null) {
                    z5 = observableBoolean.b;
                } else {
                    z5 = false;
                }
                z3 = !z5;
            } else {
                z5 = false;
                z3 = false;
            }
            if ((j2 & 96) != 0) {
                hVar = null;
                hVar2 = null;
            } else {
                hVar = null;
                hVar2 = null;
            }
            if ((j2 & 104) == 0) {
                kVar = null;
            } else {
                if (bVar != null) {
                    observableField4 = bVar.s;
                } else {
                    observableField4 = null;
                }
                R(3, observableField4);
                if (observableField4 != null) {
                    kVar = (in.swiggy.dls.common_component_kit.model.k) observableField4.e();
                } else {
                    kVar = null;
                }
            }
            if ((j2 & j4) != 0) {
                if (bVar != null) {
                    observableField3 = bVar.r;
                } else {
                    observableField3 = null;
                }
                R(4, observableField3);
                if (observableField3 != null) {
                    fVar = (in.swiggy.android.dodineoutwidgets.viewmodels.footer.f) observableField3.e();
                } else {
                    fVar = null;
                }
                j3 = 98;
                if (fVar != null) {
                    z4 = fVar.f46788c;
                    ObservableField observableField6 = observableField3;
                    str = fVar.f46790e;
                    boolean z8 = z5;
                    kVar = kVar;
                    z = z8;
                    str4 = str4;
                    hVar = hVar;
                    str3 = fVar.b;
                    observableField2 = observableField6;
                } else {
                    z = z5;
                    observableField2 = observableField3;
                    str = null;
                }
            } else {
                j3 = 98;
                z = z5;
                str = null;
                observableField2 = null;
            }
            z4 = false;
            str3 = null;
        } else {
            j7 = 100;
            j3 = 98;
            j4 = 112;
            j5 = 104;
            j6 = 96;
            str = null;
            z = false;
            hVar = null;
            observableField = null;
            z6 = false;
            str2 = null;
            observableField2 = null;
            z2 = false;
            kVar = null;
            z3 = false;
            hVar2 = null;
            z4 = false;
            str3 = null;
            str4 = null;
        }
        if ((j2 & j7) != 0) {
            com.facebook.appevents.c.z0(this.x, z);
            com.facebook.appevents.c.z0(this.F, z3);
            com.facebook.appevents.c.z0(this.A, z);
        }
        if ((j2 & j6) != 0) {
            com.facebook.appevents.c.o0(this.y, hVar);
            com.facebook.appevents.c.o0(this.B, hVar2);
        }
        if ((j2 & 97) != 0) {
            androidx.camera.core.impl.utils.p.q(this.y, observableField, this.z);
            com.google.android.play.core.splitinstall.l.K(this.G, str2, BucketKey$BucketKeyValue.PASSIVE);
            com.facebook.appevents.c.z0(this.I, z6);
            in.swiggy.android.commonsui.bindingadapters.u.v(this.I, str4, -1, 0, null, null, null, null, null, null, null, null);
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.z0(this.E, z2);
        }
        if ((j2 & j4) != 0) {
            com.google.android.play.core.splitinstall.l.K(this.H, str, BucketKey$BucketKeyValue.PASSIVE);
            com.facebook.appevents.c.z0(this.J, z4);
            in.swiggy.android.commonsui.bindingadapters.u.v(this.J, str3, -1, 0, null, null, null, null, null, null, null, null);
            androidx.camera.core.impl.utils.p.q(this.B, observableField2, this.C);
        }
        if ((j2 & j5) != 0) {
            this.A.setNudgeCallOutModel(kVar);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.M != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.M = 64L;
        }
        C();
    }
}
