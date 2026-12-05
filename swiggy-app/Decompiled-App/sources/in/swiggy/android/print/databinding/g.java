package in.swiggy.android.print.databinding;

import android.view.View;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.b0;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.feature.print.viewmodels.p;
import in.swiggy.android.print.t;
import kotlin.jvm.internal.m;
import kotlinx.coroutines.flow.c0;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends z {
    public static final androidx.work.impl.model.z E;
    public p A;
    public final MaterialCardView B;
    public final ConstraintLayout C;
    public long D;
    public final ComposeView w;
    public final DlsTextView x;
    public final DlsTextView y;
    public final h z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(6);
        E = zVar;
        zVar.Q(0, new String[]{"print_cart_crouton_shimmer_layout"}, new int[]{5}, new int[]{t.print_cart_crouton_shimmer_layout});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(androidx.databinding.g gVar, View view) {
        super(6, view, gVar);
        Object[] objArrX = z.x(gVar, view, 6, E, null);
        ComposeView composeView = (ComposeView) objArrX[4];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        h hVar = (h) objArrX[5];
        this.w = composeView;
        this.x = dlsTextView;
        this.y = dlsTextView2;
        this.z = hVar;
        this.D = -1L;
        composeView.setTag(null);
        MaterialCardView materialCardView = (MaterialCardView) objArrX[0];
        this.B = materialCardView;
        materialCardView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        this.C = constraintLayout;
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        if (hVar != null) {
            hVar.f10148k = this;
        }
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
                this.D |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 16;
            }
            return true;
        }
        if (i2 != 5) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.D |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.z.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((p) obj);
        return true;
    }

    public final void Z(p pVar) {
        this.A = pVar;
        synchronized (this) {
            this.D |= 64;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0080  */
    /* JADX WARN: Code duplicated, block: B:41:0x0083  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0092  */
    /* JADX WARN: Code duplicated, block: B:48:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x009c  */
    /* JADX WARN: Code duplicated, block: B:50:0x009f  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c9  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        int i2;
        boolean z;
        String str;
        c0 c0Var;
        String str2;
        ObservableBoolean observableBoolean;
        ObservableField observableField;
        ObservableField observableField2;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        p pVar = this.A;
        if ((254 & j2) != 0) {
            if ((j2 & 194) != 0) {
                c0Var = pVar != null ? (c0) pVar.s.getF87262a() : null;
                j3 = 0;
                b0.a(this, 1, c0Var);
                if (c0Var != null) {
                }
            } else {
                j3 = 0;
                c0Var = null;
            }
            long j6 = j2 & 196;
            if (j6 != j3) {
                ObservableBoolean observableBoolean2 = pVar != null ? pVar.o : null;
                j5 = 224;
                R(2, observableBoolean2);
                boolean z2 = observableBoolean2 != null ? observableBoolean2.b : false;
                if (j6 != j3) {
                    j2 |= z2 ? 512L : 256L;
                }
                if (z2) {
                    i2 = 8;
                }
                if ((j2 & 200) == j3) {
                    str = null;
                } else {
                    if (pVar != null) {
                        observableField2 = pVar.f49828m;
                    } else {
                        observableField2 = null;
                    }
                    R(3, observableField2);
                    if (observableField2 != null) {
                        str = (String) observableField2.e();
                    } else {
                        str = null;
                    }
                }
                if ((j2 & 208) == j3) {
                    str2 = null;
                } else {
                    if (pVar != null) {
                        observableField = pVar.n;
                    } else {
                        observableField = null;
                    }
                    R(4, observableField);
                    if (observableField != null) {
                        str2 = (String) observableField.e();
                    } else {
                        str2 = null;
                    }
                }
                if ((j2 & j5) != j3) {
                    if (pVar != null) {
                        observableBoolean = pVar.p;
                    } else {
                        observableBoolean = null;
                    }
                    j4 = 208;
                    R(5, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    }
                } else {
                    j4 = 208;
                }
                z = false;
            } else {
                j5 = 224;
            }
            i2 = 0;
            if ((j2 & 200) == j3) {
                str = null;
            } else {
                if (pVar != null) {
                    observableField2 = pVar.f49828m;
                } else {
                    observableField2 = null;
                }
                R(3, observableField2);
                if (observableField2 != null) {
                    str = (String) observableField2.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 208) == j3) {
                str2 = null;
            } else {
                if (pVar != null) {
                    observableField = pVar.n;
                } else {
                    observableField = null;
                }
                R(4, observableField);
                if (observableField != null) {
                    str2 = (String) observableField.e();
                } else {
                    str2 = null;
                }
            }
            if ((j2 & j5) != j3) {
                if (pVar != null) {
                    observableBoolean = pVar.p;
                } else {
                    observableBoolean = null;
                }
                j4 = 208;
                R(5, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                }
            } else {
                j4 = 208;
            }
            z = false;
        } else {
            j3 = 0;
            j4 = 208;
            j5 = 224;
            i2 = 0;
            z = false;
            str = null;
            c0Var = null;
            str2 = null;
        }
        if ((j2 & 194) != j3) {
            com.facebook.appevents.ml.g.O(this.w, c0Var);
        }
        if ((j2 & j5) != j3) {
            com.facebook.appevents.c.z0(this.B, z);
        }
        if ((j2 & 196) != j3) {
            m.d(this.C, i2);
        }
        if ((j2 & 200) != j3) {
            com.bumptech.glide.d.y0(this.x, str);
        }
        if ((j2 & j4) != j3) {
            com.bumptech.glide.d.y0(this.y, str2);
        }
        if ((j2 & 192) != j3) {
            this.z.Z(pVar);
        }
        this.z.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.D != 0) {
                    return true;
                }
                return this.z.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 128L;
        }
        this.z.t();
        C();
    }
}
