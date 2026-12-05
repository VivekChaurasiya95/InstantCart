package in.swiggy.android.imPdp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.i1;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.dish.databinding.w0;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.feature.search.j0;
import java.util.HashMap;
import java.util.WeakHashMap;
import kotlin.Unit;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends z implements in.swiggy.android.imPdp.generated.callback.a {
    public static final androidx.work.impl.model.z L;
    public static final SparseIntArray M;
    public final CardView A;
    public final SwiggyCommonRecyclerView B;
    public final y C;
    public final View D;
    public final p E;
    public in.swiggy.android.imPdp.viewmodels.w F;
    public final FrameLayout G;
    public final AppCompatImageView H;
    public final DlsTextView I;
    public final w0 J;
    public long K;
    public final SwiggyCommonRecyclerView w;
    public final i x;
    public final LinearLayout y;
    public final FrameLayout z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(13);
        L = zVar;
        zVar.Q(1, new String[]{"im_pdp_toolbar_layout"}, new int[]{10}, new int[]{in.swiggy.android.imPdp.n.im_pdp_toolbar_layout});
        zVar.Q(4, new String[]{"shimmer_quick_overlay"}, new int[]{9}, new int[]{in.swiggy.android.imPdp.n.shimmer_quick_overlay});
        zVar.Q(8, new String[]{"im_pdp_item_bottom_crouton_v2"}, new int[]{11}, new int[]{in.swiggy.android.imPdp.n.im_pdp_item_bottom_crouton_v2});
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.imPdp.m.sticky_shadow, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(androidx.databinding.g gVar, View view) {
        super(17, view, gVar);
        Object[] objArrX = z.x(gVar, view, 13, L, M);
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[3];
        i iVar = (i) objArrX[11];
        LinearLayout linearLayout = (LinearLayout) objArrX[5];
        FrameLayout frameLayout = (FrameLayout) objArrX[8];
        CardView cardView = (CardView) objArrX[0];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView2 = (SwiggyCommonRecyclerView) objArrX[2];
        y yVar = (y) objArrX[9];
        View view2 = (View) objArrX[12];
        p pVar = (p) objArrX[10];
        this.w = swiggyCommonRecyclerView;
        this.x = iVar;
        this.y = linearLayout;
        this.z = frameLayout;
        this.A = cardView;
        this.B = swiggyCommonRecyclerView2;
        this.C = yVar;
        this.D = view2;
        this.E = pVar;
        this.K = -1L;
        swiggyCommonRecyclerView.setTag(null);
        if (iVar != null) {
            iVar.f10148k = this;
        }
        linearLayout.setTag(null);
        frameLayout.setTag(null);
        ((ConstraintLayout) objArrX[1]).setTag(null);
        FrameLayout frameLayout2 = (FrameLayout) objArrX[4];
        this.G = frameLayout2;
        frameLayout2.setTag(null);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[6];
        this.H = appCompatImageView;
        appCompatImageView.setTag(null);
        DlsTextView dlsTextView = (DlsTextView) objArrX[7];
        this.I = dlsTextView;
        dlsTextView.setTag(null);
        cardView.setTag(null);
        swiggyCommonRecyclerView2.setTag(null);
        if (yVar != null) {
            yVar.f10148k = this;
        }
        if (pVar != null) {
            pVar.f10148k = this;
        }
        K(view);
        this.J = new w0(this, 29);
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
                    this.K |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 65536;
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
        this.C.J(lifecycleOwner);
        this.E.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.F = (in.swiggy.android.imPdp.viewmodels.w) obj;
        synchronized (this) {
            this.K |= 131072;
        }
        c(225);
        C();
        return true;
    }

    @Override // in.swiggy.android.imPdp.generated.callback.a
    public final Unit a() {
        in.swiggy.android.imPdp.viewmodels.w wVar = this.F;
        if (wVar == null) {
            return null;
        }
        wVar.H4();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:102:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:105:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:106:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:110:0x01bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:113:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:116:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:117:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:121:0x01db A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:124:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:127:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:128:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:132:0x01f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:133:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:135:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:137:0x0206  */
    /* JADX WARN: Code duplicated, block: B:140:0x020f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x0211  */
    /* JADX WARN: Code duplicated, block: B:143:0x0216  */
    /* JADX WARN: Code duplicated, block: B:146:0x021f  */
    /* JADX WARN: Code duplicated, block: B:148:0x0244  */
    /* JADX WARN: Code duplicated, block: B:165:0x029d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:166:0x029f  */
    /* JADX WARN: Code duplicated, block: B:168:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:171:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:172:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:176:0x02b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:177:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:179:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:182:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:183:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:187:0x02d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:189:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:191:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:194:0x02e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:195:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:196:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:199:0x02f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:201:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:203:0x02fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:204:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:206:0x0302  */
    /* JADX WARN: Code duplicated, block: B:208:0x0308  */
    /* JADX WARN: Code duplicated, block: B:209:0x030b  */
    /* JADX WARN: Code duplicated, block: B:212:0x0312  */
    /* JADX WARN: Code duplicated, block: B:215:0x031b  */
    /* JADX WARN: Code duplicated, block: B:218:0x0329  */
    /* JADX WARN: Code duplicated, block: B:221:0x0342  */
    /* JADX WARN: Code duplicated, block: B:224:0x034d  */
    /* JADX WARN: Code duplicated, block: B:226:0x0383  */
    /* JADX WARN: Code duplicated, block: B:228:0x0388  */
    /* JADX WARN: Code duplicated, block: B:229:0x038b  */
    /* JADX WARN: Code duplicated, block: B:231:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:233:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:235:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:237:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:240:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:243:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:246:0x0407  */
    /* JADX WARN: Code duplicated, block: B:249:0x0412  */
    /* JADX WARN: Code duplicated, block: B:252:0x041d  */
    /* JADX WARN: Code duplicated, block: B:255:0x0428  */
    /* JADX WARN: Code duplicated, block: B:260:0x043e  */
    /* JADX WARN: Code duplicated, block: B:263:0x044a  */
    /* JADX WARN: Code duplicated, block: B:266:0x0457  */
    /* JADX WARN: Code duplicated, block: B:269:0x0466  */
    /* JADX WARN: Code duplicated, block: B:271:0x046f  */
    /* JADX WARN: Code duplicated, block: B:273:0x047b  */
    /* JADX WARN: Code duplicated, block: B:274:0x047d  */
    /* JADX WARN: Code duplicated, block: B:276:0x0481  */
    /* JADX WARN: Code duplicated, block: B:279:0x0488  */
    /* JADX WARN: Code duplicated, block: B:57:0x0119  */
    /* JADX WARN: Code duplicated, block: B:70:0x014c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x014e  */
    /* JADX WARN: Code duplicated, block: B:72:0x0153  */
    /* JADX WARN: Code duplicated, block: B:74:0x0156  */
    /* JADX WARN: Code duplicated, block: B:76:0x015b  */
    /* JADX WARN: Code duplicated, block: B:79:0x0163  */
    /* JADX WARN: Code duplicated, block: B:80:0x0166  */
    /* JADX WARN: Code duplicated, block: B:83:0x016f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0171  */
    /* JADX WARN: Code duplicated, block: B:85:0x0174  */
    /* JADX WARN: Code duplicated, block: B:88:0x017f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0181  */
    /* JADX WARN: Code duplicated, block: B:90:0x0187  */
    /* JADX WARN: Code duplicated, block: B:93:0x018f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0191  */
    /* JADX WARN: Code duplicated, block: B:95:0x0194  */
    /* JADX WARN: Code duplicated, block: B:96:0x019a  */
    /* JADX WARN: Code duplicated, block: B:99:0x01a3 A[DONT_INVERT] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        float f2;
        long j6;
        in.swiggy.android.imPdp.viewmodels.z zVar;
        boolean z;
        int i2;
        in.swiggy.android.mxn.grid.helpers.f fVar;
        androidx.databinding.q qVar;
        boolean z2;
        String str;
        in.swiggy.android.dls.imageloading.g gVar;
        in.swiggy.android.listingkit.f fVar2;
        String str2;
        in.swiggy.android.commonsui.utils.dls.a aVar;
        androidx.databinding.q qVar2;
        boolean z3;
        boolean zD4;
        boolean z4;
        HashMap map;
        HashMap map2;
        int iF;
        in.swiggy.android.mxn.grid.helpers.f fVar3;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        long j7;
        int i3;
        long j8;
        androidx.databinding.q qVar3;
        int i4;
        SwiggyCommonRecyclerView swiggyCommonRecyclerView;
        int i5;
        int i6;
        SwiggyCommonRecyclerView swiggyCommonRecyclerView2;
        WeakHashMap weakHashMap;
        i1 i1Var;
        com.github.rubensousa.gravitysnaphelper.a aVar2;
        int i7;
        long j9;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        in.swiggy.android.dls.imageloading.g gVar2;
        in.swiggy.android.commonsui.utils.dls.a aVar3;
        in.swiggy.android.listingkit.f fVar4;
        HashMap map3;
        HashMap mapB;
        String str3;
        in.swiggy.android.mxn.grid.helpers.f fVar5;
        boolean z12;
        in.swiggy.android.mxn.grid.helpers.f fVar6;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        int i8;
        int i9;
        androidx.databinding.q qVar4;
        androidx.databinding.q qVar5;
        ObservableFloat observableFloat;
        ObservableBoolean observableBoolean3;
        ObservableInt observableInt;
        ObservableBoolean observableBoolean4;
        in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVarM4;
        ObservableBoolean observableBoolean5;
        boolean z17;
        ObservableBoolean observableBoolean6;
        dagger.a aVarO4;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.K;
            this.K = 0L;
        }
        in.swiggy.android.imPdp.viewmodels.w wVar = this.F;
        if ((524093 & j2) != 0) {
            if ((j2 & 393232) != 0) {
                if (wVar != null) {
                    gVar2 = (in.swiggy.android.dls.imageloading.g) wVar.A4.getF87262a();
                    observableField = wVar.m4;
                    j3 = 425984;
                    aVar3 = wVar.g5;
                } else {
                    j3 = 425984;
                    gVar2 = null;
                    observableField = null;
                    aVar3 = null;
                }
                R(4, observableField);
                str2 = observableField != null ? (String) observableField.e() : null;
            } else {
                j3 = 425984;
                gVar2 = null;
                str2 = null;
                aVar3 = null;
            }
            if ((j2 & 393220) != 0) {
                qVar2 = wVar != null ? (androidx.databinding.q) wVar.c5.getF87262a() : null;
                T(2, qVar2);
            } else {
                qVar2 = null;
            }
            if ((j2 & 397352) != 0) {
                j4 = 409600;
                ObservableField observableField2 = wVar != null ? wVar.V2 : null;
                R(3, observableField2);
                iF = z.F(observableField2 != null ? (Integer) observableField2.e() : null);
            } else {
                j4 = 409600;
                iF = 0;
            }
            if ((j2 & 393216) != 0) {
                if (wVar != null) {
                    aVarO4 = wVar.o4();
                    j5 = 401408;
                    zVar = (in.swiggy.android.imPdp.viewmodels.z) wVar.M4.getF87262a();
                    zD4 = wVar.D4();
                    fVar4 = (in.swiggy.android.listingkit.f) wVar.e5.getF87262a();
                    map3 = (HashMap) wVar.d5.getF87262a();
                } else {
                    j5 = 401408;
                    fVar4 = null;
                    map3 = null;
                    aVarO4 = null;
                    zVar = null;
                    zD4 = false;
                }
                j0 j0Var = aVarO4 != null ? (j0) aVarO4.get() : null;
                mapB = j0Var != null ? j0Var.b() : null;
            } else {
                j5 = 401408;
                fVar4 = null;
                map3 = null;
                mapB = null;
                zVar = null;
                zD4 = false;
            }
            if ((j2 & 393472) == 0) {
                str3 = null;
            } else {
                ObservableField observableField3 = wVar != null ? wVar.l4 : null;
                R(8, observableField3);
                if (observableField3 != null) {
                    str3 = (String) observableField3.e();
                } else {
                    str3 = null;
                }
            }
            if ((j2 & 393728) != 0) {
                if (wVar != null) {
                    observableBoolean6 = wVar.h3;
                    fVar5 = (in.swiggy.android.mxn.grid.helpers.f) wVar.f5.getF87262a();
                } else {
                    fVar5 = null;
                    observableBoolean6 = null;
                }
                R(9, observableBoolean6);
                z12 = observableBoolean6 != null ? observableBoolean6.b : false;
                if ((j2 & 398377) != 0) {
                    if (wVar != null) {
                        aVarM4 = wVar.m4();
                    } else {
                        aVarM4 = null;
                    }
                    if (aVarM4 != null) {
                        observableBoolean5 = aVarM4.f54832g;
                    } else {
                        observableBoolean5 = null;
                    }
                    fVar6 = fVar5;
                    R(5, observableBoolean5);
                    if (observableBoolean5 != null) {
                        z17 = observableBoolean5.b;
                    } else {
                        z17 = false;
                    }
                    z13 = !z17;
                    if ((j2 & 393249) != 0) {
                        if (z17) {
                            j2 |= 524288;
                        } else {
                            j2 |= FileUtils.ONE_MB;
                        }
                    }
                    if ((j2 & 397352) != 0) {
                        if (z17) {
                            j2 |= 2097152;
                        } else {
                            j2 |= 4194304;
                        }
                    }
                    if ((j2 & 394272) != 0) {
                        if (z17) {
                            j2 |= 8388608;
                        } else {
                            j2 |= 16777216;
                        }
                    }
                } else {
                    fVar6 = fVar5;
                    z13 = false;
                }
                if ((j2 & 395264) != 0) {
                    if (wVar != null) {
                        observableBoolean4 = wVar.t2;
                    } else {
                        observableBoolean4 = null;
                    }
                    z14 = z12;
                    R(11, observableBoolean4);
                    z15 = observableBoolean4 != null ? observableBoolean4.b : false;
                    if ((j2 & j5) != 0) {
                        if (wVar != null) {
                            observableInt = wVar.K3;
                        } else {
                            observableInt = null;
                        }
                        z16 = z15;
                        R(13, observableInt);
                        i8 = observableInt != null ? observableInt.b : 0;
                        if ((j2 & j4) != 0) {
                            if (wVar != null) {
                                observableBoolean3 = wVar.c3;
                            } else {
                                observableBoolean3 = null;
                            }
                            i9 = i8;
                            R(14, observableBoolean3);
                            z3 = observableBoolean3 != null ? observableBoolean3.b : false;
                            if ((j2 & j3) != 0) {
                                if (wVar != null) {
                                    qVar4 = wVar.b3;
                                } else {
                                    qVar4 = null;
                                }
                                T(15, qVar4);
                            } else {
                                qVar4 = null;
                            }
                            if ((j2 & 458752) != 0) {
                                if (wVar != null) {
                                    observableFloat = wVar.J3;
                                } else {
                                    observableFloat = null;
                                }
                                qVar5 = qVar4;
                                R(16, observableFloat);
                                if (observableFloat != null) {
                                    f2 = observableFloat.b;
                                }
                                str = str3;
                                fVar2 = fVar4;
                                z = z16;
                                qVar = qVar5;
                                long j10 = j2;
                                z4 = z13;
                                map = map3;
                                z2 = z14;
                                i2 = i9;
                                map2 = mapB;
                                j6 = j10;
                                aVar = aVar3;
                                gVar = gVar2;
                                fVar = fVar6;
                            } else {
                                qVar5 = qVar4;
                            }
                            f2 = 0.0f;
                            str = str3;
                            fVar2 = fVar4;
                            z = z16;
                            qVar = qVar5;
                            long j11 = j2;
                            z4 = z13;
                            map = map3;
                            z2 = z14;
                            i2 = i9;
                            map2 = mapB;
                            j6 = j11;
                            aVar = aVar3;
                            gVar = gVar2;
                            fVar = fVar6;
                        } else {
                            i9 = i8;
                        }
                        if ((j2 & j3) != 0) {
                            if (wVar != null) {
                                qVar4 = wVar.b3;
                            } else {
                                qVar4 = null;
                            }
                            T(15, qVar4);
                        } else {
                            qVar4 = null;
                        }
                        if ((j2 & 458752) != 0) {
                            if (wVar != null) {
                                observableFloat = wVar.J3;
                            } else {
                                observableFloat = null;
                            }
                            qVar5 = qVar4;
                            R(16, observableFloat);
                            if (observableFloat != null) {
                                f2 = observableFloat.b;
                            }
                            str = str3;
                            fVar2 = fVar4;
                            z = z16;
                            qVar = qVar5;
                            long j12 = j2;
                            z4 = z13;
                            map = map3;
                            z2 = z14;
                            i2 = i9;
                            map2 = mapB;
                            j6 = j12;
                            aVar = aVar3;
                            gVar = gVar2;
                            fVar = fVar6;
                        } else {
                            qVar5 = qVar4;
                        }
                        f2 = 0.0f;
                        str = str3;
                        fVar2 = fVar4;
                        z = z16;
                        qVar = qVar5;
                        long j13 = j2;
                        z4 = z13;
                        map = map3;
                        z2 = z14;
                        i2 = i9;
                        map2 = mapB;
                        j6 = j13;
                        aVar = aVar3;
                        gVar = gVar2;
                        fVar = fVar6;
                    } else {
                        z16 = z15;
                    }
                    if ((j2 & j4) != 0) {
                        if (wVar != null) {
                            observableBoolean3 = wVar.c3;
                        } else {
                            observableBoolean3 = null;
                        }
                        i9 = i8;
                        R(14, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j2 & j3) != 0) {
                            if (wVar != null) {
                                qVar4 = wVar.b3;
                            } else {
                                qVar4 = null;
                            }
                            T(15, qVar4);
                        } else {
                            qVar4 = null;
                        }
                        if ((j2 & 458752) != 0) {
                            if (wVar != null) {
                                observableFloat = wVar.J3;
                            } else {
                                observableFloat = null;
                            }
                            qVar5 = qVar4;
                            R(16, observableFloat);
                            if (observableFloat != null) {
                                f2 = observableFloat.b;
                            }
                            str = str3;
                            fVar2 = fVar4;
                            z = z16;
                            qVar = qVar5;
                            long j14 = j2;
                            z4 = z13;
                            map = map3;
                            z2 = z14;
                            i2 = i9;
                            map2 = mapB;
                            j6 = j14;
                            aVar = aVar3;
                            gVar = gVar2;
                            fVar = fVar6;
                        } else {
                            qVar5 = qVar4;
                        }
                        f2 = 0.0f;
                        str = str3;
                        fVar2 = fVar4;
                        z = z16;
                        qVar = qVar5;
                        long j15 = j2;
                        z4 = z13;
                        map = map3;
                        z2 = z14;
                        i2 = i9;
                        map2 = mapB;
                        j6 = j15;
                        aVar = aVar3;
                        gVar = gVar2;
                        fVar = fVar6;
                    } else {
                        i9 = i8;
                    }
                    if ((j2 & j3) != 0) {
                        if (wVar != null) {
                            qVar4 = wVar.b3;
                        } else {
                            qVar4 = null;
                        }
                        T(15, qVar4);
                    } else {
                        qVar4 = null;
                    }
                    if ((j2 & 458752) != 0) {
                        if (wVar != null) {
                            observableFloat = wVar.J3;
                        } else {
                            observableFloat = null;
                        }
                        qVar5 = qVar4;
                        R(16, observableFloat);
                        if (observableFloat != null) {
                            f2 = observableFloat.b;
                        }
                        str = str3;
                        fVar2 = fVar4;
                        z = z16;
                        qVar = qVar5;
                        long j16 = j2;
                        z4 = z13;
                        map = map3;
                        z2 = z14;
                        i2 = i9;
                        map2 = mapB;
                        j6 = j16;
                        aVar = aVar3;
                        gVar = gVar2;
                        fVar = fVar6;
                    } else {
                        qVar5 = qVar4;
                    }
                    f2 = 0.0f;
                    str = str3;
                    fVar2 = fVar4;
                    z = z16;
                    qVar = qVar5;
                    long j17 = j2;
                    z4 = z13;
                    map = map3;
                    z2 = z14;
                    i2 = i9;
                    map2 = mapB;
                    j6 = j17;
                    aVar = aVar3;
                    gVar = gVar2;
                    fVar = fVar6;
                } else {
                    z14 = z12;
                }
                if ((j2 & j5) != 0) {
                    if (wVar != null) {
                        observableInt = wVar.K3;
                    } else {
                        observableInt = null;
                    }
                    z16 = z15;
                    R(13, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j2 & j4) != 0) {
                        if (wVar != null) {
                            observableBoolean3 = wVar.c3;
                        } else {
                            observableBoolean3 = null;
                        }
                        i9 = i8;
                        R(14, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j2 & j3) != 0) {
                            if (wVar != null) {
                                qVar4 = wVar.b3;
                            } else {
                                qVar4 = null;
                            }
                            T(15, qVar4);
                        } else {
                            qVar4 = null;
                        }
                        if ((j2 & 458752) != 0) {
                            if (wVar != null) {
                                observableFloat = wVar.J3;
                            } else {
                                observableFloat = null;
                            }
                            qVar5 = qVar4;
                            R(16, observableFloat);
                            if (observableFloat != null) {
                                f2 = observableFloat.b;
                            }
                            str = str3;
                            fVar2 = fVar4;
                            z = z16;
                            qVar = qVar5;
                            long j18 = j2;
                            z4 = z13;
                            map = map3;
                            z2 = z14;
                            i2 = i9;
                            map2 = mapB;
                            j6 = j18;
                            aVar = aVar3;
                            gVar = gVar2;
                            fVar = fVar6;
                        } else {
                            qVar5 = qVar4;
                        }
                        f2 = 0.0f;
                        str = str3;
                        fVar2 = fVar4;
                        z = z16;
                        qVar = qVar5;
                        long j19 = j2;
                        z4 = z13;
                        map = map3;
                        z2 = z14;
                        i2 = i9;
                        map2 = mapB;
                        j6 = j19;
                        aVar = aVar3;
                        gVar = gVar2;
                        fVar = fVar6;
                    } else {
                        i9 = i8;
                    }
                    if ((j2 & j3) != 0) {
                        if (wVar != null) {
                            qVar4 = wVar.b3;
                        } else {
                            qVar4 = null;
                        }
                        T(15, qVar4);
                    } else {
                        qVar4 = null;
                    }
                    if ((j2 & 458752) != 0) {
                        if (wVar != null) {
                            observableFloat = wVar.J3;
                        } else {
                            observableFloat = null;
                        }
                        qVar5 = qVar4;
                        R(16, observableFloat);
                        if (observableFloat != null) {
                            f2 = observableFloat.b;
                        }
                        str = str3;
                        fVar2 = fVar4;
                        z = z16;
                        qVar = qVar5;
                        long j110 = j2;
                        z4 = z13;
                        map = map3;
                        z2 = z14;
                        i2 = i9;
                        map2 = mapB;
                        j6 = j110;
                        aVar = aVar3;
                        gVar = gVar2;
                        fVar = fVar6;
                    } else {
                        qVar5 = qVar4;
                    }
                    f2 = 0.0f;
                    str = str3;
                    fVar2 = fVar4;
                    z = z16;
                    qVar = qVar5;
                    long j111 = j2;
                    z4 = z13;
                    map = map3;
                    z2 = z14;
                    i2 = i9;
                    map2 = mapB;
                    j6 = j111;
                    aVar = aVar3;
                    gVar = gVar2;
                    fVar = fVar6;
                } else {
                    z16 = z15;
                }
                if ((j2 & j4) != 0) {
                    if (wVar != null) {
                        observableBoolean3 = wVar.c3;
                    } else {
                        observableBoolean3 = null;
                    }
                    i9 = i8;
                    R(14, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j2 & j3) != 0) {
                        if (wVar != null) {
                            qVar4 = wVar.b3;
                        } else {
                            qVar4 = null;
                        }
                        T(15, qVar4);
                    } else {
                        qVar4 = null;
                    }
                    if ((j2 & 458752) != 0) {
                        if (wVar != null) {
                            observableFloat = wVar.J3;
                        } else {
                            observableFloat = null;
                        }
                        qVar5 = qVar4;
                        R(16, observableFloat);
                        if (observableFloat != null) {
                            f2 = observableFloat.b;
                        }
                        str = str3;
                        fVar2 = fVar4;
                        z = z16;
                        qVar = qVar5;
                        long j112 = j2;
                        z4 = z13;
                        map = map3;
                        z2 = z14;
                        i2 = i9;
                        map2 = mapB;
                        j6 = j112;
                        aVar = aVar3;
                        gVar = gVar2;
                        fVar = fVar6;
                    } else {
                        qVar5 = qVar4;
                    }
                    f2 = 0.0f;
                    str = str3;
                    fVar2 = fVar4;
                    z = z16;
                    qVar = qVar5;
                    long j113 = j2;
                    z4 = z13;
                    map = map3;
                    z2 = z14;
                    i2 = i9;
                    map2 = mapB;
                    j6 = j113;
                    aVar = aVar3;
                    gVar = gVar2;
                    fVar = fVar6;
                } else {
                    i9 = i8;
                }
                if ((j2 & j3) != 0) {
                    if (wVar != null) {
                        qVar4 = wVar.b3;
                    } else {
                        qVar4 = null;
                    }
                    T(15, qVar4);
                } else {
                    qVar4 = null;
                }
                if ((j2 & 458752) != 0) {
                    if (wVar != null) {
                        observableFloat = wVar.J3;
                    } else {
                        observableFloat = null;
                    }
                    qVar5 = qVar4;
                    R(16, observableFloat);
                    if (observableFloat != null) {
                        f2 = observableFloat.b;
                    }
                    str = str3;
                    fVar2 = fVar4;
                    z = z16;
                    qVar = qVar5;
                    long j114 = j2;
                    z4 = z13;
                    map = map3;
                    z2 = z14;
                    i2 = i9;
                    map2 = mapB;
                    j6 = j114;
                    aVar = aVar3;
                    gVar = gVar2;
                    fVar = fVar6;
                } else {
                    qVar5 = qVar4;
                }
                f2 = 0.0f;
                str = str3;
                fVar2 = fVar4;
                z = z16;
                qVar = qVar5;
                long j115 = j2;
                z4 = z13;
                map = map3;
                z2 = z14;
                i2 = i9;
                map2 = mapB;
                j6 = j115;
                aVar = aVar3;
                gVar = gVar2;
                fVar = fVar6;
            } else {
                j2 = j2;
                fVar5 = null;
            }
            if ((j2 & 398377) != 0) {
                if (wVar != null) {
                    aVarM4 = wVar.m4();
                } else {
                    aVarM4 = null;
                }
                if (aVarM4 != null) {
                    observableBoolean5 = aVarM4.f54832g;
                } else {
                    observableBoolean5 = null;
                }
                fVar6 = fVar5;
                R(5, observableBoolean5);
                if (observableBoolean5 != null) {
                    z17 = observableBoolean5.b;
                } else {
                    z17 = false;
                }
                z13 = !z17;
                if ((j2 & 393249) != 0) {
                    if (z17) {
                        j2 |= FileUtils.ONE_MB;
                    } else {
                        j2 |= 524288;
                    }
                }
                if ((j2 & 397352) != 0) {
                    if (z17) {
                        j2 |= 4194304;
                    } else {
                        j2 |= 2097152;
                    }
                }
                if ((j2 & 394272) != 0) {
                    if (z17) {
                        j2 |= 16777216;
                    } else {
                        j2 |= 8388608;
                    }
                }
            } else {
                fVar6 = fVar5;
                z13 = false;
            }
            if ((j2 & 395264) != 0) {
                if (wVar != null) {
                    observableBoolean4 = wVar.t2;
                } else {
                    observableBoolean4 = null;
                }
                z14 = z12;
                R(11, observableBoolean4);
                if (observableBoolean4 != null) {
                }
                if ((j2 & j5) != 0) {
                    if (wVar != null) {
                        observableInt = wVar.K3;
                    } else {
                        observableInt = null;
                    }
                    z16 = z15;
                    R(13, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j2 & j4) != 0) {
                        if (wVar != null) {
                            observableBoolean3 = wVar.c3;
                        } else {
                            observableBoolean3 = null;
                        }
                        i9 = i8;
                        R(14, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j2 & j3) != 0) {
                            if (wVar != null) {
                                qVar4 = wVar.b3;
                            } else {
                                qVar4 = null;
                            }
                            T(15, qVar4);
                        } else {
                            qVar4 = null;
                        }
                        if ((j2 & 458752) != 0) {
                            if (wVar != null) {
                                observableFloat = wVar.J3;
                            } else {
                                observableFloat = null;
                            }
                            qVar5 = qVar4;
                            R(16, observableFloat);
                            if (observableFloat != null) {
                                f2 = observableFloat.b;
                            }
                            str = str3;
                            fVar2 = fVar4;
                            z = z16;
                            qVar = qVar5;
                            long j116 = j2;
                            z4 = z13;
                            map = map3;
                            z2 = z14;
                            i2 = i9;
                            map2 = mapB;
                            j6 = j116;
                            aVar = aVar3;
                            gVar = gVar2;
                            fVar = fVar6;
                        } else {
                            qVar5 = qVar4;
                        }
                        f2 = 0.0f;
                        str = str3;
                        fVar2 = fVar4;
                        z = z16;
                        qVar = qVar5;
                        long j117 = j2;
                        z4 = z13;
                        map = map3;
                        z2 = z14;
                        i2 = i9;
                        map2 = mapB;
                        j6 = j117;
                        aVar = aVar3;
                        gVar = gVar2;
                        fVar = fVar6;
                    } else {
                        i9 = i8;
                    }
                    if ((j2 & j3) != 0) {
                        if (wVar != null) {
                            qVar4 = wVar.b3;
                        } else {
                            qVar4 = null;
                        }
                        T(15, qVar4);
                    } else {
                        qVar4 = null;
                    }
                    if ((j2 & 458752) != 0) {
                        if (wVar != null) {
                            observableFloat = wVar.J3;
                        } else {
                            observableFloat = null;
                        }
                        qVar5 = qVar4;
                        R(16, observableFloat);
                        if (observableFloat != null) {
                            f2 = observableFloat.b;
                        }
                        str = str3;
                        fVar2 = fVar4;
                        z = z16;
                        qVar = qVar5;
                        long j118 = j2;
                        z4 = z13;
                        map = map3;
                        z2 = z14;
                        i2 = i9;
                        map2 = mapB;
                        j6 = j118;
                        aVar = aVar3;
                        gVar = gVar2;
                        fVar = fVar6;
                    } else {
                        qVar5 = qVar4;
                    }
                    f2 = 0.0f;
                    str = str3;
                    fVar2 = fVar4;
                    z = z16;
                    qVar = qVar5;
                    long j119 = j2;
                    z4 = z13;
                    map = map3;
                    z2 = z14;
                    i2 = i9;
                    map2 = mapB;
                    j6 = j119;
                    aVar = aVar3;
                    gVar = gVar2;
                    fVar = fVar6;
                } else {
                    z16 = z15;
                }
                if ((j2 & j4) != 0) {
                    if (wVar != null) {
                        observableBoolean3 = wVar.c3;
                    } else {
                        observableBoolean3 = null;
                    }
                    i9 = i8;
                    R(14, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j2 & j3) != 0) {
                        if (wVar != null) {
                            qVar4 = wVar.b3;
                        } else {
                            qVar4 = null;
                        }
                        T(15, qVar4);
                    } else {
                        qVar4 = null;
                    }
                    if ((j2 & 458752) != 0) {
                        if (wVar != null) {
                            observableFloat = wVar.J3;
                        } else {
                            observableFloat = null;
                        }
                        qVar5 = qVar4;
                        R(16, observableFloat);
                        if (observableFloat != null) {
                            f2 = observableFloat.b;
                        }
                        str = str3;
                        fVar2 = fVar4;
                        z = z16;
                        qVar = qVar5;
                        long j1110 = j2;
                        z4 = z13;
                        map = map3;
                        z2 = z14;
                        i2 = i9;
                        map2 = mapB;
                        j6 = j1110;
                        aVar = aVar3;
                        gVar = gVar2;
                        fVar = fVar6;
                    } else {
                        qVar5 = qVar4;
                    }
                    f2 = 0.0f;
                    str = str3;
                    fVar2 = fVar4;
                    z = z16;
                    qVar = qVar5;
                    long j1111 = j2;
                    z4 = z13;
                    map = map3;
                    z2 = z14;
                    i2 = i9;
                    map2 = mapB;
                    j6 = j1111;
                    aVar = aVar3;
                    gVar = gVar2;
                    fVar = fVar6;
                } else {
                    i9 = i8;
                }
                if ((j2 & j3) != 0) {
                    if (wVar != null) {
                        qVar4 = wVar.b3;
                    } else {
                        qVar4 = null;
                    }
                    T(15, qVar4);
                } else {
                    qVar4 = null;
                }
                if ((j2 & 458752) != 0) {
                    if (wVar != null) {
                        observableFloat = wVar.J3;
                    } else {
                        observableFloat = null;
                    }
                    qVar5 = qVar4;
                    R(16, observableFloat);
                    if (observableFloat != null) {
                        f2 = observableFloat.b;
                    }
                    str = str3;
                    fVar2 = fVar4;
                    z = z16;
                    qVar = qVar5;
                    long j1112 = j2;
                    z4 = z13;
                    map = map3;
                    z2 = z14;
                    i2 = i9;
                    map2 = mapB;
                    j6 = j1112;
                    aVar = aVar3;
                    gVar = gVar2;
                    fVar = fVar6;
                } else {
                    qVar5 = qVar4;
                }
                f2 = 0.0f;
                str = str3;
                fVar2 = fVar4;
                z = z16;
                qVar = qVar5;
                long j1113 = j2;
                z4 = z13;
                map = map3;
                z2 = z14;
                i2 = i9;
                map2 = mapB;
                j6 = j1113;
                aVar = aVar3;
                gVar = gVar2;
                fVar = fVar6;
            } else {
                z14 = z12;
            }
            if ((j2 & j5) != 0) {
                if (wVar != null) {
                    observableInt = wVar.K3;
                } else {
                    observableInt = null;
                }
                z16 = z15;
                R(13, observableInt);
                if (observableInt != null) {
                }
                if ((j2 & j4) != 0) {
                    if (wVar != null) {
                        observableBoolean3 = wVar.c3;
                    } else {
                        observableBoolean3 = null;
                    }
                    i9 = i8;
                    R(14, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j2 & j3) != 0) {
                        if (wVar != null) {
                            qVar4 = wVar.b3;
                        } else {
                            qVar4 = null;
                        }
                        T(15, qVar4);
                    } else {
                        qVar4 = null;
                    }
                    if ((j2 & 458752) != 0) {
                        if (wVar != null) {
                            observableFloat = wVar.J3;
                        } else {
                            observableFloat = null;
                        }
                        qVar5 = qVar4;
                        R(16, observableFloat);
                        if (observableFloat != null) {
                            f2 = observableFloat.b;
                        }
                        str = str3;
                        fVar2 = fVar4;
                        z = z16;
                        qVar = qVar5;
                        long j1114 = j2;
                        z4 = z13;
                        map = map3;
                        z2 = z14;
                        i2 = i9;
                        map2 = mapB;
                        j6 = j1114;
                        aVar = aVar3;
                        gVar = gVar2;
                        fVar = fVar6;
                    } else {
                        qVar5 = qVar4;
                    }
                    f2 = 0.0f;
                    str = str3;
                    fVar2 = fVar4;
                    z = z16;
                    qVar = qVar5;
                    long j1115 = j2;
                    z4 = z13;
                    map = map3;
                    z2 = z14;
                    i2 = i9;
                    map2 = mapB;
                    j6 = j1115;
                    aVar = aVar3;
                    gVar = gVar2;
                    fVar = fVar6;
                } else {
                    i9 = i8;
                }
                if ((j2 & j3) != 0) {
                    if (wVar != null) {
                        qVar4 = wVar.b3;
                    } else {
                        qVar4 = null;
                    }
                    T(15, qVar4);
                } else {
                    qVar4 = null;
                }
                if ((j2 & 458752) != 0) {
                    if (wVar != null) {
                        observableFloat = wVar.J3;
                    } else {
                        observableFloat = null;
                    }
                    qVar5 = qVar4;
                    R(16, observableFloat);
                    if (observableFloat != null) {
                        f2 = observableFloat.b;
                    }
                    str = str3;
                    fVar2 = fVar4;
                    z = z16;
                    qVar = qVar5;
                    long j1116 = j2;
                    z4 = z13;
                    map = map3;
                    z2 = z14;
                    i2 = i9;
                    map2 = mapB;
                    j6 = j1116;
                    aVar = aVar3;
                    gVar = gVar2;
                    fVar = fVar6;
                } else {
                    qVar5 = qVar4;
                }
                f2 = 0.0f;
                str = str3;
                fVar2 = fVar4;
                z = z16;
                qVar = qVar5;
                long j1117 = j2;
                z4 = z13;
                map = map3;
                z2 = z14;
                i2 = i9;
                map2 = mapB;
                j6 = j1117;
                aVar = aVar3;
                gVar = gVar2;
                fVar = fVar6;
            } else {
                z16 = z15;
            }
            if ((j2 & j4) != 0) {
                if (wVar != null) {
                    observableBoolean3 = wVar.c3;
                } else {
                    observableBoolean3 = null;
                }
                i9 = i8;
                R(14, observableBoolean3);
                if (observableBoolean3 != null) {
                }
                if ((j2 & j3) != 0) {
                    if (wVar != null) {
                        qVar4 = wVar.b3;
                    } else {
                        qVar4 = null;
                    }
                    T(15, qVar4);
                } else {
                    qVar4 = null;
                }
                if ((j2 & 458752) != 0) {
                    if (wVar != null) {
                        observableFloat = wVar.J3;
                    } else {
                        observableFloat = null;
                    }
                    qVar5 = qVar4;
                    R(16, observableFloat);
                    if (observableFloat != null) {
                        f2 = observableFloat.b;
                    }
                    str = str3;
                    fVar2 = fVar4;
                    z = z16;
                    qVar = qVar5;
                    long j1118 = j2;
                    z4 = z13;
                    map = map3;
                    z2 = z14;
                    i2 = i9;
                    map2 = mapB;
                    j6 = j1118;
                    aVar = aVar3;
                    gVar = gVar2;
                    fVar = fVar6;
                } else {
                    qVar5 = qVar4;
                }
                f2 = 0.0f;
                str = str3;
                fVar2 = fVar4;
                z = z16;
                qVar = qVar5;
                long j1119 = j2;
                z4 = z13;
                map = map3;
                z2 = z14;
                i2 = i9;
                map2 = mapB;
                j6 = j1119;
                aVar = aVar3;
                gVar = gVar2;
                fVar = fVar6;
            } else {
                i9 = i8;
            }
            if ((j2 & j3) != 0) {
                if (wVar != null) {
                    qVar4 = wVar.b3;
                } else {
                    qVar4 = null;
                }
                T(15, qVar4);
            } else {
                qVar4 = null;
            }
            if ((j2 & 458752) != 0) {
                if (wVar != null) {
                    observableFloat = wVar.J3;
                } else {
                    observableFloat = null;
                }
                qVar5 = qVar4;
                R(16, observableFloat);
                if (observableFloat != null) {
                    f2 = observableFloat.b;
                }
                str = str3;
                fVar2 = fVar4;
                z = z16;
                qVar = qVar5;
                long j11110 = j2;
                z4 = z13;
                map = map3;
                z2 = z14;
                i2 = i9;
                map2 = mapB;
                j6 = j11110;
                aVar = aVar3;
                gVar = gVar2;
                fVar = fVar6;
            } else {
                qVar5 = qVar4;
            }
            f2 = 0.0f;
            str = str3;
            fVar2 = fVar4;
            z = z16;
            qVar = qVar5;
            long j11111 = j2;
            z4 = z13;
            map = map3;
            z2 = z14;
            i2 = i9;
            map2 = mapB;
            j6 = j11111;
            aVar = aVar3;
            gVar = gVar2;
            fVar = fVar6;
        } else {
            j3 = 425984;
            j4 = 409600;
            j5 = 401408;
            f2 = 0.0f;
            j6 = j2;
            zVar = null;
            z = false;
            i2 = 0;
            fVar = null;
            qVar = null;
            z2 = false;
            str = null;
            gVar = null;
            fVar2 = null;
            str2 = null;
            aVar = null;
            qVar2 = null;
            z3 = false;
            zD4 = false;
            z4 = false;
            map = null;
            map2 = null;
            iF = 0;
        }
        if ((j6 & FileUtils.ONE_MB) != 0) {
            fVar3 = fVar;
            ObservableBoolean observableBoolean7 = wVar != null ? wVar.Z2 : null;
            z5 = z2;
            R(0, observableBoolean7);
            z6 = observableBoolean7 != null ? observableBoolean7.b : false;
            if ((j6 & 16777216) != 0) {
                if (wVar != null) {
                    observableBoolean2 = wVar.Q2;
                } else {
                    observableBoolean2 = null;
                }
                z7 = z6;
                R(10, observableBoolean2);
                z8 = observableBoolean2 != null ? observableBoolean2.b : false;
                if ((j6 & 2097152) != 0) {
                    if (wVar != null) {
                        observableBoolean = wVar.b5;
                    } else {
                        observableBoolean = null;
                    }
                    z9 = z8;
                    R(12, observableBoolean);
                    boolean z18 = observableBoolean != null ? observableBoolean.b : false;
                    if ((j6 & 393249) != 0) {
                        if (!z4) {
                            z7 = false;
                        }
                        z10 = z7;
                    } else {
                        z10 = false;
                    }
                    z11 = z18;
                    if ((j6 & 397352) != 0) {
                        z11 = false;
                    } else if (z4) {
                        z11 = true;
                    }
                    j7 = j6 & 394272;
                    if (j7 != 0) {
                        if (!z4) {
                            z9 = false;
                        }
                        if (j7 != 0) {
                            if (z9) {
                                j9 = 67108864;
                            } else {
                                j9 = 33554432;
                            }
                            j6 |= j9;
                        }
                        if (z9) {
                            i7 = 0;
                        } else {
                            i7 = 8;
                        }
                        i3 = i7;
                    } else {
                        i3 = 0;
                    }
                    j8 = j6;
                    if ((j8 & j4) != 0) {
                        com.facebook.appevents.c.z0(this.w, z3);
                    }
                    if ((j8 & 262144) != 0) {
                        in.swiggy.android.commonsui.bindingadapters.g.u0(this.w, true);
                        com.facebook.appevents.c.o0(this.y, this.J);
                        in.swiggy.android.commonsui.bindingadapters.g.u0(this.B, false);
                    }
                    if ((j8 & j3) != 0) {
                        in.swiggy.android.mvvm.bindingadapters.b.M0(this.w, qVar);
                    }
                    if ((j8 & 393216) != 0) {
                        SwiggyCommonRecyclerView swiggyCommonRecyclerView3 = this.w;
                        BusinessLine businessLine = BusinessLine.Instamart;
                        in.swiggy.android.mvvm.bindingadapters.b.K0(swiggyCommonRecyclerView3, map2, true, false, null, null, 0, 0, businessLine, false, null);
                        this.x.Z(wVar);
                        in.swiggy.android.commonsui.bindingadapters.g.o0(this.B, fVar2);
                        swiggyCommonRecyclerView2 = this.B;
                        WeakHashMap weakHashMap2 = in.swiggy.android.imPdp.i.f52766a;
                        swiggyCommonRecyclerView2.getClass();
                        weakHashMap = in.swiggy.android.imPdp.i.f52766a;
                        i1Var = (i1) weakHashMap.remove(swiggyCommonRecyclerView2);
                        if (i1Var != null) {
                            swiggyCommonRecyclerView2.p0(i1Var);
                        }
                        if (wVar == null) {
                            qVar3 = qVar2;
                        } else {
                            aVar2 = new com.github.rubensousa.gravitysnaphelper.a(1);
                            weakHashMap.put(swiggyCommonRecyclerView2, aVar2);
                            swiggyCommonRecyclerView2.l(aVar2);
                            qVar3 = qVar2;
                            androidx.core.view.z.a(swiggyCommonRecyclerView2, new in.swiggy.android.commonsui.utils.itemanimators.c(swiggyCommonRecyclerView2, swiggyCommonRecyclerView2, false, 2));
                            if (!swiggyCommonRecyclerView2.s) {
                                i4 = 0;
                                swiggyCommonRecyclerView2.addOnAttachStateChangeListener(new in.swiggy.android.imPdp.h(swiggyCommonRecyclerView2, swiggyCommonRecyclerView2, aVar2, 0));
                            } else if (weakHashMap.get(swiggyCommonRecyclerView2) == aVar2) {
                                weakHashMap.remove(swiggyCommonRecyclerView2);
                                swiggyCommonRecyclerView2.p0(aVar2);
                            }
                            in.swiggy.android.mvvm.bindingadapters.b.K0(this.B, map, true, false, null, null, 0, 0, businessLine, false, null);
                            this.C.Z(Boolean.valueOf(zD4));
                            this.E.Z(zVar);
                        }
                        i4 = 0;
                        in.swiggy.android.mvvm.bindingadapters.b.K0(this.B, map, true, false, null, null, 0, 0, businessLine, false, null);
                        this.C.Z(Boolean.valueOf(zD4));
                        this.E.Z(zVar);
                    } else {
                        qVar3 = qVar2;
                        i4 = 0;
                    }
                    if ((j8 & 394272) != 0) {
                        kotlin.jvm.internal.m.d(this.y, i3);
                    }
                    if ((j8 & 393249) != 0) {
                        com.facebook.appevents.c.z0(this.z, z10);
                    }
                    if ((j8 & 395264) != 0) {
                        com.facebook.appevents.c.z0(this.G, z);
                    }
                    if ((j8 & 393232) != 0) {
                        androidx.transition.o.B(this.H, str2, aVar, gVar);
                    }
                    if ((j8 & 393472) != 0) {
                        in.swiggy.android.imPdp.i.f(this.I, str);
                    }
                    if ((j8 & 458752) != 0 && z.p >= 11) {
                        this.A.setScaleX(f2);
                        this.A.setScaleY(f2);
                    }
                    if ((j8 & j5) != 0) {
                        this.A.setRadius(i2);
                    }
                    if ((j8 & 393220) != 0) {
                        in.swiggy.android.mvvm.bindingadapters.b.M0(this.B, qVar3);
                    }
                    if ((j8 & 393728) != 0) {
                        in.swiggy.android.mxn.bindingadapters.w.u(this.B, fVar3, z5);
                    }
                    if ((j8 & 397352) != 0) {
                        swiggyCommonRecyclerView = this.B;
                        WeakHashMap weakHashMap3 = in.swiggy.android.imPdp.i.f52766a;
                        swiggyCommonRecyclerView.getClass();
                        if (z11) {
                            int dimensionPixelSize = swiggyCommonRecyclerView.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_50dp);
                            if (iF < 0) {
                                i6 = i4;
                            } else {
                                i6 = iF;
                            }
                            i5 = i6 + dimensionPixelSize;
                        } else {
                            i5 = i4;
                        }
                        if (swiggyCommonRecyclerView.getPaddingBottom() != i5) {
                            swiggyCommonRecyclerView.setPadding(swiggyCommonRecyclerView.getPaddingLeft(), swiggyCommonRecyclerView.getPaddingTop(), swiggyCommonRecyclerView.getPaddingRight(), i5);
                        }
                    }
                    this.C.h();
                    this.E.h();
                    this.x.h();
                }
                z9 = z8;
                if ((j6 & 393249) != 0) {
                    if (!z4) {
                        z7 = false;
                    }
                    z10 = z7;
                } else {
                    z10 = false;
                }
                z11 = z18;
                if ((j6 & 397352) != 0) {
                    z11 = false;
                } else if (z4) {
                    z11 = true;
                }
                j7 = j6 & 394272;
                if (j7 != 0) {
                    if (!z4) {
                        z9 = false;
                    }
                    if (j7 != 0) {
                        if (z9) {
                            j9 = 67108864;
                        } else {
                            j9 = 33554432;
                        }
                        j6 |= j9;
                    }
                    if (z9) {
                        i7 = 0;
                    } else {
                        i7 = 8;
                    }
                    i3 = i7;
                } else {
                    i3 = 0;
                }
                j8 = j6;
                if ((j8 & j4) != 0) {
                    com.facebook.appevents.c.z0(this.w, z3);
                }
                if ((j8 & 262144) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.g.u0(this.w, true);
                    com.facebook.appevents.c.o0(this.y, this.J);
                    in.swiggy.android.commonsui.bindingadapters.g.u0(this.B, false);
                }
                if ((j8 & j3) != 0) {
                    in.swiggy.android.mvvm.bindingadapters.b.M0(this.w, qVar);
                }
                if ((j8 & 393216) != 0) {
                    SwiggyCommonRecyclerView swiggyCommonRecyclerView4 = this.w;
                    BusinessLine businessLine2 = BusinessLine.Instamart;
                    in.swiggy.android.mvvm.bindingadapters.b.K0(swiggyCommonRecyclerView4, map2, true, false, null, null, 0, 0, businessLine2, false, null);
                    this.x.Z(wVar);
                    in.swiggy.android.commonsui.bindingadapters.g.o0(this.B, fVar2);
                    swiggyCommonRecyclerView2 = this.B;
                    WeakHashMap weakHashMap4 = in.swiggy.android.imPdp.i.f52766a;
                    swiggyCommonRecyclerView2.getClass();
                    weakHashMap = in.swiggy.android.imPdp.i.f52766a;
                    i1Var = (i1) weakHashMap.remove(swiggyCommonRecyclerView2);
                    if (i1Var != null) {
                        swiggyCommonRecyclerView2.p0(i1Var);
                    }
                    if (wVar == null) {
                        qVar3 = qVar2;
                    } else {
                        aVar2 = new com.github.rubensousa.gravitysnaphelper.a(1);
                        weakHashMap.put(swiggyCommonRecyclerView2, aVar2);
                        swiggyCommonRecyclerView2.l(aVar2);
                        qVar3 = qVar2;
                        androidx.core.view.z.a(swiggyCommonRecyclerView2, new in.swiggy.android.commonsui.utils.itemanimators.c(swiggyCommonRecyclerView2, swiggyCommonRecyclerView2, false, 2));
                        if (!swiggyCommonRecyclerView2.s) {
                            i4 = 0;
                            swiggyCommonRecyclerView2.addOnAttachStateChangeListener(new in.swiggy.android.imPdp.h(swiggyCommonRecyclerView2, swiggyCommonRecyclerView2, aVar2, 0));
                        } else if (weakHashMap.get(swiggyCommonRecyclerView2) == aVar2) {
                            weakHashMap.remove(swiggyCommonRecyclerView2);
                            swiggyCommonRecyclerView2.p0(aVar2);
                        }
                        in.swiggy.android.mvvm.bindingadapters.b.K0(this.B, map, true, false, null, null, 0, 0, businessLine2, false, null);
                        this.C.Z(Boolean.valueOf(zD4));
                        this.E.Z(zVar);
                    }
                    i4 = 0;
                    in.swiggy.android.mvvm.bindingadapters.b.K0(this.B, map, true, false, null, null, 0, 0, businessLine2, false, null);
                    this.C.Z(Boolean.valueOf(zD4));
                    this.E.Z(zVar);
                } else {
                    qVar3 = qVar2;
                    i4 = 0;
                }
                if ((j8 & 394272) != 0) {
                    kotlin.jvm.internal.m.d(this.y, i3);
                }
                if ((j8 & 393249) != 0) {
                    com.facebook.appevents.c.z0(this.z, z10);
                }
                if ((j8 & 395264) != 0) {
                    com.facebook.appevents.c.z0(this.G, z);
                }
                if ((j8 & 393232) != 0) {
                    androidx.transition.o.B(this.H, str2, aVar, gVar);
                }
                if ((j8 & 393472) != 0) {
                    in.swiggy.android.imPdp.i.f(this.I, str);
                }
                if ((j8 & 458752) != 0) {
                    this.A.setScaleX(f2);
                    this.A.setScaleY(f2);
                }
                if ((j8 & j5) != 0) {
                    this.A.setRadius(i2);
                }
                if ((j8 & 393220) != 0) {
                    in.swiggy.android.mvvm.bindingadapters.b.M0(this.B, qVar3);
                }
                if ((j8 & 393728) != 0) {
                    in.swiggy.android.mxn.bindingadapters.w.u(this.B, fVar3, z5);
                }
                if ((j8 & 397352) != 0) {
                    swiggyCommonRecyclerView = this.B;
                    WeakHashMap weakHashMap5 = in.swiggy.android.imPdp.i.f52766a;
                    swiggyCommonRecyclerView.getClass();
                    if (z11) {
                        int dimensionPixelSize2 = swiggyCommonRecyclerView.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_50dp);
                        if (iF < 0) {
                            i6 = i4;
                        } else {
                            i6 = iF;
                        }
                        i5 = i6 + dimensionPixelSize2;
                    } else {
                        i5 = i4;
                    }
                    if (swiggyCommonRecyclerView.getPaddingBottom() != i5) {
                        swiggyCommonRecyclerView.setPadding(swiggyCommonRecyclerView.getPaddingLeft(), swiggyCommonRecyclerView.getPaddingTop(), swiggyCommonRecyclerView.getPaddingRight(), i5);
                    }
                }
                this.C.h();
                this.E.h();
                this.x.h();
            }
            z7 = z6;
            if ((j6 & 2097152) != 0) {
                if (wVar != null) {
                    observableBoolean = wVar.b5;
                } else {
                    observableBoolean = null;
                }
                z9 = z8;
                R(12, observableBoolean);
                if (observableBoolean != null) {
                }
                if ((j6 & 393249) != 0) {
                    if (!z4) {
                        z7 = false;
                    }
                    z10 = z7;
                } else {
                    z10 = false;
                }
                z11 = z18;
                if ((j6 & 397352) != 0) {
                    z11 = false;
                } else if (z4) {
                    z11 = true;
                }
                j7 = j6 & 394272;
                if (j7 != 0) {
                    if (!z4) {
                        z9 = false;
                    }
                    if (j7 != 0) {
                        if (z9) {
                            j9 = 67108864;
                        } else {
                            j9 = 33554432;
                        }
                        j6 |= j9;
                    }
                    if (z9) {
                        i7 = 0;
                    } else {
                        i7 = 8;
                    }
                    i3 = i7;
                } else {
                    i3 = 0;
                }
                j8 = j6;
                if ((j8 & j4) != 0) {
                    com.facebook.appevents.c.z0(this.w, z3);
                }
                if ((j8 & 262144) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.g.u0(this.w, true);
                    com.facebook.appevents.c.o0(this.y, this.J);
                    in.swiggy.android.commonsui.bindingadapters.g.u0(this.B, false);
                }
                if ((j8 & j3) != 0) {
                    in.swiggy.android.mvvm.bindingadapters.b.M0(this.w, qVar);
                }
                if ((j8 & 393216) != 0) {
                    SwiggyCommonRecyclerView swiggyCommonRecyclerView5 = this.w;
                    BusinessLine businessLine3 = BusinessLine.Instamart;
                    in.swiggy.android.mvvm.bindingadapters.b.K0(swiggyCommonRecyclerView5, map2, true, false, null, null, 0, 0, businessLine3, false, null);
                    this.x.Z(wVar);
                    in.swiggy.android.commonsui.bindingadapters.g.o0(this.B, fVar2);
                    swiggyCommonRecyclerView2 = this.B;
                    WeakHashMap weakHashMap6 = in.swiggy.android.imPdp.i.f52766a;
                    swiggyCommonRecyclerView2.getClass();
                    weakHashMap = in.swiggy.android.imPdp.i.f52766a;
                    i1Var = (i1) weakHashMap.remove(swiggyCommonRecyclerView2);
                    if (i1Var != null) {
                        swiggyCommonRecyclerView2.p0(i1Var);
                    }
                    if (wVar == null) {
                        qVar3 = qVar2;
                    } else {
                        aVar2 = new com.github.rubensousa.gravitysnaphelper.a(1);
                        weakHashMap.put(swiggyCommonRecyclerView2, aVar2);
                        swiggyCommonRecyclerView2.l(aVar2);
                        qVar3 = qVar2;
                        androidx.core.view.z.a(swiggyCommonRecyclerView2, new in.swiggy.android.commonsui.utils.itemanimators.c(swiggyCommonRecyclerView2, swiggyCommonRecyclerView2, false, 2));
                        if (!swiggyCommonRecyclerView2.s) {
                            i4 = 0;
                            swiggyCommonRecyclerView2.addOnAttachStateChangeListener(new in.swiggy.android.imPdp.h(swiggyCommonRecyclerView2, swiggyCommonRecyclerView2, aVar2, 0));
                        } else if (weakHashMap.get(swiggyCommonRecyclerView2) == aVar2) {
                            weakHashMap.remove(swiggyCommonRecyclerView2);
                            swiggyCommonRecyclerView2.p0(aVar2);
                        }
                        in.swiggy.android.mvvm.bindingadapters.b.K0(this.B, map, true, false, null, null, 0, 0, businessLine3, false, null);
                        this.C.Z(Boolean.valueOf(zD4));
                        this.E.Z(zVar);
                    }
                    i4 = 0;
                    in.swiggy.android.mvvm.bindingadapters.b.K0(this.B, map, true, false, null, null, 0, 0, businessLine3, false, null);
                    this.C.Z(Boolean.valueOf(zD4));
                    this.E.Z(zVar);
                } else {
                    qVar3 = qVar2;
                    i4 = 0;
                }
                if ((j8 & 394272) != 0) {
                    kotlin.jvm.internal.m.d(this.y, i3);
                }
                if ((j8 & 393249) != 0) {
                    com.facebook.appevents.c.z0(this.z, z10);
                }
                if ((j8 & 395264) != 0) {
                    com.facebook.appevents.c.z0(this.G, z);
                }
                if ((j8 & 393232) != 0) {
                    androidx.transition.o.B(this.H, str2, aVar, gVar);
                }
                if ((j8 & 393472) != 0) {
                    in.swiggy.android.imPdp.i.f(this.I, str);
                }
                if ((j8 & 458752) != 0) {
                    this.A.setScaleX(f2);
                    this.A.setScaleY(f2);
                }
                if ((j8 & j5) != 0) {
                    this.A.setRadius(i2);
                }
                if ((j8 & 393220) != 0) {
                    in.swiggy.android.mvvm.bindingadapters.b.M0(this.B, qVar3);
                }
                if ((j8 & 393728) != 0) {
                    in.swiggy.android.mxn.bindingadapters.w.u(this.B, fVar3, z5);
                }
                if ((j8 & 397352) != 0) {
                    swiggyCommonRecyclerView = this.B;
                    WeakHashMap weakHashMap7 = in.swiggy.android.imPdp.i.f52766a;
                    swiggyCommonRecyclerView.getClass();
                    if (z11) {
                        int dimensionPixelSize3 = swiggyCommonRecyclerView.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_50dp);
                        if (iF < 0) {
                            i6 = i4;
                        } else {
                            i6 = iF;
                        }
                        i5 = i6 + dimensionPixelSize3;
                    } else {
                        i5 = i4;
                    }
                    if (swiggyCommonRecyclerView.getPaddingBottom() != i5) {
                        swiggyCommonRecyclerView.setPadding(swiggyCommonRecyclerView.getPaddingLeft(), swiggyCommonRecyclerView.getPaddingTop(), swiggyCommonRecyclerView.getPaddingRight(), i5);
                    }
                }
                this.C.h();
                this.E.h();
                this.x.h();
            }
            z9 = z8;
            if ((j6 & 393249) != 0) {
                if (!z4) {
                    z7 = false;
                }
                z10 = z7;
            } else {
                z10 = false;
            }
            z11 = z18;
            if ((j6 & 397352) != 0) {
                z11 = false;
            } else if (z4) {
                z11 = true;
            }
            j7 = j6 & 394272;
            if (j7 != 0) {
                if (!z4) {
                    z9 = false;
                }
                if (j7 != 0) {
                    if (z9) {
                        j9 = 67108864;
                    } else {
                        j9 = 33554432;
                    }
                    j6 |= j9;
                }
                if (z9) {
                    i7 = 0;
                } else {
                    i7 = 8;
                }
                i3 = i7;
            } else {
                i3 = 0;
            }
            j8 = j6;
            if ((j8 & j4) != 0) {
                com.facebook.appevents.c.z0(this.w, z3);
            }
            if ((j8 & 262144) != 0) {
                in.swiggy.android.commonsui.bindingadapters.g.u0(this.w, true);
                com.facebook.appevents.c.o0(this.y, this.J);
                in.swiggy.android.commonsui.bindingadapters.g.u0(this.B, false);
            }
            if ((j8 & j3) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.M0(this.w, qVar);
            }
            if ((j8 & 393216) != 0) {
                SwiggyCommonRecyclerView swiggyCommonRecyclerView6 = this.w;
                BusinessLine businessLine4 = BusinessLine.Instamart;
                in.swiggy.android.mvvm.bindingadapters.b.K0(swiggyCommonRecyclerView6, map2, true, false, null, null, 0, 0, businessLine4, false, null);
                this.x.Z(wVar);
                in.swiggy.android.commonsui.bindingadapters.g.o0(this.B, fVar2);
                swiggyCommonRecyclerView2 = this.B;
                WeakHashMap weakHashMap8 = in.swiggy.android.imPdp.i.f52766a;
                swiggyCommonRecyclerView2.getClass();
                weakHashMap = in.swiggy.android.imPdp.i.f52766a;
                i1Var = (i1) weakHashMap.remove(swiggyCommonRecyclerView2);
                if (i1Var != null) {
                    swiggyCommonRecyclerView2.p0(i1Var);
                }
                if (wVar == null) {
                    qVar3 = qVar2;
                } else {
                    aVar2 = new com.github.rubensousa.gravitysnaphelper.a(1);
                    weakHashMap.put(swiggyCommonRecyclerView2, aVar2);
                    swiggyCommonRecyclerView2.l(aVar2);
                    qVar3 = qVar2;
                    androidx.core.view.z.a(swiggyCommonRecyclerView2, new in.swiggy.android.commonsui.utils.itemanimators.c(swiggyCommonRecyclerView2, swiggyCommonRecyclerView2, false, 2));
                    if (!swiggyCommonRecyclerView2.s) {
                        i4 = 0;
                        swiggyCommonRecyclerView2.addOnAttachStateChangeListener(new in.swiggy.android.imPdp.h(swiggyCommonRecyclerView2, swiggyCommonRecyclerView2, aVar2, 0));
                    } else if (weakHashMap.get(swiggyCommonRecyclerView2) == aVar2) {
                        weakHashMap.remove(swiggyCommonRecyclerView2);
                        swiggyCommonRecyclerView2.p0(aVar2);
                    }
                    in.swiggy.android.mvvm.bindingadapters.b.K0(this.B, map, true, false, null, null, 0, 0, businessLine4, false, null);
                    this.C.Z(Boolean.valueOf(zD4));
                    this.E.Z(zVar);
                }
                i4 = 0;
                in.swiggy.android.mvvm.bindingadapters.b.K0(this.B, map, true, false, null, null, 0, 0, businessLine4, false, null);
                this.C.Z(Boolean.valueOf(zD4));
                this.E.Z(zVar);
            } else {
                qVar3 = qVar2;
                i4 = 0;
            }
            if ((j8 & 394272) != 0) {
                kotlin.jvm.internal.m.d(this.y, i3);
            }
            if ((j8 & 393249) != 0) {
                com.facebook.appevents.c.z0(this.z, z10);
            }
            if ((j8 & 395264) != 0) {
                com.facebook.appevents.c.z0(this.G, z);
            }
            if ((j8 & 393232) != 0) {
                androidx.transition.o.B(this.H, str2, aVar, gVar);
            }
            if ((j8 & 393472) != 0) {
                in.swiggy.android.imPdp.i.f(this.I, str);
            }
            if ((j8 & 458752) != 0) {
                this.A.setScaleX(f2);
                this.A.setScaleY(f2);
            }
            if ((j8 & j5) != 0) {
                this.A.setRadius(i2);
            }
            if ((j8 & 393220) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.M0(this.B, qVar3);
            }
            if ((j8 & 393728) != 0) {
                in.swiggy.android.mxn.bindingadapters.w.u(this.B, fVar3, z5);
            }
            if ((j8 & 397352) != 0) {
                swiggyCommonRecyclerView = this.B;
                WeakHashMap weakHashMap9 = in.swiggy.android.imPdp.i.f52766a;
                swiggyCommonRecyclerView.getClass();
                if (z11) {
                    int dimensionPixelSize4 = swiggyCommonRecyclerView.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_50dp);
                    if (iF < 0) {
                        i6 = i4;
                    } else {
                        i6 = iF;
                    }
                    i5 = i6 + dimensionPixelSize4;
                } else {
                    i5 = i4;
                }
                if (swiggyCommonRecyclerView.getPaddingBottom() != i5) {
                    swiggyCommonRecyclerView.setPadding(swiggyCommonRecyclerView.getPaddingLeft(), swiggyCommonRecyclerView.getPaddingTop(), swiggyCommonRecyclerView.getPaddingRight(), i5);
                }
            }
            this.C.h();
            this.E.h();
            this.x.h();
        }
        fVar3 = fVar;
        z5 = z2;
        if ((j6 & 16777216) != 0) {
            if (wVar != null) {
                observableBoolean2 = wVar.Q2;
            } else {
                observableBoolean2 = null;
            }
            z7 = z6;
            R(10, observableBoolean2);
            if (observableBoolean2 != null) {
            }
            if ((j6 & 2097152) != 0) {
                if (wVar != null) {
                    observableBoolean = wVar.b5;
                } else {
                    observableBoolean = null;
                }
                z9 = z8;
                R(12, observableBoolean);
                if (observableBoolean != null) {
                }
                if ((j6 & 393249) != 0) {
                    if (!z4) {
                        z7 = false;
                    }
                    z10 = z7;
                } else {
                    z10 = false;
                }
                z11 = z18;
                if ((j6 & 397352) != 0) {
                    z11 = false;
                } else if (z4) {
                    z11 = true;
                }
                j7 = j6 & 394272;
                if (j7 != 0) {
                    if (!z4) {
                        z9 = false;
                    }
                    if (j7 != 0) {
                        if (z9) {
                            j9 = 67108864;
                        } else {
                            j9 = 33554432;
                        }
                        j6 |= j9;
                    }
                    if (z9) {
                        i7 = 0;
                    } else {
                        i7 = 8;
                    }
                    i3 = i7;
                } else {
                    i3 = 0;
                }
                j8 = j6;
                if ((j8 & j4) != 0) {
                    com.facebook.appevents.c.z0(this.w, z3);
                }
                if ((j8 & 262144) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.g.u0(this.w, true);
                    com.facebook.appevents.c.o0(this.y, this.J);
                    in.swiggy.android.commonsui.bindingadapters.g.u0(this.B, false);
                }
                if ((j8 & j3) != 0) {
                    in.swiggy.android.mvvm.bindingadapters.b.M0(this.w, qVar);
                }
                if ((j8 & 393216) != 0) {
                    SwiggyCommonRecyclerView swiggyCommonRecyclerView7 = this.w;
                    BusinessLine businessLine5 = BusinessLine.Instamart;
                    in.swiggy.android.mvvm.bindingadapters.b.K0(swiggyCommonRecyclerView7, map2, true, false, null, null, 0, 0, businessLine5, false, null);
                    this.x.Z(wVar);
                    in.swiggy.android.commonsui.bindingadapters.g.o0(this.B, fVar2);
                    swiggyCommonRecyclerView2 = this.B;
                    WeakHashMap weakHashMap10 = in.swiggy.android.imPdp.i.f52766a;
                    swiggyCommonRecyclerView2.getClass();
                    weakHashMap = in.swiggy.android.imPdp.i.f52766a;
                    i1Var = (i1) weakHashMap.remove(swiggyCommonRecyclerView2);
                    if (i1Var != null) {
                        swiggyCommonRecyclerView2.p0(i1Var);
                    }
                    if (wVar == null) {
                        qVar3 = qVar2;
                    } else {
                        aVar2 = new com.github.rubensousa.gravitysnaphelper.a(1);
                        weakHashMap.put(swiggyCommonRecyclerView2, aVar2);
                        swiggyCommonRecyclerView2.l(aVar2);
                        qVar3 = qVar2;
                        androidx.core.view.z.a(swiggyCommonRecyclerView2, new in.swiggy.android.commonsui.utils.itemanimators.c(swiggyCommonRecyclerView2, swiggyCommonRecyclerView2, false, 2));
                        if (!swiggyCommonRecyclerView2.s) {
                            i4 = 0;
                            swiggyCommonRecyclerView2.addOnAttachStateChangeListener(new in.swiggy.android.imPdp.h(swiggyCommonRecyclerView2, swiggyCommonRecyclerView2, aVar2, 0));
                        } else if (weakHashMap.get(swiggyCommonRecyclerView2) == aVar2) {
                            weakHashMap.remove(swiggyCommonRecyclerView2);
                            swiggyCommonRecyclerView2.p0(aVar2);
                        }
                        in.swiggy.android.mvvm.bindingadapters.b.K0(this.B, map, true, false, null, null, 0, 0, businessLine5, false, null);
                        this.C.Z(Boolean.valueOf(zD4));
                        this.E.Z(zVar);
                    }
                    i4 = 0;
                    in.swiggy.android.mvvm.bindingadapters.b.K0(this.B, map, true, false, null, null, 0, 0, businessLine5, false, null);
                    this.C.Z(Boolean.valueOf(zD4));
                    this.E.Z(zVar);
                } else {
                    qVar3 = qVar2;
                    i4 = 0;
                }
                if ((j8 & 394272) != 0) {
                    kotlin.jvm.internal.m.d(this.y, i3);
                }
                if ((j8 & 393249) != 0) {
                    com.facebook.appevents.c.z0(this.z, z10);
                }
                if ((j8 & 395264) != 0) {
                    com.facebook.appevents.c.z0(this.G, z);
                }
                if ((j8 & 393232) != 0) {
                    androidx.transition.o.B(this.H, str2, aVar, gVar);
                }
                if ((j8 & 393472) != 0) {
                    in.swiggy.android.imPdp.i.f(this.I, str);
                }
                if ((j8 & 458752) != 0) {
                    this.A.setScaleX(f2);
                    this.A.setScaleY(f2);
                }
                if ((j8 & j5) != 0) {
                    this.A.setRadius(i2);
                }
                if ((j8 & 393220) != 0) {
                    in.swiggy.android.mvvm.bindingadapters.b.M0(this.B, qVar3);
                }
                if ((j8 & 393728) != 0) {
                    in.swiggy.android.mxn.bindingadapters.w.u(this.B, fVar3, z5);
                }
                if ((j8 & 397352) != 0) {
                    swiggyCommonRecyclerView = this.B;
                    WeakHashMap weakHashMap11 = in.swiggy.android.imPdp.i.f52766a;
                    swiggyCommonRecyclerView.getClass();
                    if (z11) {
                        int dimensionPixelSize5 = swiggyCommonRecyclerView.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_50dp);
                        if (iF < 0) {
                            i6 = i4;
                        } else {
                            i6 = iF;
                        }
                        i5 = i6 + dimensionPixelSize5;
                    } else {
                        i5 = i4;
                    }
                    if (swiggyCommonRecyclerView.getPaddingBottom() != i5) {
                        swiggyCommonRecyclerView.setPadding(swiggyCommonRecyclerView.getPaddingLeft(), swiggyCommonRecyclerView.getPaddingTop(), swiggyCommonRecyclerView.getPaddingRight(), i5);
                    }
                }
                this.C.h();
                this.E.h();
                this.x.h();
            }
            z9 = z8;
            if ((j6 & 393249) != 0) {
                if (!z4) {
                    z7 = false;
                }
                z10 = z7;
            } else {
                z10 = false;
            }
            z11 = z18;
            if ((j6 & 397352) != 0) {
                z11 = false;
            } else if (z4) {
                z11 = true;
            }
            j7 = j6 & 394272;
            if (j7 != 0) {
                if (!z4) {
                    z9 = false;
                }
                if (j7 != 0) {
                    if (z9) {
                        j9 = 67108864;
                    } else {
                        j9 = 33554432;
                    }
                    j6 |= j9;
                }
                if (z9) {
                    i7 = 0;
                } else {
                    i7 = 8;
                }
                i3 = i7;
            } else {
                i3 = 0;
            }
            j8 = j6;
            if ((j8 & j4) != 0) {
                com.facebook.appevents.c.z0(this.w, z3);
            }
            if ((j8 & 262144) != 0) {
                in.swiggy.android.commonsui.bindingadapters.g.u0(this.w, true);
                com.facebook.appevents.c.o0(this.y, this.J);
                in.swiggy.android.commonsui.bindingadapters.g.u0(this.B, false);
            }
            if ((j8 & j3) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.M0(this.w, qVar);
            }
            if ((j8 & 393216) != 0) {
                SwiggyCommonRecyclerView swiggyCommonRecyclerView8 = this.w;
                BusinessLine businessLine6 = BusinessLine.Instamart;
                in.swiggy.android.mvvm.bindingadapters.b.K0(swiggyCommonRecyclerView8, map2, true, false, null, null, 0, 0, businessLine6, false, null);
                this.x.Z(wVar);
                in.swiggy.android.commonsui.bindingadapters.g.o0(this.B, fVar2);
                swiggyCommonRecyclerView2 = this.B;
                WeakHashMap weakHashMap12 = in.swiggy.android.imPdp.i.f52766a;
                swiggyCommonRecyclerView2.getClass();
                weakHashMap = in.swiggy.android.imPdp.i.f52766a;
                i1Var = (i1) weakHashMap.remove(swiggyCommonRecyclerView2);
                if (i1Var != null) {
                    swiggyCommonRecyclerView2.p0(i1Var);
                }
                if (wVar == null) {
                    qVar3 = qVar2;
                } else {
                    aVar2 = new com.github.rubensousa.gravitysnaphelper.a(1);
                    weakHashMap.put(swiggyCommonRecyclerView2, aVar2);
                    swiggyCommonRecyclerView2.l(aVar2);
                    qVar3 = qVar2;
                    androidx.core.view.z.a(swiggyCommonRecyclerView2, new in.swiggy.android.commonsui.utils.itemanimators.c(swiggyCommonRecyclerView2, swiggyCommonRecyclerView2, false, 2));
                    if (!swiggyCommonRecyclerView2.s) {
                        i4 = 0;
                        swiggyCommonRecyclerView2.addOnAttachStateChangeListener(new in.swiggy.android.imPdp.h(swiggyCommonRecyclerView2, swiggyCommonRecyclerView2, aVar2, 0));
                    } else if (weakHashMap.get(swiggyCommonRecyclerView2) == aVar2) {
                        weakHashMap.remove(swiggyCommonRecyclerView2);
                        swiggyCommonRecyclerView2.p0(aVar2);
                    }
                    in.swiggy.android.mvvm.bindingadapters.b.K0(this.B, map, true, false, null, null, 0, 0, businessLine6, false, null);
                    this.C.Z(Boolean.valueOf(zD4));
                    this.E.Z(zVar);
                }
                i4 = 0;
                in.swiggy.android.mvvm.bindingadapters.b.K0(this.B, map, true, false, null, null, 0, 0, businessLine6, false, null);
                this.C.Z(Boolean.valueOf(zD4));
                this.E.Z(zVar);
            } else {
                qVar3 = qVar2;
                i4 = 0;
            }
            if ((j8 & 394272) != 0) {
                kotlin.jvm.internal.m.d(this.y, i3);
            }
            if ((j8 & 393249) != 0) {
                com.facebook.appevents.c.z0(this.z, z10);
            }
            if ((j8 & 395264) != 0) {
                com.facebook.appevents.c.z0(this.G, z);
            }
            if ((j8 & 393232) != 0) {
                androidx.transition.o.B(this.H, str2, aVar, gVar);
            }
            if ((j8 & 393472) != 0) {
                in.swiggy.android.imPdp.i.f(this.I, str);
            }
            if ((j8 & 458752) != 0) {
                this.A.setScaleX(f2);
                this.A.setScaleY(f2);
            }
            if ((j8 & j5) != 0) {
                this.A.setRadius(i2);
            }
            if ((j8 & 393220) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.M0(this.B, qVar3);
            }
            if ((j8 & 393728) != 0) {
                in.swiggy.android.mxn.bindingadapters.w.u(this.B, fVar3, z5);
            }
            if ((j8 & 397352) != 0) {
                swiggyCommonRecyclerView = this.B;
                WeakHashMap weakHashMap13 = in.swiggy.android.imPdp.i.f52766a;
                swiggyCommonRecyclerView.getClass();
                if (z11) {
                    int dimensionPixelSize6 = swiggyCommonRecyclerView.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_50dp);
                    if (iF < 0) {
                        i6 = i4;
                    } else {
                        i6 = iF;
                    }
                    i5 = i6 + dimensionPixelSize6;
                } else {
                    i5 = i4;
                }
                if (swiggyCommonRecyclerView.getPaddingBottom() != i5) {
                    swiggyCommonRecyclerView.setPadding(swiggyCommonRecyclerView.getPaddingLeft(), swiggyCommonRecyclerView.getPaddingTop(), swiggyCommonRecyclerView.getPaddingRight(), i5);
                }
            }
            this.C.h();
            this.E.h();
            this.x.h();
        }
        z7 = z6;
        if ((j6 & 2097152) != 0) {
            if (wVar != null) {
                observableBoolean = wVar.b5;
            } else {
                observableBoolean = null;
            }
            z9 = z8;
            R(12, observableBoolean);
            if (observableBoolean != null) {
            }
            if ((j6 & 393249) != 0) {
                if (!z4) {
                    z7 = false;
                }
                z10 = z7;
            } else {
                z10 = false;
            }
            z11 = z18;
            if ((j6 & 397352) != 0) {
                z11 = false;
            } else if (z4) {
                z11 = true;
            }
            j7 = j6 & 394272;
            if (j7 != 0) {
                if (!z4) {
                    z9 = false;
                }
                if (j7 != 0) {
                    if (z9) {
                        j9 = 67108864;
                    } else {
                        j9 = 33554432;
                    }
                    j6 |= j9;
                }
                if (z9) {
                    i7 = 0;
                } else {
                    i7 = 8;
                }
                i3 = i7;
            } else {
                i3 = 0;
            }
            j8 = j6;
            if ((j8 & j4) != 0) {
                com.facebook.appevents.c.z0(this.w, z3);
            }
            if ((j8 & 262144) != 0) {
                in.swiggy.android.commonsui.bindingadapters.g.u0(this.w, true);
                com.facebook.appevents.c.o0(this.y, this.J);
                in.swiggy.android.commonsui.bindingadapters.g.u0(this.B, false);
            }
            if ((j8 & j3) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.M0(this.w, qVar);
            }
            if ((j8 & 393216) != 0) {
                SwiggyCommonRecyclerView swiggyCommonRecyclerView9 = this.w;
                BusinessLine businessLine7 = BusinessLine.Instamart;
                in.swiggy.android.mvvm.bindingadapters.b.K0(swiggyCommonRecyclerView9, map2, true, false, null, null, 0, 0, businessLine7, false, null);
                this.x.Z(wVar);
                in.swiggy.android.commonsui.bindingadapters.g.o0(this.B, fVar2);
                swiggyCommonRecyclerView2 = this.B;
                WeakHashMap weakHashMap14 = in.swiggy.android.imPdp.i.f52766a;
                swiggyCommonRecyclerView2.getClass();
                weakHashMap = in.swiggy.android.imPdp.i.f52766a;
                i1Var = (i1) weakHashMap.remove(swiggyCommonRecyclerView2);
                if (i1Var != null) {
                    swiggyCommonRecyclerView2.p0(i1Var);
                }
                if (wVar == null) {
                    qVar3 = qVar2;
                } else {
                    aVar2 = new com.github.rubensousa.gravitysnaphelper.a(1);
                    weakHashMap.put(swiggyCommonRecyclerView2, aVar2);
                    swiggyCommonRecyclerView2.l(aVar2);
                    qVar3 = qVar2;
                    androidx.core.view.z.a(swiggyCommonRecyclerView2, new in.swiggy.android.commonsui.utils.itemanimators.c(swiggyCommonRecyclerView2, swiggyCommonRecyclerView2, false, 2));
                    if (!swiggyCommonRecyclerView2.s) {
                        i4 = 0;
                        swiggyCommonRecyclerView2.addOnAttachStateChangeListener(new in.swiggy.android.imPdp.h(swiggyCommonRecyclerView2, swiggyCommonRecyclerView2, aVar2, 0));
                    } else if (weakHashMap.get(swiggyCommonRecyclerView2) == aVar2) {
                        weakHashMap.remove(swiggyCommonRecyclerView2);
                        swiggyCommonRecyclerView2.p0(aVar2);
                    }
                    in.swiggy.android.mvvm.bindingadapters.b.K0(this.B, map, true, false, null, null, 0, 0, businessLine7, false, null);
                    this.C.Z(Boolean.valueOf(zD4));
                    this.E.Z(zVar);
                }
                i4 = 0;
                in.swiggy.android.mvvm.bindingadapters.b.K0(this.B, map, true, false, null, null, 0, 0, businessLine7, false, null);
                this.C.Z(Boolean.valueOf(zD4));
                this.E.Z(zVar);
            } else {
                qVar3 = qVar2;
                i4 = 0;
            }
            if ((j8 & 394272) != 0) {
                kotlin.jvm.internal.m.d(this.y, i3);
            }
            if ((j8 & 393249) != 0) {
                com.facebook.appevents.c.z0(this.z, z10);
            }
            if ((j8 & 395264) != 0) {
                com.facebook.appevents.c.z0(this.G, z);
            }
            if ((j8 & 393232) != 0) {
                androidx.transition.o.B(this.H, str2, aVar, gVar);
            }
            if ((j8 & 393472) != 0) {
                in.swiggy.android.imPdp.i.f(this.I, str);
            }
            if ((j8 & 458752) != 0) {
                this.A.setScaleX(f2);
                this.A.setScaleY(f2);
            }
            if ((j8 & j5) != 0) {
                this.A.setRadius(i2);
            }
            if ((j8 & 393220) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.M0(this.B, qVar3);
            }
            if ((j8 & 393728) != 0) {
                in.swiggy.android.mxn.bindingadapters.w.u(this.B, fVar3, z5);
            }
            if ((j8 & 397352) != 0) {
                swiggyCommonRecyclerView = this.B;
                WeakHashMap weakHashMap15 = in.swiggy.android.imPdp.i.f52766a;
                swiggyCommonRecyclerView.getClass();
                if (z11) {
                    int dimensionPixelSize7 = swiggyCommonRecyclerView.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_50dp);
                    if (iF < 0) {
                        i6 = i4;
                    } else {
                        i6 = iF;
                    }
                    i5 = i6 + dimensionPixelSize7;
                } else {
                    i5 = i4;
                }
                if (swiggyCommonRecyclerView.getPaddingBottom() != i5) {
                    swiggyCommonRecyclerView.setPadding(swiggyCommonRecyclerView.getPaddingLeft(), swiggyCommonRecyclerView.getPaddingTop(), swiggyCommonRecyclerView.getPaddingRight(), i5);
                }
            }
            this.C.h();
            this.E.h();
            this.x.h();
        }
        z9 = z8;
        if ((j6 & 393249) != 0) {
            if (!z4) {
                z7 = false;
            }
            z10 = z7;
        } else {
            z10 = false;
        }
        z11 = z18;
        if ((j6 & 397352) != 0) {
            z11 = false;
        } else if (z4) {
            z11 = true;
        }
        j7 = j6 & 394272;
        if (j7 != 0) {
            if (!z4) {
                z9 = false;
            }
            if (j7 != 0) {
                if (z9) {
                    j9 = 67108864;
                } else {
                    j9 = 33554432;
                }
                j6 |= j9;
            }
            if (z9) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            i3 = i7;
        } else {
            i3 = 0;
        }
        j8 = j6;
        if ((j8 & j4) != 0) {
            com.facebook.appevents.c.z0(this.w, z3);
        }
        if ((j8 & 262144) != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.u0(this.w, true);
            com.facebook.appevents.c.o0(this.y, this.J);
            in.swiggy.android.commonsui.bindingadapters.g.u0(this.B, false);
        }
        if ((j8 & j3) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.w, qVar);
        }
        if ((j8 & 393216) != 0) {
            SwiggyCommonRecyclerView swiggyCommonRecyclerView10 = this.w;
            BusinessLine businessLine8 = BusinessLine.Instamart;
            in.swiggy.android.mvvm.bindingadapters.b.K0(swiggyCommonRecyclerView10, map2, true, false, null, null, 0, 0, businessLine8, false, null);
            this.x.Z(wVar);
            in.swiggy.android.commonsui.bindingadapters.g.o0(this.B, fVar2);
            swiggyCommonRecyclerView2 = this.B;
            WeakHashMap weakHashMap16 = in.swiggy.android.imPdp.i.f52766a;
            swiggyCommonRecyclerView2.getClass();
            weakHashMap = in.swiggy.android.imPdp.i.f52766a;
            i1Var = (i1) weakHashMap.remove(swiggyCommonRecyclerView2);
            if (i1Var != null) {
                swiggyCommonRecyclerView2.p0(i1Var);
            }
            if (wVar == null) {
                qVar3 = qVar2;
            } else {
                aVar2 = new com.github.rubensousa.gravitysnaphelper.a(1);
                weakHashMap.put(swiggyCommonRecyclerView2, aVar2);
                swiggyCommonRecyclerView2.l(aVar2);
                qVar3 = qVar2;
                androidx.core.view.z.a(swiggyCommonRecyclerView2, new in.swiggy.android.commonsui.utils.itemanimators.c(swiggyCommonRecyclerView2, swiggyCommonRecyclerView2, false, 2));
                if (!swiggyCommonRecyclerView2.s) {
                    i4 = 0;
                    swiggyCommonRecyclerView2.addOnAttachStateChangeListener(new in.swiggy.android.imPdp.h(swiggyCommonRecyclerView2, swiggyCommonRecyclerView2, aVar2, 0));
                } else if (weakHashMap.get(swiggyCommonRecyclerView2) == aVar2) {
                    weakHashMap.remove(swiggyCommonRecyclerView2);
                    swiggyCommonRecyclerView2.p0(aVar2);
                }
                in.swiggy.android.mvvm.bindingadapters.b.K0(this.B, map, true, false, null, null, 0, 0, businessLine8, false, null);
                this.C.Z(Boolean.valueOf(zD4));
                this.E.Z(zVar);
            }
            i4 = 0;
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.B, map, true, false, null, null, 0, 0, businessLine8, false, null);
            this.C.Z(Boolean.valueOf(zD4));
            this.E.Z(zVar);
        } else {
            qVar3 = qVar2;
            i4 = 0;
        }
        if ((j8 & 394272) != 0) {
            kotlin.jvm.internal.m.d(this.y, i3);
        }
        if ((j8 & 393249) != 0) {
            com.facebook.appevents.c.z0(this.z, z10);
        }
        if ((j8 & 395264) != 0) {
            com.facebook.appevents.c.z0(this.G, z);
        }
        if ((j8 & 393232) != 0) {
            androidx.transition.o.B(this.H, str2, aVar, gVar);
        }
        if ((j8 & 393472) != 0) {
            in.swiggy.android.imPdp.i.f(this.I, str);
        }
        if ((j8 & 458752) != 0) {
            this.A.setScaleX(f2);
            this.A.setScaleY(f2);
        }
        if ((j8 & j5) != 0) {
            this.A.setRadius(i2);
        }
        if ((j8 & 393220) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.B, qVar3);
        }
        if ((j8 & 393728) != 0) {
            in.swiggy.android.mxn.bindingadapters.w.u(this.B, fVar3, z5);
        }
        if ((j8 & 397352) != 0) {
            swiggyCommonRecyclerView = this.B;
            WeakHashMap weakHashMap17 = in.swiggy.android.imPdp.i.f52766a;
            swiggyCommonRecyclerView.getClass();
            if (z11) {
                int dimensionPixelSize8 = swiggyCommonRecyclerView.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_50dp);
                if (iF < 0) {
                    i6 = i4;
                } else {
                    i6 = iF;
                }
                i5 = i6 + dimensionPixelSize8;
            } else {
                i5 = i4;
            }
            if (swiggyCommonRecyclerView.getPaddingBottom() != i5) {
                swiggyCommonRecyclerView.setPadding(swiggyCommonRecyclerView.getPaddingLeft(), swiggyCommonRecyclerView.getPaddingTop(), swiggyCommonRecyclerView.getPaddingRight(), i5);
            }
        }
        this.C.h();
        this.E.h();
        this.x.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.K != 0) {
                    return true;
                }
                return this.C.p() || this.E.p() || this.x.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.K = 262144L;
        }
        this.C.t();
        this.E.t();
        this.x.t();
        C();
    }
}
