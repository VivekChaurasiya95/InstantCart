package in.swiggy.android.instamartcommons.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends z {
    public static final SparseIntArray D;
    public final DlsTextView A;
    public in.swiggy.android.instamartcommons.viewmodels.a B;
    public long C;
    public final DlsTextView w;
    public final View x;
    public final ImageView y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.divider, 5);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.barrier, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = z.x(gVar, view, 7, null, D);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        View view2 = (View) objArrX[5];
        ImageView imageView = (ImageView) objArrX[4];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[1];
        this.w = dlsTextView;
        this.x = view2;
        this.y = imageView;
        this.z = dlsTextView2;
        this.A = dlsTextView3;
        this.C = -1L;
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
        imageView.setTag(null);
        dlsTextView2.setTag(null);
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
        this.B = (in.swiggy.android.instamartcommons.viewmodels.a) obj;
        synchronized (this) {
            this.C |= 16;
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
    /* JADX WARN: Code duplicated, block: B:30:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:36:0x0068  */
    /* JADX WARN: Code duplicated, block: B:37:0x006f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0078 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x007a  */
    /* JADX WARN: Code duplicated, block: B:43:0x007d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0084  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        String str;
        String str2;
        String str3;
        String str4;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableField observableField3;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.instamartcommons.viewmodels.a aVar = this.B;
        String str5 = null;
        if ((63 & j2) != 0) {
            if ((j2 & 49) != 0) {
                ObservableField observableField4 = aVar != null ? aVar.f55255h : null;
                j3 = 0;
                R(0, observableField4);
                if (observableField4 != null) {
                    str2 = (String) observableField4.e();
                }
                if ((j2 & 50) == j3) {
                    str3 = null;
                } else {
                    if (aVar != null) {
                        observableField3 = aVar.f55258k;
                    } else {
                        observableField3 = null;
                    }
                    R(1, observableField3);
                    if (observableField3 != null) {
                        str3 = (String) observableField3.e();
                    } else {
                        str3 = null;
                    }
                }
                if ((j2 & 52) != j3) {
                    if (aVar != null) {
                        observableField2 = aVar.f55257j;
                    } else {
                        observableField2 = null;
                    }
                    j4 = 56;
                    R(2, observableField2);
                    if (observableField2 != null) {
                        str4 = (String) observableField2.e();
                    }
                    if ((j2 & j4) != j3) {
                        if (aVar != null) {
                            observableField = aVar.f55256i;
                        } else {
                            observableField = null;
                        }
                        R(3, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        }
                    }
                    str = str5;
                    str5 = str4;
                } else {
                    j4 = 56;
                }
                str4 = null;
                if ((j2 & j4) != j3) {
                    if (aVar != null) {
                        observableField = aVar.f55256i;
                    } else {
                        observableField = null;
                    }
                    R(3, observableField);
                    if (observableField != null) {
                        str5 = (String) observableField.e();
                    }
                }
                str = str5;
                str5 = str4;
            } else {
                j3 = 0;
            }
            str2 = null;
            if ((j2 & 50) == j3) {
                str3 = null;
            } else {
                if (aVar != null) {
                    observableField3 = aVar.f55258k;
                } else {
                    observableField3 = null;
                }
                R(1, observableField3);
                if (observableField3 != null) {
                    str3 = (String) observableField3.e();
                } else {
                    str3 = null;
                }
            }
            if ((j2 & 52) != j3) {
                if (aVar != null) {
                    observableField2 = aVar.f55257j;
                } else {
                    observableField2 = null;
                }
                j4 = 56;
                R(2, observableField2);
                if (observableField2 != null) {
                    str4 = (String) observableField2.e();
                }
                if ((j2 & j4) != j3) {
                    if (aVar != null) {
                        observableField = aVar.f55256i;
                    } else {
                        observableField = null;
                    }
                    R(3, observableField);
                    if (observableField != null) {
                        str5 = (String) observableField.e();
                    }
                }
                str = str5;
                str5 = str4;
            } else {
                j4 = 56;
            }
            str4 = null;
            if ((j2 & j4) != j3) {
                if (aVar != null) {
                    observableField = aVar.f55256i;
                } else {
                    observableField = null;
                }
                R(3, observableField);
                if (observableField != null) {
                    str5 = (String) observableField.e();
                }
            }
            str = str5;
            str5 = str4;
        } else {
            j3 = 0;
            j4 = 56;
            str = null;
            str2 = null;
            str3 = null;
        }
        if ((j2 & 52) != j3) {
            com.bumptech.glide.d.y0(this.w, str5);
        }
        if ((j2 & 50) != j3) {
            com.google.android.play.core.splitinstall.l.K(this.y, str3, BucketKey$BucketKeyValue.PASSIVE);
        }
        if ((j2 & j4) != j3) {
            com.bumptech.glide.d.y0(this.z, str);
        }
        if ((j2 & 49) != j3) {
            com.bumptech.glide.d.y0(this.A, str2);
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
