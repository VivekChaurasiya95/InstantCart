package in.swiggy.android.dash.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.jvm.functions.Function0;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class d1 extends androidx.databinding.z {
    public static final SparseIntArray I;
    public final DlsTextView A;
    public final DlsTextView B;
    public in.swiggy.android.dash.timeline.list.viewModel.component.o C;
    public final LinearLayout D;
    public final FrameLayout E;
    public final ConstraintLayout F;
    public final LinearLayout G;
    public long H;
    public final DlsTextView w;
    public final DlsTextView x;
    public final DlsTextView y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dash.h.confirmation_tick, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(androidx.databinding.g gVar, View view) {
        super(13, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 12, null, I);
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[10];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[6];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[5];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[9];
        DlsTextView dlsTextView6 = (DlsTextView) objArrX[8];
        this.w = dlsTextView;
        this.x = dlsTextView2;
        this.y = dlsTextView3;
        this.z = dlsTextView4;
        this.A = dlsTextView5;
        this.B = dlsTextView6;
        this.H = -1L;
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        dlsTextView4.setTag(null);
        ((LinearLayout) objArrX[0]).setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        this.D = linearLayout;
        linearLayout.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrX[3];
        this.E = frameLayout;
        frameLayout.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[4];
        this.F = constraintLayout;
        constraintLayout.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArrX[7];
        this.G = linearLayout2;
        linearLayout2.setTag(null);
        dlsTextView5.setTag(null);
        dlsTextView6.setTag(null);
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
                    this.H |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 4096;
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
        this.C = (in.swiggy.android.dash.timeline.list.viewModel.component.o) obj;
        synchronized (this) {
            this.H |= 8192;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011e  */
    /* JADX WARN: Code duplicated, block: B:101:0x0121  */
    /* JADX WARN: Code duplicated, block: B:104:0x0129  */
    /* JADX WARN: Code duplicated, block: B:105:0x012c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0133 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x0135  */
    /* JADX WARN: Code duplicated, block: B:111:0x013a  */
    /* JADX WARN: Code duplicated, block: B:114:0x0143  */
    /* JADX WARN: Code duplicated, block: B:115:0x0148  */
    /* JADX WARN: Code duplicated, block: B:119:0x0152 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x0154  */
    /* JADX WARN: Code duplicated, block: B:121:0x0157  */
    /* JADX WARN: Code duplicated, block: B:124:0x015f  */
    /* JADX WARN: Code duplicated, block: B:125:0x0166  */
    /* JADX WARN: Code duplicated, block: B:128:0x016d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x016f  */
    /* JADX WARN: Code duplicated, block: B:130:0x0172  */
    /* JADX WARN: Code duplicated, block: B:133:0x017a  */
    /* JADX WARN: Code duplicated, block: B:134:0x018a  */
    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0052  */
    /* JADX WARN: Code duplicated, block: B:39:0x0078 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x007a  */
    /* JADX WARN: Code duplicated, block: B:41:0x007d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0084  */
    /* JADX WARN: Code duplicated, block: B:45:0x0087  */
    /* JADX WARN: Code duplicated, block: B:48:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0090  */
    /* JADX WARN: Code duplicated, block: B:51:0x0095  */
    /* JADX WARN: Code duplicated, block: B:54:0x009d  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00af  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:75:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:81:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:88:0x0100 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0102  */
    /* JADX WARN: Code duplicated, block: B:91:0x0107  */
    /* JADX WARN: Code duplicated, block: B:94:0x0110  */
    /* JADX WARN: Code duplicated, block: B:95:0x0113  */
    /* JADX WARN: Code duplicated, block: B:99:0x011c A[DONT_INVERT] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        int i2;
        int i3;
        Function0 function0;
        int i4;
        int i5;
        String str;
        CharSequence charSequence;
        String str2;
        String str3;
        int i6;
        int i7;
        String str4;
        String str5;
        int i8;
        String str6;
        CharSequence charSequence2;
        String str7;
        String str8;
        int i9;
        Function0 function1;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        ObservableInt observableInt3;
        ObservableField observableField3;
        ObservableField observableField4;
        ObservableField observableField5;
        ObservableField observableField6;
        ObservableInt observableInt4;
        synchronized (this) {
            j2 = this.H;
            this.H = 0L;
        }
        in.swiggy.android.dash.timeline.list.viewModel.component.o oVar = this.C;
        if ((32767 & j2) != 0) {
            if ((j2 & 24577) == 0) {
                i4 = 0;
            } else {
                ObservableInt observableInt5 = oVar != null ? oVar.s : null;
                R(0, observableInt5);
                if (observableInt5 != null) {
                    i4 = observableInt5.b;
                } else {
                    i4 = 0;
                }
            }
            if ((j2 & 24578) == 0) {
                i8 = 0;
            } else {
                ObservableInt observableInt6 = oVar != null ? oVar.n : null;
                R(1, observableInt6);
                if (observableInt6 != null) {
                    i8 = observableInt6.b;
                } else {
                    i8 = 0;
                }
            }
            if ((j2 & 24580) != 0) {
                ObservableField observableField7 = oVar != null ? oVar.t : null;
                j4 = 28672;
                R(2, observableField7);
                str6 = observableField7 != null ? (String) observableField7.e() : null;
                if ((j2 & 24584) == 0) {
                    i5 = 0;
                } else {
                    if (oVar != null) {
                        observableInt4 = oVar.o;
                    } else {
                        observableInt4 = null;
                    }
                    R(3, observableInt4);
                    if (observableInt4 != null) {
                        i5 = observableInt4.b;
                    } else {
                        i5 = 0;
                    }
                }
                if ((j2 & 24592) != 0) {
                    if (oVar != null) {
                        observableField6 = oVar.w;
                    } else {
                        observableField6 = null;
                    }
                    j5 = 26624;
                    R(4, observableField6);
                    charSequence2 = observableField6 != null ? (CharSequence) observableField6.e() : null;
                    if ((j2 & 24608) == 0) {
                        str7 = null;
                    } else {
                        if (oVar != null) {
                            observableField5 = oVar.p;
                        } else {
                            observableField5 = null;
                        }
                        R(5, observableField5);
                        if (observableField5 != null) {
                            str7 = (String) observableField5.e();
                        } else {
                            str7 = null;
                        }
                    }
                    if ((j2 & 24640) != 0) {
                        if (oVar != null) {
                            observableField4 = oVar.q;
                        } else {
                            observableField4 = null;
                        }
                        j6 = 25600;
                        R(6, observableField4);
                        str2 = observableField4 != null ? (String) observableField4.e() : null;
                        if ((j2 & 24704) == 0) {
                            str8 = null;
                        } else {
                            if (oVar != null) {
                                observableField3 = oVar.u;
                            } else {
                                observableField3 = null;
                            }
                            R(7, observableField3);
                            if (observableField3 != null) {
                                str8 = (String) observableField3.e();
                            } else {
                                str8 = null;
                            }
                        }
                        if ((j2 & 24832) != 0) {
                            if (oVar != null) {
                                observableInt3 = oVar.f41089m;
                            } else {
                                observableInt3 = null;
                            }
                            j7 = 25088;
                            R(8, observableInt3);
                            i6 = observableInt3 != null ? observableInt3.b : 0;
                            if ((j2 & j7) == 0) {
                                i7 = 0;
                            } else {
                                if (oVar != null) {
                                    observableInt2 = oVar.r;
                                } else {
                                    observableInt2 = null;
                                }
                                R(9, observableInt2);
                                if (observableInt2 != null) {
                                    i7 = observableInt2.b;
                                } else {
                                    i7 = 0;
                                }
                            }
                            if ((j2 & j6) != 0) {
                                if (oVar != null) {
                                    observableInt = oVar.x;
                                } else {
                                    observableInt = null;
                                }
                                j3 = 24832;
                                R(10, observableInt);
                                i9 = observableInt != null ? observableInt.b : 0;
                                if ((j2 & j5) == 0) {
                                    function1 = null;
                                } else {
                                    if (oVar != null) {
                                        observableField2 = oVar.f41087k;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                        function1 = (Function0) observableField2.e();
                                    } else {
                                        function1 = null;
                                    }
                                }
                                if ((j2 & j4) == 0) {
                                    i2 = i8;
                                    str5 = str6;
                                    function0 = function1;
                                    i3 = i9;
                                    str4 = str8;
                                    str3 = str7;
                                    charSequence = charSequence2;
                                    str = null;
                                } else {
                                    if (oVar != null) {
                                        observableField = oVar.v;
                                    } else {
                                        observableField = null;
                                    }
                                    R(12, observableField);
                                    if (observableField != null) {
                                        str5 = str6;
                                        function0 = function1;
                                        str4 = str8;
                                        str3 = str7;
                                        charSequence = charSequence2;
                                        str = (String) observableField.e();
                                        i2 = i8;
                                        i3 = i9;
                                    } else {
                                        i2 = i8;
                                        str5 = str6;
                                        function0 = function1;
                                        i3 = i9;
                                        str4 = str8;
                                        str3 = str7;
                                        charSequence = charSequence2;
                                        str = null;
                                    }
                                }
                            } else {
                                j3 = 24832;
                            }
                            if ((j2 & j5) == 0) {
                                function1 = null;
                            } else {
                                if (oVar != null) {
                                    observableField2 = oVar.f41087k;
                                } else {
                                    observableField2 = null;
                                }
                                R(11, observableField2);
                                if (observableField2 != null) {
                                    function1 = (Function0) observableField2.e();
                                } else {
                                    function1 = null;
                                }
                            }
                            if ((j2 & j4) == 0) {
                                i2 = i8;
                                str5 = str6;
                                function0 = function1;
                                i3 = i9;
                                str4 = str8;
                                str3 = str7;
                                charSequence = charSequence2;
                                str = null;
                            } else {
                                if (oVar != null) {
                                    observableField = oVar.v;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    str5 = str6;
                                    function0 = function1;
                                    str4 = str8;
                                    str3 = str7;
                                    charSequence = charSequence2;
                                    str = (String) observableField.e();
                                    i2 = i8;
                                    i3 = i9;
                                } else {
                                    i2 = i8;
                                    str5 = str6;
                                    function0 = function1;
                                    i3 = i9;
                                    str4 = str8;
                                    str3 = str7;
                                    charSequence = charSequence2;
                                    str = null;
                                }
                            }
                        } else {
                            j7 = 25088;
                        }
                        if ((j2 & j7) == 0) {
                            i7 = 0;
                        } else {
                            if (oVar != null) {
                                observableInt2 = oVar.r;
                            } else {
                                observableInt2 = null;
                            }
                            R(9, observableInt2);
                            if (observableInt2 != null) {
                                i7 = observableInt2.b;
                            } else {
                                i7 = 0;
                            }
                        }
                        if ((j2 & j6) != 0) {
                            if (oVar != null) {
                                observableInt = oVar.x;
                            } else {
                                observableInt = null;
                            }
                            j3 = 24832;
                            R(10, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j2 & j5) == 0) {
                                function1 = null;
                            } else {
                                if (oVar != null) {
                                    observableField2 = oVar.f41087k;
                                } else {
                                    observableField2 = null;
                                }
                                R(11, observableField2);
                                if (observableField2 != null) {
                                    function1 = (Function0) observableField2.e();
                                } else {
                                    function1 = null;
                                }
                            }
                            if ((j2 & j4) == 0) {
                                i2 = i8;
                                str5 = str6;
                                function0 = function1;
                                i3 = i9;
                                str4 = str8;
                                str3 = str7;
                                charSequence = charSequence2;
                                str = null;
                            } else {
                                if (oVar != null) {
                                    observableField = oVar.v;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    str5 = str6;
                                    function0 = function1;
                                    str4 = str8;
                                    str3 = str7;
                                    charSequence = charSequence2;
                                    str = (String) observableField.e();
                                    i2 = i8;
                                    i3 = i9;
                                } else {
                                    i2 = i8;
                                    str5 = str6;
                                    function0 = function1;
                                    i3 = i9;
                                    str4 = str8;
                                    str3 = str7;
                                    charSequence = charSequence2;
                                    str = null;
                                }
                            }
                        } else {
                            j3 = 24832;
                        }
                        if ((j2 & j5) == 0) {
                            function1 = null;
                        } else {
                            if (oVar != null) {
                                observableField2 = oVar.f41087k;
                            } else {
                                observableField2 = null;
                            }
                            R(11, observableField2);
                            if (observableField2 != null) {
                                function1 = (Function0) observableField2.e();
                            } else {
                                function1 = null;
                            }
                        }
                        if ((j2 & j4) == 0) {
                            i2 = i8;
                            str5 = str6;
                            function0 = function1;
                            i3 = i9;
                            str4 = str8;
                            str3 = str7;
                            charSequence = charSequence2;
                            str = null;
                        } else {
                            if (oVar != null) {
                                observableField = oVar.v;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                str5 = str6;
                                function0 = function1;
                                str4 = str8;
                                str3 = str7;
                                charSequence = charSequence2;
                                str = (String) observableField.e();
                                i2 = i8;
                                i3 = i9;
                            } else {
                                i2 = i8;
                                str5 = str6;
                                function0 = function1;
                                i3 = i9;
                                str4 = str8;
                                str3 = str7;
                                charSequence = charSequence2;
                                str = null;
                            }
                        }
                    } else {
                        j6 = 25600;
                    }
                    if ((j2 & 24704) == 0) {
                        str8 = null;
                    } else {
                        if (oVar != null) {
                            observableField3 = oVar.u;
                        } else {
                            observableField3 = null;
                        }
                        R(7, observableField3);
                        if (observableField3 != null) {
                            str8 = (String) observableField3.e();
                        } else {
                            str8 = null;
                        }
                    }
                    if ((j2 & 24832) != 0) {
                        if (oVar != null) {
                            observableInt3 = oVar.f41089m;
                        } else {
                            observableInt3 = null;
                        }
                        j7 = 25088;
                        R(8, observableInt3);
                        if (observableInt3 != null) {
                        }
                        if ((j2 & j7) == 0) {
                            i7 = 0;
                        } else {
                            if (oVar != null) {
                                observableInt2 = oVar.r;
                            } else {
                                observableInt2 = null;
                            }
                            R(9, observableInt2);
                            if (observableInt2 != null) {
                                i7 = observableInt2.b;
                            } else {
                                i7 = 0;
                            }
                        }
                        if ((j2 & j6) != 0) {
                            if (oVar != null) {
                                observableInt = oVar.x;
                            } else {
                                observableInt = null;
                            }
                            j3 = 24832;
                            R(10, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j2 & j5) == 0) {
                                function1 = null;
                            } else {
                                if (oVar != null) {
                                    observableField2 = oVar.f41087k;
                                } else {
                                    observableField2 = null;
                                }
                                R(11, observableField2);
                                if (observableField2 != null) {
                                    function1 = (Function0) observableField2.e();
                                } else {
                                    function1 = null;
                                }
                            }
                            if ((j2 & j4) == 0) {
                                i2 = i8;
                                str5 = str6;
                                function0 = function1;
                                i3 = i9;
                                str4 = str8;
                                str3 = str7;
                                charSequence = charSequence2;
                                str = null;
                            } else {
                                if (oVar != null) {
                                    observableField = oVar.v;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    str5 = str6;
                                    function0 = function1;
                                    str4 = str8;
                                    str3 = str7;
                                    charSequence = charSequence2;
                                    str = (String) observableField.e();
                                    i2 = i8;
                                    i3 = i9;
                                } else {
                                    i2 = i8;
                                    str5 = str6;
                                    function0 = function1;
                                    i3 = i9;
                                    str4 = str8;
                                    str3 = str7;
                                    charSequence = charSequence2;
                                    str = null;
                                }
                            }
                        } else {
                            j3 = 24832;
                        }
                        if ((j2 & j5) == 0) {
                            function1 = null;
                        } else {
                            if (oVar != null) {
                                observableField2 = oVar.f41087k;
                            } else {
                                observableField2 = null;
                            }
                            R(11, observableField2);
                            if (observableField2 != null) {
                                function1 = (Function0) observableField2.e();
                            } else {
                                function1 = null;
                            }
                        }
                        if ((j2 & j4) == 0) {
                            i2 = i8;
                            str5 = str6;
                            function0 = function1;
                            i3 = i9;
                            str4 = str8;
                            str3 = str7;
                            charSequence = charSequence2;
                            str = null;
                        } else {
                            if (oVar != null) {
                                observableField = oVar.v;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                str5 = str6;
                                function0 = function1;
                                str4 = str8;
                                str3 = str7;
                                charSequence = charSequence2;
                                str = (String) observableField.e();
                                i2 = i8;
                                i3 = i9;
                            } else {
                                i2 = i8;
                                str5 = str6;
                                function0 = function1;
                                i3 = i9;
                                str4 = str8;
                                str3 = str7;
                                charSequence = charSequence2;
                                str = null;
                            }
                        }
                    } else {
                        j7 = 25088;
                    }
                    if ((j2 & j7) == 0) {
                        i7 = 0;
                    } else {
                        if (oVar != null) {
                            observableInt2 = oVar.r;
                        } else {
                            observableInt2 = null;
                        }
                        R(9, observableInt2);
                        if (observableInt2 != null) {
                            i7 = observableInt2.b;
                        } else {
                            i7 = 0;
                        }
                    }
                    if ((j2 & j6) != 0) {
                        if (oVar != null) {
                            observableInt = oVar.x;
                        } else {
                            observableInt = null;
                        }
                        j3 = 24832;
                        R(10, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j2 & j5) == 0) {
                            function1 = null;
                        } else {
                            if (oVar != null) {
                                observableField2 = oVar.f41087k;
                            } else {
                                observableField2 = null;
                            }
                            R(11, observableField2);
                            if (observableField2 != null) {
                                function1 = (Function0) observableField2.e();
                            } else {
                                function1 = null;
                            }
                        }
                        if ((j2 & j4) == 0) {
                            i2 = i8;
                            str5 = str6;
                            function0 = function1;
                            i3 = i9;
                            str4 = str8;
                            str3 = str7;
                            charSequence = charSequence2;
                            str = null;
                        } else {
                            if (oVar != null) {
                                observableField = oVar.v;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                str5 = str6;
                                function0 = function1;
                                str4 = str8;
                                str3 = str7;
                                charSequence = charSequence2;
                                str = (String) observableField.e();
                                i2 = i8;
                                i3 = i9;
                            } else {
                                i2 = i8;
                                str5 = str6;
                                function0 = function1;
                                i3 = i9;
                                str4 = str8;
                                str3 = str7;
                                charSequence = charSequence2;
                                str = null;
                            }
                        }
                    } else {
                        j3 = 24832;
                    }
                    if ((j2 & j5) == 0) {
                        function1 = null;
                    } else {
                        if (oVar != null) {
                            observableField2 = oVar.f41087k;
                        } else {
                            observableField2 = null;
                        }
                        R(11, observableField2);
                        if (observableField2 != null) {
                            function1 = (Function0) observableField2.e();
                        } else {
                            function1 = null;
                        }
                    }
                    if ((j2 & j4) == 0) {
                        i2 = i8;
                        str5 = str6;
                        function0 = function1;
                        i3 = i9;
                        str4 = str8;
                        str3 = str7;
                        charSequence = charSequence2;
                        str = null;
                    } else {
                        if (oVar != null) {
                            observableField = oVar.v;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            str5 = str6;
                            function0 = function1;
                            str4 = str8;
                            str3 = str7;
                            charSequence = charSequence2;
                            str = (String) observableField.e();
                            i2 = i8;
                            i3 = i9;
                        } else {
                            i2 = i8;
                            str5 = str6;
                            function0 = function1;
                            i3 = i9;
                            str4 = str8;
                            str3 = str7;
                            charSequence = charSequence2;
                            str = null;
                        }
                    }
                } else {
                    j5 = 26624;
                }
                if ((j2 & 24608) == 0) {
                    str7 = null;
                } else {
                    if (oVar != null) {
                        observableField5 = oVar.p;
                    } else {
                        observableField5 = null;
                    }
                    R(5, observableField5);
                    if (observableField5 != null) {
                        str7 = (String) observableField5.e();
                    } else {
                        str7 = null;
                    }
                }
                if ((j2 & 24640) != 0) {
                    if (oVar != null) {
                        observableField4 = oVar.q;
                    } else {
                        observableField4 = null;
                    }
                    j6 = 25600;
                    R(6, observableField4);
                    if (observableField4 != null) {
                    }
                    if ((j2 & 24704) == 0) {
                        str8 = null;
                    } else {
                        if (oVar != null) {
                            observableField3 = oVar.u;
                        } else {
                            observableField3 = null;
                        }
                        R(7, observableField3);
                        if (observableField3 != null) {
                            str8 = (String) observableField3.e();
                        } else {
                            str8 = null;
                        }
                    }
                    if ((j2 & 24832) != 0) {
                        if (oVar != null) {
                            observableInt3 = oVar.f41089m;
                        } else {
                            observableInt3 = null;
                        }
                        j7 = 25088;
                        R(8, observableInt3);
                        if (observableInt3 != null) {
                        }
                        if ((j2 & j7) == 0) {
                            i7 = 0;
                        } else {
                            if (oVar != null) {
                                observableInt2 = oVar.r;
                            } else {
                                observableInt2 = null;
                            }
                            R(9, observableInt2);
                            if (observableInt2 != null) {
                                i7 = observableInt2.b;
                            } else {
                                i7 = 0;
                            }
                        }
                        if ((j2 & j6) != 0) {
                            if (oVar != null) {
                                observableInt = oVar.x;
                            } else {
                                observableInt = null;
                            }
                            j3 = 24832;
                            R(10, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j2 & j5) == 0) {
                                function1 = null;
                            } else {
                                if (oVar != null) {
                                    observableField2 = oVar.f41087k;
                                } else {
                                    observableField2 = null;
                                }
                                R(11, observableField2);
                                if (observableField2 != null) {
                                    function1 = (Function0) observableField2.e();
                                } else {
                                    function1 = null;
                                }
                            }
                            if ((j2 & j4) == 0) {
                                i2 = i8;
                                str5 = str6;
                                function0 = function1;
                                i3 = i9;
                                str4 = str8;
                                str3 = str7;
                                charSequence = charSequence2;
                                str = null;
                            } else {
                                if (oVar != null) {
                                    observableField = oVar.v;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    str5 = str6;
                                    function0 = function1;
                                    str4 = str8;
                                    str3 = str7;
                                    charSequence = charSequence2;
                                    str = (String) observableField.e();
                                    i2 = i8;
                                    i3 = i9;
                                } else {
                                    i2 = i8;
                                    str5 = str6;
                                    function0 = function1;
                                    i3 = i9;
                                    str4 = str8;
                                    str3 = str7;
                                    charSequence = charSequence2;
                                    str = null;
                                }
                            }
                        } else {
                            j3 = 24832;
                        }
                        if ((j2 & j5) == 0) {
                            function1 = null;
                        } else {
                            if (oVar != null) {
                                observableField2 = oVar.f41087k;
                            } else {
                                observableField2 = null;
                            }
                            R(11, observableField2);
                            if (observableField2 != null) {
                                function1 = (Function0) observableField2.e();
                            } else {
                                function1 = null;
                            }
                        }
                        if ((j2 & j4) == 0) {
                            i2 = i8;
                            str5 = str6;
                            function0 = function1;
                            i3 = i9;
                            str4 = str8;
                            str3 = str7;
                            charSequence = charSequence2;
                            str = null;
                        } else {
                            if (oVar != null) {
                                observableField = oVar.v;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                str5 = str6;
                                function0 = function1;
                                str4 = str8;
                                str3 = str7;
                                charSequence = charSequence2;
                                str = (String) observableField.e();
                                i2 = i8;
                                i3 = i9;
                            } else {
                                i2 = i8;
                                str5 = str6;
                                function0 = function1;
                                i3 = i9;
                                str4 = str8;
                                str3 = str7;
                                charSequence = charSequence2;
                                str = null;
                            }
                        }
                    } else {
                        j7 = 25088;
                    }
                    if ((j2 & j7) == 0) {
                        i7 = 0;
                    } else {
                        if (oVar != null) {
                            observableInt2 = oVar.r;
                        } else {
                            observableInt2 = null;
                        }
                        R(9, observableInt2);
                        if (observableInt2 != null) {
                            i7 = observableInt2.b;
                        } else {
                            i7 = 0;
                        }
                    }
                    if ((j2 & j6) != 0) {
                        if (oVar != null) {
                            observableInt = oVar.x;
                        } else {
                            observableInt = null;
                        }
                        j3 = 24832;
                        R(10, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j2 & j5) == 0) {
                            function1 = null;
                        } else {
                            if (oVar != null) {
                                observableField2 = oVar.f41087k;
                            } else {
                                observableField2 = null;
                            }
                            R(11, observableField2);
                            if (observableField2 != null) {
                                function1 = (Function0) observableField2.e();
                            } else {
                                function1 = null;
                            }
                        }
                        if ((j2 & j4) == 0) {
                            i2 = i8;
                            str5 = str6;
                            function0 = function1;
                            i3 = i9;
                            str4 = str8;
                            str3 = str7;
                            charSequence = charSequence2;
                            str = null;
                        } else {
                            if (oVar != null) {
                                observableField = oVar.v;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                str5 = str6;
                                function0 = function1;
                                str4 = str8;
                                str3 = str7;
                                charSequence = charSequence2;
                                str = (String) observableField.e();
                                i2 = i8;
                                i3 = i9;
                            } else {
                                i2 = i8;
                                str5 = str6;
                                function0 = function1;
                                i3 = i9;
                                str4 = str8;
                                str3 = str7;
                                charSequence = charSequence2;
                                str = null;
                            }
                        }
                    } else {
                        j3 = 24832;
                    }
                    if ((j2 & j5) == 0) {
                        function1 = null;
                    } else {
                        if (oVar != null) {
                            observableField2 = oVar.f41087k;
                        } else {
                            observableField2 = null;
                        }
                        R(11, observableField2);
                        if (observableField2 != null) {
                            function1 = (Function0) observableField2.e();
                        } else {
                            function1 = null;
                        }
                    }
                    if ((j2 & j4) == 0) {
                        i2 = i8;
                        str5 = str6;
                        function0 = function1;
                        i3 = i9;
                        str4 = str8;
                        str3 = str7;
                        charSequence = charSequence2;
                        str = null;
                    } else {
                        if (oVar != null) {
                            observableField = oVar.v;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            str5 = str6;
                            function0 = function1;
                            str4 = str8;
                            str3 = str7;
                            charSequence = charSequence2;
                            str = (String) observableField.e();
                            i2 = i8;
                            i3 = i9;
                        } else {
                            i2 = i8;
                            str5 = str6;
                            function0 = function1;
                            i3 = i9;
                            str4 = str8;
                            str3 = str7;
                            charSequence = charSequence2;
                            str = null;
                        }
                    }
                } else {
                    j6 = 25600;
                }
                if ((j2 & 24704) == 0) {
                    str8 = null;
                } else {
                    if (oVar != null) {
                        observableField3 = oVar.u;
                    } else {
                        observableField3 = null;
                    }
                    R(7, observableField3);
                    if (observableField3 != null) {
                        str8 = (String) observableField3.e();
                    } else {
                        str8 = null;
                    }
                }
                if ((j2 & 24832) != 0) {
                    if (oVar != null) {
                        observableInt3 = oVar.f41089m;
                    } else {
                        observableInt3 = null;
                    }
                    j7 = 25088;
                    R(8, observableInt3);
                    if (observableInt3 != null) {
                    }
                    if ((j2 & j7) == 0) {
                        i7 = 0;
                    } else {
                        if (oVar != null) {
                            observableInt2 = oVar.r;
                        } else {
                            observableInt2 = null;
                        }
                        R(9, observableInt2);
                        if (observableInt2 != null) {
                            i7 = observableInt2.b;
                        } else {
                            i7 = 0;
                        }
                    }
                    if ((j2 & j6) != 0) {
                        if (oVar != null) {
                            observableInt = oVar.x;
                        } else {
                            observableInt = null;
                        }
                        j3 = 24832;
                        R(10, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j2 & j5) == 0) {
                            function1 = null;
                        } else {
                            if (oVar != null) {
                                observableField2 = oVar.f41087k;
                            } else {
                                observableField2 = null;
                            }
                            R(11, observableField2);
                            if (observableField2 != null) {
                                function1 = (Function0) observableField2.e();
                            } else {
                                function1 = null;
                            }
                        }
                        if ((j2 & j4) == 0) {
                            i2 = i8;
                            str5 = str6;
                            function0 = function1;
                            i3 = i9;
                            str4 = str8;
                            str3 = str7;
                            charSequence = charSequence2;
                            str = null;
                        } else {
                            if (oVar != null) {
                                observableField = oVar.v;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                str5 = str6;
                                function0 = function1;
                                str4 = str8;
                                str3 = str7;
                                charSequence = charSequence2;
                                str = (String) observableField.e();
                                i2 = i8;
                                i3 = i9;
                            } else {
                                i2 = i8;
                                str5 = str6;
                                function0 = function1;
                                i3 = i9;
                                str4 = str8;
                                str3 = str7;
                                charSequence = charSequence2;
                                str = null;
                            }
                        }
                    } else {
                        j3 = 24832;
                    }
                    if ((j2 & j5) == 0) {
                        function1 = null;
                    } else {
                        if (oVar != null) {
                            observableField2 = oVar.f41087k;
                        } else {
                            observableField2 = null;
                        }
                        R(11, observableField2);
                        if (observableField2 != null) {
                            function1 = (Function0) observableField2.e();
                        } else {
                            function1 = null;
                        }
                    }
                    if ((j2 & j4) == 0) {
                        i2 = i8;
                        str5 = str6;
                        function0 = function1;
                        i3 = i9;
                        str4 = str8;
                        str3 = str7;
                        charSequence = charSequence2;
                        str = null;
                    } else {
                        if (oVar != null) {
                            observableField = oVar.v;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            str5 = str6;
                            function0 = function1;
                            str4 = str8;
                            str3 = str7;
                            charSequence = charSequence2;
                            str = (String) observableField.e();
                            i2 = i8;
                            i3 = i9;
                        } else {
                            i2 = i8;
                            str5 = str6;
                            function0 = function1;
                            i3 = i9;
                            str4 = str8;
                            str3 = str7;
                            charSequence = charSequence2;
                            str = null;
                        }
                    }
                } else {
                    j7 = 25088;
                }
                if ((j2 & j7) == 0) {
                    i7 = 0;
                } else {
                    if (oVar != null) {
                        observableInt2 = oVar.r;
                    } else {
                        observableInt2 = null;
                    }
                    R(9, observableInt2);
                    if (observableInt2 != null) {
                        i7 = observableInt2.b;
                    } else {
                        i7 = 0;
                    }
                }
                if ((j2 & j6) != 0) {
                    if (oVar != null) {
                        observableInt = oVar.x;
                    } else {
                        observableInt = null;
                    }
                    j3 = 24832;
                    R(10, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j2 & j5) == 0) {
                        function1 = null;
                    } else {
                        if (oVar != null) {
                            observableField2 = oVar.f41087k;
                        } else {
                            observableField2 = null;
                        }
                        R(11, observableField2);
                        if (observableField2 != null) {
                            function1 = (Function0) observableField2.e();
                        } else {
                            function1 = null;
                        }
                    }
                    if ((j2 & j4) == 0) {
                        i2 = i8;
                        str5 = str6;
                        function0 = function1;
                        i3 = i9;
                        str4 = str8;
                        str3 = str7;
                        charSequence = charSequence2;
                        str = null;
                    } else {
                        if (oVar != null) {
                            observableField = oVar.v;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            str5 = str6;
                            function0 = function1;
                            str4 = str8;
                            str3 = str7;
                            charSequence = charSequence2;
                            str = (String) observableField.e();
                            i2 = i8;
                            i3 = i9;
                        } else {
                            i2 = i8;
                            str5 = str6;
                            function0 = function1;
                            i3 = i9;
                            str4 = str8;
                            str3 = str7;
                            charSequence = charSequence2;
                            str = null;
                        }
                    }
                } else {
                    j3 = 24832;
                }
                if ((j2 & j5) == 0) {
                    function1 = null;
                } else {
                    if (oVar != null) {
                        observableField2 = oVar.f41087k;
                    } else {
                        observableField2 = null;
                    }
                    R(11, observableField2);
                    if (observableField2 != null) {
                        function1 = (Function0) observableField2.e();
                    } else {
                        function1 = null;
                    }
                }
                if ((j2 & j4) == 0) {
                    i2 = i8;
                    str5 = str6;
                    function0 = function1;
                    i3 = i9;
                    str4 = str8;
                    str3 = str7;
                    charSequence = charSequence2;
                    str = null;
                } else {
                    if (oVar != null) {
                        observableField = oVar.v;
                    } else {
                        observableField = null;
                    }
                    R(12, observableField);
                    if (observableField != null) {
                        str5 = str6;
                        function0 = function1;
                        str4 = str8;
                        str3 = str7;
                        charSequence = charSequence2;
                        str = (String) observableField.e();
                        i2 = i8;
                        i3 = i9;
                    } else {
                        i2 = i8;
                        str5 = str6;
                        function0 = function1;
                        i3 = i9;
                        str4 = str8;
                        str3 = str7;
                        charSequence = charSequence2;
                        str = null;
                    }
                }
            } else {
                j4 = 28672;
            }
            if ((j2 & 24584) == 0) {
                i5 = 0;
            } else {
                if (oVar != null) {
                    observableInt4 = oVar.o;
                } else {
                    observableInt4 = null;
                }
                R(3, observableInt4);
                if (observableInt4 != null) {
                    i5 = observableInt4.b;
                } else {
                    i5 = 0;
                }
            }
            if ((j2 & 24592) != 0) {
                if (oVar != null) {
                    observableField6 = oVar.w;
                } else {
                    observableField6 = null;
                }
                j5 = 26624;
                R(4, observableField6);
                if (observableField6 != null) {
                }
                if ((j2 & 24608) == 0) {
                    str7 = null;
                } else {
                    if (oVar != null) {
                        observableField5 = oVar.p;
                    } else {
                        observableField5 = null;
                    }
                    R(5, observableField5);
                    if (observableField5 != null) {
                        str7 = (String) observableField5.e();
                    } else {
                        str7 = null;
                    }
                }
                if ((j2 & 24640) != 0) {
                    if (oVar != null) {
                        observableField4 = oVar.q;
                    } else {
                        observableField4 = null;
                    }
                    j6 = 25600;
                    R(6, observableField4);
                    if (observableField4 != null) {
                    }
                    if ((j2 & 24704) == 0) {
                        str8 = null;
                    } else {
                        if (oVar != null) {
                            observableField3 = oVar.u;
                        } else {
                            observableField3 = null;
                        }
                        R(7, observableField3);
                        if (observableField3 != null) {
                            str8 = (String) observableField3.e();
                        } else {
                            str8 = null;
                        }
                    }
                    if ((j2 & 24832) != 0) {
                        if (oVar != null) {
                            observableInt3 = oVar.f41089m;
                        } else {
                            observableInt3 = null;
                        }
                        j7 = 25088;
                        R(8, observableInt3);
                        if (observableInt3 != null) {
                        }
                        if ((j2 & j7) == 0) {
                            i7 = 0;
                        } else {
                            if (oVar != null) {
                                observableInt2 = oVar.r;
                            } else {
                                observableInt2 = null;
                            }
                            R(9, observableInt2);
                            if (observableInt2 != null) {
                                i7 = observableInt2.b;
                            } else {
                                i7 = 0;
                            }
                        }
                        if ((j2 & j6) != 0) {
                            if (oVar != null) {
                                observableInt = oVar.x;
                            } else {
                                observableInt = null;
                            }
                            j3 = 24832;
                            R(10, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j2 & j5) == 0) {
                                function1 = null;
                            } else {
                                if (oVar != null) {
                                    observableField2 = oVar.f41087k;
                                } else {
                                    observableField2 = null;
                                }
                                R(11, observableField2);
                                if (observableField2 != null) {
                                    function1 = (Function0) observableField2.e();
                                } else {
                                    function1 = null;
                                }
                            }
                            if ((j2 & j4) == 0) {
                                i2 = i8;
                                str5 = str6;
                                function0 = function1;
                                i3 = i9;
                                str4 = str8;
                                str3 = str7;
                                charSequence = charSequence2;
                                str = null;
                            } else {
                                if (oVar != null) {
                                    observableField = oVar.v;
                                } else {
                                    observableField = null;
                                }
                                R(12, observableField);
                                if (observableField != null) {
                                    str5 = str6;
                                    function0 = function1;
                                    str4 = str8;
                                    str3 = str7;
                                    charSequence = charSequence2;
                                    str = (String) observableField.e();
                                    i2 = i8;
                                    i3 = i9;
                                } else {
                                    i2 = i8;
                                    str5 = str6;
                                    function0 = function1;
                                    i3 = i9;
                                    str4 = str8;
                                    str3 = str7;
                                    charSequence = charSequence2;
                                    str = null;
                                }
                            }
                        } else {
                            j3 = 24832;
                        }
                        if ((j2 & j5) == 0) {
                            function1 = null;
                        } else {
                            if (oVar != null) {
                                observableField2 = oVar.f41087k;
                            } else {
                                observableField2 = null;
                            }
                            R(11, observableField2);
                            if (observableField2 != null) {
                                function1 = (Function0) observableField2.e();
                            } else {
                                function1 = null;
                            }
                        }
                        if ((j2 & j4) == 0) {
                            i2 = i8;
                            str5 = str6;
                            function0 = function1;
                            i3 = i9;
                            str4 = str8;
                            str3 = str7;
                            charSequence = charSequence2;
                            str = null;
                        } else {
                            if (oVar != null) {
                                observableField = oVar.v;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                str5 = str6;
                                function0 = function1;
                                str4 = str8;
                                str3 = str7;
                                charSequence = charSequence2;
                                str = (String) observableField.e();
                                i2 = i8;
                                i3 = i9;
                            } else {
                                i2 = i8;
                                str5 = str6;
                                function0 = function1;
                                i3 = i9;
                                str4 = str8;
                                str3 = str7;
                                charSequence = charSequence2;
                                str = null;
                            }
                        }
                    } else {
                        j7 = 25088;
                    }
                    if ((j2 & j7) == 0) {
                        i7 = 0;
                    } else {
                        if (oVar != null) {
                            observableInt2 = oVar.r;
                        } else {
                            observableInt2 = null;
                        }
                        R(9, observableInt2);
                        if (observableInt2 != null) {
                            i7 = observableInt2.b;
                        } else {
                            i7 = 0;
                        }
                    }
                    if ((j2 & j6) != 0) {
                        if (oVar != null) {
                            observableInt = oVar.x;
                        } else {
                            observableInt = null;
                        }
                        j3 = 24832;
                        R(10, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j2 & j5) == 0) {
                            function1 = null;
                        } else {
                            if (oVar != null) {
                                observableField2 = oVar.f41087k;
                            } else {
                                observableField2 = null;
                            }
                            R(11, observableField2);
                            if (observableField2 != null) {
                                function1 = (Function0) observableField2.e();
                            } else {
                                function1 = null;
                            }
                        }
                        if ((j2 & j4) == 0) {
                            i2 = i8;
                            str5 = str6;
                            function0 = function1;
                            i3 = i9;
                            str4 = str8;
                            str3 = str7;
                            charSequence = charSequence2;
                            str = null;
                        } else {
                            if (oVar != null) {
                                observableField = oVar.v;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                str5 = str6;
                                function0 = function1;
                                str4 = str8;
                                str3 = str7;
                                charSequence = charSequence2;
                                str = (String) observableField.e();
                                i2 = i8;
                                i3 = i9;
                            } else {
                                i2 = i8;
                                str5 = str6;
                                function0 = function1;
                                i3 = i9;
                                str4 = str8;
                                str3 = str7;
                                charSequence = charSequence2;
                                str = null;
                            }
                        }
                    } else {
                        j3 = 24832;
                    }
                    if ((j2 & j5) == 0) {
                        function1 = null;
                    } else {
                        if (oVar != null) {
                            observableField2 = oVar.f41087k;
                        } else {
                            observableField2 = null;
                        }
                        R(11, observableField2);
                        if (observableField2 != null) {
                            function1 = (Function0) observableField2.e();
                        } else {
                            function1 = null;
                        }
                    }
                    if ((j2 & j4) == 0) {
                        i2 = i8;
                        str5 = str6;
                        function0 = function1;
                        i3 = i9;
                        str4 = str8;
                        str3 = str7;
                        charSequence = charSequence2;
                        str = null;
                    } else {
                        if (oVar != null) {
                            observableField = oVar.v;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            str5 = str6;
                            function0 = function1;
                            str4 = str8;
                            str3 = str7;
                            charSequence = charSequence2;
                            str = (String) observableField.e();
                            i2 = i8;
                            i3 = i9;
                        } else {
                            i2 = i8;
                            str5 = str6;
                            function0 = function1;
                            i3 = i9;
                            str4 = str8;
                            str3 = str7;
                            charSequence = charSequence2;
                            str = null;
                        }
                    }
                } else {
                    j6 = 25600;
                }
                if ((j2 & 24704) == 0) {
                    str8 = null;
                } else {
                    if (oVar != null) {
                        observableField3 = oVar.u;
                    } else {
                        observableField3 = null;
                    }
                    R(7, observableField3);
                    if (observableField3 != null) {
                        str8 = (String) observableField3.e();
                    } else {
                        str8 = null;
                    }
                }
                if ((j2 & 24832) != 0) {
                    if (oVar != null) {
                        observableInt3 = oVar.f41089m;
                    } else {
                        observableInt3 = null;
                    }
                    j7 = 25088;
                    R(8, observableInt3);
                    if (observableInt3 != null) {
                    }
                    if ((j2 & j7) == 0) {
                        i7 = 0;
                    } else {
                        if (oVar != null) {
                            observableInt2 = oVar.r;
                        } else {
                            observableInt2 = null;
                        }
                        R(9, observableInt2);
                        if (observableInt2 != null) {
                            i7 = observableInt2.b;
                        } else {
                            i7 = 0;
                        }
                    }
                    if ((j2 & j6) != 0) {
                        if (oVar != null) {
                            observableInt = oVar.x;
                        } else {
                            observableInt = null;
                        }
                        j3 = 24832;
                        R(10, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j2 & j5) == 0) {
                            function1 = null;
                        } else {
                            if (oVar != null) {
                                observableField2 = oVar.f41087k;
                            } else {
                                observableField2 = null;
                            }
                            R(11, observableField2);
                            if (observableField2 != null) {
                                function1 = (Function0) observableField2.e();
                            } else {
                                function1 = null;
                            }
                        }
                        if ((j2 & j4) == 0) {
                            i2 = i8;
                            str5 = str6;
                            function0 = function1;
                            i3 = i9;
                            str4 = str8;
                            str3 = str7;
                            charSequence = charSequence2;
                            str = null;
                        } else {
                            if (oVar != null) {
                                observableField = oVar.v;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                str5 = str6;
                                function0 = function1;
                                str4 = str8;
                                str3 = str7;
                                charSequence = charSequence2;
                                str = (String) observableField.e();
                                i2 = i8;
                                i3 = i9;
                            } else {
                                i2 = i8;
                                str5 = str6;
                                function0 = function1;
                                i3 = i9;
                                str4 = str8;
                                str3 = str7;
                                charSequence = charSequence2;
                                str = null;
                            }
                        }
                    } else {
                        j3 = 24832;
                    }
                    if ((j2 & j5) == 0) {
                        function1 = null;
                    } else {
                        if (oVar != null) {
                            observableField2 = oVar.f41087k;
                        } else {
                            observableField2 = null;
                        }
                        R(11, observableField2);
                        if (observableField2 != null) {
                            function1 = (Function0) observableField2.e();
                        } else {
                            function1 = null;
                        }
                    }
                    if ((j2 & j4) == 0) {
                        i2 = i8;
                        str5 = str6;
                        function0 = function1;
                        i3 = i9;
                        str4 = str8;
                        str3 = str7;
                        charSequence = charSequence2;
                        str = null;
                    } else {
                        if (oVar != null) {
                            observableField = oVar.v;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            str5 = str6;
                            function0 = function1;
                            str4 = str8;
                            str3 = str7;
                            charSequence = charSequence2;
                            str = (String) observableField.e();
                            i2 = i8;
                            i3 = i9;
                        } else {
                            i2 = i8;
                            str5 = str6;
                            function0 = function1;
                            i3 = i9;
                            str4 = str8;
                            str3 = str7;
                            charSequence = charSequence2;
                            str = null;
                        }
                    }
                } else {
                    j7 = 25088;
                }
                if ((j2 & j7) == 0) {
                    i7 = 0;
                } else {
                    if (oVar != null) {
                        observableInt2 = oVar.r;
                    } else {
                        observableInt2 = null;
                    }
                    R(9, observableInt2);
                    if (observableInt2 != null) {
                        i7 = observableInt2.b;
                    } else {
                        i7 = 0;
                    }
                }
                if ((j2 & j6) != 0) {
                    if (oVar != null) {
                        observableInt = oVar.x;
                    } else {
                        observableInt = null;
                    }
                    j3 = 24832;
                    R(10, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j2 & j5) == 0) {
                        function1 = null;
                    } else {
                        if (oVar != null) {
                            observableField2 = oVar.f41087k;
                        } else {
                            observableField2 = null;
                        }
                        R(11, observableField2);
                        if (observableField2 != null) {
                            function1 = (Function0) observableField2.e();
                        } else {
                            function1 = null;
                        }
                    }
                    if ((j2 & j4) == 0) {
                        i2 = i8;
                        str5 = str6;
                        function0 = function1;
                        i3 = i9;
                        str4 = str8;
                        str3 = str7;
                        charSequence = charSequence2;
                        str = null;
                    } else {
                        if (oVar != null) {
                            observableField = oVar.v;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            str5 = str6;
                            function0 = function1;
                            str4 = str8;
                            str3 = str7;
                            charSequence = charSequence2;
                            str = (String) observableField.e();
                            i2 = i8;
                            i3 = i9;
                        } else {
                            i2 = i8;
                            str5 = str6;
                            function0 = function1;
                            i3 = i9;
                            str4 = str8;
                            str3 = str7;
                            charSequence = charSequence2;
                            str = null;
                        }
                    }
                } else {
                    j3 = 24832;
                }
                if ((j2 & j5) == 0) {
                    function1 = null;
                } else {
                    if (oVar != null) {
                        observableField2 = oVar.f41087k;
                    } else {
                        observableField2 = null;
                    }
                    R(11, observableField2);
                    if (observableField2 != null) {
                        function1 = (Function0) observableField2.e();
                    } else {
                        function1 = null;
                    }
                }
                if ((j2 & j4) == 0) {
                    i2 = i8;
                    str5 = str6;
                    function0 = function1;
                    i3 = i9;
                    str4 = str8;
                    str3 = str7;
                    charSequence = charSequence2;
                    str = null;
                } else {
                    if (oVar != null) {
                        observableField = oVar.v;
                    } else {
                        observableField = null;
                    }
                    R(12, observableField);
                    if (observableField != null) {
                        str5 = str6;
                        function0 = function1;
                        str4 = str8;
                        str3 = str7;
                        charSequence = charSequence2;
                        str = (String) observableField.e();
                        i2 = i8;
                        i3 = i9;
                    } else {
                        i2 = i8;
                        str5 = str6;
                        function0 = function1;
                        i3 = i9;
                        str4 = str8;
                        str3 = str7;
                        charSequence = charSequence2;
                        str = null;
                    }
                }
            } else {
                j5 = 26624;
            }
            if ((j2 & 24608) == 0) {
                str7 = null;
            } else {
                if (oVar != null) {
                    observableField5 = oVar.p;
                } else {
                    observableField5 = null;
                }
                R(5, observableField5);
                if (observableField5 != null) {
                    str7 = (String) observableField5.e();
                } else {
                    str7 = null;
                }
            }
            if ((j2 & 24640) != 0) {
                if (oVar != null) {
                    observableField4 = oVar.q;
                } else {
                    observableField4 = null;
                }
                j6 = 25600;
                R(6, observableField4);
                if (observableField4 != null) {
                }
                if ((j2 & 24704) == 0) {
                    str8 = null;
                } else {
                    if (oVar != null) {
                        observableField3 = oVar.u;
                    } else {
                        observableField3 = null;
                    }
                    R(7, observableField3);
                    if (observableField3 != null) {
                        str8 = (String) observableField3.e();
                    } else {
                        str8 = null;
                    }
                }
                if ((j2 & 24832) != 0) {
                    if (oVar != null) {
                        observableInt3 = oVar.f41089m;
                    } else {
                        observableInt3 = null;
                    }
                    j7 = 25088;
                    R(8, observableInt3);
                    if (observableInt3 != null) {
                    }
                    if ((j2 & j7) == 0) {
                        i7 = 0;
                    } else {
                        if (oVar != null) {
                            observableInt2 = oVar.r;
                        } else {
                            observableInt2 = null;
                        }
                        R(9, observableInt2);
                        if (observableInt2 != null) {
                            i7 = observableInt2.b;
                        } else {
                            i7 = 0;
                        }
                    }
                    if ((j2 & j6) != 0) {
                        if (oVar != null) {
                            observableInt = oVar.x;
                        } else {
                            observableInt = null;
                        }
                        j3 = 24832;
                        R(10, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j2 & j5) == 0) {
                            function1 = null;
                        } else {
                            if (oVar != null) {
                                observableField2 = oVar.f41087k;
                            } else {
                                observableField2 = null;
                            }
                            R(11, observableField2);
                            if (observableField2 != null) {
                                function1 = (Function0) observableField2.e();
                            } else {
                                function1 = null;
                            }
                        }
                        if ((j2 & j4) == 0) {
                            i2 = i8;
                            str5 = str6;
                            function0 = function1;
                            i3 = i9;
                            str4 = str8;
                            str3 = str7;
                            charSequence = charSequence2;
                            str = null;
                        } else {
                            if (oVar != null) {
                                observableField = oVar.v;
                            } else {
                                observableField = null;
                            }
                            R(12, observableField);
                            if (observableField != null) {
                                str5 = str6;
                                function0 = function1;
                                str4 = str8;
                                str3 = str7;
                                charSequence = charSequence2;
                                str = (String) observableField.e();
                                i2 = i8;
                                i3 = i9;
                            } else {
                                i2 = i8;
                                str5 = str6;
                                function0 = function1;
                                i3 = i9;
                                str4 = str8;
                                str3 = str7;
                                charSequence = charSequence2;
                                str = null;
                            }
                        }
                    } else {
                        j3 = 24832;
                    }
                    if ((j2 & j5) == 0) {
                        function1 = null;
                    } else {
                        if (oVar != null) {
                            observableField2 = oVar.f41087k;
                        } else {
                            observableField2 = null;
                        }
                        R(11, observableField2);
                        if (observableField2 != null) {
                            function1 = (Function0) observableField2.e();
                        } else {
                            function1 = null;
                        }
                    }
                    if ((j2 & j4) == 0) {
                        i2 = i8;
                        str5 = str6;
                        function0 = function1;
                        i3 = i9;
                        str4 = str8;
                        str3 = str7;
                        charSequence = charSequence2;
                        str = null;
                    } else {
                        if (oVar != null) {
                            observableField = oVar.v;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            str5 = str6;
                            function0 = function1;
                            str4 = str8;
                            str3 = str7;
                            charSequence = charSequence2;
                            str = (String) observableField.e();
                            i2 = i8;
                            i3 = i9;
                        } else {
                            i2 = i8;
                            str5 = str6;
                            function0 = function1;
                            i3 = i9;
                            str4 = str8;
                            str3 = str7;
                            charSequence = charSequence2;
                            str = null;
                        }
                    }
                } else {
                    j7 = 25088;
                }
                if ((j2 & j7) == 0) {
                    i7 = 0;
                } else {
                    if (oVar != null) {
                        observableInt2 = oVar.r;
                    } else {
                        observableInt2 = null;
                    }
                    R(9, observableInt2);
                    if (observableInt2 != null) {
                        i7 = observableInt2.b;
                    } else {
                        i7 = 0;
                    }
                }
                if ((j2 & j6) != 0) {
                    if (oVar != null) {
                        observableInt = oVar.x;
                    } else {
                        observableInt = null;
                    }
                    j3 = 24832;
                    R(10, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j2 & j5) == 0) {
                        function1 = null;
                    } else {
                        if (oVar != null) {
                            observableField2 = oVar.f41087k;
                        } else {
                            observableField2 = null;
                        }
                        R(11, observableField2);
                        if (observableField2 != null) {
                            function1 = (Function0) observableField2.e();
                        } else {
                            function1 = null;
                        }
                    }
                    if ((j2 & j4) == 0) {
                        i2 = i8;
                        str5 = str6;
                        function0 = function1;
                        i3 = i9;
                        str4 = str8;
                        str3 = str7;
                        charSequence = charSequence2;
                        str = null;
                    } else {
                        if (oVar != null) {
                            observableField = oVar.v;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            str5 = str6;
                            function0 = function1;
                            str4 = str8;
                            str3 = str7;
                            charSequence = charSequence2;
                            str = (String) observableField.e();
                            i2 = i8;
                            i3 = i9;
                        } else {
                            i2 = i8;
                            str5 = str6;
                            function0 = function1;
                            i3 = i9;
                            str4 = str8;
                            str3 = str7;
                            charSequence = charSequence2;
                            str = null;
                        }
                    }
                } else {
                    j3 = 24832;
                }
                if ((j2 & j5) == 0) {
                    function1 = null;
                } else {
                    if (oVar != null) {
                        observableField2 = oVar.f41087k;
                    } else {
                        observableField2 = null;
                    }
                    R(11, observableField2);
                    if (observableField2 != null) {
                        function1 = (Function0) observableField2.e();
                    } else {
                        function1 = null;
                    }
                }
                if ((j2 & j4) == 0) {
                    i2 = i8;
                    str5 = str6;
                    function0 = function1;
                    i3 = i9;
                    str4 = str8;
                    str3 = str7;
                    charSequence = charSequence2;
                    str = null;
                } else {
                    if (oVar != null) {
                        observableField = oVar.v;
                    } else {
                        observableField = null;
                    }
                    R(12, observableField);
                    if (observableField != null) {
                        str5 = str6;
                        function0 = function1;
                        str4 = str8;
                        str3 = str7;
                        charSequence = charSequence2;
                        str = (String) observableField.e();
                        i2 = i8;
                        i3 = i9;
                    } else {
                        i2 = i8;
                        str5 = str6;
                        function0 = function1;
                        i3 = i9;
                        str4 = str8;
                        str3 = str7;
                        charSequence = charSequence2;
                        str = null;
                    }
                }
            } else {
                j6 = 25600;
            }
            if ((j2 & 24704) == 0) {
                str8 = null;
            } else {
                if (oVar != null) {
                    observableField3 = oVar.u;
                } else {
                    observableField3 = null;
                }
                R(7, observableField3);
                if (observableField3 != null) {
                    str8 = (String) observableField3.e();
                } else {
                    str8 = null;
                }
            }
            if ((j2 & 24832) != 0) {
                if (oVar != null) {
                    observableInt3 = oVar.f41089m;
                } else {
                    observableInt3 = null;
                }
                j7 = 25088;
                R(8, observableInt3);
                if (observableInt3 != null) {
                }
                if ((j2 & j7) == 0) {
                    i7 = 0;
                } else {
                    if (oVar != null) {
                        observableInt2 = oVar.r;
                    } else {
                        observableInt2 = null;
                    }
                    R(9, observableInt2);
                    if (observableInt2 != null) {
                        i7 = observableInt2.b;
                    } else {
                        i7 = 0;
                    }
                }
                if ((j2 & j6) != 0) {
                    if (oVar != null) {
                        observableInt = oVar.x;
                    } else {
                        observableInt = null;
                    }
                    j3 = 24832;
                    R(10, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j2 & j5) == 0) {
                        function1 = null;
                    } else {
                        if (oVar != null) {
                            observableField2 = oVar.f41087k;
                        } else {
                            observableField2 = null;
                        }
                        R(11, observableField2);
                        if (observableField2 != null) {
                            function1 = (Function0) observableField2.e();
                        } else {
                            function1 = null;
                        }
                    }
                    if ((j2 & j4) == 0) {
                        i2 = i8;
                        str5 = str6;
                        function0 = function1;
                        i3 = i9;
                        str4 = str8;
                        str3 = str7;
                        charSequence = charSequence2;
                        str = null;
                    } else {
                        if (oVar != null) {
                            observableField = oVar.v;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            str5 = str6;
                            function0 = function1;
                            str4 = str8;
                            str3 = str7;
                            charSequence = charSequence2;
                            str = (String) observableField.e();
                            i2 = i8;
                            i3 = i9;
                        } else {
                            i2 = i8;
                            str5 = str6;
                            function0 = function1;
                            i3 = i9;
                            str4 = str8;
                            str3 = str7;
                            charSequence = charSequence2;
                            str = null;
                        }
                    }
                } else {
                    j3 = 24832;
                }
                if ((j2 & j5) == 0) {
                    function1 = null;
                } else {
                    if (oVar != null) {
                        observableField2 = oVar.f41087k;
                    } else {
                        observableField2 = null;
                    }
                    R(11, observableField2);
                    if (observableField2 != null) {
                        function1 = (Function0) observableField2.e();
                    } else {
                        function1 = null;
                    }
                }
                if ((j2 & j4) == 0) {
                    i2 = i8;
                    str5 = str6;
                    function0 = function1;
                    i3 = i9;
                    str4 = str8;
                    str3 = str7;
                    charSequence = charSequence2;
                    str = null;
                } else {
                    if (oVar != null) {
                        observableField = oVar.v;
                    } else {
                        observableField = null;
                    }
                    R(12, observableField);
                    if (observableField != null) {
                        str5 = str6;
                        function0 = function1;
                        str4 = str8;
                        str3 = str7;
                        charSequence = charSequence2;
                        str = (String) observableField.e();
                        i2 = i8;
                        i3 = i9;
                    } else {
                        i2 = i8;
                        str5 = str6;
                        function0 = function1;
                        i3 = i9;
                        str4 = str8;
                        str3 = str7;
                        charSequence = charSequence2;
                        str = null;
                    }
                }
            } else {
                j7 = 25088;
            }
            if ((j2 & j7) == 0) {
                i7 = 0;
            } else {
                if (oVar != null) {
                    observableInt2 = oVar.r;
                } else {
                    observableInt2 = null;
                }
                R(9, observableInt2);
                if (observableInt2 != null) {
                    i7 = observableInt2.b;
                } else {
                    i7 = 0;
                }
            }
            if ((j2 & j6) != 0) {
                if (oVar != null) {
                    observableInt = oVar.x;
                } else {
                    observableInt = null;
                }
                j3 = 24832;
                R(10, observableInt);
                if (observableInt != null) {
                }
                if ((j2 & j5) == 0) {
                    function1 = null;
                } else {
                    if (oVar != null) {
                        observableField2 = oVar.f41087k;
                    } else {
                        observableField2 = null;
                    }
                    R(11, observableField2);
                    if (observableField2 != null) {
                        function1 = (Function0) observableField2.e();
                    } else {
                        function1 = null;
                    }
                }
                if ((j2 & j4) == 0) {
                    i2 = i8;
                    str5 = str6;
                    function0 = function1;
                    i3 = i9;
                    str4 = str8;
                    str3 = str7;
                    charSequence = charSequence2;
                    str = null;
                } else {
                    if (oVar != null) {
                        observableField = oVar.v;
                    } else {
                        observableField = null;
                    }
                    R(12, observableField);
                    if (observableField != null) {
                        str5 = str6;
                        function0 = function1;
                        str4 = str8;
                        str3 = str7;
                        charSequence = charSequence2;
                        str = (String) observableField.e();
                        i2 = i8;
                        i3 = i9;
                    } else {
                        i2 = i8;
                        str5 = str6;
                        function0 = function1;
                        i3 = i9;
                        str4 = str8;
                        str3 = str7;
                        charSequence = charSequence2;
                        str = null;
                    }
                }
            } else {
                j3 = 24832;
            }
            if ((j2 & j5) == 0) {
                function1 = null;
            } else {
                if (oVar != null) {
                    observableField2 = oVar.f41087k;
                } else {
                    observableField2 = null;
                }
                R(11, observableField2);
                if (observableField2 != null) {
                    function1 = (Function0) observableField2.e();
                } else {
                    function1 = null;
                }
            }
            if ((j2 & j4) == 0) {
                i2 = i8;
                str5 = str6;
                function0 = function1;
                i3 = i9;
                str4 = str8;
                str3 = str7;
                charSequence = charSequence2;
                str = null;
            } else {
                if (oVar != null) {
                    observableField = oVar.v;
                } else {
                    observableField = null;
                }
                R(12, observableField);
                if (observableField != null) {
                    str5 = str6;
                    function0 = function1;
                    str4 = str8;
                    str3 = str7;
                    charSequence = charSequence2;
                    str = (String) observableField.e();
                    i2 = i8;
                    i3 = i9;
                } else {
                    i2 = i8;
                    str5 = str6;
                    function0 = function1;
                    i3 = i9;
                    str4 = str8;
                    str3 = str7;
                    charSequence = charSequence2;
                    str = null;
                }
            }
        } else {
            j3 = 24832;
            j4 = 28672;
            j5 = 26624;
            j6 = 25600;
            j7 = 25088;
            i2 = 0;
            i3 = 0;
            function0 = null;
            i4 = 0;
            i5 = 0;
            str = null;
            charSequence = null;
            str2 = null;
            str3 = null;
            i6 = 0;
            i7 = 0;
            str4 = null;
            str5 = null;
        }
        if ((j2 & j5) != 0) {
            com.facebook.appevents.c.o0(this.w, function0);
        }
        if ((j2 & j4) != 0) {
            com.bumptech.glide.d.y0(this.w, str);
        }
        if ((j2 & 24592) != 0) {
            com.bumptech.glide.d.y0(this.x, charSequence);
        }
        if ((j2 & j6) != 0) {
            kotlin.jvm.internal.m.d(this.x, i3);
        }
        if ((j2 & 24640) != 0) {
            com.bumptech.glide.d.y0(this.y, str2);
        }
        if ((j2 & j7) != 0) {
            kotlin.jvm.internal.m.d(this.y, i7);
        }
        if ((j2 & 24608) != 0) {
            com.bumptech.glide.d.y0(this.z, str3);
        }
        if ((j2 & j3) != 0) {
            kotlin.jvm.internal.m.d(this.D, i6);
        }
        if ((j2 & 24578) != 0) {
            this.E.setVisibility(i2);
        }
        if ((j2 & 24584) != 0) {
            kotlin.jvm.internal.m.d(this.F, i5);
        }
        if ((j2 & 24577) != 0) {
            kotlin.jvm.internal.m.d(this.G, i4);
        }
        if ((j2 & 24704) != 0) {
            com.bumptech.glide.d.y0(this.A, str4);
        }
        if ((j2 & 24580) != 0) {
            com.bumptech.glide.d.y0(this.B, str5);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.H != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.H = 16384L;
        }
        C();
    }
}
