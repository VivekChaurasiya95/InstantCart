package in.swiggy.android.dash.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.textview.DlsTextView;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class m0 extends androidx.databinding.z {
    public final LinearLayout A;
    public final TextView B;
    public final DlsTextView C;
    public final TextView D;
    public long E;
    public in.swiggy.android.dash.tracking.header.a w;
    public final FrameLayout x;
    public final CardView y;
    public final LinearLayout z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(androidx.databinding.g gVar, View view) {
        super(10, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, null, null);
        this.E = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        this.x = frameLayout;
        frameLayout.setTag(null);
        CardView cardView = (CardView) objArrX[1];
        this.y = cardView;
        cardView.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrX[2];
        this.z = linearLayout;
        linearLayout.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArrX[3];
        this.A = linearLayout2;
        linearLayout2.setTag(null);
        TextView textView = (TextView) objArrX[4];
        this.B = textView;
        textView.setTag(null);
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        this.C = dlsTextView;
        dlsTextView.setTag(null);
        TextView textView2 = (TextView) objArrX[6];
        this.D = textView2;
        textView2.setTag(null);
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
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.dash.tracking.header.a) obj);
        return true;
    }

    public final void Z(in.swiggy.android.dash.tracking.header.a aVar) {
        this.w = aVar;
        synchronized (this) {
            this.E |= FileUtils.ONE_KB;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0126  */
    /* JADX WARN: Code duplicated, block: B:103:0x012e  */
    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    /* JADX WARN: Code duplicated, block: B:33:0x006c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x0094  */
    /* JADX WARN: Code duplicated, block: B:49:0x0097  */
    /* JADX WARN: Code duplicated, block: B:52:0x009e  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:59:0x00af  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00be  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:88:0x0102 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0104  */
    /* JADX WARN: Code duplicated, block: B:90:0x0107  */
    /* JADX WARN: Code duplicated, block: B:93:0x010f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0112  */
    /* JADX WARN: Code duplicated, block: B:97:0x0119 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x011b  */
    /* JADX WARN: Code duplicated, block: B:99:0x011e  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        float f2;
        int i2;
        int i3;
        String str;
        String str2;
        boolean z;
        int iF;
        String str3;
        int i4;
        int i5;
        int i6;
        String str4;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        ObservableInt observableInt3;
        ObservableField observableField;
        ObservableField observableField2;
        Integer num;
        ObservableBoolean observableBoolean;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        in.swiggy.android.dash.tracking.header.a aVar = this.w;
        long j6 = 4095 & j2;
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j6 != 0) {
            if ((j2 & 3073) == 0) {
                i6 = 0;
            } else {
                ObservableInt observableInt4 = aVar != null ? aVar.f41276e : null;
                R(0, observableInt4);
                if (observableInt4 != null) {
                    i6 = observableInt4.b;
                } else {
                    i6 = 0;
                }
            }
            if ((j2 & 3074) != 0) {
                ObservableFloat observableFloat = aVar != null ? aVar.f41283l : null;
                R(1, observableFloat);
                if (observableFloat != null) {
                    f3 = observableFloat.b;
                }
            }
            if ((j2 & 3076) == 0) {
                str4 = null;
            } else {
                ObservableField observableField3 = aVar != null ? aVar.f41278g : null;
                R(2, observableField3);
                if (observableField3 != null) {
                    str4 = (String) observableField3.e();
                } else {
                    str4 = null;
                }
            }
            if ((j2 & 3080) != 0) {
                ObservableField observableField4 = aVar != null ? aVar.f41277f : null;
                j4 = 3584;
                R(3, observableField4);
                str = observableField4 != null ? (String) observableField4.e() : null;
                if ((j2 & 3088) == 0) {
                    z = false;
                } else {
                    if (aVar != null) {
                        observableBoolean = aVar.f41275d;
                    } else {
                        observableBoolean = null;
                    }
                    R(4, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                }
                if ((j2 & 3104) != 0) {
                    if (aVar != null) {
                        observableField2 = aVar.f41274c;
                    } else {
                        observableField2 = null;
                    }
                    j5 = 3328;
                    R(5, observableField2);
                    if (observableField2 != null) {
                        num = (Integer) observableField2.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                } else {
                    j5 = 3328;
                    iF = 0;
                }
                if ((j2 & 3136) == 0) {
                    str3 = null;
                } else {
                    if (aVar != null) {
                        observableField = aVar.f41281j;
                    } else {
                        observableField = null;
                    }
                    R(6, observableField);
                    if (observableField != null) {
                        str3 = (String) observableField.e();
                    } else {
                        str3 = null;
                    }
                }
                if ((j2 & 3200) != 0) {
                    if (aVar != null) {
                        observableInt3 = aVar.f41282k;
                    } else {
                        observableInt3 = null;
                    }
                    j3 = 3200;
                    R(7, observableInt3);
                    i4 = observableInt3 != null ? observableInt3.b : 0;
                    if ((j2 & j5) == 0) {
                        i5 = 0;
                    } else {
                        if (aVar != null) {
                            observableInt2 = aVar.f41280i;
                        } else {
                            observableInt2 = null;
                        }
                        R(8, observableInt2);
                        if (observableInt2 != null) {
                            i5 = observableInt2.b;
                        } else {
                            i5 = 0;
                        }
                    }
                    if ((j2 & j4) == 0) {
                        int i7 = i6;
                        str2 = str4;
                        i3 = i7;
                        f2 = f3;
                        i2 = 0;
                    } else {
                        if (aVar != null) {
                            observableInt = aVar.f41279h;
                        } else {
                            observableInt = null;
                        }
                        R(9, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            int i8 = i6;
                            str2 = str4;
                            i3 = i8;
                            f2 = f3;
                        } else {
                            int i9 = i6;
                            str2 = str4;
                            i3 = i9;
                            f2 = f3;
                            i2 = 0;
                        }
                    }
                } else {
                    j3 = 3200;
                }
                if ((j2 & j5) == 0) {
                    i5 = 0;
                } else {
                    if (aVar != null) {
                        observableInt2 = aVar.f41280i;
                    } else {
                        observableInt2 = null;
                    }
                    R(8, observableInt2);
                    if (observableInt2 != null) {
                        i5 = observableInt2.b;
                    } else {
                        i5 = 0;
                    }
                }
                if ((j2 & j4) == 0) {
                    int i10 = i6;
                    str2 = str4;
                    i3 = i10;
                    f2 = f3;
                    i2 = 0;
                } else {
                    if (aVar != null) {
                        observableInt = aVar.f41279h;
                    } else {
                        observableInt = null;
                    }
                    R(9, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        int i11 = i6;
                        str2 = str4;
                        i3 = i11;
                        f2 = f3;
                    } else {
                        int i12 = i6;
                        str2 = str4;
                        i3 = i12;
                        f2 = f3;
                        i2 = 0;
                    }
                }
            } else {
                j4 = 3584;
            }
            if ((j2 & 3088) == 0) {
                z = false;
            } else {
                if (aVar != null) {
                    observableBoolean = aVar.f41275d;
                } else {
                    observableBoolean = null;
                }
                R(4, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
            }
            if ((j2 & 3104) != 0) {
                if (aVar != null) {
                    observableField2 = aVar.f41274c;
                } else {
                    observableField2 = null;
                }
                j5 = 3328;
                R(5, observableField2);
                if (observableField2 != null) {
                    num = (Integer) observableField2.e();
                } else {
                    num = null;
                }
                iF = androidx.databinding.z.F(num);
            } else {
                j5 = 3328;
                iF = 0;
            }
            if ((j2 & 3136) == 0) {
                str3 = null;
            } else {
                if (aVar != null) {
                    observableField = aVar.f41281j;
                } else {
                    observableField = null;
                }
                R(6, observableField);
                if (observableField != null) {
                    str3 = (String) observableField.e();
                } else {
                    str3 = null;
                }
            }
            if ((j2 & 3200) != 0) {
                if (aVar != null) {
                    observableInt3 = aVar.f41282k;
                } else {
                    observableInt3 = null;
                }
                j3 = 3200;
                R(7, observableInt3);
                if (observableInt3 != null) {
                }
                if ((j2 & j5) == 0) {
                    i5 = 0;
                } else {
                    if (aVar != null) {
                        observableInt2 = aVar.f41280i;
                    } else {
                        observableInt2 = null;
                    }
                    R(8, observableInt2);
                    if (observableInt2 != null) {
                        i5 = observableInt2.b;
                    } else {
                        i5 = 0;
                    }
                }
                if ((j2 & j4) == 0) {
                    int i13 = i6;
                    str2 = str4;
                    i3 = i13;
                    f2 = f3;
                    i2 = 0;
                } else {
                    if (aVar != null) {
                        observableInt = aVar.f41279h;
                    } else {
                        observableInt = null;
                    }
                    R(9, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        int i14 = i6;
                        str2 = str4;
                        i3 = i14;
                        f2 = f3;
                    } else {
                        int i15 = i6;
                        str2 = str4;
                        i3 = i15;
                        f2 = f3;
                        i2 = 0;
                    }
                }
            } else {
                j3 = 3200;
            }
            if ((j2 & j5) == 0) {
                i5 = 0;
            } else {
                if (aVar != null) {
                    observableInt2 = aVar.f41280i;
                } else {
                    observableInt2 = null;
                }
                R(8, observableInt2);
                if (observableInt2 != null) {
                    i5 = observableInt2.b;
                } else {
                    i5 = 0;
                }
            }
            if ((j2 & j4) == 0) {
                int i16 = i6;
                str2 = str4;
                i3 = i16;
                f2 = f3;
                i2 = 0;
            } else {
                if (aVar != null) {
                    observableInt = aVar.f41279h;
                } else {
                    observableInt = null;
                }
                R(9, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                    int i17 = i6;
                    str2 = str4;
                    i3 = i17;
                    f2 = f3;
                } else {
                    int i18 = i6;
                    str2 = str4;
                    i3 = i18;
                    f2 = f3;
                    i2 = 0;
                }
            }
        } else {
            j3 = 3200;
            j4 = 3584;
            j5 = 3328;
            f2 = 0.0f;
            i2 = 0;
            i3 = 0;
            str = null;
            str2 = null;
            z = false;
            iF = 0;
            str3 = null;
            i4 = 0;
            i5 = 0;
        }
        if ((j2 & 3073) != 0) {
            kotlin.jvm.internal.m.d(this.x, i3);
        }
        if ((j2 & 3088) != 0) {
            CardView cardView = this.y;
            cardView.getClass();
            cardView.animate().cancel();
            if (z) {
                in.swiggy.android.restaurantlistingpage.repeatitems.e.m(cardView);
            } else {
                in.swiggy.android.restaurantlistingpage.repeatitems.e.k(cardView);
            }
        }
        if ((j2 & j5) != 0) {
            kotlin.jvm.internal.m.e0(this.y, i5);
        }
        if ((j2 & j4) != 0) {
            kotlin.jvm.internal.m.Y(this.z, i2);
            kotlin.jvm.internal.m.Y(this.A, i2);
        }
        if ((j2 & 3074) != 0) {
            in.swiggy.android.network.interceptors.v.A(this.A, f2);
        }
        if ((j2 & 3080) != 0) {
            com.bumptech.glide.d.y0(this.B, str);
        }
        if ((j2 & 3076) != 0) {
            com.bumptech.glide.d.y0(this.C, str2);
        }
        if ((j2 & 3104) != 0) {
            kotlin.jvm.internal.m.d(this.D, iF);
        }
        if ((j2 & 3136) != 0) {
            com.bumptech.glide.d.y0(this.D, str3);
        }
        if ((j2 & j3) != 0) {
            this.D.setTextColor(i4);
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
            this.E = 2048L;
        }
        C();
    }
}
