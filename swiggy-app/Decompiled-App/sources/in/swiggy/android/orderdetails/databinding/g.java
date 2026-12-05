package in.swiggy.android.orderdetails.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import androidx.lifecycle.MutableLiveData;
import com.google.android.play.core.splitinstall.l;
import in.swiggy.android.commonapp.databinding.k;
import in.swiggy.android.commons.utils.e0;
import in.swiggy.android.view.SwiggyImageView;
import in.swiggy.android.view.SwiggyTextView;
import kotlin.jvm.internal.m;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends z {
    public static final SparseIntArray H;
    public final SwiggyImageView A;
    public in.swiggy.android.viewmodelfactoryutils.f B;
    public Boolean C;
    public final FrameLayout D;
    public final FrameLayout E;
    public k F;
    public long G;
    public final SwiggyTextView w;
    public final SwiggyTextView x;
    public final SwiggyTextView y;
    public final SwiggyTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.orderdetails.f.guideline80_1, 7);
        sparseIntArray.put(in.swiggy.android.orderdetails.f.guideline75_2, 8);
        sparseIntArray.put(in.swiggy.android.orderdetails.f.guideline75_1, 9);
        sparseIntArray.put(in.swiggy.android.orderdetails.f.guideline80_2, 10);
        sparseIntArray.put(in.swiggy.android.orderdetails.f.paymentScreenProgressWheel, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = z.x(gVar, view, 12, null, H);
        SwiggyTextView swiggyTextView = (SwiggyTextView) objArrX[4];
        SwiggyTextView swiggyTextView2 = (SwiggyTextView) objArrX[5];
        SwiggyTextView swiggyTextView3 = (SwiggyTextView) objArrX[3];
        SwiggyTextView swiggyTextView4 = (SwiggyTextView) objArrX[2];
        SwiggyImageView swiggyImageView = (SwiggyImageView) objArrX[1];
        this.w = swiggyTextView;
        this.x = swiggyTextView2;
        this.y = swiggyTextView3;
        this.z = swiggyTextView4;
        this.A = swiggyImageView;
        this.G = -1L;
        swiggyTextView.setTag(null);
        swiggyTextView2.setTag(null);
        swiggyTextView3.setTag(null);
        swiggyTextView4.setTag(null);
        swiggyImageView.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        this.D = frameLayout;
        frameLayout.setTag(null);
        FrameLayout frameLayout2 = (FrameLayout) objArrX[6];
        this.E = frameLayout2;
        frameLayout2.setTag(null);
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
                this.G |= 1;
            }
            return true;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 4;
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
                this.G |= 8;
            }
            return true;
        }
        if (i3 == 0) {
            synchronized (this) {
                this.G |= 2;
            }
            return true;
        }
        if (i3 == 49) {
            synchronized (this) {
                this.G |= 32;
            }
            return true;
        }
        if (i3 == 204) {
            synchronized (this) {
                this.G |= 64;
            }
            return true;
        }
        if (i3 == 45) {
            synchronized (this) {
                this.G |= 128;
            }
            return true;
        }
        if (i3 == 5) {
            synchronized (this) {
                this.G |= 256;
            }
            return true;
        }
        if (i3 == 9) {
            synchronized (this) {
                this.G |= 512;
            }
            return true;
        }
        if (i3 == 7) {
            synchronized (this) {
                this.G |= FileUtils.ONE_KB;
            }
            return true;
        }
        if (i3 == 6) {
            synchronized (this) {
                this.G |= 2048;
            }
            return true;
        }
        if (i3 == 10) {
            synchronized (this) {
                this.G |= 4096;
            }
            return true;
        }
        if (i3 != 8) {
            return false;
        }
        synchronized (this) {
            this.G |= 8192;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            a0((in.swiggy.android.viewmodelfactoryutils.f) obj);
            return true;
        }
        if (96 != i2) {
            return false;
        }
        Z((Boolean) obj);
        return true;
    }

    public final void Z(Boolean bool) {
        this.C = bool;
        synchronized (this) {
            this.G |= 16;
        }
        c(96);
        C();
    }

    public final void a0(in.swiggy.android.viewmodelfactoryutils.f fVar) {
        R(1, fVar);
        this.B = fVar;
        synchronized (this) {
            this.G |= 2;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0150 A[PHI: r2
  0x0150: PHI (r2v2 long) = (r2v1 long), (r2v5 long) binds: [B:98:0x0136, B:105:0x014a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0077  */
    /* JADX WARN: Code duplicated, block: B:38:0x007a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0081  */
    /* JADX WARN: Code duplicated, block: B:42:0x0084  */
    /* JADX WARN: Code duplicated, block: B:45:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x008d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0090  */
    /* JADX WARN: Code duplicated, block: B:49:0x0093  */
    /* JADX WARN: Code duplicated, block: B:51:0x0097  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fc  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        int i2;
        int i3;
        String str;
        String str2;
        int iV3;
        Boolean bool;
        String str3;
        k kVar;
        int i4;
        int i5;
        String str4;
        boolean z;
        int i6;
        int i7;
        ObservableInt observableInt;
        e0 e0Var;
        ObservableInt observableInt2;
        synchronized (this) {
            j2 = this.G;
            this.G = 0L;
        }
        in.swiggy.android.viewmodelfactoryutils.f fVar = this.B;
        Boolean bool2 = this.C;
        long j6 = 16394;
        if ((32751 & j2) != 0) {
            str = ((j2 & 16450) == 0 || fVar == null) ? null : fVar.f68432g;
            if ((j2 & 16514) == 0 || fVar == null) {
                j3 = 16418;
                str2 = null;
            } else {
                j3 = 16418;
                str2 = fVar.f68433h;
            }
            iV3 = ((j2 & 17410) == 0 || fVar == null) ? 0 : fVar.V3();
            if ((j2 & 16387) != 0) {
                j4 = 16898;
                MutableLiveData mutableLiveData = fVar != null ? fVar.n : null;
                O(0, mutableLiveData);
                bool = mutableLiveData != null ? (Boolean) mutableLiveData.getValue() : null;
                if ((j2 & 16390) == 0) {
                    i3 = 0;
                } else {
                    if (fVar != null) {
                        observableInt2 = fVar.q;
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
                if ((j2 & 16642) == 0) {
                    j5 = 24578;
                    kVar = null;
                } else {
                    if (fVar != null) {
                        e0Var = fVar.f68436k;
                    } else {
                        e0Var = null;
                    }
                    if (e0Var != null) {
                        kVar = this.F;
                        if (kVar == null) {
                            j5 = 24578;
                            kVar = new k(11);
                            this.F = kVar;
                        } else {
                            j5 = 24578;
                        }
                        kVar.b = e0Var;
                    } else {
                        j5 = 24578;
                        kVar = null;
                    }
                }
                if ((j2 & 20482) != 0 || fVar == null) {
                    str3 = null;
                } else {
                    str3 = fVar.f68435j;
                }
                if ((j2 & 16394) == 0) {
                    i4 = 0;
                } else {
                    if (fVar != null) {
                        observableInt = fVar.p;
                    } else {
                        observableInt = null;
                    }
                    R(3, observableInt);
                    if (observableInt != null) {
                        i4 = observableInt.b;
                    } else {
                        i4 = 0;
                    }
                }
                if ((j2 & j5) == 0 && fVar != null && com.bumptech.glide.d.a0(fVar.f68435j)) {
                    i5 = 8;
                } else {
                    i5 = 0;
                }
                if ((j2 & j4) != 0 || fVar == null) {
                    str4 = null;
                } else {
                    str4 = fVar.f68434i;
                }
                if ((j2 & j3) != 0 || fVar == null) {
                    i2 = 0;
                } else {
                    i2 = fVar.f68431f;
                }
            } else {
                j4 = 16898;
            }
            if ((j2 & 16390) == 0) {
                i3 = 0;
            } else {
                if (fVar != null) {
                    observableInt2 = fVar.q;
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
            if ((j2 & 16642) == 0) {
                j5 = 24578;
                kVar = null;
            } else {
                if (fVar != null) {
                    e0Var = fVar.f68436k;
                } else {
                    e0Var = null;
                }
                if (e0Var != null) {
                    kVar = this.F;
                    if (kVar == null) {
                        j5 = 24578;
                        kVar = new k(11);
                        this.F = kVar;
                    } else {
                        j5 = 24578;
                    }
                    kVar.b = e0Var;
                } else {
                    j5 = 24578;
                    kVar = null;
                }
            }
            if ((j2 & 20482) != 0) {
                str3 = null;
            } else {
                str3 = null;
            }
            if ((j2 & 16394) == 0) {
                i4 = 0;
            } else {
                if (fVar != null) {
                    observableInt = fVar.p;
                } else {
                    observableInt = null;
                }
                R(3, observableInt);
                if (observableInt != null) {
                    i4 = observableInt.b;
                } else {
                    i4 = 0;
                }
            }
            if ((j2 & j5) == 0) {
                i5 = 0;
            } else {
                i5 = 0;
            }
            if ((j2 & j4) != 0) {
                str4 = null;
            } else {
                str4 = null;
            }
            if ((j2 & j3) != 0) {
                i2 = 0;
            } else {
                i2 = 0;
            }
        } else {
            j6 = 16394;
            j3 = 16418;
            j4 = 16898;
            j5 = 24578;
            i2 = 0;
            i3 = 0;
            str = null;
            str2 = null;
            iV3 = 0;
            bool = null;
            str3 = null;
            kVar = null;
            i4 = 0;
            i5 = 0;
            str4 = null;
        }
        long j7 = j2 & 16400;
        if (j7 != 0) {
            z = bool2 != null;
            if (j7 != 0) {
                j2 = z ? j2 | 262144 : j2 | 131072;
            }
        } else {
            z = false;
        }
        long j8 = j2 & 262144;
        if (j8 != 0) {
            boolean zG = z.G(bool2);
            if (j8 != 0) {
                j2 |= zG ? 65536L : 32768L;
            }
            if (zG) {
                i6 = 0;
            } else {
                i6 = 8;
            }
        } else {
            i6 = 0;
        }
        long j9 = j2 & 16400;
        if (j9 != 0) {
            i7 = z ? i6 : 0;
        } else {
            i7 = 0;
        }
        if ((j2 & 16642) != 0) {
            com.facebook.appevents.c.o0(this.w, kVar);
        }
        if ((j2 & j4) != 0) {
            com.bumptech.glide.d.y0(this.w, str4);
        }
        if ((j2 & 17410) != 0) {
            m.d(this.w, iV3);
        }
        if ((j2 & 18434) != 0) {
            com.facebook.appevents.c.o0(this.x, null);
        }
        if ((j2 & 20482) != 0) {
            com.bumptech.glide.d.y0(this.x, str3);
        }
        if ((j2 & j5) != 0) {
            m.d(this.x, i5);
        }
        if ((j2 & 16514) != 0) {
            com.bumptech.glide.d.y0(this.y, str2);
        }
        if ((j2 & 16450) != 0) {
            com.bumptech.glide.d.y0(this.z, str);
        }
        if ((j2 & j3) != 0) {
            l.D(this.A, i2);
        }
        if ((j2 & 16390) != 0) {
            com.facebook.appevents.c.l0(this.A, i3);
        }
        if ((j2 & j6) != 0) {
            com.facebook.appevents.c.k0(this.A, i4);
        }
        if (j9 != 0) {
            m.d(this.D, i7);
        }
        if ((j2 & 16387) != 0) {
            m.e(this.E, bool);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = 16384L;
        }
        C();
    }
}
