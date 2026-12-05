package in.swiggy.android.dish.databinding;

import android.text.Spanned;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.componentkit.menuitem.DealRushOfferDataModel;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class c0 extends androidx.databinding.z {
    public static final SparseIntArray K;
    public final DlsTextView A;
    public final DlsTextView B;
    public final DlsTextView C;
    public final AppCompatImageView D;
    public final DlsStrikethroughTextView E;
    public final ConstraintLayout F;
    public final androidx.compose.runtime.internal.b G;
    public final androidx.compose.runtime.internal.b H;
    public in.swiggy.android.dish.dishviewmodels.q I;
    public long J;
    public final DlsTextView w;
    public final androidx.compose.runtime.internal.b x;
    public final androidx.compose.runtime.internal.b y;
    public final DlsStrikethroughTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dish.g.horizontal_item_price_colored_container_toing, 7);
        sparseIntArray.put(in.swiggy.android.dish.g.deal_rush_callout, 8);
        sparseIntArray.put(in.swiggy.android.dish.g.toing_price_crash_callout, 9);
        sparseIntArray.put(in.swiggy.android.dish.g.value_offer_layout, 12);
        sparseIntArray.put(in.swiggy.android.dish.g.pricing_layout, 13);
    }

    public c0(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 14, null, K);
        DlsTextView dlsTextView = (DlsTextView) objArrX[6];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[8]);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[7]);
        DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) objArrX[3];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[1];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[2];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[11];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[10];
        DlsStrikethroughTextView dlsStrikethroughTextView2 = (DlsStrikethroughTextView) objArrX[5];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[4];
        androidx.compose.runtime.internal.b bVar3 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[9]);
        androidx.compose.runtime.internal.b bVar4 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[12]);
        super(4, view, gVar);
        this.w = dlsTextView;
        this.x = bVar;
        this.y = bVar2;
        this.z = dlsStrikethroughTextView;
        this.A = dlsTextView2;
        this.B = dlsTextView3;
        this.C = dlsTextView4;
        this.D = appCompatImageView;
        this.E = dlsStrikethroughTextView2;
        this.F = constraintLayout2;
        this.G = bVar3;
        this.H = bVar4;
        this.J = -1L;
        dlsTextView.setTag(null);
        bVar.f6555e = this;
        constraintLayout.setTag(null);
        bVar2.f6555e = this;
        dlsStrikethroughTextView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        dlsTextView4.setTag(null);
        appCompatImageView.setTag(null);
        dlsStrikethroughTextView2.setTag(null);
        constraintLayout2.setTag(null);
        bVar3.f6555e = this;
        bVar4.f6555e = this;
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
                this.J |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.J |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.J |= 4;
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
            this.J |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.dish.dishviewmodels.q) obj);
        return true;
    }

    public final void Z(in.swiggy.android.dish.dishviewmodels.q qVar) {
        this.I = qVar;
        synchronized (this) {
            this.J |= 16;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:102:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:105:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:107:0x01dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x01df  */
    /* JADX WARN: Code duplicated, block: B:110:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:112:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:115:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:117:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:119:0x0209  */
    /* JADX WARN: Code duplicated, block: B:122:0x0217 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x0219  */
    /* JADX WARN: Code duplicated, block: B:124:0x021c  */
    /* JADX WARN: Code duplicated, block: B:127:0x0226 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x0228  */
    /* JADX WARN: Code duplicated, block: B:129:0x022b  */
    /* JADX WARN: Code duplicated, block: B:131:0x0232  */
    /* JADX WARN: Code duplicated, block: B:132:0x025c  */
    /* JADX WARN: Code duplicated, block: B:134:0x027f  */
    /* JADX WARN: Code duplicated, block: B:182:0x035a  */
    /* JADX WARN: Code duplicated, block: B:185:0x0362 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:187:0x0365  */
    /* JADX WARN: Code duplicated, block: B:189:0x036c  */
    /* JADX WARN: Code duplicated, block: B:192:0x0375 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:194:0x0378  */
    /* JADX WARN: Code duplicated, block: B:197:0x037d  */
    /* JADX WARN: Code duplicated, block: B:200:0x0382  */
    /* JADX WARN: Code duplicated, block: B:202:0x038b  */
    /* JADX WARN: Code duplicated, block: B:205:0x0397 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:206:0x0399  */
    /* JADX WARN: Code duplicated, block: B:207:0x039c  */
    /* JADX WARN: Code duplicated, block: B:209:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:212:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:215:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:217:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:220:0x0438  */
    /* JADX WARN: Code duplicated, block: B:222:0x044f  */
    /* JADX WARN: Code duplicated, block: B:224:0x0457  */
    /* JADX WARN: Code duplicated, block: B:227:0x046a  */
    /* JADX WARN: Code duplicated, block: B:228:0x0476  */
    /* JADX WARN: Code duplicated, block: B:231:0x0480  */
    /* JADX WARN: Code duplicated, block: B:234:0x0493  */
    /* JADX WARN: Code duplicated, block: B:237:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:240:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:242:0x04be  */
    /* JADX WARN: Code duplicated, block: B:244:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:247:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:250:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:253:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:256:0x0502  */
    /* JADX WARN: Code duplicated, block: B:259:0x050d  */
    /* JADX WARN: Code duplicated, block: B:268:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0151 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x0153  */
    /* JADX WARN: Code duplicated, block: B:70:0x0162  */
    /* JADX WARN: Code duplicated, block: B:73:0x016c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x016e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0174  */
    /* JADX WARN: Code duplicated, block: B:78:0x0179  */
    /* JADX WARN: Code duplicated, block: B:79:0x017c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0183 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0185  */
    /* JADX WARN: Code duplicated, block: B:85:0x018a  */
    /* JADX WARN: Code duplicated, block: B:88:0x0191  */
    /* JADX WARN: Code duplicated, block: B:89:0x019e  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:94:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:96:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:97:0x01c2  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        float f2;
        long j8;
        TextColor textColor;
        String str;
        int i2;
        TextStyle textStyle;
        TextStyleV2 textStyleV2;
        TextStyle textStyle2;
        String str2;
        TextColor textColor2;
        boolean z;
        String str3;
        TextStyleV2 textStyleV3;
        Spanned spanned;
        String str4;
        in.swiggy.android.dish.dishviewmodels.r0 r0Var;
        boolean z2;
        DealRushOfferDataModel dealRushOfferDataModel;
        String str5;
        boolean z3;
        String str6;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        String str7;
        boolean z9;
        TextStyleV2 textStyleV4;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        TextColor textColor3;
        boolean z14;
        boolean z15;
        long j9;
        boolean z16;
        long j10;
        boolean z17;
        boolean z18;
        boolean z19;
        long j11;
        boolean z20;
        boolean z21;
        androidx.databinding.z zVar;
        androidx.databinding.z zVar2;
        androidx.databinding.z zVar3;
        androidx.databinding.z zVar4;
        DealRushOfferDataModel dealRushOfferDataModel2;
        boolean z22;
        boolean z23;
        int i3;
        String str8;
        String str9;
        boolean z24;
        String str10;
        TextStyleV2 textStyleV5;
        String string;
        boolean z25;
        long j12;
        DealRushOfferDataModel dealRushOfferDataModel3;
        DealRushOfferDataModel dealRushOfferDataModel4;
        long j13;
        boolean z26;
        boolean z27;
        boolean z28;
        ObservableField observableField;
        float f3;
        long j14;
        long j15;
        ObservableBoolean observableBoolean;
        boolean z29;
        DlsStrikethroughTextView dlsStrikethroughTextView;
        float dimension;
        long j16;
        long j17;
        int iIntValue;
        String str11;
        TextColor textColor4;
        String str12;
        String str13;
        boolean z30;
        String str14;
        String str15;
        TextStyleV2 textStyleV6;
        Spanned spanned2;
        boolean z31;
        boolean z32;
        String str16;
        synchronized (this) {
            j2 = this.J;
            this.J = 0L;
        }
        in.swiggy.android.dish.dishviewmodels.q qVar = this.I;
        if ((63 & j2) != 0) {
            long j18 = j2 & 48;
            if (j18 != 0) {
                if (qVar != null) {
                    j3 = 8388608;
                    str13 = qVar.f43656g;
                    z30 = qVar.v;
                    j4 = 2048;
                    str14 = qVar.u;
                    str15 = qVar.q;
                    j5 = 536870912;
                    textStyleV6 = (TextStyleV2) qVar.n.getF87262a();
                    spanned2 = qVar.f43657h;
                    j6 = 50;
                    z31 = qVar.t;
                    z32 = qVar.s;
                    j7 = 655360;
                    str16 = qVar.f43660k;
                    textColor4 = (TextColor) qVar.f43662m.getF87262a();
                    str12 = qVar.p;
                    iIntValue = ((Number) qVar.o.getF87262a()).intValue();
                    str11 = qVar.f43659j;
                } else {
                    j3 = 8388608;
                    j4 = 2048;
                    j5 = 536870912;
                    j6 = 50;
                    j7 = 655360;
                    iIntValue = 0;
                    str11 = null;
                    textColor4 = null;
                    str12 = null;
                    str13 = null;
                    z30 = false;
                    str14 = null;
                    str15 = null;
                    textStyleV6 = null;
                    spanned2 = null;
                    z31 = false;
                    z32 = false;
                    str16 = null;
                }
                if (j18 != 0) {
                    j2 |= z30 ? 35659904L : 17829952L;
                }
                TextStyle textStyle3 = z30 ? TextStyle.BODY2_BOLD : TextStyle.HEADER5;
                textColor2 = z30 ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS : TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                textStyleV5 = z30 ? TextStyleV2.CAPTION_NEUTRAL_BOLD : TextStyleV2.OVERLINE_NEUTRAL_BOLD;
                TextStyle textStyle4 = z30 ? TextStyle.BODY2_MEDIUM : TextStyle.BODY1_MEDIUM;
                string = spanned2 != null ? spanned2.toString() : null;
                TextColor textColor5 = textColor4;
                i3 = iIntValue;
                String str17 = str12;
                str7 = str11;
                j2 = j2;
                z9 = z32;
                str10 = str16;
                spanned = spanned2;
                z24 = z31;
                str3 = str15;
                textStyleV3 = textStyleV6;
                textStyle = textStyle4;
                str9 = str14;
                textStyle2 = textStyle3;
                str2 = str13;
                textColor = textColor5;
                str8 = str17;
            } else {
                j3 = 8388608;
                j4 = 2048;
                j5 = 536870912;
                j6 = 50;
                j7 = 655360;
                i3 = 0;
                str7 = null;
                textColor = null;
                str8 = null;
                textStyle2 = null;
                str2 = null;
                textStyle = null;
                str9 = null;
                str3 = null;
                textStyleV3 = null;
                spanned = null;
                z24 = false;
                z9 = false;
                str10 = null;
                textColor2 = null;
                textStyleV5 = null;
                string = null;
            }
            long j19 = j2 & 49;
            long j20 = j2;
            if (j19 != 0) {
                ObservableField observableField2 = qVar != null ? qVar.B : null;
                R(0, observableField2);
                dealRushOfferDataModel3 = observableField2 != null ? (DealRushOfferDataModel) observableField2.e() : null;
                z25 = dealRushOfferDataModel3 != null;
                if (j19 != 0) {
                    j12 = z25 ? j20 | j7 : j20 | 327680;
                } else {
                    j12 = j20;
                }
            } else {
                z25 = false;
                j12 = j20;
                dealRushOfferDataModel3 = null;
            }
            if ((j12 & j6) != 0) {
                ObservableBoolean observableBoolean2 = qVar != null ? qVar.A : null;
                dealRushOfferDataModel4 = dealRushOfferDataModel3;
                R(1, observableBoolean2);
                boolean z33 = observableBoolean2 != null ? observableBoolean2.b : false;
                j13 = j12 & 52;
                z2 = z33;
                if (j13 != 0) {
                    if (qVar != null) {
                        ObservableBoolean observableBoolean3 = qVar.C;
                        z27 = qVar.r;
                        observableBoolean = observableBoolean3;
                    } else {
                        observableBoolean = null;
                        z27 = false;
                    }
                    R(2, observableBoolean);
                    if (j13 != 0) {
                        if (z27) {
                            j17 = 32768;
                        } else {
                            j17 = 16384;
                        }
                        j12 |= j17;
                    }
                    if (observableBoolean != null) {
                        z29 = observableBoolean.b;
                    } else {
                        z29 = false;
                    }
                    if ((j12 & 52) != 0) {
                        if (z29) {
                            j16 = 512;
                        } else {
                            j16 = 256;
                        }
                        j12 |= j16;
                    }
                    dlsStrikethroughTextView = this.z;
                    if (z29) {
                        dimension = dlsStrikethroughTextView.getResources().getDimension(in.swiggy.android.dls.h.spacing_x_small);
                    } else {
                        dimension = dlsStrikethroughTextView.getResources().getDimension(in.swiggy.android.dls.h.spacing_0);
                    }
                    f2 = dimension;
                    z26 = z29;
                } else {
                    f2 = 0.0f;
                    z26 = false;
                    z27 = false;
                }
                if ((j12 & 53) != 0) {
                    z5 = z26;
                    if (qVar != null) {
                        z28 = qVar.f43661l;
                    } else {
                        z28 = false;
                    }
                    if ((j12 & 49) != 0) {
                        if (z28) {
                            j12 |= j5;
                        } else {
                            j12 |= 268435456;
                        }
                    }
                    j14 = j12 & 52;
                    if (j14 != 0) {
                        z7 = !z28;
                        if (j14 != 0) {
                            if (z28) {
                                j15 = 67108864;
                            } else {
                                j15 = 134217728;
                            }
                            j12 |= j15;
                        }
                    }
                    if ((j12 & 56) != 0) {
                        z6 = z28;
                        if (qVar != null) {
                            ObservableField observableField3 = qVar.z;
                            z8 = qVar.D;
                            observableField = observableField3;
                        } else {
                            observableField = null;
                            z8 = false;
                        }
                        f3 = f2;
                        R(3, observableField);
                        if ((j12 & 48) != 0) {
                            if (z8) {
                                j12 |= j4;
                            } else {
                                j12 |= FileUtils.ONE_KB;
                            }
                        }
                        if ((j12 & 56) != 0) {
                            if (z8) {
                                j12 |= j3;
                            } else {
                                j12 |= 4194304;
                            }
                        }
                        if (observableField != null) {
                            str7 = str7;
                            z9 = z9;
                            z2 = z2;
                            f2 = f3;
                            i2 = i3;
                            str = string;
                            str6 = str8;
                            textStyleV2 = textStyleV5;
                            z3 = z27;
                            j8 = j12;
                            z4 = z25;
                            r0Var = (in.swiggy.android.dish.dishviewmodels.r0) observableField.e();
                            textColor = textColor;
                            textStyle = textStyle;
                            textColor2 = textColor2;
                            str5 = str9;
                            z = z24;
                            str4 = str10;
                            dealRushOfferDataModel = dealRushOfferDataModel4;
                        } else {
                            f2 = f3;
                        }
                    } else {
                        z6 = z28;
                        z8 = false;
                    }
                    i2 = i3;
                    str5 = str9;
                    z = z24;
                    str4 = str10;
                    str = string;
                    dealRushOfferDataModel = dealRushOfferDataModel4;
                    str6 = str8;
                    textStyleV2 = textStyleV5;
                    z3 = z27;
                    j8 = j12;
                    z4 = z25;
                    r0Var = null;
                } else {
                    z5 = z26;
                    z28 = false;
                }
                z7 = false;
                if ((j12 & 56) != 0) {
                    z6 = z28;
                    if (qVar != null) {
                        ObservableField observableField4 = qVar.z;
                        z8 = qVar.D;
                        observableField = observableField4;
                    } else {
                        observableField = null;
                        z8 = false;
                    }
                    f3 = f2;
                    R(3, observableField);
                    if ((j12 & 48) != 0) {
                        if (z8) {
                            j12 |= j4;
                        } else {
                            j12 |= FileUtils.ONE_KB;
                        }
                    }
                    if ((j12 & 56) != 0) {
                        if (z8) {
                            j12 |= j3;
                        } else {
                            j12 |= 4194304;
                        }
                    }
                    if (observableField != null) {
                        str7 = str7;
                        z9 = z9;
                        z2 = z2;
                        f2 = f3;
                        i2 = i3;
                        str = string;
                        str6 = str8;
                        textStyleV2 = textStyleV5;
                        z3 = z27;
                        j8 = j12;
                        z4 = z25;
                        r0Var = (in.swiggy.android.dish.dishviewmodels.r0) observableField.e();
                        textColor = textColor;
                        textStyle = textStyle;
                        textColor2 = textColor2;
                        str5 = str9;
                        z = z24;
                        str4 = str10;
                        dealRushOfferDataModel = dealRushOfferDataModel4;
                    } else {
                        f2 = f3;
                    }
                } else {
                    z6 = z28;
                    z8 = false;
                }
                i2 = i3;
                str5 = str9;
                z = z24;
                str4 = str10;
                str = string;
                dealRushOfferDataModel = dealRushOfferDataModel4;
                str6 = str8;
                textStyleV2 = textStyleV5;
                z3 = z27;
                j8 = j12;
                z4 = z25;
                r0Var = null;
            } else {
                dealRushOfferDataModel4 = dealRushOfferDataModel3;
            }
            j13 = j12 & 52;
            z2 = z33;
            if (j13 != 0) {
                if (qVar != null) {
                    ObservableBoolean observableBoolean4 = qVar.C;
                    z27 = qVar.r;
                    observableBoolean = observableBoolean4;
                } else {
                    observableBoolean = null;
                    z27 = false;
                }
                R(2, observableBoolean);
                if (j13 != 0) {
                    if (z27) {
                        j17 = 32768;
                    } else {
                        j17 = 16384;
                    }
                    j12 |= j17;
                }
                if (observableBoolean != null) {
                    z29 = observableBoolean.b;
                } else {
                    z29 = false;
                }
                if ((j12 & 52) != 0) {
                    if (z29) {
                        j16 = 512;
                    } else {
                        j16 = 256;
                    }
                    j12 |= j16;
                }
                dlsStrikethroughTextView = this.z;
                if (z29) {
                    dimension = dlsStrikethroughTextView.getResources().getDimension(in.swiggy.android.dls.h.spacing_x_small);
                } else {
                    dimension = dlsStrikethroughTextView.getResources().getDimension(in.swiggy.android.dls.h.spacing_0);
                }
                f2 = dimension;
                z26 = z29;
            } else {
                f2 = 0.0f;
                z26 = false;
                z27 = false;
            }
            if ((j12 & 53) != 0) {
                z5 = z26;
                if (qVar != null) {
                    z28 = qVar.f43661l;
                } else {
                    z28 = false;
                }
                if ((j12 & 49) != 0) {
                    if (z28) {
                        j12 |= j5;
                    } else {
                        j12 |= 268435456;
                    }
                }
                j14 = j12 & 52;
                if (j14 != 0) {
                    z7 = !z28;
                    if (j14 != 0) {
                        if (z28) {
                            j15 = 134217728;
                        } else {
                            j15 = 67108864;
                        }
                        j12 |= j15;
                    }
                }
                if ((j12 & 56) != 0) {
                    z6 = z28;
                    if (qVar != null) {
                        ObservableField observableField5 = qVar.z;
                        z8 = qVar.D;
                        observableField = observableField5;
                    } else {
                        observableField = null;
                        z8 = false;
                    }
                    f3 = f2;
                    R(3, observableField);
                    if ((j12 & 48) != 0) {
                        if (z8) {
                            j12 |= j4;
                        } else {
                            j12 |= FileUtils.ONE_KB;
                        }
                    }
                    if ((j12 & 56) != 0) {
                        if (z8) {
                            j12 |= j3;
                        } else {
                            j12 |= 4194304;
                        }
                    }
                    if (observableField != null) {
                        str7 = str7;
                        z9 = z9;
                        z2 = z2;
                        f2 = f3;
                        i2 = i3;
                        str = string;
                        str6 = str8;
                        textStyleV2 = textStyleV5;
                        z3 = z27;
                        j8 = j12;
                        z4 = z25;
                        r0Var = (in.swiggy.android.dish.dishviewmodels.r0) observableField.e();
                        textColor = textColor;
                        textStyle = textStyle;
                        textColor2 = textColor2;
                        str5 = str9;
                        z = z24;
                        str4 = str10;
                        dealRushOfferDataModel = dealRushOfferDataModel4;
                    } else {
                        f2 = f3;
                    }
                } else {
                    z6 = z28;
                    z8 = false;
                }
                i2 = i3;
                str5 = str9;
                z = z24;
                str4 = str10;
                str = string;
                dealRushOfferDataModel = dealRushOfferDataModel4;
                str6 = str8;
                textStyleV2 = textStyleV5;
                z3 = z27;
                j8 = j12;
                z4 = z25;
                r0Var = null;
            } else {
                z5 = z26;
                z28 = false;
            }
            z7 = false;
            if ((j12 & 56) != 0) {
                z6 = z28;
                if (qVar != null) {
                    ObservableField observableField6 = qVar.z;
                    z8 = qVar.D;
                    observableField = observableField6;
                } else {
                    observableField = null;
                    z8 = false;
                }
                f3 = f2;
                R(3, observableField);
                if ((j12 & 48) != 0) {
                    if (z8) {
                        j12 |= j4;
                    } else {
                        j12 |= FileUtils.ONE_KB;
                    }
                }
                if ((j12 & 56) != 0) {
                    if (z8) {
                        j12 |= j3;
                    } else {
                        j12 |= 4194304;
                    }
                }
                if (observableField != null) {
                    str7 = str7;
                    z9 = z9;
                    z2 = z2;
                    f2 = f3;
                    i2 = i3;
                    str = string;
                    str6 = str8;
                    textStyleV2 = textStyleV5;
                    z3 = z27;
                    j8 = j12;
                    z4 = z25;
                    r0Var = (in.swiggy.android.dish.dishviewmodels.r0) observableField.e();
                    textColor = textColor;
                    textStyle = textStyle;
                    textColor2 = textColor2;
                    str5 = str9;
                    z = z24;
                    str4 = str10;
                    dealRushOfferDataModel = dealRushOfferDataModel4;
                } else {
                    f2 = f3;
                }
            } else {
                z6 = z28;
                z8 = false;
            }
            i2 = i3;
            str5 = str9;
            z = z24;
            str4 = str10;
            str = string;
            dealRushOfferDataModel = dealRushOfferDataModel4;
            str6 = str8;
            textStyleV2 = textStyleV5;
            z3 = z27;
            j8 = j12;
            z4 = z25;
            r0Var = null;
        } else {
            j3 = 8388608;
            j4 = 2048;
            j5 = 536870912;
            j6 = 50;
            j7 = 655360;
            f2 = 0.0f;
            j8 = j2;
            textColor = null;
            str = null;
            i2 = 0;
            textStyle = null;
            textStyleV2 = null;
            textStyle2 = null;
            str2 = null;
            textColor2 = null;
            z = false;
            str3 = null;
            textStyleV3 = null;
            spanned = null;
            str4 = null;
            r0Var = null;
            z2 = false;
            dealRushOfferDataModel = null;
            str5 = null;
            z3 = false;
            str6 = null;
            z4 = false;
            z5 = false;
            z6 = false;
            z7 = false;
            z8 = false;
            str7 = null;
            z9 = false;
        }
        if ((j8 & j4) != 0) {
            if (str3 != null) {
                int length = str3.length();
                textStyleV4 = textStyleV3;
                int iCharCount = 0;
                while (true) {
                    if (iCharCount >= length) {
                        z23 = true;
                        break;
                    } else {
                        int iCodePointAt = str3.codePointAt(iCharCount);
                        if (Character.isWhitespace(iCodePointAt)) {
                            iCharCount = Character.charCount(iCodePointAt) + iCharCount;
                        }
                    }
                }
                z10 = true;
                z11 = !z23;
            } else {
                textStyleV4 = textStyleV3;
            }
            z23 = false;
            z10 = true;
            z11 = !z23;
        } else {
            textStyleV4 = textStyleV3;
            z10 = true;
            z11 = false;
        }
        boolean z34 = ((j8 & j5) == 0 || dealRushOfferDataModel != null) ? false : z10;
        long j21 = j8 & 52;
        if (j21 != 0) {
            boolean z35 = z3 ? z5 : false;
            if (!z7) {
                z5 = false;
            }
            z12 = z35;
            z13 = z5;
        } else {
            z12 = false;
            z13 = false;
        }
        if ((j8 & j7) != 0) {
            textColor3 = textColor;
            z14 = qVar != null ? qVar.f43661l : false;
            z15 = (j8 & 131072) != 0 ? !z14 : false;
            if ((j8 & j3) != 0 || r0Var == null) {
                z10 = false;
            }
            j9 = j8 & 48;
            if (j9 != 0) {
                if (!z8) {
                    z11 = false;
                }
                z16 = z11;
            } else {
                z16 = false;
            }
            j10 = j8 & 49;
            if (j10 != 0) {
                if (!z4) {
                    z15 = false;
                }
                if (!z4) {
                    z14 = false;
                }
                if (!z6) {
                    z34 = false;
                }
                z17 = z14;
                z18 = z34;
                z19 = z15;
            } else {
                z17 = false;
                z18 = false;
                z19 = false;
            }
            j11 = j8 & 56;
            if (j11 != 0) {
                if (z8) {
                    z22 = z10;
                } else {
                    z22 = false;
                }
                z20 = z22;
            } else {
                z20 = false;
            }
            z21 = z16;
            if (j21 != 0) {
                com.facebook.appevents.c.z0(this.w, z13);
                kotlin.jvm.internal.m.i0(this.z, f2);
                com.facebook.appevents.c.z0(this.B, z12);
            }
            if (j9 != 0) {
                DlsTextView dlsTextView = this.w;
                dlsTextView.getClass();
                in.swiggy.android.discovery.services.b0.r(dlsTextView, str);
                if (this.y.m()) {
                    ((androidx.databinding.z) this.y.b).N(225, qVar);
                }
                com.bumptech.glide.d.y0(this.z, str4);
                com.facebook.appevents.c.z0(this.z, z);
                this.z.setTextStyle(textStyle);
                this.A.setTextStyle(textStyle2);
                this.A.setTextColor(textColor2);
                in.swiggy.android.notificationkit.processors.b.j(this.A, str2);
                com.bumptech.glide.d.y0(this.B, spanned);
                this.B.setTextStyle(textStyle);
                com.bumptech.glide.d.y0(this.C, str3);
                this.C.setTextStyleV2(textStyleV2);
                com.facebook.appevents.c.z0(this.C, z21);
                com.facebook.appevents.c.z0(this.D, z21);
                com.bumptech.glide.d.y0(this.E, str4);
                com.facebook.appevents.c.e0(this.E, textColor3);
                in.swiggy.android.commons.utils.c.X(this.E, textStyleV4);
                kotlin.jvm.internal.m.j0(this.E, i2);
                com.facebook.appevents.c.z0(this.F, z9);
                if (androidx.databinding.z.p >= 4) {
                    this.z.setContentDescription(str6);
                    this.A.setContentDescription(str5);
                    this.B.setContentDescription(str7);
                }
            }
            if (j10 != 0) {
                if (!this.x.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.x.f6552a, z19);
                }
                if (this.x.m()) {
                    dealRushOfferDataModel2 = dealRushOfferDataModel;
                    ((androidx.databinding.z) this.x.b).N(225, dealRushOfferDataModel2);
                } else {
                    dealRushOfferDataModel2 = dealRushOfferDataModel;
                }
                if (!this.y.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.y.f6552a, z18);
                }
                if (!this.G.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.G.f6552a, z17);
                }
                if (this.G.m()) {
                    ((androidx.databinding.z) this.G.b).N(225, dealRushOfferDataModel2);
                }
            }
            if ((j8 & j6) != 0) {
                in.swiggy.android.discovery.services.b0.Y(this.B, z2);
            }
            if (j11 != 0) {
                if (this.H.m()) {
                    ((androidx.databinding.z) this.H.b).N(225, r0Var);
                }
                if (!this.H.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.H.f6552a, z20);
                }
            }
            zVar = (androidx.databinding.z) this.x.b;
            if (zVar != null) {
                zVar.h();
            }
            zVar2 = (androidx.databinding.z) this.y.b;
            if (zVar2 != null) {
                zVar2.h();
            }
            zVar3 = (androidx.databinding.z) this.G.b;
            if (zVar3 != null) {
                zVar3.h();
            }
            zVar4 = (androidx.databinding.z) this.H.b;
            if (zVar4 != null) {
                zVar4.h();
            }
        }
        textColor3 = textColor;
        z14 = false;
        if ((j8 & j3) != 0) {
            z10 = false;
        } else {
            z10 = false;
        }
        j9 = j8 & 48;
        if (j9 != 0) {
            if (!z8) {
                z11 = false;
            }
            z16 = z11;
        } else {
            z16 = false;
        }
        j10 = j8 & 49;
        if (j10 != 0) {
            if (!z4) {
                z15 = false;
            }
            if (!z4) {
                z14 = false;
            }
            if (!z6) {
                z34 = false;
            }
            z17 = z14;
            z18 = z34;
            z19 = z15;
        } else {
            z17 = false;
            z18 = false;
            z19 = false;
        }
        j11 = j8 & 56;
        if (j11 != 0) {
            if (z8) {
                z22 = z10;
            } else {
                z22 = false;
            }
            z20 = z22;
        } else {
            z20 = false;
        }
        z21 = z16;
        if (j21 != 0) {
            com.facebook.appevents.c.z0(this.w, z13);
            kotlin.jvm.internal.m.i0(this.z, f2);
            com.facebook.appevents.c.z0(this.B, z12);
        }
        if (j9 != 0) {
            DlsTextView dlsTextView2 = this.w;
            dlsTextView2.getClass();
            in.swiggy.android.discovery.services.b0.r(dlsTextView2, str);
            if (this.y.m()) {
                ((androidx.databinding.z) this.y.b).N(225, qVar);
            }
            com.bumptech.glide.d.y0(this.z, str4);
            com.facebook.appevents.c.z0(this.z, z);
            this.z.setTextStyle(textStyle);
            this.A.setTextStyle(textStyle2);
            this.A.setTextColor(textColor2);
            in.swiggy.android.notificationkit.processors.b.j(this.A, str2);
            com.bumptech.glide.d.y0(this.B, spanned);
            this.B.setTextStyle(textStyle);
            com.bumptech.glide.d.y0(this.C, str3);
            this.C.setTextStyleV2(textStyleV2);
            com.facebook.appevents.c.z0(this.C, z21);
            com.facebook.appevents.c.z0(this.D, z21);
            com.bumptech.glide.d.y0(this.E, str4);
            com.facebook.appevents.c.e0(this.E, textColor3);
            in.swiggy.android.commons.utils.c.X(this.E, textStyleV4);
            kotlin.jvm.internal.m.j0(this.E, i2);
            com.facebook.appevents.c.z0(this.F, z9);
            if (androidx.databinding.z.p >= 4) {
                this.z.setContentDescription(str6);
                this.A.setContentDescription(str5);
                this.B.setContentDescription(str7);
            }
        }
        if (j10 != 0) {
            if (!this.x.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.x.f6552a, z19);
            }
            if (this.x.m()) {
                dealRushOfferDataModel2 = dealRushOfferDataModel;
                ((androidx.databinding.z) this.x.b).N(225, dealRushOfferDataModel2);
            } else {
                dealRushOfferDataModel2 = dealRushOfferDataModel;
            }
            if (!this.y.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.y.f6552a, z18);
            }
            if (!this.G.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.G.f6552a, z17);
            }
            if (this.G.m()) {
                ((androidx.databinding.z) this.G.b).N(225, dealRushOfferDataModel2);
            }
        }
        if ((j8 & j6) != 0) {
            in.swiggy.android.discovery.services.b0.Y(this.B, z2);
        }
        if (j11 != 0) {
            if (this.H.m()) {
                ((androidx.databinding.z) this.H.b).N(225, r0Var);
            }
            if (!this.H.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.H.f6552a, z20);
            }
        }
        zVar = (androidx.databinding.z) this.x.b;
        if (zVar != null) {
            zVar.h();
        }
        zVar2 = (androidx.databinding.z) this.y.b;
        if (zVar2 != null) {
            zVar2.h();
        }
        zVar3 = (androidx.databinding.z) this.G.b;
        if (zVar3 != null) {
            zVar3.h();
        }
        zVar4 = (androidx.databinding.z) this.H.b;
        if (zVar4 != null) {
            zVar4.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.J != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.J = 32L;
        }
        C();
    }
}
