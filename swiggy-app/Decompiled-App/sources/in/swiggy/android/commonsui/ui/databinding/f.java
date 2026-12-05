package in.swiggy.android.commonsui.ui.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import in.swiggy.android.commonsui.bindingadapters.u;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.theme.ThemeType;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends z {
    public static final SparseIntArray L;
    public final DlsTextView A;
    public final DlsTextView B;
    public final ImageView C;
    public final NormalButton D;
    public final DlsTextView E;
    public final NormalButton F;
    public final NormalButton G;
    public final LinearLayout H;
    public in.swiggy.android.commonsui.ui.fragment.i I;
    public in.swiggy.android.commonapp_kit.databinding.e J;
    public long K;
    public final AppCompatImageView w;
    public final FrameLayout x;
    public final CardView y;
    public final ConstraintLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.cancel_icon, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(androidx.databinding.g gVar, View view) {
        super(13, view, gVar);
        Object[] objArrX = z.x(gVar, view, 12, null, L);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[11];
        FrameLayout frameLayout = (FrameLayout) objArrX[2];
        CardView cardView = (CardView) objArrX[0];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[4];
        ImageView imageView = (ImageView) objArrX[3];
        NormalButton normalButton = (NormalButton) objArrX[7];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[10];
        NormalButton normalButton2 = (NormalButton) objArrX[6];
        NormalButton normalButton3 = (NormalButton) objArrX[9];
        LinearLayout linearLayout = (LinearLayout) objArrX[8];
        this.w = appCompatImageView;
        this.x = frameLayout;
        this.y = cardView;
        this.z = constraintLayout;
        this.A = dlsTextView;
        this.B = dlsTextView2;
        this.C = imageView;
        this.D = normalButton;
        this.E = dlsTextView3;
        this.F = normalButton2;
        this.G = normalButton3;
        this.H = linearLayout;
        this.K = -1L;
        frameLayout.setTag(null);
        cardView.setTag(null);
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        imageView.setTag(null);
        normalButton.setTag(null);
        dlsTextView3.setTag(null);
        normalButton2.setTag(null);
        normalButton3.setTag(null);
        linearLayout.setTag(null);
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
                    this.K |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 4096;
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
        this.I = (in.swiggy.android.commonsui.ui.fragment.i) obj;
        synchronized (this) {
            this.K |= 8192;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0136 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x0138  */
    /* JADX WARN: Code duplicated, block: B:103:0x013d  */
    /* JADX WARN: Code duplicated, block: B:106:0x0146  */
    /* JADX WARN: Code duplicated, block: B:107:0x0149  */
    /* JADX WARN: Code duplicated, block: B:111:0x0152 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x0154  */
    /* JADX WARN: Code duplicated, block: B:114:0x0159  */
    /* JADX WARN: Code duplicated, block: B:117:0x0162  */
    /* JADX WARN: Code duplicated, block: B:118:0x0165  */
    /* JADX WARN: Code duplicated, block: B:122:0x016e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x0170  */
    /* JADX WARN: Code duplicated, block: B:125:0x0175  */
    /* JADX WARN: Code duplicated, block: B:128:0x017e  */
    /* JADX WARN: Code duplicated, block: B:129:0x0185  */
    /* JADX WARN: Code duplicated, block: B:133:0x018e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x0190  */
    /* JADX WARN: Code duplicated, block: B:136:0x0195  */
    /* JADX WARN: Code duplicated, block: B:139:0x019e  */
    /* JADX WARN: Code duplicated, block: B:140:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:144:0x01ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:145:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:146:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:149:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:151:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:16:0x0040  */
    /* JADX WARN: Code duplicated, block: B:38:0x0096 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0098  */
    /* JADX WARN: Code duplicated, block: B:40:0x009b  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00da  */
    /* JADX WARN: Code duplicated, block: B:65:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:78:0x00fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:81:0x0103  */
    /* JADX WARN: Code duplicated, block: B:84:0x010b  */
    /* JADX WARN: Code duplicated, block: B:85:0x010e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0117 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x0119  */
    /* JADX WARN: Code duplicated, block: B:92:0x011e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0126  */
    /* JADX WARN: Code duplicated, block: B:96:0x012d  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        ThemeType themeType;
        String str;
        int i2;
        int i3;
        Boolean bool;
        TextStyle textStyle;
        String str2;
        in.swiggy.android.commonsui.ui.fragment.h hVar;
        CharSequence charSequence;
        String str3;
        in.swiggy.android.commonapp_kit.databinding.e eVar;
        String str4;
        in.swiggy.android.commonsui.ui.fragment.h hVar2;
        int i4;
        TextStyle textStyle2;
        int i5;
        int i6;
        int i7;
        int i8;
        in.swiggy.android.dls.button.a aVar;
        Boolean bool2;
        in.swiggy.android.commonsui.ui.fragment.h hVar3;
        String str5;
        in.swiggy.android.commonsui.ui.fragment.h hVar4;
        int i9;
        int i10;
        TextStyle textStyle3;
        TextStyle textStyle4;
        int i11;
        int i12;
        int i13;
        int i14;
        in.swiggy.android.dls.button.a aVar2;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableField observableField3;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        ObservableField observableField4;
        ObservableInt observableInt3;
        ObservableInt observableInt4;
        ObservableInt observableInt5;
        ObservableInt observableInt6;
        ObservableField observableField5;
        synchronized (this) {
            j2 = this.K;
            this.K = 0L;
        }
        in.swiggy.android.commonsui.ui.fragment.i iVar = this.I;
        if ((32767 & j2) != 0) {
            if ((j2 & 24577) == 0) {
                bool2 = null;
            } else {
                ObservableField observableField6 = iVar != null ? iVar.q : null;
                R(0, observableField6);
                if (observableField6 != null) {
                    bool2 = (Boolean) observableField6.e();
                } else {
                    bool2 = null;
                }
            }
            if ((j2 & 24576) == 0 || iVar == null) {
                j4 = 28672;
                j5 = 26624;
                j6 = 25600;
                hVar3 = null;
                str2 = null;
                str5 = null;
                charSequence = null;
                hVar4 = null;
                eVar = null;
                str4 = null;
            } else {
                hVar3 = iVar.v;
                j4 = 28672;
                str2 = iVar.f32445e;
                str5 = iVar.f32444d;
                j5 = 26624;
                charSequence = iVar.b;
                hVar4 = iVar.u;
                j6 = 25600;
                eVar = this.J;
                if (eVar == null) {
                    eVar = new in.swiggy.android.commonapp_kit.databinding.e(1);
                    this.J = eVar;
                }
                eVar.b = iVar;
                str4 = iVar.f32443c;
            }
            if ((j2 & 24578) != 0) {
                j7 = 25088;
                ObservableInt observableInt7 = iVar != null ? iVar.f32450j : null;
                R(1, observableInt7);
                int i15 = observableInt7 != null ? observableInt7.b : 0;
                if ((j2 & 24580) == 0) {
                    str = null;
                } else {
                    if (iVar != null) {
                        observableField5 = iVar.p;
                    } else {
                        observableField5 = null;
                    }
                    R(2, observableField5);
                    if (observableField5 != null) {
                        str = (String) observableField5.e();
                    } else {
                        str = null;
                    }
                }
                if ((j2 & 24584) != 0) {
                    if (iVar != null) {
                        observableInt6 = iVar.f32446f;
                    } else {
                        observableInt6 = null;
                    }
                    j8 = 24832;
                    R(3, observableInt6);
                    i4 = observableInt6 != null ? observableInt6.b : 0;
                    if ((j2 & 24592) != 0) {
                        if (iVar != null) {
                            observableInt5 = iVar.f32451k;
                        } else {
                            observableInt5 = null;
                        }
                        j3 = j2;
                        R(4, observableInt5);
                        i9 = observableInt5 != null ? observableInt5.b : 0;
                        if ((j3 & 24608) == 0) {
                            i2 = 0;
                        } else {
                            if (iVar != null) {
                                observableInt4 = iVar.t;
                            } else {
                                observableInt4 = null;
                            }
                            R(5, observableInt4);
                            if (observableInt4 != null) {
                                i2 = observableInt4.b;
                            } else {
                                i2 = 0;
                            }
                        }
                        if ((j3 & 24640) != 0) {
                            if (iVar != null) {
                                observableInt3 = iVar.f32449i;
                            } else {
                                observableInt3 = null;
                            }
                            i6 = i9;
                            R(6, observableInt3);
                            i10 = observableInt3 != null ? observableInt3.b : 0;
                            if ((j3 & 24704) != 0) {
                                if (iVar != null) {
                                    observableField4 = iVar.r;
                                } else {
                                    observableField4 = null;
                                }
                                i5 = i10;
                                R(7, observableField4);
                                textStyle3 = observableField4 != null ? (TextStyle) observableField4.e() : null;
                                if ((j3 & j8) != 0) {
                                    if (iVar != null) {
                                        observableInt2 = iVar.f32447g;
                                    } else {
                                        observableInt2 = null;
                                    }
                                    textStyle4 = textStyle3;
                                    R(8, observableInt2);
                                    i11 = observableInt2 != null ? observableInt2.b : 0;
                                    if ((j3 & j7) != 0) {
                                        if (iVar != null) {
                                            observableInt = iVar.f32448h;
                                        } else {
                                            observableInt = null;
                                        }
                                        i12 = i11;
                                        R(9, observableInt);
                                        i13 = observableInt != null ? observableInt.b : 0;
                                        if ((j3 & j6) != 0) {
                                            if (iVar != null) {
                                                observableField3 = iVar.n;
                                            } else {
                                                observableField3 = null;
                                            }
                                            i14 = i13;
                                            R(10, observableField3);
                                            aVar2 = observableField3 != null ? (in.swiggy.android.dls.button.a) observableField3.e() : null;
                                            if ((j3 & j5) != 0) {
                                                if (iVar != null) {
                                                    observableField2 = iVar.s;
                                                } else {
                                                    observableField2 = null;
                                                }
                                                aVar = aVar2;
                                                R(11, observableField2);
                                                textStyle2 = observableField2 != null ? (TextStyle) observableField2.e() : null;
                                                if ((j3 & j4) == 0) {
                                                    themeType = null;
                                                } else {
                                                    if (iVar != null) {
                                                        observableField = iVar.o;
                                                    } else {
                                                        observableField = null;
                                                    }
                                                    R(12, observableField);
                                                    if (observableField != null) {
                                                        themeType = (ThemeType) observableField.e();
                                                    } else {
                                                        themeType = null;
                                                    }
                                                }
                                                i8 = i15;
                                                hVar2 = hVar4;
                                                i3 = i14;
                                                i7 = i12;
                                                str3 = str5;
                                                hVar = hVar3;
                                                bool = bool2;
                                                textStyle = textStyle4;
                                            } else {
                                                aVar = aVar2;
                                            }
                                            if ((j3 & j4) == 0) {
                                                themeType = null;
                                            } else {
                                                if (iVar != null) {
                                                    observableField = iVar.o;
                                                } else {
                                                    observableField = null;
                                                }
                                                R(12, observableField);
                                                if (observableField != null) {
                                                    themeType = (ThemeType) observableField.e();
                                                } else {
                                                    themeType = null;
                                                }
                                            }
                                            i8 = i15;
                                            hVar2 = hVar4;
                                            i3 = i14;
                                            i7 = i12;
                                            str3 = str5;
                                            hVar = hVar3;
                                            bool = bool2;
                                            textStyle = textStyle4;
                                        } else {
                                            i14 = i13;
                                        }
                                        if ((j3 & j5) != 0) {
                                            if (iVar != null) {
                                                observableField2 = iVar.s;
                                            } else {
                                                observableField2 = null;
                                            }
                                            aVar = aVar2;
                                            R(11, observableField2);
                                            if (observableField2 != null) {
                                            }
                                            if ((j3 & j4) == 0) {
                                                themeType = null;
                                            } else {
                                                if (iVar != null) {
                                                    observableField = iVar.o;
                                                } else {
                                                    observableField = null;
                                                }
                                                R(12, observableField);
                                                if (observableField != null) {
                                                    themeType = (ThemeType) observableField.e();
                                                } else {
                                                    themeType = null;
                                                }
                                            }
                                            i8 = i15;
                                            hVar2 = hVar4;
                                            i3 = i14;
                                            i7 = i12;
                                            str3 = str5;
                                            hVar = hVar3;
                                            bool = bool2;
                                            textStyle = textStyle4;
                                        } else {
                                            aVar = aVar2;
                                        }
                                        if ((j3 & j4) == 0) {
                                            themeType = null;
                                        } else {
                                            if (iVar != null) {
                                                observableField = iVar.o;
                                            } else {
                                                observableField = null;
                                            }
                                            R(12, observableField);
                                            if (observableField != null) {
                                                themeType = (ThemeType) observableField.e();
                                            } else {
                                                themeType = null;
                                            }
                                        }
                                        i8 = i15;
                                        hVar2 = hVar4;
                                        i3 = i14;
                                        i7 = i12;
                                        str3 = str5;
                                        hVar = hVar3;
                                        bool = bool2;
                                        textStyle = textStyle4;
                                    } else {
                                        i12 = i11;
                                    }
                                    if ((j3 & j6) != 0) {
                                        if (iVar != null) {
                                            observableField3 = iVar.n;
                                        } else {
                                            observableField3 = null;
                                        }
                                        i14 = i13;
                                        R(10, observableField3);
                                        if (observableField3 != null) {
                                        }
                                        if ((j3 & j5) != 0) {
                                            if (iVar != null) {
                                                observableField2 = iVar.s;
                                            } else {
                                                observableField2 = null;
                                            }
                                            aVar = aVar2;
                                            R(11, observableField2);
                                            if (observableField2 != null) {
                                            }
                                            if ((j3 & j4) == 0) {
                                                themeType = null;
                                            } else {
                                                if (iVar != null) {
                                                    observableField = iVar.o;
                                                } else {
                                                    observableField = null;
                                                }
                                                R(12, observableField);
                                                if (observableField != null) {
                                                    themeType = (ThemeType) observableField.e();
                                                } else {
                                                    themeType = null;
                                                }
                                            }
                                            i8 = i15;
                                            hVar2 = hVar4;
                                            i3 = i14;
                                            i7 = i12;
                                            str3 = str5;
                                            hVar = hVar3;
                                            bool = bool2;
                                            textStyle = textStyle4;
                                        } else {
                                            aVar = aVar2;
                                        }
                                        if ((j3 & j4) == 0) {
                                            themeType = null;
                                        } else {
                                            if (iVar != null) {
                                                observableField = iVar.o;
                                            } else {
                                                observableField = null;
                                            }
                                            R(12, observableField);
                                            if (observableField != null) {
                                                themeType = (ThemeType) observableField.e();
                                            } else {
                                                themeType = null;
                                            }
                                        }
                                        i8 = i15;
                                        hVar2 = hVar4;
                                        i3 = i14;
                                        i7 = i12;
                                        str3 = str5;
                                        hVar = hVar3;
                                        bool = bool2;
                                        textStyle = textStyle4;
                                    } else {
                                        i14 = i13;
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (iVar != null) {
                                            observableField2 = iVar.s;
                                        } else {
                                            observableField2 = null;
                                        }
                                        aVar = aVar2;
                                        R(11, observableField2);
                                        if (observableField2 != null) {
                                        }
                                        if ((j3 & j4) == 0) {
                                            themeType = null;
                                        } else {
                                            if (iVar != null) {
                                                observableField = iVar.o;
                                            } else {
                                                observableField = null;
                                            }
                                            R(12, observableField);
                                            if (observableField != null) {
                                                themeType = (ThemeType) observableField.e();
                                            } else {
                                                themeType = null;
                                            }
                                        }
                                        i8 = i15;
                                        hVar2 = hVar4;
                                        i3 = i14;
                                        i7 = i12;
                                        str3 = str5;
                                        hVar = hVar3;
                                        bool = bool2;
                                        textStyle = textStyle4;
                                    } else {
                                        aVar = aVar2;
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    textStyle4 = textStyle3;
                                }
                                if ((j3 & j7) != 0) {
                                    if (iVar != null) {
                                        observableInt = iVar.f32448h;
                                    } else {
                                        observableInt = null;
                                    }
                                    i12 = i11;
                                    R(9, observableInt);
                                    if (observableInt != null) {
                                    }
                                    if ((j3 & j6) != 0) {
                                        if (iVar != null) {
                                            observableField3 = iVar.n;
                                        } else {
                                            observableField3 = null;
                                        }
                                        i14 = i13;
                                        R(10, observableField3);
                                        if (observableField3 != null) {
                                        }
                                        if ((j3 & j5) != 0) {
                                            if (iVar != null) {
                                                observableField2 = iVar.s;
                                            } else {
                                                observableField2 = null;
                                            }
                                            aVar = aVar2;
                                            R(11, observableField2);
                                            if (observableField2 != null) {
                                            }
                                            if ((j3 & j4) == 0) {
                                                themeType = null;
                                            } else {
                                                if (iVar != null) {
                                                    observableField = iVar.o;
                                                } else {
                                                    observableField = null;
                                                }
                                                R(12, observableField);
                                                if (observableField != null) {
                                                    themeType = (ThemeType) observableField.e();
                                                } else {
                                                    themeType = null;
                                                }
                                            }
                                            i8 = i15;
                                            hVar2 = hVar4;
                                            i3 = i14;
                                            i7 = i12;
                                            str3 = str5;
                                            hVar = hVar3;
                                            bool = bool2;
                                            textStyle = textStyle4;
                                        } else {
                                            aVar = aVar2;
                                        }
                                        if ((j3 & j4) == 0) {
                                            themeType = null;
                                        } else {
                                            if (iVar != null) {
                                                observableField = iVar.o;
                                            } else {
                                                observableField = null;
                                            }
                                            R(12, observableField);
                                            if (observableField != null) {
                                                themeType = (ThemeType) observableField.e();
                                            } else {
                                                themeType = null;
                                            }
                                        }
                                        i8 = i15;
                                        hVar2 = hVar4;
                                        i3 = i14;
                                        i7 = i12;
                                        str3 = str5;
                                        hVar = hVar3;
                                        bool = bool2;
                                        textStyle = textStyle4;
                                    } else {
                                        i14 = i13;
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (iVar != null) {
                                            observableField2 = iVar.s;
                                        } else {
                                            observableField2 = null;
                                        }
                                        aVar = aVar2;
                                        R(11, observableField2);
                                        if (observableField2 != null) {
                                        }
                                        if ((j3 & j4) == 0) {
                                            themeType = null;
                                        } else {
                                            if (iVar != null) {
                                                observableField = iVar.o;
                                            } else {
                                                observableField = null;
                                            }
                                            R(12, observableField);
                                            if (observableField != null) {
                                                themeType = (ThemeType) observableField.e();
                                            } else {
                                                themeType = null;
                                            }
                                        }
                                        i8 = i15;
                                        hVar2 = hVar4;
                                        i3 = i14;
                                        i7 = i12;
                                        str3 = str5;
                                        hVar = hVar3;
                                        bool = bool2;
                                        textStyle = textStyle4;
                                    } else {
                                        aVar = aVar2;
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    i12 = i11;
                                }
                                if ((j3 & j6) != 0) {
                                    if (iVar != null) {
                                        observableField3 = iVar.n;
                                    } else {
                                        observableField3 = null;
                                    }
                                    i14 = i13;
                                    R(10, observableField3);
                                    if (observableField3 != null) {
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (iVar != null) {
                                            observableField2 = iVar.s;
                                        } else {
                                            observableField2 = null;
                                        }
                                        aVar = aVar2;
                                        R(11, observableField2);
                                        if (observableField2 != null) {
                                        }
                                        if ((j3 & j4) == 0) {
                                            themeType = null;
                                        } else {
                                            if (iVar != null) {
                                                observableField = iVar.o;
                                            } else {
                                                observableField = null;
                                            }
                                            R(12, observableField);
                                            if (observableField != null) {
                                                themeType = (ThemeType) observableField.e();
                                            } else {
                                                themeType = null;
                                            }
                                        }
                                        i8 = i15;
                                        hVar2 = hVar4;
                                        i3 = i14;
                                        i7 = i12;
                                        str3 = str5;
                                        hVar = hVar3;
                                        bool = bool2;
                                        textStyle = textStyle4;
                                    } else {
                                        aVar = aVar2;
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    i14 = i13;
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i5 = i10;
                            }
                            if ((j3 & j8) != 0) {
                                if (iVar != null) {
                                    observableInt2 = iVar.f32447g;
                                } else {
                                    observableInt2 = null;
                                }
                                textStyle4 = textStyle3;
                                R(8, observableInt2);
                                if (observableInt2 != null) {
                                }
                                if ((j3 & j7) != 0) {
                                    if (iVar != null) {
                                        observableInt = iVar.f32448h;
                                    } else {
                                        observableInt = null;
                                    }
                                    i12 = i11;
                                    R(9, observableInt);
                                    if (observableInt != null) {
                                    }
                                    if ((j3 & j6) != 0) {
                                        if (iVar != null) {
                                            observableField3 = iVar.n;
                                        } else {
                                            observableField3 = null;
                                        }
                                        i14 = i13;
                                        R(10, observableField3);
                                        if (observableField3 != null) {
                                        }
                                        if ((j3 & j5) != 0) {
                                            if (iVar != null) {
                                                observableField2 = iVar.s;
                                            } else {
                                                observableField2 = null;
                                            }
                                            aVar = aVar2;
                                            R(11, observableField2);
                                            if (observableField2 != null) {
                                            }
                                            if ((j3 & j4) == 0) {
                                                themeType = null;
                                            } else {
                                                if (iVar != null) {
                                                    observableField = iVar.o;
                                                } else {
                                                    observableField = null;
                                                }
                                                R(12, observableField);
                                                if (observableField != null) {
                                                    themeType = (ThemeType) observableField.e();
                                                } else {
                                                    themeType = null;
                                                }
                                            }
                                            i8 = i15;
                                            hVar2 = hVar4;
                                            i3 = i14;
                                            i7 = i12;
                                            str3 = str5;
                                            hVar = hVar3;
                                            bool = bool2;
                                            textStyle = textStyle4;
                                        } else {
                                            aVar = aVar2;
                                        }
                                        if ((j3 & j4) == 0) {
                                            themeType = null;
                                        } else {
                                            if (iVar != null) {
                                                observableField = iVar.o;
                                            } else {
                                                observableField = null;
                                            }
                                            R(12, observableField);
                                            if (observableField != null) {
                                                themeType = (ThemeType) observableField.e();
                                            } else {
                                                themeType = null;
                                            }
                                        }
                                        i8 = i15;
                                        hVar2 = hVar4;
                                        i3 = i14;
                                        i7 = i12;
                                        str3 = str5;
                                        hVar = hVar3;
                                        bool = bool2;
                                        textStyle = textStyle4;
                                    } else {
                                        i14 = i13;
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (iVar != null) {
                                            observableField2 = iVar.s;
                                        } else {
                                            observableField2 = null;
                                        }
                                        aVar = aVar2;
                                        R(11, observableField2);
                                        if (observableField2 != null) {
                                        }
                                        if ((j3 & j4) == 0) {
                                            themeType = null;
                                        } else {
                                            if (iVar != null) {
                                                observableField = iVar.o;
                                            } else {
                                                observableField = null;
                                            }
                                            R(12, observableField);
                                            if (observableField != null) {
                                                themeType = (ThemeType) observableField.e();
                                            } else {
                                                themeType = null;
                                            }
                                        }
                                        i8 = i15;
                                        hVar2 = hVar4;
                                        i3 = i14;
                                        i7 = i12;
                                        str3 = str5;
                                        hVar = hVar3;
                                        bool = bool2;
                                        textStyle = textStyle4;
                                    } else {
                                        aVar = aVar2;
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    i12 = i11;
                                }
                                if ((j3 & j6) != 0) {
                                    if (iVar != null) {
                                        observableField3 = iVar.n;
                                    } else {
                                        observableField3 = null;
                                    }
                                    i14 = i13;
                                    R(10, observableField3);
                                    if (observableField3 != null) {
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (iVar != null) {
                                            observableField2 = iVar.s;
                                        } else {
                                            observableField2 = null;
                                        }
                                        aVar = aVar2;
                                        R(11, observableField2);
                                        if (observableField2 != null) {
                                        }
                                        if ((j3 & j4) == 0) {
                                            themeType = null;
                                        } else {
                                            if (iVar != null) {
                                                observableField = iVar.o;
                                            } else {
                                                observableField = null;
                                            }
                                            R(12, observableField);
                                            if (observableField != null) {
                                                themeType = (ThemeType) observableField.e();
                                            } else {
                                                themeType = null;
                                            }
                                        }
                                        i8 = i15;
                                        hVar2 = hVar4;
                                        i3 = i14;
                                        i7 = i12;
                                        str3 = str5;
                                        hVar = hVar3;
                                        bool = bool2;
                                        textStyle = textStyle4;
                                    } else {
                                        aVar = aVar2;
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    i14 = i13;
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                textStyle4 = textStyle3;
                            }
                            if ((j3 & j7) != 0) {
                                if (iVar != null) {
                                    observableInt = iVar.f32448h;
                                } else {
                                    observableInt = null;
                                }
                                i12 = i11;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j6) != 0) {
                                    if (iVar != null) {
                                        observableField3 = iVar.n;
                                    } else {
                                        observableField3 = null;
                                    }
                                    i14 = i13;
                                    R(10, observableField3);
                                    if (observableField3 != null) {
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (iVar != null) {
                                            observableField2 = iVar.s;
                                        } else {
                                            observableField2 = null;
                                        }
                                        aVar = aVar2;
                                        R(11, observableField2);
                                        if (observableField2 != null) {
                                        }
                                        if ((j3 & j4) == 0) {
                                            themeType = null;
                                        } else {
                                            if (iVar != null) {
                                                observableField = iVar.o;
                                            } else {
                                                observableField = null;
                                            }
                                            R(12, observableField);
                                            if (observableField != null) {
                                                themeType = (ThemeType) observableField.e();
                                            } else {
                                                themeType = null;
                                            }
                                        }
                                        i8 = i15;
                                        hVar2 = hVar4;
                                        i3 = i14;
                                        i7 = i12;
                                        str3 = str5;
                                        hVar = hVar3;
                                        bool = bool2;
                                        textStyle = textStyle4;
                                    } else {
                                        aVar = aVar2;
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    i14 = i13;
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i12 = i11;
                            }
                            if ((j3 & j6) != 0) {
                                if (iVar != null) {
                                    observableField3 = iVar.n;
                                } else {
                                    observableField3 = null;
                                }
                                i14 = i13;
                                R(10, observableField3);
                                if (observableField3 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i6 = i9;
                        }
                        if ((j3 & 24704) != 0) {
                            if (iVar != null) {
                                observableField4 = iVar.r;
                            } else {
                                observableField4 = null;
                            }
                            i5 = i10;
                            R(7, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j3 & j8) != 0) {
                                if (iVar != null) {
                                    observableInt2 = iVar.f32447g;
                                } else {
                                    observableInt2 = null;
                                }
                                textStyle4 = textStyle3;
                                R(8, observableInt2);
                                if (observableInt2 != null) {
                                }
                                if ((j3 & j7) != 0) {
                                    if (iVar != null) {
                                        observableInt = iVar.f32448h;
                                    } else {
                                        observableInt = null;
                                    }
                                    i12 = i11;
                                    R(9, observableInt);
                                    if (observableInt != null) {
                                    }
                                    if ((j3 & j6) != 0) {
                                        if (iVar != null) {
                                            observableField3 = iVar.n;
                                        } else {
                                            observableField3 = null;
                                        }
                                        i14 = i13;
                                        R(10, observableField3);
                                        if (observableField3 != null) {
                                        }
                                        if ((j3 & j5) != 0) {
                                            if (iVar != null) {
                                                observableField2 = iVar.s;
                                            } else {
                                                observableField2 = null;
                                            }
                                            aVar = aVar2;
                                            R(11, observableField2);
                                            if (observableField2 != null) {
                                            }
                                            if ((j3 & j4) == 0) {
                                                themeType = null;
                                            } else {
                                                if (iVar != null) {
                                                    observableField = iVar.o;
                                                } else {
                                                    observableField = null;
                                                }
                                                R(12, observableField);
                                                if (observableField != null) {
                                                    themeType = (ThemeType) observableField.e();
                                                } else {
                                                    themeType = null;
                                                }
                                            }
                                            i8 = i15;
                                            hVar2 = hVar4;
                                            i3 = i14;
                                            i7 = i12;
                                            str3 = str5;
                                            hVar = hVar3;
                                            bool = bool2;
                                            textStyle = textStyle4;
                                        } else {
                                            aVar = aVar2;
                                        }
                                        if ((j3 & j4) == 0) {
                                            themeType = null;
                                        } else {
                                            if (iVar != null) {
                                                observableField = iVar.o;
                                            } else {
                                                observableField = null;
                                            }
                                            R(12, observableField);
                                            if (observableField != null) {
                                                themeType = (ThemeType) observableField.e();
                                            } else {
                                                themeType = null;
                                            }
                                        }
                                        i8 = i15;
                                        hVar2 = hVar4;
                                        i3 = i14;
                                        i7 = i12;
                                        str3 = str5;
                                        hVar = hVar3;
                                        bool = bool2;
                                        textStyle = textStyle4;
                                    } else {
                                        i14 = i13;
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (iVar != null) {
                                            observableField2 = iVar.s;
                                        } else {
                                            observableField2 = null;
                                        }
                                        aVar = aVar2;
                                        R(11, observableField2);
                                        if (observableField2 != null) {
                                        }
                                        if ((j3 & j4) == 0) {
                                            themeType = null;
                                        } else {
                                            if (iVar != null) {
                                                observableField = iVar.o;
                                            } else {
                                                observableField = null;
                                            }
                                            R(12, observableField);
                                            if (observableField != null) {
                                                themeType = (ThemeType) observableField.e();
                                            } else {
                                                themeType = null;
                                            }
                                        }
                                        i8 = i15;
                                        hVar2 = hVar4;
                                        i3 = i14;
                                        i7 = i12;
                                        str3 = str5;
                                        hVar = hVar3;
                                        bool = bool2;
                                        textStyle = textStyle4;
                                    } else {
                                        aVar = aVar2;
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    i12 = i11;
                                }
                                if ((j3 & j6) != 0) {
                                    if (iVar != null) {
                                        observableField3 = iVar.n;
                                    } else {
                                        observableField3 = null;
                                    }
                                    i14 = i13;
                                    R(10, observableField3);
                                    if (observableField3 != null) {
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (iVar != null) {
                                            observableField2 = iVar.s;
                                        } else {
                                            observableField2 = null;
                                        }
                                        aVar = aVar2;
                                        R(11, observableField2);
                                        if (observableField2 != null) {
                                        }
                                        if ((j3 & j4) == 0) {
                                            themeType = null;
                                        } else {
                                            if (iVar != null) {
                                                observableField = iVar.o;
                                            } else {
                                                observableField = null;
                                            }
                                            R(12, observableField);
                                            if (observableField != null) {
                                                themeType = (ThemeType) observableField.e();
                                            } else {
                                                themeType = null;
                                            }
                                        }
                                        i8 = i15;
                                        hVar2 = hVar4;
                                        i3 = i14;
                                        i7 = i12;
                                        str3 = str5;
                                        hVar = hVar3;
                                        bool = bool2;
                                        textStyle = textStyle4;
                                    } else {
                                        aVar = aVar2;
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    i14 = i13;
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                textStyle4 = textStyle3;
                            }
                            if ((j3 & j7) != 0) {
                                if (iVar != null) {
                                    observableInt = iVar.f32448h;
                                } else {
                                    observableInt = null;
                                }
                                i12 = i11;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j6) != 0) {
                                    if (iVar != null) {
                                        observableField3 = iVar.n;
                                    } else {
                                        observableField3 = null;
                                    }
                                    i14 = i13;
                                    R(10, observableField3);
                                    if (observableField3 != null) {
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (iVar != null) {
                                            observableField2 = iVar.s;
                                        } else {
                                            observableField2 = null;
                                        }
                                        aVar = aVar2;
                                        R(11, observableField2);
                                        if (observableField2 != null) {
                                        }
                                        if ((j3 & j4) == 0) {
                                            themeType = null;
                                        } else {
                                            if (iVar != null) {
                                                observableField = iVar.o;
                                            } else {
                                                observableField = null;
                                            }
                                            R(12, observableField);
                                            if (observableField != null) {
                                                themeType = (ThemeType) observableField.e();
                                            } else {
                                                themeType = null;
                                            }
                                        }
                                        i8 = i15;
                                        hVar2 = hVar4;
                                        i3 = i14;
                                        i7 = i12;
                                        str3 = str5;
                                        hVar = hVar3;
                                        bool = bool2;
                                        textStyle = textStyle4;
                                    } else {
                                        aVar = aVar2;
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    i14 = i13;
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i12 = i11;
                            }
                            if ((j3 & j6) != 0) {
                                if (iVar != null) {
                                    observableField3 = iVar.n;
                                } else {
                                    observableField3 = null;
                                }
                                i14 = i13;
                                R(10, observableField3);
                                if (observableField3 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i5 = i10;
                        }
                        if ((j3 & j8) != 0) {
                            if (iVar != null) {
                                observableInt2 = iVar.f32447g;
                            } else {
                                observableInt2 = null;
                            }
                            textStyle4 = textStyle3;
                            R(8, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j7) != 0) {
                                if (iVar != null) {
                                    observableInt = iVar.f32448h;
                                } else {
                                    observableInt = null;
                                }
                                i12 = i11;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j6) != 0) {
                                    if (iVar != null) {
                                        observableField3 = iVar.n;
                                    } else {
                                        observableField3 = null;
                                    }
                                    i14 = i13;
                                    R(10, observableField3);
                                    if (observableField3 != null) {
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (iVar != null) {
                                            observableField2 = iVar.s;
                                        } else {
                                            observableField2 = null;
                                        }
                                        aVar = aVar2;
                                        R(11, observableField2);
                                        if (observableField2 != null) {
                                        }
                                        if ((j3 & j4) == 0) {
                                            themeType = null;
                                        } else {
                                            if (iVar != null) {
                                                observableField = iVar.o;
                                            } else {
                                                observableField = null;
                                            }
                                            R(12, observableField);
                                            if (observableField != null) {
                                                themeType = (ThemeType) observableField.e();
                                            } else {
                                                themeType = null;
                                            }
                                        }
                                        i8 = i15;
                                        hVar2 = hVar4;
                                        i3 = i14;
                                        i7 = i12;
                                        str3 = str5;
                                        hVar = hVar3;
                                        bool = bool2;
                                        textStyle = textStyle4;
                                    } else {
                                        aVar = aVar2;
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    i14 = i13;
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i12 = i11;
                            }
                            if ((j3 & j6) != 0) {
                                if (iVar != null) {
                                    observableField3 = iVar.n;
                                } else {
                                    observableField3 = null;
                                }
                                i14 = i13;
                                R(10, observableField3);
                                if (observableField3 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            textStyle4 = textStyle3;
                        }
                        if ((j3 & j7) != 0) {
                            if (iVar != null) {
                                observableInt = iVar.f32448h;
                            } else {
                                observableInt = null;
                            }
                            i12 = i11;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j6) != 0) {
                                if (iVar != null) {
                                    observableField3 = iVar.n;
                                } else {
                                    observableField3 = null;
                                }
                                i14 = i13;
                                R(10, observableField3);
                                if (observableField3 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i12 = i11;
                        }
                        if ((j3 & j6) != 0) {
                            if (iVar != null) {
                                observableField3 = iVar.n;
                            } else {
                                observableField3 = null;
                            }
                            i14 = i13;
                            R(10, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        j3 = j2;
                    }
                    if ((j3 & 24608) == 0) {
                        i2 = 0;
                    } else {
                        if (iVar != null) {
                            observableInt4 = iVar.t;
                        } else {
                            observableInt4 = null;
                        }
                        R(5, observableInt4);
                        if (observableInt4 != null) {
                            i2 = observableInt4.b;
                        } else {
                            i2 = 0;
                        }
                    }
                    if ((j3 & 24640) != 0) {
                        if (iVar != null) {
                            observableInt3 = iVar.f32449i;
                        } else {
                            observableInt3 = null;
                        }
                        i6 = i9;
                        R(6, observableInt3);
                        if (observableInt3 != null) {
                        }
                        if ((j3 & 24704) != 0) {
                            if (iVar != null) {
                                observableField4 = iVar.r;
                            } else {
                                observableField4 = null;
                            }
                            i5 = i10;
                            R(7, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j3 & j8) != 0) {
                                if (iVar != null) {
                                    observableInt2 = iVar.f32447g;
                                } else {
                                    observableInt2 = null;
                                }
                                textStyle4 = textStyle3;
                                R(8, observableInt2);
                                if (observableInt2 != null) {
                                }
                                if ((j3 & j7) != 0) {
                                    if (iVar != null) {
                                        observableInt = iVar.f32448h;
                                    } else {
                                        observableInt = null;
                                    }
                                    i12 = i11;
                                    R(9, observableInt);
                                    if (observableInt != null) {
                                    }
                                    if ((j3 & j6) != 0) {
                                        if (iVar != null) {
                                            observableField3 = iVar.n;
                                        } else {
                                            observableField3 = null;
                                        }
                                        i14 = i13;
                                        R(10, observableField3);
                                        if (observableField3 != null) {
                                        }
                                        if ((j3 & j5) != 0) {
                                            if (iVar != null) {
                                                observableField2 = iVar.s;
                                            } else {
                                                observableField2 = null;
                                            }
                                            aVar = aVar2;
                                            R(11, observableField2);
                                            if (observableField2 != null) {
                                            }
                                            if ((j3 & j4) == 0) {
                                                themeType = null;
                                            } else {
                                                if (iVar != null) {
                                                    observableField = iVar.o;
                                                } else {
                                                    observableField = null;
                                                }
                                                R(12, observableField);
                                                if (observableField != null) {
                                                    themeType = (ThemeType) observableField.e();
                                                } else {
                                                    themeType = null;
                                                }
                                            }
                                            i8 = i15;
                                            hVar2 = hVar4;
                                            i3 = i14;
                                            i7 = i12;
                                            str3 = str5;
                                            hVar = hVar3;
                                            bool = bool2;
                                            textStyle = textStyle4;
                                        } else {
                                            aVar = aVar2;
                                        }
                                        if ((j3 & j4) == 0) {
                                            themeType = null;
                                        } else {
                                            if (iVar != null) {
                                                observableField = iVar.o;
                                            } else {
                                                observableField = null;
                                            }
                                            R(12, observableField);
                                            if (observableField != null) {
                                                themeType = (ThemeType) observableField.e();
                                            } else {
                                                themeType = null;
                                            }
                                        }
                                        i8 = i15;
                                        hVar2 = hVar4;
                                        i3 = i14;
                                        i7 = i12;
                                        str3 = str5;
                                        hVar = hVar3;
                                        bool = bool2;
                                        textStyle = textStyle4;
                                    } else {
                                        i14 = i13;
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (iVar != null) {
                                            observableField2 = iVar.s;
                                        } else {
                                            observableField2 = null;
                                        }
                                        aVar = aVar2;
                                        R(11, observableField2);
                                        if (observableField2 != null) {
                                        }
                                        if ((j3 & j4) == 0) {
                                            themeType = null;
                                        } else {
                                            if (iVar != null) {
                                                observableField = iVar.o;
                                            } else {
                                                observableField = null;
                                            }
                                            R(12, observableField);
                                            if (observableField != null) {
                                                themeType = (ThemeType) observableField.e();
                                            } else {
                                                themeType = null;
                                            }
                                        }
                                        i8 = i15;
                                        hVar2 = hVar4;
                                        i3 = i14;
                                        i7 = i12;
                                        str3 = str5;
                                        hVar = hVar3;
                                        bool = bool2;
                                        textStyle = textStyle4;
                                    } else {
                                        aVar = aVar2;
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    i12 = i11;
                                }
                                if ((j3 & j6) != 0) {
                                    if (iVar != null) {
                                        observableField3 = iVar.n;
                                    } else {
                                        observableField3 = null;
                                    }
                                    i14 = i13;
                                    R(10, observableField3);
                                    if (observableField3 != null) {
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (iVar != null) {
                                            observableField2 = iVar.s;
                                        } else {
                                            observableField2 = null;
                                        }
                                        aVar = aVar2;
                                        R(11, observableField2);
                                        if (observableField2 != null) {
                                        }
                                        if ((j3 & j4) == 0) {
                                            themeType = null;
                                        } else {
                                            if (iVar != null) {
                                                observableField = iVar.o;
                                            } else {
                                                observableField = null;
                                            }
                                            R(12, observableField);
                                            if (observableField != null) {
                                                themeType = (ThemeType) observableField.e();
                                            } else {
                                                themeType = null;
                                            }
                                        }
                                        i8 = i15;
                                        hVar2 = hVar4;
                                        i3 = i14;
                                        i7 = i12;
                                        str3 = str5;
                                        hVar = hVar3;
                                        bool = bool2;
                                        textStyle = textStyle4;
                                    } else {
                                        aVar = aVar2;
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    i14 = i13;
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                textStyle4 = textStyle3;
                            }
                            if ((j3 & j7) != 0) {
                                if (iVar != null) {
                                    observableInt = iVar.f32448h;
                                } else {
                                    observableInt = null;
                                }
                                i12 = i11;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j6) != 0) {
                                    if (iVar != null) {
                                        observableField3 = iVar.n;
                                    } else {
                                        observableField3 = null;
                                    }
                                    i14 = i13;
                                    R(10, observableField3);
                                    if (observableField3 != null) {
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (iVar != null) {
                                            observableField2 = iVar.s;
                                        } else {
                                            observableField2 = null;
                                        }
                                        aVar = aVar2;
                                        R(11, observableField2);
                                        if (observableField2 != null) {
                                        }
                                        if ((j3 & j4) == 0) {
                                            themeType = null;
                                        } else {
                                            if (iVar != null) {
                                                observableField = iVar.o;
                                            } else {
                                                observableField = null;
                                            }
                                            R(12, observableField);
                                            if (observableField != null) {
                                                themeType = (ThemeType) observableField.e();
                                            } else {
                                                themeType = null;
                                            }
                                        }
                                        i8 = i15;
                                        hVar2 = hVar4;
                                        i3 = i14;
                                        i7 = i12;
                                        str3 = str5;
                                        hVar = hVar3;
                                        bool = bool2;
                                        textStyle = textStyle4;
                                    } else {
                                        aVar = aVar2;
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    i14 = i13;
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i12 = i11;
                            }
                            if ((j3 & j6) != 0) {
                                if (iVar != null) {
                                    observableField3 = iVar.n;
                                } else {
                                    observableField3 = null;
                                }
                                i14 = i13;
                                R(10, observableField3);
                                if (observableField3 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i5 = i10;
                        }
                        if ((j3 & j8) != 0) {
                            if (iVar != null) {
                                observableInt2 = iVar.f32447g;
                            } else {
                                observableInt2 = null;
                            }
                            textStyle4 = textStyle3;
                            R(8, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j7) != 0) {
                                if (iVar != null) {
                                    observableInt = iVar.f32448h;
                                } else {
                                    observableInt = null;
                                }
                                i12 = i11;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j6) != 0) {
                                    if (iVar != null) {
                                        observableField3 = iVar.n;
                                    } else {
                                        observableField3 = null;
                                    }
                                    i14 = i13;
                                    R(10, observableField3);
                                    if (observableField3 != null) {
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (iVar != null) {
                                            observableField2 = iVar.s;
                                        } else {
                                            observableField2 = null;
                                        }
                                        aVar = aVar2;
                                        R(11, observableField2);
                                        if (observableField2 != null) {
                                        }
                                        if ((j3 & j4) == 0) {
                                            themeType = null;
                                        } else {
                                            if (iVar != null) {
                                                observableField = iVar.o;
                                            } else {
                                                observableField = null;
                                            }
                                            R(12, observableField);
                                            if (observableField != null) {
                                                themeType = (ThemeType) observableField.e();
                                            } else {
                                                themeType = null;
                                            }
                                        }
                                        i8 = i15;
                                        hVar2 = hVar4;
                                        i3 = i14;
                                        i7 = i12;
                                        str3 = str5;
                                        hVar = hVar3;
                                        bool = bool2;
                                        textStyle = textStyle4;
                                    } else {
                                        aVar = aVar2;
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    i14 = i13;
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i12 = i11;
                            }
                            if ((j3 & j6) != 0) {
                                if (iVar != null) {
                                    observableField3 = iVar.n;
                                } else {
                                    observableField3 = null;
                                }
                                i14 = i13;
                                R(10, observableField3);
                                if (observableField3 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            textStyle4 = textStyle3;
                        }
                        if ((j3 & j7) != 0) {
                            if (iVar != null) {
                                observableInt = iVar.f32448h;
                            } else {
                                observableInt = null;
                            }
                            i12 = i11;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j6) != 0) {
                                if (iVar != null) {
                                    observableField3 = iVar.n;
                                } else {
                                    observableField3 = null;
                                }
                                i14 = i13;
                                R(10, observableField3);
                                if (observableField3 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i12 = i11;
                        }
                        if ((j3 & j6) != 0) {
                            if (iVar != null) {
                                observableField3 = iVar.n;
                            } else {
                                observableField3 = null;
                            }
                            i14 = i13;
                            R(10, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i6 = i9;
                    }
                    if ((j3 & 24704) != 0) {
                        if (iVar != null) {
                            observableField4 = iVar.r;
                        } else {
                            observableField4 = null;
                        }
                        i5 = i10;
                        R(7, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j3 & j8) != 0) {
                            if (iVar != null) {
                                observableInt2 = iVar.f32447g;
                            } else {
                                observableInt2 = null;
                            }
                            textStyle4 = textStyle3;
                            R(8, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j7) != 0) {
                                if (iVar != null) {
                                    observableInt = iVar.f32448h;
                                } else {
                                    observableInt = null;
                                }
                                i12 = i11;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j6) != 0) {
                                    if (iVar != null) {
                                        observableField3 = iVar.n;
                                    } else {
                                        observableField3 = null;
                                    }
                                    i14 = i13;
                                    R(10, observableField3);
                                    if (observableField3 != null) {
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (iVar != null) {
                                            observableField2 = iVar.s;
                                        } else {
                                            observableField2 = null;
                                        }
                                        aVar = aVar2;
                                        R(11, observableField2);
                                        if (observableField2 != null) {
                                        }
                                        if ((j3 & j4) == 0) {
                                            themeType = null;
                                        } else {
                                            if (iVar != null) {
                                                observableField = iVar.o;
                                            } else {
                                                observableField = null;
                                            }
                                            R(12, observableField);
                                            if (observableField != null) {
                                                themeType = (ThemeType) observableField.e();
                                            } else {
                                                themeType = null;
                                            }
                                        }
                                        i8 = i15;
                                        hVar2 = hVar4;
                                        i3 = i14;
                                        i7 = i12;
                                        str3 = str5;
                                        hVar = hVar3;
                                        bool = bool2;
                                        textStyle = textStyle4;
                                    } else {
                                        aVar = aVar2;
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    i14 = i13;
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i12 = i11;
                            }
                            if ((j3 & j6) != 0) {
                                if (iVar != null) {
                                    observableField3 = iVar.n;
                                } else {
                                    observableField3 = null;
                                }
                                i14 = i13;
                                R(10, observableField3);
                                if (observableField3 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            textStyle4 = textStyle3;
                        }
                        if ((j3 & j7) != 0) {
                            if (iVar != null) {
                                observableInt = iVar.f32448h;
                            } else {
                                observableInt = null;
                            }
                            i12 = i11;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j6) != 0) {
                                if (iVar != null) {
                                    observableField3 = iVar.n;
                                } else {
                                    observableField3 = null;
                                }
                                i14 = i13;
                                R(10, observableField3);
                                if (observableField3 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i12 = i11;
                        }
                        if ((j3 & j6) != 0) {
                            if (iVar != null) {
                                observableField3 = iVar.n;
                            } else {
                                observableField3 = null;
                            }
                            i14 = i13;
                            R(10, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i5 = i10;
                    }
                    if ((j3 & j8) != 0) {
                        if (iVar != null) {
                            observableInt2 = iVar.f32447g;
                        } else {
                            observableInt2 = null;
                        }
                        textStyle4 = textStyle3;
                        R(8, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j7) != 0) {
                            if (iVar != null) {
                                observableInt = iVar.f32448h;
                            } else {
                                observableInt = null;
                            }
                            i12 = i11;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j6) != 0) {
                                if (iVar != null) {
                                    observableField3 = iVar.n;
                                } else {
                                    observableField3 = null;
                                }
                                i14 = i13;
                                R(10, observableField3);
                                if (observableField3 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i12 = i11;
                        }
                        if ((j3 & j6) != 0) {
                            if (iVar != null) {
                                observableField3 = iVar.n;
                            } else {
                                observableField3 = null;
                            }
                            i14 = i13;
                            R(10, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        textStyle4 = textStyle3;
                    }
                    if ((j3 & j7) != 0) {
                        if (iVar != null) {
                            observableInt = iVar.f32448h;
                        } else {
                            observableInt = null;
                        }
                        i12 = i11;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j6) != 0) {
                            if (iVar != null) {
                                observableField3 = iVar.n;
                            } else {
                                observableField3 = null;
                            }
                            i14 = i13;
                            R(10, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i12 = i11;
                    }
                    if ((j3 & j6) != 0) {
                        if (iVar != null) {
                            observableField3 = iVar.n;
                        } else {
                            observableField3 = null;
                        }
                        i14 = i13;
                        R(10, observableField3);
                        if (observableField3 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i14 = i13;
                    }
                    if ((j3 & j5) != 0) {
                        if (iVar != null) {
                            observableField2 = iVar.s;
                        } else {
                            observableField2 = null;
                        }
                        aVar = aVar2;
                        R(11, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        aVar = aVar2;
                    }
                    if ((j3 & j4) == 0) {
                        themeType = null;
                    } else {
                        if (iVar != null) {
                            observableField = iVar.o;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            themeType = (ThemeType) observableField.e();
                        } else {
                            themeType = null;
                        }
                    }
                    i8 = i15;
                    hVar2 = hVar4;
                    i3 = i14;
                    i7 = i12;
                    str3 = str5;
                    hVar = hVar3;
                    bool = bool2;
                    textStyle = textStyle4;
                } else {
                    j8 = 24832;
                }
                if ((j2 & 24592) != 0) {
                    if (iVar != null) {
                        observableInt5 = iVar.f32451k;
                    } else {
                        observableInt5 = null;
                    }
                    j3 = j2;
                    R(4, observableInt5);
                    if (observableInt5 != null) {
                    }
                    if ((j3 & 24608) == 0) {
                        i2 = 0;
                    } else {
                        if (iVar != null) {
                            observableInt4 = iVar.t;
                        } else {
                            observableInt4 = null;
                        }
                        R(5, observableInt4);
                        if (observableInt4 != null) {
                            i2 = observableInt4.b;
                        } else {
                            i2 = 0;
                        }
                    }
                    if ((j3 & 24640) != 0) {
                        if (iVar != null) {
                            observableInt3 = iVar.f32449i;
                        } else {
                            observableInt3 = null;
                        }
                        i6 = i9;
                        R(6, observableInt3);
                        if (observableInt3 != null) {
                        }
                        if ((j3 & 24704) != 0) {
                            if (iVar != null) {
                                observableField4 = iVar.r;
                            } else {
                                observableField4 = null;
                            }
                            i5 = i10;
                            R(7, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j3 & j8) != 0) {
                                if (iVar != null) {
                                    observableInt2 = iVar.f32447g;
                                } else {
                                    observableInt2 = null;
                                }
                                textStyle4 = textStyle3;
                                R(8, observableInt2);
                                if (observableInt2 != null) {
                                }
                                if ((j3 & j7) != 0) {
                                    if (iVar != null) {
                                        observableInt = iVar.f32448h;
                                    } else {
                                        observableInt = null;
                                    }
                                    i12 = i11;
                                    R(9, observableInt);
                                    if (observableInt != null) {
                                    }
                                    if ((j3 & j6) != 0) {
                                        if (iVar != null) {
                                            observableField3 = iVar.n;
                                        } else {
                                            observableField3 = null;
                                        }
                                        i14 = i13;
                                        R(10, observableField3);
                                        if (observableField3 != null) {
                                        }
                                        if ((j3 & j5) != 0) {
                                            if (iVar != null) {
                                                observableField2 = iVar.s;
                                            } else {
                                                observableField2 = null;
                                            }
                                            aVar = aVar2;
                                            R(11, observableField2);
                                            if (observableField2 != null) {
                                            }
                                            if ((j3 & j4) == 0) {
                                                themeType = null;
                                            } else {
                                                if (iVar != null) {
                                                    observableField = iVar.o;
                                                } else {
                                                    observableField = null;
                                                }
                                                R(12, observableField);
                                                if (observableField != null) {
                                                    themeType = (ThemeType) observableField.e();
                                                } else {
                                                    themeType = null;
                                                }
                                            }
                                            i8 = i15;
                                            hVar2 = hVar4;
                                            i3 = i14;
                                            i7 = i12;
                                            str3 = str5;
                                            hVar = hVar3;
                                            bool = bool2;
                                            textStyle = textStyle4;
                                        } else {
                                            aVar = aVar2;
                                        }
                                        if ((j3 & j4) == 0) {
                                            themeType = null;
                                        } else {
                                            if (iVar != null) {
                                                observableField = iVar.o;
                                            } else {
                                                observableField = null;
                                            }
                                            R(12, observableField);
                                            if (observableField != null) {
                                                themeType = (ThemeType) observableField.e();
                                            } else {
                                                themeType = null;
                                            }
                                        }
                                        i8 = i15;
                                        hVar2 = hVar4;
                                        i3 = i14;
                                        i7 = i12;
                                        str3 = str5;
                                        hVar = hVar3;
                                        bool = bool2;
                                        textStyle = textStyle4;
                                    } else {
                                        i14 = i13;
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (iVar != null) {
                                            observableField2 = iVar.s;
                                        } else {
                                            observableField2 = null;
                                        }
                                        aVar = aVar2;
                                        R(11, observableField2);
                                        if (observableField2 != null) {
                                        }
                                        if ((j3 & j4) == 0) {
                                            themeType = null;
                                        } else {
                                            if (iVar != null) {
                                                observableField = iVar.o;
                                            } else {
                                                observableField = null;
                                            }
                                            R(12, observableField);
                                            if (observableField != null) {
                                                themeType = (ThemeType) observableField.e();
                                            } else {
                                                themeType = null;
                                            }
                                        }
                                        i8 = i15;
                                        hVar2 = hVar4;
                                        i3 = i14;
                                        i7 = i12;
                                        str3 = str5;
                                        hVar = hVar3;
                                        bool = bool2;
                                        textStyle = textStyle4;
                                    } else {
                                        aVar = aVar2;
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    i12 = i11;
                                }
                                if ((j3 & j6) != 0) {
                                    if (iVar != null) {
                                        observableField3 = iVar.n;
                                    } else {
                                        observableField3 = null;
                                    }
                                    i14 = i13;
                                    R(10, observableField3);
                                    if (observableField3 != null) {
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (iVar != null) {
                                            observableField2 = iVar.s;
                                        } else {
                                            observableField2 = null;
                                        }
                                        aVar = aVar2;
                                        R(11, observableField2);
                                        if (observableField2 != null) {
                                        }
                                        if ((j3 & j4) == 0) {
                                            themeType = null;
                                        } else {
                                            if (iVar != null) {
                                                observableField = iVar.o;
                                            } else {
                                                observableField = null;
                                            }
                                            R(12, observableField);
                                            if (observableField != null) {
                                                themeType = (ThemeType) observableField.e();
                                            } else {
                                                themeType = null;
                                            }
                                        }
                                        i8 = i15;
                                        hVar2 = hVar4;
                                        i3 = i14;
                                        i7 = i12;
                                        str3 = str5;
                                        hVar = hVar3;
                                        bool = bool2;
                                        textStyle = textStyle4;
                                    } else {
                                        aVar = aVar2;
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    i14 = i13;
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                textStyle4 = textStyle3;
                            }
                            if ((j3 & j7) != 0) {
                                if (iVar != null) {
                                    observableInt = iVar.f32448h;
                                } else {
                                    observableInt = null;
                                }
                                i12 = i11;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j6) != 0) {
                                    if (iVar != null) {
                                        observableField3 = iVar.n;
                                    } else {
                                        observableField3 = null;
                                    }
                                    i14 = i13;
                                    R(10, observableField3);
                                    if (observableField3 != null) {
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (iVar != null) {
                                            observableField2 = iVar.s;
                                        } else {
                                            observableField2 = null;
                                        }
                                        aVar = aVar2;
                                        R(11, observableField2);
                                        if (observableField2 != null) {
                                        }
                                        if ((j3 & j4) == 0) {
                                            themeType = null;
                                        } else {
                                            if (iVar != null) {
                                                observableField = iVar.o;
                                            } else {
                                                observableField = null;
                                            }
                                            R(12, observableField);
                                            if (observableField != null) {
                                                themeType = (ThemeType) observableField.e();
                                            } else {
                                                themeType = null;
                                            }
                                        }
                                        i8 = i15;
                                        hVar2 = hVar4;
                                        i3 = i14;
                                        i7 = i12;
                                        str3 = str5;
                                        hVar = hVar3;
                                        bool = bool2;
                                        textStyle = textStyle4;
                                    } else {
                                        aVar = aVar2;
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    i14 = i13;
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i12 = i11;
                            }
                            if ((j3 & j6) != 0) {
                                if (iVar != null) {
                                    observableField3 = iVar.n;
                                } else {
                                    observableField3 = null;
                                }
                                i14 = i13;
                                R(10, observableField3);
                                if (observableField3 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i5 = i10;
                        }
                        if ((j3 & j8) != 0) {
                            if (iVar != null) {
                                observableInt2 = iVar.f32447g;
                            } else {
                                observableInt2 = null;
                            }
                            textStyle4 = textStyle3;
                            R(8, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j7) != 0) {
                                if (iVar != null) {
                                    observableInt = iVar.f32448h;
                                } else {
                                    observableInt = null;
                                }
                                i12 = i11;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j6) != 0) {
                                    if (iVar != null) {
                                        observableField3 = iVar.n;
                                    } else {
                                        observableField3 = null;
                                    }
                                    i14 = i13;
                                    R(10, observableField3);
                                    if (observableField3 != null) {
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (iVar != null) {
                                            observableField2 = iVar.s;
                                        } else {
                                            observableField2 = null;
                                        }
                                        aVar = aVar2;
                                        R(11, observableField2);
                                        if (observableField2 != null) {
                                        }
                                        if ((j3 & j4) == 0) {
                                            themeType = null;
                                        } else {
                                            if (iVar != null) {
                                                observableField = iVar.o;
                                            } else {
                                                observableField = null;
                                            }
                                            R(12, observableField);
                                            if (observableField != null) {
                                                themeType = (ThemeType) observableField.e();
                                            } else {
                                                themeType = null;
                                            }
                                        }
                                        i8 = i15;
                                        hVar2 = hVar4;
                                        i3 = i14;
                                        i7 = i12;
                                        str3 = str5;
                                        hVar = hVar3;
                                        bool = bool2;
                                        textStyle = textStyle4;
                                    } else {
                                        aVar = aVar2;
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    i14 = i13;
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i12 = i11;
                            }
                            if ((j3 & j6) != 0) {
                                if (iVar != null) {
                                    observableField3 = iVar.n;
                                } else {
                                    observableField3 = null;
                                }
                                i14 = i13;
                                R(10, observableField3);
                                if (observableField3 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            textStyle4 = textStyle3;
                        }
                        if ((j3 & j7) != 0) {
                            if (iVar != null) {
                                observableInt = iVar.f32448h;
                            } else {
                                observableInt = null;
                            }
                            i12 = i11;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j6) != 0) {
                                if (iVar != null) {
                                    observableField3 = iVar.n;
                                } else {
                                    observableField3 = null;
                                }
                                i14 = i13;
                                R(10, observableField3);
                                if (observableField3 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i12 = i11;
                        }
                        if ((j3 & j6) != 0) {
                            if (iVar != null) {
                                observableField3 = iVar.n;
                            } else {
                                observableField3 = null;
                            }
                            i14 = i13;
                            R(10, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i6 = i9;
                    }
                    if ((j3 & 24704) != 0) {
                        if (iVar != null) {
                            observableField4 = iVar.r;
                        } else {
                            observableField4 = null;
                        }
                        i5 = i10;
                        R(7, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j3 & j8) != 0) {
                            if (iVar != null) {
                                observableInt2 = iVar.f32447g;
                            } else {
                                observableInt2 = null;
                            }
                            textStyle4 = textStyle3;
                            R(8, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j7) != 0) {
                                if (iVar != null) {
                                    observableInt = iVar.f32448h;
                                } else {
                                    observableInt = null;
                                }
                                i12 = i11;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j6) != 0) {
                                    if (iVar != null) {
                                        observableField3 = iVar.n;
                                    } else {
                                        observableField3 = null;
                                    }
                                    i14 = i13;
                                    R(10, observableField3);
                                    if (observableField3 != null) {
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (iVar != null) {
                                            observableField2 = iVar.s;
                                        } else {
                                            observableField2 = null;
                                        }
                                        aVar = aVar2;
                                        R(11, observableField2);
                                        if (observableField2 != null) {
                                        }
                                        if ((j3 & j4) == 0) {
                                            themeType = null;
                                        } else {
                                            if (iVar != null) {
                                                observableField = iVar.o;
                                            } else {
                                                observableField = null;
                                            }
                                            R(12, observableField);
                                            if (observableField != null) {
                                                themeType = (ThemeType) observableField.e();
                                            } else {
                                                themeType = null;
                                            }
                                        }
                                        i8 = i15;
                                        hVar2 = hVar4;
                                        i3 = i14;
                                        i7 = i12;
                                        str3 = str5;
                                        hVar = hVar3;
                                        bool = bool2;
                                        textStyle = textStyle4;
                                    } else {
                                        aVar = aVar2;
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    i14 = i13;
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i12 = i11;
                            }
                            if ((j3 & j6) != 0) {
                                if (iVar != null) {
                                    observableField3 = iVar.n;
                                } else {
                                    observableField3 = null;
                                }
                                i14 = i13;
                                R(10, observableField3);
                                if (observableField3 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            textStyle4 = textStyle3;
                        }
                        if ((j3 & j7) != 0) {
                            if (iVar != null) {
                                observableInt = iVar.f32448h;
                            } else {
                                observableInt = null;
                            }
                            i12 = i11;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j6) != 0) {
                                if (iVar != null) {
                                    observableField3 = iVar.n;
                                } else {
                                    observableField3 = null;
                                }
                                i14 = i13;
                                R(10, observableField3);
                                if (observableField3 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i12 = i11;
                        }
                        if ((j3 & j6) != 0) {
                            if (iVar != null) {
                                observableField3 = iVar.n;
                            } else {
                                observableField3 = null;
                            }
                            i14 = i13;
                            R(10, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i5 = i10;
                    }
                    if ((j3 & j8) != 0) {
                        if (iVar != null) {
                            observableInt2 = iVar.f32447g;
                        } else {
                            observableInt2 = null;
                        }
                        textStyle4 = textStyle3;
                        R(8, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j7) != 0) {
                            if (iVar != null) {
                                observableInt = iVar.f32448h;
                            } else {
                                observableInt = null;
                            }
                            i12 = i11;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j6) != 0) {
                                if (iVar != null) {
                                    observableField3 = iVar.n;
                                } else {
                                    observableField3 = null;
                                }
                                i14 = i13;
                                R(10, observableField3);
                                if (observableField3 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i12 = i11;
                        }
                        if ((j3 & j6) != 0) {
                            if (iVar != null) {
                                observableField3 = iVar.n;
                            } else {
                                observableField3 = null;
                            }
                            i14 = i13;
                            R(10, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        textStyle4 = textStyle3;
                    }
                    if ((j3 & j7) != 0) {
                        if (iVar != null) {
                            observableInt = iVar.f32448h;
                        } else {
                            observableInt = null;
                        }
                        i12 = i11;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j6) != 0) {
                            if (iVar != null) {
                                observableField3 = iVar.n;
                            } else {
                                observableField3 = null;
                            }
                            i14 = i13;
                            R(10, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i12 = i11;
                    }
                    if ((j3 & j6) != 0) {
                        if (iVar != null) {
                            observableField3 = iVar.n;
                        } else {
                            observableField3 = null;
                        }
                        i14 = i13;
                        R(10, observableField3);
                        if (observableField3 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i14 = i13;
                    }
                    if ((j3 & j5) != 0) {
                        if (iVar != null) {
                            observableField2 = iVar.s;
                        } else {
                            observableField2 = null;
                        }
                        aVar = aVar2;
                        R(11, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        aVar = aVar2;
                    }
                    if ((j3 & j4) == 0) {
                        themeType = null;
                    } else {
                        if (iVar != null) {
                            observableField = iVar.o;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            themeType = (ThemeType) observableField.e();
                        } else {
                            themeType = null;
                        }
                    }
                    i8 = i15;
                    hVar2 = hVar4;
                    i3 = i14;
                    i7 = i12;
                    str3 = str5;
                    hVar = hVar3;
                    bool = bool2;
                    textStyle = textStyle4;
                } else {
                    j3 = j2;
                }
                if ((j3 & 24608) == 0) {
                    i2 = 0;
                } else {
                    if (iVar != null) {
                        observableInt4 = iVar.t;
                    } else {
                        observableInt4 = null;
                    }
                    R(5, observableInt4);
                    if (observableInt4 != null) {
                        i2 = observableInt4.b;
                    } else {
                        i2 = 0;
                    }
                }
                if ((j3 & 24640) != 0) {
                    if (iVar != null) {
                        observableInt3 = iVar.f32449i;
                    } else {
                        observableInt3 = null;
                    }
                    i6 = i9;
                    R(6, observableInt3);
                    if (observableInt3 != null) {
                    }
                    if ((j3 & 24704) != 0) {
                        if (iVar != null) {
                            observableField4 = iVar.r;
                        } else {
                            observableField4 = null;
                        }
                        i5 = i10;
                        R(7, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j3 & j8) != 0) {
                            if (iVar != null) {
                                observableInt2 = iVar.f32447g;
                            } else {
                                observableInt2 = null;
                            }
                            textStyle4 = textStyle3;
                            R(8, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j7) != 0) {
                                if (iVar != null) {
                                    observableInt = iVar.f32448h;
                                } else {
                                    observableInt = null;
                                }
                                i12 = i11;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j6) != 0) {
                                    if (iVar != null) {
                                        observableField3 = iVar.n;
                                    } else {
                                        observableField3 = null;
                                    }
                                    i14 = i13;
                                    R(10, observableField3);
                                    if (observableField3 != null) {
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (iVar != null) {
                                            observableField2 = iVar.s;
                                        } else {
                                            observableField2 = null;
                                        }
                                        aVar = aVar2;
                                        R(11, observableField2);
                                        if (observableField2 != null) {
                                        }
                                        if ((j3 & j4) == 0) {
                                            themeType = null;
                                        } else {
                                            if (iVar != null) {
                                                observableField = iVar.o;
                                            } else {
                                                observableField = null;
                                            }
                                            R(12, observableField);
                                            if (observableField != null) {
                                                themeType = (ThemeType) observableField.e();
                                            } else {
                                                themeType = null;
                                            }
                                        }
                                        i8 = i15;
                                        hVar2 = hVar4;
                                        i3 = i14;
                                        i7 = i12;
                                        str3 = str5;
                                        hVar = hVar3;
                                        bool = bool2;
                                        textStyle = textStyle4;
                                    } else {
                                        aVar = aVar2;
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    i14 = i13;
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i12 = i11;
                            }
                            if ((j3 & j6) != 0) {
                                if (iVar != null) {
                                    observableField3 = iVar.n;
                                } else {
                                    observableField3 = null;
                                }
                                i14 = i13;
                                R(10, observableField3);
                                if (observableField3 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            textStyle4 = textStyle3;
                        }
                        if ((j3 & j7) != 0) {
                            if (iVar != null) {
                                observableInt = iVar.f32448h;
                            } else {
                                observableInt = null;
                            }
                            i12 = i11;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j6) != 0) {
                                if (iVar != null) {
                                    observableField3 = iVar.n;
                                } else {
                                    observableField3 = null;
                                }
                                i14 = i13;
                                R(10, observableField3);
                                if (observableField3 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i12 = i11;
                        }
                        if ((j3 & j6) != 0) {
                            if (iVar != null) {
                                observableField3 = iVar.n;
                            } else {
                                observableField3 = null;
                            }
                            i14 = i13;
                            R(10, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i5 = i10;
                    }
                    if ((j3 & j8) != 0) {
                        if (iVar != null) {
                            observableInt2 = iVar.f32447g;
                        } else {
                            observableInt2 = null;
                        }
                        textStyle4 = textStyle3;
                        R(8, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j7) != 0) {
                            if (iVar != null) {
                                observableInt = iVar.f32448h;
                            } else {
                                observableInt = null;
                            }
                            i12 = i11;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j6) != 0) {
                                if (iVar != null) {
                                    observableField3 = iVar.n;
                                } else {
                                    observableField3 = null;
                                }
                                i14 = i13;
                                R(10, observableField3);
                                if (observableField3 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i12 = i11;
                        }
                        if ((j3 & j6) != 0) {
                            if (iVar != null) {
                                observableField3 = iVar.n;
                            } else {
                                observableField3 = null;
                            }
                            i14 = i13;
                            R(10, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        textStyle4 = textStyle3;
                    }
                    if ((j3 & j7) != 0) {
                        if (iVar != null) {
                            observableInt = iVar.f32448h;
                        } else {
                            observableInt = null;
                        }
                        i12 = i11;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j6) != 0) {
                            if (iVar != null) {
                                observableField3 = iVar.n;
                            } else {
                                observableField3 = null;
                            }
                            i14 = i13;
                            R(10, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i12 = i11;
                    }
                    if ((j3 & j6) != 0) {
                        if (iVar != null) {
                            observableField3 = iVar.n;
                        } else {
                            observableField3 = null;
                        }
                        i14 = i13;
                        R(10, observableField3);
                        if (observableField3 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i14 = i13;
                    }
                    if ((j3 & j5) != 0) {
                        if (iVar != null) {
                            observableField2 = iVar.s;
                        } else {
                            observableField2 = null;
                        }
                        aVar = aVar2;
                        R(11, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        aVar = aVar2;
                    }
                    if ((j3 & j4) == 0) {
                        themeType = null;
                    } else {
                        if (iVar != null) {
                            observableField = iVar.o;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            themeType = (ThemeType) observableField.e();
                        } else {
                            themeType = null;
                        }
                    }
                    i8 = i15;
                    hVar2 = hVar4;
                    i3 = i14;
                    i7 = i12;
                    str3 = str5;
                    hVar = hVar3;
                    bool = bool2;
                    textStyle = textStyle4;
                } else {
                    i6 = i9;
                }
                if ((j3 & 24704) != 0) {
                    if (iVar != null) {
                        observableField4 = iVar.r;
                    } else {
                        observableField4 = null;
                    }
                    i5 = i10;
                    R(7, observableField4);
                    if (observableField4 != null) {
                    }
                    if ((j3 & j8) != 0) {
                        if (iVar != null) {
                            observableInt2 = iVar.f32447g;
                        } else {
                            observableInt2 = null;
                        }
                        textStyle4 = textStyle3;
                        R(8, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j7) != 0) {
                            if (iVar != null) {
                                observableInt = iVar.f32448h;
                            } else {
                                observableInt = null;
                            }
                            i12 = i11;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j6) != 0) {
                                if (iVar != null) {
                                    observableField3 = iVar.n;
                                } else {
                                    observableField3 = null;
                                }
                                i14 = i13;
                                R(10, observableField3);
                                if (observableField3 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i12 = i11;
                        }
                        if ((j3 & j6) != 0) {
                            if (iVar != null) {
                                observableField3 = iVar.n;
                            } else {
                                observableField3 = null;
                            }
                            i14 = i13;
                            R(10, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        textStyle4 = textStyle3;
                    }
                    if ((j3 & j7) != 0) {
                        if (iVar != null) {
                            observableInt = iVar.f32448h;
                        } else {
                            observableInt = null;
                        }
                        i12 = i11;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j6) != 0) {
                            if (iVar != null) {
                                observableField3 = iVar.n;
                            } else {
                                observableField3 = null;
                            }
                            i14 = i13;
                            R(10, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i12 = i11;
                    }
                    if ((j3 & j6) != 0) {
                        if (iVar != null) {
                            observableField3 = iVar.n;
                        } else {
                            observableField3 = null;
                        }
                        i14 = i13;
                        R(10, observableField3);
                        if (observableField3 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i14 = i13;
                    }
                    if ((j3 & j5) != 0) {
                        if (iVar != null) {
                            observableField2 = iVar.s;
                        } else {
                            observableField2 = null;
                        }
                        aVar = aVar2;
                        R(11, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        aVar = aVar2;
                    }
                    if ((j3 & j4) == 0) {
                        themeType = null;
                    } else {
                        if (iVar != null) {
                            observableField = iVar.o;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            themeType = (ThemeType) observableField.e();
                        } else {
                            themeType = null;
                        }
                    }
                    i8 = i15;
                    hVar2 = hVar4;
                    i3 = i14;
                    i7 = i12;
                    str3 = str5;
                    hVar = hVar3;
                    bool = bool2;
                    textStyle = textStyle4;
                } else {
                    i5 = i10;
                }
                if ((j3 & j8) != 0) {
                    if (iVar != null) {
                        observableInt2 = iVar.f32447g;
                    } else {
                        observableInt2 = null;
                    }
                    textStyle4 = textStyle3;
                    R(8, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j3 & j7) != 0) {
                        if (iVar != null) {
                            observableInt = iVar.f32448h;
                        } else {
                            observableInt = null;
                        }
                        i12 = i11;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j6) != 0) {
                            if (iVar != null) {
                                observableField3 = iVar.n;
                            } else {
                                observableField3 = null;
                            }
                            i14 = i13;
                            R(10, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i12 = i11;
                    }
                    if ((j3 & j6) != 0) {
                        if (iVar != null) {
                            observableField3 = iVar.n;
                        } else {
                            observableField3 = null;
                        }
                        i14 = i13;
                        R(10, observableField3);
                        if (observableField3 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i14 = i13;
                    }
                    if ((j3 & j5) != 0) {
                        if (iVar != null) {
                            observableField2 = iVar.s;
                        } else {
                            observableField2 = null;
                        }
                        aVar = aVar2;
                        R(11, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        aVar = aVar2;
                    }
                    if ((j3 & j4) == 0) {
                        themeType = null;
                    } else {
                        if (iVar != null) {
                            observableField = iVar.o;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            themeType = (ThemeType) observableField.e();
                        } else {
                            themeType = null;
                        }
                    }
                    i8 = i15;
                    hVar2 = hVar4;
                    i3 = i14;
                    i7 = i12;
                    str3 = str5;
                    hVar = hVar3;
                    bool = bool2;
                    textStyle = textStyle4;
                } else {
                    textStyle4 = textStyle3;
                }
                if ((j3 & j7) != 0) {
                    if (iVar != null) {
                        observableInt = iVar.f32448h;
                    } else {
                        observableInt = null;
                    }
                    i12 = i11;
                    R(9, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j3 & j6) != 0) {
                        if (iVar != null) {
                            observableField3 = iVar.n;
                        } else {
                            observableField3 = null;
                        }
                        i14 = i13;
                        R(10, observableField3);
                        if (observableField3 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i14 = i13;
                    }
                    if ((j3 & j5) != 0) {
                        if (iVar != null) {
                            observableField2 = iVar.s;
                        } else {
                            observableField2 = null;
                        }
                        aVar = aVar2;
                        R(11, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        aVar = aVar2;
                    }
                    if ((j3 & j4) == 0) {
                        themeType = null;
                    } else {
                        if (iVar != null) {
                            observableField = iVar.o;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            themeType = (ThemeType) observableField.e();
                        } else {
                            themeType = null;
                        }
                    }
                    i8 = i15;
                    hVar2 = hVar4;
                    i3 = i14;
                    i7 = i12;
                    str3 = str5;
                    hVar = hVar3;
                    bool = bool2;
                    textStyle = textStyle4;
                } else {
                    i12 = i11;
                }
                if ((j3 & j6) != 0) {
                    if (iVar != null) {
                        observableField3 = iVar.n;
                    } else {
                        observableField3 = null;
                    }
                    i14 = i13;
                    R(10, observableField3);
                    if (observableField3 != null) {
                    }
                    if ((j3 & j5) != 0) {
                        if (iVar != null) {
                            observableField2 = iVar.s;
                        } else {
                            observableField2 = null;
                        }
                        aVar = aVar2;
                        R(11, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        aVar = aVar2;
                    }
                    if ((j3 & j4) == 0) {
                        themeType = null;
                    } else {
                        if (iVar != null) {
                            observableField = iVar.o;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            themeType = (ThemeType) observableField.e();
                        } else {
                            themeType = null;
                        }
                    }
                    i8 = i15;
                    hVar2 = hVar4;
                    i3 = i14;
                    i7 = i12;
                    str3 = str5;
                    hVar = hVar3;
                    bool = bool2;
                    textStyle = textStyle4;
                } else {
                    i14 = i13;
                }
                if ((j3 & j5) != 0) {
                    if (iVar != null) {
                        observableField2 = iVar.s;
                    } else {
                        observableField2 = null;
                    }
                    aVar = aVar2;
                    R(11, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j3 & j4) == 0) {
                        themeType = null;
                    } else {
                        if (iVar != null) {
                            observableField = iVar.o;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            themeType = (ThemeType) observableField.e();
                        } else {
                            themeType = null;
                        }
                    }
                    i8 = i15;
                    hVar2 = hVar4;
                    i3 = i14;
                    i7 = i12;
                    str3 = str5;
                    hVar = hVar3;
                    bool = bool2;
                    textStyle = textStyle4;
                } else {
                    aVar = aVar2;
                }
                if ((j3 & j4) == 0) {
                    themeType = null;
                } else {
                    if (iVar != null) {
                        observableField = iVar.o;
                    } else {
                        observableField = null;
                    }
                    R(12, observableField);
                    if (observableField != null) {
                        themeType = (ThemeType) observableField.e();
                    } else {
                        themeType = null;
                    }
                }
                i8 = i15;
                hVar2 = hVar4;
                i3 = i14;
                i7 = i12;
                str3 = str5;
                hVar = hVar3;
                bool = bool2;
                textStyle = textStyle4;
            } else {
                j7 = 25088;
            }
            if ((j2 & 24580) == 0) {
                str = null;
            } else {
                if (iVar != null) {
                    observableField5 = iVar.p;
                } else {
                    observableField5 = null;
                }
                R(2, observableField5);
                if (observableField5 != null) {
                    str = (String) observableField5.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 24584) != 0) {
                if (iVar != null) {
                    observableInt6 = iVar.f32446f;
                } else {
                    observableInt6 = null;
                }
                j8 = 24832;
                R(3, observableInt6);
                if (observableInt6 != null) {
                }
                if ((j2 & 24592) != 0) {
                    if (iVar != null) {
                        observableInt5 = iVar.f32451k;
                    } else {
                        observableInt5 = null;
                    }
                    j3 = j2;
                    R(4, observableInt5);
                    if (observableInt5 != null) {
                    }
                    if ((j3 & 24608) == 0) {
                        i2 = 0;
                    } else {
                        if (iVar != null) {
                            observableInt4 = iVar.t;
                        } else {
                            observableInt4 = null;
                        }
                        R(5, observableInt4);
                        if (observableInt4 != null) {
                            i2 = observableInt4.b;
                        } else {
                            i2 = 0;
                        }
                    }
                    if ((j3 & 24640) != 0) {
                        if (iVar != null) {
                            observableInt3 = iVar.f32449i;
                        } else {
                            observableInt3 = null;
                        }
                        i6 = i9;
                        R(6, observableInt3);
                        if (observableInt3 != null) {
                        }
                        if ((j3 & 24704) != 0) {
                            if (iVar != null) {
                                observableField4 = iVar.r;
                            } else {
                                observableField4 = null;
                            }
                            i5 = i10;
                            R(7, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j3 & j8) != 0) {
                                if (iVar != null) {
                                    observableInt2 = iVar.f32447g;
                                } else {
                                    observableInt2 = null;
                                }
                                textStyle4 = textStyle3;
                                R(8, observableInt2);
                                if (observableInt2 != null) {
                                }
                                if ((j3 & j7) != 0) {
                                    if (iVar != null) {
                                        observableInt = iVar.f32448h;
                                    } else {
                                        observableInt = null;
                                    }
                                    i12 = i11;
                                    R(9, observableInt);
                                    if (observableInt != null) {
                                    }
                                    if ((j3 & j6) != 0) {
                                        if (iVar != null) {
                                            observableField3 = iVar.n;
                                        } else {
                                            observableField3 = null;
                                        }
                                        i14 = i13;
                                        R(10, observableField3);
                                        if (observableField3 != null) {
                                        }
                                        if ((j3 & j5) != 0) {
                                            if (iVar != null) {
                                                observableField2 = iVar.s;
                                            } else {
                                                observableField2 = null;
                                            }
                                            aVar = aVar2;
                                            R(11, observableField2);
                                            if (observableField2 != null) {
                                            }
                                            if ((j3 & j4) == 0) {
                                                themeType = null;
                                            } else {
                                                if (iVar != null) {
                                                    observableField = iVar.o;
                                                } else {
                                                    observableField = null;
                                                }
                                                R(12, observableField);
                                                if (observableField != null) {
                                                    themeType = (ThemeType) observableField.e();
                                                } else {
                                                    themeType = null;
                                                }
                                            }
                                            i8 = i15;
                                            hVar2 = hVar4;
                                            i3 = i14;
                                            i7 = i12;
                                            str3 = str5;
                                            hVar = hVar3;
                                            bool = bool2;
                                            textStyle = textStyle4;
                                        } else {
                                            aVar = aVar2;
                                        }
                                        if ((j3 & j4) == 0) {
                                            themeType = null;
                                        } else {
                                            if (iVar != null) {
                                                observableField = iVar.o;
                                            } else {
                                                observableField = null;
                                            }
                                            R(12, observableField);
                                            if (observableField != null) {
                                                themeType = (ThemeType) observableField.e();
                                            } else {
                                                themeType = null;
                                            }
                                        }
                                        i8 = i15;
                                        hVar2 = hVar4;
                                        i3 = i14;
                                        i7 = i12;
                                        str3 = str5;
                                        hVar = hVar3;
                                        bool = bool2;
                                        textStyle = textStyle4;
                                    } else {
                                        i14 = i13;
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (iVar != null) {
                                            observableField2 = iVar.s;
                                        } else {
                                            observableField2 = null;
                                        }
                                        aVar = aVar2;
                                        R(11, observableField2);
                                        if (observableField2 != null) {
                                        }
                                        if ((j3 & j4) == 0) {
                                            themeType = null;
                                        } else {
                                            if (iVar != null) {
                                                observableField = iVar.o;
                                            } else {
                                                observableField = null;
                                            }
                                            R(12, observableField);
                                            if (observableField != null) {
                                                themeType = (ThemeType) observableField.e();
                                            } else {
                                                themeType = null;
                                            }
                                        }
                                        i8 = i15;
                                        hVar2 = hVar4;
                                        i3 = i14;
                                        i7 = i12;
                                        str3 = str5;
                                        hVar = hVar3;
                                        bool = bool2;
                                        textStyle = textStyle4;
                                    } else {
                                        aVar = aVar2;
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    i12 = i11;
                                }
                                if ((j3 & j6) != 0) {
                                    if (iVar != null) {
                                        observableField3 = iVar.n;
                                    } else {
                                        observableField3 = null;
                                    }
                                    i14 = i13;
                                    R(10, observableField3);
                                    if (observableField3 != null) {
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (iVar != null) {
                                            observableField2 = iVar.s;
                                        } else {
                                            observableField2 = null;
                                        }
                                        aVar = aVar2;
                                        R(11, observableField2);
                                        if (observableField2 != null) {
                                        }
                                        if ((j3 & j4) == 0) {
                                            themeType = null;
                                        } else {
                                            if (iVar != null) {
                                                observableField = iVar.o;
                                            } else {
                                                observableField = null;
                                            }
                                            R(12, observableField);
                                            if (observableField != null) {
                                                themeType = (ThemeType) observableField.e();
                                            } else {
                                                themeType = null;
                                            }
                                        }
                                        i8 = i15;
                                        hVar2 = hVar4;
                                        i3 = i14;
                                        i7 = i12;
                                        str3 = str5;
                                        hVar = hVar3;
                                        bool = bool2;
                                        textStyle = textStyle4;
                                    } else {
                                        aVar = aVar2;
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    i14 = i13;
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                textStyle4 = textStyle3;
                            }
                            if ((j3 & j7) != 0) {
                                if (iVar != null) {
                                    observableInt = iVar.f32448h;
                                } else {
                                    observableInt = null;
                                }
                                i12 = i11;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j6) != 0) {
                                    if (iVar != null) {
                                        observableField3 = iVar.n;
                                    } else {
                                        observableField3 = null;
                                    }
                                    i14 = i13;
                                    R(10, observableField3);
                                    if (observableField3 != null) {
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (iVar != null) {
                                            observableField2 = iVar.s;
                                        } else {
                                            observableField2 = null;
                                        }
                                        aVar = aVar2;
                                        R(11, observableField2);
                                        if (observableField2 != null) {
                                        }
                                        if ((j3 & j4) == 0) {
                                            themeType = null;
                                        } else {
                                            if (iVar != null) {
                                                observableField = iVar.o;
                                            } else {
                                                observableField = null;
                                            }
                                            R(12, observableField);
                                            if (observableField != null) {
                                                themeType = (ThemeType) observableField.e();
                                            } else {
                                                themeType = null;
                                            }
                                        }
                                        i8 = i15;
                                        hVar2 = hVar4;
                                        i3 = i14;
                                        i7 = i12;
                                        str3 = str5;
                                        hVar = hVar3;
                                        bool = bool2;
                                        textStyle = textStyle4;
                                    } else {
                                        aVar = aVar2;
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    i14 = i13;
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i12 = i11;
                            }
                            if ((j3 & j6) != 0) {
                                if (iVar != null) {
                                    observableField3 = iVar.n;
                                } else {
                                    observableField3 = null;
                                }
                                i14 = i13;
                                R(10, observableField3);
                                if (observableField3 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i5 = i10;
                        }
                        if ((j3 & j8) != 0) {
                            if (iVar != null) {
                                observableInt2 = iVar.f32447g;
                            } else {
                                observableInt2 = null;
                            }
                            textStyle4 = textStyle3;
                            R(8, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j7) != 0) {
                                if (iVar != null) {
                                    observableInt = iVar.f32448h;
                                } else {
                                    observableInt = null;
                                }
                                i12 = i11;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j6) != 0) {
                                    if (iVar != null) {
                                        observableField3 = iVar.n;
                                    } else {
                                        observableField3 = null;
                                    }
                                    i14 = i13;
                                    R(10, observableField3);
                                    if (observableField3 != null) {
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (iVar != null) {
                                            observableField2 = iVar.s;
                                        } else {
                                            observableField2 = null;
                                        }
                                        aVar = aVar2;
                                        R(11, observableField2);
                                        if (observableField2 != null) {
                                        }
                                        if ((j3 & j4) == 0) {
                                            themeType = null;
                                        } else {
                                            if (iVar != null) {
                                                observableField = iVar.o;
                                            } else {
                                                observableField = null;
                                            }
                                            R(12, observableField);
                                            if (observableField != null) {
                                                themeType = (ThemeType) observableField.e();
                                            } else {
                                                themeType = null;
                                            }
                                        }
                                        i8 = i15;
                                        hVar2 = hVar4;
                                        i3 = i14;
                                        i7 = i12;
                                        str3 = str5;
                                        hVar = hVar3;
                                        bool = bool2;
                                        textStyle = textStyle4;
                                    } else {
                                        aVar = aVar2;
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    i14 = i13;
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i12 = i11;
                            }
                            if ((j3 & j6) != 0) {
                                if (iVar != null) {
                                    observableField3 = iVar.n;
                                } else {
                                    observableField3 = null;
                                }
                                i14 = i13;
                                R(10, observableField3);
                                if (observableField3 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            textStyle4 = textStyle3;
                        }
                        if ((j3 & j7) != 0) {
                            if (iVar != null) {
                                observableInt = iVar.f32448h;
                            } else {
                                observableInt = null;
                            }
                            i12 = i11;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j6) != 0) {
                                if (iVar != null) {
                                    observableField3 = iVar.n;
                                } else {
                                    observableField3 = null;
                                }
                                i14 = i13;
                                R(10, observableField3);
                                if (observableField3 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i12 = i11;
                        }
                        if ((j3 & j6) != 0) {
                            if (iVar != null) {
                                observableField3 = iVar.n;
                            } else {
                                observableField3 = null;
                            }
                            i14 = i13;
                            R(10, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i6 = i9;
                    }
                    if ((j3 & 24704) != 0) {
                        if (iVar != null) {
                            observableField4 = iVar.r;
                        } else {
                            observableField4 = null;
                        }
                        i5 = i10;
                        R(7, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j3 & j8) != 0) {
                            if (iVar != null) {
                                observableInt2 = iVar.f32447g;
                            } else {
                                observableInt2 = null;
                            }
                            textStyle4 = textStyle3;
                            R(8, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j7) != 0) {
                                if (iVar != null) {
                                    observableInt = iVar.f32448h;
                                } else {
                                    observableInt = null;
                                }
                                i12 = i11;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j6) != 0) {
                                    if (iVar != null) {
                                        observableField3 = iVar.n;
                                    } else {
                                        observableField3 = null;
                                    }
                                    i14 = i13;
                                    R(10, observableField3);
                                    if (observableField3 != null) {
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (iVar != null) {
                                            observableField2 = iVar.s;
                                        } else {
                                            observableField2 = null;
                                        }
                                        aVar = aVar2;
                                        R(11, observableField2);
                                        if (observableField2 != null) {
                                        }
                                        if ((j3 & j4) == 0) {
                                            themeType = null;
                                        } else {
                                            if (iVar != null) {
                                                observableField = iVar.o;
                                            } else {
                                                observableField = null;
                                            }
                                            R(12, observableField);
                                            if (observableField != null) {
                                                themeType = (ThemeType) observableField.e();
                                            } else {
                                                themeType = null;
                                            }
                                        }
                                        i8 = i15;
                                        hVar2 = hVar4;
                                        i3 = i14;
                                        i7 = i12;
                                        str3 = str5;
                                        hVar = hVar3;
                                        bool = bool2;
                                        textStyle = textStyle4;
                                    } else {
                                        aVar = aVar2;
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    i14 = i13;
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i12 = i11;
                            }
                            if ((j3 & j6) != 0) {
                                if (iVar != null) {
                                    observableField3 = iVar.n;
                                } else {
                                    observableField3 = null;
                                }
                                i14 = i13;
                                R(10, observableField3);
                                if (observableField3 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            textStyle4 = textStyle3;
                        }
                        if ((j3 & j7) != 0) {
                            if (iVar != null) {
                                observableInt = iVar.f32448h;
                            } else {
                                observableInt = null;
                            }
                            i12 = i11;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j6) != 0) {
                                if (iVar != null) {
                                    observableField3 = iVar.n;
                                } else {
                                    observableField3 = null;
                                }
                                i14 = i13;
                                R(10, observableField3);
                                if (observableField3 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i12 = i11;
                        }
                        if ((j3 & j6) != 0) {
                            if (iVar != null) {
                                observableField3 = iVar.n;
                            } else {
                                observableField3 = null;
                            }
                            i14 = i13;
                            R(10, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i5 = i10;
                    }
                    if ((j3 & j8) != 0) {
                        if (iVar != null) {
                            observableInt2 = iVar.f32447g;
                        } else {
                            observableInt2 = null;
                        }
                        textStyle4 = textStyle3;
                        R(8, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j7) != 0) {
                            if (iVar != null) {
                                observableInt = iVar.f32448h;
                            } else {
                                observableInt = null;
                            }
                            i12 = i11;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j6) != 0) {
                                if (iVar != null) {
                                    observableField3 = iVar.n;
                                } else {
                                    observableField3 = null;
                                }
                                i14 = i13;
                                R(10, observableField3);
                                if (observableField3 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i12 = i11;
                        }
                        if ((j3 & j6) != 0) {
                            if (iVar != null) {
                                observableField3 = iVar.n;
                            } else {
                                observableField3 = null;
                            }
                            i14 = i13;
                            R(10, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        textStyle4 = textStyle3;
                    }
                    if ((j3 & j7) != 0) {
                        if (iVar != null) {
                            observableInt = iVar.f32448h;
                        } else {
                            observableInt = null;
                        }
                        i12 = i11;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j6) != 0) {
                            if (iVar != null) {
                                observableField3 = iVar.n;
                            } else {
                                observableField3 = null;
                            }
                            i14 = i13;
                            R(10, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i12 = i11;
                    }
                    if ((j3 & j6) != 0) {
                        if (iVar != null) {
                            observableField3 = iVar.n;
                        } else {
                            observableField3 = null;
                        }
                        i14 = i13;
                        R(10, observableField3);
                        if (observableField3 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i14 = i13;
                    }
                    if ((j3 & j5) != 0) {
                        if (iVar != null) {
                            observableField2 = iVar.s;
                        } else {
                            observableField2 = null;
                        }
                        aVar = aVar2;
                        R(11, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        aVar = aVar2;
                    }
                    if ((j3 & j4) == 0) {
                        themeType = null;
                    } else {
                        if (iVar != null) {
                            observableField = iVar.o;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            themeType = (ThemeType) observableField.e();
                        } else {
                            themeType = null;
                        }
                    }
                    i8 = i15;
                    hVar2 = hVar4;
                    i3 = i14;
                    i7 = i12;
                    str3 = str5;
                    hVar = hVar3;
                    bool = bool2;
                    textStyle = textStyle4;
                } else {
                    j3 = j2;
                }
                if ((j3 & 24608) == 0) {
                    i2 = 0;
                } else {
                    if (iVar != null) {
                        observableInt4 = iVar.t;
                    } else {
                        observableInt4 = null;
                    }
                    R(5, observableInt4);
                    if (observableInt4 != null) {
                        i2 = observableInt4.b;
                    } else {
                        i2 = 0;
                    }
                }
                if ((j3 & 24640) != 0) {
                    if (iVar != null) {
                        observableInt3 = iVar.f32449i;
                    } else {
                        observableInt3 = null;
                    }
                    i6 = i9;
                    R(6, observableInt3);
                    if (observableInt3 != null) {
                    }
                    if ((j3 & 24704) != 0) {
                        if (iVar != null) {
                            observableField4 = iVar.r;
                        } else {
                            observableField4 = null;
                        }
                        i5 = i10;
                        R(7, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j3 & j8) != 0) {
                            if (iVar != null) {
                                observableInt2 = iVar.f32447g;
                            } else {
                                observableInt2 = null;
                            }
                            textStyle4 = textStyle3;
                            R(8, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j7) != 0) {
                                if (iVar != null) {
                                    observableInt = iVar.f32448h;
                                } else {
                                    observableInt = null;
                                }
                                i12 = i11;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j6) != 0) {
                                    if (iVar != null) {
                                        observableField3 = iVar.n;
                                    } else {
                                        observableField3 = null;
                                    }
                                    i14 = i13;
                                    R(10, observableField3);
                                    if (observableField3 != null) {
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (iVar != null) {
                                            observableField2 = iVar.s;
                                        } else {
                                            observableField2 = null;
                                        }
                                        aVar = aVar2;
                                        R(11, observableField2);
                                        if (observableField2 != null) {
                                        }
                                        if ((j3 & j4) == 0) {
                                            themeType = null;
                                        } else {
                                            if (iVar != null) {
                                                observableField = iVar.o;
                                            } else {
                                                observableField = null;
                                            }
                                            R(12, observableField);
                                            if (observableField != null) {
                                                themeType = (ThemeType) observableField.e();
                                            } else {
                                                themeType = null;
                                            }
                                        }
                                        i8 = i15;
                                        hVar2 = hVar4;
                                        i3 = i14;
                                        i7 = i12;
                                        str3 = str5;
                                        hVar = hVar3;
                                        bool = bool2;
                                        textStyle = textStyle4;
                                    } else {
                                        aVar = aVar2;
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    i14 = i13;
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i12 = i11;
                            }
                            if ((j3 & j6) != 0) {
                                if (iVar != null) {
                                    observableField3 = iVar.n;
                                } else {
                                    observableField3 = null;
                                }
                                i14 = i13;
                                R(10, observableField3);
                                if (observableField3 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            textStyle4 = textStyle3;
                        }
                        if ((j3 & j7) != 0) {
                            if (iVar != null) {
                                observableInt = iVar.f32448h;
                            } else {
                                observableInt = null;
                            }
                            i12 = i11;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j6) != 0) {
                                if (iVar != null) {
                                    observableField3 = iVar.n;
                                } else {
                                    observableField3 = null;
                                }
                                i14 = i13;
                                R(10, observableField3);
                                if (observableField3 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i12 = i11;
                        }
                        if ((j3 & j6) != 0) {
                            if (iVar != null) {
                                observableField3 = iVar.n;
                            } else {
                                observableField3 = null;
                            }
                            i14 = i13;
                            R(10, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i5 = i10;
                    }
                    if ((j3 & j8) != 0) {
                        if (iVar != null) {
                            observableInt2 = iVar.f32447g;
                        } else {
                            observableInt2 = null;
                        }
                        textStyle4 = textStyle3;
                        R(8, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j7) != 0) {
                            if (iVar != null) {
                                observableInt = iVar.f32448h;
                            } else {
                                observableInt = null;
                            }
                            i12 = i11;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j6) != 0) {
                                if (iVar != null) {
                                    observableField3 = iVar.n;
                                } else {
                                    observableField3 = null;
                                }
                                i14 = i13;
                                R(10, observableField3);
                                if (observableField3 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i12 = i11;
                        }
                        if ((j3 & j6) != 0) {
                            if (iVar != null) {
                                observableField3 = iVar.n;
                            } else {
                                observableField3 = null;
                            }
                            i14 = i13;
                            R(10, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        textStyle4 = textStyle3;
                    }
                    if ((j3 & j7) != 0) {
                        if (iVar != null) {
                            observableInt = iVar.f32448h;
                        } else {
                            observableInt = null;
                        }
                        i12 = i11;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j6) != 0) {
                            if (iVar != null) {
                                observableField3 = iVar.n;
                            } else {
                                observableField3 = null;
                            }
                            i14 = i13;
                            R(10, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i12 = i11;
                    }
                    if ((j3 & j6) != 0) {
                        if (iVar != null) {
                            observableField3 = iVar.n;
                        } else {
                            observableField3 = null;
                        }
                        i14 = i13;
                        R(10, observableField3);
                        if (observableField3 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i14 = i13;
                    }
                    if ((j3 & j5) != 0) {
                        if (iVar != null) {
                            observableField2 = iVar.s;
                        } else {
                            observableField2 = null;
                        }
                        aVar = aVar2;
                        R(11, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        aVar = aVar2;
                    }
                    if ((j3 & j4) == 0) {
                        themeType = null;
                    } else {
                        if (iVar != null) {
                            observableField = iVar.o;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            themeType = (ThemeType) observableField.e();
                        } else {
                            themeType = null;
                        }
                    }
                    i8 = i15;
                    hVar2 = hVar4;
                    i3 = i14;
                    i7 = i12;
                    str3 = str5;
                    hVar = hVar3;
                    bool = bool2;
                    textStyle = textStyle4;
                } else {
                    i6 = i9;
                }
                if ((j3 & 24704) != 0) {
                    if (iVar != null) {
                        observableField4 = iVar.r;
                    } else {
                        observableField4 = null;
                    }
                    i5 = i10;
                    R(7, observableField4);
                    if (observableField4 != null) {
                    }
                    if ((j3 & j8) != 0) {
                        if (iVar != null) {
                            observableInt2 = iVar.f32447g;
                        } else {
                            observableInt2 = null;
                        }
                        textStyle4 = textStyle3;
                        R(8, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j7) != 0) {
                            if (iVar != null) {
                                observableInt = iVar.f32448h;
                            } else {
                                observableInt = null;
                            }
                            i12 = i11;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j6) != 0) {
                                if (iVar != null) {
                                    observableField3 = iVar.n;
                                } else {
                                    observableField3 = null;
                                }
                                i14 = i13;
                                R(10, observableField3);
                                if (observableField3 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i12 = i11;
                        }
                        if ((j3 & j6) != 0) {
                            if (iVar != null) {
                                observableField3 = iVar.n;
                            } else {
                                observableField3 = null;
                            }
                            i14 = i13;
                            R(10, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        textStyle4 = textStyle3;
                    }
                    if ((j3 & j7) != 0) {
                        if (iVar != null) {
                            observableInt = iVar.f32448h;
                        } else {
                            observableInt = null;
                        }
                        i12 = i11;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j6) != 0) {
                            if (iVar != null) {
                                observableField3 = iVar.n;
                            } else {
                                observableField3 = null;
                            }
                            i14 = i13;
                            R(10, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i12 = i11;
                    }
                    if ((j3 & j6) != 0) {
                        if (iVar != null) {
                            observableField3 = iVar.n;
                        } else {
                            observableField3 = null;
                        }
                        i14 = i13;
                        R(10, observableField3);
                        if (observableField3 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i14 = i13;
                    }
                    if ((j3 & j5) != 0) {
                        if (iVar != null) {
                            observableField2 = iVar.s;
                        } else {
                            observableField2 = null;
                        }
                        aVar = aVar2;
                        R(11, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        aVar = aVar2;
                    }
                    if ((j3 & j4) == 0) {
                        themeType = null;
                    } else {
                        if (iVar != null) {
                            observableField = iVar.o;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            themeType = (ThemeType) observableField.e();
                        } else {
                            themeType = null;
                        }
                    }
                    i8 = i15;
                    hVar2 = hVar4;
                    i3 = i14;
                    i7 = i12;
                    str3 = str5;
                    hVar = hVar3;
                    bool = bool2;
                    textStyle = textStyle4;
                } else {
                    i5 = i10;
                }
                if ((j3 & j8) != 0) {
                    if (iVar != null) {
                        observableInt2 = iVar.f32447g;
                    } else {
                        observableInt2 = null;
                    }
                    textStyle4 = textStyle3;
                    R(8, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j3 & j7) != 0) {
                        if (iVar != null) {
                            observableInt = iVar.f32448h;
                        } else {
                            observableInt = null;
                        }
                        i12 = i11;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j6) != 0) {
                            if (iVar != null) {
                                observableField3 = iVar.n;
                            } else {
                                observableField3 = null;
                            }
                            i14 = i13;
                            R(10, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i12 = i11;
                    }
                    if ((j3 & j6) != 0) {
                        if (iVar != null) {
                            observableField3 = iVar.n;
                        } else {
                            observableField3 = null;
                        }
                        i14 = i13;
                        R(10, observableField3);
                        if (observableField3 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i14 = i13;
                    }
                    if ((j3 & j5) != 0) {
                        if (iVar != null) {
                            observableField2 = iVar.s;
                        } else {
                            observableField2 = null;
                        }
                        aVar = aVar2;
                        R(11, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        aVar = aVar2;
                    }
                    if ((j3 & j4) == 0) {
                        themeType = null;
                    } else {
                        if (iVar != null) {
                            observableField = iVar.o;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            themeType = (ThemeType) observableField.e();
                        } else {
                            themeType = null;
                        }
                    }
                    i8 = i15;
                    hVar2 = hVar4;
                    i3 = i14;
                    i7 = i12;
                    str3 = str5;
                    hVar = hVar3;
                    bool = bool2;
                    textStyle = textStyle4;
                } else {
                    textStyle4 = textStyle3;
                }
                if ((j3 & j7) != 0) {
                    if (iVar != null) {
                        observableInt = iVar.f32448h;
                    } else {
                        observableInt = null;
                    }
                    i12 = i11;
                    R(9, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j3 & j6) != 0) {
                        if (iVar != null) {
                            observableField3 = iVar.n;
                        } else {
                            observableField3 = null;
                        }
                        i14 = i13;
                        R(10, observableField3);
                        if (observableField3 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i14 = i13;
                    }
                    if ((j3 & j5) != 0) {
                        if (iVar != null) {
                            observableField2 = iVar.s;
                        } else {
                            observableField2 = null;
                        }
                        aVar = aVar2;
                        R(11, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        aVar = aVar2;
                    }
                    if ((j3 & j4) == 0) {
                        themeType = null;
                    } else {
                        if (iVar != null) {
                            observableField = iVar.o;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            themeType = (ThemeType) observableField.e();
                        } else {
                            themeType = null;
                        }
                    }
                    i8 = i15;
                    hVar2 = hVar4;
                    i3 = i14;
                    i7 = i12;
                    str3 = str5;
                    hVar = hVar3;
                    bool = bool2;
                    textStyle = textStyle4;
                } else {
                    i12 = i11;
                }
                if ((j3 & j6) != 0) {
                    if (iVar != null) {
                        observableField3 = iVar.n;
                    } else {
                        observableField3 = null;
                    }
                    i14 = i13;
                    R(10, observableField3);
                    if (observableField3 != null) {
                    }
                    if ((j3 & j5) != 0) {
                        if (iVar != null) {
                            observableField2 = iVar.s;
                        } else {
                            observableField2 = null;
                        }
                        aVar = aVar2;
                        R(11, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        aVar = aVar2;
                    }
                    if ((j3 & j4) == 0) {
                        themeType = null;
                    } else {
                        if (iVar != null) {
                            observableField = iVar.o;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            themeType = (ThemeType) observableField.e();
                        } else {
                            themeType = null;
                        }
                    }
                    i8 = i15;
                    hVar2 = hVar4;
                    i3 = i14;
                    i7 = i12;
                    str3 = str5;
                    hVar = hVar3;
                    bool = bool2;
                    textStyle = textStyle4;
                } else {
                    i14 = i13;
                }
                if ((j3 & j5) != 0) {
                    if (iVar != null) {
                        observableField2 = iVar.s;
                    } else {
                        observableField2 = null;
                    }
                    aVar = aVar2;
                    R(11, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j3 & j4) == 0) {
                        themeType = null;
                    } else {
                        if (iVar != null) {
                            observableField = iVar.o;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            themeType = (ThemeType) observableField.e();
                        } else {
                            themeType = null;
                        }
                    }
                    i8 = i15;
                    hVar2 = hVar4;
                    i3 = i14;
                    i7 = i12;
                    str3 = str5;
                    hVar = hVar3;
                    bool = bool2;
                    textStyle = textStyle4;
                } else {
                    aVar = aVar2;
                }
                if ((j3 & j4) == 0) {
                    themeType = null;
                } else {
                    if (iVar != null) {
                        observableField = iVar.o;
                    } else {
                        observableField = null;
                    }
                    R(12, observableField);
                    if (observableField != null) {
                        themeType = (ThemeType) observableField.e();
                    } else {
                        themeType = null;
                    }
                }
                i8 = i15;
                hVar2 = hVar4;
                i3 = i14;
                i7 = i12;
                str3 = str5;
                hVar = hVar3;
                bool = bool2;
                textStyle = textStyle4;
            } else {
                j8 = 24832;
            }
            if ((j2 & 24592) != 0) {
                if (iVar != null) {
                    observableInt5 = iVar.f32451k;
                } else {
                    observableInt5 = null;
                }
                j3 = j2;
                R(4, observableInt5);
                if (observableInt5 != null) {
                }
                if ((j3 & 24608) == 0) {
                    i2 = 0;
                } else {
                    if (iVar != null) {
                        observableInt4 = iVar.t;
                    } else {
                        observableInt4 = null;
                    }
                    R(5, observableInt4);
                    if (observableInt4 != null) {
                        i2 = observableInt4.b;
                    } else {
                        i2 = 0;
                    }
                }
                if ((j3 & 24640) != 0) {
                    if (iVar != null) {
                        observableInt3 = iVar.f32449i;
                    } else {
                        observableInt3 = null;
                    }
                    i6 = i9;
                    R(6, observableInt3);
                    if (observableInt3 != null) {
                    }
                    if ((j3 & 24704) != 0) {
                        if (iVar != null) {
                            observableField4 = iVar.r;
                        } else {
                            observableField4 = null;
                        }
                        i5 = i10;
                        R(7, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j3 & j8) != 0) {
                            if (iVar != null) {
                                observableInt2 = iVar.f32447g;
                            } else {
                                observableInt2 = null;
                            }
                            textStyle4 = textStyle3;
                            R(8, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j3 & j7) != 0) {
                                if (iVar != null) {
                                    observableInt = iVar.f32448h;
                                } else {
                                    observableInt = null;
                                }
                                i12 = i11;
                                R(9, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j3 & j6) != 0) {
                                    if (iVar != null) {
                                        observableField3 = iVar.n;
                                    } else {
                                        observableField3 = null;
                                    }
                                    i14 = i13;
                                    R(10, observableField3);
                                    if (observableField3 != null) {
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (iVar != null) {
                                            observableField2 = iVar.s;
                                        } else {
                                            observableField2 = null;
                                        }
                                        aVar = aVar2;
                                        R(11, observableField2);
                                        if (observableField2 != null) {
                                        }
                                        if ((j3 & j4) == 0) {
                                            themeType = null;
                                        } else {
                                            if (iVar != null) {
                                                observableField = iVar.o;
                                            } else {
                                                observableField = null;
                                            }
                                            R(12, observableField);
                                            if (observableField != null) {
                                                themeType = (ThemeType) observableField.e();
                                            } else {
                                                themeType = null;
                                            }
                                        }
                                        i8 = i15;
                                        hVar2 = hVar4;
                                        i3 = i14;
                                        i7 = i12;
                                        str3 = str5;
                                        hVar = hVar3;
                                        bool = bool2;
                                        textStyle = textStyle4;
                                    } else {
                                        aVar = aVar2;
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    i14 = i13;
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i12 = i11;
                            }
                            if ((j3 & j6) != 0) {
                                if (iVar != null) {
                                    observableField3 = iVar.n;
                                } else {
                                    observableField3 = null;
                                }
                                i14 = i13;
                                R(10, observableField3);
                                if (observableField3 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            textStyle4 = textStyle3;
                        }
                        if ((j3 & j7) != 0) {
                            if (iVar != null) {
                                observableInt = iVar.f32448h;
                            } else {
                                observableInt = null;
                            }
                            i12 = i11;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j6) != 0) {
                                if (iVar != null) {
                                    observableField3 = iVar.n;
                                } else {
                                    observableField3 = null;
                                }
                                i14 = i13;
                                R(10, observableField3);
                                if (observableField3 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i12 = i11;
                        }
                        if ((j3 & j6) != 0) {
                            if (iVar != null) {
                                observableField3 = iVar.n;
                            } else {
                                observableField3 = null;
                            }
                            i14 = i13;
                            R(10, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i5 = i10;
                    }
                    if ((j3 & j8) != 0) {
                        if (iVar != null) {
                            observableInt2 = iVar.f32447g;
                        } else {
                            observableInt2 = null;
                        }
                        textStyle4 = textStyle3;
                        R(8, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j7) != 0) {
                            if (iVar != null) {
                                observableInt = iVar.f32448h;
                            } else {
                                observableInt = null;
                            }
                            i12 = i11;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j6) != 0) {
                                if (iVar != null) {
                                    observableField3 = iVar.n;
                                } else {
                                    observableField3 = null;
                                }
                                i14 = i13;
                                R(10, observableField3);
                                if (observableField3 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i12 = i11;
                        }
                        if ((j3 & j6) != 0) {
                            if (iVar != null) {
                                observableField3 = iVar.n;
                            } else {
                                observableField3 = null;
                            }
                            i14 = i13;
                            R(10, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        textStyle4 = textStyle3;
                    }
                    if ((j3 & j7) != 0) {
                        if (iVar != null) {
                            observableInt = iVar.f32448h;
                        } else {
                            observableInt = null;
                        }
                        i12 = i11;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j6) != 0) {
                            if (iVar != null) {
                                observableField3 = iVar.n;
                            } else {
                                observableField3 = null;
                            }
                            i14 = i13;
                            R(10, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i12 = i11;
                    }
                    if ((j3 & j6) != 0) {
                        if (iVar != null) {
                            observableField3 = iVar.n;
                        } else {
                            observableField3 = null;
                        }
                        i14 = i13;
                        R(10, observableField3);
                        if (observableField3 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i14 = i13;
                    }
                    if ((j3 & j5) != 0) {
                        if (iVar != null) {
                            observableField2 = iVar.s;
                        } else {
                            observableField2 = null;
                        }
                        aVar = aVar2;
                        R(11, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        aVar = aVar2;
                    }
                    if ((j3 & j4) == 0) {
                        themeType = null;
                    } else {
                        if (iVar != null) {
                            observableField = iVar.o;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            themeType = (ThemeType) observableField.e();
                        } else {
                            themeType = null;
                        }
                    }
                    i8 = i15;
                    hVar2 = hVar4;
                    i3 = i14;
                    i7 = i12;
                    str3 = str5;
                    hVar = hVar3;
                    bool = bool2;
                    textStyle = textStyle4;
                } else {
                    i6 = i9;
                }
                if ((j3 & 24704) != 0) {
                    if (iVar != null) {
                        observableField4 = iVar.r;
                    } else {
                        observableField4 = null;
                    }
                    i5 = i10;
                    R(7, observableField4);
                    if (observableField4 != null) {
                    }
                    if ((j3 & j8) != 0) {
                        if (iVar != null) {
                            observableInt2 = iVar.f32447g;
                        } else {
                            observableInt2 = null;
                        }
                        textStyle4 = textStyle3;
                        R(8, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j7) != 0) {
                            if (iVar != null) {
                                observableInt = iVar.f32448h;
                            } else {
                                observableInt = null;
                            }
                            i12 = i11;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j6) != 0) {
                                if (iVar != null) {
                                    observableField3 = iVar.n;
                                } else {
                                    observableField3 = null;
                                }
                                i14 = i13;
                                R(10, observableField3);
                                if (observableField3 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i12 = i11;
                        }
                        if ((j3 & j6) != 0) {
                            if (iVar != null) {
                                observableField3 = iVar.n;
                            } else {
                                observableField3 = null;
                            }
                            i14 = i13;
                            R(10, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        textStyle4 = textStyle3;
                    }
                    if ((j3 & j7) != 0) {
                        if (iVar != null) {
                            observableInt = iVar.f32448h;
                        } else {
                            observableInt = null;
                        }
                        i12 = i11;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j6) != 0) {
                            if (iVar != null) {
                                observableField3 = iVar.n;
                            } else {
                                observableField3 = null;
                            }
                            i14 = i13;
                            R(10, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i12 = i11;
                    }
                    if ((j3 & j6) != 0) {
                        if (iVar != null) {
                            observableField3 = iVar.n;
                        } else {
                            observableField3 = null;
                        }
                        i14 = i13;
                        R(10, observableField3);
                        if (observableField3 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i14 = i13;
                    }
                    if ((j3 & j5) != 0) {
                        if (iVar != null) {
                            observableField2 = iVar.s;
                        } else {
                            observableField2 = null;
                        }
                        aVar = aVar2;
                        R(11, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        aVar = aVar2;
                    }
                    if ((j3 & j4) == 0) {
                        themeType = null;
                    } else {
                        if (iVar != null) {
                            observableField = iVar.o;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            themeType = (ThemeType) observableField.e();
                        } else {
                            themeType = null;
                        }
                    }
                    i8 = i15;
                    hVar2 = hVar4;
                    i3 = i14;
                    i7 = i12;
                    str3 = str5;
                    hVar = hVar3;
                    bool = bool2;
                    textStyle = textStyle4;
                } else {
                    i5 = i10;
                }
                if ((j3 & j8) != 0) {
                    if (iVar != null) {
                        observableInt2 = iVar.f32447g;
                    } else {
                        observableInt2 = null;
                    }
                    textStyle4 = textStyle3;
                    R(8, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j3 & j7) != 0) {
                        if (iVar != null) {
                            observableInt = iVar.f32448h;
                        } else {
                            observableInt = null;
                        }
                        i12 = i11;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j6) != 0) {
                            if (iVar != null) {
                                observableField3 = iVar.n;
                            } else {
                                observableField3 = null;
                            }
                            i14 = i13;
                            R(10, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i12 = i11;
                    }
                    if ((j3 & j6) != 0) {
                        if (iVar != null) {
                            observableField3 = iVar.n;
                        } else {
                            observableField3 = null;
                        }
                        i14 = i13;
                        R(10, observableField3);
                        if (observableField3 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i14 = i13;
                    }
                    if ((j3 & j5) != 0) {
                        if (iVar != null) {
                            observableField2 = iVar.s;
                        } else {
                            observableField2 = null;
                        }
                        aVar = aVar2;
                        R(11, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        aVar = aVar2;
                    }
                    if ((j3 & j4) == 0) {
                        themeType = null;
                    } else {
                        if (iVar != null) {
                            observableField = iVar.o;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            themeType = (ThemeType) observableField.e();
                        } else {
                            themeType = null;
                        }
                    }
                    i8 = i15;
                    hVar2 = hVar4;
                    i3 = i14;
                    i7 = i12;
                    str3 = str5;
                    hVar = hVar3;
                    bool = bool2;
                    textStyle = textStyle4;
                } else {
                    textStyle4 = textStyle3;
                }
                if ((j3 & j7) != 0) {
                    if (iVar != null) {
                        observableInt = iVar.f32448h;
                    } else {
                        observableInt = null;
                    }
                    i12 = i11;
                    R(9, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j3 & j6) != 0) {
                        if (iVar != null) {
                            observableField3 = iVar.n;
                        } else {
                            observableField3 = null;
                        }
                        i14 = i13;
                        R(10, observableField3);
                        if (observableField3 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i14 = i13;
                    }
                    if ((j3 & j5) != 0) {
                        if (iVar != null) {
                            observableField2 = iVar.s;
                        } else {
                            observableField2 = null;
                        }
                        aVar = aVar2;
                        R(11, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        aVar = aVar2;
                    }
                    if ((j3 & j4) == 0) {
                        themeType = null;
                    } else {
                        if (iVar != null) {
                            observableField = iVar.o;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            themeType = (ThemeType) observableField.e();
                        } else {
                            themeType = null;
                        }
                    }
                    i8 = i15;
                    hVar2 = hVar4;
                    i3 = i14;
                    i7 = i12;
                    str3 = str5;
                    hVar = hVar3;
                    bool = bool2;
                    textStyle = textStyle4;
                } else {
                    i12 = i11;
                }
                if ((j3 & j6) != 0) {
                    if (iVar != null) {
                        observableField3 = iVar.n;
                    } else {
                        observableField3 = null;
                    }
                    i14 = i13;
                    R(10, observableField3);
                    if (observableField3 != null) {
                    }
                    if ((j3 & j5) != 0) {
                        if (iVar != null) {
                            observableField2 = iVar.s;
                        } else {
                            observableField2 = null;
                        }
                        aVar = aVar2;
                        R(11, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        aVar = aVar2;
                    }
                    if ((j3 & j4) == 0) {
                        themeType = null;
                    } else {
                        if (iVar != null) {
                            observableField = iVar.o;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            themeType = (ThemeType) observableField.e();
                        } else {
                            themeType = null;
                        }
                    }
                    i8 = i15;
                    hVar2 = hVar4;
                    i3 = i14;
                    i7 = i12;
                    str3 = str5;
                    hVar = hVar3;
                    bool = bool2;
                    textStyle = textStyle4;
                } else {
                    i14 = i13;
                }
                if ((j3 & j5) != 0) {
                    if (iVar != null) {
                        observableField2 = iVar.s;
                    } else {
                        observableField2 = null;
                    }
                    aVar = aVar2;
                    R(11, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j3 & j4) == 0) {
                        themeType = null;
                    } else {
                        if (iVar != null) {
                            observableField = iVar.o;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            themeType = (ThemeType) observableField.e();
                        } else {
                            themeType = null;
                        }
                    }
                    i8 = i15;
                    hVar2 = hVar4;
                    i3 = i14;
                    i7 = i12;
                    str3 = str5;
                    hVar = hVar3;
                    bool = bool2;
                    textStyle = textStyle4;
                } else {
                    aVar = aVar2;
                }
                if ((j3 & j4) == 0) {
                    themeType = null;
                } else {
                    if (iVar != null) {
                        observableField = iVar.o;
                    } else {
                        observableField = null;
                    }
                    R(12, observableField);
                    if (observableField != null) {
                        themeType = (ThemeType) observableField.e();
                    } else {
                        themeType = null;
                    }
                }
                i8 = i15;
                hVar2 = hVar4;
                i3 = i14;
                i7 = i12;
                str3 = str5;
                hVar = hVar3;
                bool = bool2;
                textStyle = textStyle4;
            } else {
                j3 = j2;
            }
            if ((j3 & 24608) == 0) {
                i2 = 0;
            } else {
                if (iVar != null) {
                    observableInt4 = iVar.t;
                } else {
                    observableInt4 = null;
                }
                R(5, observableInt4);
                if (observableInt4 != null) {
                    i2 = observableInt4.b;
                } else {
                    i2 = 0;
                }
            }
            if ((j3 & 24640) != 0) {
                if (iVar != null) {
                    observableInt3 = iVar.f32449i;
                } else {
                    observableInt3 = null;
                }
                i6 = i9;
                R(6, observableInt3);
                if (observableInt3 != null) {
                }
                if ((j3 & 24704) != 0) {
                    if (iVar != null) {
                        observableField4 = iVar.r;
                    } else {
                        observableField4 = null;
                    }
                    i5 = i10;
                    R(7, observableField4);
                    if (observableField4 != null) {
                    }
                    if ((j3 & j8) != 0) {
                        if (iVar != null) {
                            observableInt2 = iVar.f32447g;
                        } else {
                            observableInt2 = null;
                        }
                        textStyle4 = textStyle3;
                        R(8, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j3 & j7) != 0) {
                            if (iVar != null) {
                                observableInt = iVar.f32448h;
                            } else {
                                observableInt = null;
                            }
                            i12 = i11;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j3 & j6) != 0) {
                                if (iVar != null) {
                                    observableField3 = iVar.n;
                                } else {
                                    observableField3 = null;
                                }
                                i14 = i13;
                                R(10, observableField3);
                                if (observableField3 != null) {
                                }
                                if ((j3 & j5) != 0) {
                                    if (iVar != null) {
                                        observableField2 = iVar.s;
                                    } else {
                                        observableField2 = null;
                                    }
                                    aVar = aVar2;
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                    }
                                    if ((j3 & j4) == 0) {
                                        themeType = null;
                                    } else {
                                        if (iVar != null) {
                                            observableField = iVar.o;
                                        } else {
                                            observableField = null;
                                        }
                                        R(12, observableField);
                                        if (observableField != null) {
                                            themeType = (ThemeType) observableField.e();
                                        } else {
                                            themeType = null;
                                        }
                                    }
                                    i8 = i15;
                                    hVar2 = hVar4;
                                    i3 = i14;
                                    i7 = i12;
                                    str3 = str5;
                                    hVar = hVar3;
                                    bool = bool2;
                                    textStyle = textStyle4;
                                } else {
                                    aVar = aVar2;
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                i14 = i13;
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i12 = i11;
                        }
                        if ((j3 & j6) != 0) {
                            if (iVar != null) {
                                observableField3 = iVar.n;
                            } else {
                                observableField3 = null;
                            }
                            i14 = i13;
                            R(10, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        textStyle4 = textStyle3;
                    }
                    if ((j3 & j7) != 0) {
                        if (iVar != null) {
                            observableInt = iVar.f32448h;
                        } else {
                            observableInt = null;
                        }
                        i12 = i11;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j6) != 0) {
                            if (iVar != null) {
                                observableField3 = iVar.n;
                            } else {
                                observableField3 = null;
                            }
                            i14 = i13;
                            R(10, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i12 = i11;
                    }
                    if ((j3 & j6) != 0) {
                        if (iVar != null) {
                            observableField3 = iVar.n;
                        } else {
                            observableField3 = null;
                        }
                        i14 = i13;
                        R(10, observableField3);
                        if (observableField3 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i14 = i13;
                    }
                    if ((j3 & j5) != 0) {
                        if (iVar != null) {
                            observableField2 = iVar.s;
                        } else {
                            observableField2 = null;
                        }
                        aVar = aVar2;
                        R(11, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        aVar = aVar2;
                    }
                    if ((j3 & j4) == 0) {
                        themeType = null;
                    } else {
                        if (iVar != null) {
                            observableField = iVar.o;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            themeType = (ThemeType) observableField.e();
                        } else {
                            themeType = null;
                        }
                    }
                    i8 = i15;
                    hVar2 = hVar4;
                    i3 = i14;
                    i7 = i12;
                    str3 = str5;
                    hVar = hVar3;
                    bool = bool2;
                    textStyle = textStyle4;
                } else {
                    i5 = i10;
                }
                if ((j3 & j8) != 0) {
                    if (iVar != null) {
                        observableInt2 = iVar.f32447g;
                    } else {
                        observableInt2 = null;
                    }
                    textStyle4 = textStyle3;
                    R(8, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j3 & j7) != 0) {
                        if (iVar != null) {
                            observableInt = iVar.f32448h;
                        } else {
                            observableInt = null;
                        }
                        i12 = i11;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j6) != 0) {
                            if (iVar != null) {
                                observableField3 = iVar.n;
                            } else {
                                observableField3 = null;
                            }
                            i14 = i13;
                            R(10, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i12 = i11;
                    }
                    if ((j3 & j6) != 0) {
                        if (iVar != null) {
                            observableField3 = iVar.n;
                        } else {
                            observableField3 = null;
                        }
                        i14 = i13;
                        R(10, observableField3);
                        if (observableField3 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i14 = i13;
                    }
                    if ((j3 & j5) != 0) {
                        if (iVar != null) {
                            observableField2 = iVar.s;
                        } else {
                            observableField2 = null;
                        }
                        aVar = aVar2;
                        R(11, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        aVar = aVar2;
                    }
                    if ((j3 & j4) == 0) {
                        themeType = null;
                    } else {
                        if (iVar != null) {
                            observableField = iVar.o;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            themeType = (ThemeType) observableField.e();
                        } else {
                            themeType = null;
                        }
                    }
                    i8 = i15;
                    hVar2 = hVar4;
                    i3 = i14;
                    i7 = i12;
                    str3 = str5;
                    hVar = hVar3;
                    bool = bool2;
                    textStyle = textStyle4;
                } else {
                    textStyle4 = textStyle3;
                }
                if ((j3 & j7) != 0) {
                    if (iVar != null) {
                        observableInt = iVar.f32448h;
                    } else {
                        observableInt = null;
                    }
                    i12 = i11;
                    R(9, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j3 & j6) != 0) {
                        if (iVar != null) {
                            observableField3 = iVar.n;
                        } else {
                            observableField3 = null;
                        }
                        i14 = i13;
                        R(10, observableField3);
                        if (observableField3 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i14 = i13;
                    }
                    if ((j3 & j5) != 0) {
                        if (iVar != null) {
                            observableField2 = iVar.s;
                        } else {
                            observableField2 = null;
                        }
                        aVar = aVar2;
                        R(11, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        aVar = aVar2;
                    }
                    if ((j3 & j4) == 0) {
                        themeType = null;
                    } else {
                        if (iVar != null) {
                            observableField = iVar.o;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            themeType = (ThemeType) observableField.e();
                        } else {
                            themeType = null;
                        }
                    }
                    i8 = i15;
                    hVar2 = hVar4;
                    i3 = i14;
                    i7 = i12;
                    str3 = str5;
                    hVar = hVar3;
                    bool = bool2;
                    textStyle = textStyle4;
                } else {
                    i12 = i11;
                }
                if ((j3 & j6) != 0) {
                    if (iVar != null) {
                        observableField3 = iVar.n;
                    } else {
                        observableField3 = null;
                    }
                    i14 = i13;
                    R(10, observableField3);
                    if (observableField3 != null) {
                    }
                    if ((j3 & j5) != 0) {
                        if (iVar != null) {
                            observableField2 = iVar.s;
                        } else {
                            observableField2 = null;
                        }
                        aVar = aVar2;
                        R(11, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        aVar = aVar2;
                    }
                    if ((j3 & j4) == 0) {
                        themeType = null;
                    } else {
                        if (iVar != null) {
                            observableField = iVar.o;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            themeType = (ThemeType) observableField.e();
                        } else {
                            themeType = null;
                        }
                    }
                    i8 = i15;
                    hVar2 = hVar4;
                    i3 = i14;
                    i7 = i12;
                    str3 = str5;
                    hVar = hVar3;
                    bool = bool2;
                    textStyle = textStyle4;
                } else {
                    i14 = i13;
                }
                if ((j3 & j5) != 0) {
                    if (iVar != null) {
                        observableField2 = iVar.s;
                    } else {
                        observableField2 = null;
                    }
                    aVar = aVar2;
                    R(11, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j3 & j4) == 0) {
                        themeType = null;
                    } else {
                        if (iVar != null) {
                            observableField = iVar.o;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            themeType = (ThemeType) observableField.e();
                        } else {
                            themeType = null;
                        }
                    }
                    i8 = i15;
                    hVar2 = hVar4;
                    i3 = i14;
                    i7 = i12;
                    str3 = str5;
                    hVar = hVar3;
                    bool = bool2;
                    textStyle = textStyle4;
                } else {
                    aVar = aVar2;
                }
                if ((j3 & j4) == 0) {
                    themeType = null;
                } else {
                    if (iVar != null) {
                        observableField = iVar.o;
                    } else {
                        observableField = null;
                    }
                    R(12, observableField);
                    if (observableField != null) {
                        themeType = (ThemeType) observableField.e();
                    } else {
                        themeType = null;
                    }
                }
                i8 = i15;
                hVar2 = hVar4;
                i3 = i14;
                i7 = i12;
                str3 = str5;
                hVar = hVar3;
                bool = bool2;
                textStyle = textStyle4;
            } else {
                i6 = i9;
            }
            if ((j3 & 24704) != 0) {
                if (iVar != null) {
                    observableField4 = iVar.r;
                } else {
                    observableField4 = null;
                }
                i5 = i10;
                R(7, observableField4);
                if (observableField4 != null) {
                }
                if ((j3 & j8) != 0) {
                    if (iVar != null) {
                        observableInt2 = iVar.f32447g;
                    } else {
                        observableInt2 = null;
                    }
                    textStyle4 = textStyle3;
                    R(8, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j3 & j7) != 0) {
                        if (iVar != null) {
                            observableInt = iVar.f32448h;
                        } else {
                            observableInt = null;
                        }
                        i12 = i11;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j3 & j6) != 0) {
                            if (iVar != null) {
                                observableField3 = iVar.n;
                            } else {
                                observableField3 = null;
                            }
                            i14 = i13;
                            R(10, observableField3);
                            if (observableField3 != null) {
                            }
                            if ((j3 & j5) != 0) {
                                if (iVar != null) {
                                    observableField2 = iVar.s;
                                } else {
                                    observableField2 = null;
                                }
                                aVar = aVar2;
                                R(11, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j3 & j4) == 0) {
                                    themeType = null;
                                } else {
                                    if (iVar != null) {
                                        observableField = iVar.o;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        themeType = (ThemeType) observableField.e();
                                    } else {
                                        themeType = null;
                                    }
                                }
                                i8 = i15;
                                hVar2 = hVar4;
                                i3 = i14;
                                i7 = i12;
                                str3 = str5;
                                hVar = hVar3;
                                bool = bool2;
                                textStyle = textStyle4;
                            } else {
                                aVar = aVar2;
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            i14 = i13;
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i12 = i11;
                    }
                    if ((j3 & j6) != 0) {
                        if (iVar != null) {
                            observableField3 = iVar.n;
                        } else {
                            observableField3 = null;
                        }
                        i14 = i13;
                        R(10, observableField3);
                        if (observableField3 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i14 = i13;
                    }
                    if ((j3 & j5) != 0) {
                        if (iVar != null) {
                            observableField2 = iVar.s;
                        } else {
                            observableField2 = null;
                        }
                        aVar = aVar2;
                        R(11, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        aVar = aVar2;
                    }
                    if ((j3 & j4) == 0) {
                        themeType = null;
                    } else {
                        if (iVar != null) {
                            observableField = iVar.o;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            themeType = (ThemeType) observableField.e();
                        } else {
                            themeType = null;
                        }
                    }
                    i8 = i15;
                    hVar2 = hVar4;
                    i3 = i14;
                    i7 = i12;
                    str3 = str5;
                    hVar = hVar3;
                    bool = bool2;
                    textStyle = textStyle4;
                } else {
                    textStyle4 = textStyle3;
                }
                if ((j3 & j7) != 0) {
                    if (iVar != null) {
                        observableInt = iVar.f32448h;
                    } else {
                        observableInt = null;
                    }
                    i12 = i11;
                    R(9, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j3 & j6) != 0) {
                        if (iVar != null) {
                            observableField3 = iVar.n;
                        } else {
                            observableField3 = null;
                        }
                        i14 = i13;
                        R(10, observableField3);
                        if (observableField3 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i14 = i13;
                    }
                    if ((j3 & j5) != 0) {
                        if (iVar != null) {
                            observableField2 = iVar.s;
                        } else {
                            observableField2 = null;
                        }
                        aVar = aVar2;
                        R(11, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        aVar = aVar2;
                    }
                    if ((j3 & j4) == 0) {
                        themeType = null;
                    } else {
                        if (iVar != null) {
                            observableField = iVar.o;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            themeType = (ThemeType) observableField.e();
                        } else {
                            themeType = null;
                        }
                    }
                    i8 = i15;
                    hVar2 = hVar4;
                    i3 = i14;
                    i7 = i12;
                    str3 = str5;
                    hVar = hVar3;
                    bool = bool2;
                    textStyle = textStyle4;
                } else {
                    i12 = i11;
                }
                if ((j3 & j6) != 0) {
                    if (iVar != null) {
                        observableField3 = iVar.n;
                    } else {
                        observableField3 = null;
                    }
                    i14 = i13;
                    R(10, observableField3);
                    if (observableField3 != null) {
                    }
                    if ((j3 & j5) != 0) {
                        if (iVar != null) {
                            observableField2 = iVar.s;
                        } else {
                            observableField2 = null;
                        }
                        aVar = aVar2;
                        R(11, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        aVar = aVar2;
                    }
                    if ((j3 & j4) == 0) {
                        themeType = null;
                    } else {
                        if (iVar != null) {
                            observableField = iVar.o;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            themeType = (ThemeType) observableField.e();
                        } else {
                            themeType = null;
                        }
                    }
                    i8 = i15;
                    hVar2 = hVar4;
                    i3 = i14;
                    i7 = i12;
                    str3 = str5;
                    hVar = hVar3;
                    bool = bool2;
                    textStyle = textStyle4;
                } else {
                    i14 = i13;
                }
                if ((j3 & j5) != 0) {
                    if (iVar != null) {
                        observableField2 = iVar.s;
                    } else {
                        observableField2 = null;
                    }
                    aVar = aVar2;
                    R(11, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j3 & j4) == 0) {
                        themeType = null;
                    } else {
                        if (iVar != null) {
                            observableField = iVar.o;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            themeType = (ThemeType) observableField.e();
                        } else {
                            themeType = null;
                        }
                    }
                    i8 = i15;
                    hVar2 = hVar4;
                    i3 = i14;
                    i7 = i12;
                    str3 = str5;
                    hVar = hVar3;
                    bool = bool2;
                    textStyle = textStyle4;
                } else {
                    aVar = aVar2;
                }
                if ((j3 & j4) == 0) {
                    themeType = null;
                } else {
                    if (iVar != null) {
                        observableField = iVar.o;
                    } else {
                        observableField = null;
                    }
                    R(12, observableField);
                    if (observableField != null) {
                        themeType = (ThemeType) observableField.e();
                    } else {
                        themeType = null;
                    }
                }
                i8 = i15;
                hVar2 = hVar4;
                i3 = i14;
                i7 = i12;
                str3 = str5;
                hVar = hVar3;
                bool = bool2;
                textStyle = textStyle4;
            } else {
                i5 = i10;
            }
            if ((j3 & j8) != 0) {
                if (iVar != null) {
                    observableInt2 = iVar.f32447g;
                } else {
                    observableInt2 = null;
                }
                textStyle4 = textStyle3;
                R(8, observableInt2);
                if (observableInt2 != null) {
                }
                if ((j3 & j7) != 0) {
                    if (iVar != null) {
                        observableInt = iVar.f32448h;
                    } else {
                        observableInt = null;
                    }
                    i12 = i11;
                    R(9, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j3 & j6) != 0) {
                        if (iVar != null) {
                            observableField3 = iVar.n;
                        } else {
                            observableField3 = null;
                        }
                        i14 = i13;
                        R(10, observableField3);
                        if (observableField3 != null) {
                        }
                        if ((j3 & j5) != 0) {
                            if (iVar != null) {
                                observableField2 = iVar.s;
                            } else {
                                observableField2 = null;
                            }
                            aVar = aVar2;
                            R(11, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j3 & j4) == 0) {
                                themeType = null;
                            } else {
                                if (iVar != null) {
                                    observableField = iVar.o;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    themeType = (ThemeType) observableField.e();
                                } else {
                                    themeType = null;
                                }
                            }
                            i8 = i15;
                            hVar2 = hVar4;
                            i3 = i14;
                            i7 = i12;
                            str3 = str5;
                            hVar = hVar3;
                            bool = bool2;
                            textStyle = textStyle4;
                        } else {
                            aVar = aVar2;
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        i14 = i13;
                    }
                    if ((j3 & j5) != 0) {
                        if (iVar != null) {
                            observableField2 = iVar.s;
                        } else {
                            observableField2 = null;
                        }
                        aVar = aVar2;
                        R(11, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        aVar = aVar2;
                    }
                    if ((j3 & j4) == 0) {
                        themeType = null;
                    } else {
                        if (iVar != null) {
                            observableField = iVar.o;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            themeType = (ThemeType) observableField.e();
                        } else {
                            themeType = null;
                        }
                    }
                    i8 = i15;
                    hVar2 = hVar4;
                    i3 = i14;
                    i7 = i12;
                    str3 = str5;
                    hVar = hVar3;
                    bool = bool2;
                    textStyle = textStyle4;
                } else {
                    i12 = i11;
                }
                if ((j3 & j6) != 0) {
                    if (iVar != null) {
                        observableField3 = iVar.n;
                    } else {
                        observableField3 = null;
                    }
                    i14 = i13;
                    R(10, observableField3);
                    if (observableField3 != null) {
                    }
                    if ((j3 & j5) != 0) {
                        if (iVar != null) {
                            observableField2 = iVar.s;
                        } else {
                            observableField2 = null;
                        }
                        aVar = aVar2;
                        R(11, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        aVar = aVar2;
                    }
                    if ((j3 & j4) == 0) {
                        themeType = null;
                    } else {
                        if (iVar != null) {
                            observableField = iVar.o;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            themeType = (ThemeType) observableField.e();
                        } else {
                            themeType = null;
                        }
                    }
                    i8 = i15;
                    hVar2 = hVar4;
                    i3 = i14;
                    i7 = i12;
                    str3 = str5;
                    hVar = hVar3;
                    bool = bool2;
                    textStyle = textStyle4;
                } else {
                    i14 = i13;
                }
                if ((j3 & j5) != 0) {
                    if (iVar != null) {
                        observableField2 = iVar.s;
                    } else {
                        observableField2 = null;
                    }
                    aVar = aVar2;
                    R(11, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j3 & j4) == 0) {
                        themeType = null;
                    } else {
                        if (iVar != null) {
                            observableField = iVar.o;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            themeType = (ThemeType) observableField.e();
                        } else {
                            themeType = null;
                        }
                    }
                    i8 = i15;
                    hVar2 = hVar4;
                    i3 = i14;
                    i7 = i12;
                    str3 = str5;
                    hVar = hVar3;
                    bool = bool2;
                    textStyle = textStyle4;
                } else {
                    aVar = aVar2;
                }
                if ((j3 & j4) == 0) {
                    themeType = null;
                } else {
                    if (iVar != null) {
                        observableField = iVar.o;
                    } else {
                        observableField = null;
                    }
                    R(12, observableField);
                    if (observableField != null) {
                        themeType = (ThemeType) observableField.e();
                    } else {
                        themeType = null;
                    }
                }
                i8 = i15;
                hVar2 = hVar4;
                i3 = i14;
                i7 = i12;
                str3 = str5;
                hVar = hVar3;
                bool = bool2;
                textStyle = textStyle4;
            } else {
                textStyle4 = textStyle3;
            }
            if ((j3 & j7) != 0) {
                if (iVar != null) {
                    observableInt = iVar.f32448h;
                } else {
                    observableInt = null;
                }
                i12 = i11;
                R(9, observableInt);
                if (observableInt != null) {
                }
                if ((j3 & j6) != 0) {
                    if (iVar != null) {
                        observableField3 = iVar.n;
                    } else {
                        observableField3 = null;
                    }
                    i14 = i13;
                    R(10, observableField3);
                    if (observableField3 != null) {
                    }
                    if ((j3 & j5) != 0) {
                        if (iVar != null) {
                            observableField2 = iVar.s;
                        } else {
                            observableField2 = null;
                        }
                        aVar = aVar2;
                        R(11, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j3 & j4) == 0) {
                            themeType = null;
                        } else {
                            if (iVar != null) {
                                observableField = iVar.o;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                themeType = (ThemeType) observableField.e();
                            } else {
                                themeType = null;
                            }
                        }
                        i8 = i15;
                        hVar2 = hVar4;
                        i3 = i14;
                        i7 = i12;
                        str3 = str5;
                        hVar = hVar3;
                        bool = bool2;
                        textStyle = textStyle4;
                    } else {
                        aVar = aVar2;
                    }
                    if ((j3 & j4) == 0) {
                        themeType = null;
                    } else {
                        if (iVar != null) {
                            observableField = iVar.o;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            themeType = (ThemeType) observableField.e();
                        } else {
                            themeType = null;
                        }
                    }
                    i8 = i15;
                    hVar2 = hVar4;
                    i3 = i14;
                    i7 = i12;
                    str3 = str5;
                    hVar = hVar3;
                    bool = bool2;
                    textStyle = textStyle4;
                } else {
                    i14 = i13;
                }
                if ((j3 & j5) != 0) {
                    if (iVar != null) {
                        observableField2 = iVar.s;
                    } else {
                        observableField2 = null;
                    }
                    aVar = aVar2;
                    R(11, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j3 & j4) == 0) {
                        themeType = null;
                    } else {
                        if (iVar != null) {
                            observableField = iVar.o;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            themeType = (ThemeType) observableField.e();
                        } else {
                            themeType = null;
                        }
                    }
                    i8 = i15;
                    hVar2 = hVar4;
                    i3 = i14;
                    i7 = i12;
                    str3 = str5;
                    hVar = hVar3;
                    bool = bool2;
                    textStyle = textStyle4;
                } else {
                    aVar = aVar2;
                }
                if ((j3 & j4) == 0) {
                    themeType = null;
                } else {
                    if (iVar != null) {
                        observableField = iVar.o;
                    } else {
                        observableField = null;
                    }
                    R(12, observableField);
                    if (observableField != null) {
                        themeType = (ThemeType) observableField.e();
                    } else {
                        themeType = null;
                    }
                }
                i8 = i15;
                hVar2 = hVar4;
                i3 = i14;
                i7 = i12;
                str3 = str5;
                hVar = hVar3;
                bool = bool2;
                textStyle = textStyle4;
            } else {
                i12 = i11;
            }
            if ((j3 & j6) != 0) {
                if (iVar != null) {
                    observableField3 = iVar.n;
                } else {
                    observableField3 = null;
                }
                i14 = i13;
                R(10, observableField3);
                if (observableField3 != null) {
                }
                if ((j3 & j5) != 0) {
                    if (iVar != null) {
                        observableField2 = iVar.s;
                    } else {
                        observableField2 = null;
                    }
                    aVar = aVar2;
                    R(11, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j3 & j4) == 0) {
                        themeType = null;
                    } else {
                        if (iVar != null) {
                            observableField = iVar.o;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            themeType = (ThemeType) observableField.e();
                        } else {
                            themeType = null;
                        }
                    }
                    i8 = i15;
                    hVar2 = hVar4;
                    i3 = i14;
                    i7 = i12;
                    str3 = str5;
                    hVar = hVar3;
                    bool = bool2;
                    textStyle = textStyle4;
                } else {
                    aVar = aVar2;
                }
                if ((j3 & j4) == 0) {
                    themeType = null;
                } else {
                    if (iVar != null) {
                        observableField = iVar.o;
                    } else {
                        observableField = null;
                    }
                    R(12, observableField);
                    if (observableField != null) {
                        themeType = (ThemeType) observableField.e();
                    } else {
                        themeType = null;
                    }
                }
                i8 = i15;
                hVar2 = hVar4;
                i3 = i14;
                i7 = i12;
                str3 = str5;
                hVar = hVar3;
                bool = bool2;
                textStyle = textStyle4;
            } else {
                i14 = i13;
            }
            if ((j3 & j5) != 0) {
                if (iVar != null) {
                    observableField2 = iVar.s;
                } else {
                    observableField2 = null;
                }
                aVar = aVar2;
                R(11, observableField2);
                if (observableField2 != null) {
                }
                if ((j3 & j4) == 0) {
                    themeType = null;
                } else {
                    if (iVar != null) {
                        observableField = iVar.o;
                    } else {
                        observableField = null;
                    }
                    R(12, observableField);
                    if (observableField != null) {
                        themeType = (ThemeType) observableField.e();
                    } else {
                        themeType = null;
                    }
                }
                i8 = i15;
                hVar2 = hVar4;
                i3 = i14;
                i7 = i12;
                str3 = str5;
                hVar = hVar3;
                bool = bool2;
                textStyle = textStyle4;
            } else {
                aVar = aVar2;
            }
            if ((j3 & j4) == 0) {
                themeType = null;
            } else {
                if (iVar != null) {
                    observableField = iVar.o;
                } else {
                    observableField = null;
                }
                R(12, observableField);
                if (observableField != null) {
                    themeType = (ThemeType) observableField.e();
                } else {
                    themeType = null;
                }
            }
            i8 = i15;
            hVar2 = hVar4;
            i3 = i14;
            i7 = i12;
            str3 = str5;
            hVar = hVar3;
            bool = bool2;
            textStyle = textStyle4;
        } else {
            j3 = j2;
            j4 = 28672;
            j5 = 26624;
            j6 = 25600;
            j7 = 25088;
            j8 = 24832;
            themeType = null;
            str = null;
            i2 = 0;
            i3 = 0;
            bool = null;
            textStyle = null;
            str2 = null;
            hVar = null;
            charSequence = null;
            str3 = null;
            eVar = null;
            str4 = null;
            hVar2 = null;
            i4 = 0;
            textStyle2 = null;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            i8 = 0;
            aVar = null;
        }
        if ((j3 & j7) != 0) {
            u.A(this.x, i3);
        }
        if ((j3 & 24576) != 0) {
            com.facebook.appevents.c.o0(this.x, eVar);
            com.bumptech.glide.d.y0(this.A, charSequence);
            com.bumptech.glide.d.y0(this.B, str4);
            com.bumptech.glide.d.y0(this.D, str2);
            com.facebook.appevents.c.o0(this.D, hVar);
            com.bumptech.glide.d.y0(this.E, str2);
            com.facebook.appevents.c.o0(this.E, hVar);
            com.bumptech.glide.d.y0(this.F, str3);
            com.facebook.appevents.c.o0(this.F, hVar2);
            com.bumptech.glide.d.y0(this.G, str3);
            com.facebook.appevents.c.o0(this.G, hVar2);
        }
        if ((j3 & 16384) != 0) {
            FrameLayout frameLayout = this.x;
            com.facebook.appevents.c.W(frameLayout, frameLayout.getResources().getString(in.swiggy.android.commonsui.ui.n.close), null, null, null, null);
            ConstraintLayout constraintLayout = this.z;
            in.swiggy.android.feature.egregiouscart.d.o0(constraintLayout, Float.valueOf(constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_312dp)));
            this.D.setButtonType(ButtonType.Secondary);
            NormalButton normalButton = this.F;
            ButtonType buttonType = ButtonType.Primary;
            normalButton.setButtonType(buttonType);
            this.G.setButtonType(buttonType);
        }
        if ((j3 & 24608) != 0) {
            this.A.setGravity(i2);
            this.B.setGravity(i2);
        }
        if ((j3 & j5) != 0) {
            this.A.setTextStyle(textStyle2);
        }
        if ((j3 & 24704) != 0) {
            this.B.setTextStyle(textStyle);
        }
        if ((j3 & 24577) != 0) {
            kotlin.jvm.internal.m.e(this.C, bool);
        }
        if ((j3 & 24580) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.C, str);
        }
        if ((j3 & j4) != 0) {
            com.bumptech.glide.e.S(this.D, themeType);
            com.bumptech.glide.e.S(this.F, themeType);
            com.bumptech.glide.e.S(this.G, themeType);
        }
        if ((j3 & 24584) != 0) {
            u.A(this.D, i4);
        }
        if ((j3 & j6) != 0) {
            in.swiggy.android.dls.button.a aVar3 = aVar;
            com.bumptech.glide.e.R(this.D, aVar3);
            com.bumptech.glide.e.R(this.F, aVar3);
            com.bumptech.glide.e.R(this.G, aVar3);
        }
        if ((j3 & 24578) != 0) {
            u.A(this.E, i8);
        }
        if ((j3 & j8) != 0) {
            u.A(this.F, i7);
        }
        if ((j3 & 24592) != 0) {
            u.A(this.G, i6);
        }
        if ((j3 & 24640) != 0) {
            u.A(this.H, i5);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.K != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.K = 16384L;
        }
        C();
    }
}
