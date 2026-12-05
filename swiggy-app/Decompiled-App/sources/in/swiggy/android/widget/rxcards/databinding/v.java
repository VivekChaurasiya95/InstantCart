package in.swiggy.android.widget.rxcards.databinding;

import android.graphics.drawable.Drawable;
import android.text.Html;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.RestaurantListItem;
import kotlin.text.StringsKt;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class v extends z {
    public final MaterialCardView A;
    public in.swiggy.android.widget.rxcards.viewmodels.p B;
    public final RelativeLayout C;
    public t D;
    public long E;
    public final View w;
    public final DLSLottieAnimationView x;
    public final DlsTextView y;
    public final RestaurantListItem z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(androidx.databinding.g gVar, View view) {
        super(15, view, gVar);
        Object[] objArrX = z.x(gVar, view, 6, null, null);
        View view2 = (View) objArrX[2];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[5];
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        RestaurantListItem restaurantListItem = (RestaurantListItem) objArrX[1];
        MaterialCardView materialCardView = (MaterialCardView) objArrX[0];
        this.w = view2;
        this.x = dLSLottieAnimationView;
        this.y = dlsTextView;
        this.z = restaurantListItem;
        this.A = materialCardView;
        this.E = -1L;
        view2.setTag(null);
        dLSLottieAnimationView.setTag(null);
        dlsTextView.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArrX[3];
        this.C = relativeLayout;
        relativeLayout.setTag(null);
        restaurantListItem.setTag(null);
        materialCardView.setTag(null);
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
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 16384;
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
        Z((in.swiggy.android.widget.rxcards.viewmodels.p) obj);
        return true;
    }

    public final void Z(in.swiggy.android.widget.rxcards.viewmodels.p pVar) {
        this.B = pVar;
        synchronized (this) {
            this.E |= 32768;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:103:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:104:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:108:0x01de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:110:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:113:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:114:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:117:0x01f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:120:0x0203  */
    /* JADX WARN: Code duplicated, block: B:123:0x020d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0210  */
    /* JADX WARN: Code duplicated, block: B:128:0x0219 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x021b  */
    /* JADX WARN: Code duplicated, block: B:130:0x021e  */
    /* JADX WARN: Code duplicated, block: B:133:0x0227  */
    /* JADX WARN: Code duplicated, block: B:136:0x0254  */
    /* JADX WARN: Code duplicated, block: B:156:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:64:0x0164 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x0166  */
    /* JADX WARN: Code duplicated, block: B:67:0x016b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0174  */
    /* JADX WARN: Code duplicated, block: B:71:0x0177  */
    /* JADX WARN: Code duplicated, block: B:75:0x0180 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x0182  */
    /* JADX WARN: Code duplicated, block: B:78:0x0187  */
    /* JADX WARN: Code duplicated, block: B:81:0x0190  */
    /* JADX WARN: Code duplicated, block: B:82:0x0193  */
    /* JADX WARN: Code duplicated, block: B:86:0x019c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x019e  */
    /* JADX WARN: Code duplicated, block: B:89:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:93:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:97:0x01be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x01c0  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        in.swiggy.dls.componentkit.restaurantlist.datamodels.m mVar;
        in.swiggy.android.feature.search.u uVar;
        t tVar;
        com.google.android.material.shape.o oVar;
        String str;
        Drawable drawable;
        String str2;
        Boolean bool;
        String str3;
        int iF;
        int i2;
        int i3;
        boolean z;
        boolean z2;
        float f2;
        float f3;
        float f4;
        boolean z3;
        int iIntValue;
        int i4;
        int i5;
        boolean z4;
        com.google.android.material.shape.o oVar2;
        int iF2;
        int iF3;
        Drawable drawable2;
        String str4;
        in.swiggy.android.feature.search.u uVar2;
        t tVar2;
        in.swiggy.dls.componentkit.restaurantlist.datamodels.m mVarF0;
        int iIntValue2;
        float f5;
        float f6;
        boolean z5;
        boolean z6;
        float f7;
        float f8;
        String str5;
        boolean z7;
        boolean z8;
        ObservableField observableField;
        ObservableInt observableInt;
        ObservableBoolean observableBoolean;
        ObservableFloat observableFloat;
        ObservableField observableField2;
        ObservableFloat observableFloat2;
        ObservableBoolean observableBoolean2;
        ObservableField observableField3;
        ObservableField observableField4;
        ObservableField observableField5;
        ObservableField observableField6;
        ObservableField observableField7;
        ObservableField observableField8;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        in.swiggy.android.widget.rxcards.viewmodels.p pVar = this.B;
        String str6 = null;
        if ((131071 & j2) != 0) {
            if ((j2 & 99241) != 0) {
                if (pVar != null) {
                    drawable2 = (Drawable) pVar.e2.getF87262a();
                    j3 = 114688;
                    observableField3 = pVar.X1;
                    observableField4 = pVar.b2;
                    j4 = 106496;
                    observableField5 = pVar.a2;
                    observableField6 = pVar.W1;
                    j5 = 102400;
                    observableField7 = pVar.Z1;
                    observableField8 = pVar.Y1;
                } else {
                    j3 = 114688;
                    j4 = 106496;
                    j5 = 102400;
                    drawable2 = null;
                    observableField3 = null;
                    observableField4 = null;
                    observableField5 = null;
                    observableField6 = null;
                    observableField7 = null;
                    observableField8 = null;
                }
                R(0, observableField3);
                j6 = 100352;
                R(3, observableField4);
                R(5, observableField5);
                R(7, observableField6);
                R(8, observableField7);
                R(9, observableField8);
                str3 = observableField3 != null ? (String) observableField3.e() : null;
                Integer num = observableField4 != null ? (Integer) observableField4.e() : null;
                Integer num2 = observableField5 != null ? (Integer) observableField5.e() : null;
                bool = observableField6 != null ? (Boolean) observableField6.e() : null;
                str4 = observableField7 != null ? (String) observableField7.e() : null;
                str2 = observableField8 != null ? (String) observableField8.e() : null;
                iF2 = z.F(num);
                iF3 = z.F(num2);
            } else {
                j3 = 114688;
                j4 = 106496;
                j5 = 102400;
                j6 = 100352;
                iF2 = 0;
                iF3 = 0;
                drawable2 = null;
                str3 = null;
                bool = null;
                str4 = null;
                str2 = null;
            }
            if ((j2 & 98306) == 0) {
                oVar = null;
            } else {
                ObservableField observableField9 = pVar != null ? pVar.Y : null;
                R(1, observableField9);
                if (observableField9 != null) {
                    oVar = (com.google.android.material.shape.o) observableField9.e();
                } else {
                    oVar = null;
                }
            }
            if ((j2 & 98304) == 0 || pVar == null) {
                uVar2 = null;
                tVar2 = null;
                mVarF0 = null;
                iIntValue2 = 0;
                z3 = false;
                iIntValue = 0;
            } else {
                z3 = pVar.f78007l;
                tVar2 = this.D;
                if (tVar2 == null) {
                    tVar2 = new t(1);
                    this.D = tVar2;
                }
                tVar2.b = pVar;
                uVar2 = pVar.B2;
                mVarF0 = pVar.F0();
                iIntValue = ((Number) pVar.V.getF87262a()).intValue();
                iIntValue2 = ((Number) pVar.U.getF87262a()).intValue();
            }
            if ((j2 & 98308) != 0) {
                ObservableFloat observableFloat3 = pVar != null ? pVar.Z : null;
                i3 = iIntValue2;
                R(2, observableFloat3);
                if (observableFloat3 != null) {
                    f5 = observableFloat3.b;
                }
                if ((j2 & 98320) != 0) {
                    if (pVar != null) {
                        observableBoolean2 = pVar.c0;
                    } else {
                        observableBoolean2 = null;
                    }
                    f6 = f5;
                    R(4, observableBoolean2);
                    z5 = observableBoolean2 != null ? observableBoolean2.b : false;
                    if ((j2 & 98368) != 0) {
                        if (pVar != null) {
                            observableFloat2 = pVar.p0;
                        } else {
                            observableFloat2 = null;
                        }
                        z6 = z5;
                        R(6, observableFloat2);
                        if (observableFloat2 != null) {
                            f7 = observableFloat2.b;
                        }
                        if ((j2 & 99328) != 0) {
                            if (pVar != null) {
                                observableField2 = pVar.c2;
                            } else {
                                observableField2 = null;
                            }
                            f8 = f7;
                            R(10, observableField2);
                            if (observableField2 != null) {
                                str5 = (String) observableField2.e();
                            }
                            if ((j2 & j6) != 0) {
                                if (pVar != null) {
                                    observableFloat = pVar.A0;
                                } else {
                                    observableFloat = null;
                                }
                                str6 = str5;
                                R(11, observableFloat);
                                if (observableFloat != null) {
                                    f3 = observableFloat.b;
                                }
                                if ((j2 & j5) == 0) {
                                    z7 = false;
                                } else {
                                    if (pVar != null) {
                                        observableBoolean = pVar.f2;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(12, observableBoolean);
                                    if (observableBoolean != null) {
                                        z7 = observableBoolean.b;
                                    } else {
                                        z7 = false;
                                    }
                                }
                                if ((j2 & j4) != 0) {
                                    if (pVar != null) {
                                        observableInt = (ObservableInt) pVar.i2.getF87262a();
                                    } else {
                                        observableInt = null;
                                    }
                                    z8 = z7;
                                    R(13, observableInt);
                                    i2 = observableInt != null ? observableInt.b : 0;
                                    if ((j2 & j3) != 0) {
                                        if (pVar != null) {
                                            observableField = pVar.d2;
                                        } else {
                                            observableField = null;
                                        }
                                        R(14, observableField);
                                        iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                                    } else {
                                        iF = 0;
                                    }
                                    uVar = uVar2;
                                    drawable = drawable2;
                                    f2 = f8;
                                    z = z8;
                                    i5 = iF2;
                                    f4 = f6;
                                    str = str4;
                                    tVar = tVar2;
                                    z2 = z6;
                                    i4 = iF3;
                                    mVar = mVarF0;
                                } else {
                                    z8 = z7;
                                }
                                if ((j2 & j3) != 0) {
                                    if (pVar != null) {
                                        observableField = pVar.d2;
                                    } else {
                                        observableField = null;
                                    }
                                    R(14, observableField);
                                    iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                                } else {
                                    iF = 0;
                                }
                                uVar = uVar2;
                                drawable = drawable2;
                                f2 = f8;
                                z = z8;
                                i5 = iF2;
                                f4 = f6;
                                str = str4;
                                tVar = tVar2;
                                z2 = z6;
                                i4 = iF3;
                                mVar = mVarF0;
                            } else {
                                str6 = str5;
                            }
                            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            if ((j2 & j5) == 0) {
                                z7 = false;
                            } else {
                                if (pVar != null) {
                                    observableBoolean = pVar.f2;
                                } else {
                                    observableBoolean = null;
                                }
                                R(12, observableBoolean);
                                if (observableBoolean != null) {
                                    z7 = observableBoolean.b;
                                } else {
                                    z7 = false;
                                }
                            }
                            if ((j2 & j4) != 0) {
                                if (pVar != null) {
                                    observableInt = (ObservableInt) pVar.i2.getF87262a();
                                } else {
                                    observableInt = null;
                                }
                                z8 = z7;
                                R(13, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j2 & j3) != 0) {
                                    if (pVar != null) {
                                        observableField = pVar.d2;
                                    } else {
                                        observableField = null;
                                    }
                                    R(14, observableField);
                                    iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                                } else {
                                    iF = 0;
                                }
                                uVar = uVar2;
                                drawable = drawable2;
                                f2 = f8;
                                z = z8;
                                i5 = iF2;
                                f4 = f6;
                                str = str4;
                                tVar = tVar2;
                                z2 = z6;
                                i4 = iF3;
                                mVar = mVarF0;
                            } else {
                                z8 = z7;
                            }
                            if ((j2 & j3) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.d2;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                            } else {
                                iF = 0;
                            }
                            uVar = uVar2;
                            drawable = drawable2;
                            f2 = f8;
                            z = z8;
                            i5 = iF2;
                            f4 = f6;
                            str = str4;
                            tVar = tVar2;
                            z2 = z6;
                            i4 = iF3;
                            mVar = mVarF0;
                        } else {
                            f8 = f7;
                        }
                        str5 = null;
                        if ((j2 & j6) != 0) {
                            if (pVar != null) {
                                observableFloat = pVar.A0;
                            } else {
                                observableFloat = null;
                            }
                            str6 = str5;
                            R(11, observableFloat);
                            if (observableFloat != null) {
                                f3 = observableFloat.b;
                            }
                            if ((j2 & j5) == 0) {
                                z7 = false;
                            } else {
                                if (pVar != null) {
                                    observableBoolean = pVar.f2;
                                } else {
                                    observableBoolean = null;
                                }
                                R(12, observableBoolean);
                                if (observableBoolean != null) {
                                    z7 = observableBoolean.b;
                                } else {
                                    z7 = false;
                                }
                            }
                            if ((j2 & j4) != 0) {
                                if (pVar != null) {
                                    observableInt = (ObservableInt) pVar.i2.getF87262a();
                                } else {
                                    observableInt = null;
                                }
                                z8 = z7;
                                R(13, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j2 & j3) != 0) {
                                    if (pVar != null) {
                                        observableField = pVar.d2;
                                    } else {
                                        observableField = null;
                                    }
                                    R(14, observableField);
                                    iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                                } else {
                                    iF = 0;
                                }
                                uVar = uVar2;
                                drawable = drawable2;
                                f2 = f8;
                                z = z8;
                                i5 = iF2;
                                f4 = f6;
                                str = str4;
                                tVar = tVar2;
                                z2 = z6;
                                i4 = iF3;
                                mVar = mVarF0;
                            } else {
                                z8 = z7;
                            }
                            if ((j2 & j3) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.d2;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                            } else {
                                iF = 0;
                            }
                            uVar = uVar2;
                            drawable = drawable2;
                            f2 = f8;
                            z = z8;
                            i5 = iF2;
                            f4 = f6;
                            str = str4;
                            tVar = tVar2;
                            z2 = z6;
                            i4 = iF3;
                            mVar = mVarF0;
                        } else {
                            str6 = str5;
                        }
                        f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        if ((j2 & j5) == 0) {
                            z7 = false;
                        } else {
                            if (pVar != null) {
                                observableBoolean = pVar.f2;
                            } else {
                                observableBoolean = null;
                            }
                            R(12, observableBoolean);
                            if (observableBoolean != null) {
                                z7 = observableBoolean.b;
                            } else {
                                z7 = false;
                            }
                        }
                        if ((j2 & j4) != 0) {
                            if (pVar != null) {
                                observableInt = (ObservableInt) pVar.i2.getF87262a();
                            } else {
                                observableInt = null;
                            }
                            z8 = z7;
                            R(13, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j2 & j3) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.d2;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                            } else {
                                iF = 0;
                            }
                            uVar = uVar2;
                            drawable = drawable2;
                            f2 = f8;
                            z = z8;
                            i5 = iF2;
                            f4 = f6;
                            str = str4;
                            tVar = tVar2;
                            z2 = z6;
                            i4 = iF3;
                            mVar = mVarF0;
                        } else {
                            z8 = z7;
                        }
                        if ((j2 & j3) != 0) {
                            if (pVar != null) {
                                observableField = pVar.d2;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                        } else {
                            iF = 0;
                        }
                        uVar = uVar2;
                        drawable = drawable2;
                        f2 = f8;
                        z = z8;
                        i5 = iF2;
                        f4 = f6;
                        str = str4;
                        tVar = tVar2;
                        z2 = z6;
                        i4 = iF3;
                        mVar = mVarF0;
                    } else {
                        z6 = z5;
                    }
                    f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    if ((j2 & 99328) != 0) {
                        if (pVar != null) {
                            observableField2 = pVar.c2;
                        } else {
                            observableField2 = null;
                        }
                        f8 = f7;
                        R(10, observableField2);
                        if (observableField2 != null) {
                            str5 = (String) observableField2.e();
                        }
                        if ((j2 & j6) != 0) {
                            if (pVar != null) {
                                observableFloat = pVar.A0;
                            } else {
                                observableFloat = null;
                            }
                            str6 = str5;
                            R(11, observableFloat);
                            if (observableFloat != null) {
                                f3 = observableFloat.b;
                            }
                            if ((j2 & j5) == 0) {
                                z7 = false;
                            } else {
                                if (pVar != null) {
                                    observableBoolean = pVar.f2;
                                } else {
                                    observableBoolean = null;
                                }
                                R(12, observableBoolean);
                                if (observableBoolean != null) {
                                    z7 = observableBoolean.b;
                                } else {
                                    z7 = false;
                                }
                            }
                            if ((j2 & j4) != 0) {
                                if (pVar != null) {
                                    observableInt = (ObservableInt) pVar.i2.getF87262a();
                                } else {
                                    observableInt = null;
                                }
                                z8 = z7;
                                R(13, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j2 & j3) != 0) {
                                    if (pVar != null) {
                                        observableField = pVar.d2;
                                    } else {
                                        observableField = null;
                                    }
                                    R(14, observableField);
                                    iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                                } else {
                                    iF = 0;
                                }
                                uVar = uVar2;
                                drawable = drawable2;
                                f2 = f8;
                                z = z8;
                                i5 = iF2;
                                f4 = f6;
                                str = str4;
                                tVar = tVar2;
                                z2 = z6;
                                i4 = iF3;
                                mVar = mVarF0;
                            } else {
                                z8 = z7;
                            }
                            if ((j2 & j3) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.d2;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                            } else {
                                iF = 0;
                            }
                            uVar = uVar2;
                            drawable = drawable2;
                            f2 = f8;
                            z = z8;
                            i5 = iF2;
                            f4 = f6;
                            str = str4;
                            tVar = tVar2;
                            z2 = z6;
                            i4 = iF3;
                            mVar = mVarF0;
                        } else {
                            str6 = str5;
                        }
                        f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        if ((j2 & j5) == 0) {
                            z7 = false;
                        } else {
                            if (pVar != null) {
                                observableBoolean = pVar.f2;
                            } else {
                                observableBoolean = null;
                            }
                            R(12, observableBoolean);
                            if (observableBoolean != null) {
                                z7 = observableBoolean.b;
                            } else {
                                z7 = false;
                            }
                        }
                        if ((j2 & j4) != 0) {
                            if (pVar != null) {
                                observableInt = (ObservableInt) pVar.i2.getF87262a();
                            } else {
                                observableInt = null;
                            }
                            z8 = z7;
                            R(13, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j2 & j3) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.d2;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                            } else {
                                iF = 0;
                            }
                            uVar = uVar2;
                            drawable = drawable2;
                            f2 = f8;
                            z = z8;
                            i5 = iF2;
                            f4 = f6;
                            str = str4;
                            tVar = tVar2;
                            z2 = z6;
                            i4 = iF3;
                            mVar = mVarF0;
                        } else {
                            z8 = z7;
                        }
                        if ((j2 & j3) != 0) {
                            if (pVar != null) {
                                observableField = pVar.d2;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                        } else {
                            iF = 0;
                        }
                        uVar = uVar2;
                        drawable = drawable2;
                        f2 = f8;
                        z = z8;
                        i5 = iF2;
                        f4 = f6;
                        str = str4;
                        tVar = tVar2;
                        z2 = z6;
                        i4 = iF3;
                        mVar = mVarF0;
                    } else {
                        f8 = f7;
                    }
                    str5 = null;
                    if ((j2 & j6) != 0) {
                        if (pVar != null) {
                            observableFloat = pVar.A0;
                        } else {
                            observableFloat = null;
                        }
                        str6 = str5;
                        R(11, observableFloat);
                        if (observableFloat != null) {
                            f3 = observableFloat.b;
                        }
                        if ((j2 & j5) == 0) {
                            z7 = false;
                        } else {
                            if (pVar != null) {
                                observableBoolean = pVar.f2;
                            } else {
                                observableBoolean = null;
                            }
                            R(12, observableBoolean);
                            if (observableBoolean != null) {
                                z7 = observableBoolean.b;
                            } else {
                                z7 = false;
                            }
                        }
                        if ((j2 & j4) != 0) {
                            if (pVar != null) {
                                observableInt = (ObservableInt) pVar.i2.getF87262a();
                            } else {
                                observableInt = null;
                            }
                            z8 = z7;
                            R(13, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j2 & j3) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.d2;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                            } else {
                                iF = 0;
                            }
                            uVar = uVar2;
                            drawable = drawable2;
                            f2 = f8;
                            z = z8;
                            i5 = iF2;
                            f4 = f6;
                            str = str4;
                            tVar = tVar2;
                            z2 = z6;
                            i4 = iF3;
                            mVar = mVarF0;
                        } else {
                            z8 = z7;
                        }
                        if ((j2 & j3) != 0) {
                            if (pVar != null) {
                                observableField = pVar.d2;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                        } else {
                            iF = 0;
                        }
                        uVar = uVar2;
                        drawable = drawable2;
                        f2 = f8;
                        z = z8;
                        i5 = iF2;
                        f4 = f6;
                        str = str4;
                        tVar = tVar2;
                        z2 = z6;
                        i4 = iF3;
                        mVar = mVarF0;
                    } else {
                        str6 = str5;
                    }
                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    if ((j2 & j5) == 0) {
                        z7 = false;
                    } else {
                        if (pVar != null) {
                            observableBoolean = pVar.f2;
                        } else {
                            observableBoolean = null;
                        }
                        R(12, observableBoolean);
                        if (observableBoolean != null) {
                            z7 = observableBoolean.b;
                        } else {
                            z7 = false;
                        }
                    }
                    if ((j2 & j4) != 0) {
                        if (pVar != null) {
                            observableInt = (ObservableInt) pVar.i2.getF87262a();
                        } else {
                            observableInt = null;
                        }
                        z8 = z7;
                        R(13, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j2 & j3) != 0) {
                            if (pVar != null) {
                                observableField = pVar.d2;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                        } else {
                            iF = 0;
                        }
                        uVar = uVar2;
                        drawable = drawable2;
                        f2 = f8;
                        z = z8;
                        i5 = iF2;
                        f4 = f6;
                        str = str4;
                        tVar = tVar2;
                        z2 = z6;
                        i4 = iF3;
                        mVar = mVarF0;
                    } else {
                        z8 = z7;
                    }
                    if ((j2 & j3) != 0) {
                        if (pVar != null) {
                            observableField = pVar.d2;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                    } else {
                        iF = 0;
                    }
                    uVar = uVar2;
                    drawable = drawable2;
                    f2 = f8;
                    z = z8;
                    i5 = iF2;
                    f4 = f6;
                    str = str4;
                    tVar = tVar2;
                    z2 = z6;
                    i4 = iF3;
                    mVar = mVarF0;
                } else {
                    f6 = f5;
                }
                if ((j2 & 98368) != 0) {
                    if (pVar != null) {
                        observableFloat2 = pVar.p0;
                    } else {
                        observableFloat2 = null;
                    }
                    z6 = z5;
                    R(6, observableFloat2);
                    if (observableFloat2 != null) {
                        f7 = observableFloat2.b;
                    }
                    if ((j2 & 99328) != 0) {
                        if (pVar != null) {
                            observableField2 = pVar.c2;
                        } else {
                            observableField2 = null;
                        }
                        f8 = f7;
                        R(10, observableField2);
                        if (observableField2 != null) {
                            str5 = (String) observableField2.e();
                        }
                        if ((j2 & j6) != 0) {
                            if (pVar != null) {
                                observableFloat = pVar.A0;
                            } else {
                                observableFloat = null;
                            }
                            str6 = str5;
                            R(11, observableFloat);
                            if (observableFloat != null) {
                                f3 = observableFloat.b;
                            }
                            if ((j2 & j5) == 0) {
                                z7 = false;
                            } else {
                                if (pVar != null) {
                                    observableBoolean = pVar.f2;
                                } else {
                                    observableBoolean = null;
                                }
                                R(12, observableBoolean);
                                if (observableBoolean != null) {
                                    z7 = observableBoolean.b;
                                } else {
                                    z7 = false;
                                }
                            }
                            if ((j2 & j4) != 0) {
                                if (pVar != null) {
                                    observableInt = (ObservableInt) pVar.i2.getF87262a();
                                } else {
                                    observableInt = null;
                                }
                                z8 = z7;
                                R(13, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j2 & j3) != 0) {
                                    if (pVar != null) {
                                        observableField = pVar.d2;
                                    } else {
                                        observableField = null;
                                    }
                                    R(14, observableField);
                                    iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                                } else {
                                    iF = 0;
                                }
                                uVar = uVar2;
                                drawable = drawable2;
                                f2 = f8;
                                z = z8;
                                i5 = iF2;
                                f4 = f6;
                                str = str4;
                                tVar = tVar2;
                                z2 = z6;
                                i4 = iF3;
                                mVar = mVarF0;
                            } else {
                                z8 = z7;
                            }
                            if ((j2 & j3) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.d2;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                            } else {
                                iF = 0;
                            }
                            uVar = uVar2;
                            drawable = drawable2;
                            f2 = f8;
                            z = z8;
                            i5 = iF2;
                            f4 = f6;
                            str = str4;
                            tVar = tVar2;
                            z2 = z6;
                            i4 = iF3;
                            mVar = mVarF0;
                        } else {
                            str6 = str5;
                        }
                        f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        if ((j2 & j5) == 0) {
                            z7 = false;
                        } else {
                            if (pVar != null) {
                                observableBoolean = pVar.f2;
                            } else {
                                observableBoolean = null;
                            }
                            R(12, observableBoolean);
                            if (observableBoolean != null) {
                                z7 = observableBoolean.b;
                            } else {
                                z7 = false;
                            }
                        }
                        if ((j2 & j4) != 0) {
                            if (pVar != null) {
                                observableInt = (ObservableInt) pVar.i2.getF87262a();
                            } else {
                                observableInt = null;
                            }
                            z8 = z7;
                            R(13, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j2 & j3) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.d2;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                            } else {
                                iF = 0;
                            }
                            uVar = uVar2;
                            drawable = drawable2;
                            f2 = f8;
                            z = z8;
                            i5 = iF2;
                            f4 = f6;
                            str = str4;
                            tVar = tVar2;
                            z2 = z6;
                            i4 = iF3;
                            mVar = mVarF0;
                        } else {
                            z8 = z7;
                        }
                        if ((j2 & j3) != 0) {
                            if (pVar != null) {
                                observableField = pVar.d2;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                        } else {
                            iF = 0;
                        }
                        uVar = uVar2;
                        drawable = drawable2;
                        f2 = f8;
                        z = z8;
                        i5 = iF2;
                        f4 = f6;
                        str = str4;
                        tVar = tVar2;
                        z2 = z6;
                        i4 = iF3;
                        mVar = mVarF0;
                    } else {
                        f8 = f7;
                    }
                    str5 = null;
                    if ((j2 & j6) != 0) {
                        if (pVar != null) {
                            observableFloat = pVar.A0;
                        } else {
                            observableFloat = null;
                        }
                        str6 = str5;
                        R(11, observableFloat);
                        if (observableFloat != null) {
                            f3 = observableFloat.b;
                        }
                        if ((j2 & j5) == 0) {
                            z7 = false;
                        } else {
                            if (pVar != null) {
                                observableBoolean = pVar.f2;
                            } else {
                                observableBoolean = null;
                            }
                            R(12, observableBoolean);
                            if (observableBoolean != null) {
                                z7 = observableBoolean.b;
                            } else {
                                z7 = false;
                            }
                        }
                        if ((j2 & j4) != 0) {
                            if (pVar != null) {
                                observableInt = (ObservableInt) pVar.i2.getF87262a();
                            } else {
                                observableInt = null;
                            }
                            z8 = z7;
                            R(13, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j2 & j3) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.d2;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                            } else {
                                iF = 0;
                            }
                            uVar = uVar2;
                            drawable = drawable2;
                            f2 = f8;
                            z = z8;
                            i5 = iF2;
                            f4 = f6;
                            str = str4;
                            tVar = tVar2;
                            z2 = z6;
                            i4 = iF3;
                            mVar = mVarF0;
                        } else {
                            z8 = z7;
                        }
                        if ((j2 & j3) != 0) {
                            if (pVar != null) {
                                observableField = pVar.d2;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                        } else {
                            iF = 0;
                        }
                        uVar = uVar2;
                        drawable = drawable2;
                        f2 = f8;
                        z = z8;
                        i5 = iF2;
                        f4 = f6;
                        str = str4;
                        tVar = tVar2;
                        z2 = z6;
                        i4 = iF3;
                        mVar = mVarF0;
                    } else {
                        str6 = str5;
                    }
                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    if ((j2 & j5) == 0) {
                        z7 = false;
                    } else {
                        if (pVar != null) {
                            observableBoolean = pVar.f2;
                        } else {
                            observableBoolean = null;
                        }
                        R(12, observableBoolean);
                        if (observableBoolean != null) {
                            z7 = observableBoolean.b;
                        } else {
                            z7 = false;
                        }
                    }
                    if ((j2 & j4) != 0) {
                        if (pVar != null) {
                            observableInt = (ObservableInt) pVar.i2.getF87262a();
                        } else {
                            observableInt = null;
                        }
                        z8 = z7;
                        R(13, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j2 & j3) != 0) {
                            if (pVar != null) {
                                observableField = pVar.d2;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                        } else {
                            iF = 0;
                        }
                        uVar = uVar2;
                        drawable = drawable2;
                        f2 = f8;
                        z = z8;
                        i5 = iF2;
                        f4 = f6;
                        str = str4;
                        tVar = tVar2;
                        z2 = z6;
                        i4 = iF3;
                        mVar = mVarF0;
                    } else {
                        z8 = z7;
                    }
                    if ((j2 & j3) != 0) {
                        if (pVar != null) {
                            observableField = pVar.d2;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                    } else {
                        iF = 0;
                    }
                    uVar = uVar2;
                    drawable = drawable2;
                    f2 = f8;
                    z = z8;
                    i5 = iF2;
                    f4 = f6;
                    str = str4;
                    tVar = tVar2;
                    z2 = z6;
                    i4 = iF3;
                    mVar = mVarF0;
                } else {
                    z6 = z5;
                }
                f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if ((j2 & 99328) != 0) {
                    if (pVar != null) {
                        observableField2 = pVar.c2;
                    } else {
                        observableField2 = null;
                    }
                    f8 = f7;
                    R(10, observableField2);
                    if (observableField2 != null) {
                        str5 = (String) observableField2.e();
                    }
                    if ((j2 & j6) != 0) {
                        if (pVar != null) {
                            observableFloat = pVar.A0;
                        } else {
                            observableFloat = null;
                        }
                        str6 = str5;
                        R(11, observableFloat);
                        if (observableFloat != null) {
                            f3 = observableFloat.b;
                        }
                        if ((j2 & j5) == 0) {
                            z7 = false;
                        } else {
                            if (pVar != null) {
                                observableBoolean = pVar.f2;
                            } else {
                                observableBoolean = null;
                            }
                            R(12, observableBoolean);
                            if (observableBoolean != null) {
                                z7 = observableBoolean.b;
                            } else {
                                z7 = false;
                            }
                        }
                        if ((j2 & j4) != 0) {
                            if (pVar != null) {
                                observableInt = (ObservableInt) pVar.i2.getF87262a();
                            } else {
                                observableInt = null;
                            }
                            z8 = z7;
                            R(13, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j2 & j3) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.d2;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                            } else {
                                iF = 0;
                            }
                            uVar = uVar2;
                            drawable = drawable2;
                            f2 = f8;
                            z = z8;
                            i5 = iF2;
                            f4 = f6;
                            str = str4;
                            tVar = tVar2;
                            z2 = z6;
                            i4 = iF3;
                            mVar = mVarF0;
                        } else {
                            z8 = z7;
                        }
                        if ((j2 & j3) != 0) {
                            if (pVar != null) {
                                observableField = pVar.d2;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                        } else {
                            iF = 0;
                        }
                        uVar = uVar2;
                        drawable = drawable2;
                        f2 = f8;
                        z = z8;
                        i5 = iF2;
                        f4 = f6;
                        str = str4;
                        tVar = tVar2;
                        z2 = z6;
                        i4 = iF3;
                        mVar = mVarF0;
                    } else {
                        str6 = str5;
                    }
                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    if ((j2 & j5) == 0) {
                        z7 = false;
                    } else {
                        if (pVar != null) {
                            observableBoolean = pVar.f2;
                        } else {
                            observableBoolean = null;
                        }
                        R(12, observableBoolean);
                        if (observableBoolean != null) {
                            z7 = observableBoolean.b;
                        } else {
                            z7 = false;
                        }
                    }
                    if ((j2 & j4) != 0) {
                        if (pVar != null) {
                            observableInt = (ObservableInt) pVar.i2.getF87262a();
                        } else {
                            observableInt = null;
                        }
                        z8 = z7;
                        R(13, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j2 & j3) != 0) {
                            if (pVar != null) {
                                observableField = pVar.d2;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                        } else {
                            iF = 0;
                        }
                        uVar = uVar2;
                        drawable = drawable2;
                        f2 = f8;
                        z = z8;
                        i5 = iF2;
                        f4 = f6;
                        str = str4;
                        tVar = tVar2;
                        z2 = z6;
                        i4 = iF3;
                        mVar = mVarF0;
                    } else {
                        z8 = z7;
                    }
                    if ((j2 & j3) != 0) {
                        if (pVar != null) {
                            observableField = pVar.d2;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                    } else {
                        iF = 0;
                    }
                    uVar = uVar2;
                    drawable = drawable2;
                    f2 = f8;
                    z = z8;
                    i5 = iF2;
                    f4 = f6;
                    str = str4;
                    tVar = tVar2;
                    z2 = z6;
                    i4 = iF3;
                    mVar = mVarF0;
                } else {
                    f8 = f7;
                }
                str5 = null;
                if ((j2 & j6) != 0) {
                    if (pVar != null) {
                        observableFloat = pVar.A0;
                    } else {
                        observableFloat = null;
                    }
                    str6 = str5;
                    R(11, observableFloat);
                    if (observableFloat != null) {
                        f3 = observableFloat.b;
                    }
                    if ((j2 & j5) == 0) {
                        z7 = false;
                    } else {
                        if (pVar != null) {
                            observableBoolean = pVar.f2;
                        } else {
                            observableBoolean = null;
                        }
                        R(12, observableBoolean);
                        if (observableBoolean != null) {
                            z7 = observableBoolean.b;
                        } else {
                            z7 = false;
                        }
                    }
                    if ((j2 & j4) != 0) {
                        if (pVar != null) {
                            observableInt = (ObservableInt) pVar.i2.getF87262a();
                        } else {
                            observableInt = null;
                        }
                        z8 = z7;
                        R(13, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j2 & j3) != 0) {
                            if (pVar != null) {
                                observableField = pVar.d2;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                        } else {
                            iF = 0;
                        }
                        uVar = uVar2;
                        drawable = drawable2;
                        f2 = f8;
                        z = z8;
                        i5 = iF2;
                        f4 = f6;
                        str = str4;
                        tVar = tVar2;
                        z2 = z6;
                        i4 = iF3;
                        mVar = mVarF0;
                    } else {
                        z8 = z7;
                    }
                    if ((j2 & j3) != 0) {
                        if (pVar != null) {
                            observableField = pVar.d2;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                    } else {
                        iF = 0;
                    }
                    uVar = uVar2;
                    drawable = drawable2;
                    f2 = f8;
                    z = z8;
                    i5 = iF2;
                    f4 = f6;
                    str = str4;
                    tVar = tVar2;
                    z2 = z6;
                    i4 = iF3;
                    mVar = mVarF0;
                } else {
                    str6 = str5;
                }
                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if ((j2 & j5) == 0) {
                    z7 = false;
                } else {
                    if (pVar != null) {
                        observableBoolean = pVar.f2;
                    } else {
                        observableBoolean = null;
                    }
                    R(12, observableBoolean);
                    if (observableBoolean != null) {
                        z7 = observableBoolean.b;
                    } else {
                        z7 = false;
                    }
                }
                if ((j2 & j4) != 0) {
                    if (pVar != null) {
                        observableInt = (ObservableInt) pVar.i2.getF87262a();
                    } else {
                        observableInt = null;
                    }
                    z8 = z7;
                    R(13, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j2 & j3) != 0) {
                        if (pVar != null) {
                            observableField = pVar.d2;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                    } else {
                        iF = 0;
                    }
                    uVar = uVar2;
                    drawable = drawable2;
                    f2 = f8;
                    z = z8;
                    i5 = iF2;
                    f4 = f6;
                    str = str4;
                    tVar = tVar2;
                    z2 = z6;
                    i4 = iF3;
                    mVar = mVarF0;
                } else {
                    z8 = z7;
                }
                if ((j2 & j3) != 0) {
                    if (pVar != null) {
                        observableField = pVar.d2;
                    } else {
                        observableField = null;
                    }
                    R(14, observableField);
                    iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                } else {
                    iF = 0;
                }
                uVar = uVar2;
                drawable = drawable2;
                f2 = f8;
                z = z8;
                i5 = iF2;
                f4 = f6;
                str = str4;
                tVar = tVar2;
                z2 = z6;
                i4 = iF3;
                mVar = mVarF0;
            } else {
                i3 = iIntValue2;
            }
            f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if ((j2 & 98320) != 0) {
                if (pVar != null) {
                    observableBoolean2 = pVar.c0;
                } else {
                    observableBoolean2 = null;
                }
                f6 = f5;
                R(4, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                if ((j2 & 98368) != 0) {
                    if (pVar != null) {
                        observableFloat2 = pVar.p0;
                    } else {
                        observableFloat2 = null;
                    }
                    z6 = z5;
                    R(6, observableFloat2);
                    if (observableFloat2 != null) {
                        f7 = observableFloat2.b;
                    }
                    if ((j2 & 99328) != 0) {
                        if (pVar != null) {
                            observableField2 = pVar.c2;
                        } else {
                            observableField2 = null;
                        }
                        f8 = f7;
                        R(10, observableField2);
                        if (observableField2 != null) {
                            str5 = (String) observableField2.e();
                        }
                        if ((j2 & j6) != 0) {
                            if (pVar != null) {
                                observableFloat = pVar.A0;
                            } else {
                                observableFloat = null;
                            }
                            str6 = str5;
                            R(11, observableFloat);
                            if (observableFloat != null) {
                                f3 = observableFloat.b;
                            }
                            if ((j2 & j5) == 0) {
                                z7 = false;
                            } else {
                                if (pVar != null) {
                                    observableBoolean = pVar.f2;
                                } else {
                                    observableBoolean = null;
                                }
                                R(12, observableBoolean);
                                if (observableBoolean != null) {
                                    z7 = observableBoolean.b;
                                } else {
                                    z7 = false;
                                }
                            }
                            if ((j2 & j4) != 0) {
                                if (pVar != null) {
                                    observableInt = (ObservableInt) pVar.i2.getF87262a();
                                } else {
                                    observableInt = null;
                                }
                                z8 = z7;
                                R(13, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j2 & j3) != 0) {
                                    if (pVar != null) {
                                        observableField = pVar.d2;
                                    } else {
                                        observableField = null;
                                    }
                                    R(14, observableField);
                                    iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                                } else {
                                    iF = 0;
                                }
                                uVar = uVar2;
                                drawable = drawable2;
                                f2 = f8;
                                z = z8;
                                i5 = iF2;
                                f4 = f6;
                                str = str4;
                                tVar = tVar2;
                                z2 = z6;
                                i4 = iF3;
                                mVar = mVarF0;
                            } else {
                                z8 = z7;
                            }
                            if ((j2 & j3) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.d2;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                            } else {
                                iF = 0;
                            }
                            uVar = uVar2;
                            drawable = drawable2;
                            f2 = f8;
                            z = z8;
                            i5 = iF2;
                            f4 = f6;
                            str = str4;
                            tVar = tVar2;
                            z2 = z6;
                            i4 = iF3;
                            mVar = mVarF0;
                        } else {
                            str6 = str5;
                        }
                        f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        if ((j2 & j5) == 0) {
                            z7 = false;
                        } else {
                            if (pVar != null) {
                                observableBoolean = pVar.f2;
                            } else {
                                observableBoolean = null;
                            }
                            R(12, observableBoolean);
                            if (observableBoolean != null) {
                                z7 = observableBoolean.b;
                            } else {
                                z7 = false;
                            }
                        }
                        if ((j2 & j4) != 0) {
                            if (pVar != null) {
                                observableInt = (ObservableInt) pVar.i2.getF87262a();
                            } else {
                                observableInt = null;
                            }
                            z8 = z7;
                            R(13, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j2 & j3) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.d2;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                            } else {
                                iF = 0;
                            }
                            uVar = uVar2;
                            drawable = drawable2;
                            f2 = f8;
                            z = z8;
                            i5 = iF2;
                            f4 = f6;
                            str = str4;
                            tVar = tVar2;
                            z2 = z6;
                            i4 = iF3;
                            mVar = mVarF0;
                        } else {
                            z8 = z7;
                        }
                        if ((j2 & j3) != 0) {
                            if (pVar != null) {
                                observableField = pVar.d2;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                        } else {
                            iF = 0;
                        }
                        uVar = uVar2;
                        drawable = drawable2;
                        f2 = f8;
                        z = z8;
                        i5 = iF2;
                        f4 = f6;
                        str = str4;
                        tVar = tVar2;
                        z2 = z6;
                        i4 = iF3;
                        mVar = mVarF0;
                    } else {
                        f8 = f7;
                    }
                    str5 = null;
                    if ((j2 & j6) != 0) {
                        if (pVar != null) {
                            observableFloat = pVar.A0;
                        } else {
                            observableFloat = null;
                        }
                        str6 = str5;
                        R(11, observableFloat);
                        if (observableFloat != null) {
                            f3 = observableFloat.b;
                        }
                        if ((j2 & j5) == 0) {
                            z7 = false;
                        } else {
                            if (pVar != null) {
                                observableBoolean = pVar.f2;
                            } else {
                                observableBoolean = null;
                            }
                            R(12, observableBoolean);
                            if (observableBoolean != null) {
                                z7 = observableBoolean.b;
                            } else {
                                z7 = false;
                            }
                        }
                        if ((j2 & j4) != 0) {
                            if (pVar != null) {
                                observableInt = (ObservableInt) pVar.i2.getF87262a();
                            } else {
                                observableInt = null;
                            }
                            z8 = z7;
                            R(13, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j2 & j3) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.d2;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                            } else {
                                iF = 0;
                            }
                            uVar = uVar2;
                            drawable = drawable2;
                            f2 = f8;
                            z = z8;
                            i5 = iF2;
                            f4 = f6;
                            str = str4;
                            tVar = tVar2;
                            z2 = z6;
                            i4 = iF3;
                            mVar = mVarF0;
                        } else {
                            z8 = z7;
                        }
                        if ((j2 & j3) != 0) {
                            if (pVar != null) {
                                observableField = pVar.d2;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                        } else {
                            iF = 0;
                        }
                        uVar = uVar2;
                        drawable = drawable2;
                        f2 = f8;
                        z = z8;
                        i5 = iF2;
                        f4 = f6;
                        str = str4;
                        tVar = tVar2;
                        z2 = z6;
                        i4 = iF3;
                        mVar = mVarF0;
                    } else {
                        str6 = str5;
                    }
                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    if ((j2 & j5) == 0) {
                        z7 = false;
                    } else {
                        if (pVar != null) {
                            observableBoolean = pVar.f2;
                        } else {
                            observableBoolean = null;
                        }
                        R(12, observableBoolean);
                        if (observableBoolean != null) {
                            z7 = observableBoolean.b;
                        } else {
                            z7 = false;
                        }
                    }
                    if ((j2 & j4) != 0) {
                        if (pVar != null) {
                            observableInt = (ObservableInt) pVar.i2.getF87262a();
                        } else {
                            observableInt = null;
                        }
                        z8 = z7;
                        R(13, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j2 & j3) != 0) {
                            if (pVar != null) {
                                observableField = pVar.d2;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                        } else {
                            iF = 0;
                        }
                        uVar = uVar2;
                        drawable = drawable2;
                        f2 = f8;
                        z = z8;
                        i5 = iF2;
                        f4 = f6;
                        str = str4;
                        tVar = tVar2;
                        z2 = z6;
                        i4 = iF3;
                        mVar = mVarF0;
                    } else {
                        z8 = z7;
                    }
                    if ((j2 & j3) != 0) {
                        if (pVar != null) {
                            observableField = pVar.d2;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                    } else {
                        iF = 0;
                    }
                    uVar = uVar2;
                    drawable = drawable2;
                    f2 = f8;
                    z = z8;
                    i5 = iF2;
                    f4 = f6;
                    str = str4;
                    tVar = tVar2;
                    z2 = z6;
                    i4 = iF3;
                    mVar = mVarF0;
                } else {
                    z6 = z5;
                }
                f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if ((j2 & 99328) != 0) {
                    if (pVar != null) {
                        observableField2 = pVar.c2;
                    } else {
                        observableField2 = null;
                    }
                    f8 = f7;
                    R(10, observableField2);
                    if (observableField2 != null) {
                        str5 = (String) observableField2.e();
                    }
                    if ((j2 & j6) != 0) {
                        if (pVar != null) {
                            observableFloat = pVar.A0;
                        } else {
                            observableFloat = null;
                        }
                        str6 = str5;
                        R(11, observableFloat);
                        if (observableFloat != null) {
                            f3 = observableFloat.b;
                        }
                        if ((j2 & j5) == 0) {
                            z7 = false;
                        } else {
                            if (pVar != null) {
                                observableBoolean = pVar.f2;
                            } else {
                                observableBoolean = null;
                            }
                            R(12, observableBoolean);
                            if (observableBoolean != null) {
                                z7 = observableBoolean.b;
                            } else {
                                z7 = false;
                            }
                        }
                        if ((j2 & j4) != 0) {
                            if (pVar != null) {
                                observableInt = (ObservableInt) pVar.i2.getF87262a();
                            } else {
                                observableInt = null;
                            }
                            z8 = z7;
                            R(13, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j2 & j3) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.d2;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                            } else {
                                iF = 0;
                            }
                            uVar = uVar2;
                            drawable = drawable2;
                            f2 = f8;
                            z = z8;
                            i5 = iF2;
                            f4 = f6;
                            str = str4;
                            tVar = tVar2;
                            z2 = z6;
                            i4 = iF3;
                            mVar = mVarF0;
                        } else {
                            z8 = z7;
                        }
                        if ((j2 & j3) != 0) {
                            if (pVar != null) {
                                observableField = pVar.d2;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                        } else {
                            iF = 0;
                        }
                        uVar = uVar2;
                        drawable = drawable2;
                        f2 = f8;
                        z = z8;
                        i5 = iF2;
                        f4 = f6;
                        str = str4;
                        tVar = tVar2;
                        z2 = z6;
                        i4 = iF3;
                        mVar = mVarF0;
                    } else {
                        str6 = str5;
                    }
                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    if ((j2 & j5) == 0) {
                        z7 = false;
                    } else {
                        if (pVar != null) {
                            observableBoolean = pVar.f2;
                        } else {
                            observableBoolean = null;
                        }
                        R(12, observableBoolean);
                        if (observableBoolean != null) {
                            z7 = observableBoolean.b;
                        } else {
                            z7 = false;
                        }
                    }
                    if ((j2 & j4) != 0) {
                        if (pVar != null) {
                            observableInt = (ObservableInt) pVar.i2.getF87262a();
                        } else {
                            observableInt = null;
                        }
                        z8 = z7;
                        R(13, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j2 & j3) != 0) {
                            if (pVar != null) {
                                observableField = pVar.d2;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                        } else {
                            iF = 0;
                        }
                        uVar = uVar2;
                        drawable = drawable2;
                        f2 = f8;
                        z = z8;
                        i5 = iF2;
                        f4 = f6;
                        str = str4;
                        tVar = tVar2;
                        z2 = z6;
                        i4 = iF3;
                        mVar = mVarF0;
                    } else {
                        z8 = z7;
                    }
                    if ((j2 & j3) != 0) {
                        if (pVar != null) {
                            observableField = pVar.d2;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                    } else {
                        iF = 0;
                    }
                    uVar = uVar2;
                    drawable = drawable2;
                    f2 = f8;
                    z = z8;
                    i5 = iF2;
                    f4 = f6;
                    str = str4;
                    tVar = tVar2;
                    z2 = z6;
                    i4 = iF3;
                    mVar = mVarF0;
                } else {
                    f8 = f7;
                }
                str5 = null;
                if ((j2 & j6) != 0) {
                    if (pVar != null) {
                        observableFloat = pVar.A0;
                    } else {
                        observableFloat = null;
                    }
                    str6 = str5;
                    R(11, observableFloat);
                    if (observableFloat != null) {
                        f3 = observableFloat.b;
                    }
                    if ((j2 & j5) == 0) {
                        z7 = false;
                    } else {
                        if (pVar != null) {
                            observableBoolean = pVar.f2;
                        } else {
                            observableBoolean = null;
                        }
                        R(12, observableBoolean);
                        if (observableBoolean != null) {
                            z7 = observableBoolean.b;
                        } else {
                            z7 = false;
                        }
                    }
                    if ((j2 & j4) != 0) {
                        if (pVar != null) {
                            observableInt = (ObservableInt) pVar.i2.getF87262a();
                        } else {
                            observableInt = null;
                        }
                        z8 = z7;
                        R(13, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j2 & j3) != 0) {
                            if (pVar != null) {
                                observableField = pVar.d2;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                        } else {
                            iF = 0;
                        }
                        uVar = uVar2;
                        drawable = drawable2;
                        f2 = f8;
                        z = z8;
                        i5 = iF2;
                        f4 = f6;
                        str = str4;
                        tVar = tVar2;
                        z2 = z6;
                        i4 = iF3;
                        mVar = mVarF0;
                    } else {
                        z8 = z7;
                    }
                    if ((j2 & j3) != 0) {
                        if (pVar != null) {
                            observableField = pVar.d2;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                    } else {
                        iF = 0;
                    }
                    uVar = uVar2;
                    drawable = drawable2;
                    f2 = f8;
                    z = z8;
                    i5 = iF2;
                    f4 = f6;
                    str = str4;
                    tVar = tVar2;
                    z2 = z6;
                    i4 = iF3;
                    mVar = mVarF0;
                } else {
                    str6 = str5;
                }
                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if ((j2 & j5) == 0) {
                    z7 = false;
                } else {
                    if (pVar != null) {
                        observableBoolean = pVar.f2;
                    } else {
                        observableBoolean = null;
                    }
                    R(12, observableBoolean);
                    if (observableBoolean != null) {
                        z7 = observableBoolean.b;
                    } else {
                        z7 = false;
                    }
                }
                if ((j2 & j4) != 0) {
                    if (pVar != null) {
                        observableInt = (ObservableInt) pVar.i2.getF87262a();
                    } else {
                        observableInt = null;
                    }
                    z8 = z7;
                    R(13, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j2 & j3) != 0) {
                        if (pVar != null) {
                            observableField = pVar.d2;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                    } else {
                        iF = 0;
                    }
                    uVar = uVar2;
                    drawable = drawable2;
                    f2 = f8;
                    z = z8;
                    i5 = iF2;
                    f4 = f6;
                    str = str4;
                    tVar = tVar2;
                    z2 = z6;
                    i4 = iF3;
                    mVar = mVarF0;
                } else {
                    z8 = z7;
                }
                if ((j2 & j3) != 0) {
                    if (pVar != null) {
                        observableField = pVar.d2;
                    } else {
                        observableField = null;
                    }
                    R(14, observableField);
                    iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                } else {
                    iF = 0;
                }
                uVar = uVar2;
                drawable = drawable2;
                f2 = f8;
                z = z8;
                i5 = iF2;
                f4 = f6;
                str = str4;
                tVar = tVar2;
                z2 = z6;
                i4 = iF3;
                mVar = mVarF0;
            } else {
                f6 = f5;
            }
            if ((j2 & 98368) != 0) {
                if (pVar != null) {
                    observableFloat2 = pVar.p0;
                } else {
                    observableFloat2 = null;
                }
                z6 = z5;
                R(6, observableFloat2);
                if (observableFloat2 != null) {
                    f7 = observableFloat2.b;
                }
                if ((j2 & 99328) != 0) {
                    if (pVar != null) {
                        observableField2 = pVar.c2;
                    } else {
                        observableField2 = null;
                    }
                    f8 = f7;
                    R(10, observableField2);
                    if (observableField2 != null) {
                        str5 = (String) observableField2.e();
                    }
                    if ((j2 & j6) != 0) {
                        if (pVar != null) {
                            observableFloat = pVar.A0;
                        } else {
                            observableFloat = null;
                        }
                        str6 = str5;
                        R(11, observableFloat);
                        if (observableFloat != null) {
                            f3 = observableFloat.b;
                        }
                        if ((j2 & j5) == 0) {
                            z7 = false;
                        } else {
                            if (pVar != null) {
                                observableBoolean = pVar.f2;
                            } else {
                                observableBoolean = null;
                            }
                            R(12, observableBoolean);
                            if (observableBoolean != null) {
                                z7 = observableBoolean.b;
                            } else {
                                z7 = false;
                            }
                        }
                        if ((j2 & j4) != 0) {
                            if (pVar != null) {
                                observableInt = (ObservableInt) pVar.i2.getF87262a();
                            } else {
                                observableInt = null;
                            }
                            z8 = z7;
                            R(13, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j2 & j3) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.d2;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                            } else {
                                iF = 0;
                            }
                            uVar = uVar2;
                            drawable = drawable2;
                            f2 = f8;
                            z = z8;
                            i5 = iF2;
                            f4 = f6;
                            str = str4;
                            tVar = tVar2;
                            z2 = z6;
                            i4 = iF3;
                            mVar = mVarF0;
                        } else {
                            z8 = z7;
                        }
                        if ((j2 & j3) != 0) {
                            if (pVar != null) {
                                observableField = pVar.d2;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                        } else {
                            iF = 0;
                        }
                        uVar = uVar2;
                        drawable = drawable2;
                        f2 = f8;
                        z = z8;
                        i5 = iF2;
                        f4 = f6;
                        str = str4;
                        tVar = tVar2;
                        z2 = z6;
                        i4 = iF3;
                        mVar = mVarF0;
                    } else {
                        str6 = str5;
                    }
                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    if ((j2 & j5) == 0) {
                        z7 = false;
                    } else {
                        if (pVar != null) {
                            observableBoolean = pVar.f2;
                        } else {
                            observableBoolean = null;
                        }
                        R(12, observableBoolean);
                        if (observableBoolean != null) {
                            z7 = observableBoolean.b;
                        } else {
                            z7 = false;
                        }
                    }
                    if ((j2 & j4) != 0) {
                        if (pVar != null) {
                            observableInt = (ObservableInt) pVar.i2.getF87262a();
                        } else {
                            observableInt = null;
                        }
                        z8 = z7;
                        R(13, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j2 & j3) != 0) {
                            if (pVar != null) {
                                observableField = pVar.d2;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                        } else {
                            iF = 0;
                        }
                        uVar = uVar2;
                        drawable = drawable2;
                        f2 = f8;
                        z = z8;
                        i5 = iF2;
                        f4 = f6;
                        str = str4;
                        tVar = tVar2;
                        z2 = z6;
                        i4 = iF3;
                        mVar = mVarF0;
                    } else {
                        z8 = z7;
                    }
                    if ((j2 & j3) != 0) {
                        if (pVar != null) {
                            observableField = pVar.d2;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                    } else {
                        iF = 0;
                    }
                    uVar = uVar2;
                    drawable = drawable2;
                    f2 = f8;
                    z = z8;
                    i5 = iF2;
                    f4 = f6;
                    str = str4;
                    tVar = tVar2;
                    z2 = z6;
                    i4 = iF3;
                    mVar = mVarF0;
                } else {
                    f8 = f7;
                }
                str5 = null;
                if ((j2 & j6) != 0) {
                    if (pVar != null) {
                        observableFloat = pVar.A0;
                    } else {
                        observableFloat = null;
                    }
                    str6 = str5;
                    R(11, observableFloat);
                    if (observableFloat != null) {
                        f3 = observableFloat.b;
                    }
                    if ((j2 & j5) == 0) {
                        z7 = false;
                    } else {
                        if (pVar != null) {
                            observableBoolean = pVar.f2;
                        } else {
                            observableBoolean = null;
                        }
                        R(12, observableBoolean);
                        if (observableBoolean != null) {
                            z7 = observableBoolean.b;
                        } else {
                            z7 = false;
                        }
                    }
                    if ((j2 & j4) != 0) {
                        if (pVar != null) {
                            observableInt = (ObservableInt) pVar.i2.getF87262a();
                        } else {
                            observableInt = null;
                        }
                        z8 = z7;
                        R(13, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j2 & j3) != 0) {
                            if (pVar != null) {
                                observableField = pVar.d2;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                        } else {
                            iF = 0;
                        }
                        uVar = uVar2;
                        drawable = drawable2;
                        f2 = f8;
                        z = z8;
                        i5 = iF2;
                        f4 = f6;
                        str = str4;
                        tVar = tVar2;
                        z2 = z6;
                        i4 = iF3;
                        mVar = mVarF0;
                    } else {
                        z8 = z7;
                    }
                    if ((j2 & j3) != 0) {
                        if (pVar != null) {
                            observableField = pVar.d2;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                    } else {
                        iF = 0;
                    }
                    uVar = uVar2;
                    drawable = drawable2;
                    f2 = f8;
                    z = z8;
                    i5 = iF2;
                    f4 = f6;
                    str = str4;
                    tVar = tVar2;
                    z2 = z6;
                    i4 = iF3;
                    mVar = mVarF0;
                } else {
                    str6 = str5;
                }
                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if ((j2 & j5) == 0) {
                    z7 = false;
                } else {
                    if (pVar != null) {
                        observableBoolean = pVar.f2;
                    } else {
                        observableBoolean = null;
                    }
                    R(12, observableBoolean);
                    if (observableBoolean != null) {
                        z7 = observableBoolean.b;
                    } else {
                        z7 = false;
                    }
                }
                if ((j2 & j4) != 0) {
                    if (pVar != null) {
                        observableInt = (ObservableInt) pVar.i2.getF87262a();
                    } else {
                        observableInt = null;
                    }
                    z8 = z7;
                    R(13, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j2 & j3) != 0) {
                        if (pVar != null) {
                            observableField = pVar.d2;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                    } else {
                        iF = 0;
                    }
                    uVar = uVar2;
                    drawable = drawable2;
                    f2 = f8;
                    z = z8;
                    i5 = iF2;
                    f4 = f6;
                    str = str4;
                    tVar = tVar2;
                    z2 = z6;
                    i4 = iF3;
                    mVar = mVarF0;
                } else {
                    z8 = z7;
                }
                if ((j2 & j3) != 0) {
                    if (pVar != null) {
                        observableField = pVar.d2;
                    } else {
                        observableField = null;
                    }
                    R(14, observableField);
                    iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                } else {
                    iF = 0;
                }
                uVar = uVar2;
                drawable = drawable2;
                f2 = f8;
                z = z8;
                i5 = iF2;
                f4 = f6;
                str = str4;
                tVar = tVar2;
                z2 = z6;
                i4 = iF3;
                mVar = mVarF0;
            } else {
                z6 = z5;
            }
            f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if ((j2 & 99328) != 0) {
                if (pVar != null) {
                    observableField2 = pVar.c2;
                } else {
                    observableField2 = null;
                }
                f8 = f7;
                R(10, observableField2);
                if (observableField2 != null) {
                    str5 = (String) observableField2.e();
                }
                if ((j2 & j6) != 0) {
                    if (pVar != null) {
                        observableFloat = pVar.A0;
                    } else {
                        observableFloat = null;
                    }
                    str6 = str5;
                    R(11, observableFloat);
                    if (observableFloat != null) {
                        f3 = observableFloat.b;
                    }
                    if ((j2 & j5) == 0) {
                        z7 = false;
                    } else {
                        if (pVar != null) {
                            observableBoolean = pVar.f2;
                        } else {
                            observableBoolean = null;
                        }
                        R(12, observableBoolean);
                        if (observableBoolean != null) {
                            z7 = observableBoolean.b;
                        } else {
                            z7 = false;
                        }
                    }
                    if ((j2 & j4) != 0) {
                        if (pVar != null) {
                            observableInt = (ObservableInt) pVar.i2.getF87262a();
                        } else {
                            observableInt = null;
                        }
                        z8 = z7;
                        R(13, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j2 & j3) != 0) {
                            if (pVar != null) {
                                observableField = pVar.d2;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                        } else {
                            iF = 0;
                        }
                        uVar = uVar2;
                        drawable = drawable2;
                        f2 = f8;
                        z = z8;
                        i5 = iF2;
                        f4 = f6;
                        str = str4;
                        tVar = tVar2;
                        z2 = z6;
                        i4 = iF3;
                        mVar = mVarF0;
                    } else {
                        z8 = z7;
                    }
                    if ((j2 & j3) != 0) {
                        if (pVar != null) {
                            observableField = pVar.d2;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                    } else {
                        iF = 0;
                    }
                    uVar = uVar2;
                    drawable = drawable2;
                    f2 = f8;
                    z = z8;
                    i5 = iF2;
                    f4 = f6;
                    str = str4;
                    tVar = tVar2;
                    z2 = z6;
                    i4 = iF3;
                    mVar = mVarF0;
                } else {
                    str6 = str5;
                }
                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if ((j2 & j5) == 0) {
                    z7 = false;
                } else {
                    if (pVar != null) {
                        observableBoolean = pVar.f2;
                    } else {
                        observableBoolean = null;
                    }
                    R(12, observableBoolean);
                    if (observableBoolean != null) {
                        z7 = observableBoolean.b;
                    } else {
                        z7 = false;
                    }
                }
                if ((j2 & j4) != 0) {
                    if (pVar != null) {
                        observableInt = (ObservableInt) pVar.i2.getF87262a();
                    } else {
                        observableInt = null;
                    }
                    z8 = z7;
                    R(13, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j2 & j3) != 0) {
                        if (pVar != null) {
                            observableField = pVar.d2;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                    } else {
                        iF = 0;
                    }
                    uVar = uVar2;
                    drawable = drawable2;
                    f2 = f8;
                    z = z8;
                    i5 = iF2;
                    f4 = f6;
                    str = str4;
                    tVar = tVar2;
                    z2 = z6;
                    i4 = iF3;
                    mVar = mVarF0;
                } else {
                    z8 = z7;
                }
                if ((j2 & j3) != 0) {
                    if (pVar != null) {
                        observableField = pVar.d2;
                    } else {
                        observableField = null;
                    }
                    R(14, observableField);
                    iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                } else {
                    iF = 0;
                }
                uVar = uVar2;
                drawable = drawable2;
                f2 = f8;
                z = z8;
                i5 = iF2;
                f4 = f6;
                str = str4;
                tVar = tVar2;
                z2 = z6;
                i4 = iF3;
                mVar = mVarF0;
            } else {
                f8 = f7;
            }
            str5 = null;
            if ((j2 & j6) != 0) {
                if (pVar != null) {
                    observableFloat = pVar.A0;
                } else {
                    observableFloat = null;
                }
                str6 = str5;
                R(11, observableFloat);
                if (observableFloat != null) {
                    f3 = observableFloat.b;
                }
                if ((j2 & j5) == 0) {
                    z7 = false;
                } else {
                    if (pVar != null) {
                        observableBoolean = pVar.f2;
                    } else {
                        observableBoolean = null;
                    }
                    R(12, observableBoolean);
                    if (observableBoolean != null) {
                        z7 = observableBoolean.b;
                    } else {
                        z7 = false;
                    }
                }
                if ((j2 & j4) != 0) {
                    if (pVar != null) {
                        observableInt = (ObservableInt) pVar.i2.getF87262a();
                    } else {
                        observableInt = null;
                    }
                    z8 = z7;
                    R(13, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j2 & j3) != 0) {
                        if (pVar != null) {
                            observableField = pVar.d2;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                    } else {
                        iF = 0;
                    }
                    uVar = uVar2;
                    drawable = drawable2;
                    f2 = f8;
                    z = z8;
                    i5 = iF2;
                    f4 = f6;
                    str = str4;
                    tVar = tVar2;
                    z2 = z6;
                    i4 = iF3;
                    mVar = mVarF0;
                } else {
                    z8 = z7;
                }
                if ((j2 & j3) != 0) {
                    if (pVar != null) {
                        observableField = pVar.d2;
                    } else {
                        observableField = null;
                    }
                    R(14, observableField);
                    iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                } else {
                    iF = 0;
                }
                uVar = uVar2;
                drawable = drawable2;
                f2 = f8;
                z = z8;
                i5 = iF2;
                f4 = f6;
                str = str4;
                tVar = tVar2;
                z2 = z6;
                i4 = iF3;
                mVar = mVarF0;
            } else {
                str6 = str5;
            }
            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if ((j2 & j5) == 0) {
                z7 = false;
            } else {
                if (pVar != null) {
                    observableBoolean = pVar.f2;
                } else {
                    observableBoolean = null;
                }
                R(12, observableBoolean);
                if (observableBoolean != null) {
                    z7 = observableBoolean.b;
                } else {
                    z7 = false;
                }
            }
            if ((j2 & j4) != 0) {
                if (pVar != null) {
                    observableInt = (ObservableInt) pVar.i2.getF87262a();
                } else {
                    observableInt = null;
                }
                z8 = z7;
                R(13, observableInt);
                if (observableInt != null) {
                }
                if ((j2 & j3) != 0) {
                    if (pVar != null) {
                        observableField = pVar.d2;
                    } else {
                        observableField = null;
                    }
                    R(14, observableField);
                    iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                } else {
                    iF = 0;
                }
                uVar = uVar2;
                drawable = drawable2;
                f2 = f8;
                z = z8;
                i5 = iF2;
                f4 = f6;
                str = str4;
                tVar = tVar2;
                z2 = z6;
                i4 = iF3;
                mVar = mVarF0;
            } else {
                z8 = z7;
            }
            if ((j2 & j3) != 0) {
                if (pVar != null) {
                    observableField = pVar.d2;
                } else {
                    observableField = null;
                }
                R(14, observableField);
                iF = z.F(observableField != null ? (Integer) observableField.e() : null);
            } else {
                iF = 0;
            }
            uVar = uVar2;
            drawable = drawable2;
            f2 = f8;
            z = z8;
            i5 = iF2;
            f4 = f6;
            str = str4;
            tVar = tVar2;
            z2 = z6;
            i4 = iF3;
            mVar = mVarF0;
        } else {
            j2 = j2;
            j3 = 114688;
            j4 = 106496;
            j5 = 102400;
            j6 = 100352;
            mVar = null;
            uVar = null;
            tVar = null;
            oVar = null;
            str = null;
            drawable = null;
            str2 = null;
            bool = null;
            str3 = null;
            iF = 0;
            i2 = 0;
            i3 = 0;
            z = false;
            z2 = false;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            z3 = false;
            iIntValue = 0;
            i4 = 0;
            i5 = 0;
        }
        if ((j2 & j3) != 0) {
            kotlin.jvm.internal.m.d(this.w, iF);
            kotlin.jvm.internal.m.d(this.C, iF);
        }
        if ((j2 & 99241) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.v(this.x, str, i4, i5, drawable, "EsCommRestaurantDistance", null, str2, bool, str3, null, null);
        }
        if ((j2 & 99328) != 0) {
            DlsTextView dlsTextView = this.y;
            dlsTextView.getClass();
            if (str6 == null || StringsKt.T(str6)) {
                z4 = z2;
                oVar2 = oVar;
            } else {
                CharSequence charSequenceFromHtml = Html.fromHtml(str6);
                charSequenceFromHtml.getClass();
                while (true) {
                    oVar2 = oVar;
                    z4 = z2;
                    if (charSequenceFromHtml.charAt(charSequenceFromHtml.length() - 1) != '\n') {
                        break;
                    }
                    charSequenceFromHtml = charSequenceFromHtml.subSequence(0, charSequenceFromHtml.length() - 1);
                    z2 = z4;
                    oVar = oVar2;
                }
                dlsTextView.setText(charSequenceFromHtml);
            }
        } else {
            z4 = z2;
            oVar2 = oVar;
        }
        if ((j2 & 98368) != 0) {
            kotlin.jvm.internal.m.j0(this.z, f2);
        }
        if ((j2 & j6) != 0) {
            kotlin.jvm.internal.m.e0(this.z, f3);
        }
        if ((j2 & j4) != 0) {
            kotlin.jvm.internal.m.X(this.z, i2);
        }
        if ((j2 & 98304) != 0) {
            this.z.setDataModel(mVar);
            androidx.camera.core.impl.utils.p.n(this.A, z3, uVar);
            androidx.transition.h.S(this.A, Haptic.Weak, tVar);
            androidx.compose.foundation.text.contextmenu.internal.z.a0(this.A, i3, iIntValue);
        }
        if ((j2 & j5) != 0) {
            this.z.setFavorite(z);
        }
        if ((j2 & 98308) != 0) {
            this.A.setCardElevation(f4);
        }
        if ((j2 & 98320) != 0) {
            com.facebook.appevents.c.z0(this.A, z4);
        }
        if ((j2 & 98306) != 0) {
            in.swiggy.android.widget.rxcards.viewmodels.rig.o.f0(this.A, oVar2);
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
            this.E = 65536L;
        }
        C();
    }
}
