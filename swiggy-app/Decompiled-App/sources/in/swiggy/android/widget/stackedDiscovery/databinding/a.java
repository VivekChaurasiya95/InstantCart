package in.swiggy.android.widget.stackedDiscovery.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.common_component_kit.view.stackedimageview.StackedImagesView;
import kotlin.jvm.internal.m;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends z {
    public static final SparseIntArray E;
    public in.swiggy.android.widget.stackedDiscovery.viewmodels.b A;
    public final FrameLayout B;
    public in.swiggy.android.splash_revamped.databinding.c C;
    public long D;
    public final View w;
    public final DlsTextView x;
    public final ConstraintLayout y;
    public final StackedImagesView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.widget.stackedDiscovery.b.items_shimmer, 4);
        sparseIntArray.put(in.swiggy.android.widget.stackedDiscovery.b.footer_flow, 5);
        sparseIntArray.put(in.swiggy.android.widget.stackedDiscovery.b.chevron_icon, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = z.x(gVar, view, 7, null, E);
        View view2 = (View) objArrX[4];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        StackedImagesView stackedImagesView = (StackedImagesView) objArrX[2];
        this.w = view2;
        this.x = dlsTextView;
        this.y = constraintLayout;
        this.z = stackedImagesView;
        this.D = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        this.B = frameLayout;
        frameLayout.setTag(null);
        dlsTextView.setTag(null);
        constraintLayout.setTag(null);
        stackedImagesView.setTag(null);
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
        if (i2 != 4) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.D |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.A = (in.swiggy.android.widget.stackedDiscovery.viewmodels.b) obj;
        synchronized (this) {
            this.D |= 32;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0088 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x008a  */
    /* JADX WARN: Code duplicated, block: B:46:0x008d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0094  */
    /* JADX WARN: Code duplicated, block: B:50:0x0097  */
    /* JADX WARN: Code duplicated, block: B:53:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x009e  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:88:0x0108 A[PHI: r2
  0x0108: PHI (r2v2 long) = (r2v1 long), (r2v5 long) binds: [B:78:0x00f4, B:87:0x0106] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        in.swiggy.dls.common_component_kit.view.stackedimageview.a aVar;
        String str;
        in.swiggy.android.splash_revamped.databinding.c cVar;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i2;
        long j4;
        ObservableBoolean observableBoolean;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.widget.stackedDiscovery.viewmodels.b bVar = this.A;
        long j5 = 127 & j2;
        long j6 = FileUtils.ONE_KB;
        if (j5 != 0) {
            if ((j2 & 97) == 0) {
                str = null;
            } else {
                ObservableField observableField = bVar != null ? bVar.f78624l : null;
                R(0, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 98) != 0) {
                ObservableBoolean observableBoolean2 = bVar != null ? bVar.p : null;
                R(1, observableBoolean2);
                z = !(observableBoolean2 != null ? observableBoolean2.b : false);
            } else {
                z = false;
            }
            if ((j2 & 100) != 0) {
                ObservableField observableField2 = bVar != null ? bVar.f78625m : null;
                j3 = 96;
                R(2, observableField2);
                aVar = observableField2 != null ? (in.swiggy.dls.common_component_kit.view.stackedimageview.a) observableField2.e() : null;
                boolean z6 = aVar != null;
                j4 = j2 & 120;
                if (j4 != 0) {
                    if (bVar != null) {
                        observableBoolean = bVar.n;
                    } else {
                        observableBoolean = null;
                    }
                    R(4, observableBoolean);
                    if (observableBoolean != null) {
                        z2 = observableBoolean.b;
                    } else {
                        z2 = false;
                    }
                    z4 = !z2;
                    if (j4 != 0) {
                        if (z2) {
                            j2 |= 512;
                        } else {
                            j2 |= FileUtils.ONE_KB;
                        }
                    }
                } else {
                    z2 = false;
                    z4 = false;
                }
                if ((j2 & j3) != 0 || bVar == null) {
                    j6 = 1024;
                    cVar = null;
                } else {
                    cVar = this.C;
                    if (cVar == null) {
                        cVar = new in.swiggy.android.splash_revamped.databinding.c(20);
                        this.C = cVar;
                    }
                    cVar.b = bVar;
                }
                z3 = z6;
            } else {
                j3 = 96;
                aVar = null;
            }
            j4 = j2 & 120;
            if (j4 != 0) {
                if (bVar != null) {
                    observableBoolean = bVar.n;
                } else {
                    observableBoolean = null;
                }
                R(4, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                } else {
                    z2 = false;
                }
                z4 = !z2;
                if (j4 != 0) {
                    if (z2) {
                        j2 |= FileUtils.ONE_KB;
                    } else {
                        j2 |= 512;
                    }
                }
            } else {
                z2 = false;
                z4 = false;
            }
            if ((j2 & j3) != 0) {
                j6 = 1024;
                cVar = null;
            } else {
                j6 = 1024;
                cVar = null;
            }
            z3 = z6;
        } else {
            j6 = 1024;
            j3 = 96;
            aVar = null;
            str = null;
            cVar = null;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
        }
        if ((j2 & j6) == 0) {
            z5 = false;
        } else {
            ObservableBoolean observableBoolean3 = bVar != null ? bVar.o : null;
            R(3, observableBoolean3);
            if (observableBoolean3 != null) {
                z5 = observableBoolean3.b;
            } else {
                z5 = false;
            }
        }
        long j7 = j2 & 120;
        if (j7 != 0) {
            if (!z4) {
                z5 = false;
            }
            if (j7 != 0) {
                j2 |= z5 ? 256L : 128L;
            }
            i2 = z5 ? 0 : 4;
        }
        if ((j2 & 112) != 0) {
            com.facebook.appevents.c.z0(this.w, z2);
        }
        if ((98 & j2) != 0) {
            com.facebook.appevents.c.z0(this.B, z);
        }
        if ((j2 & 97) != 0) {
            com.bumptech.glide.d.y0(this.x, str);
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.o0(this.y, cVar);
        }
        if ((j2 & 120) != 0) {
            m.d(this.y, i2);
        }
        if ((j2 & 100) != 0) {
            com.facebook.appevents.c.z0(this.z, z3);
            this.z.setDataModel(aVar);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 64L;
        }
        C();
    }
}
