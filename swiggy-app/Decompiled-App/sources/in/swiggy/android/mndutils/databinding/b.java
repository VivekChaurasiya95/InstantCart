package in.swiggy.android.mndutils.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.button.NormalButtonSize;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.imshoppinglist.shoppingListV2.popup.g;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends z {
    public final DlsTextView A;
    public in.swiggy.android.doutils.viewmodels.b B;
    public final g C;
    public long D;
    public final ConstraintLayout w;
    public final DlsTextView x;
    public final AppCompatImageView y;
    public final NormalButton z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = z.x(gVar, view, 5, null, null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        NormalButton normalButton = (NormalButton) objArrX[4];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        this.w = constraintLayout;
        this.x = dlsTextView;
        this.y = appCompatImageView;
        this.z = normalButton;
        this.A = dlsTextView2;
        this.D = -1L;
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
        appCompatImageView.setTag(null);
        normalButton.setTag(null);
        dlsTextView2.setTag(null);
        K(view);
        this.C = new g(this, 20);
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
        Z((in.swiggy.android.doutils.viewmodels.b) obj);
        return true;
    }

    public final void Z(in.swiggy.android.doutils.viewmodels.b bVar) {
        this.B = bVar;
        synchronized (this) {
            this.D |= 16;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:51:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0090  */
    /* JADX WARN: Code duplicated, block: B:56:0x0098  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        ButtonType buttonType;
        int i2;
        int i3;
        int i4;
        int i5;
        DlsTextView dlsTextView;
        int i6;
        int i7;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.doutils.viewmodels.b bVar = this.B;
        ButtonType buttonType2 = null;
        if ((63 & j2) != 0) {
            long j4 = j2 & 49;
            if (j4 != 0) {
                ObservableInt observableInt = bVar != null ? bVar.f47383h : null;
                R(0, observableInt);
                i5 = observableInt != null ? observableInt.b : 0;
                boolean z = i5 == 0;
                if (j4 != 0) {
                    j2 |= z ? 128L : 64L;
                }
                i6 = z ? 8 : 0;
            } else {
                i6 = 0;
                i5 = 0;
            }
            if ((j2 & 50) == 0) {
                i7 = 0;
            } else {
                ObservableInt observableInt2 = bVar != null ? bVar.f47380e : null;
                R(1, observableInt2);
                if (observableInt2 != null) {
                    i7 = observableInt2.b;
                } else {
                    i7 = 0;
                }
            }
            if ((j2 & 52) != 0) {
                j3 = 56;
                ObservableInt observableInt3 = bVar != null ? bVar.f47382g : null;
                R(2, observableInt3);
                int i8 = observableInt3 != null ? observableInt3.b : 0;
                if ((j2 & j3) != 0) {
                    if (bVar != null) {
                        observableField = bVar.f47381f;
                    } else {
                        observableField = null;
                    }
                    R(3, observableField);
                    if (observableField != null) {
                        buttonType2 = (ButtonType) observableField.e();
                    }
                }
                i2 = i7;
                i3 = i6;
                buttonType = buttonType2;
                i4 = i8;
            } else {
                j3 = 56;
            }
            if ((j2 & j3) != 0) {
                if (bVar != null) {
                    observableField = bVar.f47381f;
                } else {
                    observableField = null;
                }
                R(3, observableField);
                if (observableField != null) {
                    buttonType2 = (ButtonType) observableField.e();
                }
            }
            i2 = i7;
            i3 = i6;
            buttonType = buttonType2;
            i4 = i8;
        } else {
            j3 = 56;
            buttonType = null;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
        }
        if ((j2 & 32) != 0) {
            com.facebook.appevents.c.Q(this.w, true);
            com.facebook.appevents.c.o0(this.z, this.C);
            this.z.setButtonSize(NormalButtonSize.Medium);
            this.z.setButtonType(ButtonType.Secondary);
        }
        if ((49 & j2) != 0) {
            m.d(this.x, i3);
            DlsTextView dlsTextView2 = this.x;
            if (dlsTextView2 != null && i5 != 0) {
                dlsTextView2.setText(dlsTextView2.getContext().getString(i5));
            }
        }
        if ((50 & j2) != 0) {
            com.facebook.appevents.c.w0(this.y, i2);
        }
        if ((j2 & j3) != 0) {
            NormalButton normalButton = this.z;
            if (buttonType != null && normalButton != null) {
                normalButton.setButtonType(buttonType);
            }
        }
        if ((j2 & 52) == 0 || (dlsTextView = this.A) == null || i4 == 0) {
            return;
        }
        dlsTextView.setText(dlsTextView.getContext().getString(i4));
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
