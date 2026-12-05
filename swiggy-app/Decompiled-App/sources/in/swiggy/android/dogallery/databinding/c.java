package in.swiggy.android.dogallery.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import androidx.lifecycle.MutableLiveData;
import com.google.android.material.button.MaterialButton;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends z {
    public static final SparseIntArray C;
    public in.swiggy.android.dodineoutwidgets.databinding.b A;
    public long B;
    public final DlsTextView w;
    public final DlsTextView x;
    public final MaterialButton y;
    public in.swiggy.android.doutils.viewmodels.a z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dogallery.e.buy_deal_error_image, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c(androidx.databinding.g gVar, View[] viewArr) {
        Object[] objArrY = z.y(gVar, viewArr, 5, null, C);
        View view = viewArr[0];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrY[0];
        DlsTextView dlsTextView = (DlsTextView) objArrY[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrY[1];
        MaterialButton materialButton = (MaterialButton) objArrY[3];
        super(5, view, gVar);
        this.w = dlsTextView;
        this.x = dlsTextView2;
        this.y = materialButton;
        this.B = -1L;
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        materialButton.setTag(null);
        L(viewArr);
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
        Z((in.swiggy.android.doutils.viewmodels.a) obj);
        return true;
    }

    public final void Z(in.swiggy.android.doutils.viewmodels.a aVar) {
        this.z = aVar;
        synchronized (this) {
            this.B |= 32;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:45:0x008c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0095  */
    /* JADX WARN: Code duplicated, block: B:50:0x0098  */
    /* JADX WARN: Code duplicated, block: B:53:0x009f  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00af  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c5  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        String str;
        String str2;
        String str3;
        int iF;
        in.swiggy.android.dodineoutwidgets.databinding.b bVar;
        String str4;
        ObservableField observableField;
        ObservableField observableField2;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.doutils.viewmodels.a aVar = this.z;
        if ((127 & j2) != 0) {
            if ((j2 & 97) != 0) {
                ObservableField observableField3 = aVar != null ? aVar.s : null;
                R(0, observableField3);
                iF = z.F(observableField3 != null ? (Integer) observableField3.e() : null);
            } else {
                iF = 0;
            }
            if ((j2 & 98) != 0) {
                MutableLiveData mutableLiveData = aVar != null ? aVar.f47370e : null;
                O(1, mutableLiveData);
                if (mutableLiveData != null) {
                }
            }
            if ((j2 & 100) != 0) {
                ObservableField observableField4 = aVar != null ? aVar.q : null;
                j3 = 112;
                R(2, observableField4);
                str4 = observableField4 != null ? (String) observableField4.e() : null;
                if ((j2 & 96) != 0 || aVar == null) {
                    bVar = null;
                } else {
                    bVar = this.A;
                    if (bVar == null) {
                        bVar = new in.swiggy.android.dodineoutwidgets.databinding.b(1);
                        this.A = bVar;
                    }
                    bVar.b = aVar;
                }
                if ((j2 & 104) == 0) {
                    str2 = null;
                } else {
                    if (aVar != null) {
                        observableField2 = aVar.f47375j;
                    } else {
                        observableField2 = null;
                    }
                    R(3, observableField2);
                    if (observableField2 != null) {
                        str2 = (String) observableField2.e();
                    } else {
                        str2 = null;
                    }
                }
                if ((j2 & j3) == 0) {
                    str = str4;
                    str3 = null;
                } else {
                    if (aVar != null) {
                        observableField = aVar.f47377l;
                    } else {
                        observableField = null;
                    }
                    R(4, observableField);
                    if (observableField != null) {
                        String str5 = str4;
                        str3 = (String) observableField.e();
                        str = str5;
                    } else {
                        str = str4;
                        str3 = null;
                    }
                }
            } else {
                j3 = 112;
            }
            if ((j2 & 96) != 0) {
                bVar = null;
            } else {
                bVar = null;
            }
            if ((j2 & 104) == 0) {
                str2 = null;
            } else {
                if (aVar != null) {
                    observableField2 = aVar.f47375j;
                } else {
                    observableField2 = null;
                }
                R(3, observableField2);
                if (observableField2 != null) {
                    str2 = (String) observableField2.e();
                } else {
                    str2 = null;
                }
            }
            if ((j2 & j3) == 0) {
                str = str4;
                str3 = null;
            } else {
                if (aVar != null) {
                    observableField = aVar.f47377l;
                } else {
                    observableField = null;
                }
                R(4, observableField);
                if (observableField != null) {
                    String str6 = str4;
                    str3 = (String) observableField.e();
                    str = str6;
                } else {
                    str = str4;
                    str3 = null;
                }
            }
        } else {
            j3 = 112;
            str = null;
            str2 = null;
            str3 = null;
            iF = 0;
            bVar = null;
        }
        long j4 = j2 & 64;
        int i2 = j4 != 0 ? in.swiggy.android.dls.f.textAppearanceButton3 : 0;
        if ((j2 & j3) != 0) {
            com.bumptech.glide.d.y0(this.w, str3);
        }
        if ((j2 & 104) != 0) {
            com.bumptech.glide.d.y0(this.x, str2);
        }
        if ((j2 & 97) != 0) {
            m.Y(this.y, iF);
        }
        if ((j2 & 96) != 0) {
            com.facebook.appevents.c.o0(this.y, bVar);
        }
        if ((j2 & 100) != 0) {
            com.bumptech.glide.d.y0(this.y, str);
        }
        if (j4 != 0) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.y(this.y, i2);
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
