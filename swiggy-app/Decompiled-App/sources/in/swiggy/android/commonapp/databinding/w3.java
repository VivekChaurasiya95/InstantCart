package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import com.google.android.material.slider.RangeSlider;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import kotlin.jvm.functions.Function0;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class w3 extends androidx.databinding.z {
    public static final SparseIntArray I;
    public final RangeSlider A;
    public final AppCompatRadioButton B;
    public final ConstraintLayout C;
    public final DlsTextView D;
    public final DlsTextView E;
    public final DlsTextView F;
    public in.swiggy.android.feature.filters.viewmodel.a G;
    public long H;
    public final AppCompatCheckBox w;
    public final ConstraintLayout x;
    public final CardContainer y;
    public final CardContainer z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.barrier, 10);
        sparseIntArray.put(in.swiggy.android.commonapp.h.minimum_tv, 11);
        sparseIntArray.put(in.swiggy.android.commonapp.h.maximum_tv, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w3(androidx.databinding.g gVar, View view) {
        super(13, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 13, null, I);
        AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        CardContainer cardContainer = (CardContainer) objArrX[7];
        CardContainer cardContainer2 = (CardContainer) objArrX[5];
        RangeSlider rangeSlider = (RangeSlider) objArrX[9];
        AppCompatRadioButton appCompatRadioButton = (AppCompatRadioButton) objArrX[2];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[4];
        DlsTextView dlsTextView = (DlsTextView) objArrX[8];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[6];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[3];
        this.w = appCompatCheckBox;
        this.x = constraintLayout;
        this.y = cardContainer;
        this.z = cardContainer2;
        this.A = rangeSlider;
        this.B = appCompatRadioButton;
        this.C = constraintLayout2;
        this.D = dlsTextView;
        this.E = dlsTextView2;
        this.F = dlsTextView3;
        this.H = -1L;
        appCompatCheckBox.setTag(null);
        constraintLayout.setTag(null);
        cardContainer.setTag(null);
        cardContainer2.setTag(null);
        rangeSlider.setTag(null);
        appCompatRadioButton.setTag(null);
        constraintLayout2.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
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
        in.swiggy.android.feature.filters.viewmodel.a aVar = (in.swiggy.android.feature.filters.viewmodel.a) obj;
        R(4, aVar);
        this.G = aVar;
        synchronized (this) {
            this.H |= 16;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:103:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:106:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:107:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:109:0x0204  */
    /* JADX WARN: Code duplicated, block: B:112:0x020b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x020d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0212  */
    /* JADX WARN: Code duplicated, block: B:118:0x021c  */
    /* JADX WARN: Code duplicated, block: B:119:0x0223  */
    /* JADX WARN: Code duplicated, block: B:121:0x022a  */
    /* JADX WARN: Code duplicated, block: B:124:0x0233 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x0235  */
    /* JADX WARN: Code duplicated, block: B:127:0x023a  */
    /* JADX WARN: Code duplicated, block: B:130:0x0244  */
    /* JADX WARN: Code duplicated, block: B:131:0x024b  */
    /* JADX WARN: Code duplicated, block: B:135:0x0255 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x0257  */
    /* JADX WARN: Code duplicated, block: B:137:0x025a  */
    /* JADX WARN: Code duplicated, block: B:140:0x0263  */
    /* JADX WARN: Code duplicated, block: B:143:0x028f  */
    /* JADX WARN: Code duplicated, block: B:29:0x008d  */
    /* JADX WARN: Code duplicated, block: B:32:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:43:0x00be  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:63:0x0106  */
    /* JADX WARN: Code duplicated, block: B:66:0x010f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x0111  */
    /* JADX WARN: Code duplicated, block: B:69:0x0116  */
    /* JADX WARN: Code duplicated, block: B:72:0x011f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0126  */
    /* JADX WARN: Code duplicated, block: B:75:0x012d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0136 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x0138  */
    /* JADX WARN: Code duplicated, block: B:81:0x0141  */
    /* JADX WARN: Code duplicated, block: B:84:0x0152  */
    /* JADX WARN: Code duplicated, block: B:85:0x0159  */
    /* JADX WARN: Code duplicated, block: B:87:0x015d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0164  */
    /* JADX WARN: Code duplicated, block: B:91:0x0174  */
    /* JADX WARN: Code duplicated, block: B:92:0x019b  */
    /* JADX WARN: Code duplicated, block: B:95:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:97:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:98:0x01d5  */
    /* JADX WARN: Instruction removed from duplicated block: B:91:0x0174, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:95:0x01a9, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [int] */
    /* JADX WARN: Type inference failed for: r66v0, types: [androidx.databinding.z, in.swiggy.android.commonapp.databinding.w3] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        Boolean bool;
        String str;
        Function0 function0;
        ThemeType themeType;
        in.swiggy.android.dodigitalmenu.navigator.b bVar;
        in.swiggy.android.dls.cardcontainer.a aVar;
        Boolean bool2;
        Boolean bool3;
        String str2;
        String str3;
        TextStyleV2 textStyleV2;
        TextColor textColor;
        int i2;
        float fD;
        float fD2;
        float fD3;
        boolean zG;
        float fD4;
        float f2;
        int i3;
        boolean z;
        int iF;
        ?? r5;
        Boolean bool4;
        String str4;
        int iF2;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableField observableField3;
        Integer num;
        ObservableField observableField4;
        Float f3;
        ObservableField observableField5;
        ObservableField observableField6;
        Float f4;
        Float f5;
        float fD5;
        ObservableField observableField7;
        Integer num2;
        ObservableField observableField8;
        Float f6;
        ObservableField observableField9;
        ObservableField observableField10;
        ObservableField observableField11;
        ObservableField observableField12;
        synchronized (this) {
            j2 = this.H;
            this.H = 0L;
        }
        in.swiggy.android.feature.filters.viewmodel.a aVar2 = this.G;
        boolean z2 = true;
        if ((16383 & j2) != 0) {
            if ((j2 & 8721) != 0) {
                if (aVar2 != null) {
                    observableField11 = aVar2.J;
                    j3 = 12304;
                    observableField12 = aVar2.B;
                    str4 = aVar2.v;
                } else {
                    j3 = 12304;
                    observableField11 = null;
                    observableField12 = null;
                    str4 = null;
                }
                R(0, observableField11);
                R(9, observableField12);
                bool4 = observableField11 != null ? (Boolean) observableField11.e() : null;
                bool2 = observableField12 != null ? (Boolean) observableField12.e() : null;
                zG = (j2 & 8720) != 0 ? androidx.databinding.z.G(bool2) : false;
                if ((j2 & 8208) != 0 || aVar2 == null) {
                    j4 = 9232;
                    j5 = 8464;
                    j6 = 8336;
                    function0 = null;
                    aVar = null;
                    themeType = null;
                    bVar = null;
                    i3 = 0;
                } else {
                    j4 = 9232;
                    function0 = aVar2.H;
                    aVar = aVar2.Q;
                    j5 = 8464;
                    i3 = aVar2.G;
                    themeType = aVar2.z;
                    j6 = 8336;
                    bVar = aVar2.O;
                }
                if ((j2 & 8210) == 0) {
                    textStyleV2 = null;
                } else {
                    if (aVar2 != null) {
                        observableField10 = aVar2.E;
                    } else {
                        observableField10 = null;
                    }
                    R(1, observableField10);
                    if (observableField10 != null) {
                        textStyleV2 = (TextStyleV2) observableField10.e();
                    } else {
                        textStyleV2 = null;
                    }
                }
                if ((j2 & 8212) != 0) {
                    j7 = 10256;
                    if (aVar2 != null) {
                        observableField9 = aVar2.I;
                    } else {
                        observableField9 = null;
                    }
                    R(2, observableField9);
                    if (observableField9 != null) {
                        bool3 = (Boolean) observableField9.e();
                    } else {
                        bool3 = null;
                    }
                    z = !androidx.databinding.z.G(bool3);
                } else {
                    j7 = 10256;
                    bool3 = null;
                    z = false;
                }
                if ((j2 & 8216) != 0) {
                    if (aVar2 != null) {
                        observableField8 = aVar2.P;
                    } else {
                        observableField8 = null;
                    }
                    R(3, observableField8);
                    if (observableField8 != null) {
                        f6 = (Float) observableField8.e();
                    } else {
                        f6 = null;
                    }
                    fD3 = androidx.databinding.z.D(f6);
                } else {
                    fD3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j2 & 8240) != 0) {
                    if (aVar2 != null) {
                        observableField7 = aVar2.C;
                    } else {
                        observableField7 = null;
                    }
                    R(5, observableField7);
                    if (observableField7 != null) {
                        num2 = (Integer) observableField7.e();
                    } else {
                        num2 = null;
                    }
                    iF = androidx.databinding.z.F(num2);
                } else {
                    iF = 0;
                }
                if ((j2 & 10320) != 0) {
                    if (aVar2 != null) {
                        observableField6 = aVar2.N;
                        observableField5 = aVar2.M;
                    } else {
                        observableField5 = null;
                        observableField6 = null;
                    }
                    R(6, observableField6);
                    R(11, observableField5);
                    if (observableField6 != null) {
                        f4 = (Float) observableField6.e();
                    } else {
                        f4 = null;
                    }
                    if (observableField5 != null) {
                        f5 = (Float) observableField5.e();
                    } else {
                        f5 = null;
                    }
                    fD5 = androidx.databinding.z.D(f4);
                    fD4 = androidx.databinding.z.D(f5);
                    if ((j2 & 8272) != 0) {
                        str2 = this.D.getResources().getString(in.swiggy.android.track.n.rupee_symbol) + String.valueOf((int) fD5);
                    } else {
                        str2 = null;
                    }
                    if ((j2 & j7) != 0) {
                        str3 = this.E.getResources().getString(in.swiggy.android.track.n.rupee_symbol) + String.valueOf((int) fD4);
                    } else {
                        str3 = null;
                    }
                    f2 = fD5;
                } else {
                    iF = iF;
                    bool4 = bool4;
                    bool2 = bool2;
                    str3 = null;
                    str2 = null;
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    fD4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j2 & j6) != 0) {
                    if (aVar2 != null) {
                        observableField4 = aVar2.K;
                    } else {
                        observableField4 = null;
                    }
                    R(7, observableField4);
                    if (observableField4 != null) {
                        f3 = (Float) observableField4.e();
                    } else {
                        f3 = null;
                    }
                    fD = androidx.databinding.z.D(f3);
                } else {
                    fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j2 & j5) != 0) {
                    if (aVar2 != null) {
                        observableField3 = aVar2.D;
                    } else {
                        observableField3 = null;
                    }
                    R(8, observableField3);
                    if (observableField3 != null) {
                        num = (Integer) observableField3.e();
                    } else {
                        num = null;
                    }
                    iF2 = androidx.databinding.z.F(num);
                } else {
                    iF2 = 0;
                }
                if ((j2 & j4) != 0) {
                    if (aVar2 != null) {
                        observableField2 = aVar2.F;
                    } else {
                        observableField2 = null;
                    }
                    i2 = iF2;
                    R(10, observableField2);
                    if (observableField2 != null) {
                        textColor = (TextColor) observableField2.e();
                    }
                    if ((j2 & j3) != 0) {
                        if (aVar2 != null) {
                            observableField = aVar2.L;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        fD2 = androidx.databinding.z.D(observableField != null ? (Float) observableField.e() : null);
                    } else {
                        fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    str = str4;
                    bool = bool4;
                } else {
                    i2 = iF2;
                }
                textColor = null;
                if ((j2 & j3) != 0) {
                    if (aVar2 != null) {
                        observableField = aVar2.L;
                    } else {
                        observableField = null;
                    }
                    R(12, observableField);
                    fD2 = androidx.databinding.z.D(observableField != null ? (Float) observableField.e() : null);
                } else {
                    fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                str = str4;
                bool = bool4;
            } else {
                j3 = 12304;
                bool4 = null;
                bool2 = null;
                str4 = null;
            }
            if ((j2 & 8208) != 0) {
                j4 = 9232;
                j5 = 8464;
                j6 = 8336;
                function0 = null;
                aVar = null;
                themeType = null;
                bVar = null;
                i3 = 0;
            } else {
                j4 = 9232;
                j5 = 8464;
                j6 = 8336;
                function0 = null;
                aVar = null;
                themeType = null;
                bVar = null;
                i3 = 0;
            }
            if ((j2 & 8210) == 0) {
                textStyleV2 = null;
            } else {
                if (aVar2 != null) {
                    observableField10 = aVar2.E;
                } else {
                    observableField10 = null;
                }
                R(1, observableField10);
                if (observableField10 != null) {
                    textStyleV2 = (TextStyleV2) observableField10.e();
                } else {
                    textStyleV2 = null;
                }
            }
            if ((j2 & 8212) != 0) {
                j7 = 10256;
                if (aVar2 != null) {
                    observableField9 = aVar2.I;
                } else {
                    observableField9 = null;
                }
                R(2, observableField9);
                if (observableField9 != null) {
                    bool3 = (Boolean) observableField9.e();
                } else {
                    bool3 = null;
                }
                z = !androidx.databinding.z.G(bool3);
            } else {
                j7 = 10256;
                bool3 = null;
                z = false;
            }
            if ((j2 & 8216) != 0) {
                if (aVar2 != null) {
                    observableField8 = aVar2.P;
                } else {
                    observableField8 = null;
                }
                R(3, observableField8);
                if (observableField8 != null) {
                    f6 = (Float) observableField8.e();
                } else {
                    f6 = null;
                }
                fD3 = androidx.databinding.z.D(f6);
            } else {
                fD3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            if ((j2 & 8240) != 0) {
                if (aVar2 != null) {
                    observableField7 = aVar2.C;
                } else {
                    observableField7 = null;
                }
                R(5, observableField7);
                if (observableField7 != null) {
                    num2 = (Integer) observableField7.e();
                } else {
                    num2 = null;
                }
                iF = androidx.databinding.z.F(num2);
            } else {
                iF = 0;
            }
            if ((j2 & 10320) != 0) {
                if (aVar2 != null) {
                    observableField6 = aVar2.N;
                    observableField5 = aVar2.M;
                } else {
                    observableField5 = null;
                    observableField6 = null;
                }
                R(6, observableField6);
                R(11, observableField5);
                if (observableField6 != null) {
                    f4 = (Float) observableField6.e();
                } else {
                    f4 = null;
                }
                if (observableField5 != null) {
                    f5 = (Float) observableField5.e();
                } else {
                    f5 = null;
                }
                fD5 = androidx.databinding.z.D(f4);
                fD4 = androidx.databinding.z.D(f5);
                if ((j2 & 8272) != 0) {
                    str2 = this.D.getResources().getString(in.swiggy.android.track.n.rupee_symbol) + String.valueOf((int) fD5);
                } else {
                    str2 = null;
                }
                if ((j2 & j7) != 0) {
                    str3 = this.E.getResources().getString(in.swiggy.android.track.n.rupee_symbol) + String.valueOf((int) fD4);
                } else {
                    str3 = null;
                }
                f2 = fD5;
            } else {
                iF = iF;
                bool4 = bool4;
                bool2 = bool2;
                str3 = null;
                str2 = null;
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                fD4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            if ((j2 & j6) != 0) {
                if (aVar2 != null) {
                    observableField4 = aVar2.K;
                } else {
                    observableField4 = null;
                }
                R(7, observableField4);
                if (observableField4 != null) {
                    f3 = (Float) observableField4.e();
                } else {
                    f3 = null;
                }
                fD = androidx.databinding.z.D(f3);
            } else {
                fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            if ((j2 & j5) != 0) {
                if (aVar2 != null) {
                    observableField3 = aVar2.D;
                } else {
                    observableField3 = null;
                }
                R(8, observableField3);
                if (observableField3 != null) {
                    num = (Integer) observableField3.e();
                } else {
                    num = null;
                }
                iF2 = androidx.databinding.z.F(num);
            } else {
                iF2 = 0;
            }
            if ((j2 & j4) != 0) {
                if (aVar2 != null) {
                    observableField2 = aVar2.F;
                } else {
                    observableField2 = null;
                }
                i2 = iF2;
                R(10, observableField2);
                if (observableField2 != null) {
                    textColor = (TextColor) observableField2.e();
                }
                if ((j2 & j3) != 0) {
                    if (aVar2 != null) {
                        observableField = aVar2.L;
                    } else {
                        observableField = null;
                    }
                    R(12, observableField);
                    fD2 = androidx.databinding.z.D(observableField != null ? (Float) observableField.e() : null);
                } else {
                    fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                str = str4;
                bool = bool4;
            } else {
                i2 = iF2;
            }
            textColor = null;
            if ((j2 & j3) != 0) {
                if (aVar2 != null) {
                    observableField = aVar2.L;
                } else {
                    observableField = null;
                }
                R(12, observableField);
                fD2 = androidx.databinding.z.D(observableField != null ? (Float) observableField.e() : null);
            } else {
                fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            str = str4;
            bool = bool4;
        } else {
            j2 = j2;
            z2 = true;
            j3 = 12304;
            j4 = 9232;
            j5 = 8464;
            j6 = 8336;
            j7 = 10256;
            bool = null;
            str = null;
            function0 = null;
            themeType = null;
            bVar = null;
            aVar = null;
            bool2 = null;
            bool3 = null;
            str2 = null;
            str3 = null;
            textStyleV2 = null;
            textColor = null;
            i2 = 0;
            fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            fD3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            zG = false;
            fD4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            i3 = 0;
            z = false;
            iF = 0;
        }
        if ((j2 & 8720) != 0) {
            in.swiggy.android.discovery.b.P(this.w, zG);
            in.swiggy.android.utils.toolargetool.d.F(this.B, zG);
        }
        if ((j2 & 8208) != 0) {
            if (androidx.databinding.z.p >= 4) {
                this.w.setContentDescription(str);
                this.B.setContentDescription(str);
            }
            in.swiggy.android.commonsui.bindingadapters.u.k(this.x, i3);
            androidx.transition.h.S(this.x, Haptic.Weak, function0);
            this.y.setDataModel(aVar);
            this.z.setDataModel(aVar);
            RangeSlider rangeSlider = this.A;
            rangeSlider.getClass();
            rangeSlider.f22396l.clear();
            if (bVar != null) {
                rangeSlider.f22396l.add(new in.swiggy.android.mvvm.bindingadapters.a(bVar));
            }
            com.facebook.appevents.cloudbridge.c.b0(this.F, themeType);
            com.bumptech.glide.d.y0(this.F, str);
        }
        if ((j2 & j5) != 0) {
            kotlin.jvm.internal.m.d(this.w, i2);
        }
        if ((j2 & 8192) != 0) {
            boolean z3 = z2;
            com.facebook.appevents.c.Q(this.w, z3);
            com.facebook.appevents.c.Q(this.B, z3);
            r5 = z3;
        } else {
            r5 = z2;
        }
        if ((j2 & 8721) != 0) {
            ConstraintLayout constraintLayout = this.x;
            constraintLayout.getClass();
            androidx.core.view.x0.o(constraintLayout, new androidx.compose.ui.platform.q(r5, bool2, bool, str));
        }
        if ((j2 & j6) != 0) {
            this.A.setValueFrom(fD);
        }
        if ((j2 & j3) != 0) {
            this.A.setValueTo(fD2);
        }
        if ((j2 & 8216) != 0) {
            RangeSlider rangeSlider2 = this.A;
            rangeSlider2.getClass();
            rangeSlider2.setMinSeparationValue(fD3);
        }
        if ((j2 & 10320) != 0) {
            RangeSlider rangeSlider3 = this.A;
            rangeSlider3.getClass();
            float valueFrom = rangeSlider3.getValueFrom();
            float valueTo = rangeSlider3.getValueTo();
            if (valueFrom < valueTo) {
                float fC = kotlin.ranges.r.c(fD4, valueFrom, valueTo);
                float fC2 = kotlin.ranges.r.c(f2, valueFrom, valueTo);
                if (fC < fC2) {
                    rangeSlider3.setValues(kotlin.collections.a0.j(Float.valueOf(fC), Float.valueOf(fC2)));
                }
            }
        }
        if ((j2 & 8240) != 0) {
            kotlin.jvm.internal.m.d(this.B, iF);
        }
        if ((j2 & 8212) != 0) {
            kotlin.jvm.internal.m.e(this.C, bool3);
            kotlin.jvm.internal.m.e(this.F, Boolean.valueOf(z));
        }
        if ((j2 & 8272) != 0) {
            com.bumptech.glide.d.y0(this.D, str2);
        }
        if ((j2 & j7) != 0) {
            com.bumptech.glide.d.y0(this.E, str3);
        }
        if ((j2 & 8210) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.p(this.F, textStyleV2);
        }
        if ((j2 & j4) != 0) {
            DlsTextView dlsTextView = this.F;
            TextColor textColor2 = textColor;
            if (textColor2 == null || dlsTextView == null) {
                return;
            }
            dlsTextView.setTextColor(textColor2);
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
            this.H = 8192L;
        }
        C();
    }
}
