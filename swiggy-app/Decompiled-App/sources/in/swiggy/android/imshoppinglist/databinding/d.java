package in.swiggy.android.imshoppinglist.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.button.NormalButtonSize;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends z {
    public static final SparseIntArray E;
    public in.swiggy.android.imshoppinglist.shoppingListV2.popup.l A;
    public c B;
    public c C;
    public long D;
    public final DlsTextView w;
    public final DlsTextView x;
    public final NormalButton y;
    public final NormalButton z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.imshoppinglist.d.middle_guideline, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = z.x(gVar, view, 6, null, E);
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[1];
        NormalButton normalButton = (NormalButton) objArrX[3];
        MaterialCardView materialCardView = (MaterialCardView) objArrX[0];
        NormalButton normalButton2 = (NormalButton) objArrX[4];
        this.w = dlsTextView;
        this.x = dlsTextView2;
        this.y = normalButton;
        this.z = normalButton2;
        this.D = -1L;
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        normalButton.setTag(null);
        materialCardView.setTag(null);
        normalButton2.setTag(null);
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
        if (i2 != 3) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.D |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.A = (in.swiggy.android.imshoppinglist.shoppingListV2.popup.l) obj;
        synchronized (this) {
            this.D |= 16;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0039  */
    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b3  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        String str;
        String str2;
        String str3;
        String str4;
        c cVar;
        c cVar2;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.imshoppinglist.shoppingListV2.popup.l lVar = this.A;
        String str5 = null;
        if ((63 & j2) != 0) {
            j3 = 0;
            if ((j2 & 49) == 0) {
                str3 = null;
            } else {
                ObservableField observableField2 = lVar != null ? lVar.f53178e : null;
                R(0, observableField2);
                if (observableField2 != null) {
                    str3 = (String) observableField2.e();
                } else {
                    str3 = null;
                }
            }
            j5 = 56;
            if ((j2 & 50) == 0) {
                str4 = null;
            } else {
                ObservableField observableField3 = lVar != null ? lVar.f53181h : null;
                R(1, observableField3);
                if (observableField3 != null) {
                    str4 = (String) observableField3.e();
                } else {
                    str4 = null;
                }
            }
            if ((j2 & 48) == 0 || lVar == null) {
                cVar = null;
                cVar2 = null;
            } else {
                cVar2 = this.B;
                if (cVar2 == null) {
                    cVar2 = new c(1);
                    this.B = cVar2;
                }
                cVar2.b = lVar;
                cVar = this.C;
                if (cVar == null) {
                    cVar = new c(0);
                    this.C = cVar;
                }
                cVar.b = lVar;
            }
            if ((j2 & 52) != 0) {
                ObservableField observableField4 = lVar != null ? lVar.f53180g : null;
                j4 = 52;
                R(2, observableField4);
                if (observableField4 != null) {
                    str2 = (String) observableField4.e();
                }
                if ((j2 & 56) != 0) {
                    if (lVar != null) {
                        observableField = lVar.f53179f;
                    } else {
                        observableField = null;
                    }
                    R(3, observableField);
                    if (observableField != null) {
                        str5 = (String) observableField.e();
                    }
                }
                str = str5;
            } else {
                j4 = 52;
            }
            str2 = null;
            if ((j2 & 56) != 0) {
                if (lVar != null) {
                    observableField = lVar.f53179f;
                } else {
                    observableField = null;
                }
                R(3, observableField);
                if (observableField != null) {
                    str5 = (String) observableField.e();
                }
            }
            str = str5;
        } else {
            j3 = 0;
            j4 = 52;
            j5 = 56;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            cVar = null;
            cVar2 = null;
        }
        if ((j2 & j5) != j3) {
            com.bumptech.glide.d.y0(this.w, str);
        }
        if ((j2 & 49) != j3) {
            com.bumptech.glide.d.y0(this.x, str3);
        }
        if ((32 & j2) != j3) {
            NormalButton normalButton = this.y;
            NormalButtonSize normalButtonSize = NormalButtonSize.Medium;
            normalButton.setButtonSize(normalButtonSize);
            this.y.setButtonType(ButtonType.Primary);
            this.z.setButtonSize(normalButtonSize);
            this.z.setButtonType(ButtonType.Secondary);
        }
        if ((j2 & j4) != j3) {
            com.bumptech.glide.d.y0(this.y, str2);
        }
        if ((j2 & 48) != j3) {
            com.facebook.appevents.c.o0(this.y, cVar2);
            com.facebook.appevents.c.o0(this.z, cVar);
        }
        if ((j2 & 50) != j3) {
            com.bumptech.glide.d.y0(this.z, str4);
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
            this.D = 32L;
        }
        C();
    }
}
