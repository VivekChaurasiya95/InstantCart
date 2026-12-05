package in.swiggy.android.commonapp.databinding;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.feature.listing.sharecta.model.ShareCTA;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.view.SwiggyRoundImageView;

/* JADX INFO: loaded from: classes4.dex */
public final class l5 extends androidx.databinding.z {
    public final View A;
    public final DlsTextView B;
    public final DlsTextView C;
    public final LinearLayout D;
    public in.swiggy.android.discovery.splitpage.i E;
    public final ConstraintLayout F;
    public k5 G;
    public k5 H;
    public k5 I;
    public long J;
    public final AppCompatImageView w;
    public final SwiggyRoundImageView x;
    public final AppCompatImageView y;
    public final AppCompatImageView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l5(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 9, null, null);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[2];
        SwiggyRoundImageView swiggyRoundImageView = (SwiggyRoundImageView) objArrX[3];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[7];
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrX[8];
        View view2 = (View) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[6];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[5];
        LinearLayout linearLayout = (LinearLayout) objArrX[4];
        this.w = appCompatImageView;
        this.x = swiggyRoundImageView;
        this.y = appCompatImageView2;
        this.z = appCompatImageView3;
        this.A = view2;
        this.B = dlsTextView;
        this.C = dlsTextView2;
        this.D = linearLayout;
        this.J = -1L;
        appCompatImageView.setTag(null);
        swiggyRoundImageView.setTag(null);
        appCompatImageView2.setTag(null);
        appCompatImageView3.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.F = constraintLayout;
        constraintLayout.setTag(null);
        view2.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        linearLayout.setTag(null);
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
        this.E = (in.swiggy.android.discovery.splitpage.i) obj;
        synchronized (this) {
            this.J |= 16;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0167 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x0169  */
    /* JADX WARN: Code duplicated, block: B:60:0x0175  */
    /* JADX WARN: Code duplicated, block: B:63:0x017c  */
    /* JADX WARN: Code duplicated, block: B:64:0x017f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0188 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x018a  */
    /* JADX WARN: Code duplicated, block: B:71:0x0196  */
    /* JADX WARN: Code duplicated, block: B:74:0x019d  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:84:0x01be  */
    /* JADX WARN: Code duplicated, block: B:86:0x01eb  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        float f2;
        float f3;
        float fFloatValue;
        long j7;
        int i2;
        String str;
        TextUtils.TruncateAt truncateAt;
        boolean z;
        boolean z2;
        boolean z3;
        TextStyleV2 textStyleV2;
        k5 k5Var;
        int i3;
        k5 k5Var2;
        Drawable drawable;
        boolean z4;
        k5 k5Var3;
        int i4;
        boolean z5;
        int i5;
        String str2;
        TextColor textColor;
        TextStyleV2 textStyleV3;
        TextColor textColor2;
        String str3;
        float f4;
        Drawable drawable2;
        TextStyleV2 textStyleV4;
        k5 k5Var4;
        String str4;
        boolean z6;
        k5 k5Var5;
        float f5;
        boolean z7;
        boolean z8;
        boolean z9;
        int i6;
        ObservableField observableField;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        TextStyleV2 textStyleV5;
        k5 k5Var6;
        CTA cta;
        TextColor textColor3;
        boolean z10;
        String str5;
        TextColor textColor4;
        TextStyleV2 textStyleV6;
        String str6;
        ShareCTA shareCTA;
        synchronized (this) {
            j2 = this.J;
            this.J = 0L;
        }
        in.swiggy.android.discovery.splitpage.i iVar = this.E;
        long j8 = 63 & j2;
        long j9 = 48;
        float fFloatValue2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j8 != 0) {
            long j10 = j2 & 48;
            j3 = 56;
            if (j10 != 0) {
                if (iVar != null) {
                    String str7 = iVar.f42533d;
                    j4 = 52;
                    TextColor textColor5 = iVar.p;
                    int i7 = iVar.F;
                    j5 = 50;
                    fFloatValue2 = ((Number) iVar.C.getF87262a()).floatValue();
                    TextStyleV2 textStyleV7 = iVar.o;
                    String str8 = iVar.f42534e;
                    j6 = 49;
                    ShareCTA shareCTA2 = iVar.f42538i;
                    float fFloatValue3 = ((Number) iVar.D.getF87262a()).floatValue();
                    z6 = iVar.f42540k;
                    boolean z11 = iVar.f42539j;
                    CTA cta2 = iVar.f42536g;
                    TextColor textColor6 = iVar.r;
                    k5 k5Var7 = this.G;
                    if (k5Var7 == null) {
                        k5Var7 = new k5(2);
                        this.G = k5Var7;
                    }
                    k5Var7.b = iVar;
                    i2 = iVar.f42535f;
                    k5 k5Var8 = k5Var7;
                    fFloatValue = ((Number) iVar.E.getF87262a()).floatValue();
                    k5Var5 = this.H;
                    if (k5Var5 == null) {
                        k5Var5 = new k5(0);
                        this.H = k5Var5;
                    }
                    k5Var5.b = iVar;
                    k5 k5Var9 = this.I;
                    if (k5Var9 == null) {
                        k5Var9 = new k5(1);
                        this.I = k5Var9;
                    }
                    k5Var9.b = iVar;
                    truncateAt = iVar.G;
                    k5 k5Var10 = k5Var9;
                    textStyleV5 = iVar.q;
                    k5Var2 = k5Var8;
                    f4 = fFloatValue3;
                    shareCTA = shareCTA2;
                    str6 = str8;
                    textStyleV6 = textStyleV7;
                    i3 = i7;
                    textColor4 = textColor5;
                    str5 = str7;
                    z10 = z11;
                    textColor3 = textColor6;
                    cta = cta2;
                    k5Var6 = k5Var10;
                } else {
                    j4 = 52;
                    j5 = 50;
                    j6 = 49;
                    f4 = 0.0f;
                    fFloatValue = 0.0f;
                    k5Var2 = null;
                    textStyleV5 = null;
                    k5Var6 = null;
                    cta = null;
                    textColor3 = null;
                    z10 = false;
                    str5 = null;
                    textColor4 = null;
                    i3 = 0;
                    textStyleV6 = null;
                    str6 = null;
                    shareCTA = null;
                    z6 = false;
                    i2 = 0;
                    k5Var5 = null;
                    truncateAt = null;
                }
                if (j10 != 0) {
                    j2 |= z10 ? 128L : 64L;
                }
                boolean zIsEmpty = str6 != null ? str6.isEmpty() : false;
                z4 = shareCTA != null;
                Drawable drawableQ = z10 ? com.bumptech.glide.e.q(this.y.getContext(), in.swiggy.android.commonapp.g.bg_round_secondary) : null;
                z2 = cta != null;
                z3 = !zIsEmpty;
                k5Var4 = k5Var6;
                drawable2 = drawableQ;
                TextColor textColor7 = textColor3;
                textStyleV4 = textStyleV5;
                j2 = j2;
                f5 = fFloatValue2;
                str = str6;
                textStyleV3 = textStyleV6;
                textColor2 = textColor4;
                str4 = str5;
                textColor = textColor7;
            } else {
                j9 = 48;
                j4 = 52;
                j5 = 50;
                j6 = 49;
                f4 = 0.0f;
                fFloatValue = 0.0f;
                drawable2 = null;
                z2 = false;
                z3 = false;
                textStyleV4 = null;
                k5Var4 = null;
                textColor = null;
                str4 = null;
                i3 = 0;
                textColor2 = null;
                textStyleV3 = null;
                z4 = false;
                z6 = false;
                i2 = 0;
                k5Var5 = null;
                truncateAt = null;
                k5Var2 = null;
                f5 = 0.0f;
                str = null;
            }
            long j11 = j2;
            if ((j2 & j6) != 0) {
                ObservableBoolean observableBoolean = iVar != null ? iVar.H : null;
                z7 = false;
                R(0, observableBoolean);
                if (observableBoolean != null) {
                    z8 = observableBoolean.b;
                }
                if ((j11 & j5) != 0) {
                    if (iVar != null) {
                        observableInt2 = (ObservableInt) iVar.J.getF87262a();
                    } else {
                        observableInt2 = null;
                    }
                    z9 = z8;
                    R(1, observableInt2);
                    i6 = observableInt2 != null ? observableInt2.b : 0;
                    if ((j11 & j4) != 0) {
                        if (iVar != null) {
                            observableInt = (ObservableInt) iVar.L.getF87262a();
                        } else {
                            observableInt = null;
                        }
                        i4 = i6;
                        R(2, observableInt);
                        int i8 = observableInt != null ? observableInt.b : 0;
                        if ((j11 & 56) == 0) {
                            str3 = null;
                        } else {
                            if (iVar != null) {
                                observableField = (ObservableField) iVar.I.getF87262a();
                            } else {
                                observableField = null;
                            }
                            R(3, observableField);
                            if (observableField != null) {
                                str3 = (String) observableField.e();
                            } else {
                                str3 = null;
                            }
                        }
                        drawable = drawable2;
                        textStyleV2 = textStyleV4;
                        z = z6;
                        i5 = i8;
                        f2 = f5;
                        k5Var3 = k5Var4;
                        str2 = str4;
                        z5 = z9;
                        f3 = f4;
                        k5Var = k5Var5;
                        j7 = j11;
                    } else {
                        i4 = i6;
                    }
                    if ((j11 & 56) == 0) {
                        str3 = null;
                    } else {
                        if (iVar != null) {
                            observableField = (ObservableField) iVar.I.getF87262a();
                        } else {
                            observableField = null;
                        }
                        R(3, observableField);
                        if (observableField != null) {
                            str3 = (String) observableField.e();
                        } else {
                            str3 = null;
                        }
                    }
                    drawable = drawable2;
                    textStyleV2 = textStyleV4;
                    z = z6;
                    i5 = i8;
                    f2 = f5;
                    k5Var3 = k5Var4;
                    str2 = str4;
                    z5 = z9;
                    f3 = f4;
                    k5Var = k5Var5;
                    j7 = j11;
                } else {
                    z9 = z8;
                }
                if ((j11 & j4) != 0) {
                    if (iVar != null) {
                        observableInt = (ObservableInt) iVar.L.getF87262a();
                    } else {
                        observableInt = null;
                    }
                    i4 = i6;
                    R(2, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j11 & 56) == 0) {
                        str3 = null;
                    } else {
                        if (iVar != null) {
                            observableField = (ObservableField) iVar.I.getF87262a();
                        } else {
                            observableField = null;
                        }
                        R(3, observableField);
                        if (observableField != null) {
                            str3 = (String) observableField.e();
                        } else {
                            str3 = null;
                        }
                    }
                    drawable = drawable2;
                    textStyleV2 = textStyleV4;
                    z = z6;
                    i5 = i8;
                    f2 = f5;
                    k5Var3 = k5Var4;
                    str2 = str4;
                    z5 = z9;
                    f3 = f4;
                    k5Var = k5Var5;
                    j7 = j11;
                } else {
                    i4 = i6;
                }
                if ((j11 & 56) == 0) {
                    str3 = null;
                } else {
                    if (iVar != null) {
                        observableField = (ObservableField) iVar.I.getF87262a();
                    } else {
                        observableField = null;
                    }
                    R(3, observableField);
                    if (observableField != null) {
                        str3 = (String) observableField.e();
                    } else {
                        str3 = null;
                    }
                }
                drawable = drawable2;
                textStyleV2 = textStyleV4;
                z = z6;
                i5 = i8;
                f2 = f5;
                k5Var3 = k5Var4;
                str2 = str4;
                z5 = z9;
                f3 = f4;
                k5Var = k5Var5;
                j7 = j11;
            } else {
                z7 = false;
            }
            z8 = z7;
            if ((j11 & j5) != 0) {
                if (iVar != null) {
                    observableInt2 = (ObservableInt) iVar.J.getF87262a();
                } else {
                    observableInt2 = null;
                }
                z9 = z8;
                R(1, observableInt2);
                if (observableInt2 != null) {
                }
                if ((j11 & j4) != 0) {
                    if (iVar != null) {
                        observableInt = (ObservableInt) iVar.L.getF87262a();
                    } else {
                        observableInt = null;
                    }
                    i4 = i6;
                    R(2, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j11 & 56) == 0) {
                        str3 = null;
                    } else {
                        if (iVar != null) {
                            observableField = (ObservableField) iVar.I.getF87262a();
                        } else {
                            observableField = null;
                        }
                        R(3, observableField);
                        if (observableField != null) {
                            str3 = (String) observableField.e();
                        } else {
                            str3 = null;
                        }
                    }
                    drawable = drawable2;
                    textStyleV2 = textStyleV4;
                    z = z6;
                    i5 = i8;
                    f2 = f5;
                    k5Var3 = k5Var4;
                    str2 = str4;
                    z5 = z9;
                    f3 = f4;
                    k5Var = k5Var5;
                    j7 = j11;
                } else {
                    i4 = i6;
                }
                if ((j11 & 56) == 0) {
                    str3 = null;
                } else {
                    if (iVar != null) {
                        observableField = (ObservableField) iVar.I.getF87262a();
                    } else {
                        observableField = null;
                    }
                    R(3, observableField);
                    if (observableField != null) {
                        str3 = (String) observableField.e();
                    } else {
                        str3 = null;
                    }
                }
                drawable = drawable2;
                textStyleV2 = textStyleV4;
                z = z6;
                i5 = i8;
                f2 = f5;
                k5Var3 = k5Var4;
                str2 = str4;
                z5 = z9;
                f3 = f4;
                k5Var = k5Var5;
                j7 = j11;
            } else {
                z9 = z8;
            }
            if ((j11 & j4) != 0) {
                if (iVar != null) {
                    observableInt = (ObservableInt) iVar.L.getF87262a();
                } else {
                    observableInt = null;
                }
                i4 = i6;
                R(2, observableInt);
                if (observableInt != null) {
                }
                if ((j11 & 56) == 0) {
                    str3 = null;
                } else {
                    if (iVar != null) {
                        observableField = (ObservableField) iVar.I.getF87262a();
                    } else {
                        observableField = null;
                    }
                    R(3, observableField);
                    if (observableField != null) {
                        str3 = (String) observableField.e();
                    } else {
                        str3 = null;
                    }
                }
                drawable = drawable2;
                textStyleV2 = textStyleV4;
                z = z6;
                i5 = i8;
                f2 = f5;
                k5Var3 = k5Var4;
                str2 = str4;
                z5 = z9;
                f3 = f4;
                k5Var = k5Var5;
                j7 = j11;
            } else {
                i4 = i6;
            }
            if ((j11 & 56) == 0) {
                str3 = null;
            } else {
                if (iVar != null) {
                    observableField = (ObservableField) iVar.I.getF87262a();
                } else {
                    observableField = null;
                }
                R(3, observableField);
                if (observableField != null) {
                    str3 = (String) observableField.e();
                } else {
                    str3 = null;
                }
            }
            drawable = drawable2;
            textStyleV2 = textStyleV4;
            z = z6;
            i5 = i8;
            f2 = f5;
            k5Var3 = k5Var4;
            str2 = str4;
            z5 = z9;
            f3 = f4;
            k5Var = k5Var5;
            j7 = j11;
        } else {
            j9 = 48;
            j3 = 56;
            j4 = 52;
            j5 = 50;
            j6 = 49;
            f2 = 0.0f;
            f3 = 0.0f;
            fFloatValue = 0.0f;
            j7 = j2;
            i2 = 0;
            str = null;
            truncateAt = null;
            z = false;
            z2 = false;
            z3 = false;
            textStyleV2 = null;
            k5Var = null;
            i3 = 0;
            k5Var2 = null;
            drawable = null;
            z4 = false;
            k5Var3 = null;
            i4 = 0;
            z5 = false;
            i5 = 0;
            str2 = null;
            textColor = null;
            textStyleV3 = null;
            textColor2 = null;
            str3 = null;
        }
        if ((j7 & j9) != 0) {
            com.facebook.appevents.c.o0(this.w, k5Var);
            com.facebook.appevents.c.z0(this.w, z);
            com.facebook.appevents.c.o0(this.y, k5Var2);
            this.y.setBackground(drawable);
            com.facebook.appevents.c.z0(this.y, z2);
            com.facebook.appevents.c.o0(this.z, k5Var3);
            com.facebook.appevents.c.z0(this.z, z4);
            in.swiggy.android.network.interceptors.v.F(this.F, f2);
            in.swiggy.android.network.interceptors.v.A(this.F, f3);
            com.facebook.appevents.c.k0(this.A, i2);
            com.bumptech.glide.d.y0(this.B, str);
            com.facebook.appevents.c.z0(this.B, z3);
            this.B.setMaxLines(i3);
            this.B.setEllipsize(truncateAt);
            in.swiggy.android.widget.rxcards.viewmodels.rig.o.U(this.B, textStyleV2);
            com.facebook.appevents.c.e0(this.B, textColor);
            com.bumptech.glide.d.y0(this.C, str2);
            in.swiggy.android.widget.rxcards.viewmodels.rig.o.U(this.C, textStyleV3);
            com.facebook.appevents.c.e0(this.C, textColor2);
            in.swiggy.android.network.interceptors.v.C(this.D, fFloatValue);
        }
        if ((j7 & j4) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.X(this.w, i5);
        }
        if ((j7 & j6) != 0) {
            com.facebook.appevents.c.z0(this.x, z5);
        }
        if ((j7 & j3) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.x, str3);
        }
        if ((j7 & j5) != 0) {
            com.facebook.appevents.c.Y(this.A, i4);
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
