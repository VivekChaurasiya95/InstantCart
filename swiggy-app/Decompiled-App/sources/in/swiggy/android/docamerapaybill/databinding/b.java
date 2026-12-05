package in.swiggy.android.docamerapaybill.databinding;

import android.text.Editable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.g;
import androidx.databinding.z;
import com.google.android.material.internal.l;
import in.swiggy.android.commonsui.bindingadapters.u;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.view.SwiggyEditText;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends z {
    public static final SparseIntArray F;
    public in.swiggy.android.docamerapaybill.viewmodels.e A;
    public final DlsTextView B;
    public final DlsTextView C;
    public final l D;
    public long E;
    public final LinearLayout w;
    public final DlsTextView x;
    public final DlsTextView y;
    public final SwiggyEditText z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.docamerapaybill.c.bill_input_header, 6);
        sparseIntArray.put(in.swiggy.android.docamerapaybill.c.bill_input_container, 7);
        sparseIntArray.put(in.swiggy.android.docamerapaybill.c.rupee_icon, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, View view) {
        super(9, view, gVar);
        Object[] objArrX = z.x(gVar, view, 9, null, F);
        LinearLayout linearLayout = (LinearLayout) objArrX[7];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[1];
        SwiggyEditText swiggyEditText = (SwiggyEditText) objArrX[3];
        this.w = linearLayout;
        this.x = dlsTextView;
        this.y = dlsTextView2;
        this.z = swiggyEditText;
        this.D = new l(this, 24);
        this.E = -1L;
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        ((LinearLayout) objArrX[0]).setTag(null);
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[4];
        this.B = dlsTextView3;
        dlsTextView3.setTag(null);
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[5];
        this.C = dlsTextView4;
        dlsTextView4.setTag(null);
        swiggyEditText.setTag(null);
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
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.docamerapaybill.viewmodels.e) obj);
        return true;
    }

    public final void Z(in.swiggy.android.docamerapaybill.viewmodels.e eVar) {
        this.A = eVar;
        synchronized (this) {
            this.E |= 512;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0146  */
    /* JADX WARN: Code duplicated, block: B:101:0x0169  */
    /* JADX WARN: Code duplicated, block: B:103:0x0182  */
    /* JADX WARN: Code duplicated, block: B:106:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:108:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:109:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:112:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:113:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:115:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:120:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:137:0x0275  */
    /* JADX WARN: Code duplicated, block: B:140:0x027c  */
    /* JADX WARN: Code duplicated, block: B:141:0x0293  */
    /* JADX WARN: Code duplicated, block: B:144:0x029b  */
    /* JADX WARN: Code duplicated, block: B:147:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:150:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:153:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:156:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:159:0x0309  */
    /* JADX WARN: Code duplicated, block: B:161:0x0310  */
    /* JADX WARN: Code duplicated, block: B:163:0x0316  */
    /* JADX WARN: Code duplicated, block: B:164:0x031b  */
    /* JADX WARN: Code duplicated, block: B:168:0x0325  */
    /* JADX WARN: Code duplicated, block: B:16:0x003a  */
    /* JADX WARN: Code duplicated, block: B:173:0x0332  */
    /* JADX WARN: Code duplicated, block: B:176:0x033f  */
    /* JADX WARN: Code duplicated, block: B:183:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x005f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0064  */
    /* JADX WARN: Code duplicated, block: B:35:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x006d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0072  */
    /* JADX WARN: Code duplicated, block: B:41:0x007a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0081  */
    /* JADX WARN: Code duplicated, block: B:44:0x0084  */
    /* JADX WARN: Code duplicated, block: B:46:0x0092  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00da  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:83:0x0106  */
    /* JADX WARN: Code duplicated, block: B:85:0x0109  */
    /* JADX WARN: Code duplicated, block: B:86:0x011c  */
    /* JADX WARN: Code duplicated, block: B:90:0x012a  */
    /* JADX WARN: Code duplicated, block: B:92:0x012e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0133  */
    /* JADX WARN: Code duplicated, block: B:97:0x013c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0143  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        boolean z;
        String str;
        boolean z2;
        String str2;
        TextStyleV2 textStyleV2;
        boolean z3;
        TextColor textColor;
        String str3;
        TextColor textColor2;
        in.swiggy.android.docamerapaybill.viewmodels.f fVar;
        boolean z4;
        String str4;
        TextColor textColor3;
        TextStyleV2 textStyleV3;
        TextStyleV2 textStyleV4;
        boolean z5;
        boolean z6;
        in.swiggy.android.docamerapaybill.viewmodels.d dVar;
        String str5;
        boolean z7;
        TextColor textColor4;
        TextStyleV2 textStyleV5;
        boolean z8;
        boolean z9;
        long j8;
        SwiggyEditText swiggyEditText;
        SwiggyEditText swiggyEditText2;
        Editable text;
        int length;
        String str6;
        boolean z10;
        boolean z11;
        String str7;
        TextStyleV2 textStyleV6;
        in.swiggy.android.docamerapaybill.viewmodels.f fVar2;
        boolean z12;
        String str8;
        TextColor textColor5;
        TextStyleV2 textStyleV7;
        TextColor textColor6;
        boolean z13;
        String str9;
        boolean z14;
        String str10;
        boolean z15;
        TextColor textColor7;
        TextStyleV2 textStyleV8;
        TextStyleV2 textStyleV9;
        TextColor textColor8;
        boolean zG;
        ObservableField observableField;
        Boolean bool;
        in.swiggy.android.docamerapaybill.viewmodels.f fVarE4;
        boolean z16;
        String str11;
        TextColor textColor9;
        TextStyleV2 textStyleV10;
        long j9;
        boolean z17;
        TextStyleV2 textStyleV11;
        TextColor textColor10;
        String str12;
        boolean z18;
        long j10;
        TextColor textColor11;
        TextStyleV2 textStyleV12;
        ObservableField observableField2;
        DoTextInfoV2 doTextInfoV2;
        ObservableField observableField3;
        DoTextInfoV2 doTextInfoV3;
        ObservableField observableField4;
        DoTextInfoV2 doTextInfoV4;
        ObservableBoolean observableBoolean;
        ObservableField observableField5;
        DoTextInfoV2 doTextInfoV5;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        in.swiggy.android.docamerapaybill.viewmodels.e eVar = this.A;
        long j11 = 1568;
        if ((2047 & j2) != 0) {
            if ((j2 & 1537) == 0) {
                str6 = null;
            } else {
                ObservableField observableField6 = eVar != null ? eVar.Z : null;
                R(0, observableField6);
                if (observableField6 != null) {
                    str6 = (String) observableField6.e();
                } else {
                    str6 = null;
                }
            }
            if ((j2 & 1544) != 0) {
                ObservableBoolean observableBoolean2 = eVar != null ? eVar.P : null;
                j3 = 1536;
                R(3, observableBoolean2);
                z10 = observableBoolean2 != null ? observableBoolean2.b : false;
                if ((1910 & j2) != 0) {
                    if (eVar != null) {
                        fVarE4 = eVar.e4();
                    } else {
                        fVarE4 = null;
                    }
                    if ((j2 & 1538) != 0) {
                        if (fVarE4 != null) {
                            observableField5 = fVarE4.P;
                        } else {
                            observableField5 = null;
                        }
                        j4 = 1664;
                        R(1, observableField5);
                        if (observableField5 != null) {
                            doTextInfoV5 = (DoTextInfoV2) observableField5.e();
                        } else {
                            doTextInfoV5 = null;
                        }
                        if (doTextInfoV5 != null) {
                            str11 = doTextInfoV5.f79601a;
                            textColor9 = doTextInfoV5.b;
                            j5 = 1792;
                            textStyleV10 = doTextInfoV5.f79602c;
                            z16 = doTextInfoV5.f79603d;
                        }
                        j9 = j2 & 1556;
                        j6 = 1600;
                        if (j9 != 0) {
                            if (fVarE4 != null) {
                                observableBoolean = fVarE4.I;
                            } else {
                                observableBoolean = null;
                            }
                            R(2, observableBoolean);
                            if (observableBoolean != null) {
                                z17 = observableBoolean.b;
                            } else {
                                z17 = false;
                            }
                            if (j9 != 0) {
                                if (z17) {
                                    j2 |= 4096;
                                } else {
                                    j2 |= 2048;
                                }
                            }
                        } else {
                            z17 = false;
                        }
                        if ((j2 & 1568) == 0) {
                            textStyleV11 = null;
                            textColor10 = null;
                            str12 = null;
                            z18 = false;
                        } else {
                            if (fVarE4 != null) {
                                observableField4 = fVarE4.Q;
                            } else {
                                observableField4 = null;
                            }
                            R(5, observableField4);
                            if (observableField4 != null) {
                                doTextInfoV4 = (DoTextInfoV2) observableField4.e();
                            } else {
                                doTextInfoV4 = null;
                            }
                            if (doTextInfoV4 != null) {
                                str12 = doTextInfoV4.f79601a;
                                z18 = doTextInfoV4.f79603d;
                                textStyleV11 = doTextInfoV4.f79602c;
                                textColor10 = doTextInfoV4.b;
                            } else {
                                textStyleV11 = null;
                                textColor10 = null;
                                str12 = null;
                                z18 = false;
                            }
                        }
                        if ((j2 & 1600) != 0) {
                            j10 = j2;
                            if (fVarE4 != null) {
                                observableField3 = fVarE4.K;
                            } else {
                                observableField3 = null;
                            }
                            R(6, observableField3);
                            if (observableField3 != null) {
                                doTextInfoV3 = (DoTextInfoV2) observableField3.e();
                            } else {
                                doTextInfoV3 = null;
                            }
                            if (doTextInfoV3 != null) {
                                TextStyleV2 textStyleV13 = doTextInfoV3.f79602c;
                                z15 = doTextInfoV3.f79603d;
                                String str13 = doTextInfoV3.f79601a;
                                textColor11 = doTextInfoV3.b;
                                str10 = str13;
                                textStyleV12 = textStyleV13;
                            }
                            if ((j10 & j5) != 0) {
                                textColor7 = textColor11;
                                if (fVarE4 != null) {
                                    observableField2 = fVarE4.L;
                                } else {
                                    observableField2 = null;
                                }
                                textStyleV8 = textStyleV12;
                                R(8, observableField2);
                                if (observableField2 != null) {
                                    doTextInfoV2 = (DoTextInfoV2) observableField2.e();
                                } else {
                                    doTextInfoV2 = null;
                                }
                                if (doTextInfoV2 != null) {
                                    textStyleV9 = doTextInfoV2.f79602c;
                                    textColor8 = doTextInfoV2.b;
                                    String str14 = doTextInfoV2.f79601a;
                                    TextStyleV2 textStyleV14 = textStyleV11;
                                    z11 = doTextInfoV2.f79603d;
                                    in.swiggy.android.docamerapaybill.viewmodels.f fVar3 = fVarE4;
                                    str7 = str14;
                                    j2 = j10;
                                    str9 = str12;
                                    z14 = z18;
                                    textColor6 = textColor10;
                                    z13 = z17;
                                    textColor5 = textColor9;
                                    textStyleV7 = textStyleV10;
                                    z12 = z16;
                                    str8 = str11;
                                    textStyleV6 = textStyleV14;
                                    fVar2 = fVar3;
                                }
                            } else {
                                textColor7 = textColor11;
                                textStyleV8 = textStyleV12;
                            }
                            j2 = j10;
                            textStyleV9 = null;
                            textColor8 = null;
                            str9 = str12;
                            z14 = z18;
                            textColor6 = textColor10;
                            z13 = z17;
                            textColor5 = textColor9;
                            textStyleV7 = textStyleV10;
                            z12 = z16;
                            str8 = str11;
                            textStyleV6 = textStyleV11;
                            fVar2 = fVarE4;
                            z11 = false;
                            str7 = null;
                        } else {
                            j10 = j2;
                        }
                        textColor11 = null;
                        textStyleV12 = null;
                        str10 = null;
                        z15 = false;
                        if ((j10 & j5) != 0) {
                            textColor7 = textColor11;
                            if (fVarE4 != null) {
                                observableField2 = fVarE4.L;
                            } else {
                                observableField2 = null;
                            }
                            textStyleV8 = textStyleV12;
                            R(8, observableField2);
                            if (observableField2 != null) {
                                doTextInfoV2 = (DoTextInfoV2) observableField2.e();
                            } else {
                                doTextInfoV2 = null;
                            }
                            if (doTextInfoV2 != null) {
                                textStyleV9 = doTextInfoV2.f79602c;
                                textColor8 = doTextInfoV2.b;
                                String str15 = doTextInfoV2.f79601a;
                                TextStyleV2 textStyleV15 = textStyleV11;
                                z11 = doTextInfoV2.f79603d;
                                in.swiggy.android.docamerapaybill.viewmodels.f fVar4 = fVarE4;
                                str7 = str15;
                                j2 = j10;
                                str9 = str12;
                                z14 = z18;
                                textColor6 = textColor10;
                                z13 = z17;
                                textColor5 = textColor9;
                                textStyleV7 = textStyleV10;
                                z12 = z16;
                                str8 = str11;
                                textStyleV6 = textStyleV15;
                                fVar2 = fVar4;
                            }
                        } else {
                            textColor7 = textColor11;
                            textStyleV8 = textStyleV12;
                        }
                        j2 = j10;
                        textStyleV9 = null;
                        textColor8 = null;
                        str9 = str12;
                        z14 = z18;
                        textColor6 = textColor10;
                        z13 = z17;
                        textColor5 = textColor9;
                        textStyleV7 = textStyleV10;
                        z12 = z16;
                        str8 = str11;
                        textStyleV6 = textStyleV11;
                        fVar2 = fVarE4;
                        z11 = false;
                        str7 = null;
                    } else {
                        j4 = 1664;
                    }
                    j5 = 1792;
                    z16 = false;
                    str11 = null;
                    textColor9 = null;
                    textStyleV10 = null;
                    j9 = j2 & 1556;
                    j6 = 1600;
                    if (j9 != 0) {
                        if (fVarE4 != null) {
                            observableBoolean = fVarE4.I;
                        } else {
                            observableBoolean = null;
                        }
                        R(2, observableBoolean);
                        if (observableBoolean != null) {
                            z17 = observableBoolean.b;
                        } else {
                            z17 = false;
                        }
                        if (j9 != 0) {
                            if (z17) {
                                j2 |= 4096;
                            } else {
                                j2 |= 2048;
                            }
                        }
                    } else {
                        z17 = false;
                    }
                    if ((j2 & 1568) == 0) {
                        textStyleV11 = null;
                        textColor10 = null;
                        str12 = null;
                        z18 = false;
                    } else {
                        if (fVarE4 != null) {
                            observableField4 = fVarE4.Q;
                        } else {
                            observableField4 = null;
                        }
                        R(5, observableField4);
                        if (observableField4 != null) {
                            doTextInfoV4 = (DoTextInfoV2) observableField4.e();
                        } else {
                            doTextInfoV4 = null;
                        }
                        if (doTextInfoV4 != null) {
                            str12 = doTextInfoV4.f79601a;
                            z18 = doTextInfoV4.f79603d;
                            textStyleV11 = doTextInfoV4.f79602c;
                            textColor10 = doTextInfoV4.b;
                        } else {
                            textStyleV11 = null;
                            textColor10 = null;
                            str12 = null;
                            z18 = false;
                        }
                    }
                    if ((j2 & 1600) != 0) {
                        j10 = j2;
                        if (fVarE4 != null) {
                            observableField3 = fVarE4.K;
                        } else {
                            observableField3 = null;
                        }
                        R(6, observableField3);
                        if (observableField3 != null) {
                            doTextInfoV3 = (DoTextInfoV2) observableField3.e();
                        } else {
                            doTextInfoV3 = null;
                        }
                        if (doTextInfoV3 != null) {
                            TextStyleV2 textStyleV16 = doTextInfoV3.f79602c;
                            z15 = doTextInfoV3.f79603d;
                            String str16 = doTextInfoV3.f79601a;
                            textColor11 = doTextInfoV3.b;
                            str10 = str16;
                            textStyleV12 = textStyleV16;
                        }
                        if ((j10 & j5) != 0) {
                            textColor7 = textColor11;
                            if (fVarE4 != null) {
                                observableField2 = fVarE4.L;
                            } else {
                                observableField2 = null;
                            }
                            textStyleV8 = textStyleV12;
                            R(8, observableField2);
                            if (observableField2 != null) {
                                doTextInfoV2 = (DoTextInfoV2) observableField2.e();
                            } else {
                                doTextInfoV2 = null;
                            }
                            if (doTextInfoV2 != null) {
                                textStyleV9 = doTextInfoV2.f79602c;
                                textColor8 = doTextInfoV2.b;
                                String str17 = doTextInfoV2.f79601a;
                                TextStyleV2 textStyleV17 = textStyleV11;
                                z11 = doTextInfoV2.f79603d;
                                in.swiggy.android.docamerapaybill.viewmodels.f fVar5 = fVarE4;
                                str7 = str17;
                                j2 = j10;
                                str9 = str12;
                                z14 = z18;
                                textColor6 = textColor10;
                                z13 = z17;
                                textColor5 = textColor9;
                                textStyleV7 = textStyleV10;
                                z12 = z16;
                                str8 = str11;
                                textStyleV6 = textStyleV17;
                                fVar2 = fVar5;
                            }
                        } else {
                            textColor7 = textColor11;
                            textStyleV8 = textStyleV12;
                        }
                        j2 = j10;
                        textStyleV9 = null;
                        textColor8 = null;
                        str9 = str12;
                        z14 = z18;
                        textColor6 = textColor10;
                        z13 = z17;
                        textColor5 = textColor9;
                        textStyleV7 = textStyleV10;
                        z12 = z16;
                        str8 = str11;
                        textStyleV6 = textStyleV11;
                        fVar2 = fVarE4;
                        z11 = false;
                        str7 = null;
                    } else {
                        j10 = j2;
                    }
                    textColor11 = null;
                    textStyleV12 = null;
                    str10 = null;
                    z15 = false;
                    if ((j10 & j5) != 0) {
                        textColor7 = textColor11;
                        if (fVarE4 != null) {
                            observableField2 = fVarE4.L;
                        } else {
                            observableField2 = null;
                        }
                        textStyleV8 = textStyleV12;
                        R(8, observableField2);
                        if (observableField2 != null) {
                            doTextInfoV2 = (DoTextInfoV2) observableField2.e();
                        } else {
                            doTextInfoV2 = null;
                        }
                        if (doTextInfoV2 != null) {
                            textStyleV9 = doTextInfoV2.f79602c;
                            textColor8 = doTextInfoV2.b;
                            String str18 = doTextInfoV2.f79601a;
                            TextStyleV2 textStyleV18 = textStyleV11;
                            z11 = doTextInfoV2.f79603d;
                            in.swiggy.android.docamerapaybill.viewmodels.f fVar6 = fVarE4;
                            str7 = str18;
                            j2 = j10;
                            str9 = str12;
                            z14 = z18;
                            textColor6 = textColor10;
                            z13 = z17;
                            textColor5 = textColor9;
                            textStyleV7 = textStyleV10;
                            z12 = z16;
                            str8 = str11;
                            textStyleV6 = textStyleV18;
                            fVar2 = fVar6;
                        }
                    } else {
                        textColor7 = textColor11;
                        textStyleV8 = textStyleV12;
                    }
                    j2 = j10;
                    textStyleV9 = null;
                    textColor8 = null;
                    str9 = str12;
                    z14 = z18;
                    textColor6 = textColor10;
                    z13 = z17;
                    textColor5 = textColor9;
                    textStyleV7 = textStyleV10;
                    z12 = z16;
                    str8 = str11;
                    textStyleV6 = textStyleV11;
                    fVar2 = fVarE4;
                    z11 = false;
                    str7 = null;
                } else {
                    j11 = 1568;
                    j4 = 1664;
                    j5 = 1792;
                    j6 = 1600;
                    z11 = false;
                    str7 = null;
                    textStyleV6 = null;
                    fVar2 = null;
                    z12 = false;
                    str8 = null;
                    textColor5 = null;
                    textStyleV7 = null;
                    textColor6 = null;
                    z13 = false;
                    str9 = null;
                    z14 = false;
                    str10 = null;
                    z15 = false;
                    textColor7 = null;
                    textStyleV8 = null;
                    textStyleV9 = null;
                    textColor8 = null;
                }
                if ((j2 & j4) != 0) {
                    if (eVar != null) {
                        observableField = eVar.c0;
                    } else {
                        observableField = null;
                    }
                    R(7, observableField);
                    if (observableField != null) {
                        bool = (Boolean) observableField.e();
                    } else {
                        bool = null;
                    }
                    zG = z.G(bool);
                } else {
                    zG = false;
                }
                if ((j2 & j3) != 0 || eVar == null) {
                    String str19 = str6;
                    z3 = z11;
                    textStyleV2 = textStyleV8;
                    str5 = str19;
                    boolean z19 = z12;
                    fVar = fVar2;
                    textColor2 = textColor8;
                    textColor4 = textColor6;
                    textStyleV3 = textStyleV7;
                    textColor3 = textColor5;
                    str4 = str8;
                    z4 = z19;
                    z2 = z14;
                    z = z15;
                    z6 = zG;
                    str = str9;
                    z5 = z13;
                    textStyleV4 = textStyleV9;
                    z7 = z10;
                    str2 = str10;
                    j7 = j2;
                    textStyleV5 = textStyleV6;
                    str3 = str7;
                    textColor = textColor7;
                    dVar = null;
                } else {
                    String str20 = str6;
                    z3 = z11;
                    textStyleV2 = textStyleV8;
                    str5 = str20;
                    boolean z20 = z12;
                    fVar = fVar2;
                    textColor2 = textColor8;
                    textColor4 = textColor6;
                    textStyleV3 = textStyleV7;
                    textColor3 = textColor5;
                    str4 = str8;
                    z4 = z20;
                    z2 = z14;
                    TextColor textColor12 = textColor7;
                    dVar = eVar.U1;
                    z = z15;
                    z6 = zG;
                    str = str9;
                    z5 = z13;
                    textStyleV4 = textStyleV9;
                    z7 = z10;
                    str2 = str10;
                    j7 = j2;
                    textStyleV5 = textStyleV6;
                    str3 = str7;
                    textColor = textColor12;
                }
            } else {
                j3 = 1536;
            }
            if ((1910 & j2) != 0) {
                if (eVar != null) {
                    fVarE4 = eVar.e4();
                } else {
                    fVarE4 = null;
                }
                if ((j2 & 1538) != 0) {
                    if (fVarE4 != null) {
                        observableField5 = fVarE4.P;
                    } else {
                        observableField5 = null;
                    }
                    j4 = 1664;
                    R(1, observableField5);
                    if (observableField5 != null) {
                        doTextInfoV5 = (DoTextInfoV2) observableField5.e();
                    } else {
                        doTextInfoV5 = null;
                    }
                    if (doTextInfoV5 != null) {
                        str11 = doTextInfoV5.f79601a;
                        textColor9 = doTextInfoV5.b;
                        j5 = 1792;
                        textStyleV10 = doTextInfoV5.f79602c;
                        z16 = doTextInfoV5.f79603d;
                    }
                    j9 = j2 & 1556;
                    j6 = 1600;
                    if (j9 != 0) {
                        if (fVarE4 != null) {
                            observableBoolean = fVarE4.I;
                        } else {
                            observableBoolean = null;
                        }
                        R(2, observableBoolean);
                        if (observableBoolean != null) {
                            z17 = observableBoolean.b;
                        } else {
                            z17 = false;
                        }
                        if (j9 != 0) {
                            if (z17) {
                                j2 |= 4096;
                            } else {
                                j2 |= 2048;
                            }
                        }
                    } else {
                        z17 = false;
                    }
                    if ((j2 & 1568) == 0) {
                        textStyleV11 = null;
                        textColor10 = null;
                        str12 = null;
                        z18 = false;
                    } else {
                        if (fVarE4 != null) {
                            observableField4 = fVarE4.Q;
                        } else {
                            observableField4 = null;
                        }
                        R(5, observableField4);
                        if (observableField4 != null) {
                            doTextInfoV4 = (DoTextInfoV2) observableField4.e();
                        } else {
                            doTextInfoV4 = null;
                        }
                        if (doTextInfoV4 != null) {
                            str12 = doTextInfoV4.f79601a;
                            z18 = doTextInfoV4.f79603d;
                            textStyleV11 = doTextInfoV4.f79602c;
                            textColor10 = doTextInfoV4.b;
                        } else {
                            textStyleV11 = null;
                            textColor10 = null;
                            str12 = null;
                            z18 = false;
                        }
                    }
                    if ((j2 & 1600) != 0) {
                        j10 = j2;
                        if (fVarE4 != null) {
                            observableField3 = fVarE4.K;
                        } else {
                            observableField3 = null;
                        }
                        R(6, observableField3);
                        if (observableField3 != null) {
                            doTextInfoV3 = (DoTextInfoV2) observableField3.e();
                        } else {
                            doTextInfoV3 = null;
                        }
                        if (doTextInfoV3 != null) {
                            TextStyleV2 textStyleV19 = doTextInfoV3.f79602c;
                            z15 = doTextInfoV3.f79603d;
                            String str110 = doTextInfoV3.f79601a;
                            textColor11 = doTextInfoV3.b;
                            str10 = str110;
                            textStyleV12 = textStyleV19;
                        }
                        if ((j10 & j5) != 0) {
                            textColor7 = textColor11;
                            if (fVarE4 != null) {
                                observableField2 = fVarE4.L;
                            } else {
                                observableField2 = null;
                            }
                            textStyleV8 = textStyleV12;
                            R(8, observableField2);
                            if (observableField2 != null) {
                                doTextInfoV2 = (DoTextInfoV2) observableField2.e();
                            } else {
                                doTextInfoV2 = null;
                            }
                            if (doTextInfoV2 != null) {
                                textStyleV9 = doTextInfoV2.f79602c;
                                textColor8 = doTextInfoV2.b;
                                String str111 = doTextInfoV2.f79601a;
                                TextStyleV2 textStyleV110 = textStyleV11;
                                z11 = doTextInfoV2.f79603d;
                                in.swiggy.android.docamerapaybill.viewmodels.f fVar7 = fVarE4;
                                str7 = str111;
                                j2 = j10;
                                str9 = str12;
                                z14 = z18;
                                textColor6 = textColor10;
                                z13 = z17;
                                textColor5 = textColor9;
                                textStyleV7 = textStyleV10;
                                z12 = z16;
                                str8 = str11;
                                textStyleV6 = textStyleV110;
                                fVar2 = fVar7;
                            }
                        } else {
                            textColor7 = textColor11;
                            textStyleV8 = textStyleV12;
                        }
                        j2 = j10;
                        textStyleV9 = null;
                        textColor8 = null;
                        str9 = str12;
                        z14 = z18;
                        textColor6 = textColor10;
                        z13 = z17;
                        textColor5 = textColor9;
                        textStyleV7 = textStyleV10;
                        z12 = z16;
                        str8 = str11;
                        textStyleV6 = textStyleV11;
                        fVar2 = fVarE4;
                        z11 = false;
                        str7 = null;
                    } else {
                        j10 = j2;
                    }
                    textColor11 = null;
                    textStyleV12 = null;
                    str10 = null;
                    z15 = false;
                    if ((j10 & j5) != 0) {
                        textColor7 = textColor11;
                        if (fVarE4 != null) {
                            observableField2 = fVarE4.L;
                        } else {
                            observableField2 = null;
                        }
                        textStyleV8 = textStyleV12;
                        R(8, observableField2);
                        if (observableField2 != null) {
                            doTextInfoV2 = (DoTextInfoV2) observableField2.e();
                        } else {
                            doTextInfoV2 = null;
                        }
                        if (doTextInfoV2 != null) {
                            textStyleV9 = doTextInfoV2.f79602c;
                            textColor8 = doTextInfoV2.b;
                            String str112 = doTextInfoV2.f79601a;
                            TextStyleV2 textStyleV111 = textStyleV11;
                            z11 = doTextInfoV2.f79603d;
                            in.swiggy.android.docamerapaybill.viewmodels.f fVar8 = fVarE4;
                            str7 = str112;
                            j2 = j10;
                            str9 = str12;
                            z14 = z18;
                            textColor6 = textColor10;
                            z13 = z17;
                            textColor5 = textColor9;
                            textStyleV7 = textStyleV10;
                            z12 = z16;
                            str8 = str11;
                            textStyleV6 = textStyleV111;
                            fVar2 = fVar8;
                        }
                    } else {
                        textColor7 = textColor11;
                        textStyleV8 = textStyleV12;
                    }
                    j2 = j10;
                    textStyleV9 = null;
                    textColor8 = null;
                    str9 = str12;
                    z14 = z18;
                    textColor6 = textColor10;
                    z13 = z17;
                    textColor5 = textColor9;
                    textStyleV7 = textStyleV10;
                    z12 = z16;
                    str8 = str11;
                    textStyleV6 = textStyleV11;
                    fVar2 = fVarE4;
                    z11 = false;
                    str7 = null;
                } else {
                    j4 = 1664;
                }
                j5 = 1792;
                z16 = false;
                str11 = null;
                textColor9 = null;
                textStyleV10 = null;
                j9 = j2 & 1556;
                j6 = 1600;
                if (j9 != 0) {
                    if (fVarE4 != null) {
                        observableBoolean = fVarE4.I;
                    } else {
                        observableBoolean = null;
                    }
                    R(2, observableBoolean);
                    if (observableBoolean != null) {
                        z17 = observableBoolean.b;
                    } else {
                        z17 = false;
                    }
                    if (j9 != 0) {
                        if (z17) {
                            j2 |= 4096;
                        } else {
                            j2 |= 2048;
                        }
                    }
                } else {
                    z17 = false;
                }
                if ((j2 & 1568) == 0) {
                    textStyleV11 = null;
                    textColor10 = null;
                    str12 = null;
                    z18 = false;
                } else {
                    if (fVarE4 != null) {
                        observableField4 = fVarE4.Q;
                    } else {
                        observableField4 = null;
                    }
                    R(5, observableField4);
                    if (observableField4 != null) {
                        doTextInfoV4 = (DoTextInfoV2) observableField4.e();
                    } else {
                        doTextInfoV4 = null;
                    }
                    if (doTextInfoV4 != null) {
                        str12 = doTextInfoV4.f79601a;
                        z18 = doTextInfoV4.f79603d;
                        textStyleV11 = doTextInfoV4.f79602c;
                        textColor10 = doTextInfoV4.b;
                    } else {
                        textStyleV11 = null;
                        textColor10 = null;
                        str12 = null;
                        z18 = false;
                    }
                }
                if ((j2 & 1600) != 0) {
                    j10 = j2;
                    if (fVarE4 != null) {
                        observableField3 = fVarE4.K;
                    } else {
                        observableField3 = null;
                    }
                    R(6, observableField3);
                    if (observableField3 != null) {
                        doTextInfoV3 = (DoTextInfoV2) observableField3.e();
                    } else {
                        doTextInfoV3 = null;
                    }
                    if (doTextInfoV3 != null) {
                        TextStyleV2 textStyleV112 = doTextInfoV3.f79602c;
                        z15 = doTextInfoV3.f79603d;
                        String str113 = doTextInfoV3.f79601a;
                        textColor11 = doTextInfoV3.b;
                        str10 = str113;
                        textStyleV12 = textStyleV112;
                    }
                    if ((j10 & j5) != 0) {
                        textColor7 = textColor11;
                        if (fVarE4 != null) {
                            observableField2 = fVarE4.L;
                        } else {
                            observableField2 = null;
                        }
                        textStyleV8 = textStyleV12;
                        R(8, observableField2);
                        if (observableField2 != null) {
                            doTextInfoV2 = (DoTextInfoV2) observableField2.e();
                        } else {
                            doTextInfoV2 = null;
                        }
                        if (doTextInfoV2 != null) {
                            textStyleV9 = doTextInfoV2.f79602c;
                            textColor8 = doTextInfoV2.b;
                            String str114 = doTextInfoV2.f79601a;
                            TextStyleV2 textStyleV113 = textStyleV11;
                            z11 = doTextInfoV2.f79603d;
                            in.swiggy.android.docamerapaybill.viewmodels.f fVar9 = fVarE4;
                            str7 = str114;
                            j2 = j10;
                            str9 = str12;
                            z14 = z18;
                            textColor6 = textColor10;
                            z13 = z17;
                            textColor5 = textColor9;
                            textStyleV7 = textStyleV10;
                            z12 = z16;
                            str8 = str11;
                            textStyleV6 = textStyleV113;
                            fVar2 = fVar9;
                        }
                    } else {
                        textColor7 = textColor11;
                        textStyleV8 = textStyleV12;
                    }
                    j2 = j10;
                    textStyleV9 = null;
                    textColor8 = null;
                    str9 = str12;
                    z14 = z18;
                    textColor6 = textColor10;
                    z13 = z17;
                    textColor5 = textColor9;
                    textStyleV7 = textStyleV10;
                    z12 = z16;
                    str8 = str11;
                    textStyleV6 = textStyleV11;
                    fVar2 = fVarE4;
                    z11 = false;
                    str7 = null;
                } else {
                    j10 = j2;
                }
                textColor11 = null;
                textStyleV12 = null;
                str10 = null;
                z15 = false;
                if ((j10 & j5) != 0) {
                    textColor7 = textColor11;
                    if (fVarE4 != null) {
                        observableField2 = fVarE4.L;
                    } else {
                        observableField2 = null;
                    }
                    textStyleV8 = textStyleV12;
                    R(8, observableField2);
                    if (observableField2 != null) {
                        doTextInfoV2 = (DoTextInfoV2) observableField2.e();
                    } else {
                        doTextInfoV2 = null;
                    }
                    if (doTextInfoV2 != null) {
                        textStyleV9 = doTextInfoV2.f79602c;
                        textColor8 = doTextInfoV2.b;
                        String str115 = doTextInfoV2.f79601a;
                        TextStyleV2 textStyleV114 = textStyleV11;
                        z11 = doTextInfoV2.f79603d;
                        in.swiggy.android.docamerapaybill.viewmodels.f fVar10 = fVarE4;
                        str7 = str115;
                        j2 = j10;
                        str9 = str12;
                        z14 = z18;
                        textColor6 = textColor10;
                        z13 = z17;
                        textColor5 = textColor9;
                        textStyleV7 = textStyleV10;
                        z12 = z16;
                        str8 = str11;
                        textStyleV6 = textStyleV114;
                        fVar2 = fVar10;
                    }
                } else {
                    textColor7 = textColor11;
                    textStyleV8 = textStyleV12;
                }
                j2 = j10;
                textStyleV9 = null;
                textColor8 = null;
                str9 = str12;
                z14 = z18;
                textColor6 = textColor10;
                z13 = z17;
                textColor5 = textColor9;
                textStyleV7 = textStyleV10;
                z12 = z16;
                str8 = str11;
                textStyleV6 = textStyleV11;
                fVar2 = fVarE4;
                z11 = false;
                str7 = null;
            } else {
                j11 = 1568;
                j4 = 1664;
                j5 = 1792;
                j6 = 1600;
                z11 = false;
                str7 = null;
                textStyleV6 = null;
                fVar2 = null;
                z12 = false;
                str8 = null;
                textColor5 = null;
                textStyleV7 = null;
                textColor6 = null;
                z13 = false;
                str9 = null;
                z14 = false;
                str10 = null;
                z15 = false;
                textColor7 = null;
                textStyleV8 = null;
                textStyleV9 = null;
                textColor8 = null;
            }
            if ((j2 & j4) != 0) {
                if (eVar != null) {
                    observableField = eVar.c0;
                } else {
                    observableField = null;
                }
                R(7, observableField);
                if (observableField != null) {
                    bool = (Boolean) observableField.e();
                } else {
                    bool = null;
                }
                zG = z.G(bool);
            } else {
                zG = false;
            }
            if ((j2 & j3) != 0) {
                String str116 = str6;
                z3 = z11;
                textStyleV2 = textStyleV8;
                str5 = str116;
                boolean z110 = z12;
                fVar = fVar2;
                textColor2 = textColor8;
                textColor4 = textColor6;
                textStyleV3 = textStyleV7;
                textColor3 = textColor5;
                str4 = str8;
                z4 = z110;
                z2 = z14;
                z = z15;
                z6 = zG;
                str = str9;
                z5 = z13;
                textStyleV4 = textStyleV9;
                z7 = z10;
                str2 = str10;
                j7 = j2;
                textStyleV5 = textStyleV6;
                str3 = str7;
                textColor = textColor7;
                dVar = null;
            } else {
                String str117 = str6;
                z3 = z11;
                textStyleV2 = textStyleV8;
                str5 = str117;
                boolean z111 = z12;
                fVar = fVar2;
                textColor2 = textColor8;
                textColor4 = textColor6;
                textStyleV3 = textStyleV7;
                textColor3 = textColor5;
                str4 = str8;
                z4 = z111;
                z2 = z14;
                z = z15;
                z6 = zG;
                str = str9;
                z5 = z13;
                textStyleV4 = textStyleV9;
                z7 = z10;
                str2 = str10;
                j7 = j2;
                textStyleV5 = textStyleV6;
                str3 = str7;
                textColor = textColor7;
                dVar = null;
            }
        } else {
            j11 = 1568;
            j3 = 1536;
            j4 = 1664;
            j5 = 1792;
            j6 = 1600;
            j7 = j2;
            z = false;
            str = null;
            z2 = false;
            str2 = null;
            textStyleV2 = null;
            z3 = false;
            textColor = null;
            str3 = null;
            textColor2 = null;
            fVar = null;
            z4 = false;
            str4 = null;
            textColor3 = null;
            textStyleV3 = null;
            textStyleV4 = null;
            z5 = false;
            z6 = false;
            dVar = null;
            str5 = null;
            z7 = false;
            textColor4 = null;
            textStyleV5 = null;
        }
        if ((j7 & 4096) != 0) {
            ObservableBoolean observableBoolean3 = fVar != null ? fVar.J : null;
            z8 = z2;
            R(4, observableBoolean3);
            z9 = observableBoolean3 != null ? observableBoolean3.b : false;
            j8 = j7 & 1556;
            if (j8 != 0 || !z5) {
                z9 = false;
            }
            if ((j7 & j5) != 0) {
                com.bumptech.glide.d.y0(this.x, str3);
                com.facebook.appevents.c.z0(this.x, z3);
                u.p(this.x, textStyleV4);
                com.facebook.appevents.c.e0(this.x, textColor2);
            }
            if ((j7 & j6) != 0) {
                com.bumptech.glide.d.y0(this.y, str2);
                com.facebook.appevents.c.z0(this.y, z);
                u.p(this.y, textStyleV2);
                com.facebook.appevents.c.e0(this.y, textColor);
            }
            if ((j7 & 1538) != 0) {
                com.bumptech.glide.d.y0(this.B, str4);
                com.facebook.appevents.c.z0(this.B, z4);
                u.p(this.B, textStyleV3);
                com.facebook.appevents.c.e0(this.B, textColor3);
            }
            if ((j7 & j11) != 0) {
                com.bumptech.glide.d.y0(this.C, str);
                com.facebook.appevents.c.z0(this.C, z8);
                u.p(this.C, textStyleV5);
                com.facebook.appevents.c.e0(this.C, textColor4);
            }
            if ((j7 & 1544) != 0) {
                this.z.setEnabled(z7);
            }
            if ((j7 & 1537) != 0) {
                com.bumptech.glide.d.y0(this.z, str5);
            }
            if ((j7 & j4) != 0) {
                swiggyEditText2 = this.z;
                swiggyEditText2.getClass();
                if (z6) {
                    text = swiggyEditText2.getText();
                    if (text != null) {
                        length = text.length();
                    } else {
                        length = 0;
                    }
                    swiggyEditText2.setSelection(length);
                }
            }
            if ((j7 & j3) != 0) {
                swiggyEditText = this.z;
                if (dVar != null && swiggyEditText != null) {
                    swiggyEditText.addTextChangedListener(dVar);
                }
            }
            if (j8 != 0) {
                in.swiggy.android.swiggylynx.utils.f.P(this.z, z9);
            }
            if ((j7 & FileUtils.ONE_KB) != 0) {
                com.bumptech.glide.d.z0(this.z, null, this.D);
            }
        }
        z8 = z2;
        j8 = j7 & 1556;
        if (j8 != 0) {
            z9 = false;
        } else {
            z9 = false;
        }
        if ((j7 & j5) != 0) {
            com.bumptech.glide.d.y0(this.x, str3);
            com.facebook.appevents.c.z0(this.x, z3);
            u.p(this.x, textStyleV4);
            com.facebook.appevents.c.e0(this.x, textColor2);
        }
        if ((j7 & j6) != 0) {
            com.bumptech.glide.d.y0(this.y, str2);
            com.facebook.appevents.c.z0(this.y, z);
            u.p(this.y, textStyleV2);
            com.facebook.appevents.c.e0(this.y, textColor);
        }
        if ((j7 & 1538) != 0) {
            com.bumptech.glide.d.y0(this.B, str4);
            com.facebook.appevents.c.z0(this.B, z4);
            u.p(this.B, textStyleV3);
            com.facebook.appevents.c.e0(this.B, textColor3);
        }
        if ((j7 & j11) != 0) {
            com.bumptech.glide.d.y0(this.C, str);
            com.facebook.appevents.c.z0(this.C, z8);
            u.p(this.C, textStyleV5);
            com.facebook.appevents.c.e0(this.C, textColor4);
        }
        if ((j7 & 1544) != 0) {
            this.z.setEnabled(z7);
        }
        if ((j7 & 1537) != 0) {
            com.bumptech.glide.d.y0(this.z, str5);
        }
        if ((j7 & j4) != 0) {
            swiggyEditText2 = this.z;
            swiggyEditText2.getClass();
            if (z6) {
                text = swiggyEditText2.getText();
                if (text != null) {
                    length = text.length();
                } else {
                    length = 0;
                }
                swiggyEditText2.setSelection(length);
            }
        }
        if ((j7 & j3) != 0) {
            swiggyEditText = this.z;
            if (dVar != null) {
                swiggyEditText.addTextChangedListener(dVar);
            }
        }
        if (j8 != 0) {
            in.swiggy.android.swiggylynx.utils.f.P(this.z, z9);
        }
        if ((j7 & FileUtils.ONE_KB) != 0) {
            com.bumptech.glide.d.z0(this.z, null, this.D);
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
            this.E = FileUtils.ONE_KB;
        }
        C();
    }
}
