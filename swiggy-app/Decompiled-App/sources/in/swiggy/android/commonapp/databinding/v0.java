package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import com.google.mlkit.genai.common.GenAiException;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class v0 extends u0 {
    public static final androidx.work.impl.model.z R;
    public static final SparseIntArray S;
    public final LinearLayout N;
    public final FrameLayout O;
    public p0 P;
    public long Q;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(18);
        R = zVar;
        zVar.Q(2, new String[]{"discovery_listing_container", "dineout_no_internet_error_layout", "pathway_loader_layout"}, new int[]{12, 13, 14}, new int[]{in.swiggy.android.commonapp.i.discovery_listing_container, in.swiggy.android.mndutils.k.dineout_no_internet_error_layout, in.swiggy.android.mxn.l.pathway_loader_layout});
        zVar.Q(6, new String[]{"back_to_top"}, new int[]{15}, new int[]{in.swiggy.android.foodcommons.f.back_to_top});
        zVar.Q(10, new String[]{"discovery_search_bar_layout", "wish_list_bookmark_box"}, new int[]{16, 17}, new int[]{in.swiggy.android.commonapp.i.discovery_search_bar_layout, in.swiggy.android.commonapp.i.wish_list_bookmark_box});
        SparseIntArray sparseIntArray = new SparseIntArray();
        S = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.include_instamart_error_layout_stub, 3);
        sparseIntArray.put(in.swiggy.android.commonapp.h.include_dineout_error_layout, 4);
        sparseIntArray.put(in.swiggy.android.commonapp.h.include_error_layout_stub, 5);
        sparseIntArray.put(in.swiggy.android.commonapp.h.cluster_widget, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public v0(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 18, R, S);
        super(gVar, view, new androidx.compose.runtime.internal.b((ViewStub) objArrX[9]), (ConstraintLayout) objArrX[2], (ConstraintLayout) objArrX[7], (ConstraintLayout) objArrX[0], (c1) objArrX[12], new androidx.compose.runtime.internal.b((ViewStub) objArrX[4]), (in.swiggy.android.mndutils.databinding.b) objArrX[13], new androidx.compose.runtime.internal.b((ViewStub) objArrX[5]), new androidx.compose.runtime.internal.b((ViewStub) objArrX[3]), (in.swiggy.android.mxn.databinding.d2) objArrX[14], (FrameLayout) objArrX[11], (FrameLayout) objArrX[6], (in.swiggy.android.foodcommons.databinding.a) objArrX[15], (View) objArrX[1], (d1) objArrX[16], (s7) objArrX[17]);
        this.Q = -1L;
        this.w.f6555e = this;
        this.x.setTag(null);
        this.y.setTag(null);
        this.z.setTag(null);
        c1 c1Var = this.A;
        if (c1Var != null) {
            c1Var.f10148k = this;
        }
        this.B.f6555e = this;
        in.swiggy.android.mndutils.databinding.b bVar = this.C;
        if (bVar != null) {
            bVar.f10148k = this;
        }
        this.D.f6555e = this;
        this.E.f6555e = this;
        in.swiggy.android.mxn.databinding.d2 d2Var = this.F;
        if (d2Var != null) {
            d2Var.f10148k = this;
        }
        this.G.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrX[10];
        this.N = linearLayout;
        linearLayout.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrX[8];
        this.O = frameLayout;
        frameLayout.setTag(null);
        this.H.setTag(null);
        in.swiggy.android.foodcommons.databinding.a aVar = this.I;
        if (aVar != null) {
            aVar.f10148k = this;
        }
        this.J.setTag(null);
        d1 d1Var = this.K;
        if (d1Var != null) {
            d1Var.f10148k = this;
        }
        s7 s7Var = this.L;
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
        this.A.J(lifecycleOwner);
        this.C.J(lifecycleOwner);
        this.F.J(lifecycleOwner);
        this.I.J(lifecycleOwner);
        this.K.J(lifecycleOwner);
        this.L.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.M = (in.swiggy.android.discovery.pageviewmodels.k) obj;
        synchronized (this) {
            this.Q |= 536870912;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:105:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:107:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:110:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:111:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:167:0x0287 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:168:0x0289  */
    /* JADX WARN: Code duplicated, block: B:170:0x0290  */
    /* JADX WARN: Code duplicated, block: B:173:0x0297  */
    /* JADX WARN: Code duplicated, block: B:174:0x029a  */
    /* JADX WARN: Code duplicated, block: B:176:0x029d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:177:0x029f  */
    /* JADX WARN: Code duplicated, block: B:178:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:180:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:181:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:183:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:222:0x0391 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:223:0x0393  */
    /* JADX WARN: Code duplicated, block: B:225:0x0398  */
    /* JADX WARN: Code duplicated, block: B:228:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:229:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:231:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:241:0x03db A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:242:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:244:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:247:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:248:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:252:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:254:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:256:0x0402  */
    /* JADX WARN: Code duplicated, block: B:259:0x0409  */
    /* JADX WARN: Code duplicated, block: B:260:0x040c  */
    /* JADX WARN: Code duplicated, block: B:262:0x040f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:263:0x0411  */
    /* JADX WARN: Code duplicated, block: B:266:0x044e  */
    /* JADX WARN: Code duplicated, block: B:267:0x0451  */
    /* JADX WARN: Code duplicated, block: B:287:0x04fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:288:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:289:0x0501  */
    /* JADX WARN: Code duplicated, block: B:291:0x0505  */
    /* JADX WARN: Code duplicated, block: B:294:0x050f  */
    /* JADX WARN: Code duplicated, block: B:296:0x0514  */
    /* JADX WARN: Code duplicated, block: B:299:0x051c  */
    /* JADX WARN: Code duplicated, block: B:300:0x0526  */
    /* JADX WARN: Code duplicated, block: B:302:0x052d  */
    /* JADX WARN: Code duplicated, block: B:306:0x0546 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:307:0x0548  */
    /* JADX WARN: Code duplicated, block: B:309:0x054c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:310:0x054e  */
    /* JADX WARN: Code duplicated, block: B:312:0x0553  */
    /* JADX WARN: Code duplicated, block: B:313:0x055b  */
    /* JADX WARN: Code duplicated, block: B:316:0x0565 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:317:0x0567  */
    /* JADX WARN: Code duplicated, block: B:318:0x056a  */
    /* JADX WARN: Code duplicated, block: B:320:0x056e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:321:0x0570  */
    /* JADX WARN: Code duplicated, block: B:322:0x0573  */
    /* JADX WARN: Code duplicated, block: B:323:0x0578  */
    /* JADX WARN: Code duplicated, block: B:326:0x0585  */
    /* JADX WARN: Code duplicated, block: B:328:0x058b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:329:0x058d  */
    /* JADX WARN: Code duplicated, block: B:332:0x0599  */
    /* JADX WARN: Code duplicated, block: B:334:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:337:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:338:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:339:0x05b2  */
    /* JADX WARN: Code duplicated, block: B:342:0x05ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:343:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:345:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:347:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:350:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:351:0x05db  */
    /* JADX WARN: Code duplicated, block: B:353:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:354:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:357:0x05ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:359:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:361:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:364:0x0605 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:366:0x0608  */
    /* JADX WARN: Code duplicated, block: B:368:0x060c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:369:0x060e  */
    /* JADX WARN: Code duplicated, block: B:370:0x0611  */
    /* JADX WARN: Code duplicated, block: B:371:0x0616  */
    /* JADX WARN: Code duplicated, block: B:374:0x061e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:375:0x0620  */
    /* JADX WARN: Code duplicated, block: B:378:0x062c  */
    /* JADX WARN: Code duplicated, block: B:380:0x0633  */
    /* JADX WARN: Code duplicated, block: B:383:0x063b  */
    /* JADX WARN: Code duplicated, block: B:386:0x0645 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:387:0x0647  */
    /* JADX WARN: Code duplicated, block: B:388:0x064a  */
    /* JADX WARN: Code duplicated, block: B:391:0x0652 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:392:0x0654  */
    /* JADX WARN: Code duplicated, block: B:393:0x0657  */
    /* JADX WARN: Code duplicated, block: B:396:0x065f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:397:0x0661  */
    /* JADX WARN: Code duplicated, block: B:398:0x0664  */
    /* JADX WARN: Code duplicated, block: B:401:0x066c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:402:0x066e  */
    /* JADX WARN: Code duplicated, block: B:404:0x0673  */
    /* JADX WARN: Code duplicated, block: B:406:0x0679  */
    /* JADX WARN: Code duplicated, block: B:409:0x0689 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:411:0x068c  */
    /* JADX WARN: Code duplicated, block: B:413:0x068f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:414:0x0691  */
    /* JADX WARN: Code duplicated, block: B:415:0x0694  */
    /* JADX WARN: Code duplicated, block: B:416:0x069c  */
    /* JADX WARN: Code duplicated, block: B:419:0x06b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:420:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:423:0x06c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:424:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:425:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:428:0x06cd  */
    /* JADX WARN: Code duplicated, block: B:430:0x06d4  */
    /* JADX WARN: Code duplicated, block: B:433:0x06db  */
    /* JADX WARN: Code duplicated, block: B:434:0x06e0  */
    /* JADX WARN: Code duplicated, block: B:436:0x06e4  */
    /* JADX WARN: Code duplicated, block: B:439:0x06f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:440:0x06f2  */
    /* JADX WARN: Code duplicated, block: B:442:0x06f9  */
    /* JADX WARN: Code duplicated, block: B:445:0x0700  */
    /* JADX WARN: Code duplicated, block: B:446:0x0703  */
    /* JADX WARN: Code duplicated, block: B:448:0x0706 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:449:0x0708  */
    /* JADX WARN: Code duplicated, block: B:450:0x070b  */
    /* JADX WARN: Code duplicated, block: B:451:0x070e  */
    /* JADX WARN: Code duplicated, block: B:454:0x071d  */
    /* JADX WARN: Code duplicated, block: B:456:0x0721  */
    /* JADX WARN: Code duplicated, block: B:458:0x0726  */
    /* JADX WARN: Code duplicated, block: B:461:0x072f  */
    /* JADX WARN: Code duplicated, block: B:462:0x0732  */
    /* JADX WARN: Code duplicated, block: B:465:0x0739  */
    /* JADX WARN: Code duplicated, block: B:467:0x073e  */
    /* JADX WARN: Code duplicated, block: B:470:0x074a  */
    /* JADX WARN: Code duplicated, block: B:472:0x074e  */
    /* JADX WARN: Code duplicated, block: B:474:0x0755  */
    /* JADX WARN: Code duplicated, block: B:477:0x075d  */
    /* JADX WARN: Code duplicated, block: B:478:0x0760  */
    /* JADX WARN: Code duplicated, block: B:481:0x0768 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:482:0x076a  */
    /* JADX WARN: Code duplicated, block: B:484:0x0774  */
    /* JADX WARN: Code duplicated, block: B:485:0x0777  */
    /* JADX WARN: Code duplicated, block: B:486:0x0781  */
    /* JADX WARN: Code duplicated, block: B:489:0x079a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:491:0x079d  */
    /* JADX WARN: Code duplicated, block: B:493:0x07a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:494:0x07a2  */
    /* JADX WARN: Code duplicated, block: B:495:0x07a5  */
    /* JADX WARN: Code duplicated, block: B:496:0x07aa  */
    /* JADX WARN: Code duplicated, block: B:499:0x07b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:501:0x07b4  */
    /* JADX WARN: Code duplicated, block: B:503:0x07bd  */
    /* JADX WARN: Code duplicated, block: B:506:0x07c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:507:0x07c8  */
    /* JADX WARN: Code duplicated, block: B:508:0x07cb  */
    /* JADX WARN: Code duplicated, block: B:510:0x07d0  */
    /* JADX WARN: Code duplicated, block: B:513:0x07d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:514:0x07da  */
    /* JADX WARN: Code duplicated, block: B:515:0x07dd  */
    /* JADX WARN: Code duplicated, block: B:517:0x07e6  */
    /* JADX WARN: Code duplicated, block: B:520:0x07ef  */
    /* JADX WARN: Code duplicated, block: B:522:0x07f3  */
    /* JADX WARN: Code duplicated, block: B:524:0x07fa  */
    /* JADX WARN: Code duplicated, block: B:527:0x0802  */
    /* JADX WARN: Code duplicated, block: B:530:0x080c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:531:0x080e  */
    /* JADX WARN: Code duplicated, block: B:532:0x0811  */
    /* JADX WARN: Code duplicated, block: B:534:0x0816  */
    /* JADX WARN: Code duplicated, block: B:537:0x0823 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:539:0x0826  */
    /* JADX WARN: Code duplicated, block: B:541:0x0829 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:542:0x082b  */
    /* JADX WARN: Code duplicated, block: B:543:0x082e  */
    /* JADX WARN: Code duplicated, block: B:544:0x0833  */
    /* JADX WARN: Code duplicated, block: B:547:0x083f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:548:0x0841  */
    /* JADX WARN: Code duplicated, block: B:550:0x0847  */
    /* JADX WARN: Code duplicated, block: B:553:0x084e  */
    /* JADX WARN: Code duplicated, block: B:554:0x0851  */
    /* JADX WARN: Code duplicated, block: B:557:0x0858  */
    /* JADX WARN: Code duplicated, block: B:559:0x085d  */
    /* JADX WARN: Code duplicated, block: B:562:0x0867 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:563:0x0869  */
    /* JADX WARN: Code duplicated, block: B:564:0x086b  */
    /* JADX WARN: Code duplicated, block: B:567:0x0872 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:569:0x0875  */
    /* JADX WARN: Code duplicated, block: B:572:0x0881 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:574:0x0884  */
    /* JADX WARN: Code duplicated, block: B:576:0x0887 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:577:0x0889  */
    /* JADX WARN: Code duplicated, block: B:578:0x088c  */
    /* JADX WARN: Code duplicated, block: B:579:0x0894  */
    /* JADX WARN: Code duplicated, block: B:582:0x089b  */
    /* JADX WARN: Code duplicated, block: B:584:0x089f  */
    /* JADX WARN: Code duplicated, block: B:585:0x08a2  */
    /* JADX WARN: Code duplicated, block: B:588:0x08a8  */
    /* JADX WARN: Code duplicated, block: B:590:0x08af  */
    /* JADX WARN: Code duplicated, block: B:593:0x08b7  */
    /* JADX WARN: Code duplicated, block: B:595:0x08c2  */
    /* JADX WARN: Code duplicated, block: B:598:0x08cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:599:0x08d1  */
    /* JADX WARN: Code duplicated, block: B:600:0x08d4  */
    /* JADX WARN: Code duplicated, block: B:602:0x08d9  */
    /* JADX WARN: Code duplicated, block: B:605:0x08e2  */
    /* JADX WARN: Code duplicated, block: B:607:0x08ea  */
    /* JADX WARN: Code duplicated, block: B:610:0x08fb  */
    /* JADX WARN: Code duplicated, block: B:613:0x090c  */
    /* JADX WARN: Code duplicated, block: B:618:0x0923  */
    /* JADX WARN: Code duplicated, block: B:621:0x092e  */
    /* JADX WARN: Code duplicated, block: B:623:0x0945  */
    /* JADX WARN: Code duplicated, block: B:626:0x095c  */
    /* JADX WARN: Code duplicated, block: B:630:0x098e  */
    /* JADX WARN: Code duplicated, block: B:632:0x0996  */
    /* JADX WARN: Code duplicated, block: B:633:0x09a2  */
    /* JADX WARN: Code duplicated, block: B:636:0x09ac  */
    /* JADX WARN: Code duplicated, block: B:639:0x09bf  */
    /* JADX WARN: Code duplicated, block: B:641:0x09c7  */
    /* JADX WARN: Code duplicated, block: B:642:0x09d5  */
    /* JADX WARN: Code duplicated, block: B:645:0x09e1  */
    /* JADX WARN: Code duplicated, block: B:648:0x09f0  */
    /* JADX WARN: Code duplicated, block: B:651:0x09ff  */
    /* JADX WARN: Code duplicated, block: B:653:0x0a07  */
    /* JADX WARN: Code duplicated, block: B:654:0x0a13  */
    /* JADX WARN: Code duplicated, block: B:657:0x0a1d  */
    /* JADX WARN: Code duplicated, block: B:660:0x0a30  */
    /* JADX WARN: Code duplicated, block: B:665:0x0a4d  */
    /* JADX WARN: Code duplicated, block: B:667:0x0a55  */
    /* JADX WARN: Code duplicated, block: B:668:0x0a61  */
    /* JADX WARN: Code duplicated, block: B:671:0x0a6b  */
    /* JADX WARN: Code duplicated, block: B:674:0x0a81  */
    /* JADX WARN: Code duplicated, block: B:677:0x0a8e  */
    /* JADX WARN: Code duplicated, block: B:680:0x0a9d  */
    /* JADX WARN: Code duplicated, block: B:683:0x0aaa  */
    /* JADX WARN: Code duplicated, block: B:686:0x0ab8  */
    /* JADX WARN: Code duplicated, block: B:689:0x0acc  */
    /* JADX WARN: Code duplicated, block: B:692:0x0adc  */
    /* JADX WARN: Code duplicated, block: B:695:0x0ae9  */
    /* JADX WARN: Code duplicated, block: B:698:0x0af6  */
    /* JADX WARN: Code duplicated, block: B:701:0x0b25  */
    /* JADX WARN: Code duplicated, block: B:704:0x0b30  */
    /* JADX WARN: Code duplicated, block: B:707:0x0b3b  */
    /* JADX WARN: Code duplicated, block: B:710:0x0b46  */
    /* JADX WARN: Code duplicated, block: B:717:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x0171 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x0173  */
    /* JADX WARN: Code duplicated, block: B:82:0x0176  */
    /* JADX WARN: Code duplicated, block: B:85:0x017e  */
    /* JADX WARN: Code duplicated, block: B:86:0x0181  */
    /* JADX WARN: Code duplicated, block: B:89:0x0188 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x018a  */
    /* JADX WARN: Code duplicated, block: B:92:0x018f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0198  */
    /* JADX WARN: Code duplicated, block: B:96:0x019f  */
    /* JADX WARN: Code duplicated, block: B:98:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:99:0x01a4  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        boolean z;
        in.swiggy.android.viewmodelfactoryutils.d dVar;
        androidx.databinding.n nVar;
        int i2;
        in.swiggy.android.discovery.backToTop.c cVar;
        int i3;
        boolean z2;
        in.swiggy.android.clusterwidget.k kVar;
        int i4;
        androidx.recyclerview.widget.i1 i1VarB5;
        in.swiggy.android.mxn.instamart.pathways.e eVar;
        int i5;
        p0 p0Var;
        in.swiggy.android.discovery.usecases.b2 b2VarY4;
        boolean z3;
        boolean z4;
        in.swiggy.android.discovery.usecases.o0 o0Var;
        in.swiggy.android.discovery.usecases.y yVarS4;
        in.swiggy.android.discovery.usecases.t1 t1VarW4;
        in.swiggy.android.doutils.viewmodels.b bVar;
        ObservableBoolean observableBoolean;
        boolean z5;
        int iIntValue;
        boolean z6;
        boolean z7;
        in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b c0105b;
        boolean z8;
        ObservableBoolean observableBoolean2;
        int i6;
        boolean z9;
        int i7;
        in.swiggy.android.discovery.usecases.o0 o0VarT4;
        ObservableBoolean observableBoolean3;
        boolean z10;
        boolean z11;
        long j7;
        long j8;
        boolean z12;
        in.swiggy.android.discovery.usecases.y yVar;
        boolean z13;
        boolean z14;
        long j9;
        boolean z15;
        long j10;
        boolean z16;
        androidx.databinding.n nVar2;
        in.swiggy.android.discovery.usecases.o0 o0Var2;
        boolean z17;
        boolean z18;
        boolean z19;
        ObservableBoolean observableBoolean4;
        ObservableBoolean observableBoolean5;
        boolean z20;
        boolean z21;
        long j11;
        boolean z22;
        boolean z23;
        boolean z24;
        boolean z25;
        long j12;
        boolean z26;
        boolean z27;
        boolean z28;
        long j13;
        in.swiggy.android.doutils.viewmodels.b bVar2;
        boolean z29;
        long j14;
        boolean z30;
        boolean z31;
        androidx.databinding.z zVar;
        androidx.databinding.z zVar2;
        androidx.databinding.z zVar3;
        androidx.databinding.z zVar4;
        boolean z32;
        boolean z33;
        androidx.databinding.n nVar3;
        int i8;
        boolean z34;
        boolean z35;
        in.swiggy.android.doutils.viewmodels.b bVar3;
        ObservableBoolean observableBoolean6;
        ObservableBoolean observableBoolean7;
        ObservableBoolean observableBoolean8;
        boolean z36;
        boolean z37;
        in.swiggy.android.discovery.usecases.o0 o0Var3;
        ObservableBoolean observableBoolean9;
        boolean z38;
        long j15;
        ObservableBoolean observableBoolean10;
        boolean z39;
        boolean z40;
        ObservableBoolean observableBoolean11;
        boolean z41;
        ObservableBoolean observableBoolean12;
        in.swiggy.android.doutils.viewmodels.b bVar4;
        in.swiggy.android.doutils.viewmodels.b bVar5;
        in.swiggy.android.discovery.usecases.o0 o0Var4;
        ObservableBoolean observableBoolean13;
        long j16;
        ObservableBoolean observableBooleanH4;
        boolean z42;
        ObservableBoolean observableBoolean14;
        in.swiggy.android.discovery.usecases.y yVar2;
        boolean z43;
        ObservableBoolean observableBoolean15;
        long j17;
        ObservableBoolean observableBoolean16;
        in.swiggy.android.discovery.usecases.t1 t1Var;
        ObservableBoolean observableBoolean17;
        boolean z44;
        int i9;
        boolean z45;
        in.swiggy.android.discovery.usecases.o0 o0Var5;
        boolean z46;
        in.swiggy.android.discovery.backToTop.c cVar2;
        boolean z47;
        in.swiggy.android.discovery.backToTop.c cVar3;
        int i10;
        long j18;
        ObservableBoolean observableBoolean18;
        boolean z48;
        ObservableInt observableInt;
        int i11;
        int i12;
        int i13;
        ObservableInt observableInt2;
        int i14;
        ObservableField observableField;
        ObservableBoolean observableBoolean19;
        p0 p0Var2;
        in.swiggy.android.viewmodelfactoryutils.d dVarC;
        in.swiggy.android.doutils.viewmodels.b bVar6;
        long j19;
        in.swiggy.android.mxn.instamart.pathways.e eVar2;
        int iIntValue2;
        boolean z49;
        in.swiggy.android.discovery.usecases.t1 t1VarW5;
        boolean z50;
        boolean z51;
        long j20;
        ObservableBoolean observableBoolean20;
        boolean z52;
        long j21;
        androidx.databinding.n nVarM4;
        long j22;
        ObservableBoolean observableBoolean21;
        boolean z53;
        int i15;
        boolean z54;
        boolean z55;
        in.swiggy.android.clusterwidget.k kVar2;
        in.swiggy.android.clusterwidget.k kVar3;
        ObservableField observableField2;
        ObservableField observableField3;
        ObservableBoolean observableBoolean22;
        in.swiggy.android.viewmodelfactoryutils.error.j jVarN4;
        synchronized (this) {
            j2 = this.Q;
            this.Q = 0L;
        }
        in.swiggy.android.discovery.pageviewmodels.k kVar4 = this.M;
        long j23 = 2112610267 & j2;
        float fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j23 != 0) {
            if ((j2 & 1610612736) == 0 || kVar4 == null) {
                i1VarB5 = null;
                yVarS4 = null;
            } else {
                i1VarB5 = kVar4.B5();
                yVarS4 = kVar4.s4();
            }
            long j24 = j2 & 1879049088;
            if (j24 != 0) {
                b2VarY4 = kVar4 != null ? kVar4.Y4() : null;
                j3 = 1610613760;
                ObservableBoolean observableBoolean23 = b2VarY4 != null ? b2VarY4.f42791l : null;
                j4 = 1610612737;
                R(7, observableBoolean23);
                z7 = observableBoolean23 != null ? observableBoolean23.b : false;
                if (j24 != 0) {
                    j2 = z7 ? j2 | 4503599627370496L : j2 | 2251799813685248L;
                }
            } else {
                j3 = 1610613760;
                j4 = 1610612737;
                b2VarY4 = null;
                z7 = false;
            }
            if ((j2 & 1610678280) == 0) {
                i9 = 0;
            } else {
                ObservableInt observableInt3 = kVar4 != null ? kVar4.Y3 : null;
                R(3, observableInt3);
                if (observableInt3 != null) {
                    i9 = observableInt3.b;
                } else {
                    i9 = 0;
                }
            }
            if ((j2 & 2087342610) != 0) {
                in.swiggy.android.discovery.usecases.o0 o0VarT5 = kVar4 != null ? kVar4.t4() : null;
                long j25 = j2 & 1610612736;
                if (j25 != 0) {
                    if (o0VarT5 != null) {
                        jVarN4 = o0VarT5.n4();
                        j5 = 1635778560;
                        bVar6 = o0VarT5.X2;
                        p0Var2 = this.P;
                        if (p0Var2 == null) {
                            p0Var2 = new p0(2);
                            this.P = p0Var2;
                        }
                        p0Var2.b = o0VarT5;
                    } else {
                        j5 = 1635778560;
                        p0Var2 = null;
                        bVar6 = null;
                        jVarN4 = null;
                    }
                    dVarC = jVarN4 != null ? jVarN4.c() : null;
                } else {
                    j5 = 1635778560;
                    p0Var2 = null;
                    dVarC = null;
                    bVar6 = null;
                }
                if ((j2 & 1744977936) != 0) {
                    t1VarW5 = o0VarT5 != null ? o0VarT5.w4() : null;
                    if (j25 == 0 || t1VarW5 == null) {
                        eVar2 = null;
                        iIntValue2 = 0;
                    } else {
                        eVar2 = (in.swiggy.android.mxn.instamart.pathways.e) t1VarW5.I.getF87262a();
                        iIntValue2 = ((Number) t1VarW5.H.getF87262a()).intValue();
                    }
                    if ((j2 & 1610612752) != 0) {
                        ObservableBoolean observableBoolean24 = t1VarW5 != null ? t1VarW5.E : null;
                        j19 = j2;
                        R(4, observableBoolean24);
                        z54 = observableBoolean24 != null ? observableBoolean24.b : false;
                        if ((j19 & 1610629120) == 0) {
                            z55 = false;
                        } else {
                            if (t1VarW5 != null) {
                                observableBoolean22 = t1VarW5.C;
                            } else {
                                observableBoolean22 = null;
                            }
                            R(14, observableBoolean22);
                            if (observableBoolean22 != null) {
                                z55 = observableBoolean22.b;
                            } else {
                                z55 = false;
                            }
                        }
                        if ((j19 & 1610743808) != 0) {
                            if (t1VarW5 != null) {
                                observableField3 = t1VarW5.z;
                            } else {
                                observableField3 = null;
                            }
                            z50 = z55;
                            R(17, observableField3);
                            if (observableField3 != null) {
                                kVar2 = (in.swiggy.android.clusterwidget.k) observableField3.e();
                            } else {
                                kVar2 = null;
                            }
                            z49 = kVar2 != null;
                            if ((j19 & 1744830464) != 0) {
                                kVar3 = kVar2;
                                if (t1VarW5 != null) {
                                    observableField2 = t1VarW5.O;
                                } else {
                                    observableField2 = null;
                                }
                                z51 = z54;
                                R(27, observableField2);
                                if (observableField2 != null) {
                                    c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField2.e();
                                    kVar = kVar3;
                                }
                            } else {
                                kVar3 = kVar2;
                                z51 = z54;
                            }
                            kVar = kVar3;
                            c0105b = null;
                        } else {
                            z50 = z55;
                            kVar2 = null;
                        }
                        if ((j19 & 1744830464) != 0) {
                            kVar3 = kVar2;
                            if (t1VarW5 != null) {
                                observableField2 = t1VarW5.O;
                            } else {
                                observableField2 = null;
                            }
                            z51 = z54;
                            R(27, observableField2);
                            if (observableField2 != null) {
                                c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField2.e();
                                kVar = kVar3;
                            }
                        } else {
                            kVar3 = kVar2;
                            z51 = z54;
                        }
                        kVar = kVar3;
                        c0105b = null;
                    } else {
                        j19 = j2;
                    }
                    if ((j19 & 1610629120) == 0) {
                        z55 = false;
                    } else {
                        if (t1VarW5 != null) {
                            observableBoolean22 = t1VarW5.C;
                        } else {
                            observableBoolean22 = null;
                        }
                        R(14, observableBoolean22);
                        if (observableBoolean22 != null) {
                            z55 = observableBoolean22.b;
                        } else {
                            z55 = false;
                        }
                    }
                    if ((j19 & 1610743808) != 0) {
                        if (t1VarW5 != null) {
                            observableField3 = t1VarW5.z;
                        } else {
                            observableField3 = null;
                        }
                        z50 = z55;
                        R(17, observableField3);
                        if (observableField3 != null) {
                            kVar2 = (in.swiggy.android.clusterwidget.k) observableField3.e();
                        } else {
                            kVar2 = null;
                        }
                        if (kVar2 != null) {
                        }
                        if ((j19 & 1744830464) != 0) {
                            kVar3 = kVar2;
                            if (t1VarW5 != null) {
                                observableField2 = t1VarW5.O;
                            } else {
                                observableField2 = null;
                            }
                            z51 = z54;
                            R(27, observableField2);
                            if (observableField2 != null) {
                                c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField2.e();
                                kVar = kVar3;
                            }
                        } else {
                            kVar3 = kVar2;
                            z51 = z54;
                        }
                        kVar = kVar3;
                        c0105b = null;
                    } else {
                        z50 = z55;
                        kVar2 = null;
                    }
                    if ((j19 & 1744830464) != 0) {
                        kVar3 = kVar2;
                        if (t1VarW5 != null) {
                            observableField2 = t1VarW5.O;
                        } else {
                            observableField2 = null;
                        }
                        z51 = z54;
                        R(27, observableField2);
                        if (observableField2 != null) {
                            c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField2.e();
                            kVar = kVar3;
                        }
                    } else {
                        kVar3 = kVar2;
                        z51 = z54;
                    }
                    kVar = kVar3;
                    c0105b = null;
                } else {
                    j19 = j2;
                    kVar = null;
                    c0105b = null;
                    eVar2 = null;
                    iIntValue2 = 0;
                    z49 = false;
                    t1VarW5 = null;
                    z50 = false;
                    z51 = false;
                }
                if ((j19 & 1681920514) != 0) {
                    ObservableBoolean observableBoolean25 = o0VarT5 != null ? o0VarT5.W2 : null;
                    R(9, observableBoolean25);
                    boolean z56 = observableBoolean25 != null ? observableBoolean25.b : false;
                    if ((j19 & 1681916418) != 0) {
                        j19 = z56 ? j19 | 4294967296L : j19 | 2147483648L;
                    }
                    if ((j19 & 1677722112) != 0) {
                        j19 = z56 ? j19 | 17179869184L : j19 | 8589934592L;
                    }
                    if ((j19 & 1614811650) != 0) {
                        j19 = z56 ? j19 | 17592186044416L : j19 | 8796093022208L;
                    }
                    if ((j19 & 1610617344) != 0) {
                        j19 = z56 ? j19 | 288230376151711744L : j19 | 144115188075855872L;
                    }
                    long j26 = j19;
                    observableBoolean20 = observableBoolean25;
                    z52 = z56;
                    j20 = j26;
                } else {
                    j20 = j19;
                    observableBoolean20 = null;
                    z52 = false;
                }
                if ((j20 & 1611137024) != 0) {
                    if (o0VarT5 != null) {
                        long j27 = j20;
                        nVarM4 = o0VarT5.m4();
                        j21 = j27;
                    } else {
                        j21 = j20;
                        nVarM4 = null;
                    }
                    R(19, nVarM4);
                } else {
                    j21 = j20;
                    nVarM4 = null;
                }
                if ((j21 & 1612709888) != 0) {
                    ObservableBoolean observableBoolean26 = o0VarT5 != null ? o0VarT5.g3 : null;
                    nVar = nVarM4;
                    R(21, observableBoolean26);
                    boolean z57 = observableBoolean26 != null ? observableBoolean26.b : false;
                    j22 = j21 & 1879048192;
                    z2 = z57;
                    if (j22 != 0) {
                        if (o0VarT5 != null) {
                            observableBoolean21 = o0VarT5.i3;
                        } else {
                            observableBoolean21 = null;
                        }
                        R(28, observableBoolean21);
                        if (observableBoolean21 != null) {
                            z53 = observableBoolean21.b;
                        } else {
                            z53 = false;
                        }
                        if (j22 != 0) {
                            if (z53) {
                                j21 |= 281474976710656L;
                            } else {
                                j21 |= 140737488355328L;
                            }
                        }
                        if (z53) {
                            i15 = 0;
                        } else {
                            i15 = 4;
                        }
                        in.swiggy.android.mxn.instamart.pathways.e eVar3 = eVar2;
                        observableBoolean2 = observableBoolean21;
                        int i16 = iIntValue2;
                        z45 = z53;
                        j2 = j21;
                        z46 = z50;
                        z9 = z51;
                        z5 = z52;
                        i4 = i15;
                        bVar = bVar6;
                        observableBoolean = observableBoolean20;
                        o0Var5 = o0VarT5;
                        t1VarW4 = t1VarW5;
                        z = z49;
                        dVar = dVarC;
                        i5 = i16;
                        p0Var = p0Var2;
                        eVar = eVar3;
                    } else {
                        observableBoolean = observableBoolean20;
                        j2 = j21;
                        t1VarW4 = t1VarW5;
                        z46 = z50;
                        z9 = z51;
                        i4 = 0;
                        dVar = dVarC;
                        z5 = z52;
                        p0Var = p0Var2;
                        bVar = bVar6;
                        eVar = eVar2;
                        o0Var5 = o0VarT5;
                        observableBoolean2 = null;
                        z = z49;
                        i5 = iIntValue2;
                        z45 = false;
                    }
                } else {
                    nVar = nVarM4;
                }
                j22 = j21 & 1879048192;
                z2 = z57;
                if (j22 != 0) {
                    if (o0VarT5 != null) {
                        observableBoolean21 = o0VarT5.i3;
                    } else {
                        observableBoolean21 = null;
                    }
                    R(28, observableBoolean21);
                    if (observableBoolean21 != null) {
                        z53 = observableBoolean21.b;
                    } else {
                        z53 = false;
                    }
                    if (j22 != 0) {
                        if (z53) {
                            j21 |= 281474976710656L;
                        } else {
                            j21 |= 140737488355328L;
                        }
                    }
                    if (z53) {
                        i15 = 0;
                    } else {
                        i15 = 4;
                    }
                    in.swiggy.android.mxn.instamart.pathways.e eVar4 = eVar2;
                    observableBoolean2 = observableBoolean21;
                    int i17 = iIntValue2;
                    z45 = z53;
                    j2 = j21;
                    z46 = z50;
                    z9 = z51;
                    z5 = z52;
                    i4 = i15;
                    bVar = bVar6;
                    observableBoolean = observableBoolean20;
                    o0Var5 = o0VarT5;
                    t1VarW4 = t1VarW5;
                    z = z49;
                    dVar = dVarC;
                    i5 = i17;
                    p0Var = p0Var2;
                    eVar = eVar4;
                } else {
                    observableBoolean = observableBoolean20;
                    j2 = j21;
                    t1VarW4 = t1VarW5;
                    z46 = z50;
                    z9 = z51;
                    i4 = 0;
                    dVar = dVarC;
                    z5 = z52;
                    p0Var = p0Var2;
                    bVar = bVar6;
                    eVar = eVar2;
                    o0Var5 = o0VarT5;
                    observableBoolean2 = null;
                    z = z49;
                    i5 = iIntValue2;
                    z45 = false;
                }
            } else {
                j5 = 1635778560;
                observableBoolean2 = null;
                z45 = false;
                eVar = null;
                i5 = 0;
                p0Var = null;
                z = false;
                dVar = null;
                o0Var5 = null;
                t1VarW4 = null;
                bVar = null;
                observableBoolean = null;
                z5 = false;
                kVar = null;
                i4 = 0;
                c0105b = null;
                z46 = false;
                z9 = false;
                nVar = null;
                z2 = false;
            }
            if ((j2 & j5) != 0) {
                in.swiggy.android.discovery.backToTop.c cVarF4 = kVar4 != null ? kVar4.f4() : null;
                if (cVarF4 != null) {
                    ObservableBoolean observableBoolean27 = cVarF4.n;
                    observableField = cVarF4.f41651i;
                    observableBoolean19 = observableBoolean27;
                } else {
                    observableField = null;
                    observableBoolean19 = null;
                }
                R(23, observableBoolean19);
                R(24, observableField);
                z47 = observableBoolean19 != null ? observableBoolean19.b : false;
                fD = androidx.databinding.z.D(observableField != null ? (Float) observableField.e() : null);
                cVar2 = cVarF4;
            } else {
                j2 = j2;
                cVar2 = null;
                z47 = false;
            }
            if ((j2 & 1610678281) != 0) {
                in.swiggy.android.discovery.pageviewmodels.f0 f0Var = kVar4 != null ? kVar4.f42250l : null;
                if ((j2 & j4) != 0) {
                    cVar3 = cVar2;
                    ObservableInt observableInt4 = f0Var != null ? f0Var.n : null;
                    z8 = z47;
                    i11 = 0;
                    R(0, observableInt4);
                    if (observableInt4 != null) {
                        i12 = observableInt4.b;
                    }
                    if ((j2 & 1610678280) != 0) {
                        if (f0Var != null) {
                            observableInt2 = f0Var.o;
                        } else {
                            observableInt2 = null;
                        }
                        R(16, observableInt2);
                        if (observableInt2 != null) {
                            i14 = observableInt2.b;
                        } else {
                            i14 = 0;
                        }
                        i13 = i14 + i9;
                    } else {
                        i13 = 0;
                    }
                    if ((j2 & 1610612736) != 0 || f0Var == null) {
                        i3 = i13;
                        i10 = i12;
                    } else {
                        iIntValue = ((Number) f0Var.t.getF87262a()).intValue() + f0Var.f42209d.a();
                        i3 = i13;
                        i10 = i12;
                    }
                    if ((j2 & j3) != 0) {
                        if (kVar4 != null) {
                            observableInt = kVar4.S2;
                        } else {
                            observableInt = null;
                        }
                        i2 = i10;
                        R(10, observableInt);
                        i6 = observableInt != null ? observableInt.b : 0;
                        j18 = j2 & 1610647616;
                        if (j18 != 0) {
                            if (kVar4 != null) {
                                observableBoolean18 = kVar4.W3;
                            } else {
                                observableBoolean18 = null;
                            }
                            R(11, observableBoolean18);
                            if (observableBoolean18 != null) {
                                z48 = observableBoolean18.b;
                            } else {
                                z48 = false;
                            }
                            if (j18 != 0) {
                                if (z48) {
                                    j2 |= FileUtils.ONE_TB;
                                } else {
                                    j2 |= 549755813888L;
                                }
                            }
                            z4 = z48;
                            j6 = j2;
                        } else {
                            j6 = j2;
                            z4 = false;
                        }
                        o0Var = o0Var5;
                        z3 = z46;
                        z6 = z45;
                        cVar = cVar3;
                    } else {
                        i2 = i10;
                    }
                    j18 = j2 & 1610647616;
                    if (j18 != 0) {
                        if (kVar4 != null) {
                            observableBoolean18 = kVar4.W3;
                        } else {
                            observableBoolean18 = null;
                        }
                        R(11, observableBoolean18);
                        if (observableBoolean18 != null) {
                            z48 = observableBoolean18.b;
                        } else {
                            z48 = false;
                        }
                        if (j18 != 0) {
                            if (z48) {
                                j2 |= FileUtils.ONE_TB;
                            } else {
                                j2 |= 549755813888L;
                            }
                        }
                        z4 = z48;
                        j6 = j2;
                    } else {
                        j6 = j2;
                        z4 = false;
                    }
                    o0Var = o0Var5;
                    z3 = z46;
                    z6 = z45;
                    cVar = cVar3;
                } else {
                    cVar3 = cVar2;
                    z8 = z47;
                    i11 = 0;
                }
                i12 = i11;
                if ((j2 & 1610678280) != 0) {
                    if (f0Var != null) {
                        observableInt2 = f0Var.o;
                    } else {
                        observableInt2 = null;
                    }
                    R(16, observableInt2);
                    if (observableInt2 != null) {
                        i14 = observableInt2.b;
                    } else {
                        i14 = 0;
                    }
                    i13 = i14 + i9;
                } else {
                    i13 = 0;
                }
                if ((j2 & 1610612736) != 0) {
                }
                i3 = i13;
                i10 = i12;
            } else {
                cVar3 = cVar2;
                z8 = z47;
                i10 = 0;
                i3 = 0;
            }
            iIntValue = 0;
            if ((j2 & j3) != 0) {
                if (kVar4 != null) {
                    observableInt = kVar4.S2;
                } else {
                    observableInt = null;
                }
                i2 = i10;
                R(10, observableInt);
                if (observableInt != null) {
                }
                j18 = j2 & 1610647616;
                if (j18 != 0) {
                    if (kVar4 != null) {
                        observableBoolean18 = kVar4.W3;
                    } else {
                        observableBoolean18 = null;
                    }
                    R(11, observableBoolean18);
                    if (observableBoolean18 != null) {
                        z48 = observableBoolean18.b;
                    } else {
                        z48 = false;
                    }
                    if (j18 != 0) {
                        if (z48) {
                            j2 |= FileUtils.ONE_TB;
                        } else {
                            j2 |= 549755813888L;
                        }
                    }
                    z4 = z48;
                    j6 = j2;
                } else {
                    j6 = j2;
                    z4 = false;
                }
                o0Var = o0Var5;
                z3 = z46;
                z6 = z45;
                cVar = cVar3;
            } else {
                i2 = i10;
            }
            j18 = j2 & 1610647616;
            if (j18 != 0) {
                if (kVar4 != null) {
                    observableBoolean18 = kVar4.W3;
                } else {
                    observableBoolean18 = null;
                }
                R(11, observableBoolean18);
                if (observableBoolean18 != null) {
                    z48 = observableBoolean18.b;
                } else {
                    z48 = false;
                }
                if (j18 != 0) {
                    if (z48) {
                        j2 |= FileUtils.ONE_TB;
                    } else {
                        j2 |= 549755813888L;
                    }
                }
                z4 = z48;
                j6 = j2;
            } else {
                j6 = j2;
                z4 = false;
            }
            o0Var = o0Var5;
            z3 = z46;
            z6 = z45;
            cVar = cVar3;
        } else {
            kVar4 = kVar4;
            j3 = 1610613760;
            j4 = 1610612737;
            j5 = 1635778560;
            j6 = j2;
            fD = 0.0f;
            z = false;
            dVar = null;
            nVar = null;
            i2 = 0;
            cVar = null;
            i3 = 0;
            z2 = false;
            kVar = null;
            i4 = 0;
            i1VarB5 = null;
            eVar = null;
            i5 = 0;
            p0Var = null;
            b2VarY4 = null;
            z3 = false;
            z4 = false;
            o0Var = null;
            yVarS4 = null;
            t1VarW4 = null;
            bVar = null;
            observableBoolean = null;
            z5 = false;
            iIntValue = 0;
            z6 = false;
            z7 = false;
            c0105b = null;
            z8 = false;
            observableBoolean2 = null;
            i6 = 0;
            z9 = false;
        }
        int i18 = i4;
        if ((j6 & 4504149383184384L) != 0) {
            if ((j6 & 4503599627370496L) != 0) {
                if (kVar4 != null) {
                    yVarS4 = kVar4.s4();
                }
                in.swiggy.android.discovery.usecases.y yVar3 = yVarS4;
                i7 = i3;
                observableBoolean3 = yVar3 != null ? yVar3.y1 : null;
                yVarS4 = yVar3;
                R(8, observableBoolean3);
                z10 = observableBoolean3 != null ? observableBoolean3.b : false;
                if ((j6 & 549755813888L) != 0) {
                    if (kVar4 != null) {
                        o0VarT4 = kVar4.t4();
                    } else {
                        o0VarT4 = o0Var;
                    }
                    if (o0VarT4 != null) {
                        t1VarW4 = o0VarT4.w4();
                    }
                    observableBoolean16 = observableBoolean3;
                    t1Var = t1VarW4;
                    if (t1Var != null) {
                        observableBoolean17 = t1Var.B;
                    } else {
                        observableBoolean17 = null;
                    }
                    z44 = z10;
                    R(6, observableBoolean17);
                    if (observableBoolean17 != null) {
                        z11 = observableBoolean17.b;
                        observableBoolean3 = observableBoolean16;
                        z10 = z44;
                    } else {
                        observableBoolean3 = observableBoolean16;
                        z10 = z44;
                    }
                    j7 = j6 & 1610647616;
                    if (j7 != 0) {
                        if (z4) {
                            z11 = true;
                        }
                        if (j7 != 0) {
                            if (z11) {
                                j17 = j6 | 274877906944L;
                            } else {
                                j17 = j6 | 137438953472L;
                            }
                            j6 = j17;
                        }
                    } else {
                        z11 = false;
                    }
                    j8 = j6 & 1879049088;
                    if (j8 != 0) {
                        if (z7) {
                            z12 = z10;
                        } else {
                            z12 = false;
                        }
                        if (j8 != 0) {
                            if (z12) {
                                j6 |= FileUtils.ONE_PB;
                            } else {
                                j6 |= 562949953421312L;
                            }
                        }
                    } else {
                        z12 = false;
                    }
                    if ((j6 & 1126174784749568L) != 0) {
                        if ((j6 & FileUtils.ONE_PB) != 0) {
                            if (kVar4 != null) {
                                yVarS4 = kVar4.s4();
                            }
                            observableBoolean14 = observableBoolean3;
                            yVar2 = yVarS4;
                            z43 = z10;
                            if (yVar2 != null) {
                                observableBoolean15 = yVar2.y1;
                            } else {
                                observableBoolean15 = observableBoolean14;
                            }
                            R(8, observableBoolean15);
                            if (observableBoolean15 != null) {
                                z10 = observableBoolean15.b;
                                yVarS4 = yVar2;
                            } else {
                                yVarS4 = yVar2;
                                z10 = z43;
                            }
                        }
                        if ((j6 & 274877906944L) != 0) {
                            if (kVar4 != null) {
                                o0VarT4 = kVar4.t4();
                            }
                            if (o0VarT4 != null) {
                                observableBooleanH4 = o0VarT4.h4();
                            } else {
                                observableBooleanH4 = null;
                            }
                            z42 = z10;
                            R(15, observableBooleanH4);
                            if (observableBooleanH4 != null) {
                                z10 = z42;
                                z13 = observableBooleanH4.b;
                                yVar = yVarS4;
                            } else {
                                z10 = z42;
                            }
                            if ((j6 & 1610647616) != 0) {
                                if (!z11) {
                                    z13 = false;
                                }
                                z14 = z13;
                            } else {
                                z14 = false;
                            }
                            j9 = j6 & 1879049088;
                            if (j9 != 0) {
                                if (!z12) {
                                    z10 = false;
                                }
                                if (j9 != 0) {
                                    if (z10) {
                                        j6 |= 18014398509481984L;
                                    } else {
                                        j6 |= 9007199254740992L;
                                    }
                                }
                            } else {
                                z10 = false;
                            }
                            if ((j6 & 18014398509481984L) != 0) {
                                if (kVar4 != null) {
                                    o0VarT4 = kVar4.t4();
                                }
                                o0Var4 = o0VarT4;
                                if (o0Var4 != null) {
                                    observableBoolean13 = o0Var4.W2;
                                } else {
                                    observableBoolean13 = observableBoolean;
                                }
                                o0VarT4 = o0Var4;
                                R(9, observableBoolean13);
                                if (observableBoolean13 != null) {
                                    z5 = observableBoolean13.b;
                                }
                                if ((j6 & 1681916418) != 0) {
                                    if (z5) {
                                        j6 |= 4294967296L;
                                    } else {
                                        j6 |= 2147483648L;
                                    }
                                }
                                if ((j6 & 1677722112) != 0) {
                                    if (z5) {
                                        j6 |= 17179869184L;
                                    } else {
                                        j6 |= 8589934592L;
                                    }
                                }
                                if ((j6 & 1614811650) != 0) {
                                    if (z5) {
                                        j6 |= 17592186044416L;
                                    } else {
                                        j6 |= 8796093022208L;
                                    }
                                }
                                if ((j6 & 1610617344) != 0) {
                                    if (z5) {
                                        j16 = j6 | 288230376151711744L;
                                    } else {
                                        j16 = j6 | 144115188075855872L;
                                    }
                                    j6 = j16;
                                }
                                z15 = !z5;
                            } else {
                                z15 = false;
                            }
                            j10 = j6 & 1879049088;
                            if (j10 != 0) {
                                if (!z10) {
                                    z15 = false;
                                }
                                if (j10 != 0) {
                                    if (z15) {
                                        j6 |= 68719476736L;
                                    } else {
                                        j6 |= 34359738368L;
                                    }
                                }
                            } else {
                                z15 = false;
                            }
                            z16 = z15;
                            if ((j6 & 288248058532069376L) != 0) {
                                if (kVar4 != null) {
                                    o0VarT4 = kVar4.t4();
                                }
                                o0Var3 = o0VarT4;
                                if ((j6 & 288230376151711744L) != 0) {
                                    if (o0Var3 != null) {
                                        bVar4 = o0Var3.X2;
                                    } else {
                                        bVar4 = bVar;
                                    }
                                    nVar2 = nVar;
                                    if (bVar4 != null) {
                                        observableBoolean9 = bVar4.f47379d;
                                    } else {
                                        observableBoolean9 = null;
                                    }
                                    bVar5 = bVar4;
                                    R(12, observableBoolean9);
                                    if (observableBoolean9 != null) {
                                        z38 = observableBoolean9.b;
                                        bVar = bVar5;
                                    } else {
                                        bVar = bVar5;
                                    }
                                    j15 = j6 & 17592186044416L;
                                    observableBoolean5 = observableBoolean9;
                                    if (j15 != 0) {
                                        if (o0Var3 != null) {
                                            observableBoolean10 = o0Var3.q4;
                                        } else {
                                            observableBoolean10 = null;
                                        }
                                        z20 = z38;
                                        R(22, observableBoolean10);
                                        if (observableBoolean10 != null) {
                                            z39 = observableBoolean10.b;
                                        } else {
                                            z39 = false;
                                        }
                                        if (j15 != 0) {
                                            if (z39) {
                                                j6 |= 4398046511104L;
                                            } else {
                                                j6 |= 2199023255552L;
                                            }
                                        }
                                    } else {
                                        z20 = z38;
                                        observableBoolean10 = null;
                                        z39 = false;
                                    }
                                    if ((j6 & 21474836480L) != 0) {
                                        observableBoolean4 = observableBoolean10;
                                        if (o0Var3 != null) {
                                            observableBoolean12 = o0Var3.x4;
                                        } else {
                                            observableBoolean12 = null;
                                        }
                                        z21 = z39;
                                        R(26, observableBoolean12);
                                        if (observableBoolean12 != null) {
                                            z40 = observableBoolean12.b;
                                        } else {
                                            z40 = false;
                                        }
                                        z18 = (j6 & 4294967296L) != 0 ? !z40 : false;
                                        if ((j6 & 68719476736L) != 0) {
                                            boolean z58 = z40;
                                            if (o0Var3 != null) {
                                                observableBoolean11 = o0Var3.i3;
                                            } else {
                                                observableBoolean11 = observableBoolean2;
                                            }
                                            boolean z59 = z18;
                                            R(28, observableBoolean11);
                                            if (observableBoolean11 != null) {
                                                z41 = observableBoolean11.b;
                                            } else {
                                                z41 = z6;
                                            }
                                            if ((j6 & 1879048192) != 0) {
                                                if (z41) {
                                                    j6 |= 281474976710656L;
                                                } else {
                                                    j6 |= 140737488355328L;
                                                }
                                            }
                                            z17 = z41;
                                            o0Var2 = o0Var3;
                                            z19 = z58;
                                            z18 = z59;
                                        } else {
                                            boolean z60 = z40;
                                            o0Var2 = o0Var3;
                                            z19 = z60;
                                            z17 = z6;
                                        }
                                    } else {
                                        observableBoolean4 = observableBoolean10;
                                        z21 = z39;
                                        z40 = false;
                                    }
                                    if ((j6 & 68719476736L) != 0) {
                                        boolean z510 = z40;
                                        if (o0Var3 != null) {
                                            observableBoolean11 = o0Var3.i3;
                                        } else {
                                            observableBoolean11 = observableBoolean2;
                                        }
                                        boolean z511 = z18;
                                        R(28, observableBoolean11);
                                        if (observableBoolean11 != null) {
                                            z41 = observableBoolean11.b;
                                        } else {
                                            z41 = z6;
                                        }
                                        if ((j6 & 1879048192) != 0) {
                                            if (z41) {
                                                j6 |= 281474976710656L;
                                            } else {
                                                j6 |= 140737488355328L;
                                            }
                                        }
                                        z17 = z41;
                                        o0Var2 = o0Var3;
                                        z19 = z510;
                                        z18 = z511;
                                    } else {
                                        boolean z61 = z40;
                                        o0Var2 = o0Var3;
                                        z19 = z61;
                                        z17 = z6;
                                    }
                                } else {
                                    nVar2 = nVar;
                                    observableBoolean9 = null;
                                }
                                z38 = false;
                                j15 = j6 & 17592186044416L;
                                observableBoolean5 = observableBoolean9;
                                if (j15 != 0) {
                                    if (o0Var3 != null) {
                                        observableBoolean10 = o0Var3.q4;
                                    } else {
                                        observableBoolean10 = null;
                                    }
                                    z20 = z38;
                                    R(22, observableBoolean10);
                                    if (observableBoolean10 != null) {
                                        z39 = observableBoolean10.b;
                                    } else {
                                        z39 = false;
                                    }
                                    if (j15 != 0) {
                                        if (z39) {
                                            j6 |= 4398046511104L;
                                        } else {
                                            j6 |= 2199023255552L;
                                        }
                                    }
                                } else {
                                    z20 = z38;
                                    observableBoolean10 = null;
                                    z39 = false;
                                }
                                if ((j6 & 21474836480L) != 0) {
                                    observableBoolean4 = observableBoolean10;
                                    if (o0Var3 != null) {
                                        observableBoolean12 = o0Var3.x4;
                                    } else {
                                        observableBoolean12 = null;
                                    }
                                    z21 = z39;
                                    R(26, observableBoolean12);
                                    if (observableBoolean12 != null) {
                                        z40 = observableBoolean12.b;
                                    } else {
                                        z40 = false;
                                    }
                                    if ((j6 & 4294967296L) != 0) {
                                    }
                                    if ((j6 & 68719476736L) != 0) {
                                        boolean z512 = z40;
                                        if (o0Var3 != null) {
                                            observableBoolean11 = o0Var3.i3;
                                        } else {
                                            observableBoolean11 = observableBoolean2;
                                        }
                                        boolean z513 = z18;
                                        R(28, observableBoolean11);
                                        if (observableBoolean11 != null) {
                                            z41 = observableBoolean11.b;
                                        } else {
                                            z41 = z6;
                                        }
                                        if ((j6 & 1879048192) != 0) {
                                            if (z41) {
                                                j6 |= 281474976710656L;
                                            } else {
                                                j6 |= 140737488355328L;
                                            }
                                        }
                                        z17 = z41;
                                        o0Var2 = o0Var3;
                                        z19 = z512;
                                        z18 = z513;
                                    } else {
                                        boolean z62 = z40;
                                        o0Var2 = o0Var3;
                                        z19 = z62;
                                        z17 = z6;
                                    }
                                } else {
                                    observableBoolean4 = observableBoolean10;
                                    z21 = z39;
                                    z40 = false;
                                }
                                if ((j6 & 68719476736L) != 0) {
                                    boolean z514 = z40;
                                    if (o0Var3 != null) {
                                        observableBoolean11 = o0Var3.i3;
                                    } else {
                                        observableBoolean11 = observableBoolean2;
                                    }
                                    boolean z515 = z18;
                                    R(28, observableBoolean11);
                                    if (observableBoolean11 != null) {
                                        z41 = observableBoolean11.b;
                                    } else {
                                        z41 = z6;
                                    }
                                    if ((j6 & 1879048192) != 0) {
                                        if (z41) {
                                            j6 |= 281474976710656L;
                                        } else {
                                            j6 |= 140737488355328L;
                                        }
                                    }
                                    z17 = z41;
                                    o0Var2 = o0Var3;
                                    z19 = z514;
                                    z18 = z515;
                                } else {
                                    boolean z63 = z40;
                                    o0Var2 = o0Var3;
                                    z19 = z63;
                                    z17 = z6;
                                }
                            } else {
                                nVar2 = nVar;
                                o0Var2 = o0VarT4;
                                z17 = z6;
                                z18 = false;
                                z19 = false;
                                observableBoolean4 = null;
                                observableBoolean5 = null;
                                z20 = false;
                                z21 = false;
                            }
                            j11 = j6 & 1681916418;
                            if (j11 != 0) {
                                if (!z5) {
                                    z18 = false;
                                }
                                if (j11 != 0) {
                                    if (z18) {
                                        j6 |= FileUtils.ONE_EB;
                                    } else {
                                        j6 |= 576460752303423488L;
                                    }
                                }
                            } else {
                                z18 = false;
                            }
                            if ((j6 & 1677722112) != 0) {
                                if (!z5) {
                                    z19 = false;
                                }
                                z22 = z19;
                            } else {
                                z22 = false;
                            }
                            if ((j6 & 1879049088) != 0) {
                                if (z16) {
                                    z37 = z17;
                                } else {
                                    z37 = false;
                                }
                                z23 = z37;
                            } else {
                                z23 = false;
                            }
                            if ((j6 & 1610617344) != 0) {
                                if (z5) {
                                    z36 = z20;
                                } else {
                                    z36 = false;
                                }
                                z24 = z36;
                            } else {
                                z24 = false;
                            }
                            if ((j6 & FileUtils.ONE_EB) != 0) {
                                if (o0Var2 != null) {
                                    observableBoolean8 = o0Var2.q4;
                                } else {
                                    observableBoolean8 = observableBoolean4;
                                }
                                R(22, observableBoolean8);
                                if (observableBoolean8 != null) {
                                    z21 = observableBoolean8.b;
                                }
                                if ((j6 & 17592186044416L) != 0) {
                                    if (z21) {
                                        j6 |= 4398046511104L;
                                    } else {
                                        j6 |= 2199023255552L;
                                    }
                                }
                                z25 = !z21;
                            } else {
                                z25 = false;
                            }
                            j12 = j6 & 1681916418;
                            if (j12 != 0) {
                                if (!z18) {
                                    z25 = false;
                                }
                                if (j12 != 0) {
                                    if (z25) {
                                        j6 |= 72057594037927936L;
                                    } else {
                                        j6 |= 36028797018963968L;
                                    }
                                }
                            } else {
                                z25 = false;
                            }
                            if ((j6 & 72059793061183488L) != 0) {
                                if (o0Var2 != null) {
                                    observableBoolean7 = o0Var2.r4;
                                } else {
                                    observableBoolean7 = null;
                                }
                                z26 = z25;
                                R(1, observableBoolean7);
                                if (observableBoolean7 != null) {
                                    z27 = observableBoolean7.b;
                                } else {
                                    z27 = false;
                                }
                                z28 = (j6 & 72057594037927936L) != 0 ? !z27 : false;
                                if ((j6 & 17592186044416L) != 0) {
                                    z27 = false;
                                } else if (z21) {
                                    z27 = true;
                                }
                                if ((j6 & 1681916418) != 0 || !z26) {
                                    z28 = false;
                                }
                                j13 = j6 & 1614811650;
                                if (j13 != 0) {
                                    if (!z5) {
                                        z27 = false;
                                    }
                                    if (j13 != 0) {
                                        if (z27) {
                                            j6 |= 70368744177664L;
                                        } else {
                                            j6 |= 35184372088832L;
                                        }
                                    }
                                } else {
                                    z27 = false;
                                }
                                if ((j6 & 70368744177664L) != 0) {
                                    if (o0Var2 != null) {
                                        bVar3 = o0Var2.X2;
                                    } else {
                                        bVar3 = bVar;
                                    }
                                    if (bVar3 != null) {
                                        observableBoolean6 = bVar3.f47379d;
                                    } else {
                                        observableBoolean6 = observableBoolean5;
                                    }
                                    in.swiggy.android.doutils.viewmodels.b bVar7 = bVar3;
                                    R(12, observableBoolean6);
                                    if (observableBoolean6 != null) {
                                        z20 = observableBoolean6.b;
                                    }
                                    z29 = !z20;
                                    bVar2 = bVar7;
                                } else {
                                    bVar2 = bVar;
                                    z29 = false;
                                }
                                j14 = j6 & 1614811650;
                                if (j14 != 0) {
                                    if (z27) {
                                        z35 = z29;
                                    } else {
                                        z35 = false;
                                    }
                                    z30 = z35;
                                } else {
                                    z30 = false;
                                }
                                z31 = z30;
                                if ((j6 & 1610743808) != 0) {
                                    if (!this.w.m()) {
                                        com.facebook.appevents.c.z0((ViewStub) this.w.f6552a, z);
                                    }
                                    if (this.w.m()) {
                                        ((androidx.databinding.z) this.w.b).N(225, kVar);
                                    }
                                }
                                if ((j6 & j4) != 0 && androidx.databinding.z.p >= 11) {
                                    float f2 = i2;
                                    this.y.setTranslationY(f2);
                                    this.H.setTranslationY(f2);
                                }
                                if ((j6 & 1610647616) != 0) {
                                    com.facebook.appevents.c.z0(this.z, z14);
                                }
                                if ((j6 & 1610612736) != 0) {
                                    this.A.Z(i1VarB5);
                                    this.A.a0(o0Var2);
                                    this.C.Z(bVar2);
                                    if (this.E.m()) {
                                        ((androidx.databinding.z) this.E.b).N(143, Integer.valueOf(iIntValue));
                                    }
                                    if (this.E.m()) {
                                        ((androidx.databinding.z) this.E.b).N(225, dVar);
                                    }
                                    kotlin.jvm.internal.m.j0(this.F.f10142e, i5);
                                    this.F.a0(eVar);
                                    com.facebook.appevents.c.o0(this.I.f10142e, p0Var);
                                    this.I.Z(cVar);
                                    this.K.a0(yVar);
                                    this.L.Z(b2VarY4);
                                }
                                if (j14 != 0) {
                                    if (this.B.m()) {
                                        z34 = z31;
                                    } else {
                                        z34 = z31;
                                        com.facebook.appevents.c.z0((ViewStub) this.B.f6552a, z34);
                                    }
                                    if (this.B.m()) {
                                        ((androidx.databinding.z) this.B.b).N(96, Boolean.valueOf(z34));
                                    }
                                }
                                if ((j6 & 1611137024) != 0) {
                                    if (this.B.m()) {
                                        nVar3 = nVar2;
                                        i8 = 225;
                                        ((androidx.databinding.z) this.B.b).N(225, nVar3);
                                    } else {
                                        nVar3 = nVar2;
                                        i8 = 225;
                                    }
                                    if (this.D.m()) {
                                        ((androidx.databinding.z) this.D.b).N(i8, nVar3);
                                    }
                                }
                                if ((j6 & 1610617344) != 0) {
                                    com.facebook.appevents.c.z0(this.C.f10142e, z24);
                                }
                                if ((j6 & 1681916418) != 0) {
                                    if (this.D.m()) {
                                        z33 = z28;
                                    } else {
                                        z33 = z28;
                                        com.facebook.appevents.c.z0((ViewStub) this.D.f6552a, z33);
                                    }
                                    if (this.D.m()) {
                                        ((androidx.databinding.z) this.D.b).N(96, Boolean.valueOf(z33));
                                    }
                                }
                                if ((j6 & j3) != 0 && this.E.m()) {
                                    ((androidx.databinding.z) this.E.b).N(23, Integer.valueOf(i6));
                                }
                                if ((j6 & 1677722112) != 0) {
                                    if (this.E.m()) {
                                        z32 = z22;
                                    } else {
                                        z32 = z22;
                                        com.facebook.appevents.c.z0((ViewStub) this.E.f6552a, z32);
                                    }
                                    if (this.E.m()) {
                                        ((androidx.databinding.z) this.E.b).N(96, Boolean.valueOf(z32));
                                    }
                                }
                                if ((j6 & FileUtils.ONE_GB) != 0) {
                                    this.F.Z(200);
                                }
                                if ((j6 & 1610629120) != 0) {
                                    com.facebook.appevents.c.z0(this.F.f10142e, z3);
                                }
                                if ((j6 & 1612709888) != 0) {
                                    com.facebook.appevents.c.z0(this.G, z2);
                                }
                                if ((j6 & 1610678280) != 0) {
                                    in.swiggy.android.network.interceptors.v.F(this.N, i7);
                                }
                                if ((j6 & 1879048192) != 0) {
                                    kotlin.jvm.internal.m.d(this.N, i18);
                                    com.facebook.appevents.c.z0(this.O, z17);
                                }
                                if ((j6 & j5) != 0) {
                                    in.swiggy.android.commonsui.bindingadapters.g.w0(this.H, z8, fD, true);
                                }
                                if ((j6 & 1744830464) != 0) {
                                    in.swiggy.android.mxn.bindingadapters.w.q(this.J, c0105b);
                                }
                                if ((j6 & 1610612752) != 0) {
                                    com.facebook.appevents.c.z0(this.J, z9);
                                }
                                if ((j6 & 1879049088) != 0) {
                                    com.facebook.appevents.c.z0(this.L.f10142e, z23);
                                }
                                this.A.h();
                                this.C.h();
                                this.F.h();
                                this.I.h();
                                this.K.h();
                                this.L.h();
                                zVar = (androidx.databinding.z) this.w.b;
                                if (zVar != null) {
                                    zVar.h();
                                }
                                zVar2 = (androidx.databinding.z) this.B.b;
                                if (zVar2 != null) {
                                    zVar2.h();
                                }
                                zVar3 = (androidx.databinding.z) this.D.b;
                                if (zVar3 != null) {
                                    zVar3.h();
                                }
                                zVar4 = (androidx.databinding.z) this.E.b;
                                if (zVar4 != null) {
                                    zVar4.h();
                                }
                            }
                            z26 = z25;
                            z27 = false;
                            if ((j6 & 17592186044416L) != 0) {
                                z27 = false;
                            } else if (z21) {
                                z27 = true;
                            }
                            if ((j6 & 1681916418) != 0) {
                                z28 = false;
                            } else {
                                z28 = false;
                            }
                            j13 = j6 & 1614811650;
                            if (j13 != 0) {
                                if (!z5) {
                                    z27 = false;
                                }
                                if (j13 != 0) {
                                    if (z27) {
                                        j6 |= 70368744177664L;
                                    } else {
                                        j6 |= 35184372088832L;
                                    }
                                }
                            } else {
                                z27 = false;
                            }
                            if ((j6 & 70368744177664L) != 0) {
                                if (o0Var2 != null) {
                                    bVar3 = o0Var2.X2;
                                } else {
                                    bVar3 = bVar;
                                }
                                if (bVar3 != null) {
                                    observableBoolean6 = bVar3.f47379d;
                                } else {
                                    observableBoolean6 = observableBoolean5;
                                }
                                in.swiggy.android.doutils.viewmodels.b bVar8 = bVar3;
                                R(12, observableBoolean6);
                                if (observableBoolean6 != null) {
                                    z20 = observableBoolean6.b;
                                }
                                z29 = !z20;
                                bVar2 = bVar8;
                            } else {
                                bVar2 = bVar;
                                z29 = false;
                            }
                            j14 = j6 & 1614811650;
                            if (j14 != 0) {
                                if (z27) {
                                    z35 = z29;
                                } else {
                                    z35 = false;
                                }
                                z30 = z35;
                            } else {
                                z30 = false;
                            }
                            z31 = z30;
                            if ((j6 & 1610743808) != 0) {
                                if (!this.w.m()) {
                                    com.facebook.appevents.c.z0((ViewStub) this.w.f6552a, z);
                                }
                                if (this.w.m()) {
                                    ((androidx.databinding.z) this.w.b).N(225, kVar);
                                }
                            }
                            if ((j6 & j4) != 0) {
                                float f3 = i2;
                                this.y.setTranslationY(f3);
                                this.H.setTranslationY(f3);
                            }
                            if ((j6 & 1610647616) != 0) {
                                com.facebook.appevents.c.z0(this.z, z14);
                            }
                            if ((j6 & 1610612736) != 0) {
                                this.A.Z(i1VarB5);
                                this.A.a0(o0Var2);
                                this.C.Z(bVar2);
                                if (this.E.m()) {
                                    ((androidx.databinding.z) this.E.b).N(143, Integer.valueOf(iIntValue));
                                }
                                if (this.E.m()) {
                                    ((androidx.databinding.z) this.E.b).N(225, dVar);
                                }
                                kotlin.jvm.internal.m.j0(this.F.f10142e, i5);
                                this.F.a0(eVar);
                                com.facebook.appevents.c.o0(this.I.f10142e, p0Var);
                                this.I.Z(cVar);
                                this.K.a0(yVar);
                                this.L.Z(b2VarY4);
                            }
                            if (j14 != 0) {
                                if (this.B.m()) {
                                    z34 = z31;
                                    com.facebook.appevents.c.z0((ViewStub) this.B.f6552a, z34);
                                } else {
                                    z34 = z31;
                                }
                                if (this.B.m()) {
                                    ((androidx.databinding.z) this.B.b).N(96, Boolean.valueOf(z34));
                                }
                            }
                            if ((j6 & 1611137024) != 0) {
                                if (this.B.m()) {
                                    nVar3 = nVar2;
                                    i8 = 225;
                                    ((androidx.databinding.z) this.B.b).N(225, nVar3);
                                } else {
                                    nVar3 = nVar2;
                                    i8 = 225;
                                }
                                if (this.D.m()) {
                                    ((androidx.databinding.z) this.D.b).N(i8, nVar3);
                                }
                            }
                            if ((j6 & 1610617344) != 0) {
                                com.facebook.appevents.c.z0(this.C.f10142e, z24);
                            }
                            if ((j6 & 1681916418) != 0) {
                                if (this.D.m()) {
                                    z33 = z28;
                                    com.facebook.appevents.c.z0((ViewStub) this.D.f6552a, z33);
                                } else {
                                    z33 = z28;
                                }
                                if (this.D.m()) {
                                    ((androidx.databinding.z) this.D.b).N(96, Boolean.valueOf(z33));
                                }
                            }
                            if ((j6 & j3) != 0) {
                                ((androidx.databinding.z) this.E.b).N(23, Integer.valueOf(i6));
                            }
                            if ((j6 & 1677722112) != 0) {
                                if (this.E.m()) {
                                    z32 = z22;
                                    com.facebook.appevents.c.z0((ViewStub) this.E.f6552a, z32);
                                } else {
                                    z32 = z22;
                                }
                                if (this.E.m()) {
                                    ((androidx.databinding.z) this.E.b).N(96, Boolean.valueOf(z32));
                                }
                            }
                            if ((j6 & FileUtils.ONE_GB) != 0) {
                                this.F.Z(200);
                            }
                            if ((j6 & 1610629120) != 0) {
                                com.facebook.appevents.c.z0(this.F.f10142e, z3);
                            }
                            if ((j6 & 1612709888) != 0) {
                                com.facebook.appevents.c.z0(this.G, z2);
                            }
                            if ((j6 & 1610678280) != 0) {
                                in.swiggy.android.network.interceptors.v.F(this.N, i7);
                            }
                            if ((j6 & 1879048192) != 0) {
                                kotlin.jvm.internal.m.d(this.N, i18);
                                com.facebook.appevents.c.z0(this.O, z17);
                            }
                            if ((j6 & j5) != 0) {
                                in.swiggy.android.commonsui.bindingadapters.g.w0(this.H, z8, fD, true);
                            }
                            if ((j6 & 1744830464) != 0) {
                                in.swiggy.android.mxn.bindingadapters.w.q(this.J, c0105b);
                            }
                            if ((j6 & 1610612752) != 0) {
                                com.facebook.appevents.c.z0(this.J, z9);
                            }
                            if ((j6 & 1879049088) != 0) {
                                com.facebook.appevents.c.z0(this.L.f10142e, z23);
                            }
                            this.A.h();
                            this.C.h();
                            this.F.h();
                            this.I.h();
                            this.K.h();
                            this.L.h();
                            zVar = (androidx.databinding.z) this.w.b;
                            if (zVar != null) {
                                zVar.h();
                            }
                            zVar2 = (androidx.databinding.z) this.B.b;
                            if (zVar2 != null) {
                                zVar2.h();
                            }
                            zVar3 = (androidx.databinding.z) this.D.b;
                            if (zVar3 != null) {
                                zVar3.h();
                            }
                            zVar4 = (androidx.databinding.z) this.E.b;
                            if (zVar4 != null) {
                                zVar4.h();
                            }
                        }
                    }
                    yVar = yVarS4;
                    z13 = false;
                    if ((j6 & 1610647616) != 0) {
                        if (!z11) {
                            z13 = false;
                        }
                        z14 = z13;
                    } else {
                        z14 = false;
                    }
                    j9 = j6 & 1879049088;
                    if (j9 != 0) {
                        if (!z12) {
                            z10 = false;
                        }
                        if (j9 != 0) {
                            if (z10) {
                                j6 |= 18014398509481984L;
                            } else {
                                j6 |= 9007199254740992L;
                            }
                        }
                    } else {
                        z10 = false;
                    }
                    if ((j6 & 18014398509481984L) != 0) {
                        if (kVar4 != null) {
                            o0VarT4 = kVar4.t4();
                        }
                        o0Var4 = o0VarT4;
                        if (o0Var4 != null) {
                            observableBoolean13 = o0Var4.W2;
                        } else {
                            observableBoolean13 = observableBoolean;
                        }
                        o0VarT4 = o0Var4;
                        R(9, observableBoolean13);
                        if (observableBoolean13 != null) {
                            z5 = observableBoolean13.b;
                        }
                        if ((j6 & 1681916418) != 0) {
                            if (z5) {
                                j6 |= 4294967296L;
                            } else {
                                j6 |= 2147483648L;
                            }
                        }
                        if ((j6 & 1677722112) != 0) {
                            if (z5) {
                                j6 |= 17179869184L;
                            } else {
                                j6 |= 8589934592L;
                            }
                        }
                        if ((j6 & 1614811650) != 0) {
                            if (z5) {
                                j6 |= 17592186044416L;
                            } else {
                                j6 |= 8796093022208L;
                            }
                        }
                        if ((j6 & 1610617344) != 0) {
                            if (z5) {
                                j16 = j6 | 288230376151711744L;
                            } else {
                                j16 = j6 | 144115188075855872L;
                            }
                            j6 = j16;
                        }
                        z15 = !z5;
                    } else {
                        z15 = false;
                    }
                    j10 = j6 & 1879049088;
                    if (j10 != 0) {
                        if (!z10) {
                            z15 = false;
                        }
                        if (j10 != 0) {
                            if (z15) {
                                j6 |= 68719476736L;
                            } else {
                                j6 |= 34359738368L;
                            }
                        }
                    } else {
                        z15 = false;
                    }
                    z16 = z15;
                    if ((j6 & 288248058532069376L) != 0) {
                        if (kVar4 != null) {
                            o0VarT4 = kVar4.t4();
                        }
                        o0Var3 = o0VarT4;
                        if ((j6 & 288230376151711744L) != 0) {
                            if (o0Var3 != null) {
                                bVar4 = o0Var3.X2;
                            } else {
                                bVar4 = bVar;
                            }
                            nVar2 = nVar;
                            if (bVar4 != null) {
                                observableBoolean9 = bVar4.f47379d;
                            } else {
                                observableBoolean9 = null;
                            }
                            bVar5 = bVar4;
                            R(12, observableBoolean9);
                            if (observableBoolean9 != null) {
                                z38 = observableBoolean9.b;
                                bVar = bVar5;
                            } else {
                                bVar = bVar5;
                            }
                            j15 = j6 & 17592186044416L;
                            observableBoolean5 = observableBoolean9;
                            if (j15 != 0) {
                                if (o0Var3 != null) {
                                    observableBoolean10 = o0Var3.q4;
                                } else {
                                    observableBoolean10 = null;
                                }
                                z20 = z38;
                                R(22, observableBoolean10);
                                if (observableBoolean10 != null) {
                                    z39 = observableBoolean10.b;
                                } else {
                                    z39 = false;
                                }
                                if (j15 != 0) {
                                    if (z39) {
                                        j6 |= 4398046511104L;
                                    } else {
                                        j6 |= 2199023255552L;
                                    }
                                }
                            } else {
                                z20 = z38;
                                observableBoolean10 = null;
                                z39 = false;
                            }
                            if ((j6 & 21474836480L) != 0) {
                                observableBoolean4 = observableBoolean10;
                                if (o0Var3 != null) {
                                    observableBoolean12 = o0Var3.x4;
                                } else {
                                    observableBoolean12 = null;
                                }
                                z21 = z39;
                                R(26, observableBoolean12);
                                if (observableBoolean12 != null) {
                                    z40 = observableBoolean12.b;
                                } else {
                                    z40 = false;
                                }
                                if ((j6 & 4294967296L) != 0) {
                                }
                                if ((j6 & 68719476736L) != 0) {
                                    boolean z516 = z40;
                                    if (o0Var3 != null) {
                                        observableBoolean11 = o0Var3.i3;
                                    } else {
                                        observableBoolean11 = observableBoolean2;
                                    }
                                    boolean z517 = z18;
                                    R(28, observableBoolean11);
                                    if (observableBoolean11 != null) {
                                        z41 = observableBoolean11.b;
                                    } else {
                                        z41 = z6;
                                    }
                                    if ((j6 & 1879048192) != 0) {
                                        if (z41) {
                                            j6 |= 281474976710656L;
                                        } else {
                                            j6 |= 140737488355328L;
                                        }
                                    }
                                    z17 = z41;
                                    o0Var2 = o0Var3;
                                    z19 = z516;
                                    z18 = z517;
                                } else {
                                    boolean z64 = z40;
                                    o0Var2 = o0Var3;
                                    z19 = z64;
                                    z17 = z6;
                                }
                            } else {
                                observableBoolean4 = observableBoolean10;
                                z21 = z39;
                                z40 = false;
                            }
                            if ((j6 & 68719476736L) != 0) {
                                boolean z518 = z40;
                                if (o0Var3 != null) {
                                    observableBoolean11 = o0Var3.i3;
                                } else {
                                    observableBoolean11 = observableBoolean2;
                                }
                                boolean z519 = z18;
                                R(28, observableBoolean11);
                                if (observableBoolean11 != null) {
                                    z41 = observableBoolean11.b;
                                } else {
                                    z41 = z6;
                                }
                                if ((j6 & 1879048192) != 0) {
                                    if (z41) {
                                        j6 |= 281474976710656L;
                                    } else {
                                        j6 |= 140737488355328L;
                                    }
                                }
                                z17 = z41;
                                o0Var2 = o0Var3;
                                z19 = z518;
                                z18 = z519;
                            } else {
                                boolean z65 = z40;
                                o0Var2 = o0Var3;
                                z19 = z65;
                                z17 = z6;
                            }
                        } else {
                            nVar2 = nVar;
                            observableBoolean9 = null;
                        }
                        z38 = false;
                        j15 = j6 & 17592186044416L;
                        observableBoolean5 = observableBoolean9;
                        if (j15 != 0) {
                            if (o0Var3 != null) {
                                observableBoolean10 = o0Var3.q4;
                            } else {
                                observableBoolean10 = null;
                            }
                            z20 = z38;
                            R(22, observableBoolean10);
                            if (observableBoolean10 != null) {
                                z39 = observableBoolean10.b;
                            } else {
                                z39 = false;
                            }
                            if (j15 != 0) {
                                if (z39) {
                                    j6 |= 4398046511104L;
                                } else {
                                    j6 |= 2199023255552L;
                                }
                            }
                        } else {
                            z20 = z38;
                            observableBoolean10 = null;
                            z39 = false;
                        }
                        if ((j6 & 21474836480L) != 0) {
                            observableBoolean4 = observableBoolean10;
                            if (o0Var3 != null) {
                                observableBoolean12 = o0Var3.x4;
                            } else {
                                observableBoolean12 = null;
                            }
                            z21 = z39;
                            R(26, observableBoolean12);
                            if (observableBoolean12 != null) {
                                z40 = observableBoolean12.b;
                            } else {
                                z40 = false;
                            }
                            if ((j6 & 4294967296L) != 0) {
                            }
                            if ((j6 & 68719476736L) != 0) {
                                boolean z5110 = z40;
                                if (o0Var3 != null) {
                                    observableBoolean11 = o0Var3.i3;
                                } else {
                                    observableBoolean11 = observableBoolean2;
                                }
                                boolean z5111 = z18;
                                R(28, observableBoolean11);
                                if (observableBoolean11 != null) {
                                    z41 = observableBoolean11.b;
                                } else {
                                    z41 = z6;
                                }
                                if ((j6 & 1879048192) != 0) {
                                    if (z41) {
                                        j6 |= 281474976710656L;
                                    } else {
                                        j6 |= 140737488355328L;
                                    }
                                }
                                z17 = z41;
                                o0Var2 = o0Var3;
                                z19 = z5110;
                                z18 = z5111;
                            } else {
                                boolean z66 = z40;
                                o0Var2 = o0Var3;
                                z19 = z66;
                                z17 = z6;
                            }
                        } else {
                            observableBoolean4 = observableBoolean10;
                            z21 = z39;
                            z40 = false;
                        }
                        if ((j6 & 68719476736L) != 0) {
                            boolean z5112 = z40;
                            if (o0Var3 != null) {
                                observableBoolean11 = o0Var3.i3;
                            } else {
                                observableBoolean11 = observableBoolean2;
                            }
                            boolean z5113 = z18;
                            R(28, observableBoolean11);
                            if (observableBoolean11 != null) {
                                z41 = observableBoolean11.b;
                            } else {
                                z41 = z6;
                            }
                            if ((j6 & 1879048192) != 0) {
                                if (z41) {
                                    j6 |= 281474976710656L;
                                } else {
                                    j6 |= 140737488355328L;
                                }
                            }
                            z17 = z41;
                            o0Var2 = o0Var3;
                            z19 = z5112;
                            z18 = z5113;
                        } else {
                            boolean z67 = z40;
                            o0Var2 = o0Var3;
                            z19 = z67;
                            z17 = z6;
                        }
                    } else {
                        nVar2 = nVar;
                        o0Var2 = o0VarT4;
                        z17 = z6;
                        z18 = false;
                        z19 = false;
                        observableBoolean4 = null;
                        observableBoolean5 = null;
                        z20 = false;
                        z21 = false;
                    }
                    j11 = j6 & 1681916418;
                    if (j11 != 0) {
                        if (!z5) {
                            z18 = false;
                        }
                        if (j11 != 0) {
                            if (z18) {
                                j6 |= FileUtils.ONE_EB;
                            } else {
                                j6 |= 576460752303423488L;
                            }
                        }
                    } else {
                        z18 = false;
                    }
                    if ((j6 & 1677722112) != 0) {
                        if (!z5) {
                            z19 = false;
                        }
                        z22 = z19;
                    } else {
                        z22 = false;
                    }
                    if ((j6 & 1879049088) != 0) {
                        if (z16) {
                            z37 = z17;
                        } else {
                            z37 = false;
                        }
                        z23 = z37;
                    } else {
                        z23 = false;
                    }
                    if ((j6 & 1610617344) != 0) {
                        if (z5) {
                            z36 = z20;
                        } else {
                            z36 = false;
                        }
                        z24 = z36;
                    } else {
                        z24 = false;
                    }
                    if ((j6 & FileUtils.ONE_EB) != 0) {
                        if (o0Var2 != null) {
                            observableBoolean8 = o0Var2.q4;
                        } else {
                            observableBoolean8 = observableBoolean4;
                        }
                        R(22, observableBoolean8);
                        if (observableBoolean8 != null) {
                            z21 = observableBoolean8.b;
                        }
                        if ((j6 & 17592186044416L) != 0) {
                            if (z21) {
                                j6 |= 4398046511104L;
                            } else {
                                j6 |= 2199023255552L;
                            }
                        }
                        z25 = !z21;
                    } else {
                        z25 = false;
                    }
                    j12 = j6 & 1681916418;
                    if (j12 != 0) {
                        if (!z18) {
                            z25 = false;
                        }
                        if (j12 != 0) {
                            if (z25) {
                                j6 |= 72057594037927936L;
                            } else {
                                j6 |= 36028797018963968L;
                            }
                        }
                    } else {
                        z25 = false;
                    }
                    if ((j6 & 72059793061183488L) != 0) {
                        if (o0Var2 != null) {
                            observableBoolean7 = o0Var2.r4;
                        } else {
                            observableBoolean7 = null;
                        }
                        z26 = z25;
                        R(1, observableBoolean7);
                        if (observableBoolean7 != null) {
                            z27 = observableBoolean7.b;
                        } else {
                            z27 = false;
                        }
                        if ((j6 & 72057594037927936L) != 0) {
                        }
                        if ((j6 & 17592186044416L) != 0) {
                            z27 = false;
                        } else if (z21) {
                            z27 = true;
                        }
                        if ((j6 & 1681916418) != 0) {
                            z28 = false;
                        } else {
                            z28 = false;
                        }
                        j13 = j6 & 1614811650;
                        if (j13 != 0) {
                            if (!z5) {
                                z27 = false;
                            }
                            if (j13 != 0) {
                                if (z27) {
                                    j6 |= 70368744177664L;
                                } else {
                                    j6 |= 35184372088832L;
                                }
                            }
                        } else {
                            z27 = false;
                        }
                        if ((j6 & 70368744177664L) != 0) {
                            if (o0Var2 != null) {
                                bVar3 = o0Var2.X2;
                            } else {
                                bVar3 = bVar;
                            }
                            if (bVar3 != null) {
                                observableBoolean6 = bVar3.f47379d;
                            } else {
                                observableBoolean6 = observableBoolean5;
                            }
                            in.swiggy.android.doutils.viewmodels.b bVar9 = bVar3;
                            R(12, observableBoolean6);
                            if (observableBoolean6 != null) {
                                z20 = observableBoolean6.b;
                            }
                            z29 = !z20;
                            bVar2 = bVar9;
                        } else {
                            bVar2 = bVar;
                            z29 = false;
                        }
                        j14 = j6 & 1614811650;
                        if (j14 != 0) {
                            if (z27) {
                                z35 = z29;
                            } else {
                                z35 = false;
                            }
                            z30 = z35;
                        } else {
                            z30 = false;
                        }
                        z31 = z30;
                        if ((j6 & 1610743808) != 0) {
                            if (!this.w.m()) {
                                com.facebook.appevents.c.z0((ViewStub) this.w.f6552a, z);
                            }
                            if (this.w.m()) {
                                ((androidx.databinding.z) this.w.b).N(225, kVar);
                            }
                        }
                        if ((j6 & j4) != 0) {
                            float f4 = i2;
                            this.y.setTranslationY(f4);
                            this.H.setTranslationY(f4);
                        }
                        if ((j6 & 1610647616) != 0) {
                            com.facebook.appevents.c.z0(this.z, z14);
                        }
                        if ((j6 & 1610612736) != 0) {
                            this.A.Z(i1VarB5);
                            this.A.a0(o0Var2);
                            this.C.Z(bVar2);
                            if (this.E.m()) {
                                ((androidx.databinding.z) this.E.b).N(143, Integer.valueOf(iIntValue));
                            }
                            if (this.E.m()) {
                                ((androidx.databinding.z) this.E.b).N(225, dVar);
                            }
                            kotlin.jvm.internal.m.j0(this.F.f10142e, i5);
                            this.F.a0(eVar);
                            com.facebook.appevents.c.o0(this.I.f10142e, p0Var);
                            this.I.Z(cVar);
                            this.K.a0(yVar);
                            this.L.Z(b2VarY4);
                        }
                        if (j14 != 0) {
                            if (this.B.m()) {
                                z34 = z31;
                                com.facebook.appevents.c.z0((ViewStub) this.B.f6552a, z34);
                            } else {
                                z34 = z31;
                            }
                            if (this.B.m()) {
                                ((androidx.databinding.z) this.B.b).N(96, Boolean.valueOf(z34));
                            }
                        }
                        if ((j6 & 1611137024) != 0) {
                            if (this.B.m()) {
                                nVar3 = nVar2;
                                i8 = 225;
                                ((androidx.databinding.z) this.B.b).N(225, nVar3);
                            } else {
                                nVar3 = nVar2;
                                i8 = 225;
                            }
                            if (this.D.m()) {
                                ((androidx.databinding.z) this.D.b).N(i8, nVar3);
                            }
                        }
                        if ((j6 & 1610617344) != 0) {
                            com.facebook.appevents.c.z0(this.C.f10142e, z24);
                        }
                        if ((j6 & 1681916418) != 0) {
                            if (this.D.m()) {
                                z33 = z28;
                                com.facebook.appevents.c.z0((ViewStub) this.D.f6552a, z33);
                            } else {
                                z33 = z28;
                            }
                            if (this.D.m()) {
                                ((androidx.databinding.z) this.D.b).N(96, Boolean.valueOf(z33));
                            }
                        }
                        if ((j6 & j3) != 0) {
                            ((androidx.databinding.z) this.E.b).N(23, Integer.valueOf(i6));
                        }
                        if ((j6 & 1677722112) != 0) {
                            if (this.E.m()) {
                                z32 = z22;
                                com.facebook.appevents.c.z0((ViewStub) this.E.f6552a, z32);
                            } else {
                                z32 = z22;
                            }
                            if (this.E.m()) {
                                ((androidx.databinding.z) this.E.b).N(96, Boolean.valueOf(z32));
                            }
                        }
                        if ((j6 & FileUtils.ONE_GB) != 0) {
                            this.F.Z(200);
                        }
                        if ((j6 & 1610629120) != 0) {
                            com.facebook.appevents.c.z0(this.F.f10142e, z3);
                        }
                        if ((j6 & 1612709888) != 0) {
                            com.facebook.appevents.c.z0(this.G, z2);
                        }
                        if ((j6 & 1610678280) != 0) {
                            in.swiggy.android.network.interceptors.v.F(this.N, i7);
                        }
                        if ((j6 & 1879048192) != 0) {
                            kotlin.jvm.internal.m.d(this.N, i18);
                            com.facebook.appevents.c.z0(this.O, z17);
                        }
                        if ((j6 & j5) != 0) {
                            in.swiggy.android.commonsui.bindingadapters.g.w0(this.H, z8, fD, true);
                        }
                        if ((j6 & 1744830464) != 0) {
                            in.swiggy.android.mxn.bindingadapters.w.q(this.J, c0105b);
                        }
                        if ((j6 & 1610612752) != 0) {
                            com.facebook.appevents.c.z0(this.J, z9);
                        }
                        if ((j6 & 1879049088) != 0) {
                            com.facebook.appevents.c.z0(this.L.f10142e, z23);
                        }
                        this.A.h();
                        this.C.h();
                        this.F.h();
                        this.I.h();
                        this.K.h();
                        this.L.h();
                        zVar = (androidx.databinding.z) this.w.b;
                        if (zVar != null) {
                            zVar.h();
                        }
                        zVar2 = (androidx.databinding.z) this.B.b;
                        if (zVar2 != null) {
                            zVar2.h();
                        }
                        zVar3 = (androidx.databinding.z) this.D.b;
                        if (zVar3 != null) {
                            zVar3.h();
                        }
                        zVar4 = (androidx.databinding.z) this.E.b;
                        if (zVar4 != null) {
                            zVar4.h();
                        }
                    }
                    z26 = z25;
                    z27 = false;
                    if ((j6 & 17592186044416L) != 0) {
                        z27 = false;
                    } else if (z21) {
                        z27 = true;
                    }
                    if ((j6 & 1681916418) != 0) {
                        z28 = false;
                    } else {
                        z28 = false;
                    }
                    j13 = j6 & 1614811650;
                    if (j13 != 0) {
                        if (!z5) {
                            z27 = false;
                        }
                        if (j13 != 0) {
                            if (z27) {
                                j6 |= 70368744177664L;
                            } else {
                                j6 |= 35184372088832L;
                            }
                        }
                    } else {
                        z27 = false;
                    }
                    if ((j6 & 70368744177664L) != 0) {
                        if (o0Var2 != null) {
                            bVar3 = o0Var2.X2;
                        } else {
                            bVar3 = bVar;
                        }
                        if (bVar3 != null) {
                            observableBoolean6 = bVar3.f47379d;
                        } else {
                            observableBoolean6 = observableBoolean5;
                        }
                        in.swiggy.android.doutils.viewmodels.b bVar10 = bVar3;
                        R(12, observableBoolean6);
                        if (observableBoolean6 != null) {
                            z20 = observableBoolean6.b;
                        }
                        z29 = !z20;
                        bVar2 = bVar10;
                    } else {
                        bVar2 = bVar;
                        z29 = false;
                    }
                    j14 = j6 & 1614811650;
                    if (j14 != 0) {
                        if (z27) {
                            z35 = z29;
                        } else {
                            z35 = false;
                        }
                        z30 = z35;
                    } else {
                        z30 = false;
                    }
                    z31 = z30;
                    if ((j6 & 1610743808) != 0) {
                        if (!this.w.m()) {
                            com.facebook.appevents.c.z0((ViewStub) this.w.f6552a, z);
                        }
                        if (this.w.m()) {
                            ((androidx.databinding.z) this.w.b).N(225, kVar);
                        }
                    }
                    if ((j6 & j4) != 0) {
                        float f5 = i2;
                        this.y.setTranslationY(f5);
                        this.H.setTranslationY(f5);
                    }
                    if ((j6 & 1610647616) != 0) {
                        com.facebook.appevents.c.z0(this.z, z14);
                    }
                    if ((j6 & 1610612736) != 0) {
                        this.A.Z(i1VarB5);
                        this.A.a0(o0Var2);
                        this.C.Z(bVar2);
                        if (this.E.m()) {
                            ((androidx.databinding.z) this.E.b).N(143, Integer.valueOf(iIntValue));
                        }
                        if (this.E.m()) {
                            ((androidx.databinding.z) this.E.b).N(225, dVar);
                        }
                        kotlin.jvm.internal.m.j0(this.F.f10142e, i5);
                        this.F.a0(eVar);
                        com.facebook.appevents.c.o0(this.I.f10142e, p0Var);
                        this.I.Z(cVar);
                        this.K.a0(yVar);
                        this.L.Z(b2VarY4);
                    }
                    if (j14 != 0) {
                        if (this.B.m()) {
                            z34 = z31;
                            com.facebook.appevents.c.z0((ViewStub) this.B.f6552a, z34);
                        } else {
                            z34 = z31;
                        }
                        if (this.B.m()) {
                            ((androidx.databinding.z) this.B.b).N(96, Boolean.valueOf(z34));
                        }
                    }
                    if ((j6 & 1611137024) != 0) {
                        if (this.B.m()) {
                            nVar3 = nVar2;
                            i8 = 225;
                            ((androidx.databinding.z) this.B.b).N(225, nVar3);
                        } else {
                            nVar3 = nVar2;
                            i8 = 225;
                        }
                        if (this.D.m()) {
                            ((androidx.databinding.z) this.D.b).N(i8, nVar3);
                        }
                    }
                    if ((j6 & 1610617344) != 0) {
                        com.facebook.appevents.c.z0(this.C.f10142e, z24);
                    }
                    if ((j6 & 1681916418) != 0) {
                        if (this.D.m()) {
                            z33 = z28;
                            com.facebook.appevents.c.z0((ViewStub) this.D.f6552a, z33);
                        } else {
                            z33 = z28;
                        }
                        if (this.D.m()) {
                            ((androidx.databinding.z) this.D.b).N(96, Boolean.valueOf(z33));
                        }
                    }
                    if ((j6 & j3) != 0) {
                        ((androidx.databinding.z) this.E.b).N(23, Integer.valueOf(i6));
                    }
                    if ((j6 & 1677722112) != 0) {
                        if (this.E.m()) {
                            z32 = z22;
                            com.facebook.appevents.c.z0((ViewStub) this.E.f6552a, z32);
                        } else {
                            z32 = z22;
                        }
                        if (this.E.m()) {
                            ((androidx.databinding.z) this.E.b).N(96, Boolean.valueOf(z32));
                        }
                    }
                    if ((j6 & FileUtils.ONE_GB) != 0) {
                        this.F.Z(200);
                    }
                    if ((j6 & 1610629120) != 0) {
                        com.facebook.appevents.c.z0(this.F.f10142e, z3);
                    }
                    if ((j6 & 1612709888) != 0) {
                        com.facebook.appevents.c.z0(this.G, z2);
                    }
                    if ((j6 & 1610678280) != 0) {
                        in.swiggy.android.network.interceptors.v.F(this.N, i7);
                    }
                    if ((j6 & 1879048192) != 0) {
                        kotlin.jvm.internal.m.d(this.N, i18);
                        com.facebook.appevents.c.z0(this.O, z17);
                    }
                    if ((j6 & j5) != 0) {
                        in.swiggy.android.commonsui.bindingadapters.g.w0(this.H, z8, fD, true);
                    }
                    if ((j6 & 1744830464) != 0) {
                        in.swiggy.android.mxn.bindingadapters.w.q(this.J, c0105b);
                    }
                    if ((j6 & 1610612752) != 0) {
                        com.facebook.appevents.c.z0(this.J, z9);
                    }
                    if ((j6 & 1879049088) != 0) {
                        com.facebook.appevents.c.z0(this.L.f10142e, z23);
                    }
                    this.A.h();
                    this.C.h();
                    this.F.h();
                    this.I.h();
                    this.K.h();
                    this.L.h();
                    zVar = (androidx.databinding.z) this.w.b;
                    if (zVar != null) {
                        zVar.h();
                    }
                    zVar2 = (androidx.databinding.z) this.B.b;
                    if (zVar2 != null) {
                        zVar2.h();
                    }
                    zVar3 = (androidx.databinding.z) this.D.b;
                    if (zVar3 != null) {
                        zVar3.h();
                    }
                    zVar4 = (androidx.databinding.z) this.E.b;
                    if (zVar4 != null) {
                        zVar4.h();
                    }
                }
                o0VarT4 = o0Var;
            } else {
                i7 = i3;
                observableBoolean3 = null;
            }
            if ((j6 & 549755813888L) != 0) {
                if (kVar4 != null) {
                    o0VarT4 = kVar4.t4();
                } else {
                    o0VarT4 = o0Var;
                }
                if (o0VarT4 != null) {
                    t1VarW4 = o0VarT4.w4();
                }
                observableBoolean16 = observableBoolean3;
                t1Var = t1VarW4;
                if (t1Var != null) {
                    observableBoolean17 = t1Var.B;
                } else {
                    observableBoolean17 = null;
                }
                z44 = z10;
                R(6, observableBoolean17);
                if (observableBoolean17 != null) {
                    z11 = observableBoolean17.b;
                    observableBoolean3 = observableBoolean16;
                    z10 = z44;
                } else {
                    observableBoolean3 = observableBoolean16;
                    z10 = z44;
                }
                j7 = j6 & 1610647616;
                if (j7 != 0) {
                    if (z4) {
                        z11 = true;
                    }
                    if (j7 != 0) {
                        if (z11) {
                            j17 = j6 | 274877906944L;
                        } else {
                            j17 = j6 | 137438953472L;
                        }
                        j6 = j17;
                    }
                } else {
                    z11 = false;
                }
                j8 = j6 & 1879049088;
                if (j8 != 0) {
                    if (z7) {
                        z12 = z10;
                    } else {
                        z12 = false;
                    }
                    if (j8 != 0) {
                        if (z12) {
                            j6 |= FileUtils.ONE_PB;
                        } else {
                            j6 |= 562949953421312L;
                        }
                    }
                } else {
                    z12 = false;
                }
                if ((j6 & 1126174784749568L) != 0) {
                    if ((j6 & FileUtils.ONE_PB) != 0) {
                        if (kVar4 != null) {
                            yVarS4 = kVar4.s4();
                        }
                        observableBoolean14 = observableBoolean3;
                        yVar2 = yVarS4;
                        z43 = z10;
                        if (yVar2 != null) {
                            observableBoolean15 = yVar2.y1;
                        } else {
                            observableBoolean15 = observableBoolean14;
                        }
                        R(8, observableBoolean15);
                        if (observableBoolean15 != null) {
                            z10 = observableBoolean15.b;
                            yVarS4 = yVar2;
                        } else {
                            yVarS4 = yVar2;
                            z10 = z43;
                        }
                    }
                    if ((j6 & 274877906944L) != 0) {
                        if (kVar4 != null) {
                            o0VarT4 = kVar4.t4();
                        }
                        if (o0VarT4 != null) {
                            observableBooleanH4 = o0VarT4.h4();
                        } else {
                            observableBooleanH4 = null;
                        }
                        z42 = z10;
                        R(15, observableBooleanH4);
                        if (observableBooleanH4 != null) {
                            z10 = z42;
                            z13 = observableBooleanH4.b;
                            yVar = yVarS4;
                        } else {
                            z10 = z42;
                        }
                        if ((j6 & 1610647616) != 0) {
                            if (!z11) {
                                z13 = false;
                            }
                            z14 = z13;
                        } else {
                            z14 = false;
                        }
                        j9 = j6 & 1879049088;
                        if (j9 != 0) {
                            if (!z12) {
                                z10 = false;
                            }
                            if (j9 != 0) {
                                if (z10) {
                                    j6 |= 18014398509481984L;
                                } else {
                                    j6 |= 9007199254740992L;
                                }
                            }
                        } else {
                            z10 = false;
                        }
                        if ((j6 & 18014398509481984L) != 0) {
                            if (kVar4 != null) {
                                o0VarT4 = kVar4.t4();
                            }
                            o0Var4 = o0VarT4;
                            if (o0Var4 != null) {
                                observableBoolean13 = o0Var4.W2;
                            } else {
                                observableBoolean13 = observableBoolean;
                            }
                            o0VarT4 = o0Var4;
                            R(9, observableBoolean13);
                            if (observableBoolean13 != null) {
                                z5 = observableBoolean13.b;
                            }
                            if ((j6 & 1681916418) != 0) {
                                if (z5) {
                                    j6 |= 4294967296L;
                                } else {
                                    j6 |= 2147483648L;
                                }
                            }
                            if ((j6 & 1677722112) != 0) {
                                if (z5) {
                                    j6 |= 17179869184L;
                                } else {
                                    j6 |= 8589934592L;
                                }
                            }
                            if ((j6 & 1614811650) != 0) {
                                if (z5) {
                                    j6 |= 17592186044416L;
                                } else {
                                    j6 |= 8796093022208L;
                                }
                            }
                            if ((j6 & 1610617344) != 0) {
                                if (z5) {
                                    j16 = j6 | 288230376151711744L;
                                } else {
                                    j16 = j6 | 144115188075855872L;
                                }
                                j6 = j16;
                            }
                            z15 = !z5;
                        } else {
                            z15 = false;
                        }
                        j10 = j6 & 1879049088;
                        if (j10 != 0) {
                            if (!z10) {
                                z15 = false;
                            }
                            if (j10 != 0) {
                                if (z15) {
                                    j6 |= 68719476736L;
                                } else {
                                    j6 |= 34359738368L;
                                }
                            }
                        } else {
                            z15 = false;
                        }
                        z16 = z15;
                        if ((j6 & 288248058532069376L) != 0) {
                            if (kVar4 != null) {
                                o0VarT4 = kVar4.t4();
                            }
                            o0Var3 = o0VarT4;
                            if ((j6 & 288230376151711744L) != 0) {
                                if (o0Var3 != null) {
                                    bVar4 = o0Var3.X2;
                                } else {
                                    bVar4 = bVar;
                                }
                                nVar2 = nVar;
                                if (bVar4 != null) {
                                    observableBoolean9 = bVar4.f47379d;
                                } else {
                                    observableBoolean9 = null;
                                }
                                bVar5 = bVar4;
                                R(12, observableBoolean9);
                                if (observableBoolean9 != null) {
                                    z38 = observableBoolean9.b;
                                    bVar = bVar5;
                                } else {
                                    bVar = bVar5;
                                }
                                j15 = j6 & 17592186044416L;
                                observableBoolean5 = observableBoolean9;
                                if (j15 != 0) {
                                    if (o0Var3 != null) {
                                        observableBoolean10 = o0Var3.q4;
                                    } else {
                                        observableBoolean10 = null;
                                    }
                                    z20 = z38;
                                    R(22, observableBoolean10);
                                    if (observableBoolean10 != null) {
                                        z39 = observableBoolean10.b;
                                    } else {
                                        z39 = false;
                                    }
                                    if (j15 != 0) {
                                        if (z39) {
                                            j6 |= 4398046511104L;
                                        } else {
                                            j6 |= 2199023255552L;
                                        }
                                    }
                                } else {
                                    z20 = z38;
                                    observableBoolean10 = null;
                                    z39 = false;
                                }
                                if ((j6 & 21474836480L) != 0) {
                                    observableBoolean4 = observableBoolean10;
                                    if (o0Var3 != null) {
                                        observableBoolean12 = o0Var3.x4;
                                    } else {
                                        observableBoolean12 = null;
                                    }
                                    z21 = z39;
                                    R(26, observableBoolean12);
                                    if (observableBoolean12 != null) {
                                        z40 = observableBoolean12.b;
                                    } else {
                                        z40 = false;
                                    }
                                    if ((j6 & 4294967296L) != 0) {
                                    }
                                    if ((j6 & 68719476736L) != 0) {
                                        boolean z5114 = z40;
                                        if (o0Var3 != null) {
                                            observableBoolean11 = o0Var3.i3;
                                        } else {
                                            observableBoolean11 = observableBoolean2;
                                        }
                                        boolean z5115 = z18;
                                        R(28, observableBoolean11);
                                        if (observableBoolean11 != null) {
                                            z41 = observableBoolean11.b;
                                        } else {
                                            z41 = z6;
                                        }
                                        if ((j6 & 1879048192) != 0) {
                                            if (z41) {
                                                j6 |= 281474976710656L;
                                            } else {
                                                j6 |= 140737488355328L;
                                            }
                                        }
                                        z17 = z41;
                                        o0Var2 = o0Var3;
                                        z19 = z5114;
                                        z18 = z5115;
                                    } else {
                                        boolean z68 = z40;
                                        o0Var2 = o0Var3;
                                        z19 = z68;
                                        z17 = z6;
                                    }
                                } else {
                                    observableBoolean4 = observableBoolean10;
                                    z21 = z39;
                                    z40 = false;
                                }
                                if ((j6 & 68719476736L) != 0) {
                                    boolean z5116 = z40;
                                    if (o0Var3 != null) {
                                        observableBoolean11 = o0Var3.i3;
                                    } else {
                                        observableBoolean11 = observableBoolean2;
                                    }
                                    boolean z5117 = z18;
                                    R(28, observableBoolean11);
                                    if (observableBoolean11 != null) {
                                        z41 = observableBoolean11.b;
                                    } else {
                                        z41 = z6;
                                    }
                                    if ((j6 & 1879048192) != 0) {
                                        if (z41) {
                                            j6 |= 281474976710656L;
                                        } else {
                                            j6 |= 140737488355328L;
                                        }
                                    }
                                    z17 = z41;
                                    o0Var2 = o0Var3;
                                    z19 = z5116;
                                    z18 = z5117;
                                } else {
                                    boolean z69 = z40;
                                    o0Var2 = o0Var3;
                                    z19 = z69;
                                    z17 = z6;
                                }
                            } else {
                                nVar2 = nVar;
                                observableBoolean9 = null;
                            }
                            z38 = false;
                            j15 = j6 & 17592186044416L;
                            observableBoolean5 = observableBoolean9;
                            if (j15 != 0) {
                                if (o0Var3 != null) {
                                    observableBoolean10 = o0Var3.q4;
                                } else {
                                    observableBoolean10 = null;
                                }
                                z20 = z38;
                                R(22, observableBoolean10);
                                if (observableBoolean10 != null) {
                                    z39 = observableBoolean10.b;
                                } else {
                                    z39 = false;
                                }
                                if (j15 != 0) {
                                    if (z39) {
                                        j6 |= 4398046511104L;
                                    } else {
                                        j6 |= 2199023255552L;
                                    }
                                }
                            } else {
                                z20 = z38;
                                observableBoolean10 = null;
                                z39 = false;
                            }
                            if ((j6 & 21474836480L) != 0) {
                                observableBoolean4 = observableBoolean10;
                                if (o0Var3 != null) {
                                    observableBoolean12 = o0Var3.x4;
                                } else {
                                    observableBoolean12 = null;
                                }
                                z21 = z39;
                                R(26, observableBoolean12);
                                if (observableBoolean12 != null) {
                                    z40 = observableBoolean12.b;
                                } else {
                                    z40 = false;
                                }
                                if ((j6 & 4294967296L) != 0) {
                                }
                                if ((j6 & 68719476736L) != 0) {
                                    boolean z5118 = z40;
                                    if (o0Var3 != null) {
                                        observableBoolean11 = o0Var3.i3;
                                    } else {
                                        observableBoolean11 = observableBoolean2;
                                    }
                                    boolean z5119 = z18;
                                    R(28, observableBoolean11);
                                    if (observableBoolean11 != null) {
                                        z41 = observableBoolean11.b;
                                    } else {
                                        z41 = z6;
                                    }
                                    if ((j6 & 1879048192) != 0) {
                                        if (z41) {
                                            j6 |= 281474976710656L;
                                        } else {
                                            j6 |= 140737488355328L;
                                        }
                                    }
                                    z17 = z41;
                                    o0Var2 = o0Var3;
                                    z19 = z5118;
                                    z18 = z5119;
                                } else {
                                    boolean z610 = z40;
                                    o0Var2 = o0Var3;
                                    z19 = z610;
                                    z17 = z6;
                                }
                            } else {
                                observableBoolean4 = observableBoolean10;
                                z21 = z39;
                                z40 = false;
                            }
                            if ((j6 & 68719476736L) != 0) {
                                boolean z51110 = z40;
                                if (o0Var3 != null) {
                                    observableBoolean11 = o0Var3.i3;
                                } else {
                                    observableBoolean11 = observableBoolean2;
                                }
                                boolean z51111 = z18;
                                R(28, observableBoolean11);
                                if (observableBoolean11 != null) {
                                    z41 = observableBoolean11.b;
                                } else {
                                    z41 = z6;
                                }
                                if ((j6 & 1879048192) != 0) {
                                    if (z41) {
                                        j6 |= 281474976710656L;
                                    } else {
                                        j6 |= 140737488355328L;
                                    }
                                }
                                z17 = z41;
                                o0Var2 = o0Var3;
                                z19 = z51110;
                                z18 = z51111;
                            } else {
                                boolean z611 = z40;
                                o0Var2 = o0Var3;
                                z19 = z611;
                                z17 = z6;
                            }
                        } else {
                            nVar2 = nVar;
                            o0Var2 = o0VarT4;
                            z17 = z6;
                            z18 = false;
                            z19 = false;
                            observableBoolean4 = null;
                            observableBoolean5 = null;
                            z20 = false;
                            z21 = false;
                        }
                        j11 = j6 & 1681916418;
                        if (j11 != 0) {
                            if (!z5) {
                                z18 = false;
                            }
                            if (j11 != 0) {
                                if (z18) {
                                    j6 |= FileUtils.ONE_EB;
                                } else {
                                    j6 |= 576460752303423488L;
                                }
                            }
                        } else {
                            z18 = false;
                        }
                        if ((j6 & 1677722112) != 0) {
                            if (!z5) {
                                z19 = false;
                            }
                            z22 = z19;
                        } else {
                            z22 = false;
                        }
                        if ((j6 & 1879049088) != 0) {
                            if (z16) {
                                z37 = z17;
                            } else {
                                z37 = false;
                            }
                            z23 = z37;
                        } else {
                            z23 = false;
                        }
                        if ((j6 & 1610617344) != 0) {
                            if (z5) {
                                z36 = z20;
                            } else {
                                z36 = false;
                            }
                            z24 = z36;
                        } else {
                            z24 = false;
                        }
                        if ((j6 & FileUtils.ONE_EB) != 0) {
                            if (o0Var2 != null) {
                                observableBoolean8 = o0Var2.q4;
                            } else {
                                observableBoolean8 = observableBoolean4;
                            }
                            R(22, observableBoolean8);
                            if (observableBoolean8 != null) {
                                z21 = observableBoolean8.b;
                            }
                            if ((j6 & 17592186044416L) != 0) {
                                if (z21) {
                                    j6 |= 4398046511104L;
                                } else {
                                    j6 |= 2199023255552L;
                                }
                            }
                            z25 = !z21;
                        } else {
                            z25 = false;
                        }
                        j12 = j6 & 1681916418;
                        if (j12 != 0) {
                            if (!z18) {
                                z25 = false;
                            }
                            if (j12 != 0) {
                                if (z25) {
                                    j6 |= 72057594037927936L;
                                } else {
                                    j6 |= 36028797018963968L;
                                }
                            }
                        } else {
                            z25 = false;
                        }
                        if ((j6 & 72059793061183488L) != 0) {
                            if (o0Var2 != null) {
                                observableBoolean7 = o0Var2.r4;
                            } else {
                                observableBoolean7 = null;
                            }
                            z26 = z25;
                            R(1, observableBoolean7);
                            if (observableBoolean7 != null) {
                                z27 = observableBoolean7.b;
                            } else {
                                z27 = false;
                            }
                            if ((j6 & 72057594037927936L) != 0) {
                            }
                            if ((j6 & 17592186044416L) != 0) {
                                z27 = false;
                            } else if (z21) {
                                z27 = true;
                            }
                            if ((j6 & 1681916418) != 0) {
                                z28 = false;
                            } else {
                                z28 = false;
                            }
                            j13 = j6 & 1614811650;
                            if (j13 != 0) {
                                if (!z5) {
                                    z27 = false;
                                }
                                if (j13 != 0) {
                                    if (z27) {
                                        j6 |= 70368744177664L;
                                    } else {
                                        j6 |= 35184372088832L;
                                    }
                                }
                            } else {
                                z27 = false;
                            }
                            if ((j6 & 70368744177664L) != 0) {
                                if (o0Var2 != null) {
                                    bVar3 = o0Var2.X2;
                                } else {
                                    bVar3 = bVar;
                                }
                                if (bVar3 != null) {
                                    observableBoolean6 = bVar3.f47379d;
                                } else {
                                    observableBoolean6 = observableBoolean5;
                                }
                                in.swiggy.android.doutils.viewmodels.b bVar11 = bVar3;
                                R(12, observableBoolean6);
                                if (observableBoolean6 != null) {
                                    z20 = observableBoolean6.b;
                                }
                                z29 = !z20;
                                bVar2 = bVar11;
                            } else {
                                bVar2 = bVar;
                                z29 = false;
                            }
                            j14 = j6 & 1614811650;
                            if (j14 != 0) {
                                if (z27) {
                                    z35 = z29;
                                } else {
                                    z35 = false;
                                }
                                z30 = z35;
                            } else {
                                z30 = false;
                            }
                            z31 = z30;
                            if ((j6 & 1610743808) != 0) {
                                if (!this.w.m()) {
                                    com.facebook.appevents.c.z0((ViewStub) this.w.f6552a, z);
                                }
                                if (this.w.m()) {
                                    ((androidx.databinding.z) this.w.b).N(225, kVar);
                                }
                            }
                            if ((j6 & j4) != 0) {
                                float f6 = i2;
                                this.y.setTranslationY(f6);
                                this.H.setTranslationY(f6);
                            }
                            if ((j6 & 1610647616) != 0) {
                                com.facebook.appevents.c.z0(this.z, z14);
                            }
                            if ((j6 & 1610612736) != 0) {
                                this.A.Z(i1VarB5);
                                this.A.a0(o0Var2);
                                this.C.Z(bVar2);
                                if (this.E.m()) {
                                    ((androidx.databinding.z) this.E.b).N(143, Integer.valueOf(iIntValue));
                                }
                                if (this.E.m()) {
                                    ((androidx.databinding.z) this.E.b).N(225, dVar);
                                }
                                kotlin.jvm.internal.m.j0(this.F.f10142e, i5);
                                this.F.a0(eVar);
                                com.facebook.appevents.c.o0(this.I.f10142e, p0Var);
                                this.I.Z(cVar);
                                this.K.a0(yVar);
                                this.L.Z(b2VarY4);
                            }
                            if (j14 != 0) {
                                if (this.B.m()) {
                                    z34 = z31;
                                    com.facebook.appevents.c.z0((ViewStub) this.B.f6552a, z34);
                                } else {
                                    z34 = z31;
                                }
                                if (this.B.m()) {
                                    ((androidx.databinding.z) this.B.b).N(96, Boolean.valueOf(z34));
                                }
                            }
                            if ((j6 & 1611137024) != 0) {
                                if (this.B.m()) {
                                    nVar3 = nVar2;
                                    i8 = 225;
                                    ((androidx.databinding.z) this.B.b).N(225, nVar3);
                                } else {
                                    nVar3 = nVar2;
                                    i8 = 225;
                                }
                                if (this.D.m()) {
                                    ((androidx.databinding.z) this.D.b).N(i8, nVar3);
                                }
                            }
                            if ((j6 & 1610617344) != 0) {
                                com.facebook.appevents.c.z0(this.C.f10142e, z24);
                            }
                            if ((j6 & 1681916418) != 0) {
                                if (this.D.m()) {
                                    z33 = z28;
                                    com.facebook.appevents.c.z0((ViewStub) this.D.f6552a, z33);
                                } else {
                                    z33 = z28;
                                }
                                if (this.D.m()) {
                                    ((androidx.databinding.z) this.D.b).N(96, Boolean.valueOf(z33));
                                }
                            }
                            if ((j6 & j3) != 0) {
                                ((androidx.databinding.z) this.E.b).N(23, Integer.valueOf(i6));
                            }
                            if ((j6 & 1677722112) != 0) {
                                if (this.E.m()) {
                                    z32 = z22;
                                    com.facebook.appevents.c.z0((ViewStub) this.E.f6552a, z32);
                                } else {
                                    z32 = z22;
                                }
                                if (this.E.m()) {
                                    ((androidx.databinding.z) this.E.b).N(96, Boolean.valueOf(z32));
                                }
                            }
                            if ((j6 & FileUtils.ONE_GB) != 0) {
                                this.F.Z(200);
                            }
                            if ((j6 & 1610629120) != 0) {
                                com.facebook.appevents.c.z0(this.F.f10142e, z3);
                            }
                            if ((j6 & 1612709888) != 0) {
                                com.facebook.appevents.c.z0(this.G, z2);
                            }
                            if ((j6 & 1610678280) != 0) {
                                in.swiggy.android.network.interceptors.v.F(this.N, i7);
                            }
                            if ((j6 & 1879048192) != 0) {
                                kotlin.jvm.internal.m.d(this.N, i18);
                                com.facebook.appevents.c.z0(this.O, z17);
                            }
                            if ((j6 & j5) != 0) {
                                in.swiggy.android.commonsui.bindingadapters.g.w0(this.H, z8, fD, true);
                            }
                            if ((j6 & 1744830464) != 0) {
                                in.swiggy.android.mxn.bindingadapters.w.q(this.J, c0105b);
                            }
                            if ((j6 & 1610612752) != 0) {
                                com.facebook.appevents.c.z0(this.J, z9);
                            }
                            if ((j6 & 1879049088) != 0) {
                                com.facebook.appevents.c.z0(this.L.f10142e, z23);
                            }
                            this.A.h();
                            this.C.h();
                            this.F.h();
                            this.I.h();
                            this.K.h();
                            this.L.h();
                            zVar = (androidx.databinding.z) this.w.b;
                            if (zVar != null) {
                                zVar.h();
                            }
                            zVar2 = (androidx.databinding.z) this.B.b;
                            if (zVar2 != null) {
                                zVar2.h();
                            }
                            zVar3 = (androidx.databinding.z) this.D.b;
                            if (zVar3 != null) {
                                zVar3.h();
                            }
                            zVar4 = (androidx.databinding.z) this.E.b;
                            if (zVar4 != null) {
                                zVar4.h();
                            }
                        }
                        z26 = z25;
                        z27 = false;
                        if ((j6 & 17592186044416L) != 0) {
                            z27 = false;
                        } else if (z21) {
                            z27 = true;
                        }
                        if ((j6 & 1681916418) != 0) {
                            z28 = false;
                        } else {
                            z28 = false;
                        }
                        j13 = j6 & 1614811650;
                        if (j13 != 0) {
                            if (!z5) {
                                z27 = false;
                            }
                            if (j13 != 0) {
                                if (z27) {
                                    j6 |= 70368744177664L;
                                } else {
                                    j6 |= 35184372088832L;
                                }
                            }
                        } else {
                            z27 = false;
                        }
                        if ((j6 & 70368744177664L) != 0) {
                            if (o0Var2 != null) {
                                bVar3 = o0Var2.X2;
                            } else {
                                bVar3 = bVar;
                            }
                            if (bVar3 != null) {
                                observableBoolean6 = bVar3.f47379d;
                            } else {
                                observableBoolean6 = observableBoolean5;
                            }
                            in.swiggy.android.doutils.viewmodels.b bVar12 = bVar3;
                            R(12, observableBoolean6);
                            if (observableBoolean6 != null) {
                                z20 = observableBoolean6.b;
                            }
                            z29 = !z20;
                            bVar2 = bVar12;
                        } else {
                            bVar2 = bVar;
                            z29 = false;
                        }
                        j14 = j6 & 1614811650;
                        if (j14 != 0) {
                            if (z27) {
                                z35 = z29;
                            } else {
                                z35 = false;
                            }
                            z30 = z35;
                        } else {
                            z30 = false;
                        }
                        z31 = z30;
                        if ((j6 & 1610743808) != 0) {
                            if (!this.w.m()) {
                                com.facebook.appevents.c.z0((ViewStub) this.w.f6552a, z);
                            }
                            if (this.w.m()) {
                                ((androidx.databinding.z) this.w.b).N(225, kVar);
                            }
                        }
                        if ((j6 & j4) != 0) {
                            float f7 = i2;
                            this.y.setTranslationY(f7);
                            this.H.setTranslationY(f7);
                        }
                        if ((j6 & 1610647616) != 0) {
                            com.facebook.appevents.c.z0(this.z, z14);
                        }
                        if ((j6 & 1610612736) != 0) {
                            this.A.Z(i1VarB5);
                            this.A.a0(o0Var2);
                            this.C.Z(bVar2);
                            if (this.E.m()) {
                                ((androidx.databinding.z) this.E.b).N(143, Integer.valueOf(iIntValue));
                            }
                            if (this.E.m()) {
                                ((androidx.databinding.z) this.E.b).N(225, dVar);
                            }
                            kotlin.jvm.internal.m.j0(this.F.f10142e, i5);
                            this.F.a0(eVar);
                            com.facebook.appevents.c.o0(this.I.f10142e, p0Var);
                            this.I.Z(cVar);
                            this.K.a0(yVar);
                            this.L.Z(b2VarY4);
                        }
                        if (j14 != 0) {
                            if (this.B.m()) {
                                z34 = z31;
                                com.facebook.appevents.c.z0((ViewStub) this.B.f6552a, z34);
                            } else {
                                z34 = z31;
                            }
                            if (this.B.m()) {
                                ((androidx.databinding.z) this.B.b).N(96, Boolean.valueOf(z34));
                            }
                        }
                        if ((j6 & 1611137024) != 0) {
                            if (this.B.m()) {
                                nVar3 = nVar2;
                                i8 = 225;
                                ((androidx.databinding.z) this.B.b).N(225, nVar3);
                            } else {
                                nVar3 = nVar2;
                                i8 = 225;
                            }
                            if (this.D.m()) {
                                ((androidx.databinding.z) this.D.b).N(i8, nVar3);
                            }
                        }
                        if ((j6 & 1610617344) != 0) {
                            com.facebook.appevents.c.z0(this.C.f10142e, z24);
                        }
                        if ((j6 & 1681916418) != 0) {
                            if (this.D.m()) {
                                z33 = z28;
                                com.facebook.appevents.c.z0((ViewStub) this.D.f6552a, z33);
                            } else {
                                z33 = z28;
                            }
                            if (this.D.m()) {
                                ((androidx.databinding.z) this.D.b).N(96, Boolean.valueOf(z33));
                            }
                        }
                        if ((j6 & j3) != 0) {
                            ((androidx.databinding.z) this.E.b).N(23, Integer.valueOf(i6));
                        }
                        if ((j6 & 1677722112) != 0) {
                            if (this.E.m()) {
                                z32 = z22;
                                com.facebook.appevents.c.z0((ViewStub) this.E.f6552a, z32);
                            } else {
                                z32 = z22;
                            }
                            if (this.E.m()) {
                                ((androidx.databinding.z) this.E.b).N(96, Boolean.valueOf(z32));
                            }
                        }
                        if ((j6 & FileUtils.ONE_GB) != 0) {
                            this.F.Z(200);
                        }
                        if ((j6 & 1610629120) != 0) {
                            com.facebook.appevents.c.z0(this.F.f10142e, z3);
                        }
                        if ((j6 & 1612709888) != 0) {
                            com.facebook.appevents.c.z0(this.G, z2);
                        }
                        if ((j6 & 1610678280) != 0) {
                            in.swiggy.android.network.interceptors.v.F(this.N, i7);
                        }
                        if ((j6 & 1879048192) != 0) {
                            kotlin.jvm.internal.m.d(this.N, i18);
                            com.facebook.appevents.c.z0(this.O, z17);
                        }
                        if ((j6 & j5) != 0) {
                            in.swiggy.android.commonsui.bindingadapters.g.w0(this.H, z8, fD, true);
                        }
                        if ((j6 & 1744830464) != 0) {
                            in.swiggy.android.mxn.bindingadapters.w.q(this.J, c0105b);
                        }
                        if ((j6 & 1610612752) != 0) {
                            com.facebook.appevents.c.z0(this.J, z9);
                        }
                        if ((j6 & 1879049088) != 0) {
                            com.facebook.appevents.c.z0(this.L.f10142e, z23);
                        }
                        this.A.h();
                        this.C.h();
                        this.F.h();
                        this.I.h();
                        this.K.h();
                        this.L.h();
                        zVar = (androidx.databinding.z) this.w.b;
                        if (zVar != null) {
                            zVar.h();
                        }
                        zVar2 = (androidx.databinding.z) this.B.b;
                        if (zVar2 != null) {
                            zVar2.h();
                        }
                        zVar3 = (androidx.databinding.z) this.D.b;
                        if (zVar3 != null) {
                            zVar3.h();
                        }
                        zVar4 = (androidx.databinding.z) this.E.b;
                        if (zVar4 != null) {
                            zVar4.h();
                        }
                    }
                }
                yVar = yVarS4;
                z13 = false;
                if ((j6 & 1610647616) != 0) {
                    if (!z11) {
                        z13 = false;
                    }
                    z14 = z13;
                } else {
                    z14 = false;
                }
                j9 = j6 & 1879049088;
                if (j9 != 0) {
                    if (!z12) {
                        z10 = false;
                    }
                    if (j9 != 0) {
                        if (z10) {
                            j6 |= 18014398509481984L;
                        } else {
                            j6 |= 9007199254740992L;
                        }
                    }
                } else {
                    z10 = false;
                }
                if ((j6 & 18014398509481984L) != 0) {
                    if (kVar4 != null) {
                        o0VarT4 = kVar4.t4();
                    }
                    o0Var4 = o0VarT4;
                    if (o0Var4 != null) {
                        observableBoolean13 = o0Var4.W2;
                    } else {
                        observableBoolean13 = observableBoolean;
                    }
                    o0VarT4 = o0Var4;
                    R(9, observableBoolean13);
                    if (observableBoolean13 != null) {
                        z5 = observableBoolean13.b;
                    }
                    if ((j6 & 1681916418) != 0) {
                        if (z5) {
                            j6 |= 4294967296L;
                        } else {
                            j6 |= 2147483648L;
                        }
                    }
                    if ((j6 & 1677722112) != 0) {
                        if (z5) {
                            j6 |= 17179869184L;
                        } else {
                            j6 |= 8589934592L;
                        }
                    }
                    if ((j6 & 1614811650) != 0) {
                        if (z5) {
                            j6 |= 17592186044416L;
                        } else {
                            j6 |= 8796093022208L;
                        }
                    }
                    if ((j6 & 1610617344) != 0) {
                        if (z5) {
                            j16 = j6 | 288230376151711744L;
                        } else {
                            j16 = j6 | 144115188075855872L;
                        }
                        j6 = j16;
                    }
                    z15 = !z5;
                } else {
                    z15 = false;
                }
                j10 = j6 & 1879049088;
                if (j10 != 0) {
                    if (!z10) {
                        z15 = false;
                    }
                    if (j10 != 0) {
                        if (z15) {
                            j6 |= 68719476736L;
                        } else {
                            j6 |= 34359738368L;
                        }
                    }
                } else {
                    z15 = false;
                }
                z16 = z15;
                if ((j6 & 288248058532069376L) != 0) {
                    if (kVar4 != null) {
                        o0VarT4 = kVar4.t4();
                    }
                    o0Var3 = o0VarT4;
                    if ((j6 & 288230376151711744L) != 0) {
                        if (o0Var3 != null) {
                            bVar4 = o0Var3.X2;
                        } else {
                            bVar4 = bVar;
                        }
                        nVar2 = nVar;
                        if (bVar4 != null) {
                            observableBoolean9 = bVar4.f47379d;
                        } else {
                            observableBoolean9 = null;
                        }
                        bVar5 = bVar4;
                        R(12, observableBoolean9);
                        if (observableBoolean9 != null) {
                            z38 = observableBoolean9.b;
                            bVar = bVar5;
                        } else {
                            bVar = bVar5;
                        }
                        j15 = j6 & 17592186044416L;
                        observableBoolean5 = observableBoolean9;
                        if (j15 != 0) {
                            if (o0Var3 != null) {
                                observableBoolean10 = o0Var3.q4;
                            } else {
                                observableBoolean10 = null;
                            }
                            z20 = z38;
                            R(22, observableBoolean10);
                            if (observableBoolean10 != null) {
                                z39 = observableBoolean10.b;
                            } else {
                                z39 = false;
                            }
                            if (j15 != 0) {
                                if (z39) {
                                    j6 |= 4398046511104L;
                                } else {
                                    j6 |= 2199023255552L;
                                }
                            }
                        } else {
                            z20 = z38;
                            observableBoolean10 = null;
                            z39 = false;
                        }
                        if ((j6 & 21474836480L) != 0) {
                            observableBoolean4 = observableBoolean10;
                            if (o0Var3 != null) {
                                observableBoolean12 = o0Var3.x4;
                            } else {
                                observableBoolean12 = null;
                            }
                            z21 = z39;
                            R(26, observableBoolean12);
                            if (observableBoolean12 != null) {
                                z40 = observableBoolean12.b;
                            } else {
                                z40 = false;
                            }
                            if ((j6 & 4294967296L) != 0) {
                            }
                            if ((j6 & 68719476736L) != 0) {
                                boolean z51112 = z40;
                                if (o0Var3 != null) {
                                    observableBoolean11 = o0Var3.i3;
                                } else {
                                    observableBoolean11 = observableBoolean2;
                                }
                                boolean z51113 = z18;
                                R(28, observableBoolean11);
                                if (observableBoolean11 != null) {
                                    z41 = observableBoolean11.b;
                                } else {
                                    z41 = z6;
                                }
                                if ((j6 & 1879048192) != 0) {
                                    if (z41) {
                                        j6 |= 281474976710656L;
                                    } else {
                                        j6 |= 140737488355328L;
                                    }
                                }
                                z17 = z41;
                                o0Var2 = o0Var3;
                                z19 = z51112;
                                z18 = z51113;
                            } else {
                                boolean z612 = z40;
                                o0Var2 = o0Var3;
                                z19 = z612;
                                z17 = z6;
                            }
                        } else {
                            observableBoolean4 = observableBoolean10;
                            z21 = z39;
                            z40 = false;
                        }
                        if ((j6 & 68719476736L) != 0) {
                            boolean z51114 = z40;
                            if (o0Var3 != null) {
                                observableBoolean11 = o0Var3.i3;
                            } else {
                                observableBoolean11 = observableBoolean2;
                            }
                            boolean z51115 = z18;
                            R(28, observableBoolean11);
                            if (observableBoolean11 != null) {
                                z41 = observableBoolean11.b;
                            } else {
                                z41 = z6;
                            }
                            if ((j6 & 1879048192) != 0) {
                                if (z41) {
                                    j6 |= 281474976710656L;
                                } else {
                                    j6 |= 140737488355328L;
                                }
                            }
                            z17 = z41;
                            o0Var2 = o0Var3;
                            z19 = z51114;
                            z18 = z51115;
                        } else {
                            boolean z613 = z40;
                            o0Var2 = o0Var3;
                            z19 = z613;
                            z17 = z6;
                        }
                    } else {
                        nVar2 = nVar;
                        observableBoolean9 = null;
                    }
                    z38 = false;
                    j15 = j6 & 17592186044416L;
                    observableBoolean5 = observableBoolean9;
                    if (j15 != 0) {
                        if (o0Var3 != null) {
                            observableBoolean10 = o0Var3.q4;
                        } else {
                            observableBoolean10 = null;
                        }
                        z20 = z38;
                        R(22, observableBoolean10);
                        if (observableBoolean10 != null) {
                            z39 = observableBoolean10.b;
                        } else {
                            z39 = false;
                        }
                        if (j15 != 0) {
                            if (z39) {
                                j6 |= 4398046511104L;
                            } else {
                                j6 |= 2199023255552L;
                            }
                        }
                    } else {
                        z20 = z38;
                        observableBoolean10 = null;
                        z39 = false;
                    }
                    if ((j6 & 21474836480L) != 0) {
                        observableBoolean4 = observableBoolean10;
                        if (o0Var3 != null) {
                            observableBoolean12 = o0Var3.x4;
                        } else {
                            observableBoolean12 = null;
                        }
                        z21 = z39;
                        R(26, observableBoolean12);
                        if (observableBoolean12 != null) {
                            z40 = observableBoolean12.b;
                        } else {
                            z40 = false;
                        }
                        if ((j6 & 4294967296L) != 0) {
                        }
                        if ((j6 & 68719476736L) != 0) {
                            boolean z51116 = z40;
                            if (o0Var3 != null) {
                                observableBoolean11 = o0Var3.i3;
                            } else {
                                observableBoolean11 = observableBoolean2;
                            }
                            boolean z51117 = z18;
                            R(28, observableBoolean11);
                            if (observableBoolean11 != null) {
                                z41 = observableBoolean11.b;
                            } else {
                                z41 = z6;
                            }
                            if ((j6 & 1879048192) != 0) {
                                if (z41) {
                                    j6 |= 281474976710656L;
                                } else {
                                    j6 |= 140737488355328L;
                                }
                            }
                            z17 = z41;
                            o0Var2 = o0Var3;
                            z19 = z51116;
                            z18 = z51117;
                        } else {
                            boolean z614 = z40;
                            o0Var2 = o0Var3;
                            z19 = z614;
                            z17 = z6;
                        }
                    } else {
                        observableBoolean4 = observableBoolean10;
                        z21 = z39;
                        z40 = false;
                    }
                    if ((j6 & 68719476736L) != 0) {
                        boolean z51118 = z40;
                        if (o0Var3 != null) {
                            observableBoolean11 = o0Var3.i3;
                        } else {
                            observableBoolean11 = observableBoolean2;
                        }
                        boolean z51119 = z18;
                        R(28, observableBoolean11);
                        if (observableBoolean11 != null) {
                            z41 = observableBoolean11.b;
                        } else {
                            z41 = z6;
                        }
                        if ((j6 & 1879048192) != 0) {
                            if (z41) {
                                j6 |= 281474976710656L;
                            } else {
                                j6 |= 140737488355328L;
                            }
                        }
                        z17 = z41;
                        o0Var2 = o0Var3;
                        z19 = z51118;
                        z18 = z51119;
                    } else {
                        boolean z615 = z40;
                        o0Var2 = o0Var3;
                        z19 = z615;
                        z17 = z6;
                    }
                } else {
                    nVar2 = nVar;
                    o0Var2 = o0VarT4;
                    z17 = z6;
                    z18 = false;
                    z19 = false;
                    observableBoolean4 = null;
                    observableBoolean5 = null;
                    z20 = false;
                    z21 = false;
                }
                j11 = j6 & 1681916418;
                if (j11 != 0) {
                    if (!z5) {
                        z18 = false;
                    }
                    if (j11 != 0) {
                        if (z18) {
                            j6 |= FileUtils.ONE_EB;
                        } else {
                            j6 |= 576460752303423488L;
                        }
                    }
                } else {
                    z18 = false;
                }
                if ((j6 & 1677722112) != 0) {
                    if (!z5) {
                        z19 = false;
                    }
                    z22 = z19;
                } else {
                    z22 = false;
                }
                if ((j6 & 1879049088) != 0) {
                    if (z16) {
                        z37 = z17;
                    } else {
                        z37 = false;
                    }
                    z23 = z37;
                } else {
                    z23 = false;
                }
                if ((j6 & 1610617344) != 0) {
                    if (z5) {
                        z36 = z20;
                    } else {
                        z36 = false;
                    }
                    z24 = z36;
                } else {
                    z24 = false;
                }
                if ((j6 & FileUtils.ONE_EB) != 0) {
                    if (o0Var2 != null) {
                        observableBoolean8 = o0Var2.q4;
                    } else {
                        observableBoolean8 = observableBoolean4;
                    }
                    R(22, observableBoolean8);
                    if (observableBoolean8 != null) {
                        z21 = observableBoolean8.b;
                    }
                    if ((j6 & 17592186044416L) != 0) {
                        if (z21) {
                            j6 |= 4398046511104L;
                        } else {
                            j6 |= 2199023255552L;
                        }
                    }
                    z25 = !z21;
                } else {
                    z25 = false;
                }
                j12 = j6 & 1681916418;
                if (j12 != 0) {
                    if (!z18) {
                        z25 = false;
                    }
                    if (j12 != 0) {
                        if (z25) {
                            j6 |= 72057594037927936L;
                        } else {
                            j6 |= 36028797018963968L;
                        }
                    }
                } else {
                    z25 = false;
                }
                if ((j6 & 72059793061183488L) != 0) {
                    if (o0Var2 != null) {
                        observableBoolean7 = o0Var2.r4;
                    } else {
                        observableBoolean7 = null;
                    }
                    z26 = z25;
                    R(1, observableBoolean7);
                    if (observableBoolean7 != null) {
                        z27 = observableBoolean7.b;
                    } else {
                        z27 = false;
                    }
                    if ((j6 & 72057594037927936L) != 0) {
                    }
                    if ((j6 & 17592186044416L) != 0) {
                        z27 = false;
                    } else if (z21) {
                        z27 = true;
                    }
                    if ((j6 & 1681916418) != 0) {
                        z28 = false;
                    } else {
                        z28 = false;
                    }
                    j13 = j6 & 1614811650;
                    if (j13 != 0) {
                        if (!z5) {
                            z27 = false;
                        }
                        if (j13 != 0) {
                            if (z27) {
                                j6 |= 70368744177664L;
                            } else {
                                j6 |= 35184372088832L;
                            }
                        }
                    } else {
                        z27 = false;
                    }
                    if ((j6 & 70368744177664L) != 0) {
                        if (o0Var2 != null) {
                            bVar3 = o0Var2.X2;
                        } else {
                            bVar3 = bVar;
                        }
                        if (bVar3 != null) {
                            observableBoolean6 = bVar3.f47379d;
                        } else {
                            observableBoolean6 = observableBoolean5;
                        }
                        in.swiggy.android.doutils.viewmodels.b bVar13 = bVar3;
                        R(12, observableBoolean6);
                        if (observableBoolean6 != null) {
                            z20 = observableBoolean6.b;
                        }
                        z29 = !z20;
                        bVar2 = bVar13;
                    } else {
                        bVar2 = bVar;
                        z29 = false;
                    }
                    j14 = j6 & 1614811650;
                    if (j14 != 0) {
                        if (z27) {
                            z35 = z29;
                        } else {
                            z35 = false;
                        }
                        z30 = z35;
                    } else {
                        z30 = false;
                    }
                    z31 = z30;
                    if ((j6 & 1610743808) != 0) {
                        if (!this.w.m()) {
                            com.facebook.appevents.c.z0((ViewStub) this.w.f6552a, z);
                        }
                        if (this.w.m()) {
                            ((androidx.databinding.z) this.w.b).N(225, kVar);
                        }
                    }
                    if ((j6 & j4) != 0) {
                        float f8 = i2;
                        this.y.setTranslationY(f8);
                        this.H.setTranslationY(f8);
                    }
                    if ((j6 & 1610647616) != 0) {
                        com.facebook.appevents.c.z0(this.z, z14);
                    }
                    if ((j6 & 1610612736) != 0) {
                        this.A.Z(i1VarB5);
                        this.A.a0(o0Var2);
                        this.C.Z(bVar2);
                        if (this.E.m()) {
                            ((androidx.databinding.z) this.E.b).N(143, Integer.valueOf(iIntValue));
                        }
                        if (this.E.m()) {
                            ((androidx.databinding.z) this.E.b).N(225, dVar);
                        }
                        kotlin.jvm.internal.m.j0(this.F.f10142e, i5);
                        this.F.a0(eVar);
                        com.facebook.appevents.c.o0(this.I.f10142e, p0Var);
                        this.I.Z(cVar);
                        this.K.a0(yVar);
                        this.L.Z(b2VarY4);
                    }
                    if (j14 != 0) {
                        if (this.B.m()) {
                            z34 = z31;
                            com.facebook.appevents.c.z0((ViewStub) this.B.f6552a, z34);
                        } else {
                            z34 = z31;
                        }
                        if (this.B.m()) {
                            ((androidx.databinding.z) this.B.b).N(96, Boolean.valueOf(z34));
                        }
                    }
                    if ((j6 & 1611137024) != 0) {
                        if (this.B.m()) {
                            nVar3 = nVar2;
                            i8 = 225;
                            ((androidx.databinding.z) this.B.b).N(225, nVar3);
                        } else {
                            nVar3 = nVar2;
                            i8 = 225;
                        }
                        if (this.D.m()) {
                            ((androidx.databinding.z) this.D.b).N(i8, nVar3);
                        }
                    }
                    if ((j6 & 1610617344) != 0) {
                        com.facebook.appevents.c.z0(this.C.f10142e, z24);
                    }
                    if ((j6 & 1681916418) != 0) {
                        if (this.D.m()) {
                            z33 = z28;
                            com.facebook.appevents.c.z0((ViewStub) this.D.f6552a, z33);
                        } else {
                            z33 = z28;
                        }
                        if (this.D.m()) {
                            ((androidx.databinding.z) this.D.b).N(96, Boolean.valueOf(z33));
                        }
                    }
                    if ((j6 & j3) != 0) {
                        ((androidx.databinding.z) this.E.b).N(23, Integer.valueOf(i6));
                    }
                    if ((j6 & 1677722112) != 0) {
                        if (this.E.m()) {
                            z32 = z22;
                            com.facebook.appevents.c.z0((ViewStub) this.E.f6552a, z32);
                        } else {
                            z32 = z22;
                        }
                        if (this.E.m()) {
                            ((androidx.databinding.z) this.E.b).N(96, Boolean.valueOf(z32));
                        }
                    }
                    if ((j6 & FileUtils.ONE_GB) != 0) {
                        this.F.Z(200);
                    }
                    if ((j6 & 1610629120) != 0) {
                        com.facebook.appevents.c.z0(this.F.f10142e, z3);
                    }
                    if ((j6 & 1612709888) != 0) {
                        com.facebook.appevents.c.z0(this.G, z2);
                    }
                    if ((j6 & 1610678280) != 0) {
                        in.swiggy.android.network.interceptors.v.F(this.N, i7);
                    }
                    if ((j6 & 1879048192) != 0) {
                        kotlin.jvm.internal.m.d(this.N, i18);
                        com.facebook.appevents.c.z0(this.O, z17);
                    }
                    if ((j6 & j5) != 0) {
                        in.swiggy.android.commonsui.bindingadapters.g.w0(this.H, z8, fD, true);
                    }
                    if ((j6 & 1744830464) != 0) {
                        in.swiggy.android.mxn.bindingadapters.w.q(this.J, c0105b);
                    }
                    if ((j6 & 1610612752) != 0) {
                        com.facebook.appevents.c.z0(this.J, z9);
                    }
                    if ((j6 & 1879049088) != 0) {
                        com.facebook.appevents.c.z0(this.L.f10142e, z23);
                    }
                    this.A.h();
                    this.C.h();
                    this.F.h();
                    this.I.h();
                    this.K.h();
                    this.L.h();
                    zVar = (androidx.databinding.z) this.w.b;
                    if (zVar != null) {
                        zVar.h();
                    }
                    zVar2 = (androidx.databinding.z) this.B.b;
                    if (zVar2 != null) {
                        zVar2.h();
                    }
                    zVar3 = (androidx.databinding.z) this.D.b;
                    if (zVar3 != null) {
                        zVar3.h();
                    }
                    zVar4 = (androidx.databinding.z) this.E.b;
                    if (zVar4 != null) {
                        zVar4.h();
                    }
                }
                z26 = z25;
                z27 = false;
                if ((j6 & 17592186044416L) != 0) {
                    z27 = false;
                } else if (z21) {
                    z27 = true;
                }
                if ((j6 & 1681916418) != 0) {
                    z28 = false;
                } else {
                    z28 = false;
                }
                j13 = j6 & 1614811650;
                if (j13 != 0) {
                    if (!z5) {
                        z27 = false;
                    }
                    if (j13 != 0) {
                        if (z27) {
                            j6 |= 70368744177664L;
                        } else {
                            j6 |= 35184372088832L;
                        }
                    }
                } else {
                    z27 = false;
                }
                if ((j6 & 70368744177664L) != 0) {
                    if (o0Var2 != null) {
                        bVar3 = o0Var2.X2;
                    } else {
                        bVar3 = bVar;
                    }
                    if (bVar3 != null) {
                        observableBoolean6 = bVar3.f47379d;
                    } else {
                        observableBoolean6 = observableBoolean5;
                    }
                    in.swiggy.android.doutils.viewmodels.b bVar14 = bVar3;
                    R(12, observableBoolean6);
                    if (observableBoolean6 != null) {
                        z20 = observableBoolean6.b;
                    }
                    z29 = !z20;
                    bVar2 = bVar14;
                } else {
                    bVar2 = bVar;
                    z29 = false;
                }
                j14 = j6 & 1614811650;
                if (j14 != 0) {
                    if (z27) {
                        z35 = z29;
                    } else {
                        z35 = false;
                    }
                    z30 = z35;
                } else {
                    z30 = false;
                }
                z31 = z30;
                if ((j6 & 1610743808) != 0) {
                    if (!this.w.m()) {
                        com.facebook.appevents.c.z0((ViewStub) this.w.f6552a, z);
                    }
                    if (this.w.m()) {
                        ((androidx.databinding.z) this.w.b).N(225, kVar);
                    }
                }
                if ((j6 & j4) != 0) {
                    float f9 = i2;
                    this.y.setTranslationY(f9);
                    this.H.setTranslationY(f9);
                }
                if ((j6 & 1610647616) != 0) {
                    com.facebook.appevents.c.z0(this.z, z14);
                }
                if ((j6 & 1610612736) != 0) {
                    this.A.Z(i1VarB5);
                    this.A.a0(o0Var2);
                    this.C.Z(bVar2);
                    if (this.E.m()) {
                        ((androidx.databinding.z) this.E.b).N(143, Integer.valueOf(iIntValue));
                    }
                    if (this.E.m()) {
                        ((androidx.databinding.z) this.E.b).N(225, dVar);
                    }
                    kotlin.jvm.internal.m.j0(this.F.f10142e, i5);
                    this.F.a0(eVar);
                    com.facebook.appevents.c.o0(this.I.f10142e, p0Var);
                    this.I.Z(cVar);
                    this.K.a0(yVar);
                    this.L.Z(b2VarY4);
                }
                if (j14 != 0) {
                    if (this.B.m()) {
                        z34 = z31;
                        com.facebook.appevents.c.z0((ViewStub) this.B.f6552a, z34);
                    } else {
                        z34 = z31;
                    }
                    if (this.B.m()) {
                        ((androidx.databinding.z) this.B.b).N(96, Boolean.valueOf(z34));
                    }
                }
                if ((j6 & 1611137024) != 0) {
                    if (this.B.m()) {
                        nVar3 = nVar2;
                        i8 = 225;
                        ((androidx.databinding.z) this.B.b).N(225, nVar3);
                    } else {
                        nVar3 = nVar2;
                        i8 = 225;
                    }
                    if (this.D.m()) {
                        ((androidx.databinding.z) this.D.b).N(i8, nVar3);
                    }
                }
                if ((j6 & 1610617344) != 0) {
                    com.facebook.appevents.c.z0(this.C.f10142e, z24);
                }
                if ((j6 & 1681916418) != 0) {
                    if (this.D.m()) {
                        z33 = z28;
                        com.facebook.appevents.c.z0((ViewStub) this.D.f6552a, z33);
                    } else {
                        z33 = z28;
                    }
                    if (this.D.m()) {
                        ((androidx.databinding.z) this.D.b).N(96, Boolean.valueOf(z33));
                    }
                }
                if ((j6 & j3) != 0) {
                    ((androidx.databinding.z) this.E.b).N(23, Integer.valueOf(i6));
                }
                if ((j6 & 1677722112) != 0) {
                    if (this.E.m()) {
                        z32 = z22;
                        com.facebook.appevents.c.z0((ViewStub) this.E.f6552a, z32);
                    } else {
                        z32 = z22;
                    }
                    if (this.E.m()) {
                        ((androidx.databinding.z) this.E.b).N(96, Boolean.valueOf(z32));
                    }
                }
                if ((j6 & FileUtils.ONE_GB) != 0) {
                    this.F.Z(200);
                }
                if ((j6 & 1610629120) != 0) {
                    com.facebook.appevents.c.z0(this.F.f10142e, z3);
                }
                if ((j6 & 1612709888) != 0) {
                    com.facebook.appevents.c.z0(this.G, z2);
                }
                if ((j6 & 1610678280) != 0) {
                    in.swiggy.android.network.interceptors.v.F(this.N, i7);
                }
                if ((j6 & 1879048192) != 0) {
                    kotlin.jvm.internal.m.d(this.N, i18);
                    com.facebook.appevents.c.z0(this.O, z17);
                }
                if ((j6 & j5) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.g.w0(this.H, z8, fD, true);
                }
                if ((j6 & 1744830464) != 0) {
                    in.swiggy.android.mxn.bindingadapters.w.q(this.J, c0105b);
                }
                if ((j6 & 1610612752) != 0) {
                    com.facebook.appevents.c.z0(this.J, z9);
                }
                if ((j6 & 1879049088) != 0) {
                    com.facebook.appevents.c.z0(this.L.f10142e, z23);
                }
                this.A.h();
                this.C.h();
                this.F.h();
                this.I.h();
                this.K.h();
                this.L.h();
                zVar = (androidx.databinding.z) this.w.b;
                if (zVar != null) {
                    zVar.h();
                }
                zVar2 = (androidx.databinding.z) this.B.b;
                if (zVar2 != null) {
                    zVar2.h();
                }
                zVar3 = (androidx.databinding.z) this.D.b;
                if (zVar3 != null) {
                    zVar3.h();
                }
                zVar4 = (androidx.databinding.z) this.E.b;
                if (zVar4 != null) {
                    zVar4.h();
                }
            }
            o0VarT4 = o0Var;
        } else {
            i7 = i3;
            o0VarT4 = o0Var;
            observableBoolean3 = null;
            z10 = false;
        }
        z11 = false;
        j7 = j6 & 1610647616;
        if (j7 != 0) {
            if (z4) {
                z11 = true;
            }
            if (j7 != 0) {
                if (z11) {
                    j17 = j6 | 274877906944L;
                } else {
                    j17 = j6 | 137438953472L;
                }
                j6 = j17;
            }
        } else {
            z11 = false;
        }
        j8 = j6 & 1879049088;
        if (j8 != 0) {
            if (z7) {
                z12 = z10;
            } else {
                z12 = false;
            }
            if (j8 != 0) {
                if (z12) {
                    j6 |= FileUtils.ONE_PB;
                } else {
                    j6 |= 562949953421312L;
                }
            }
        } else {
            z12 = false;
        }
        if ((j6 & 1126174784749568L) != 0) {
            if ((j6 & FileUtils.ONE_PB) != 0) {
                if (kVar4 != null) {
                    yVarS4 = kVar4.s4();
                }
                observableBoolean14 = observableBoolean3;
                yVar2 = yVarS4;
                z43 = z10;
                if (yVar2 != null) {
                    observableBoolean15 = yVar2.y1;
                } else {
                    observableBoolean15 = observableBoolean14;
                }
                R(8, observableBoolean15);
                if (observableBoolean15 != null) {
                    z10 = observableBoolean15.b;
                    yVarS4 = yVar2;
                } else {
                    yVarS4 = yVar2;
                    z10 = z43;
                }
            }
            if ((j6 & 274877906944L) != 0) {
                if (kVar4 != null) {
                    o0VarT4 = kVar4.t4();
                }
                if (o0VarT4 != null) {
                    observableBooleanH4 = o0VarT4.h4();
                } else {
                    observableBooleanH4 = null;
                }
                z42 = z10;
                R(15, observableBooleanH4);
                if (observableBooleanH4 != null) {
                    z10 = z42;
                    z13 = observableBooleanH4.b;
                    yVar = yVarS4;
                } else {
                    z10 = z42;
                }
                if ((j6 & 1610647616) != 0) {
                    if (!z11) {
                        z13 = false;
                    }
                    z14 = z13;
                } else {
                    z14 = false;
                }
                j9 = j6 & 1879049088;
                if (j9 != 0) {
                    if (!z12) {
                        z10 = false;
                    }
                    if (j9 != 0) {
                        if (z10) {
                            j6 |= 18014398509481984L;
                        } else {
                            j6 |= 9007199254740992L;
                        }
                    }
                } else {
                    z10 = false;
                }
                if ((j6 & 18014398509481984L) != 0) {
                    if (kVar4 != null) {
                        o0VarT4 = kVar4.t4();
                    }
                    o0Var4 = o0VarT4;
                    if (o0Var4 != null) {
                        observableBoolean13 = o0Var4.W2;
                    } else {
                        observableBoolean13 = observableBoolean;
                    }
                    o0VarT4 = o0Var4;
                    R(9, observableBoolean13);
                    if (observableBoolean13 != null) {
                        z5 = observableBoolean13.b;
                    }
                    if ((j6 & 1681916418) != 0) {
                        if (z5) {
                            j6 |= 4294967296L;
                        } else {
                            j6 |= 2147483648L;
                        }
                    }
                    if ((j6 & 1677722112) != 0) {
                        if (z5) {
                            j6 |= 17179869184L;
                        } else {
                            j6 |= 8589934592L;
                        }
                    }
                    if ((j6 & 1614811650) != 0) {
                        if (z5) {
                            j6 |= 17592186044416L;
                        } else {
                            j6 |= 8796093022208L;
                        }
                    }
                    if ((j6 & 1610617344) != 0) {
                        if (z5) {
                            j16 = j6 | 288230376151711744L;
                        } else {
                            j16 = j6 | 144115188075855872L;
                        }
                        j6 = j16;
                    }
                    z15 = !z5;
                } else {
                    z15 = false;
                }
                j10 = j6 & 1879049088;
                if (j10 != 0) {
                    if (!z10) {
                        z15 = false;
                    }
                    if (j10 != 0) {
                        if (z15) {
                            j6 |= 68719476736L;
                        } else {
                            j6 |= 34359738368L;
                        }
                    }
                } else {
                    z15 = false;
                }
                z16 = z15;
                if ((j6 & 288248058532069376L) != 0) {
                    if (kVar4 != null) {
                        o0VarT4 = kVar4.t4();
                    }
                    o0Var3 = o0VarT4;
                    if ((j6 & 288230376151711744L) != 0) {
                        if (o0Var3 != null) {
                            bVar4 = o0Var3.X2;
                        } else {
                            bVar4 = bVar;
                        }
                        nVar2 = nVar;
                        if (bVar4 != null) {
                            observableBoolean9 = bVar4.f47379d;
                        } else {
                            observableBoolean9 = null;
                        }
                        bVar5 = bVar4;
                        R(12, observableBoolean9);
                        if (observableBoolean9 != null) {
                            z38 = observableBoolean9.b;
                            bVar = bVar5;
                        } else {
                            bVar = bVar5;
                        }
                        j15 = j6 & 17592186044416L;
                        observableBoolean5 = observableBoolean9;
                        if (j15 != 0) {
                            if (o0Var3 != null) {
                                observableBoolean10 = o0Var3.q4;
                            } else {
                                observableBoolean10 = null;
                            }
                            z20 = z38;
                            R(22, observableBoolean10);
                            if (observableBoolean10 != null) {
                                z39 = observableBoolean10.b;
                            } else {
                                z39 = false;
                            }
                            if (j15 != 0) {
                                if (z39) {
                                    j6 |= 4398046511104L;
                                } else {
                                    j6 |= 2199023255552L;
                                }
                            }
                        } else {
                            z20 = z38;
                            observableBoolean10 = null;
                            z39 = false;
                        }
                        if ((j6 & 21474836480L) != 0) {
                            observableBoolean4 = observableBoolean10;
                            if (o0Var3 != null) {
                                observableBoolean12 = o0Var3.x4;
                            } else {
                                observableBoolean12 = null;
                            }
                            z21 = z39;
                            R(26, observableBoolean12);
                            if (observableBoolean12 != null) {
                                z40 = observableBoolean12.b;
                            } else {
                                z40 = false;
                            }
                            if ((j6 & 4294967296L) != 0) {
                            }
                            if ((j6 & 68719476736L) != 0) {
                                boolean z511110 = z40;
                                if (o0Var3 != null) {
                                    observableBoolean11 = o0Var3.i3;
                                } else {
                                    observableBoolean11 = observableBoolean2;
                                }
                                boolean z511111 = z18;
                                R(28, observableBoolean11);
                                if (observableBoolean11 != null) {
                                    z41 = observableBoolean11.b;
                                } else {
                                    z41 = z6;
                                }
                                if ((j6 & 1879048192) != 0) {
                                    if (z41) {
                                        j6 |= 281474976710656L;
                                    } else {
                                        j6 |= 140737488355328L;
                                    }
                                }
                                z17 = z41;
                                o0Var2 = o0Var3;
                                z19 = z511110;
                                z18 = z511111;
                            } else {
                                boolean z616 = z40;
                                o0Var2 = o0Var3;
                                z19 = z616;
                                z17 = z6;
                            }
                        } else {
                            observableBoolean4 = observableBoolean10;
                            z21 = z39;
                            z40 = false;
                        }
                        if ((j6 & 68719476736L) != 0) {
                            boolean z511112 = z40;
                            if (o0Var3 != null) {
                                observableBoolean11 = o0Var3.i3;
                            } else {
                                observableBoolean11 = observableBoolean2;
                            }
                            boolean z511113 = z18;
                            R(28, observableBoolean11);
                            if (observableBoolean11 != null) {
                                z41 = observableBoolean11.b;
                            } else {
                                z41 = z6;
                            }
                            if ((j6 & 1879048192) != 0) {
                                if (z41) {
                                    j6 |= 281474976710656L;
                                } else {
                                    j6 |= 140737488355328L;
                                }
                            }
                            z17 = z41;
                            o0Var2 = o0Var3;
                            z19 = z511112;
                            z18 = z511113;
                        } else {
                            boolean z617 = z40;
                            o0Var2 = o0Var3;
                            z19 = z617;
                            z17 = z6;
                        }
                    } else {
                        nVar2 = nVar;
                        observableBoolean9 = null;
                    }
                    z38 = false;
                    j15 = j6 & 17592186044416L;
                    observableBoolean5 = observableBoolean9;
                    if (j15 != 0) {
                        if (o0Var3 != null) {
                            observableBoolean10 = o0Var3.q4;
                        } else {
                            observableBoolean10 = null;
                        }
                        z20 = z38;
                        R(22, observableBoolean10);
                        if (observableBoolean10 != null) {
                            z39 = observableBoolean10.b;
                        } else {
                            z39 = false;
                        }
                        if (j15 != 0) {
                            if (z39) {
                                j6 |= 4398046511104L;
                            } else {
                                j6 |= 2199023255552L;
                            }
                        }
                    } else {
                        z20 = z38;
                        observableBoolean10 = null;
                        z39 = false;
                    }
                    if ((j6 & 21474836480L) != 0) {
                        observableBoolean4 = observableBoolean10;
                        if (o0Var3 != null) {
                            observableBoolean12 = o0Var3.x4;
                        } else {
                            observableBoolean12 = null;
                        }
                        z21 = z39;
                        R(26, observableBoolean12);
                        if (observableBoolean12 != null) {
                            z40 = observableBoolean12.b;
                        } else {
                            z40 = false;
                        }
                        if ((j6 & 4294967296L) != 0) {
                        }
                        if ((j6 & 68719476736L) != 0) {
                            boolean z511114 = z40;
                            if (o0Var3 != null) {
                                observableBoolean11 = o0Var3.i3;
                            } else {
                                observableBoolean11 = observableBoolean2;
                            }
                            boolean z511115 = z18;
                            R(28, observableBoolean11);
                            if (observableBoolean11 != null) {
                                z41 = observableBoolean11.b;
                            } else {
                                z41 = z6;
                            }
                            if ((j6 & 1879048192) != 0) {
                                if (z41) {
                                    j6 |= 281474976710656L;
                                } else {
                                    j6 |= 140737488355328L;
                                }
                            }
                            z17 = z41;
                            o0Var2 = o0Var3;
                            z19 = z511114;
                            z18 = z511115;
                        } else {
                            boolean z618 = z40;
                            o0Var2 = o0Var3;
                            z19 = z618;
                            z17 = z6;
                        }
                    } else {
                        observableBoolean4 = observableBoolean10;
                        z21 = z39;
                        z40 = false;
                    }
                    if ((j6 & 68719476736L) != 0) {
                        boolean z511116 = z40;
                        if (o0Var3 != null) {
                            observableBoolean11 = o0Var3.i3;
                        } else {
                            observableBoolean11 = observableBoolean2;
                        }
                        boolean z511117 = z18;
                        R(28, observableBoolean11);
                        if (observableBoolean11 != null) {
                            z41 = observableBoolean11.b;
                        } else {
                            z41 = z6;
                        }
                        if ((j6 & 1879048192) != 0) {
                            if (z41) {
                                j6 |= 281474976710656L;
                            } else {
                                j6 |= 140737488355328L;
                            }
                        }
                        z17 = z41;
                        o0Var2 = o0Var3;
                        z19 = z511116;
                        z18 = z511117;
                    } else {
                        boolean z619 = z40;
                        o0Var2 = o0Var3;
                        z19 = z619;
                        z17 = z6;
                    }
                } else {
                    nVar2 = nVar;
                    o0Var2 = o0VarT4;
                    z17 = z6;
                    z18 = false;
                    z19 = false;
                    observableBoolean4 = null;
                    observableBoolean5 = null;
                    z20 = false;
                    z21 = false;
                }
                j11 = j6 & 1681916418;
                if (j11 != 0) {
                    if (!z5) {
                        z18 = false;
                    }
                    if (j11 != 0) {
                        if (z18) {
                            j6 |= FileUtils.ONE_EB;
                        } else {
                            j6 |= 576460752303423488L;
                        }
                    }
                } else {
                    z18 = false;
                }
                if ((j6 & 1677722112) != 0) {
                    if (!z5) {
                        z19 = false;
                    }
                    z22 = z19;
                } else {
                    z22 = false;
                }
                if ((j6 & 1879049088) != 0) {
                    if (z16) {
                        z37 = z17;
                    } else {
                        z37 = false;
                    }
                    z23 = z37;
                } else {
                    z23 = false;
                }
                if ((j6 & 1610617344) != 0) {
                    if (z5) {
                        z36 = z20;
                    } else {
                        z36 = false;
                    }
                    z24 = z36;
                } else {
                    z24 = false;
                }
                if ((j6 & FileUtils.ONE_EB) != 0) {
                    if (o0Var2 != null) {
                        observableBoolean8 = o0Var2.q4;
                    } else {
                        observableBoolean8 = observableBoolean4;
                    }
                    R(22, observableBoolean8);
                    if (observableBoolean8 != null) {
                        z21 = observableBoolean8.b;
                    }
                    if ((j6 & 17592186044416L) != 0) {
                        if (z21) {
                            j6 |= 4398046511104L;
                        } else {
                            j6 |= 2199023255552L;
                        }
                    }
                    z25 = !z21;
                } else {
                    z25 = false;
                }
                j12 = j6 & 1681916418;
                if (j12 != 0) {
                    if (!z18) {
                        z25 = false;
                    }
                    if (j12 != 0) {
                        if (z25) {
                            j6 |= 72057594037927936L;
                        } else {
                            j6 |= 36028797018963968L;
                        }
                    }
                } else {
                    z25 = false;
                }
                if ((j6 & 72059793061183488L) != 0) {
                    if (o0Var2 != null) {
                        observableBoolean7 = o0Var2.r4;
                    } else {
                        observableBoolean7 = null;
                    }
                    z26 = z25;
                    R(1, observableBoolean7);
                    if (observableBoolean7 != null) {
                        z27 = observableBoolean7.b;
                    } else {
                        z27 = false;
                    }
                    if ((j6 & 72057594037927936L) != 0) {
                    }
                    if ((j6 & 17592186044416L) != 0) {
                        z27 = false;
                    } else if (z21) {
                        z27 = true;
                    }
                    if ((j6 & 1681916418) != 0) {
                        z28 = false;
                    } else {
                        z28 = false;
                    }
                    j13 = j6 & 1614811650;
                    if (j13 != 0) {
                        if (!z5) {
                            z27 = false;
                        }
                        if (j13 != 0) {
                            if (z27) {
                                j6 |= 70368744177664L;
                            } else {
                                j6 |= 35184372088832L;
                            }
                        }
                    } else {
                        z27 = false;
                    }
                    if ((j6 & 70368744177664L) != 0) {
                        if (o0Var2 != null) {
                            bVar3 = o0Var2.X2;
                        } else {
                            bVar3 = bVar;
                        }
                        if (bVar3 != null) {
                            observableBoolean6 = bVar3.f47379d;
                        } else {
                            observableBoolean6 = observableBoolean5;
                        }
                        in.swiggy.android.doutils.viewmodels.b bVar15 = bVar3;
                        R(12, observableBoolean6);
                        if (observableBoolean6 != null) {
                            z20 = observableBoolean6.b;
                        }
                        z29 = !z20;
                        bVar2 = bVar15;
                    } else {
                        bVar2 = bVar;
                        z29 = false;
                    }
                    j14 = j6 & 1614811650;
                    if (j14 != 0) {
                        if (z27) {
                            z35 = z29;
                        } else {
                            z35 = false;
                        }
                        z30 = z35;
                    } else {
                        z30 = false;
                    }
                    z31 = z30;
                    if ((j6 & 1610743808) != 0) {
                        if (!this.w.m()) {
                            com.facebook.appevents.c.z0((ViewStub) this.w.f6552a, z);
                        }
                        if (this.w.m()) {
                            ((androidx.databinding.z) this.w.b).N(225, kVar);
                        }
                    }
                    if ((j6 & j4) != 0) {
                        float f10 = i2;
                        this.y.setTranslationY(f10);
                        this.H.setTranslationY(f10);
                    }
                    if ((j6 & 1610647616) != 0) {
                        com.facebook.appevents.c.z0(this.z, z14);
                    }
                    if ((j6 & 1610612736) != 0) {
                        this.A.Z(i1VarB5);
                        this.A.a0(o0Var2);
                        this.C.Z(bVar2);
                        if (this.E.m()) {
                            ((androidx.databinding.z) this.E.b).N(143, Integer.valueOf(iIntValue));
                        }
                        if (this.E.m()) {
                            ((androidx.databinding.z) this.E.b).N(225, dVar);
                        }
                        kotlin.jvm.internal.m.j0(this.F.f10142e, i5);
                        this.F.a0(eVar);
                        com.facebook.appevents.c.o0(this.I.f10142e, p0Var);
                        this.I.Z(cVar);
                        this.K.a0(yVar);
                        this.L.Z(b2VarY4);
                    }
                    if (j14 != 0) {
                        if (this.B.m()) {
                            z34 = z31;
                            com.facebook.appevents.c.z0((ViewStub) this.B.f6552a, z34);
                        } else {
                            z34 = z31;
                        }
                        if (this.B.m()) {
                            ((androidx.databinding.z) this.B.b).N(96, Boolean.valueOf(z34));
                        }
                    }
                    if ((j6 & 1611137024) != 0) {
                        if (this.B.m()) {
                            nVar3 = nVar2;
                            i8 = 225;
                            ((androidx.databinding.z) this.B.b).N(225, nVar3);
                        } else {
                            nVar3 = nVar2;
                            i8 = 225;
                        }
                        if (this.D.m()) {
                            ((androidx.databinding.z) this.D.b).N(i8, nVar3);
                        }
                    }
                    if ((j6 & 1610617344) != 0) {
                        com.facebook.appevents.c.z0(this.C.f10142e, z24);
                    }
                    if ((j6 & 1681916418) != 0) {
                        if (this.D.m()) {
                            z33 = z28;
                            com.facebook.appevents.c.z0((ViewStub) this.D.f6552a, z33);
                        } else {
                            z33 = z28;
                        }
                        if (this.D.m()) {
                            ((androidx.databinding.z) this.D.b).N(96, Boolean.valueOf(z33));
                        }
                    }
                    if ((j6 & j3) != 0) {
                        ((androidx.databinding.z) this.E.b).N(23, Integer.valueOf(i6));
                    }
                    if ((j6 & 1677722112) != 0) {
                        if (this.E.m()) {
                            z32 = z22;
                            com.facebook.appevents.c.z0((ViewStub) this.E.f6552a, z32);
                        } else {
                            z32 = z22;
                        }
                        if (this.E.m()) {
                            ((androidx.databinding.z) this.E.b).N(96, Boolean.valueOf(z32));
                        }
                    }
                    if ((j6 & FileUtils.ONE_GB) != 0) {
                        this.F.Z(200);
                    }
                    if ((j6 & 1610629120) != 0) {
                        com.facebook.appevents.c.z0(this.F.f10142e, z3);
                    }
                    if ((j6 & 1612709888) != 0) {
                        com.facebook.appevents.c.z0(this.G, z2);
                    }
                    if ((j6 & 1610678280) != 0) {
                        in.swiggy.android.network.interceptors.v.F(this.N, i7);
                    }
                    if ((j6 & 1879048192) != 0) {
                        kotlin.jvm.internal.m.d(this.N, i18);
                        com.facebook.appevents.c.z0(this.O, z17);
                    }
                    if ((j6 & j5) != 0) {
                        in.swiggy.android.commonsui.bindingadapters.g.w0(this.H, z8, fD, true);
                    }
                    if ((j6 & 1744830464) != 0) {
                        in.swiggy.android.mxn.bindingadapters.w.q(this.J, c0105b);
                    }
                    if ((j6 & 1610612752) != 0) {
                        com.facebook.appevents.c.z0(this.J, z9);
                    }
                    if ((j6 & 1879049088) != 0) {
                        com.facebook.appevents.c.z0(this.L.f10142e, z23);
                    }
                    this.A.h();
                    this.C.h();
                    this.F.h();
                    this.I.h();
                    this.K.h();
                    this.L.h();
                    zVar = (androidx.databinding.z) this.w.b;
                    if (zVar != null) {
                        zVar.h();
                    }
                    zVar2 = (androidx.databinding.z) this.B.b;
                    if (zVar2 != null) {
                        zVar2.h();
                    }
                    zVar3 = (androidx.databinding.z) this.D.b;
                    if (zVar3 != null) {
                        zVar3.h();
                    }
                    zVar4 = (androidx.databinding.z) this.E.b;
                    if (zVar4 != null) {
                        zVar4.h();
                    }
                }
                z26 = z25;
                z27 = false;
                if ((j6 & 17592186044416L) != 0) {
                    z27 = false;
                } else if (z21) {
                    z27 = true;
                }
                if ((j6 & 1681916418) != 0) {
                    z28 = false;
                } else {
                    z28 = false;
                }
                j13 = j6 & 1614811650;
                if (j13 != 0) {
                    if (!z5) {
                        z27 = false;
                    }
                    if (j13 != 0) {
                        if (z27) {
                            j6 |= 70368744177664L;
                        } else {
                            j6 |= 35184372088832L;
                        }
                    }
                } else {
                    z27 = false;
                }
                if ((j6 & 70368744177664L) != 0) {
                    if (o0Var2 != null) {
                        bVar3 = o0Var2.X2;
                    } else {
                        bVar3 = bVar;
                    }
                    if (bVar3 != null) {
                        observableBoolean6 = bVar3.f47379d;
                    } else {
                        observableBoolean6 = observableBoolean5;
                    }
                    in.swiggy.android.doutils.viewmodels.b bVar16 = bVar3;
                    R(12, observableBoolean6);
                    if (observableBoolean6 != null) {
                        z20 = observableBoolean6.b;
                    }
                    z29 = !z20;
                    bVar2 = bVar16;
                } else {
                    bVar2 = bVar;
                    z29 = false;
                }
                j14 = j6 & 1614811650;
                if (j14 != 0) {
                    if (z27) {
                        z35 = z29;
                    } else {
                        z35 = false;
                    }
                    z30 = z35;
                } else {
                    z30 = false;
                }
                z31 = z30;
                if ((j6 & 1610743808) != 0) {
                    if (!this.w.m()) {
                        com.facebook.appevents.c.z0((ViewStub) this.w.f6552a, z);
                    }
                    if (this.w.m()) {
                        ((androidx.databinding.z) this.w.b).N(225, kVar);
                    }
                }
                if ((j6 & j4) != 0) {
                    float f11 = i2;
                    this.y.setTranslationY(f11);
                    this.H.setTranslationY(f11);
                }
                if ((j6 & 1610647616) != 0) {
                    com.facebook.appevents.c.z0(this.z, z14);
                }
                if ((j6 & 1610612736) != 0) {
                    this.A.Z(i1VarB5);
                    this.A.a0(o0Var2);
                    this.C.Z(bVar2);
                    if (this.E.m()) {
                        ((androidx.databinding.z) this.E.b).N(143, Integer.valueOf(iIntValue));
                    }
                    if (this.E.m()) {
                        ((androidx.databinding.z) this.E.b).N(225, dVar);
                    }
                    kotlin.jvm.internal.m.j0(this.F.f10142e, i5);
                    this.F.a0(eVar);
                    com.facebook.appevents.c.o0(this.I.f10142e, p0Var);
                    this.I.Z(cVar);
                    this.K.a0(yVar);
                    this.L.Z(b2VarY4);
                }
                if (j14 != 0) {
                    if (this.B.m()) {
                        z34 = z31;
                        com.facebook.appevents.c.z0((ViewStub) this.B.f6552a, z34);
                    } else {
                        z34 = z31;
                    }
                    if (this.B.m()) {
                        ((androidx.databinding.z) this.B.b).N(96, Boolean.valueOf(z34));
                    }
                }
                if ((j6 & 1611137024) != 0) {
                    if (this.B.m()) {
                        nVar3 = nVar2;
                        i8 = 225;
                        ((androidx.databinding.z) this.B.b).N(225, nVar3);
                    } else {
                        nVar3 = nVar2;
                        i8 = 225;
                    }
                    if (this.D.m()) {
                        ((androidx.databinding.z) this.D.b).N(i8, nVar3);
                    }
                }
                if ((j6 & 1610617344) != 0) {
                    com.facebook.appevents.c.z0(this.C.f10142e, z24);
                }
                if ((j6 & 1681916418) != 0) {
                    if (this.D.m()) {
                        z33 = z28;
                        com.facebook.appevents.c.z0((ViewStub) this.D.f6552a, z33);
                    } else {
                        z33 = z28;
                    }
                    if (this.D.m()) {
                        ((androidx.databinding.z) this.D.b).N(96, Boolean.valueOf(z33));
                    }
                }
                if ((j6 & j3) != 0) {
                    ((androidx.databinding.z) this.E.b).N(23, Integer.valueOf(i6));
                }
                if ((j6 & 1677722112) != 0) {
                    if (this.E.m()) {
                        z32 = z22;
                        com.facebook.appevents.c.z0((ViewStub) this.E.f6552a, z32);
                    } else {
                        z32 = z22;
                    }
                    if (this.E.m()) {
                        ((androidx.databinding.z) this.E.b).N(96, Boolean.valueOf(z32));
                    }
                }
                if ((j6 & FileUtils.ONE_GB) != 0) {
                    this.F.Z(200);
                }
                if ((j6 & 1610629120) != 0) {
                    com.facebook.appevents.c.z0(this.F.f10142e, z3);
                }
                if ((j6 & 1612709888) != 0) {
                    com.facebook.appevents.c.z0(this.G, z2);
                }
                if ((j6 & 1610678280) != 0) {
                    in.swiggy.android.network.interceptors.v.F(this.N, i7);
                }
                if ((j6 & 1879048192) != 0) {
                    kotlin.jvm.internal.m.d(this.N, i18);
                    com.facebook.appevents.c.z0(this.O, z17);
                }
                if ((j6 & j5) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.g.w0(this.H, z8, fD, true);
                }
                if ((j6 & 1744830464) != 0) {
                    in.swiggy.android.mxn.bindingadapters.w.q(this.J, c0105b);
                }
                if ((j6 & 1610612752) != 0) {
                    com.facebook.appevents.c.z0(this.J, z9);
                }
                if ((j6 & 1879049088) != 0) {
                    com.facebook.appevents.c.z0(this.L.f10142e, z23);
                }
                this.A.h();
                this.C.h();
                this.F.h();
                this.I.h();
                this.K.h();
                this.L.h();
                zVar = (androidx.databinding.z) this.w.b;
                if (zVar != null) {
                    zVar.h();
                }
                zVar2 = (androidx.databinding.z) this.B.b;
                if (zVar2 != null) {
                    zVar2.h();
                }
                zVar3 = (androidx.databinding.z) this.D.b;
                if (zVar3 != null) {
                    zVar3.h();
                }
                zVar4 = (androidx.databinding.z) this.E.b;
                if (zVar4 != null) {
                    zVar4.h();
                }
            }
        }
        yVar = yVarS4;
        z13 = false;
        if ((j6 & 1610647616) != 0) {
            if (!z11) {
                z13 = false;
            }
            z14 = z13;
        } else {
            z14 = false;
        }
        j9 = j6 & 1879049088;
        if (j9 != 0) {
            if (!z12) {
                z10 = false;
            }
            if (j9 != 0) {
                if (z10) {
                    j6 |= 18014398509481984L;
                } else {
                    j6 |= 9007199254740992L;
                }
            }
        } else {
            z10 = false;
        }
        if ((j6 & 18014398509481984L) != 0) {
            if (kVar4 != null) {
                o0VarT4 = kVar4.t4();
            }
            o0Var4 = o0VarT4;
            if (o0Var4 != null) {
                observableBoolean13 = o0Var4.W2;
            } else {
                observableBoolean13 = observableBoolean;
            }
            o0VarT4 = o0Var4;
            R(9, observableBoolean13);
            if (observableBoolean13 != null) {
                z5 = observableBoolean13.b;
            }
            if ((j6 & 1681916418) != 0) {
                if (z5) {
                    j6 |= 4294967296L;
                } else {
                    j6 |= 2147483648L;
                }
            }
            if ((j6 & 1677722112) != 0) {
                if (z5) {
                    j6 |= 17179869184L;
                } else {
                    j6 |= 8589934592L;
                }
            }
            if ((j6 & 1614811650) != 0) {
                if (z5) {
                    j6 |= 17592186044416L;
                } else {
                    j6 |= 8796093022208L;
                }
            }
            if ((j6 & 1610617344) != 0) {
                if (z5) {
                    j16 = j6 | 288230376151711744L;
                } else {
                    j16 = j6 | 144115188075855872L;
                }
                j6 = j16;
            }
            z15 = !z5;
        } else {
            z15 = false;
        }
        j10 = j6 & 1879049088;
        if (j10 != 0) {
            if (!z10) {
                z15 = false;
            }
            if (j10 != 0) {
                if (z15) {
                    j6 |= 68719476736L;
                } else {
                    j6 |= 34359738368L;
                }
            }
        } else {
            z15 = false;
        }
        z16 = z15;
        if ((j6 & 288248058532069376L) != 0) {
            if (kVar4 != null) {
                o0VarT4 = kVar4.t4();
            }
            o0Var3 = o0VarT4;
            if ((j6 & 288230376151711744L) != 0) {
                if (o0Var3 != null) {
                    bVar4 = o0Var3.X2;
                } else {
                    bVar4 = bVar;
                }
                nVar2 = nVar;
                if (bVar4 != null) {
                    observableBoolean9 = bVar4.f47379d;
                } else {
                    observableBoolean9 = null;
                }
                bVar5 = bVar4;
                R(12, observableBoolean9);
                if (observableBoolean9 != null) {
                    z38 = observableBoolean9.b;
                    bVar = bVar5;
                } else {
                    bVar = bVar5;
                }
                j15 = j6 & 17592186044416L;
                observableBoolean5 = observableBoolean9;
                if (j15 != 0) {
                    if (o0Var3 != null) {
                        observableBoolean10 = o0Var3.q4;
                    } else {
                        observableBoolean10 = null;
                    }
                    z20 = z38;
                    R(22, observableBoolean10);
                    if (observableBoolean10 != null) {
                        z39 = observableBoolean10.b;
                    } else {
                        z39 = false;
                    }
                    if (j15 != 0) {
                        if (z39) {
                            j6 |= 4398046511104L;
                        } else {
                            j6 |= 2199023255552L;
                        }
                    }
                } else {
                    z20 = z38;
                    observableBoolean10 = null;
                    z39 = false;
                }
                if ((j6 & 21474836480L) != 0) {
                    observableBoolean4 = observableBoolean10;
                    if (o0Var3 != null) {
                        observableBoolean12 = o0Var3.x4;
                    } else {
                        observableBoolean12 = null;
                    }
                    z21 = z39;
                    R(26, observableBoolean12);
                    if (observableBoolean12 != null) {
                        z40 = observableBoolean12.b;
                    } else {
                        z40 = false;
                    }
                    if ((j6 & 4294967296L) != 0) {
                    }
                    if ((j6 & 68719476736L) != 0) {
                        boolean z511118 = z40;
                        if (o0Var3 != null) {
                            observableBoolean11 = o0Var3.i3;
                        } else {
                            observableBoolean11 = observableBoolean2;
                        }
                        boolean z511119 = z18;
                        R(28, observableBoolean11);
                        if (observableBoolean11 != null) {
                            z41 = observableBoolean11.b;
                        } else {
                            z41 = z6;
                        }
                        if ((j6 & 1879048192) != 0) {
                            if (z41) {
                                j6 |= 281474976710656L;
                            } else {
                                j6 |= 140737488355328L;
                            }
                        }
                        z17 = z41;
                        o0Var2 = o0Var3;
                        z19 = z511118;
                        z18 = z511119;
                    } else {
                        boolean z6110 = z40;
                        o0Var2 = o0Var3;
                        z19 = z6110;
                        z17 = z6;
                    }
                } else {
                    observableBoolean4 = observableBoolean10;
                    z21 = z39;
                    z40 = false;
                }
                if ((j6 & 68719476736L) != 0) {
                    boolean z5111110 = z40;
                    if (o0Var3 != null) {
                        observableBoolean11 = o0Var3.i3;
                    } else {
                        observableBoolean11 = observableBoolean2;
                    }
                    boolean z5111111 = z18;
                    R(28, observableBoolean11);
                    if (observableBoolean11 != null) {
                        z41 = observableBoolean11.b;
                    } else {
                        z41 = z6;
                    }
                    if ((j6 & 1879048192) != 0) {
                        if (z41) {
                            j6 |= 281474976710656L;
                        } else {
                            j6 |= 140737488355328L;
                        }
                    }
                    z17 = z41;
                    o0Var2 = o0Var3;
                    z19 = z5111110;
                    z18 = z5111111;
                } else {
                    boolean z6111 = z40;
                    o0Var2 = o0Var3;
                    z19 = z6111;
                    z17 = z6;
                }
            } else {
                nVar2 = nVar;
                observableBoolean9 = null;
            }
            z38 = false;
            j15 = j6 & 17592186044416L;
            observableBoolean5 = observableBoolean9;
            if (j15 != 0) {
                if (o0Var3 != null) {
                    observableBoolean10 = o0Var3.q4;
                } else {
                    observableBoolean10 = null;
                }
                z20 = z38;
                R(22, observableBoolean10);
                if (observableBoolean10 != null) {
                    z39 = observableBoolean10.b;
                } else {
                    z39 = false;
                }
                if (j15 != 0) {
                    if (z39) {
                        j6 |= 4398046511104L;
                    } else {
                        j6 |= 2199023255552L;
                    }
                }
            } else {
                z20 = z38;
                observableBoolean10 = null;
                z39 = false;
            }
            if ((j6 & 21474836480L) != 0) {
                observableBoolean4 = observableBoolean10;
                if (o0Var3 != null) {
                    observableBoolean12 = o0Var3.x4;
                } else {
                    observableBoolean12 = null;
                }
                z21 = z39;
                R(26, observableBoolean12);
                if (observableBoolean12 != null) {
                    z40 = observableBoolean12.b;
                } else {
                    z40 = false;
                }
                if ((j6 & 4294967296L) != 0) {
                }
                if ((j6 & 68719476736L) != 0) {
                    boolean z5111112 = z40;
                    if (o0Var3 != null) {
                        observableBoolean11 = o0Var3.i3;
                    } else {
                        observableBoolean11 = observableBoolean2;
                    }
                    boolean z5111113 = z18;
                    R(28, observableBoolean11);
                    if (observableBoolean11 != null) {
                        z41 = observableBoolean11.b;
                    } else {
                        z41 = z6;
                    }
                    if ((j6 & 1879048192) != 0) {
                        if (z41) {
                            j6 |= 281474976710656L;
                        } else {
                            j6 |= 140737488355328L;
                        }
                    }
                    z17 = z41;
                    o0Var2 = o0Var3;
                    z19 = z5111112;
                    z18 = z5111113;
                } else {
                    boolean z6112 = z40;
                    o0Var2 = o0Var3;
                    z19 = z6112;
                    z17 = z6;
                }
            } else {
                observableBoolean4 = observableBoolean10;
                z21 = z39;
                z40 = false;
            }
            if ((j6 & 68719476736L) != 0) {
                boolean z5111114 = z40;
                if (o0Var3 != null) {
                    observableBoolean11 = o0Var3.i3;
                } else {
                    observableBoolean11 = observableBoolean2;
                }
                boolean z5111115 = z18;
                R(28, observableBoolean11);
                if (observableBoolean11 != null) {
                    z41 = observableBoolean11.b;
                } else {
                    z41 = z6;
                }
                if ((j6 & 1879048192) != 0) {
                    if (z41) {
                        j6 |= 281474976710656L;
                    } else {
                        j6 |= 140737488355328L;
                    }
                }
                z17 = z41;
                o0Var2 = o0Var3;
                z19 = z5111114;
                z18 = z5111115;
            } else {
                boolean z6113 = z40;
                o0Var2 = o0Var3;
                z19 = z6113;
                z17 = z6;
            }
        } else {
            nVar2 = nVar;
            o0Var2 = o0VarT4;
            z17 = z6;
            z18 = false;
            z19 = false;
            observableBoolean4 = null;
            observableBoolean5 = null;
            z20 = false;
            z21 = false;
        }
        j11 = j6 & 1681916418;
        if (j11 != 0) {
            if (!z5) {
                z18 = false;
            }
            if (j11 != 0) {
                if (z18) {
                    j6 |= FileUtils.ONE_EB;
                } else {
                    j6 |= 576460752303423488L;
                }
            }
        } else {
            z18 = false;
        }
        if ((j6 & 1677722112) != 0) {
            if (!z5) {
                z19 = false;
            }
            z22 = z19;
        } else {
            z22 = false;
        }
        if ((j6 & 1879049088) != 0) {
            if (z16) {
                z37 = z17;
            } else {
                z37 = false;
            }
            z23 = z37;
        } else {
            z23 = false;
        }
        if ((j6 & 1610617344) != 0) {
            if (z5) {
                z36 = z20;
            } else {
                z36 = false;
            }
            z24 = z36;
        } else {
            z24 = false;
        }
        if ((j6 & FileUtils.ONE_EB) != 0) {
            if (o0Var2 != null) {
                observableBoolean8 = o0Var2.q4;
            } else {
                observableBoolean8 = observableBoolean4;
            }
            R(22, observableBoolean8);
            if (observableBoolean8 != null) {
                z21 = observableBoolean8.b;
            }
            if ((j6 & 17592186044416L) != 0) {
                if (z21) {
                    j6 |= 4398046511104L;
                } else {
                    j6 |= 2199023255552L;
                }
            }
            z25 = !z21;
        } else {
            z25 = false;
        }
        j12 = j6 & 1681916418;
        if (j12 != 0) {
            if (!z18) {
                z25 = false;
            }
            if (j12 != 0) {
                if (z25) {
                    j6 |= 72057594037927936L;
                } else {
                    j6 |= 36028797018963968L;
                }
            }
        } else {
            z25 = false;
        }
        if ((j6 & 72059793061183488L) != 0) {
            if (o0Var2 != null) {
                observableBoolean7 = o0Var2.r4;
            } else {
                observableBoolean7 = null;
            }
            z26 = z25;
            R(1, observableBoolean7);
            if (observableBoolean7 != null) {
                z27 = observableBoolean7.b;
            } else {
                z27 = false;
            }
            if ((j6 & 72057594037927936L) != 0) {
            }
            if ((j6 & 17592186044416L) != 0) {
                z27 = false;
            } else if (z21) {
                z27 = true;
            }
            if ((j6 & 1681916418) != 0) {
                z28 = false;
            } else {
                z28 = false;
            }
            j13 = j6 & 1614811650;
            if (j13 != 0) {
                if (!z5) {
                    z27 = false;
                }
                if (j13 != 0) {
                    if (z27) {
                        j6 |= 70368744177664L;
                    } else {
                        j6 |= 35184372088832L;
                    }
                }
            } else {
                z27 = false;
            }
            if ((j6 & 70368744177664L) != 0) {
                if (o0Var2 != null) {
                    bVar3 = o0Var2.X2;
                } else {
                    bVar3 = bVar;
                }
                if (bVar3 != null) {
                    observableBoolean6 = bVar3.f47379d;
                } else {
                    observableBoolean6 = observableBoolean5;
                }
                in.swiggy.android.doutils.viewmodels.b bVar17 = bVar3;
                R(12, observableBoolean6);
                if (observableBoolean6 != null) {
                    z20 = observableBoolean6.b;
                }
                z29 = !z20;
                bVar2 = bVar17;
            } else {
                bVar2 = bVar;
                z29 = false;
            }
            j14 = j6 & 1614811650;
            if (j14 != 0) {
                if (z27) {
                    z35 = z29;
                } else {
                    z35 = false;
                }
                z30 = z35;
            } else {
                z30 = false;
            }
            z31 = z30;
            if ((j6 & 1610743808) != 0) {
                if (!this.w.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.w.f6552a, z);
                }
                if (this.w.m()) {
                    ((androidx.databinding.z) this.w.b).N(225, kVar);
                }
            }
            if ((j6 & j4) != 0) {
                float f12 = i2;
                this.y.setTranslationY(f12);
                this.H.setTranslationY(f12);
            }
            if ((j6 & 1610647616) != 0) {
                com.facebook.appevents.c.z0(this.z, z14);
            }
            if ((j6 & 1610612736) != 0) {
                this.A.Z(i1VarB5);
                this.A.a0(o0Var2);
                this.C.Z(bVar2);
                if (this.E.m()) {
                    ((androidx.databinding.z) this.E.b).N(143, Integer.valueOf(iIntValue));
                }
                if (this.E.m()) {
                    ((androidx.databinding.z) this.E.b).N(225, dVar);
                }
                kotlin.jvm.internal.m.j0(this.F.f10142e, i5);
                this.F.a0(eVar);
                com.facebook.appevents.c.o0(this.I.f10142e, p0Var);
                this.I.Z(cVar);
                this.K.a0(yVar);
                this.L.Z(b2VarY4);
            }
            if (j14 != 0) {
                if (this.B.m()) {
                    z34 = z31;
                    com.facebook.appevents.c.z0((ViewStub) this.B.f6552a, z34);
                } else {
                    z34 = z31;
                }
                if (this.B.m()) {
                    ((androidx.databinding.z) this.B.b).N(96, Boolean.valueOf(z34));
                }
            }
            if ((j6 & 1611137024) != 0) {
                if (this.B.m()) {
                    nVar3 = nVar2;
                    i8 = 225;
                    ((androidx.databinding.z) this.B.b).N(225, nVar3);
                } else {
                    nVar3 = nVar2;
                    i8 = 225;
                }
                if (this.D.m()) {
                    ((androidx.databinding.z) this.D.b).N(i8, nVar3);
                }
            }
            if ((j6 & 1610617344) != 0) {
                com.facebook.appevents.c.z0(this.C.f10142e, z24);
            }
            if ((j6 & 1681916418) != 0) {
                if (this.D.m()) {
                    z33 = z28;
                    com.facebook.appevents.c.z0((ViewStub) this.D.f6552a, z33);
                } else {
                    z33 = z28;
                }
                if (this.D.m()) {
                    ((androidx.databinding.z) this.D.b).N(96, Boolean.valueOf(z33));
                }
            }
            if ((j6 & j3) != 0) {
                ((androidx.databinding.z) this.E.b).N(23, Integer.valueOf(i6));
            }
            if ((j6 & 1677722112) != 0) {
                if (this.E.m()) {
                    z32 = z22;
                    com.facebook.appevents.c.z0((ViewStub) this.E.f6552a, z32);
                } else {
                    z32 = z22;
                }
                if (this.E.m()) {
                    ((androidx.databinding.z) this.E.b).N(96, Boolean.valueOf(z32));
                }
            }
            if ((j6 & FileUtils.ONE_GB) != 0) {
                this.F.Z(200);
            }
            if ((j6 & 1610629120) != 0) {
                com.facebook.appevents.c.z0(this.F.f10142e, z3);
            }
            if ((j6 & 1612709888) != 0) {
                com.facebook.appevents.c.z0(this.G, z2);
            }
            if ((j6 & 1610678280) != 0) {
                in.swiggy.android.network.interceptors.v.F(this.N, i7);
            }
            if ((j6 & 1879048192) != 0) {
                kotlin.jvm.internal.m.d(this.N, i18);
                com.facebook.appevents.c.z0(this.O, z17);
            }
            if ((j6 & j5) != 0) {
                in.swiggy.android.commonsui.bindingadapters.g.w0(this.H, z8, fD, true);
            }
            if ((j6 & 1744830464) != 0) {
                in.swiggy.android.mxn.bindingadapters.w.q(this.J, c0105b);
            }
            if ((j6 & 1610612752) != 0) {
                com.facebook.appevents.c.z0(this.J, z9);
            }
            if ((j6 & 1879049088) != 0) {
                com.facebook.appevents.c.z0(this.L.f10142e, z23);
            }
            this.A.h();
            this.C.h();
            this.F.h();
            this.I.h();
            this.K.h();
            this.L.h();
            zVar = (androidx.databinding.z) this.w.b;
            if (zVar != null) {
                zVar.h();
            }
            zVar2 = (androidx.databinding.z) this.B.b;
            if (zVar2 != null) {
                zVar2.h();
            }
            zVar3 = (androidx.databinding.z) this.D.b;
            if (zVar3 != null) {
                zVar3.h();
            }
            zVar4 = (androidx.databinding.z) this.E.b;
            if (zVar4 != null) {
                zVar4.h();
            }
        }
        z26 = z25;
        z27 = false;
        if ((j6 & 17592186044416L) != 0) {
            z27 = false;
        } else if (z21) {
            z27 = true;
        }
        if ((j6 & 1681916418) != 0) {
            z28 = false;
        } else {
            z28 = false;
        }
        j13 = j6 & 1614811650;
        if (j13 != 0) {
            if (!z5) {
                z27 = false;
            }
            if (j13 != 0) {
                if (z27) {
                    j6 |= 70368744177664L;
                } else {
                    j6 |= 35184372088832L;
                }
            }
        } else {
            z27 = false;
        }
        if ((j6 & 70368744177664L) != 0) {
            if (o0Var2 != null) {
                bVar3 = o0Var2.X2;
            } else {
                bVar3 = bVar;
            }
            if (bVar3 != null) {
                observableBoolean6 = bVar3.f47379d;
            } else {
                observableBoolean6 = observableBoolean5;
            }
            in.swiggy.android.doutils.viewmodels.b bVar18 = bVar3;
            R(12, observableBoolean6);
            if (observableBoolean6 != null) {
                z20 = observableBoolean6.b;
            }
            z29 = !z20;
            bVar2 = bVar18;
        } else {
            bVar2 = bVar;
            z29 = false;
        }
        j14 = j6 & 1614811650;
        if (j14 != 0) {
            if (z27) {
                z35 = z29;
            } else {
                z35 = false;
            }
            z30 = z35;
        } else {
            z30 = false;
        }
        z31 = z30;
        if ((j6 & 1610743808) != 0) {
            if (!this.w.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.w.f6552a, z);
            }
            if (this.w.m()) {
                ((androidx.databinding.z) this.w.b).N(225, kVar);
            }
        }
        if ((j6 & j4) != 0) {
            float f13 = i2;
            this.y.setTranslationY(f13);
            this.H.setTranslationY(f13);
        }
        if ((j6 & 1610647616) != 0) {
            com.facebook.appevents.c.z0(this.z, z14);
        }
        if ((j6 & 1610612736) != 0) {
            this.A.Z(i1VarB5);
            this.A.a0(o0Var2);
            this.C.Z(bVar2);
            if (this.E.m()) {
                ((androidx.databinding.z) this.E.b).N(143, Integer.valueOf(iIntValue));
            }
            if (this.E.m()) {
                ((androidx.databinding.z) this.E.b).N(225, dVar);
            }
            kotlin.jvm.internal.m.j0(this.F.f10142e, i5);
            this.F.a0(eVar);
            com.facebook.appevents.c.o0(this.I.f10142e, p0Var);
            this.I.Z(cVar);
            this.K.a0(yVar);
            this.L.Z(b2VarY4);
        }
        if (j14 != 0) {
            if (this.B.m()) {
                z34 = z31;
                com.facebook.appevents.c.z0((ViewStub) this.B.f6552a, z34);
            } else {
                z34 = z31;
            }
            if (this.B.m()) {
                ((androidx.databinding.z) this.B.b).N(96, Boolean.valueOf(z34));
            }
        }
        if ((j6 & 1611137024) != 0) {
            if (this.B.m()) {
                nVar3 = nVar2;
                i8 = 225;
                ((androidx.databinding.z) this.B.b).N(225, nVar3);
            } else {
                nVar3 = nVar2;
                i8 = 225;
            }
            if (this.D.m()) {
                ((androidx.databinding.z) this.D.b).N(i8, nVar3);
            }
        }
        if ((j6 & 1610617344) != 0) {
            com.facebook.appevents.c.z0(this.C.f10142e, z24);
        }
        if ((j6 & 1681916418) != 0) {
            if (this.D.m()) {
                z33 = z28;
                com.facebook.appevents.c.z0((ViewStub) this.D.f6552a, z33);
            } else {
                z33 = z28;
            }
            if (this.D.m()) {
                ((androidx.databinding.z) this.D.b).N(96, Boolean.valueOf(z33));
            }
        }
        if ((j6 & j3) != 0) {
            ((androidx.databinding.z) this.E.b).N(23, Integer.valueOf(i6));
        }
        if ((j6 & 1677722112) != 0) {
            if (this.E.m()) {
                z32 = z22;
                com.facebook.appevents.c.z0((ViewStub) this.E.f6552a, z32);
            } else {
                z32 = z22;
            }
            if (this.E.m()) {
                ((androidx.databinding.z) this.E.b).N(96, Boolean.valueOf(z32));
            }
        }
        if ((j6 & FileUtils.ONE_GB) != 0) {
            this.F.Z(200);
        }
        if ((j6 & 1610629120) != 0) {
            com.facebook.appevents.c.z0(this.F.f10142e, z3);
        }
        if ((j6 & 1612709888) != 0) {
            com.facebook.appevents.c.z0(this.G, z2);
        }
        if ((j6 & 1610678280) != 0) {
            in.swiggy.android.network.interceptors.v.F(this.N, i7);
        }
        if ((j6 & 1879048192) != 0) {
            kotlin.jvm.internal.m.d(this.N, i18);
            com.facebook.appevents.c.z0(this.O, z17);
        }
        if ((j6 & j5) != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.w0(this.H, z8, fD, true);
        }
        if ((j6 & 1744830464) != 0) {
            in.swiggy.android.mxn.bindingadapters.w.q(this.J, c0105b);
        }
        if ((j6 & 1610612752) != 0) {
            com.facebook.appevents.c.z0(this.J, z9);
        }
        if ((j6 & 1879049088) != 0) {
            com.facebook.appevents.c.z0(this.L.f10142e, z23);
        }
        this.A.h();
        this.C.h();
        this.F.h();
        this.I.h();
        this.K.h();
        this.L.h();
        zVar = (androidx.databinding.z) this.w.b;
        if (zVar != null) {
            zVar.h();
        }
        zVar2 = (androidx.databinding.z) this.B.b;
        if (zVar2 != null) {
            zVar2.h();
        }
        zVar3 = (androidx.databinding.z) this.D.b;
        if (zVar3 != null) {
            zVar3.h();
        }
        zVar4 = (androidx.databinding.z) this.E.b;
        if (zVar4 != null) {
            zVar4.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.Q != 0) {
                    return true;
                }
                return this.A.p() || this.C.p() || this.F.p() || this.I.p() || this.K.p() || this.L.p();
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
        this.A.t();
        this.C.t();
        this.F.t();
        this.I.t();
        this.K.t();
        this.L.t();
        C();
    }
}
