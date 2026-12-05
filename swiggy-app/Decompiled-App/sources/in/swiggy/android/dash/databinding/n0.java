package in.swiggy.android.dash.databinding;

import android.text.SpannableString;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;

/* JADX INFO: loaded from: classes3.dex */
public final class n0 extends androidx.databinding.z {
    public static final SparseIntArray C;
    public final TextView A;
    public long B;
    public final View w;
    public in.swiggy.android.dash.tracking.header.b x;
    public final LinearLayout y;
    public final ImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dash.h.divider_view, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(androidx.databinding.g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, C);
        View view2 = (View) objArrX[4];
        this.w = view2;
        this.B = -1L;
        ((LinearLayout) objArrX[0]).setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        this.y = linearLayout;
        linearLayout.setTag(null);
        ImageView imageView = (ImageView) objArrX[2];
        this.z = imageView;
        imageView.setTag(null);
        TextView textView = (TextView) objArrX[3];
        this.A = textView;
        textView.setTag(null);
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
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 8;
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
            this.B |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.dash.tracking.header.b) obj);
        return true;
    }

    public final void Z(in.swiggy.android.dash.tracking.header.b bVar) {
        this.x = bVar;
        synchronized (this) {
            this.B |= 32;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0056  */
    /* JADX WARN: Code duplicated, block: B:41:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x007e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0081  */
    /* JADX WARN: Code duplicated, block: B:46:0x0088  */
    /* JADX WARN: Code duplicated, block: B:47:0x008f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0095  */
    /* JADX WARN: Code duplicated, block: B:52:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x009e  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b0  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        int i2;
        int i3;
        String str;
        SpannableString spannableString;
        int iF;
        int iF2;
        SpannableString spannableString2;
        ObservableInt observableInt;
        ObservableField observableField;
        Integer num;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.dash.tracking.header.b bVar = this.x;
        if ((127 & j2) != 0) {
            if ((j2 & 97) != 0) {
                ObservableField observableField2 = bVar != null ? bVar.f41285c : null;
                R(0, observableField2);
                iF2 = androidx.databinding.z.F(observableField2 != null ? (Integer) observableField2.e() : null);
            } else {
                iF2 = 0;
            }
            if ((j2 & 98) == 0) {
                spannableString2 = null;
            } else {
                ObservableField observableField3 = bVar != null ? bVar.b : null;
                R(1, observableField3);
                if (observableField3 != null) {
                    spannableString2 = (SpannableString) observableField3.e();
                } else {
                    spannableString2 = null;
                }
            }
            if ((j2 & 100) != 0) {
                ObservableField observableField4 = bVar != null ? bVar.f41287e : null;
                j3 = 112;
                R(2, observableField4);
                str = observableField4 != null ? (String) observableField4.e() : null;
                if ((j2 & 104) != 0) {
                    if (bVar != null) {
                        observableField = bVar.f41286d;
                    } else {
                        observableField = null;
                    }
                    R(3, observableField);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                } else {
                    iF = 0;
                }
                if ((j2 & j3) == 0) {
                    int i4 = iF2;
                    spannableString = spannableString2;
                    i3 = i4;
                    i2 = 0;
                } else {
                    if (bVar != null) {
                        observableInt = bVar.f41288f;
                    } else {
                        observableInt = null;
                    }
                    R(4, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        int i5 = iF2;
                        spannableString = spannableString2;
                        i3 = i5;
                    } else {
                        int i6 = iF2;
                        spannableString = spannableString2;
                        i3 = i6;
                        i2 = 0;
                    }
                }
            } else {
                j3 = 112;
            }
            if ((j2 & 104) != 0) {
                if (bVar != null) {
                    observableField = bVar.f41286d;
                } else {
                    observableField = null;
                }
                R(3, observableField);
                if (observableField != null) {
                    num = (Integer) observableField.e();
                } else {
                    num = null;
                }
                iF = androidx.databinding.z.F(num);
            } else {
                iF = 0;
            }
            if ((j2 & j3) == 0) {
                int i7 = iF2;
                spannableString = spannableString2;
                i3 = i7;
                i2 = 0;
            } else {
                if (bVar != null) {
                    observableInt = bVar.f41288f;
                } else {
                    observableInt = null;
                }
                R(4, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                    int i8 = iF2;
                    spannableString = spannableString2;
                    i3 = i8;
                } else {
                    int i9 = iF2;
                    spannableString = spannableString2;
                    i3 = i9;
                    i2 = 0;
                }
            }
        } else {
            j3 = 112;
            i2 = 0;
            i3 = 0;
            str = null;
            spannableString = null;
            iF = 0;
        }
        if ((97 & j2) != 0) {
            kotlin.jvm.internal.m.d(this.y, i3);
        }
        if ((j2 & j3) != 0) {
            kotlin.jvm.internal.m.Y(this.y, i2);
        }
        if ((j2 & 104) != 0) {
            kotlin.jvm.internal.m.d(this.z, iF);
        }
        if ((j2 & 100) != 0) {
            com.google.android.play.core.splitinstall.l.K(this.z, str, BucketKey$BucketKeyValue.MODERATE_LOW);
        }
        if ((j2 & 98) != 0) {
            com.bumptech.glide.d.y0(this.A, spannableString);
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
