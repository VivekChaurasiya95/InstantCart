package in.swiggy.android.mndutils.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.g;
import androidx.databinding.z;
import androidx.lifecycle.MutableLiveData;
import com.bumptech.glide.d;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.button.NormalButtonSize;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.network.interceptors.v;
import kotlin.jvm.internal.m;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends z {
    public final NormalButton A;
    public in.swiggy.android.doutils.viewmodels.a B;
    public Boolean C;
    public in.swiggy.android.dodineoutwidgets.databinding.b D;
    public long E;
    public final AppCompatImageView w;
    public final ConstraintLayout x;
    public final DlsTextView y;
    public final DlsTextView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar, View view) {
        super(13, view, gVar);
        Object[] objArrX = z.x(gVar, view, 5, null, null);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        NormalButton normalButton = (NormalButton) objArrX[4];
        this.w = appCompatImageView;
        this.x = constraintLayout;
        this.y = dlsTextView;
        this.z = dlsTextView2;
        this.A = normalButton;
        this.E = -1L;
        appCompatImageView.setTag(null);
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        normalButton.setTag(null);
        K(view);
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
                    this.E |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 4096;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            a0((in.swiggy.android.doutils.viewmodels.a) obj);
            return true;
        }
        if (96 != i2) {
            return false;
        }
        Z((Boolean) obj);
        return true;
    }

    public final void Z(Boolean bool) {
        this.C = bool;
        synchronized (this) {
            this.E |= 16384;
        }
        c(96);
        C();
    }

    public final void a0(in.swiggy.android.doutils.viewmodels.a aVar) {
        this.B = aVar;
        synchronized (this) {
            this.E |= 8192;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0148  */
    /* JADX WARN: Code duplicated, block: B:101:0x014b  */
    /* JADX WARN: Code duplicated, block: B:104:0x0151  */
    /* JADX WARN: Code duplicated, block: B:105:0x0154  */
    /* JADX WARN: Code duplicated, block: B:108:0x015b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x015d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0160  */
    /* JADX WARN: Code duplicated, block: B:113:0x0168  */
    /* JADX WARN: Code duplicated, block: B:114:0x016f  */
    /* JADX WARN: Code duplicated, block: B:117:0x0176 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x0178  */
    /* JADX WARN: Code duplicated, block: B:120:0x017d  */
    /* JADX WARN: Code duplicated, block: B:123:0x0186  */
    /* JADX WARN: Code duplicated, block: B:124:0x0189  */
    /* JADX WARN: Code duplicated, block: B:128:0x0192 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x0194  */
    /* JADX WARN: Code duplicated, block: B:130:0x0197  */
    /* JADX WARN: Code duplicated, block: B:133:0x019f  */
    /* JADX WARN: Code duplicated, block: B:134:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:137:0x01a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:139:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:142:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:143:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:166:0x021d A[PHI: r48
  0x021d: PHI (r48v3 long) = (r48v2 long), (r48v5 long) binds: [B:156:0x0203, B:163:0x0217] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x0052  */
    /* JADX WARN: Code duplicated, block: B:36:0x008b  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:74:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:75:0x0101  */
    /* JADX WARN: Code duplicated, block: B:77:0x0107  */
    /* JADX WARN: Code duplicated, block: B:80:0x010e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:85:0x011e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0125 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0127  */
    /* JADX WARN: Code duplicated, block: B:91:0x012d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0135  */
    /* JADX WARN: Code duplicated, block: B:95:0x013c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0146 A[DONT_INVERT] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        int i2;
        int i3;
        int i4;
        String str;
        TextColor textColor;
        TextColor textColor2;
        int iF;
        String str2;
        String str3;
        ButtonType buttonType;
        int iF2;
        in.swiggy.android.dodineoutwidgets.databinding.b bVar;
        boolean z;
        boolean z2;
        int i5;
        int i6;
        String str4;
        ButtonType buttonType2;
        String str5;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        ObservableInt observableInt3;
        ObservableField observableField;
        ObservableBoolean observableBoolean;
        ObservableField observableField2;
        ObservableField observableField3;
        Integer num;
        ObservableField observableField4;
        MutableLiveData mutableLiveData;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        in.swiggy.android.doutils.viewmodels.a aVar = this.B;
        Boolean bool = this.C;
        if ((49151 & j2) != 0) {
            if ((j2 & 40961) == 0) {
                textColor2 = null;
            } else {
                ObservableField observableField5 = aVar != null ? aVar.f47378m : null;
                R(0, observableField5);
                if (observableField5 != null) {
                    textColor2 = (TextColor) observableField5.e();
                } else {
                    textColor2 = null;
                }
            }
            if ((j2 & 40962) != 0) {
                ObservableField observableField6 = aVar != null ? aVar.s : null;
                R(1, observableField6);
                iF = z.F(observableField6 != null ? (Integer) observableField6.e() : null);
            } else {
                iF = 0;
            }
            if ((j2 & 40964) == 0) {
                textColor = null;
            } else {
                ObservableField observableField7 = aVar != null ? aVar.f47376k : null;
                R(2, observableField7);
                if (observableField7 != null) {
                    textColor = (TextColor) observableField7.e();
                } else {
                    textColor = null;
                }
            }
            if ((j2 & 40968) != 0) {
                ObservableField observableField8 = aVar != null ? aVar.q : null;
                j4 = 43008;
                R(3, observableField8);
                str4 = observableField8 != null ? (String) observableField8.e() : null;
                if ((40976 & j2) != 0) {
                    if (aVar != null) {
                        mutableLiveData = aVar.f47370e;
                    } else {
                        mutableLiveData = null;
                    }
                    O(4, mutableLiveData);
                    if (mutableLiveData != null) {
                    }
                }
                if ((j2 & 40992) != 0) {
                    if (aVar != null) {
                        observableField4 = aVar.r;
                    } else {
                        observableField4 = null;
                    }
                    j5 = 41984;
                    R(5, observableField4);
                    buttonType2 = observableField4 != null ? (ButtonType) observableField4.e() : null;
                    if ((j2 & 41024) != 0) {
                        if (aVar != null) {
                            observableField3 = aVar.f47374i;
                        } else {
                            observableField3 = null;
                        }
                        R(6, observableField3);
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        } else {
                            num = null;
                        }
                        iF2 = z.F(num);
                    } else {
                        iF2 = 0;
                    }
                    if ((j2 & 40960) != 0 || aVar == null) {
                        bVar = null;
                    } else {
                        bVar = this.D;
                        if (bVar == null) {
                            bVar = new in.swiggy.android.dodineoutwidgets.databinding.b(4);
                            this.D = bVar;
                        }
                        bVar.b = aVar;
                    }
                    if ((j2 & 41088) != 0) {
                        if (aVar != null) {
                            observableField2 = aVar.f47377l;
                        } else {
                            observableField2 = null;
                        }
                        j6 = 41472;
                        R(7, observableField2);
                        str5 = observableField2 != null ? (String) observableField2.e() : null;
                        if ((j2 & 41216) == 0) {
                            z = false;
                        } else {
                            if (aVar != null) {
                                observableBoolean = aVar.p;
                            } else {
                                observableBoolean = null;
                            }
                            R(8, observableBoolean);
                            if (observableBoolean != null) {
                                z = observableBoolean.b;
                            } else {
                                z = false;
                            }
                        }
                        if ((j2 & j6) == 0) {
                            str = null;
                        } else {
                            if (aVar != null) {
                                observableField = aVar.f47375j;
                            } else {
                                observableField = null;
                            }
                            R(9, observableField);
                            if (observableField != null) {
                                str = (String) observableField.e();
                            } else {
                                str = null;
                            }
                        }
                        if ((j2 & j5) != 0) {
                            if (aVar != null) {
                                observableInt3 = aVar.o;
                            } else {
                                observableInt3 = null;
                            }
                            j3 = j2;
                            R(10, observableInt3);
                            i3 = observableInt3 != null ? observableInt3.b : 0;
                            if ((j3 & j4) == 0) {
                                i4 = 0;
                            } else {
                                if (aVar != null) {
                                    observableInt2 = aVar.n;
                                } else {
                                    observableInt2 = null;
                                }
                                R(11, observableInt2);
                                if (observableInt2 != null) {
                                    i4 = observableInt2.b;
                                } else {
                                    i4 = 0;
                                }
                            }
                            if ((j3 & 45056) == 0) {
                                ButtonType buttonType3 = buttonType2;
                                str3 = str4;
                                str2 = str5;
                                buttonType = buttonType3;
                                i2 = 0;
                            } else {
                                if (aVar != null) {
                                    observableInt = aVar.f47373h;
                                } else {
                                    observableInt = null;
                                }
                                R(12, observableInt);
                                if (observableInt != null) {
                                    i2 = observableInt.b;
                                    ButtonType buttonType4 = buttonType2;
                                    str3 = str4;
                                    str2 = str5;
                                    buttonType = buttonType4;
                                } else {
                                    ButtonType buttonType5 = buttonType2;
                                    str3 = str4;
                                    str2 = str5;
                                    buttonType = buttonType5;
                                    i2 = 0;
                                }
                            }
                        } else {
                            j3 = j2;
                        }
                        if ((j3 & j4) == 0) {
                            i4 = 0;
                        } else {
                            if (aVar != null) {
                                observableInt2 = aVar.n;
                            } else {
                                observableInt2 = null;
                            }
                            R(11, observableInt2);
                            if (observableInt2 != null) {
                                i4 = observableInt2.b;
                            } else {
                                i4 = 0;
                            }
                        }
                        if ((j3 & 45056) == 0) {
                            ButtonType buttonType6 = buttonType2;
                            str3 = str4;
                            str2 = str5;
                            buttonType = buttonType6;
                            i2 = 0;
                        } else {
                            if (aVar != null) {
                                observableInt = aVar.f47373h;
                            } else {
                                observableInt = null;
                            }
                            R(12, observableInt);
                            if (observableInt != null) {
                                i2 = observableInt.b;
                                ButtonType buttonType7 = buttonType2;
                                str3 = str4;
                                str2 = str5;
                                buttonType = buttonType7;
                            } else {
                                ButtonType buttonType8 = buttonType2;
                                str3 = str4;
                                str2 = str5;
                                buttonType = buttonType8;
                                i2 = 0;
                            }
                        }
                    } else {
                        j6 = 41472;
                    }
                    if ((j2 & 41216) == 0) {
                        z = false;
                    } else {
                        if (aVar != null) {
                            observableBoolean = aVar.p;
                        } else {
                            observableBoolean = null;
                        }
                        R(8, observableBoolean);
                        if (observableBoolean != null) {
                            z = observableBoolean.b;
                        } else {
                            z = false;
                        }
                    }
                    if ((j2 & j6) == 0) {
                        str = null;
                    } else {
                        if (aVar != null) {
                            observableField = aVar.f47375j;
                        } else {
                            observableField = null;
                        }
                        R(9, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                        } else {
                            str = null;
                        }
                    }
                    if ((j2 & j5) != 0) {
                        if (aVar != null) {
                            observableInt3 = aVar.o;
                        } else {
                            observableInt3 = null;
                        }
                        j3 = j2;
                        R(10, observableInt3);
                        if (observableInt3 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            i4 = 0;
                        } else {
                            if (aVar != null) {
                                observableInt2 = aVar.n;
                            } else {
                                observableInt2 = null;
                            }
                            R(11, observableInt2);
                            if (observableInt2 != null) {
                                i4 = observableInt2.b;
                            } else {
                                i4 = 0;
                            }
                        }
                        if ((j3 & 45056) == 0) {
                            ButtonType buttonType9 = buttonType2;
                            str3 = str4;
                            str2 = str5;
                            buttonType = buttonType9;
                            i2 = 0;
                        } else {
                            if (aVar != null) {
                                observableInt = aVar.f47373h;
                            } else {
                                observableInt = null;
                            }
                            R(12, observableInt);
                            if (observableInt != null) {
                                i2 = observableInt.b;
                                ButtonType buttonType10 = buttonType2;
                                str3 = str4;
                                str2 = str5;
                                buttonType = buttonType10;
                            } else {
                                ButtonType buttonType11 = buttonType2;
                                str3 = str4;
                                str2 = str5;
                                buttonType = buttonType11;
                                i2 = 0;
                            }
                        }
                    } else {
                        j3 = j2;
                    }
                    if ((j3 & j4) == 0) {
                        i4 = 0;
                    } else {
                        if (aVar != null) {
                            observableInt2 = aVar.n;
                        } else {
                            observableInt2 = null;
                        }
                        R(11, observableInt2);
                        if (observableInt2 != null) {
                            i4 = observableInt2.b;
                        } else {
                            i4 = 0;
                        }
                    }
                    if ((j3 & 45056) == 0) {
                        ButtonType buttonType12 = buttonType2;
                        str3 = str4;
                        str2 = str5;
                        buttonType = buttonType12;
                        i2 = 0;
                    } else {
                        if (aVar != null) {
                            observableInt = aVar.f47373h;
                        } else {
                            observableInt = null;
                        }
                        R(12, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            ButtonType buttonType13 = buttonType2;
                            str3 = str4;
                            str2 = str5;
                            buttonType = buttonType13;
                        } else {
                            ButtonType buttonType14 = buttonType2;
                            str3 = str4;
                            str2 = str5;
                            buttonType = buttonType14;
                            i2 = 0;
                        }
                    }
                } else {
                    j5 = 41984;
                }
                if ((j2 & 41024) != 0) {
                    if (aVar != null) {
                        observableField3 = aVar.f47374i;
                    } else {
                        observableField3 = null;
                    }
                    R(6, observableField3);
                    if (observableField3 != null) {
                        num = (Integer) observableField3.e();
                    } else {
                        num = null;
                    }
                    iF2 = z.F(num);
                } else {
                    iF2 = 0;
                }
                if ((j2 & 40960) != 0) {
                    bVar = null;
                } else {
                    bVar = null;
                }
                if ((j2 & 41088) != 0) {
                    if (aVar != null) {
                        observableField2 = aVar.f47377l;
                    } else {
                        observableField2 = null;
                    }
                    j6 = 41472;
                    R(7, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j2 & 41216) == 0) {
                        z = false;
                    } else {
                        if (aVar != null) {
                            observableBoolean = aVar.p;
                        } else {
                            observableBoolean = null;
                        }
                        R(8, observableBoolean);
                        if (observableBoolean != null) {
                            z = observableBoolean.b;
                        } else {
                            z = false;
                        }
                    }
                    if ((j2 & j6) == 0) {
                        str = null;
                    } else {
                        if (aVar != null) {
                            observableField = aVar.f47375j;
                        } else {
                            observableField = null;
                        }
                        R(9, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                        } else {
                            str = null;
                        }
                    }
                    if ((j2 & j5) != 0) {
                        if (aVar != null) {
                            observableInt3 = aVar.o;
                        } else {
                            observableInt3 = null;
                        }
                        j3 = j2;
                        R(10, observableInt3);
                        if (observableInt3 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            i4 = 0;
                        } else {
                            if (aVar != null) {
                                observableInt2 = aVar.n;
                            } else {
                                observableInt2 = null;
                            }
                            R(11, observableInt2);
                            if (observableInt2 != null) {
                                i4 = observableInt2.b;
                            } else {
                                i4 = 0;
                            }
                        }
                        if ((j3 & 45056) == 0) {
                            ButtonType buttonType15 = buttonType2;
                            str3 = str4;
                            str2 = str5;
                            buttonType = buttonType15;
                            i2 = 0;
                        } else {
                            if (aVar != null) {
                                observableInt = aVar.f47373h;
                            } else {
                                observableInt = null;
                            }
                            R(12, observableInt);
                            if (observableInt != null) {
                                i2 = observableInt.b;
                                ButtonType buttonType16 = buttonType2;
                                str3 = str4;
                                str2 = str5;
                                buttonType = buttonType16;
                            } else {
                                ButtonType buttonType17 = buttonType2;
                                str3 = str4;
                                str2 = str5;
                                buttonType = buttonType17;
                                i2 = 0;
                            }
                        }
                    } else {
                        j3 = j2;
                    }
                    if ((j3 & j4) == 0) {
                        i4 = 0;
                    } else {
                        if (aVar != null) {
                            observableInt2 = aVar.n;
                        } else {
                            observableInt2 = null;
                        }
                        R(11, observableInt2);
                        if (observableInt2 != null) {
                            i4 = observableInt2.b;
                        } else {
                            i4 = 0;
                        }
                    }
                    if ((j3 & 45056) == 0) {
                        ButtonType buttonType18 = buttonType2;
                        str3 = str4;
                        str2 = str5;
                        buttonType = buttonType18;
                        i2 = 0;
                    } else {
                        if (aVar != null) {
                            observableInt = aVar.f47373h;
                        } else {
                            observableInt = null;
                        }
                        R(12, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            ButtonType buttonType19 = buttonType2;
                            str3 = str4;
                            str2 = str5;
                            buttonType = buttonType19;
                        } else {
                            ButtonType buttonType110 = buttonType2;
                            str3 = str4;
                            str2 = str5;
                            buttonType = buttonType110;
                            i2 = 0;
                        }
                    }
                } else {
                    j6 = 41472;
                }
                if ((j2 & 41216) == 0) {
                    z = false;
                } else {
                    if (aVar != null) {
                        observableBoolean = aVar.p;
                    } else {
                        observableBoolean = null;
                    }
                    R(8, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                }
                if ((j2 & j6) == 0) {
                    str = null;
                } else {
                    if (aVar != null) {
                        observableField = aVar.f47375j;
                    } else {
                        observableField = null;
                    }
                    R(9, observableField);
                    if (observableField != null) {
                        str = (String) observableField.e();
                    } else {
                        str = null;
                    }
                }
                if ((j2 & j5) != 0) {
                    if (aVar != null) {
                        observableInt3 = aVar.o;
                    } else {
                        observableInt3 = null;
                    }
                    j3 = j2;
                    R(10, observableInt3);
                    if (observableInt3 != null) {
                    }
                    if ((j3 & j4) == 0) {
                        i4 = 0;
                    } else {
                        if (aVar != null) {
                            observableInt2 = aVar.n;
                        } else {
                            observableInt2 = null;
                        }
                        R(11, observableInt2);
                        if (observableInt2 != null) {
                            i4 = observableInt2.b;
                        } else {
                            i4 = 0;
                        }
                    }
                    if ((j3 & 45056) == 0) {
                        ButtonType buttonType111 = buttonType2;
                        str3 = str4;
                        str2 = str5;
                        buttonType = buttonType111;
                        i2 = 0;
                    } else {
                        if (aVar != null) {
                            observableInt = aVar.f47373h;
                        } else {
                            observableInt = null;
                        }
                        R(12, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            ButtonType buttonType112 = buttonType2;
                            str3 = str4;
                            str2 = str5;
                            buttonType = buttonType112;
                        } else {
                            ButtonType buttonType113 = buttonType2;
                            str3 = str4;
                            str2 = str5;
                            buttonType = buttonType113;
                            i2 = 0;
                        }
                    }
                } else {
                    j3 = j2;
                }
                if ((j3 & j4) == 0) {
                    i4 = 0;
                } else {
                    if (aVar != null) {
                        observableInt2 = aVar.n;
                    } else {
                        observableInt2 = null;
                    }
                    R(11, observableInt2);
                    if (observableInt2 != null) {
                        i4 = observableInt2.b;
                    } else {
                        i4 = 0;
                    }
                }
                if ((j3 & 45056) == 0) {
                    ButtonType buttonType114 = buttonType2;
                    str3 = str4;
                    str2 = str5;
                    buttonType = buttonType114;
                    i2 = 0;
                } else {
                    if (aVar != null) {
                        observableInt = aVar.f47373h;
                    } else {
                        observableInt = null;
                    }
                    R(12, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        ButtonType buttonType115 = buttonType2;
                        str3 = str4;
                        str2 = str5;
                        buttonType = buttonType115;
                    } else {
                        ButtonType buttonType116 = buttonType2;
                        str3 = str4;
                        str2 = str5;
                        buttonType = buttonType116;
                        i2 = 0;
                    }
                }
            } else {
                j4 = 43008;
            }
            if ((40976 & j2) != 0) {
                if (aVar != null) {
                    mutableLiveData = aVar.f47370e;
                } else {
                    mutableLiveData = null;
                }
                O(4, mutableLiveData);
                if (mutableLiveData != null) {
                }
            }
            if ((j2 & 40992) != 0) {
                if (aVar != null) {
                    observableField4 = aVar.r;
                } else {
                    observableField4 = null;
                }
                j5 = 41984;
                R(5, observableField4);
                if (observableField4 != null) {
                }
                if ((j2 & 41024) != 0) {
                    if (aVar != null) {
                        observableField3 = aVar.f47374i;
                    } else {
                        observableField3 = null;
                    }
                    R(6, observableField3);
                    if (observableField3 != null) {
                        num = (Integer) observableField3.e();
                    } else {
                        num = null;
                    }
                    iF2 = z.F(num);
                } else {
                    iF2 = 0;
                }
                if ((j2 & 40960) != 0) {
                    bVar = null;
                } else {
                    bVar = null;
                }
                if ((j2 & 41088) != 0) {
                    if (aVar != null) {
                        observableField2 = aVar.f47377l;
                    } else {
                        observableField2 = null;
                    }
                    j6 = 41472;
                    R(7, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j2 & 41216) == 0) {
                        z = false;
                    } else {
                        if (aVar != null) {
                            observableBoolean = aVar.p;
                        } else {
                            observableBoolean = null;
                        }
                        R(8, observableBoolean);
                        if (observableBoolean != null) {
                            z = observableBoolean.b;
                        } else {
                            z = false;
                        }
                    }
                    if ((j2 & j6) == 0) {
                        str = null;
                    } else {
                        if (aVar != null) {
                            observableField = aVar.f47375j;
                        } else {
                            observableField = null;
                        }
                        R(9, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                        } else {
                            str = null;
                        }
                    }
                    if ((j2 & j5) != 0) {
                        if (aVar != null) {
                            observableInt3 = aVar.o;
                        } else {
                            observableInt3 = null;
                        }
                        j3 = j2;
                        R(10, observableInt3);
                        if (observableInt3 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            i4 = 0;
                        } else {
                            if (aVar != null) {
                                observableInt2 = aVar.n;
                            } else {
                                observableInt2 = null;
                            }
                            R(11, observableInt2);
                            if (observableInt2 != null) {
                                i4 = observableInt2.b;
                            } else {
                                i4 = 0;
                            }
                        }
                        if ((j3 & 45056) == 0) {
                            ButtonType buttonType117 = buttonType2;
                            str3 = str4;
                            str2 = str5;
                            buttonType = buttonType117;
                            i2 = 0;
                        } else {
                            if (aVar != null) {
                                observableInt = aVar.f47373h;
                            } else {
                                observableInt = null;
                            }
                            R(12, observableInt);
                            if (observableInt != null) {
                                i2 = observableInt.b;
                                ButtonType buttonType118 = buttonType2;
                                str3 = str4;
                                str2 = str5;
                                buttonType = buttonType118;
                            } else {
                                ButtonType buttonType119 = buttonType2;
                                str3 = str4;
                                str2 = str5;
                                buttonType = buttonType119;
                                i2 = 0;
                            }
                        }
                    } else {
                        j3 = j2;
                    }
                    if ((j3 & j4) == 0) {
                        i4 = 0;
                    } else {
                        if (aVar != null) {
                            observableInt2 = aVar.n;
                        } else {
                            observableInt2 = null;
                        }
                        R(11, observableInt2);
                        if (observableInt2 != null) {
                            i4 = observableInt2.b;
                        } else {
                            i4 = 0;
                        }
                    }
                    if ((j3 & 45056) == 0) {
                        ButtonType buttonType1110 = buttonType2;
                        str3 = str4;
                        str2 = str5;
                        buttonType = buttonType1110;
                        i2 = 0;
                    } else {
                        if (aVar != null) {
                            observableInt = aVar.f47373h;
                        } else {
                            observableInt = null;
                        }
                        R(12, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            ButtonType buttonType1111 = buttonType2;
                            str3 = str4;
                            str2 = str5;
                            buttonType = buttonType1111;
                        } else {
                            ButtonType buttonType1112 = buttonType2;
                            str3 = str4;
                            str2 = str5;
                            buttonType = buttonType1112;
                            i2 = 0;
                        }
                    }
                } else {
                    j6 = 41472;
                }
                if ((j2 & 41216) == 0) {
                    z = false;
                } else {
                    if (aVar != null) {
                        observableBoolean = aVar.p;
                    } else {
                        observableBoolean = null;
                    }
                    R(8, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                }
                if ((j2 & j6) == 0) {
                    str = null;
                } else {
                    if (aVar != null) {
                        observableField = aVar.f47375j;
                    } else {
                        observableField = null;
                    }
                    R(9, observableField);
                    if (observableField != null) {
                        str = (String) observableField.e();
                    } else {
                        str = null;
                    }
                }
                if ((j2 & j5) != 0) {
                    if (aVar != null) {
                        observableInt3 = aVar.o;
                    } else {
                        observableInt3 = null;
                    }
                    j3 = j2;
                    R(10, observableInt3);
                    if (observableInt3 != null) {
                    }
                    if ((j3 & j4) == 0) {
                        i4 = 0;
                    } else {
                        if (aVar != null) {
                            observableInt2 = aVar.n;
                        } else {
                            observableInt2 = null;
                        }
                        R(11, observableInt2);
                        if (observableInt2 != null) {
                            i4 = observableInt2.b;
                        } else {
                            i4 = 0;
                        }
                    }
                    if ((j3 & 45056) == 0) {
                        ButtonType buttonType1113 = buttonType2;
                        str3 = str4;
                        str2 = str5;
                        buttonType = buttonType1113;
                        i2 = 0;
                    } else {
                        if (aVar != null) {
                            observableInt = aVar.f47373h;
                        } else {
                            observableInt = null;
                        }
                        R(12, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            ButtonType buttonType1114 = buttonType2;
                            str3 = str4;
                            str2 = str5;
                            buttonType = buttonType1114;
                        } else {
                            ButtonType buttonType1115 = buttonType2;
                            str3 = str4;
                            str2 = str5;
                            buttonType = buttonType1115;
                            i2 = 0;
                        }
                    }
                } else {
                    j3 = j2;
                }
                if ((j3 & j4) == 0) {
                    i4 = 0;
                } else {
                    if (aVar != null) {
                        observableInt2 = aVar.n;
                    } else {
                        observableInt2 = null;
                    }
                    R(11, observableInt2);
                    if (observableInt2 != null) {
                        i4 = observableInt2.b;
                    } else {
                        i4 = 0;
                    }
                }
                if ((j3 & 45056) == 0) {
                    ButtonType buttonType1116 = buttonType2;
                    str3 = str4;
                    str2 = str5;
                    buttonType = buttonType1116;
                    i2 = 0;
                } else {
                    if (aVar != null) {
                        observableInt = aVar.f47373h;
                    } else {
                        observableInt = null;
                    }
                    R(12, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        ButtonType buttonType1117 = buttonType2;
                        str3 = str4;
                        str2 = str5;
                        buttonType = buttonType1117;
                    } else {
                        ButtonType buttonType1118 = buttonType2;
                        str3 = str4;
                        str2 = str5;
                        buttonType = buttonType1118;
                        i2 = 0;
                    }
                }
            } else {
                j5 = 41984;
            }
            if ((j2 & 41024) != 0) {
                if (aVar != null) {
                    observableField3 = aVar.f47374i;
                } else {
                    observableField3 = null;
                }
                R(6, observableField3);
                if (observableField3 != null) {
                    num = (Integer) observableField3.e();
                } else {
                    num = null;
                }
                iF2 = z.F(num);
            } else {
                iF2 = 0;
            }
            if ((j2 & 40960) != 0) {
                bVar = null;
            } else {
                bVar = null;
            }
            if ((j2 & 41088) != 0) {
                if (aVar != null) {
                    observableField2 = aVar.f47377l;
                } else {
                    observableField2 = null;
                }
                j6 = 41472;
                R(7, observableField2);
                if (observableField2 != null) {
                }
                if ((j2 & 41216) == 0) {
                    z = false;
                } else {
                    if (aVar != null) {
                        observableBoolean = aVar.p;
                    } else {
                        observableBoolean = null;
                    }
                    R(8, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                }
                if ((j2 & j6) == 0) {
                    str = null;
                } else {
                    if (aVar != null) {
                        observableField = aVar.f47375j;
                    } else {
                        observableField = null;
                    }
                    R(9, observableField);
                    if (observableField != null) {
                        str = (String) observableField.e();
                    } else {
                        str = null;
                    }
                }
                if ((j2 & j5) != 0) {
                    if (aVar != null) {
                        observableInt3 = aVar.o;
                    } else {
                        observableInt3 = null;
                    }
                    j3 = j2;
                    R(10, observableInt3);
                    if (observableInt3 != null) {
                    }
                    if ((j3 & j4) == 0) {
                        i4 = 0;
                    } else {
                        if (aVar != null) {
                            observableInt2 = aVar.n;
                        } else {
                            observableInt2 = null;
                        }
                        R(11, observableInt2);
                        if (observableInt2 != null) {
                            i4 = observableInt2.b;
                        } else {
                            i4 = 0;
                        }
                    }
                    if ((j3 & 45056) == 0) {
                        ButtonType buttonType1119 = buttonType2;
                        str3 = str4;
                        str2 = str5;
                        buttonType = buttonType1119;
                        i2 = 0;
                    } else {
                        if (aVar != null) {
                            observableInt = aVar.f47373h;
                        } else {
                            observableInt = null;
                        }
                        R(12, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            ButtonType buttonType11110 = buttonType2;
                            str3 = str4;
                            str2 = str5;
                            buttonType = buttonType11110;
                        } else {
                            ButtonType buttonType11111 = buttonType2;
                            str3 = str4;
                            str2 = str5;
                            buttonType = buttonType11111;
                            i2 = 0;
                        }
                    }
                } else {
                    j3 = j2;
                }
                if ((j3 & j4) == 0) {
                    i4 = 0;
                } else {
                    if (aVar != null) {
                        observableInt2 = aVar.n;
                    } else {
                        observableInt2 = null;
                    }
                    R(11, observableInt2);
                    if (observableInt2 != null) {
                        i4 = observableInt2.b;
                    } else {
                        i4 = 0;
                    }
                }
                if ((j3 & 45056) == 0) {
                    ButtonType buttonType11112 = buttonType2;
                    str3 = str4;
                    str2 = str5;
                    buttonType = buttonType11112;
                    i2 = 0;
                } else {
                    if (aVar != null) {
                        observableInt = aVar.f47373h;
                    } else {
                        observableInt = null;
                    }
                    R(12, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        ButtonType buttonType11113 = buttonType2;
                        str3 = str4;
                        str2 = str5;
                        buttonType = buttonType11113;
                    } else {
                        ButtonType buttonType11114 = buttonType2;
                        str3 = str4;
                        str2 = str5;
                        buttonType = buttonType11114;
                        i2 = 0;
                    }
                }
            } else {
                j6 = 41472;
            }
            if ((j2 & 41216) == 0) {
                z = false;
            } else {
                if (aVar != null) {
                    observableBoolean = aVar.p;
                } else {
                    observableBoolean = null;
                }
                R(8, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
            }
            if ((j2 & j6) == 0) {
                str = null;
            } else {
                if (aVar != null) {
                    observableField = aVar.f47375j;
                } else {
                    observableField = null;
                }
                R(9, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & j5) != 0) {
                if (aVar != null) {
                    observableInt3 = aVar.o;
                } else {
                    observableInt3 = null;
                }
                j3 = j2;
                R(10, observableInt3);
                if (observableInt3 != null) {
                }
                if ((j3 & j4) == 0) {
                    i4 = 0;
                } else {
                    if (aVar != null) {
                        observableInt2 = aVar.n;
                    } else {
                        observableInt2 = null;
                    }
                    R(11, observableInt2);
                    if (observableInt2 != null) {
                        i4 = observableInt2.b;
                    } else {
                        i4 = 0;
                    }
                }
                if ((j3 & 45056) == 0) {
                    ButtonType buttonType11115 = buttonType2;
                    str3 = str4;
                    str2 = str5;
                    buttonType = buttonType11115;
                    i2 = 0;
                } else {
                    if (aVar != null) {
                        observableInt = aVar.f47373h;
                    } else {
                        observableInt = null;
                    }
                    R(12, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        ButtonType buttonType11116 = buttonType2;
                        str3 = str4;
                        str2 = str5;
                        buttonType = buttonType11116;
                    } else {
                        ButtonType buttonType11117 = buttonType2;
                        str3 = str4;
                        str2 = str5;
                        buttonType = buttonType11117;
                        i2 = 0;
                    }
                }
            } else {
                j3 = j2;
            }
            if ((j3 & j4) == 0) {
                i4 = 0;
            } else {
                if (aVar != null) {
                    observableInt2 = aVar.n;
                } else {
                    observableInt2 = null;
                }
                R(11, observableInt2);
                if (observableInt2 != null) {
                    i4 = observableInt2.b;
                } else {
                    i4 = 0;
                }
            }
            if ((j3 & 45056) == 0) {
                ButtonType buttonType11118 = buttonType2;
                str3 = str4;
                str2 = str5;
                buttonType = buttonType11118;
                i2 = 0;
            } else {
                if (aVar != null) {
                    observableInt = aVar.f47373h;
                } else {
                    observableInt = null;
                }
                R(12, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                    ButtonType buttonType11119 = buttonType2;
                    str3 = str4;
                    str2 = str5;
                    buttonType = buttonType11119;
                } else {
                    ButtonType buttonType111110 = buttonType2;
                    str3 = str4;
                    str2 = str5;
                    buttonType = buttonType111110;
                    i2 = 0;
                }
            }
        } else {
            j3 = j2;
            j4 = 43008;
            j5 = 41984;
            j6 = 41472;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            str = null;
            textColor = null;
            textColor2 = null;
            iF = 0;
            str2 = null;
            str3 = null;
            buttonType = null;
            iF2 = 0;
            bVar = null;
            z = false;
        }
        long j7 = j3 & 49152;
        if (j7 != 0) {
            z2 = bool != null;
            if (j7 != 0) {
                j3 = z2 ? j3 | 524288 : j3 | 262144;
            }
        } else {
            z2 = false;
        }
        long j8 = j3 & 524288;
        if (j8 != 0) {
            boolean zG = z.G(bool);
            if (j8 != 0) {
                j3 |= zG ? 131072L : 65536L;
            }
            if (zG) {
                i5 = 0;
            } else {
                i5 = 8;
            }
        } else {
            i5 = 0;
        }
        long j9 = j3 & 49152;
        if (j9 != 0) {
            if (!z2) {
                i5 = 0;
            }
            i6 = i5;
        } else {
            i6 = 0;
        }
        if ((j3 & j5) != 0) {
            com.facebook.appevents.c.w0(this.w, i3);
        }
        if (j9 != 0) {
            m.d(this.x, i6);
        }
        if ((j3 & 41024) != 0) {
            com.facebook.appevents.c.k0(this.x, iF2);
        }
        if ((j3 & j4) != 0) {
            v.A(this.x, i4);
        }
        if ((j3 & 45056) != 0) {
            com.facebook.appevents.c.Y(this.x, i2);
        }
        if ((j3 & 41088) != 0) {
            d.y0(this.y, str2);
        }
        if ((j3 & 40961) != 0) {
            DlsTextView dlsTextView = this.y;
            if (textColor2 != null && dlsTextView != null) {
                dlsTextView.setTextColor(textColor2);
            }
        }
        if ((j3 & j6) != 0) {
            d.y0(this.z, str);
        }
        if ((j3 & 40964) != 0) {
            DlsTextView dlsTextView2 = this.z;
            if (textColor != null && dlsTextView2 != null) {
                dlsTextView2.setTextColor(textColor);
            }
        }
        if ((j3 & 40960) != 0) {
            com.facebook.appevents.c.o0(this.A, bVar);
        }
        if ((j3 & 40968) != 0) {
            d.y0(this.A, str3);
        }
        if ((j3 & 40962) != 0) {
            m.Y(this.A, iF);
        }
        if ((j3 & 41216) != 0) {
            com.facebook.appevents.c.z0(this.A, z);
        }
        if ((j3 & 32768) != 0) {
            this.A.setButtonSize(NormalButtonSize.Medium);
            this.A.setButtonType(ButtonType.Secondary);
        }
        if ((j3 & 40992) != 0) {
            NormalButton normalButton = this.A;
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
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.E = 32768L;
        }
        C();
    }
}
