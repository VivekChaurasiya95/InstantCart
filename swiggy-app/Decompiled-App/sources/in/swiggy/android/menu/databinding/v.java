package in.swiggy.android.menu.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class v extends androidx.databinding.z {
    public long A;
    public final DlsTextView w;
    public final AppCompatImageView x;
    public final LinearLayout y;
    public in.swiggy.android.menu.header.t z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, null);
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[2];
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        this.w = dlsTextView;
        this.x = appCompatImageView;
        this.y = linearLayout;
        this.A = -1L;
        dlsTextView.setTag(null);
        appCompatImageView.setTag(null);
        linearLayout.setTag(null);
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
                this.A |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 2;
            }
            return true;
        }
        if (i2 != 2) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.menu.header.t) obj);
        return true;
    }

    public final void Z(in.swiggy.android.menu.header.t tVar) {
        this.z = tVar;
        synchronized (this) {
            this.A |= 8;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    /* JADX WARN: Code duplicated, block: B:50:0x009e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00af  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:76:0x00fc  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        boolean z;
        boolean z2;
        String str;
        in.swiggy.android.menu.header.r rVar;
        String str2;
        boolean z3;
        long j5;
        in.swiggy.grouporder.a aVar;
        ObservableBoolean observableBoolean;
        boolean z4;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.menu.header.t tVar = this.z;
        long j6 = 26;
        boolean z5 = false;
        if ((31 & j2) != 0) {
            long j7 = j2 & 25;
            j4 = 28;
            if (j7 != 0) {
                z2 = tVar != null ? tVar.o : false;
                if (j7 != 0) {
                    j2 = z2 ? j2 | 64 : j2 | 32;
                }
                z = (j2 & 24) != 0 ? !z2 : false;
            } else {
                z = false;
                z2 = false;
            }
            if ((j2 & 26) == 0) {
                str = null;
            } else {
                ObservableField observableField = tVar != null ? tVar.y : null;
                R(1, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                } else {
                    str = null;
                }
            }
            rVar = ((j2 & 24) == 0 || tVar == null) ? null : tVar.m2;
            if ((j2 & 28) != 0) {
                ObservableField observableField2 = tVar != null ? tVar.f56003j : null;
                j3 = 64;
                R(2, observableField2);
                str2 = observableField2 != null ? (String) observableField2.e() : null;
                if ((j2 & j3) != 0) {
                    if (tVar != null) {
                        aVar = tVar.f56000g;
                    } else {
                        aVar = null;
                    }
                    if (aVar != null) {
                        observableBoolean = aVar.b;
                    } else {
                        observableBoolean = null;
                    }
                    R(0, observableBoolean);
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                    } else {
                        z4 = false;
                    }
                    z3 = !z4;
                } else {
                    z3 = false;
                }
                j5 = j2 & 25;
                if (j5 != 0 && z2) {
                    z5 = z3;
                }
                if ((j2 & j4) != 0) {
                    com.bumptech.glide.d.y0(this.w, str2);
                }
                if ((16 & j2) != 0) {
                    com.facebook.appevents.c.Q(this.w, true);
                    LinearLayout linearLayout = this.y;
                    com.facebook.appevents.c.W(linearLayout, linearLayout.getResources().getString(in.swiggy.android.menu.h.change_outlet), null, null, null, null);
                }
                if (j5 != 0) {
                    com.facebook.appevents.c.z0(this.x, z5);
                }
                if ((j2 & 24) != 0) {
                    com.facebook.appevents.c.o0(this.y, rVar);
                    com.facebook.appevents.c.Q(this.y, z);
                }
                if ((j2 & j6) != 0 || androidx.databinding.z.p < 4) {
                }
                this.y.setContentDescription(str);
                return;
            }
            j3 = 64;
        } else {
            j6 = 26;
            j3 = 64;
            j4 = 28;
            z = false;
            z2 = false;
            str = null;
            rVar = null;
        }
        if ((j2 & j3) != 0) {
            if (tVar != null) {
                aVar = tVar.f56000g;
            } else {
                aVar = null;
            }
            if (aVar != null) {
                observableBoolean = aVar.b;
            } else {
                observableBoolean = null;
            }
            R(0, observableBoolean);
            if (observableBoolean != null) {
                z4 = observableBoolean.b;
            } else {
                z4 = false;
            }
            z3 = !z4;
        } else {
            z3 = false;
        }
        j5 = j2 & 25;
        if (j5 != 0) {
            z5 = z3;
        }
        if ((j2 & j4) != 0) {
            com.bumptech.glide.d.y0(this.w, str2);
        }
        if ((16 & j2) != 0) {
            com.facebook.appevents.c.Q(this.w, true);
            LinearLayout linearLayout2 = this.y;
            com.facebook.appevents.c.W(linearLayout2, linearLayout2.getResources().getString(in.swiggy.android.menu.h.change_outlet), null, null, null, null);
        }
        if (j5 != 0) {
            com.facebook.appevents.c.z0(this.x, z5);
        }
        if ((j2 & 24) != 0) {
            com.facebook.appevents.c.o0(this.y, rVar);
            com.facebook.appevents.c.Q(this.y, z);
        }
        if ((j2 & j6) != 0) {
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.A = 16L;
        }
        C();
    }
}
