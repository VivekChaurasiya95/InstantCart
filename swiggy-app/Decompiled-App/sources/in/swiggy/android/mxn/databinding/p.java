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

/* JADX INFO: loaded from: classes6.dex */
public final class p extends androidx.databinding.z {
    public static final SparseIntArray Q;
    public final DlsTextView A;
    public final ImageView B;
    public final DlsTextView C;
    public final ConstraintLayout D;
    public final CardView E;
    public final ImageView F;
    public final ImageView G;
    public final ConstraintLayout H;
    public final DlsTextView I;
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
    public p(androidx.databinding.g gVar, View view) {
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
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[16];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[7];
        ImageView imageView4 = (ImageView) objArrX[6];
        DlsTextView dlsTextView6 = (DlsTextView) objArrX[5];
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
        this.I = dlsTextView4;
        this.J = dlsTextView5;
        this.K = imageView4;
        this.L = dlsTextView6;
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
        dlsTextView4.setTag(null);
        dlsTextView5.setTag(null);
        imageView4.setTag(null);
        dlsTextView6.setTag(null);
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

    /* JADX WARN: Code duplicated, block: B:122:0x02d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:127:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:129:0x02df  */
    /* JADX WARN: Code duplicated, block: B:130:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:133:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:135:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:137:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:140:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:143:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:146:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:149:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:156:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x01ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:69:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:74:0x01da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:77:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:80:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:83:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0201  */
    /* JADX WARN: Code duplicated, block: B:88:0x020a  */
    /* JADX WARN: Code duplicated, block: B:91:0x0215  */
    /* JADX WARN: Code duplicated, block: B:93:0x0240  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        String str;
        TextColor textColor;
        boolean z;
        boolean z2;
        String str2;
        String str3;
        int i2;
        String str4;
        int i3;
        String str5;
        in.swiggy.android.mxn.feature.discovery.viewmodels.b bVar;
        o oVar;
        boolean z3;
        TextColor textColor2;
        in.swiggy.android.dls.span.e eVar;
        in.swiggy.android.dls.span.e eVar2;
        in.swiggy.android.dls.span.e eVar3;
        int i4;
        String str6;
        boolean z4;
        boolean z5;
        boolean z6;
        String str7;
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
        boolean z19;
        int i5;
        int i6;
        boolean z20;
        int i7;
        boolean z21;
        boolean z22;
        boolean z23;
        int i8;
        boolean z24;
        boolean z25;
        String str8;
        String str9;
        in.swiggy.android.mxn.feature.discovery.viewmodels.b bVar2;
        boolean z26;
        boolean z27;
        long j9;
        in.swiggy.android.dls.span.e eVar4;
        int iF;
        int i9;
        ObservableField observableField;
        MutableLiveData mutableLiveData;
        Integer num;
        ObservableField observableField2;
        boolean z28;
        boolean z29;
        boolean z30;
        boolean z31;
        boolean z32;
        TextColor textColor3;
        String str10;
        String str11;
        String str12;
        String str13;
        o oVar2;
        String str14;
        TextColor textColor4;
        synchronized (this) {
            j2 = this.P;
            this.P = 0L;
        }
        in.swiggy.android.mxn.feature.discovery.viewmodels.d dVar = this.N;
        if ((63 & j2) != 0) {
            long j10 = j2 & 48;
            j4 = 56;
            if (j10 != 0) {
                if (dVar != null) {
                    String str15 = (String) dVar.L.getF87262a();
                    j5 = 52;
                    kotlin.properties.b bVar3 = dVar.p;
                    kotlin.reflect.k[] kVarArr = in.swiggy.android.mxn.feature.discovery.viewmodels.d.R;
                    j6 = 50;
                    boolean zBooleanValue = ((Boolean) bVar3.getValue(dVar, kVarArr[5])).booleanValue();
                    oVar2 = this.O;
                    if (oVar2 == null) {
                        oVar2 = new o(0);
                        this.O = oVar2;
                    }
                    oVar2.b = dVar;
                    str14 = (String) dVar.M.getF87262a();
                    j7 = 49;
                    textColor4 = (TextColor) dVar.x.getValue(dVar, kVarArr[6]);
                    z31 = dVar.t;
                    j8 = 8192;
                    z32 = dVar.v;
                    i6 = 3;
                    boolean z33 = dVar.r;
                    String str16 = (String) dVar.O.getF87262a();
                    i5 = 0;
                    String str17 = (String) dVar.f58734j.getF87262a();
                    String str18 = (String) dVar.o.getValue(dVar, kVarArr[4]);
                    boolean z34 = dVar.s;
                    str9 = str18;
                    boolean z35 = dVar.u;
                    bVar2 = dVar.D;
                    i8 = dVar.P;
                    str = (String) dVar.N.getF87262a();
                    z24 = z34;
                    TextColor textColor5 = (TextColor) dVar.f58735k.getValue(dVar, kVarArr[0]);
                    String str19 = (String) dVar.n.getValue(dVar, kVarArr[3]);
                    z30 = zBooleanValue;
                    str13 = str15;
                    z29 = z33;
                    str12 = str17;
                    str11 = str16;
                    str10 = str19;
                    textColor3 = textColor5;
                    z28 = z35;
                } else {
                    i5 = 0;
                    i6 = 3;
                    j5 = 52;
                    j6 = 50;
                    j7 = 49;
                    j8 = 8192;
                    z28 = false;
                    z29 = false;
                    z30 = false;
                    z31 = false;
                    z32 = false;
                    i8 = 0;
                    z24 = false;
                    textColor3 = null;
                    str10 = null;
                    str11 = null;
                    str12 = null;
                    str13 = null;
                    oVar2 = null;
                    str14 = null;
                    textColor4 = null;
                    str9 = null;
                    bVar2 = null;
                    str = null;
                }
                if (j10 != 0) {
                    j2 |= z30 ? 524288L : 262144L;
                }
                if ((j2 & 48) != 0) {
                    j2 |= z32 ? 33280L : 16640L;
                }
                if ((j2 & 48) != 0) {
                    j2 |= z24 ? 2176L : 1088L;
                }
                int i10 = z30 ? 8 : i5;
                boolean z36 = !z31;
                z23 = !z32;
                z25 = !z29;
                z9 = !z28;
                if ((j2 & 48) != 0) {
                    j2 |= !z32 ? 131072L : 65536L;
                }
                if ((j2 & 48) != 0) {
                    j2 = !z29 ? j2 | j8 : j2 | 4096;
                }
                String str20 = str10;
                z20 = z28;
                String str21 = str11;
                textColor = textColor3;
                j2 = j2;
                z26 = z31;
                z27 = z32;
                str8 = str14;
                textColor2 = textColor4;
                z22 = z36;
                oVar = oVar2;
                z21 = z29;
                str5 = str13;
                i7 = i10;
                str4 = str12;
                str2 = str20;
                str3 = str21;
            } else {
                i5 = 0;
                i6 = 3;
                j5 = 52;
                j6 = 50;
                j7 = 49;
                j8 = 8192;
                z20 = false;
                i7 = 0;
                z21 = false;
                z22 = false;
                z23 = false;
                i8 = 0;
                z24 = false;
                z25 = false;
                z9 = false;
                textColor = null;
                str2 = null;
                str3 = null;
                str4 = null;
                str5 = null;
                oVar = null;
                str8 = null;
                textColor2 = null;
                str9 = null;
                bVar2 = null;
                str = null;
                z26 = false;
                z27 = false;
            }
            if ((j2 & j7) != 0) {
                j9 = j2;
                ObservableField observableField3 = dVar != null ? dVar.A : null;
                R(i5, observableField3);
                eVar4 = observableField3 != null ? (in.swiggy.android.dls.span.e) observableField3.e() : null;
                if ((j9 & j6) != 0) {
                    if (dVar != null) {
                        observableField2 = dVar.z;
                    } else {
                        observableField2 = null;
                    }
                    eVar3 = eVar4;
                    R(1, observableField2);
                    in.swiggy.android.dls.span.e eVar5 = observableField2 != null ? (in.swiggy.android.dls.span.e) observableField2.e() : null;
                    if ((j9 & j5) != 0) {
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
                    if ((j9 & 56) != 0) {
                        if (dVar != null) {
                            observableField = dVar.B;
                            i9 = i6;
                        } else {
                            i9 = i6;
                            observableField = null;
                        }
                        R(i9, observableField);
                        eVar2 = observableField != null ? (in.swiggy.android.dls.span.e) observableField.e() : null;
                        z2 = z20;
                        z = z26;
                        z6 = z23;
                        z8 = z25;
                        str6 = str8;
                        z7 = z24;
                        z3 = z22;
                        str7 = str9;
                        bVar = bVar2;
                        z4 = z21;
                        i4 = iF;
                        eVar = eVar5;
                        i3 = i7;
                        i2 = i8;
                        z5 = z27;
                        j3 = j9;
                    } else {
                        iF = iF;
                    }
                    z2 = z20;
                    z = z26;
                    z6 = z23;
                    z8 = z25;
                    str6 = str8;
                    z7 = z24;
                    z3 = z22;
                    str7 = str9;
                    bVar = bVar2;
                    z4 = z21;
                    i4 = iF;
                    eVar = eVar5;
                    i3 = i7;
                    i2 = i8;
                    z5 = z27;
                    j3 = j9;
                } else {
                    eVar3 = eVar4;
                }
                if ((j9 & j5) != 0) {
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
                if ((j9 & 56) != 0) {
                    if (dVar != null) {
                        observableField = dVar.B;
                        i9 = i6;
                    } else {
                        i9 = i6;
                        observableField = null;
                    }
                    R(i9, observableField);
                    if (observableField != null) {
                    }
                    z2 = z20;
                    z = z26;
                    z6 = z23;
                    z8 = z25;
                    str6 = str8;
                    z7 = z24;
                    z3 = z22;
                    str7 = str9;
                    bVar = bVar2;
                    z4 = z21;
                    i4 = iF;
                    eVar = eVar5;
                    i3 = i7;
                    i2 = i8;
                    z5 = z27;
                    j3 = j9;
                } else {
                    iF = iF;
                }
                z2 = z20;
                z = z26;
                z6 = z23;
                z8 = z25;
                str6 = str8;
                z7 = z24;
                z3 = z22;
                str7 = str9;
                bVar = bVar2;
                z4 = z21;
                i4 = iF;
                eVar = eVar5;
                i3 = i7;
                i2 = i8;
                z5 = z27;
                j3 = j9;
            } else {
                j9 = j2;
            }
            if ((j9 & j6) != 0) {
                if (dVar != null) {
                    observableField2 = dVar.z;
                } else {
                    observableField2 = null;
                }
                eVar3 = eVar4;
                R(1, observableField2);
                if (observableField2 != null) {
                }
                if ((j9 & j5) != 0) {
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
                if ((j9 & 56) != 0) {
                    if (dVar != null) {
                        observableField = dVar.B;
                        i9 = i6;
                    } else {
                        i9 = i6;
                        observableField = null;
                    }
                    R(i9, observableField);
                    if (observableField != null) {
                    }
                    z2 = z20;
                    z = z26;
                    z6 = z23;
                    z8 = z25;
                    str6 = str8;
                    z7 = z24;
                    z3 = z22;
                    str7 = str9;
                    bVar = bVar2;
                    z4 = z21;
                    i4 = iF;
                    eVar = eVar5;
                    i3 = i7;
                    i2 = i8;
                    z5 = z27;
                    j3 = j9;
                } else {
                    iF = iF;
                }
                z2 = z20;
                z = z26;
                z6 = z23;
                z8 = z25;
                str6 = str8;
                z7 = z24;
                z3 = z22;
                str7 = str9;
                bVar = bVar2;
                z4 = z21;
                i4 = iF;
                eVar = eVar5;
                i3 = i7;
                i2 = i8;
                z5 = z27;
                j3 = j9;
            } else {
                eVar3 = eVar4;
            }
            if ((j9 & j5) != 0) {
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
            if ((j9 & 56) != 0) {
                if (dVar != null) {
                    observableField = dVar.B;
                    i9 = i6;
                } else {
                    i9 = i6;
                    observableField = null;
                }
                R(i9, observableField);
                if (observableField != null) {
                }
                z2 = z20;
                z = z26;
                z6 = z23;
                z8 = z25;
                str6 = str8;
                z7 = z24;
                z3 = z22;
                str7 = str9;
                bVar = bVar2;
                z4 = z21;
                i4 = iF;
                eVar = eVar5;
                i3 = i7;
                i2 = i8;
                z5 = z27;
                j3 = j9;
            } else {
                iF = iF;
            }
            z2 = z20;
            z = z26;
            z6 = z23;
            z8 = z25;
            str6 = str8;
            z7 = z24;
            z3 = z22;
            str7 = str9;
            bVar = bVar2;
            z4 = z21;
            i4 = iF;
            eVar = eVar5;
            i3 = i7;
            i2 = i8;
            z5 = z27;
            j3 = j9;
        } else {
            j3 = j2;
            j4 = 56;
            j5 = 52;
            j6 = 50;
            j7 = 49;
            j8 = 8192;
            str = null;
            textColor = null;
            z = false;
            z2 = false;
            str2 = null;
            str3 = null;
            i2 = 0;
            str4 = null;
            i3 = 0;
            str5 = null;
            bVar = null;
            oVar = null;
            z3 = false;
            textColor2 = null;
            eVar = null;
            eVar2 = null;
            eVar3 = null;
            i4 = 0;
            str6 = null;
            z4 = false;
            z5 = false;
            z6 = false;
            str7 = null;
            z7 = false;
            z8 = false;
            z9 = false;
        }
        long j11 = j3 & 48;
        if (j11 != 0) {
            boolean z37 = z7 ? z4 : false;
            z10 = z7 ? z8 : false;
            z11 = z37;
        } else {
            z10 = false;
            z11 = false;
        }
        boolean z38 = ((j3 & j8) == 0 || dVar == null) ? false : dVar.q;
        if ((j3 & 147968) != 0) {
            z12 = dVar != null ? dVar.w : false;
            z13 = (j3 & 512) != 0 ? !z12 : false;
            if (j11 != 0) {
                if (!z5) {
                    z13 = false;
                }
                if (!z8) {
                    z38 = false;
                }
                if (z5) {
                    z19 = true;
                } else {
                    z19 = z12;
                }
                if (!z6) {
                    z12 = false;
                }
                boolean z39 = z;
                z16 = z12;
                z15 = z13;
                z14 = z39;
                z18 = z38;
                z17 = z19;
            } else {
                z14 = z;
                z15 = false;
                z16 = false;
                z17 = false;
                z18 = false;
            }
            if (j11 != 0) {
                com.facebook.appevents.c.z0(this.w, z3);
                com.facebook.appevents.c.e0(this.w, textColor2);
                this.w.setText(str2);
                com.facebook.appevents.c.z0(this.x, z15);
                com.facebook.appevents.c.a0(this.x, textColor);
                com.facebook.appevents.c.z0(this.y, z17);
                com.facebook.appevents.c.o0(this.z, oVar);
                com.facebook.appevents.c.z0(this.A, z10);
                in.swiggy.android.mxn.bindingadapters.w.h(this.A, str4, bVar);
                com.facebook.appevents.c.z0(this.B, z16);
                androidx.camera.core.impl.utils.p.O(new ColorDrawable(i2), this.B, str);
                com.facebook.appevents.c.z0(this.C, z11);
                kotlin.jvm.internal.m.d(this.D, i3);
                com.facebook.appevents.c.a0(this.E, textColor);
                com.facebook.appevents.c.z0(this.F, z14);
                ImageView imageView = this.F;
                androidx.camera.core.impl.utils.p.O(com.bumptech.glide.e.q(imageView.getContext(), in.swiggy.dls.componentkit.f.dls_ck_del_free_20dp), imageView, str5);
                com.facebook.appevents.c.z0(this.G, z2);
                ImageView imageView2 = this.G;
                androidx.camera.core.impl.utils.p.O(com.bumptech.glide.e.q(imageView2.getContext(), in.swiggy.dls.componentkit.f.dls_ck_one_lite_orange_12dp), imageView2, str3);
                com.facebook.appevents.c.z0(this.H, z9);
                this.I.setText(str7);
                com.facebook.appevents.c.z0(this.J, z18);
                boolean z40 = z4;
                com.facebook.appevents.c.z0(this.K, z40);
                ImageView imageView3 = this.K;
                androidx.camera.core.impl.utils.p.O(com.bumptech.glide.e.q(imageView3.getContext(), in.swiggy.dls.componentkit.f.dls_ck_one_lite_orange_12dp), imageView3, str6);
                com.facebook.appevents.c.z0(this.L, z40);
                com.facebook.appevents.c.z0(this.M, z40);
            }
            if ((j3 & j5) != 0) {
                this.z.setBackgroundColor(i4);
            }
            if ((j3 & j7) != 0) {
                in.swiggy.android.dls.span.e eVar6 = eVar3;
                in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.A, eVar6);
                in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.C, eVar6);
            }
            if ((j3 & j4) != 0) {
                in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.J, eVar2);
            }
            if ((j3 & j6) != 0) {
                in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.L, eVar);
            }
        }
        z12 = false;
        if (j11 != 0) {
            if (!z5) {
                z13 = false;
            }
            if (!z8) {
                z38 = false;
            }
            if (z5) {
                z19 = true;
            } else {
                z19 = z12;
            }
            if (!z6) {
                z12 = false;
            }
            boolean z310 = z;
            z16 = z12;
            z15 = z13;
            z14 = z310;
            z18 = z38;
            z17 = z19;
        } else {
            z14 = z;
            z15 = false;
            z16 = false;
            z17 = false;
            z18 = false;
        }
        if (j11 != 0) {
            com.facebook.appevents.c.z0(this.w, z3);
            com.facebook.appevents.c.e0(this.w, textColor2);
            this.w.setText(str2);
            com.facebook.appevents.c.z0(this.x, z15);
            com.facebook.appevents.c.a0(this.x, textColor);
            com.facebook.appevents.c.z0(this.y, z17);
            com.facebook.appevents.c.o0(this.z, oVar);
            com.facebook.appevents.c.z0(this.A, z10);
            in.swiggy.android.mxn.bindingadapters.w.h(this.A, str4, bVar);
            com.facebook.appevents.c.z0(this.B, z16);
            androidx.camera.core.impl.utils.p.O(new ColorDrawable(i2), this.B, str);
            com.facebook.appevents.c.z0(this.C, z11);
            kotlin.jvm.internal.m.d(this.D, i3);
            com.facebook.appevents.c.a0(this.E, textColor);
            com.facebook.appevents.c.z0(this.F, z14);
            ImageView imageView4 = this.F;
            androidx.camera.core.impl.utils.p.O(com.bumptech.glide.e.q(imageView4.getContext(), in.swiggy.dls.componentkit.f.dls_ck_del_free_20dp), imageView4, str5);
            com.facebook.appevents.c.z0(this.G, z2);
            ImageView imageView5 = this.G;
            androidx.camera.core.impl.utils.p.O(com.bumptech.glide.e.q(imageView5.getContext(), in.swiggy.dls.componentkit.f.dls_ck_one_lite_orange_12dp), imageView5, str3);
            com.facebook.appevents.c.z0(this.H, z9);
            this.I.setText(str7);
            com.facebook.appevents.c.z0(this.J, z18);
            boolean z41 = z4;
            com.facebook.appevents.c.z0(this.K, z41);
            ImageView imageView6 = this.K;
            androidx.camera.core.impl.utils.p.O(com.bumptech.glide.e.q(imageView6.getContext(), in.swiggy.dls.componentkit.f.dls_ck_one_lite_orange_12dp), imageView6, str6);
            com.facebook.appevents.c.z0(this.L, z41);
            com.facebook.appevents.c.z0(this.M, z41);
        }
        if ((j3 & j5) != 0) {
            this.z.setBackgroundColor(i4);
        }
        if ((j3 & j7) != 0) {
            in.swiggy.android.dls.span.e eVar7 = eVar3;
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.A, eVar7);
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.C, eVar7);
        }
        if ((j3 & j4) != 0) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.J, eVar2);
        }
        if ((j3 & j6) != 0) {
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
