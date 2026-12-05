package in.swiggy.android.track.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.material.imageview.ShapeableImageView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class k extends androidx.databinding.z {
    public static final SparseIntArray B;
    public long A;
    public final ShapeableImageView w;
    public final DlsTextView x;
    public final DlsTextView y;
    public in.swiggy.android.track.v4.viewmodels.immersiveads.i z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.track.j.innerShadow, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, B);
        ShapeableImageView shapeableImageView = (ShapeableImageView) objArrX[1];
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        this.w = shapeableImageView;
        this.x = dlsTextView;
        this.y = dlsTextView2;
        this.A = -1L;
        shapeableImageView.setTag(null);
        frameLayout.setTag(null);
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
        this.z = (in.swiggy.android.track.v4.viewmodels.immersiveads.i) obj;
        synchronized (this) {
            this.A |= 8;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x006d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:45:0x0079  */
    /* JADX WARN: Code duplicated, block: B:46:0x0080  */
    /* JADX WARN: Code duplicated, block: B:49:0x0087 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0089  */
    /* JADX WARN: Code duplicated, block: B:51:0x008c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0094  */
    /* JADX WARN: Code duplicated, block: B:55:0x009b  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean zG;
        int i2;
        int i3;
        String str;
        String str2;
        long j3;
        String str3;
        ObservableField observableField;
        ObservableField observableField2;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.track.v4.viewmodels.immersiveads.i iVar = this.z;
        long j4 = j2 & 31;
        String str4 = null;
        if (j4 != 0) {
            ObservableField observableField3 = iVar != null ? iVar.b : null;
            R(2, observableField3);
            zG = androidx.databinding.z.G(observableField3 != null ? (Boolean) observableField3.e() : null);
            if (j4 != 0) {
                j2 = zG ? j2 | 64 : j2 | 32;
            }
            if ((j2 & 28) != 0) {
                j2 |= zG ? 1280L : 640L;
            }
            if ((j2 & 28) != 0) {
                i2 = 8;
                i3 = zG ? 0 : 8;
                if (!zG) {
                    i2 = 0;
                }
            } else {
                i2 = 0;
            }
            if ((64 & j2) == 0) {
                str = null;
            } else {
                if (iVar != null) {
                    observableField2 = iVar.f67562c;
                } else {
                    observableField2 = null;
                }
                R(0, observableField2);
                if (observableField2 != null) {
                    str = (String) observableField2.e();
                } else {
                    str = null;
                }
            }
            if ((32 & j2) == 0) {
                str2 = null;
            } else {
                if (iVar != null) {
                    observableField = iVar.f67563d;
                } else {
                    observableField = null;
                }
                R(1, observableField);
                if (observableField != null) {
                    str2 = (String) observableField.e();
                } else {
                    str2 = null;
                }
            }
            j3 = 31 & j2;
            if (j3 != 0) {
                if (zG) {
                    str4 = str;
                } else {
                    str4 = str2;
                }
            }
            str3 = str4;
            if (j3 != 0) {
                com.google.android.play.core.splitinstall.l.K(this.w, str3, BucketKey$BucketKeyValue.PASSIVE);
            }
            if ((j2 & 28) != 0) {
                kotlin.jvm.internal.m.d(this.x, i2);
                kotlin.jvm.internal.m.d(this.y, i3);
            }
        }
        zG = false;
        i2 = 0;
        i3 = i2;
        if ((64 & j2) == 0) {
            str = null;
        } else {
            if (iVar != null) {
                observableField2 = iVar.f67562c;
            } else {
                observableField2 = null;
            }
            R(0, observableField2);
            if (observableField2 != null) {
                str = (String) observableField2.e();
            } else {
                str = null;
            }
        }
        if ((32 & j2) == 0) {
            str2 = null;
        } else {
            if (iVar != null) {
                observableField = iVar.f67563d;
            } else {
                observableField = null;
            }
            R(1, observableField);
            if (observableField != null) {
                str2 = (String) observableField.e();
            } else {
                str2 = null;
            }
        }
        j3 = 31 & j2;
        if (j3 != 0) {
            if (zG) {
                str4 = str;
            } else {
                str4 = str2;
            }
        }
        str3 = str4;
        if (j3 != 0) {
            com.google.android.play.core.splitinstall.l.K(this.w, str3, BucketKey$BucketKeyValue.PASSIVE);
        }
        if ((j2 & 28) != 0) {
            kotlin.jvm.internal.m.d(this.x, i2);
            kotlin.jvm.internal.m.d(this.y, i3);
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
