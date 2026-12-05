package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ObservableField;
import in.swiggy.android.view.SwiggyTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends androidx.databinding.z {
    public static final SparseIntArray B;
    public long A;
    public final SwiggyTextView w;
    public final SwiggyTextView x;
    public final SwiggyTextView y;
    public in.swiggy.android.mvvm.viewmodels.account.a z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.nps_top_layout, 4);
        sparseIntArray.put(in.swiggy.android.s.nps_icon_layout, 5);
        sparseIntArray.put(in.swiggy.android.s.dummy_view, 6);
        sparseIntArray.put(in.swiggy.android.s.nps_main_layout, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 8, null, B);
        SwiggyTextView swiggyTextView = (SwiggyTextView) objArrX[2];
        SwiggyTextView swiggyTextView2 = (SwiggyTextView) objArrX[3];
        SwiggyTextView swiggyTextView3 = (SwiggyTextView) objArrX[1];
        this.w = swiggyTextView;
        this.x = swiggyTextView2;
        this.y = swiggyTextView3;
        this.A = -1L;
        ((LinearLayout) objArrX[0]).setTag(null);
        swiggyTextView.setTag(null);
        swiggyTextView2.setTag(null);
        swiggyTextView3.setTag(null);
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
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 4;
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
            this.A |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        in.swiggy.android.mvvm.viewmodels.account.a aVar = (in.swiggy.android.mvvm.viewmodels.account.a) obj;
        R(2, aVar);
        this.z = aVar;
        synchronized (this) {
            this.A |= 4;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0041  */
    /* JADX WARN: Code duplicated, block: B:23:0x0044  */
    /* JADX WARN: Code duplicated, block: B:26:0x004b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:32:0x0064  */
    /* JADX WARN: Code duplicated, block: B:35:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x006d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0076  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        String str;
        String str2;
        in.swiggy.android.mvvm.viewmodels.account.j jVar;
        String str3;
        ObservableField observableField;
        ObservableField observableField2;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.mvvm.viewmodels.account.a aVar = this.z;
        String str4 = null;
        if ((31 & j2) != 0) {
            if ((j2 & 21) != 0) {
                ObservableField observableField3 = aVar != null ? aVar.E : null;
                j3 = 0;
                R(0, observableField3);
                if (observableField3 != null) {
                    str2 = (String) observableField3.e();
                }
                if ((j2 & 22) == j3) {
                    str3 = null;
                } else {
                    if (aVar != null) {
                        observableField2 = aVar.F;
                    } else {
                        observableField2 = null;
                    }
                    R(1, observableField2);
                    if (observableField2 != null) {
                        str3 = (String) observableField2.e();
                    } else {
                        str3 = null;
                    }
                }
                j4 = 28;
                if ((j2 & 20) != j3 || aVar == null) {
                    jVar = null;
                } else {
                    jVar = new in.swiggy.android.mvvm.viewmodels.account.j(aVar, 3);
                }
                if ((j2 & 28) != j3) {
                    if (aVar != null) {
                        observableField = aVar.G;
                    } else {
                        observableField = null;
                    }
                    R(3, observableField);
                    if (observableField != null) {
                        str4 = (String) observableField.e();
                    }
                }
                str = str4;
                str4 = str3;
            } else {
                j3 = 0;
            }
            str2 = null;
            if ((j2 & 22) == j3) {
                str3 = null;
            } else {
                if (aVar != null) {
                    observableField2 = aVar.F;
                } else {
                    observableField2 = null;
                }
                R(1, observableField2);
                if (observableField2 != null) {
                    str3 = (String) observableField2.e();
                } else {
                    str3 = null;
                }
            }
            j4 = 28;
            if ((j2 & 20) != j3) {
                jVar = null;
            } else {
                jVar = null;
            }
            if ((j2 & 28) != j3) {
                if (aVar != null) {
                    observableField = aVar.G;
                } else {
                    observableField = null;
                }
                R(3, observableField);
                if (observableField != null) {
                    str4 = (String) observableField.e();
                }
            }
            str = str4;
            str4 = str3;
        } else {
            j3 = 0;
            j4 = 28;
            str = null;
            str2 = null;
            jVar = null;
        }
        if ((j2 & 22) != j3) {
            com.bumptech.glide.d.y0(this.w, str4);
        }
        if ((j2 & 20) != j3) {
            kotlin.jvm.internal.m.m0(this.x, jVar);
        }
        if ((j2 & j4) != j3) {
            com.bumptech.glide.d.y0(this.x, str);
        }
        if ((j2 & 21) != j3) {
            com.bumptech.glide.d.y0(this.y, str2);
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
