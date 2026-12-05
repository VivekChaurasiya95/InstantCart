package in.swiggy.android.commonapp.databinding;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.view.appbar.CustomAppBarLayout;
import in.swiggy.android.view.appbar.CustomCollapsingToolBar;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class t0 extends s0 {
    public static final androidx.work.impl.model.z R;
    public static final SparseIntArray S;
    public final LinearLayout O;
    public p0 P;
    public long Q;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(18);
        R = zVar;
        zVar.Q(5, new String[]{"item_address_selector_with_back"}, new int[]{12}, new int[]{in.swiggy.android.commonapp.i.item_address_selector_with_back});
        zVar.Q(6, new String[]{"discovery_search_bar_layout", "wish_list_bookmark_box"}, new int[]{13, 14}, new int[]{in.swiggy.android.commonapp.i.discovery_search_bar_layout, in.swiggy.android.commonapp.i.wish_list_bookmark_box});
        zVar.Q(7, new String[]{"discovery_listing_container", "pathway_loader_layout"}, new int[]{15, 16}, new int[]{in.swiggy.android.commonapp.i.discovery_listing_container, in.swiggy.android.mxn.l.pathway_loader_layout});
        zVar.Q(11, new String[]{"back_to_top"}, new int[]{17}, new int[]{in.swiggy.android.foodcommons.f.back_to_top});
        SparseIntArray sparseIntArray = new SparseIntArray();
        S = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.cluster_widget, 3);
        sparseIntArray.put(in.swiggy.android.commonapp.h.include_instamart_error_layout, 9);
        sparseIntArray.put(in.swiggy.android.commonapp.h.include_error_layout, 10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public t0(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 18, R, S);
        super(gVar, view, (LinearLayout) objArrX[5], (CustomCollapsingToolBar) objArrX[4], new androidx.compose.runtime.internal.b((ViewStub) objArrX[3]), (ConstraintLayout) objArrX[7], (CustomAppBarLayout) objArrX[2], (CoordinatorLayout) objArrX[0], (c1) objArrX[15], new androidx.compose.runtime.internal.b((ViewStub) objArrX[10]), new androidx.compose.runtime.internal.b((ViewStub) objArrX[9]), (in.swiggy.android.mxn.databinding.d2) objArrX[16], (FrameLayout) objArrX[8], (c3) objArrX[12], (FrameLayout) objArrX[11], (in.swiggy.android.foodcommons.databinding.a) objArrX[17], (View) objArrX[1], (d1) objArrX[13], (s7) objArrX[14]);
        this.Q = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.f6555e = this;
        this.z.setTag(null);
        this.A.setTag(null);
        this.B.setTag(null);
        c1 c1Var = this.C;
        if (c1Var != null) {
            c1Var.f10148k = this;
        }
        this.D.f6555e = this;
        this.E.f6555e = this;
        in.swiggy.android.mxn.databinding.d2 d2Var = this.F;
        if (d2Var != null) {
            d2Var.f10148k = this;
        }
        this.G.setTag(null);
        c3 c3Var = this.H;
        if (c3Var != null) {
            c3Var.f10148k = this;
        }
        LinearLayout linearLayout = (LinearLayout) objArrX[6];
        this.O = linearLayout;
        linearLayout.setTag(null);
        this.I.setTag(null);
        in.swiggy.android.foodcommons.databinding.a aVar = this.J;
        if (aVar != null) {
            aVar.f10148k = this;
        }
        this.K.setTag(null);
        d1 d1Var = this.L;
        if (d1Var != null) {
            d1Var.f10148k = this;
        }
        s7 s7Var = this.M;
        if (s7Var != null) {
            s7Var.f10148k = this;
        }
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
                    this.Q |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 131072;
                    break;
                }
                return true;
            case 18:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 262144;
                    break;
                }
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 524288;
                    break;
                }
                return true;
            case 20:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= FileUtils.ONE_MB;
                    break;
                }
                return true;
            case 21:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 2097152;
                    break;
                }
                return true;
            case 22:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 4194304;
                    break;
                }
                return true;
            case 23:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 8388608;
                    break;
                }
                return true;
            case 24:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 16777216;
                    break;
                }
                return true;
            case 25:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 33554432;
                    break;
                }
                return true;
            case 26:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 67108864;
                    break;
                }
                return true;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 134217728;
                    break;
                }
                return true;
            case 28:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 268435456;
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
        this.H.J(lifecycleOwner);
        this.L.J(lifecycleOwner);
        this.M.J(lifecycleOwner);
        this.C.J(lifecycleOwner);
        this.F.J(lifecycleOwner);
        this.J.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.N = (in.swiggy.android.discovery.pageviewmodels.k) obj;
        synchronized (this) {
            this.Q |= 536870912;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:103:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:106:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:107:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:111:0x01be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:114:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:117:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:118:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:122:0x01da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:125:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:128:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:129:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:131:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:132:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:136:0x0201  */
    /* JADX WARN: Code duplicated, block: B:138:0x0205  */
    /* JADX WARN: Code duplicated, block: B:140:0x020a  */
    /* JADX WARN: Code duplicated, block: B:143:0x0213  */
    /* JADX WARN: Code duplicated, block: B:144:0x0216  */
    /* JADX WARN: Code duplicated, block: B:148:0x0221 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:149:0x0223  */
    /* JADX WARN: Code duplicated, block: B:151:0x0228  */
    /* JADX WARN: Code duplicated, block: B:154:0x0231  */
    /* JADX WARN: Code duplicated, block: B:155:0x023b  */
    /* JADX WARN: Code duplicated, block: B:157:0x0241  */
    /* JADX WARN: Code duplicated, block: B:160:0x025e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:161:0x0260  */
    /* JADX WARN: Code duplicated, block: B:163:0x0267  */
    /* JADX WARN: Code duplicated, block: B:166:0x026e  */
    /* JADX WARN: Code duplicated, block: B:167:0x0271  */
    /* JADX WARN: Code duplicated, block: B:169:0x0274 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:170:0x0276  */
    /* JADX WARN: Code duplicated, block: B:172:0x0281  */
    /* JADX WARN: Code duplicated, block: B:173:0x0284  */
    /* JADX WARN: Code duplicated, block: B:176:0x0294 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:177:0x0296  */
    /* JADX WARN: Code duplicated, block: B:178:0x0299  */
    /* JADX WARN: Code duplicated, block: B:181:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:182:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:185:0x02af  */
    /* JADX WARN: Code duplicated, block: B:186:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:188:0x02b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:189:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:191:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:194:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:196:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:198:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:201:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:203:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:204:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:207:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:208:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:212:0x0303 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:213:0x0305  */
    /* JADX WARN: Code duplicated, block: B:215:0x030c  */
    /* JADX WARN: Code duplicated, block: B:217:0x0314  */
    /* JADX WARN: Code duplicated, block: B:220:0x031d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:221:0x031f  */
    /* JADX WARN: Code duplicated, block: B:223:0x0324  */
    /* JADX WARN: Code duplicated, block: B:226:0x032d  */
    /* JADX WARN: Code duplicated, block: B:227:0x0330  */
    /* JADX WARN: Code duplicated, block: B:231:0x033b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:232:0x033d  */
    /* JADX WARN: Code duplicated, block: B:234:0x0344  */
    /* JADX WARN: Code duplicated, block: B:237:0x034b  */
    /* JADX WARN: Code duplicated, block: B:238:0x034e  */
    /* JADX WARN: Code duplicated, block: B:240:0x0351 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:241:0x0353  */
    /* JADX WARN: Code duplicated, block: B:243:0x036c  */
    /* JADX WARN: Code duplicated, block: B:244:0x036f  */
    /* JADX WARN: Code duplicated, block: B:278:0x042c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:279:0x042e  */
    /* JADX WARN: Code duplicated, block: B:281:0x0433  */
    /* JADX WARN: Code duplicated, block: B:284:0x043c  */
    /* JADX WARN: Code duplicated, block: B:285:0x043f  */
    /* JADX WARN: Code duplicated, block: B:287:0x0442 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:288:0x0444  */
    /* JADX WARN: Code duplicated, block: B:291:0x0489  */
    /* JADX WARN: Code duplicated, block: B:292:0x048c  */
    /* JADX WARN: Code duplicated, block: B:311:0x0549 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:312:0x054b  */
    /* JADX WARN: Code duplicated, block: B:314:0x0551  */
    /* JADX WARN: Code duplicated, block: B:315:0x0558  */
    /* JADX WARN: Code duplicated, block: B:318:0x055e  */
    /* JADX WARN: Code duplicated, block: B:320:0x0564  */
    /* JADX WARN: Code duplicated, block: B:323:0x056b  */
    /* JADX WARN: Code duplicated, block: B:324:0x056e  */
    /* JADX WARN: Code duplicated, block: B:325:0x0570  */
    /* JADX WARN: Code duplicated, block: B:328:0x057f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:329:0x0581  */
    /* JADX WARN: Code duplicated, block: B:330:0x0584  */
    /* JADX WARN: Code duplicated, block: B:332:0x0588 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:333:0x058a  */
    /* JADX WARN: Code duplicated, block: B:334:0x058d  */
    /* JADX WARN: Code duplicated, block: B:335:0x0595  */
    /* JADX WARN: Code duplicated, block: B:338:0x05a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:340:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:342:0x05a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:343:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:344:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:345:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:348:0x05c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:349:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:352:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:354:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:356:0x05df  */
    /* JADX WARN: Code duplicated, block: B:359:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:362:0x05f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:363:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:364:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:366:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:369:0x060a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:370:0x060c  */
    /* JADX WARN: Code duplicated, block: B:372:0x0615  */
    /* JADX WARN: Code duplicated, block: B:375:0x061e  */
    /* JADX WARN: Code duplicated, block: B:376:0x0621  */
    /* JADX WARN: Code duplicated, block: B:378:0x0627  */
    /* JADX WARN: Code duplicated, block: B:379:0x062d  */
    /* JADX WARN: Code duplicated, block: B:384:0x063d  */
    /* JADX WARN: Code duplicated, block: B:387:0x0649 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:389:0x064c  */
    /* JADX WARN: Code duplicated, block: B:391:0x0650 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:392:0x0652  */
    /* JADX WARN: Code duplicated, block: B:393:0x0655  */
    /* JADX WARN: Code duplicated, block: B:394:0x065d  */
    /* JADX WARN: Code duplicated, block: B:397:0x066a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:398:0x066c  */
    /* JADX WARN: Code duplicated, block: B:401:0x0678  */
    /* JADX WARN: Code duplicated, block: B:403:0x067c  */
    /* JADX WARN: Code duplicated, block: B:405:0x0681  */
    /* JADX WARN: Code duplicated, block: B:408:0x068a  */
    /* JADX WARN: Code duplicated, block: B:409:0x068d  */
    /* JADX WARN: Code duplicated, block: B:412:0x0699  */
    /* JADX WARN: Code duplicated, block: B:414:0x069e  */
    /* JADX WARN: Code duplicated, block: B:417:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:419:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:421:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:424:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:427:0x06c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:428:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:430:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:431:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:432:0x06d6  */
    /* JADX WARN: Code duplicated, block: B:435:0x06e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:437:0x06eb  */
    /* JADX WARN: Code duplicated, block: B:440:0x06f0  */
    /* JADX WARN: Code duplicated, block: B:442:0x06f9  */
    /* JADX WARN: Code duplicated, block: B:445:0x0704 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:446:0x0706  */
    /* JADX WARN: Code duplicated, block: B:447:0x0709  */
    /* JADX WARN: Code duplicated, block: B:449:0x070e  */
    /* JADX WARN: Code duplicated, block: B:452:0x0716 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:453:0x0718  */
    /* JADX WARN: Code duplicated, block: B:456:0x0722  */
    /* JADX WARN: Code duplicated, block: B:458:0x0728  */
    /* JADX WARN: Code duplicated, block: B:461:0x0730  */
    /* JADX WARN: Code duplicated, block: B:462:0x0733  */
    /* JADX WARN: Code duplicated, block: B:466:0x073f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:468:0x0742  */
    /* JADX WARN: Code duplicated, block: B:471:0x074b  */
    /* JADX WARN: Code duplicated, block: B:473:0x0754  */
    /* JADX WARN: Code duplicated, block: B:476:0x075f  */
    /* JADX WARN: Code duplicated, block: B:483:0x0774  */
    /* JADX WARN: Code duplicated, block: B:485:0x077a  */
    /* JADX WARN: Code duplicated, block: B:488:0x0781  */
    /* JADX WARN: Code duplicated, block: B:491:0x07a3  */
    /* JADX WARN: Code duplicated, block: B:492:0x07b6  */
    /* JADX WARN: Code duplicated, block: B:495:0x07bc  */
    /* JADX WARN: Code duplicated, block: B:497:0x07c0  */
    /* JADX WARN: Code duplicated, block: B:499:0x07c6  */
    /* JADX WARN: Code duplicated, block: B:501:0x07d7  */
    /* JADX WARN: Code duplicated, block: B:504:0x07dd  */
    /* JADX WARN: Code duplicated, block: B:507:0x07e4  */
    /* JADX WARN: Code duplicated, block: B:508:0x07e8  */
    /* JADX WARN: Code duplicated, block: B:509:0x07eb  */
    /* JADX WARN: Code duplicated, block: B:510:0x07f2  */
    /* JADX WARN: Code duplicated, block: B:514:0x0802  */
    /* JADX WARN: Code duplicated, block: B:517:0x0810  */
    /* JADX WARN: Code duplicated, block: B:519:0x0818  */
    /* JADX WARN: Code duplicated, block: B:522:0x0829  */
    /* JADX WARN: Code duplicated, block: B:525:0x0843  */
    /* JADX WARN: Code duplicated, block: B:527:0x0847  */
    /* JADX WARN: Code duplicated, block: B:530:0x084e  */
    /* JADX WARN: Code duplicated, block: B:534:0x0859  */
    /* JADX WARN: Code duplicated, block: B:536:0x0860  */
    /* JADX WARN: Code duplicated, block: B:537:0x086c  */
    /* JADX WARN: Code duplicated, block: B:541:0x087c  */
    /* JADX WARN: Code duplicated, block: B:543:0x0883  */
    /* JADX WARN: Code duplicated, block: B:545:0x088e  */
    /* JADX WARN: Code duplicated, block: B:546:0x0891  */
    /* JADX WARN: Code duplicated, block: B:548:0x0894  */
    /* JADX WARN: Code duplicated, block: B:550:0x08c1  */
    /* JADX WARN: Code duplicated, block: B:552:0x08c5  */
    /* JADX WARN: Code duplicated, block: B:553:0x08cc  */
    /* JADX WARN: Code duplicated, block: B:556:0x08d8  */
    /* JADX WARN: Code duplicated, block: B:558:0x08de  */
    /* JADX WARN: Code duplicated, block: B:561:0x08e9  */
    /* JADX WARN: Code duplicated, block: B:563:0x08f6  */
    /* JADX WARN: Code duplicated, block: B:565:0x08fa  */
    /* JADX WARN: Code duplicated, block: B:568:0x0901  */
    /* JADX WARN: Code duplicated, block: B:572:0x090c  */
    /* JADX WARN: Code duplicated, block: B:574:0x092a  */
    /* JADX WARN: Code duplicated, block: B:577:0x0941  */
    /* JADX WARN: Code duplicated, block: B:581:0x0984  */
    /* JADX WARN: Code duplicated, block: B:584:0x0991  */
    /* JADX WARN: Code duplicated, block: B:587:0x099e  */
    /* JADX WARN: Code duplicated, block: B:589:0x09a9  */
    /* JADX WARN: Code duplicated, block: B:58:0x0109  */
    /* JADX WARN: Code duplicated, block: B:591:0x09b1  */
    /* JADX WARN: Code duplicated, block: B:592:0x09bd  */
    /* JADX WARN: Code duplicated, block: B:595:0x09c9  */
    /* JADX WARN: Code duplicated, block: B:598:0x09de  */
    /* JADX WARN: Code duplicated, block: B:599:0x09ea  */
    /* JADX WARN: Code duplicated, block: B:602:0x09f4  */
    /* JADX WARN: Code duplicated, block: B:605:0x0a07  */
    /* JADX WARN: Code duplicated, block: B:610:0x0a20  */
    /* JADX WARN: Code duplicated, block: B:615:0x0a40  */
    /* JADX WARN: Code duplicated, block: B:618:0x0a4d  */
    /* JADX WARN: Code duplicated, block: B:621:0x0a5c  */
    /* JADX WARN: Code duplicated, block: B:624:0x0a69  */
    /* JADX WARN: Code duplicated, block: B:627:0x0a76  */
    /* JADX WARN: Code duplicated, block: B:630:0x0a86  */
    /* JADX WARN: Code duplicated, block: B:632:0x0a8f  */
    /* JADX WARN: Code duplicated, block: B:635:0x0abe  */
    /* JADX WARN: Code duplicated, block: B:638:0x0ac9  */
    /* JADX WARN: Code duplicated, block: B:641:0x0ad4  */
    /* JADX WARN: Code duplicated, block: B:648:0x0770 A[ADDED_TO_REGION, EDGE_INSN: B:648:0x0770->B:481:0x0770 BREAK  A[LOOP:0: B:474:0x075b->B:480:0x0767], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:651:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x014f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x0151  */
    /* JADX WARN: Code duplicated, block: B:80:0x015c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0165  */
    /* JADX WARN: Code duplicated, block: B:85:0x0169  */
    /* JADX WARN: Code duplicated, block: B:87:0x016d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0174  */
    /* JADX WARN: Code duplicated, block: B:91:0x0177  */
    /* JADX WARN: Code duplicated, block: B:94:0x017c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:96:0x0195  */
    /* JADX WARN: Code duplicated, block: B:99:0x019f  */
    /* JADX WARN: Failed to calculate best type for var: r0v87 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v87 ??, new type: in.swiggy.android.mxn.databinding.d2
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v87 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v87 ??, new type: in.swiggy.android.mxn.databinding.d2
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v87 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v87 ??, new type: in.swiggy.android.mxn.databinding.d2
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v87 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v87 ??, new type: in.swiggy.android.mxn.databinding.d2
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v35 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v35 ??, new type: in.swiggy.android.mxn.instamart.pathways.e
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v35 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v35 ??, new type: in.swiggy.android.mxn.instamart.pathways.e
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v35 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v35 ??, new type: in.swiggy.android.mxn.instamart.pathways.e
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v35 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v35 ??, new type: in.swiggy.android.mxn.instamart.pathways.e
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v87, types: [in.swiggy.android.mxn.databinding.d2] */
    /* JADX WARN: Type inference failed for: r108v0, types: [androidx.databinding.z, in.swiggy.android.commonapp.databinding.s0, in.swiggy.android.commonapp.databinding.t0] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v35, types: [in.swiggy.android.mxn.instamart.pathways.e] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r84v19 */
    /* JADX WARN: Type inference failed for: r86v2 */
    /* JADX WARN: Type inference failed for: r86v3 */
    /* JADX WARN: Type inference failed for: r86v4 */
    /* JADX WARN: Type inference failed for: r86v5 */
    /* JADX WARN: Type inference failed for: r86v6 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        float f2;
        float f3;
        in.swiggy.android.discovery.pageviewmodels.e eVar;
        com.google.android.material.snackbar.e eVar2;
        in.swiggy.android.discovery.backToTop.c cVar;
        ?? r5;
        boolean z;
        int i2;
        boolean z2;
        in.swiggy.android.clusterwidget.k kVar;
        androidx.recyclerview.widget.i1 i1VarB5;
        p0 p0Var;
        int i3;
        in.swiggy.android.discovery.usecases.b2 b2VarY4;
        in.swiggy.android.viewmodelfactoryutils.d dVarC;
        in.swiggy.android.discovery.usecases.o0 o0VarT4;
        in.swiggy.android.discovery.usecases.t1 t1VarW4;
        in.swiggy.android.discovery.usecases.y yVarS4;
        ObservableBoolean observableBoolean;
        boolean z3;
        int iIntValue;
        int i4;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        ObservableBoolean observableBoolean2;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        int i5;
        in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b c0105b;
        in.swiggy.android.viewmodelfactoryutils.f fVar;
        in.swiggy.android.discovery.usecases.b2 b2Var;
        in.swiggy.android.discovery.usecases.y yVar;
        boolean z12;
        boolean z13;
        in.swiggy.android.discovery.usecases.y yVar2;
        boolean z14;
        ObservableBoolean observableBoolean3;
        long j6;
        ?? r86;
        long j7;
        boolean z15;
        boolean z16;
        boolean z17;
        long j8;
        in.swiggy.android.discovery.backToTop.c cVar2;
        boolean z18;
        in.swiggy.android.discovery.usecases.o0 o0Var;
        boolean z19;
        boolean z20;
        boolean z21;
        long j9;
        boolean z22;
        boolean z23;
        long j10;
        boolean z24;
        boolean z25;
        p0 p0Var2;
        boolean z26;
        int i6;
        boolean z27;
        in.swiggy.android.discovery.pageviewmodels.k kVar2;
        int i7;
        float f4;
        int i8;
        androidx.databinding.z zVar;
        androidx.databinding.z zVar2;
        androidx.databinding.z zVar3;
        boolean z28;
        boolean z29;
        CustomAppBarLayout customAppBarLayout;
        View view;
        int i9;
        CustomAppBarLayout customAppBarLayout2;
        ConstraintLayout constraintLayout;
        Object tag;
        Integer num;
        ConstraintLayout constraintLayout2;
        CustomAppBarLayout customAppBarLayout3;
        View view2;
        int i10;
        CustomCollapsingToolBar customCollapsingToolBar;
        ViewParent parent;
        int i11;
        CustomAppBarLayout customAppBarLayout4;
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        int i12;
        ValueAnimator valueAnimator3;
        ValueAnimator valueAnimator4;
        ValueAnimator valueAnimator5;
        ValueAnimator valueAnimator6;
        CustomCollapsingToolBar customCollapsingToolBar2;
        float alpha;
        in.swiggy.android.discovery.usecases.t1 t1Var;
        ObservableBoolean observableBoolean4;
        boolean z30;
        boolean z31;
        boolean z32;
        ObservableBoolean observableBoolean5;
        ObservableBoolean observableBoolean6;
        in.swiggy.android.discovery.usecases.o0 o0Var2;
        boolean z33;
        ObservableBoolean observableBooleanH4;
        boolean z34;
        ObservableBoolean observableBoolean7;
        in.swiggy.android.discovery.usecases.t1 t1VarW5;
        int i13;
        int i14;
        long j11;
        float fD;
        in.swiggy.android.discovery.backToTop.c cVar3;
        in.swiggy.android.discovery.backToTop.c cVar4;
        long j12;
        ObservableBoolean observableBoolean8;
        boolean z35;
        in.swiggy.android.discovery.backToTop.c cVarF4;
        ObservableField observableField;
        ObservableBoolean observableBoolean9;
        p0 p0Var3;
        long j13;
        in.swiggy.android.clusterwidget.k kVar3;
        in.swiggy.android.discovery.usecases.t1 t1VarW6;
        boolean z36;
        in.swiggy.android.mxn.instamart.pathways.e eVar3;
        int i15;
        long j14;
        long j15;
        ObservableBoolean observableBoolean10;
        long j16;
        long j17;
        float dimension;
        long j18;
        in.swiggy.android.viewmodelfactoryutils.f fVarM4;
        long j19;
        ObservableBoolean observableBoolean11;
        boolean z37;
        ObservableBoolean observableBoolean12;
        ObservableBoolean observableBoolean13;
        ObservableField observableField2;
        Integer num2;
        int i16;
        View view3;
        Resources resources;
        int i17;
        long j20;
        ObservableBoolean observableBoolean14;
        boolean z38;
        int iIntValue2;
        in.swiggy.android.mxn.instamart.pathways.e eVar4;
        boolean z39;
        boolean z40;
        in.swiggy.android.clusterwidget.k kVar4;
        int i18;
        in.swiggy.android.clusterwidget.k kVar5;
        int i19;
        boolean z41;
        int i20;
        ObservableField observableField3;
        ObservableBoolean observableBoolean15;
        int i21;
        ObservableField observableField4;
        ObservableBoolean observableBoolean16;
        ObservableBoolean observableBoolean17;
        ObservableBoolean observableBoolean18;
        in.swiggy.android.viewmodelfactoryutils.error.j jVarN4;
        synchronized (this) {
            j2 = this.Q;
            this.Q = 0L;
        }
        in.swiggy.android.discovery.pageviewmodels.k kVar6 = this.N;
        int i22 = 1;
        if ((2145115117 & j2) != 0) {
            if ((j2 & 1610678272) != 0) {
                yVarS4 = kVar6 != null ? kVar6.s4() : null;
                eVar2 = ((j2 & 1610612736) == 0 || yVarS4 == null) ? null : yVarS4.m2;
                j3 = 1635778560;
                ObservableBoolean observableBoolean19 = yVarS4 != null ? yVarS4.Y1 : null;
                R(16, observableBoolean19);
                i13 = (observableBoolean19 != null ? observableBoolean19.b : 0) ^ i22;
            } else {
                j3 = 1635778560;
                yVarS4 = null;
                eVar2 = null;
                i13 = 0;
            }
            if ((j2 & 1610612736) == 0 || kVar6 == null) {
                j4 = 140737488355328L;
                eVar = null;
                i1VarB5 = null;
                iIntValue = 0;
            } else {
                i1VarB5 = kVar6.B5();
                j4 = 140737488355328L;
                iIntValue = ((Number) kVar6.R2.getF87262a()).intValue();
                eVar = kVar6.U2;
            }
            long j21 = j2 & 1879048640;
            if (j21 != 0) {
                b2VarY4 = kVar6 != null ? kVar6.Y4() : null;
                ObservableBoolean observableBoolean20 = b2VarY4 != null ? b2VarY4.f42791l : null;
                R(6, observableBoolean20);
                z11 = observableBoolean20 != null ? observableBoolean20.b : false;
                if (j21 != 0) {
                    j2 = z11 ? j2 | 17592186044416L : j2 | 8796093022208L;
                }
            } else {
                z11 = false;
                b2VarY4 = null;
            }
            if ((j2 & 1610612740) == 0) {
                i3 = 0;
            } else {
                ObservableInt observableInt = kVar6 != null ? kVar6.Y3 : null;
                R(2, observableInt);
                if (observableInt != null) {
                    i3 = observableInt.b;
                } else {
                    i3 = 0;
                }
            }
            if ((j2 & 2119846185) != 0) {
                in.swiggy.android.discovery.usecases.o0 o0VarT5 = kVar6 != null ? kVar6.t4() : null;
                long j22 = j2 & 1610612736;
                if (j22 != 0) {
                    if (o0VarT5 != null) {
                        jVarN4 = o0VarT5.n4();
                        p0Var3 = this.P;
                        if (p0Var3 == null) {
                            p0Var3 = new p0(i22);
                            this.P = p0Var3;
                        }
                        p0Var3.b = o0VarT5;
                    } else {
                        p0Var3 = null;
                        jVarN4 = null;
                    }
                    dVarC = jVarN4 != null ? jVarN4.c() : null;
                    if ((j2 & 1778532361) != 0) {
                        if (o0VarT5 != null) {
                            t1VarW6 = o0VarT5.w4();
                        } else {
                            t1VarW6 = null;
                        }
                        if ((j2 & 1610612737) != 0) {
                            j13 = j2;
                            if (t1VarW6 != null) {
                                observableBoolean18 = t1VarW6.G;
                            } else {
                                observableBoolean18 = null;
                            }
                            R(0, observableBoolean18);
                            z36 = observableBoolean18 != null ? observableBoolean18.b : false;
                            if (j22 != 0 || t1VarW6 == null) {
                                iIntValue2 = 0;
                                eVar4 = null;
                            } else {
                                eVar4 = (in.swiggy.android.mxn.instamart.pathways.e) t1VarW6.I.getF87262a();
                                iIntValue2 = ((Number) t1VarW6.H.getF87262a()).intValue();
                            }
                            if ((j13 & 1610612744) != 0) {
                                i2 = iIntValue2;
                                if (t1VarW6 != null) {
                                    observableBoolean17 = t1VarW6.E;
                                } else {
                                    observableBoolean17 = null;
                                }
                                eVar3 = eVar4;
                                R(3, observableBoolean17);
                                z39 = observableBoolean17 != null ? observableBoolean17.b : false;
                                if ((j13 & 1610629120) != 0) {
                                    if (t1VarW6 != null) {
                                        observableBoolean16 = t1VarW6.C;
                                    } else {
                                        observableBoolean16 = null;
                                    }
                                    z = z39;
                                    R(14, observableBoolean16);
                                    z40 = observableBoolean16 != null ? observableBoolean16.b : false;
                                    if ((j13 & 1610743808) != 0) {
                                        if (t1VarW6 != null) {
                                            observableField4 = t1VarW6.z;
                                        } else {
                                            observableField4 = null;
                                        }
                                        z10 = z40;
                                        R(17, observableField4);
                                        if (observableField4 != null) {
                                            kVar4 = (in.swiggy.android.clusterwidget.k) observableField4.e();
                                        } else {
                                            kVar4 = null;
                                        }
                                        i18 = kVar4 != null ? i22 : 0;
                                        if ((j13 & 1644167168) != 0) {
                                            kVar5 = kVar4;
                                            if (t1VarW6 != null) {
                                                observableBoolean15 = t1VarW6.F;
                                            } else {
                                                observableBoolean15 = null;
                                            }
                                            i21 = i18;
                                            R(25, observableBoolean15);
                                            i19 = i21;
                                            if (observableBoolean15 != null) {
                                                z41 = observableBoolean15.b;
                                                i20 = i21;
                                            }
                                            if ((j13 & 1744830464) != 0) {
                                                if (t1VarW6 != null) {
                                                    observableField3 = t1VarW6.O;
                                                } else {
                                                    observableField3 = null;
                                                }
                                                z4 = z41;
                                                R(27, observableField3);
                                                if (observableField3 != null) {
                                                    c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                                    kVar3 = kVar5;
                                                    i15 = i20;
                                                }
                                            } else {
                                                z4 = z41;
                                            }
                                            kVar3 = kVar5;
                                            c0105b = null;
                                            i15 = i20;
                                        } else {
                                            kVar5 = kVar4;
                                            i19 = i18;
                                        }
                                        z41 = false;
                                        i20 = i19;
                                        if ((j13 & 1744830464) != 0) {
                                            if (t1VarW6 != null) {
                                                observableField3 = t1VarW6.O;
                                            } else {
                                                observableField3 = null;
                                            }
                                            z4 = z41;
                                            R(27, observableField3);
                                            if (observableField3 != null) {
                                                c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                                kVar3 = kVar5;
                                                i15 = i20;
                                            }
                                        } else {
                                            z4 = z41;
                                        }
                                        kVar3 = kVar5;
                                        c0105b = null;
                                        i15 = i20;
                                    } else {
                                        z10 = z40;
                                        kVar4 = null;
                                    }
                                    if ((j13 & 1644167168) != 0) {
                                        kVar5 = kVar4;
                                        if (t1VarW6 != null) {
                                            observableBoolean15 = t1VarW6.F;
                                        } else {
                                            observableBoolean15 = null;
                                        }
                                        i21 = i18;
                                        R(25, observableBoolean15);
                                        i19 = i21;
                                        if (observableBoolean15 != null) {
                                            z41 = observableBoolean15.b;
                                            i20 = i21;
                                        }
                                        if ((j13 & 1744830464) != 0) {
                                            if (t1VarW6 != null) {
                                                observableField3 = t1VarW6.O;
                                            } else {
                                                observableField3 = null;
                                            }
                                            z4 = z41;
                                            R(27, observableField3);
                                            if (observableField3 != null) {
                                                c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                                kVar3 = kVar5;
                                                i15 = i20;
                                            }
                                        } else {
                                            z4 = z41;
                                        }
                                        kVar3 = kVar5;
                                        c0105b = null;
                                        i15 = i20;
                                    } else {
                                        kVar5 = kVar4;
                                        i19 = i18;
                                    }
                                    z41 = false;
                                    i20 = i19;
                                    if ((j13 & 1744830464) != 0) {
                                        if (t1VarW6 != null) {
                                            observableField3 = t1VarW6.O;
                                        } else {
                                            observableField3 = null;
                                        }
                                        z4 = z41;
                                        R(27, observableField3);
                                        if (observableField3 != null) {
                                            c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                            kVar3 = kVar5;
                                            i15 = i20;
                                        }
                                    } else {
                                        z4 = z41;
                                    }
                                    kVar3 = kVar5;
                                    c0105b = null;
                                    i15 = i20;
                                } else {
                                    z = z39;
                                }
                                if ((j13 & 1610743808) != 0) {
                                    if (t1VarW6 != null) {
                                        observableField4 = t1VarW6.z;
                                    } else {
                                        observableField4 = null;
                                    }
                                    z10 = z40;
                                    R(17, observableField4);
                                    if (observableField4 != null) {
                                        kVar4 = (in.swiggy.android.clusterwidget.k) observableField4.e();
                                    } else {
                                        kVar4 = null;
                                    }
                                    if (kVar4 != null) {
                                    }
                                    if ((j13 & 1644167168) != 0) {
                                        kVar5 = kVar4;
                                        if (t1VarW6 != null) {
                                            observableBoolean15 = t1VarW6.F;
                                        } else {
                                            observableBoolean15 = null;
                                        }
                                        i21 = i18;
                                        R(25, observableBoolean15);
                                        i19 = i21;
                                        if (observableBoolean15 != null) {
                                            z41 = observableBoolean15.b;
                                            i20 = i21;
                                        }
                                        if ((j13 & 1744830464) != 0) {
                                            if (t1VarW6 != null) {
                                                observableField3 = t1VarW6.O;
                                            } else {
                                                observableField3 = null;
                                            }
                                            z4 = z41;
                                            R(27, observableField3);
                                            if (observableField3 != null) {
                                                c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                                kVar3 = kVar5;
                                                i15 = i20;
                                            }
                                        } else {
                                            z4 = z41;
                                        }
                                        kVar3 = kVar5;
                                        c0105b = null;
                                        i15 = i20;
                                    } else {
                                        kVar5 = kVar4;
                                        i19 = i18;
                                    }
                                    z41 = false;
                                    i20 = i19;
                                    if ((j13 & 1744830464) != 0) {
                                        if (t1VarW6 != null) {
                                            observableField3 = t1VarW6.O;
                                        } else {
                                            observableField3 = null;
                                        }
                                        z4 = z41;
                                        R(27, observableField3);
                                        if (observableField3 != null) {
                                            c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                            kVar3 = kVar5;
                                            i15 = i20;
                                        }
                                    } else {
                                        z4 = z41;
                                    }
                                    kVar3 = kVar5;
                                    c0105b = null;
                                    i15 = i20;
                                } else {
                                    z10 = z40;
                                    kVar4 = null;
                                }
                                if ((j13 & 1644167168) != 0) {
                                    kVar5 = kVar4;
                                    if (t1VarW6 != null) {
                                        observableBoolean15 = t1VarW6.F;
                                    } else {
                                        observableBoolean15 = null;
                                    }
                                    i21 = i18;
                                    R(25, observableBoolean15);
                                    i19 = i21;
                                    if (observableBoolean15 != null) {
                                        z41 = observableBoolean15.b;
                                        i20 = i21;
                                    }
                                    if ((j13 & 1744830464) != 0) {
                                        if (t1VarW6 != null) {
                                            observableField3 = t1VarW6.O;
                                        } else {
                                            observableField3 = null;
                                        }
                                        z4 = z41;
                                        R(27, observableField3);
                                        if (observableField3 != null) {
                                            c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                            kVar3 = kVar5;
                                            i15 = i20;
                                        }
                                    } else {
                                        z4 = z41;
                                    }
                                    kVar3 = kVar5;
                                    c0105b = null;
                                    i15 = i20;
                                } else {
                                    kVar5 = kVar4;
                                    i19 = i18;
                                }
                                z41 = false;
                                i20 = i19;
                                if ((j13 & 1744830464) != 0) {
                                    if (t1VarW6 != null) {
                                        observableField3 = t1VarW6.O;
                                    } else {
                                        observableField3 = null;
                                    }
                                    z4 = z41;
                                    R(27, observableField3);
                                    if (observableField3 != null) {
                                        c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                        kVar3 = kVar5;
                                        i15 = i20;
                                    }
                                } else {
                                    z4 = z41;
                                }
                                kVar3 = kVar5;
                                c0105b = null;
                                i15 = i20;
                            } else {
                                i2 = iIntValue2;
                                eVar3 = eVar4;
                            }
                            if ((j13 & 1610629120) != 0) {
                                if (t1VarW6 != null) {
                                    observableBoolean16 = t1VarW6.C;
                                } else {
                                    observableBoolean16 = null;
                                }
                                z = z39;
                                R(14, observableBoolean16);
                                if (observableBoolean16 != null) {
                                }
                                if ((j13 & 1610743808) != 0) {
                                    if (t1VarW6 != null) {
                                        observableField4 = t1VarW6.z;
                                    } else {
                                        observableField4 = null;
                                    }
                                    z10 = z40;
                                    R(17, observableField4);
                                    if (observableField4 != null) {
                                        kVar4 = (in.swiggy.android.clusterwidget.k) observableField4.e();
                                    } else {
                                        kVar4 = null;
                                    }
                                    if (kVar4 != null) {
                                    }
                                    if ((j13 & 1644167168) != 0) {
                                        kVar5 = kVar4;
                                        if (t1VarW6 != null) {
                                            observableBoolean15 = t1VarW6.F;
                                        } else {
                                            observableBoolean15 = null;
                                        }
                                        i21 = i18;
                                        R(25, observableBoolean15);
                                        i19 = i21;
                                        if (observableBoolean15 != null) {
                                            z41 = observableBoolean15.b;
                                            i20 = i21;
                                        }
                                        if ((j13 & 1744830464) != 0) {
                                            if (t1VarW6 != null) {
                                                observableField3 = t1VarW6.O;
                                            } else {
                                                observableField3 = null;
                                            }
                                            z4 = z41;
                                            R(27, observableField3);
                                            if (observableField3 != null) {
                                                c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                                kVar3 = kVar5;
                                                i15 = i20;
                                            }
                                        } else {
                                            z4 = z41;
                                        }
                                        kVar3 = kVar5;
                                        c0105b = null;
                                        i15 = i20;
                                    } else {
                                        kVar5 = kVar4;
                                        i19 = i18;
                                    }
                                    z41 = false;
                                    i20 = i19;
                                    if ((j13 & 1744830464) != 0) {
                                        if (t1VarW6 != null) {
                                            observableField3 = t1VarW6.O;
                                        } else {
                                            observableField3 = null;
                                        }
                                        z4 = z41;
                                        R(27, observableField3);
                                        if (observableField3 != null) {
                                            c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                            kVar3 = kVar5;
                                            i15 = i20;
                                        }
                                    } else {
                                        z4 = z41;
                                    }
                                    kVar3 = kVar5;
                                    c0105b = null;
                                    i15 = i20;
                                } else {
                                    z10 = z40;
                                    kVar4 = null;
                                }
                                if ((j13 & 1644167168) != 0) {
                                    kVar5 = kVar4;
                                    if (t1VarW6 != null) {
                                        observableBoolean15 = t1VarW6.F;
                                    } else {
                                        observableBoolean15 = null;
                                    }
                                    i21 = i18;
                                    R(25, observableBoolean15);
                                    i19 = i21;
                                    if (observableBoolean15 != null) {
                                        z41 = observableBoolean15.b;
                                        i20 = i21;
                                    }
                                    if ((j13 & 1744830464) != 0) {
                                        if (t1VarW6 != null) {
                                            observableField3 = t1VarW6.O;
                                        } else {
                                            observableField3 = null;
                                        }
                                        z4 = z41;
                                        R(27, observableField3);
                                        if (observableField3 != null) {
                                            c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                            kVar3 = kVar5;
                                            i15 = i20;
                                        }
                                    } else {
                                        z4 = z41;
                                    }
                                    kVar3 = kVar5;
                                    c0105b = null;
                                    i15 = i20;
                                } else {
                                    kVar5 = kVar4;
                                    i19 = i18;
                                }
                                z41 = false;
                                i20 = i19;
                                if ((j13 & 1744830464) != 0) {
                                    if (t1VarW6 != null) {
                                        observableField3 = t1VarW6.O;
                                    } else {
                                        observableField3 = null;
                                    }
                                    z4 = z41;
                                    R(27, observableField3);
                                    if (observableField3 != null) {
                                        c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                        kVar3 = kVar5;
                                        i15 = i20;
                                    }
                                } else {
                                    z4 = z41;
                                }
                                kVar3 = kVar5;
                                c0105b = null;
                                i15 = i20;
                            } else {
                                z = z39;
                            }
                            if ((j13 & 1610743808) != 0) {
                                if (t1VarW6 != null) {
                                    observableField4 = t1VarW6.z;
                                } else {
                                    observableField4 = null;
                                }
                                z10 = z40;
                                R(17, observableField4);
                                if (observableField4 != null) {
                                    kVar4 = (in.swiggy.android.clusterwidget.k) observableField4.e();
                                } else {
                                    kVar4 = null;
                                }
                                if (kVar4 != null) {
                                }
                                if ((j13 & 1644167168) != 0) {
                                    kVar5 = kVar4;
                                    if (t1VarW6 != null) {
                                        observableBoolean15 = t1VarW6.F;
                                    } else {
                                        observableBoolean15 = null;
                                    }
                                    i21 = i18;
                                    R(25, observableBoolean15);
                                    i19 = i21;
                                    if (observableBoolean15 != null) {
                                        z41 = observableBoolean15.b;
                                        i20 = i21;
                                    }
                                    if ((j13 & 1744830464) != 0) {
                                        if (t1VarW6 != null) {
                                            observableField3 = t1VarW6.O;
                                        } else {
                                            observableField3 = null;
                                        }
                                        z4 = z41;
                                        R(27, observableField3);
                                        if (observableField3 != null) {
                                            c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                            kVar3 = kVar5;
                                            i15 = i20;
                                        }
                                    } else {
                                        z4 = z41;
                                    }
                                    kVar3 = kVar5;
                                    c0105b = null;
                                    i15 = i20;
                                } else {
                                    kVar5 = kVar4;
                                    i19 = i18;
                                }
                                z41 = false;
                                i20 = i19;
                                if ((j13 & 1744830464) != 0) {
                                    if (t1VarW6 != null) {
                                        observableField3 = t1VarW6.O;
                                    } else {
                                        observableField3 = null;
                                    }
                                    z4 = z41;
                                    R(27, observableField3);
                                    if (observableField3 != null) {
                                        c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                        kVar3 = kVar5;
                                        i15 = i20;
                                    }
                                } else {
                                    z4 = z41;
                                }
                                kVar3 = kVar5;
                                c0105b = null;
                                i15 = i20;
                            } else {
                                z10 = z40;
                                kVar4 = null;
                            }
                            if ((j13 & 1644167168) != 0) {
                                kVar5 = kVar4;
                                if (t1VarW6 != null) {
                                    observableBoolean15 = t1VarW6.F;
                                } else {
                                    observableBoolean15 = null;
                                }
                                i21 = i18;
                                R(25, observableBoolean15);
                                i19 = i21;
                                if (observableBoolean15 != null) {
                                    z41 = observableBoolean15.b;
                                    i20 = i21;
                                }
                                if ((j13 & 1744830464) != 0) {
                                    if (t1VarW6 != null) {
                                        observableField3 = t1VarW6.O;
                                    } else {
                                        observableField3 = null;
                                    }
                                    z4 = z41;
                                    R(27, observableField3);
                                    if (observableField3 != null) {
                                        c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                        kVar3 = kVar5;
                                        i15 = i20;
                                    }
                                } else {
                                    z4 = z41;
                                }
                                kVar3 = kVar5;
                                c0105b = null;
                                i15 = i20;
                            } else {
                                kVar5 = kVar4;
                                i19 = i18;
                            }
                            z41 = false;
                            i20 = i19;
                            if ((j13 & 1744830464) != 0) {
                                if (t1VarW6 != null) {
                                    observableField3 = t1VarW6.O;
                                } else {
                                    observableField3 = null;
                                }
                                z4 = z41;
                                R(27, observableField3);
                                if (observableField3 != null) {
                                    c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                    kVar3 = kVar5;
                                    i15 = i20;
                                }
                            } else {
                                z4 = z41;
                            }
                            kVar3 = kVar5;
                            c0105b = null;
                            i15 = i20;
                        } else {
                            j13 = j2;
                        }
                        if (j22 != 0) {
                            iIntValue2 = 0;
                            eVar4 = null;
                        } else {
                            iIntValue2 = 0;
                            eVar4 = null;
                        }
                        if ((j13 & 1610612744) != 0) {
                            i2 = iIntValue2;
                            if (t1VarW6 != null) {
                                observableBoolean17 = t1VarW6.E;
                            } else {
                                observableBoolean17 = null;
                            }
                            eVar3 = eVar4;
                            R(3, observableBoolean17);
                            if (observableBoolean17 != null) {
                            }
                            if ((j13 & 1610629120) != 0) {
                                if (t1VarW6 != null) {
                                    observableBoolean16 = t1VarW6.C;
                                } else {
                                    observableBoolean16 = null;
                                }
                                z = z39;
                                R(14, observableBoolean16);
                                if (observableBoolean16 != null) {
                                }
                                if ((j13 & 1610743808) != 0) {
                                    if (t1VarW6 != null) {
                                        observableField4 = t1VarW6.z;
                                    } else {
                                        observableField4 = null;
                                    }
                                    z10 = z40;
                                    R(17, observableField4);
                                    if (observableField4 != null) {
                                        kVar4 = (in.swiggy.android.clusterwidget.k) observableField4.e();
                                    } else {
                                        kVar4 = null;
                                    }
                                    if (kVar4 != null) {
                                    }
                                    if ((j13 & 1644167168) != 0) {
                                        kVar5 = kVar4;
                                        if (t1VarW6 != null) {
                                            observableBoolean15 = t1VarW6.F;
                                        } else {
                                            observableBoolean15 = null;
                                        }
                                        i21 = i18;
                                        R(25, observableBoolean15);
                                        i19 = i21;
                                        if (observableBoolean15 != null) {
                                            z41 = observableBoolean15.b;
                                            i20 = i21;
                                        }
                                        if ((j13 & 1744830464) != 0) {
                                            if (t1VarW6 != null) {
                                                observableField3 = t1VarW6.O;
                                            } else {
                                                observableField3 = null;
                                            }
                                            z4 = z41;
                                            R(27, observableField3);
                                            if (observableField3 != null) {
                                                c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                                kVar3 = kVar5;
                                                i15 = i20;
                                            }
                                        } else {
                                            z4 = z41;
                                        }
                                        kVar3 = kVar5;
                                        c0105b = null;
                                        i15 = i20;
                                    } else {
                                        kVar5 = kVar4;
                                        i19 = i18;
                                    }
                                    z41 = false;
                                    i20 = i19;
                                    if ((j13 & 1744830464) != 0) {
                                        if (t1VarW6 != null) {
                                            observableField3 = t1VarW6.O;
                                        } else {
                                            observableField3 = null;
                                        }
                                        z4 = z41;
                                        R(27, observableField3);
                                        if (observableField3 != null) {
                                            c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                            kVar3 = kVar5;
                                            i15 = i20;
                                        }
                                    } else {
                                        z4 = z41;
                                    }
                                    kVar3 = kVar5;
                                    c0105b = null;
                                    i15 = i20;
                                } else {
                                    z10 = z40;
                                    kVar4 = null;
                                }
                                if ((j13 & 1644167168) != 0) {
                                    kVar5 = kVar4;
                                    if (t1VarW6 != null) {
                                        observableBoolean15 = t1VarW6.F;
                                    } else {
                                        observableBoolean15 = null;
                                    }
                                    i21 = i18;
                                    R(25, observableBoolean15);
                                    i19 = i21;
                                    if (observableBoolean15 != null) {
                                        z41 = observableBoolean15.b;
                                        i20 = i21;
                                    }
                                    if ((j13 & 1744830464) != 0) {
                                        if (t1VarW6 != null) {
                                            observableField3 = t1VarW6.O;
                                        } else {
                                            observableField3 = null;
                                        }
                                        z4 = z41;
                                        R(27, observableField3);
                                        if (observableField3 != null) {
                                            c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                            kVar3 = kVar5;
                                            i15 = i20;
                                        }
                                    } else {
                                        z4 = z41;
                                    }
                                    kVar3 = kVar5;
                                    c0105b = null;
                                    i15 = i20;
                                } else {
                                    kVar5 = kVar4;
                                    i19 = i18;
                                }
                                z41 = false;
                                i20 = i19;
                                if ((j13 & 1744830464) != 0) {
                                    if (t1VarW6 != null) {
                                        observableField3 = t1VarW6.O;
                                    } else {
                                        observableField3 = null;
                                    }
                                    z4 = z41;
                                    R(27, observableField3);
                                    if (observableField3 != null) {
                                        c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                        kVar3 = kVar5;
                                        i15 = i20;
                                    }
                                } else {
                                    z4 = z41;
                                }
                                kVar3 = kVar5;
                                c0105b = null;
                                i15 = i20;
                            } else {
                                z = z39;
                            }
                            if ((j13 & 1610743808) != 0) {
                                if (t1VarW6 != null) {
                                    observableField4 = t1VarW6.z;
                                } else {
                                    observableField4 = null;
                                }
                                z10 = z40;
                                R(17, observableField4);
                                if (observableField4 != null) {
                                    kVar4 = (in.swiggy.android.clusterwidget.k) observableField4.e();
                                } else {
                                    kVar4 = null;
                                }
                                if (kVar4 != null) {
                                }
                                if ((j13 & 1644167168) != 0) {
                                    kVar5 = kVar4;
                                    if (t1VarW6 != null) {
                                        observableBoolean15 = t1VarW6.F;
                                    } else {
                                        observableBoolean15 = null;
                                    }
                                    i21 = i18;
                                    R(25, observableBoolean15);
                                    i19 = i21;
                                    if (observableBoolean15 != null) {
                                        z41 = observableBoolean15.b;
                                        i20 = i21;
                                    }
                                    if ((j13 & 1744830464) != 0) {
                                        if (t1VarW6 != null) {
                                            observableField3 = t1VarW6.O;
                                        } else {
                                            observableField3 = null;
                                        }
                                        z4 = z41;
                                        R(27, observableField3);
                                        if (observableField3 != null) {
                                            c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                            kVar3 = kVar5;
                                            i15 = i20;
                                        }
                                    } else {
                                        z4 = z41;
                                    }
                                    kVar3 = kVar5;
                                    c0105b = null;
                                    i15 = i20;
                                } else {
                                    kVar5 = kVar4;
                                    i19 = i18;
                                }
                                z41 = false;
                                i20 = i19;
                                if ((j13 & 1744830464) != 0) {
                                    if (t1VarW6 != null) {
                                        observableField3 = t1VarW6.O;
                                    } else {
                                        observableField3 = null;
                                    }
                                    z4 = z41;
                                    R(27, observableField3);
                                    if (observableField3 != null) {
                                        c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                        kVar3 = kVar5;
                                        i15 = i20;
                                    }
                                } else {
                                    z4 = z41;
                                }
                                kVar3 = kVar5;
                                c0105b = null;
                                i15 = i20;
                            } else {
                                z10 = z40;
                                kVar4 = null;
                            }
                            if ((j13 & 1644167168) != 0) {
                                kVar5 = kVar4;
                                if (t1VarW6 != null) {
                                    observableBoolean15 = t1VarW6.F;
                                } else {
                                    observableBoolean15 = null;
                                }
                                i21 = i18;
                                R(25, observableBoolean15);
                                i19 = i21;
                                if (observableBoolean15 != null) {
                                    z41 = observableBoolean15.b;
                                    i20 = i21;
                                }
                                if ((j13 & 1744830464) != 0) {
                                    if (t1VarW6 != null) {
                                        observableField3 = t1VarW6.O;
                                    } else {
                                        observableField3 = null;
                                    }
                                    z4 = z41;
                                    R(27, observableField3);
                                    if (observableField3 != null) {
                                        c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                        kVar3 = kVar5;
                                        i15 = i20;
                                    }
                                } else {
                                    z4 = z41;
                                }
                                kVar3 = kVar5;
                                c0105b = null;
                                i15 = i20;
                            } else {
                                kVar5 = kVar4;
                                i19 = i18;
                            }
                            z41 = false;
                            i20 = i19;
                            if ((j13 & 1744830464) != 0) {
                                if (t1VarW6 != null) {
                                    observableField3 = t1VarW6.O;
                                } else {
                                    observableField3 = null;
                                }
                                z4 = z41;
                                R(27, observableField3);
                                if (observableField3 != null) {
                                    c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                    kVar3 = kVar5;
                                    i15 = i20;
                                }
                            } else {
                                z4 = z41;
                            }
                            kVar3 = kVar5;
                            c0105b = null;
                            i15 = i20;
                        } else {
                            i2 = iIntValue2;
                            eVar3 = eVar4;
                        }
                        if ((j13 & 1610629120) != 0) {
                            if (t1VarW6 != null) {
                                observableBoolean16 = t1VarW6.C;
                            } else {
                                observableBoolean16 = null;
                            }
                            z = z39;
                            R(14, observableBoolean16);
                            if (observableBoolean16 != null) {
                            }
                            if ((j13 & 1610743808) != 0) {
                                if (t1VarW6 != null) {
                                    observableField4 = t1VarW6.z;
                                } else {
                                    observableField4 = null;
                                }
                                z10 = z40;
                                R(17, observableField4);
                                if (observableField4 != null) {
                                    kVar4 = (in.swiggy.android.clusterwidget.k) observableField4.e();
                                } else {
                                    kVar4 = null;
                                }
                                if (kVar4 != null) {
                                }
                                if ((j13 & 1644167168) != 0) {
                                    kVar5 = kVar4;
                                    if (t1VarW6 != null) {
                                        observableBoolean15 = t1VarW6.F;
                                    } else {
                                        observableBoolean15 = null;
                                    }
                                    i21 = i18;
                                    R(25, observableBoolean15);
                                    i19 = i21;
                                    if (observableBoolean15 != null) {
                                        z41 = observableBoolean15.b;
                                        i20 = i21;
                                    }
                                    if ((j13 & 1744830464) != 0) {
                                        if (t1VarW6 != null) {
                                            observableField3 = t1VarW6.O;
                                        } else {
                                            observableField3 = null;
                                        }
                                        z4 = z41;
                                        R(27, observableField3);
                                        if (observableField3 != null) {
                                            c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                            kVar3 = kVar5;
                                            i15 = i20;
                                        }
                                    } else {
                                        z4 = z41;
                                    }
                                    kVar3 = kVar5;
                                    c0105b = null;
                                    i15 = i20;
                                } else {
                                    kVar5 = kVar4;
                                    i19 = i18;
                                }
                                z41 = false;
                                i20 = i19;
                                if ((j13 & 1744830464) != 0) {
                                    if (t1VarW6 != null) {
                                        observableField3 = t1VarW6.O;
                                    } else {
                                        observableField3 = null;
                                    }
                                    z4 = z41;
                                    R(27, observableField3);
                                    if (observableField3 != null) {
                                        c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                        kVar3 = kVar5;
                                        i15 = i20;
                                    }
                                } else {
                                    z4 = z41;
                                }
                                kVar3 = kVar5;
                                c0105b = null;
                                i15 = i20;
                            } else {
                                z10 = z40;
                                kVar4 = null;
                            }
                            if ((j13 & 1644167168) != 0) {
                                kVar5 = kVar4;
                                if (t1VarW6 != null) {
                                    observableBoolean15 = t1VarW6.F;
                                } else {
                                    observableBoolean15 = null;
                                }
                                i21 = i18;
                                R(25, observableBoolean15);
                                i19 = i21;
                                if (observableBoolean15 != null) {
                                    z41 = observableBoolean15.b;
                                    i20 = i21;
                                }
                                if ((j13 & 1744830464) != 0) {
                                    if (t1VarW6 != null) {
                                        observableField3 = t1VarW6.O;
                                    } else {
                                        observableField3 = null;
                                    }
                                    z4 = z41;
                                    R(27, observableField3);
                                    if (observableField3 != null) {
                                        c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                        kVar3 = kVar5;
                                        i15 = i20;
                                    }
                                } else {
                                    z4 = z41;
                                }
                                kVar3 = kVar5;
                                c0105b = null;
                                i15 = i20;
                            } else {
                                kVar5 = kVar4;
                                i19 = i18;
                            }
                            z41 = false;
                            i20 = i19;
                            if ((j13 & 1744830464) != 0) {
                                if (t1VarW6 != null) {
                                    observableField3 = t1VarW6.O;
                                } else {
                                    observableField3 = null;
                                }
                                z4 = z41;
                                R(27, observableField3);
                                if (observableField3 != null) {
                                    c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                    kVar3 = kVar5;
                                    i15 = i20;
                                }
                            } else {
                                z4 = z41;
                            }
                            kVar3 = kVar5;
                            c0105b = null;
                            i15 = i20;
                        } else {
                            z = z39;
                        }
                        if ((j13 & 1610743808) != 0) {
                            if (t1VarW6 != null) {
                                observableField4 = t1VarW6.z;
                            } else {
                                observableField4 = null;
                            }
                            z10 = z40;
                            R(17, observableField4);
                            if (observableField4 != null) {
                                kVar4 = (in.swiggy.android.clusterwidget.k) observableField4.e();
                            } else {
                                kVar4 = null;
                            }
                            if (kVar4 != null) {
                            }
                            if ((j13 & 1644167168) != 0) {
                                kVar5 = kVar4;
                                if (t1VarW6 != null) {
                                    observableBoolean15 = t1VarW6.F;
                                } else {
                                    observableBoolean15 = null;
                                }
                                i21 = i18;
                                R(25, observableBoolean15);
                                i19 = i21;
                                if (observableBoolean15 != null) {
                                    z41 = observableBoolean15.b;
                                    i20 = i21;
                                }
                                if ((j13 & 1744830464) != 0) {
                                    if (t1VarW6 != null) {
                                        observableField3 = t1VarW6.O;
                                    } else {
                                        observableField3 = null;
                                    }
                                    z4 = z41;
                                    R(27, observableField3);
                                    if (observableField3 != null) {
                                        c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                        kVar3 = kVar5;
                                        i15 = i20;
                                    }
                                } else {
                                    z4 = z41;
                                }
                                kVar3 = kVar5;
                                c0105b = null;
                                i15 = i20;
                            } else {
                                kVar5 = kVar4;
                                i19 = i18;
                            }
                            z41 = false;
                            i20 = i19;
                            if ((j13 & 1744830464) != 0) {
                                if (t1VarW6 != null) {
                                    observableField3 = t1VarW6.O;
                                } else {
                                    observableField3 = null;
                                }
                                z4 = z41;
                                R(27, observableField3);
                                if (observableField3 != null) {
                                    c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                    kVar3 = kVar5;
                                    i15 = i20;
                                }
                            } else {
                                z4 = z41;
                            }
                            kVar3 = kVar5;
                            c0105b = null;
                            i15 = i20;
                        } else {
                            z10 = z40;
                            kVar4 = null;
                        }
                        if ((j13 & 1644167168) != 0) {
                            kVar5 = kVar4;
                            if (t1VarW6 != null) {
                                observableBoolean15 = t1VarW6.F;
                            } else {
                                observableBoolean15 = null;
                            }
                            i21 = i18;
                            R(25, observableBoolean15);
                            i19 = i21;
                            if (observableBoolean15 != null) {
                                z41 = observableBoolean15.b;
                                i20 = i21;
                            }
                            if ((j13 & 1744830464) != 0) {
                                if (t1VarW6 != null) {
                                    observableField3 = t1VarW6.O;
                                } else {
                                    observableField3 = null;
                                }
                                z4 = z41;
                                R(27, observableField3);
                                if (observableField3 != null) {
                                    c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                    kVar3 = kVar5;
                                    i15 = i20;
                                }
                            } else {
                                z4 = z41;
                            }
                            kVar3 = kVar5;
                            c0105b = null;
                            i15 = i20;
                        } else {
                            kVar5 = kVar4;
                            i19 = i18;
                        }
                        z41 = false;
                        i20 = i19;
                        if ((j13 & 1744830464) != 0) {
                            if (t1VarW6 != null) {
                                observableField3 = t1VarW6.O;
                            } else {
                                observableField3 = null;
                            }
                            z4 = z41;
                            R(27, observableField3);
                            if (observableField3 != null) {
                                c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                kVar3 = kVar5;
                                i15 = i20;
                            }
                        } else {
                            z4 = z41;
                        }
                        kVar3 = kVar5;
                        c0105b = null;
                        i15 = i20;
                    } else {
                        j13 = j2;
                        i22 = i22;
                        kVar3 = null;
                        c0105b = null;
                        t1VarW6 = null;
                        z36 = false;
                        i2 = 0;
                        eVar3 = null;
                        z = false;
                        z10 = false;
                        i15 = 0;
                        z4 = false;
                    }
                    j14 = j13 & 1677721856;
                    kVar = kVar3;
                    if (j14 != 0) {
                        if (o0VarT5 != null) {
                            observableBoolean14 = o0VarT5.W2;
                        } else {
                            observableBoolean14 = null;
                        }
                        R(8, observableBoolean14);
                        if (observableBoolean14 != null) {
                            z38 = observableBoolean14.b;
                        } else {
                            z38 = false;
                        }
                        if (j14 != 0) {
                            if (z38) {
                                j13 |= 21474836480L;
                            } else {
                                j13 |= 10737418240L;
                            }
                        }
                        long j23 = j13;
                        observableBoolean10 = observableBoolean14;
                        z6 = z38;
                        j15 = j23;
                    } else {
                        j15 = j13;
                        observableBoolean10 = null;
                        z6 = false;
                    }
                    j16 = j15 & 1610614784;
                    j17 = j15;
                    if (j16 != 0) {
                        if (o0VarT5 != null) {
                            observableField2 = o0VarT5.s4;
                        } else {
                            observableField2 = null;
                        }
                        R(11, observableField2);
                        if (observableField2 != null) {
                            num2 = (Integer) observableField2.e();
                        } else {
                            num2 = null;
                        }
                        if (androidx.databinding.z.F(num2) == 0) {
                            i16 = i22;
                        } else {
                            i16 = 0;
                        }
                        if (j16 != 0) {
                            if (i16 != 0) {
                                j20 = 70368744177664L;
                            } else {
                                j20 = 35184372088832L;
                            }
                            j17 |= j20;
                        }
                        view3 = this.f10142e;
                        if (i16 != 0) {
                            resources = view3.getResources();
                            i17 = in.swiggy.android.commonsui.ui.g.dimen_56dp;
                        } else {
                            resources = view3.getResources();
                            i17 = in.swiggy.android.commonapp.f.dimen_0dp;
                        }
                        dimension = resources.getDimension(i17);
                        j15 = j17;
                    } else {
                        dimension = 0.0f;
                    }
                    if ((j15 & 1611137024) != 0) {
                        j18 = j15;
                        if (o0VarT5 != null) {
                            observableBoolean13 = o0VarT5.l3;
                        } else {
                            observableBoolean13 = null;
                        }
                        R(19, observableBoolean13);
                        z8 = observableBoolean13 != null ? observableBoolean13.b : false;
                        if ((j18 & 1611661312) != 0) {
                            if (o0VarT5 != null) {
                                fVarM4 = o0VarT5.m4();
                            } else {
                                fVarM4 = null;
                            }
                            R(20, fVarM4);
                        } else {
                            fVarM4 = null;
                        }
                        if ((j18 & 1614807040) != 0) {
                            if (o0VarT5 != null) {
                                observableBoolean12 = o0VarT5.g3;
                            } else {
                                observableBoolean12 = null;
                            }
                            fVar = fVarM4;
                            R(22, observableBoolean12);
                            boolean z42 = observableBoolean12 != null ? observableBoolean12.b : false;
                            j19 = j18 & 1879048224;
                            z9 = z42;
                            if (j19 != 0) {
                                if (o0VarT5 != null) {
                                    observableBoolean11 = o0VarT5.i3;
                                } else {
                                    observableBoolean11 = null;
                                }
                                R(28, observableBoolean11);
                                if (observableBoolean11 != null) {
                                    z37 = observableBoolean11.b;
                                } else {
                                    z37 = false;
                                }
                                if (j19 != 0) {
                                    if (z37) {
                                        j18 |= 281474976710656L;
                                    } else {
                                        j18 |= j4;
                                    }
                                }
                                in.swiggy.android.discovery.usecases.o0 o0Var3 = o0VarT5;
                                observableBoolean = observableBoolean11;
                                ObservableBoolean observableBoolean21 = observableBoolean10;
                                z7 = z37;
                                j2 = j18;
                                f3 = dimension;
                                z2 = z36;
                                observableBoolean2 = observableBoolean21;
                                p0Var = p0Var3;
                                t1VarW4 = t1VarW6;
                                o0VarT4 = o0Var3;
                                i14 = i15;
                            } else {
                                j2 = j18;
                                f3 = dimension;
                                z2 = z36;
                                observableBoolean2 = observableBoolean10;
                                z7 = false;
                                p0Var = p0Var3;
                                t1VarW4 = t1VarW6;
                                o0VarT4 = o0VarT5;
                                observableBoolean = null;
                                i14 = i15;
                            }
                        } else {
                            fVar = fVarM4;
                        }
                        j19 = j18 & 1879048224;
                        z9 = z42;
                        if (j19 != 0) {
                            if (o0VarT5 != null) {
                                observableBoolean11 = o0VarT5.i3;
                            } else {
                                observableBoolean11 = null;
                            }
                            R(28, observableBoolean11);
                            if (observableBoolean11 != null) {
                                z37 = observableBoolean11.b;
                            } else {
                                z37 = false;
                            }
                            if (j19 != 0) {
                                if (z37) {
                                    j18 |= 281474976710656L;
                                } else {
                                    j18 |= j4;
                                }
                            }
                            in.swiggy.android.discovery.usecases.o0 o0Var4 = o0VarT5;
                            observableBoolean = observableBoolean11;
                            ObservableBoolean observableBoolean22 = observableBoolean10;
                            z7 = z37;
                            j2 = j18;
                            f3 = dimension;
                            z2 = z36;
                            observableBoolean2 = observableBoolean22;
                            p0Var = p0Var3;
                            t1VarW4 = t1VarW6;
                            o0VarT4 = o0Var4;
                            i14 = i15;
                        } else {
                            j2 = j18;
                            f3 = dimension;
                            z2 = z36;
                            observableBoolean2 = observableBoolean10;
                            z7 = false;
                            p0Var = p0Var3;
                            t1VarW4 = t1VarW6;
                            o0VarT4 = o0VarT5;
                            observableBoolean = null;
                            i14 = i15;
                        }
                    } else {
                        j18 = j15;
                    }
                    if ((j18 & 1611661312) != 0) {
                        if (o0VarT5 != null) {
                            fVarM4 = o0VarT5.m4();
                        } else {
                            fVarM4 = null;
                        }
                        R(20, fVarM4);
                    } else {
                        fVarM4 = null;
                    }
                    if ((j18 & 1614807040) != 0) {
                        if (o0VarT5 != null) {
                            observableBoolean12 = o0VarT5.g3;
                        } else {
                            observableBoolean12 = null;
                        }
                        fVar = fVarM4;
                        R(22, observableBoolean12);
                        if (observableBoolean12 != null) {
                        }
                        j19 = j18 & 1879048224;
                        z9 = z42;
                        if (j19 != 0) {
                            if (o0VarT5 != null) {
                                observableBoolean11 = o0VarT5.i3;
                            } else {
                                observableBoolean11 = null;
                            }
                            R(28, observableBoolean11);
                            if (observableBoolean11 != null) {
                                z37 = observableBoolean11.b;
                            } else {
                                z37 = false;
                            }
                            if (j19 != 0) {
                                if (z37) {
                                    j18 |= 281474976710656L;
                                } else {
                                    j18 |= j4;
                                }
                            }
                            in.swiggy.android.discovery.usecases.o0 o0Var5 = o0VarT5;
                            observableBoolean = observableBoolean11;
                            ObservableBoolean observableBoolean23 = observableBoolean10;
                            z7 = z37;
                            j2 = j18;
                            f3 = dimension;
                            z2 = z36;
                            observableBoolean2 = observableBoolean23;
                            p0Var = p0Var3;
                            t1VarW4 = t1VarW6;
                            o0VarT4 = o0Var5;
                            i14 = i15;
                        } else {
                            j2 = j18;
                            f3 = dimension;
                            z2 = z36;
                            observableBoolean2 = observableBoolean10;
                            z7 = false;
                            p0Var = p0Var3;
                            t1VarW4 = t1VarW6;
                            o0VarT4 = o0VarT5;
                            observableBoolean = null;
                            i14 = i15;
                        }
                    } else {
                        fVar = fVarM4;
                    }
                    j19 = j18 & 1879048224;
                    z9 = z42;
                    if (j19 != 0) {
                        if (o0VarT5 != null) {
                            observableBoolean11 = o0VarT5.i3;
                        } else {
                            observableBoolean11 = null;
                        }
                        R(28, observableBoolean11);
                        if (observableBoolean11 != null) {
                            z37 = observableBoolean11.b;
                        } else {
                            z37 = false;
                        }
                        if (j19 != 0) {
                            if (z37) {
                                j18 |= 281474976710656L;
                            } else {
                                j18 |= j4;
                            }
                        }
                        in.swiggy.android.discovery.usecases.o0 o0Var6 = o0VarT5;
                        observableBoolean = observableBoolean11;
                        ObservableBoolean observableBoolean24 = observableBoolean10;
                        z7 = z37;
                        j2 = j18;
                        f3 = dimension;
                        z2 = z36;
                        observableBoolean2 = observableBoolean24;
                        p0Var = p0Var3;
                        t1VarW4 = t1VarW6;
                        o0VarT4 = o0Var6;
                        i14 = i15;
                    } else {
                        j2 = j18;
                        f3 = dimension;
                        z2 = z36;
                        observableBoolean2 = observableBoolean10;
                        z7 = false;
                        p0Var = p0Var3;
                        t1VarW4 = t1VarW6;
                        o0VarT4 = o0VarT5;
                        observableBoolean = null;
                        i14 = i15;
                    }
                } else {
                    p0Var3 = null;
                }
                if ((j2 & 1778532361) != 0) {
                    if (o0VarT5 != null) {
                        t1VarW6 = o0VarT5.w4();
                    } else {
                        t1VarW6 = null;
                    }
                    if ((j2 & 1610612737) != 0) {
                        j13 = j2;
                        if (t1VarW6 != null) {
                            observableBoolean18 = t1VarW6.G;
                        } else {
                            observableBoolean18 = null;
                        }
                        R(0, observableBoolean18);
                        if (observableBoolean18 != null) {
                        }
                        if (j22 != 0) {
                            iIntValue2 = 0;
                            eVar4 = null;
                        } else {
                            iIntValue2 = 0;
                            eVar4 = null;
                        }
                        if ((j13 & 1610612744) != 0) {
                            i2 = iIntValue2;
                            if (t1VarW6 != null) {
                                observableBoolean17 = t1VarW6.E;
                            } else {
                                observableBoolean17 = null;
                            }
                            eVar3 = eVar4;
                            R(3, observableBoolean17);
                            if (observableBoolean17 != null) {
                            }
                            if ((j13 & 1610629120) != 0) {
                                if (t1VarW6 != null) {
                                    observableBoolean16 = t1VarW6.C;
                                } else {
                                    observableBoolean16 = null;
                                }
                                z = z39;
                                R(14, observableBoolean16);
                                if (observableBoolean16 != null) {
                                }
                                if ((j13 & 1610743808) != 0) {
                                    if (t1VarW6 != null) {
                                        observableField4 = t1VarW6.z;
                                    } else {
                                        observableField4 = null;
                                    }
                                    z10 = z40;
                                    R(17, observableField4);
                                    if (observableField4 != null) {
                                        kVar4 = (in.swiggy.android.clusterwidget.k) observableField4.e();
                                    } else {
                                        kVar4 = null;
                                    }
                                    if (kVar4 != null) {
                                    }
                                    if ((j13 & 1644167168) != 0) {
                                        kVar5 = kVar4;
                                        if (t1VarW6 != null) {
                                            observableBoolean15 = t1VarW6.F;
                                        } else {
                                            observableBoolean15 = null;
                                        }
                                        i21 = i18;
                                        R(25, observableBoolean15);
                                        i19 = i21;
                                        if (observableBoolean15 != null) {
                                            z41 = observableBoolean15.b;
                                            i20 = i21;
                                        }
                                        if ((j13 & 1744830464) != 0) {
                                            if (t1VarW6 != null) {
                                                observableField3 = t1VarW6.O;
                                            } else {
                                                observableField3 = null;
                                            }
                                            z4 = z41;
                                            R(27, observableField3);
                                            if (observableField3 != null) {
                                                c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                                kVar3 = kVar5;
                                                i15 = i20;
                                            }
                                        } else {
                                            z4 = z41;
                                        }
                                        kVar3 = kVar5;
                                        c0105b = null;
                                        i15 = i20;
                                    } else {
                                        kVar5 = kVar4;
                                        i19 = i18;
                                    }
                                    z41 = false;
                                    i20 = i19;
                                    if ((j13 & 1744830464) != 0) {
                                        if (t1VarW6 != null) {
                                            observableField3 = t1VarW6.O;
                                        } else {
                                            observableField3 = null;
                                        }
                                        z4 = z41;
                                        R(27, observableField3);
                                        if (observableField3 != null) {
                                            c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                            kVar3 = kVar5;
                                            i15 = i20;
                                        }
                                    } else {
                                        z4 = z41;
                                    }
                                    kVar3 = kVar5;
                                    c0105b = null;
                                    i15 = i20;
                                } else {
                                    z10 = z40;
                                    kVar4 = null;
                                }
                                if ((j13 & 1644167168) != 0) {
                                    kVar5 = kVar4;
                                    if (t1VarW6 != null) {
                                        observableBoolean15 = t1VarW6.F;
                                    } else {
                                        observableBoolean15 = null;
                                    }
                                    i21 = i18;
                                    R(25, observableBoolean15);
                                    i19 = i21;
                                    if (observableBoolean15 != null) {
                                        z41 = observableBoolean15.b;
                                        i20 = i21;
                                    }
                                    if ((j13 & 1744830464) != 0) {
                                        if (t1VarW6 != null) {
                                            observableField3 = t1VarW6.O;
                                        } else {
                                            observableField3 = null;
                                        }
                                        z4 = z41;
                                        R(27, observableField3);
                                        if (observableField3 != null) {
                                            c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                            kVar3 = kVar5;
                                            i15 = i20;
                                        }
                                    } else {
                                        z4 = z41;
                                    }
                                    kVar3 = kVar5;
                                    c0105b = null;
                                    i15 = i20;
                                } else {
                                    kVar5 = kVar4;
                                    i19 = i18;
                                }
                                z41 = false;
                                i20 = i19;
                                if ((j13 & 1744830464) != 0) {
                                    if (t1VarW6 != null) {
                                        observableField3 = t1VarW6.O;
                                    } else {
                                        observableField3 = null;
                                    }
                                    z4 = z41;
                                    R(27, observableField3);
                                    if (observableField3 != null) {
                                        c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                        kVar3 = kVar5;
                                        i15 = i20;
                                    }
                                } else {
                                    z4 = z41;
                                }
                                kVar3 = kVar5;
                                c0105b = null;
                                i15 = i20;
                            } else {
                                z = z39;
                            }
                            if ((j13 & 1610743808) != 0) {
                                if (t1VarW6 != null) {
                                    observableField4 = t1VarW6.z;
                                } else {
                                    observableField4 = null;
                                }
                                z10 = z40;
                                R(17, observableField4);
                                if (observableField4 != null) {
                                    kVar4 = (in.swiggy.android.clusterwidget.k) observableField4.e();
                                } else {
                                    kVar4 = null;
                                }
                                if (kVar4 != null) {
                                }
                                if ((j13 & 1644167168) != 0) {
                                    kVar5 = kVar4;
                                    if (t1VarW6 != null) {
                                        observableBoolean15 = t1VarW6.F;
                                    } else {
                                        observableBoolean15 = null;
                                    }
                                    i21 = i18;
                                    R(25, observableBoolean15);
                                    i19 = i21;
                                    if (observableBoolean15 != null) {
                                        z41 = observableBoolean15.b;
                                        i20 = i21;
                                    }
                                    if ((j13 & 1744830464) != 0) {
                                        if (t1VarW6 != null) {
                                            observableField3 = t1VarW6.O;
                                        } else {
                                            observableField3 = null;
                                        }
                                        z4 = z41;
                                        R(27, observableField3);
                                        if (observableField3 != null) {
                                            c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                            kVar3 = kVar5;
                                            i15 = i20;
                                        }
                                    } else {
                                        z4 = z41;
                                    }
                                    kVar3 = kVar5;
                                    c0105b = null;
                                    i15 = i20;
                                } else {
                                    kVar5 = kVar4;
                                    i19 = i18;
                                }
                                z41 = false;
                                i20 = i19;
                                if ((j13 & 1744830464) != 0) {
                                    if (t1VarW6 != null) {
                                        observableField3 = t1VarW6.O;
                                    } else {
                                        observableField3 = null;
                                    }
                                    z4 = z41;
                                    R(27, observableField3);
                                    if (observableField3 != null) {
                                        c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                        kVar3 = kVar5;
                                        i15 = i20;
                                    }
                                } else {
                                    z4 = z41;
                                }
                                kVar3 = kVar5;
                                c0105b = null;
                                i15 = i20;
                            } else {
                                z10 = z40;
                                kVar4 = null;
                            }
                            if ((j13 & 1644167168) != 0) {
                                kVar5 = kVar4;
                                if (t1VarW6 != null) {
                                    observableBoolean15 = t1VarW6.F;
                                } else {
                                    observableBoolean15 = null;
                                }
                                i21 = i18;
                                R(25, observableBoolean15);
                                i19 = i21;
                                if (observableBoolean15 != null) {
                                    z41 = observableBoolean15.b;
                                    i20 = i21;
                                }
                                if ((j13 & 1744830464) != 0) {
                                    if (t1VarW6 != null) {
                                        observableField3 = t1VarW6.O;
                                    } else {
                                        observableField3 = null;
                                    }
                                    z4 = z41;
                                    R(27, observableField3);
                                    if (observableField3 != null) {
                                        c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                        kVar3 = kVar5;
                                        i15 = i20;
                                    }
                                } else {
                                    z4 = z41;
                                }
                                kVar3 = kVar5;
                                c0105b = null;
                                i15 = i20;
                            } else {
                                kVar5 = kVar4;
                                i19 = i18;
                            }
                            z41 = false;
                            i20 = i19;
                            if ((j13 & 1744830464) != 0) {
                                if (t1VarW6 != null) {
                                    observableField3 = t1VarW6.O;
                                } else {
                                    observableField3 = null;
                                }
                                z4 = z41;
                                R(27, observableField3);
                                if (observableField3 != null) {
                                    c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                    kVar3 = kVar5;
                                    i15 = i20;
                                }
                            } else {
                                z4 = z41;
                            }
                            kVar3 = kVar5;
                            c0105b = null;
                            i15 = i20;
                        } else {
                            i2 = iIntValue2;
                            eVar3 = eVar4;
                        }
                        if ((j13 & 1610629120) != 0) {
                            if (t1VarW6 != null) {
                                observableBoolean16 = t1VarW6.C;
                            } else {
                                observableBoolean16 = null;
                            }
                            z = z39;
                            R(14, observableBoolean16);
                            if (observableBoolean16 != null) {
                            }
                            if ((j13 & 1610743808) != 0) {
                                if (t1VarW6 != null) {
                                    observableField4 = t1VarW6.z;
                                } else {
                                    observableField4 = null;
                                }
                                z10 = z40;
                                R(17, observableField4);
                                if (observableField4 != null) {
                                    kVar4 = (in.swiggy.android.clusterwidget.k) observableField4.e();
                                } else {
                                    kVar4 = null;
                                }
                                if (kVar4 != null) {
                                }
                                if ((j13 & 1644167168) != 0) {
                                    kVar5 = kVar4;
                                    if (t1VarW6 != null) {
                                        observableBoolean15 = t1VarW6.F;
                                    } else {
                                        observableBoolean15 = null;
                                    }
                                    i21 = i18;
                                    R(25, observableBoolean15);
                                    i19 = i21;
                                    if (observableBoolean15 != null) {
                                        z41 = observableBoolean15.b;
                                        i20 = i21;
                                    }
                                    if ((j13 & 1744830464) != 0) {
                                        if (t1VarW6 != null) {
                                            observableField3 = t1VarW6.O;
                                        } else {
                                            observableField3 = null;
                                        }
                                        z4 = z41;
                                        R(27, observableField3);
                                        if (observableField3 != null) {
                                            c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                            kVar3 = kVar5;
                                            i15 = i20;
                                        }
                                    } else {
                                        z4 = z41;
                                    }
                                    kVar3 = kVar5;
                                    c0105b = null;
                                    i15 = i20;
                                } else {
                                    kVar5 = kVar4;
                                    i19 = i18;
                                }
                                z41 = false;
                                i20 = i19;
                                if ((j13 & 1744830464) != 0) {
                                    if (t1VarW6 != null) {
                                        observableField3 = t1VarW6.O;
                                    } else {
                                        observableField3 = null;
                                    }
                                    z4 = z41;
                                    R(27, observableField3);
                                    if (observableField3 != null) {
                                        c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                        kVar3 = kVar5;
                                        i15 = i20;
                                    }
                                } else {
                                    z4 = z41;
                                }
                                kVar3 = kVar5;
                                c0105b = null;
                                i15 = i20;
                            } else {
                                z10 = z40;
                                kVar4 = null;
                            }
                            if ((j13 & 1644167168) != 0) {
                                kVar5 = kVar4;
                                if (t1VarW6 != null) {
                                    observableBoolean15 = t1VarW6.F;
                                } else {
                                    observableBoolean15 = null;
                                }
                                i21 = i18;
                                R(25, observableBoolean15);
                                i19 = i21;
                                if (observableBoolean15 != null) {
                                    z41 = observableBoolean15.b;
                                    i20 = i21;
                                }
                                if ((j13 & 1744830464) != 0) {
                                    if (t1VarW6 != null) {
                                        observableField3 = t1VarW6.O;
                                    } else {
                                        observableField3 = null;
                                    }
                                    z4 = z41;
                                    R(27, observableField3);
                                    if (observableField3 != null) {
                                        c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                        kVar3 = kVar5;
                                        i15 = i20;
                                    }
                                } else {
                                    z4 = z41;
                                }
                                kVar3 = kVar5;
                                c0105b = null;
                                i15 = i20;
                            } else {
                                kVar5 = kVar4;
                                i19 = i18;
                            }
                            z41 = false;
                            i20 = i19;
                            if ((j13 & 1744830464) != 0) {
                                if (t1VarW6 != null) {
                                    observableField3 = t1VarW6.O;
                                } else {
                                    observableField3 = null;
                                }
                                z4 = z41;
                                R(27, observableField3);
                                if (observableField3 != null) {
                                    c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                    kVar3 = kVar5;
                                    i15 = i20;
                                }
                            } else {
                                z4 = z41;
                            }
                            kVar3 = kVar5;
                            c0105b = null;
                            i15 = i20;
                        } else {
                            z = z39;
                        }
                        if ((j13 & 1610743808) != 0) {
                            if (t1VarW6 != null) {
                                observableField4 = t1VarW6.z;
                            } else {
                                observableField4 = null;
                            }
                            z10 = z40;
                            R(17, observableField4);
                            if (observableField4 != null) {
                                kVar4 = (in.swiggy.android.clusterwidget.k) observableField4.e();
                            } else {
                                kVar4 = null;
                            }
                            if (kVar4 != null) {
                            }
                            if ((j13 & 1644167168) != 0) {
                                kVar5 = kVar4;
                                if (t1VarW6 != null) {
                                    observableBoolean15 = t1VarW6.F;
                                } else {
                                    observableBoolean15 = null;
                                }
                                i21 = i18;
                                R(25, observableBoolean15);
                                i19 = i21;
                                if (observableBoolean15 != null) {
                                    z41 = observableBoolean15.b;
                                    i20 = i21;
                                }
                                if ((j13 & 1744830464) != 0) {
                                    if (t1VarW6 != null) {
                                        observableField3 = t1VarW6.O;
                                    } else {
                                        observableField3 = null;
                                    }
                                    z4 = z41;
                                    R(27, observableField3);
                                    if (observableField3 != null) {
                                        c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                        kVar3 = kVar5;
                                        i15 = i20;
                                    }
                                } else {
                                    z4 = z41;
                                }
                                kVar3 = kVar5;
                                c0105b = null;
                                i15 = i20;
                            } else {
                                kVar5 = kVar4;
                                i19 = i18;
                            }
                            z41 = false;
                            i20 = i19;
                            if ((j13 & 1744830464) != 0) {
                                if (t1VarW6 != null) {
                                    observableField3 = t1VarW6.O;
                                } else {
                                    observableField3 = null;
                                }
                                z4 = z41;
                                R(27, observableField3);
                                if (observableField3 != null) {
                                    c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                    kVar3 = kVar5;
                                    i15 = i20;
                                }
                            } else {
                                z4 = z41;
                            }
                            kVar3 = kVar5;
                            c0105b = null;
                            i15 = i20;
                        } else {
                            z10 = z40;
                            kVar4 = null;
                        }
                        if ((j13 & 1644167168) != 0) {
                            kVar5 = kVar4;
                            if (t1VarW6 != null) {
                                observableBoolean15 = t1VarW6.F;
                            } else {
                                observableBoolean15 = null;
                            }
                            i21 = i18;
                            R(25, observableBoolean15);
                            i19 = i21;
                            if (observableBoolean15 != null) {
                                z41 = observableBoolean15.b;
                                i20 = i21;
                            }
                            if ((j13 & 1744830464) != 0) {
                                if (t1VarW6 != null) {
                                    observableField3 = t1VarW6.O;
                                } else {
                                    observableField3 = null;
                                }
                                z4 = z41;
                                R(27, observableField3);
                                if (observableField3 != null) {
                                    c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                    kVar3 = kVar5;
                                    i15 = i20;
                                }
                            } else {
                                z4 = z41;
                            }
                            kVar3 = kVar5;
                            c0105b = null;
                            i15 = i20;
                        } else {
                            kVar5 = kVar4;
                            i19 = i18;
                        }
                        z41 = false;
                        i20 = i19;
                        if ((j13 & 1744830464) != 0) {
                            if (t1VarW6 != null) {
                                observableField3 = t1VarW6.O;
                            } else {
                                observableField3 = null;
                            }
                            z4 = z41;
                            R(27, observableField3);
                            if (observableField3 != null) {
                                c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                kVar3 = kVar5;
                                i15 = i20;
                            }
                        } else {
                            z4 = z41;
                        }
                        kVar3 = kVar5;
                        c0105b = null;
                        i15 = i20;
                    } else {
                        j13 = j2;
                    }
                    if (j22 != 0) {
                        iIntValue2 = 0;
                        eVar4 = null;
                    } else {
                        iIntValue2 = 0;
                        eVar4 = null;
                    }
                    if ((j13 & 1610612744) != 0) {
                        i2 = iIntValue2;
                        if (t1VarW6 != null) {
                            observableBoolean17 = t1VarW6.E;
                        } else {
                            observableBoolean17 = null;
                        }
                        eVar3 = eVar4;
                        R(3, observableBoolean17);
                        if (observableBoolean17 != null) {
                        }
                        if ((j13 & 1610629120) != 0) {
                            if (t1VarW6 != null) {
                                observableBoolean16 = t1VarW6.C;
                            } else {
                                observableBoolean16 = null;
                            }
                            z = z39;
                            R(14, observableBoolean16);
                            if (observableBoolean16 != null) {
                            }
                            if ((j13 & 1610743808) != 0) {
                                if (t1VarW6 != null) {
                                    observableField4 = t1VarW6.z;
                                } else {
                                    observableField4 = null;
                                }
                                z10 = z40;
                                R(17, observableField4);
                                if (observableField4 != null) {
                                    kVar4 = (in.swiggy.android.clusterwidget.k) observableField4.e();
                                } else {
                                    kVar4 = null;
                                }
                                if (kVar4 != null) {
                                }
                                if ((j13 & 1644167168) != 0) {
                                    kVar5 = kVar4;
                                    if (t1VarW6 != null) {
                                        observableBoolean15 = t1VarW6.F;
                                    } else {
                                        observableBoolean15 = null;
                                    }
                                    i21 = i18;
                                    R(25, observableBoolean15);
                                    i19 = i21;
                                    if (observableBoolean15 != null) {
                                        z41 = observableBoolean15.b;
                                        i20 = i21;
                                    }
                                    if ((j13 & 1744830464) != 0) {
                                        if (t1VarW6 != null) {
                                            observableField3 = t1VarW6.O;
                                        } else {
                                            observableField3 = null;
                                        }
                                        z4 = z41;
                                        R(27, observableField3);
                                        if (observableField3 != null) {
                                            c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                            kVar3 = kVar5;
                                            i15 = i20;
                                        }
                                    } else {
                                        z4 = z41;
                                    }
                                    kVar3 = kVar5;
                                    c0105b = null;
                                    i15 = i20;
                                } else {
                                    kVar5 = kVar4;
                                    i19 = i18;
                                }
                                z41 = false;
                                i20 = i19;
                                if ((j13 & 1744830464) != 0) {
                                    if (t1VarW6 != null) {
                                        observableField3 = t1VarW6.O;
                                    } else {
                                        observableField3 = null;
                                    }
                                    z4 = z41;
                                    R(27, observableField3);
                                    if (observableField3 != null) {
                                        c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                        kVar3 = kVar5;
                                        i15 = i20;
                                    }
                                } else {
                                    z4 = z41;
                                }
                                kVar3 = kVar5;
                                c0105b = null;
                                i15 = i20;
                            } else {
                                z10 = z40;
                                kVar4 = null;
                            }
                            if ((j13 & 1644167168) != 0) {
                                kVar5 = kVar4;
                                if (t1VarW6 != null) {
                                    observableBoolean15 = t1VarW6.F;
                                } else {
                                    observableBoolean15 = null;
                                }
                                i21 = i18;
                                R(25, observableBoolean15);
                                i19 = i21;
                                if (observableBoolean15 != null) {
                                    z41 = observableBoolean15.b;
                                    i20 = i21;
                                }
                                if ((j13 & 1744830464) != 0) {
                                    if (t1VarW6 != null) {
                                        observableField3 = t1VarW6.O;
                                    } else {
                                        observableField3 = null;
                                    }
                                    z4 = z41;
                                    R(27, observableField3);
                                    if (observableField3 != null) {
                                        c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                        kVar3 = kVar5;
                                        i15 = i20;
                                    }
                                } else {
                                    z4 = z41;
                                }
                                kVar3 = kVar5;
                                c0105b = null;
                                i15 = i20;
                            } else {
                                kVar5 = kVar4;
                                i19 = i18;
                            }
                            z41 = false;
                            i20 = i19;
                            if ((j13 & 1744830464) != 0) {
                                if (t1VarW6 != null) {
                                    observableField3 = t1VarW6.O;
                                } else {
                                    observableField3 = null;
                                }
                                z4 = z41;
                                R(27, observableField3);
                                if (observableField3 != null) {
                                    c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                    kVar3 = kVar5;
                                    i15 = i20;
                                }
                            } else {
                                z4 = z41;
                            }
                            kVar3 = kVar5;
                            c0105b = null;
                            i15 = i20;
                        } else {
                            z = z39;
                        }
                        if ((j13 & 1610743808) != 0) {
                            if (t1VarW6 != null) {
                                observableField4 = t1VarW6.z;
                            } else {
                                observableField4 = null;
                            }
                            z10 = z40;
                            R(17, observableField4);
                            if (observableField4 != null) {
                                kVar4 = (in.swiggy.android.clusterwidget.k) observableField4.e();
                            } else {
                                kVar4 = null;
                            }
                            if (kVar4 != null) {
                            }
                            if ((j13 & 1644167168) != 0) {
                                kVar5 = kVar4;
                                if (t1VarW6 != null) {
                                    observableBoolean15 = t1VarW6.F;
                                } else {
                                    observableBoolean15 = null;
                                }
                                i21 = i18;
                                R(25, observableBoolean15);
                                i19 = i21;
                                if (observableBoolean15 != null) {
                                    z41 = observableBoolean15.b;
                                    i20 = i21;
                                }
                                if ((j13 & 1744830464) != 0) {
                                    if (t1VarW6 != null) {
                                        observableField3 = t1VarW6.O;
                                    } else {
                                        observableField3 = null;
                                    }
                                    z4 = z41;
                                    R(27, observableField3);
                                    if (observableField3 != null) {
                                        c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                        kVar3 = kVar5;
                                        i15 = i20;
                                    }
                                } else {
                                    z4 = z41;
                                }
                                kVar3 = kVar5;
                                c0105b = null;
                                i15 = i20;
                            } else {
                                kVar5 = kVar4;
                                i19 = i18;
                            }
                            z41 = false;
                            i20 = i19;
                            if ((j13 & 1744830464) != 0) {
                                if (t1VarW6 != null) {
                                    observableField3 = t1VarW6.O;
                                } else {
                                    observableField3 = null;
                                }
                                z4 = z41;
                                R(27, observableField3);
                                if (observableField3 != null) {
                                    c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                    kVar3 = kVar5;
                                    i15 = i20;
                                }
                            } else {
                                z4 = z41;
                            }
                            kVar3 = kVar5;
                            c0105b = null;
                            i15 = i20;
                        } else {
                            z10 = z40;
                            kVar4 = null;
                        }
                        if ((j13 & 1644167168) != 0) {
                            kVar5 = kVar4;
                            if (t1VarW6 != null) {
                                observableBoolean15 = t1VarW6.F;
                            } else {
                                observableBoolean15 = null;
                            }
                            i21 = i18;
                            R(25, observableBoolean15);
                            i19 = i21;
                            if (observableBoolean15 != null) {
                                z41 = observableBoolean15.b;
                                i20 = i21;
                            }
                            if ((j13 & 1744830464) != 0) {
                                if (t1VarW6 != null) {
                                    observableField3 = t1VarW6.O;
                                } else {
                                    observableField3 = null;
                                }
                                z4 = z41;
                                R(27, observableField3);
                                if (observableField3 != null) {
                                    c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                    kVar3 = kVar5;
                                    i15 = i20;
                                }
                            } else {
                                z4 = z41;
                            }
                            kVar3 = kVar5;
                            c0105b = null;
                            i15 = i20;
                        } else {
                            kVar5 = kVar4;
                            i19 = i18;
                        }
                        z41 = false;
                        i20 = i19;
                        if ((j13 & 1744830464) != 0) {
                            if (t1VarW6 != null) {
                                observableField3 = t1VarW6.O;
                            } else {
                                observableField3 = null;
                            }
                            z4 = z41;
                            R(27, observableField3);
                            if (observableField3 != null) {
                                c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                kVar3 = kVar5;
                                i15 = i20;
                            }
                        } else {
                            z4 = z41;
                        }
                        kVar3 = kVar5;
                        c0105b = null;
                        i15 = i20;
                    } else {
                        i2 = iIntValue2;
                        eVar3 = eVar4;
                    }
                    if ((j13 & 1610629120) != 0) {
                        if (t1VarW6 != null) {
                            observableBoolean16 = t1VarW6.C;
                        } else {
                            observableBoolean16 = null;
                        }
                        z = z39;
                        R(14, observableBoolean16);
                        if (observableBoolean16 != null) {
                        }
                        if ((j13 & 1610743808) != 0) {
                            if (t1VarW6 != null) {
                                observableField4 = t1VarW6.z;
                            } else {
                                observableField4 = null;
                            }
                            z10 = z40;
                            R(17, observableField4);
                            if (observableField4 != null) {
                                kVar4 = (in.swiggy.android.clusterwidget.k) observableField4.e();
                            } else {
                                kVar4 = null;
                            }
                            if (kVar4 != null) {
                            }
                            if ((j13 & 1644167168) != 0) {
                                kVar5 = kVar4;
                                if (t1VarW6 != null) {
                                    observableBoolean15 = t1VarW6.F;
                                } else {
                                    observableBoolean15 = null;
                                }
                                i21 = i18;
                                R(25, observableBoolean15);
                                i19 = i21;
                                if (observableBoolean15 != null) {
                                    z41 = observableBoolean15.b;
                                    i20 = i21;
                                }
                                if ((j13 & 1744830464) != 0) {
                                    if (t1VarW6 != null) {
                                        observableField3 = t1VarW6.O;
                                    } else {
                                        observableField3 = null;
                                    }
                                    z4 = z41;
                                    R(27, observableField3);
                                    if (observableField3 != null) {
                                        c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                        kVar3 = kVar5;
                                        i15 = i20;
                                    }
                                } else {
                                    z4 = z41;
                                }
                                kVar3 = kVar5;
                                c0105b = null;
                                i15 = i20;
                            } else {
                                kVar5 = kVar4;
                                i19 = i18;
                            }
                            z41 = false;
                            i20 = i19;
                            if ((j13 & 1744830464) != 0) {
                                if (t1VarW6 != null) {
                                    observableField3 = t1VarW6.O;
                                } else {
                                    observableField3 = null;
                                }
                                z4 = z41;
                                R(27, observableField3);
                                if (observableField3 != null) {
                                    c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                    kVar3 = kVar5;
                                    i15 = i20;
                                }
                            } else {
                                z4 = z41;
                            }
                            kVar3 = kVar5;
                            c0105b = null;
                            i15 = i20;
                        } else {
                            z10 = z40;
                            kVar4 = null;
                        }
                        if ((j13 & 1644167168) != 0) {
                            kVar5 = kVar4;
                            if (t1VarW6 != null) {
                                observableBoolean15 = t1VarW6.F;
                            } else {
                                observableBoolean15 = null;
                            }
                            i21 = i18;
                            R(25, observableBoolean15);
                            i19 = i21;
                            if (observableBoolean15 != null) {
                                z41 = observableBoolean15.b;
                                i20 = i21;
                            }
                            if ((j13 & 1744830464) != 0) {
                                if (t1VarW6 != null) {
                                    observableField3 = t1VarW6.O;
                                } else {
                                    observableField3 = null;
                                }
                                z4 = z41;
                                R(27, observableField3);
                                if (observableField3 != null) {
                                    c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                    kVar3 = kVar5;
                                    i15 = i20;
                                }
                            } else {
                                z4 = z41;
                            }
                            kVar3 = kVar5;
                            c0105b = null;
                            i15 = i20;
                        } else {
                            kVar5 = kVar4;
                            i19 = i18;
                        }
                        z41 = false;
                        i20 = i19;
                        if ((j13 & 1744830464) != 0) {
                            if (t1VarW6 != null) {
                                observableField3 = t1VarW6.O;
                            } else {
                                observableField3 = null;
                            }
                            z4 = z41;
                            R(27, observableField3);
                            if (observableField3 != null) {
                                c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                kVar3 = kVar5;
                                i15 = i20;
                            }
                        } else {
                            z4 = z41;
                        }
                        kVar3 = kVar5;
                        c0105b = null;
                        i15 = i20;
                    } else {
                        z = z39;
                    }
                    if ((j13 & 1610743808) != 0) {
                        if (t1VarW6 != null) {
                            observableField4 = t1VarW6.z;
                        } else {
                            observableField4 = null;
                        }
                        z10 = z40;
                        R(17, observableField4);
                        if (observableField4 != null) {
                            kVar4 = (in.swiggy.android.clusterwidget.k) observableField4.e();
                        } else {
                            kVar4 = null;
                        }
                        if (kVar4 != null) {
                        }
                        if ((j13 & 1644167168) != 0) {
                            kVar5 = kVar4;
                            if (t1VarW6 != null) {
                                observableBoolean15 = t1VarW6.F;
                            } else {
                                observableBoolean15 = null;
                            }
                            i21 = i18;
                            R(25, observableBoolean15);
                            i19 = i21;
                            if (observableBoolean15 != null) {
                                z41 = observableBoolean15.b;
                                i20 = i21;
                            }
                            if ((j13 & 1744830464) != 0) {
                                if (t1VarW6 != null) {
                                    observableField3 = t1VarW6.O;
                                } else {
                                    observableField3 = null;
                                }
                                z4 = z41;
                                R(27, observableField3);
                                if (observableField3 != null) {
                                    c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                    kVar3 = kVar5;
                                    i15 = i20;
                                }
                            } else {
                                z4 = z41;
                            }
                            kVar3 = kVar5;
                            c0105b = null;
                            i15 = i20;
                        } else {
                            kVar5 = kVar4;
                            i19 = i18;
                        }
                        z41 = false;
                        i20 = i19;
                        if ((j13 & 1744830464) != 0) {
                            if (t1VarW6 != null) {
                                observableField3 = t1VarW6.O;
                            } else {
                                observableField3 = null;
                            }
                            z4 = z41;
                            R(27, observableField3);
                            if (observableField3 != null) {
                                c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                kVar3 = kVar5;
                                i15 = i20;
                            }
                        } else {
                            z4 = z41;
                        }
                        kVar3 = kVar5;
                        c0105b = null;
                        i15 = i20;
                    } else {
                        z10 = z40;
                        kVar4 = null;
                    }
                    if ((j13 & 1644167168) != 0) {
                        kVar5 = kVar4;
                        if (t1VarW6 != null) {
                            observableBoolean15 = t1VarW6.F;
                        } else {
                            observableBoolean15 = null;
                        }
                        i21 = i18;
                        R(25, observableBoolean15);
                        i19 = i21;
                        if (observableBoolean15 != null) {
                            z41 = observableBoolean15.b;
                            i20 = i21;
                        }
                        if ((j13 & 1744830464) != 0) {
                            if (t1VarW6 != null) {
                                observableField3 = t1VarW6.O;
                            } else {
                                observableField3 = null;
                            }
                            z4 = z41;
                            R(27, observableField3);
                            if (observableField3 != null) {
                                c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                                kVar3 = kVar5;
                                i15 = i20;
                            }
                        } else {
                            z4 = z41;
                        }
                        kVar3 = kVar5;
                        c0105b = null;
                        i15 = i20;
                    } else {
                        kVar5 = kVar4;
                        i19 = i18;
                    }
                    z41 = false;
                    i20 = i19;
                    if ((j13 & 1744830464) != 0) {
                        if (t1VarW6 != null) {
                            observableField3 = t1VarW6.O;
                        } else {
                            observableField3 = null;
                        }
                        z4 = z41;
                        R(27, observableField3);
                        if (observableField3 != null) {
                            c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField3.e();
                            kVar3 = kVar5;
                            i15 = i20;
                        }
                    } else {
                        z4 = z41;
                    }
                    kVar3 = kVar5;
                    c0105b = null;
                    i15 = i20;
                } else {
                    j13 = j2;
                    i22 = i22;
                    kVar3 = null;
                    c0105b = null;
                    t1VarW6 = null;
                    z36 = false;
                    i2 = 0;
                    eVar3 = null;
                    z = false;
                    z10 = false;
                    i15 = 0;
                    z4 = false;
                }
                j14 = j13 & 1677721856;
                kVar = kVar3;
                if (j14 != 0) {
                    if (o0VarT5 != null) {
                        observableBoolean14 = o0VarT5.W2;
                    } else {
                        observableBoolean14 = null;
                    }
                    R(8, observableBoolean14);
                    if (observableBoolean14 != null) {
                        z38 = observableBoolean14.b;
                    } else {
                        z38 = false;
                    }
                    if (j14 != 0) {
                        if (z38) {
                            j13 |= 21474836480L;
                        } else {
                            j13 |= 10737418240L;
                        }
                    }
                    long j24 = j13;
                    observableBoolean10 = observableBoolean14;
                    z6 = z38;
                    j15 = j24;
                } else {
                    j15 = j13;
                    observableBoolean10 = null;
                    z6 = false;
                }
                j16 = j15 & 1610614784;
                j17 = j15;
                if (j16 != 0) {
                    if (o0VarT5 != null) {
                        observableField2 = o0VarT5.s4;
                    } else {
                        observableField2 = null;
                    }
                    R(11, observableField2);
                    if (observableField2 != null) {
                        num2 = (Integer) observableField2.e();
                    } else {
                        num2 = null;
                    }
                    if (androidx.databinding.z.F(num2) == 0) {
                        i16 = i22;
                    } else {
                        i16 = 0;
                    }
                    if (j16 != 0) {
                        if (i16 != 0) {
                            j20 = 70368744177664L;
                        } else {
                            j20 = 35184372088832L;
                        }
                        j17 |= j20;
                    }
                    view3 = this.f10142e;
                    if (i16 != 0) {
                        resources = view3.getResources();
                        i17 = in.swiggy.android.commonsui.ui.g.dimen_56dp;
                    } else {
                        resources = view3.getResources();
                        i17 = in.swiggy.android.commonapp.f.dimen_0dp;
                    }
                    dimension = resources.getDimension(i17);
                    j15 = j17;
                } else {
                    dimension = 0.0f;
                }
                if ((j15 & 1611137024) != 0) {
                    j18 = j15;
                    if (o0VarT5 != null) {
                        observableBoolean13 = o0VarT5.l3;
                    } else {
                        observableBoolean13 = null;
                    }
                    R(19, observableBoolean13);
                    if (observableBoolean13 != null) {
                    }
                    if ((j18 & 1611661312) != 0) {
                        if (o0VarT5 != null) {
                            fVarM4 = o0VarT5.m4();
                        } else {
                            fVarM4 = null;
                        }
                        R(20, fVarM4);
                    } else {
                        fVarM4 = null;
                    }
                    if ((j18 & 1614807040) != 0) {
                        if (o0VarT5 != null) {
                            observableBoolean12 = o0VarT5.g3;
                        } else {
                            observableBoolean12 = null;
                        }
                        fVar = fVarM4;
                        R(22, observableBoolean12);
                        if (observableBoolean12 != null) {
                        }
                        j19 = j18 & 1879048224;
                        z9 = z42;
                        if (j19 != 0) {
                            if (o0VarT5 != null) {
                                observableBoolean11 = o0VarT5.i3;
                            } else {
                                observableBoolean11 = null;
                            }
                            R(28, observableBoolean11);
                            if (observableBoolean11 != null) {
                                z37 = observableBoolean11.b;
                            } else {
                                z37 = false;
                            }
                            if (j19 != 0) {
                                if (z37) {
                                    j18 |= 281474976710656L;
                                } else {
                                    j18 |= j4;
                                }
                            }
                            in.swiggy.android.discovery.usecases.o0 o0Var7 = o0VarT5;
                            observableBoolean = observableBoolean11;
                            ObservableBoolean observableBoolean25 = observableBoolean10;
                            z7 = z37;
                            j2 = j18;
                            f3 = dimension;
                            z2 = z36;
                            observableBoolean2 = observableBoolean25;
                            p0Var = p0Var3;
                            t1VarW4 = t1VarW6;
                            o0VarT4 = o0Var7;
                            i14 = i15;
                        } else {
                            j2 = j18;
                            f3 = dimension;
                            z2 = z36;
                            observableBoolean2 = observableBoolean10;
                            z7 = false;
                            p0Var = p0Var3;
                            t1VarW4 = t1VarW6;
                            o0VarT4 = o0VarT5;
                            observableBoolean = null;
                            i14 = i15;
                        }
                    } else {
                        fVar = fVarM4;
                    }
                    j19 = j18 & 1879048224;
                    z9 = z42;
                    if (j19 != 0) {
                        if (o0VarT5 != null) {
                            observableBoolean11 = o0VarT5.i3;
                        } else {
                            observableBoolean11 = null;
                        }
                        R(28, observableBoolean11);
                        if (observableBoolean11 != null) {
                            z37 = observableBoolean11.b;
                        } else {
                            z37 = false;
                        }
                        if (j19 != 0) {
                            if (z37) {
                                j18 |= 281474976710656L;
                            } else {
                                j18 |= j4;
                            }
                        }
                        in.swiggy.android.discovery.usecases.o0 o0Var8 = o0VarT5;
                        observableBoolean = observableBoolean11;
                        ObservableBoolean observableBoolean26 = observableBoolean10;
                        z7 = z37;
                        j2 = j18;
                        f3 = dimension;
                        z2 = z36;
                        observableBoolean2 = observableBoolean26;
                        p0Var = p0Var3;
                        t1VarW4 = t1VarW6;
                        o0VarT4 = o0Var8;
                        i14 = i15;
                    } else {
                        j2 = j18;
                        f3 = dimension;
                        z2 = z36;
                        observableBoolean2 = observableBoolean10;
                        z7 = false;
                        p0Var = p0Var3;
                        t1VarW4 = t1VarW6;
                        o0VarT4 = o0VarT5;
                        observableBoolean = null;
                        i14 = i15;
                    }
                } else {
                    j18 = j15;
                }
                if ((j18 & 1611661312) != 0) {
                    if (o0VarT5 != null) {
                        fVarM4 = o0VarT5.m4();
                    } else {
                        fVarM4 = null;
                    }
                    R(20, fVarM4);
                } else {
                    fVarM4 = null;
                }
                if ((j18 & 1614807040) != 0) {
                    if (o0VarT5 != null) {
                        observableBoolean12 = o0VarT5.g3;
                    } else {
                        observableBoolean12 = null;
                    }
                    fVar = fVarM4;
                    R(22, observableBoolean12);
                    if (observableBoolean12 != null) {
                    }
                    j19 = j18 & 1879048224;
                    z9 = z42;
                    if (j19 != 0) {
                        if (o0VarT5 != null) {
                            observableBoolean11 = o0VarT5.i3;
                        } else {
                            observableBoolean11 = null;
                        }
                        R(28, observableBoolean11);
                        if (observableBoolean11 != null) {
                            z37 = observableBoolean11.b;
                        } else {
                            z37 = false;
                        }
                        if (j19 != 0) {
                            if (z37) {
                                j18 |= 281474976710656L;
                            } else {
                                j18 |= j4;
                            }
                        }
                        in.swiggy.android.discovery.usecases.o0 o0Var9 = o0VarT5;
                        observableBoolean = observableBoolean11;
                        ObservableBoolean observableBoolean27 = observableBoolean10;
                        z7 = z37;
                        j2 = j18;
                        f3 = dimension;
                        z2 = z36;
                        observableBoolean2 = observableBoolean27;
                        p0Var = p0Var3;
                        t1VarW4 = t1VarW6;
                        o0VarT4 = o0Var9;
                        i14 = i15;
                    } else {
                        j2 = j18;
                        f3 = dimension;
                        z2 = z36;
                        observableBoolean2 = observableBoolean10;
                        z7 = false;
                        p0Var = p0Var3;
                        t1VarW4 = t1VarW6;
                        o0VarT4 = o0VarT5;
                        observableBoolean = null;
                        i14 = i15;
                    }
                } else {
                    fVar = fVarM4;
                }
                j19 = j18 & 1879048224;
                z9 = z42;
                if (j19 != 0) {
                    if (o0VarT5 != null) {
                        observableBoolean11 = o0VarT5.i3;
                    } else {
                        observableBoolean11 = null;
                    }
                    R(28, observableBoolean11);
                    if (observableBoolean11 != null) {
                        z37 = observableBoolean11.b;
                    } else {
                        z37 = false;
                    }
                    if (j19 != 0) {
                        if (z37) {
                            j18 |= 281474976710656L;
                        } else {
                            j18 |= j4;
                        }
                    }
                    in.swiggy.android.discovery.usecases.o0 o0Var10 = o0VarT5;
                    observableBoolean = observableBoolean11;
                    ObservableBoolean observableBoolean28 = observableBoolean10;
                    z7 = z37;
                    j2 = j18;
                    f3 = dimension;
                    z2 = z36;
                    observableBoolean2 = observableBoolean28;
                    p0Var = p0Var3;
                    t1VarW4 = t1VarW6;
                    o0VarT4 = o0Var10;
                    i14 = i15;
                } else {
                    j2 = j18;
                    f3 = dimension;
                    z2 = z36;
                    observableBoolean2 = observableBoolean10;
                    z7 = false;
                    p0Var = p0Var3;
                    t1VarW4 = t1VarW6;
                    o0VarT4 = o0VarT5;
                    observableBoolean = null;
                    i14 = i15;
                }
            } else {
                i22 = i22;
                f3 = 0.0f;
                observableBoolean = null;
                o0VarT4 = null;
                t1VarW4 = null;
                p0Var = null;
                dVarC = null;
                z7 = false;
                z6 = false;
                i2 = 0;
                z2 = false;
                z = false;
                z10 = false;
                observableBoolean2 = null;
                i14 = 0;
                z4 = false;
                kVar = null;
                c0105b = null;
                z8 = false;
                fVar = null;
                z9 = false;
            }
            if ((j2 & j3) != 0) {
                if (kVar6 != null) {
                    long j25 = j2;
                    cVarF4 = kVar6.f4();
                    j11 = j25;
                } else {
                    j11 = j2;
                    cVarF4 = null;
                }
                if (cVarF4 != null) {
                    ObservableBoolean observableBoolean29 = cVarF4.n;
                    observableField = cVarF4.f41651i;
                    observableBoolean9 = observableBoolean29;
                } else {
                    observableField = null;
                    observableBoolean9 = null;
                }
                R(23, observableBoolean9);
                R(24, observableField);
                z3 = observableBoolean9 != null ? observableBoolean9.b : false;
                fD = androidx.databinding.z.D(observableField != null ? (Float) observableField.e() : null);
                cVar3 = cVarF4;
            } else {
                j11 = j2;
                fD = 0.0f;
                cVar3 = null;
                z3 = false;
            }
            if ((j11 & 1610613248) != 0) {
                cVar4 = cVar3;
                ObservableInt observableInt2 = kVar6 != null ? kVar6.S2 : null;
                f2 = fD;
                R(9, observableInt2);
                int i23 = observableInt2 != null ? observableInt2.b : 0;
                j12 = j11 & 1610649632;
                i5 = i23;
                if (j12 != 0) {
                    if (kVar6 != null) {
                        observableBoolean8 = kVar6.W3;
                    } else {
                        observableBoolean8 = null;
                    }
                    R(12, observableBoolean8);
                    if (observableBoolean8 != null) {
                        z35 = observableBoolean8.b;
                    } else {
                        z35 = false;
                    }
                    if (j12 != 0) {
                        if (z35) {
                            j11 |= 4398046511104L;
                        } else {
                            j11 |= 2199023255552L;
                        }
                    }
                    i4 = i13;
                    z5 = z35;
                    j5 = j11;
                } else {
                    i4 = i13;
                    j5 = j11;
                    z5 = false;
                }
                cVar = cVar4;
                r5 = i14;
            } else {
                cVar4 = cVar3;
                f2 = fD;
            }
            j12 = j11 & 1610649632;
            i5 = i23;
            if (j12 != 0) {
                if (kVar6 != null) {
                    observableBoolean8 = kVar6.W3;
                } else {
                    observableBoolean8 = null;
                }
                R(12, observableBoolean8);
                if (observableBoolean8 != null) {
                    z35 = observableBoolean8.b;
                } else {
                    z35 = false;
                }
                if (j12 != 0) {
                    if (z35) {
                        j11 |= 4398046511104L;
                    } else {
                        j11 |= 2199023255552L;
                    }
                }
                i4 = i13;
                z5 = z35;
                j5 = j11;
            } else {
                i4 = i13;
                j5 = j11;
                z5 = false;
            }
            cVar = cVar4;
            r5 = i14;
        } else {
            i22 = i22;
            j3 = 1635778560;
            j4 = 140737488355328L;
            j5 = j2;
            f2 = 0.0f;
            f3 = 0.0f;
            eVar = null;
            eVar2 = null;
            cVar = null;
            r5 = 0;
            z = false;
            i2 = 0;
            z2 = false;
            kVar = null;
            i1VarB5 = null;
            p0Var = null;
            i3 = 0;
            b2VarY4 = null;
            dVarC = null;
            o0VarT4 = null;
            t1VarW4 = null;
            yVarS4 = null;
            observableBoolean = null;
            z3 = false;
            iIntValue = 0;
            i4 = 0;
            z4 = false;
            z5 = false;
            z6 = false;
            z7 = false;
            observableBoolean2 = null;
            z8 = false;
            z9 = false;
            z10 = false;
            z11 = false;
            i5 = 0;
            c0105b = null;
            fVar = null;
        }
        if ((j5 & 17592186044416L) != 0) {
            in.swiggy.android.discovery.usecases.y yVarS5 = kVar6 != null ? kVar6.s4() : yVarS4;
            b2Var = b2VarY4;
            ObservableBoolean observableBoolean30 = yVarS5 != null ? yVarS5.y1 : null;
            yVarS4 = yVarS5;
            R(7, observableBoolean30);
            if (observableBoolean30 != null) {
                z12 = observableBoolean30.b;
                yVar = yVarS4;
            }
            z13 = z12;
            if ((j5 & 2199023255552L) != 0) {
                if (kVar6 != null) {
                    o0VarT4 = kVar6.t4();
                }
                if (o0VarT4 != null) {
                    t1VarW5 = o0VarT4.w4();
                } else {
                    t1VarW5 = t1VarW4;
                }
                yVar2 = yVar;
                if (t1VarW5 != null) {
                    observableBoolean3 = t1VarW5.B;
                } else {
                    observableBoolean3 = null;
                }
                t1VarW4 = t1VarW5;
                R(5, observableBoolean3);
                if (observableBoolean3 != null) {
                    z14 = observableBoolean3.b;
                } else {
                    z14 = false;
                }
            } else {
                yVar2 = yVar;
                z14 = false;
                observableBoolean3 = null;
            }
            j6 = j5 & 1610649632;
            if (j6 != 0) {
                if (z5) {
                    r86 = i22;
                } else {
                    r86 = z14;
                }
                if (j6 != 0) {
                    if (r86 != 0) {
                        j5 |= 274877906944L;
                    } else {
                        j5 |= 137438953472L;
                    }
                }
            } else {
                r86 = 0;
            }
            j7 = j5 & 1879048640;
            if (j7 != 0) {
                if (!z11) {
                    z13 = false;
                }
                if (j7 != 0) {
                    if (z13) {
                        j5 |= FileUtils.ONE_TB;
                    } else {
                        j5 |= 549755813888L;
                    }
                }
            } else {
                z13 = false;
            }
            if ((j5 & 1374389534720L) != 0) {
                if (kVar6 != null) {
                    o0VarT4 = kVar6.t4();
                }
                z15 = z14;
                o0Var2 = o0VarT4;
                if ((j5 & FileUtils.ONE_TB) != 0) {
                    if (o0Var2 != null) {
                        observableBoolean7 = o0Var2.W2;
                    } else {
                        observableBoolean7 = observableBoolean2;
                    }
                    R(8, observableBoolean7);
                    if (observableBoolean7 != null) {
                        z6 = observableBoolean7.b;
                    }
                    if ((j5 & 1677721856) != 0) {
                        if (z6) {
                            j5 |= 21474836480L;
                        } else {
                            j5 |= 10737418240L;
                        }
                    }
                    z33 = !z6;
                } else {
                    o0Var2 = o0Var2;
                    z33 = false;
                }
                if ((j5 & 274877906944L) != 0) {
                    if (o0Var2 != null) {
                        observableBooleanH4 = o0Var2.h4();
                    } else {
                        observableBooleanH4 = null;
                    }
                    z17 = z33;
                    R(15, observableBooleanH4);
                    if (observableBooleanH4 != null) {
                        z34 = observableBooleanH4.b;
                    } else {
                        z34 = false;
                    }
                    z16 = !z34;
                    o0VarT4 = o0Var2;
                } else {
                    z17 = z33;
                    o0VarT4 = o0Var2;
                    z16 = false;
                }
            } else {
                z15 = z14;
                observableBoolean3 = observableBoolean3;
                z16 = false;
                z17 = false;
            }
            if ((j5 & 1610649632) != 0 || r86 == 0) {
                z16 = false;
            }
            j8 = j5 & 1879048640;
            if (j8 != 0) {
                if (!z13) {
                    z17 = false;
                }
                if (j8 != 0) {
                    if (z17) {
                        j5 |= 68719476736L;
                    } else {
                        j5 |= 34359738368L;
                    }
                }
            } else {
                z17 = false;
            }
            if ((j5 & 90194313216L) != 0) {
                if (kVar6 != null) {
                    o0VarT4 = kVar6.t4();
                }
                o0Var = o0VarT4;
                if ((j5 & 21474836480L) != 0) {
                    z18 = z16;
                    if (o0Var != null) {
                        observableBoolean6 = o0Var.x4;
                    } else {
                        observableBoolean6 = null;
                    }
                    cVar2 = cVar;
                    R(26, observableBoolean6);
                    if (observableBoolean6 != null) {
                        z31 = observableBoolean6.b;
                    } else {
                        z31 = false;
                    }
                    z32 = (j5 & 4294967296L) != 0 ? !z31 : false;
                    if ((j5 & 68719476736L) != 0) {
                        z20 = z31;
                        if (o0Var != null) {
                            observableBoolean5 = o0Var.i3;
                        } else {
                            observableBoolean5 = observableBoolean;
                        }
                        z21 = z32;
                        R(28, observableBoolean5);
                        if (observableBoolean5 != null) {
                            z7 = observableBoolean5.b;
                        }
                        if ((j5 & 1879048224) != 0) {
                            if (z7) {
                                j5 |= 281474976710656L;
                            } else {
                                j5 |= j4;
                            }
                        }
                    } else {
                        z20 = z31;
                        z21 = z32;
                    }
                    z19 = z7;
                } else {
                    cVar2 = cVar;
                    z18 = z16;
                    z31 = false;
                }
                if ((j5 & 68719476736L) != 0) {
                    z20 = z31;
                    if (o0Var != null) {
                        observableBoolean5 = o0Var.i3;
                    } else {
                        observableBoolean5 = observableBoolean;
                    }
                    z21 = z32;
                    R(28, observableBoolean5);
                    if (observableBoolean5 != null) {
                        z7 = observableBoolean5.b;
                    }
                    if ((j5 & 1879048224) != 0) {
                        if (z7) {
                            j5 |= 281474976710656L;
                        } else {
                            j5 |= j4;
                        }
                    }
                } else {
                    z20 = z31;
                    z21 = z32;
                }
                z19 = z7;
            } else {
                cVar2 = cVar;
                z18 = z16;
                o0Var = o0VarT4;
                z19 = z7;
                z20 = false;
                z21 = false;
            }
            j9 = j5 & 1677721856;
            if (j9 != 0) {
                if (!z6) {
                    z21 = false;
                }
                if (!z6) {
                    z20 = false;
                }
                z23 = z20;
                z22 = z21;
            } else {
                z22 = false;
                z23 = false;
            }
            j10 = j5 & 1879048640;
            if (j10 != 0) {
                if (z17) {
                    z30 = z19;
                } else {
                    z30 = false;
                }
                z24 = z30;
            } else {
                z24 = false;
            }
            if ((j5 & 281474976710656L) != 0) {
                if (o0Var != null) {
                    t1VarW4 = o0Var.w4();
                }
                z25 = z22;
                t1Var = t1VarW4;
                if (t1Var != null) {
                    observableBoolean4 = t1Var.B;
                } else {
                    observableBoolean4 = observableBoolean3;
                }
                p0Var2 = p0Var;
                R(5, observableBoolean4);
                if (observableBoolean4 != null) {
                    z26 = observableBoolean4.b;
                }
                i6 = ((j5 & 1879048224) > 0L ? 1 : ((j5 & 1879048224) == 0L ? 0 : -1));
                if (i6 != 0 || !z19) {
                    z26 = false;
                }
                z27 = z26;
                if ((j5 & 1611137024) != 0) {
                    f4 = 1.0f;
                    customCollapsingToolBar = this.x;
                    customCollapsingToolBar.getClass();
                    if (z8) {
                        parent = customCollapsingToolBar.getParent();
                        i7 = i6;
                        i11 = 0;
                        while (true) {
                            kVar2 = kVar6;
                            if (parent == null || (parent instanceof CustomAppBarLayout) || i11 >= 10) {
                                break;
                            }
                            parent = parent.getParent();
                            i11++;
                            kVar6 = kVar2;
                        }
                        if (parent instanceof CustomAppBarLayout) {
                            customAppBarLayout4 = (CustomAppBarLayout) parent;
                            valueAnimator = customAppBarLayout4.f68191f;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            valueAnimator2 = customAppBarLayout4.f68192g;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            customAppBarLayout4.f68191f = CustomAppBarLayout.n(new in.swiggy.android.view.appbar.a(customAppBarLayout4, 0));
                            i12 = i22;
                            customAppBarLayout4.f68192g = CustomAppBarLayout.n(new in.swiggy.android.view.appbar.a(customAppBarLayout4, i12));
                            valueAnimator3 = customAppBarLayout4.f68191f;
                            if (valueAnimator3 != null) {
                                float[] fArr = new float[2];
                                fArr[0] = customAppBarLayout4.getTranslationY();
                                fArr[i12] = 0.0f;
                                valueAnimator3.setFloatValues(fArr);
                            }
                            valueAnimator4 = customAppBarLayout4.f68192g;
                            if (valueAnimator4 != null) {
                                customCollapsingToolBar2 = customAppBarLayout4.b;
                                if (customCollapsingToolBar2 != null) {
                                    alpha = customCollapsingToolBar2.getAlpha();
                                } else {
                                    alpha = 0.0f;
                                }
                                i8 = 0;
                                valueAnimator4.setFloatValues(alpha, 1.0f);
                            } else {
                                i8 = 0;
                            }
                            valueAnimator5 = customAppBarLayout4.f68191f;
                            if (valueAnimator5 != null) {
                                valueAnimator5.start();
                            }
                            valueAnimator6 = customAppBarLayout4.f68192g;
                            if (valueAnimator6 != null) {
                                valueAnimator6.start();
                            }
                        }
                        if ((j5 & 1610612740) != 0) {
                            in.swiggy.android.network.interceptors.v.F(this.x, i3);
                        }
                        if ((j5 & 1610743808) != 0) {
                            if (!this.y.m()) {
                                com.facebook.appevents.c.z0((ViewStub) this.y.f6552a, r5);
                            }
                            if (this.y.m()) {
                                ((androidx.databinding.z) this.y.b).N(225, kVar);
                            }
                            customAppBarLayout3 = this.A;
                            customAppBarLayout3.f68196k = r5;
                            view2 = (View) kotlin.sequences.s.h(new androidx.core.view.a1(customAppBarLayout3));
                            if (view2 != null) {
                                if (customAppBarLayout3.f68196k || !customAppBarLayout3.f68195j) {
                                    i10 = 8;
                                } else {
                                    i10 = i8;
                                }
                                view2.setVisibility(i10);
                            }
                        }
                        if ((j5 & 1610612744) != 0) {
                            constraintLayout2 = this.z;
                            constraintLayout2.getClass();
                            if (z) {
                                constraintLayout2.postDelayed(new com.swiggy.android.dw.renderer.view.utils.video.a(constraintLayout2, 5), 3000L);
                            } else {
                                constraintLayout2.setAlpha(f4);
                            }
                            com.facebook.appevents.c.z0(this.K, z);
                        }
                        if ((j5 & 1644167168) != 0) {
                            constraintLayout = this.z;
                            constraintLayout.getClass();
                            if (z4) {
                                constraintLayout.clearAnimation();
                                tag = constraintLayout.getTag();
                                if (tag instanceof Integer) {
                                    num = (Integer) tag;
                                } else {
                                    num = null;
                                }
                                if (num != null) {
                                    constraintLayout.animate().translationY(num.intValue() + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(600L).start();
                                    constraintLayout.animate().alpha(1.0f).setDuration(500L).start();
                                }
                            }
                        }
                        if (i7 != 0) {
                            customAppBarLayout2 = this.A;
                            if (z27) {
                                customAppBarLayout2.b = null;
                                customAppBarLayout2.o();
                            } else {
                                customAppBarLayout2.getClass();
                            }
                        }
                        if ((j5 & 1879048192) != 0) {
                            customAppBarLayout = this.A;
                            customAppBarLayout.f68195j = z19;
                            if (z19 || customAppBarLayout.f68194i) {
                                view = (View) kotlin.sequences.s.h(new androidx.core.view.a1(customAppBarLayout));
                                if (view != null) {
                                    if (customAppBarLayout.f68196k || !customAppBarLayout.f68195j) {
                                        i9 = 8;
                                    } else {
                                        i9 = i8;
                                    }
                                    view.setVisibility(i9);
                                }
                            } else {
                                customAppBarLayout.o();
                                customAppBarLayout.f68194i = true;
                            }
                        }
                        if ((j5 & 1610612736) != 0) {
                            this.A.setScrollListener(eVar2);
                            CustomAppBarLayout customAppBarLayout5 = this.A;
                            customAppBarLayout5.f68189d = i2;
                            customAppBarLayout5.setOnContentContainerTranslationYChanged(eVar);
                            this.C.Z(i1VarB5);
                            this.C.a0(o0Var);
                            if (this.E.m()) {
                                ((androidx.databinding.z) this.E.b).N(143, Integer.valueOf(iIntValue));
                            }
                            if (this.E.m()) {
                                ((androidx.databinding.z) this.E.b).N(225, dVarC);
                            }
                            kotlin.jvm.internal.m.j0(this.F.f10142e, i2);
                            this.F.a0(r9);
                            this.H.Z(kVar2);
                            com.facebook.appevents.c.o0(this.J.f10142e, p0Var2);
                            this.J.Z(cVar2);
                            this.L.a0(yVar2);
                            this.M.Z(b2Var);
                        }
                        if ((j5 & 1610612737) != 0) {
                            this.A.setIsSnapEnabled(z2);
                        }
                        if ((j5 & 1610649632) != 0) {
                            com.facebook.appevents.c.z0(this.B, z18);
                        }
                        if ((j5 & 1610614784) != 0) {
                            kotlin.jvm.internal.m.e0(this.C.f10142e, f3);
                        }
                        if (j9 != 0) {
                            if (this.D.m()) {
                                z28 = z25;
                            } else {
                                z28 = z25;
                                com.facebook.appevents.c.z0((ViewStub) this.D.f6552a, z28);
                            }
                            if (this.D.m()) {
                                ((androidx.databinding.z) this.D.b).N(96, Boolean.valueOf(z28));
                            }
                            if (this.E.m()) {
                                z29 = z23;
                            } else {
                                z29 = z23;
                                com.facebook.appevents.c.z0((ViewStub) this.E.f6552a, z29);
                            }
                            if (this.E.m()) {
                                ((androidx.databinding.z) this.E.b).N(96, Boolean.valueOf(z29));
                            }
                        }
                        if ((j5 & 1611661312) != 0 && this.D.m()) {
                            ((androidx.databinding.z) this.D.b).N(225, fVar);
                        }
                        if ((j5 & 1610613248) != 0 && this.E.m()) {
                            ((androidx.databinding.z) this.E.b).N(23, Integer.valueOf(i5));
                        }
                        if ((j5 & FileUtils.ONE_GB) != 0) {
                            this.F.Z(200);
                        }
                        if ((j5 & 1610629120) != 0) {
                            com.facebook.appevents.c.z0(this.F.f10142e, z10);
                        }
                        if ((j5 & 1614807040) != 0) {
                            com.facebook.appevents.c.z0(this.G, z9);
                        }
                        if ((j5 & 1610678272) != 0) {
                            com.facebook.appevents.c.z0(this.O, i4);
                        }
                        if ((j5 & j3) != 0) {
                            in.swiggy.android.commonsui.bindingadapters.g.w0(this.I, z3, f2, true);
                        }
                        if ((j5 & 1744830464) != 0) {
                            in.swiggy.android.mxn.bindingadapters.w.q(this.K, c0105b);
                        }
                        if (j10 != 0) {
                            com.facebook.appevents.c.z0(this.M.f10142e, z24);
                        }
                        this.H.h();
                        this.L.h();
                        this.M.h();
                        this.C.h();
                        this.F.h();
                        this.J.h();
                        zVar = (androidx.databinding.z) this.y.b;
                        if (zVar != null) {
                            zVar.h();
                        }
                        zVar2 = (androidx.databinding.z) this.D.b;
                        if (zVar2 != null) {
                            zVar2.h();
                        }
                        zVar3 = (androidx.databinding.z) this.E.b;
                        if (zVar3 != null) {
                            zVar3.h();
                        }
                    }
                    kVar2 = kVar6;
                    i7 = i6;
                } else {
                    kVar2 = kVar6;
                    i7 = i6;
                    f4 = 1.0f;
                }
                i8 = 0;
                if ((j5 & 1610612740) != 0) {
                    in.swiggy.android.network.interceptors.v.F(this.x, i3);
                }
                if ((j5 & 1610743808) != 0) {
                    if (!this.y.m()) {
                        com.facebook.appevents.c.z0((ViewStub) this.y.f6552a, r5);
                    }
                    if (this.y.m()) {
                        ((androidx.databinding.z) this.y.b).N(225, kVar);
                    }
                    customAppBarLayout3 = this.A;
                    customAppBarLayout3.f68196k = r5;
                    view2 = (View) kotlin.sequences.s.h(new androidx.core.view.a1(customAppBarLayout3));
                    if (view2 != null) {
                        if (customAppBarLayout3.f68196k) {
                            i10 = 8;
                        } else {
                            i10 = 8;
                        }
                        view2.setVisibility(i10);
                    }
                }
                if ((j5 & 1610612744) != 0) {
                    constraintLayout2 = this.z;
                    constraintLayout2.getClass();
                    if (z) {
                        constraintLayout2.postDelayed(new com.swiggy.android.dw.renderer.view.utils.video.a(constraintLayout2, 5), 3000L);
                    } else {
                        constraintLayout2.setAlpha(f4);
                    }
                    com.facebook.appevents.c.z0(this.K, z);
                }
                if ((j5 & 1644167168) != 0) {
                    constraintLayout = this.z;
                    constraintLayout.getClass();
                    if (z4) {
                        constraintLayout.clearAnimation();
                        tag = constraintLayout.getTag();
                        if (tag instanceof Integer) {
                            num = (Integer) tag;
                        } else {
                            num = null;
                        }
                        if (num != null) {
                            constraintLayout.animate().translationY(num.intValue() + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(600L).start();
                            constraintLayout.animate().alpha(1.0f).setDuration(500L).start();
                        }
                    }
                }
                if (i7 != 0) {
                    customAppBarLayout2 = this.A;
                    if (z27) {
                        customAppBarLayout2.b = null;
                        customAppBarLayout2.o();
                    } else {
                        customAppBarLayout2.getClass();
                    }
                }
                if ((j5 & 1879048192) != 0) {
                    customAppBarLayout = this.A;
                    customAppBarLayout.f68195j = z19;
                    if (z19) {
                        view = (View) kotlin.sequences.s.h(new androidx.core.view.a1(customAppBarLayout));
                        if (view != null) {
                            if (customAppBarLayout.f68196k) {
                                i9 = 8;
                            } else {
                                i9 = 8;
                            }
                            view.setVisibility(i9);
                        }
                    } else {
                        view = (View) kotlin.sequences.s.h(new androidx.core.view.a1(customAppBarLayout));
                        if (view != null) {
                            if (customAppBarLayout.f68196k) {
                                i9 = 8;
                            } else {
                                i9 = 8;
                            }
                            view.setVisibility(i9);
                        }
                    }
                }
                if ((j5 & 1610612736) != 0) {
                    this.A.setScrollListener(eVar2);
                    CustomAppBarLayout customAppBarLayout6 = this.A;
                    customAppBarLayout6.f68189d = i2;
                    customAppBarLayout6.setOnContentContainerTranslationYChanged(eVar);
                    this.C.Z(i1VarB5);
                    this.C.a0(o0Var);
                    if (this.E.m()) {
                        ((androidx.databinding.z) this.E.b).N(143, Integer.valueOf(iIntValue));
                    }
                    if (this.E.m()) {
                        ((androidx.databinding.z) this.E.b).N(225, dVarC);
                    }
                    kotlin.jvm.internal.m.j0(this.F.f10142e, i2);
                    this.F.a0(r9);
                    this.H.Z(kVar2);
                    com.facebook.appevents.c.o0(this.J.f10142e, p0Var2);
                    this.J.Z(cVar2);
                    this.L.a0(yVar2);
                    this.M.Z(b2Var);
                }
                if ((j5 & 1610612737) != 0) {
                    this.A.setIsSnapEnabled(z2);
                }
                if ((j5 & 1610649632) != 0) {
                    com.facebook.appevents.c.z0(this.B, z18);
                }
                if ((j5 & 1610614784) != 0) {
                    kotlin.jvm.internal.m.e0(this.C.f10142e, f3);
                }
                if (j9 != 0) {
                    if (this.D.m()) {
                        z28 = z25;
                        com.facebook.appevents.c.z0((ViewStub) this.D.f6552a, z28);
                    } else {
                        z28 = z25;
                    }
                    if (this.D.m()) {
                        ((androidx.databinding.z) this.D.b).N(96, Boolean.valueOf(z28));
                    }
                    if (this.E.m()) {
                        z29 = z23;
                        com.facebook.appevents.c.z0((ViewStub) this.E.f6552a, z29);
                    } else {
                        z29 = z23;
                    }
                    if (this.E.m()) {
                        ((androidx.databinding.z) this.E.b).N(96, Boolean.valueOf(z29));
                    }
                }
                if ((j5 & 1611661312) != 0) {
                    ((androidx.databinding.z) this.D.b).N(225, fVar);
                }
                if ((j5 & 1610613248) != 0) {
                    ((androidx.databinding.z) this.E.b).N(23, Integer.valueOf(i5));
                }
                if ((j5 & FileUtils.ONE_GB) != 0) {
                    this.F.Z(200);
                }
                if ((j5 & 1610629120) != 0) {
                    com.facebook.appevents.c.z0(this.F.f10142e, z10);
                }
                if ((j5 & 1614807040) != 0) {
                    com.facebook.appevents.c.z0(this.G, z9);
                }
                if ((j5 & 1610678272) != 0) {
                    com.facebook.appevents.c.z0(this.O, i4);
                }
                if ((j5 & j3) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.g.w0(this.I, z3, f2, true);
                }
                if ((j5 & 1744830464) != 0) {
                    in.swiggy.android.mxn.bindingadapters.w.q(this.K, c0105b);
                }
                if (j10 != 0) {
                    com.facebook.appevents.c.z0(this.M.f10142e, z24);
                }
                this.H.h();
                this.L.h();
                this.M.h();
                this.C.h();
                this.F.h();
                this.J.h();
                zVar = (androidx.databinding.z) this.y.b;
                if (zVar != null) {
                    zVar.h();
                }
                zVar2 = (androidx.databinding.z) this.D.b;
                if (zVar2 != null) {
                    zVar2.h();
                }
                zVar3 = (androidx.databinding.z) this.E.b;
                if (zVar3 != null) {
                    zVar3.h();
                }
            }
            z25 = z22;
            p0Var2 = p0Var;
            z26 = z15;
            i6 = ((j5 & 1879048224) > 0L ? 1 : ((j5 & 1879048224) == 0L ? 0 : -1));
            if (i6 != 0) {
                z26 = false;
            } else {
                z26 = false;
            }
            z27 = z26;
            if ((j5 & 1611137024) != 0) {
                f4 = 1.0f;
                customCollapsingToolBar = this.x;
                customCollapsingToolBar.getClass();
                if (z8) {
                    parent = customCollapsingToolBar.getParent();
                    i7 = i6;
                    i11 = 0;
                    while (true) {
                        kVar2 = kVar6;
                        if (parent == null) {
                            break;
                        } else {
                            break;
                        }
                        parent = parent.getParent();
                        i11++;
                        kVar6 = kVar2;
                    }
                    if (parent instanceof CustomAppBarLayout) {
                        customAppBarLayout4 = (CustomAppBarLayout) parent;
                        valueAnimator = customAppBarLayout4.f68191f;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        valueAnimator2 = customAppBarLayout4.f68192g;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        customAppBarLayout4.f68191f = CustomAppBarLayout.n(new in.swiggy.android.view.appbar.a(customAppBarLayout4, 0));
                        i12 = i22;
                        customAppBarLayout4.f68192g = CustomAppBarLayout.n(new in.swiggy.android.view.appbar.a(customAppBarLayout4, i12));
                        valueAnimator3 = customAppBarLayout4.f68191f;
                        if (valueAnimator3 != null) {
                            float[] fArr2 = new float[2];
                            fArr2[0] = customAppBarLayout4.getTranslationY();
                            fArr2[i12] = 0.0f;
                            valueAnimator3.setFloatValues(fArr2);
                        }
                        valueAnimator4 = customAppBarLayout4.f68192g;
                        if (valueAnimator4 != null) {
                            customCollapsingToolBar2 = customAppBarLayout4.b;
                            if (customCollapsingToolBar2 != null) {
                                alpha = customCollapsingToolBar2.getAlpha();
                            } else {
                                alpha = 0.0f;
                            }
                            i8 = 0;
                            valueAnimator4.setFloatValues(alpha, 1.0f);
                        } else {
                            i8 = 0;
                        }
                        valueAnimator5 = customAppBarLayout4.f68191f;
                        if (valueAnimator5 != null) {
                            valueAnimator5.start();
                        }
                        valueAnimator6 = customAppBarLayout4.f68192g;
                        if (valueAnimator6 != null) {
                            valueAnimator6.start();
                        }
                    }
                    if ((j5 & 1610612740) != 0) {
                        in.swiggy.android.network.interceptors.v.F(this.x, i3);
                    }
                    if ((j5 & 1610743808) != 0) {
                        if (!this.y.m()) {
                            com.facebook.appevents.c.z0((ViewStub) this.y.f6552a, r5);
                        }
                        if (this.y.m()) {
                            ((androidx.databinding.z) this.y.b).N(225, kVar);
                        }
                        customAppBarLayout3 = this.A;
                        customAppBarLayout3.f68196k = r5;
                        view2 = (View) kotlin.sequences.s.h(new androidx.core.view.a1(customAppBarLayout3));
                        if (view2 != null) {
                            if (customAppBarLayout3.f68196k) {
                                i10 = 8;
                            } else {
                                i10 = 8;
                            }
                            view2.setVisibility(i10);
                        }
                    }
                    if ((j5 & 1610612744) != 0) {
                        constraintLayout2 = this.z;
                        constraintLayout2.getClass();
                        if (z) {
                            constraintLayout2.postDelayed(new com.swiggy.android.dw.renderer.view.utils.video.a(constraintLayout2, 5), 3000L);
                        } else {
                            constraintLayout2.setAlpha(f4);
                        }
                        com.facebook.appevents.c.z0(this.K, z);
                    }
                    if ((j5 & 1644167168) != 0) {
                        constraintLayout = this.z;
                        constraintLayout.getClass();
                        if (z4) {
                            constraintLayout.clearAnimation();
                            tag = constraintLayout.getTag();
                            if (tag instanceof Integer) {
                                num = (Integer) tag;
                            } else {
                                num = null;
                            }
                            if (num != null) {
                                constraintLayout.animate().translationY(num.intValue() + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(600L).start();
                                constraintLayout.animate().alpha(1.0f).setDuration(500L).start();
                            }
                        }
                    }
                    if (i7 != 0) {
                        customAppBarLayout2 = this.A;
                        if (z27) {
                            customAppBarLayout2.b = null;
                            customAppBarLayout2.o();
                        } else {
                            customAppBarLayout2.getClass();
                        }
                    }
                    if ((j5 & 1879048192) != 0) {
                        customAppBarLayout = this.A;
                        customAppBarLayout.f68195j = z19;
                        if (z19) {
                            view = (View) kotlin.sequences.s.h(new androidx.core.view.a1(customAppBarLayout));
                            if (view != null) {
                                if (customAppBarLayout.f68196k) {
                                    i9 = 8;
                                } else {
                                    i9 = 8;
                                }
                                view.setVisibility(i9);
                            }
                        } else {
                            view = (View) kotlin.sequences.s.h(new androidx.core.view.a1(customAppBarLayout));
                            if (view != null) {
                                if (customAppBarLayout.f68196k) {
                                    i9 = 8;
                                } else {
                                    i9 = 8;
                                }
                                view.setVisibility(i9);
                            }
                        }
                    }
                    if ((j5 & 1610612736) != 0) {
                        this.A.setScrollListener(eVar2);
                        CustomAppBarLayout customAppBarLayout7 = this.A;
                        customAppBarLayout7.f68189d = i2;
                        customAppBarLayout7.setOnContentContainerTranslationYChanged(eVar);
                        this.C.Z(i1VarB5);
                        this.C.a0(o0Var);
                        if (this.E.m()) {
                            ((androidx.databinding.z) this.E.b).N(143, Integer.valueOf(iIntValue));
                        }
                        if (this.E.m()) {
                            ((androidx.databinding.z) this.E.b).N(225, dVarC);
                        }
                        kotlin.jvm.internal.m.j0(this.F.f10142e, i2);
                        this.F.a0(r9);
                        this.H.Z(kVar2);
                        com.facebook.appevents.c.o0(this.J.f10142e, p0Var2);
                        this.J.Z(cVar2);
                        this.L.a0(yVar2);
                        this.M.Z(b2Var);
                    }
                    if ((j5 & 1610612737) != 0) {
                        this.A.setIsSnapEnabled(z2);
                    }
                    if ((j5 & 1610649632) != 0) {
                        com.facebook.appevents.c.z0(this.B, z18);
                    }
                    if ((j5 & 1610614784) != 0) {
                        kotlin.jvm.internal.m.e0(this.C.f10142e, f3);
                    }
                    if (j9 != 0) {
                        if (this.D.m()) {
                            z28 = z25;
                            com.facebook.appevents.c.z0((ViewStub) this.D.f6552a, z28);
                        } else {
                            z28 = z25;
                        }
                        if (this.D.m()) {
                            ((androidx.databinding.z) this.D.b).N(96, Boolean.valueOf(z28));
                        }
                        if (this.E.m()) {
                            z29 = z23;
                            com.facebook.appevents.c.z0((ViewStub) this.E.f6552a, z29);
                        } else {
                            z29 = z23;
                        }
                        if (this.E.m()) {
                            ((androidx.databinding.z) this.E.b).N(96, Boolean.valueOf(z29));
                        }
                    }
                    if ((j5 & 1611661312) != 0) {
                        ((androidx.databinding.z) this.D.b).N(225, fVar);
                    }
                    if ((j5 & 1610613248) != 0) {
                        ((androidx.databinding.z) this.E.b).N(23, Integer.valueOf(i5));
                    }
                    if ((j5 & FileUtils.ONE_GB) != 0) {
                        this.F.Z(200);
                    }
                    if ((j5 & 1610629120) != 0) {
                        com.facebook.appevents.c.z0(this.F.f10142e, z10);
                    }
                    if ((j5 & 1614807040) != 0) {
                        com.facebook.appevents.c.z0(this.G, z9);
                    }
                    if ((j5 & 1610678272) != 0) {
                        com.facebook.appevents.c.z0(this.O, i4);
                    }
                    if ((j5 & j3) != 0) {
                        in.swiggy.android.commonsui.bindingadapters.g.w0(this.I, z3, f2, true);
                    }
                    if ((j5 & 1744830464) != 0) {
                        in.swiggy.android.mxn.bindingadapters.w.q(this.K, c0105b);
                    }
                    if (j10 != 0) {
                        com.facebook.appevents.c.z0(this.M.f10142e, z24);
                    }
                    this.H.h();
                    this.L.h();
                    this.M.h();
                    this.C.h();
                    this.F.h();
                    this.J.h();
                    zVar = (androidx.databinding.z) this.y.b;
                    if (zVar != null) {
                        zVar.h();
                    }
                    zVar2 = (androidx.databinding.z) this.D.b;
                    if (zVar2 != null) {
                        zVar2.h();
                    }
                    zVar3 = (androidx.databinding.z) this.E.b;
                    if (zVar3 != null) {
                        zVar3.h();
                    }
                }
                kVar2 = kVar6;
                i7 = i6;
            } else {
                kVar2 = kVar6;
                i7 = i6;
                f4 = 1.0f;
            }
            i8 = 0;
            if ((j5 & 1610612740) != 0) {
                in.swiggy.android.network.interceptors.v.F(this.x, i3);
            }
            if ((j5 & 1610743808) != 0) {
                if (!this.y.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.y.f6552a, r5);
                }
                if (this.y.m()) {
                    ((androidx.databinding.z) this.y.b).N(225, kVar);
                }
                customAppBarLayout3 = this.A;
                customAppBarLayout3.f68196k = r5;
                view2 = (View) kotlin.sequences.s.h(new androidx.core.view.a1(customAppBarLayout3));
                if (view2 != null) {
                    if (customAppBarLayout3.f68196k) {
                        i10 = 8;
                    } else {
                        i10 = 8;
                    }
                    view2.setVisibility(i10);
                }
            }
            if ((j5 & 1610612744) != 0) {
                constraintLayout2 = this.z;
                constraintLayout2.getClass();
                if (z) {
                    constraintLayout2.postDelayed(new com.swiggy.android.dw.renderer.view.utils.video.a(constraintLayout2, 5), 3000L);
                } else {
                    constraintLayout2.setAlpha(f4);
                }
                com.facebook.appevents.c.z0(this.K, z);
            }
            if ((j5 & 1644167168) != 0) {
                constraintLayout = this.z;
                constraintLayout.getClass();
                if (z4) {
                    constraintLayout.clearAnimation();
                    tag = constraintLayout.getTag();
                    if (tag instanceof Integer) {
                        num = (Integer) tag;
                    } else {
                        num = null;
                    }
                    if (num != null) {
                        constraintLayout.animate().translationY(num.intValue() + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(600L).start();
                        constraintLayout.animate().alpha(1.0f).setDuration(500L).start();
                    }
                }
            }
            if (i7 != 0) {
                customAppBarLayout2 = this.A;
                if (z27) {
                    customAppBarLayout2.b = null;
                    customAppBarLayout2.o();
                } else {
                    customAppBarLayout2.getClass();
                }
            }
            if ((j5 & 1879048192) != 0) {
                customAppBarLayout = this.A;
                customAppBarLayout.f68195j = z19;
                if (z19) {
                    view = (View) kotlin.sequences.s.h(new androidx.core.view.a1(customAppBarLayout));
                    if (view != null) {
                        if (customAppBarLayout.f68196k) {
                            i9 = 8;
                        } else {
                            i9 = 8;
                        }
                        view.setVisibility(i9);
                    }
                } else {
                    view = (View) kotlin.sequences.s.h(new androidx.core.view.a1(customAppBarLayout));
                    if (view != null) {
                        if (customAppBarLayout.f68196k) {
                            i9 = 8;
                        } else {
                            i9 = 8;
                        }
                        view.setVisibility(i9);
                    }
                }
            }
            if ((j5 & 1610612736) != 0) {
                this.A.setScrollListener(eVar2);
                CustomAppBarLayout customAppBarLayout8 = this.A;
                customAppBarLayout8.f68189d = i2;
                customAppBarLayout8.setOnContentContainerTranslationYChanged(eVar);
                this.C.Z(i1VarB5);
                this.C.a0(o0Var);
                if (this.E.m()) {
                    ((androidx.databinding.z) this.E.b).N(143, Integer.valueOf(iIntValue));
                }
                if (this.E.m()) {
                    ((androidx.databinding.z) this.E.b).N(225, dVarC);
                }
                kotlin.jvm.internal.m.j0(this.F.f10142e, i2);
                this.F.a0(r9);
                this.H.Z(kVar2);
                com.facebook.appevents.c.o0(this.J.f10142e, p0Var2);
                this.J.Z(cVar2);
                this.L.a0(yVar2);
                this.M.Z(b2Var);
            }
            if ((j5 & 1610612737) != 0) {
                this.A.setIsSnapEnabled(z2);
            }
            if ((j5 & 1610649632) != 0) {
                com.facebook.appevents.c.z0(this.B, z18);
            }
            if ((j5 & 1610614784) != 0) {
                kotlin.jvm.internal.m.e0(this.C.f10142e, f3);
            }
            if (j9 != 0) {
                if (this.D.m()) {
                    z28 = z25;
                    com.facebook.appevents.c.z0((ViewStub) this.D.f6552a, z28);
                } else {
                    z28 = z25;
                }
                if (this.D.m()) {
                    ((androidx.databinding.z) this.D.b).N(96, Boolean.valueOf(z28));
                }
                if (this.E.m()) {
                    z29 = z23;
                    com.facebook.appevents.c.z0((ViewStub) this.E.f6552a, z29);
                } else {
                    z29 = z23;
                }
                if (this.E.m()) {
                    ((androidx.databinding.z) this.E.b).N(96, Boolean.valueOf(z29));
                }
            }
            if ((j5 & 1611661312) != 0) {
                ((androidx.databinding.z) this.D.b).N(225, fVar);
            }
            if ((j5 & 1610613248) != 0) {
                ((androidx.databinding.z) this.E.b).N(23, Integer.valueOf(i5));
            }
            if ((j5 & FileUtils.ONE_GB) != 0) {
                this.F.Z(200);
            }
            if ((j5 & 1610629120) != 0) {
                com.facebook.appevents.c.z0(this.F.f10142e, z10);
            }
            if ((j5 & 1614807040) != 0) {
                com.facebook.appevents.c.z0(this.G, z9);
            }
            if ((j5 & 1610678272) != 0) {
                com.facebook.appevents.c.z0(this.O, i4);
            }
            if ((j5 & j3) != 0) {
                in.swiggy.android.commonsui.bindingadapters.g.w0(this.I, z3, f2, true);
            }
            if ((j5 & 1744830464) != 0) {
                in.swiggy.android.mxn.bindingadapters.w.q(this.K, c0105b);
            }
            if (j10 != 0) {
                com.facebook.appevents.c.z0(this.M.f10142e, z24);
            }
            this.H.h();
            this.L.h();
            this.M.h();
            this.C.h();
            this.F.h();
            this.J.h();
            zVar = (androidx.databinding.z) this.y.b;
            if (zVar != null) {
                zVar.h();
            }
            zVar2 = (androidx.databinding.z) this.D.b;
            if (zVar2 != null) {
                zVar2.h();
            }
            zVar3 = (androidx.databinding.z) this.E.b;
            if (zVar3 != null) {
                zVar3.h();
            }
        }
        z2 = z2;
        b2Var = b2VarY4;
        yVar = yVarS4;
        z12 = false;
        z13 = z12;
        if ((j5 & 2199023255552L) != 0) {
            if (kVar6 != null) {
                o0VarT4 = kVar6.t4();
            }
            if (o0VarT4 != null) {
                t1VarW5 = o0VarT4.w4();
            } else {
                t1VarW5 = t1VarW4;
            }
            yVar2 = yVar;
            if (t1VarW5 != null) {
                observableBoolean3 = t1VarW5.B;
            } else {
                observableBoolean3 = null;
            }
            t1VarW4 = t1VarW5;
            R(5, observableBoolean3);
            if (observableBoolean3 != null) {
                z14 = observableBoolean3.b;
            } else {
                z14 = false;
            }
        } else {
            yVar2 = yVar;
            z14 = false;
            observableBoolean3 = null;
        }
        j6 = j5 & 1610649632;
        if (j6 != 0) {
            if (z5) {
                r86 = i22;
            } else {
                r86 = z14;
            }
            if (j6 != 0) {
                if (r86 != 0) {
                    j5 |= 274877906944L;
                } else {
                    j5 |= 137438953472L;
                }
            }
        } else {
            r86 = 0;
        }
        j7 = j5 & 1879048640;
        if (j7 != 0) {
            if (!z11) {
                z13 = false;
            }
            if (j7 != 0) {
                if (z13) {
                    j5 |= FileUtils.ONE_TB;
                } else {
                    j5 |= 549755813888L;
                }
            }
        } else {
            z13 = false;
        }
        if ((j5 & 1374389534720L) != 0) {
            if (kVar6 != null) {
                o0VarT4 = kVar6.t4();
            }
            z15 = z14;
            o0Var2 = o0VarT4;
            if ((j5 & FileUtils.ONE_TB) != 0) {
                if (o0Var2 != null) {
                    observableBoolean7 = o0Var2.W2;
                } else {
                    observableBoolean7 = observableBoolean2;
                }
                R(8, observableBoolean7);
                if (observableBoolean7 != null) {
                    z6 = observableBoolean7.b;
                }
                if ((j5 & 1677721856) != 0) {
                    if (z6) {
                        j5 |= 21474836480L;
                    } else {
                        j5 |= 10737418240L;
                    }
                }
                z33 = !z6;
            } else {
                o0Var2 = o0Var2;
                z33 = false;
            }
            if ((j5 & 274877906944L) != 0) {
                if (o0Var2 != null) {
                    observableBooleanH4 = o0Var2.h4();
                } else {
                    observableBooleanH4 = null;
                }
                z17 = z33;
                R(15, observableBooleanH4);
                if (observableBooleanH4 != null) {
                    z34 = observableBooleanH4.b;
                } else {
                    z34 = false;
                }
                z16 = !z34;
                o0VarT4 = o0Var2;
            } else {
                z17 = z33;
                o0VarT4 = o0Var2;
                z16 = false;
            }
        } else {
            z15 = z14;
            observableBoolean3 = observableBoolean3;
            z16 = false;
            z17 = false;
        }
        if ((j5 & 1610649632) != 0) {
            z16 = false;
        } else {
            z16 = false;
        }
        j8 = j5 & 1879048640;
        if (j8 != 0) {
            if (!z13) {
                z17 = false;
            }
            if (j8 != 0) {
                if (z17) {
                    j5 |= 68719476736L;
                } else {
                    j5 |= 34359738368L;
                }
            }
        } else {
            z17 = false;
        }
        if ((j5 & 90194313216L) != 0) {
            if (kVar6 != null) {
                o0VarT4 = kVar6.t4();
            }
            o0Var = o0VarT4;
            if ((j5 & 21474836480L) != 0) {
                z18 = z16;
                if (o0Var != null) {
                    observableBoolean6 = o0Var.x4;
                } else {
                    observableBoolean6 = null;
                }
                cVar2 = cVar;
                R(26, observableBoolean6);
                if (observableBoolean6 != null) {
                    z31 = observableBoolean6.b;
                } else {
                    z31 = false;
                }
                if ((j5 & 4294967296L) != 0) {
                }
                if ((j5 & 68719476736L) != 0) {
                    z20 = z31;
                    if (o0Var != null) {
                        observableBoolean5 = o0Var.i3;
                    } else {
                        observableBoolean5 = observableBoolean;
                    }
                    z21 = z32;
                    R(28, observableBoolean5);
                    if (observableBoolean5 != null) {
                        z7 = observableBoolean5.b;
                    }
                    if ((j5 & 1879048224) != 0) {
                        if (z7) {
                            j5 |= 281474976710656L;
                        } else {
                            j5 |= j4;
                        }
                    }
                } else {
                    z20 = z31;
                    z21 = z32;
                }
                z19 = z7;
            } else {
                cVar2 = cVar;
                z18 = z16;
                z31 = false;
            }
            if ((j5 & 68719476736L) != 0) {
                z20 = z31;
                if (o0Var != null) {
                    observableBoolean5 = o0Var.i3;
                } else {
                    observableBoolean5 = observableBoolean;
                }
                z21 = z32;
                R(28, observableBoolean5);
                if (observableBoolean5 != null) {
                    z7 = observableBoolean5.b;
                }
                if ((j5 & 1879048224) != 0) {
                    if (z7) {
                        j5 |= 281474976710656L;
                    } else {
                        j5 |= j4;
                    }
                }
            } else {
                z20 = z31;
                z21 = z32;
            }
            z19 = z7;
        } else {
            cVar2 = cVar;
            z18 = z16;
            o0Var = o0VarT4;
            z19 = z7;
            z20 = false;
            z21 = false;
        }
        j9 = j5 & 1677721856;
        if (j9 != 0) {
            if (!z6) {
                z21 = false;
            }
            if (!z6) {
                z20 = false;
            }
            z23 = z20;
            z22 = z21;
        } else {
            z22 = false;
            z23 = false;
        }
        j10 = j5 & 1879048640;
        if (j10 != 0) {
            if (z17) {
                z30 = z19;
            } else {
                z30 = false;
            }
            z24 = z30;
        } else {
            z24 = false;
        }
        if ((j5 & 281474976710656L) != 0) {
            if (o0Var != null) {
                t1VarW4 = o0Var.w4();
            }
            z25 = z22;
            t1Var = t1VarW4;
            if (t1Var != null) {
                observableBoolean4 = t1Var.B;
            } else {
                observableBoolean4 = observableBoolean3;
            }
            p0Var2 = p0Var;
            R(5, observableBoolean4);
            if (observableBoolean4 != null) {
                z26 = observableBoolean4.b;
            }
            i6 = ((j5 & 1879048224) > 0L ? 1 : ((j5 & 1879048224) == 0L ? 0 : -1));
            if (i6 != 0) {
                z26 = false;
            } else {
                z26 = false;
            }
            z27 = z26;
            if ((j5 & 1611137024) != 0) {
                f4 = 1.0f;
                customCollapsingToolBar = this.x;
                customCollapsingToolBar.getClass();
                if (z8) {
                    parent = customCollapsingToolBar.getParent();
                    i7 = i6;
                    i11 = 0;
                    while (true) {
                        kVar2 = kVar6;
                        if (parent == null) {
                            break;
                            break;
                        } else {
                            break;
                            break;
                        }
                        parent = parent.getParent();
                        i11++;
                        kVar6 = kVar2;
                    }
                    if (parent instanceof CustomAppBarLayout) {
                        customAppBarLayout4 = (CustomAppBarLayout) parent;
                        valueAnimator = customAppBarLayout4.f68191f;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        valueAnimator2 = customAppBarLayout4.f68192g;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        customAppBarLayout4.f68191f = CustomAppBarLayout.n(new in.swiggy.android.view.appbar.a(customAppBarLayout4, 0));
                        i12 = i22;
                        customAppBarLayout4.f68192g = CustomAppBarLayout.n(new in.swiggy.android.view.appbar.a(customAppBarLayout4, i12));
                        valueAnimator3 = customAppBarLayout4.f68191f;
                        if (valueAnimator3 != null) {
                            float[] fArr3 = new float[2];
                            fArr3[0] = customAppBarLayout4.getTranslationY();
                            fArr3[i12] = 0.0f;
                            valueAnimator3.setFloatValues(fArr3);
                        }
                        valueAnimator4 = customAppBarLayout4.f68192g;
                        if (valueAnimator4 != null) {
                            customCollapsingToolBar2 = customAppBarLayout4.b;
                            if (customCollapsingToolBar2 != null) {
                                alpha = customCollapsingToolBar2.getAlpha();
                            } else {
                                alpha = 0.0f;
                            }
                            i8 = 0;
                            valueAnimator4.setFloatValues(alpha, 1.0f);
                        } else {
                            i8 = 0;
                        }
                        valueAnimator5 = customAppBarLayout4.f68191f;
                        if (valueAnimator5 != null) {
                            valueAnimator5.start();
                        }
                        valueAnimator6 = customAppBarLayout4.f68192g;
                        if (valueAnimator6 != null) {
                            valueAnimator6.start();
                        }
                    }
                    if ((j5 & 1610612740) != 0) {
                        in.swiggy.android.network.interceptors.v.F(this.x, i3);
                    }
                    if ((j5 & 1610743808) != 0) {
                        if (!this.y.m()) {
                            com.facebook.appevents.c.z0((ViewStub) this.y.f6552a, r5);
                        }
                        if (this.y.m()) {
                            ((androidx.databinding.z) this.y.b).N(225, kVar);
                        }
                        customAppBarLayout3 = this.A;
                        customAppBarLayout3.f68196k = r5;
                        view2 = (View) kotlin.sequences.s.h(new androidx.core.view.a1(customAppBarLayout3));
                        if (view2 != null) {
                            if (customAppBarLayout3.f68196k) {
                                i10 = 8;
                            } else {
                                i10 = 8;
                            }
                            view2.setVisibility(i10);
                        }
                    }
                    if ((j5 & 1610612744) != 0) {
                        constraintLayout2 = this.z;
                        constraintLayout2.getClass();
                        if (z) {
                            constraintLayout2.postDelayed(new com.swiggy.android.dw.renderer.view.utils.video.a(constraintLayout2, 5), 3000L);
                        } else {
                            constraintLayout2.setAlpha(f4);
                        }
                        com.facebook.appevents.c.z0(this.K, z);
                    }
                    if ((j5 & 1644167168) != 0) {
                        constraintLayout = this.z;
                        constraintLayout.getClass();
                        if (z4) {
                            constraintLayout.clearAnimation();
                            tag = constraintLayout.getTag();
                            if (tag instanceof Integer) {
                                num = (Integer) tag;
                            } else {
                                num = null;
                            }
                            if (num != null) {
                                constraintLayout.animate().translationY(num.intValue() + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(600L).start();
                                constraintLayout.animate().alpha(1.0f).setDuration(500L).start();
                            }
                        }
                    }
                    if (i7 != 0) {
                        customAppBarLayout2 = this.A;
                        if (z27) {
                            customAppBarLayout2.b = null;
                            customAppBarLayout2.o();
                        } else {
                            customAppBarLayout2.getClass();
                        }
                    }
                    if ((j5 & 1879048192) != 0) {
                        customAppBarLayout = this.A;
                        customAppBarLayout.f68195j = z19;
                        if (z19) {
                            view = (View) kotlin.sequences.s.h(new androidx.core.view.a1(customAppBarLayout));
                            if (view != null) {
                                if (customAppBarLayout.f68196k) {
                                    i9 = 8;
                                } else {
                                    i9 = 8;
                                }
                                view.setVisibility(i9);
                            }
                        } else {
                            view = (View) kotlin.sequences.s.h(new androidx.core.view.a1(customAppBarLayout));
                            if (view != null) {
                                if (customAppBarLayout.f68196k) {
                                    i9 = 8;
                                } else {
                                    i9 = 8;
                                }
                                view.setVisibility(i9);
                            }
                        }
                    }
                    if ((j5 & 1610612736) != 0) {
                        this.A.setScrollListener(eVar2);
                        CustomAppBarLayout customAppBarLayout9 = this.A;
                        customAppBarLayout9.f68189d = i2;
                        customAppBarLayout9.setOnContentContainerTranslationYChanged(eVar);
                        this.C.Z(i1VarB5);
                        this.C.a0(o0Var);
                        if (this.E.m()) {
                            ((androidx.databinding.z) this.E.b).N(143, Integer.valueOf(iIntValue));
                        }
                        if (this.E.m()) {
                            ((androidx.databinding.z) this.E.b).N(225, dVarC);
                        }
                        kotlin.jvm.internal.m.j0(this.F.f10142e, i2);
                        this.F.a0(r9);
                        this.H.Z(kVar2);
                        com.facebook.appevents.c.o0(this.J.f10142e, p0Var2);
                        this.J.Z(cVar2);
                        this.L.a0(yVar2);
                        this.M.Z(b2Var);
                    }
                    if ((j5 & 1610612737) != 0) {
                        this.A.setIsSnapEnabled(z2);
                    }
                    if ((j5 & 1610649632) != 0) {
                        com.facebook.appevents.c.z0(this.B, z18);
                    }
                    if ((j5 & 1610614784) != 0) {
                        kotlin.jvm.internal.m.e0(this.C.f10142e, f3);
                    }
                    if (j9 != 0) {
                        if (this.D.m()) {
                            z28 = z25;
                            com.facebook.appevents.c.z0((ViewStub) this.D.f6552a, z28);
                        } else {
                            z28 = z25;
                        }
                        if (this.D.m()) {
                            ((androidx.databinding.z) this.D.b).N(96, Boolean.valueOf(z28));
                        }
                        if (this.E.m()) {
                            z29 = z23;
                            com.facebook.appevents.c.z0((ViewStub) this.E.f6552a, z29);
                        } else {
                            z29 = z23;
                        }
                        if (this.E.m()) {
                            ((androidx.databinding.z) this.E.b).N(96, Boolean.valueOf(z29));
                        }
                    }
                    if ((j5 & 1611661312) != 0) {
                        ((androidx.databinding.z) this.D.b).N(225, fVar);
                    }
                    if ((j5 & 1610613248) != 0) {
                        ((androidx.databinding.z) this.E.b).N(23, Integer.valueOf(i5));
                    }
                    if ((j5 & FileUtils.ONE_GB) != 0) {
                        this.F.Z(200);
                    }
                    if ((j5 & 1610629120) != 0) {
                        com.facebook.appevents.c.z0(this.F.f10142e, z10);
                    }
                    if ((j5 & 1614807040) != 0) {
                        com.facebook.appevents.c.z0(this.G, z9);
                    }
                    if ((j5 & 1610678272) != 0) {
                        com.facebook.appevents.c.z0(this.O, i4);
                    }
                    if ((j5 & j3) != 0) {
                        in.swiggy.android.commonsui.bindingadapters.g.w0(this.I, z3, f2, true);
                    }
                    if ((j5 & 1744830464) != 0) {
                        in.swiggy.android.mxn.bindingadapters.w.q(this.K, c0105b);
                    }
                    if (j10 != 0) {
                        com.facebook.appevents.c.z0(this.M.f10142e, z24);
                    }
                    this.H.h();
                    this.L.h();
                    this.M.h();
                    this.C.h();
                    this.F.h();
                    this.J.h();
                    zVar = (androidx.databinding.z) this.y.b;
                    if (zVar != null) {
                        zVar.h();
                    }
                    zVar2 = (androidx.databinding.z) this.D.b;
                    if (zVar2 != null) {
                        zVar2.h();
                    }
                    zVar3 = (androidx.databinding.z) this.E.b;
                    if (zVar3 != null) {
                        zVar3.h();
                    }
                }
                kVar2 = kVar6;
                i7 = i6;
            } else {
                kVar2 = kVar6;
                i7 = i6;
                f4 = 1.0f;
            }
            i8 = 0;
            if ((j5 & 1610612740) != 0) {
                in.swiggy.android.network.interceptors.v.F(this.x, i3);
            }
            if ((j5 & 1610743808) != 0) {
                if (!this.y.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.y.f6552a, r5);
                }
                if (this.y.m()) {
                    ((androidx.databinding.z) this.y.b).N(225, kVar);
                }
                customAppBarLayout3 = this.A;
                customAppBarLayout3.f68196k = r5;
                view2 = (View) kotlin.sequences.s.h(new androidx.core.view.a1(customAppBarLayout3));
                if (view2 != null) {
                    if (customAppBarLayout3.f68196k) {
                        i10 = 8;
                    } else {
                        i10 = 8;
                    }
                    view2.setVisibility(i10);
                }
            }
            if ((j5 & 1610612744) != 0) {
                constraintLayout2 = this.z;
                constraintLayout2.getClass();
                if (z) {
                    constraintLayout2.postDelayed(new com.swiggy.android.dw.renderer.view.utils.video.a(constraintLayout2, 5), 3000L);
                } else {
                    constraintLayout2.setAlpha(f4);
                }
                com.facebook.appevents.c.z0(this.K, z);
            }
            if ((j5 & 1644167168) != 0) {
                constraintLayout = this.z;
                constraintLayout.getClass();
                if (z4) {
                    constraintLayout.clearAnimation();
                    tag = constraintLayout.getTag();
                    if (tag instanceof Integer) {
                        num = (Integer) tag;
                    } else {
                        num = null;
                    }
                    if (num != null) {
                        constraintLayout.animate().translationY(num.intValue() + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(600L).start();
                        constraintLayout.animate().alpha(1.0f).setDuration(500L).start();
                    }
                }
            }
            if (i7 != 0) {
                customAppBarLayout2 = this.A;
                if (z27) {
                    customAppBarLayout2.b = null;
                    customAppBarLayout2.o();
                } else {
                    customAppBarLayout2.getClass();
                }
            }
            if ((j5 & 1879048192) != 0) {
                customAppBarLayout = this.A;
                customAppBarLayout.f68195j = z19;
                if (z19) {
                    view = (View) kotlin.sequences.s.h(new androidx.core.view.a1(customAppBarLayout));
                    if (view != null) {
                        if (customAppBarLayout.f68196k) {
                            i9 = 8;
                        } else {
                            i9 = 8;
                        }
                        view.setVisibility(i9);
                    }
                } else {
                    view = (View) kotlin.sequences.s.h(new androidx.core.view.a1(customAppBarLayout));
                    if (view != null) {
                        if (customAppBarLayout.f68196k) {
                            i9 = 8;
                        } else {
                            i9 = 8;
                        }
                        view.setVisibility(i9);
                    }
                }
            }
            if ((j5 & 1610612736) != 0) {
                this.A.setScrollListener(eVar2);
                CustomAppBarLayout customAppBarLayout10 = this.A;
                customAppBarLayout10.f68189d = i2;
                customAppBarLayout10.setOnContentContainerTranslationYChanged(eVar);
                this.C.Z(i1VarB5);
                this.C.a0(o0Var);
                if (this.E.m()) {
                    ((androidx.databinding.z) this.E.b).N(143, Integer.valueOf(iIntValue));
                }
                if (this.E.m()) {
                    ((androidx.databinding.z) this.E.b).N(225, dVarC);
                }
                kotlin.jvm.internal.m.j0(this.F.f10142e, i2);
                this.F.a0(r9);
                this.H.Z(kVar2);
                com.facebook.appevents.c.o0(this.J.f10142e, p0Var2);
                this.J.Z(cVar2);
                this.L.a0(yVar2);
                this.M.Z(b2Var);
            }
            if ((j5 & 1610612737) != 0) {
                this.A.setIsSnapEnabled(z2);
            }
            if ((j5 & 1610649632) != 0) {
                com.facebook.appevents.c.z0(this.B, z18);
            }
            if ((j5 & 1610614784) != 0) {
                kotlin.jvm.internal.m.e0(this.C.f10142e, f3);
            }
            if (j9 != 0) {
                if (this.D.m()) {
                    z28 = z25;
                    com.facebook.appevents.c.z0((ViewStub) this.D.f6552a, z28);
                } else {
                    z28 = z25;
                }
                if (this.D.m()) {
                    ((androidx.databinding.z) this.D.b).N(96, Boolean.valueOf(z28));
                }
                if (this.E.m()) {
                    z29 = z23;
                    com.facebook.appevents.c.z0((ViewStub) this.E.f6552a, z29);
                } else {
                    z29 = z23;
                }
                if (this.E.m()) {
                    ((androidx.databinding.z) this.E.b).N(96, Boolean.valueOf(z29));
                }
            }
            if ((j5 & 1611661312) != 0) {
                ((androidx.databinding.z) this.D.b).N(225, fVar);
            }
            if ((j5 & 1610613248) != 0) {
                ((androidx.databinding.z) this.E.b).N(23, Integer.valueOf(i5));
            }
            if ((j5 & FileUtils.ONE_GB) != 0) {
                this.F.Z(200);
            }
            if ((j5 & 1610629120) != 0) {
                com.facebook.appevents.c.z0(this.F.f10142e, z10);
            }
            if ((j5 & 1614807040) != 0) {
                com.facebook.appevents.c.z0(this.G, z9);
            }
            if ((j5 & 1610678272) != 0) {
                com.facebook.appevents.c.z0(this.O, i4);
            }
            if ((j5 & j3) != 0) {
                in.swiggy.android.commonsui.bindingadapters.g.w0(this.I, z3, f2, true);
            }
            if ((j5 & 1744830464) != 0) {
                in.swiggy.android.mxn.bindingadapters.w.q(this.K, c0105b);
            }
            if (j10 != 0) {
                com.facebook.appevents.c.z0(this.M.f10142e, z24);
            }
            this.H.h();
            this.L.h();
            this.M.h();
            this.C.h();
            this.F.h();
            this.J.h();
            zVar = (androidx.databinding.z) this.y.b;
            if (zVar != null) {
                zVar.h();
            }
            zVar2 = (androidx.databinding.z) this.D.b;
            if (zVar2 != null) {
                zVar2.h();
            }
            zVar3 = (androidx.databinding.z) this.E.b;
            if (zVar3 != null) {
                zVar3.h();
            }
        }
        z25 = z22;
        p0Var2 = p0Var;
        z26 = z15;
        i6 = ((j5 & 1879048224) > 0L ? 1 : ((j5 & 1879048224) == 0L ? 0 : -1));
        if (i6 != 0) {
            z26 = false;
        } else {
            z26 = false;
        }
        z27 = z26;
        if ((j5 & 1611137024) != 0) {
            f4 = 1.0f;
            customCollapsingToolBar = this.x;
            customCollapsingToolBar.getClass();
            if (z8) {
                parent = customCollapsingToolBar.getParent();
                i7 = i6;
                i11 = 0;
                while (true) {
                    kVar2 = kVar6;
                    if (parent == null) {
                        break;
                        break;
                    } else {
                        break;
                        break;
                    }
                    parent = parent.getParent();
                    i11++;
                    kVar6 = kVar2;
                }
                if (parent instanceof CustomAppBarLayout) {
                    customAppBarLayout4 = (CustomAppBarLayout) parent;
                    valueAnimator = customAppBarLayout4.f68191f;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    valueAnimator2 = customAppBarLayout4.f68192g;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    customAppBarLayout4.f68191f = CustomAppBarLayout.n(new in.swiggy.android.view.appbar.a(customAppBarLayout4, 0));
                    i12 = i22;
                    customAppBarLayout4.f68192g = CustomAppBarLayout.n(new in.swiggy.android.view.appbar.a(customAppBarLayout4, i12));
                    valueAnimator3 = customAppBarLayout4.f68191f;
                    if (valueAnimator3 != null) {
                        float[] fArr4 = new float[2];
                        fArr4[0] = customAppBarLayout4.getTranslationY();
                        fArr4[i12] = 0.0f;
                        valueAnimator3.setFloatValues(fArr4);
                    }
                    valueAnimator4 = customAppBarLayout4.f68192g;
                    if (valueAnimator4 != null) {
                        customCollapsingToolBar2 = customAppBarLayout4.b;
                        if (customCollapsingToolBar2 != null) {
                            alpha = customCollapsingToolBar2.getAlpha();
                        } else {
                            alpha = 0.0f;
                        }
                        i8 = 0;
                        valueAnimator4.setFloatValues(alpha, 1.0f);
                    } else {
                        i8 = 0;
                    }
                    valueAnimator5 = customAppBarLayout4.f68191f;
                    if (valueAnimator5 != null) {
                        valueAnimator5.start();
                    }
                    valueAnimator6 = customAppBarLayout4.f68192g;
                    if (valueAnimator6 != null) {
                        valueAnimator6.start();
                    }
                }
                if ((j5 & 1610612740) != 0) {
                    in.swiggy.android.network.interceptors.v.F(this.x, i3);
                }
                if ((j5 & 1610743808) != 0) {
                    if (!this.y.m()) {
                        com.facebook.appevents.c.z0((ViewStub) this.y.f6552a, r5);
                    }
                    if (this.y.m()) {
                        ((androidx.databinding.z) this.y.b).N(225, kVar);
                    }
                    customAppBarLayout3 = this.A;
                    customAppBarLayout3.f68196k = r5;
                    view2 = (View) kotlin.sequences.s.h(new androidx.core.view.a1(customAppBarLayout3));
                    if (view2 != null) {
                        if (customAppBarLayout3.f68196k) {
                            i10 = 8;
                        } else {
                            i10 = 8;
                        }
                        view2.setVisibility(i10);
                    }
                }
                if ((j5 & 1610612744) != 0) {
                    constraintLayout2 = this.z;
                    constraintLayout2.getClass();
                    if (z) {
                        constraintLayout2.postDelayed(new com.swiggy.android.dw.renderer.view.utils.video.a(constraintLayout2, 5), 3000L);
                    } else {
                        constraintLayout2.setAlpha(f4);
                    }
                    com.facebook.appevents.c.z0(this.K, z);
                }
                if ((j5 & 1644167168) != 0) {
                    constraintLayout = this.z;
                    constraintLayout.getClass();
                    if (z4) {
                        constraintLayout.clearAnimation();
                        tag = constraintLayout.getTag();
                        if (tag instanceof Integer) {
                            num = (Integer) tag;
                        } else {
                            num = null;
                        }
                        if (num != null) {
                            constraintLayout.animate().translationY(num.intValue() + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(600L).start();
                            constraintLayout.animate().alpha(1.0f).setDuration(500L).start();
                        }
                    }
                }
                if (i7 != 0) {
                    customAppBarLayout2 = this.A;
                    if (z27) {
                        customAppBarLayout2.b = null;
                        customAppBarLayout2.o();
                    } else {
                        customAppBarLayout2.getClass();
                    }
                }
                if ((j5 & 1879048192) != 0) {
                    customAppBarLayout = this.A;
                    customAppBarLayout.f68195j = z19;
                    if (z19) {
                        view = (View) kotlin.sequences.s.h(new androidx.core.view.a1(customAppBarLayout));
                        if (view != null) {
                            if (customAppBarLayout.f68196k) {
                                i9 = 8;
                            } else {
                                i9 = 8;
                            }
                            view.setVisibility(i9);
                        }
                    } else {
                        view = (View) kotlin.sequences.s.h(new androidx.core.view.a1(customAppBarLayout));
                        if (view != null) {
                            if (customAppBarLayout.f68196k) {
                                i9 = 8;
                            } else {
                                i9 = 8;
                            }
                            view.setVisibility(i9);
                        }
                    }
                }
                if ((j5 & 1610612736) != 0) {
                    this.A.setScrollListener(eVar2);
                    CustomAppBarLayout customAppBarLayout11 = this.A;
                    customAppBarLayout11.f68189d = i2;
                    customAppBarLayout11.setOnContentContainerTranslationYChanged(eVar);
                    this.C.Z(i1VarB5);
                    this.C.a0(o0Var);
                    if (this.E.m()) {
                        ((androidx.databinding.z) this.E.b).N(143, Integer.valueOf(iIntValue));
                    }
                    if (this.E.m()) {
                        ((androidx.databinding.z) this.E.b).N(225, dVarC);
                    }
                    kotlin.jvm.internal.m.j0(this.F.f10142e, i2);
                    this.F.a0(r9);
                    this.H.Z(kVar2);
                    com.facebook.appevents.c.o0(this.J.f10142e, p0Var2);
                    this.J.Z(cVar2);
                    this.L.a0(yVar2);
                    this.M.Z(b2Var);
                }
                if ((j5 & 1610612737) != 0) {
                    this.A.setIsSnapEnabled(z2);
                }
                if ((j5 & 1610649632) != 0) {
                    com.facebook.appevents.c.z0(this.B, z18);
                }
                if ((j5 & 1610614784) != 0) {
                    kotlin.jvm.internal.m.e0(this.C.f10142e, f3);
                }
                if (j9 != 0) {
                    if (this.D.m()) {
                        z28 = z25;
                        com.facebook.appevents.c.z0((ViewStub) this.D.f6552a, z28);
                    } else {
                        z28 = z25;
                    }
                    if (this.D.m()) {
                        ((androidx.databinding.z) this.D.b).N(96, Boolean.valueOf(z28));
                    }
                    if (this.E.m()) {
                        z29 = z23;
                        com.facebook.appevents.c.z0((ViewStub) this.E.f6552a, z29);
                    } else {
                        z29 = z23;
                    }
                    if (this.E.m()) {
                        ((androidx.databinding.z) this.E.b).N(96, Boolean.valueOf(z29));
                    }
                }
                if ((j5 & 1611661312) != 0) {
                    ((androidx.databinding.z) this.D.b).N(225, fVar);
                }
                if ((j5 & 1610613248) != 0) {
                    ((androidx.databinding.z) this.E.b).N(23, Integer.valueOf(i5));
                }
                if ((j5 & FileUtils.ONE_GB) != 0) {
                    this.F.Z(200);
                }
                if ((j5 & 1610629120) != 0) {
                    com.facebook.appevents.c.z0(this.F.f10142e, z10);
                }
                if ((j5 & 1614807040) != 0) {
                    com.facebook.appevents.c.z0(this.G, z9);
                }
                if ((j5 & 1610678272) != 0) {
                    com.facebook.appevents.c.z0(this.O, i4);
                }
                if ((j5 & j3) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.g.w0(this.I, z3, f2, true);
                }
                if ((j5 & 1744830464) != 0) {
                    in.swiggy.android.mxn.bindingadapters.w.q(this.K, c0105b);
                }
                if (j10 != 0) {
                    com.facebook.appevents.c.z0(this.M.f10142e, z24);
                }
                this.H.h();
                this.L.h();
                this.M.h();
                this.C.h();
                this.F.h();
                this.J.h();
                zVar = (androidx.databinding.z) this.y.b;
                if (zVar != null) {
                    zVar.h();
                }
                zVar2 = (androidx.databinding.z) this.D.b;
                if (zVar2 != null) {
                    zVar2.h();
                }
                zVar3 = (androidx.databinding.z) this.E.b;
                if (zVar3 != null) {
                    zVar3.h();
                }
            }
            kVar2 = kVar6;
            i7 = i6;
        } else {
            kVar2 = kVar6;
            i7 = i6;
            f4 = 1.0f;
        }
        i8 = 0;
        if ((j5 & 1610612740) != 0) {
            in.swiggy.android.network.interceptors.v.F(this.x, i3);
        }
        if ((j5 & 1610743808) != 0) {
            if (!this.y.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.y.f6552a, r5);
            }
            if (this.y.m()) {
                ((androidx.databinding.z) this.y.b).N(225, kVar);
            }
            customAppBarLayout3 = this.A;
            customAppBarLayout3.f68196k = r5;
            view2 = (View) kotlin.sequences.s.h(new androidx.core.view.a1(customAppBarLayout3));
            if (view2 != null) {
                if (customAppBarLayout3.f68196k) {
                    i10 = 8;
                } else {
                    i10 = 8;
                }
                view2.setVisibility(i10);
            }
        }
        if ((j5 & 1610612744) != 0) {
            constraintLayout2 = this.z;
            constraintLayout2.getClass();
            if (z) {
                constraintLayout2.postDelayed(new com.swiggy.android.dw.renderer.view.utils.video.a(constraintLayout2, 5), 3000L);
            } else {
                constraintLayout2.setAlpha(f4);
            }
            com.facebook.appevents.c.z0(this.K, z);
        }
        if ((j5 & 1644167168) != 0) {
            constraintLayout = this.z;
            constraintLayout.getClass();
            if (z4) {
                constraintLayout.clearAnimation();
                tag = constraintLayout.getTag();
                if (tag instanceof Integer) {
                    num = (Integer) tag;
                } else {
                    num = null;
                }
                if (num != null) {
                    constraintLayout.animate().translationY(num.intValue() + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(600L).start();
                    constraintLayout.animate().alpha(1.0f).setDuration(500L).start();
                }
            }
        }
        if (i7 != 0) {
            customAppBarLayout2 = this.A;
            if (z27) {
                customAppBarLayout2.b = null;
                customAppBarLayout2.o();
            } else {
                customAppBarLayout2.getClass();
            }
        }
        if ((j5 & 1879048192) != 0) {
            customAppBarLayout = this.A;
            customAppBarLayout.f68195j = z19;
            if (z19) {
                view = (View) kotlin.sequences.s.h(new androidx.core.view.a1(customAppBarLayout));
                if (view != null) {
                    if (customAppBarLayout.f68196k) {
                        i9 = 8;
                    } else {
                        i9 = 8;
                    }
                    view.setVisibility(i9);
                }
            } else {
                view = (View) kotlin.sequences.s.h(new androidx.core.view.a1(customAppBarLayout));
                if (view != null) {
                    if (customAppBarLayout.f68196k) {
                        i9 = 8;
                    } else {
                        i9 = 8;
                    }
                    view.setVisibility(i9);
                }
            }
        }
        if ((j5 & 1610612736) != 0) {
            this.A.setScrollListener(eVar2);
            CustomAppBarLayout customAppBarLayout12 = this.A;
            customAppBarLayout12.f68189d = i2;
            customAppBarLayout12.setOnContentContainerTranslationYChanged(eVar);
            this.C.Z(i1VarB5);
            this.C.a0(o0Var);
            if (this.E.m()) {
                ((androidx.databinding.z) this.E.b).N(143, Integer.valueOf(iIntValue));
            }
            if (this.E.m()) {
                ((androidx.databinding.z) this.E.b).N(225, dVarC);
            }
            kotlin.jvm.internal.m.j0(this.F.f10142e, i2);
            this.F.a0(r9);
            this.H.Z(kVar2);
            com.facebook.appevents.c.o0(this.J.f10142e, p0Var2);
            this.J.Z(cVar2);
            this.L.a0(yVar2);
            this.M.Z(b2Var);
        }
        if ((j5 & 1610612737) != 0) {
            this.A.setIsSnapEnabled(z2);
        }
        if ((j5 & 1610649632) != 0) {
            com.facebook.appevents.c.z0(this.B, z18);
        }
        if ((j5 & 1610614784) != 0) {
            kotlin.jvm.internal.m.e0(this.C.f10142e, f3);
        }
        if (j9 != 0) {
            if (this.D.m()) {
                z28 = z25;
                com.facebook.appevents.c.z0((ViewStub) this.D.f6552a, z28);
            } else {
                z28 = z25;
            }
            if (this.D.m()) {
                ((androidx.databinding.z) this.D.b).N(96, Boolean.valueOf(z28));
            }
            if (this.E.m()) {
                z29 = z23;
                com.facebook.appevents.c.z0((ViewStub) this.E.f6552a, z29);
            } else {
                z29 = z23;
            }
            if (this.E.m()) {
                ((androidx.databinding.z) this.E.b).N(96, Boolean.valueOf(z29));
            }
        }
        if ((j5 & 1611661312) != 0) {
            ((androidx.databinding.z) this.D.b).N(225, fVar);
        }
        if ((j5 & 1610613248) != 0) {
            ((androidx.databinding.z) this.E.b).N(23, Integer.valueOf(i5));
        }
        if ((j5 & FileUtils.ONE_GB) != 0) {
            this.F.Z(200);
        }
        if ((j5 & 1610629120) != 0) {
            com.facebook.appevents.c.z0(this.F.f10142e, z10);
        }
        if ((j5 & 1614807040) != 0) {
            com.facebook.appevents.c.z0(this.G, z9);
        }
        if ((j5 & 1610678272) != 0) {
            com.facebook.appevents.c.z0(this.O, i4);
        }
        if ((j5 & j3) != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.w0(this.I, z3, f2, true);
        }
        if ((j5 & 1744830464) != 0) {
            in.swiggy.android.mxn.bindingadapters.w.q(this.K, c0105b);
        }
        if (j10 != 0) {
            com.facebook.appevents.c.z0(this.M.f10142e, z24);
        }
        this.H.h();
        this.L.h();
        this.M.h();
        this.C.h();
        this.F.h();
        this.J.h();
        zVar = (androidx.databinding.z) this.y.b;
        if (zVar != null) {
            zVar.h();
        }
        zVar2 = (androidx.databinding.z) this.D.b;
        if (zVar2 != null) {
            zVar2.h();
        }
        zVar3 = (androidx.databinding.z) this.E.b;
        if (zVar3 != null) {
            zVar3.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.Q != 0) {
                    return true;
                }
                return this.H.p() || this.L.p() || this.M.p() || this.C.p() || this.F.p() || this.J.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.Q = FileUtils.ONE_GB;
        }
        this.H.t();
        this.L.t();
        this.M.t();
        this.C.t();
        this.F.t();
        this.J.t();
        C();
    }
}
