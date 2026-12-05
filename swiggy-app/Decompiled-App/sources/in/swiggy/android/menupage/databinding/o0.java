package in.swiggy.android.menupage.databinding;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.view.SwiggyEditText;
import java.util.HashMap;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final class o0 extends n0 {
    public static final SparseIntArray P;
    public final RecyclerView L;
    public in.swiggy.android.imshoppinglist.shoppingListV2.popup.g M;
    public final in.swiggy.android.imshoppinglist.databinding.f N;
    public long O;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        P = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menupage.i.dot, 13);
        sparseIntArray.put(in.swiggy.android.menupage.i.layout_search_query, 14);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public o0(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 15, null, P);
        super(gVar, view, (MaterialCardView) objArrX[4], (ConstraintLayout) objArrX[0], (View) objArrX[9], (DlsIcon) objArrX[10], (DlsTextView) objArrX[12], (DlsTextView) objArrX[2], (LinearLayout) objArrX[1], (DlsTextView) objArrX[3], (SwiggyEditText) objArrX[6], (AppCompatImageView) objArrX[5], (AppCompatImageView) objArrX[7], (AppCompatImageView) objArrX[8]);
        this.N = new in.swiggy.android.imshoppinglist.databinding.f(this, 2);
        this.O = -1L;
        this.w.setTag(null);
        RecyclerView recyclerView = (RecyclerView) objArrX[11];
        this.L = recyclerView;
        recyclerView.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        this.z.setTag(null);
        this.A.setTag(null);
        this.B.setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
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
                    this.O |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 131072;
                    break;
                }
                return true;
            case 18:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 262144;
                    break;
                }
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 524288;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            a0((in.swiggy.android.menupage.viewmodel.v) obj);
            return true;
        }
        if (222 != i2) {
            return false;
        }
        Z((in.swiggy.android.menupage.viewmodel.s) obj);
        return true;
    }

    @Override // in.swiggy.android.menupage.databinding.n0
    public final void Z(in.swiggy.android.menupage.viewmodel.s sVar) {
        R(19, sVar);
        this.I = sVar;
        synchronized (this) {
            this.O |= 524288;
        }
        c(222);
        C();
    }

    @Override // in.swiggy.android.menupage.databinding.n0
    public final void a0(in.swiggy.android.menupage.viewmodel.v vVar) {
        this.J = vVar;
        synchronized (this) {
            this.O |= FileUtils.ONE_MB;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x017a  */
    /* JADX WARN: Code duplicated, block: B:102:0x017f  */
    /* JADX WARN: Code duplicated, block: B:104:0x0183  */
    /* JADX WARN: Code duplicated, block: B:107:0x018d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0191  */
    /* JADX WARN: Code duplicated, block: B:111:0x0198  */
    /* JADX WARN: Code duplicated, block: B:114:0x019f  */
    /* JADX WARN: Code duplicated, block: B:115:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:119:0x01ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x01af  */
    /* JADX WARN: Code duplicated, block: B:122:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:125:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:126:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:130:0x01c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:131:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:133:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:136:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:137:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:141:0x01e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:142:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:144:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:147:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:149:0x021f  */
    /* JADX WARN: Code duplicated, block: B:187:0x02fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:188:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:190:0x0304  */
    /* JADX WARN: Code duplicated, block: B:193:0x030b  */
    /* JADX WARN: Code duplicated, block: B:195:0x0310  */
    /* JADX WARN: Code duplicated, block: B:198:0x0319  */
    /* JADX WARN: Code duplicated, block: B:199:0x031c  */
    /* JADX WARN: Code duplicated, block: B:201:0x031f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:202:0x0321  */
    /* JADX WARN: Code duplicated, block: B:204:0x0327  */
    /* JADX WARN: Code duplicated, block: B:205:0x032f  */
    /* JADX WARN: Code duplicated, block: B:208:0x033c  */
    /* JADX WARN: Code duplicated, block: B:20:0x006d  */
    /* JADX WARN: Code duplicated, block: B:210:0x0340  */
    /* JADX WARN: Code duplicated, block: B:212:0x0345  */
    /* JADX WARN: Code duplicated, block: B:215:0x034e  */
    /* JADX WARN: Code duplicated, block: B:216:0x0351  */
    /* JADX WARN: Code duplicated, block: B:219:0x0358 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:220:0x035a  */
    /* JADX WARN: Code duplicated, block: B:221:0x035d  */
    /* JADX WARN: Code duplicated, block: B:223:0x0376  */
    /* JADX WARN: Code duplicated, block: B:254:0x03ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:256:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:258:0x03f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:259:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:260:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:261:0x0400  */
    /* JADX WARN: Code duplicated, block: B:266:0x040a  */
    /* JADX WARN: Code duplicated, block: B:269:0x0415 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:270:0x0417  */
    /* JADX WARN: Code duplicated, block: B:272:0x041e  */
    /* JADX WARN: Code duplicated, block: B:275:0x0426  */
    /* JADX WARN: Code duplicated, block: B:277:0x042b  */
    /* JADX WARN: Code duplicated, block: B:280:0x0434  */
    /* JADX WARN: Code duplicated, block: B:281:0x0437  */
    /* JADX WARN: Code duplicated, block: B:283:0x043a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:284:0x043c  */
    /* JADX WARN: Code duplicated, block: B:286:0x0444  */
    /* JADX WARN: Code duplicated, block: B:287:0x0447  */
    /* JADX WARN: Code duplicated, block: B:290:0x0452 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:291:0x0454  */
    /* JADX WARN: Code duplicated, block: B:293:0x0459  */
    /* JADX WARN: Code duplicated, block: B:296:0x0462  */
    /* JADX WARN: Code duplicated, block: B:297:0x0465  */
    /* JADX WARN: Code duplicated, block: B:299:0x0468 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:300:0x046a  */
    /* JADX WARN: Code duplicated, block: B:302:0x0470  */
    /* JADX WARN: Code duplicated, block: B:305:0x0478  */
    /* JADX WARN: Code duplicated, block: B:307:0x0483  */
    /* JADX WARN: Code duplicated, block: B:308:0x048a  */
    /* JADX WARN: Code duplicated, block: B:311:0x0494 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:312:0x0496  */
    /* JADX WARN: Code duplicated, block: B:313:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:316:0x04ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:318:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:321:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:324:0x04da  */
    /* JADX WARN: Code duplicated, block: B:326:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:329:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:332:0x0512  */
    /* JADX WARN: Code duplicated, block: B:335:0x0522  */
    /* JADX WARN: Code duplicated, block: B:336:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:339:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:342:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:344:0x05d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:345:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:347:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:349:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:350:0x05f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:351:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:352:0x060e  */
    /* JADX WARN: Code duplicated, block: B:355:0x0619  */
    /* JADX WARN: Code duplicated, block: B:358:0x062b  */
    /* JADX WARN: Code duplicated, block: B:361:0x0638  */
    /* JADX WARN: Code duplicated, block: B:364:0x0645  */
    /* JADX WARN: Code duplicated, block: B:367:0x0652  */
    /* JADX WARN: Code duplicated, block: B:370:0x065f  */
    /* JADX WARN: Code duplicated, block: B:373:0x066c  */
    /* JADX WARN: Code duplicated, block: B:376:0x0685  */
    /* JADX WARN: Code duplicated, block: B:379:0x0692  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:381:0x069b  */
    /* JADX WARN: Code duplicated, block: B:383:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:390:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0150 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x0152  */
    /* JADX WARN: Code duplicated, block: B:87:0x0157  */
    /* JADX WARN: Code duplicated, block: B:90:0x015f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0162  */
    /* JADX WARN: Code duplicated, block: B:95:0x016b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x016d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0172  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        int i2;
        HashMap map;
        long j3;
        boolean z;
        boolean z2;
        boolean z3;
        in.swiggy.android.imshoppinglist.shoppingListV2.popup.g gVar;
        in.swiggy.android.menupage.viewmodel.t tVar;
        String str;
        in.swiggy.android.listingkit.c cVar;
        ObservableArrayList observableArrayList;
        int i3;
        in.swiggy.android.menupage.viewmodel.t tVar2;
        in.swiggy.android.commonsui.analytics.d dVar;
        in.swiggy.android.listingkit.f fVar;
        boolean z4;
        boolean z5;
        String str2;
        String str3;
        String str4;
        String str5;
        int i4;
        boolean z6;
        String str6;
        float f2;
        boolean z7;
        int i5;
        in.swiggy.android.mvvm.viewmodels.k kVar;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        in.swiggy.android.mvvm.viewmodels.k kVar2;
        boolean z13;
        long j4;
        long j5;
        in.swiggy.android.mvvm.viewmodels.k kVar3;
        boolean z14;
        long j6;
        float dimension;
        long j7;
        float f3;
        int i6;
        int i7;
        SwiggyEditText swiggyEditText;
        ConstraintLayout constraintLayout;
        Animation animationLoadAnimation;
        ObservableBoolean observableBoolean;
        boolean z15;
        RecyclerView recyclerView;
        Resources resources;
        int i8;
        long j8;
        in.swiggy.android.mvvm.viewmodels.k kVar4;
        ObservableBoolean observableBoolean2;
        int iN;
        boolean z16;
        boolean z17;
        long j9;
        float f4;
        in.swiggy.android.mvvm.viewmodels.k kVar5;
        boolean z18;
        ObservableBoolean observableBoolean3;
        boolean z19;
        in.swiggy.android.mvvm.viewmodels.k kVar6;
        ObservableBoolean observableBoolean4;
        boolean z20;
        in.swiggy.android.menupage.viewmodel.t tVar3;
        in.swiggy.android.listingkit.f fVar2;
        in.swiggy.android.menupage.viewmodel.t tVar4;
        in.swiggy.android.imshoppinglist.shoppingListV2.popup.g gVar2;
        String str7;
        String str8;
        boolean z21;
        String string;
        String str9;
        boolean z22;
        ObservableArrayList observableArrayList2;
        boolean z23;
        int i9;
        int i10;
        boolean z24;
        boolean z25;
        boolean z26;
        ObservableField observableField;
        ObservableBoolean observableBoolean5;
        ObservableBoolean observableBoolean6;
        ObservableInt observableInt;
        boolean zIsEmpty;
        ObservableBoolean observableBoolean7;
        synchronized (this) {
            j2 = this.O;
            this.O = 0L;
        }
        in.swiggy.android.menupage.viewmodel.v vVar = this.J;
        in.swiggy.android.menupage.viewmodel.s sVar = this.I;
        if ((j2 & 2097152) != 0) {
            HashMap map2 = (HashMap) in.swiggy.android.menupage.provider.f.f56531d.getF87262a();
            i2 = in.swiggy.android.dls.f.textAppearanceBody2Regular;
            map = map2;
        } else {
            i2 = 0;
            map = null;
        }
        if ((3449311 & j2) != 0) {
            if ((j2 & 3145729) == 0) {
                i4 = 0;
            } else {
                ObservableInt observableInt2 = vVar != null ? vVar.L : null;
                R(0, observableInt2);
                if (observableInt2 != null) {
                    i4 = observableInt2.b;
                } else {
                    i4 = 0;
                }
            }
            if ((j2 & 3145728) == 0 || vVar == null) {
                tVar3 = null;
                dVar = null;
                fVar2 = null;
                tVar4 = null;
                cVar = null;
                gVar2 = null;
            } else {
                dVar = (in.swiggy.android.commonsui.analytics.d) vVar.P.getF87262a();
                tVar4 = vVar.Y;
                fVar2 = (in.swiggy.android.listingkit.f) vVar.O.getF87262a();
                tVar3 = vVar.X;
                cVar = vVar.u;
                gVar2 = this.M;
                if (gVar2 == null) {
                    gVar2 = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(16);
                    this.M = gVar2;
                }
                gVar2.b = vVar;
            }
            if ((j2 & 3145730) == 0) {
                str7 = null;
            } else {
                ObservableField observableField2 = vVar != null ? vVar.D : null;
                R(1, observableField2);
                if (observableField2 != null) {
                    str7 = (String) observableField2.e();
                } else {
                    str7 = null;
                }
            }
            if ((j2 & 3145732) != 0) {
                ObservableField observableField3 = vVar != null ? vVar.y : null;
                j3 = j2;
                R(2, observableField3);
                str8 = observableField3 != null ? (String) observableField3.e() : null;
                int length = str8 != null ? str8.length() : 0;
                z6 = length == 0;
                z21 = length > 0;
            } else {
                j3 = j2;
                str8 = null;
                z21 = false;
                z6 = false;
            }
            if ((j3 & 3145736) != 0) {
                ObservableField observableField4 = vVar != null ? vVar.C : null;
                R(3, observableField4);
                string = this.B.getResources().getString(in.swiggy.android.menupage.k.restaurant_menu_search_title_v4, observableField4 != null ? (String) observableField4.e() : null);
            } else {
                string = null;
            }
            if ((j3 & 3145744) != 0) {
                ObservableField observableField5 = vVar != null ? vVar.E : null;
                R(4, observableField5);
                str9 = observableField5 != null ? (String) observableField5.e() : null;
                if ((j3 & 3145792) != 0) {
                    if (vVar != null) {
                        observableBoolean7 = vVar.B;
                    } else {
                        observableBoolean7 = null;
                    }
                    str5 = string;
                    R(6, observableBoolean7);
                    z5 = observableBoolean7 != null ? observableBoolean7.b : false;
                    if ((j3 & 3145856) != 0) {
                        if (vVar != null) {
                            observableArrayList2 = vVar.z;
                        } else {
                            observableArrayList2 = null;
                        }
                        T(7, observableArrayList2);
                        if (observableArrayList2 != null) {
                            zIsEmpty = observableArrayList2.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        z22 = !zIsEmpty;
                    } else {
                        z22 = false;
                        observableArrayList2 = null;
                    }
                    if ((j3 & 3145984) != 0) {
                        z23 = z22;
                        if (vVar != null) {
                            observableInt = vVar.G;
                        } else {
                            observableInt = null;
                        }
                        str = str9;
                        R(8, observableInt);
                        i9 = observableInt != null ? observableInt.b : 0;
                        if ((j3 & 3153920) != 0) {
                            if (vVar != null) {
                                observableBoolean6 = vVar.F;
                            } else {
                                observableBoolean6 = null;
                            }
                            i10 = i9;
                            R(13, observableBoolean6);
                            z24 = observableBoolean6 != null ? observableBoolean6.b : false;
                            if ((j3 & 3178496) != 0) {
                                if (vVar != null) {
                                    observableBoolean5 = vVar.J;
                                } else {
                                    observableBoolean5 = null;
                                }
                                z2 = z24;
                                R(15, observableBoolean5);
                                z25 = observableBoolean5 != null ? observableBoolean5.b : false;
                                if ((j3 & 3407872) != 0) {
                                    if (vVar != null) {
                                        observableField = vVar.H;
                                    } else {
                                        observableField = null;
                                    }
                                    z26 = z25;
                                    R(18, observableField);
                                    if (observableField != null) {
                                        str3 = (String) observableField.e();
                                        z = z26;
                                    }
                                    tVar2 = tVar3;
                                    gVar = gVar2;
                                    fVar = fVar2;
                                    observableArrayList = observableArrayList2;
                                    z3 = z23;
                                    str4 = str7;
                                    str2 = str8;
                                    z4 = z21;
                                    tVar = tVar4;
                                    i3 = i10;
                                } else {
                                    z26 = z25;
                                }
                                z = z26;
                                str3 = null;
                                tVar2 = tVar3;
                                gVar = gVar2;
                                fVar = fVar2;
                                observableArrayList = observableArrayList2;
                                z3 = z23;
                                str4 = str7;
                                str2 = str8;
                                z4 = z21;
                                tVar = tVar4;
                                i3 = i10;
                            } else {
                                z2 = z24;
                            }
                            if ((j3 & 3407872) != 0) {
                                if (vVar != null) {
                                    observableField = vVar.H;
                                } else {
                                    observableField = null;
                                }
                                z26 = z25;
                                R(18, observableField);
                                if (observableField != null) {
                                    str3 = (String) observableField.e();
                                    z = z26;
                                }
                                tVar2 = tVar3;
                                gVar = gVar2;
                                fVar = fVar2;
                                observableArrayList = observableArrayList2;
                                z3 = z23;
                                str4 = str7;
                                str2 = str8;
                                z4 = z21;
                                tVar = tVar4;
                                i3 = i10;
                            } else {
                                z26 = z25;
                            }
                            z = z26;
                            str3 = null;
                            tVar2 = tVar3;
                            gVar = gVar2;
                            fVar = fVar2;
                            observableArrayList = observableArrayList2;
                            z3 = z23;
                            str4 = str7;
                            str2 = str8;
                            z4 = z21;
                            tVar = tVar4;
                            i3 = i10;
                        } else {
                            i10 = i9;
                        }
                        if ((j3 & 3178496) != 0) {
                            if (vVar != null) {
                                observableBoolean5 = vVar.J;
                            } else {
                                observableBoolean5 = null;
                            }
                            z2 = z24;
                            R(15, observableBoolean5);
                            if (observableBoolean5 != null) {
                            }
                            if ((j3 & 3407872) != 0) {
                                if (vVar != null) {
                                    observableField = vVar.H;
                                } else {
                                    observableField = null;
                                }
                                z26 = z25;
                                R(18, observableField);
                                if (observableField != null) {
                                    str3 = (String) observableField.e();
                                    z = z26;
                                }
                                tVar2 = tVar3;
                                gVar = gVar2;
                                fVar = fVar2;
                                observableArrayList = observableArrayList2;
                                z3 = z23;
                                str4 = str7;
                                str2 = str8;
                                z4 = z21;
                                tVar = tVar4;
                                i3 = i10;
                            } else {
                                z26 = z25;
                            }
                            z = z26;
                            str3 = null;
                            tVar2 = tVar3;
                            gVar = gVar2;
                            fVar = fVar2;
                            observableArrayList = observableArrayList2;
                            z3 = z23;
                            str4 = str7;
                            str2 = str8;
                            z4 = z21;
                            tVar = tVar4;
                            i3 = i10;
                        } else {
                            z2 = z24;
                        }
                        if ((j3 & 3407872) != 0) {
                            if (vVar != null) {
                                observableField = vVar.H;
                            } else {
                                observableField = null;
                            }
                            z26 = z25;
                            R(18, observableField);
                            if (observableField != null) {
                                str3 = (String) observableField.e();
                                z = z26;
                            }
                            tVar2 = tVar3;
                            gVar = gVar2;
                            fVar = fVar2;
                            observableArrayList = observableArrayList2;
                            z3 = z23;
                            str4 = str7;
                            str2 = str8;
                            z4 = z21;
                            tVar = tVar4;
                            i3 = i10;
                        } else {
                            z26 = z25;
                        }
                        z = z26;
                        str3 = null;
                        tVar2 = tVar3;
                        gVar = gVar2;
                        fVar = fVar2;
                        observableArrayList = observableArrayList2;
                        z3 = z23;
                        str4 = str7;
                        str2 = str8;
                        z4 = z21;
                        tVar = tVar4;
                        i3 = i10;
                    } else {
                        z23 = z22;
                        str = str9;
                    }
                    if ((j3 & 3153920) != 0) {
                        if (vVar != null) {
                            observableBoolean6 = vVar.F;
                        } else {
                            observableBoolean6 = null;
                        }
                        i10 = i9;
                        R(13, observableBoolean6);
                        if (observableBoolean6 != null) {
                        }
                        if ((j3 & 3178496) != 0) {
                            if (vVar != null) {
                                observableBoolean5 = vVar.J;
                            } else {
                                observableBoolean5 = null;
                            }
                            z2 = z24;
                            R(15, observableBoolean5);
                            if (observableBoolean5 != null) {
                            }
                            if ((j3 & 3407872) != 0) {
                                if (vVar != null) {
                                    observableField = vVar.H;
                                } else {
                                    observableField = null;
                                }
                                z26 = z25;
                                R(18, observableField);
                                if (observableField != null) {
                                    str3 = (String) observableField.e();
                                    z = z26;
                                }
                                tVar2 = tVar3;
                                gVar = gVar2;
                                fVar = fVar2;
                                observableArrayList = observableArrayList2;
                                z3 = z23;
                                str4 = str7;
                                str2 = str8;
                                z4 = z21;
                                tVar = tVar4;
                                i3 = i10;
                            } else {
                                z26 = z25;
                            }
                            z = z26;
                            str3 = null;
                            tVar2 = tVar3;
                            gVar = gVar2;
                            fVar = fVar2;
                            observableArrayList = observableArrayList2;
                            z3 = z23;
                            str4 = str7;
                            str2 = str8;
                            z4 = z21;
                            tVar = tVar4;
                            i3 = i10;
                        } else {
                            z2 = z24;
                        }
                        if ((j3 & 3407872) != 0) {
                            if (vVar != null) {
                                observableField = vVar.H;
                            } else {
                                observableField = null;
                            }
                            z26 = z25;
                            R(18, observableField);
                            if (observableField != null) {
                                str3 = (String) observableField.e();
                                z = z26;
                            }
                            tVar2 = tVar3;
                            gVar = gVar2;
                            fVar = fVar2;
                            observableArrayList = observableArrayList2;
                            z3 = z23;
                            str4 = str7;
                            str2 = str8;
                            z4 = z21;
                            tVar = tVar4;
                            i3 = i10;
                        } else {
                            z26 = z25;
                        }
                        z = z26;
                        str3 = null;
                        tVar2 = tVar3;
                        gVar = gVar2;
                        fVar = fVar2;
                        observableArrayList = observableArrayList2;
                        z3 = z23;
                        str4 = str7;
                        str2 = str8;
                        z4 = z21;
                        tVar = tVar4;
                        i3 = i10;
                    } else {
                        i10 = i9;
                    }
                    if ((j3 & 3178496) != 0) {
                        if (vVar != null) {
                            observableBoolean5 = vVar.J;
                        } else {
                            observableBoolean5 = null;
                        }
                        z2 = z24;
                        R(15, observableBoolean5);
                        if (observableBoolean5 != null) {
                        }
                        if ((j3 & 3407872) != 0) {
                            if (vVar != null) {
                                observableField = vVar.H;
                            } else {
                                observableField = null;
                            }
                            z26 = z25;
                            R(18, observableField);
                            if (observableField != null) {
                                str3 = (String) observableField.e();
                                z = z26;
                            }
                            tVar2 = tVar3;
                            gVar = gVar2;
                            fVar = fVar2;
                            observableArrayList = observableArrayList2;
                            z3 = z23;
                            str4 = str7;
                            str2 = str8;
                            z4 = z21;
                            tVar = tVar4;
                            i3 = i10;
                        } else {
                            z26 = z25;
                        }
                        z = z26;
                        str3 = null;
                        tVar2 = tVar3;
                        gVar = gVar2;
                        fVar = fVar2;
                        observableArrayList = observableArrayList2;
                        z3 = z23;
                        str4 = str7;
                        str2 = str8;
                        z4 = z21;
                        tVar = tVar4;
                        i3 = i10;
                    } else {
                        z2 = z24;
                    }
                    if ((j3 & 3407872) != 0) {
                        if (vVar != null) {
                            observableField = vVar.H;
                        } else {
                            observableField = null;
                        }
                        z26 = z25;
                        R(18, observableField);
                        if (observableField != null) {
                            str3 = (String) observableField.e();
                            z = z26;
                        }
                        tVar2 = tVar3;
                        gVar = gVar2;
                        fVar = fVar2;
                        observableArrayList = observableArrayList2;
                        z3 = z23;
                        str4 = str7;
                        str2 = str8;
                        z4 = z21;
                        tVar = tVar4;
                        i3 = i10;
                    } else {
                        z26 = z25;
                    }
                    z = z26;
                    str3 = null;
                    tVar2 = tVar3;
                    gVar = gVar2;
                    fVar = fVar2;
                    observableArrayList = observableArrayList2;
                    z3 = z23;
                    str4 = str7;
                    str2 = str8;
                    z4 = z21;
                    tVar = tVar4;
                    i3 = i10;
                } else {
                    str5 = string;
                }
                if ((j3 & 3145856) != 0) {
                    if (vVar != null) {
                        observableArrayList2 = vVar.z;
                    } else {
                        observableArrayList2 = null;
                    }
                    T(7, observableArrayList2);
                    if (observableArrayList2 != null) {
                        zIsEmpty = observableArrayList2.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    z22 = !zIsEmpty;
                } else {
                    z22 = false;
                    observableArrayList2 = null;
                }
                if ((j3 & 3145984) != 0) {
                    z23 = z22;
                    if (vVar != null) {
                        observableInt = vVar.G;
                    } else {
                        observableInt = null;
                    }
                    str = str9;
                    R(8, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j3 & 3153920) != 0) {
                        if (vVar != null) {
                            observableBoolean6 = vVar.F;
                        } else {
                            observableBoolean6 = null;
                        }
                        i10 = i9;
                        R(13, observableBoolean6);
                        if (observableBoolean6 != null) {
                        }
                        if ((j3 & 3178496) != 0) {
                            if (vVar != null) {
                                observableBoolean5 = vVar.J;
                            } else {
                                observableBoolean5 = null;
                            }
                            z2 = z24;
                            R(15, observableBoolean5);
                            if (observableBoolean5 != null) {
                            }
                            if ((j3 & 3407872) != 0) {
                                if (vVar != null) {
                                    observableField = vVar.H;
                                } else {
                                    observableField = null;
                                }
                                z26 = z25;
                                R(18, observableField);
                                if (observableField != null) {
                                    str3 = (String) observableField.e();
                                    z = z26;
                                }
                                tVar2 = tVar3;
                                gVar = gVar2;
                                fVar = fVar2;
                                observableArrayList = observableArrayList2;
                                z3 = z23;
                                str4 = str7;
                                str2 = str8;
                                z4 = z21;
                                tVar = tVar4;
                                i3 = i10;
                            } else {
                                z26 = z25;
                            }
                            z = z26;
                            str3 = null;
                            tVar2 = tVar3;
                            gVar = gVar2;
                            fVar = fVar2;
                            observableArrayList = observableArrayList2;
                            z3 = z23;
                            str4 = str7;
                            str2 = str8;
                            z4 = z21;
                            tVar = tVar4;
                            i3 = i10;
                        } else {
                            z2 = z24;
                        }
                        if ((j3 & 3407872) != 0) {
                            if (vVar != null) {
                                observableField = vVar.H;
                            } else {
                                observableField = null;
                            }
                            z26 = z25;
                            R(18, observableField);
                            if (observableField != null) {
                                str3 = (String) observableField.e();
                                z = z26;
                            }
                            tVar2 = tVar3;
                            gVar = gVar2;
                            fVar = fVar2;
                            observableArrayList = observableArrayList2;
                            z3 = z23;
                            str4 = str7;
                            str2 = str8;
                            z4 = z21;
                            tVar = tVar4;
                            i3 = i10;
                        } else {
                            z26 = z25;
                        }
                        z = z26;
                        str3 = null;
                        tVar2 = tVar3;
                        gVar = gVar2;
                        fVar = fVar2;
                        observableArrayList = observableArrayList2;
                        z3 = z23;
                        str4 = str7;
                        str2 = str8;
                        z4 = z21;
                        tVar = tVar4;
                        i3 = i10;
                    } else {
                        i10 = i9;
                    }
                    if ((j3 & 3178496) != 0) {
                        if (vVar != null) {
                            observableBoolean5 = vVar.J;
                        } else {
                            observableBoolean5 = null;
                        }
                        z2 = z24;
                        R(15, observableBoolean5);
                        if (observableBoolean5 != null) {
                        }
                        if ((j3 & 3407872) != 0) {
                            if (vVar != null) {
                                observableField = vVar.H;
                            } else {
                                observableField = null;
                            }
                            z26 = z25;
                            R(18, observableField);
                            if (observableField != null) {
                                str3 = (String) observableField.e();
                                z = z26;
                            }
                            tVar2 = tVar3;
                            gVar = gVar2;
                            fVar = fVar2;
                            observableArrayList = observableArrayList2;
                            z3 = z23;
                            str4 = str7;
                            str2 = str8;
                            z4 = z21;
                            tVar = tVar4;
                            i3 = i10;
                        } else {
                            z26 = z25;
                        }
                        z = z26;
                        str3 = null;
                        tVar2 = tVar3;
                        gVar = gVar2;
                        fVar = fVar2;
                        observableArrayList = observableArrayList2;
                        z3 = z23;
                        str4 = str7;
                        str2 = str8;
                        z4 = z21;
                        tVar = tVar4;
                        i3 = i10;
                    } else {
                        z2 = z24;
                    }
                    if ((j3 & 3407872) != 0) {
                        if (vVar != null) {
                            observableField = vVar.H;
                        } else {
                            observableField = null;
                        }
                        z26 = z25;
                        R(18, observableField);
                        if (observableField != null) {
                            str3 = (String) observableField.e();
                            z = z26;
                        }
                        tVar2 = tVar3;
                        gVar = gVar2;
                        fVar = fVar2;
                        observableArrayList = observableArrayList2;
                        z3 = z23;
                        str4 = str7;
                        str2 = str8;
                        z4 = z21;
                        tVar = tVar4;
                        i3 = i10;
                    } else {
                        z26 = z25;
                    }
                    z = z26;
                    str3 = null;
                    tVar2 = tVar3;
                    gVar = gVar2;
                    fVar = fVar2;
                    observableArrayList = observableArrayList2;
                    z3 = z23;
                    str4 = str7;
                    str2 = str8;
                    z4 = z21;
                    tVar = tVar4;
                    i3 = i10;
                } else {
                    z23 = z22;
                    str = str9;
                }
                if ((j3 & 3153920) != 0) {
                    if (vVar != null) {
                        observableBoolean6 = vVar.F;
                    } else {
                        observableBoolean6 = null;
                    }
                    i10 = i9;
                    R(13, observableBoolean6);
                    if (observableBoolean6 != null) {
                    }
                    if ((j3 & 3178496) != 0) {
                        if (vVar != null) {
                            observableBoolean5 = vVar.J;
                        } else {
                            observableBoolean5 = null;
                        }
                        z2 = z24;
                        R(15, observableBoolean5);
                        if (observableBoolean5 != null) {
                        }
                        if ((j3 & 3407872) != 0) {
                            if (vVar != null) {
                                observableField = vVar.H;
                            } else {
                                observableField = null;
                            }
                            z26 = z25;
                            R(18, observableField);
                            if (observableField != null) {
                                str3 = (String) observableField.e();
                                z = z26;
                            }
                            tVar2 = tVar3;
                            gVar = gVar2;
                            fVar = fVar2;
                            observableArrayList = observableArrayList2;
                            z3 = z23;
                            str4 = str7;
                            str2 = str8;
                            z4 = z21;
                            tVar = tVar4;
                            i3 = i10;
                        } else {
                            z26 = z25;
                        }
                        z = z26;
                        str3 = null;
                        tVar2 = tVar3;
                        gVar = gVar2;
                        fVar = fVar2;
                        observableArrayList = observableArrayList2;
                        z3 = z23;
                        str4 = str7;
                        str2 = str8;
                        z4 = z21;
                        tVar = tVar4;
                        i3 = i10;
                    } else {
                        z2 = z24;
                    }
                    if ((j3 & 3407872) != 0) {
                        if (vVar != null) {
                            observableField = vVar.H;
                        } else {
                            observableField = null;
                        }
                        z26 = z25;
                        R(18, observableField);
                        if (observableField != null) {
                            str3 = (String) observableField.e();
                            z = z26;
                        }
                        tVar2 = tVar3;
                        gVar = gVar2;
                        fVar = fVar2;
                        observableArrayList = observableArrayList2;
                        z3 = z23;
                        str4 = str7;
                        str2 = str8;
                        z4 = z21;
                        tVar = tVar4;
                        i3 = i10;
                    } else {
                        z26 = z25;
                    }
                    z = z26;
                    str3 = null;
                    tVar2 = tVar3;
                    gVar = gVar2;
                    fVar = fVar2;
                    observableArrayList = observableArrayList2;
                    z3 = z23;
                    str4 = str7;
                    str2 = str8;
                    z4 = z21;
                    tVar = tVar4;
                    i3 = i10;
                } else {
                    i10 = i9;
                }
                if ((j3 & 3178496) != 0) {
                    if (vVar != null) {
                        observableBoolean5 = vVar.J;
                    } else {
                        observableBoolean5 = null;
                    }
                    z2 = z24;
                    R(15, observableBoolean5);
                    if (observableBoolean5 != null) {
                    }
                    if ((j3 & 3407872) != 0) {
                        if (vVar != null) {
                            observableField = vVar.H;
                        } else {
                            observableField = null;
                        }
                        z26 = z25;
                        R(18, observableField);
                        if (observableField != null) {
                            str3 = (String) observableField.e();
                            z = z26;
                        }
                        tVar2 = tVar3;
                        gVar = gVar2;
                        fVar = fVar2;
                        observableArrayList = observableArrayList2;
                        z3 = z23;
                        str4 = str7;
                        str2 = str8;
                        z4 = z21;
                        tVar = tVar4;
                        i3 = i10;
                    } else {
                        z26 = z25;
                    }
                    z = z26;
                    str3 = null;
                    tVar2 = tVar3;
                    gVar = gVar2;
                    fVar = fVar2;
                    observableArrayList = observableArrayList2;
                    z3 = z23;
                    str4 = str7;
                    str2 = str8;
                    z4 = z21;
                    tVar = tVar4;
                    i3 = i10;
                } else {
                    z2 = z24;
                }
                if ((j3 & 3407872) != 0) {
                    if (vVar != null) {
                        observableField = vVar.H;
                    } else {
                        observableField = null;
                    }
                    z26 = z25;
                    R(18, observableField);
                    if (observableField != null) {
                        str3 = (String) observableField.e();
                        z = z26;
                    }
                    tVar2 = tVar3;
                    gVar = gVar2;
                    fVar = fVar2;
                    observableArrayList = observableArrayList2;
                    z3 = z23;
                    str4 = str7;
                    str2 = str8;
                    z4 = z21;
                    tVar = tVar4;
                    i3 = i10;
                } else {
                    z26 = z25;
                }
                z = z26;
                str3 = null;
                tVar2 = tVar3;
                gVar = gVar2;
                fVar = fVar2;
                observableArrayList = observableArrayList2;
                z3 = z23;
                str4 = str7;
                str2 = str8;
                z4 = z21;
                tVar = tVar4;
                i3 = i10;
            }
            if ((j3 & 3145792) != 0) {
                if (vVar != null) {
                    observableBoolean7 = vVar.B;
                } else {
                    observableBoolean7 = null;
                }
                str5 = string;
                R(6, observableBoolean7);
                if (observableBoolean7 != null) {
                }
                if ((j3 & 3145856) != 0) {
                    if (vVar != null) {
                        observableArrayList2 = vVar.z;
                    } else {
                        observableArrayList2 = null;
                    }
                    T(7, observableArrayList2);
                    if (observableArrayList2 != null) {
                        zIsEmpty = observableArrayList2.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    z22 = !zIsEmpty;
                } else {
                    z22 = false;
                    observableArrayList2 = null;
                }
                if ((j3 & 3145984) != 0) {
                    z23 = z22;
                    if (vVar != null) {
                        observableInt = vVar.G;
                    } else {
                        observableInt = null;
                    }
                    str = str9;
                    R(8, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j3 & 3153920) != 0) {
                        if (vVar != null) {
                            observableBoolean6 = vVar.F;
                        } else {
                            observableBoolean6 = null;
                        }
                        i10 = i9;
                        R(13, observableBoolean6);
                        if (observableBoolean6 != null) {
                        }
                        if ((j3 & 3178496) != 0) {
                            if (vVar != null) {
                                observableBoolean5 = vVar.J;
                            } else {
                                observableBoolean5 = null;
                            }
                            z2 = z24;
                            R(15, observableBoolean5);
                            if (observableBoolean5 != null) {
                            }
                            if ((j3 & 3407872) != 0) {
                                if (vVar != null) {
                                    observableField = vVar.H;
                                } else {
                                    observableField = null;
                                }
                                z26 = z25;
                                R(18, observableField);
                                if (observableField != null) {
                                    str3 = (String) observableField.e();
                                    z = z26;
                                }
                                tVar2 = tVar3;
                                gVar = gVar2;
                                fVar = fVar2;
                                observableArrayList = observableArrayList2;
                                z3 = z23;
                                str4 = str7;
                                str2 = str8;
                                z4 = z21;
                                tVar = tVar4;
                                i3 = i10;
                            } else {
                                z26 = z25;
                            }
                            z = z26;
                            str3 = null;
                            tVar2 = tVar3;
                            gVar = gVar2;
                            fVar = fVar2;
                            observableArrayList = observableArrayList2;
                            z3 = z23;
                            str4 = str7;
                            str2 = str8;
                            z4 = z21;
                            tVar = tVar4;
                            i3 = i10;
                        } else {
                            z2 = z24;
                        }
                        if ((j3 & 3407872) != 0) {
                            if (vVar != null) {
                                observableField = vVar.H;
                            } else {
                                observableField = null;
                            }
                            z26 = z25;
                            R(18, observableField);
                            if (observableField != null) {
                                str3 = (String) observableField.e();
                                z = z26;
                            }
                            tVar2 = tVar3;
                            gVar = gVar2;
                            fVar = fVar2;
                            observableArrayList = observableArrayList2;
                            z3 = z23;
                            str4 = str7;
                            str2 = str8;
                            z4 = z21;
                            tVar = tVar4;
                            i3 = i10;
                        } else {
                            z26 = z25;
                        }
                        z = z26;
                        str3 = null;
                        tVar2 = tVar3;
                        gVar = gVar2;
                        fVar = fVar2;
                        observableArrayList = observableArrayList2;
                        z3 = z23;
                        str4 = str7;
                        str2 = str8;
                        z4 = z21;
                        tVar = tVar4;
                        i3 = i10;
                    } else {
                        i10 = i9;
                    }
                    if ((j3 & 3178496) != 0) {
                        if (vVar != null) {
                            observableBoolean5 = vVar.J;
                        } else {
                            observableBoolean5 = null;
                        }
                        z2 = z24;
                        R(15, observableBoolean5);
                        if (observableBoolean5 != null) {
                        }
                        if ((j3 & 3407872) != 0) {
                            if (vVar != null) {
                                observableField = vVar.H;
                            } else {
                                observableField = null;
                            }
                            z26 = z25;
                            R(18, observableField);
                            if (observableField != null) {
                                str3 = (String) observableField.e();
                                z = z26;
                            }
                            tVar2 = tVar3;
                            gVar = gVar2;
                            fVar = fVar2;
                            observableArrayList = observableArrayList2;
                            z3 = z23;
                            str4 = str7;
                            str2 = str8;
                            z4 = z21;
                            tVar = tVar4;
                            i3 = i10;
                        } else {
                            z26 = z25;
                        }
                        z = z26;
                        str3 = null;
                        tVar2 = tVar3;
                        gVar = gVar2;
                        fVar = fVar2;
                        observableArrayList = observableArrayList2;
                        z3 = z23;
                        str4 = str7;
                        str2 = str8;
                        z4 = z21;
                        tVar = tVar4;
                        i3 = i10;
                    } else {
                        z2 = z24;
                    }
                    if ((j3 & 3407872) != 0) {
                        if (vVar != null) {
                            observableField = vVar.H;
                        } else {
                            observableField = null;
                        }
                        z26 = z25;
                        R(18, observableField);
                        if (observableField != null) {
                            str3 = (String) observableField.e();
                            z = z26;
                        }
                        tVar2 = tVar3;
                        gVar = gVar2;
                        fVar = fVar2;
                        observableArrayList = observableArrayList2;
                        z3 = z23;
                        str4 = str7;
                        str2 = str8;
                        z4 = z21;
                        tVar = tVar4;
                        i3 = i10;
                    } else {
                        z26 = z25;
                    }
                    z = z26;
                    str3 = null;
                    tVar2 = tVar3;
                    gVar = gVar2;
                    fVar = fVar2;
                    observableArrayList = observableArrayList2;
                    z3 = z23;
                    str4 = str7;
                    str2 = str8;
                    z4 = z21;
                    tVar = tVar4;
                    i3 = i10;
                } else {
                    z23 = z22;
                    str = str9;
                }
                if ((j3 & 3153920) != 0) {
                    if (vVar != null) {
                        observableBoolean6 = vVar.F;
                    } else {
                        observableBoolean6 = null;
                    }
                    i10 = i9;
                    R(13, observableBoolean6);
                    if (observableBoolean6 != null) {
                    }
                    if ((j3 & 3178496) != 0) {
                        if (vVar != null) {
                            observableBoolean5 = vVar.J;
                        } else {
                            observableBoolean5 = null;
                        }
                        z2 = z24;
                        R(15, observableBoolean5);
                        if (observableBoolean5 != null) {
                        }
                        if ((j3 & 3407872) != 0) {
                            if (vVar != null) {
                                observableField = vVar.H;
                            } else {
                                observableField = null;
                            }
                            z26 = z25;
                            R(18, observableField);
                            if (observableField != null) {
                                str3 = (String) observableField.e();
                                z = z26;
                            }
                            tVar2 = tVar3;
                            gVar = gVar2;
                            fVar = fVar2;
                            observableArrayList = observableArrayList2;
                            z3 = z23;
                            str4 = str7;
                            str2 = str8;
                            z4 = z21;
                            tVar = tVar4;
                            i3 = i10;
                        } else {
                            z26 = z25;
                        }
                        z = z26;
                        str3 = null;
                        tVar2 = tVar3;
                        gVar = gVar2;
                        fVar = fVar2;
                        observableArrayList = observableArrayList2;
                        z3 = z23;
                        str4 = str7;
                        str2 = str8;
                        z4 = z21;
                        tVar = tVar4;
                        i3 = i10;
                    } else {
                        z2 = z24;
                    }
                    if ((j3 & 3407872) != 0) {
                        if (vVar != null) {
                            observableField = vVar.H;
                        } else {
                            observableField = null;
                        }
                        z26 = z25;
                        R(18, observableField);
                        if (observableField != null) {
                            str3 = (String) observableField.e();
                            z = z26;
                        }
                        tVar2 = tVar3;
                        gVar = gVar2;
                        fVar = fVar2;
                        observableArrayList = observableArrayList2;
                        z3 = z23;
                        str4 = str7;
                        str2 = str8;
                        z4 = z21;
                        tVar = tVar4;
                        i3 = i10;
                    } else {
                        z26 = z25;
                    }
                    z = z26;
                    str3 = null;
                    tVar2 = tVar3;
                    gVar = gVar2;
                    fVar = fVar2;
                    observableArrayList = observableArrayList2;
                    z3 = z23;
                    str4 = str7;
                    str2 = str8;
                    z4 = z21;
                    tVar = tVar4;
                    i3 = i10;
                } else {
                    i10 = i9;
                }
                if ((j3 & 3178496) != 0) {
                    if (vVar != null) {
                        observableBoolean5 = vVar.J;
                    } else {
                        observableBoolean5 = null;
                    }
                    z2 = z24;
                    R(15, observableBoolean5);
                    if (observableBoolean5 != null) {
                    }
                    if ((j3 & 3407872) != 0) {
                        if (vVar != null) {
                            observableField = vVar.H;
                        } else {
                            observableField = null;
                        }
                        z26 = z25;
                        R(18, observableField);
                        if (observableField != null) {
                            str3 = (String) observableField.e();
                            z = z26;
                        }
                        tVar2 = tVar3;
                        gVar = gVar2;
                        fVar = fVar2;
                        observableArrayList = observableArrayList2;
                        z3 = z23;
                        str4 = str7;
                        str2 = str8;
                        z4 = z21;
                        tVar = tVar4;
                        i3 = i10;
                    } else {
                        z26 = z25;
                    }
                    z = z26;
                    str3 = null;
                    tVar2 = tVar3;
                    gVar = gVar2;
                    fVar = fVar2;
                    observableArrayList = observableArrayList2;
                    z3 = z23;
                    str4 = str7;
                    str2 = str8;
                    z4 = z21;
                    tVar = tVar4;
                    i3 = i10;
                } else {
                    z2 = z24;
                }
                if ((j3 & 3407872) != 0) {
                    if (vVar != null) {
                        observableField = vVar.H;
                    } else {
                        observableField = null;
                    }
                    z26 = z25;
                    R(18, observableField);
                    if (observableField != null) {
                        str3 = (String) observableField.e();
                        z = z26;
                    }
                    tVar2 = tVar3;
                    gVar = gVar2;
                    fVar = fVar2;
                    observableArrayList = observableArrayList2;
                    z3 = z23;
                    str4 = str7;
                    str2 = str8;
                    z4 = z21;
                    tVar = tVar4;
                    i3 = i10;
                } else {
                    z26 = z25;
                }
                z = z26;
                str3 = null;
                tVar2 = tVar3;
                gVar = gVar2;
                fVar = fVar2;
                observableArrayList = observableArrayList2;
                z3 = z23;
                str4 = str7;
                str2 = str8;
                z4 = z21;
                tVar = tVar4;
                i3 = i10;
            } else {
                str5 = string;
            }
            if ((j3 & 3145856) != 0) {
                if (vVar != null) {
                    observableArrayList2 = vVar.z;
                } else {
                    observableArrayList2 = null;
                }
                T(7, observableArrayList2);
                if (observableArrayList2 != null) {
                    zIsEmpty = observableArrayList2.isEmpty();
                } else {
                    zIsEmpty = false;
                }
                z22 = !zIsEmpty;
            } else {
                z22 = false;
                observableArrayList2 = null;
            }
            if ((j3 & 3145984) != 0) {
                z23 = z22;
                if (vVar != null) {
                    observableInt = vVar.G;
                } else {
                    observableInt = null;
                }
                str = str9;
                R(8, observableInt);
                if (observableInt != null) {
                }
                if ((j3 & 3153920) != 0) {
                    if (vVar != null) {
                        observableBoolean6 = vVar.F;
                    } else {
                        observableBoolean6 = null;
                    }
                    i10 = i9;
                    R(13, observableBoolean6);
                    if (observableBoolean6 != null) {
                    }
                    if ((j3 & 3178496) != 0) {
                        if (vVar != null) {
                            observableBoolean5 = vVar.J;
                        } else {
                            observableBoolean5 = null;
                        }
                        z2 = z24;
                        R(15, observableBoolean5);
                        if (observableBoolean5 != null) {
                        }
                        if ((j3 & 3407872) != 0) {
                            if (vVar != null) {
                                observableField = vVar.H;
                            } else {
                                observableField = null;
                            }
                            z26 = z25;
                            R(18, observableField);
                            if (observableField != null) {
                                str3 = (String) observableField.e();
                                z = z26;
                            }
                            tVar2 = tVar3;
                            gVar = gVar2;
                            fVar = fVar2;
                            observableArrayList = observableArrayList2;
                            z3 = z23;
                            str4 = str7;
                            str2 = str8;
                            z4 = z21;
                            tVar = tVar4;
                            i3 = i10;
                        } else {
                            z26 = z25;
                        }
                        z = z26;
                        str3 = null;
                        tVar2 = tVar3;
                        gVar = gVar2;
                        fVar = fVar2;
                        observableArrayList = observableArrayList2;
                        z3 = z23;
                        str4 = str7;
                        str2 = str8;
                        z4 = z21;
                        tVar = tVar4;
                        i3 = i10;
                    } else {
                        z2 = z24;
                    }
                    if ((j3 & 3407872) != 0) {
                        if (vVar != null) {
                            observableField = vVar.H;
                        } else {
                            observableField = null;
                        }
                        z26 = z25;
                        R(18, observableField);
                        if (observableField != null) {
                            str3 = (String) observableField.e();
                            z = z26;
                        }
                        tVar2 = tVar3;
                        gVar = gVar2;
                        fVar = fVar2;
                        observableArrayList = observableArrayList2;
                        z3 = z23;
                        str4 = str7;
                        str2 = str8;
                        z4 = z21;
                        tVar = tVar4;
                        i3 = i10;
                    } else {
                        z26 = z25;
                    }
                    z = z26;
                    str3 = null;
                    tVar2 = tVar3;
                    gVar = gVar2;
                    fVar = fVar2;
                    observableArrayList = observableArrayList2;
                    z3 = z23;
                    str4 = str7;
                    str2 = str8;
                    z4 = z21;
                    tVar = tVar4;
                    i3 = i10;
                } else {
                    i10 = i9;
                }
                if ((j3 & 3178496) != 0) {
                    if (vVar != null) {
                        observableBoolean5 = vVar.J;
                    } else {
                        observableBoolean5 = null;
                    }
                    z2 = z24;
                    R(15, observableBoolean5);
                    if (observableBoolean5 != null) {
                    }
                    if ((j3 & 3407872) != 0) {
                        if (vVar != null) {
                            observableField = vVar.H;
                        } else {
                            observableField = null;
                        }
                        z26 = z25;
                        R(18, observableField);
                        if (observableField != null) {
                            str3 = (String) observableField.e();
                            z = z26;
                        }
                        tVar2 = tVar3;
                        gVar = gVar2;
                        fVar = fVar2;
                        observableArrayList = observableArrayList2;
                        z3 = z23;
                        str4 = str7;
                        str2 = str8;
                        z4 = z21;
                        tVar = tVar4;
                        i3 = i10;
                    } else {
                        z26 = z25;
                    }
                    z = z26;
                    str3 = null;
                    tVar2 = tVar3;
                    gVar = gVar2;
                    fVar = fVar2;
                    observableArrayList = observableArrayList2;
                    z3 = z23;
                    str4 = str7;
                    str2 = str8;
                    z4 = z21;
                    tVar = tVar4;
                    i3 = i10;
                } else {
                    z2 = z24;
                }
                if ((j3 & 3407872) != 0) {
                    if (vVar != null) {
                        observableField = vVar.H;
                    } else {
                        observableField = null;
                    }
                    z26 = z25;
                    R(18, observableField);
                    if (observableField != null) {
                        str3 = (String) observableField.e();
                        z = z26;
                    }
                    tVar2 = tVar3;
                    gVar = gVar2;
                    fVar = fVar2;
                    observableArrayList = observableArrayList2;
                    z3 = z23;
                    str4 = str7;
                    str2 = str8;
                    z4 = z21;
                    tVar = tVar4;
                    i3 = i10;
                } else {
                    z26 = z25;
                }
                z = z26;
                str3 = null;
                tVar2 = tVar3;
                gVar = gVar2;
                fVar = fVar2;
                observableArrayList = observableArrayList2;
                z3 = z23;
                str4 = str7;
                str2 = str8;
                z4 = z21;
                tVar = tVar4;
                i3 = i10;
            } else {
                z23 = z22;
                str = str9;
            }
            if ((j3 & 3153920) != 0) {
                if (vVar != null) {
                    observableBoolean6 = vVar.F;
                } else {
                    observableBoolean6 = null;
                }
                i10 = i9;
                R(13, observableBoolean6);
                if (observableBoolean6 != null) {
                }
                if ((j3 & 3178496) != 0) {
                    if (vVar != null) {
                        observableBoolean5 = vVar.J;
                    } else {
                        observableBoolean5 = null;
                    }
                    z2 = z24;
                    R(15, observableBoolean5);
                    if (observableBoolean5 != null) {
                    }
                    if ((j3 & 3407872) != 0) {
                        if (vVar != null) {
                            observableField = vVar.H;
                        } else {
                            observableField = null;
                        }
                        z26 = z25;
                        R(18, observableField);
                        if (observableField != null) {
                            str3 = (String) observableField.e();
                            z = z26;
                        }
                        tVar2 = tVar3;
                        gVar = gVar2;
                        fVar = fVar2;
                        observableArrayList = observableArrayList2;
                        z3 = z23;
                        str4 = str7;
                        str2 = str8;
                        z4 = z21;
                        tVar = tVar4;
                        i3 = i10;
                    } else {
                        z26 = z25;
                    }
                    z = z26;
                    str3 = null;
                    tVar2 = tVar3;
                    gVar = gVar2;
                    fVar = fVar2;
                    observableArrayList = observableArrayList2;
                    z3 = z23;
                    str4 = str7;
                    str2 = str8;
                    z4 = z21;
                    tVar = tVar4;
                    i3 = i10;
                } else {
                    z2 = z24;
                }
                if ((j3 & 3407872) != 0) {
                    if (vVar != null) {
                        observableField = vVar.H;
                    } else {
                        observableField = null;
                    }
                    z26 = z25;
                    R(18, observableField);
                    if (observableField != null) {
                        str3 = (String) observableField.e();
                        z = z26;
                    }
                    tVar2 = tVar3;
                    gVar = gVar2;
                    fVar = fVar2;
                    observableArrayList = observableArrayList2;
                    z3 = z23;
                    str4 = str7;
                    str2 = str8;
                    z4 = z21;
                    tVar = tVar4;
                    i3 = i10;
                } else {
                    z26 = z25;
                }
                z = z26;
                str3 = null;
                tVar2 = tVar3;
                gVar = gVar2;
                fVar = fVar2;
                observableArrayList = observableArrayList2;
                z3 = z23;
                str4 = str7;
                str2 = str8;
                z4 = z21;
                tVar = tVar4;
                i3 = i10;
            } else {
                i10 = i9;
            }
            if ((j3 & 3178496) != 0) {
                if (vVar != null) {
                    observableBoolean5 = vVar.J;
                } else {
                    observableBoolean5 = null;
                }
                z2 = z24;
                R(15, observableBoolean5);
                if (observableBoolean5 != null) {
                }
                if ((j3 & 3407872) != 0) {
                    if (vVar != null) {
                        observableField = vVar.H;
                    } else {
                        observableField = null;
                    }
                    z26 = z25;
                    R(18, observableField);
                    if (observableField != null) {
                        str3 = (String) observableField.e();
                        z = z26;
                    }
                    tVar2 = tVar3;
                    gVar = gVar2;
                    fVar = fVar2;
                    observableArrayList = observableArrayList2;
                    z3 = z23;
                    str4 = str7;
                    str2 = str8;
                    z4 = z21;
                    tVar = tVar4;
                    i3 = i10;
                } else {
                    z26 = z25;
                }
                z = z26;
                str3 = null;
                tVar2 = tVar3;
                gVar = gVar2;
                fVar = fVar2;
                observableArrayList = observableArrayList2;
                z3 = z23;
                str4 = str7;
                str2 = str8;
                z4 = z21;
                tVar = tVar4;
                i3 = i10;
            } else {
                z2 = z24;
            }
            if ((j3 & 3407872) != 0) {
                if (vVar != null) {
                    observableField = vVar.H;
                } else {
                    observableField = null;
                }
                z26 = z25;
                R(18, observableField);
                if (observableField != null) {
                    str3 = (String) observableField.e();
                    z = z26;
                }
                tVar2 = tVar3;
                gVar = gVar2;
                fVar = fVar2;
                observableArrayList = observableArrayList2;
                z3 = z23;
                str4 = str7;
                str2 = str8;
                z4 = z21;
                tVar = tVar4;
                i3 = i10;
            } else {
                z26 = z25;
            }
            z = z26;
            str3 = null;
            tVar2 = tVar3;
            gVar = gVar2;
            fVar = fVar2;
            observableArrayList = observableArrayList2;
            z3 = z23;
            str4 = str7;
            str2 = str8;
            z4 = z21;
            tVar = tVar4;
            i3 = i10;
        } else {
            j3 = j2;
            map = map;
            z = false;
            z2 = false;
            z3 = false;
            gVar = null;
            tVar = null;
            str = null;
            cVar = null;
            observableArrayList = null;
            i3 = 0;
            tVar2 = null;
            dVar = null;
            fVar = null;
            z4 = false;
            z5 = false;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            i4 = 0;
            z6 = false;
        }
        long j10 = j3 & 3890720;
        boolean z27 = z2;
        float f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j10 != 0) {
            if ((j3 & 2752544) != 0) {
                ObservableBoolean observableBoolean8 = sVar != null ? sVar.n3 : null;
                str6 = str;
                R(5, observableBoolean8);
                z16 = observableBoolean8 != null ? observableBoolean8.b : false;
                if ((j3 & 2621472) != 0) {
                    j3 |= z16 ? 2155872256L : 1077936128L;
                }
                if ((j3 & 2621472) != 0) {
                    MaterialCardView materialCardView = this.w;
                    float dimension2 = z16 ? materialCardView.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_52dp) : materialCardView.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                    z17 = !z16;
                    iN = androidx.databinding.z.n(this.w, z16 != 0 ? in.swiggy.android.dls.g.slateAlpha05 : in.swiggy.android.dls.g.slate00);
                    f5 = dimension2;
                } else {
                    z16 = z16;
                    iN = 0;
                }
                j9 = j3 & 2708992;
                f4 = f5;
                if (j9 != 0) {
                    if (sVar != null) {
                        kVar6 = sVar.D;
                    } else {
                        kVar6 = null;
                    }
                    R(14, kVar6);
                    if (kVar6 != null) {
                        observableBoolean4 = kVar6.v;
                    } else {
                        observableBoolean4 = null;
                    }
                    in.swiggy.android.mvvm.viewmodels.k kVar7 = kVar6;
                    R(9, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z20 = observableBoolean4.b;
                    } else {
                        z20 = false;
                    }
                    if (j9 != 0) {
                        if (z20) {
                            j3 |= 8589934592L;
                        } else {
                            j3 |= 4294967296L;
                        }
                    }
                    z18 = z20;
                    kVar5 = kVar7;
                } else {
                    kVar5 = null;
                    z18 = false;
                }
                if ((j3 & 3803168) != 0) {
                    in.swiggy.android.mvvm.viewmodels.k kVar8 = kVar5;
                    if (sVar != null) {
                        observableBoolean3 = sVar.h4;
                    } else {
                        observableBoolean3 = null;
                    }
                    z10 = z18;
                    R(17, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z19 = observableBoolean3.b;
                    } else {
                        z19 = false;
                    }
                    if ((j3 & 3803136) != 0) {
                        if (z19) {
                            j3 |= 34359738368L;
                        } else {
                            j3 |= 17179869184L;
                        }
                    }
                    z7 = z17;
                    z8 = z19;
                    f2 = f4;
                    z9 = z16;
                    kVar = kVar8;
                    i5 = iN;
                } else {
                    in.swiggy.android.mvvm.viewmodels.k kVar9 = kVar5;
                    z10 = z18;
                    z7 = z17;
                    f2 = f4;
                    i5 = iN;
                    z9 = z16;
                    kVar = kVar9;
                    z8 = false;
                }
            } else {
                str6 = str;
                iN = 0;
                z16 = false;
            }
            z17 = false;
            j9 = j3 & 2708992;
            f4 = f5;
            if (j9 != 0) {
                if (sVar != null) {
                    kVar6 = sVar.D;
                } else {
                    kVar6 = null;
                }
                R(14, kVar6);
                if (kVar6 != null) {
                    observableBoolean4 = kVar6.v;
                } else {
                    observableBoolean4 = null;
                }
                in.swiggy.android.mvvm.viewmodels.k kVar10 = kVar6;
                R(9, observableBoolean4);
                if (observableBoolean4 != null) {
                    z20 = observableBoolean4.b;
                } else {
                    z20 = false;
                }
                if (j9 != 0) {
                    if (z20) {
                        j3 |= 8589934592L;
                    } else {
                        j3 |= 4294967296L;
                    }
                }
                z18 = z20;
                kVar5 = kVar10;
            } else {
                kVar5 = null;
                z18 = false;
            }
            if ((j3 & 3803168) != 0) {
                in.swiggy.android.mvvm.viewmodels.k kVar11 = kVar5;
                if (sVar != null) {
                    observableBoolean3 = sVar.h4;
                } else {
                    observableBoolean3 = null;
                }
                z10 = z18;
                R(17, observableBoolean3);
                if (observableBoolean3 != null) {
                    z19 = observableBoolean3.b;
                } else {
                    z19 = false;
                }
                if ((j3 & 3803136) != 0) {
                    if (z19) {
                        j3 |= 34359738368L;
                    } else {
                        j3 |= 17179869184L;
                    }
                }
                z7 = z17;
                z8 = z19;
                f2 = f4;
                z9 = z16;
                kVar = kVar11;
                i5 = iN;
            } else {
                in.swiggy.android.mvvm.viewmodels.k kVar12 = kVar5;
                z10 = z18;
                z7 = z17;
                f2 = f4;
                i5 = iN;
                z9 = z16;
                kVar = kVar12;
                z8 = false;
            }
        } else {
            str6 = str;
            f2 = 0.0f;
            z7 = false;
            i5 = 0;
            kVar = null;
            z8 = false;
            z9 = false;
            z10 = false;
        }
        int i11 = i2;
        if ((j3 & 34359738368L) != 0) {
            ObservableBoolean observableBoolean9 = vVar != null ? vVar.I : null;
            R(11, observableBoolean9);
            z11 = !(observableBoolean9 != null ? observableBoolean9.b : false);
        } else {
            z11 = false;
        }
        if ((j3 & 8589934592L) != 0) {
            in.swiggy.android.mvvm.viewmodels.k kVar13 = sVar != null ? sVar.D : kVar;
            z12 = z11;
            R(14, kVar13);
            ObservableBoolean observableBoolean10 = kVar13 != null ? kVar13.H : null;
            kVar2 = kVar13;
            R(16, observableBoolean10);
            z13 = observableBoolean10 != null ? observableBoolean10.b : false;
            j4 = j3 & 2708992;
            if (j4 != 0) {
                if (!z10) {
                    z13 = false;
                }
                if (j4 != 0) {
                    if (z13) {
                        j3 |= 134217728;
                    } else {
                        j3 |= 67108864;
                    }
                }
            } else {
                z13 = false;
            }
            if ((j3 & 3803136) != 0 || !z8) {
                z12 = false;
            }
            j5 = j3 & 134217728;
            if (j5 != 0) {
                if (sVar != null) {
                    kVar4 = sVar.D;
                } else {
                    kVar4 = kVar2;
                }
                R(14, kVar4);
                if (kVar4 != null) {
                    observableBoolean2 = kVar4.C0;
                } else {
                    observableBoolean2 = null;
                }
                in.swiggy.android.mvvm.viewmodels.k kVar14 = kVar4;
                R(12, observableBoolean2);
                if (observableBoolean2 != null) {
                    z14 = observableBoolean2.b;
                } else {
                    z14 = false;
                }
                if (j5 != 0) {
                    if (z14) {
                        j3 |= 33554432;
                    } else {
                        j3 |= 16777216;
                    }
                }
                kVar3 = kVar14;
            } else {
                kVar3 = kVar2;
                z14 = false;
            }
            j6 = j3 & 16777216;
            if (j6 != 0) {
                if (kVar3 != null) {
                    observableBoolean = kVar3.Q;
                } else {
                    observableBoolean = null;
                }
                R(10, observableBoolean);
                if (observableBoolean != null) {
                    z15 = observableBoolean.b;
                } else {
                    z15 = false;
                }
                if (j6 != 0) {
                    if (z15) {
                        j8 = 536870912;
                    } else {
                        j8 = 268435456;
                    }
                    j3 |= j8;
                }
                recyclerView = this.L;
                if (z15) {
                    resources = recyclerView.getResources();
                    i8 = in.swiggy.android.menupage.g.dimen_149dp;
                } else {
                    resources = recyclerView.getResources();
                    i8 = in.swiggy.android.commonsui.ui.g.dimen_139dp;
                }
                dimension = resources.getDimension(i8);
            } else {
                dimension = 0.0f;
            }
            if ((j3 & 134217728) != 0) {
                dimension = 0.0f;
            } else if (z14) {
                dimension = this.L.getResources().getDimension(in.swiggy.android.menupage.g.dimen_184dp);
            }
            j7 = j3 & 2708992;
            if (j7 != 0) {
                if (!z13) {
                    dimension = this.L.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_102dp);
                }
                f5 = dimension;
            }
            f3 = f5;
            if ((j3 & 2621472) != 0) {
                this.w.setCardBackgroundColor(i5);
                kotlin.jvm.internal.m.j0(this.w, f2);
                com.facebook.appevents.c.z0(this.C, z7);
            }
            if ((j3 & 3145984) != 0) {
                in.swiggy.android.swiggylynx.utils.f.M(this.w, i3);
            }
            if (j7 != 0) {
                in.swiggy.android.network.interceptors.v.A(this.L, f3);
            }
            if ((j3 & 3145728) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.x0(this.L, cVar);
                in.swiggy.android.commonsui.bindingadapters.g.o0(this.L, fVar);
                in.swiggy.android.commonsui.bindingadapters.u.B(this.L, dVar);
                DlsIcon dlsIcon = this.z;
                Haptic haptic = Haptic.Weak;
                androidx.transition.h.S(dlsIcon, haptic, gVar);
                androidx.transition.h.S(this.F, haptic, tVar);
                androidx.transition.h.S(this.G, haptic, tVar2);
            }
            if ((j3 & 3145856) != 0) {
                com.facebook.appevents.c.z0(this.L, z3);
                in.swiggy.android.mvvm.bindingadapters.b.M0(this.L, observableArrayList);
            }
            if ((j3 & 2097152) != 0) {
                in.swiggy.android.g.a(this.L);
                com.facebook.appevents.c.n0(this.L, false);
                i6 = 2;
                i7 = 4;
                in.swiggy.android.mvvm.bindingadapters.b.K0(this.L, map, true, false, null, null, 0, 0, null, false, null);
                DlsIcon dlsIcon2 = this.z;
                com.facebook.appevents.c.W(dlsIcon2, dlsIcon2.getResources().getString(in.swiggy.android.foodcommons.i.action_go_to_voice_search_content_description), this.z.getResources().getString(in.swiggy.android.menu.h.accessibility_role_button), null, null, null);
                in.swiggy.android.restaurantlistingpage.repeatitems.e.y(this.E, i11);
                com.bumptech.glide.d.z0(this.E, null, this.N);
                AppCompatImageView appCompatImageView = this.F;
                com.facebook.appevents.c.W(appCompatImageView, appCompatImageView.getResources().getString(in.swiggy.android.menupage.k.action_go_to_search_content_description), this.F.getResources().getString(in.swiggy.android.menu.h.accessibility_role_button), null, null, null);
                AppCompatImageView appCompatImageView2 = this.G;
                com.facebook.appevents.c.W(appCompatImageView2, appCompatImageView2.getResources().getString(in.swiggy.android.foodcommons.i.action_clear_edit_box), this.G.getResources().getString(in.swiggy.android.menu.h.accessibility_role_button), null, null, null);
            } else {
                i6 = 2;
                i7 = 4;
            }
            if ((j3 & 3145729) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.G0(this.L, i4);
            }
            if ((j3 & 2752544) != 0) {
                constraintLayout = this.x;
                PopupWindow popupWindow = in.swiggy.android.menu.adapter.h.f55660a;
                constraintLayout.getClass();
                if (z8) {
                    if (z9) {
                        animationLoadAnimation = AnimationUtils.loadAnimation(constraintLayout.getContext(), in.swiggy.android.crosspollination.d.slide_up);
                        if (animationLoadAnimation != null) {
                            animationLoadAnimation.setAnimationListener(new in.swiggy.android.adapters.c(constraintLayout, i7));
                        }
                        constraintLayout.startAnimation(animationLoadAnimation);
                    } else {
                        constraintLayout.setVisibility(0);
                    }
                } else if (z9) {
                    Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(constraintLayout.getContext(), in.swiggy.android.crosspollination.d.slide_down);
                    animationLoadAnimation2.setAnimationListener(new in.swiggy.android.foodcommons.adapters.c(constraintLayout, i6));
                    constraintLayout.startAnimation(animationLoadAnimation2);
                } else {
                    constraintLayout.setVisibility(8);
                }
            }
            if ((j3 & 3178496) != 0) {
                boolean z28 = z;
                com.facebook.appevents.c.z0(this.y, z28);
                com.facebook.appevents.c.z0(this.z, z28);
            }
            if ((j3 & 3145744) != 0) {
                com.bumptech.glide.d.y0(this.A, str6);
            }
            if ((j3 & 3153920) != 0) {
                com.facebook.appevents.c.z0(this.A, z27);
            }
            if ((j3 & 3145736) != 0) {
                com.bumptech.glide.d.y0(this.B, str5);
            }
            if ((j3 & 3145730) != 0) {
                com.bumptech.glide.d.y0(this.D, str4);
            }
            if ((j3 & 3407872) != 0) {
                this.E.setHint(str3);
            }
            if ((j3 & 3145732) != 0) {
                com.bumptech.glide.d.y0(this.E, str2);
                com.facebook.appevents.c.z0(this.G, z4);
                com.facebook.appevents.c.z0(this.H, z6);
            }
            if ((j3 & 3145792) != 0) {
                in.swiggy.android.discovery.b.I(this.E, z5);
            }
            if ((j3 & 3803136) != 0) {
                swiggyEditText = this.E;
                WeakHashMap weakHashMap = in.swiggy.android.menupage.bindingadapters.e.f56197a;
                swiggyEditText.getClass();
                if (z12) {
                    com.facebook.internal.x.L(new androidx.work.impl.utils.g(swiggyEditText, 11), 270L, TimeUnit.MILLISECONDS, io.reactivex.android.schedulers.b.a());
                } else {
                    com.facebook.appevents.internal.e.E(swiggyEditText.getContext(), swiggyEditText);
                }
            }
        }
        z12 = z11;
        kVar2 = kVar;
        j4 = j3 & 2708992;
        if (j4 != 0) {
            if (!z10) {
                z13 = false;
            }
            if (j4 != 0) {
                if (z13) {
                    j3 |= 134217728;
                } else {
                    j3 |= 67108864;
                }
            }
        } else {
            z13 = false;
        }
        if ((j3 & 3803136) != 0) {
            z12 = false;
        } else {
            z12 = false;
        }
        j5 = j3 & 134217728;
        if (j5 != 0) {
            if (sVar != null) {
                kVar4 = sVar.D;
            } else {
                kVar4 = kVar2;
            }
            R(14, kVar4);
            if (kVar4 != null) {
                observableBoolean2 = kVar4.C0;
            } else {
                observableBoolean2 = null;
            }
            in.swiggy.android.mvvm.viewmodels.k kVar15 = kVar4;
            R(12, observableBoolean2);
            if (observableBoolean2 != null) {
                z14 = observableBoolean2.b;
            } else {
                z14 = false;
            }
            if (j5 != 0) {
                if (z14) {
                    j3 |= 33554432;
                } else {
                    j3 |= 16777216;
                }
            }
            kVar3 = kVar15;
        } else {
            kVar3 = kVar2;
            z14 = false;
        }
        j6 = j3 & 16777216;
        if (j6 != 0) {
            if (kVar3 != null) {
                observableBoolean = kVar3.Q;
            } else {
                observableBoolean = null;
            }
            R(10, observableBoolean);
            if (observableBoolean != null) {
                z15 = observableBoolean.b;
            } else {
                z15 = false;
            }
            if (j6 != 0) {
                if (z15) {
                    j8 = 536870912;
                } else {
                    j8 = 268435456;
                }
                j3 |= j8;
            }
            recyclerView = this.L;
            if (z15) {
                resources = recyclerView.getResources();
                i8 = in.swiggy.android.menupage.g.dimen_149dp;
            } else {
                resources = recyclerView.getResources();
                i8 = in.swiggy.android.commonsui.ui.g.dimen_139dp;
            }
            dimension = resources.getDimension(i8);
        } else {
            dimension = 0.0f;
        }
        if ((j3 & 134217728) != 0) {
            dimension = 0.0f;
        } else if (z14) {
            dimension = this.L.getResources().getDimension(in.swiggy.android.menupage.g.dimen_184dp);
        }
        j7 = j3 & 2708992;
        if (j7 != 0) {
            if (!z13) {
                dimension = this.L.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_102dp);
            }
            f5 = dimension;
        }
        f3 = f5;
        if ((j3 & 2621472) != 0) {
            this.w.setCardBackgroundColor(i5);
            kotlin.jvm.internal.m.j0(this.w, f2);
            com.facebook.appevents.c.z0(this.C, z7);
        }
        if ((j3 & 3145984) != 0) {
            in.swiggy.android.swiggylynx.utils.f.M(this.w, i3);
        }
        if (j7 != 0) {
            in.swiggy.android.network.interceptors.v.A(this.L, f3);
        }
        if ((j3 & 3145728) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.x0(this.L, cVar);
            in.swiggy.android.commonsui.bindingadapters.g.o0(this.L, fVar);
            in.swiggy.android.commonsui.bindingadapters.u.B(this.L, dVar);
            DlsIcon dlsIcon3 = this.z;
            Haptic haptic2 = Haptic.Weak;
            androidx.transition.h.S(dlsIcon3, haptic2, gVar);
            androidx.transition.h.S(this.F, haptic2, tVar);
            androidx.transition.h.S(this.G, haptic2, tVar2);
        }
        if ((j3 & 3145856) != 0) {
            com.facebook.appevents.c.z0(this.L, z3);
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.L, observableArrayList);
        }
        if ((j3 & 2097152) != 0) {
            in.swiggy.android.g.a(this.L);
            com.facebook.appevents.c.n0(this.L, false);
            i6 = 2;
            i7 = 4;
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.L, map, true, false, null, null, 0, 0, null, false, null);
            DlsIcon dlsIcon4 = this.z;
            com.facebook.appevents.c.W(dlsIcon4, dlsIcon4.getResources().getString(in.swiggy.android.foodcommons.i.action_go_to_voice_search_content_description), this.z.getResources().getString(in.swiggy.android.menu.h.accessibility_role_button), null, null, null);
            in.swiggy.android.restaurantlistingpage.repeatitems.e.y(this.E, i11);
            com.bumptech.glide.d.z0(this.E, null, this.N);
            AppCompatImageView appCompatImageView3 = this.F;
            com.facebook.appevents.c.W(appCompatImageView3, appCompatImageView3.getResources().getString(in.swiggy.android.menupage.k.action_go_to_search_content_description), this.F.getResources().getString(in.swiggy.android.menu.h.accessibility_role_button), null, null, null);
            AppCompatImageView appCompatImageView4 = this.G;
            com.facebook.appevents.c.W(appCompatImageView4, appCompatImageView4.getResources().getString(in.swiggy.android.foodcommons.i.action_clear_edit_box), this.G.getResources().getString(in.swiggy.android.menu.h.accessibility_role_button), null, null, null);
        } else {
            i6 = 2;
            i7 = 4;
        }
        if ((j3 & 3145729) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.G0(this.L, i4);
        }
        if ((j3 & 2752544) != 0) {
            constraintLayout = this.x;
            PopupWindow popupWindow2 = in.swiggy.android.menu.adapter.h.f55660a;
            constraintLayout.getClass();
            if (z8) {
                if (z9) {
                    animationLoadAnimation = AnimationUtils.loadAnimation(constraintLayout.getContext(), in.swiggy.android.crosspollination.d.slide_up);
                    if (animationLoadAnimation != null) {
                        animationLoadAnimation.setAnimationListener(new in.swiggy.android.adapters.c(constraintLayout, i7));
                    }
                    constraintLayout.startAnimation(animationLoadAnimation);
                } else {
                    constraintLayout.setVisibility(0);
                }
            } else if (z9) {
                Animation animationLoadAnimation3 = AnimationUtils.loadAnimation(constraintLayout.getContext(), in.swiggy.android.crosspollination.d.slide_down);
                animationLoadAnimation3.setAnimationListener(new in.swiggy.android.foodcommons.adapters.c(constraintLayout, i6));
                constraintLayout.startAnimation(animationLoadAnimation3);
            } else {
                constraintLayout.setVisibility(8);
            }
        }
        if ((j3 & 3178496) != 0) {
            boolean z29 = z;
            com.facebook.appevents.c.z0(this.y, z29);
            com.facebook.appevents.c.z0(this.z, z29);
        }
        if ((j3 & 3145744) != 0) {
            com.bumptech.glide.d.y0(this.A, str6);
        }
        if ((j3 & 3153920) != 0) {
            com.facebook.appevents.c.z0(this.A, z27);
        }
        if ((j3 & 3145736) != 0) {
            com.bumptech.glide.d.y0(this.B, str5);
        }
        if ((j3 & 3145730) != 0) {
            com.bumptech.glide.d.y0(this.D, str4);
        }
        if ((j3 & 3407872) != 0) {
            this.E.setHint(str3);
        }
        if ((j3 & 3145732) != 0) {
            com.bumptech.glide.d.y0(this.E, str2);
            com.facebook.appevents.c.z0(this.G, z4);
            com.facebook.appevents.c.z0(this.H, z6);
        }
        if ((j3 & 3145792) != 0) {
            in.swiggy.android.discovery.b.I(this.E, z5);
        }
        if ((j3 & 3803136) != 0) {
            swiggyEditText = this.E;
            WeakHashMap weakHashMap2 = in.swiggy.android.menupage.bindingadapters.e.f56197a;
            swiggyEditText.getClass();
            if (z12) {
                com.facebook.internal.x.L(new androidx.work.impl.utils.g(swiggyEditText, 11), 270L, TimeUnit.MILLISECONDS, io.reactivex.android.schedulers.b.a());
            } else {
                com.facebook.appevents.internal.e.E(swiggyEditText.getContext(), swiggyEditText);
            }
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.O != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.O = 2097152L;
        }
        C();
    }
}
