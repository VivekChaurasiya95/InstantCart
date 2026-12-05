package in.swiggy.android.dash.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends androidx.databinding.z {
    public static final SparseIntArray B;
    public long A;
    public final DlsTextView w;
    public final ImageView x;
    public final DlsTextView y;
    public in.swiggy.android.dash.additionaldetail.a z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dash.h.title, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(androidx.databinding.g gVar, View view) {
        super(6, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, B);
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        ImageView imageView = (ImageView) objArrX[3];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.w = dlsTextView;
        this.x = imageView;
        this.y = dlsTextView2;
        this.A = -1L;
        dlsTextView.setTag(null);
        imageView.setTag(null);
        dlsTextView2.setTag(null);
        constraintLayout.setTag(null);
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
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 16;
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
            this.A |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.z = (in.swiggy.android.dash.additionaldetail.a) obj;
        synchronized (this) {
            this.A |= 64;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    /* JADX WARN: Code duplicated, block: B:25:0x0052  */
    /* JADX WARN: Code duplicated, block: B:39:0x0074 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0076  */
    /* JADX WARN: Code duplicated, block: B:41:0x0079  */
    /* JADX WARN: Code duplicated, block: B:44:0x0080  */
    /* JADX WARN: Code duplicated, block: B:45:0x0087  */
    /* JADX WARN: Code duplicated, block: B:48:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0090  */
    /* JADX WARN: Code duplicated, block: B:51:0x0095  */
    /* JADX WARN: Code duplicated, block: B:54:0x009d  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00bd  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        String str;
        int i2;
        int i3;
        String str2;
        String str3;
        int i4;
        String str4;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.dash.additionaldetail.a aVar = this.z;
        if ((255 & j2) != 0) {
            if ((j2 & 193) == 0) {
                str2 = null;
            } else {
                ObservableField observableField2 = aVar != null ? aVar.f40730a : null;
                R(0, observableField2);
                if (observableField2 != null) {
                    str2 = (String) observableField2.e();
                } else {
                    str2 = null;
                }
            }
            if ((j2 & 194) == 0) {
                str4 = null;
            } else {
                ObservableField observableField3 = aVar != null ? aVar.f40733e : null;
                R(1, observableField3);
                if (observableField3 != null) {
                    str4 = (String) observableField3.e();
                } else {
                    str4 = null;
                }
            }
            if ((j2 & 196) != 0) {
                ObservableInt observableInt3 = aVar != null ? aVar.f40734f : null;
                j4 = 224;
                R(2, observableInt3);
                i3 = observableInt3 != null ? observableInt3.b : 0;
                if ((j2 & 200) == 0) {
                    str3 = null;
                } else {
                    if (aVar != null) {
                        observableField = aVar.f40731c;
                    } else {
                        observableField = null;
                    }
                    R(3, observableField);
                    if (observableField != null) {
                        str3 = (String) observableField.e();
                    } else {
                        str3 = null;
                    }
                }
                if ((j2 & 208) != 0) {
                    if (aVar != null) {
                        observableInt2 = aVar.b;
                    } else {
                        observableInt2 = null;
                    }
                    j3 = 208;
                    R(4, observableInt2);
                    i4 = observableInt2 != null ? observableInt2.b : 0;
                    if ((j2 & j4) == 0) {
                        str = str4;
                        i2 = 0;
                    } else {
                        if (aVar != null) {
                            observableInt = aVar.f40732d;
                        } else {
                            observableInt = null;
                        }
                        R(5, observableInt);
                        if (observableInt != null) {
                            String str5 = str4;
                            i2 = observableInt.b;
                            str = str5;
                        } else {
                            str = str4;
                            i2 = 0;
                        }
                    }
                } else {
                    j3 = 208;
                }
                if ((j2 & j4) == 0) {
                    str = str4;
                    i2 = 0;
                } else {
                    if (aVar != null) {
                        observableInt = aVar.f40732d;
                    } else {
                        observableInt = null;
                    }
                    R(5, observableInt);
                    if (observableInt != null) {
                        String str6 = str4;
                        i2 = observableInt.b;
                        str = str6;
                    } else {
                        str = str4;
                        i2 = 0;
                    }
                }
            } else {
                j4 = 224;
            }
            if ((j2 & 200) == 0) {
                str3 = null;
            } else {
                if (aVar != null) {
                    observableField = aVar.f40731c;
                } else {
                    observableField = null;
                }
                R(3, observableField);
                if (observableField != null) {
                    str3 = (String) observableField.e();
                } else {
                    str3 = null;
                }
            }
            if ((j2 & 208) != 0) {
                if (aVar != null) {
                    observableInt2 = aVar.b;
                } else {
                    observableInt2 = null;
                }
                j3 = 208;
                R(4, observableInt2);
                if (observableInt2 != null) {
                }
                if ((j2 & j4) == 0) {
                    str = str4;
                    i2 = 0;
                } else {
                    if (aVar != null) {
                        observableInt = aVar.f40732d;
                    } else {
                        observableInt = null;
                    }
                    R(5, observableInt);
                    if (observableInt != null) {
                        String str7 = str4;
                        i2 = observableInt.b;
                        str = str7;
                    } else {
                        str = str4;
                        i2 = 0;
                    }
                }
            } else {
                j3 = 208;
            }
            if ((j2 & j4) == 0) {
                str = str4;
                i2 = 0;
            } else {
                if (aVar != null) {
                    observableInt = aVar.f40732d;
                } else {
                    observableInt = null;
                }
                R(5, observableInt);
                if (observableInt != null) {
                    String str8 = str4;
                    i2 = observableInt.b;
                    str = str8;
                } else {
                    str = str4;
                    i2 = 0;
                }
            }
        } else {
            j3 = 208;
            j4 = 224;
            str = null;
            i2 = 0;
            i3 = 0;
            str2 = null;
            str3 = null;
            i4 = 0;
        }
        if ((j2 & 200) != 0) {
            com.bumptech.glide.d.y0(this.w, str3);
        }
        if ((j2 & j4) != 0) {
            kotlin.jvm.internal.m.d(this.w, i2);
        }
        if ((j2 & 196) != 0) {
            kotlin.jvm.internal.m.d(this.x, i3);
        }
        if ((j2 & 194) != 0) {
            com.google.android.play.core.splitinstall.l.K(this.x, str, BucketKey$BucketKeyValue.AGGRESSIVE);
        }
        if ((j2 & 193) != 0) {
            com.bumptech.glide.d.y0(this.y, str2);
        }
        if ((j2 & j3) != 0) {
            kotlin.jvm.internal.m.d(this.y, i4);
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
            this.A = 128L;
        }
        C();
    }
}
