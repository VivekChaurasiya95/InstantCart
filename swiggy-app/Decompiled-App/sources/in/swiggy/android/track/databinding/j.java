package in.swiggy.android.track.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.im.componentkit.croutons.cart.InstamartCartCroutonV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final class j extends androidx.databinding.z {
    public in.swiggy.android.imCart.crouton.c A;
    public long B;
    public final InstamartCartCroutonV2 w;
    public final FrameLayout x;
    public final DlsTextView y;
    public in.swiggy.android.imCart.crouton.b z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, null);
        InstamartCartCroutonV2 instamartCartCroutonV2 = (InstamartCartCroutonV2) objArrX[3];
        FrameLayout frameLayout = (FrameLayout) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        this.w = instamartCartCroutonV2;
        this.x = frameLayout;
        this.y = dlsTextView;
        this.B = -1L;
        instamartCartCroutonV2.setTag(null);
        frameLayout.setTag(null);
        ((FrameLayout) objArrX[0]).setTag(null);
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
                this.B |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 4;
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
            this.B |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (54 == i2) {
            this.A = (in.swiggy.android.imCart.crouton.c) obj;
            synchronized (this) {
                this.B |= 16;
            }
            c(54);
            C();
            return true;
        }
        if (89 != i2) {
            return false;
        }
        this.z = (in.swiggy.android.imCart.crouton.b) obj;
        synchronized (this) {
            this.B |= 32;
        }
        c(89);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    /* JADX WARN: Code duplicated, block: B:29:0x005b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0063  */
    /* JADX WARN: Code duplicated, block: B:33:0x0066  */
    /* JADX WARN: Code duplicated, block: B:36:0x006c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0073  */
    /* JADX WARN: Code duplicated, block: B:40:0x007a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x007c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0081  */
    /* JADX WARN: Code duplicated, block: B:46:0x0089  */
    /* JADX WARN: Code duplicated, block: B:47:0x0090  */
    /* JADX WARN: Code duplicated, block: B:51:0x0099 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:53:0x009e  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00be  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.z
    public final void g() throws Throwable {
        long j2;
        boolean z;
        String str;
        long j3;
        in.swiggy.dls.im.componentkit.croutons.cart.g0 g0Var;
        in.swiggy.dls.im.componentkit.croutons.cart.f fVar;
        ObservableField observableField;
        ObservableField observableField2;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.imCart.crouton.c cVar = this.A;
        in.swiggy.android.imCart.crouton.b bVar = this.z;
        Function0<Unit> function0 = null;
        if ((86 & j2) != 0) {
            if ((j2 & 82) == 0) {
                z = false;
            } else {
                ObservableBoolean observableBoolean = cVar != null ? cVar.f52048a : null;
                R(1, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
            }
            if ((j2 & 84) != 0) {
                ObservableField observableField3 = cVar != null ? cVar.b : null;
                R(2, observableField3);
                if (observableField3 != null) {
                    str = (String) observableField3.e();
                }
            }
            if ((105 & j2) != 0) {
                if ((j2 & 97) == 0) {
                    fVar = null;
                } else {
                    if (bVar != null) {
                        observableField2 = bVar.s;
                    } else {
                        observableField2 = null;
                    }
                    R(0, observableField2);
                    if (observableField2 != null) {
                        fVar = (in.swiggy.dls.im.componentkit.croutons.cart.f) observableField2.e();
                    } else {
                        fVar = null;
                    }
                }
                if ((j2 & 104) != 0) {
                    if (bVar != null) {
                        observableField = bVar.t;
                    } else {
                        observableField = null;
                    }
                    j3 = 0;
                    R(3, observableField);
                    if (observableField != null) {
                        g0Var = (in.swiggy.dls.im.componentkit.croutons.cart.g0) observableField.e();
                    }
                    if ((j2 & 96) != j3 && bVar != null) {
                        function0 = bVar.f52045k;
                    }
                } else {
                    j3 = 0;
                }
                g0Var = null;
                if ((j2 & 96) != j3) {
                    function0 = bVar.f52045k;
                }
            } else {
                j3 = 0;
                g0Var = null;
                fVar = null;
            }
            if ((j2 & 96) != j3) {
                this.w.setCartClickListener(function0);
            }
            if ((j2 & 104) != j3) {
                this.w.setPreNudge(g0Var);
            }
            if ((j2 & 97) != j3) {
                this.w.setDataModel(fVar);
            }
            if ((j2 & 82) != j3) {
                com.facebook.appevents.c.z0(this.x, z);
            }
            if ((j2 & 84) != j3) {
                com.bumptech.glide.d.y0(this.y, str);
            }
        }
        z = false;
        str = null;
        if ((105 & j2) != 0) {
            if ((j2 & 97) == 0) {
                fVar = null;
            } else {
                if (bVar != null) {
                    observableField2 = bVar.s;
                } else {
                    observableField2 = null;
                }
                R(0, observableField2);
                if (observableField2 != null) {
                    fVar = (in.swiggy.dls.im.componentkit.croutons.cart.f) observableField2.e();
                } else {
                    fVar = null;
                }
            }
            if ((j2 & 104) != 0) {
                if (bVar != null) {
                    observableField = bVar.t;
                } else {
                    observableField = null;
                }
                j3 = 0;
                R(3, observableField);
                if (observableField != null) {
                    g0Var = (in.swiggy.dls.im.componentkit.croutons.cart.g0) observableField.e();
                }
                if ((j2 & 96) != j3) {
                    function0 = bVar.f52045k;
                }
            } else {
                j3 = 0;
            }
            g0Var = null;
            if ((j2 & 96) != j3) {
                function0 = bVar.f52045k;
            }
        } else {
            j3 = 0;
            g0Var = null;
            fVar = null;
        }
        if ((j2 & 96) != j3) {
            this.w.setCartClickListener(function0);
        }
        if ((j2 & 104) != j3) {
            this.w.setPreNudge(g0Var);
        }
        if ((j2 & 97) != j3) {
            this.w.setDataModel(fVar);
        }
        if ((j2 & 82) != j3) {
            com.facebook.appevents.c.z0(this.x, z);
        }
        if ((j2 & 84) != j3) {
            com.bumptech.glide.d.y0(this.y, str);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 64L;
        }
        C();
    }
}
