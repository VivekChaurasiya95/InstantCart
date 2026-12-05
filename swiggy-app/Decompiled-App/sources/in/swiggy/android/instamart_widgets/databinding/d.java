package in.swiggy.android.instamart_widgets.databinding;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.Unit;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends z implements in.swiggy.android.instamart_widgets.generated.callback.a {
    public static final SparseIntArray K;
    public final LinearLayout A;
    public final AppCompatImageView B;
    public final DlsTextView C;
    public final DlsTextView D;
    public in.swiggy.android.instamart_widgets.pdp.infocard.b E;
    public final ConstraintLayout F;
    public final in.swiggy.android.imshoppinglist.shoppingListV2.popup.g G;
    public c H;
    public c I;
    public long J;
    public final DlsIcon w;
    public final DlsTextView x;
    public final View y;
    public final ConstraintLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.instamart_widgets.e.divider, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(androidx.databinding.g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = z.x(gVar, view, 9, null, K);
        DlsIcon dlsIcon = (DlsIcon) objArrX[3];
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        View view2 = (View) objArrX[8];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        LinearLayout linearLayout = (LinearLayout) objArrX[5];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[7];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[6];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[2];
        this.w = dlsIcon;
        this.x = dlsTextView;
        this.y = view2;
        this.z = constraintLayout;
        this.A = linearLayout;
        this.B = appCompatImageView;
        this.C = dlsTextView2;
        this.D = dlsTextView3;
        this.J = -1L;
        dlsIcon.setTag(null);
        dlsTextView.setTag(null);
        constraintLayout.setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[0];
        this.F = constraintLayout2;
        constraintLayout2.setTag(null);
        linearLayout.setTag(null);
        appCompatImageView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        K(view);
        this.G = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(this, 6);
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
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.J |= 8;
            }
            return true;
        }
        if (i2 != 4) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.J |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.E = (in.swiggy.android.instamart_widgets.pdp.infocard.b) obj;
        synchronized (this) {
            this.J |= 32;
        }
        c(225);
        C();
        return true;
    }

    @Override // in.swiggy.android.instamart_widgets.generated.callback.a
    public final Unit a() {
        in.swiggy.android.instamart_widgets.pdp.infocard.b bVar = this.E;
        if (bVar == null) {
            return null;
        }
        DlsTextView dlsTextView = this.x;
        dlsTextView.getClass();
        ObservableBoolean observableBoolean = bVar.p;
        if (observableBoolean.b || dlsTextView.getLineCount() <= 4) {
            return null;
        }
        observableBoolean.f(true);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x014c  */
    /* JADX WARN: Code duplicated, block: B:103:0x0156 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x0158  */
    /* JADX WARN: Code duplicated, block: B:105:0x015b  */
    /* JADX WARN: Code duplicated, block: B:107:0x015f  */
    /* JADX WARN: Code duplicated, block: B:108:0x0162  */
    /* JADX WARN: Code duplicated, block: B:110:0x016f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0176  */
    /* JADX WARN: Code duplicated, block: B:144:0x01f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:145:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:148:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:151:0x0205 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:152:0x0207  */
    /* JADX WARN: Code duplicated, block: B:153:0x020a  */
    /* JADX WARN: Code duplicated, block: B:156:0x0212 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:157:0x0214  */
    /* JADX WARN: Code duplicated, block: B:158:0x0217  */
    /* JADX WARN: Code duplicated, block: B:160:0x021b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:161:0x021d  */
    /* JADX WARN: Code duplicated, block: B:163:0x0223  */
    /* JADX WARN: Code duplicated, block: B:166:0x022b  */
    /* JADX WARN: Code duplicated, block: B:167:0x0238  */
    /* JADX WARN: Code duplicated, block: B:168:0x0245  */
    /* JADX WARN: Code duplicated, block: B:171:0x024e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:173:0x0251  */
    /* JADX WARN: Code duplicated, block: B:175:0x0255  */
    /* JADX WARN: Code duplicated, block: B:176:0x0258  */
    /* JADX WARN: Code duplicated, block: B:178:0x025c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:179:0x025e  */
    /* JADX WARN: Code duplicated, block: B:181:0x0263  */
    /* JADX WARN: Code duplicated, block: B:183:0x0268  */
    /* JADX WARN: Code duplicated, block: B:184:0x026b  */
    /* JADX WARN: Code duplicated, block: B:186:0x0276  */
    /* JADX WARN: Code duplicated, block: B:189:0x0280 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:190:0x0282  */
    /* JADX WARN: Code duplicated, block: B:193:0x028a  */
    /* JADX WARN: Code duplicated, block: B:194:0x028d  */
    /* JADX WARN: Code duplicated, block: B:197:0x0295 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:198:0x0297  */
    /* JADX WARN: Code duplicated, block: B:199:0x029a  */
    /* JADX WARN: Code duplicated, block: B:200:0x029d  */
    /* JADX WARN: Code duplicated, block: B:203:0x02a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:205:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:207:0x02ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:208:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:210:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:212:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:213:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:215:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:218:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:220:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:224:0x02df  */
    /* JADX WARN: Code duplicated, block: B:227:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:230:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:233:0x030d  */
    /* JADX WARN: Code duplicated, block: B:236:0x0326  */
    /* JADX WARN: Code duplicated, block: B:239:0x0340  */
    /* JADX WARN: Code duplicated, block: B:242:0x034b  */
    /* JADX WARN: Code duplicated, block: B:245:0x0356  */
    /* JADX WARN: Code duplicated, block: B:252:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x008b  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:78:0x0110 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x0112  */
    /* JADX WARN: Code duplicated, block: B:80:0x0115  */
    /* JADX WARN: Code duplicated, block: B:83:0x011b  */
    /* JADX WARN: Code duplicated, block: B:84:0x011e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0125 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0127  */
    /* JADX WARN: Code duplicated, block: B:89:0x012a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0134 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0136  */
    /* JADX WARN: Code duplicated, block: B:94:0x013c  */
    /* JADX WARN: Code duplicated, block: B:97:0x0144 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x0146  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        String str;
        int i2;
        boolean z;
        boolean z2;
        c cVar;
        ObservableBoolean observableBoolean;
        String str2;
        c cVar2;
        int iIntValue;
        int i3;
        in.swiggy.android.dls.span.e eVar;
        boolean z3;
        int i4;
        ObservableBoolean observableBoolean2;
        boolean z4;
        long j7;
        boolean z5;
        int i5;
        long j8;
        Drawable drawableQ;
        long j9;
        int i6;
        TextUtils.TruncateAt truncateAt;
        boolean z6;
        long j10;
        int i7;
        int i8;
        long j11;
        boolean z7;
        TextUtils.TruncateAt truncateAt2;
        long j12;
        boolean z8;
        AppCompatImageView appCompatImageView;
        long j13;
        int i9;
        ObservableBoolean observableBoolean3;
        String str3;
        int i10;
        long j14;
        synchronized (this) {
            j2 = this.J;
            this.J = 0L;
        }
        in.swiggy.android.instamart_widgets.pdp.infocard.b bVar = this.E;
        if ((127 & j2) != 0) {
            if ((j2 & 96) == 0 || bVar == null) {
                j4 = 4096;
                iIntValue = 0;
                cVar = null;
                cVar2 = null;
            } else {
                cVar = this.H;
                if (cVar == null) {
                    cVar = new c(1);
                    this.H = cVar;
                }
                cVar.b = bVar;
                j4 = 4096;
                cVar2 = this.I;
                if (cVar2 == null) {
                    cVar2 = new c(0);
                    this.I = cVar2;
                }
                cVar2.b = bVar;
                iIntValue = ((Number) bVar.f54775j.getF87262a()).intValue();
            }
            if ((j2 & 97) == 0) {
                eVar = null;
            } else {
                ObservableField observableField = bVar != null ? bVar.f54778m : null;
                R(0, observableField);
                if (observableField != null) {
                    eVar = (in.swiggy.android.dls.span.e) observableField.e();
                } else {
                    eVar = null;
                }
            }
            if ((j2 & 98) == 0) {
                str2 = null;
            } else {
                ObservableField observableField2 = bVar != null ? bVar.f54777l : null;
                R(1, observableField2);
                if (observableField2 != null) {
                    str2 = (String) observableField2.e();
                } else {
                    str2 = null;
                }
            }
            long j15 = j2 & 108;
            if (j15 != 0) {
                observableBoolean = bVar != null ? bVar.p : null;
                R(2, observableBoolean);
                j5 = 33554432;
                z3 = observableBoolean != null ? observableBoolean.b : false;
                if (j15 != 0) {
                    j2 = z3 ? j2 | FileUtils.ONE_KB : j2 | 512;
                }
                if ((j2 & 524288) != 0) {
                    j2 = z3 ? j2 | 67108864 : j2 | 33554432;
                }
            } else {
                j5 = 33554432;
                observableBoolean = null;
                z3 = false;
            }
            long j16 = j2 & 104;
            j3 = 67108864;
            if (j16 != 0) {
                observableBoolean2 = bVar != null ? bVar.n : null;
                R(3, observableBoolean2);
                z2 = observableBoolean2 != null ? observableBoolean2.b : false;
                if (j16 != 0) {
                    j2 = z2 ? j2 | 65792 : j2 | 32896;
                }
                i4 = z2 ? 0 : 8;
                i9 = z2 ? 180 : 0;
                if ((j2 & 124) != 0) {
                    if (bVar != null) {
                        observableBoolean3 = bVar.o;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(4, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z = observableBoolean3.b;
                    } else {
                        z = false;
                    }
                    if ((j2 & 120) != 0) {
                        if (z) {
                            j2 |= j4;
                        } else {
                            j2 |= 2048;
                        }
                    }
                    if ((j2 & 116) != 0) {
                        if (z) {
                            j2 |= 269484032;
                        } else {
                            j2 |= 134742016;
                        }
                    }
                    if ((j2 & 112) != 0) {
                        if (z) {
                            j14 = 1077936128;
                        } else {
                            j14 = 538968064;
                        }
                        j2 |= j14;
                    }
                    if ((j2 & 112) != 0) {
                        if (z) {
                            str3 = "Show less";
                        } else {
                            str3 = "Show more";
                        }
                        if (z) {
                            i10 = 0;
                        } else {
                            i10 = 16;
                        }
                        i3 = i9;
                        long j17 = j2;
                        str = str3;
                        i2 = i10;
                        j6 = j17;
                    } else {
                        j6 = j2;
                        i3 = i9;
                        str = null;
                        i2 = 0;
                    }
                } else {
                    j6 = j2;
                    i3 = i9;
                    str = null;
                    i2 = 0;
                    z = false;
                }
            } else {
                z2 = false;
                i4 = 0;
                observableBoolean2 = null;
            }
            if ((j2 & 124) != 0) {
                if (bVar != null) {
                    observableBoolean3 = bVar.o;
                } else {
                    observableBoolean3 = null;
                }
                R(4, observableBoolean3);
                if (observableBoolean3 != null) {
                    z = observableBoolean3.b;
                } else {
                    z = false;
                }
                if ((j2 & 120) != 0) {
                    if (z) {
                        j2 |= j4;
                    } else {
                        j2 |= 2048;
                    }
                }
                if ((j2 & 116) != 0) {
                    if (z) {
                        j2 |= 269484032;
                    } else {
                        j2 |= 134742016;
                    }
                }
                if ((j2 & 112) != 0) {
                    if (z) {
                        j14 = 1077936128;
                    } else {
                        j14 = 538968064;
                    }
                    j2 |= j14;
                }
                if ((j2 & 112) != 0) {
                    if (z) {
                        str3 = "Show less";
                    } else {
                        str3 = "Show more";
                    }
                    if (z) {
                        i10 = 0;
                    } else {
                        i10 = 16;
                    }
                    i3 = i9;
                    long j18 = j2;
                    str = str3;
                    i2 = i10;
                    j6 = j18;
                } else {
                    j6 = j2;
                    i3 = i9;
                    str = null;
                    i2 = 0;
                }
            } else {
                j6 = j2;
                i3 = i9;
                str = null;
                i2 = 0;
                z = false;
            }
        } else {
            j3 = 67108864;
            j4 = 4096;
            j5 = 33554432;
            j6 = j2;
            str = null;
            i2 = 0;
            z = false;
            z2 = false;
            cVar = null;
            observableBoolean = null;
            str2 = null;
            cVar2 = null;
            iIntValue = 0;
            i3 = 0;
            eVar = null;
            z3 = false;
            i4 = 0;
            observableBoolean2 = null;
        }
        if ((j6 & 134742016) != 0) {
            if (bVar != null) {
                observableBoolean = bVar.p;
            }
            z4 = z;
            R(2, observableBoolean);
            if (observableBoolean != null) {
                z3 = observableBoolean.b;
            }
            if ((j6 & 108) != 0) {
                j7 = z3 ? j6 | FileUtils.ONE_KB : j6 | 512;
            } else {
                j7 = j6;
            }
            if ((j7 & 524288) != 0) {
                j7 = z3 ? j7 | j3 : j7 | j5;
            }
            z5 = (j7 & 134217728) != 0 ? !z3 : false;
            if ((j7 & 524288) != 0) {
                i5 = z3 ? 4 : Integer.MAX_VALUE;
            }
            if ((j7 & j4) != 0) {
                if (bVar != null) {
                    observableBoolean2 = bVar.n;
                }
                R(3, observableBoolean2);
                if (observableBoolean2 != null) {
                    z2 = observableBoolean2.b;
                }
                if ((j7 & 104) != 0) {
                    if (z2) {
                        j7 |= 65792;
                    } else {
                        j7 |= 32896;
                    }
                }
            }
            j8 = j7 & 120;
            if (j8 != 0) {
                if (z4) {
                    z8 = z2;
                } else {
                    z8 = false;
                }
                if (j8 != 0) {
                    if (z8) {
                        j13 = 262144;
                    } else {
                        j13 = 131072;
                    }
                    j7 |= j13;
                }
                appCompatImageView = this.B;
                if (z8) {
                    drawableQ = com.bumptech.glide.e.q(appCompatImageView.getContext(), in.swiggy.dls.componentkit.f.dls_ck_minus_12dp);
                } else {
                    drawableQ = com.bumptech.glide.e.q(appCompatImageView.getContext(), in.swiggy.android.composer.c.ic_plus_one_cross);
                }
            } else {
                drawableQ = null;
            }
            j9 = j7 & 116;
            if (j9 != 0) {
                int i11 = z4 ? Integer.MAX_VALUE : i5;
                if (z4) {
                    z7 = true;
                } else {
                    z7 = z5;
                }
                if (j9 != 0) {
                    if (z7) {
                        j12 = 16384;
                    } else {
                        j12 = 8192;
                    }
                    j7 |= j12;
                }
                if (z7) {
                    truncateAt2 = null;
                } else {
                    truncateAt2 = TextUtils.TruncateAt.END;
                }
                i6 = i11;
                truncateAt = truncateAt2;
            } else {
                i6 = 0;
                truncateAt = null;
            }
            if ((j7 & FileUtils.ONE_KB) != 0) {
                if (bVar != null) {
                    observableBoolean2 = bVar.n;
                }
                R(3, observableBoolean2);
                if (observableBoolean2 != null) {
                    z6 = observableBoolean2.b;
                } else {
                    z6 = z2;
                }
                if ((j7 & 104) != 0) {
                    if (z6) {
                        j7 |= 65792;
                    } else {
                        j7 |= 32896;
                    }
                }
            } else {
                z6 = z2;
            }
            j10 = j7 & 108;
            if (j10 != 0) {
                if (!z3) {
                    z6 = false;
                }
                if (j10 != 0) {
                    if (z6) {
                        j11 = 16777216;
                    } else {
                        j11 = 8388608;
                    }
                    j7 |= j11;
                }
                if (z6) {
                    i8 = 0;
                } else {
                    i8 = 8;
                }
                i7 = i8;
            } else {
                i7 = 0;
            }
            if ((j7 & 104) != 0) {
                if (z.p >= 11) {
                    this.w.setRotation(i3);
                }
                kotlin.jvm.internal.m.d(this.x, i4);
            }
            if ((j7 & 97) != 0) {
                in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.x, eVar);
            }
            if ((j7 & 112) != 0) {
                in.swiggy.android.network.interceptors.v.A(this.x, i2);
                com.bumptech.glide.d.y0(this.C, str);
            }
            if ((j7 & 116) != 0) {
                this.x.setMaxLines(i6);
                this.x.setEllipsize(truncateAt);
            }
            if ((j7 & 64) != 0) {
                DlsTextView dlsTextView = this.x;
                in.swiggy.android.imshoppinglist.shoppingListV2.popup.g gVar = this.G;
                dlsTextView.getClass();
                gVar.getClass();
                dlsTextView.addOnLayoutChangeListener(new androidx.camera.view.f(gVar, 5));
            }
            if ((j7 & 96) != 0) {
                com.facebook.appevents.c.o0(this.z, cVar2);
                kotlin.jvm.internal.m.X(this.F, iIntValue);
                com.facebook.appevents.c.o0(this.A, cVar);
                com.facebook.appevents.c.o0(this.B, cVar);
            }
            if ((j7 & 108) != 0) {
                kotlin.jvm.internal.m.d(this.A, i7);
            }
            if ((j7 & 120) != 0) {
                this.B.setImageDrawable(drawableQ);
            }
            if ((j7 & 98) != 0) {
                com.bumptech.glide.d.y0(this.D, str2);
            }
        }
        z4 = z;
        j7 = j6;
        z5 = false;
        i5 = 0;
        if ((j7 & j4) != 0) {
            if (bVar != null) {
                observableBoolean2 = bVar.n;
            }
            R(3, observableBoolean2);
            if (observableBoolean2 != null) {
                z2 = observableBoolean2.b;
            }
            if ((j7 & 104) != 0) {
                if (z2) {
                    j7 |= 65792;
                } else {
                    j7 |= 32896;
                }
            }
        }
        j8 = j7 & 120;
        if (j8 != 0) {
            if (z4) {
                z8 = z2;
            } else {
                z8 = false;
            }
            if (j8 != 0) {
                if (z8) {
                    j13 = 262144;
                } else {
                    j13 = 131072;
                }
                j7 |= j13;
            }
            appCompatImageView = this.B;
            if (z8) {
                drawableQ = com.bumptech.glide.e.q(appCompatImageView.getContext(), in.swiggy.dls.componentkit.f.dls_ck_minus_12dp);
            } else {
                drawableQ = com.bumptech.glide.e.q(appCompatImageView.getContext(), in.swiggy.android.composer.c.ic_plus_one_cross);
            }
        } else {
            drawableQ = null;
        }
        j9 = j7 & 116;
        if (j9 != 0) {
            if (z4) {
            }
            if (z4) {
                z7 = true;
            } else {
                z7 = z5;
            }
            if (j9 != 0) {
                if (z7) {
                    j12 = 16384;
                } else {
                    j12 = 8192;
                }
                j7 |= j12;
            }
            if (z7) {
                truncateAt2 = null;
            } else {
                truncateAt2 = TextUtils.TruncateAt.END;
            }
            i6 = i11;
            truncateAt = truncateAt2;
        } else {
            i6 = 0;
            truncateAt = null;
        }
        if ((j7 & FileUtils.ONE_KB) != 0) {
            if (bVar != null) {
                observableBoolean2 = bVar.n;
            }
            R(3, observableBoolean2);
            if (observableBoolean2 != null) {
                z6 = observableBoolean2.b;
            } else {
                z6 = z2;
            }
            if ((j7 & 104) != 0) {
                if (z6) {
                    j7 |= 65792;
                } else {
                    j7 |= 32896;
                }
            }
        } else {
            z6 = z2;
        }
        j10 = j7 & 108;
        if (j10 != 0) {
            if (!z3) {
                z6 = false;
            }
            if (j10 != 0) {
                if (z6) {
                    j11 = 16777216;
                } else {
                    j11 = 8388608;
                }
                j7 |= j11;
            }
            if (z6) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            i7 = i8;
        } else {
            i7 = 0;
        }
        if ((j7 & 104) != 0) {
            if (z.p >= 11) {
                this.w.setRotation(i3);
            }
            kotlin.jvm.internal.m.d(this.x, i4);
        }
        if ((j7 & 97) != 0) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.x, eVar);
        }
        if ((j7 & 112) != 0) {
            in.swiggy.android.network.interceptors.v.A(this.x, i2);
            com.bumptech.glide.d.y0(this.C, str);
        }
        if ((j7 & 116) != 0) {
            this.x.setMaxLines(i6);
            this.x.setEllipsize(truncateAt);
        }
        if ((j7 & 64) != 0) {
            DlsTextView dlsTextView2 = this.x;
            in.swiggy.android.imshoppinglist.shoppingListV2.popup.g gVar2 = this.G;
            dlsTextView2.getClass();
            gVar2.getClass();
            dlsTextView2.addOnLayoutChangeListener(new androidx.camera.view.f(gVar2, 5));
        }
        if ((j7 & 96) != 0) {
            com.facebook.appevents.c.o0(this.z, cVar2);
            kotlin.jvm.internal.m.X(this.F, iIntValue);
            com.facebook.appevents.c.o0(this.A, cVar);
            com.facebook.appevents.c.o0(this.B, cVar);
        }
        if ((j7 & 108) != 0) {
            kotlin.jvm.internal.m.d(this.A, i7);
        }
        if ((j7 & 120) != 0) {
            this.B.setImageDrawable(drawableQ);
        }
        if ((j7 & 98) != 0) {
            com.bumptech.glide.d.y0(this.D, str2);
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
            this.J = 64L;
        }
        C();
    }
}
