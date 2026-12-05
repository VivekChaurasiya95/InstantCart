package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class m2 extends androidx.databinding.z {
    public static final SparseIntArray I;
    public final AppCompatImageView A;
    public final DlsTextView B;
    public final DlsTextView C;
    public final ConstraintLayout D;
    public in.swiggy.android.menupage.widgetviewmodel.c E;
    public l2 F;
    public l2 G;
    public long H;
    public final View w;
    public final ConstraintLayout x;
    public final View y;
    public final AppCompatImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.ivBanner, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(androidx.databinding.g gVar, View view) {
        super(10, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 8, null, I);
        View view2 = (View) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[2];
        View view3 = (View) objArrX[7];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[6];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[5];
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[0];
        this.w = view2;
        this.x = constraintLayout;
        this.y = view3;
        this.z = appCompatImageView;
        this.A = appCompatImageView2;
        this.B = dlsTextView;
        this.C = dlsTextView2;
        this.D = constraintLayout2;
        this.H = -1L;
        view2.setTag(null);
        constraintLayout.setTag(null);
        appCompatImageView.setTag(null);
        appCompatImageView2.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        constraintLayout2.setTag(null);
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
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.E = (in.swiggy.android.menupage.widgetviewmodel.c) obj;
        synchronized (this) {
            this.H |= FileUtils.ONE_KB;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:104:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:105:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:107:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:110:0x01e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:112:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:115:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:116:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:119:0x01fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:121:0x0200  */
    /* JADX WARN: Code duplicated, block: B:124:0x0208  */
    /* JADX WARN: Code duplicated, block: B:126:0x022a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0102 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0104  */
    /* JADX WARN: Code duplicated, block: B:35:0x010a  */
    /* JADX WARN: Code duplicated, block: B:38:0x0111  */
    /* JADX WARN: Code duplicated, block: B:39:0x0118  */
    /* JADX WARN: Code duplicated, block: B:43:0x0121 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0123  */
    /* JADX WARN: Code duplicated, block: B:46:0x0128  */
    /* JADX WARN: Code duplicated, block: B:49:0x0130  */
    /* JADX WARN: Code duplicated, block: B:50:0x0137  */
    /* JADX WARN: Code duplicated, block: B:54:0x0140 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x0142  */
    /* JADX WARN: Code duplicated, block: B:57:0x0147  */
    /* JADX WARN: Code duplicated, block: B:60:0x014f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0156  */
    /* JADX WARN: Code duplicated, block: B:65:0x015f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x0161  */
    /* JADX WARN: Code duplicated, block: B:68:0x0167  */
    /* JADX WARN: Code duplicated, block: B:71:0x016e  */
    /* JADX WARN: Code duplicated, block: B:72:0x0175  */
    /* JADX WARN: Code duplicated, block: B:76:0x017e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0180  */
    /* JADX WARN: Code duplicated, block: B:79:0x0185  */
    /* JADX WARN: Code duplicated, block: B:82:0x018d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0194  */
    /* JADX WARN: Code duplicated, block: B:87:0x019d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x019f  */
    /* JADX WARN: Code duplicated, block: B:90:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:94:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:98:0x01bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x01be  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        int iIntValue;
        long j3;
        long j4;
        long j5;
        long j6;
        int iIntValue2;
        int iIntValue3;
        int i2;
        int iIntValue4;
        int iIntValue5;
        int iIntValue6;
        int iIntValue7;
        String str;
        Boolean bool;
        Boolean bool2;
        l2 l2Var;
        String str2;
        l2 l2Var2;
        String str3;
        String str4;
        TextColor textColor;
        TextStyle textStyle;
        String str5;
        TextColor textColor2;
        TextStyle textStyle2;
        String str6;
        Boolean bool3;
        Boolean bool4;
        int iIntValue8;
        String str7;
        TextStyle textStyle3;
        String str8;
        TextColor textColor3;
        Boolean bool5;
        Boolean bool6;
        Boolean bool7;
        TextColor textColor4;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableField observableField3;
        Float f2;
        ObservableField observableField4;
        ObservableField observableField5;
        ObservableField observableField6;
        ObservableField observableField7;
        ObservableField observableField8;
        ObservableField observableField9;
        synchronized (this) {
            j2 = this.H;
            this.H = 0L;
        }
        in.swiggy.android.menupage.widgetviewmodel.c cVar = this.E;
        long j7 = 4095 & j2;
        float fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j7 != 0) {
            if ((j2 & 3072) == 0 || cVar == null) {
                j3 = 3328;
                j4 = 3200;
                j5 = 3136;
                j6 = 3104;
                iIntValue8 = 0;
                iIntValue2 = 0;
                str7 = null;
                iIntValue3 = 0;
                iIntValue = 0;
                str = null;
                iIntValue4 = 0;
                l2Var = null;
                iIntValue5 = 0;
                str2 = null;
                iIntValue6 = 0;
                l2Var2 = null;
                iIntValue7 = 0;
            } else {
                iIntValue3 = ((Number) cVar.s.getF87262a()).intValue();
                str = (String) cVar.E.getF87262a();
                j3 = 3328;
                iIntValue4 = ((Number) cVar.v.getF87262a()).intValue();
                l2Var = this.F;
                if (l2Var == null) {
                    l2Var = new l2(1);
                    this.F = l2Var;
                }
                l2Var.b = cVar;
                j4 = 3200;
                iIntValue5 = ((Number) cVar.y.getF87262a()).intValue();
                str2 = (String) cVar.F.getF87262a();
                j5 = 3136;
                iIntValue6 = ((Number) cVar.x.getF87262a()).intValue();
                l2Var2 = this.G;
                if (l2Var2 == null) {
                    l2Var2 = new l2(0);
                    this.G = l2Var2;
                }
                l2Var2.b = cVar;
                j6 = 3104;
                iIntValue7 = ((Number) cVar.z.getF87262a()).intValue();
                str7 = cVar.G;
                iIntValue2 = ((Number) cVar.t.getF87262a()).intValue();
                iIntValue = ((Number) cVar.u.getF87262a()).intValue();
                iIntValue8 = ((Number) cVar.w.getF87262a()).intValue();
            }
            if ((j2 & 3073) != 0) {
                ObservableField observableField10 = cVar != null ? cVar.f57001m : null;
                i2 = iIntValue8;
                R(0, observableField10);
                textStyle3 = observableField10 != null ? (TextStyle) observableField10.e() : null;
                if ((j2 & 3074) != 0) {
                    if (cVar != null) {
                        observableField9 = cVar.n;
                    } else {
                        observableField9 = null;
                    }
                    textStyle2 = textStyle3;
                    R(1, observableField9);
                    str8 = observableField9 != null ? (String) observableField9.e() : null;
                    if ((j2 & 3076) != 0) {
                        if (cVar != null) {
                            observableField8 = cVar.o;
                        } else {
                            observableField8 = null;
                        }
                        str3 = str8;
                        R(2, observableField8);
                        textColor3 = observableField8 != null ? (TextColor) observableField8.e() : null;
                        if ((j2 & 3080) != 0) {
                            if (cVar != null) {
                                observableField7 = cVar.A;
                            } else {
                                observableField7 = null;
                            }
                            textColor = textColor3;
                            R(3, observableField7);
                            bool5 = observableField7 != null ? (Boolean) observableField7.e() : null;
                            if ((j2 & 3088) != 0) {
                                if (cVar != null) {
                                    observableField6 = cVar.B;
                                } else {
                                    observableField6 = null;
                                }
                                bool6 = bool5;
                                R(4, observableField6);
                                bool7 = observableField6 != null ? (Boolean) observableField6.e() : null;
                                if ((j2 & j6) != 0) {
                                    if (cVar != null) {
                                        observableField5 = cVar.f57000l;
                                    } else {
                                        observableField5 = null;
                                    }
                                    bool = bool7;
                                    R(5, observableField5);
                                    textColor4 = observableField5 != null ? (TextColor) observableField5.e() : null;
                                    if ((j2 & j5) != 0) {
                                        if (cVar != null) {
                                            observableField4 = cVar.p;
                                        } else {
                                            observableField4 = null;
                                        }
                                        textColor2 = textColor4;
                                        R(6, observableField4);
                                        textStyle = observableField4 != null ? (TextStyle) observableField4.e() : null;
                                        if ((j2 & j4) == 0) {
                                            if (cVar != null) {
                                                observableField3 = cVar.C;
                                            } else {
                                                observableField3 = null;
                                            }
                                            R(7, observableField3);
                                            if (observableField3 != null) {
                                                f2 = (Float) observableField3.e();
                                            } else {
                                                f2 = null;
                                            }
                                            fD = androidx.databinding.z.D(f2);
                                        }
                                        if ((j2 & j3) == 0) {
                                            str6 = null;
                                        } else {
                                            if (cVar != null) {
                                                observableField2 = cVar.D;
                                            } else {
                                                observableField2 = null;
                                            }
                                            R(8, observableField2);
                                            if (observableField2 != null) {
                                                str6 = (String) observableField2.e();
                                            } else {
                                                str6 = null;
                                            }
                                        }
                                        if ((j2 & 3584) == 0) {
                                            str5 = null;
                                        } else {
                                            if (cVar != null) {
                                                observableField = cVar.f56999k;
                                            } else {
                                                observableField = null;
                                            }
                                            R(9, observableField);
                                            if (observableField != null) {
                                                str5 = (String) observableField.e();
                                            } else {
                                                str5 = null;
                                            }
                                        }
                                        str4 = str7;
                                        bool2 = bool6;
                                    } else {
                                        textColor2 = textColor4;
                                    }
                                    if ((j2 & j4) == 0) {
                                        if (cVar != null) {
                                            observableField3 = cVar.C;
                                        } else {
                                            observableField3 = null;
                                        }
                                        R(7, observableField3);
                                        if (observableField3 != null) {
                                            f2 = (Float) observableField3.e();
                                        } else {
                                            f2 = null;
                                        }
                                        fD = androidx.databinding.z.D(f2);
                                    }
                                    if ((j2 & j3) == 0) {
                                        str6 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField2 = cVar.D;
                                        } else {
                                            observableField2 = null;
                                        }
                                        R(8, observableField2);
                                        if (observableField2 != null) {
                                            str6 = (String) observableField2.e();
                                        } else {
                                            str6 = null;
                                        }
                                    }
                                    if ((j2 & 3584) == 0) {
                                        str5 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField = cVar.f56999k;
                                        } else {
                                            observableField = null;
                                        }
                                        R(9, observableField);
                                        if (observableField != null) {
                                            str5 = (String) observableField.e();
                                        } else {
                                            str5 = null;
                                        }
                                    }
                                    str4 = str7;
                                    bool2 = bool6;
                                } else {
                                    bool = bool7;
                                }
                                if ((j2 & j5) != 0) {
                                    if (cVar != null) {
                                        observableField4 = cVar.p;
                                    } else {
                                        observableField4 = null;
                                    }
                                    textColor2 = textColor4;
                                    R(6, observableField4);
                                    if (observableField4 != null) {
                                    }
                                    if ((j2 & j4) == 0) {
                                        if (cVar != null) {
                                            observableField3 = cVar.C;
                                        } else {
                                            observableField3 = null;
                                        }
                                        R(7, observableField3);
                                        if (observableField3 != null) {
                                            f2 = (Float) observableField3.e();
                                        } else {
                                            f2 = null;
                                        }
                                        fD = androidx.databinding.z.D(f2);
                                    }
                                    if ((j2 & j3) == 0) {
                                        str6 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField2 = cVar.D;
                                        } else {
                                            observableField2 = null;
                                        }
                                        R(8, observableField2);
                                        if (observableField2 != null) {
                                            str6 = (String) observableField2.e();
                                        } else {
                                            str6 = null;
                                        }
                                    }
                                    if ((j2 & 3584) == 0) {
                                        str5 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField = cVar.f56999k;
                                        } else {
                                            observableField = null;
                                        }
                                        R(9, observableField);
                                        if (observableField != null) {
                                            str5 = (String) observableField.e();
                                        } else {
                                            str5 = null;
                                        }
                                    }
                                    str4 = str7;
                                    bool2 = bool6;
                                } else {
                                    textColor2 = textColor4;
                                }
                                if ((j2 & j4) == 0) {
                                    if (cVar != null) {
                                        observableField3 = cVar.C;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(7, observableField3);
                                    if (observableField3 != null) {
                                        f2 = (Float) observableField3.e();
                                    } else {
                                        f2 = null;
                                    }
                                    fD = androidx.databinding.z.D(f2);
                                }
                                if ((j2 & j3) == 0) {
                                    str6 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField2 = cVar.D;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(8, observableField2);
                                    if (observableField2 != null) {
                                        str6 = (String) observableField2.e();
                                    } else {
                                        str6 = null;
                                    }
                                }
                                if ((j2 & 3584) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f56999k;
                                    } else {
                                        observableField = null;
                                    }
                                    R(9, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                str4 = str7;
                                bool2 = bool6;
                            } else {
                                bool6 = bool5;
                            }
                            if ((j2 & j6) != 0) {
                                if (cVar != null) {
                                    observableField5 = cVar.f57000l;
                                } else {
                                    observableField5 = null;
                                }
                                bool = bool7;
                                R(5, observableField5);
                                if (observableField5 != null) {
                                }
                                if ((j2 & j5) != 0) {
                                    if (cVar != null) {
                                        observableField4 = cVar.p;
                                    } else {
                                        observableField4 = null;
                                    }
                                    textColor2 = textColor4;
                                    R(6, observableField4);
                                    if (observableField4 != null) {
                                    }
                                    if ((j2 & j4) == 0) {
                                        if (cVar != null) {
                                            observableField3 = cVar.C;
                                        } else {
                                            observableField3 = null;
                                        }
                                        R(7, observableField3);
                                        if (observableField3 != null) {
                                            f2 = (Float) observableField3.e();
                                        } else {
                                            f2 = null;
                                        }
                                        fD = androidx.databinding.z.D(f2);
                                    }
                                    if ((j2 & j3) == 0) {
                                        str6 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField2 = cVar.D;
                                        } else {
                                            observableField2 = null;
                                        }
                                        R(8, observableField2);
                                        if (observableField2 != null) {
                                            str6 = (String) observableField2.e();
                                        } else {
                                            str6 = null;
                                        }
                                    }
                                    if ((j2 & 3584) == 0) {
                                        str5 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField = cVar.f56999k;
                                        } else {
                                            observableField = null;
                                        }
                                        R(9, observableField);
                                        if (observableField != null) {
                                            str5 = (String) observableField.e();
                                        } else {
                                            str5 = null;
                                        }
                                    }
                                    str4 = str7;
                                    bool2 = bool6;
                                } else {
                                    textColor2 = textColor4;
                                }
                                if ((j2 & j4) == 0) {
                                    if (cVar != null) {
                                        observableField3 = cVar.C;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(7, observableField3);
                                    if (observableField3 != null) {
                                        f2 = (Float) observableField3.e();
                                    } else {
                                        f2 = null;
                                    }
                                    fD = androidx.databinding.z.D(f2);
                                }
                                if ((j2 & j3) == 0) {
                                    str6 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField2 = cVar.D;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(8, observableField2);
                                    if (observableField2 != null) {
                                        str6 = (String) observableField2.e();
                                    } else {
                                        str6 = null;
                                    }
                                }
                                if ((j2 & 3584) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f56999k;
                                    } else {
                                        observableField = null;
                                    }
                                    R(9, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                str4 = str7;
                                bool2 = bool6;
                            } else {
                                bool = bool7;
                            }
                            if ((j2 & j5) != 0) {
                                if (cVar != null) {
                                    observableField4 = cVar.p;
                                } else {
                                    observableField4 = null;
                                }
                                textColor2 = textColor4;
                                R(6, observableField4);
                                if (observableField4 != null) {
                                }
                                if ((j2 & j4) == 0) {
                                    if (cVar != null) {
                                        observableField3 = cVar.C;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(7, observableField3);
                                    if (observableField3 != null) {
                                        f2 = (Float) observableField3.e();
                                    } else {
                                        f2 = null;
                                    }
                                    fD = androidx.databinding.z.D(f2);
                                }
                                if ((j2 & j3) == 0) {
                                    str6 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField2 = cVar.D;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(8, observableField2);
                                    if (observableField2 != null) {
                                        str6 = (String) observableField2.e();
                                    } else {
                                        str6 = null;
                                    }
                                }
                                if ((j2 & 3584) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f56999k;
                                    } else {
                                        observableField = null;
                                    }
                                    R(9, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                str4 = str7;
                                bool2 = bool6;
                            } else {
                                textColor2 = textColor4;
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.C;
                                } else {
                                    observableField3 = null;
                                }
                                R(7, observableField3);
                                if (observableField3 != null) {
                                    f2 = (Float) observableField3.e();
                                } else {
                                    f2 = null;
                                }
                                fD = androidx.databinding.z.D(f2);
                            }
                            if ((j2 & j3) == 0) {
                                str6 = null;
                            } else {
                                if (cVar != null) {
                                    observableField2 = cVar.D;
                                } else {
                                    observableField2 = null;
                                }
                                R(8, observableField2);
                                if (observableField2 != null) {
                                    str6 = (String) observableField2.e();
                                } else {
                                    str6 = null;
                                }
                            }
                            if ((j2 & 3584) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f56999k;
                                } else {
                                    observableField = null;
                                }
                                R(9, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            str4 = str7;
                            bool2 = bool6;
                        } else {
                            textColor = textColor3;
                        }
                        if ((j2 & 3088) != 0) {
                            if (cVar != null) {
                                observableField6 = cVar.B;
                            } else {
                                observableField6 = null;
                            }
                            bool6 = bool5;
                            R(4, observableField6);
                            if (observableField6 != null) {
                            }
                            if ((j2 & j6) != 0) {
                                if (cVar != null) {
                                    observableField5 = cVar.f57000l;
                                } else {
                                    observableField5 = null;
                                }
                                bool = bool7;
                                R(5, observableField5);
                                if (observableField5 != null) {
                                }
                                if ((j2 & j5) != 0) {
                                    if (cVar != null) {
                                        observableField4 = cVar.p;
                                    } else {
                                        observableField4 = null;
                                    }
                                    textColor2 = textColor4;
                                    R(6, observableField4);
                                    if (observableField4 != null) {
                                    }
                                    if ((j2 & j4) == 0) {
                                        if (cVar != null) {
                                            observableField3 = cVar.C;
                                        } else {
                                            observableField3 = null;
                                        }
                                        R(7, observableField3);
                                        if (observableField3 != null) {
                                            f2 = (Float) observableField3.e();
                                        } else {
                                            f2 = null;
                                        }
                                        fD = androidx.databinding.z.D(f2);
                                    }
                                    if ((j2 & j3) == 0) {
                                        str6 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField2 = cVar.D;
                                        } else {
                                            observableField2 = null;
                                        }
                                        R(8, observableField2);
                                        if (observableField2 != null) {
                                            str6 = (String) observableField2.e();
                                        } else {
                                            str6 = null;
                                        }
                                    }
                                    if ((j2 & 3584) == 0) {
                                        str5 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField = cVar.f56999k;
                                        } else {
                                            observableField = null;
                                        }
                                        R(9, observableField);
                                        if (observableField != null) {
                                            str5 = (String) observableField.e();
                                        } else {
                                            str5 = null;
                                        }
                                    }
                                    str4 = str7;
                                    bool2 = bool6;
                                } else {
                                    textColor2 = textColor4;
                                }
                                if ((j2 & j4) == 0) {
                                    if (cVar != null) {
                                        observableField3 = cVar.C;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(7, observableField3);
                                    if (observableField3 != null) {
                                        f2 = (Float) observableField3.e();
                                    } else {
                                        f2 = null;
                                    }
                                    fD = androidx.databinding.z.D(f2);
                                }
                                if ((j2 & j3) == 0) {
                                    str6 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField2 = cVar.D;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(8, observableField2);
                                    if (observableField2 != null) {
                                        str6 = (String) observableField2.e();
                                    } else {
                                        str6 = null;
                                    }
                                }
                                if ((j2 & 3584) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f56999k;
                                    } else {
                                        observableField = null;
                                    }
                                    R(9, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                str4 = str7;
                                bool2 = bool6;
                            } else {
                                bool = bool7;
                            }
                            if ((j2 & j5) != 0) {
                                if (cVar != null) {
                                    observableField4 = cVar.p;
                                } else {
                                    observableField4 = null;
                                }
                                textColor2 = textColor4;
                                R(6, observableField4);
                                if (observableField4 != null) {
                                }
                                if ((j2 & j4) == 0) {
                                    if (cVar != null) {
                                        observableField3 = cVar.C;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(7, observableField3);
                                    if (observableField3 != null) {
                                        f2 = (Float) observableField3.e();
                                    } else {
                                        f2 = null;
                                    }
                                    fD = androidx.databinding.z.D(f2);
                                }
                                if ((j2 & j3) == 0) {
                                    str6 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField2 = cVar.D;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(8, observableField2);
                                    if (observableField2 != null) {
                                        str6 = (String) observableField2.e();
                                    } else {
                                        str6 = null;
                                    }
                                }
                                if ((j2 & 3584) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f56999k;
                                    } else {
                                        observableField = null;
                                    }
                                    R(9, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                str4 = str7;
                                bool2 = bool6;
                            } else {
                                textColor2 = textColor4;
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.C;
                                } else {
                                    observableField3 = null;
                                }
                                R(7, observableField3);
                                if (observableField3 != null) {
                                    f2 = (Float) observableField3.e();
                                } else {
                                    f2 = null;
                                }
                                fD = androidx.databinding.z.D(f2);
                            }
                            if ((j2 & j3) == 0) {
                                str6 = null;
                            } else {
                                if (cVar != null) {
                                    observableField2 = cVar.D;
                                } else {
                                    observableField2 = null;
                                }
                                R(8, observableField2);
                                if (observableField2 != null) {
                                    str6 = (String) observableField2.e();
                                } else {
                                    str6 = null;
                                }
                            }
                            if ((j2 & 3584) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f56999k;
                                } else {
                                    observableField = null;
                                }
                                R(9, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            str4 = str7;
                            bool2 = bool6;
                        } else {
                            bool6 = bool5;
                        }
                        if ((j2 & j6) != 0) {
                            if (cVar != null) {
                                observableField5 = cVar.f57000l;
                            } else {
                                observableField5 = null;
                            }
                            bool = bool7;
                            R(5, observableField5);
                            if (observableField5 != null) {
                            }
                            if ((j2 & j5) != 0) {
                                if (cVar != null) {
                                    observableField4 = cVar.p;
                                } else {
                                    observableField4 = null;
                                }
                                textColor2 = textColor4;
                                R(6, observableField4);
                                if (observableField4 != null) {
                                }
                                if ((j2 & j4) == 0) {
                                    if (cVar != null) {
                                        observableField3 = cVar.C;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(7, observableField3);
                                    if (observableField3 != null) {
                                        f2 = (Float) observableField3.e();
                                    } else {
                                        f2 = null;
                                    }
                                    fD = androidx.databinding.z.D(f2);
                                }
                                if ((j2 & j3) == 0) {
                                    str6 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField2 = cVar.D;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(8, observableField2);
                                    if (observableField2 != null) {
                                        str6 = (String) observableField2.e();
                                    } else {
                                        str6 = null;
                                    }
                                }
                                if ((j2 & 3584) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f56999k;
                                    } else {
                                        observableField = null;
                                    }
                                    R(9, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                str4 = str7;
                                bool2 = bool6;
                            } else {
                                textColor2 = textColor4;
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.C;
                                } else {
                                    observableField3 = null;
                                }
                                R(7, observableField3);
                                if (observableField3 != null) {
                                    f2 = (Float) observableField3.e();
                                } else {
                                    f2 = null;
                                }
                                fD = androidx.databinding.z.D(f2);
                            }
                            if ((j2 & j3) == 0) {
                                str6 = null;
                            } else {
                                if (cVar != null) {
                                    observableField2 = cVar.D;
                                } else {
                                    observableField2 = null;
                                }
                                R(8, observableField2);
                                if (observableField2 != null) {
                                    str6 = (String) observableField2.e();
                                } else {
                                    str6 = null;
                                }
                            }
                            if ((j2 & 3584) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f56999k;
                                } else {
                                    observableField = null;
                                }
                                R(9, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            str4 = str7;
                            bool2 = bool6;
                        } else {
                            bool = bool7;
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField4 = cVar.p;
                            } else {
                                observableField4 = null;
                            }
                            textColor2 = textColor4;
                            R(6, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.C;
                                } else {
                                    observableField3 = null;
                                }
                                R(7, observableField3);
                                if (observableField3 != null) {
                                    f2 = (Float) observableField3.e();
                                } else {
                                    f2 = null;
                                }
                                fD = androidx.databinding.z.D(f2);
                            }
                            if ((j2 & j3) == 0) {
                                str6 = null;
                            } else {
                                if (cVar != null) {
                                    observableField2 = cVar.D;
                                } else {
                                    observableField2 = null;
                                }
                                R(8, observableField2);
                                if (observableField2 != null) {
                                    str6 = (String) observableField2.e();
                                } else {
                                    str6 = null;
                                }
                            }
                            if ((j2 & 3584) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f56999k;
                                } else {
                                    observableField = null;
                                }
                                R(9, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            str4 = str7;
                            bool2 = bool6;
                        } else {
                            textColor2 = textColor4;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField3 = cVar.C;
                            } else {
                                observableField3 = null;
                            }
                            R(7, observableField3);
                            if (observableField3 != null) {
                                f2 = (Float) observableField3.e();
                            } else {
                                f2 = null;
                            }
                            fD = androidx.databinding.z.D(f2);
                        }
                        if ((j2 & j3) == 0) {
                            str6 = null;
                        } else {
                            if (cVar != null) {
                                observableField2 = cVar.D;
                            } else {
                                observableField2 = null;
                            }
                            R(8, observableField2);
                            if (observableField2 != null) {
                                str6 = (String) observableField2.e();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j2 & 3584) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f56999k;
                            } else {
                                observableField = null;
                            }
                            R(9, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        str4 = str7;
                        bool2 = bool6;
                    } else {
                        str3 = str8;
                    }
                    if ((j2 & 3080) != 0) {
                        if (cVar != null) {
                            observableField7 = cVar.A;
                        } else {
                            observableField7 = null;
                        }
                        textColor = textColor3;
                        R(3, observableField7);
                        if (observableField7 != null) {
                        }
                        if ((j2 & 3088) != 0) {
                            if (cVar != null) {
                                observableField6 = cVar.B;
                            } else {
                                observableField6 = null;
                            }
                            bool6 = bool5;
                            R(4, observableField6);
                            if (observableField6 != null) {
                            }
                            if ((j2 & j6) != 0) {
                                if (cVar != null) {
                                    observableField5 = cVar.f57000l;
                                } else {
                                    observableField5 = null;
                                }
                                bool = bool7;
                                R(5, observableField5);
                                if (observableField5 != null) {
                                }
                                if ((j2 & j5) != 0) {
                                    if (cVar != null) {
                                        observableField4 = cVar.p;
                                    } else {
                                        observableField4 = null;
                                    }
                                    textColor2 = textColor4;
                                    R(6, observableField4);
                                    if (observableField4 != null) {
                                    }
                                    if ((j2 & j4) == 0) {
                                        if (cVar != null) {
                                            observableField3 = cVar.C;
                                        } else {
                                            observableField3 = null;
                                        }
                                        R(7, observableField3);
                                        if (observableField3 != null) {
                                            f2 = (Float) observableField3.e();
                                        } else {
                                            f2 = null;
                                        }
                                        fD = androidx.databinding.z.D(f2);
                                    }
                                    if ((j2 & j3) == 0) {
                                        str6 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField2 = cVar.D;
                                        } else {
                                            observableField2 = null;
                                        }
                                        R(8, observableField2);
                                        if (observableField2 != null) {
                                            str6 = (String) observableField2.e();
                                        } else {
                                            str6 = null;
                                        }
                                    }
                                    if ((j2 & 3584) == 0) {
                                        str5 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField = cVar.f56999k;
                                        } else {
                                            observableField = null;
                                        }
                                        R(9, observableField);
                                        if (observableField != null) {
                                            str5 = (String) observableField.e();
                                        } else {
                                            str5 = null;
                                        }
                                    }
                                    str4 = str7;
                                    bool2 = bool6;
                                } else {
                                    textColor2 = textColor4;
                                }
                                if ((j2 & j4) == 0) {
                                    if (cVar != null) {
                                        observableField3 = cVar.C;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(7, observableField3);
                                    if (observableField3 != null) {
                                        f2 = (Float) observableField3.e();
                                    } else {
                                        f2 = null;
                                    }
                                    fD = androidx.databinding.z.D(f2);
                                }
                                if ((j2 & j3) == 0) {
                                    str6 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField2 = cVar.D;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(8, observableField2);
                                    if (observableField2 != null) {
                                        str6 = (String) observableField2.e();
                                    } else {
                                        str6 = null;
                                    }
                                }
                                if ((j2 & 3584) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f56999k;
                                    } else {
                                        observableField = null;
                                    }
                                    R(9, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                str4 = str7;
                                bool2 = bool6;
                            } else {
                                bool = bool7;
                            }
                            if ((j2 & j5) != 0) {
                                if (cVar != null) {
                                    observableField4 = cVar.p;
                                } else {
                                    observableField4 = null;
                                }
                                textColor2 = textColor4;
                                R(6, observableField4);
                                if (observableField4 != null) {
                                }
                                if ((j2 & j4) == 0) {
                                    if (cVar != null) {
                                        observableField3 = cVar.C;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(7, observableField3);
                                    if (observableField3 != null) {
                                        f2 = (Float) observableField3.e();
                                    } else {
                                        f2 = null;
                                    }
                                    fD = androidx.databinding.z.D(f2);
                                }
                                if ((j2 & j3) == 0) {
                                    str6 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField2 = cVar.D;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(8, observableField2);
                                    if (observableField2 != null) {
                                        str6 = (String) observableField2.e();
                                    } else {
                                        str6 = null;
                                    }
                                }
                                if ((j2 & 3584) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f56999k;
                                    } else {
                                        observableField = null;
                                    }
                                    R(9, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                str4 = str7;
                                bool2 = bool6;
                            } else {
                                textColor2 = textColor4;
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.C;
                                } else {
                                    observableField3 = null;
                                }
                                R(7, observableField3);
                                if (observableField3 != null) {
                                    f2 = (Float) observableField3.e();
                                } else {
                                    f2 = null;
                                }
                                fD = androidx.databinding.z.D(f2);
                            }
                            if ((j2 & j3) == 0) {
                                str6 = null;
                            } else {
                                if (cVar != null) {
                                    observableField2 = cVar.D;
                                } else {
                                    observableField2 = null;
                                }
                                R(8, observableField2);
                                if (observableField2 != null) {
                                    str6 = (String) observableField2.e();
                                } else {
                                    str6 = null;
                                }
                            }
                            if ((j2 & 3584) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f56999k;
                                } else {
                                    observableField = null;
                                }
                                R(9, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            str4 = str7;
                            bool2 = bool6;
                        } else {
                            bool6 = bool5;
                        }
                        if ((j2 & j6) != 0) {
                            if (cVar != null) {
                                observableField5 = cVar.f57000l;
                            } else {
                                observableField5 = null;
                            }
                            bool = bool7;
                            R(5, observableField5);
                            if (observableField5 != null) {
                            }
                            if ((j2 & j5) != 0) {
                                if (cVar != null) {
                                    observableField4 = cVar.p;
                                } else {
                                    observableField4 = null;
                                }
                                textColor2 = textColor4;
                                R(6, observableField4);
                                if (observableField4 != null) {
                                }
                                if ((j2 & j4) == 0) {
                                    if (cVar != null) {
                                        observableField3 = cVar.C;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(7, observableField3);
                                    if (observableField3 != null) {
                                        f2 = (Float) observableField3.e();
                                    } else {
                                        f2 = null;
                                    }
                                    fD = androidx.databinding.z.D(f2);
                                }
                                if ((j2 & j3) == 0) {
                                    str6 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField2 = cVar.D;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(8, observableField2);
                                    if (observableField2 != null) {
                                        str6 = (String) observableField2.e();
                                    } else {
                                        str6 = null;
                                    }
                                }
                                if ((j2 & 3584) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f56999k;
                                    } else {
                                        observableField = null;
                                    }
                                    R(9, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                str4 = str7;
                                bool2 = bool6;
                            } else {
                                textColor2 = textColor4;
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.C;
                                } else {
                                    observableField3 = null;
                                }
                                R(7, observableField3);
                                if (observableField3 != null) {
                                    f2 = (Float) observableField3.e();
                                } else {
                                    f2 = null;
                                }
                                fD = androidx.databinding.z.D(f2);
                            }
                            if ((j2 & j3) == 0) {
                                str6 = null;
                            } else {
                                if (cVar != null) {
                                    observableField2 = cVar.D;
                                } else {
                                    observableField2 = null;
                                }
                                R(8, observableField2);
                                if (observableField2 != null) {
                                    str6 = (String) observableField2.e();
                                } else {
                                    str6 = null;
                                }
                            }
                            if ((j2 & 3584) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f56999k;
                                } else {
                                    observableField = null;
                                }
                                R(9, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            str4 = str7;
                            bool2 = bool6;
                        } else {
                            bool = bool7;
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField4 = cVar.p;
                            } else {
                                observableField4 = null;
                            }
                            textColor2 = textColor4;
                            R(6, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.C;
                                } else {
                                    observableField3 = null;
                                }
                                R(7, observableField3);
                                if (observableField3 != null) {
                                    f2 = (Float) observableField3.e();
                                } else {
                                    f2 = null;
                                }
                                fD = androidx.databinding.z.D(f2);
                            }
                            if ((j2 & j3) == 0) {
                                str6 = null;
                            } else {
                                if (cVar != null) {
                                    observableField2 = cVar.D;
                                } else {
                                    observableField2 = null;
                                }
                                R(8, observableField2);
                                if (observableField2 != null) {
                                    str6 = (String) observableField2.e();
                                } else {
                                    str6 = null;
                                }
                            }
                            if ((j2 & 3584) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f56999k;
                                } else {
                                    observableField = null;
                                }
                                R(9, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            str4 = str7;
                            bool2 = bool6;
                        } else {
                            textColor2 = textColor4;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField3 = cVar.C;
                            } else {
                                observableField3 = null;
                            }
                            R(7, observableField3);
                            if (observableField3 != null) {
                                f2 = (Float) observableField3.e();
                            } else {
                                f2 = null;
                            }
                            fD = androidx.databinding.z.D(f2);
                        }
                        if ((j2 & j3) == 0) {
                            str6 = null;
                        } else {
                            if (cVar != null) {
                                observableField2 = cVar.D;
                            } else {
                                observableField2 = null;
                            }
                            R(8, observableField2);
                            if (observableField2 != null) {
                                str6 = (String) observableField2.e();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j2 & 3584) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f56999k;
                            } else {
                                observableField = null;
                            }
                            R(9, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        str4 = str7;
                        bool2 = bool6;
                    } else {
                        textColor = textColor3;
                    }
                    if ((j2 & 3088) != 0) {
                        if (cVar != null) {
                            observableField6 = cVar.B;
                        } else {
                            observableField6 = null;
                        }
                        bool6 = bool5;
                        R(4, observableField6);
                        if (observableField6 != null) {
                        }
                        if ((j2 & j6) != 0) {
                            if (cVar != null) {
                                observableField5 = cVar.f57000l;
                            } else {
                                observableField5 = null;
                            }
                            bool = bool7;
                            R(5, observableField5);
                            if (observableField5 != null) {
                            }
                            if ((j2 & j5) != 0) {
                                if (cVar != null) {
                                    observableField4 = cVar.p;
                                } else {
                                    observableField4 = null;
                                }
                                textColor2 = textColor4;
                                R(6, observableField4);
                                if (observableField4 != null) {
                                }
                                if ((j2 & j4) == 0) {
                                    if (cVar != null) {
                                        observableField3 = cVar.C;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(7, observableField3);
                                    if (observableField3 != null) {
                                        f2 = (Float) observableField3.e();
                                    } else {
                                        f2 = null;
                                    }
                                    fD = androidx.databinding.z.D(f2);
                                }
                                if ((j2 & j3) == 0) {
                                    str6 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField2 = cVar.D;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(8, observableField2);
                                    if (observableField2 != null) {
                                        str6 = (String) observableField2.e();
                                    } else {
                                        str6 = null;
                                    }
                                }
                                if ((j2 & 3584) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f56999k;
                                    } else {
                                        observableField = null;
                                    }
                                    R(9, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                str4 = str7;
                                bool2 = bool6;
                            } else {
                                textColor2 = textColor4;
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.C;
                                } else {
                                    observableField3 = null;
                                }
                                R(7, observableField3);
                                if (observableField3 != null) {
                                    f2 = (Float) observableField3.e();
                                } else {
                                    f2 = null;
                                }
                                fD = androidx.databinding.z.D(f2);
                            }
                            if ((j2 & j3) == 0) {
                                str6 = null;
                            } else {
                                if (cVar != null) {
                                    observableField2 = cVar.D;
                                } else {
                                    observableField2 = null;
                                }
                                R(8, observableField2);
                                if (observableField2 != null) {
                                    str6 = (String) observableField2.e();
                                } else {
                                    str6 = null;
                                }
                            }
                            if ((j2 & 3584) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f56999k;
                                } else {
                                    observableField = null;
                                }
                                R(9, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            str4 = str7;
                            bool2 = bool6;
                        } else {
                            bool = bool7;
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField4 = cVar.p;
                            } else {
                                observableField4 = null;
                            }
                            textColor2 = textColor4;
                            R(6, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.C;
                                } else {
                                    observableField3 = null;
                                }
                                R(7, observableField3);
                                if (observableField3 != null) {
                                    f2 = (Float) observableField3.e();
                                } else {
                                    f2 = null;
                                }
                                fD = androidx.databinding.z.D(f2);
                            }
                            if ((j2 & j3) == 0) {
                                str6 = null;
                            } else {
                                if (cVar != null) {
                                    observableField2 = cVar.D;
                                } else {
                                    observableField2 = null;
                                }
                                R(8, observableField2);
                                if (observableField2 != null) {
                                    str6 = (String) observableField2.e();
                                } else {
                                    str6 = null;
                                }
                            }
                            if ((j2 & 3584) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f56999k;
                                } else {
                                    observableField = null;
                                }
                                R(9, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            str4 = str7;
                            bool2 = bool6;
                        } else {
                            textColor2 = textColor4;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField3 = cVar.C;
                            } else {
                                observableField3 = null;
                            }
                            R(7, observableField3);
                            if (observableField3 != null) {
                                f2 = (Float) observableField3.e();
                            } else {
                                f2 = null;
                            }
                            fD = androidx.databinding.z.D(f2);
                        }
                        if ((j2 & j3) == 0) {
                            str6 = null;
                        } else {
                            if (cVar != null) {
                                observableField2 = cVar.D;
                            } else {
                                observableField2 = null;
                            }
                            R(8, observableField2);
                            if (observableField2 != null) {
                                str6 = (String) observableField2.e();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j2 & 3584) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f56999k;
                            } else {
                                observableField = null;
                            }
                            R(9, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        str4 = str7;
                        bool2 = bool6;
                    } else {
                        bool6 = bool5;
                    }
                    if ((j2 & j6) != 0) {
                        if (cVar != null) {
                            observableField5 = cVar.f57000l;
                        } else {
                            observableField5 = null;
                        }
                        bool = bool7;
                        R(5, observableField5);
                        if (observableField5 != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField4 = cVar.p;
                            } else {
                                observableField4 = null;
                            }
                            textColor2 = textColor4;
                            R(6, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.C;
                                } else {
                                    observableField3 = null;
                                }
                                R(7, observableField3);
                                if (observableField3 != null) {
                                    f2 = (Float) observableField3.e();
                                } else {
                                    f2 = null;
                                }
                                fD = androidx.databinding.z.D(f2);
                            }
                            if ((j2 & j3) == 0) {
                                str6 = null;
                            } else {
                                if (cVar != null) {
                                    observableField2 = cVar.D;
                                } else {
                                    observableField2 = null;
                                }
                                R(8, observableField2);
                                if (observableField2 != null) {
                                    str6 = (String) observableField2.e();
                                } else {
                                    str6 = null;
                                }
                            }
                            if ((j2 & 3584) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f56999k;
                                } else {
                                    observableField = null;
                                }
                                R(9, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            str4 = str7;
                            bool2 = bool6;
                        } else {
                            textColor2 = textColor4;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField3 = cVar.C;
                            } else {
                                observableField3 = null;
                            }
                            R(7, observableField3);
                            if (observableField3 != null) {
                                f2 = (Float) observableField3.e();
                            } else {
                                f2 = null;
                            }
                            fD = androidx.databinding.z.D(f2);
                        }
                        if ((j2 & j3) == 0) {
                            str6 = null;
                        } else {
                            if (cVar != null) {
                                observableField2 = cVar.D;
                            } else {
                                observableField2 = null;
                            }
                            R(8, observableField2);
                            if (observableField2 != null) {
                                str6 = (String) observableField2.e();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j2 & 3584) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f56999k;
                            } else {
                                observableField = null;
                            }
                            R(9, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        str4 = str7;
                        bool2 = bool6;
                    } else {
                        bool = bool7;
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableField4 = cVar.p;
                        } else {
                            observableField4 = null;
                        }
                        textColor2 = textColor4;
                        R(6, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField3 = cVar.C;
                            } else {
                                observableField3 = null;
                            }
                            R(7, observableField3);
                            if (observableField3 != null) {
                                f2 = (Float) observableField3.e();
                            } else {
                                f2 = null;
                            }
                            fD = androidx.databinding.z.D(f2);
                        }
                        if ((j2 & j3) == 0) {
                            str6 = null;
                        } else {
                            if (cVar != null) {
                                observableField2 = cVar.D;
                            } else {
                                observableField2 = null;
                            }
                            R(8, observableField2);
                            if (observableField2 != null) {
                                str6 = (String) observableField2.e();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j2 & 3584) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f56999k;
                            } else {
                                observableField = null;
                            }
                            R(9, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        str4 = str7;
                        bool2 = bool6;
                    } else {
                        textColor2 = textColor4;
                    }
                    if ((j2 & j4) == 0) {
                        if (cVar != null) {
                            observableField3 = cVar.C;
                        } else {
                            observableField3 = null;
                        }
                        R(7, observableField3);
                        if (observableField3 != null) {
                            f2 = (Float) observableField3.e();
                        } else {
                            f2 = null;
                        }
                        fD = androidx.databinding.z.D(f2);
                    }
                    if ((j2 & j3) == 0) {
                        str6 = null;
                    } else {
                        if (cVar != null) {
                            observableField2 = cVar.D;
                        } else {
                            observableField2 = null;
                        }
                        R(8, observableField2);
                        if (observableField2 != null) {
                            str6 = (String) observableField2.e();
                        } else {
                            str6 = null;
                        }
                    }
                    if ((j2 & 3584) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f56999k;
                        } else {
                            observableField = null;
                        }
                        R(9, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    str4 = str7;
                    bool2 = bool6;
                } else {
                    textStyle2 = textStyle3;
                }
                if ((j2 & 3076) != 0) {
                    if (cVar != null) {
                        observableField8 = cVar.o;
                    } else {
                        observableField8 = null;
                    }
                    str3 = str8;
                    R(2, observableField8);
                    if (observableField8 != null) {
                    }
                    if ((j2 & 3080) != 0) {
                        if (cVar != null) {
                            observableField7 = cVar.A;
                        } else {
                            observableField7 = null;
                        }
                        textColor = textColor3;
                        R(3, observableField7);
                        if (observableField7 != null) {
                        }
                        if ((j2 & 3088) != 0) {
                            if (cVar != null) {
                                observableField6 = cVar.B;
                            } else {
                                observableField6 = null;
                            }
                            bool6 = bool5;
                            R(4, observableField6);
                            if (observableField6 != null) {
                            }
                            if ((j2 & j6) != 0) {
                                if (cVar != null) {
                                    observableField5 = cVar.f57000l;
                                } else {
                                    observableField5 = null;
                                }
                                bool = bool7;
                                R(5, observableField5);
                                if (observableField5 != null) {
                                }
                                if ((j2 & j5) != 0) {
                                    if (cVar != null) {
                                        observableField4 = cVar.p;
                                    } else {
                                        observableField4 = null;
                                    }
                                    textColor2 = textColor4;
                                    R(6, observableField4);
                                    if (observableField4 != null) {
                                    }
                                    if ((j2 & j4) == 0) {
                                        if (cVar != null) {
                                            observableField3 = cVar.C;
                                        } else {
                                            observableField3 = null;
                                        }
                                        R(7, observableField3);
                                        if (observableField3 != null) {
                                            f2 = (Float) observableField3.e();
                                        } else {
                                            f2 = null;
                                        }
                                        fD = androidx.databinding.z.D(f2);
                                    }
                                    if ((j2 & j3) == 0) {
                                        str6 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField2 = cVar.D;
                                        } else {
                                            observableField2 = null;
                                        }
                                        R(8, observableField2);
                                        if (observableField2 != null) {
                                            str6 = (String) observableField2.e();
                                        } else {
                                            str6 = null;
                                        }
                                    }
                                    if ((j2 & 3584) == 0) {
                                        str5 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField = cVar.f56999k;
                                        } else {
                                            observableField = null;
                                        }
                                        R(9, observableField);
                                        if (observableField != null) {
                                            str5 = (String) observableField.e();
                                        } else {
                                            str5 = null;
                                        }
                                    }
                                    str4 = str7;
                                    bool2 = bool6;
                                } else {
                                    textColor2 = textColor4;
                                }
                                if ((j2 & j4) == 0) {
                                    if (cVar != null) {
                                        observableField3 = cVar.C;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(7, observableField3);
                                    if (observableField3 != null) {
                                        f2 = (Float) observableField3.e();
                                    } else {
                                        f2 = null;
                                    }
                                    fD = androidx.databinding.z.D(f2);
                                }
                                if ((j2 & j3) == 0) {
                                    str6 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField2 = cVar.D;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(8, observableField2);
                                    if (observableField2 != null) {
                                        str6 = (String) observableField2.e();
                                    } else {
                                        str6 = null;
                                    }
                                }
                                if ((j2 & 3584) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f56999k;
                                    } else {
                                        observableField = null;
                                    }
                                    R(9, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                str4 = str7;
                                bool2 = bool6;
                            } else {
                                bool = bool7;
                            }
                            if ((j2 & j5) != 0) {
                                if (cVar != null) {
                                    observableField4 = cVar.p;
                                } else {
                                    observableField4 = null;
                                }
                                textColor2 = textColor4;
                                R(6, observableField4);
                                if (observableField4 != null) {
                                }
                                if ((j2 & j4) == 0) {
                                    if (cVar != null) {
                                        observableField3 = cVar.C;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(7, observableField3);
                                    if (observableField3 != null) {
                                        f2 = (Float) observableField3.e();
                                    } else {
                                        f2 = null;
                                    }
                                    fD = androidx.databinding.z.D(f2);
                                }
                                if ((j2 & j3) == 0) {
                                    str6 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField2 = cVar.D;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(8, observableField2);
                                    if (observableField2 != null) {
                                        str6 = (String) observableField2.e();
                                    } else {
                                        str6 = null;
                                    }
                                }
                                if ((j2 & 3584) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f56999k;
                                    } else {
                                        observableField = null;
                                    }
                                    R(9, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                str4 = str7;
                                bool2 = bool6;
                            } else {
                                textColor2 = textColor4;
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.C;
                                } else {
                                    observableField3 = null;
                                }
                                R(7, observableField3);
                                if (observableField3 != null) {
                                    f2 = (Float) observableField3.e();
                                } else {
                                    f2 = null;
                                }
                                fD = androidx.databinding.z.D(f2);
                            }
                            if ((j2 & j3) == 0) {
                                str6 = null;
                            } else {
                                if (cVar != null) {
                                    observableField2 = cVar.D;
                                } else {
                                    observableField2 = null;
                                }
                                R(8, observableField2);
                                if (observableField2 != null) {
                                    str6 = (String) observableField2.e();
                                } else {
                                    str6 = null;
                                }
                            }
                            if ((j2 & 3584) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f56999k;
                                } else {
                                    observableField = null;
                                }
                                R(9, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            str4 = str7;
                            bool2 = bool6;
                        } else {
                            bool6 = bool5;
                        }
                        if ((j2 & j6) != 0) {
                            if (cVar != null) {
                                observableField5 = cVar.f57000l;
                            } else {
                                observableField5 = null;
                            }
                            bool = bool7;
                            R(5, observableField5);
                            if (observableField5 != null) {
                            }
                            if ((j2 & j5) != 0) {
                                if (cVar != null) {
                                    observableField4 = cVar.p;
                                } else {
                                    observableField4 = null;
                                }
                                textColor2 = textColor4;
                                R(6, observableField4);
                                if (observableField4 != null) {
                                }
                                if ((j2 & j4) == 0) {
                                    if (cVar != null) {
                                        observableField3 = cVar.C;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(7, observableField3);
                                    if (observableField3 != null) {
                                        f2 = (Float) observableField3.e();
                                    } else {
                                        f2 = null;
                                    }
                                    fD = androidx.databinding.z.D(f2);
                                }
                                if ((j2 & j3) == 0) {
                                    str6 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField2 = cVar.D;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(8, observableField2);
                                    if (observableField2 != null) {
                                        str6 = (String) observableField2.e();
                                    } else {
                                        str6 = null;
                                    }
                                }
                                if ((j2 & 3584) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f56999k;
                                    } else {
                                        observableField = null;
                                    }
                                    R(9, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                str4 = str7;
                                bool2 = bool6;
                            } else {
                                textColor2 = textColor4;
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.C;
                                } else {
                                    observableField3 = null;
                                }
                                R(7, observableField3);
                                if (observableField3 != null) {
                                    f2 = (Float) observableField3.e();
                                } else {
                                    f2 = null;
                                }
                                fD = androidx.databinding.z.D(f2);
                            }
                            if ((j2 & j3) == 0) {
                                str6 = null;
                            } else {
                                if (cVar != null) {
                                    observableField2 = cVar.D;
                                } else {
                                    observableField2 = null;
                                }
                                R(8, observableField2);
                                if (observableField2 != null) {
                                    str6 = (String) observableField2.e();
                                } else {
                                    str6 = null;
                                }
                            }
                            if ((j2 & 3584) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f56999k;
                                } else {
                                    observableField = null;
                                }
                                R(9, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            str4 = str7;
                            bool2 = bool6;
                        } else {
                            bool = bool7;
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField4 = cVar.p;
                            } else {
                                observableField4 = null;
                            }
                            textColor2 = textColor4;
                            R(6, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.C;
                                } else {
                                    observableField3 = null;
                                }
                                R(7, observableField3);
                                if (observableField3 != null) {
                                    f2 = (Float) observableField3.e();
                                } else {
                                    f2 = null;
                                }
                                fD = androidx.databinding.z.D(f2);
                            }
                            if ((j2 & j3) == 0) {
                                str6 = null;
                            } else {
                                if (cVar != null) {
                                    observableField2 = cVar.D;
                                } else {
                                    observableField2 = null;
                                }
                                R(8, observableField2);
                                if (observableField2 != null) {
                                    str6 = (String) observableField2.e();
                                } else {
                                    str6 = null;
                                }
                            }
                            if ((j2 & 3584) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f56999k;
                                } else {
                                    observableField = null;
                                }
                                R(9, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            str4 = str7;
                            bool2 = bool6;
                        } else {
                            textColor2 = textColor4;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField3 = cVar.C;
                            } else {
                                observableField3 = null;
                            }
                            R(7, observableField3);
                            if (observableField3 != null) {
                                f2 = (Float) observableField3.e();
                            } else {
                                f2 = null;
                            }
                            fD = androidx.databinding.z.D(f2);
                        }
                        if ((j2 & j3) == 0) {
                            str6 = null;
                        } else {
                            if (cVar != null) {
                                observableField2 = cVar.D;
                            } else {
                                observableField2 = null;
                            }
                            R(8, observableField2);
                            if (observableField2 != null) {
                                str6 = (String) observableField2.e();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j2 & 3584) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f56999k;
                            } else {
                                observableField = null;
                            }
                            R(9, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        str4 = str7;
                        bool2 = bool6;
                    } else {
                        textColor = textColor3;
                    }
                    if ((j2 & 3088) != 0) {
                        if (cVar != null) {
                            observableField6 = cVar.B;
                        } else {
                            observableField6 = null;
                        }
                        bool6 = bool5;
                        R(4, observableField6);
                        if (observableField6 != null) {
                        }
                        if ((j2 & j6) != 0) {
                            if (cVar != null) {
                                observableField5 = cVar.f57000l;
                            } else {
                                observableField5 = null;
                            }
                            bool = bool7;
                            R(5, observableField5);
                            if (observableField5 != null) {
                            }
                            if ((j2 & j5) != 0) {
                                if (cVar != null) {
                                    observableField4 = cVar.p;
                                } else {
                                    observableField4 = null;
                                }
                                textColor2 = textColor4;
                                R(6, observableField4);
                                if (observableField4 != null) {
                                }
                                if ((j2 & j4) == 0) {
                                    if (cVar != null) {
                                        observableField3 = cVar.C;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(7, observableField3);
                                    if (observableField3 != null) {
                                        f2 = (Float) observableField3.e();
                                    } else {
                                        f2 = null;
                                    }
                                    fD = androidx.databinding.z.D(f2);
                                }
                                if ((j2 & j3) == 0) {
                                    str6 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField2 = cVar.D;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(8, observableField2);
                                    if (observableField2 != null) {
                                        str6 = (String) observableField2.e();
                                    } else {
                                        str6 = null;
                                    }
                                }
                                if ((j2 & 3584) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f56999k;
                                    } else {
                                        observableField = null;
                                    }
                                    R(9, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                str4 = str7;
                                bool2 = bool6;
                            } else {
                                textColor2 = textColor4;
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.C;
                                } else {
                                    observableField3 = null;
                                }
                                R(7, observableField3);
                                if (observableField3 != null) {
                                    f2 = (Float) observableField3.e();
                                } else {
                                    f2 = null;
                                }
                                fD = androidx.databinding.z.D(f2);
                            }
                            if ((j2 & j3) == 0) {
                                str6 = null;
                            } else {
                                if (cVar != null) {
                                    observableField2 = cVar.D;
                                } else {
                                    observableField2 = null;
                                }
                                R(8, observableField2);
                                if (observableField2 != null) {
                                    str6 = (String) observableField2.e();
                                } else {
                                    str6 = null;
                                }
                            }
                            if ((j2 & 3584) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f56999k;
                                } else {
                                    observableField = null;
                                }
                                R(9, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            str4 = str7;
                            bool2 = bool6;
                        } else {
                            bool = bool7;
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField4 = cVar.p;
                            } else {
                                observableField4 = null;
                            }
                            textColor2 = textColor4;
                            R(6, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.C;
                                } else {
                                    observableField3 = null;
                                }
                                R(7, observableField3);
                                if (observableField3 != null) {
                                    f2 = (Float) observableField3.e();
                                } else {
                                    f2 = null;
                                }
                                fD = androidx.databinding.z.D(f2);
                            }
                            if ((j2 & j3) == 0) {
                                str6 = null;
                            } else {
                                if (cVar != null) {
                                    observableField2 = cVar.D;
                                } else {
                                    observableField2 = null;
                                }
                                R(8, observableField2);
                                if (observableField2 != null) {
                                    str6 = (String) observableField2.e();
                                } else {
                                    str6 = null;
                                }
                            }
                            if ((j2 & 3584) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f56999k;
                                } else {
                                    observableField = null;
                                }
                                R(9, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            str4 = str7;
                            bool2 = bool6;
                        } else {
                            textColor2 = textColor4;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField3 = cVar.C;
                            } else {
                                observableField3 = null;
                            }
                            R(7, observableField3);
                            if (observableField3 != null) {
                                f2 = (Float) observableField3.e();
                            } else {
                                f2 = null;
                            }
                            fD = androidx.databinding.z.D(f2);
                        }
                        if ((j2 & j3) == 0) {
                            str6 = null;
                        } else {
                            if (cVar != null) {
                                observableField2 = cVar.D;
                            } else {
                                observableField2 = null;
                            }
                            R(8, observableField2);
                            if (observableField2 != null) {
                                str6 = (String) observableField2.e();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j2 & 3584) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f56999k;
                            } else {
                                observableField = null;
                            }
                            R(9, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        str4 = str7;
                        bool2 = bool6;
                    } else {
                        bool6 = bool5;
                    }
                    if ((j2 & j6) != 0) {
                        if (cVar != null) {
                            observableField5 = cVar.f57000l;
                        } else {
                            observableField5 = null;
                        }
                        bool = bool7;
                        R(5, observableField5);
                        if (observableField5 != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField4 = cVar.p;
                            } else {
                                observableField4 = null;
                            }
                            textColor2 = textColor4;
                            R(6, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.C;
                                } else {
                                    observableField3 = null;
                                }
                                R(7, observableField3);
                                if (observableField3 != null) {
                                    f2 = (Float) observableField3.e();
                                } else {
                                    f2 = null;
                                }
                                fD = androidx.databinding.z.D(f2);
                            }
                            if ((j2 & j3) == 0) {
                                str6 = null;
                            } else {
                                if (cVar != null) {
                                    observableField2 = cVar.D;
                                } else {
                                    observableField2 = null;
                                }
                                R(8, observableField2);
                                if (observableField2 != null) {
                                    str6 = (String) observableField2.e();
                                } else {
                                    str6 = null;
                                }
                            }
                            if ((j2 & 3584) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f56999k;
                                } else {
                                    observableField = null;
                                }
                                R(9, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            str4 = str7;
                            bool2 = bool6;
                        } else {
                            textColor2 = textColor4;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField3 = cVar.C;
                            } else {
                                observableField3 = null;
                            }
                            R(7, observableField3);
                            if (observableField3 != null) {
                                f2 = (Float) observableField3.e();
                            } else {
                                f2 = null;
                            }
                            fD = androidx.databinding.z.D(f2);
                        }
                        if ((j2 & j3) == 0) {
                            str6 = null;
                        } else {
                            if (cVar != null) {
                                observableField2 = cVar.D;
                            } else {
                                observableField2 = null;
                            }
                            R(8, observableField2);
                            if (observableField2 != null) {
                                str6 = (String) observableField2.e();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j2 & 3584) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f56999k;
                            } else {
                                observableField = null;
                            }
                            R(9, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        str4 = str7;
                        bool2 = bool6;
                    } else {
                        bool = bool7;
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableField4 = cVar.p;
                        } else {
                            observableField4 = null;
                        }
                        textColor2 = textColor4;
                        R(6, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField3 = cVar.C;
                            } else {
                                observableField3 = null;
                            }
                            R(7, observableField3);
                            if (observableField3 != null) {
                                f2 = (Float) observableField3.e();
                            } else {
                                f2 = null;
                            }
                            fD = androidx.databinding.z.D(f2);
                        }
                        if ((j2 & j3) == 0) {
                            str6 = null;
                        } else {
                            if (cVar != null) {
                                observableField2 = cVar.D;
                            } else {
                                observableField2 = null;
                            }
                            R(8, observableField2);
                            if (observableField2 != null) {
                                str6 = (String) observableField2.e();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j2 & 3584) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f56999k;
                            } else {
                                observableField = null;
                            }
                            R(9, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        str4 = str7;
                        bool2 = bool6;
                    } else {
                        textColor2 = textColor4;
                    }
                    if ((j2 & j4) == 0) {
                        if (cVar != null) {
                            observableField3 = cVar.C;
                        } else {
                            observableField3 = null;
                        }
                        R(7, observableField3);
                        if (observableField3 != null) {
                            f2 = (Float) observableField3.e();
                        } else {
                            f2 = null;
                        }
                        fD = androidx.databinding.z.D(f2);
                    }
                    if ((j2 & j3) == 0) {
                        str6 = null;
                    } else {
                        if (cVar != null) {
                            observableField2 = cVar.D;
                        } else {
                            observableField2 = null;
                        }
                        R(8, observableField2);
                        if (observableField2 != null) {
                            str6 = (String) observableField2.e();
                        } else {
                            str6 = null;
                        }
                    }
                    if ((j2 & 3584) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f56999k;
                        } else {
                            observableField = null;
                        }
                        R(9, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    str4 = str7;
                    bool2 = bool6;
                } else {
                    str3 = str8;
                }
                if ((j2 & 3080) != 0) {
                    if (cVar != null) {
                        observableField7 = cVar.A;
                    } else {
                        observableField7 = null;
                    }
                    textColor = textColor3;
                    R(3, observableField7);
                    if (observableField7 != null) {
                    }
                    if ((j2 & 3088) != 0) {
                        if (cVar != null) {
                            observableField6 = cVar.B;
                        } else {
                            observableField6 = null;
                        }
                        bool6 = bool5;
                        R(4, observableField6);
                        if (observableField6 != null) {
                        }
                        if ((j2 & j6) != 0) {
                            if (cVar != null) {
                                observableField5 = cVar.f57000l;
                            } else {
                                observableField5 = null;
                            }
                            bool = bool7;
                            R(5, observableField5);
                            if (observableField5 != null) {
                            }
                            if ((j2 & j5) != 0) {
                                if (cVar != null) {
                                    observableField4 = cVar.p;
                                } else {
                                    observableField4 = null;
                                }
                                textColor2 = textColor4;
                                R(6, observableField4);
                                if (observableField4 != null) {
                                }
                                if ((j2 & j4) == 0) {
                                    if (cVar != null) {
                                        observableField3 = cVar.C;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(7, observableField3);
                                    if (observableField3 != null) {
                                        f2 = (Float) observableField3.e();
                                    } else {
                                        f2 = null;
                                    }
                                    fD = androidx.databinding.z.D(f2);
                                }
                                if ((j2 & j3) == 0) {
                                    str6 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField2 = cVar.D;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(8, observableField2);
                                    if (observableField2 != null) {
                                        str6 = (String) observableField2.e();
                                    } else {
                                        str6 = null;
                                    }
                                }
                                if ((j2 & 3584) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f56999k;
                                    } else {
                                        observableField = null;
                                    }
                                    R(9, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                str4 = str7;
                                bool2 = bool6;
                            } else {
                                textColor2 = textColor4;
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.C;
                                } else {
                                    observableField3 = null;
                                }
                                R(7, observableField3);
                                if (observableField3 != null) {
                                    f2 = (Float) observableField3.e();
                                } else {
                                    f2 = null;
                                }
                                fD = androidx.databinding.z.D(f2);
                            }
                            if ((j2 & j3) == 0) {
                                str6 = null;
                            } else {
                                if (cVar != null) {
                                    observableField2 = cVar.D;
                                } else {
                                    observableField2 = null;
                                }
                                R(8, observableField2);
                                if (observableField2 != null) {
                                    str6 = (String) observableField2.e();
                                } else {
                                    str6 = null;
                                }
                            }
                            if ((j2 & 3584) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f56999k;
                                } else {
                                    observableField = null;
                                }
                                R(9, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            str4 = str7;
                            bool2 = bool6;
                        } else {
                            bool = bool7;
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField4 = cVar.p;
                            } else {
                                observableField4 = null;
                            }
                            textColor2 = textColor4;
                            R(6, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.C;
                                } else {
                                    observableField3 = null;
                                }
                                R(7, observableField3);
                                if (observableField3 != null) {
                                    f2 = (Float) observableField3.e();
                                } else {
                                    f2 = null;
                                }
                                fD = androidx.databinding.z.D(f2);
                            }
                            if ((j2 & j3) == 0) {
                                str6 = null;
                            } else {
                                if (cVar != null) {
                                    observableField2 = cVar.D;
                                } else {
                                    observableField2 = null;
                                }
                                R(8, observableField2);
                                if (observableField2 != null) {
                                    str6 = (String) observableField2.e();
                                } else {
                                    str6 = null;
                                }
                            }
                            if ((j2 & 3584) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f56999k;
                                } else {
                                    observableField = null;
                                }
                                R(9, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            str4 = str7;
                            bool2 = bool6;
                        } else {
                            textColor2 = textColor4;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField3 = cVar.C;
                            } else {
                                observableField3 = null;
                            }
                            R(7, observableField3);
                            if (observableField3 != null) {
                                f2 = (Float) observableField3.e();
                            } else {
                                f2 = null;
                            }
                            fD = androidx.databinding.z.D(f2);
                        }
                        if ((j2 & j3) == 0) {
                            str6 = null;
                        } else {
                            if (cVar != null) {
                                observableField2 = cVar.D;
                            } else {
                                observableField2 = null;
                            }
                            R(8, observableField2);
                            if (observableField2 != null) {
                                str6 = (String) observableField2.e();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j2 & 3584) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f56999k;
                            } else {
                                observableField = null;
                            }
                            R(9, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        str4 = str7;
                        bool2 = bool6;
                    } else {
                        bool6 = bool5;
                    }
                    if ((j2 & j6) != 0) {
                        if (cVar != null) {
                            observableField5 = cVar.f57000l;
                        } else {
                            observableField5 = null;
                        }
                        bool = bool7;
                        R(5, observableField5);
                        if (observableField5 != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField4 = cVar.p;
                            } else {
                                observableField4 = null;
                            }
                            textColor2 = textColor4;
                            R(6, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.C;
                                } else {
                                    observableField3 = null;
                                }
                                R(7, observableField3);
                                if (observableField3 != null) {
                                    f2 = (Float) observableField3.e();
                                } else {
                                    f2 = null;
                                }
                                fD = androidx.databinding.z.D(f2);
                            }
                            if ((j2 & j3) == 0) {
                                str6 = null;
                            } else {
                                if (cVar != null) {
                                    observableField2 = cVar.D;
                                } else {
                                    observableField2 = null;
                                }
                                R(8, observableField2);
                                if (observableField2 != null) {
                                    str6 = (String) observableField2.e();
                                } else {
                                    str6 = null;
                                }
                            }
                            if ((j2 & 3584) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f56999k;
                                } else {
                                    observableField = null;
                                }
                                R(9, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            str4 = str7;
                            bool2 = bool6;
                        } else {
                            textColor2 = textColor4;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField3 = cVar.C;
                            } else {
                                observableField3 = null;
                            }
                            R(7, observableField3);
                            if (observableField3 != null) {
                                f2 = (Float) observableField3.e();
                            } else {
                                f2 = null;
                            }
                            fD = androidx.databinding.z.D(f2);
                        }
                        if ((j2 & j3) == 0) {
                            str6 = null;
                        } else {
                            if (cVar != null) {
                                observableField2 = cVar.D;
                            } else {
                                observableField2 = null;
                            }
                            R(8, observableField2);
                            if (observableField2 != null) {
                                str6 = (String) observableField2.e();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j2 & 3584) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f56999k;
                            } else {
                                observableField = null;
                            }
                            R(9, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        str4 = str7;
                        bool2 = bool6;
                    } else {
                        bool = bool7;
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableField4 = cVar.p;
                        } else {
                            observableField4 = null;
                        }
                        textColor2 = textColor4;
                        R(6, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField3 = cVar.C;
                            } else {
                                observableField3 = null;
                            }
                            R(7, observableField3);
                            if (observableField3 != null) {
                                f2 = (Float) observableField3.e();
                            } else {
                                f2 = null;
                            }
                            fD = androidx.databinding.z.D(f2);
                        }
                        if ((j2 & j3) == 0) {
                            str6 = null;
                        } else {
                            if (cVar != null) {
                                observableField2 = cVar.D;
                            } else {
                                observableField2 = null;
                            }
                            R(8, observableField2);
                            if (observableField2 != null) {
                                str6 = (String) observableField2.e();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j2 & 3584) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f56999k;
                            } else {
                                observableField = null;
                            }
                            R(9, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        str4 = str7;
                        bool2 = bool6;
                    } else {
                        textColor2 = textColor4;
                    }
                    if ((j2 & j4) == 0) {
                        if (cVar != null) {
                            observableField3 = cVar.C;
                        } else {
                            observableField3 = null;
                        }
                        R(7, observableField3);
                        if (observableField3 != null) {
                            f2 = (Float) observableField3.e();
                        } else {
                            f2 = null;
                        }
                        fD = androidx.databinding.z.D(f2);
                    }
                    if ((j2 & j3) == 0) {
                        str6 = null;
                    } else {
                        if (cVar != null) {
                            observableField2 = cVar.D;
                        } else {
                            observableField2 = null;
                        }
                        R(8, observableField2);
                        if (observableField2 != null) {
                            str6 = (String) observableField2.e();
                        } else {
                            str6 = null;
                        }
                    }
                    if ((j2 & 3584) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f56999k;
                        } else {
                            observableField = null;
                        }
                        R(9, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    str4 = str7;
                    bool2 = bool6;
                } else {
                    textColor = textColor3;
                }
                if ((j2 & 3088) != 0) {
                    if (cVar != null) {
                        observableField6 = cVar.B;
                    } else {
                        observableField6 = null;
                    }
                    bool6 = bool5;
                    R(4, observableField6);
                    if (observableField6 != null) {
                    }
                    if ((j2 & j6) != 0) {
                        if (cVar != null) {
                            observableField5 = cVar.f57000l;
                        } else {
                            observableField5 = null;
                        }
                        bool = bool7;
                        R(5, observableField5);
                        if (observableField5 != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField4 = cVar.p;
                            } else {
                                observableField4 = null;
                            }
                            textColor2 = textColor4;
                            R(6, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.C;
                                } else {
                                    observableField3 = null;
                                }
                                R(7, observableField3);
                                if (observableField3 != null) {
                                    f2 = (Float) observableField3.e();
                                } else {
                                    f2 = null;
                                }
                                fD = androidx.databinding.z.D(f2);
                            }
                            if ((j2 & j3) == 0) {
                                str6 = null;
                            } else {
                                if (cVar != null) {
                                    observableField2 = cVar.D;
                                } else {
                                    observableField2 = null;
                                }
                                R(8, observableField2);
                                if (observableField2 != null) {
                                    str6 = (String) observableField2.e();
                                } else {
                                    str6 = null;
                                }
                            }
                            if ((j2 & 3584) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f56999k;
                                } else {
                                    observableField = null;
                                }
                                R(9, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            str4 = str7;
                            bool2 = bool6;
                        } else {
                            textColor2 = textColor4;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField3 = cVar.C;
                            } else {
                                observableField3 = null;
                            }
                            R(7, observableField3);
                            if (observableField3 != null) {
                                f2 = (Float) observableField3.e();
                            } else {
                                f2 = null;
                            }
                            fD = androidx.databinding.z.D(f2);
                        }
                        if ((j2 & j3) == 0) {
                            str6 = null;
                        } else {
                            if (cVar != null) {
                                observableField2 = cVar.D;
                            } else {
                                observableField2 = null;
                            }
                            R(8, observableField2);
                            if (observableField2 != null) {
                                str6 = (String) observableField2.e();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j2 & 3584) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f56999k;
                            } else {
                                observableField = null;
                            }
                            R(9, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        str4 = str7;
                        bool2 = bool6;
                    } else {
                        bool = bool7;
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableField4 = cVar.p;
                        } else {
                            observableField4 = null;
                        }
                        textColor2 = textColor4;
                        R(6, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField3 = cVar.C;
                            } else {
                                observableField3 = null;
                            }
                            R(7, observableField3);
                            if (observableField3 != null) {
                                f2 = (Float) observableField3.e();
                            } else {
                                f2 = null;
                            }
                            fD = androidx.databinding.z.D(f2);
                        }
                        if ((j2 & j3) == 0) {
                            str6 = null;
                        } else {
                            if (cVar != null) {
                                observableField2 = cVar.D;
                            } else {
                                observableField2 = null;
                            }
                            R(8, observableField2);
                            if (observableField2 != null) {
                                str6 = (String) observableField2.e();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j2 & 3584) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f56999k;
                            } else {
                                observableField = null;
                            }
                            R(9, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        str4 = str7;
                        bool2 = bool6;
                    } else {
                        textColor2 = textColor4;
                    }
                    if ((j2 & j4) == 0) {
                        if (cVar != null) {
                            observableField3 = cVar.C;
                        } else {
                            observableField3 = null;
                        }
                        R(7, observableField3);
                        if (observableField3 != null) {
                            f2 = (Float) observableField3.e();
                        } else {
                            f2 = null;
                        }
                        fD = androidx.databinding.z.D(f2);
                    }
                    if ((j2 & j3) == 0) {
                        str6 = null;
                    } else {
                        if (cVar != null) {
                            observableField2 = cVar.D;
                        } else {
                            observableField2 = null;
                        }
                        R(8, observableField2);
                        if (observableField2 != null) {
                            str6 = (String) observableField2.e();
                        } else {
                            str6 = null;
                        }
                    }
                    if ((j2 & 3584) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f56999k;
                        } else {
                            observableField = null;
                        }
                        R(9, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    str4 = str7;
                    bool2 = bool6;
                } else {
                    bool6 = bool5;
                }
                if ((j2 & j6) != 0) {
                    if (cVar != null) {
                        observableField5 = cVar.f57000l;
                    } else {
                        observableField5 = null;
                    }
                    bool = bool7;
                    R(5, observableField5);
                    if (observableField5 != null) {
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableField4 = cVar.p;
                        } else {
                            observableField4 = null;
                        }
                        textColor2 = textColor4;
                        R(6, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField3 = cVar.C;
                            } else {
                                observableField3 = null;
                            }
                            R(7, observableField3);
                            if (observableField3 != null) {
                                f2 = (Float) observableField3.e();
                            } else {
                                f2 = null;
                            }
                            fD = androidx.databinding.z.D(f2);
                        }
                        if ((j2 & j3) == 0) {
                            str6 = null;
                        } else {
                            if (cVar != null) {
                                observableField2 = cVar.D;
                            } else {
                                observableField2 = null;
                            }
                            R(8, observableField2);
                            if (observableField2 != null) {
                                str6 = (String) observableField2.e();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j2 & 3584) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f56999k;
                            } else {
                                observableField = null;
                            }
                            R(9, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        str4 = str7;
                        bool2 = bool6;
                    } else {
                        textColor2 = textColor4;
                    }
                    if ((j2 & j4) == 0) {
                        if (cVar != null) {
                            observableField3 = cVar.C;
                        } else {
                            observableField3 = null;
                        }
                        R(7, observableField3);
                        if (observableField3 != null) {
                            f2 = (Float) observableField3.e();
                        } else {
                            f2 = null;
                        }
                        fD = androidx.databinding.z.D(f2);
                    }
                    if ((j2 & j3) == 0) {
                        str6 = null;
                    } else {
                        if (cVar != null) {
                            observableField2 = cVar.D;
                        } else {
                            observableField2 = null;
                        }
                        R(8, observableField2);
                        if (observableField2 != null) {
                            str6 = (String) observableField2.e();
                        } else {
                            str6 = null;
                        }
                    }
                    if ((j2 & 3584) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f56999k;
                        } else {
                            observableField = null;
                        }
                        R(9, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    str4 = str7;
                    bool2 = bool6;
                } else {
                    bool = bool7;
                }
                if ((j2 & j5) != 0) {
                    if (cVar != null) {
                        observableField4 = cVar.p;
                    } else {
                        observableField4 = null;
                    }
                    textColor2 = textColor4;
                    R(6, observableField4);
                    if (observableField4 != null) {
                    }
                    if ((j2 & j4) == 0) {
                        if (cVar != null) {
                            observableField3 = cVar.C;
                        } else {
                            observableField3 = null;
                        }
                        R(7, observableField3);
                        if (observableField3 != null) {
                            f2 = (Float) observableField3.e();
                        } else {
                            f2 = null;
                        }
                        fD = androidx.databinding.z.D(f2);
                    }
                    if ((j2 & j3) == 0) {
                        str6 = null;
                    } else {
                        if (cVar != null) {
                            observableField2 = cVar.D;
                        } else {
                            observableField2 = null;
                        }
                        R(8, observableField2);
                        if (observableField2 != null) {
                            str6 = (String) observableField2.e();
                        } else {
                            str6 = null;
                        }
                    }
                    if ((j2 & 3584) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f56999k;
                        } else {
                            observableField = null;
                        }
                        R(9, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    str4 = str7;
                    bool2 = bool6;
                } else {
                    textColor2 = textColor4;
                }
                if ((j2 & j4) == 0) {
                    if (cVar != null) {
                        observableField3 = cVar.C;
                    } else {
                        observableField3 = null;
                    }
                    R(7, observableField3);
                    if (observableField3 != null) {
                        f2 = (Float) observableField3.e();
                    } else {
                        f2 = null;
                    }
                    fD = androidx.databinding.z.D(f2);
                }
                if ((j2 & j3) == 0) {
                    str6 = null;
                } else {
                    if (cVar != null) {
                        observableField2 = cVar.D;
                    } else {
                        observableField2 = null;
                    }
                    R(8, observableField2);
                    if (observableField2 != null) {
                        str6 = (String) observableField2.e();
                    } else {
                        str6 = null;
                    }
                }
                if ((j2 & 3584) == 0) {
                    str5 = null;
                } else {
                    if (cVar != null) {
                        observableField = cVar.f56999k;
                    } else {
                        observableField = null;
                    }
                    R(9, observableField);
                    if (observableField != null) {
                        str5 = (String) observableField.e();
                    } else {
                        str5 = null;
                    }
                }
                str4 = str7;
                bool2 = bool6;
            } else {
                i2 = iIntValue8;
            }
            if ((j2 & 3074) != 0) {
                if (cVar != null) {
                    observableField9 = cVar.n;
                } else {
                    observableField9 = null;
                }
                textStyle2 = textStyle3;
                R(1, observableField9);
                if (observableField9 != null) {
                }
                if ((j2 & 3076) != 0) {
                    if (cVar != null) {
                        observableField8 = cVar.o;
                    } else {
                        observableField8 = null;
                    }
                    str3 = str8;
                    R(2, observableField8);
                    if (observableField8 != null) {
                    }
                    if ((j2 & 3080) != 0) {
                        if (cVar != null) {
                            observableField7 = cVar.A;
                        } else {
                            observableField7 = null;
                        }
                        textColor = textColor3;
                        R(3, observableField7);
                        if (observableField7 != null) {
                        }
                        if ((j2 & 3088) != 0) {
                            if (cVar != null) {
                                observableField6 = cVar.B;
                            } else {
                                observableField6 = null;
                            }
                            bool6 = bool5;
                            R(4, observableField6);
                            if (observableField6 != null) {
                            }
                            if ((j2 & j6) != 0) {
                                if (cVar != null) {
                                    observableField5 = cVar.f57000l;
                                } else {
                                    observableField5 = null;
                                }
                                bool = bool7;
                                R(5, observableField5);
                                if (observableField5 != null) {
                                }
                                if ((j2 & j5) != 0) {
                                    if (cVar != null) {
                                        observableField4 = cVar.p;
                                    } else {
                                        observableField4 = null;
                                    }
                                    textColor2 = textColor4;
                                    R(6, observableField4);
                                    if (observableField4 != null) {
                                    }
                                    if ((j2 & j4) == 0) {
                                        if (cVar != null) {
                                            observableField3 = cVar.C;
                                        } else {
                                            observableField3 = null;
                                        }
                                        R(7, observableField3);
                                        if (observableField3 != null) {
                                            f2 = (Float) observableField3.e();
                                        } else {
                                            f2 = null;
                                        }
                                        fD = androidx.databinding.z.D(f2);
                                    }
                                    if ((j2 & j3) == 0) {
                                        str6 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField2 = cVar.D;
                                        } else {
                                            observableField2 = null;
                                        }
                                        R(8, observableField2);
                                        if (observableField2 != null) {
                                            str6 = (String) observableField2.e();
                                        } else {
                                            str6 = null;
                                        }
                                    }
                                    if ((j2 & 3584) == 0) {
                                        str5 = null;
                                    } else {
                                        if (cVar != null) {
                                            observableField = cVar.f56999k;
                                        } else {
                                            observableField = null;
                                        }
                                        R(9, observableField);
                                        if (observableField != null) {
                                            str5 = (String) observableField.e();
                                        } else {
                                            str5 = null;
                                        }
                                    }
                                    str4 = str7;
                                    bool2 = bool6;
                                } else {
                                    textColor2 = textColor4;
                                }
                                if ((j2 & j4) == 0) {
                                    if (cVar != null) {
                                        observableField3 = cVar.C;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(7, observableField3);
                                    if (observableField3 != null) {
                                        f2 = (Float) observableField3.e();
                                    } else {
                                        f2 = null;
                                    }
                                    fD = androidx.databinding.z.D(f2);
                                }
                                if ((j2 & j3) == 0) {
                                    str6 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField2 = cVar.D;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(8, observableField2);
                                    if (observableField2 != null) {
                                        str6 = (String) observableField2.e();
                                    } else {
                                        str6 = null;
                                    }
                                }
                                if ((j2 & 3584) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f56999k;
                                    } else {
                                        observableField = null;
                                    }
                                    R(9, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                str4 = str7;
                                bool2 = bool6;
                            } else {
                                bool = bool7;
                            }
                            if ((j2 & j5) != 0) {
                                if (cVar != null) {
                                    observableField4 = cVar.p;
                                } else {
                                    observableField4 = null;
                                }
                                textColor2 = textColor4;
                                R(6, observableField4);
                                if (observableField4 != null) {
                                }
                                if ((j2 & j4) == 0) {
                                    if (cVar != null) {
                                        observableField3 = cVar.C;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(7, observableField3);
                                    if (observableField3 != null) {
                                        f2 = (Float) observableField3.e();
                                    } else {
                                        f2 = null;
                                    }
                                    fD = androidx.databinding.z.D(f2);
                                }
                                if ((j2 & j3) == 0) {
                                    str6 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField2 = cVar.D;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(8, observableField2);
                                    if (observableField2 != null) {
                                        str6 = (String) observableField2.e();
                                    } else {
                                        str6 = null;
                                    }
                                }
                                if ((j2 & 3584) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f56999k;
                                    } else {
                                        observableField = null;
                                    }
                                    R(9, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                str4 = str7;
                                bool2 = bool6;
                            } else {
                                textColor2 = textColor4;
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.C;
                                } else {
                                    observableField3 = null;
                                }
                                R(7, observableField3);
                                if (observableField3 != null) {
                                    f2 = (Float) observableField3.e();
                                } else {
                                    f2 = null;
                                }
                                fD = androidx.databinding.z.D(f2);
                            }
                            if ((j2 & j3) == 0) {
                                str6 = null;
                            } else {
                                if (cVar != null) {
                                    observableField2 = cVar.D;
                                } else {
                                    observableField2 = null;
                                }
                                R(8, observableField2);
                                if (observableField2 != null) {
                                    str6 = (String) observableField2.e();
                                } else {
                                    str6 = null;
                                }
                            }
                            if ((j2 & 3584) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f56999k;
                                } else {
                                    observableField = null;
                                }
                                R(9, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            str4 = str7;
                            bool2 = bool6;
                        } else {
                            bool6 = bool5;
                        }
                        if ((j2 & j6) != 0) {
                            if (cVar != null) {
                                observableField5 = cVar.f57000l;
                            } else {
                                observableField5 = null;
                            }
                            bool = bool7;
                            R(5, observableField5);
                            if (observableField5 != null) {
                            }
                            if ((j2 & j5) != 0) {
                                if (cVar != null) {
                                    observableField4 = cVar.p;
                                } else {
                                    observableField4 = null;
                                }
                                textColor2 = textColor4;
                                R(6, observableField4);
                                if (observableField4 != null) {
                                }
                                if ((j2 & j4) == 0) {
                                    if (cVar != null) {
                                        observableField3 = cVar.C;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(7, observableField3);
                                    if (observableField3 != null) {
                                        f2 = (Float) observableField3.e();
                                    } else {
                                        f2 = null;
                                    }
                                    fD = androidx.databinding.z.D(f2);
                                }
                                if ((j2 & j3) == 0) {
                                    str6 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField2 = cVar.D;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(8, observableField2);
                                    if (observableField2 != null) {
                                        str6 = (String) observableField2.e();
                                    } else {
                                        str6 = null;
                                    }
                                }
                                if ((j2 & 3584) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f56999k;
                                    } else {
                                        observableField = null;
                                    }
                                    R(9, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                str4 = str7;
                                bool2 = bool6;
                            } else {
                                textColor2 = textColor4;
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.C;
                                } else {
                                    observableField3 = null;
                                }
                                R(7, observableField3);
                                if (observableField3 != null) {
                                    f2 = (Float) observableField3.e();
                                } else {
                                    f2 = null;
                                }
                                fD = androidx.databinding.z.D(f2);
                            }
                            if ((j2 & j3) == 0) {
                                str6 = null;
                            } else {
                                if (cVar != null) {
                                    observableField2 = cVar.D;
                                } else {
                                    observableField2 = null;
                                }
                                R(8, observableField2);
                                if (observableField2 != null) {
                                    str6 = (String) observableField2.e();
                                } else {
                                    str6 = null;
                                }
                            }
                            if ((j2 & 3584) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f56999k;
                                } else {
                                    observableField = null;
                                }
                                R(9, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            str4 = str7;
                            bool2 = bool6;
                        } else {
                            bool = bool7;
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField4 = cVar.p;
                            } else {
                                observableField4 = null;
                            }
                            textColor2 = textColor4;
                            R(6, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.C;
                                } else {
                                    observableField3 = null;
                                }
                                R(7, observableField3);
                                if (observableField3 != null) {
                                    f2 = (Float) observableField3.e();
                                } else {
                                    f2 = null;
                                }
                                fD = androidx.databinding.z.D(f2);
                            }
                            if ((j2 & j3) == 0) {
                                str6 = null;
                            } else {
                                if (cVar != null) {
                                    observableField2 = cVar.D;
                                } else {
                                    observableField2 = null;
                                }
                                R(8, observableField2);
                                if (observableField2 != null) {
                                    str6 = (String) observableField2.e();
                                } else {
                                    str6 = null;
                                }
                            }
                            if ((j2 & 3584) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f56999k;
                                } else {
                                    observableField = null;
                                }
                                R(9, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            str4 = str7;
                            bool2 = bool6;
                        } else {
                            textColor2 = textColor4;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField3 = cVar.C;
                            } else {
                                observableField3 = null;
                            }
                            R(7, observableField3);
                            if (observableField3 != null) {
                                f2 = (Float) observableField3.e();
                            } else {
                                f2 = null;
                            }
                            fD = androidx.databinding.z.D(f2);
                        }
                        if ((j2 & j3) == 0) {
                            str6 = null;
                        } else {
                            if (cVar != null) {
                                observableField2 = cVar.D;
                            } else {
                                observableField2 = null;
                            }
                            R(8, observableField2);
                            if (observableField2 != null) {
                                str6 = (String) observableField2.e();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j2 & 3584) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f56999k;
                            } else {
                                observableField = null;
                            }
                            R(9, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        str4 = str7;
                        bool2 = bool6;
                    } else {
                        textColor = textColor3;
                    }
                    if ((j2 & 3088) != 0) {
                        if (cVar != null) {
                            observableField6 = cVar.B;
                        } else {
                            observableField6 = null;
                        }
                        bool6 = bool5;
                        R(4, observableField6);
                        if (observableField6 != null) {
                        }
                        if ((j2 & j6) != 0) {
                            if (cVar != null) {
                                observableField5 = cVar.f57000l;
                            } else {
                                observableField5 = null;
                            }
                            bool = bool7;
                            R(5, observableField5);
                            if (observableField5 != null) {
                            }
                            if ((j2 & j5) != 0) {
                                if (cVar != null) {
                                    observableField4 = cVar.p;
                                } else {
                                    observableField4 = null;
                                }
                                textColor2 = textColor4;
                                R(6, observableField4);
                                if (observableField4 != null) {
                                }
                                if ((j2 & j4) == 0) {
                                    if (cVar != null) {
                                        observableField3 = cVar.C;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(7, observableField3);
                                    if (observableField3 != null) {
                                        f2 = (Float) observableField3.e();
                                    } else {
                                        f2 = null;
                                    }
                                    fD = androidx.databinding.z.D(f2);
                                }
                                if ((j2 & j3) == 0) {
                                    str6 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField2 = cVar.D;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(8, observableField2);
                                    if (observableField2 != null) {
                                        str6 = (String) observableField2.e();
                                    } else {
                                        str6 = null;
                                    }
                                }
                                if ((j2 & 3584) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f56999k;
                                    } else {
                                        observableField = null;
                                    }
                                    R(9, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                str4 = str7;
                                bool2 = bool6;
                            } else {
                                textColor2 = textColor4;
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.C;
                                } else {
                                    observableField3 = null;
                                }
                                R(7, observableField3);
                                if (observableField3 != null) {
                                    f2 = (Float) observableField3.e();
                                } else {
                                    f2 = null;
                                }
                                fD = androidx.databinding.z.D(f2);
                            }
                            if ((j2 & j3) == 0) {
                                str6 = null;
                            } else {
                                if (cVar != null) {
                                    observableField2 = cVar.D;
                                } else {
                                    observableField2 = null;
                                }
                                R(8, observableField2);
                                if (observableField2 != null) {
                                    str6 = (String) observableField2.e();
                                } else {
                                    str6 = null;
                                }
                            }
                            if ((j2 & 3584) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f56999k;
                                } else {
                                    observableField = null;
                                }
                                R(9, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            str4 = str7;
                            bool2 = bool6;
                        } else {
                            bool = bool7;
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField4 = cVar.p;
                            } else {
                                observableField4 = null;
                            }
                            textColor2 = textColor4;
                            R(6, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.C;
                                } else {
                                    observableField3 = null;
                                }
                                R(7, observableField3);
                                if (observableField3 != null) {
                                    f2 = (Float) observableField3.e();
                                } else {
                                    f2 = null;
                                }
                                fD = androidx.databinding.z.D(f2);
                            }
                            if ((j2 & j3) == 0) {
                                str6 = null;
                            } else {
                                if (cVar != null) {
                                    observableField2 = cVar.D;
                                } else {
                                    observableField2 = null;
                                }
                                R(8, observableField2);
                                if (observableField2 != null) {
                                    str6 = (String) observableField2.e();
                                } else {
                                    str6 = null;
                                }
                            }
                            if ((j2 & 3584) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f56999k;
                                } else {
                                    observableField = null;
                                }
                                R(9, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            str4 = str7;
                            bool2 = bool6;
                        } else {
                            textColor2 = textColor4;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField3 = cVar.C;
                            } else {
                                observableField3 = null;
                            }
                            R(7, observableField3);
                            if (observableField3 != null) {
                                f2 = (Float) observableField3.e();
                            } else {
                                f2 = null;
                            }
                            fD = androidx.databinding.z.D(f2);
                        }
                        if ((j2 & j3) == 0) {
                            str6 = null;
                        } else {
                            if (cVar != null) {
                                observableField2 = cVar.D;
                            } else {
                                observableField2 = null;
                            }
                            R(8, observableField2);
                            if (observableField2 != null) {
                                str6 = (String) observableField2.e();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j2 & 3584) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f56999k;
                            } else {
                                observableField = null;
                            }
                            R(9, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        str4 = str7;
                        bool2 = bool6;
                    } else {
                        bool6 = bool5;
                    }
                    if ((j2 & j6) != 0) {
                        if (cVar != null) {
                            observableField5 = cVar.f57000l;
                        } else {
                            observableField5 = null;
                        }
                        bool = bool7;
                        R(5, observableField5);
                        if (observableField5 != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField4 = cVar.p;
                            } else {
                                observableField4 = null;
                            }
                            textColor2 = textColor4;
                            R(6, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.C;
                                } else {
                                    observableField3 = null;
                                }
                                R(7, observableField3);
                                if (observableField3 != null) {
                                    f2 = (Float) observableField3.e();
                                } else {
                                    f2 = null;
                                }
                                fD = androidx.databinding.z.D(f2);
                            }
                            if ((j2 & j3) == 0) {
                                str6 = null;
                            } else {
                                if (cVar != null) {
                                    observableField2 = cVar.D;
                                } else {
                                    observableField2 = null;
                                }
                                R(8, observableField2);
                                if (observableField2 != null) {
                                    str6 = (String) observableField2.e();
                                } else {
                                    str6 = null;
                                }
                            }
                            if ((j2 & 3584) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f56999k;
                                } else {
                                    observableField = null;
                                }
                                R(9, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            str4 = str7;
                            bool2 = bool6;
                        } else {
                            textColor2 = textColor4;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField3 = cVar.C;
                            } else {
                                observableField3 = null;
                            }
                            R(7, observableField3);
                            if (observableField3 != null) {
                                f2 = (Float) observableField3.e();
                            } else {
                                f2 = null;
                            }
                            fD = androidx.databinding.z.D(f2);
                        }
                        if ((j2 & j3) == 0) {
                            str6 = null;
                        } else {
                            if (cVar != null) {
                                observableField2 = cVar.D;
                            } else {
                                observableField2 = null;
                            }
                            R(8, observableField2);
                            if (observableField2 != null) {
                                str6 = (String) observableField2.e();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j2 & 3584) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f56999k;
                            } else {
                                observableField = null;
                            }
                            R(9, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        str4 = str7;
                        bool2 = bool6;
                    } else {
                        bool = bool7;
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableField4 = cVar.p;
                        } else {
                            observableField4 = null;
                        }
                        textColor2 = textColor4;
                        R(6, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField3 = cVar.C;
                            } else {
                                observableField3 = null;
                            }
                            R(7, observableField3);
                            if (observableField3 != null) {
                                f2 = (Float) observableField3.e();
                            } else {
                                f2 = null;
                            }
                            fD = androidx.databinding.z.D(f2);
                        }
                        if ((j2 & j3) == 0) {
                            str6 = null;
                        } else {
                            if (cVar != null) {
                                observableField2 = cVar.D;
                            } else {
                                observableField2 = null;
                            }
                            R(8, observableField2);
                            if (observableField2 != null) {
                                str6 = (String) observableField2.e();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j2 & 3584) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f56999k;
                            } else {
                                observableField = null;
                            }
                            R(9, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        str4 = str7;
                        bool2 = bool6;
                    } else {
                        textColor2 = textColor4;
                    }
                    if ((j2 & j4) == 0) {
                        if (cVar != null) {
                            observableField3 = cVar.C;
                        } else {
                            observableField3 = null;
                        }
                        R(7, observableField3);
                        if (observableField3 != null) {
                            f2 = (Float) observableField3.e();
                        } else {
                            f2 = null;
                        }
                        fD = androidx.databinding.z.D(f2);
                    }
                    if ((j2 & j3) == 0) {
                        str6 = null;
                    } else {
                        if (cVar != null) {
                            observableField2 = cVar.D;
                        } else {
                            observableField2 = null;
                        }
                        R(8, observableField2);
                        if (observableField2 != null) {
                            str6 = (String) observableField2.e();
                        } else {
                            str6 = null;
                        }
                    }
                    if ((j2 & 3584) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f56999k;
                        } else {
                            observableField = null;
                        }
                        R(9, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    str4 = str7;
                    bool2 = bool6;
                } else {
                    str3 = str8;
                }
                if ((j2 & 3080) != 0) {
                    if (cVar != null) {
                        observableField7 = cVar.A;
                    } else {
                        observableField7 = null;
                    }
                    textColor = textColor3;
                    R(3, observableField7);
                    if (observableField7 != null) {
                    }
                    if ((j2 & 3088) != 0) {
                        if (cVar != null) {
                            observableField6 = cVar.B;
                        } else {
                            observableField6 = null;
                        }
                        bool6 = bool5;
                        R(4, observableField6);
                        if (observableField6 != null) {
                        }
                        if ((j2 & j6) != 0) {
                            if (cVar != null) {
                                observableField5 = cVar.f57000l;
                            } else {
                                observableField5 = null;
                            }
                            bool = bool7;
                            R(5, observableField5);
                            if (observableField5 != null) {
                            }
                            if ((j2 & j5) != 0) {
                                if (cVar != null) {
                                    observableField4 = cVar.p;
                                } else {
                                    observableField4 = null;
                                }
                                textColor2 = textColor4;
                                R(6, observableField4);
                                if (observableField4 != null) {
                                }
                                if ((j2 & j4) == 0) {
                                    if (cVar != null) {
                                        observableField3 = cVar.C;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(7, observableField3);
                                    if (observableField3 != null) {
                                        f2 = (Float) observableField3.e();
                                    } else {
                                        f2 = null;
                                    }
                                    fD = androidx.databinding.z.D(f2);
                                }
                                if ((j2 & j3) == 0) {
                                    str6 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField2 = cVar.D;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(8, observableField2);
                                    if (observableField2 != null) {
                                        str6 = (String) observableField2.e();
                                    } else {
                                        str6 = null;
                                    }
                                }
                                if ((j2 & 3584) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f56999k;
                                    } else {
                                        observableField = null;
                                    }
                                    R(9, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                str4 = str7;
                                bool2 = bool6;
                            } else {
                                textColor2 = textColor4;
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.C;
                                } else {
                                    observableField3 = null;
                                }
                                R(7, observableField3);
                                if (observableField3 != null) {
                                    f2 = (Float) observableField3.e();
                                } else {
                                    f2 = null;
                                }
                                fD = androidx.databinding.z.D(f2);
                            }
                            if ((j2 & j3) == 0) {
                                str6 = null;
                            } else {
                                if (cVar != null) {
                                    observableField2 = cVar.D;
                                } else {
                                    observableField2 = null;
                                }
                                R(8, observableField2);
                                if (observableField2 != null) {
                                    str6 = (String) observableField2.e();
                                } else {
                                    str6 = null;
                                }
                            }
                            if ((j2 & 3584) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f56999k;
                                } else {
                                    observableField = null;
                                }
                                R(9, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            str4 = str7;
                            bool2 = bool6;
                        } else {
                            bool = bool7;
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField4 = cVar.p;
                            } else {
                                observableField4 = null;
                            }
                            textColor2 = textColor4;
                            R(6, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.C;
                                } else {
                                    observableField3 = null;
                                }
                                R(7, observableField3);
                                if (observableField3 != null) {
                                    f2 = (Float) observableField3.e();
                                } else {
                                    f2 = null;
                                }
                                fD = androidx.databinding.z.D(f2);
                            }
                            if ((j2 & j3) == 0) {
                                str6 = null;
                            } else {
                                if (cVar != null) {
                                    observableField2 = cVar.D;
                                } else {
                                    observableField2 = null;
                                }
                                R(8, observableField2);
                                if (observableField2 != null) {
                                    str6 = (String) observableField2.e();
                                } else {
                                    str6 = null;
                                }
                            }
                            if ((j2 & 3584) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f56999k;
                                } else {
                                    observableField = null;
                                }
                                R(9, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            str4 = str7;
                            bool2 = bool6;
                        } else {
                            textColor2 = textColor4;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField3 = cVar.C;
                            } else {
                                observableField3 = null;
                            }
                            R(7, observableField3);
                            if (observableField3 != null) {
                                f2 = (Float) observableField3.e();
                            } else {
                                f2 = null;
                            }
                            fD = androidx.databinding.z.D(f2);
                        }
                        if ((j2 & j3) == 0) {
                            str6 = null;
                        } else {
                            if (cVar != null) {
                                observableField2 = cVar.D;
                            } else {
                                observableField2 = null;
                            }
                            R(8, observableField2);
                            if (observableField2 != null) {
                                str6 = (String) observableField2.e();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j2 & 3584) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f56999k;
                            } else {
                                observableField = null;
                            }
                            R(9, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        str4 = str7;
                        bool2 = bool6;
                    } else {
                        bool6 = bool5;
                    }
                    if ((j2 & j6) != 0) {
                        if (cVar != null) {
                            observableField5 = cVar.f57000l;
                        } else {
                            observableField5 = null;
                        }
                        bool = bool7;
                        R(5, observableField5);
                        if (observableField5 != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField4 = cVar.p;
                            } else {
                                observableField4 = null;
                            }
                            textColor2 = textColor4;
                            R(6, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.C;
                                } else {
                                    observableField3 = null;
                                }
                                R(7, observableField3);
                                if (observableField3 != null) {
                                    f2 = (Float) observableField3.e();
                                } else {
                                    f2 = null;
                                }
                                fD = androidx.databinding.z.D(f2);
                            }
                            if ((j2 & j3) == 0) {
                                str6 = null;
                            } else {
                                if (cVar != null) {
                                    observableField2 = cVar.D;
                                } else {
                                    observableField2 = null;
                                }
                                R(8, observableField2);
                                if (observableField2 != null) {
                                    str6 = (String) observableField2.e();
                                } else {
                                    str6 = null;
                                }
                            }
                            if ((j2 & 3584) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f56999k;
                                } else {
                                    observableField = null;
                                }
                                R(9, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            str4 = str7;
                            bool2 = bool6;
                        } else {
                            textColor2 = textColor4;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField3 = cVar.C;
                            } else {
                                observableField3 = null;
                            }
                            R(7, observableField3);
                            if (observableField3 != null) {
                                f2 = (Float) observableField3.e();
                            } else {
                                f2 = null;
                            }
                            fD = androidx.databinding.z.D(f2);
                        }
                        if ((j2 & j3) == 0) {
                            str6 = null;
                        } else {
                            if (cVar != null) {
                                observableField2 = cVar.D;
                            } else {
                                observableField2 = null;
                            }
                            R(8, observableField2);
                            if (observableField2 != null) {
                                str6 = (String) observableField2.e();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j2 & 3584) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f56999k;
                            } else {
                                observableField = null;
                            }
                            R(9, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        str4 = str7;
                        bool2 = bool6;
                    } else {
                        bool = bool7;
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableField4 = cVar.p;
                        } else {
                            observableField4 = null;
                        }
                        textColor2 = textColor4;
                        R(6, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField3 = cVar.C;
                            } else {
                                observableField3 = null;
                            }
                            R(7, observableField3);
                            if (observableField3 != null) {
                                f2 = (Float) observableField3.e();
                            } else {
                                f2 = null;
                            }
                            fD = androidx.databinding.z.D(f2);
                        }
                        if ((j2 & j3) == 0) {
                            str6 = null;
                        } else {
                            if (cVar != null) {
                                observableField2 = cVar.D;
                            } else {
                                observableField2 = null;
                            }
                            R(8, observableField2);
                            if (observableField2 != null) {
                                str6 = (String) observableField2.e();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j2 & 3584) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f56999k;
                            } else {
                                observableField = null;
                            }
                            R(9, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        str4 = str7;
                        bool2 = bool6;
                    } else {
                        textColor2 = textColor4;
                    }
                    if ((j2 & j4) == 0) {
                        if (cVar != null) {
                            observableField3 = cVar.C;
                        } else {
                            observableField3 = null;
                        }
                        R(7, observableField3);
                        if (observableField3 != null) {
                            f2 = (Float) observableField3.e();
                        } else {
                            f2 = null;
                        }
                        fD = androidx.databinding.z.D(f2);
                    }
                    if ((j2 & j3) == 0) {
                        str6 = null;
                    } else {
                        if (cVar != null) {
                            observableField2 = cVar.D;
                        } else {
                            observableField2 = null;
                        }
                        R(8, observableField2);
                        if (observableField2 != null) {
                            str6 = (String) observableField2.e();
                        } else {
                            str6 = null;
                        }
                    }
                    if ((j2 & 3584) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f56999k;
                        } else {
                            observableField = null;
                        }
                        R(9, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    str4 = str7;
                    bool2 = bool6;
                } else {
                    textColor = textColor3;
                }
                if ((j2 & 3088) != 0) {
                    if (cVar != null) {
                        observableField6 = cVar.B;
                    } else {
                        observableField6 = null;
                    }
                    bool6 = bool5;
                    R(4, observableField6);
                    if (observableField6 != null) {
                    }
                    if ((j2 & j6) != 0) {
                        if (cVar != null) {
                            observableField5 = cVar.f57000l;
                        } else {
                            observableField5 = null;
                        }
                        bool = bool7;
                        R(5, observableField5);
                        if (observableField5 != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField4 = cVar.p;
                            } else {
                                observableField4 = null;
                            }
                            textColor2 = textColor4;
                            R(6, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.C;
                                } else {
                                    observableField3 = null;
                                }
                                R(7, observableField3);
                                if (observableField3 != null) {
                                    f2 = (Float) observableField3.e();
                                } else {
                                    f2 = null;
                                }
                                fD = androidx.databinding.z.D(f2);
                            }
                            if ((j2 & j3) == 0) {
                                str6 = null;
                            } else {
                                if (cVar != null) {
                                    observableField2 = cVar.D;
                                } else {
                                    observableField2 = null;
                                }
                                R(8, observableField2);
                                if (observableField2 != null) {
                                    str6 = (String) observableField2.e();
                                } else {
                                    str6 = null;
                                }
                            }
                            if ((j2 & 3584) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f56999k;
                                } else {
                                    observableField = null;
                                }
                                R(9, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            str4 = str7;
                            bool2 = bool6;
                        } else {
                            textColor2 = textColor4;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField3 = cVar.C;
                            } else {
                                observableField3 = null;
                            }
                            R(7, observableField3);
                            if (observableField3 != null) {
                                f2 = (Float) observableField3.e();
                            } else {
                                f2 = null;
                            }
                            fD = androidx.databinding.z.D(f2);
                        }
                        if ((j2 & j3) == 0) {
                            str6 = null;
                        } else {
                            if (cVar != null) {
                                observableField2 = cVar.D;
                            } else {
                                observableField2 = null;
                            }
                            R(8, observableField2);
                            if (observableField2 != null) {
                                str6 = (String) observableField2.e();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j2 & 3584) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f56999k;
                            } else {
                                observableField = null;
                            }
                            R(9, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        str4 = str7;
                        bool2 = bool6;
                    } else {
                        bool = bool7;
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableField4 = cVar.p;
                        } else {
                            observableField4 = null;
                        }
                        textColor2 = textColor4;
                        R(6, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField3 = cVar.C;
                            } else {
                                observableField3 = null;
                            }
                            R(7, observableField3);
                            if (observableField3 != null) {
                                f2 = (Float) observableField3.e();
                            } else {
                                f2 = null;
                            }
                            fD = androidx.databinding.z.D(f2);
                        }
                        if ((j2 & j3) == 0) {
                            str6 = null;
                        } else {
                            if (cVar != null) {
                                observableField2 = cVar.D;
                            } else {
                                observableField2 = null;
                            }
                            R(8, observableField2);
                            if (observableField2 != null) {
                                str6 = (String) observableField2.e();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j2 & 3584) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f56999k;
                            } else {
                                observableField = null;
                            }
                            R(9, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        str4 = str7;
                        bool2 = bool6;
                    } else {
                        textColor2 = textColor4;
                    }
                    if ((j2 & j4) == 0) {
                        if (cVar != null) {
                            observableField3 = cVar.C;
                        } else {
                            observableField3 = null;
                        }
                        R(7, observableField3);
                        if (observableField3 != null) {
                            f2 = (Float) observableField3.e();
                        } else {
                            f2 = null;
                        }
                        fD = androidx.databinding.z.D(f2);
                    }
                    if ((j2 & j3) == 0) {
                        str6 = null;
                    } else {
                        if (cVar != null) {
                            observableField2 = cVar.D;
                        } else {
                            observableField2 = null;
                        }
                        R(8, observableField2);
                        if (observableField2 != null) {
                            str6 = (String) observableField2.e();
                        } else {
                            str6 = null;
                        }
                    }
                    if ((j2 & 3584) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f56999k;
                        } else {
                            observableField = null;
                        }
                        R(9, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    str4 = str7;
                    bool2 = bool6;
                } else {
                    bool6 = bool5;
                }
                if ((j2 & j6) != 0) {
                    if (cVar != null) {
                        observableField5 = cVar.f57000l;
                    } else {
                        observableField5 = null;
                    }
                    bool = bool7;
                    R(5, observableField5);
                    if (observableField5 != null) {
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableField4 = cVar.p;
                        } else {
                            observableField4 = null;
                        }
                        textColor2 = textColor4;
                        R(6, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField3 = cVar.C;
                            } else {
                                observableField3 = null;
                            }
                            R(7, observableField3);
                            if (observableField3 != null) {
                                f2 = (Float) observableField3.e();
                            } else {
                                f2 = null;
                            }
                            fD = androidx.databinding.z.D(f2);
                        }
                        if ((j2 & j3) == 0) {
                            str6 = null;
                        } else {
                            if (cVar != null) {
                                observableField2 = cVar.D;
                            } else {
                                observableField2 = null;
                            }
                            R(8, observableField2);
                            if (observableField2 != null) {
                                str6 = (String) observableField2.e();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j2 & 3584) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f56999k;
                            } else {
                                observableField = null;
                            }
                            R(9, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        str4 = str7;
                        bool2 = bool6;
                    } else {
                        textColor2 = textColor4;
                    }
                    if ((j2 & j4) == 0) {
                        if (cVar != null) {
                            observableField3 = cVar.C;
                        } else {
                            observableField3 = null;
                        }
                        R(7, observableField3);
                        if (observableField3 != null) {
                            f2 = (Float) observableField3.e();
                        } else {
                            f2 = null;
                        }
                        fD = androidx.databinding.z.D(f2);
                    }
                    if ((j2 & j3) == 0) {
                        str6 = null;
                    } else {
                        if (cVar != null) {
                            observableField2 = cVar.D;
                        } else {
                            observableField2 = null;
                        }
                        R(8, observableField2);
                        if (observableField2 != null) {
                            str6 = (String) observableField2.e();
                        } else {
                            str6 = null;
                        }
                    }
                    if ((j2 & 3584) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f56999k;
                        } else {
                            observableField = null;
                        }
                        R(9, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    str4 = str7;
                    bool2 = bool6;
                } else {
                    bool = bool7;
                }
                if ((j2 & j5) != 0) {
                    if (cVar != null) {
                        observableField4 = cVar.p;
                    } else {
                        observableField4 = null;
                    }
                    textColor2 = textColor4;
                    R(6, observableField4);
                    if (observableField4 != null) {
                    }
                    if ((j2 & j4) == 0) {
                        if (cVar != null) {
                            observableField3 = cVar.C;
                        } else {
                            observableField3 = null;
                        }
                        R(7, observableField3);
                        if (observableField3 != null) {
                            f2 = (Float) observableField3.e();
                        } else {
                            f2 = null;
                        }
                        fD = androidx.databinding.z.D(f2);
                    }
                    if ((j2 & j3) == 0) {
                        str6 = null;
                    } else {
                        if (cVar != null) {
                            observableField2 = cVar.D;
                        } else {
                            observableField2 = null;
                        }
                        R(8, observableField2);
                        if (observableField2 != null) {
                            str6 = (String) observableField2.e();
                        } else {
                            str6 = null;
                        }
                    }
                    if ((j2 & 3584) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f56999k;
                        } else {
                            observableField = null;
                        }
                        R(9, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    str4 = str7;
                    bool2 = bool6;
                } else {
                    textColor2 = textColor4;
                }
                if ((j2 & j4) == 0) {
                    if (cVar != null) {
                        observableField3 = cVar.C;
                    } else {
                        observableField3 = null;
                    }
                    R(7, observableField3);
                    if (observableField3 != null) {
                        f2 = (Float) observableField3.e();
                    } else {
                        f2 = null;
                    }
                    fD = androidx.databinding.z.D(f2);
                }
                if ((j2 & j3) == 0) {
                    str6 = null;
                } else {
                    if (cVar != null) {
                        observableField2 = cVar.D;
                    } else {
                        observableField2 = null;
                    }
                    R(8, observableField2);
                    if (observableField2 != null) {
                        str6 = (String) observableField2.e();
                    } else {
                        str6 = null;
                    }
                }
                if ((j2 & 3584) == 0) {
                    str5 = null;
                } else {
                    if (cVar != null) {
                        observableField = cVar.f56999k;
                    } else {
                        observableField = null;
                    }
                    R(9, observableField);
                    if (observableField != null) {
                        str5 = (String) observableField.e();
                    } else {
                        str5 = null;
                    }
                }
                str4 = str7;
                bool2 = bool6;
            } else {
                textStyle2 = textStyle3;
            }
            if ((j2 & 3076) != 0) {
                if (cVar != null) {
                    observableField8 = cVar.o;
                } else {
                    observableField8 = null;
                }
                str3 = str8;
                R(2, observableField8);
                if (observableField8 != null) {
                }
                if ((j2 & 3080) != 0) {
                    if (cVar != null) {
                        observableField7 = cVar.A;
                    } else {
                        observableField7 = null;
                    }
                    textColor = textColor3;
                    R(3, observableField7);
                    if (observableField7 != null) {
                    }
                    if ((j2 & 3088) != 0) {
                        if (cVar != null) {
                            observableField6 = cVar.B;
                        } else {
                            observableField6 = null;
                        }
                        bool6 = bool5;
                        R(4, observableField6);
                        if (observableField6 != null) {
                        }
                        if ((j2 & j6) != 0) {
                            if (cVar != null) {
                                observableField5 = cVar.f57000l;
                            } else {
                                observableField5 = null;
                            }
                            bool = bool7;
                            R(5, observableField5);
                            if (observableField5 != null) {
                            }
                            if ((j2 & j5) != 0) {
                                if (cVar != null) {
                                    observableField4 = cVar.p;
                                } else {
                                    observableField4 = null;
                                }
                                textColor2 = textColor4;
                                R(6, observableField4);
                                if (observableField4 != null) {
                                }
                                if ((j2 & j4) == 0) {
                                    if (cVar != null) {
                                        observableField3 = cVar.C;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(7, observableField3);
                                    if (observableField3 != null) {
                                        f2 = (Float) observableField3.e();
                                    } else {
                                        f2 = null;
                                    }
                                    fD = androidx.databinding.z.D(f2);
                                }
                                if ((j2 & j3) == 0) {
                                    str6 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField2 = cVar.D;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(8, observableField2);
                                    if (observableField2 != null) {
                                        str6 = (String) observableField2.e();
                                    } else {
                                        str6 = null;
                                    }
                                }
                                if ((j2 & 3584) == 0) {
                                    str5 = null;
                                } else {
                                    if (cVar != null) {
                                        observableField = cVar.f56999k;
                                    } else {
                                        observableField = null;
                                    }
                                    R(9, observableField);
                                    if (observableField != null) {
                                        str5 = (String) observableField.e();
                                    } else {
                                        str5 = null;
                                    }
                                }
                                str4 = str7;
                                bool2 = bool6;
                            } else {
                                textColor2 = textColor4;
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.C;
                                } else {
                                    observableField3 = null;
                                }
                                R(7, observableField3);
                                if (observableField3 != null) {
                                    f2 = (Float) observableField3.e();
                                } else {
                                    f2 = null;
                                }
                                fD = androidx.databinding.z.D(f2);
                            }
                            if ((j2 & j3) == 0) {
                                str6 = null;
                            } else {
                                if (cVar != null) {
                                    observableField2 = cVar.D;
                                } else {
                                    observableField2 = null;
                                }
                                R(8, observableField2);
                                if (observableField2 != null) {
                                    str6 = (String) observableField2.e();
                                } else {
                                    str6 = null;
                                }
                            }
                            if ((j2 & 3584) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f56999k;
                                } else {
                                    observableField = null;
                                }
                                R(9, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            str4 = str7;
                            bool2 = bool6;
                        } else {
                            bool = bool7;
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField4 = cVar.p;
                            } else {
                                observableField4 = null;
                            }
                            textColor2 = textColor4;
                            R(6, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.C;
                                } else {
                                    observableField3 = null;
                                }
                                R(7, observableField3);
                                if (observableField3 != null) {
                                    f2 = (Float) observableField3.e();
                                } else {
                                    f2 = null;
                                }
                                fD = androidx.databinding.z.D(f2);
                            }
                            if ((j2 & j3) == 0) {
                                str6 = null;
                            } else {
                                if (cVar != null) {
                                    observableField2 = cVar.D;
                                } else {
                                    observableField2 = null;
                                }
                                R(8, observableField2);
                                if (observableField2 != null) {
                                    str6 = (String) observableField2.e();
                                } else {
                                    str6 = null;
                                }
                            }
                            if ((j2 & 3584) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f56999k;
                                } else {
                                    observableField = null;
                                }
                                R(9, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            str4 = str7;
                            bool2 = bool6;
                        } else {
                            textColor2 = textColor4;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField3 = cVar.C;
                            } else {
                                observableField3 = null;
                            }
                            R(7, observableField3);
                            if (observableField3 != null) {
                                f2 = (Float) observableField3.e();
                            } else {
                                f2 = null;
                            }
                            fD = androidx.databinding.z.D(f2);
                        }
                        if ((j2 & j3) == 0) {
                            str6 = null;
                        } else {
                            if (cVar != null) {
                                observableField2 = cVar.D;
                            } else {
                                observableField2 = null;
                            }
                            R(8, observableField2);
                            if (observableField2 != null) {
                                str6 = (String) observableField2.e();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j2 & 3584) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f56999k;
                            } else {
                                observableField = null;
                            }
                            R(9, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        str4 = str7;
                        bool2 = bool6;
                    } else {
                        bool6 = bool5;
                    }
                    if ((j2 & j6) != 0) {
                        if (cVar != null) {
                            observableField5 = cVar.f57000l;
                        } else {
                            observableField5 = null;
                        }
                        bool = bool7;
                        R(5, observableField5);
                        if (observableField5 != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField4 = cVar.p;
                            } else {
                                observableField4 = null;
                            }
                            textColor2 = textColor4;
                            R(6, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.C;
                                } else {
                                    observableField3 = null;
                                }
                                R(7, observableField3);
                                if (observableField3 != null) {
                                    f2 = (Float) observableField3.e();
                                } else {
                                    f2 = null;
                                }
                                fD = androidx.databinding.z.D(f2);
                            }
                            if ((j2 & j3) == 0) {
                                str6 = null;
                            } else {
                                if (cVar != null) {
                                    observableField2 = cVar.D;
                                } else {
                                    observableField2 = null;
                                }
                                R(8, observableField2);
                                if (observableField2 != null) {
                                    str6 = (String) observableField2.e();
                                } else {
                                    str6 = null;
                                }
                            }
                            if ((j2 & 3584) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f56999k;
                                } else {
                                    observableField = null;
                                }
                                R(9, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            str4 = str7;
                            bool2 = bool6;
                        } else {
                            textColor2 = textColor4;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField3 = cVar.C;
                            } else {
                                observableField3 = null;
                            }
                            R(7, observableField3);
                            if (observableField3 != null) {
                                f2 = (Float) observableField3.e();
                            } else {
                                f2 = null;
                            }
                            fD = androidx.databinding.z.D(f2);
                        }
                        if ((j2 & j3) == 0) {
                            str6 = null;
                        } else {
                            if (cVar != null) {
                                observableField2 = cVar.D;
                            } else {
                                observableField2 = null;
                            }
                            R(8, observableField2);
                            if (observableField2 != null) {
                                str6 = (String) observableField2.e();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j2 & 3584) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f56999k;
                            } else {
                                observableField = null;
                            }
                            R(9, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        str4 = str7;
                        bool2 = bool6;
                    } else {
                        bool = bool7;
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableField4 = cVar.p;
                        } else {
                            observableField4 = null;
                        }
                        textColor2 = textColor4;
                        R(6, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField3 = cVar.C;
                            } else {
                                observableField3 = null;
                            }
                            R(7, observableField3);
                            if (observableField3 != null) {
                                f2 = (Float) observableField3.e();
                            } else {
                                f2 = null;
                            }
                            fD = androidx.databinding.z.D(f2);
                        }
                        if ((j2 & j3) == 0) {
                            str6 = null;
                        } else {
                            if (cVar != null) {
                                observableField2 = cVar.D;
                            } else {
                                observableField2 = null;
                            }
                            R(8, observableField2);
                            if (observableField2 != null) {
                                str6 = (String) observableField2.e();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j2 & 3584) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f56999k;
                            } else {
                                observableField = null;
                            }
                            R(9, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        str4 = str7;
                        bool2 = bool6;
                    } else {
                        textColor2 = textColor4;
                    }
                    if ((j2 & j4) == 0) {
                        if (cVar != null) {
                            observableField3 = cVar.C;
                        } else {
                            observableField3 = null;
                        }
                        R(7, observableField3);
                        if (observableField3 != null) {
                            f2 = (Float) observableField3.e();
                        } else {
                            f2 = null;
                        }
                        fD = androidx.databinding.z.D(f2);
                    }
                    if ((j2 & j3) == 0) {
                        str6 = null;
                    } else {
                        if (cVar != null) {
                            observableField2 = cVar.D;
                        } else {
                            observableField2 = null;
                        }
                        R(8, observableField2);
                        if (observableField2 != null) {
                            str6 = (String) observableField2.e();
                        } else {
                            str6 = null;
                        }
                    }
                    if ((j2 & 3584) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f56999k;
                        } else {
                            observableField = null;
                        }
                        R(9, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    str4 = str7;
                    bool2 = bool6;
                } else {
                    textColor = textColor3;
                }
                if ((j2 & 3088) != 0) {
                    if (cVar != null) {
                        observableField6 = cVar.B;
                    } else {
                        observableField6 = null;
                    }
                    bool6 = bool5;
                    R(4, observableField6);
                    if (observableField6 != null) {
                    }
                    if ((j2 & j6) != 0) {
                        if (cVar != null) {
                            observableField5 = cVar.f57000l;
                        } else {
                            observableField5 = null;
                        }
                        bool = bool7;
                        R(5, observableField5);
                        if (observableField5 != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField4 = cVar.p;
                            } else {
                                observableField4 = null;
                            }
                            textColor2 = textColor4;
                            R(6, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.C;
                                } else {
                                    observableField3 = null;
                                }
                                R(7, observableField3);
                                if (observableField3 != null) {
                                    f2 = (Float) observableField3.e();
                                } else {
                                    f2 = null;
                                }
                                fD = androidx.databinding.z.D(f2);
                            }
                            if ((j2 & j3) == 0) {
                                str6 = null;
                            } else {
                                if (cVar != null) {
                                    observableField2 = cVar.D;
                                } else {
                                    observableField2 = null;
                                }
                                R(8, observableField2);
                                if (observableField2 != null) {
                                    str6 = (String) observableField2.e();
                                } else {
                                    str6 = null;
                                }
                            }
                            if ((j2 & 3584) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f56999k;
                                } else {
                                    observableField = null;
                                }
                                R(9, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            str4 = str7;
                            bool2 = bool6;
                        } else {
                            textColor2 = textColor4;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField3 = cVar.C;
                            } else {
                                observableField3 = null;
                            }
                            R(7, observableField3);
                            if (observableField3 != null) {
                                f2 = (Float) observableField3.e();
                            } else {
                                f2 = null;
                            }
                            fD = androidx.databinding.z.D(f2);
                        }
                        if ((j2 & j3) == 0) {
                            str6 = null;
                        } else {
                            if (cVar != null) {
                                observableField2 = cVar.D;
                            } else {
                                observableField2 = null;
                            }
                            R(8, observableField2);
                            if (observableField2 != null) {
                                str6 = (String) observableField2.e();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j2 & 3584) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f56999k;
                            } else {
                                observableField = null;
                            }
                            R(9, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        str4 = str7;
                        bool2 = bool6;
                    } else {
                        bool = bool7;
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableField4 = cVar.p;
                        } else {
                            observableField4 = null;
                        }
                        textColor2 = textColor4;
                        R(6, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField3 = cVar.C;
                            } else {
                                observableField3 = null;
                            }
                            R(7, observableField3);
                            if (observableField3 != null) {
                                f2 = (Float) observableField3.e();
                            } else {
                                f2 = null;
                            }
                            fD = androidx.databinding.z.D(f2);
                        }
                        if ((j2 & j3) == 0) {
                            str6 = null;
                        } else {
                            if (cVar != null) {
                                observableField2 = cVar.D;
                            } else {
                                observableField2 = null;
                            }
                            R(8, observableField2);
                            if (observableField2 != null) {
                                str6 = (String) observableField2.e();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j2 & 3584) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f56999k;
                            } else {
                                observableField = null;
                            }
                            R(9, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        str4 = str7;
                        bool2 = bool6;
                    } else {
                        textColor2 = textColor4;
                    }
                    if ((j2 & j4) == 0) {
                        if (cVar != null) {
                            observableField3 = cVar.C;
                        } else {
                            observableField3 = null;
                        }
                        R(7, observableField3);
                        if (observableField3 != null) {
                            f2 = (Float) observableField3.e();
                        } else {
                            f2 = null;
                        }
                        fD = androidx.databinding.z.D(f2);
                    }
                    if ((j2 & j3) == 0) {
                        str6 = null;
                    } else {
                        if (cVar != null) {
                            observableField2 = cVar.D;
                        } else {
                            observableField2 = null;
                        }
                        R(8, observableField2);
                        if (observableField2 != null) {
                            str6 = (String) observableField2.e();
                        } else {
                            str6 = null;
                        }
                    }
                    if ((j2 & 3584) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f56999k;
                        } else {
                            observableField = null;
                        }
                        R(9, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    str4 = str7;
                    bool2 = bool6;
                } else {
                    bool6 = bool5;
                }
                if ((j2 & j6) != 0) {
                    if (cVar != null) {
                        observableField5 = cVar.f57000l;
                    } else {
                        observableField5 = null;
                    }
                    bool = bool7;
                    R(5, observableField5);
                    if (observableField5 != null) {
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableField4 = cVar.p;
                        } else {
                            observableField4 = null;
                        }
                        textColor2 = textColor4;
                        R(6, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField3 = cVar.C;
                            } else {
                                observableField3 = null;
                            }
                            R(7, observableField3);
                            if (observableField3 != null) {
                                f2 = (Float) observableField3.e();
                            } else {
                                f2 = null;
                            }
                            fD = androidx.databinding.z.D(f2);
                        }
                        if ((j2 & j3) == 0) {
                            str6 = null;
                        } else {
                            if (cVar != null) {
                                observableField2 = cVar.D;
                            } else {
                                observableField2 = null;
                            }
                            R(8, observableField2);
                            if (observableField2 != null) {
                                str6 = (String) observableField2.e();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j2 & 3584) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f56999k;
                            } else {
                                observableField = null;
                            }
                            R(9, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        str4 = str7;
                        bool2 = bool6;
                    } else {
                        textColor2 = textColor4;
                    }
                    if ((j2 & j4) == 0) {
                        if (cVar != null) {
                            observableField3 = cVar.C;
                        } else {
                            observableField3 = null;
                        }
                        R(7, observableField3);
                        if (observableField3 != null) {
                            f2 = (Float) observableField3.e();
                        } else {
                            f2 = null;
                        }
                        fD = androidx.databinding.z.D(f2);
                    }
                    if ((j2 & j3) == 0) {
                        str6 = null;
                    } else {
                        if (cVar != null) {
                            observableField2 = cVar.D;
                        } else {
                            observableField2 = null;
                        }
                        R(8, observableField2);
                        if (observableField2 != null) {
                            str6 = (String) observableField2.e();
                        } else {
                            str6 = null;
                        }
                    }
                    if ((j2 & 3584) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f56999k;
                        } else {
                            observableField = null;
                        }
                        R(9, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    str4 = str7;
                    bool2 = bool6;
                } else {
                    bool = bool7;
                }
                if ((j2 & j5) != 0) {
                    if (cVar != null) {
                        observableField4 = cVar.p;
                    } else {
                        observableField4 = null;
                    }
                    textColor2 = textColor4;
                    R(6, observableField4);
                    if (observableField4 != null) {
                    }
                    if ((j2 & j4) == 0) {
                        if (cVar != null) {
                            observableField3 = cVar.C;
                        } else {
                            observableField3 = null;
                        }
                        R(7, observableField3);
                        if (observableField3 != null) {
                            f2 = (Float) observableField3.e();
                        } else {
                            f2 = null;
                        }
                        fD = androidx.databinding.z.D(f2);
                    }
                    if ((j2 & j3) == 0) {
                        str6 = null;
                    } else {
                        if (cVar != null) {
                            observableField2 = cVar.D;
                        } else {
                            observableField2 = null;
                        }
                        R(8, observableField2);
                        if (observableField2 != null) {
                            str6 = (String) observableField2.e();
                        } else {
                            str6 = null;
                        }
                    }
                    if ((j2 & 3584) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f56999k;
                        } else {
                            observableField = null;
                        }
                        R(9, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    str4 = str7;
                    bool2 = bool6;
                } else {
                    textColor2 = textColor4;
                }
                if ((j2 & j4) == 0) {
                    if (cVar != null) {
                        observableField3 = cVar.C;
                    } else {
                        observableField3 = null;
                    }
                    R(7, observableField3);
                    if (observableField3 != null) {
                        f2 = (Float) observableField3.e();
                    } else {
                        f2 = null;
                    }
                    fD = androidx.databinding.z.D(f2);
                }
                if ((j2 & j3) == 0) {
                    str6 = null;
                } else {
                    if (cVar != null) {
                        observableField2 = cVar.D;
                    } else {
                        observableField2 = null;
                    }
                    R(8, observableField2);
                    if (observableField2 != null) {
                        str6 = (String) observableField2.e();
                    } else {
                        str6 = null;
                    }
                }
                if ((j2 & 3584) == 0) {
                    str5 = null;
                } else {
                    if (cVar != null) {
                        observableField = cVar.f56999k;
                    } else {
                        observableField = null;
                    }
                    R(9, observableField);
                    if (observableField != null) {
                        str5 = (String) observableField.e();
                    } else {
                        str5 = null;
                    }
                }
                str4 = str7;
                bool2 = bool6;
            } else {
                str3 = str8;
            }
            if ((j2 & 3080) != 0) {
                if (cVar != null) {
                    observableField7 = cVar.A;
                } else {
                    observableField7 = null;
                }
                textColor = textColor3;
                R(3, observableField7);
                if (observableField7 != null) {
                }
                if ((j2 & 3088) != 0) {
                    if (cVar != null) {
                        observableField6 = cVar.B;
                    } else {
                        observableField6 = null;
                    }
                    bool6 = bool5;
                    R(4, observableField6);
                    if (observableField6 != null) {
                    }
                    if ((j2 & j6) != 0) {
                        if (cVar != null) {
                            observableField5 = cVar.f57000l;
                        } else {
                            observableField5 = null;
                        }
                        bool = bool7;
                        R(5, observableField5);
                        if (observableField5 != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (cVar != null) {
                                observableField4 = cVar.p;
                            } else {
                                observableField4 = null;
                            }
                            textColor2 = textColor4;
                            R(6, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j2 & j4) == 0) {
                                if (cVar != null) {
                                    observableField3 = cVar.C;
                                } else {
                                    observableField3 = null;
                                }
                                R(7, observableField3);
                                if (observableField3 != null) {
                                    f2 = (Float) observableField3.e();
                                } else {
                                    f2 = null;
                                }
                                fD = androidx.databinding.z.D(f2);
                            }
                            if ((j2 & j3) == 0) {
                                str6 = null;
                            } else {
                                if (cVar != null) {
                                    observableField2 = cVar.D;
                                } else {
                                    observableField2 = null;
                                }
                                R(8, observableField2);
                                if (observableField2 != null) {
                                    str6 = (String) observableField2.e();
                                } else {
                                    str6 = null;
                                }
                            }
                            if ((j2 & 3584) == 0) {
                                str5 = null;
                            } else {
                                if (cVar != null) {
                                    observableField = cVar.f56999k;
                                } else {
                                    observableField = null;
                                }
                                R(9, observableField);
                                if (observableField != null) {
                                    str5 = (String) observableField.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            str4 = str7;
                            bool2 = bool6;
                        } else {
                            textColor2 = textColor4;
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField3 = cVar.C;
                            } else {
                                observableField3 = null;
                            }
                            R(7, observableField3);
                            if (observableField3 != null) {
                                f2 = (Float) observableField3.e();
                            } else {
                                f2 = null;
                            }
                            fD = androidx.databinding.z.D(f2);
                        }
                        if ((j2 & j3) == 0) {
                            str6 = null;
                        } else {
                            if (cVar != null) {
                                observableField2 = cVar.D;
                            } else {
                                observableField2 = null;
                            }
                            R(8, observableField2);
                            if (observableField2 != null) {
                                str6 = (String) observableField2.e();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j2 & 3584) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f56999k;
                            } else {
                                observableField = null;
                            }
                            R(9, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        str4 = str7;
                        bool2 = bool6;
                    } else {
                        bool = bool7;
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableField4 = cVar.p;
                        } else {
                            observableField4 = null;
                        }
                        textColor2 = textColor4;
                        R(6, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField3 = cVar.C;
                            } else {
                                observableField3 = null;
                            }
                            R(7, observableField3);
                            if (observableField3 != null) {
                                f2 = (Float) observableField3.e();
                            } else {
                                f2 = null;
                            }
                            fD = androidx.databinding.z.D(f2);
                        }
                        if ((j2 & j3) == 0) {
                            str6 = null;
                        } else {
                            if (cVar != null) {
                                observableField2 = cVar.D;
                            } else {
                                observableField2 = null;
                            }
                            R(8, observableField2);
                            if (observableField2 != null) {
                                str6 = (String) observableField2.e();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j2 & 3584) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f56999k;
                            } else {
                                observableField = null;
                            }
                            R(9, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        str4 = str7;
                        bool2 = bool6;
                    } else {
                        textColor2 = textColor4;
                    }
                    if ((j2 & j4) == 0) {
                        if (cVar != null) {
                            observableField3 = cVar.C;
                        } else {
                            observableField3 = null;
                        }
                        R(7, observableField3);
                        if (observableField3 != null) {
                            f2 = (Float) observableField3.e();
                        } else {
                            f2 = null;
                        }
                        fD = androidx.databinding.z.D(f2);
                    }
                    if ((j2 & j3) == 0) {
                        str6 = null;
                    } else {
                        if (cVar != null) {
                            observableField2 = cVar.D;
                        } else {
                            observableField2 = null;
                        }
                        R(8, observableField2);
                        if (observableField2 != null) {
                            str6 = (String) observableField2.e();
                        } else {
                            str6 = null;
                        }
                    }
                    if ((j2 & 3584) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f56999k;
                        } else {
                            observableField = null;
                        }
                        R(9, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    str4 = str7;
                    bool2 = bool6;
                } else {
                    bool6 = bool5;
                }
                if ((j2 & j6) != 0) {
                    if (cVar != null) {
                        observableField5 = cVar.f57000l;
                    } else {
                        observableField5 = null;
                    }
                    bool = bool7;
                    R(5, observableField5);
                    if (observableField5 != null) {
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableField4 = cVar.p;
                        } else {
                            observableField4 = null;
                        }
                        textColor2 = textColor4;
                        R(6, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField3 = cVar.C;
                            } else {
                                observableField3 = null;
                            }
                            R(7, observableField3);
                            if (observableField3 != null) {
                                f2 = (Float) observableField3.e();
                            } else {
                                f2 = null;
                            }
                            fD = androidx.databinding.z.D(f2);
                        }
                        if ((j2 & j3) == 0) {
                            str6 = null;
                        } else {
                            if (cVar != null) {
                                observableField2 = cVar.D;
                            } else {
                                observableField2 = null;
                            }
                            R(8, observableField2);
                            if (observableField2 != null) {
                                str6 = (String) observableField2.e();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j2 & 3584) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f56999k;
                            } else {
                                observableField = null;
                            }
                            R(9, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        str4 = str7;
                        bool2 = bool6;
                    } else {
                        textColor2 = textColor4;
                    }
                    if ((j2 & j4) == 0) {
                        if (cVar != null) {
                            observableField3 = cVar.C;
                        } else {
                            observableField3 = null;
                        }
                        R(7, observableField3);
                        if (observableField3 != null) {
                            f2 = (Float) observableField3.e();
                        } else {
                            f2 = null;
                        }
                        fD = androidx.databinding.z.D(f2);
                    }
                    if ((j2 & j3) == 0) {
                        str6 = null;
                    } else {
                        if (cVar != null) {
                            observableField2 = cVar.D;
                        } else {
                            observableField2 = null;
                        }
                        R(8, observableField2);
                        if (observableField2 != null) {
                            str6 = (String) observableField2.e();
                        } else {
                            str6 = null;
                        }
                    }
                    if ((j2 & 3584) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f56999k;
                        } else {
                            observableField = null;
                        }
                        R(9, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    str4 = str7;
                    bool2 = bool6;
                } else {
                    bool = bool7;
                }
                if ((j2 & j5) != 0) {
                    if (cVar != null) {
                        observableField4 = cVar.p;
                    } else {
                        observableField4 = null;
                    }
                    textColor2 = textColor4;
                    R(6, observableField4);
                    if (observableField4 != null) {
                    }
                    if ((j2 & j4) == 0) {
                        if (cVar != null) {
                            observableField3 = cVar.C;
                        } else {
                            observableField3 = null;
                        }
                        R(7, observableField3);
                        if (observableField3 != null) {
                            f2 = (Float) observableField3.e();
                        } else {
                            f2 = null;
                        }
                        fD = androidx.databinding.z.D(f2);
                    }
                    if ((j2 & j3) == 0) {
                        str6 = null;
                    } else {
                        if (cVar != null) {
                            observableField2 = cVar.D;
                        } else {
                            observableField2 = null;
                        }
                        R(8, observableField2);
                        if (observableField2 != null) {
                            str6 = (String) observableField2.e();
                        } else {
                            str6 = null;
                        }
                    }
                    if ((j2 & 3584) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f56999k;
                        } else {
                            observableField = null;
                        }
                        R(9, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    str4 = str7;
                    bool2 = bool6;
                } else {
                    textColor2 = textColor4;
                }
                if ((j2 & j4) == 0) {
                    if (cVar != null) {
                        observableField3 = cVar.C;
                    } else {
                        observableField3 = null;
                    }
                    R(7, observableField3);
                    if (observableField3 != null) {
                        f2 = (Float) observableField3.e();
                    } else {
                        f2 = null;
                    }
                    fD = androidx.databinding.z.D(f2);
                }
                if ((j2 & j3) == 0) {
                    str6 = null;
                } else {
                    if (cVar != null) {
                        observableField2 = cVar.D;
                    } else {
                        observableField2 = null;
                    }
                    R(8, observableField2);
                    if (observableField2 != null) {
                        str6 = (String) observableField2.e();
                    } else {
                        str6 = null;
                    }
                }
                if ((j2 & 3584) == 0) {
                    str5 = null;
                } else {
                    if (cVar != null) {
                        observableField = cVar.f56999k;
                    } else {
                        observableField = null;
                    }
                    R(9, observableField);
                    if (observableField != null) {
                        str5 = (String) observableField.e();
                    } else {
                        str5 = null;
                    }
                }
                str4 = str7;
                bool2 = bool6;
            } else {
                textColor = textColor3;
            }
            if ((j2 & 3088) != 0) {
                if (cVar != null) {
                    observableField6 = cVar.B;
                } else {
                    observableField6 = null;
                }
                bool6 = bool5;
                R(4, observableField6);
                if (observableField6 != null) {
                }
                if ((j2 & j6) != 0) {
                    if (cVar != null) {
                        observableField5 = cVar.f57000l;
                    } else {
                        observableField5 = null;
                    }
                    bool = bool7;
                    R(5, observableField5);
                    if (observableField5 != null) {
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableField4 = cVar.p;
                        } else {
                            observableField4 = null;
                        }
                        textColor2 = textColor4;
                        R(6, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j2 & j4) == 0) {
                            if (cVar != null) {
                                observableField3 = cVar.C;
                            } else {
                                observableField3 = null;
                            }
                            R(7, observableField3);
                            if (observableField3 != null) {
                                f2 = (Float) observableField3.e();
                            } else {
                                f2 = null;
                            }
                            fD = androidx.databinding.z.D(f2);
                        }
                        if ((j2 & j3) == 0) {
                            str6 = null;
                        } else {
                            if (cVar != null) {
                                observableField2 = cVar.D;
                            } else {
                                observableField2 = null;
                            }
                            R(8, observableField2);
                            if (observableField2 != null) {
                                str6 = (String) observableField2.e();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j2 & 3584) == 0) {
                            str5 = null;
                        } else {
                            if (cVar != null) {
                                observableField = cVar.f56999k;
                            } else {
                                observableField = null;
                            }
                            R(9, observableField);
                            if (observableField != null) {
                                str5 = (String) observableField.e();
                            } else {
                                str5 = null;
                            }
                        }
                        str4 = str7;
                        bool2 = bool6;
                    } else {
                        textColor2 = textColor4;
                    }
                    if ((j2 & j4) == 0) {
                        if (cVar != null) {
                            observableField3 = cVar.C;
                        } else {
                            observableField3 = null;
                        }
                        R(7, observableField3);
                        if (observableField3 != null) {
                            f2 = (Float) observableField3.e();
                        } else {
                            f2 = null;
                        }
                        fD = androidx.databinding.z.D(f2);
                    }
                    if ((j2 & j3) == 0) {
                        str6 = null;
                    } else {
                        if (cVar != null) {
                            observableField2 = cVar.D;
                        } else {
                            observableField2 = null;
                        }
                        R(8, observableField2);
                        if (observableField2 != null) {
                            str6 = (String) observableField2.e();
                        } else {
                            str6 = null;
                        }
                    }
                    if ((j2 & 3584) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f56999k;
                        } else {
                            observableField = null;
                        }
                        R(9, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    str4 = str7;
                    bool2 = bool6;
                } else {
                    bool = bool7;
                }
                if ((j2 & j5) != 0) {
                    if (cVar != null) {
                        observableField4 = cVar.p;
                    } else {
                        observableField4 = null;
                    }
                    textColor2 = textColor4;
                    R(6, observableField4);
                    if (observableField4 != null) {
                    }
                    if ((j2 & j4) == 0) {
                        if (cVar != null) {
                            observableField3 = cVar.C;
                        } else {
                            observableField3 = null;
                        }
                        R(7, observableField3);
                        if (observableField3 != null) {
                            f2 = (Float) observableField3.e();
                        } else {
                            f2 = null;
                        }
                        fD = androidx.databinding.z.D(f2);
                    }
                    if ((j2 & j3) == 0) {
                        str6 = null;
                    } else {
                        if (cVar != null) {
                            observableField2 = cVar.D;
                        } else {
                            observableField2 = null;
                        }
                        R(8, observableField2);
                        if (observableField2 != null) {
                            str6 = (String) observableField2.e();
                        } else {
                            str6 = null;
                        }
                    }
                    if ((j2 & 3584) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f56999k;
                        } else {
                            observableField = null;
                        }
                        R(9, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    str4 = str7;
                    bool2 = bool6;
                } else {
                    textColor2 = textColor4;
                }
                if ((j2 & j4) == 0) {
                    if (cVar != null) {
                        observableField3 = cVar.C;
                    } else {
                        observableField3 = null;
                    }
                    R(7, observableField3);
                    if (observableField3 != null) {
                        f2 = (Float) observableField3.e();
                    } else {
                        f2 = null;
                    }
                    fD = androidx.databinding.z.D(f2);
                }
                if ((j2 & j3) == 0) {
                    str6 = null;
                } else {
                    if (cVar != null) {
                        observableField2 = cVar.D;
                    } else {
                        observableField2 = null;
                    }
                    R(8, observableField2);
                    if (observableField2 != null) {
                        str6 = (String) observableField2.e();
                    } else {
                        str6 = null;
                    }
                }
                if ((j2 & 3584) == 0) {
                    str5 = null;
                } else {
                    if (cVar != null) {
                        observableField = cVar.f56999k;
                    } else {
                        observableField = null;
                    }
                    R(9, observableField);
                    if (observableField != null) {
                        str5 = (String) observableField.e();
                    } else {
                        str5 = null;
                    }
                }
                str4 = str7;
                bool2 = bool6;
            } else {
                bool6 = bool5;
            }
            if ((j2 & j6) != 0) {
                if (cVar != null) {
                    observableField5 = cVar.f57000l;
                } else {
                    observableField5 = null;
                }
                bool = bool7;
                R(5, observableField5);
                if (observableField5 != null) {
                }
                if ((j2 & j5) != 0) {
                    if (cVar != null) {
                        observableField4 = cVar.p;
                    } else {
                        observableField4 = null;
                    }
                    textColor2 = textColor4;
                    R(6, observableField4);
                    if (observableField4 != null) {
                    }
                    if ((j2 & j4) == 0) {
                        if (cVar != null) {
                            observableField3 = cVar.C;
                        } else {
                            observableField3 = null;
                        }
                        R(7, observableField3);
                        if (observableField3 != null) {
                            f2 = (Float) observableField3.e();
                        } else {
                            f2 = null;
                        }
                        fD = androidx.databinding.z.D(f2);
                    }
                    if ((j2 & j3) == 0) {
                        str6 = null;
                    } else {
                        if (cVar != null) {
                            observableField2 = cVar.D;
                        } else {
                            observableField2 = null;
                        }
                        R(8, observableField2);
                        if (observableField2 != null) {
                            str6 = (String) observableField2.e();
                        } else {
                            str6 = null;
                        }
                    }
                    if ((j2 & 3584) == 0) {
                        str5 = null;
                    } else {
                        if (cVar != null) {
                            observableField = cVar.f56999k;
                        } else {
                            observableField = null;
                        }
                        R(9, observableField);
                        if (observableField != null) {
                            str5 = (String) observableField.e();
                        } else {
                            str5 = null;
                        }
                    }
                    str4 = str7;
                    bool2 = bool6;
                } else {
                    textColor2 = textColor4;
                }
                if ((j2 & j4) == 0) {
                    if (cVar != null) {
                        observableField3 = cVar.C;
                    } else {
                        observableField3 = null;
                    }
                    R(7, observableField3);
                    if (observableField3 != null) {
                        f2 = (Float) observableField3.e();
                    } else {
                        f2 = null;
                    }
                    fD = androidx.databinding.z.D(f2);
                }
                if ((j2 & j3) == 0) {
                    str6 = null;
                } else {
                    if (cVar != null) {
                        observableField2 = cVar.D;
                    } else {
                        observableField2 = null;
                    }
                    R(8, observableField2);
                    if (observableField2 != null) {
                        str6 = (String) observableField2.e();
                    } else {
                        str6 = null;
                    }
                }
                if ((j2 & 3584) == 0) {
                    str5 = null;
                } else {
                    if (cVar != null) {
                        observableField = cVar.f56999k;
                    } else {
                        observableField = null;
                    }
                    R(9, observableField);
                    if (observableField != null) {
                        str5 = (String) observableField.e();
                    } else {
                        str5 = null;
                    }
                }
                str4 = str7;
                bool2 = bool6;
            } else {
                bool = bool7;
            }
            if ((j2 & j5) != 0) {
                if (cVar != null) {
                    observableField4 = cVar.p;
                } else {
                    observableField4 = null;
                }
                textColor2 = textColor4;
                R(6, observableField4);
                if (observableField4 != null) {
                }
                if ((j2 & j4) == 0) {
                    if (cVar != null) {
                        observableField3 = cVar.C;
                    } else {
                        observableField3 = null;
                    }
                    R(7, observableField3);
                    if (observableField3 != null) {
                        f2 = (Float) observableField3.e();
                    } else {
                        f2 = null;
                    }
                    fD = androidx.databinding.z.D(f2);
                }
                if ((j2 & j3) == 0) {
                    str6 = null;
                } else {
                    if (cVar != null) {
                        observableField2 = cVar.D;
                    } else {
                        observableField2 = null;
                    }
                    R(8, observableField2);
                    if (observableField2 != null) {
                        str6 = (String) observableField2.e();
                    } else {
                        str6 = null;
                    }
                }
                if ((j2 & 3584) == 0) {
                    str5 = null;
                } else {
                    if (cVar != null) {
                        observableField = cVar.f56999k;
                    } else {
                        observableField = null;
                    }
                    R(9, observableField);
                    if (observableField != null) {
                        str5 = (String) observableField.e();
                    } else {
                        str5 = null;
                    }
                }
                str4 = str7;
                bool2 = bool6;
            } else {
                textColor2 = textColor4;
            }
            if ((j2 & j4) == 0) {
                if (cVar != null) {
                    observableField3 = cVar.C;
                } else {
                    observableField3 = null;
                }
                R(7, observableField3);
                if (observableField3 != null) {
                    f2 = (Float) observableField3.e();
                } else {
                    f2 = null;
                }
                fD = androidx.databinding.z.D(f2);
            }
            if ((j2 & j3) == 0) {
                str6 = null;
            } else {
                if (cVar != null) {
                    observableField2 = cVar.D;
                } else {
                    observableField2 = null;
                }
                R(8, observableField2);
                if (observableField2 != null) {
                    str6 = (String) observableField2.e();
                } else {
                    str6 = null;
                }
            }
            if ((j2 & 3584) == 0) {
                str5 = null;
            } else {
                if (cVar != null) {
                    observableField = cVar.f56999k;
                } else {
                    observableField = null;
                }
                R(9, observableField);
                if (observableField != null) {
                    str5 = (String) observableField.e();
                } else {
                    str5 = null;
                }
            }
            str4 = str7;
            bool2 = bool6;
        } else {
            j2 = j2;
            iIntValue = 0;
            j3 = 3328;
            j4 = 3200;
            j5 = 3136;
            j6 = 3104;
            iIntValue2 = 0;
            iIntValue3 = 0;
            i2 = 0;
            iIntValue4 = 0;
            iIntValue5 = 0;
            iIntValue6 = 0;
            iIntValue7 = 0;
            fD = 0.0f;
            str = null;
            bool = null;
            bool2 = null;
            l2Var = null;
            str2 = null;
            l2Var2 = null;
            str3 = null;
            str4 = null;
            textColor = null;
            textStyle = null;
            str5 = null;
            textColor2 = null;
            textStyle2 = null;
            str6 = null;
        }
        if ((j2 & j4) != 0) {
            bool4 = bool2;
            bool3 = bool;
            if (androidx.databinding.z.p >= 11) {
                this.w.setTranslationX(fD);
            }
        } else {
            bool3 = bool;
            bool4 = bool2;
        }
        if ((j2 & 3072) != 0) {
            in.swiggy.android.network.interceptors.v.E(this.x, iIntValue5);
            in.swiggy.android.network.interceptors.v.F(this.x, i2);
            in.swiggy.android.network.interceptors.v.B(this.x, iIntValue7);
            in.swiggy.android.network.interceptors.v.A(this.x, iIntValue6);
            com.facebook.appevents.c.o0(this.z, l2Var);
            com.facebook.appevents.c.W(this.z, str4, null, null, null, null);
            com.facebook.appevents.c.o0(this.A, l2Var2);
            com.facebook.appevents.c.W(this.A, str4, null, null, null, null);
            in.swiggy.android.network.interceptors.v.E(this.D, iIntValue);
            in.swiggy.android.network.interceptors.v.F(this.D, iIntValue3);
            in.swiggy.android.network.interceptors.v.B(this.D, iIntValue4);
            in.swiggy.android.network.interceptors.v.A(this.D, iIntValue2);
            if (androidx.databinding.z.p >= 4) {
                this.z.setContentDescription(str);
                this.A.setContentDescription(str2);
            }
        }
        if ((j2 & 3088) != 0) {
            kotlin.jvm.internal.m.e(this.z, bool3);
        }
        if ((j2 & 3080) != 0) {
            kotlin.jvm.internal.m.e(this.A, bool4);
        }
        if ((j2 & 3074) != 0) {
            coil3.network.g.b0(this.B, str3);
        }
        if ((j2 & 3076) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.n(this.B, textColor);
        }
        if ((j2 & j5) != 0) {
            this.B.setTextStyle(textStyle);
        }
        if ((j2 & 3584) != 0) {
            coil3.network.g.b0(this.C, str5);
        }
        if ((j2 & j6) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.n(this.C, textColor2);
        }
        if ((j2 & 3073) != 0) {
            this.C.setTextStyle(textStyle2);
        }
        if ((j2 & j3) != 0 && androidx.databinding.z.p >= 4) {
            this.D.setContentDescription(str6);
        }
        if ((j2 & 2048) != 0) {
            com.facebook.appevents.c.Q(this.D, true);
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
            this.H = 2048L;
        }
        C();
    }
}
