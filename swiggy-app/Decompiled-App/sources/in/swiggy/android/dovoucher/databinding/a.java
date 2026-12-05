package in.swiggy.android.dovoucher.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.g;
import androidx.databinding.z;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.button.NormalButtonSize;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends z {
    public in.swiggy.android.doutils.viewmodels.a A;
    public in.swiggy.android.dodineoutwidgets.databinding.b B;
    public long C;
    public final AppCompatImageView w;
    public final DlsTextView x;
    public final DlsTextView y;
    public final NormalButton z;

    /* JADX WARN: Illegal instructions before constructor call */
    public a(g gVar, View[] viewArr) {
        Object[] objArrY = z.y(gVar, viewArr, 5, null, null);
        View view = viewArr[0];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrY[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrY[0];
        DlsTextView dlsTextView = (DlsTextView) objArrY[3];
        DlsTextView dlsTextView2 = (DlsTextView) objArrY[2];
        NormalButton normalButton = (NormalButton) objArrY[4];
        super(8, view, gVar);
        this.w = appCompatImageView;
        this.x = dlsTextView;
        this.y = dlsTextView2;
        this.z = normalButton;
        this.C = -1L;
        appCompatImageView.setTag(null);
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        normalButton.setTag(null);
        L(viewArr);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (i2) {
            case 0:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 128;
                    break;
                }
                return true;
            default:
                return false;
        }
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
        this.A = aVar;
        synchronized (this) {
            this.C |= 256;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0058  */
    /* JADX WARN: Code duplicated, block: B:41:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x007d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0080  */
    /* JADX WARN: Code duplicated, block: B:46:0x0086  */
    /* JADX WARN: Code duplicated, block: B:47:0x008d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0094  */
    /* JADX WARN: Code duplicated, block: B:52:0x0098  */
    /* JADX WARN: Code duplicated, block: B:53:0x009b  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:76:0x00da  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:85:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0101  */
    /* JADX WARN: Code duplicated, block: B:90:0x0104  */
    /* JADX WARN: Code duplicated, block: B:93:0x010b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0114  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        String str;
        int i2;
        boolean z;
        int iF;
        String str2;
        String str3;
        ButtonType buttonType;
        in.swiggy.android.dodineoutwidgets.databinding.b bVar;
        String str4;
        int i3;
        ObservableField observableField;
        ObservableField observableField2;
        MutableLiveData mutableLiveData;
        ObservableInt observableInt;
        ObservableField observableField3;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.doutils.viewmodels.a aVar = this.A;
        if ((1023 & j2) != 0) {
            if ((j2 & 769) != 0) {
                ObservableField observableField4 = aVar != null ? aVar.s : null;
                R(0, observableField4);
                iF = z.F(observableField4 != null ? (Integer) observableField4.e() : null);
            } else {
                iF = 0;
            }
            if ((j2 & 770) == 0) {
                str4 = null;
            } else {
                ObservableField observableField5 = aVar != null ? aVar.q : null;
                R(1, observableField5);
                if (observableField5 != null) {
                    str4 = (String) observableField5.e();
                } else {
                    str4 = null;
                }
            }
            if ((j2 & 772) != 0) {
                ObservableBoolean observableBoolean = aVar != null ? aVar.p : null;
                j3 = 896;
                R(2, observableBoolean);
                z = observableBoolean != null ? observableBoolean.b : false;
                if ((j2 & 776) == 0) {
                    str2 = null;
                } else {
                    if (aVar != null) {
                        observableField3 = aVar.f47375j;
                    } else {
                        observableField3 = null;
                    }
                    R(3, observableField3);
                    if (observableField3 != null) {
                        str2 = (String) observableField3.e();
                    } else {
                        str2 = null;
                    }
                }
                if ((j2 & 784) != 0) {
                    j4 = 768;
                    if (aVar != null) {
                        observableInt = aVar.o;
                    } else {
                        observableInt = null;
                    }
                    R(4, observableInt);
                    i3 = observableInt != null ? observableInt.b : 0;
                    if ((j2 & 800) != 0) {
                        if (aVar != null) {
                            mutableLiveData = aVar.f47370e;
                        } else {
                            mutableLiveData = null;
                        }
                        j5 = 832;
                        O(5, mutableLiveData);
                        if (mutableLiveData != null) {
                        }
                    } else {
                        j5 = 832;
                    }
                    if ((j2 & j5) == 0) {
                        buttonType = null;
                    } else {
                        if (aVar != null) {
                            observableField2 = aVar.r;
                        } else {
                            observableField2 = null;
                        }
                        R(6, observableField2);
                        if (observableField2 != null) {
                            buttonType = (ButtonType) observableField2.e();
                        } else {
                            buttonType = null;
                        }
                    }
                    if ((j2 & j4) != 0 || aVar == null) {
                        bVar = null;
                    } else {
                        bVar = this.B;
                        if (bVar == null) {
                            bVar = new in.swiggy.android.dodineoutwidgets.databinding.b(3);
                            this.B = bVar;
                        }
                        bVar.b = aVar;
                    }
                    if ((j2 & j3) == 0) {
                        str3 = str4;
                        i2 = i3;
                        str = null;
                    } else {
                        if (aVar != null) {
                            observableField = aVar.f47377l;
                        } else {
                            observableField = null;
                        }
                        R(7, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                            str3 = str4;
                            i2 = i3;
                        } else {
                            str3 = str4;
                            i2 = i3;
                            str = null;
                        }
                    }
                } else {
                    j4 = 768;
                }
                if ((j2 & 800) != 0) {
                    if (aVar != null) {
                        mutableLiveData = aVar.f47370e;
                    } else {
                        mutableLiveData = null;
                    }
                    j5 = 832;
                    O(5, mutableLiveData);
                    if (mutableLiveData != null) {
                    }
                } else {
                    j5 = 832;
                }
                if ((j2 & j5) == 0) {
                    buttonType = null;
                } else {
                    if (aVar != null) {
                        observableField2 = aVar.r;
                    } else {
                        observableField2 = null;
                    }
                    R(6, observableField2);
                    if (observableField2 != null) {
                        buttonType = (ButtonType) observableField2.e();
                    } else {
                        buttonType = null;
                    }
                }
                if ((j2 & j4) != 0) {
                    bVar = null;
                } else {
                    bVar = null;
                }
                if ((j2 & j3) == 0) {
                    str3 = str4;
                    i2 = i3;
                    str = null;
                } else {
                    if (aVar != null) {
                        observableField = aVar.f47377l;
                    } else {
                        observableField = null;
                    }
                    R(7, observableField);
                    if (observableField != null) {
                        str = (String) observableField.e();
                        str3 = str4;
                        i2 = i3;
                    } else {
                        str3 = str4;
                        i2 = i3;
                        str = null;
                    }
                }
            } else {
                j3 = 896;
            }
            if ((j2 & 776) == 0) {
                str2 = null;
            } else {
                if (aVar != null) {
                    observableField3 = aVar.f47375j;
                } else {
                    observableField3 = null;
                }
                R(3, observableField3);
                if (observableField3 != null) {
                    str2 = (String) observableField3.e();
                } else {
                    str2 = null;
                }
            }
            if ((j2 & 784) != 0) {
                j4 = 768;
                if (aVar != null) {
                    observableInt = aVar.o;
                } else {
                    observableInt = null;
                }
                R(4, observableInt);
                if (observableInt != null) {
                }
                if ((j2 & 800) != 0) {
                    if (aVar != null) {
                        mutableLiveData = aVar.f47370e;
                    } else {
                        mutableLiveData = null;
                    }
                    j5 = 832;
                    O(5, mutableLiveData);
                    if (mutableLiveData != null) {
                    }
                } else {
                    j5 = 832;
                }
                if ((j2 & j5) == 0) {
                    buttonType = null;
                } else {
                    if (aVar != null) {
                        observableField2 = aVar.r;
                    } else {
                        observableField2 = null;
                    }
                    R(6, observableField2);
                    if (observableField2 != null) {
                        buttonType = (ButtonType) observableField2.e();
                    } else {
                        buttonType = null;
                    }
                }
                if ((j2 & j4) != 0) {
                    bVar = null;
                } else {
                    bVar = null;
                }
                if ((j2 & j3) == 0) {
                    str3 = str4;
                    i2 = i3;
                    str = null;
                } else {
                    if (aVar != null) {
                        observableField = aVar.f47377l;
                    } else {
                        observableField = null;
                    }
                    R(7, observableField);
                    if (observableField != null) {
                        str = (String) observableField.e();
                        str3 = str4;
                        i2 = i3;
                    } else {
                        str3 = str4;
                        i2 = i3;
                        str = null;
                    }
                }
            } else {
                j4 = 768;
            }
            if ((j2 & 800) != 0) {
                if (aVar != null) {
                    mutableLiveData = aVar.f47370e;
                } else {
                    mutableLiveData = null;
                }
                j5 = 832;
                O(5, mutableLiveData);
                if (mutableLiveData != null) {
                }
            } else {
                j5 = 832;
            }
            if ((j2 & j5) == 0) {
                buttonType = null;
            } else {
                if (aVar != null) {
                    observableField2 = aVar.r;
                } else {
                    observableField2 = null;
                }
                R(6, observableField2);
                if (observableField2 != null) {
                    buttonType = (ButtonType) observableField2.e();
                } else {
                    buttonType = null;
                }
            }
            if ((j2 & j4) != 0) {
                bVar = null;
            } else {
                bVar = null;
            }
            if ((j2 & j3) == 0) {
                str3 = str4;
                i2 = i3;
                str = null;
            } else {
                if (aVar != null) {
                    observableField = aVar.f47377l;
                } else {
                    observableField = null;
                }
                R(7, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                    str3 = str4;
                    i2 = i3;
                } else {
                    str3 = str4;
                    i2 = i3;
                    str = null;
                }
            }
        } else {
            j3 = 896;
            j4 = 768;
            j5 = 832;
            str = null;
            i2 = 0;
            z = false;
            iF = 0;
            str2 = null;
            str3 = null;
            buttonType = null;
            bVar = null;
        }
        if ((j2 & 784) != 0) {
            com.facebook.appevents.c.w0(this.w, i2);
        }
        if ((j2 & j3) != 0) {
            com.bumptech.glide.d.y0(this.x, str);
        }
        if ((j2 & 776) != 0) {
            com.bumptech.glide.d.y0(this.y, str2);
        }
        if ((j2 & j4) != 0) {
            com.facebook.appevents.c.o0(this.z, bVar);
        }
        if ((j2 & 770) != 0) {
            com.bumptech.glide.d.y0(this.z, str3);
        }
        if ((j2 & 769) != 0) {
            m.Y(this.z, iF);
        }
        if ((j2 & 772) != 0) {
            com.facebook.appevents.c.z0(this.z, z);
        }
        if ((512 & j2) != 0) {
            this.z.setButtonSize(NormalButtonSize.Medium);
            this.z.setButtonType(ButtonType.Tertiary);
        }
        if ((j2 & j5) != 0) {
            NormalButton normalButton = this.z;
            if (buttonType == null || normalButton == null) {
                return;
            }
            normalButton.setButtonType(buttonType);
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
            this.C = 512L;
        }
        C();
    }
}
