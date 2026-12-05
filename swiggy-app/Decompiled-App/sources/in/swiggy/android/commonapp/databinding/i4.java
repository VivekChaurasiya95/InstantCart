package in.swiggy.android.commonapp.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.DLSLottieAnimationView;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class i4 extends androidx.databinding.z {
    public final DLSLottieAnimationView w;
    public in.swiggy.android.searchresults.flashanimation.b x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i4(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, null, null);
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[1];
        this.w = dLSLottieAnimationView;
        this.y = -1L;
        dLSLottieAnimationView.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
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
                this.y |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 4;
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
            this.y |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.searchresults.flashanimation.b) obj);
        return true;
    }

    public final void Z(in.swiggy.android.searchresults.flashanimation.b bVar) {
        this.x = bVar;
        synchronized (this) {
            this.y |= 16;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0066 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    /* JADX WARN: Code duplicated, block: B:33:0x006b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0073  */
    /* JADX WARN: Code duplicated, block: B:37:0x0076  */
    /* JADX WARN: Code duplicated, block: B:40:0x007d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x007f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0082  */
    /* JADX WARN: Code duplicated, block: B:45:0x008a  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        int i2;
        int i3;
        in.swiggy.android.dochatbot.viewmodels.p pVar;
        String str;
        int i4;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.y;
            j3 = 0;
            this.y = 0L;
        }
        in.swiggy.android.searchresults.flashanimation.b bVar = this.x;
        int i5 = 0;
        if ((63 & j2) != 0) {
            if ((j2 & 49) != 0) {
                if (bVar != null) {
                    observableField = bVar.b;
                    pVar = bVar.f64021i;
                } else {
                    pVar = null;
                    observableField = null;
                }
                R(0, observableField);
                str = observableField != null ? (String) observableField.e() : null;
            } else {
                j3 = 0;
                pVar = null;
                str = null;
            }
            if ((j2 & 50) != j3) {
                ObservableInt observableInt3 = bVar != null ? bVar.f64016d : null;
                j4 = 56;
                R(1, observableInt3);
                if (observableInt3 != null) {
                    i4 = observableInt3.b;
                }
                if ((j2 & 52) == j3) {
                    i3 = 0;
                } else {
                    if (bVar != null) {
                        observableInt2 = bVar.f64019g;
                    } else {
                        observableInt2 = null;
                    }
                    R(2, observableInt2);
                    if (observableInt2 != null) {
                        i3 = observableInt2.b;
                    } else {
                        i3 = 0;
                    }
                }
                if ((j2 & j4) != j3) {
                    if (bVar != null) {
                        observableInt = bVar.f64017e;
                    } else {
                        observableInt = null;
                    }
                    R(3, observableInt);
                    if (observableInt != null) {
                        i5 = observableInt.b;
                    }
                }
                i2 = i5;
                i5 = i4;
            } else {
                j4 = 56;
            }
            i4 = 0;
            if ((j2 & 52) == j3) {
                i3 = 0;
            } else {
                if (bVar != null) {
                    observableInt2 = bVar.f64019g;
                } else {
                    observableInt2 = null;
                }
                R(2, observableInt2);
                if (observableInt2 != null) {
                    i3 = observableInt2.b;
                } else {
                    i3 = 0;
                }
            }
            if ((j2 & j4) != j3) {
                if (bVar != null) {
                    observableInt = bVar.f64017e;
                } else {
                    observableInt = null;
                }
                R(3, observableInt);
                if (observableInt != null) {
                    i5 = observableInt.b;
                }
            }
            i2 = i5;
            i5 = i4;
        } else {
            j3 = 0;
            j4 = 56;
            i2 = 0;
            i3 = 0;
            pVar = null;
            str = null;
        }
        if ((50 & j2) != j3) {
            androidx.compose.foundation.text.contextmenu.internal.z.U(this.w, i5);
        }
        if ((j2 & j4) != j3) {
            androidx.compose.foundation.text.contextmenu.internal.z.R(this.w, i2);
        }
        if ((j2 & 52) != j3) {
            kotlin.jvm.internal.m.e0(this.w, i3);
        }
        if ((j2 & 49) != j3) {
            DLSLottieAnimationView dLSLottieAnimationView = this.w;
            dLSLottieAnimationView.getClass();
            if (str == null || StringsKt.T(str)) {
                return;
            }
            dLSLottieAnimationView.k();
            dLSLottieAnimationView.c(pVar);
            dLSLottieAnimationView.setAnimation(str);
            dLSLottieAnimationView.j();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.y = 32L;
        }
        C();
    }
}
