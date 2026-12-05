package in.swiggy.android.track.databinding;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.button.NormalButtonSize;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class h0 extends androidx.databinding.z {
    public final DlsIcon A;
    public in.swiggy.android.track.v4.viewmodels.p B;
    public final NormalButton C;
    public g D;
    public g E;
    public long F;
    public final ImageView w;
    public final DlsTextView x;
    public final DlsTextView y;
    public final View z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(androidx.databinding.g gVar, View view) {
        super(6, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, null, null);
        ImageView imageView = (ImageView) objArrX[3];
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[4];
        View view2 = (View) objArrX[1];
        DlsIcon dlsIcon = (DlsIcon) objArrX[2];
        this.w = imageView;
        this.x = dlsTextView;
        this.y = dlsTextView2;
        this.z = view2;
        this.A = dlsIcon;
        this.F = -1L;
        imageView.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        NormalButton normalButton = (NormalButton) objArrX[6];
        this.C = normalButton;
        normalButton.setTag(null);
        view2.setTag(null);
        dlsIcon.setTag(null);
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
                this.F |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.F |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.F |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.F |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.F |= 16;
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
            this.F |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.track.v4.viewmodels.p) obj);
        return true;
    }

    public final void Z(in.swiggy.android.track.v4.viewmodels.p pVar) {
        this.B = pVar;
        synchronized (this) {
            this.F |= 64;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0093  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:72:0x0104 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x0106  */
    /* JADX WARN: Code duplicated, block: B:74:0x010f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0116  */
    /* JADX WARN: Code duplicated, block: B:78:0x0126  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        String str;
        int i2;
        Drawable drawable;
        String str2;
        g gVar;
        g gVar2;
        int i3;
        ButtonType buttonType;
        int iF;
        g gVar3;
        int iF2;
        Drawable drawable2;
        String str3;
        ButtonType buttonType2;
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        Integer num;
        synchronized (this) {
            j2 = this.F;
            this.F = 0L;
        }
        in.swiggy.android.track.v4.viewmodels.p pVar = this.B;
        if ((255 & j2) != 0) {
            int i4 = 1;
            j4 = 224;
            int i5 = 2;
            if ((j2 & 192) == 0 || pVar == null) {
                j5 = 208;
                i3 = 0;
                gVar3 = null;
                gVar2 = null;
            } else {
                gVar3 = this.D;
                if (gVar3 == null) {
                    gVar3 = new g(i5);
                    this.D = gVar3;
                }
                gVar3.b = pVar;
                gVar2 = this.E;
                if (gVar2 == null) {
                    gVar2 = new g(i4);
                    this.E = gVar2;
                }
                gVar2.b = pVar;
                j5 = 208;
                i3 = pVar.c0;
            }
            if ((j2 & 193) != 0) {
                MutableLiveData mutableLiveData3 = pVar != null ? (MutableLiveData) pVar.a2.getF87262a() : null;
                O(0, mutableLiveData3);
                iF2 = androidx.databinding.z.F(mutableLiveData3 != null ? (Integer) mutableLiveData3.getValue() : null);
            } else {
                iF2 = 0;
            }
            if ((j2 & 194) == 0) {
                drawable2 = null;
            } else {
                MutableLiveData mutableLiveData4 = pVar != null ? (MutableLiveData) pVar.U1.getF87262a() : null;
                O(1, mutableLiveData4);
                if (mutableLiveData4 != null) {
                    drawable2 = (Drawable) mutableLiveData4.getValue();
                } else {
                    drawable2 = null;
                }
            }
            if ((j2 & 196) == 0) {
                str3 = null;
            } else {
                MutableLiveData mutableLiveData5 = pVar != null ? (MutableLiveData) pVar.W1.getF87262a() : null;
                O(2, mutableLiveData5);
                if (mutableLiveData5 != null) {
                    str3 = (String) mutableLiveData5.getValue();
                } else {
                    str3 = null;
                }
            }
            if ((j2 & 200) != 0) {
                MutableLiveData mutableLiveData6 = pVar != null ? (MutableLiveData) pVar.X1.getF87262a() : null;
                j3 = 200;
                O(3, mutableLiveData6);
                buttonType2 = mutableLiveData6 != null ? (ButtonType) mutableLiveData6.getValue() : null;
                if ((j2 & j5) != 0) {
                    if (pVar != null) {
                        mutableLiveData2 = (MutableLiveData) pVar.Z1.getF87262a();
                    } else {
                        mutableLiveData2 = null;
                    }
                    O(4, mutableLiveData2);
                    if (mutableLiveData2 != null) {
                        num = (Integer) mutableLiveData2.getValue();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                } else {
                    iF = 0;
                }
                if ((j2 & 224) == 0) {
                    str = str3;
                    drawable = drawable2;
                    i2 = iF2;
                    buttonType = buttonType2;
                    gVar = gVar3;
                    str2 = null;
                } else {
                    if (pVar != null) {
                        mutableLiveData = (MutableLiveData) pVar.V1.getF87262a();
                    } else {
                        mutableLiveData = null;
                    }
                    O(5, mutableLiveData);
                    if (mutableLiveData != null) {
                        g gVar4 = gVar3;
                        str2 = (String) mutableLiveData.getValue();
                        str = str3;
                        drawable = drawable2;
                        i2 = iF2;
                        buttonType = buttonType2;
                        gVar = gVar4;
                    } else {
                        str = str3;
                        drawable = drawable2;
                        i2 = iF2;
                        buttonType = buttonType2;
                        gVar = gVar3;
                        str2 = null;
                    }
                }
            } else {
                j3 = 200;
            }
            if ((j2 & j5) != 0) {
                if (pVar != null) {
                    mutableLiveData2 = (MutableLiveData) pVar.Z1.getF87262a();
                } else {
                    mutableLiveData2 = null;
                }
                O(4, mutableLiveData2);
                if (mutableLiveData2 != null) {
                    num = (Integer) mutableLiveData2.getValue();
                } else {
                    num = null;
                }
                iF = androidx.databinding.z.F(num);
            } else {
                iF = 0;
            }
            if ((j2 & 224) == 0) {
                str = str3;
                drawable = drawable2;
                i2 = iF2;
                buttonType = buttonType2;
                gVar = gVar3;
                str2 = null;
            } else {
                if (pVar != null) {
                    mutableLiveData = (MutableLiveData) pVar.V1.getF87262a();
                } else {
                    mutableLiveData = null;
                }
                O(5, mutableLiveData);
                if (mutableLiveData != null) {
                    g gVar5 = gVar3;
                    str2 = (String) mutableLiveData.getValue();
                    str = str3;
                    drawable = drawable2;
                    i2 = iF2;
                    buttonType = buttonType2;
                    gVar = gVar5;
                } else {
                    str = str3;
                    drawable = drawable2;
                    i2 = iF2;
                    buttonType = buttonType2;
                    gVar = gVar3;
                    str2 = null;
                }
            }
        } else {
            j3 = 200;
            j4 = 224;
            j5 = 208;
            str = null;
            i2 = 0;
            drawable = null;
            str2 = null;
            gVar = null;
            gVar2 = null;
            i3 = 0;
            buttonType = null;
            iF = 0;
        }
        if ((j2 & 193) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.U(this.w, i2);
        }
        if ((j2 & j5) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.R(this.w, iF);
        }
        if ((j2 & 194) != 0) {
            this.w.setImageDrawable(drawable);
        }
        if ((j2 & 196) != 0) {
            com.bumptech.glide.d.y0(this.x, str);
        }
        if ((j2 & j4) != 0) {
            com.bumptech.glide.d.y0(this.y, str2);
        }
        if ((j2 & 192) != 0) {
            com.facebook.appevents.c.o0(this.C, gVar2);
            com.facebook.appevents.c.k0(this.z, i3);
            com.facebook.appevents.c.o0(this.A, gVar);
        }
        if ((128 & j2) != 0) {
            this.C.setButtonSize(NormalButtonSize.Medium);
        }
        if ((j2 & j3) != 0) {
            this.C.setButtonType(buttonType);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.F != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.F = 128L;
        }
        C();
    }
}
