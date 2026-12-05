package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.animation.AnimationUtils;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.discovery.crouton.DiscoveryCardCroutonViewModel;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class p extends androidx.databinding.z {
    public static final SparseIntArray F;
    public final DlsTextView A;
    public DiscoveryCardCroutonViewModel B;
    public o C;
    public o D;
    public long E;
    public final ConstraintLayout w;
    public final ConstraintLayout x;
    public final DLSLottieAnimationView y;
    public final ConstraintLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.close_btn, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, null, F);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[4];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[0];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[2];
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        this.w = constraintLayout;
        this.x = constraintLayout2;
        this.y = dLSLottieAnimationView;
        this.z = constraintLayout3;
        this.A = dlsTextView;
        this.E = -1L;
        constraintLayout.setTag(null);
        constraintLayout2.setTag(null);
        dLSLottieAnimationView.setTag(null);
        constraintLayout3.setTag(null);
        dlsTextView.setTag(null);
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
                this.E |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 4;
            }
            return true;
        }
        if (i2 != 3) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.E |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((DiscoveryCardCroutonViewModel) obj);
        return true;
    }

    public final void Z(DiscoveryCardCroutonViewModel discoveryCardCroutonViewModel) {
        this.B = discoveryCardCroutonViewModel;
        synchronized (this) {
            this.E |= 16;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0048 A[PHI: r2
  0x0048: PHI (r2v3 long) = (r2v0 long), (r2v5 long) binds: [B:9:0x0022, B:22:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x0067  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00cb  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        String str;
        o oVar;
        o oVar2;
        boolean z;
        int i2;
        int i3;
        boolean z2;
        int lottieAsset;
        ObservableBoolean showLottieAnimation;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        DiscoveryCardCroutonViewModel discoveryCardCroutonViewModel = this.B;
        if ((63 & j2) != 0) {
            long j5 = j2 & 49;
            if (j5 == 0) {
                i3 = 0;
            } else {
                ObservableBoolean showCrouton = discoveryCardCroutonViewModel != null ? discoveryCardCroutonViewModel.getShowCrouton() : null;
                R(0, showCrouton);
                boolean z3 = showCrouton != null ? showCrouton.b : false;
                if (j5 != 0) {
                    j2 |= z3 ? 128L : 64L;
                }
                if (z3) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
            }
            j3 = 56;
            if ((j2 & 50) == 0) {
                str = null;
            } else {
                ObservableField<String> title = discoveryCardCroutonViewModel != null ? discoveryCardCroutonViewModel.getTitle() : null;
                R(1, title);
                if (title != null) {
                    str = (String) title.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 52) != 0) {
                ObservableBoolean startAnimation = discoveryCardCroutonViewModel != null ? discoveryCardCroutonViewModel.getStartAnimation() : null;
                j4 = 48;
                R(2, startAnimation);
                if (startAnimation != null) {
                    z2 = startAnimation.b;
                }
                if ((j2 & j4) != 0 || discoveryCardCroutonViewModel == null) {
                    lottieAsset = 0;
                    oVar = null;
                    oVar2 = null;
                } else {
                    oVar = this.C;
                    if (oVar == null) {
                        oVar = new o(1);
                        this.C = oVar;
                    }
                    oVar.b = discoveryCardCroutonViewModel;
                    lottieAsset = discoveryCardCroutonViewModel.getLottieAsset();
                    oVar2 = this.D;
                    if (oVar2 == null) {
                        oVar2 = new o(0);
                        this.D = oVar2;
                    }
                    oVar2.b = discoveryCardCroutonViewModel;
                }
                if ((j2 & 56) == 0) {
                    i2 = lottieAsset;
                    z = false;
                } else {
                    showLottieAnimation = discoveryCardCroutonViewModel != null ? discoveryCardCroutonViewModel.getShowLottieAnimation() : null;
                    R(3, showLottieAnimation);
                    if (showLottieAnimation != null) {
                        z = showLottieAnimation.b;
                        i2 = lottieAsset;
                    } else {
                        i2 = lottieAsset;
                        z = false;
                    }
                }
            } else {
                j4 = 48;
            }
            z2 = false;
            if ((j2 & j4) != 0) {
                lottieAsset = 0;
                oVar = null;
                oVar2 = null;
            } else {
                lottieAsset = 0;
                oVar = null;
                oVar2 = null;
            }
            if ((j2 & 56) == 0) {
                i2 = lottieAsset;
                z = false;
            } else {
                showLottieAnimation = discoveryCardCroutonViewModel != null ? discoveryCardCroutonViewModel.getShowLottieAnimation() : null;
                R(3, showLottieAnimation);
                if (showLottieAnimation != null) {
                    z = showLottieAnimation.b;
                    i2 = lottieAsset;
                } else {
                    i2 = lottieAsset;
                    z = false;
                }
            }
        } else {
            j3 = 56;
            j4 = 48;
            str = null;
            oVar = null;
            oVar2 = null;
            z = false;
            i2 = 0;
            i3 = 0;
            z2 = false;
        }
        if ((j2 & j4) != 0) {
            com.facebook.appevents.c.o0(this.w, oVar2);
            DLSLottieAnimationView dLSLottieAnimationView = this.y;
            dLSLottieAnimationView.getClass();
            if (i2 > 0) {
                dLSLottieAnimationView.setAnimation(i2);
            }
            com.facebook.appevents.c.o0(this.z, oVar);
        }
        if ((j2 & 49) != 0) {
            kotlin.jvm.internal.m.d(this.x, i3);
        }
        if ((j2 & 52) != 0) {
            ConstraintLayout constraintLayout = this.x;
            constraintLayout.getClass();
            if (z2) {
                constraintLayout.startAnimation(AnimationUtils.loadAnimation(constraintLayout.getContext(), in.swiggy.android.o.crouton_slide_in));
            }
        }
        if ((j2 & j3) != 0) {
            in.swiggy.android.mxn.bindingadapters.w.l(this.y, z);
        }
        if ((j2 & 50) != 0) {
            com.bumptech.glide.d.y0(this.A, str);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.E = 32L;
        }
        C();
    }
}
