package in.swiggy.android.dish.databinding;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.dash.databinding.h1;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.tejas.commons.oldapi.models.menu.AddonGroup;
import java.util.HashMap;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class u0 extends androidx.databinding.z {
    public static final SparseIntArray G;
    public final DlsTextView A;
    public in.swiggy.android.dish.customisation.viewmodels.d B;
    public final LinearLayout C;
    public h1 D;
    public h1 E;
    public long F;
    public final SwiggyCommonRecyclerView w;
    public final DlsTextView x;
    public final DlsTextView y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dish.g.addons_title, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(androidx.databinding.g gVar, View view) {
        super(12, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 8, null, G);
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[6];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[4];
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[5];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[2];
        this.w = swiggyCommonRecyclerView;
        this.x = dlsTextView;
        this.y = dlsTextView2;
        this.z = dlsTextView3;
        this.A = dlsTextView4;
        this.F = -1L;
        swiggyCommonRecyclerView.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArrX[1];
        this.C = linearLayout2;
        linearLayout2.setTag(null);
        linearLayout.setTag(null);
        dlsTextView3.setTag(null);
        dlsTextView4.setTag(null);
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
                    this.F |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 == 0) {
                    synchronized (this) {
                        this.F |= 2;
                        break;
                    }
                    return true;
                }
                if (i3 == 68) {
                    synchronized (this) {
                        this.F |= 4096;
                        break;
                    }
                    return true;
                }
                if (i3 != 122) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 8192;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 2048;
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
        in.swiggy.android.dish.customisation.viewmodels.d dVar = (in.swiggy.android.dish.customisation.viewmodels.d) obj;
        R(1, dVar);
        this.B = dVar;
        synchronized (this) {
            this.F |= 2;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x018f  */
    /* JADX WARN: Code duplicated, block: B:102:0x0192 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x0194  */
    /* JADX WARN: Code duplicated, block: B:105:0x019a  */
    /* JADX WARN: Code duplicated, block: B:108:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:110:0x01af  */
    /* JADX WARN: Code duplicated, block: B:113:0x01b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:115:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:118:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:119:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:121:0x01ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:123:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:124:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:127:0x01d9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x01db  */
    /* JADX WARN: Code duplicated, block: B:130:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:133:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:134:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:136:0x01ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:139:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:140:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:142:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:143:0x0200  */
    /* JADX WARN: Code duplicated, block: B:145:0x0208  */
    /* JADX WARN: Code duplicated, block: B:148:0x0211 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:149:0x0213  */
    /* JADX WARN: Code duplicated, block: B:151:0x0218  */
    /* JADX WARN: Code duplicated, block: B:154:0x0220  */
    /* JADX WARN: Code duplicated, block: B:155:0x0223  */
    /* JADX WARN: Code duplicated, block: B:159:0x022c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:160:0x022e  */
    /* JADX WARN: Code duplicated, block: B:162:0x0235  */
    /* JADX WARN: Code duplicated, block: B:165:0x023c  */
    /* JADX WARN: Code duplicated, block: B:166:0x023f  */
    /* JADX WARN: Code duplicated, block: B:168:0x0242 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:169:0x0244  */
    /* JADX WARN: Code duplicated, block: B:16:0x004c  */
    /* JADX WARN: Code duplicated, block: B:171:0x024a  */
    /* JADX WARN: Code duplicated, block: B:173:0x0250  */
    /* JADX WARN: Code duplicated, block: B:176:0x0255  */
    /* JADX WARN: Code duplicated, block: B:179:0x025f  */
    /* JADX WARN: Code duplicated, block: B:181:0x0263  */
    /* JADX WARN: Code duplicated, block: B:182:0x0266  */
    /* JADX WARN: Code duplicated, block: B:185:0x026e  */
    /* JADX WARN: Code duplicated, block: B:186:0x0275  */
    /* JADX WARN: Code duplicated, block: B:190:0x027e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:191:0x0280  */
    /* JADX WARN: Code duplicated, block: B:193:0x0285  */
    /* JADX WARN: Code duplicated, block: B:195:0x028d  */
    /* JADX WARN: Code duplicated, block: B:198:0x0296 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:199:0x0298  */
    /* JADX WARN: Code duplicated, block: B:201:0x029d  */
    /* JADX WARN: Code duplicated, block: B:204:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:206:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:229:0x0352 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:230:0x0354  */
    /* JADX WARN: Code duplicated, block: B:231:0x035b  */
    /* JADX WARN: Code duplicated, block: B:233:0x035e  */
    /* JADX WARN: Code duplicated, block: B:235:0x0362  */
    /* JADX WARN: Code duplicated, block: B:237:0x036e  */
    /* JADX WARN: Code duplicated, block: B:240:0x0375 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:241:0x0377  */
    /* JADX WARN: Code duplicated, block: B:242:0x0379  */
    /* JADX WARN: Code duplicated, block: B:245:0x0380  */
    /* JADX WARN: Code duplicated, block: B:248:0x0395  */
    /* JADX WARN: Code duplicated, block: B:251:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:253:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:256:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:259:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:262:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:265:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:268:0x0408  */
    /* JADX WARN: Code duplicated, block: B:270:0x040f  */
    /* JADX WARN: Code duplicated, block: B:274:0x0427  */
    /* JADX WARN: Code duplicated, block: B:276:0x042c  */
    /* JADX WARN: Code duplicated, block: B:277:0x0434  */
    /* JADX WARN: Code duplicated, block: B:284:0x0448  */
    /* JADX WARN: Code duplicated, block: B:287:0x0453  */
    /* JADX WARN: Code duplicated, block: B:290:0x0460  */
    /* JADX WARN: Code duplicated, block: B:293:0x046d  */
    /* JADX WARN: Code duplicated, block: B:300:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x017a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0181 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x0183  */
    /* JADX WARN: Code duplicated, block: B:96:0x0186  */
    /* JADX WARN: Code duplicated, block: B:99:0x018c  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        float f2;
        float dimension;
        String str;
        boolean z;
        String str2;
        String str3;
        androidx.databinding.q qVar;
        int i2;
        String str4;
        boolean z2;
        String strD;
        in.swiggy.android.dish.customisation.viewmodels.b bVar;
        String str5;
        boolean z3;
        int i3;
        String str6;
        h1 h1Var;
        h1 h1Var2;
        long j8;
        int i4;
        DlsTextView dlsTextView;
        in.swiggy.android.dish.customisation.viewmodels.a aVar;
        String str7;
        float dimension2;
        long j9;
        long j10;
        long j11;
        int i5;
        long j12;
        long j13;
        int i6;
        long j14;
        androidx.databinding.q qVar2;
        androidx.databinding.q qVar3;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableBoolean observableBoolean;
        boolean z4;
        long j15;
        ObservableBoolean observableBoolean2;
        ObservableBoolean observableBoolean3;
        long j16;
        boolean z5;
        long j17;
        int i7;
        long j18;
        ObservableBoolean observableBoolean4;
        ObservableBoolean observableBoolean5;
        boolean z6;
        int i8;
        long j19;
        Boolean bool;
        synchronized (this) {
            j2 = this.F;
            this.F = 0L;
        }
        in.swiggy.android.dish.customisation.viewmodels.d dVar = this.B;
        long j20 = 32767 & j2;
        float dimension3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j20 != 0) {
            if ((j2 & 16387) == 0) {
                str7 = null;
            } else {
                ObservableField observableField3 = dVar != null ? dVar.C : null;
                R(0, observableField3);
                if (observableField3 != null) {
                    str7 = (String) observableField3.e();
                } else {
                    str7 = null;
                }
            }
            if ((j2 & 24578) != 0) {
                if (dVar != null) {
                    AddonGroup addonGroup = dVar.r;
                    j3 = 17410;
                    in.swiggy.android.mvvm.services.k kVar = dVar.G;
                    strD = "";
                    j4 = 16898;
                    int i9 = dVar.x;
                    if (i9 > 1) {
                        int i10 = addonGroup.mMinAddons;
                        j5 = 16642;
                        int i11 = addonGroup.mMaxAddons;
                        if (i10 > 0) {
                            if (i10 != i11) {
                                strD = kVar.d(in.swiggy.android.dish.j.select_atleast, Integer.valueOf(i10));
                            } else if (i9 > i11) {
                                strD = kVar.d(in.swiggy.android.dish.j.select_any, Integer.valueOf(i10));
                            }
                        } else if (i11 > 0) {
                            strD = kVar.d(in.swiggy.android.dish.j.select_upto, Integer.valueOf(Math.min(i11, i9)));
                        } else {
                            strD = kVar.d(in.swiggy.android.dish.j.select_upto, Integer.valueOf(i9));
                        }
                    } else {
                        j5 = 16642;
                    }
                    dVar.w = androidx.camera.camera2.internal.l.v(new StringBuilder(), addonGroup.mName, strD);
                } else {
                    j3 = 17410;
                    j4 = 16898;
                    j5 = 16642;
                    strD = null;
                }
                z2 = !(strD != null ? strD.isEmpty() : false);
            } else {
                j3 = 17410;
                j4 = 16898;
                j5 = 16642;
                z2 = false;
                strD = null;
            }
            long j21 = j2 & 16390;
            if (j21 != 0) {
                ObservableBoolean observableBoolean6 = dVar != null ? dVar.f43410k : null;
                R(2, observableBoolean6);
                boolean z7 = observableBoolean6 != null ? observableBoolean6.b : false;
                if (j21 != 0) {
                    j2 |= z7 ? FileUtils.ONE_MB : 524288L;
                }
                dimension = this.w.getResources().getDimension(z7 ? in.swiggy.android.commonsui.ui.g.dimen_2dp : in.swiggy.android.commonsui.ui.g.dimen_7dp);
            } else {
                dimension = 0.0f;
            }
            long j22 = j2 & 16386;
            if (j22 != 0) {
                if (dVar != null) {
                    bool = dVar.v;
                    bVar = new in.swiggy.android.dish.customisation.viewmodels.b(dVar, 0);
                    str5 = dVar.r.mName;
                } else {
                    bool = null;
                    bVar = null;
                    str5 = null;
                }
                boolean zG = androidx.databinding.z.G(bool);
                if (j22 != 0) {
                    j2 |= zG ? 65536L : 32768L;
                }
                dimension2 = this.w.getResources().getDimension(zG ? in.swiggy.android.commonsui.ui.g.dimen_28dp : in.swiggy.android.dls.h.spacing_xx_small);
            } else {
                dimension2 = 0.0f;
                bVar = null;
                str5 = null;
            }
            if ((j2 & 16394) != 0) {
                ObservableField observableField4 = dVar != null ? dVar.q : null;
                j6 = 16514;
                R(3, observableField4);
                str6 = observableField4 != null ? (String) observableField4.e() : null;
                if ((j2 & 20482) != 0 || dVar == null) {
                    str = null;
                } else {
                    str = dVar.w;
                }
                j9 = j2 & 16402;
                if (j9 != 0) {
                    if (dVar != null) {
                        observableBoolean5 = dVar.f43411l;
                    } else {
                        observableBoolean5 = null;
                    }
                    R(4, observableBoolean5);
                    if (observableBoolean5 != null) {
                        z6 = observableBoolean5.b;
                    } else {
                        z6 = false;
                    }
                    if (j9 != 0) {
                        if (z6) {
                            j19 = 67108864;
                        } else {
                            j19 = 33554432;
                        }
                        j2 |= j19;
                    }
                    Resources resources = this.w.getResources();
                    if (z6) {
                        i8 = in.swiggy.android.commonsui.ui.g.dimen_2dp;
                    } else {
                        i8 = in.swiggy.android.commonsui.ui.g.dimen_7dp;
                    }
                    dimension3 = resources.getDimension(i8);
                }
                j10 = j2 & 16418;
                if (j10 != 0) {
                    if (dVar != null) {
                        observableBoolean4 = dVar.o;
                    } else {
                        observableBoolean4 = null;
                    }
                    R(5, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z3 = observableBoolean4.b;
                    } else {
                        z3 = false;
                    }
                    if (j10 != 0) {
                        if (z3) {
                            j2 |= 262144;
                        } else {
                            j2 |= 131072;
                        }
                    }
                } else {
                    z3 = false;
                }
                j11 = j2 & 16450;
                if (j11 != 0) {
                    if (dVar != null) {
                        observableBoolean3 = dVar.z;
                    } else {
                        observableBoolean3 = null;
                    }
                    j16 = j2;
                    R(6, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z5 = observableBoolean3.b;
                    } else {
                        z5 = false;
                    }
                    if (j11 != 0) {
                        if (z5) {
                            j18 = 16777216;
                        } else {
                            j18 = 8388608;
                        }
                        j17 = j16 | j18;
                    } else {
                        j17 = j16;
                    }
                    if (z5) {
                        i7 = 0;
                    } else {
                        i7 = 8;
                    }
                    i5 = i7;
                    j2 = j17;
                } else {
                    i5 = 0;
                }
                if ((j2 & j6) != 0) {
                    if (dVar != null) {
                        observableBoolean2 = dVar.A;
                    } else {
                        observableBoolean2 = null;
                    }
                    j12 = j2;
                    R(7, observableBoolean2);
                    boolean z8 = observableBoolean2 != null ? observableBoolean2.b : false;
                    j13 = j12 & j5;
                    if (j13 != 0) {
                        if (dVar != null) {
                            observableBoolean = dVar.f43412m;
                        } else {
                            observableBoolean = null;
                        }
                        R(8, observableBoolean);
                        if (observableBoolean != null) {
                            z4 = observableBoolean.b;
                        } else {
                            z4 = false;
                        }
                        if (j13 != 0) {
                            if (z4) {
                                j15 = 4194304;
                            } else {
                                j15 = 2097152;
                            }
                            j12 |= j15;
                        }
                        i6 = z4 ? 0 : 8;
                    } else {
                        i6 = 0;
                    }
                    j14 = j12;
                    if ((j14 & j4) != 0) {
                        j7 = j14;
                        if (dVar != null) {
                            observableField2 = dVar.p;
                        } else {
                            observableField2 = null;
                        }
                        R(9, observableField2);
                        str2 = observableField2 != null ? (String) observableField2.e() : null;
                        if ((j7 & j3) != 0) {
                            if (dVar != null) {
                                qVar2 = dVar.s;
                            } else {
                                qVar2 = null;
                            }
                            T(10, qVar2);
                        } else {
                            qVar2 = null;
                        }
                        if ((j7 & 18434) != 0) {
                            if (dVar != null) {
                                observableField = dVar.n;
                            } else {
                                observableField = null;
                            }
                            qVar3 = qVar2;
                            R(11, observableField);
                            if (observableField != null) {
                                String str8 = str7;
                                str3 = (String) observableField.e();
                                str4 = str8;
                                f2 = dimension2;
                            }
                            i2 = i5;
                            z = z8;
                            i3 = i6;
                            qVar = qVar3;
                        } else {
                            qVar3 = qVar2;
                        }
                        f2 = dimension2;
                        str4 = str7;
                        str3 = null;
                        i2 = i5;
                        z = z8;
                        i3 = i6;
                        qVar = qVar3;
                    } else {
                        j7 = j14;
                    }
                    if ((j7 & j3) != 0) {
                        if (dVar != null) {
                            qVar2 = dVar.s;
                        } else {
                            qVar2 = null;
                        }
                        T(10, qVar2);
                    } else {
                        qVar2 = null;
                    }
                    if ((j7 & 18434) != 0) {
                        if (dVar != null) {
                            observableField = dVar.n;
                        } else {
                            observableField = null;
                        }
                        qVar3 = qVar2;
                        R(11, observableField);
                        if (observableField != null) {
                            String str9 = str7;
                            str3 = (String) observableField.e();
                            str4 = str9;
                            f2 = dimension2;
                        }
                        i2 = i5;
                        z = z8;
                        i3 = i6;
                        qVar = qVar3;
                    } else {
                        qVar3 = qVar2;
                    }
                    f2 = dimension2;
                    str4 = str7;
                    str3 = null;
                    i2 = i5;
                    z = z8;
                    i3 = i6;
                    qVar = qVar3;
                } else {
                    j12 = j2;
                }
                j13 = j12 & j5;
                if (j13 != 0) {
                    if (dVar != null) {
                        observableBoolean = dVar.f43412m;
                    } else {
                        observableBoolean = null;
                    }
                    R(8, observableBoolean);
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                    } else {
                        z4 = false;
                    }
                    if (j13 != 0) {
                        if (z4) {
                            j15 = 4194304;
                        } else {
                            j15 = 2097152;
                        }
                        j12 |= j15;
                    }
                    i6 = z4 ? 0 : 8;
                } else {
                    i6 = 0;
                }
                j14 = j12;
                if ((j14 & j4) != 0) {
                    j7 = j14;
                    if (dVar != null) {
                        observableField2 = dVar.p;
                    } else {
                        observableField2 = null;
                    }
                    R(9, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j7 & j3) != 0) {
                        if (dVar != null) {
                            qVar2 = dVar.s;
                        } else {
                            qVar2 = null;
                        }
                        T(10, qVar2);
                    } else {
                        qVar2 = null;
                    }
                    if ((j7 & 18434) != 0) {
                        if (dVar != null) {
                            observableField = dVar.n;
                        } else {
                            observableField = null;
                        }
                        qVar3 = qVar2;
                        R(11, observableField);
                        if (observableField != null) {
                            String str10 = str7;
                            str3 = (String) observableField.e();
                            str4 = str10;
                            f2 = dimension2;
                        }
                        i2 = i5;
                        z = z8;
                        i3 = i6;
                        qVar = qVar3;
                    } else {
                        qVar3 = qVar2;
                    }
                    f2 = dimension2;
                    str4 = str7;
                    str3 = null;
                    i2 = i5;
                    z = z8;
                    i3 = i6;
                    qVar = qVar3;
                } else {
                    j7 = j14;
                }
                if ((j7 & j3) != 0) {
                    if (dVar != null) {
                        qVar2 = dVar.s;
                    } else {
                        qVar2 = null;
                    }
                    T(10, qVar2);
                } else {
                    qVar2 = null;
                }
                if ((j7 & 18434) != 0) {
                    if (dVar != null) {
                        observableField = dVar.n;
                    } else {
                        observableField = null;
                    }
                    qVar3 = qVar2;
                    R(11, observableField);
                    if (observableField != null) {
                        String str11 = str7;
                        str3 = (String) observableField.e();
                        str4 = str11;
                        f2 = dimension2;
                    }
                    i2 = i5;
                    z = z8;
                    i3 = i6;
                    qVar = qVar3;
                } else {
                    qVar3 = qVar2;
                }
                f2 = dimension2;
                str4 = str7;
                str3 = null;
                i2 = i5;
                z = z8;
                i3 = i6;
                qVar = qVar3;
            } else {
                j6 = 16514;
            }
            if ((j2 & 20482) != 0) {
                str = null;
            } else {
                str = null;
            }
            j9 = j2 & 16402;
            if (j9 != 0) {
                if (dVar != null) {
                    observableBoolean5 = dVar.f43411l;
                } else {
                    observableBoolean5 = null;
                }
                R(4, observableBoolean5);
                if (observableBoolean5 != null) {
                    z6 = observableBoolean5.b;
                } else {
                    z6 = false;
                }
                if (j9 != 0) {
                    if (z6) {
                        j19 = 67108864;
                    } else {
                        j19 = 33554432;
                    }
                    j2 |= j19;
                }
                Resources resources2 = this.w.getResources();
                if (z6) {
                    i8 = in.swiggy.android.commonsui.ui.g.dimen_2dp;
                } else {
                    i8 = in.swiggy.android.commonsui.ui.g.dimen_7dp;
                }
                dimension3 = resources2.getDimension(i8);
            }
            j10 = j2 & 16418;
            if (j10 != 0) {
                if (dVar != null) {
                    observableBoolean4 = dVar.o;
                } else {
                    observableBoolean4 = null;
                }
                R(5, observableBoolean4);
                if (observableBoolean4 != null) {
                    z3 = observableBoolean4.b;
                } else {
                    z3 = false;
                }
                if (j10 != 0) {
                    if (z3) {
                        j2 |= 262144;
                    } else {
                        j2 |= 131072;
                    }
                }
            } else {
                z3 = false;
            }
            j11 = j2 & 16450;
            if (j11 != 0) {
                if (dVar != null) {
                    observableBoolean3 = dVar.z;
                } else {
                    observableBoolean3 = null;
                }
                j16 = j2;
                R(6, observableBoolean3);
                if (observableBoolean3 != null) {
                    z5 = observableBoolean3.b;
                } else {
                    z5 = false;
                }
                if (j11 != 0) {
                    if (z5) {
                        j18 = 16777216;
                    } else {
                        j18 = 8388608;
                    }
                    j17 = j16 | j18;
                } else {
                    j17 = j16;
                }
                if (z5) {
                    i7 = 0;
                } else {
                    i7 = 8;
                }
                i5 = i7;
                j2 = j17;
            } else {
                i5 = 0;
            }
            if ((j2 & j6) != 0) {
                if (dVar != null) {
                    observableBoolean2 = dVar.A;
                } else {
                    observableBoolean2 = null;
                }
                j12 = j2;
                R(7, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                j13 = j12 & j5;
                if (j13 != 0) {
                    if (dVar != null) {
                        observableBoolean = dVar.f43412m;
                    } else {
                        observableBoolean = null;
                    }
                    R(8, observableBoolean);
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                    } else {
                        z4 = false;
                    }
                    if (j13 != 0) {
                        if (z4) {
                            j15 = 4194304;
                        } else {
                            j15 = 2097152;
                        }
                        j12 |= j15;
                    }
                    i6 = z4 ? 0 : 8;
                } else {
                    i6 = 0;
                }
                j14 = j12;
                if ((j14 & j4) != 0) {
                    j7 = j14;
                    if (dVar != null) {
                        observableField2 = dVar.p;
                    } else {
                        observableField2 = null;
                    }
                    R(9, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j7 & j3) != 0) {
                        if (dVar != null) {
                            qVar2 = dVar.s;
                        } else {
                            qVar2 = null;
                        }
                        T(10, qVar2);
                    } else {
                        qVar2 = null;
                    }
                    if ((j7 & 18434) != 0) {
                        if (dVar != null) {
                            observableField = dVar.n;
                        } else {
                            observableField = null;
                        }
                        qVar3 = qVar2;
                        R(11, observableField);
                        if (observableField != null) {
                            String str12 = str7;
                            str3 = (String) observableField.e();
                            str4 = str12;
                            f2 = dimension2;
                        }
                        i2 = i5;
                        z = z8;
                        i3 = i6;
                        qVar = qVar3;
                    } else {
                        qVar3 = qVar2;
                    }
                    f2 = dimension2;
                    str4 = str7;
                    str3 = null;
                    i2 = i5;
                    z = z8;
                    i3 = i6;
                    qVar = qVar3;
                } else {
                    j7 = j14;
                }
                if ((j7 & j3) != 0) {
                    if (dVar != null) {
                        qVar2 = dVar.s;
                    } else {
                        qVar2 = null;
                    }
                    T(10, qVar2);
                } else {
                    qVar2 = null;
                }
                if ((j7 & 18434) != 0) {
                    if (dVar != null) {
                        observableField = dVar.n;
                    } else {
                        observableField = null;
                    }
                    qVar3 = qVar2;
                    R(11, observableField);
                    if (observableField != null) {
                        String str13 = str7;
                        str3 = (String) observableField.e();
                        str4 = str13;
                        f2 = dimension2;
                    }
                    i2 = i5;
                    z = z8;
                    i3 = i6;
                    qVar = qVar3;
                } else {
                    qVar3 = qVar2;
                }
                f2 = dimension2;
                str4 = str7;
                str3 = null;
                i2 = i5;
                z = z8;
                i3 = i6;
                qVar = qVar3;
            } else {
                j12 = j2;
            }
            j13 = j12 & j5;
            if (j13 != 0) {
                if (dVar != null) {
                    observableBoolean = dVar.f43412m;
                } else {
                    observableBoolean = null;
                }
                R(8, observableBoolean);
                if (observableBoolean != null) {
                    z4 = observableBoolean.b;
                } else {
                    z4 = false;
                }
                if (j13 != 0) {
                    if (z4) {
                        j15 = 4194304;
                    } else {
                        j15 = 2097152;
                    }
                    j12 |= j15;
                }
                i6 = z4 ? 0 : 8;
            } else {
                i6 = 0;
            }
            j14 = j12;
            if ((j14 & j4) != 0) {
                j7 = j14;
                if (dVar != null) {
                    observableField2 = dVar.p;
                } else {
                    observableField2 = null;
                }
                R(9, observableField2);
                if (observableField2 != null) {
                }
                if ((j7 & j3) != 0) {
                    if (dVar != null) {
                        qVar2 = dVar.s;
                    } else {
                        qVar2 = null;
                    }
                    T(10, qVar2);
                } else {
                    qVar2 = null;
                }
                if ((j7 & 18434) != 0) {
                    if (dVar != null) {
                        observableField = dVar.n;
                    } else {
                        observableField = null;
                    }
                    qVar3 = qVar2;
                    R(11, observableField);
                    if (observableField != null) {
                        String str14 = str7;
                        str3 = (String) observableField.e();
                        str4 = str14;
                        f2 = dimension2;
                    }
                    i2 = i5;
                    z = z8;
                    i3 = i6;
                    qVar = qVar3;
                } else {
                    qVar3 = qVar2;
                }
                f2 = dimension2;
                str4 = str7;
                str3 = null;
                i2 = i5;
                z = z8;
                i3 = i6;
                qVar = qVar3;
            } else {
                j7 = j14;
            }
            if ((j7 & j3) != 0) {
                if (dVar != null) {
                    qVar2 = dVar.s;
                } else {
                    qVar2 = null;
                }
                T(10, qVar2);
            } else {
                qVar2 = null;
            }
            if ((j7 & 18434) != 0) {
                if (dVar != null) {
                    observableField = dVar.n;
                } else {
                    observableField = null;
                }
                qVar3 = qVar2;
                R(11, observableField);
                if (observableField != null) {
                    String str15 = str7;
                    str3 = (String) observableField.e();
                    str4 = str15;
                    f2 = dimension2;
                }
                i2 = i5;
                z = z8;
                i3 = i6;
                qVar = qVar3;
            } else {
                qVar3 = qVar2;
            }
            f2 = dimension2;
            str4 = str7;
            str3 = null;
            i2 = i5;
            z = z8;
            i3 = i6;
            qVar = qVar3;
        } else {
            j3 = 17410;
            j4 = 16898;
            j5 = 16642;
            j6 = 16514;
            j7 = j2;
            dimension3 = 0.0f;
            f2 = 0.0f;
            dimension = 0.0f;
            str = null;
            z = false;
            str2 = null;
            str3 = null;
            qVar = null;
            i2 = 0;
            str4 = null;
            z2 = false;
            strD = null;
            bVar = null;
            str5 = null;
            z3 = false;
            i3 = 0;
            str6 = null;
        }
        long j23 = j7 & 16384;
        HashMap map = j23 != 0 ? (HashMap) in.swiggy.android.dish.viewprovider.a.b.getF87262a() : null;
        if ((j7 & 262144) != 0) {
            in.swiggy.android.dish.customisation.viewmodels.a aVar2 = dVar != null ? new in.swiggy.android.dish.customisation.viewmodels.a(dVar, 0) : null;
            if (aVar2 != null) {
                h1Var = this.E;
                if (h1Var == null) {
                    h1Var = new h1(26);
                    this.E = h1Var;
                }
                h1Var.b = aVar2;
            }
            if ((j7 & 131072) == 0) {
                h1Var2 = null;
            } else {
                if (dVar != null) {
                    aVar = new in.swiggy.android.dish.customisation.viewmodels.a(dVar, 1);
                } else {
                    aVar = null;
                }
                if (aVar != null) {
                    h1Var2 = this.D;
                    if (h1Var2 == null) {
                        h1Var2 = new h1(27);
                        this.D = h1Var2;
                    }
                    h1Var2.b = aVar;
                } else {
                    h1Var2 = null;
                }
            }
            j8 = j7 & 16418;
            if (j8 != 0) {
                h1Var2 = null;
            } else if (z3) {
                h1Var2 = h1Var;
            }
            if ((j7 & 16386) != 0) {
                kotlin.jvm.internal.m.e0(this.w, f2);
                in.swiggy.android.mvvm.bindingadapters.b.x0(this.w, bVar);
                com.bumptech.glide.d.y0(this.A, str5);
            }
            if ((j7 & 16390) != 0) {
                in.swiggy.android.network.interceptors.v.F(this.w, dimension);
            }
            if ((j7 & 16402) != 0) {
                in.swiggy.android.network.interceptors.v.A(this.w, dimension3);
            }
            if (j23 != 0) {
                in.swiggy.android.commonsui.bindingadapters.g.u0(this.w, false);
                com.facebook.appevents.c.n0(this.w, true);
                in.swiggy.android.feature.home.bookinghud.f.P(this.w, 0);
                in.swiggy.android.mvvm.bindingadapters.b.K0(this.w, map, true, false, null, null, 0, 0, null, false, null);
            }
            if ((j7 & j3) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.M0(this.w, qVar);
            }
            if ((j7 & 24578) != 0) {
                com.bumptech.glide.d.y0(this.x, strD);
                com.facebook.appevents.c.z0(this.x, z2);
            }
            if ((j7 & 16387) != 0) {
                com.bumptech.glide.d.y0(this.y, str4);
            }
            if ((j7 & 16450) != 0) {
                kotlin.jvm.internal.m.d(this.y, i2);
            }
            if ((j7 & j6) != 0) {
                dlsTextView = this.y;
                dlsTextView.getClass();
                if (z) {
                    dlsTextView.startAnimation(AnimationUtils.loadAnimation(dlsTextView.getContext(), in.swiggy.dls.componentkit.c.horizontal_shake));
                }
                com.google.android.gms.common.wrappers.b.f(this.y, z);
            }
            if ((j7 & 20482) != 0) {
                i4 = 4;
                if (androidx.databinding.z.p >= 4) {
                    this.C.setContentDescription(str);
                }
            } else {
                i4 = 4;
            }
            if ((j7 & j4) != 0 && androidx.databinding.z.p >= i4) {
                this.z.setContentDescription(str2);
            }
            if (j8 != 0) {
                com.facebook.appevents.c.o0(this.z, h1Var2);
            }
            if ((j7 & 18434) != 0) {
                com.bumptech.glide.d.y0(this.z, str3);
            }
            if ((j7 & j5) != 0) {
                kotlin.jvm.internal.m.d(this.z, i3);
            }
            if ((j7 & 16394) != 0) {
                DlsTextView dlsTextView2 = this.z;
                com.facebook.appevents.c.W(dlsTextView2, str6, dlsTextView2.getResources().getString(in.swiggy.android.dish.j.accessibility_role_button), null, null, null);
            }
        }
        str2 = str2;
        str3 = str3;
        str = str;
        h1Var = null;
        if ((j7 & 131072) == 0) {
            h1Var2 = null;
        } else {
            if (dVar != null) {
                aVar = new in.swiggy.android.dish.customisation.viewmodels.a(dVar, 1);
            } else {
                aVar = null;
            }
            if (aVar != null) {
                h1Var2 = this.D;
                if (h1Var2 == null) {
                    h1Var2 = new h1(27);
                    this.D = h1Var2;
                }
                h1Var2.b = aVar;
            } else {
                h1Var2 = null;
            }
        }
        j8 = j7 & 16418;
        if (j8 != 0) {
            h1Var2 = null;
        } else if (z3) {
            h1Var2 = h1Var;
        }
        if ((j7 & 16386) != 0) {
            kotlin.jvm.internal.m.e0(this.w, f2);
            in.swiggy.android.mvvm.bindingadapters.b.x0(this.w, bVar);
            com.bumptech.glide.d.y0(this.A, str5);
        }
        if ((j7 & 16390) != 0) {
            in.swiggy.android.network.interceptors.v.F(this.w, dimension);
        }
        if ((j7 & 16402) != 0) {
            in.swiggy.android.network.interceptors.v.A(this.w, dimension3);
        }
        if (j23 != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.u0(this.w, false);
            com.facebook.appevents.c.n0(this.w, true);
            in.swiggy.android.feature.home.bookinghud.f.P(this.w, 0);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.w, map, true, false, null, null, 0, 0, null, false, null);
        }
        if ((j7 & j3) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.w, qVar);
        }
        if ((j7 & 24578) != 0) {
            com.bumptech.glide.d.y0(this.x, strD);
            com.facebook.appevents.c.z0(this.x, z2);
        }
        if ((j7 & 16387) != 0) {
            com.bumptech.glide.d.y0(this.y, str4);
        }
        if ((j7 & 16450) != 0) {
            kotlin.jvm.internal.m.d(this.y, i2);
        }
        if ((j7 & j6) != 0) {
            dlsTextView = this.y;
            dlsTextView.getClass();
            if (z) {
                dlsTextView.startAnimation(AnimationUtils.loadAnimation(dlsTextView.getContext(), in.swiggy.dls.componentkit.c.horizontal_shake));
            }
            com.google.android.gms.common.wrappers.b.f(this.y, z);
        }
        if ((j7 & 20482) != 0) {
            i4 = 4;
            if (androidx.databinding.z.p >= 4) {
                this.C.setContentDescription(str);
            }
        } else {
            i4 = 4;
        }
        if ((j7 & j4) != 0) {
            this.z.setContentDescription(str2);
        }
        if (j8 != 0) {
            com.facebook.appevents.c.o0(this.z, h1Var2);
        }
        if ((j7 & 18434) != 0) {
            com.bumptech.glide.d.y0(this.z, str3);
        }
        if ((j7 & j5) != 0) {
            kotlin.jvm.internal.m.d(this.z, i3);
        }
        if ((j7 & 16394) != 0) {
            DlsTextView dlsTextView3 = this.z;
            com.facebook.appevents.c.W(dlsTextView3, str6, dlsTextView3.getResources().getString(in.swiggy.android.dish.j.accessibility_role_button), null, null, null);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.F != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.F = 16384L;
        }
        C();
    }
}
