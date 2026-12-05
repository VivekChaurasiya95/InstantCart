package in.swiggy.android.widgetitem.menufooter.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.feature.fingerprint.e;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.widgetitem.menufooter.d;
import in.swiggy.android.widgetitem.menufooter.h;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends z {
    public static final SparseIntArray C;
    public h A;
    public long B;
    public final DlsTextView w;
    public final DlsTextView x;
    public final ConstraintLayout y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(d.location_icon, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = z.x(gVar, view, 5, null, C);
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[1];
        this.w = dlsTextView;
        this.x = dlsTextView2;
        this.y = constraintLayout;
        this.z = dlsTextView3;
        this.B = -1L;
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        constraintLayout.setTag(null);
        dlsTextView3.setTag(null);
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
        if (225 != i2) {
            return false;
        }
        this.A = (h) obj;
        synchronized (this) {
            this.B |= 16;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX WARN: Code duplicated, block: B:30:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r29v0, types: [androidx.databinding.z, in.swiggy.android.widgetitem.menufooter.databinding.c] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    @Override // androidx.databinding.z
    public final void g() throws Throwable {
        long j2;
        long j3;
        long j4;
        String str;
        String str2;
        String str3;
        boolean z;
        boolean z2;
        boolean z3;
        int i2;
        boolean z4;
        Throwable th;
        String str4;
        String str5;
        String str6;
        ?? r0;
        boolean z5;
        ObservableBoolean observableBoolean;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        h hVar = this.A;
        if ((63 & j2) != 0) {
            if ((j2 & 49) == 0) {
                z4 = false;
            } else {
                ObservableBoolean observableBoolean2 = hVar != null ? (ObservableBoolean) hVar.f79539f.getF87262a() : null;
                R(0, observableBoolean2);
                if (observableBoolean2 != null) {
                    z4 = observableBoolean2.b;
                } else {
                    z4 = false;
                }
            }
            if ((j2 & 48) == 0 || hVar == null) {
                th = null;
                j3 = 56;
                str4 = null;
                str5 = null;
                str6 = null;
            } else {
                str4 = hVar.f79545l;
                th = null;
                str5 = hVar.f79543j;
                j3 = 56;
                str6 = (String) hVar.f79544k.getF87262a();
            }
            j4 = 52;
            if ((j2 & 50) == 0) {
                z3 = false;
            } else {
                ?? r8 = hVar != null ? (ObservableBoolean) hVar.f79538e.getF87262a() : th;
                R(1, r8);
                if (r8 != 0) {
                    z3 = r8.b;
                } else {
                    z3 = false;
                }
            }
            if ((j2 & 52) != 0) {
                ?? r10 = hVar != null ? (ObservableInt) hVar.f79541h.getF87262a() : th;
                R(2, r10);
                i2 = r10 != 0 ? r10.b : 0;
                if ((j2 & j3) != 0) {
                    if (hVar != null) {
                        observableBoolean = hVar.f79537d;
                        r0 = observableBoolean;
                        if (observableBoolean == null) {
                            Intrinsics.l("hideFooter");
                            throw th;
                        }
                    } else {
                        r0 = th;
                    }
                    R(3, r0);
                    if (r0 != 0) {
                        z5 = r0.b;
                    } else {
                        z5 = false;
                    }
                    z = !z5;
                    boolean z6 = z4;
                    str2 = str4;
                    z2 = z6;
                    String str7 = str6;
                    str3 = str5;
                    str = str7;
                } else {
                    boolean z7 = z4;
                    str2 = str4;
                    z2 = z7;
                    String str8 = str6;
                    str3 = str5;
                    str = str8;
                    z = false;
                }
            }
            if ((j2 & j3) != 0) {
                if (hVar != null) {
                    observableBoolean = hVar.f79537d;
                    r0 = observableBoolean;
                    if (observableBoolean == null) {
                        Intrinsics.l("hideFooter");
                        throw th;
                    }
                } else {
                    r0 = th;
                }
                R(3, r0);
                if (r0 != 0) {
                    z5 = r0.b;
                } else {
                    z5 = false;
                }
                z = !z5;
                boolean z8 = z4;
                str2 = str4;
                z2 = z8;
                String str9 = str6;
                str3 = str5;
                str = str9;
            } else {
                boolean z9 = z4;
                str2 = str4;
                z2 = z9;
                String str10 = str6;
                str3 = str5;
                str = str10;
                z = false;
            }
        } else {
            j3 = 56;
            j4 = 52;
            str = null;
            str2 = null;
            str3 = null;
            z = false;
            z2 = false;
            z3 = false;
            i2 = 0;
        }
        if ((48 & j2) != 0) {
            com.bumptech.glide.d.y0(this.w, str);
            com.bumptech.glide.d.y0(this.x, str2);
            com.bumptech.glide.d.y0(this.z, str3);
        }
        if ((j2 & 49) != 0) {
            m.e(this.w, Boolean.valueOf(z2));
        }
        if ((j2 & j4) != 0) {
            v.A(this.y, i2);
        }
        if ((j2 & j3) != 0) {
            e.q0(this.y, z);
        }
        if ((j2 & 50) != 0) {
            m.e(this.z, Boolean.valueOf(z3));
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
            this.B = 32L;
        }
        C();
    }
}
