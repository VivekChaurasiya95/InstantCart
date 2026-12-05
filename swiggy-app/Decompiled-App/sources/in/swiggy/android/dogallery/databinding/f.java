package in.swiggy.android.dogallery.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.button.NormalButtonSize;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.network.interceptors.v;
import kotlin.jvm.internal.m;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends z {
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
    public f(androidx.databinding.g gVar, View view) {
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

    /* JADX WARN: Code duplicated, block: B:100:0x0149  */
    /* JADX WARN: Code duplicated, block: B:101:0x014c  */
    /* JADX WARN: Code duplicated, block: B:104:0x0152  */
    /* JADX WARN: Code duplicated, block: B:105:0x0155  */
    /* JADX WARN: Code duplicated, block: B:108:0x015c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x015e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0161  */
    /* JADX WARN: Code duplicated, block: B:113:0x0169  */
    /* JADX WARN: Code duplicated, block: B:114:0x0170  */
    /* JADX WARN: Code duplicated, block: B:117:0x0177 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x0179  */
    /* JADX WARN: Code duplicated, block: B:120:0x017e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0187  */
    /* JADX WARN: Code duplicated, block: B:124:0x018a  */
    /* JADX WARN: Code duplicated, block: B:128:0x0193 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x0195  */
    /* JADX WARN: Code duplicated, block: B:130:0x0198  */
    /* JADX WARN: Code duplicated, block: B:133:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:134:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:137:0x01aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:139:0x01af  */
    /* JADX WARN: Code duplicated, block: B:142:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:143:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:166:0x021c A[PHI: r48
  0x021c: PHI (r48v3 long) = (r48v2 long), (r48v5 long) binds: [B:156:0x0202, B:163:0x0216] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x0052  */
    /* JADX WARN: Code duplicated, block: B:36:0x008b  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00da  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:75:0x0102  */
    /* JADX WARN: Code duplicated, block: B:77:0x0108  */
    /* JADX WARN: Code duplicated, block: B:85:0x011f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0126 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0128  */
    /* JADX WARN: Code duplicated, block: B:91:0x012e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0136  */
    /* JADX WARN: Code duplicated, block: B:95:0x013d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0147 A[DONT_INVERT] */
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
        TextColor textColor3;
        String str4;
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
                textColor3 = null;
            } else {
                ObservableField observableField7 = aVar != null ? aVar.f47376k : null;
                R(2, observableField7);
                if (observableField7 != null) {
                    textColor3 = (TextColor) observableField7.e();
                } else {
                    textColor3 = null;
                }
            }
            if ((j2 & 40968) != 0) {
                j4 = 43008;
                ObservableField observableField8 = aVar != null ? aVar.q : null;
                R(3, observableField8);
                str3 = observableField8 != null ? (String) observableField8.e() : null;
                if ((j2 & 40976) != 0) {
                    if (aVar != null) {
                        mutableLiveData = aVar.f47370e;
                    } else {
                        mutableLiveData = null;
                    }
                    j5 = 41984;
                    O(4, mutableLiveData);
                    if (mutableLiveData != null) {
                    }
                } else {
                    j5 = 41984;
                }
                if ((j2 & 40992) == 0) {
                    buttonType = null;
                } else {
                    if (aVar != null) {
                        observableField4 = aVar.r;
                    } else {
                        observableField4 = null;
                    }
                    R(5, observableField4);
                    if (observableField4 != null) {
                        buttonType = (ButtonType) observableField4.e();
                    } else {
                        buttonType = null;
                    }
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
                if ((j2 & 40960) != 0 || aVar == null) {
                    bVar = null;
                } else {
                    bVar = this.D;
                    if (bVar == null) {
                        bVar = new in.swiggy.android.dodineoutwidgets.databinding.b(2);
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
                    str4 = observableField2 != null ? (String) observableField2.e() : null;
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
                            TextColor textColor4 = textColor3;
                            str2 = str4;
                            textColor = textColor4;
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
                                TextColor textColor5 = textColor3;
                                str2 = str4;
                                textColor = textColor5;
                            } else {
                                TextColor textColor6 = textColor3;
                                str2 = str4;
                                textColor = textColor6;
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
                        TextColor textColor7 = textColor3;
                        str2 = str4;
                        textColor = textColor7;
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
                            TextColor textColor8 = textColor3;
                            str2 = str4;
                            textColor = textColor8;
                        } else {
                            TextColor textColor9 = textColor3;
                            str2 = str4;
                            textColor = textColor9;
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
                        TextColor textColor10 = textColor3;
                        str2 = str4;
                        textColor = textColor10;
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
                            TextColor textColor11 = textColor3;
                            str2 = str4;
                            textColor = textColor11;
                        } else {
                            TextColor textColor12 = textColor3;
                            str2 = str4;
                            textColor = textColor12;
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
                    TextColor textColor13 = textColor3;
                    str2 = str4;
                    textColor = textColor13;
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
                        TextColor textColor14 = textColor3;
                        str2 = str4;
                        textColor = textColor14;
                    } else {
                        TextColor textColor15 = textColor3;
                        str2 = str4;
                        textColor = textColor15;
                        i2 = 0;
                    }
                }
            } else {
                j4 = 43008;
            }
            if ((j2 & 40976) != 0) {
                if (aVar != null) {
                    mutableLiveData = aVar.f47370e;
                } else {
                    mutableLiveData = null;
                }
                j5 = 41984;
                O(4, mutableLiveData);
                if (mutableLiveData != null) {
                }
            } else {
                j5 = 41984;
            }
            if ((j2 & 40992) == 0) {
                buttonType = null;
            } else {
                if (aVar != null) {
                    observableField4 = aVar.r;
                } else {
                    observableField4 = null;
                }
                R(5, observableField4);
                if (observableField4 != null) {
                    buttonType = (ButtonType) observableField4.e();
                } else {
                    buttonType = null;
                }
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
                        TextColor textColor16 = textColor3;
                        str2 = str4;
                        textColor = textColor16;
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
                            TextColor textColor17 = textColor3;
                            str2 = str4;
                            textColor = textColor17;
                        } else {
                            TextColor textColor18 = textColor3;
                            str2 = str4;
                            textColor = textColor18;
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
                    TextColor textColor19 = textColor3;
                    str2 = str4;
                    textColor = textColor19;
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
                        TextColor textColor110 = textColor3;
                        str2 = str4;
                        textColor = textColor110;
                    } else {
                        TextColor textColor111 = textColor3;
                        str2 = str4;
                        textColor = textColor111;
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
                    TextColor textColor112 = textColor3;
                    str2 = str4;
                    textColor = textColor112;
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
                        TextColor textColor113 = textColor3;
                        str2 = str4;
                        textColor = textColor113;
                    } else {
                        TextColor textColor114 = textColor3;
                        str2 = str4;
                        textColor = textColor114;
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
                TextColor textColor115 = textColor3;
                str2 = str4;
                textColor = textColor115;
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
                    TextColor textColor116 = textColor3;
                    str2 = str4;
                    textColor = textColor116;
                } else {
                    TextColor textColor117 = textColor3;
                    str2 = str4;
                    textColor = textColor117;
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
            com.bumptech.glide.d.y0(this.y, str2);
        }
        if ((j3 & 40961) != 0) {
            DlsTextView dlsTextView = this.y;
            if (textColor2 != null && dlsTextView != null) {
                dlsTextView.setTextColor(textColor2);
            }
        }
        if ((j3 & j6) != 0) {
            com.bumptech.glide.d.y0(this.z, str);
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
            com.bumptech.glide.d.y0(this.A, str3);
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
