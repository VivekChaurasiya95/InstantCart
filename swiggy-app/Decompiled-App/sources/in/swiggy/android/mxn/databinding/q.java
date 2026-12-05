package in.swiggy.android.mxn.databinding;

import android.graphics.drawable.ColorDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.view.SwiggyTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class q extends androidx.databinding.z {
    public static final SparseIntArray Q;
    public final DlsTextView A;
    public final ImageView B;
    public final DlsTextView C;
    public final ConstraintLayout D;
    public final CardView E;
    public final ImageView F;
    public final ImageView G;
    public final ConstraintLayout H;
    public final SwiggyTextView I;
    public final DlsTextView J;
    public final ImageView K;
    public final DlsTextView L;
    public final ConstraintLayout M;
    public in.swiggy.android.mxn.feature.discovery.viewmodels.d N;
    public o O;
    public long P;
    public final DlsTextView w;
    public final CardView x;
    public final ConstraintLayout y;
    public final ConstraintLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Q = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.cardImage, 17);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 18, null, Q);
        DlsTextView dlsTextView = (DlsTextView) objArrX[14];
        CardView cardView = (CardView) objArrX[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[8];
        ImageView imageView = (ImageView) objArrX[3];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[9];
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrX[10];
        CardView cardView2 = (CardView) objArrX[15];
        ImageView imageView2 = (ImageView) objArrX[13];
        ImageView imageView3 = (ImageView) objArrX[11];
        ConstraintLayout constraintLayout4 = (ConstraintLayout) objArrX[12];
        SwiggyTextView swiggyTextView = (SwiggyTextView) objArrX[16];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[7];
        ImageView imageView4 = (ImageView) objArrX[6];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[5];
        ConstraintLayout constraintLayout5 = (ConstraintLayout) objArrX[4];
        this.w = dlsTextView;
        this.x = cardView;
        this.y = constraintLayout;
        this.z = constraintLayout2;
        this.A = dlsTextView2;
        this.B = imageView;
        this.C = dlsTextView3;
        this.D = constraintLayout3;
        this.E = cardView2;
        this.F = imageView2;
        this.G = imageView3;
        this.H = constraintLayout4;
        this.I = swiggyTextView;
        this.J = dlsTextView4;
        this.K = imageView4;
        this.L = dlsTextView5;
        this.M = constraintLayout5;
        this.P = -1L;
        dlsTextView.setTag(null);
        cardView.setTag(null);
        constraintLayout.setTag(null);
        constraintLayout2.setTag(null);
        dlsTextView2.setTag(null);
        imageView.setTag(null);
        dlsTextView3.setTag(null);
        constraintLayout3.setTag(null);
        cardView2.setTag(null);
        imageView2.setTag(null);
        imageView3.setTag(null);
        constraintLayout4.setTag(null);
        swiggyTextView.setTag(null);
        dlsTextView4.setTag(null);
        imageView4.setTag(null);
        dlsTextView5.setTag(null);
        constraintLayout5.setTag(null);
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
                this.P |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.P |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.P |= 4;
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
            this.P |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.N = (in.swiggy.android.mxn.feature.discovery.viewmodels.d) obj;
        synchronized (this) {
            this.P |= 16;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x02a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:117:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:118:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:120:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:121:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:123:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:125:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:128:0x037d  */
    /* JADX WARN: Code duplicated, block: B:131:0x038a  */
    /* JADX WARN: Code duplicated, block: B:134:0x039c  */
    /* JADX WARN: Code duplicated, block: B:137:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0195 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x0197  */
    /* JADX WARN: Code duplicated, block: B:62:0x019d  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:66:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:70:0x01b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:73:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:77:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:79:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:82:0x01da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:89:0x021d  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        String str;
        int i2;
        boolean z;
        String str2;
        boolean z2;
        String str3;
        String str4;
        boolean z3;
        String str5;
        boolean z4;
        TextColor textColor;
        o oVar;
        int i3;
        TextColor textColor2;
        in.swiggy.android.dls.span.e eVar;
        in.swiggy.android.dls.span.e eVar2;
        in.swiggy.android.dls.span.e eVar3;
        int i4;
        boolean z5;
        boolean z6;
        String str6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        int i5;
        int i6;
        boolean z19;
        boolean z20;
        boolean z21;
        int i7;
        boolean z22;
        boolean z23;
        String str7;
        String str8;
        String str9;
        boolean z24;
        boolean z25;
        long j8;
        in.swiggy.android.dls.span.e eVar4;
        int iF;
        int i8;
        ObservableField observableField;
        MutableLiveData mutableLiveData;
        Integer num;
        ObservableField observableField2;
        boolean z26;
        boolean z27;
        boolean z28;
        boolean z29;
        boolean z30;
        String str10;
        TextColor textColor3;
        String str11;
        String str12;
        String str13;
        o oVar2;
        String str14;
        TextColor textColor4;
        long j9;
        synchronized (this) {
            j2 = this.P;
            this.P = 0L;
        }
        in.swiggy.android.mxn.feature.discovery.viewmodels.d dVar = this.N;
        long j10 = 48;
        if ((63 & j2) != 0) {
            long j11 = j2 & 48;
            j3 = 56;
            if (j11 != 0) {
                if (dVar != null) {
                    String str15 = (String) dVar.L.getF87262a();
                    j4 = 52;
                    kotlin.properties.b bVar = dVar.p;
                    kotlin.reflect.k[] kVarArr = in.swiggy.android.mxn.feature.discovery.viewmodels.d.R;
                    j5 = 50;
                    boolean zBooleanValue = ((Boolean) bVar.getValue(dVar, kVarArr[5])).booleanValue();
                    oVar2 = this.O;
                    if (oVar2 == null) {
                        oVar2 = new o(1);
                        this.O = oVar2;
                    }
                    oVar2.b = dVar;
                    str14 = (String) dVar.M.getF87262a();
                    j6 = 49;
                    textColor4 = (TextColor) dVar.x.getValue(dVar, kVarArr[6]);
                    z29 = dVar.t;
                    z30 = dVar.v;
                    i5 = 3;
                    boolean z31 = dVar.r;
                    String str16 = (String) dVar.O.getF87262a();
                    i6 = 0;
                    String str17 = (String) dVar.o.getValue(dVar, kVarArr[4]);
                    boolean z32 = dVar.s;
                    boolean z33 = dVar.u;
                    i7 = dVar.P;
                    str9 = (String) dVar.N.getF87262a();
                    z22 = z32;
                    TextColor textColor5 = (TextColor) dVar.f58735k.getValue(dVar, kVarArr[0]);
                    String str18 = (String) dVar.n.getValue(dVar, kVarArr[3]);
                    z28 = zBooleanValue;
                    str13 = str15;
                    z27 = z31;
                    z26 = z33;
                    str12 = str16;
                    str11 = str18;
                    textColor3 = textColor5;
                    str10 = str17;
                } else {
                    i5 = 3;
                    j4 = 52;
                    j5 = 50;
                    j6 = 49;
                    i6 = 0;
                    z26 = false;
                    z27 = false;
                    z28 = false;
                    z29 = false;
                    z30 = false;
                    i7 = 0;
                    z22 = false;
                    str10 = null;
                    textColor3 = null;
                    str11 = null;
                    str12 = null;
                    str13 = null;
                    oVar2 = null;
                    str14 = null;
                    textColor4 = null;
                    str9 = null;
                }
                if (j11 != 0) {
                    j9 = j2 | (z28 ? 131072L : 65536L);
                } else {
                    j9 = j2;
                }
                if ((j9 & j10) != 0) {
                    j9 |= z30 ? 8704L : 4352L;
                }
                if ((j9 & j10) != 0) {
                    j9 |= z22 ? 2176L : 1088L;
                }
                int i9 = z28 ? 8 : i6;
                boolean z34 = !z29;
                z25 = !z30;
                z23 = !z27;
                z2 = !z26;
                if ((j9 & j10) != 0) {
                    j9 |= !z30 ? 32768L : 16384L;
                }
                String str19 = str11;
                str7 = str10;
                String str20 = str12;
                textColor = textColor3;
                j2 = j9;
                z21 = z29;
                z24 = z30;
                str8 = str14;
                textColor2 = textColor4;
                z20 = z34;
                oVar = oVar2;
                z19 = z27;
                str2 = str13;
                i2 = i9;
                z4 = z26;
                str = str19;
                str3 = str20;
            } else {
                j10 = 48;
                i5 = 3;
                j4 = 52;
                j5 = 50;
                j6 = 49;
                i6 = 0;
                i2 = 0;
                z4 = false;
                z19 = false;
                z20 = false;
                z21 = false;
                i7 = 0;
                z22 = false;
                z23 = false;
                z2 = false;
                str7 = null;
                textColor = null;
                str = null;
                str3 = null;
                str2 = null;
                oVar = null;
                str8 = null;
                textColor2 = null;
                str9 = null;
                z24 = false;
                z25 = false;
            }
            if ((j2 & j6) != 0) {
                j8 = j2;
                ObservableField observableField3 = dVar != null ? dVar.A : null;
                R(i6, observableField3);
                eVar4 = observableField3 != null ? (in.swiggy.android.dls.span.e) observableField3.e() : null;
                if ((j8 & j5) != 0) {
                    if (dVar != null) {
                        observableField2 = dVar.z;
                    } else {
                        observableField2 = null;
                    }
                    eVar3 = eVar4;
                    R(1, observableField2);
                    in.swiggy.android.dls.span.e eVar5 = observableField2 != null ? (in.swiggy.android.dls.span.e) observableField2.e() : null;
                    if ((j8 & j4) != 0) {
                        if (dVar != null) {
                            mutableLiveData = dVar.C;
                        } else {
                            mutableLiveData = null;
                        }
                        O(2, mutableLiveData);
                        if (mutableLiveData != null) {
                            num = (Integer) mutableLiveData.getValue();
                        } else {
                            num = null;
                        }
                        iF = androidx.databinding.z.F(num);
                    } else {
                        iF = 0;
                    }
                    if ((j8 & 56) != 0) {
                        if (dVar != null) {
                            observableField = dVar.B;
                            i8 = i5;
                        } else {
                            i8 = i5;
                            observableField = null;
                        }
                        R(i8, observableField);
                        if (observableField != null) {
                            z3 = z20;
                            eVar2 = (in.swiggy.android.dls.span.e) observableField.e();
                        }
                        str4 = str7;
                        z8 = z19;
                        z = z21;
                        str5 = str9;
                        z6 = z25;
                        i4 = iF;
                        eVar = eVar5;
                        boolean z35 = z22;
                        str6 = str8;
                        i3 = i7;
                        z5 = z24;
                        j7 = j8;
                        z9 = z23;
                        z7 = z35;
                    } else {
                        iF = iF;
                    }
                    z3 = z20;
                    eVar2 = null;
                    str4 = str7;
                    z8 = z19;
                    z = z21;
                    str5 = str9;
                    z6 = z25;
                    i4 = iF;
                    eVar = eVar5;
                    boolean z36 = z22;
                    str6 = str8;
                    i3 = i7;
                    z5 = z24;
                    j7 = j8;
                    z9 = z23;
                    z7 = z36;
                } else {
                    eVar3 = eVar4;
                }
                if ((j8 & j4) != 0) {
                    if (dVar != null) {
                        mutableLiveData = dVar.C;
                    } else {
                        mutableLiveData = null;
                    }
                    O(2, mutableLiveData);
                    if (mutableLiveData != null) {
                        num = (Integer) mutableLiveData.getValue();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                } else {
                    iF = 0;
                }
                if ((j8 & 56) != 0) {
                    if (dVar != null) {
                        observableField = dVar.B;
                        i8 = i5;
                    } else {
                        i8 = i5;
                        observableField = null;
                    }
                    R(i8, observableField);
                    if (observableField != null) {
                        z3 = z20;
                        eVar2 = (in.swiggy.android.dls.span.e) observableField.e();
                    }
                    str4 = str7;
                    z8 = z19;
                    z = z21;
                    str5 = str9;
                    z6 = z25;
                    i4 = iF;
                    eVar = eVar5;
                    boolean z37 = z22;
                    str6 = str8;
                    i3 = i7;
                    z5 = z24;
                    j7 = j8;
                    z9 = z23;
                    z7 = z37;
                } else {
                    iF = iF;
                }
                z3 = z20;
                eVar2 = null;
                str4 = str7;
                z8 = z19;
                z = z21;
                str5 = str9;
                z6 = z25;
                i4 = iF;
                eVar = eVar5;
                boolean z38 = z22;
                str6 = str8;
                i3 = i7;
                z5 = z24;
                j7 = j8;
                z9 = z23;
                z7 = z38;
            } else {
                j8 = j2;
            }
            if ((j8 & j5) != 0) {
                if (dVar != null) {
                    observableField2 = dVar.z;
                } else {
                    observableField2 = null;
                }
                eVar3 = eVar4;
                R(1, observableField2);
                if (observableField2 != null) {
                }
                if ((j8 & j4) != 0) {
                    if (dVar != null) {
                        mutableLiveData = dVar.C;
                    } else {
                        mutableLiveData = null;
                    }
                    O(2, mutableLiveData);
                    if (mutableLiveData != null) {
                        num = (Integer) mutableLiveData.getValue();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                } else {
                    iF = 0;
                }
                if ((j8 & 56) != 0) {
                    if (dVar != null) {
                        observableField = dVar.B;
                        i8 = i5;
                    } else {
                        i8 = i5;
                        observableField = null;
                    }
                    R(i8, observableField);
                    if (observableField != null) {
                        z3 = z20;
                        eVar2 = (in.swiggy.android.dls.span.e) observableField.e();
                    }
                    str4 = str7;
                    z8 = z19;
                    z = z21;
                    str5 = str9;
                    z6 = z25;
                    i4 = iF;
                    eVar = eVar5;
                    boolean z39 = z22;
                    str6 = str8;
                    i3 = i7;
                    z5 = z24;
                    j7 = j8;
                    z9 = z23;
                    z7 = z39;
                } else {
                    iF = iF;
                }
                z3 = z20;
                eVar2 = null;
                str4 = str7;
                z8 = z19;
                z = z21;
                str5 = str9;
                z6 = z25;
                i4 = iF;
                eVar = eVar5;
                boolean z310 = z22;
                str6 = str8;
                i3 = i7;
                z5 = z24;
                j7 = j8;
                z9 = z23;
                z7 = z310;
            } else {
                eVar3 = eVar4;
            }
            if ((j8 & j4) != 0) {
                if (dVar != null) {
                    mutableLiveData = dVar.C;
                } else {
                    mutableLiveData = null;
                }
                O(2, mutableLiveData);
                if (mutableLiveData != null) {
                    num = (Integer) mutableLiveData.getValue();
                } else {
                    num = null;
                }
                iF = androidx.databinding.z.F(num);
            } else {
                iF = 0;
            }
            if ((j8 & 56) != 0) {
                if (dVar != null) {
                    observableField = dVar.B;
                    i8 = i5;
                } else {
                    i8 = i5;
                    observableField = null;
                }
                R(i8, observableField);
                if (observableField != null) {
                    z3 = z20;
                    eVar2 = (in.swiggy.android.dls.span.e) observableField.e();
                }
                str4 = str7;
                z8 = z19;
                z = z21;
                str5 = str9;
                z6 = z25;
                i4 = iF;
                eVar = eVar5;
                boolean z311 = z22;
                str6 = str8;
                i3 = i7;
                z5 = z24;
                j7 = j8;
                z9 = z23;
                z7 = z311;
            } else {
                iF = iF;
            }
            z3 = z20;
            eVar2 = null;
            str4 = str7;
            z8 = z19;
            z = z21;
            str5 = str9;
            z6 = z25;
            i4 = iF;
            eVar = eVar5;
            boolean z312 = z22;
            str6 = str8;
            i3 = i7;
            z5 = z24;
            j7 = j8;
            z9 = z23;
            z7 = z312;
        } else {
            j10 = 48;
            j3 = 56;
            j4 = 52;
            j5 = 50;
            j6 = 49;
            j7 = j2;
            str = null;
            i2 = 0;
            z = false;
            str2 = null;
            z2 = false;
            str3 = null;
            str4 = null;
            z3 = false;
            str5 = null;
            z4 = false;
            textColor = null;
            oVar = null;
            i3 = 0;
            textColor2 = null;
            eVar = null;
            eVar2 = null;
            eVar3 = null;
            i4 = 0;
            z5 = false;
            z6 = false;
            str6 = null;
            z7 = false;
            z8 = false;
            z9 = false;
        }
        long j12 = j7 & j10;
        if (j12 != 0) {
            boolean z40 = z7 ? z8 : false;
            z10 = z7 ? z9 : false;
            z11 = z40;
        } else {
            z10 = false;
            z11 = false;
        }
        if ((j7 & 37376) != 0) {
            z12 = dVar != null ? dVar.w : false;
            z13 = (j7 & 512) != 0 ? !z12 : false;
            if (j12 != 0) {
                if (!z5) {
                    z13 = false;
                }
                if (z5) {
                    z17 = true;
                } else {
                    z17 = z12;
                }
                if (z6) {
                    z18 = z12;
                } else {
                    z18 = false;
                }
                z16 = z18;
                z14 = z13;
                z15 = z17;
            } else {
                z14 = false;
                z15 = false;
                z16 = false;
            }
            if (j12 != 0) {
                com.facebook.appevents.c.z0(this.w, z3);
                com.facebook.appevents.c.e0(this.w, textColor2);
                this.w.setText(str);
                com.facebook.appevents.c.a0(this.x, textColor);
                com.facebook.appevents.c.z0(this.x, z14);
                com.facebook.appevents.c.z0(this.y, z15);
                com.facebook.appevents.c.o0(this.z, oVar);
                com.facebook.appevents.c.z0(this.A, z10);
                com.facebook.appevents.c.z0(this.B, z16);
                androidx.camera.core.impl.utils.p.O(new ColorDrawable(i3), this.B, str5);
                com.facebook.appevents.c.z0(this.C, z11);
                kotlin.jvm.internal.m.d(this.D, i2);
                com.facebook.appevents.c.a0(this.E, textColor);
                com.facebook.appevents.c.z0(this.F, z);
                ImageView imageView = this.F;
                androidx.camera.core.impl.utils.p.O(com.bumptech.glide.e.q(imageView.getContext(), in.swiggy.dls.componentkit.f.dls_ck_del_free_20dp), imageView, str2);
                com.facebook.appevents.c.z0(this.G, z4);
                ImageView imageView2 = this.G;
                androidx.camera.core.impl.utils.p.O(com.bumptech.glide.e.q(imageView2.getContext(), in.swiggy.dls.componentkit.f.dls_ck_one_lite_orange_12dp), imageView2, str3);
                com.facebook.appevents.c.z0(this.H, z2);
                this.I.setText(str4);
                com.facebook.appevents.c.z0(this.J, z9);
                boolean z41 = z8;
                com.facebook.appevents.c.z0(this.K, z41);
                ImageView imageView3 = this.K;
                androidx.camera.core.impl.utils.p.O(com.bumptech.glide.e.q(imageView3.getContext(), in.swiggy.dls.componentkit.f.dls_ck_one_lite_orange_12dp), imageView3, str6);
                com.facebook.appevents.c.z0(this.L, z41);
                com.facebook.appevents.c.z0(this.M, z41);
            }
            if ((j7 & j4) != 0) {
                this.z.setBackgroundColor(i4);
            }
            if ((j7 & j6) != 0) {
                in.swiggy.android.dls.span.e eVar6 = eVar3;
                in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.A, eVar6);
                in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.C, eVar6);
            }
            if ((j7 & j3) != 0) {
                in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.J, eVar2);
            }
            if ((j7 & j5) != 0) {
                in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.L, eVar);
            }
        }
        z12 = false;
        if (j12 != 0) {
            if (!z5) {
                z13 = false;
            }
            if (z5) {
                z17 = true;
            } else {
                z17 = z12;
            }
            if (z6) {
                z18 = z12;
            } else {
                z18 = false;
            }
            z16 = z18;
            z14 = z13;
            z15 = z17;
        } else {
            z14 = false;
            z15 = false;
            z16 = false;
        }
        if (j12 != 0) {
            com.facebook.appevents.c.z0(this.w, z3);
            com.facebook.appevents.c.e0(this.w, textColor2);
            this.w.setText(str);
            com.facebook.appevents.c.a0(this.x, textColor);
            com.facebook.appevents.c.z0(this.x, z14);
            com.facebook.appevents.c.z0(this.y, z15);
            com.facebook.appevents.c.o0(this.z, oVar);
            com.facebook.appevents.c.z0(this.A, z10);
            com.facebook.appevents.c.z0(this.B, z16);
            androidx.camera.core.impl.utils.p.O(new ColorDrawable(i3), this.B, str5);
            com.facebook.appevents.c.z0(this.C, z11);
            kotlin.jvm.internal.m.d(this.D, i2);
            com.facebook.appevents.c.a0(this.E, textColor);
            com.facebook.appevents.c.z0(this.F, z);
            ImageView imageView4 = this.F;
            androidx.camera.core.impl.utils.p.O(com.bumptech.glide.e.q(imageView4.getContext(), in.swiggy.dls.componentkit.f.dls_ck_del_free_20dp), imageView4, str2);
            com.facebook.appevents.c.z0(this.G, z4);
            ImageView imageView5 = this.G;
            androidx.camera.core.impl.utils.p.O(com.bumptech.glide.e.q(imageView5.getContext(), in.swiggy.dls.componentkit.f.dls_ck_one_lite_orange_12dp), imageView5, str3);
            com.facebook.appevents.c.z0(this.H, z2);
            this.I.setText(str4);
            com.facebook.appevents.c.z0(this.J, z9);
            boolean z42 = z8;
            com.facebook.appevents.c.z0(this.K, z42);
            ImageView imageView6 = this.K;
            androidx.camera.core.impl.utils.p.O(com.bumptech.glide.e.q(imageView6.getContext(), in.swiggy.dls.componentkit.f.dls_ck_one_lite_orange_12dp), imageView6, str6);
            com.facebook.appevents.c.z0(this.L, z42);
            com.facebook.appevents.c.z0(this.M, z42);
        }
        if ((j7 & j4) != 0) {
            this.z.setBackgroundColor(i4);
        }
        if ((j7 & j6) != 0) {
            in.swiggy.android.dls.span.e eVar7 = eVar3;
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.A, eVar7);
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.C, eVar7);
        }
        if ((j7 & j3) != 0) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.J, eVar2);
        }
        if ((j7 & j5) != 0) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.L, eVar);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.P != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.P = 32L;
        }
        C();
    }
}
