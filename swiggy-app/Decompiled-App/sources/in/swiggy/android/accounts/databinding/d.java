package in.swiggy.android.accounts.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.g;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.accounts.e;
import in.swiggy.android.accounts.f;
import in.swiggy.android.accounts.viewmodel.m;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.view.SwiggyTextView;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends z {
    public static final androidx.work.impl.model.z J;
    public static final SparseIntArray K;
    public final SwiggyTextView A;
    public final SwiggyTextView B;
    public final ImageView C;
    public final ConstraintLayout D;
    public final SwiggyTextView E;
    public final View F;
    public m G;
    public final c H;
    public long I;
    public final a w;
    public final ComposeView x;
    public final ComposeView y;
    public final RelativeLayout z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(13);
        J = zVar;
        zVar.Q(0, new String[]{"custom_drop_down_menu"}, new int[]{11}, new int[]{f.custom_drop_down_menu});
        zVar.Q(5, new String[]{"account_help_pill"}, new int[]{10}, new int[]{f.account_help_pill});
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(e.nps_icon, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar, View view) {
        super(17, view, gVar);
        Object[] objArrX = z.x(gVar, view, 13, J, K);
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        a aVar = (a) objArrX[10];
        ComposeView composeView = (ComposeView) objArrX[1];
        ComposeView composeView2 = (ComposeView) objArrX[9];
        RelativeLayout relativeLayout = (RelativeLayout) objArrX[2];
        SwiggyTextView swiggyTextView = (SwiggyTextView) objArrX[3];
        SwiggyTextView swiggyTextView2 = (SwiggyTextView) objArrX[4];
        ImageView imageView = (ImageView) objArrX[6];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[5];
        SwiggyTextView swiggyTextView3 = (SwiggyTextView) objArrX[7];
        View view2 = (View) objArrX[8];
        this.w = aVar;
        this.x = composeView;
        this.y = composeView2;
        this.z = relativeLayout;
        this.A = swiggyTextView;
        this.B = swiggyTextView2;
        this.C = imageView;
        this.D = constraintLayout;
        this.E = swiggyTextView3;
        this.F = view2;
        this.I = -1L;
        frameLayout.setTag(null);
        if (aVar != null) {
            aVar.f10148k = this;
        }
        composeView.setTag(null);
        composeView2.setTag(null);
        c cVar = (c) objArrX[11];
        this.H = cVar;
        if (cVar != null) {
            cVar.f10148k = this;
        }
        relativeLayout.setTag(null);
        swiggyTextView.setTag(null);
        swiggyTextView2.setTag(null);
        imageView.setTag(null);
        constraintLayout.setTag(null);
        swiggyTextView3.setTag(null);
        view2.setTag(null);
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
                    this.I |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 65536;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
        this.H.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        m mVar = (m) obj;
        R(4, mVar);
        this.G = mVar;
        synchronized (this) {
            this.I |= 16;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0140  */
    /* JADX WARN: Code duplicated, block: B:103:0x014b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x014d  */
    /* JADX WARN: Code duplicated, block: B:106:0x0152  */
    /* JADX WARN: Code duplicated, block: B:109:0x015b  */
    /* JADX WARN: Code duplicated, block: B:110:0x015e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0167 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x0169  */
    /* JADX WARN: Code duplicated, block: B:117:0x016e  */
    /* JADX WARN: Code duplicated, block: B:120:0x0177  */
    /* JADX WARN: Code duplicated, block: B:121:0x017a  */
    /* JADX WARN: Code duplicated, block: B:125:0x0183 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x0185  */
    /* JADX WARN: Code duplicated, block: B:128:0x018a  */
    /* JADX WARN: Code duplicated, block: B:131:0x0193  */
    /* JADX WARN: Code duplicated, block: B:132:0x019a  */
    /* JADX WARN: Code duplicated, block: B:134:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:137:0x01ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:140:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:143:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:144:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:147:0x01c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:148:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:150:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:152:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:153:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:155:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:158:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:160:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:161:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:164:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:165:0x0206  */
    /* JADX WARN: Code duplicated, block: B:169:0x0211 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0059  */
    /* JADX WARN: Code duplicated, block: B:170:0x0213  */
    /* JADX WARN: Code duplicated, block: B:172:0x0218  */
    /* JADX WARN: Code duplicated, block: B:175:0x0221  */
    /* JADX WARN: Code duplicated, block: B:176:0x0224  */
    /* JADX WARN: Code duplicated, block: B:178:0x0227  */
    /* JADX WARN: Code duplicated, block: B:179:0x0229  */
    /* JADX WARN: Code duplicated, block: B:181:0x022c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:182:0x022e  */
    /* JADX WARN: Code duplicated, block: B:185:0x0250  */
    /* JADX WARN: Code duplicated, block: B:186:0x0256  */
    /* JADX WARN: Code duplicated, block: B:205:0x02c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:207:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:209:0x02ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:210:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:212:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:215:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:216:0x02e0 A[PHI: r55
  0x02e0: PHI (r55v2 long) = (r55v1 long), (r55v4 long) binds: [B:204:0x02c6, B:213:0x02da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:219:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:220:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:223:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:226:0x0307  */
    /* JADX WARN: Code duplicated, block: B:234:0x032e  */
    /* JADX WARN: Code duplicated, block: B:237:0x033b  */
    /* JADX WARN: Code duplicated, block: B:240:0x0355  */
    /* JADX WARN: Code duplicated, block: B:243:0x0360  */
    /* JADX WARN: Code duplicated, block: B:246:0x036b  */
    /* JADX WARN: Code duplicated, block: B:249:0x0376  */
    /* JADX WARN: Code duplicated, block: B:252:0x0381  */
    /* JADX WARN: Code duplicated, block: B:255:0x0391  */
    /* JADX WARN: Code duplicated, block: B:258:0x039e  */
    /* JADX WARN: Code duplicated, block: B:261:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:267:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:269:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:274:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:275:0x0409  */
    /* JADX WARN: Code duplicated, block: B:278:0x043b  */
    /* JADX WARN: Code duplicated, block: B:281:0x0453  */
    /* JADX WARN: Code duplicated, block: B:40:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x009d  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00da  */
    /* JADX WARN: Code duplicated, block: B:66:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:78:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:80:0x0102  */
    /* JADX WARN: Code duplicated, block: B:81:0x0105  */
    /* JADX WARN: Code duplicated, block: B:84:0x010d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0114  */
    /* JADX WARN: Code duplicated, block: B:89:0x011e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x0120  */
    /* JADX WARN: Code duplicated, block: B:91:0x0123  */
    /* JADX WARN: Code duplicated, block: B:94:0x012b  */
    /* JADX WARN: Code duplicated, block: B:95:0x012e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0135 A[ADDED_TO_REGION] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        int i2;
        int i3;
        int i4;
        Boolean bool;
        in.swiggy.android.accounts.viewmodel.b bVar;
        in.swiggy.android.accounts.help.b bVar2;
        int i5;
        in.swiggy.android.accounts.viewmodel.f fVar;
        String str;
        Drawable drawable;
        int i6;
        int i7;
        String str2;
        in.swiggy.android.accounts.viewmodel.f fVar2;
        ObservableInt observableInt;
        boolean z;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        Drawable drawable2;
        int i13;
        boolean z2;
        long j8;
        int i14;
        ConstraintLayout constraintLayout;
        int i15;
        ConstraintLayout constraintLayout2;
        long j9;
        int i16;
        in.swiggy.android.accounts.viewmodel.b bVar3;
        int i17;
        int iF;
        long j10;
        long j11;
        long j12;
        long j13;
        ObservableInt observableInt2;
        int i18;
        boolean z3;
        ObservableField observableField;
        ObservableField observableField2;
        Boolean bool2;
        boolean zG;
        int i19;
        long j14;
        ObservableField observableField3;
        Integer num;
        ObservableInt observableInt3;
        ObservableInt observableInt4;
        ObservableInt observableInt5;
        ObservableField observableField4;
        ObservableField observableField5;
        ObservableInt observableInt6;
        ObservableInt observableInt7;
        ObservableInt observableInt8;
        synchronized (this) {
            j2 = this.I;
            this.I = 0L;
        }
        m mVar = this.G;
        if ((262135 & j2) != 0) {
            if ((j2 & 131089) == 0) {
                str = null;
            } else {
                ObservableField observableField6 = mVar != null ? mVar.y2 : null;
                R(0, observableField6);
                if (observableField6 != null) {
                    str = (String) observableField6.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 131090) != 0) {
                observableInt = mVar != null ? mVar.p1 : null;
                R(1, observableInt);
                j4 = 163856;
                i8 = observableInt != null ? observableInt.b : 0;
            } else {
                j4 = 163856;
                i8 = 0;
                observableInt = null;
            }
            if ((j2 & 131092) != 0) {
                ObservableInt observableInt9 = mVar != null ? mVar.y1 : null;
                j5 = 147472;
                R(2, observableInt9);
                if (observableInt9 != null) {
                    i7 = observableInt9.b;
                }
                if ((j2 & 131120) == 0) {
                    i16 = 0;
                } else {
                    if (mVar != null) {
                        observableInt8 = mVar.x1;
                    } else {
                        observableInt8 = null;
                    }
                    R(5, observableInt8);
                    if (observableInt8 != null) {
                        i16 = observableInt8.b;
                    } else {
                        i16 = 0;
                    }
                }
                if ((j2 & 131152) != 0) {
                    if (mVar != null) {
                        observableInt7 = mVar.A1;
                    } else {
                        observableInt7 = null;
                    }
                    j6 = 139280;
                    R(6, observableInt7);
                    if (observableInt7 != null) {
                        i3 = observableInt7.b;
                    }
                    if ((j2 & 131216) == 0) {
                        i5 = 0;
                    } else {
                        if (mVar != null) {
                            observableInt6 = mVar.C1;
                        } else {
                            observableInt6 = null;
                        }
                        R(7, observableInt6);
                        if (observableInt6 != null) {
                            i5 = observableInt6.b;
                        } else {
                            i5 = 0;
                        }
                    }
                    if ((j2 & 131344) == 0) {
                        str2 = null;
                    } else {
                        if (mVar != null) {
                            observableField5 = mVar.z2;
                        } else {
                            observableField5 = null;
                        }
                        R(8, observableField5);
                        if (observableField5 != null) {
                            str2 = (String) observableField5.e();
                        } else {
                            str2 = null;
                        }
                    }
                    if ((j2 & 131600) != 0) {
                        j7 = 135184;
                        if (mVar != null) {
                            observableField4 = mVar.Y1;
                        } else {
                            observableField4 = null;
                        }
                        R(9, observableField4);
                        bVar2 = observableField4 != null ? (in.swiggy.android.accounts.help.b) observableField4.e() : null;
                        if ((j2 & 132112) == 0) {
                            i11 = 0;
                        } else {
                            if (mVar != null) {
                                observableInt5 = mVar.c1;
                            } else {
                                observableInt5 = null;
                            }
                            R(10, observableInt5);
                            if (observableInt5 != null) {
                                i11 = observableInt5.b;
                            } else {
                                i11 = 0;
                            }
                        }
                        if ((j2 & 131088) != 0 || mVar == null) {
                            bVar3 = null;
                            fVar = null;
                            fVar2 = null;
                        } else {
                            fVar2 = mVar.B3;
                            fVar = mVar.f2;
                            bVar3 = mVar.B2;
                        }
                        if ((j2 & 133136) != 0) {
                            if (mVar != null) {
                                observableInt4 = mVar.U1;
                            } else {
                                observableInt4 = null;
                            }
                            bVar = bVar3;
                            R(11, observableInt4);
                            i17 = observableInt4 != null ? observableInt4.b : 0;
                            if ((j2 & j7) != 0) {
                                if (mVar != null) {
                                    observableInt3 = mVar.g1;
                                } else {
                                    observableInt3 = null;
                                }
                                i6 = i17;
                                R(12, observableInt3);
                                i10 = observableInt3 != null ? observableInt3.b : 0;
                                if ((j2 & j6) != 0) {
                                    if (mVar != null) {
                                        observableField3 = mVar.x2;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(13, observableField3);
                                    if (observableField3 != null) {
                                        num = (Integer) observableField3.e();
                                    } else {
                                        num = null;
                                    }
                                    iF = z.F(num);
                                } else {
                                    iF = 0;
                                }
                                j10 = j2 & j5;
                                i4 = iF;
                                if (j10 != 0) {
                                    if (mVar != null) {
                                        observableField2 = mVar.v3;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(14, observableField2);
                                    if (observableField2 != null) {
                                        bool2 = (Boolean) observableField2.e();
                                    } else {
                                        bool2 = null;
                                    }
                                    zG = z.G(bool2);
                                    if (j10 != 0) {
                                        if (zG) {
                                            j14 = 262144;
                                        } else {
                                            j14 = 524288;
                                        }
                                        j2 |= j14;
                                    }
                                    if (zG) {
                                        i19 = 8;
                                    } else {
                                        i19 = 0;
                                    }
                                    long j15 = j2;
                                    bool = bool2;
                                    i2 = i19;
                                    j11 = j15;
                                } else {
                                    j11 = j2;
                                    bool = null;
                                    i2 = 0;
                                }
                                if ((j11 & j4) != 0) {
                                    j12 = j11;
                                    if (mVar != null) {
                                        observableField = mVar.e1;
                                    } else {
                                        observableField = null;
                                    }
                                    R(15, observableField);
                                    Drawable drawable3 = observableField != null ? (Drawable) observableField.e() : null;
                                    j13 = j12 & 196626;
                                    Drawable drawable4 = drawable3;
                                    if (j13 != 0) {
                                        if (mVar != null) {
                                            observableInt2 = mVar.T1;
                                        } else {
                                            observableInt2 = null;
                                        }
                                        R(16, observableInt2);
                                        if (observableInt2 != null) {
                                            i18 = observableInt2.b;
                                        } else {
                                            i18 = 0;
                                        }
                                        if (i18 == 0) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (j13 != 0) {
                                            if (z3) {
                                                j12 |= 2097152;
                                            } else {
                                                j12 |= FileUtils.ONE_MB;
                                            }
                                        }
                                        z = z3;
                                        j3 = j12;
                                    } else {
                                        j3 = j12;
                                        z = false;
                                    }
                                    i9 = i16;
                                    drawable = drawable4;
                                } else {
                                    j12 = j11;
                                }
                                j13 = j12 & 196626;
                                Drawable drawable5 = drawable3;
                                if (j13 != 0) {
                                    if (mVar != null) {
                                        observableInt2 = mVar.T1;
                                    } else {
                                        observableInt2 = null;
                                    }
                                    R(16, observableInt2);
                                    if (observableInt2 != null) {
                                        i18 = observableInt2.b;
                                    } else {
                                        i18 = 0;
                                    }
                                    if (i18 == 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (j13 != 0) {
                                        if (z3) {
                                            j12 |= 2097152;
                                        } else {
                                            j12 |= FileUtils.ONE_MB;
                                        }
                                    }
                                    z = z3;
                                    j3 = j12;
                                } else {
                                    j3 = j12;
                                    z = false;
                                }
                                i9 = i16;
                                drawable = drawable5;
                            } else {
                                i6 = i17;
                            }
                            if ((j2 & j6) != 0) {
                                if (mVar != null) {
                                    observableField3 = mVar.x2;
                                } else {
                                    observableField3 = null;
                                }
                                R(13, observableField3);
                                if (observableField3 != null) {
                                    num = (Integer) observableField3.e();
                                } else {
                                    num = null;
                                }
                                iF = z.F(num);
                            } else {
                                iF = 0;
                            }
                            j10 = j2 & j5;
                            i4 = iF;
                            if (j10 != 0) {
                                if (mVar != null) {
                                    observableField2 = mVar.v3;
                                } else {
                                    observableField2 = null;
                                }
                                R(14, observableField2);
                                if (observableField2 != null) {
                                    bool2 = (Boolean) observableField2.e();
                                } else {
                                    bool2 = null;
                                }
                                zG = z.G(bool2);
                                if (j10 != 0) {
                                    if (zG) {
                                        j14 = 524288;
                                    } else {
                                        j14 = 262144;
                                    }
                                    j2 |= j14;
                                }
                                if (zG) {
                                    i19 = 0;
                                } else {
                                    i19 = 8;
                                }
                                long j16 = j2;
                                bool = bool2;
                                i2 = i19;
                                j11 = j16;
                            } else {
                                j11 = j2;
                                bool = null;
                                i2 = 0;
                            }
                            if ((j11 & j4) != 0) {
                                j12 = j11;
                                if (mVar != null) {
                                    observableField = mVar.e1;
                                } else {
                                    observableField = null;
                                }
                                R(15, observableField);
                                if (observableField != null) {
                                }
                                j13 = j12 & 196626;
                                Drawable drawable6 = drawable3;
                                if (j13 != 0) {
                                    if (mVar != null) {
                                        observableInt2 = mVar.T1;
                                    } else {
                                        observableInt2 = null;
                                    }
                                    R(16, observableInt2);
                                    if (observableInt2 != null) {
                                        i18 = observableInt2.b;
                                    } else {
                                        i18 = 0;
                                    }
                                    if (i18 == 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (j13 != 0) {
                                        if (z3) {
                                            j12 |= 2097152;
                                        } else {
                                            j12 |= FileUtils.ONE_MB;
                                        }
                                    }
                                    z = z3;
                                    j3 = j12;
                                } else {
                                    j3 = j12;
                                    z = false;
                                }
                                i9 = i16;
                                drawable = drawable6;
                            } else {
                                j12 = j11;
                            }
                            j13 = j12 & 196626;
                            Drawable drawable7 = drawable3;
                            if (j13 != 0) {
                                if (mVar != null) {
                                    observableInt2 = mVar.T1;
                                } else {
                                    observableInt2 = null;
                                }
                                R(16, observableInt2);
                                if (observableInt2 != null) {
                                    i18 = observableInt2.b;
                                } else {
                                    i18 = 0;
                                }
                                if (i18 == 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (j13 != 0) {
                                    if (z3) {
                                        j12 |= 2097152;
                                    } else {
                                        j12 |= FileUtils.ONE_MB;
                                    }
                                }
                                z = z3;
                                j3 = j12;
                            } else {
                                j3 = j12;
                                z = false;
                            }
                            i9 = i16;
                            drawable = drawable7;
                        } else {
                            bVar = bVar3;
                        }
                        if ((j2 & j7) != 0) {
                            if (mVar != null) {
                                observableInt3 = mVar.g1;
                            } else {
                                observableInt3 = null;
                            }
                            i6 = i17;
                            R(12, observableInt3);
                            if (observableInt3 != null) {
                            }
                            if ((j2 & j6) != 0) {
                                if (mVar != null) {
                                    observableField3 = mVar.x2;
                                } else {
                                    observableField3 = null;
                                }
                                R(13, observableField3);
                                if (observableField3 != null) {
                                    num = (Integer) observableField3.e();
                                } else {
                                    num = null;
                                }
                                iF = z.F(num);
                            } else {
                                iF = 0;
                            }
                            j10 = j2 & j5;
                            i4 = iF;
                            if (j10 != 0) {
                                if (mVar != null) {
                                    observableField2 = mVar.v3;
                                } else {
                                    observableField2 = null;
                                }
                                R(14, observableField2);
                                if (observableField2 != null) {
                                    bool2 = (Boolean) observableField2.e();
                                } else {
                                    bool2 = null;
                                }
                                zG = z.G(bool2);
                                if (j10 != 0) {
                                    if (zG) {
                                        j14 = 524288;
                                    } else {
                                        j14 = 262144;
                                    }
                                    j2 |= j14;
                                }
                                if (zG) {
                                    i19 = 0;
                                } else {
                                    i19 = 8;
                                }
                                long j17 = j2;
                                bool = bool2;
                                i2 = i19;
                                j11 = j17;
                            } else {
                                j11 = j2;
                                bool = null;
                                i2 = 0;
                            }
                            if ((j11 & j4) != 0) {
                                j12 = j11;
                                if (mVar != null) {
                                    observableField = mVar.e1;
                                } else {
                                    observableField = null;
                                }
                                R(15, observableField);
                                if (observableField != null) {
                                }
                                j13 = j12 & 196626;
                                Drawable drawable8 = drawable3;
                                if (j13 != 0) {
                                    if (mVar != null) {
                                        observableInt2 = mVar.T1;
                                    } else {
                                        observableInt2 = null;
                                    }
                                    R(16, observableInt2);
                                    if (observableInt2 != null) {
                                        i18 = observableInt2.b;
                                    } else {
                                        i18 = 0;
                                    }
                                    if (i18 == 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (j13 != 0) {
                                        if (z3) {
                                            j12 |= 2097152;
                                        } else {
                                            j12 |= FileUtils.ONE_MB;
                                        }
                                    }
                                    z = z3;
                                    j3 = j12;
                                } else {
                                    j3 = j12;
                                    z = false;
                                }
                                i9 = i16;
                                drawable = drawable8;
                            } else {
                                j12 = j11;
                            }
                            j13 = j12 & 196626;
                            Drawable drawable9 = drawable3;
                            if (j13 != 0) {
                                if (mVar != null) {
                                    observableInt2 = mVar.T1;
                                } else {
                                    observableInt2 = null;
                                }
                                R(16, observableInt2);
                                if (observableInt2 != null) {
                                    i18 = observableInt2.b;
                                } else {
                                    i18 = 0;
                                }
                                if (i18 == 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (j13 != 0) {
                                    if (z3) {
                                        j12 |= 2097152;
                                    } else {
                                        j12 |= FileUtils.ONE_MB;
                                    }
                                }
                                z = z3;
                                j3 = j12;
                            } else {
                                j3 = j12;
                                z = false;
                            }
                            i9 = i16;
                            drawable = drawable9;
                        } else {
                            i6 = i17;
                        }
                        if ((j2 & j6) != 0) {
                            if (mVar != null) {
                                observableField3 = mVar.x2;
                            } else {
                                observableField3 = null;
                            }
                            R(13, observableField3);
                            if (observableField3 != null) {
                                num = (Integer) observableField3.e();
                            } else {
                                num = null;
                            }
                            iF = z.F(num);
                        } else {
                            iF = 0;
                        }
                        j10 = j2 & j5;
                        i4 = iF;
                        if (j10 != 0) {
                            if (mVar != null) {
                                observableField2 = mVar.v3;
                            } else {
                                observableField2 = null;
                            }
                            R(14, observableField2);
                            if (observableField2 != null) {
                                bool2 = (Boolean) observableField2.e();
                            } else {
                                bool2 = null;
                            }
                            zG = z.G(bool2);
                            if (j10 != 0) {
                                if (zG) {
                                    j14 = 524288;
                                } else {
                                    j14 = 262144;
                                }
                                j2 |= j14;
                            }
                            if (zG) {
                                i19 = 0;
                            } else {
                                i19 = 8;
                            }
                            long j18 = j2;
                            bool = bool2;
                            i2 = i19;
                            j11 = j18;
                        } else {
                            j11 = j2;
                            bool = null;
                            i2 = 0;
                        }
                        if ((j11 & j4) != 0) {
                            j12 = j11;
                            if (mVar != null) {
                                observableField = mVar.e1;
                            } else {
                                observableField = null;
                            }
                            R(15, observableField);
                            if (observableField != null) {
                            }
                            j13 = j12 & 196626;
                            Drawable drawable10 = drawable3;
                            if (j13 != 0) {
                                if (mVar != null) {
                                    observableInt2 = mVar.T1;
                                } else {
                                    observableInt2 = null;
                                }
                                R(16, observableInt2);
                                if (observableInt2 != null) {
                                    i18 = observableInt2.b;
                                } else {
                                    i18 = 0;
                                }
                                if (i18 == 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (j13 != 0) {
                                    if (z3) {
                                        j12 |= 2097152;
                                    } else {
                                        j12 |= FileUtils.ONE_MB;
                                    }
                                }
                                z = z3;
                                j3 = j12;
                            } else {
                                j3 = j12;
                                z = false;
                            }
                            i9 = i16;
                            drawable = drawable10;
                        } else {
                            j12 = j11;
                        }
                        j13 = j12 & 196626;
                        Drawable drawable11 = drawable3;
                        if (j13 != 0) {
                            if (mVar != null) {
                                observableInt2 = mVar.T1;
                            } else {
                                observableInt2 = null;
                            }
                            R(16, observableInt2);
                            if (observableInt2 != null) {
                                i18 = observableInt2.b;
                            } else {
                                i18 = 0;
                            }
                            if (i18 == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (j13 != 0) {
                                if (z3) {
                                    j12 |= 2097152;
                                } else {
                                    j12 |= FileUtils.ONE_MB;
                                }
                            }
                            z = z3;
                            j3 = j12;
                        } else {
                            j3 = j12;
                            z = false;
                        }
                        i9 = i16;
                        drawable = drawable11;
                    } else {
                        j7 = 135184;
                    }
                    if ((j2 & 132112) == 0) {
                        i11 = 0;
                    } else {
                        if (mVar != null) {
                            observableInt5 = mVar.c1;
                        } else {
                            observableInt5 = null;
                        }
                        R(10, observableInt5);
                        if (observableInt5 != null) {
                            i11 = observableInt5.b;
                        } else {
                            i11 = 0;
                        }
                    }
                    if ((j2 & 131088) != 0) {
                        bVar3 = null;
                        fVar = null;
                        fVar2 = null;
                    } else {
                        bVar3 = null;
                        fVar = null;
                        fVar2 = null;
                    }
                    if ((j2 & 133136) != 0) {
                        if (mVar != null) {
                            observableInt4 = mVar.U1;
                        } else {
                            observableInt4 = null;
                        }
                        bVar = bVar3;
                        R(11, observableInt4);
                        if (observableInt4 != null) {
                        }
                        if ((j2 & j7) != 0) {
                            if (mVar != null) {
                                observableInt3 = mVar.g1;
                            } else {
                                observableInt3 = null;
                            }
                            i6 = i17;
                            R(12, observableInt3);
                            if (observableInt3 != null) {
                            }
                            if ((j2 & j6) != 0) {
                                if (mVar != null) {
                                    observableField3 = mVar.x2;
                                } else {
                                    observableField3 = null;
                                }
                                R(13, observableField3);
                                if (observableField3 != null) {
                                    num = (Integer) observableField3.e();
                                } else {
                                    num = null;
                                }
                                iF = z.F(num);
                            } else {
                                iF = 0;
                            }
                            j10 = j2 & j5;
                            i4 = iF;
                            if (j10 != 0) {
                                if (mVar != null) {
                                    observableField2 = mVar.v3;
                                } else {
                                    observableField2 = null;
                                }
                                R(14, observableField2);
                                if (observableField2 != null) {
                                    bool2 = (Boolean) observableField2.e();
                                } else {
                                    bool2 = null;
                                }
                                zG = z.G(bool2);
                                if (j10 != 0) {
                                    if (zG) {
                                        j14 = 524288;
                                    } else {
                                        j14 = 262144;
                                    }
                                    j2 |= j14;
                                }
                                if (zG) {
                                    i19 = 0;
                                } else {
                                    i19 = 8;
                                }
                                long j19 = j2;
                                bool = bool2;
                                i2 = i19;
                                j11 = j19;
                            } else {
                                j11 = j2;
                                bool = null;
                                i2 = 0;
                            }
                            if ((j11 & j4) != 0) {
                                j12 = j11;
                                if (mVar != null) {
                                    observableField = mVar.e1;
                                } else {
                                    observableField = null;
                                }
                                R(15, observableField);
                                if (observableField != null) {
                                }
                                j13 = j12 & 196626;
                                Drawable drawable12 = drawable3;
                                if (j13 != 0) {
                                    if (mVar != null) {
                                        observableInt2 = mVar.T1;
                                    } else {
                                        observableInt2 = null;
                                    }
                                    R(16, observableInt2);
                                    if (observableInt2 != null) {
                                        i18 = observableInt2.b;
                                    } else {
                                        i18 = 0;
                                    }
                                    if (i18 == 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (j13 != 0) {
                                        if (z3) {
                                            j12 |= 2097152;
                                        } else {
                                            j12 |= FileUtils.ONE_MB;
                                        }
                                    }
                                    z = z3;
                                    j3 = j12;
                                } else {
                                    j3 = j12;
                                    z = false;
                                }
                                i9 = i16;
                                drawable = drawable12;
                            } else {
                                j12 = j11;
                            }
                            j13 = j12 & 196626;
                            Drawable drawable13 = drawable3;
                            if (j13 != 0) {
                                if (mVar != null) {
                                    observableInt2 = mVar.T1;
                                } else {
                                    observableInt2 = null;
                                }
                                R(16, observableInt2);
                                if (observableInt2 != null) {
                                    i18 = observableInt2.b;
                                } else {
                                    i18 = 0;
                                }
                                if (i18 == 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (j13 != 0) {
                                    if (z3) {
                                        j12 |= 2097152;
                                    } else {
                                        j12 |= FileUtils.ONE_MB;
                                    }
                                }
                                z = z3;
                                j3 = j12;
                            } else {
                                j3 = j12;
                                z = false;
                            }
                            i9 = i16;
                            drawable = drawable13;
                        } else {
                            i6 = i17;
                        }
                        if ((j2 & j6) != 0) {
                            if (mVar != null) {
                                observableField3 = mVar.x2;
                            } else {
                                observableField3 = null;
                            }
                            R(13, observableField3);
                            if (observableField3 != null) {
                                num = (Integer) observableField3.e();
                            } else {
                                num = null;
                            }
                            iF = z.F(num);
                        } else {
                            iF = 0;
                        }
                        j10 = j2 & j5;
                        i4 = iF;
                        if (j10 != 0) {
                            if (mVar != null) {
                                observableField2 = mVar.v3;
                            } else {
                                observableField2 = null;
                            }
                            R(14, observableField2);
                            if (observableField2 != null) {
                                bool2 = (Boolean) observableField2.e();
                            } else {
                                bool2 = null;
                            }
                            zG = z.G(bool2);
                            if (j10 != 0) {
                                if (zG) {
                                    j14 = 524288;
                                } else {
                                    j14 = 262144;
                                }
                                j2 |= j14;
                            }
                            if (zG) {
                                i19 = 0;
                            } else {
                                i19 = 8;
                            }
                            long j110 = j2;
                            bool = bool2;
                            i2 = i19;
                            j11 = j110;
                        } else {
                            j11 = j2;
                            bool = null;
                            i2 = 0;
                        }
                        if ((j11 & j4) != 0) {
                            j12 = j11;
                            if (mVar != null) {
                                observableField = mVar.e1;
                            } else {
                                observableField = null;
                            }
                            R(15, observableField);
                            if (observableField != null) {
                            }
                            j13 = j12 & 196626;
                            Drawable drawable14 = drawable3;
                            if (j13 != 0) {
                                if (mVar != null) {
                                    observableInt2 = mVar.T1;
                                } else {
                                    observableInt2 = null;
                                }
                                R(16, observableInt2);
                                if (observableInt2 != null) {
                                    i18 = observableInt2.b;
                                } else {
                                    i18 = 0;
                                }
                                if (i18 == 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (j13 != 0) {
                                    if (z3) {
                                        j12 |= 2097152;
                                    } else {
                                        j12 |= FileUtils.ONE_MB;
                                    }
                                }
                                z = z3;
                                j3 = j12;
                            } else {
                                j3 = j12;
                                z = false;
                            }
                            i9 = i16;
                            drawable = drawable14;
                        } else {
                            j12 = j11;
                        }
                        j13 = j12 & 196626;
                        Drawable drawable15 = drawable3;
                        if (j13 != 0) {
                            if (mVar != null) {
                                observableInt2 = mVar.T1;
                            } else {
                                observableInt2 = null;
                            }
                            R(16, observableInt2);
                            if (observableInt2 != null) {
                                i18 = observableInt2.b;
                            } else {
                                i18 = 0;
                            }
                            if (i18 == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (j13 != 0) {
                                if (z3) {
                                    j12 |= 2097152;
                                } else {
                                    j12 |= FileUtils.ONE_MB;
                                }
                            }
                            z = z3;
                            j3 = j12;
                        } else {
                            j3 = j12;
                            z = false;
                        }
                        i9 = i16;
                        drawable = drawable15;
                    } else {
                        bVar = bVar3;
                    }
                    if ((j2 & j7) != 0) {
                        if (mVar != null) {
                            observableInt3 = mVar.g1;
                        } else {
                            observableInt3 = null;
                        }
                        i6 = i17;
                        R(12, observableInt3);
                        if (observableInt3 != null) {
                        }
                        if ((j2 & j6) != 0) {
                            if (mVar != null) {
                                observableField3 = mVar.x2;
                            } else {
                                observableField3 = null;
                            }
                            R(13, observableField3);
                            if (observableField3 != null) {
                                num = (Integer) observableField3.e();
                            } else {
                                num = null;
                            }
                            iF = z.F(num);
                        } else {
                            iF = 0;
                        }
                        j10 = j2 & j5;
                        i4 = iF;
                        if (j10 != 0) {
                            if (mVar != null) {
                                observableField2 = mVar.v3;
                            } else {
                                observableField2 = null;
                            }
                            R(14, observableField2);
                            if (observableField2 != null) {
                                bool2 = (Boolean) observableField2.e();
                            } else {
                                bool2 = null;
                            }
                            zG = z.G(bool2);
                            if (j10 != 0) {
                                if (zG) {
                                    j14 = 524288;
                                } else {
                                    j14 = 262144;
                                }
                                j2 |= j14;
                            }
                            if (zG) {
                                i19 = 0;
                            } else {
                                i19 = 8;
                            }
                            long j111 = j2;
                            bool = bool2;
                            i2 = i19;
                            j11 = j111;
                        } else {
                            j11 = j2;
                            bool = null;
                            i2 = 0;
                        }
                        if ((j11 & j4) != 0) {
                            j12 = j11;
                            if (mVar != null) {
                                observableField = mVar.e1;
                            } else {
                                observableField = null;
                            }
                            R(15, observableField);
                            if (observableField != null) {
                            }
                            j13 = j12 & 196626;
                            Drawable drawable16 = drawable3;
                            if (j13 != 0) {
                                if (mVar != null) {
                                    observableInt2 = mVar.T1;
                                } else {
                                    observableInt2 = null;
                                }
                                R(16, observableInt2);
                                if (observableInt2 != null) {
                                    i18 = observableInt2.b;
                                } else {
                                    i18 = 0;
                                }
                                if (i18 == 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (j13 != 0) {
                                    if (z3) {
                                        j12 |= 2097152;
                                    } else {
                                        j12 |= FileUtils.ONE_MB;
                                    }
                                }
                                z = z3;
                                j3 = j12;
                            } else {
                                j3 = j12;
                                z = false;
                            }
                            i9 = i16;
                            drawable = drawable16;
                        } else {
                            j12 = j11;
                        }
                        j13 = j12 & 196626;
                        Drawable drawable17 = drawable3;
                        if (j13 != 0) {
                            if (mVar != null) {
                                observableInt2 = mVar.T1;
                            } else {
                                observableInt2 = null;
                            }
                            R(16, observableInt2);
                            if (observableInt2 != null) {
                                i18 = observableInt2.b;
                            } else {
                                i18 = 0;
                            }
                            if (i18 == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (j13 != 0) {
                                if (z3) {
                                    j12 |= 2097152;
                                } else {
                                    j12 |= FileUtils.ONE_MB;
                                }
                            }
                            z = z3;
                            j3 = j12;
                        } else {
                            j3 = j12;
                            z = false;
                        }
                        i9 = i16;
                        drawable = drawable17;
                    } else {
                        i6 = i17;
                    }
                    if ((j2 & j6) != 0) {
                        if (mVar != null) {
                            observableField3 = mVar.x2;
                        } else {
                            observableField3 = null;
                        }
                        R(13, observableField3);
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        } else {
                            num = null;
                        }
                        iF = z.F(num);
                    } else {
                        iF = 0;
                    }
                    j10 = j2 & j5;
                    i4 = iF;
                    if (j10 != 0) {
                        if (mVar != null) {
                            observableField2 = mVar.v3;
                        } else {
                            observableField2 = null;
                        }
                        R(14, observableField2);
                        if (observableField2 != null) {
                            bool2 = (Boolean) observableField2.e();
                        } else {
                            bool2 = null;
                        }
                        zG = z.G(bool2);
                        if (j10 != 0) {
                            if (zG) {
                                j14 = 524288;
                            } else {
                                j14 = 262144;
                            }
                            j2 |= j14;
                        }
                        if (zG) {
                            i19 = 0;
                        } else {
                            i19 = 8;
                        }
                        long j112 = j2;
                        bool = bool2;
                        i2 = i19;
                        j11 = j112;
                    } else {
                        j11 = j2;
                        bool = null;
                        i2 = 0;
                    }
                    if ((j11 & j4) != 0) {
                        j12 = j11;
                        if (mVar != null) {
                            observableField = mVar.e1;
                        } else {
                            observableField = null;
                        }
                        R(15, observableField);
                        if (observableField != null) {
                        }
                        j13 = j12 & 196626;
                        Drawable drawable18 = drawable3;
                        if (j13 != 0) {
                            if (mVar != null) {
                                observableInt2 = mVar.T1;
                            } else {
                                observableInt2 = null;
                            }
                            R(16, observableInt2);
                            if (observableInt2 != null) {
                                i18 = observableInt2.b;
                            } else {
                                i18 = 0;
                            }
                            if (i18 == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (j13 != 0) {
                                if (z3) {
                                    j12 |= 2097152;
                                } else {
                                    j12 |= FileUtils.ONE_MB;
                                }
                            }
                            z = z3;
                            j3 = j12;
                        } else {
                            j3 = j12;
                            z = false;
                        }
                        i9 = i16;
                        drawable = drawable18;
                    } else {
                        j12 = j11;
                    }
                    j13 = j12 & 196626;
                    Drawable drawable19 = drawable3;
                    if (j13 != 0) {
                        if (mVar != null) {
                            observableInt2 = mVar.T1;
                        } else {
                            observableInt2 = null;
                        }
                        R(16, observableInt2);
                        if (observableInt2 != null) {
                            i18 = observableInt2.b;
                        } else {
                            i18 = 0;
                        }
                        if (i18 == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (j13 != 0) {
                            if (z3) {
                                j12 |= 2097152;
                            } else {
                                j12 |= FileUtils.ONE_MB;
                            }
                        }
                        z = z3;
                        j3 = j12;
                    } else {
                        j3 = j12;
                        z = false;
                    }
                    i9 = i16;
                    drawable = drawable19;
                } else {
                    j6 = 139280;
                }
                i3 = 0;
                if ((j2 & 131216) == 0) {
                    i5 = 0;
                } else {
                    if (mVar != null) {
                        observableInt6 = mVar.C1;
                    } else {
                        observableInt6 = null;
                    }
                    R(7, observableInt6);
                    if (observableInt6 != null) {
                        i5 = observableInt6.b;
                    } else {
                        i5 = 0;
                    }
                }
                if ((j2 & 131344) == 0) {
                    str2 = null;
                } else {
                    if (mVar != null) {
                        observableField5 = mVar.z2;
                    } else {
                        observableField5 = null;
                    }
                    R(8, observableField5);
                    if (observableField5 != null) {
                        str2 = (String) observableField5.e();
                    } else {
                        str2 = null;
                    }
                }
                if ((j2 & 131600) != 0) {
                    j7 = 135184;
                    if (mVar != null) {
                        observableField4 = mVar.Y1;
                    } else {
                        observableField4 = null;
                    }
                    R(9, observableField4);
                    if (observableField4 != null) {
                    }
                    if ((j2 & 132112) == 0) {
                        i11 = 0;
                    } else {
                        if (mVar != null) {
                            observableInt5 = mVar.c1;
                        } else {
                            observableInt5 = null;
                        }
                        R(10, observableInt5);
                        if (observableInt5 != null) {
                            i11 = observableInt5.b;
                        } else {
                            i11 = 0;
                        }
                    }
                    if ((j2 & 131088) != 0) {
                        bVar3 = null;
                        fVar = null;
                        fVar2 = null;
                    } else {
                        bVar3 = null;
                        fVar = null;
                        fVar2 = null;
                    }
                    if ((j2 & 133136) != 0) {
                        if (mVar != null) {
                            observableInt4 = mVar.U1;
                        } else {
                            observableInt4 = null;
                        }
                        bVar = bVar3;
                        R(11, observableInt4);
                        if (observableInt4 != null) {
                        }
                        if ((j2 & j7) != 0) {
                            if (mVar != null) {
                                observableInt3 = mVar.g1;
                            } else {
                                observableInt3 = null;
                            }
                            i6 = i17;
                            R(12, observableInt3);
                            if (observableInt3 != null) {
                            }
                            if ((j2 & j6) != 0) {
                                if (mVar != null) {
                                    observableField3 = mVar.x2;
                                } else {
                                    observableField3 = null;
                                }
                                R(13, observableField3);
                                if (observableField3 != null) {
                                    num = (Integer) observableField3.e();
                                } else {
                                    num = null;
                                }
                                iF = z.F(num);
                            } else {
                                iF = 0;
                            }
                            j10 = j2 & j5;
                            i4 = iF;
                            if (j10 != 0) {
                                if (mVar != null) {
                                    observableField2 = mVar.v3;
                                } else {
                                    observableField2 = null;
                                }
                                R(14, observableField2);
                                if (observableField2 != null) {
                                    bool2 = (Boolean) observableField2.e();
                                } else {
                                    bool2 = null;
                                }
                                zG = z.G(bool2);
                                if (j10 != 0) {
                                    if (zG) {
                                        j14 = 524288;
                                    } else {
                                        j14 = 262144;
                                    }
                                    j2 |= j14;
                                }
                                if (zG) {
                                    i19 = 0;
                                } else {
                                    i19 = 8;
                                }
                                long j113 = j2;
                                bool = bool2;
                                i2 = i19;
                                j11 = j113;
                            } else {
                                j11 = j2;
                                bool = null;
                                i2 = 0;
                            }
                            if ((j11 & j4) != 0) {
                                j12 = j11;
                                if (mVar != null) {
                                    observableField = mVar.e1;
                                } else {
                                    observableField = null;
                                }
                                R(15, observableField);
                                if (observableField != null) {
                                }
                                j13 = j12 & 196626;
                                Drawable drawable110 = drawable3;
                                if (j13 != 0) {
                                    if (mVar != null) {
                                        observableInt2 = mVar.T1;
                                    } else {
                                        observableInt2 = null;
                                    }
                                    R(16, observableInt2);
                                    if (observableInt2 != null) {
                                        i18 = observableInt2.b;
                                    } else {
                                        i18 = 0;
                                    }
                                    if (i18 == 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (j13 != 0) {
                                        if (z3) {
                                            j12 |= 2097152;
                                        } else {
                                            j12 |= FileUtils.ONE_MB;
                                        }
                                    }
                                    z = z3;
                                    j3 = j12;
                                } else {
                                    j3 = j12;
                                    z = false;
                                }
                                i9 = i16;
                                drawable = drawable110;
                            } else {
                                j12 = j11;
                            }
                            j13 = j12 & 196626;
                            Drawable drawable111 = drawable3;
                            if (j13 != 0) {
                                if (mVar != null) {
                                    observableInt2 = mVar.T1;
                                } else {
                                    observableInt2 = null;
                                }
                                R(16, observableInt2);
                                if (observableInt2 != null) {
                                    i18 = observableInt2.b;
                                } else {
                                    i18 = 0;
                                }
                                if (i18 == 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (j13 != 0) {
                                    if (z3) {
                                        j12 |= 2097152;
                                    } else {
                                        j12 |= FileUtils.ONE_MB;
                                    }
                                }
                                z = z3;
                                j3 = j12;
                            } else {
                                j3 = j12;
                                z = false;
                            }
                            i9 = i16;
                            drawable = drawable111;
                        } else {
                            i6 = i17;
                        }
                        if ((j2 & j6) != 0) {
                            if (mVar != null) {
                                observableField3 = mVar.x2;
                            } else {
                                observableField3 = null;
                            }
                            R(13, observableField3);
                            if (observableField3 != null) {
                                num = (Integer) observableField3.e();
                            } else {
                                num = null;
                            }
                            iF = z.F(num);
                        } else {
                            iF = 0;
                        }
                        j10 = j2 & j5;
                        i4 = iF;
                        if (j10 != 0) {
                            if (mVar != null) {
                                observableField2 = mVar.v3;
                            } else {
                                observableField2 = null;
                            }
                            R(14, observableField2);
                            if (observableField2 != null) {
                                bool2 = (Boolean) observableField2.e();
                            } else {
                                bool2 = null;
                            }
                            zG = z.G(bool2);
                            if (j10 != 0) {
                                if (zG) {
                                    j14 = 524288;
                                } else {
                                    j14 = 262144;
                                }
                                j2 |= j14;
                            }
                            if (zG) {
                                i19 = 0;
                            } else {
                                i19 = 8;
                            }
                            long j114 = j2;
                            bool = bool2;
                            i2 = i19;
                            j11 = j114;
                        } else {
                            j11 = j2;
                            bool = null;
                            i2 = 0;
                        }
                        if ((j11 & j4) != 0) {
                            j12 = j11;
                            if (mVar != null) {
                                observableField = mVar.e1;
                            } else {
                                observableField = null;
                            }
                            R(15, observableField);
                            if (observableField != null) {
                            }
                            j13 = j12 & 196626;
                            Drawable drawable112 = drawable3;
                            if (j13 != 0) {
                                if (mVar != null) {
                                    observableInt2 = mVar.T1;
                                } else {
                                    observableInt2 = null;
                                }
                                R(16, observableInt2);
                                if (observableInt2 != null) {
                                    i18 = observableInt2.b;
                                } else {
                                    i18 = 0;
                                }
                                if (i18 == 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (j13 != 0) {
                                    if (z3) {
                                        j12 |= 2097152;
                                    } else {
                                        j12 |= FileUtils.ONE_MB;
                                    }
                                }
                                z = z3;
                                j3 = j12;
                            } else {
                                j3 = j12;
                                z = false;
                            }
                            i9 = i16;
                            drawable = drawable112;
                        } else {
                            j12 = j11;
                        }
                        j13 = j12 & 196626;
                        Drawable drawable113 = drawable3;
                        if (j13 != 0) {
                            if (mVar != null) {
                                observableInt2 = mVar.T1;
                            } else {
                                observableInt2 = null;
                            }
                            R(16, observableInt2);
                            if (observableInt2 != null) {
                                i18 = observableInt2.b;
                            } else {
                                i18 = 0;
                            }
                            if (i18 == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (j13 != 0) {
                                if (z3) {
                                    j12 |= 2097152;
                                } else {
                                    j12 |= FileUtils.ONE_MB;
                                }
                            }
                            z = z3;
                            j3 = j12;
                        } else {
                            j3 = j12;
                            z = false;
                        }
                        i9 = i16;
                        drawable = drawable113;
                    } else {
                        bVar = bVar3;
                    }
                    if ((j2 & j7) != 0) {
                        if (mVar != null) {
                            observableInt3 = mVar.g1;
                        } else {
                            observableInt3 = null;
                        }
                        i6 = i17;
                        R(12, observableInt3);
                        if (observableInt3 != null) {
                        }
                        if ((j2 & j6) != 0) {
                            if (mVar != null) {
                                observableField3 = mVar.x2;
                            } else {
                                observableField3 = null;
                            }
                            R(13, observableField3);
                            if (observableField3 != null) {
                                num = (Integer) observableField3.e();
                            } else {
                                num = null;
                            }
                            iF = z.F(num);
                        } else {
                            iF = 0;
                        }
                        j10 = j2 & j5;
                        i4 = iF;
                        if (j10 != 0) {
                            if (mVar != null) {
                                observableField2 = mVar.v3;
                            } else {
                                observableField2 = null;
                            }
                            R(14, observableField2);
                            if (observableField2 != null) {
                                bool2 = (Boolean) observableField2.e();
                            } else {
                                bool2 = null;
                            }
                            zG = z.G(bool2);
                            if (j10 != 0) {
                                if (zG) {
                                    j14 = 524288;
                                } else {
                                    j14 = 262144;
                                }
                                j2 |= j14;
                            }
                            if (zG) {
                                i19 = 0;
                            } else {
                                i19 = 8;
                            }
                            long j115 = j2;
                            bool = bool2;
                            i2 = i19;
                            j11 = j115;
                        } else {
                            j11 = j2;
                            bool = null;
                            i2 = 0;
                        }
                        if ((j11 & j4) != 0) {
                            j12 = j11;
                            if (mVar != null) {
                                observableField = mVar.e1;
                            } else {
                                observableField = null;
                            }
                            R(15, observableField);
                            if (observableField != null) {
                            }
                            j13 = j12 & 196626;
                            Drawable drawable114 = drawable3;
                            if (j13 != 0) {
                                if (mVar != null) {
                                    observableInt2 = mVar.T1;
                                } else {
                                    observableInt2 = null;
                                }
                                R(16, observableInt2);
                                if (observableInt2 != null) {
                                    i18 = observableInt2.b;
                                } else {
                                    i18 = 0;
                                }
                                if (i18 == 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (j13 != 0) {
                                    if (z3) {
                                        j12 |= 2097152;
                                    } else {
                                        j12 |= FileUtils.ONE_MB;
                                    }
                                }
                                z = z3;
                                j3 = j12;
                            } else {
                                j3 = j12;
                                z = false;
                            }
                            i9 = i16;
                            drawable = drawable114;
                        } else {
                            j12 = j11;
                        }
                        j13 = j12 & 196626;
                        Drawable drawable115 = drawable3;
                        if (j13 != 0) {
                            if (mVar != null) {
                                observableInt2 = mVar.T1;
                            } else {
                                observableInt2 = null;
                            }
                            R(16, observableInt2);
                            if (observableInt2 != null) {
                                i18 = observableInt2.b;
                            } else {
                                i18 = 0;
                            }
                            if (i18 == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (j13 != 0) {
                                if (z3) {
                                    j12 |= 2097152;
                                } else {
                                    j12 |= FileUtils.ONE_MB;
                                }
                            }
                            z = z3;
                            j3 = j12;
                        } else {
                            j3 = j12;
                            z = false;
                        }
                        i9 = i16;
                        drawable = drawable115;
                    } else {
                        i6 = i17;
                    }
                    if ((j2 & j6) != 0) {
                        if (mVar != null) {
                            observableField3 = mVar.x2;
                        } else {
                            observableField3 = null;
                        }
                        R(13, observableField3);
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        } else {
                            num = null;
                        }
                        iF = z.F(num);
                    } else {
                        iF = 0;
                    }
                    j10 = j2 & j5;
                    i4 = iF;
                    if (j10 != 0) {
                        if (mVar != null) {
                            observableField2 = mVar.v3;
                        } else {
                            observableField2 = null;
                        }
                        R(14, observableField2);
                        if (observableField2 != null) {
                            bool2 = (Boolean) observableField2.e();
                        } else {
                            bool2 = null;
                        }
                        zG = z.G(bool2);
                        if (j10 != 0) {
                            if (zG) {
                                j14 = 524288;
                            } else {
                                j14 = 262144;
                            }
                            j2 |= j14;
                        }
                        if (zG) {
                            i19 = 0;
                        } else {
                            i19 = 8;
                        }
                        long j116 = j2;
                        bool = bool2;
                        i2 = i19;
                        j11 = j116;
                    } else {
                        j11 = j2;
                        bool = null;
                        i2 = 0;
                    }
                    if ((j11 & j4) != 0) {
                        j12 = j11;
                        if (mVar != null) {
                            observableField = mVar.e1;
                        } else {
                            observableField = null;
                        }
                        R(15, observableField);
                        if (observableField != null) {
                        }
                        j13 = j12 & 196626;
                        Drawable drawable116 = drawable3;
                        if (j13 != 0) {
                            if (mVar != null) {
                                observableInt2 = mVar.T1;
                            } else {
                                observableInt2 = null;
                            }
                            R(16, observableInt2);
                            if (observableInt2 != null) {
                                i18 = observableInt2.b;
                            } else {
                                i18 = 0;
                            }
                            if (i18 == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (j13 != 0) {
                                if (z3) {
                                    j12 |= 2097152;
                                } else {
                                    j12 |= FileUtils.ONE_MB;
                                }
                            }
                            z = z3;
                            j3 = j12;
                        } else {
                            j3 = j12;
                            z = false;
                        }
                        i9 = i16;
                        drawable = drawable116;
                    } else {
                        j12 = j11;
                    }
                    j13 = j12 & 196626;
                    Drawable drawable117 = drawable3;
                    if (j13 != 0) {
                        if (mVar != null) {
                            observableInt2 = mVar.T1;
                        } else {
                            observableInt2 = null;
                        }
                        R(16, observableInt2);
                        if (observableInt2 != null) {
                            i18 = observableInt2.b;
                        } else {
                            i18 = 0;
                        }
                        if (i18 == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (j13 != 0) {
                            if (z3) {
                                j12 |= 2097152;
                            } else {
                                j12 |= FileUtils.ONE_MB;
                            }
                        }
                        z = z3;
                        j3 = j12;
                    } else {
                        j3 = j12;
                        z = false;
                    }
                    i9 = i16;
                    drawable = drawable117;
                } else {
                    j7 = 135184;
                }
                if ((j2 & 132112) == 0) {
                    i11 = 0;
                } else {
                    if (mVar != null) {
                        observableInt5 = mVar.c1;
                    } else {
                        observableInt5 = null;
                    }
                    R(10, observableInt5);
                    if (observableInt5 != null) {
                        i11 = observableInt5.b;
                    } else {
                        i11 = 0;
                    }
                }
                if ((j2 & 131088) != 0) {
                    bVar3 = null;
                    fVar = null;
                    fVar2 = null;
                } else {
                    bVar3 = null;
                    fVar = null;
                    fVar2 = null;
                }
                if ((j2 & 133136) != 0) {
                    if (mVar != null) {
                        observableInt4 = mVar.U1;
                    } else {
                        observableInt4 = null;
                    }
                    bVar = bVar3;
                    R(11, observableInt4);
                    if (observableInt4 != null) {
                    }
                    if ((j2 & j7) != 0) {
                        if (mVar != null) {
                            observableInt3 = mVar.g1;
                        } else {
                            observableInt3 = null;
                        }
                        i6 = i17;
                        R(12, observableInt3);
                        if (observableInt3 != null) {
                        }
                        if ((j2 & j6) != 0) {
                            if (mVar != null) {
                                observableField3 = mVar.x2;
                            } else {
                                observableField3 = null;
                            }
                            R(13, observableField3);
                            if (observableField3 != null) {
                                num = (Integer) observableField3.e();
                            } else {
                                num = null;
                            }
                            iF = z.F(num);
                        } else {
                            iF = 0;
                        }
                        j10 = j2 & j5;
                        i4 = iF;
                        if (j10 != 0) {
                            if (mVar != null) {
                                observableField2 = mVar.v3;
                            } else {
                                observableField2 = null;
                            }
                            R(14, observableField2);
                            if (observableField2 != null) {
                                bool2 = (Boolean) observableField2.e();
                            } else {
                                bool2 = null;
                            }
                            zG = z.G(bool2);
                            if (j10 != 0) {
                                if (zG) {
                                    j14 = 524288;
                                } else {
                                    j14 = 262144;
                                }
                                j2 |= j14;
                            }
                            if (zG) {
                                i19 = 0;
                            } else {
                                i19 = 8;
                            }
                            long j117 = j2;
                            bool = bool2;
                            i2 = i19;
                            j11 = j117;
                        } else {
                            j11 = j2;
                            bool = null;
                            i2 = 0;
                        }
                        if ((j11 & j4) != 0) {
                            j12 = j11;
                            if (mVar != null) {
                                observableField = mVar.e1;
                            } else {
                                observableField = null;
                            }
                            R(15, observableField);
                            if (observableField != null) {
                            }
                            j13 = j12 & 196626;
                            Drawable drawable118 = drawable3;
                            if (j13 != 0) {
                                if (mVar != null) {
                                    observableInt2 = mVar.T1;
                                } else {
                                    observableInt2 = null;
                                }
                                R(16, observableInt2);
                                if (observableInt2 != null) {
                                    i18 = observableInt2.b;
                                } else {
                                    i18 = 0;
                                }
                                if (i18 == 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (j13 != 0) {
                                    if (z3) {
                                        j12 |= 2097152;
                                    } else {
                                        j12 |= FileUtils.ONE_MB;
                                    }
                                }
                                z = z3;
                                j3 = j12;
                            } else {
                                j3 = j12;
                                z = false;
                            }
                            i9 = i16;
                            drawable = drawable118;
                        } else {
                            j12 = j11;
                        }
                        j13 = j12 & 196626;
                        Drawable drawable119 = drawable3;
                        if (j13 != 0) {
                            if (mVar != null) {
                                observableInt2 = mVar.T1;
                            } else {
                                observableInt2 = null;
                            }
                            R(16, observableInt2);
                            if (observableInt2 != null) {
                                i18 = observableInt2.b;
                            } else {
                                i18 = 0;
                            }
                            if (i18 == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (j13 != 0) {
                                if (z3) {
                                    j12 |= 2097152;
                                } else {
                                    j12 |= FileUtils.ONE_MB;
                                }
                            }
                            z = z3;
                            j3 = j12;
                        } else {
                            j3 = j12;
                            z = false;
                        }
                        i9 = i16;
                        drawable = drawable119;
                    } else {
                        i6 = i17;
                    }
                    if ((j2 & j6) != 0) {
                        if (mVar != null) {
                            observableField3 = mVar.x2;
                        } else {
                            observableField3 = null;
                        }
                        R(13, observableField3);
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        } else {
                            num = null;
                        }
                        iF = z.F(num);
                    } else {
                        iF = 0;
                    }
                    j10 = j2 & j5;
                    i4 = iF;
                    if (j10 != 0) {
                        if (mVar != null) {
                            observableField2 = mVar.v3;
                        } else {
                            observableField2 = null;
                        }
                        R(14, observableField2);
                        if (observableField2 != null) {
                            bool2 = (Boolean) observableField2.e();
                        } else {
                            bool2 = null;
                        }
                        zG = z.G(bool2);
                        if (j10 != 0) {
                            if (zG) {
                                j14 = 524288;
                            } else {
                                j14 = 262144;
                            }
                            j2 |= j14;
                        }
                        if (zG) {
                            i19 = 0;
                        } else {
                            i19 = 8;
                        }
                        long j118 = j2;
                        bool = bool2;
                        i2 = i19;
                        j11 = j118;
                    } else {
                        j11 = j2;
                        bool = null;
                        i2 = 0;
                    }
                    if ((j11 & j4) != 0) {
                        j12 = j11;
                        if (mVar != null) {
                            observableField = mVar.e1;
                        } else {
                            observableField = null;
                        }
                        R(15, observableField);
                        if (observableField != null) {
                        }
                        j13 = j12 & 196626;
                        Drawable drawable1110 = drawable3;
                        if (j13 != 0) {
                            if (mVar != null) {
                                observableInt2 = mVar.T1;
                            } else {
                                observableInt2 = null;
                            }
                            R(16, observableInt2);
                            if (observableInt2 != null) {
                                i18 = observableInt2.b;
                            } else {
                                i18 = 0;
                            }
                            if (i18 == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (j13 != 0) {
                                if (z3) {
                                    j12 |= 2097152;
                                } else {
                                    j12 |= FileUtils.ONE_MB;
                                }
                            }
                            z = z3;
                            j3 = j12;
                        } else {
                            j3 = j12;
                            z = false;
                        }
                        i9 = i16;
                        drawable = drawable1110;
                    } else {
                        j12 = j11;
                    }
                    j13 = j12 & 196626;
                    Drawable drawable1111 = drawable3;
                    if (j13 != 0) {
                        if (mVar != null) {
                            observableInt2 = mVar.T1;
                        } else {
                            observableInt2 = null;
                        }
                        R(16, observableInt2);
                        if (observableInt2 != null) {
                            i18 = observableInt2.b;
                        } else {
                            i18 = 0;
                        }
                        if (i18 == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (j13 != 0) {
                            if (z3) {
                                j12 |= 2097152;
                            } else {
                                j12 |= FileUtils.ONE_MB;
                            }
                        }
                        z = z3;
                        j3 = j12;
                    } else {
                        j3 = j12;
                        z = false;
                    }
                    i9 = i16;
                    drawable = drawable1111;
                } else {
                    bVar = bVar3;
                }
                if ((j2 & j7) != 0) {
                    if (mVar != null) {
                        observableInt3 = mVar.g1;
                    } else {
                        observableInt3 = null;
                    }
                    i6 = i17;
                    R(12, observableInt3);
                    if (observableInt3 != null) {
                    }
                    if ((j2 & j6) != 0) {
                        if (mVar != null) {
                            observableField3 = mVar.x2;
                        } else {
                            observableField3 = null;
                        }
                        R(13, observableField3);
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        } else {
                            num = null;
                        }
                        iF = z.F(num);
                    } else {
                        iF = 0;
                    }
                    j10 = j2 & j5;
                    i4 = iF;
                    if (j10 != 0) {
                        if (mVar != null) {
                            observableField2 = mVar.v3;
                        } else {
                            observableField2 = null;
                        }
                        R(14, observableField2);
                        if (observableField2 != null) {
                            bool2 = (Boolean) observableField2.e();
                        } else {
                            bool2 = null;
                        }
                        zG = z.G(bool2);
                        if (j10 != 0) {
                            if (zG) {
                                j14 = 524288;
                            } else {
                                j14 = 262144;
                            }
                            j2 |= j14;
                        }
                        if (zG) {
                            i19 = 0;
                        } else {
                            i19 = 8;
                        }
                        long j119 = j2;
                        bool = bool2;
                        i2 = i19;
                        j11 = j119;
                    } else {
                        j11 = j2;
                        bool = null;
                        i2 = 0;
                    }
                    if ((j11 & j4) != 0) {
                        j12 = j11;
                        if (mVar != null) {
                            observableField = mVar.e1;
                        } else {
                            observableField = null;
                        }
                        R(15, observableField);
                        if (observableField != null) {
                        }
                        j13 = j12 & 196626;
                        Drawable drawable1112 = drawable3;
                        if (j13 != 0) {
                            if (mVar != null) {
                                observableInt2 = mVar.T1;
                            } else {
                                observableInt2 = null;
                            }
                            R(16, observableInt2);
                            if (observableInt2 != null) {
                                i18 = observableInt2.b;
                            } else {
                                i18 = 0;
                            }
                            if (i18 == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (j13 != 0) {
                                if (z3) {
                                    j12 |= 2097152;
                                } else {
                                    j12 |= FileUtils.ONE_MB;
                                }
                            }
                            z = z3;
                            j3 = j12;
                        } else {
                            j3 = j12;
                            z = false;
                        }
                        i9 = i16;
                        drawable = drawable1112;
                    } else {
                        j12 = j11;
                    }
                    j13 = j12 & 196626;
                    Drawable drawable1113 = drawable3;
                    if (j13 != 0) {
                        if (mVar != null) {
                            observableInt2 = mVar.T1;
                        } else {
                            observableInt2 = null;
                        }
                        R(16, observableInt2);
                        if (observableInt2 != null) {
                            i18 = observableInt2.b;
                        } else {
                            i18 = 0;
                        }
                        if (i18 == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (j13 != 0) {
                            if (z3) {
                                j12 |= 2097152;
                            } else {
                                j12 |= FileUtils.ONE_MB;
                            }
                        }
                        z = z3;
                        j3 = j12;
                    } else {
                        j3 = j12;
                        z = false;
                    }
                    i9 = i16;
                    drawable = drawable1113;
                } else {
                    i6 = i17;
                }
                if ((j2 & j6) != 0) {
                    if (mVar != null) {
                        observableField3 = mVar.x2;
                    } else {
                        observableField3 = null;
                    }
                    R(13, observableField3);
                    if (observableField3 != null) {
                        num = (Integer) observableField3.e();
                    } else {
                        num = null;
                    }
                    iF = z.F(num);
                } else {
                    iF = 0;
                }
                j10 = j2 & j5;
                i4 = iF;
                if (j10 != 0) {
                    if (mVar != null) {
                        observableField2 = mVar.v3;
                    } else {
                        observableField2 = null;
                    }
                    R(14, observableField2);
                    if (observableField2 != null) {
                        bool2 = (Boolean) observableField2.e();
                    } else {
                        bool2 = null;
                    }
                    zG = z.G(bool2);
                    if (j10 != 0) {
                        if (zG) {
                            j14 = 524288;
                        } else {
                            j14 = 262144;
                        }
                        j2 |= j14;
                    }
                    if (zG) {
                        i19 = 0;
                    } else {
                        i19 = 8;
                    }
                    long j1110 = j2;
                    bool = bool2;
                    i2 = i19;
                    j11 = j1110;
                } else {
                    j11 = j2;
                    bool = null;
                    i2 = 0;
                }
                if ((j11 & j4) != 0) {
                    j12 = j11;
                    if (mVar != null) {
                        observableField = mVar.e1;
                    } else {
                        observableField = null;
                    }
                    R(15, observableField);
                    if (observableField != null) {
                    }
                    j13 = j12 & 196626;
                    Drawable drawable1114 = drawable3;
                    if (j13 != 0) {
                        if (mVar != null) {
                            observableInt2 = mVar.T1;
                        } else {
                            observableInt2 = null;
                        }
                        R(16, observableInt2);
                        if (observableInt2 != null) {
                            i18 = observableInt2.b;
                        } else {
                            i18 = 0;
                        }
                        if (i18 == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (j13 != 0) {
                            if (z3) {
                                j12 |= 2097152;
                            } else {
                                j12 |= FileUtils.ONE_MB;
                            }
                        }
                        z = z3;
                        j3 = j12;
                    } else {
                        j3 = j12;
                        z = false;
                    }
                    i9 = i16;
                    drawable = drawable1114;
                } else {
                    j12 = j11;
                }
                j13 = j12 & 196626;
                Drawable drawable1115 = drawable3;
                if (j13 != 0) {
                    if (mVar != null) {
                        observableInt2 = mVar.T1;
                    } else {
                        observableInt2 = null;
                    }
                    R(16, observableInt2);
                    if (observableInt2 != null) {
                        i18 = observableInt2.b;
                    } else {
                        i18 = 0;
                    }
                    if (i18 == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (j13 != 0) {
                        if (z3) {
                            j12 |= 2097152;
                        } else {
                            j12 |= FileUtils.ONE_MB;
                        }
                    }
                    z = z3;
                    j3 = j12;
                } else {
                    j3 = j12;
                    z = false;
                }
                i9 = i16;
                drawable = drawable1115;
            } else {
                j5 = 147472;
            }
            i7 = 0;
            if ((j2 & 131120) == 0) {
                i16 = 0;
            } else {
                if (mVar != null) {
                    observableInt8 = mVar.x1;
                } else {
                    observableInt8 = null;
                }
                R(5, observableInt8);
                if (observableInt8 != null) {
                    i16 = observableInt8.b;
                } else {
                    i16 = 0;
                }
            }
            if ((j2 & 131152) != 0) {
                if (mVar != null) {
                    observableInt7 = mVar.A1;
                } else {
                    observableInt7 = null;
                }
                j6 = 139280;
                R(6, observableInt7);
                if (observableInt7 != null) {
                    i3 = observableInt7.b;
                }
                if ((j2 & 131216) == 0) {
                    i5 = 0;
                } else {
                    if (mVar != null) {
                        observableInt6 = mVar.C1;
                    } else {
                        observableInt6 = null;
                    }
                    R(7, observableInt6);
                    if (observableInt6 != null) {
                        i5 = observableInt6.b;
                    } else {
                        i5 = 0;
                    }
                }
                if ((j2 & 131344) == 0) {
                    str2 = null;
                } else {
                    if (mVar != null) {
                        observableField5 = mVar.z2;
                    } else {
                        observableField5 = null;
                    }
                    R(8, observableField5);
                    if (observableField5 != null) {
                        str2 = (String) observableField5.e();
                    } else {
                        str2 = null;
                    }
                }
                if ((j2 & 131600) != 0) {
                    j7 = 135184;
                    if (mVar != null) {
                        observableField4 = mVar.Y1;
                    } else {
                        observableField4 = null;
                    }
                    R(9, observableField4);
                    if (observableField4 != null) {
                    }
                    if ((j2 & 132112) == 0) {
                        i11 = 0;
                    } else {
                        if (mVar != null) {
                            observableInt5 = mVar.c1;
                        } else {
                            observableInt5 = null;
                        }
                        R(10, observableInt5);
                        if (observableInt5 != null) {
                            i11 = observableInt5.b;
                        } else {
                            i11 = 0;
                        }
                    }
                    if ((j2 & 131088) != 0) {
                        bVar3 = null;
                        fVar = null;
                        fVar2 = null;
                    } else {
                        bVar3 = null;
                        fVar = null;
                        fVar2 = null;
                    }
                    if ((j2 & 133136) != 0) {
                        if (mVar != null) {
                            observableInt4 = mVar.U1;
                        } else {
                            observableInt4 = null;
                        }
                        bVar = bVar3;
                        R(11, observableInt4);
                        if (observableInt4 != null) {
                        }
                        if ((j2 & j7) != 0) {
                            if (mVar != null) {
                                observableInt3 = mVar.g1;
                            } else {
                                observableInt3 = null;
                            }
                            i6 = i17;
                            R(12, observableInt3);
                            if (observableInt3 != null) {
                            }
                            if ((j2 & j6) != 0) {
                                if (mVar != null) {
                                    observableField3 = mVar.x2;
                                } else {
                                    observableField3 = null;
                                }
                                R(13, observableField3);
                                if (observableField3 != null) {
                                    num = (Integer) observableField3.e();
                                } else {
                                    num = null;
                                }
                                iF = z.F(num);
                            } else {
                                iF = 0;
                            }
                            j10 = j2 & j5;
                            i4 = iF;
                            if (j10 != 0) {
                                if (mVar != null) {
                                    observableField2 = mVar.v3;
                                } else {
                                    observableField2 = null;
                                }
                                R(14, observableField2);
                                if (observableField2 != null) {
                                    bool2 = (Boolean) observableField2.e();
                                } else {
                                    bool2 = null;
                                }
                                zG = z.G(bool2);
                                if (j10 != 0) {
                                    if (zG) {
                                        j14 = 524288;
                                    } else {
                                        j14 = 262144;
                                    }
                                    j2 |= j14;
                                }
                                if (zG) {
                                    i19 = 0;
                                } else {
                                    i19 = 8;
                                }
                                long j1111 = j2;
                                bool = bool2;
                                i2 = i19;
                                j11 = j1111;
                            } else {
                                j11 = j2;
                                bool = null;
                                i2 = 0;
                            }
                            if ((j11 & j4) != 0) {
                                j12 = j11;
                                if (mVar != null) {
                                    observableField = mVar.e1;
                                } else {
                                    observableField = null;
                                }
                                R(15, observableField);
                                if (observableField != null) {
                                }
                                j13 = j12 & 196626;
                                Drawable drawable1116 = drawable3;
                                if (j13 != 0) {
                                    if (mVar != null) {
                                        observableInt2 = mVar.T1;
                                    } else {
                                        observableInt2 = null;
                                    }
                                    R(16, observableInt2);
                                    if (observableInt2 != null) {
                                        i18 = observableInt2.b;
                                    } else {
                                        i18 = 0;
                                    }
                                    if (i18 == 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (j13 != 0) {
                                        if (z3) {
                                            j12 |= 2097152;
                                        } else {
                                            j12 |= FileUtils.ONE_MB;
                                        }
                                    }
                                    z = z3;
                                    j3 = j12;
                                } else {
                                    j3 = j12;
                                    z = false;
                                }
                                i9 = i16;
                                drawable = drawable1116;
                            } else {
                                j12 = j11;
                            }
                            j13 = j12 & 196626;
                            Drawable drawable1117 = drawable3;
                            if (j13 != 0) {
                                if (mVar != null) {
                                    observableInt2 = mVar.T1;
                                } else {
                                    observableInt2 = null;
                                }
                                R(16, observableInt2);
                                if (observableInt2 != null) {
                                    i18 = observableInt2.b;
                                } else {
                                    i18 = 0;
                                }
                                if (i18 == 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (j13 != 0) {
                                    if (z3) {
                                        j12 |= 2097152;
                                    } else {
                                        j12 |= FileUtils.ONE_MB;
                                    }
                                }
                                z = z3;
                                j3 = j12;
                            } else {
                                j3 = j12;
                                z = false;
                            }
                            i9 = i16;
                            drawable = drawable1117;
                        } else {
                            i6 = i17;
                        }
                        if ((j2 & j6) != 0) {
                            if (mVar != null) {
                                observableField3 = mVar.x2;
                            } else {
                                observableField3 = null;
                            }
                            R(13, observableField3);
                            if (observableField3 != null) {
                                num = (Integer) observableField3.e();
                            } else {
                                num = null;
                            }
                            iF = z.F(num);
                        } else {
                            iF = 0;
                        }
                        j10 = j2 & j5;
                        i4 = iF;
                        if (j10 != 0) {
                            if (mVar != null) {
                                observableField2 = mVar.v3;
                            } else {
                                observableField2 = null;
                            }
                            R(14, observableField2);
                            if (observableField2 != null) {
                                bool2 = (Boolean) observableField2.e();
                            } else {
                                bool2 = null;
                            }
                            zG = z.G(bool2);
                            if (j10 != 0) {
                                if (zG) {
                                    j14 = 524288;
                                } else {
                                    j14 = 262144;
                                }
                                j2 |= j14;
                            }
                            if (zG) {
                                i19 = 0;
                            } else {
                                i19 = 8;
                            }
                            long j1112 = j2;
                            bool = bool2;
                            i2 = i19;
                            j11 = j1112;
                        } else {
                            j11 = j2;
                            bool = null;
                            i2 = 0;
                        }
                        if ((j11 & j4) != 0) {
                            j12 = j11;
                            if (mVar != null) {
                                observableField = mVar.e1;
                            } else {
                                observableField = null;
                            }
                            R(15, observableField);
                            if (observableField != null) {
                            }
                            j13 = j12 & 196626;
                            Drawable drawable1118 = drawable3;
                            if (j13 != 0) {
                                if (mVar != null) {
                                    observableInt2 = mVar.T1;
                                } else {
                                    observableInt2 = null;
                                }
                                R(16, observableInt2);
                                if (observableInt2 != null) {
                                    i18 = observableInt2.b;
                                } else {
                                    i18 = 0;
                                }
                                if (i18 == 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (j13 != 0) {
                                    if (z3) {
                                        j12 |= 2097152;
                                    } else {
                                        j12 |= FileUtils.ONE_MB;
                                    }
                                }
                                z = z3;
                                j3 = j12;
                            } else {
                                j3 = j12;
                                z = false;
                            }
                            i9 = i16;
                            drawable = drawable1118;
                        } else {
                            j12 = j11;
                        }
                        j13 = j12 & 196626;
                        Drawable drawable1119 = drawable3;
                        if (j13 != 0) {
                            if (mVar != null) {
                                observableInt2 = mVar.T1;
                            } else {
                                observableInt2 = null;
                            }
                            R(16, observableInt2);
                            if (observableInt2 != null) {
                                i18 = observableInt2.b;
                            } else {
                                i18 = 0;
                            }
                            if (i18 == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (j13 != 0) {
                                if (z3) {
                                    j12 |= 2097152;
                                } else {
                                    j12 |= FileUtils.ONE_MB;
                                }
                            }
                            z = z3;
                            j3 = j12;
                        } else {
                            j3 = j12;
                            z = false;
                        }
                        i9 = i16;
                        drawable = drawable1119;
                    } else {
                        bVar = bVar3;
                    }
                    if ((j2 & j7) != 0) {
                        if (mVar != null) {
                            observableInt3 = mVar.g1;
                        } else {
                            observableInt3 = null;
                        }
                        i6 = i17;
                        R(12, observableInt3);
                        if (observableInt3 != null) {
                        }
                        if ((j2 & j6) != 0) {
                            if (mVar != null) {
                                observableField3 = mVar.x2;
                            } else {
                                observableField3 = null;
                            }
                            R(13, observableField3);
                            if (observableField3 != null) {
                                num = (Integer) observableField3.e();
                            } else {
                                num = null;
                            }
                            iF = z.F(num);
                        } else {
                            iF = 0;
                        }
                        j10 = j2 & j5;
                        i4 = iF;
                        if (j10 != 0) {
                            if (mVar != null) {
                                observableField2 = mVar.v3;
                            } else {
                                observableField2 = null;
                            }
                            R(14, observableField2);
                            if (observableField2 != null) {
                                bool2 = (Boolean) observableField2.e();
                            } else {
                                bool2 = null;
                            }
                            zG = z.G(bool2);
                            if (j10 != 0) {
                                if (zG) {
                                    j14 = 524288;
                                } else {
                                    j14 = 262144;
                                }
                                j2 |= j14;
                            }
                            if (zG) {
                                i19 = 0;
                            } else {
                                i19 = 8;
                            }
                            long j1113 = j2;
                            bool = bool2;
                            i2 = i19;
                            j11 = j1113;
                        } else {
                            j11 = j2;
                            bool = null;
                            i2 = 0;
                        }
                        if ((j11 & j4) != 0) {
                            j12 = j11;
                            if (mVar != null) {
                                observableField = mVar.e1;
                            } else {
                                observableField = null;
                            }
                            R(15, observableField);
                            if (observableField != null) {
                            }
                            j13 = j12 & 196626;
                            Drawable drawable11110 = drawable3;
                            if (j13 != 0) {
                                if (mVar != null) {
                                    observableInt2 = mVar.T1;
                                } else {
                                    observableInt2 = null;
                                }
                                R(16, observableInt2);
                                if (observableInt2 != null) {
                                    i18 = observableInt2.b;
                                } else {
                                    i18 = 0;
                                }
                                if (i18 == 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (j13 != 0) {
                                    if (z3) {
                                        j12 |= 2097152;
                                    } else {
                                        j12 |= FileUtils.ONE_MB;
                                    }
                                }
                                z = z3;
                                j3 = j12;
                            } else {
                                j3 = j12;
                                z = false;
                            }
                            i9 = i16;
                            drawable = drawable11110;
                        } else {
                            j12 = j11;
                        }
                        j13 = j12 & 196626;
                        Drawable drawable11111 = drawable3;
                        if (j13 != 0) {
                            if (mVar != null) {
                                observableInt2 = mVar.T1;
                            } else {
                                observableInt2 = null;
                            }
                            R(16, observableInt2);
                            if (observableInt2 != null) {
                                i18 = observableInt2.b;
                            } else {
                                i18 = 0;
                            }
                            if (i18 == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (j13 != 0) {
                                if (z3) {
                                    j12 |= 2097152;
                                } else {
                                    j12 |= FileUtils.ONE_MB;
                                }
                            }
                            z = z3;
                            j3 = j12;
                        } else {
                            j3 = j12;
                            z = false;
                        }
                        i9 = i16;
                        drawable = drawable11111;
                    } else {
                        i6 = i17;
                    }
                    if ((j2 & j6) != 0) {
                        if (mVar != null) {
                            observableField3 = mVar.x2;
                        } else {
                            observableField3 = null;
                        }
                        R(13, observableField3);
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        } else {
                            num = null;
                        }
                        iF = z.F(num);
                    } else {
                        iF = 0;
                    }
                    j10 = j2 & j5;
                    i4 = iF;
                    if (j10 != 0) {
                        if (mVar != null) {
                            observableField2 = mVar.v3;
                        } else {
                            observableField2 = null;
                        }
                        R(14, observableField2);
                        if (observableField2 != null) {
                            bool2 = (Boolean) observableField2.e();
                        } else {
                            bool2 = null;
                        }
                        zG = z.G(bool2);
                        if (j10 != 0) {
                            if (zG) {
                                j14 = 524288;
                            } else {
                                j14 = 262144;
                            }
                            j2 |= j14;
                        }
                        if (zG) {
                            i19 = 0;
                        } else {
                            i19 = 8;
                        }
                        long j1114 = j2;
                        bool = bool2;
                        i2 = i19;
                        j11 = j1114;
                    } else {
                        j11 = j2;
                        bool = null;
                        i2 = 0;
                    }
                    if ((j11 & j4) != 0) {
                        j12 = j11;
                        if (mVar != null) {
                            observableField = mVar.e1;
                        } else {
                            observableField = null;
                        }
                        R(15, observableField);
                        if (observableField != null) {
                        }
                        j13 = j12 & 196626;
                        Drawable drawable11112 = drawable3;
                        if (j13 != 0) {
                            if (mVar != null) {
                                observableInt2 = mVar.T1;
                            } else {
                                observableInt2 = null;
                            }
                            R(16, observableInt2);
                            if (observableInt2 != null) {
                                i18 = observableInt2.b;
                            } else {
                                i18 = 0;
                            }
                            if (i18 == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (j13 != 0) {
                                if (z3) {
                                    j12 |= 2097152;
                                } else {
                                    j12 |= FileUtils.ONE_MB;
                                }
                            }
                            z = z3;
                            j3 = j12;
                        } else {
                            j3 = j12;
                            z = false;
                        }
                        i9 = i16;
                        drawable = drawable11112;
                    } else {
                        j12 = j11;
                    }
                    j13 = j12 & 196626;
                    Drawable drawable11113 = drawable3;
                    if (j13 != 0) {
                        if (mVar != null) {
                            observableInt2 = mVar.T1;
                        } else {
                            observableInt2 = null;
                        }
                        R(16, observableInt2);
                        if (observableInt2 != null) {
                            i18 = observableInt2.b;
                        } else {
                            i18 = 0;
                        }
                        if (i18 == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (j13 != 0) {
                            if (z3) {
                                j12 |= 2097152;
                            } else {
                                j12 |= FileUtils.ONE_MB;
                            }
                        }
                        z = z3;
                        j3 = j12;
                    } else {
                        j3 = j12;
                        z = false;
                    }
                    i9 = i16;
                    drawable = drawable11113;
                } else {
                    j7 = 135184;
                }
                if ((j2 & 132112) == 0) {
                    i11 = 0;
                } else {
                    if (mVar != null) {
                        observableInt5 = mVar.c1;
                    } else {
                        observableInt5 = null;
                    }
                    R(10, observableInt5);
                    if (observableInt5 != null) {
                        i11 = observableInt5.b;
                    } else {
                        i11 = 0;
                    }
                }
                if ((j2 & 131088) != 0) {
                    bVar3 = null;
                    fVar = null;
                    fVar2 = null;
                } else {
                    bVar3 = null;
                    fVar = null;
                    fVar2 = null;
                }
                if ((j2 & 133136) != 0) {
                    if (mVar != null) {
                        observableInt4 = mVar.U1;
                    } else {
                        observableInt4 = null;
                    }
                    bVar = bVar3;
                    R(11, observableInt4);
                    if (observableInt4 != null) {
                    }
                    if ((j2 & j7) != 0) {
                        if (mVar != null) {
                            observableInt3 = mVar.g1;
                        } else {
                            observableInt3 = null;
                        }
                        i6 = i17;
                        R(12, observableInt3);
                        if (observableInt3 != null) {
                        }
                        if ((j2 & j6) != 0) {
                            if (mVar != null) {
                                observableField3 = mVar.x2;
                            } else {
                                observableField3 = null;
                            }
                            R(13, observableField3);
                            if (observableField3 != null) {
                                num = (Integer) observableField3.e();
                            } else {
                                num = null;
                            }
                            iF = z.F(num);
                        } else {
                            iF = 0;
                        }
                        j10 = j2 & j5;
                        i4 = iF;
                        if (j10 != 0) {
                            if (mVar != null) {
                                observableField2 = mVar.v3;
                            } else {
                                observableField2 = null;
                            }
                            R(14, observableField2);
                            if (observableField2 != null) {
                                bool2 = (Boolean) observableField2.e();
                            } else {
                                bool2 = null;
                            }
                            zG = z.G(bool2);
                            if (j10 != 0) {
                                if (zG) {
                                    j14 = 524288;
                                } else {
                                    j14 = 262144;
                                }
                                j2 |= j14;
                            }
                            if (zG) {
                                i19 = 0;
                            } else {
                                i19 = 8;
                            }
                            long j1115 = j2;
                            bool = bool2;
                            i2 = i19;
                            j11 = j1115;
                        } else {
                            j11 = j2;
                            bool = null;
                            i2 = 0;
                        }
                        if ((j11 & j4) != 0) {
                            j12 = j11;
                            if (mVar != null) {
                                observableField = mVar.e1;
                            } else {
                                observableField = null;
                            }
                            R(15, observableField);
                            if (observableField != null) {
                            }
                            j13 = j12 & 196626;
                            Drawable drawable11114 = drawable3;
                            if (j13 != 0) {
                                if (mVar != null) {
                                    observableInt2 = mVar.T1;
                                } else {
                                    observableInt2 = null;
                                }
                                R(16, observableInt2);
                                if (observableInt2 != null) {
                                    i18 = observableInt2.b;
                                } else {
                                    i18 = 0;
                                }
                                if (i18 == 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (j13 != 0) {
                                    if (z3) {
                                        j12 |= 2097152;
                                    } else {
                                        j12 |= FileUtils.ONE_MB;
                                    }
                                }
                                z = z3;
                                j3 = j12;
                            } else {
                                j3 = j12;
                                z = false;
                            }
                            i9 = i16;
                            drawable = drawable11114;
                        } else {
                            j12 = j11;
                        }
                        j13 = j12 & 196626;
                        Drawable drawable11115 = drawable3;
                        if (j13 != 0) {
                            if (mVar != null) {
                                observableInt2 = mVar.T1;
                            } else {
                                observableInt2 = null;
                            }
                            R(16, observableInt2);
                            if (observableInt2 != null) {
                                i18 = observableInt2.b;
                            } else {
                                i18 = 0;
                            }
                            if (i18 == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (j13 != 0) {
                                if (z3) {
                                    j12 |= 2097152;
                                } else {
                                    j12 |= FileUtils.ONE_MB;
                                }
                            }
                            z = z3;
                            j3 = j12;
                        } else {
                            j3 = j12;
                            z = false;
                        }
                        i9 = i16;
                        drawable = drawable11115;
                    } else {
                        i6 = i17;
                    }
                    if ((j2 & j6) != 0) {
                        if (mVar != null) {
                            observableField3 = mVar.x2;
                        } else {
                            observableField3 = null;
                        }
                        R(13, observableField3);
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        } else {
                            num = null;
                        }
                        iF = z.F(num);
                    } else {
                        iF = 0;
                    }
                    j10 = j2 & j5;
                    i4 = iF;
                    if (j10 != 0) {
                        if (mVar != null) {
                            observableField2 = mVar.v3;
                        } else {
                            observableField2 = null;
                        }
                        R(14, observableField2);
                        if (observableField2 != null) {
                            bool2 = (Boolean) observableField2.e();
                        } else {
                            bool2 = null;
                        }
                        zG = z.G(bool2);
                        if (j10 != 0) {
                            if (zG) {
                                j14 = 524288;
                            } else {
                                j14 = 262144;
                            }
                            j2 |= j14;
                        }
                        if (zG) {
                            i19 = 0;
                        } else {
                            i19 = 8;
                        }
                        long j1116 = j2;
                        bool = bool2;
                        i2 = i19;
                        j11 = j1116;
                    } else {
                        j11 = j2;
                        bool = null;
                        i2 = 0;
                    }
                    if ((j11 & j4) != 0) {
                        j12 = j11;
                        if (mVar != null) {
                            observableField = mVar.e1;
                        } else {
                            observableField = null;
                        }
                        R(15, observableField);
                        if (observableField != null) {
                        }
                        j13 = j12 & 196626;
                        Drawable drawable11116 = drawable3;
                        if (j13 != 0) {
                            if (mVar != null) {
                                observableInt2 = mVar.T1;
                            } else {
                                observableInt2 = null;
                            }
                            R(16, observableInt2);
                            if (observableInt2 != null) {
                                i18 = observableInt2.b;
                            } else {
                                i18 = 0;
                            }
                            if (i18 == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (j13 != 0) {
                                if (z3) {
                                    j12 |= 2097152;
                                } else {
                                    j12 |= FileUtils.ONE_MB;
                                }
                            }
                            z = z3;
                            j3 = j12;
                        } else {
                            j3 = j12;
                            z = false;
                        }
                        i9 = i16;
                        drawable = drawable11116;
                    } else {
                        j12 = j11;
                    }
                    j13 = j12 & 196626;
                    Drawable drawable11117 = drawable3;
                    if (j13 != 0) {
                        if (mVar != null) {
                            observableInt2 = mVar.T1;
                        } else {
                            observableInt2 = null;
                        }
                        R(16, observableInt2);
                        if (observableInt2 != null) {
                            i18 = observableInt2.b;
                        } else {
                            i18 = 0;
                        }
                        if (i18 == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (j13 != 0) {
                            if (z3) {
                                j12 |= 2097152;
                            } else {
                                j12 |= FileUtils.ONE_MB;
                            }
                        }
                        z = z3;
                        j3 = j12;
                    } else {
                        j3 = j12;
                        z = false;
                    }
                    i9 = i16;
                    drawable = drawable11117;
                } else {
                    bVar = bVar3;
                }
                if ((j2 & j7) != 0) {
                    if (mVar != null) {
                        observableInt3 = mVar.g1;
                    } else {
                        observableInt3 = null;
                    }
                    i6 = i17;
                    R(12, observableInt3);
                    if (observableInt3 != null) {
                    }
                    if ((j2 & j6) != 0) {
                        if (mVar != null) {
                            observableField3 = mVar.x2;
                        } else {
                            observableField3 = null;
                        }
                        R(13, observableField3);
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        } else {
                            num = null;
                        }
                        iF = z.F(num);
                    } else {
                        iF = 0;
                    }
                    j10 = j2 & j5;
                    i4 = iF;
                    if (j10 != 0) {
                        if (mVar != null) {
                            observableField2 = mVar.v3;
                        } else {
                            observableField2 = null;
                        }
                        R(14, observableField2);
                        if (observableField2 != null) {
                            bool2 = (Boolean) observableField2.e();
                        } else {
                            bool2 = null;
                        }
                        zG = z.G(bool2);
                        if (j10 != 0) {
                            if (zG) {
                                j14 = 524288;
                            } else {
                                j14 = 262144;
                            }
                            j2 |= j14;
                        }
                        if (zG) {
                            i19 = 0;
                        } else {
                            i19 = 8;
                        }
                        long j1117 = j2;
                        bool = bool2;
                        i2 = i19;
                        j11 = j1117;
                    } else {
                        j11 = j2;
                        bool = null;
                        i2 = 0;
                    }
                    if ((j11 & j4) != 0) {
                        j12 = j11;
                        if (mVar != null) {
                            observableField = mVar.e1;
                        } else {
                            observableField = null;
                        }
                        R(15, observableField);
                        if (observableField != null) {
                        }
                        j13 = j12 & 196626;
                        Drawable drawable11118 = drawable3;
                        if (j13 != 0) {
                            if (mVar != null) {
                                observableInt2 = mVar.T1;
                            } else {
                                observableInt2 = null;
                            }
                            R(16, observableInt2);
                            if (observableInt2 != null) {
                                i18 = observableInt2.b;
                            } else {
                                i18 = 0;
                            }
                            if (i18 == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (j13 != 0) {
                                if (z3) {
                                    j12 |= 2097152;
                                } else {
                                    j12 |= FileUtils.ONE_MB;
                                }
                            }
                            z = z3;
                            j3 = j12;
                        } else {
                            j3 = j12;
                            z = false;
                        }
                        i9 = i16;
                        drawable = drawable11118;
                    } else {
                        j12 = j11;
                    }
                    j13 = j12 & 196626;
                    Drawable drawable11119 = drawable3;
                    if (j13 != 0) {
                        if (mVar != null) {
                            observableInt2 = mVar.T1;
                        } else {
                            observableInt2 = null;
                        }
                        R(16, observableInt2);
                        if (observableInt2 != null) {
                            i18 = observableInt2.b;
                        } else {
                            i18 = 0;
                        }
                        if (i18 == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (j13 != 0) {
                            if (z3) {
                                j12 |= 2097152;
                            } else {
                                j12 |= FileUtils.ONE_MB;
                            }
                        }
                        z = z3;
                        j3 = j12;
                    } else {
                        j3 = j12;
                        z = false;
                    }
                    i9 = i16;
                    drawable = drawable11119;
                } else {
                    i6 = i17;
                }
                if ((j2 & j6) != 0) {
                    if (mVar != null) {
                        observableField3 = mVar.x2;
                    } else {
                        observableField3 = null;
                    }
                    R(13, observableField3);
                    if (observableField3 != null) {
                        num = (Integer) observableField3.e();
                    } else {
                        num = null;
                    }
                    iF = z.F(num);
                } else {
                    iF = 0;
                }
                j10 = j2 & j5;
                i4 = iF;
                if (j10 != 0) {
                    if (mVar != null) {
                        observableField2 = mVar.v3;
                    } else {
                        observableField2 = null;
                    }
                    R(14, observableField2);
                    if (observableField2 != null) {
                        bool2 = (Boolean) observableField2.e();
                    } else {
                        bool2 = null;
                    }
                    zG = z.G(bool2);
                    if (j10 != 0) {
                        if (zG) {
                            j14 = 524288;
                        } else {
                            j14 = 262144;
                        }
                        j2 |= j14;
                    }
                    if (zG) {
                        i19 = 0;
                    } else {
                        i19 = 8;
                    }
                    long j1118 = j2;
                    bool = bool2;
                    i2 = i19;
                    j11 = j1118;
                } else {
                    j11 = j2;
                    bool = null;
                    i2 = 0;
                }
                if ((j11 & j4) != 0) {
                    j12 = j11;
                    if (mVar != null) {
                        observableField = mVar.e1;
                    } else {
                        observableField = null;
                    }
                    R(15, observableField);
                    if (observableField != null) {
                    }
                    j13 = j12 & 196626;
                    Drawable drawable111110 = drawable3;
                    if (j13 != 0) {
                        if (mVar != null) {
                            observableInt2 = mVar.T1;
                        } else {
                            observableInt2 = null;
                        }
                        R(16, observableInt2);
                        if (observableInt2 != null) {
                            i18 = observableInt2.b;
                        } else {
                            i18 = 0;
                        }
                        if (i18 == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (j13 != 0) {
                            if (z3) {
                                j12 |= 2097152;
                            } else {
                                j12 |= FileUtils.ONE_MB;
                            }
                        }
                        z = z3;
                        j3 = j12;
                    } else {
                        j3 = j12;
                        z = false;
                    }
                    i9 = i16;
                    drawable = drawable111110;
                } else {
                    j12 = j11;
                }
                j13 = j12 & 196626;
                Drawable drawable111111 = drawable3;
                if (j13 != 0) {
                    if (mVar != null) {
                        observableInt2 = mVar.T1;
                    } else {
                        observableInt2 = null;
                    }
                    R(16, observableInt2);
                    if (observableInt2 != null) {
                        i18 = observableInt2.b;
                    } else {
                        i18 = 0;
                    }
                    if (i18 == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (j13 != 0) {
                        if (z3) {
                            j12 |= 2097152;
                        } else {
                            j12 |= FileUtils.ONE_MB;
                        }
                    }
                    z = z3;
                    j3 = j12;
                } else {
                    j3 = j12;
                    z = false;
                }
                i9 = i16;
                drawable = drawable111111;
            } else {
                j6 = 139280;
            }
            i3 = 0;
            if ((j2 & 131216) == 0) {
                i5 = 0;
            } else {
                if (mVar != null) {
                    observableInt6 = mVar.C1;
                } else {
                    observableInt6 = null;
                }
                R(7, observableInt6);
                if (observableInt6 != null) {
                    i5 = observableInt6.b;
                } else {
                    i5 = 0;
                }
            }
            if ((j2 & 131344) == 0) {
                str2 = null;
            } else {
                if (mVar != null) {
                    observableField5 = mVar.z2;
                } else {
                    observableField5 = null;
                }
                R(8, observableField5);
                if (observableField5 != null) {
                    str2 = (String) observableField5.e();
                } else {
                    str2 = null;
                }
            }
            if ((j2 & 131600) != 0) {
                j7 = 135184;
                if (mVar != null) {
                    observableField4 = mVar.Y1;
                } else {
                    observableField4 = null;
                }
                R(9, observableField4);
                if (observableField4 != null) {
                }
                if ((j2 & 132112) == 0) {
                    i11 = 0;
                } else {
                    if (mVar != null) {
                        observableInt5 = mVar.c1;
                    } else {
                        observableInt5 = null;
                    }
                    R(10, observableInt5);
                    if (observableInt5 != null) {
                        i11 = observableInt5.b;
                    } else {
                        i11 = 0;
                    }
                }
                if ((j2 & 131088) != 0) {
                    bVar3 = null;
                    fVar = null;
                    fVar2 = null;
                } else {
                    bVar3 = null;
                    fVar = null;
                    fVar2 = null;
                }
                if ((j2 & 133136) != 0) {
                    if (mVar != null) {
                        observableInt4 = mVar.U1;
                    } else {
                        observableInt4 = null;
                    }
                    bVar = bVar3;
                    R(11, observableInt4);
                    if (observableInt4 != null) {
                    }
                    if ((j2 & j7) != 0) {
                        if (mVar != null) {
                            observableInt3 = mVar.g1;
                        } else {
                            observableInt3 = null;
                        }
                        i6 = i17;
                        R(12, observableInt3);
                        if (observableInt3 != null) {
                        }
                        if ((j2 & j6) != 0) {
                            if (mVar != null) {
                                observableField3 = mVar.x2;
                            } else {
                                observableField3 = null;
                            }
                            R(13, observableField3);
                            if (observableField3 != null) {
                                num = (Integer) observableField3.e();
                            } else {
                                num = null;
                            }
                            iF = z.F(num);
                        } else {
                            iF = 0;
                        }
                        j10 = j2 & j5;
                        i4 = iF;
                        if (j10 != 0) {
                            if (mVar != null) {
                                observableField2 = mVar.v3;
                            } else {
                                observableField2 = null;
                            }
                            R(14, observableField2);
                            if (observableField2 != null) {
                                bool2 = (Boolean) observableField2.e();
                            } else {
                                bool2 = null;
                            }
                            zG = z.G(bool2);
                            if (j10 != 0) {
                                if (zG) {
                                    j14 = 524288;
                                } else {
                                    j14 = 262144;
                                }
                                j2 |= j14;
                            }
                            if (zG) {
                                i19 = 0;
                            } else {
                                i19 = 8;
                            }
                            long j1119 = j2;
                            bool = bool2;
                            i2 = i19;
                            j11 = j1119;
                        } else {
                            j11 = j2;
                            bool = null;
                            i2 = 0;
                        }
                        if ((j11 & j4) != 0) {
                            j12 = j11;
                            if (mVar != null) {
                                observableField = mVar.e1;
                            } else {
                                observableField = null;
                            }
                            R(15, observableField);
                            if (observableField != null) {
                            }
                            j13 = j12 & 196626;
                            Drawable drawable111112 = drawable3;
                            if (j13 != 0) {
                                if (mVar != null) {
                                    observableInt2 = mVar.T1;
                                } else {
                                    observableInt2 = null;
                                }
                                R(16, observableInt2);
                                if (observableInt2 != null) {
                                    i18 = observableInt2.b;
                                } else {
                                    i18 = 0;
                                }
                                if (i18 == 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (j13 != 0) {
                                    if (z3) {
                                        j12 |= 2097152;
                                    } else {
                                        j12 |= FileUtils.ONE_MB;
                                    }
                                }
                                z = z3;
                                j3 = j12;
                            } else {
                                j3 = j12;
                                z = false;
                            }
                            i9 = i16;
                            drawable = drawable111112;
                        } else {
                            j12 = j11;
                        }
                        j13 = j12 & 196626;
                        Drawable drawable111113 = drawable3;
                        if (j13 != 0) {
                            if (mVar != null) {
                                observableInt2 = mVar.T1;
                            } else {
                                observableInt2 = null;
                            }
                            R(16, observableInt2);
                            if (observableInt2 != null) {
                                i18 = observableInt2.b;
                            } else {
                                i18 = 0;
                            }
                            if (i18 == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (j13 != 0) {
                                if (z3) {
                                    j12 |= 2097152;
                                } else {
                                    j12 |= FileUtils.ONE_MB;
                                }
                            }
                            z = z3;
                            j3 = j12;
                        } else {
                            j3 = j12;
                            z = false;
                        }
                        i9 = i16;
                        drawable = drawable111113;
                    } else {
                        i6 = i17;
                    }
                    if ((j2 & j6) != 0) {
                        if (mVar != null) {
                            observableField3 = mVar.x2;
                        } else {
                            observableField3 = null;
                        }
                        R(13, observableField3);
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        } else {
                            num = null;
                        }
                        iF = z.F(num);
                    } else {
                        iF = 0;
                    }
                    j10 = j2 & j5;
                    i4 = iF;
                    if (j10 != 0) {
                        if (mVar != null) {
                            observableField2 = mVar.v3;
                        } else {
                            observableField2 = null;
                        }
                        R(14, observableField2);
                        if (observableField2 != null) {
                            bool2 = (Boolean) observableField2.e();
                        } else {
                            bool2 = null;
                        }
                        zG = z.G(bool2);
                        if (j10 != 0) {
                            if (zG) {
                                j14 = 524288;
                            } else {
                                j14 = 262144;
                            }
                            j2 |= j14;
                        }
                        if (zG) {
                            i19 = 0;
                        } else {
                            i19 = 8;
                        }
                        long j11110 = j2;
                        bool = bool2;
                        i2 = i19;
                        j11 = j11110;
                    } else {
                        j11 = j2;
                        bool = null;
                        i2 = 0;
                    }
                    if ((j11 & j4) != 0) {
                        j12 = j11;
                        if (mVar != null) {
                            observableField = mVar.e1;
                        } else {
                            observableField = null;
                        }
                        R(15, observableField);
                        if (observableField != null) {
                        }
                        j13 = j12 & 196626;
                        Drawable drawable111114 = drawable3;
                        if (j13 != 0) {
                            if (mVar != null) {
                                observableInt2 = mVar.T1;
                            } else {
                                observableInt2 = null;
                            }
                            R(16, observableInt2);
                            if (observableInt2 != null) {
                                i18 = observableInt2.b;
                            } else {
                                i18 = 0;
                            }
                            if (i18 == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (j13 != 0) {
                                if (z3) {
                                    j12 |= 2097152;
                                } else {
                                    j12 |= FileUtils.ONE_MB;
                                }
                            }
                            z = z3;
                            j3 = j12;
                        } else {
                            j3 = j12;
                            z = false;
                        }
                        i9 = i16;
                        drawable = drawable111114;
                    } else {
                        j12 = j11;
                    }
                    j13 = j12 & 196626;
                    Drawable drawable111115 = drawable3;
                    if (j13 != 0) {
                        if (mVar != null) {
                            observableInt2 = mVar.T1;
                        } else {
                            observableInt2 = null;
                        }
                        R(16, observableInt2);
                        if (observableInt2 != null) {
                            i18 = observableInt2.b;
                        } else {
                            i18 = 0;
                        }
                        if (i18 == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (j13 != 0) {
                            if (z3) {
                                j12 |= 2097152;
                            } else {
                                j12 |= FileUtils.ONE_MB;
                            }
                        }
                        z = z3;
                        j3 = j12;
                    } else {
                        j3 = j12;
                        z = false;
                    }
                    i9 = i16;
                    drawable = drawable111115;
                } else {
                    bVar = bVar3;
                }
                if ((j2 & j7) != 0) {
                    if (mVar != null) {
                        observableInt3 = mVar.g1;
                    } else {
                        observableInt3 = null;
                    }
                    i6 = i17;
                    R(12, observableInt3);
                    if (observableInt3 != null) {
                    }
                    if ((j2 & j6) != 0) {
                        if (mVar != null) {
                            observableField3 = mVar.x2;
                        } else {
                            observableField3 = null;
                        }
                        R(13, observableField3);
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        } else {
                            num = null;
                        }
                        iF = z.F(num);
                    } else {
                        iF = 0;
                    }
                    j10 = j2 & j5;
                    i4 = iF;
                    if (j10 != 0) {
                        if (mVar != null) {
                            observableField2 = mVar.v3;
                        } else {
                            observableField2 = null;
                        }
                        R(14, observableField2);
                        if (observableField2 != null) {
                            bool2 = (Boolean) observableField2.e();
                        } else {
                            bool2 = null;
                        }
                        zG = z.G(bool2);
                        if (j10 != 0) {
                            if (zG) {
                                j14 = 524288;
                            } else {
                                j14 = 262144;
                            }
                            j2 |= j14;
                        }
                        if (zG) {
                            i19 = 0;
                        } else {
                            i19 = 8;
                        }
                        long j11111 = j2;
                        bool = bool2;
                        i2 = i19;
                        j11 = j11111;
                    } else {
                        j11 = j2;
                        bool = null;
                        i2 = 0;
                    }
                    if ((j11 & j4) != 0) {
                        j12 = j11;
                        if (mVar != null) {
                            observableField = mVar.e1;
                        } else {
                            observableField = null;
                        }
                        R(15, observableField);
                        if (observableField != null) {
                        }
                        j13 = j12 & 196626;
                        Drawable drawable111116 = drawable3;
                        if (j13 != 0) {
                            if (mVar != null) {
                                observableInt2 = mVar.T1;
                            } else {
                                observableInt2 = null;
                            }
                            R(16, observableInt2);
                            if (observableInt2 != null) {
                                i18 = observableInt2.b;
                            } else {
                                i18 = 0;
                            }
                            if (i18 == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (j13 != 0) {
                                if (z3) {
                                    j12 |= 2097152;
                                } else {
                                    j12 |= FileUtils.ONE_MB;
                                }
                            }
                            z = z3;
                            j3 = j12;
                        } else {
                            j3 = j12;
                            z = false;
                        }
                        i9 = i16;
                        drawable = drawable111116;
                    } else {
                        j12 = j11;
                    }
                    j13 = j12 & 196626;
                    Drawable drawable111117 = drawable3;
                    if (j13 != 0) {
                        if (mVar != null) {
                            observableInt2 = mVar.T1;
                        } else {
                            observableInt2 = null;
                        }
                        R(16, observableInt2);
                        if (observableInt2 != null) {
                            i18 = observableInt2.b;
                        } else {
                            i18 = 0;
                        }
                        if (i18 == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (j13 != 0) {
                            if (z3) {
                                j12 |= 2097152;
                            } else {
                                j12 |= FileUtils.ONE_MB;
                            }
                        }
                        z = z3;
                        j3 = j12;
                    } else {
                        j3 = j12;
                        z = false;
                    }
                    i9 = i16;
                    drawable = drawable111117;
                } else {
                    i6 = i17;
                }
                if ((j2 & j6) != 0) {
                    if (mVar != null) {
                        observableField3 = mVar.x2;
                    } else {
                        observableField3 = null;
                    }
                    R(13, observableField3);
                    if (observableField3 != null) {
                        num = (Integer) observableField3.e();
                    } else {
                        num = null;
                    }
                    iF = z.F(num);
                } else {
                    iF = 0;
                }
                j10 = j2 & j5;
                i4 = iF;
                if (j10 != 0) {
                    if (mVar != null) {
                        observableField2 = mVar.v3;
                    } else {
                        observableField2 = null;
                    }
                    R(14, observableField2);
                    if (observableField2 != null) {
                        bool2 = (Boolean) observableField2.e();
                    } else {
                        bool2 = null;
                    }
                    zG = z.G(bool2);
                    if (j10 != 0) {
                        if (zG) {
                            j14 = 524288;
                        } else {
                            j14 = 262144;
                        }
                        j2 |= j14;
                    }
                    if (zG) {
                        i19 = 0;
                    } else {
                        i19 = 8;
                    }
                    long j11112 = j2;
                    bool = bool2;
                    i2 = i19;
                    j11 = j11112;
                } else {
                    j11 = j2;
                    bool = null;
                    i2 = 0;
                }
                if ((j11 & j4) != 0) {
                    j12 = j11;
                    if (mVar != null) {
                        observableField = mVar.e1;
                    } else {
                        observableField = null;
                    }
                    R(15, observableField);
                    if (observableField != null) {
                    }
                    j13 = j12 & 196626;
                    Drawable drawable111118 = drawable3;
                    if (j13 != 0) {
                        if (mVar != null) {
                            observableInt2 = mVar.T1;
                        } else {
                            observableInt2 = null;
                        }
                        R(16, observableInt2);
                        if (observableInt2 != null) {
                            i18 = observableInt2.b;
                        } else {
                            i18 = 0;
                        }
                        if (i18 == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (j13 != 0) {
                            if (z3) {
                                j12 |= 2097152;
                            } else {
                                j12 |= FileUtils.ONE_MB;
                            }
                        }
                        z = z3;
                        j3 = j12;
                    } else {
                        j3 = j12;
                        z = false;
                    }
                    i9 = i16;
                    drawable = drawable111118;
                } else {
                    j12 = j11;
                }
                j13 = j12 & 196626;
                Drawable drawable111119 = drawable3;
                if (j13 != 0) {
                    if (mVar != null) {
                        observableInt2 = mVar.T1;
                    } else {
                        observableInt2 = null;
                    }
                    R(16, observableInt2);
                    if (observableInt2 != null) {
                        i18 = observableInt2.b;
                    } else {
                        i18 = 0;
                    }
                    if (i18 == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (j13 != 0) {
                        if (z3) {
                            j12 |= 2097152;
                        } else {
                            j12 |= FileUtils.ONE_MB;
                        }
                    }
                    z = z3;
                    j3 = j12;
                } else {
                    j3 = j12;
                    z = false;
                }
                i9 = i16;
                drawable = drawable111119;
            } else {
                j7 = 135184;
            }
            if ((j2 & 132112) == 0) {
                i11 = 0;
            } else {
                if (mVar != null) {
                    observableInt5 = mVar.c1;
                } else {
                    observableInt5 = null;
                }
                R(10, observableInt5);
                if (observableInt5 != null) {
                    i11 = observableInt5.b;
                } else {
                    i11 = 0;
                }
            }
            if ((j2 & 131088) != 0) {
                bVar3 = null;
                fVar = null;
                fVar2 = null;
            } else {
                bVar3 = null;
                fVar = null;
                fVar2 = null;
            }
            if ((j2 & 133136) != 0) {
                if (mVar != null) {
                    observableInt4 = mVar.U1;
                } else {
                    observableInt4 = null;
                }
                bVar = bVar3;
                R(11, observableInt4);
                if (observableInt4 != null) {
                }
                if ((j2 & j7) != 0) {
                    if (mVar != null) {
                        observableInt3 = mVar.g1;
                    } else {
                        observableInt3 = null;
                    }
                    i6 = i17;
                    R(12, observableInt3);
                    if (observableInt3 != null) {
                    }
                    if ((j2 & j6) != 0) {
                        if (mVar != null) {
                            observableField3 = mVar.x2;
                        } else {
                            observableField3 = null;
                        }
                        R(13, observableField3);
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        } else {
                            num = null;
                        }
                        iF = z.F(num);
                    } else {
                        iF = 0;
                    }
                    j10 = j2 & j5;
                    i4 = iF;
                    if (j10 != 0) {
                        if (mVar != null) {
                            observableField2 = mVar.v3;
                        } else {
                            observableField2 = null;
                        }
                        R(14, observableField2);
                        if (observableField2 != null) {
                            bool2 = (Boolean) observableField2.e();
                        } else {
                            bool2 = null;
                        }
                        zG = z.G(bool2);
                        if (j10 != 0) {
                            if (zG) {
                                j14 = 524288;
                            } else {
                                j14 = 262144;
                            }
                            j2 |= j14;
                        }
                        if (zG) {
                            i19 = 0;
                        } else {
                            i19 = 8;
                        }
                        long j11113 = j2;
                        bool = bool2;
                        i2 = i19;
                        j11 = j11113;
                    } else {
                        j11 = j2;
                        bool = null;
                        i2 = 0;
                    }
                    if ((j11 & j4) != 0) {
                        j12 = j11;
                        if (mVar != null) {
                            observableField = mVar.e1;
                        } else {
                            observableField = null;
                        }
                        R(15, observableField);
                        if (observableField != null) {
                        }
                        j13 = j12 & 196626;
                        Drawable drawable1111110 = drawable3;
                        if (j13 != 0) {
                            if (mVar != null) {
                                observableInt2 = mVar.T1;
                            } else {
                                observableInt2 = null;
                            }
                            R(16, observableInt2);
                            if (observableInt2 != null) {
                                i18 = observableInt2.b;
                            } else {
                                i18 = 0;
                            }
                            if (i18 == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (j13 != 0) {
                                if (z3) {
                                    j12 |= 2097152;
                                } else {
                                    j12 |= FileUtils.ONE_MB;
                                }
                            }
                            z = z3;
                            j3 = j12;
                        } else {
                            j3 = j12;
                            z = false;
                        }
                        i9 = i16;
                        drawable = drawable1111110;
                    } else {
                        j12 = j11;
                    }
                    j13 = j12 & 196626;
                    Drawable drawable1111111 = drawable3;
                    if (j13 != 0) {
                        if (mVar != null) {
                            observableInt2 = mVar.T1;
                        } else {
                            observableInt2 = null;
                        }
                        R(16, observableInt2);
                        if (observableInt2 != null) {
                            i18 = observableInt2.b;
                        } else {
                            i18 = 0;
                        }
                        if (i18 == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (j13 != 0) {
                            if (z3) {
                                j12 |= 2097152;
                            } else {
                                j12 |= FileUtils.ONE_MB;
                            }
                        }
                        z = z3;
                        j3 = j12;
                    } else {
                        j3 = j12;
                        z = false;
                    }
                    i9 = i16;
                    drawable = drawable1111111;
                } else {
                    i6 = i17;
                }
                if ((j2 & j6) != 0) {
                    if (mVar != null) {
                        observableField3 = mVar.x2;
                    } else {
                        observableField3 = null;
                    }
                    R(13, observableField3);
                    if (observableField3 != null) {
                        num = (Integer) observableField3.e();
                    } else {
                        num = null;
                    }
                    iF = z.F(num);
                } else {
                    iF = 0;
                }
                j10 = j2 & j5;
                i4 = iF;
                if (j10 != 0) {
                    if (mVar != null) {
                        observableField2 = mVar.v3;
                    } else {
                        observableField2 = null;
                    }
                    R(14, observableField2);
                    if (observableField2 != null) {
                        bool2 = (Boolean) observableField2.e();
                    } else {
                        bool2 = null;
                    }
                    zG = z.G(bool2);
                    if (j10 != 0) {
                        if (zG) {
                            j14 = 524288;
                        } else {
                            j14 = 262144;
                        }
                        j2 |= j14;
                    }
                    if (zG) {
                        i19 = 0;
                    } else {
                        i19 = 8;
                    }
                    long j11114 = j2;
                    bool = bool2;
                    i2 = i19;
                    j11 = j11114;
                } else {
                    j11 = j2;
                    bool = null;
                    i2 = 0;
                }
                if ((j11 & j4) != 0) {
                    j12 = j11;
                    if (mVar != null) {
                        observableField = mVar.e1;
                    } else {
                        observableField = null;
                    }
                    R(15, observableField);
                    if (observableField != null) {
                    }
                    j13 = j12 & 196626;
                    Drawable drawable1111112 = drawable3;
                    if (j13 != 0) {
                        if (mVar != null) {
                            observableInt2 = mVar.T1;
                        } else {
                            observableInt2 = null;
                        }
                        R(16, observableInt2);
                        if (observableInt2 != null) {
                            i18 = observableInt2.b;
                        } else {
                            i18 = 0;
                        }
                        if (i18 == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (j13 != 0) {
                            if (z3) {
                                j12 |= 2097152;
                            } else {
                                j12 |= FileUtils.ONE_MB;
                            }
                        }
                        z = z3;
                        j3 = j12;
                    } else {
                        j3 = j12;
                        z = false;
                    }
                    i9 = i16;
                    drawable = drawable1111112;
                } else {
                    j12 = j11;
                }
                j13 = j12 & 196626;
                Drawable drawable1111113 = drawable3;
                if (j13 != 0) {
                    if (mVar != null) {
                        observableInt2 = mVar.T1;
                    } else {
                        observableInt2 = null;
                    }
                    R(16, observableInt2);
                    if (observableInt2 != null) {
                        i18 = observableInt2.b;
                    } else {
                        i18 = 0;
                    }
                    if (i18 == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (j13 != 0) {
                        if (z3) {
                            j12 |= 2097152;
                        } else {
                            j12 |= FileUtils.ONE_MB;
                        }
                    }
                    z = z3;
                    j3 = j12;
                } else {
                    j3 = j12;
                    z = false;
                }
                i9 = i16;
                drawable = drawable1111113;
            } else {
                bVar = bVar3;
            }
            if ((j2 & j7) != 0) {
                if (mVar != null) {
                    observableInt3 = mVar.g1;
                } else {
                    observableInt3 = null;
                }
                i6 = i17;
                R(12, observableInt3);
                if (observableInt3 != null) {
                }
                if ((j2 & j6) != 0) {
                    if (mVar != null) {
                        observableField3 = mVar.x2;
                    } else {
                        observableField3 = null;
                    }
                    R(13, observableField3);
                    if (observableField3 != null) {
                        num = (Integer) observableField3.e();
                    } else {
                        num = null;
                    }
                    iF = z.F(num);
                } else {
                    iF = 0;
                }
                j10 = j2 & j5;
                i4 = iF;
                if (j10 != 0) {
                    if (mVar != null) {
                        observableField2 = mVar.v3;
                    } else {
                        observableField2 = null;
                    }
                    R(14, observableField2);
                    if (observableField2 != null) {
                        bool2 = (Boolean) observableField2.e();
                    } else {
                        bool2 = null;
                    }
                    zG = z.G(bool2);
                    if (j10 != 0) {
                        if (zG) {
                            j14 = 524288;
                        } else {
                            j14 = 262144;
                        }
                        j2 |= j14;
                    }
                    if (zG) {
                        i19 = 0;
                    } else {
                        i19 = 8;
                    }
                    long j11115 = j2;
                    bool = bool2;
                    i2 = i19;
                    j11 = j11115;
                } else {
                    j11 = j2;
                    bool = null;
                    i2 = 0;
                }
                if ((j11 & j4) != 0) {
                    j12 = j11;
                    if (mVar != null) {
                        observableField = mVar.e1;
                    } else {
                        observableField = null;
                    }
                    R(15, observableField);
                    if (observableField != null) {
                    }
                    j13 = j12 & 196626;
                    Drawable drawable1111114 = drawable3;
                    if (j13 != 0) {
                        if (mVar != null) {
                            observableInt2 = mVar.T1;
                        } else {
                            observableInt2 = null;
                        }
                        R(16, observableInt2);
                        if (observableInt2 != null) {
                            i18 = observableInt2.b;
                        } else {
                            i18 = 0;
                        }
                        if (i18 == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (j13 != 0) {
                            if (z3) {
                                j12 |= 2097152;
                            } else {
                                j12 |= FileUtils.ONE_MB;
                            }
                        }
                        z = z3;
                        j3 = j12;
                    } else {
                        j3 = j12;
                        z = false;
                    }
                    i9 = i16;
                    drawable = drawable1111114;
                } else {
                    j12 = j11;
                }
                j13 = j12 & 196626;
                Drawable drawable1111115 = drawable3;
                if (j13 != 0) {
                    if (mVar != null) {
                        observableInt2 = mVar.T1;
                    } else {
                        observableInt2 = null;
                    }
                    R(16, observableInt2);
                    if (observableInt2 != null) {
                        i18 = observableInt2.b;
                    } else {
                        i18 = 0;
                    }
                    if (i18 == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (j13 != 0) {
                        if (z3) {
                            j12 |= 2097152;
                        } else {
                            j12 |= FileUtils.ONE_MB;
                        }
                    }
                    z = z3;
                    j3 = j12;
                } else {
                    j3 = j12;
                    z = false;
                }
                i9 = i16;
                drawable = drawable1111115;
            } else {
                i6 = i17;
            }
            if ((j2 & j6) != 0) {
                if (mVar != null) {
                    observableField3 = mVar.x2;
                } else {
                    observableField3 = null;
                }
                R(13, observableField3);
                if (observableField3 != null) {
                    num = (Integer) observableField3.e();
                } else {
                    num = null;
                }
                iF = z.F(num);
            } else {
                iF = 0;
            }
            j10 = j2 & j5;
            i4 = iF;
            if (j10 != 0) {
                if (mVar != null) {
                    observableField2 = mVar.v3;
                } else {
                    observableField2 = null;
                }
                R(14, observableField2);
                if (observableField2 != null) {
                    bool2 = (Boolean) observableField2.e();
                } else {
                    bool2 = null;
                }
                zG = z.G(bool2);
                if (j10 != 0) {
                    if (zG) {
                        j14 = 524288;
                    } else {
                        j14 = 262144;
                    }
                    j2 |= j14;
                }
                if (zG) {
                    i19 = 0;
                } else {
                    i19 = 8;
                }
                long j11116 = j2;
                bool = bool2;
                i2 = i19;
                j11 = j11116;
            } else {
                j11 = j2;
                bool = null;
                i2 = 0;
            }
            if ((j11 & j4) != 0) {
                j12 = j11;
                if (mVar != null) {
                    observableField = mVar.e1;
                } else {
                    observableField = null;
                }
                R(15, observableField);
                if (observableField != null) {
                }
                j13 = j12 & 196626;
                Drawable drawable1111116 = drawable3;
                if (j13 != 0) {
                    if (mVar != null) {
                        observableInt2 = mVar.T1;
                    } else {
                        observableInt2 = null;
                    }
                    R(16, observableInt2);
                    if (observableInt2 != null) {
                        i18 = observableInt2.b;
                    } else {
                        i18 = 0;
                    }
                    if (i18 == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (j13 != 0) {
                        if (z3) {
                            j12 |= 2097152;
                        } else {
                            j12 |= FileUtils.ONE_MB;
                        }
                    }
                    z = z3;
                    j3 = j12;
                } else {
                    j3 = j12;
                    z = false;
                }
                i9 = i16;
                drawable = drawable1111116;
            } else {
                j12 = j11;
            }
            j13 = j12 & 196626;
            Drawable drawable1111117 = drawable3;
            if (j13 != 0) {
                if (mVar != null) {
                    observableInt2 = mVar.T1;
                } else {
                    observableInt2 = null;
                }
                R(16, observableInt2);
                if (observableInt2 != null) {
                    i18 = observableInt2.b;
                } else {
                    i18 = 0;
                }
                if (i18 == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (j13 != 0) {
                    if (z3) {
                        j12 |= 2097152;
                    } else {
                        j12 |= FileUtils.ONE_MB;
                    }
                }
                z = z3;
                j3 = j12;
            } else {
                j3 = j12;
                z = false;
            }
            i9 = i16;
            drawable = drawable1111117;
        } else {
            j3 = j2;
            j4 = 163856;
            j5 = 147472;
            j6 = 139280;
            j7 = 135184;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            bool = null;
            bVar = null;
            bVar2 = null;
            i5 = 0;
            fVar = null;
            str = null;
            drawable = null;
            i6 = 0;
            i7 = 0;
            str2 = null;
            fVar2 = null;
            observableInt = null;
            z = false;
            i8 = 0;
            i9 = 0;
            i10 = 0;
            i11 = 0;
        }
        if ((j3 & 2097152) != 0) {
            i12 = i3;
            ObservableInt observableInt10 = mVar != null ? mVar.p1 : observableInt;
            drawable2 = drawable;
            R(1, observableInt10);
            i13 = observableInt10 != null ? observableInt10.b : i8;
            z2 = i13 == 0;
            j8 = j3 & 196626;
            if (j8 == 0) {
                i14 = 0;
            } else {
                if (!z) {
                    z2 = false;
                }
                if (j8 != 0) {
                    if (z2) {
                        j9 = 8388608;
                    } else {
                        j9 = 4194304;
                    }
                    j3 |= j9;
                }
                if (z2) {
                    i14 = 0;
                } else {
                    i14 = 8;
                }
            }
            if ((j3 & 131600) != 0) {
                this.w.Z(bVar2);
            }
            if ((j3 & j5) != 0) {
                kotlin.jvm.internal.m.e(this.x, bool);
                kotlin.jvm.internal.m.d(this.y, i2);
            }
            if ((j3 & 133136) != 0) {
                kotlin.jvm.internal.m.j0(this.H.f10142e, i6);
            }
            if ((j3 & 131216) != 0 && z.p >= 21) {
                float f2 = i5;
                this.H.f10142e.setElevation(f2);
                this.D.setElevation(f2);
            }
            if ((j3 & 196626) != 0) {
                kotlin.jvm.internal.m.d(this.H.f10142e, i14);
            }
            if ((j3 & 131088) != 0) {
                this.H.Z(mVar);
                com.facebook.appevents.c.o0(this.z, bVar);
                com.facebook.appevents.c.o0(this.C, fVar2);
                com.facebook.appevents.c.o0(this.D, fVar);
            }
            if ((j3 & j6) != 0) {
                kotlin.jvm.internal.m.d(this.z, i4);
            }
            if ((j3 & 131089) != 0) {
                com.bumptech.glide.d.y0(this.A, str);
            }
            if ((j3 & 131344) != 0) {
                com.bumptech.glide.d.y0(this.B, str2);
            }
            if ((j3 & 131092) != 0) {
                kotlin.jvm.internal.m.d(this.C, i7);
            }
            if ((j3 & j4) != 0) {
                this.C.setImageDrawable(drawable2);
            }
            if ((j3 & 131072) != 0) {
                kotlin.jvm.internal.m.d(this.D, 8);
            }
            if ((j3 & 131152) != 0) {
                v.F(this.D, i12);
            }
            if ((j3 & 132112) != 0) {
                constraintLayout2 = this.D;
                try {
                    constraintLayout2.setBackgroundColor(constraintLayout2.getContext().getColor(i11));
                } catch (Exception unused) {
                    constraintLayout2.setBackgroundColor(0);
                }
            }
            if ((j3 & 131090) != 0) {
                constraintLayout = this.D;
                constraintLayout.getClass();
                constraintLayout.animate().cancel();
                if (i13 != 0) {
                    i15 = i13;
                    if (i15 != 4 || i15 == 8) {
                        constraintLayout.animate().translationY(-constraintLayout.getHeight()).setDuration(200L).setInterpolator(new AccelerateInterpolator()).setListener(new in.swiggy.android.accounts.a(constraintLayout, i15, 0)).start();
                    }
                } else {
                    int i20 = i13;
                    constraintLayout.setVisibility(i20);
                    constraintLayout.setTranslationY(-constraintLayout.getHeight());
                    h.g(constraintLayout.animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(200L)).setListener(new in.swiggy.android.accounts.a(constraintLayout, i20, 1)).start();
                }
            }
            if ((j3 & j7) != 0) {
                SwiggyTextView swiggyTextView = this.E;
                swiggyTextView.getClass();
                swiggyTextView.setTextColor(swiggyTextView.getContext().getColor(i10));
            }
            if ((j3 & 131120) != 0) {
                kotlin.jvm.internal.m.d(this.F, i9);
            }
            this.w.h();
            this.H.h();
        }
        i12 = i3;
        drawable2 = drawable;
        i13 = i8;
        j8 = j3 & 196626;
        if (j8 == 0) {
            i14 = 0;
        } else {
            if (!z) {
                z2 = false;
            }
            if (j8 != 0) {
                if (z2) {
                    j9 = 8388608;
                } else {
                    j9 = 4194304;
                }
                j3 |= j9;
            }
            if (z2) {
                i14 = 0;
            } else {
                i14 = 8;
            }
        }
        if ((j3 & 131600) != 0) {
            this.w.Z(bVar2);
        }
        if ((j3 & j5) != 0) {
            kotlin.jvm.internal.m.e(this.x, bool);
            kotlin.jvm.internal.m.d(this.y, i2);
        }
        if ((j3 & 133136) != 0) {
            kotlin.jvm.internal.m.j0(this.H.f10142e, i6);
        }
        if ((j3 & 131216) != 0) {
            float f3 = i5;
            this.H.f10142e.setElevation(f3);
            this.D.setElevation(f3);
        }
        if ((j3 & 196626) != 0) {
            kotlin.jvm.internal.m.d(this.H.f10142e, i14);
        }
        if ((j3 & 131088) != 0) {
            this.H.Z(mVar);
            com.facebook.appevents.c.o0(this.z, bVar);
            com.facebook.appevents.c.o0(this.C, fVar2);
            com.facebook.appevents.c.o0(this.D, fVar);
        }
        if ((j3 & j6) != 0) {
            kotlin.jvm.internal.m.d(this.z, i4);
        }
        if ((j3 & 131089) != 0) {
            com.bumptech.glide.d.y0(this.A, str);
        }
        if ((j3 & 131344) != 0) {
            com.bumptech.glide.d.y0(this.B, str2);
        }
        if ((j3 & 131092) != 0) {
            kotlin.jvm.internal.m.d(this.C, i7);
        }
        if ((j3 & j4) != 0) {
            this.C.setImageDrawable(drawable2);
        }
        if ((j3 & 131072) != 0) {
            kotlin.jvm.internal.m.d(this.D, 8);
        }
        if ((j3 & 131152) != 0) {
            v.F(this.D, i12);
        }
        if ((j3 & 132112) != 0) {
            constraintLayout2 = this.D;
            constraintLayout2.setBackgroundColor(constraintLayout2.getContext().getColor(i11));
        }
        if ((j3 & 131090) != 0) {
            constraintLayout = this.D;
            constraintLayout.getClass();
            constraintLayout.animate().cancel();
            if (i13 != 0) {
                i15 = i13;
                if (i15 != 4) {
                    constraintLayout.animate().translationY(-constraintLayout.getHeight()).setDuration(200L).setInterpolator(new AccelerateInterpolator()).setListener(new in.swiggy.android.accounts.a(constraintLayout, i15, 0)).start();
                } else {
                    constraintLayout.animate().translationY(-constraintLayout.getHeight()).setDuration(200L).setInterpolator(new AccelerateInterpolator()).setListener(new in.swiggy.android.accounts.a(constraintLayout, i15, 0)).start();
                }
            } else {
                int i21 = i13;
                constraintLayout.setVisibility(i21);
                constraintLayout.setTranslationY(-constraintLayout.getHeight());
                h.g(constraintLayout.animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(200L)).setListener(new in.swiggy.android.accounts.a(constraintLayout, i21, 1)).start();
            }
        }
        if ((j3 & j7) != 0) {
            SwiggyTextView swiggyTextView2 = this.E;
            swiggyTextView2.getClass();
            swiggyTextView2.setTextColor(swiggyTextView2.getContext().getColor(i10));
        }
        if ((j3 & 131120) != 0) {
            kotlin.jvm.internal.m.d(this.F, i9);
        }
        this.w.h();
        this.H.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.I != 0) {
                    return true;
                }
                return this.w.p() || this.H.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.I = 131072L;
        }
        this.w.t();
        this.H.t();
        C();
    }
}
