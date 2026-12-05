package in.swiggy.android.print.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.print.s;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends z {
    public static final SparseIntArray D;
    public final DlsTextView A;
    public in.swiggy.android.feature.print.viewmodels.d B;
    public long C;
    public final View w;
    public final androidx.compose.runtime.internal.b x;
    public final androidx.compose.runtime.internal.b y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(s.interactive_trailing_widget, 3);
        sparseIntArray.put(s.interactive_bottom_widget, 4);
    }

    public i(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 6, null, D);
        View view2 = (View) objArrX[5];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[4]);
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[3]);
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[1];
        super(4, view, gVar);
        this.w = view2;
        this.x = bVar;
        this.y = bVar2;
        this.z = dlsTextView;
        this.A = dlsTextView2;
        this.C = -1L;
        view2.setTag(null);
        bVar.f6555e = this;
        bVar2.f6555e = this;
        ((ConstraintLayout) objArrX[0]).setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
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
                this.C |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 4;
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
            this.C |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.B = (in.swiggy.android.feature.print.viewmodels.d) obj;
        synchronized (this) {
            this.C |= 16;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d8  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        float f2;
        String str;
        String str2;
        Integer num;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Integer num2;
        boolean z6;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.feature.print.viewmodels.d dVar = this.B;
        long j7 = 63 & j2;
        Integer num3 = null;
        float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j7 != 0) {
            if ((j2 & 49) == 0) {
                num2 = null;
            } else {
                ObservableField observableField = dVar != null ? dVar.t : null;
                R(0, observableField);
                if (observableField != null) {
                    num2 = (Integer) observableField.e();
                } else {
                    num2 = null;
                }
            }
            if ((j2 & 48) != 0) {
                if (dVar != null) {
                    fFloatValue = ((Number) dVar.A.getF87262a()).floatValue();
                    j5 = 56;
                    str = dVar.f49793l;
                    str2 = dVar.f49792k;
                    j6 = 52;
                    z = dVar.f49794m;
                } else {
                    j5 = 56;
                    j6 = 52;
                    str = null;
                    str2 = null;
                    z = false;
                }
                z3 = !(str != null ? str.isEmpty() : false);
                z6 = !(str2 != null ? str2.isEmpty() : false);
            } else {
                j5 = 56;
                j6 = 52;
                str = null;
                str2 = null;
                z = false;
                z3 = false;
                z6 = false;
            }
            if ((j2 & 50) != 0) {
                j3 = 50;
                ObservableField observableField2 = dVar != null ? dVar.v : null;
                R(1, observableField2);
                if (observableField2 != null) {
                    num3 = (Integer) observableField2.e();
                }
                if ((j2 & j6) == 0) {
                    z4 = false;
                } else {
                    if (dVar != null) {
                        observableBoolean2 = dVar.u;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(2, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z4 = observableBoolean2.b;
                    } else {
                        z4 = false;
                    }
                }
                if ((j2 & j5) != 0) {
                    if (dVar != null) {
                        observableBoolean = dVar.w;
                    } else {
                        observableBoolean = null;
                    }
                    j4 = 48;
                    R(3, observableBoolean);
                    z5 = observableBoolean != null ? observableBoolean.b : false;
                    num = num2;
                    f2 = fFloatValue;
                    z2 = z6;
                } else {
                    j4 = 48;
                }
                num = num2;
                f2 = fFloatValue;
                z2 = z6;
            } else {
                j3 = 50;
            }
            num3 = null;
            if ((j2 & j6) == 0) {
                z4 = false;
            } else {
                if (dVar != null) {
                    observableBoolean2 = dVar.u;
                } else {
                    observableBoolean2 = null;
                }
                R(2, observableBoolean2);
                if (observableBoolean2 != null) {
                    z4 = observableBoolean2.b;
                } else {
                    z4 = false;
                }
            }
            if ((j2 & j5) != 0) {
                if (dVar != null) {
                    observableBoolean = dVar.w;
                } else {
                    observableBoolean = null;
                }
                j4 = 48;
                R(3, observableBoolean);
                if (observableBoolean != null) {
                }
                num = num2;
                f2 = fFloatValue;
                z2 = z6;
            } else {
                j4 = 48;
            }
            num = num2;
            f2 = fFloatValue;
            z2 = z6;
        } else {
            j3 = 50;
            j4 = 48;
            j5 = 56;
            j6 = 52;
            f2 = 0.0f;
            str = null;
            str2 = null;
            num = null;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
        }
        if ((j2 & j4) != 0) {
            com.facebook.appevents.c.z0(this.w, z);
            if (this.x.m()) {
                ((z) this.x.b).N(225, dVar);
            }
            if (this.y.m()) {
                ((z) this.y.b).N(225, dVar);
            }
            m.j0(this.z, f2);
            com.facebook.appevents.c.z0(this.z, z2);
            com.bumptech.glide.d.y0(this.z, str2);
            com.bumptech.glide.d.y0(this.A, str);
            com.facebook.appevents.c.z0(this.A, z3);
        }
        if ((j2 & j3) != 0 && !this.x.m()) {
            ((ViewStub) this.x.f6552a).setLayoutResource(num3.intValue());
        }
        if ((j2 & j5) != 0 && !this.x.m()) {
            com.facebook.appevents.c.z0((ViewStub) this.x.f6552a, z5);
        }
        if ((j2 & 49) != 0 && !this.y.m()) {
            ((ViewStub) this.y.f6552a).setLayoutResource(num.intValue());
        }
        if ((j2 & j6) != 0 && !this.y.m()) {
            com.facebook.appevents.c.z0((ViewStub) this.y.f6552a, z4);
        }
        z zVar = (z) this.x.b;
        if (zVar != null) {
            zVar.h();
        }
        z zVar2 = (z) this.y.b;
        if (zVar2 != null) {
            zVar2.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 32L;
        }
        C();
    }
}
