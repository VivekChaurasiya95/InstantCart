package in.swiggy.android.commonapp.databinding;

import android.animation.ValueAnimator;
import android.graphics.drawable.ColorDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.view.SwiggyImageView;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class a1 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z R;
    public static final SparseIntArray S;
    public final androidx.compose.runtime.internal.b A;
    public final h1 B;
    public final SwiggyImageView C;
    public final FrameLayout D;
    public final androidx.compose.runtime.internal.b E;
    public final ConstraintLayout F;
    public final androidx.compose.runtime.internal.b G;
    public final androidx.compose.runtime.internal.b H;
    public final u5 I;
    public final FrameLayout J;
    public final FrameLayout K;
    public final View L;
    public final androidx.compose.runtime.internal.b M;
    public in.swiggy.android.discovery.pageviewmodels.k N;
    public final FrameLayout O;
    public p0 P;
    public long Q;
    public final in.swiggy.android.foodcommons.databinding.a w;
    public final androidx.compose.runtime.internal.b x;
    public final androidx.compose.runtime.internal.b y;
    public final androidx.compose.runtime.internal.b z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(18);
        R = zVar;
        zVar.Q(9, new String[]{"payment_success_crouton", "do_payment_success_crouton_wrapper"}, new int[]{15, 16}, new int[]{in.swiggy.android.commonapp.i.payment_success_crouton, in.swiggy.android.commonapp.i.do_payment_success_crouton_wrapper});
        zVar.Q(10, new String[]{"back_to_top"}, new int[]{17}, new int[]{in.swiggy.android.foodcommons.f.back_to_top});
        SparseIntArray sparseIntArray = new SparseIntArray();
        S = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.surge_lottie_parent, 1);
        sparseIntArray.put(in.swiggy.android.commonapp.h.lottie_view_stub, 4);
        sparseIntArray.put(in.swiggy.android.commonapp.h.disc_toolbar_container_viewstub, 5);
        sparseIntArray.put(in.swiggy.android.commonapp.h.disc_toolbar_container_viewstub_v2, 6);
        sparseIntArray.put(in.swiggy.android.commonapp.h.pathway_container_viewstub, 7);
        sparseIntArray.put(in.swiggy.android.commonapp.h.pathway_container_viewstub_v2, 8);
        sparseIntArray.put(in.swiggy.android.commonapp.h.collapsed_swiggy_toolbar_viewstub, 11);
        sparseIntArray.put(in.swiggy.android.commonapp.h.contextual_trigger_view_viewstub, 13);
    }

    public a1(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 18, R, S);
        in.swiggy.android.foodcommons.databinding.a aVar = (in.swiggy.android.foodcommons.databinding.a) objArrX[17];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[11]);
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[13]);
        androidx.compose.runtime.internal.b bVar3 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[5]);
        androidx.compose.runtime.internal.b bVar4 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[6]);
        h1 h1Var = (h1) objArrX[16];
        SwiggyImageView swiggyImageView = (SwiggyImageView) objArrX[3];
        FrameLayout frameLayout = (FrameLayout) objArrX[12];
        androidx.compose.runtime.internal.b bVar5 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[4]);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[2];
        androidx.compose.runtime.internal.b bVar6 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[7]);
        androidx.compose.runtime.internal.b bVar7 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[8]);
        u5 u5Var = (u5) objArrX[15];
        FrameLayout frameLayout2 = (FrameLayout) objArrX[9];
        FrameLayout frameLayout3 = (FrameLayout) objArrX[0];
        View view2 = (View) objArrX[14];
        androidx.compose.runtime.internal.b bVar8 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[1]);
        super(29, view, gVar);
        this.w = aVar;
        this.x = bVar;
        this.y = bVar2;
        this.z = bVar3;
        this.A = bVar4;
        this.B = h1Var;
        this.C = swiggyImageView;
        this.D = frameLayout;
        this.E = bVar5;
        this.F = constraintLayout;
        this.G = bVar6;
        this.H = bVar7;
        this.I = u5Var;
        this.J = frameLayout2;
        this.K = frameLayout3;
        this.L = view2;
        this.M = bVar8;
        this.Q = -1L;
        if (aVar != null) {
            aVar.f10148k = this;
        }
        bVar.f6555e = this;
        bVar2.f6555e = this;
        bVar3.f6555e = this;
        bVar4.f6555e = this;
        if (h1Var != null) {
            h1Var.f10148k = this;
        }
        swiggyImageView.setTag(null);
        frameLayout.setTag(null);
        bVar5.f6555e = this;
        FrameLayout frameLayout4 = (FrameLayout) objArrX[10];
        this.O = frameLayout4;
        frameLayout4.setTag(null);
        constraintLayout.setTag(null);
        bVar6.f6555e = this;
        bVar7.f6555e = this;
        if (u5Var != null) {
            u5Var.f10148k = this;
        }
        frameLayout2.setTag(null);
        frameLayout3.setTag(null);
        view2.setTag(null);
        bVar8.f6555e = this;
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
        this.I.J(lifecycleOwner);
        this.B.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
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

    /* JADX WARN: Code duplicated, block: B:101:0x0177 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x0179  */
    /* JADX WARN: Code duplicated, block: B:104:0x0181  */
    /* JADX WARN: Code duplicated, block: B:107:0x018a  */
    /* JADX WARN: Code duplicated, block: B:108:0x018d A[PHI: r2
  0x018d: PHI (r2v94 long) = (r2v0 long), (r2v96 long) binds: [B:92:0x015e, B:105:0x0187] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:111:0x0194 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x0196  */
    /* JADX WARN: Code duplicated, block: B:113:0x019f  */
    /* JADX WARN: Code duplicated, block: B:116:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:117:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:118:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:212:0x0319  */
    /* JADX WARN: Code duplicated, block: B:213:0x031c  */
    /* JADX WARN: Code duplicated, block: B:216:0x0324  */
    /* JADX WARN: Code duplicated, block: B:217:0x0327  */
    /* JADX WARN: Code duplicated, block: B:230:0x034e  */
    /* JADX WARN: Code duplicated, block: B:232:0x0352  */
    /* JADX WARN: Code duplicated, block: B:234:0x0357  */
    /* JADX WARN: Code duplicated, block: B:237:0x0360  */
    /* JADX WARN: Code duplicated, block: B:238:0x0363  */
    /* JADX WARN: Code duplicated, block: B:242:0x036e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:248:0x0384  */
    /* JADX WARN: Code duplicated, block: B:251:0x038d  */
    /* JADX WARN: Code duplicated, block: B:253:0x0391  */
    /* JADX WARN: Code duplicated, block: B:255:0x0396  */
    /* JADX WARN: Code duplicated, block: B:258:0x039f  */
    /* JADX WARN: Code duplicated, block: B:259:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:261:0x03a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:262:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:265:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:266:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:337:0x04fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:338:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:340:0x0502  */
    /* JADX WARN: Code duplicated, block: B:343:0x0509  */
    /* JADX WARN: Code duplicated, block: B:344:0x050c  */
    /* JADX WARN: Code duplicated, block: B:346:0x050f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:347:0x0511  */
    /* JADX WARN: Code duplicated, block: B:348:0x0514  */
    /* JADX WARN: Code duplicated, block: B:349:0x0517  */
    /* JADX WARN: Code duplicated, block: B:352:0x051f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:353:0x0521  */
    /* JADX WARN: Code duplicated, block: B:354:0x0526  */
    /* JADX WARN: Code duplicated, block: B:356:0x052a  */
    /* JADX WARN: Code duplicated, block: B:357:0x0537  */
    /* JADX WARN: Code duplicated, block: B:360:0x053e  */
    /* JADX WARN: Code duplicated, block: B:362:0x0544  */
    /* JADX WARN: Code duplicated, block: B:365:0x054b  */
    /* JADX WARN: Code duplicated, block: B:366:0x054e  */
    /* JADX WARN: Code duplicated, block: B:368:0x0551 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:369:0x0553  */
    /* JADX WARN: Code duplicated, block: B:371:0x058c  */
    /* JADX WARN: Code duplicated, block: B:372:0x0591  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:426:0x06b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:427:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:428:0x06b8  */
    /* JADX WARN: Code duplicated, block: B:431:0x06c0  */
    /* JADX WARN: Code duplicated, block: B:432:0x06c3  */
    /* JADX WARN: Code duplicated, block: B:435:0x06cc  */
    /* JADX WARN: Code duplicated, block: B:437:0x06d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:438:0x06d2  */
    /* JADX WARN: Code duplicated, block: B:439:0x06d7  */
    /* JADX WARN: Code duplicated, block: B:440:0x06da  */
    /* JADX WARN: Code duplicated, block: B:443:0x06e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:445:0x06e4  */
    /* JADX WARN: Code duplicated, block: B:447:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:450:0x06f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:452:0x06f8  */
    /* JADX WARN: Code duplicated, block: B:454:0x06fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:455:0x06fe  */
    /* JADX WARN: Code duplicated, block: B:456:0x0701  */
    /* JADX WARN: Code duplicated, block: B:457:0x0709  */
    /* JADX WARN: Code duplicated, block: B:460:0x0711 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:462:0x0714  */
    /* JADX WARN: Code duplicated, block: B:464:0x071b  */
    /* JADX WARN: Code duplicated, block: B:467:0x0724 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:469:0x0727  */
    /* JADX WARN: Code duplicated, block: B:471:0x0730  */
    /* JADX WARN: Code duplicated, block: B:474:0x073e  */
    /* JADX WARN: Code duplicated, block: B:476:0x0744 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:477:0x0746  */
    /* JADX WARN: Code duplicated, block: B:480:0x0752  */
    /* JADX WARN: Code duplicated, block: B:482:0x0758  */
    /* JADX WARN: Code duplicated, block: B:485:0x0760  */
    /* JADX WARN: Code duplicated, block: B:487:0x0767  */
    /* JADX WARN: Code duplicated, block: B:490:0x0776 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:491:0x0778  */
    /* JADX WARN: Code duplicated, block: B:494:0x0782 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:495:0x0784  */
    /* JADX WARN: Code duplicated, block: B:498:0x078c  */
    /* JADX WARN: Code duplicated, block: B:500:0x0791  */
    /* JADX WARN: Code duplicated, block: B:503:0x0799  */
    /* JADX WARN: Code duplicated, block: B:506:0x07a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:507:0x07a5  */
    /* JADX WARN: Code duplicated, block: B:510:0x07b2  */
    /* JADX WARN: Code duplicated, block: B:513:0x07bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:514:0x07be  */
    /* JADX WARN: Code duplicated, block: B:515:0x07c1  */
    /* JADX WARN: Code duplicated, block: B:518:0x07ce  */
    /* JADX WARN: Code duplicated, block: B:519:0x07d5  */
    /* JADX WARN: Code duplicated, block: B:521:0x07db  */
    /* JADX WARN: Code duplicated, block: B:524:0x07e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:525:0x07e8  */
    /* JADX WARN: Code duplicated, block: B:526:0x07eb  */
    /* JADX WARN: Code duplicated, block: B:528:0x07ef  */
    /* JADX WARN: Code duplicated, block: B:529:0x07f2  */
    /* JADX WARN: Code duplicated, block: B:531:0x0801  */
    /* JADX WARN: Code duplicated, block: B:534:0x0812 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:535:0x0814  */
    /* JADX WARN: Code duplicated, block: B:537:0x0818 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:538:0x081a  */
    /* JADX WARN: Code duplicated, block: B:539:0x081d  */
    /* JADX WARN: Code duplicated, block: B:540:0x0825  */
    /* JADX WARN: Code duplicated, block: B:543:0x082d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:544:0x082f  */
    /* JADX WARN: Code duplicated, block: B:545:0x0832  */
    /* JADX WARN: Code duplicated, block: B:548:0x083a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:550:0x083d  */
    /* JADX WARN: Code duplicated, block: B:552:0x0842  */
    /* JADX WARN: Code duplicated, block: B:555:0x084a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:556:0x084c  */
    /* JADX WARN: Code duplicated, block: B:558:0x0852  */
    /* JADX WARN: Code duplicated, block: B:55:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:561:0x0863  */
    /* JADX WARN: Code duplicated, block: B:564:0x086d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:565:0x086f  */
    /* JADX WARN: Code duplicated, block: B:566:0x0872  */
    /* JADX WARN: Code duplicated, block: B:569:0x087f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0100  */
    /* JADX WARN: Code duplicated, block: B:570:0x0884  */
    /* JADX WARN: Code duplicated, block: B:573:0x088e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:575:0x0891  */
    /* JADX WARN: Code duplicated, block: B:577:0x0895  */
    /* JADX WARN: Code duplicated, block: B:578:0x0898  */
    /* JADX WARN: Code duplicated, block: B:580:0x08a1  */
    /* JADX WARN: Code duplicated, block: B:583:0x08ab  */
    /* JADX WARN: Code duplicated, block: B:585:0x08af  */
    /* JADX WARN: Code duplicated, block: B:586:0x08b2  */
    /* JADX WARN: Code duplicated, block: B:588:0x08b5  */
    /* JADX WARN: Code duplicated, block: B:589:0x08cf  */
    /* JADX WARN: Code duplicated, block: B:593:0x08d8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:595:0x08db  */
    /* JADX WARN: Code duplicated, block: B:598:0x08e2  */
    /* JADX WARN: Code duplicated, block: B:59:0x0107 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:600:0x08fa  */
    /* JADX WARN: Code duplicated, block: B:603:0x090b  */
    /* JADX WARN: Code duplicated, block: B:606:0x091c  */
    /* JADX WARN: Code duplicated, block: B:609:0x092d  */
    /* JADX WARN: Code duplicated, block: B:60:0x0109  */
    /* JADX WARN: Code duplicated, block: B:612:0x094a  */
    /* JADX WARN: Code duplicated, block: B:615:0x095b  */
    /* JADX WARN: Code duplicated, block: B:618:0x096c  */
    /* JADX WARN: Code duplicated, block: B:61:0x0110  */
    /* JADX WARN: Code duplicated, block: B:621:0x098e  */
    /* JADX WARN: Code duplicated, block: B:622:0x0998  */
    /* JADX WARN: Code duplicated, block: B:625:0x09a0  */
    /* JADX WARN: Code duplicated, block: B:630:0x09b7  */
    /* JADX WARN: Code duplicated, block: B:635:0x09d0  */
    /* JADX WARN: Code duplicated, block: B:637:0x09d8  */
    /* JADX WARN: Code duplicated, block: B:640:0x09e9  */
    /* JADX WARN: Code duplicated, block: B:643:0x09fe  */
    /* JADX WARN: Code duplicated, block: B:646:0x0a0f  */
    /* JADX WARN: Code duplicated, block: B:649:0x0a22  */
    /* JADX WARN: Code duplicated, block: B:64:0x0117  */
    /* JADX WARN: Code duplicated, block: B:654:0x0a34  */
    /* JADX WARN: Code duplicated, block: B:656:0x0a46  */
    /* JADX WARN: Code duplicated, block: B:659:0x0a52  */
    /* JADX WARN: Code duplicated, block: B:65:0x011e  */
    /* JADX WARN: Code duplicated, block: B:662:0x0a5f  */
    /* JADX WARN: Code duplicated, block: B:667:0x0a7b  */
    /* JADX WARN: Code duplicated, block: B:669:0x0a82  */
    /* JADX WARN: Code duplicated, block: B:671:0x0a8a  */
    /* JADX WARN: Code duplicated, block: B:672:0x0a8d  */
    /* JADX WARN: Code duplicated, block: B:675:0x0a91  */
    /* JADX WARN: Code duplicated, block: B:67:0x0121  */
    /* JADX WARN: Code duplicated, block: B:680:0x0aa5  */
    /* JADX WARN: Code duplicated, block: B:681:0x0aa8  */
    /* JADX WARN: Code duplicated, block: B:683:0x0aab  */
    /* JADX WARN: Code duplicated, block: B:687:0x0ae8  */
    /* JADX WARN: Code duplicated, block: B:68:0x0126  */
    /* JADX WARN: Code duplicated, block: B:692:0x0afb  */
    /* JADX WARN: Code duplicated, block: B:695:0x0b0b  */
    /* JADX WARN: Code duplicated, block: B:700:0x0b1e  */
    /* JADX WARN: Code duplicated, block: B:702:0x0b27  */
    /* JADX WARN: Code duplicated, block: B:704:0x0b2f  */
    /* JADX WARN: Code duplicated, block: B:705:0x0b3b  */
    /* JADX WARN: Code duplicated, block: B:708:0x0b45  */
    /* JADX WARN: Code duplicated, block: B:70:0x0129  */
    /* JADX WARN: Code duplicated, block: B:711:0x0b5a  */
    /* JADX WARN: Code duplicated, block: B:712:0x0b66  */
    /* JADX WARN: Code duplicated, block: B:715:0x0b70  */
    /* JADX WARN: Code duplicated, block: B:718:0x0b83  */
    /* JADX WARN: Code duplicated, block: B:71:0x012b  */
    /* JADX WARN: Code duplicated, block: B:721:0x0b90  */
    /* JADX WARN: Code duplicated, block: B:726:0x0ba8  */
    /* JADX WARN: Code duplicated, block: B:729:0x0bb5  */
    /* JADX WARN: Code duplicated, block: B:734:0x0bdf  */
    /* JADX WARN: Code duplicated, block: B:737:0x0bea  */
    /* JADX WARN: Code duplicated, block: B:740:0x0bf5  */
    /* JADX WARN: Code duplicated, block: B:743:0x0c00  */
    /* JADX WARN: Code duplicated, block: B:746:0x0c0b  */
    /* JADX WARN: Code duplicated, block: B:749:0x0c16  */
    /* JADX WARN: Code duplicated, block: B:752:0x0c21  */
    /* JADX WARN: Code duplicated, block: B:755:0x0c2c  */
    /* JADX WARN: Code duplicated, block: B:75:0x0133 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:762:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0135  */
    /* JADX WARN: Code duplicated, block: B:77:0x0138  */
    /* JADX WARN: Code duplicated, block: B:80:0x013f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0142  */
    /* JADX WARN: Code duplicated, block: B:84:0x0149 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x014b  */
    /* JADX WARN: Code duplicated, block: B:86:0x0150  */
    /* JADX WARN: Code duplicated, block: B:89:0x0156  */
    /* JADX WARN: Code duplicated, block: B:90:0x0159  */
    /* JADX WARN: Code duplicated, block: B:93:0x0160 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0162  */
    /* JADX WARN: Code duplicated, block: B:95:0x0169  */
    /* JADX WARN: Code duplicated, block: B:98:0x0171  */
    /* JADX WARN: Code duplicated, block: B:99:0x0174  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        boolean z;
        boolean z2;
        in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c cVar;
        in.swiggy.android.discovery.backToTop.c cVar2;
        in.swiggy.android.dodineoutwidgets.viewmodels.h hVar;
        boolean z3;
        boolean z4;
        p0 p0Var;
        float f2;
        float f3;
        int i2;
        int i3;
        String str;
        boolean z5;
        ObservableBoolean observableBoolean;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        ObservableBoolean observableBoolean2;
        in.swiggy.android.discovery.usecases.o0 o0VarT4;
        boolean z12;
        boolean z13;
        boolean z14;
        int i4;
        int i5;
        in.swiggy.android.discovery.usecases.y yVarS4;
        boolean z15;
        float f4;
        ObservableBoolean observableBoolean3;
        in.swiggy.android.discovery.usecases.t1 t1VarW4;
        ObservableBoolean observableBooleanH4;
        Float f5;
        boolean z16;
        int i6;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        long j6;
        boolean z22;
        boolean z23;
        long j7;
        boolean z24;
        boolean z25;
        in.swiggy.android.discovery.usecases.y yVar;
        boolean z26;
        boolean z27;
        boolean z28;
        long j8;
        boolean z29;
        String str2;
        boolean z30;
        long j9;
        boolean z31;
        boolean z32;
        boolean z33;
        int iIntValue;
        long j10;
        boolean z34;
        androidx.databinding.z zVar;
        androidx.databinding.z zVar2;
        androidx.databinding.z zVar3;
        androidx.databinding.z zVar4;
        androidx.databinding.z zVar5;
        androidx.databinding.z zVar6;
        androidx.databinding.z zVar7;
        androidx.databinding.z zVar8;
        boolean z35;
        boolean z36;
        FrameLayout frameLayout;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i7;
        int iFloatValue;
        Object tag;
        ValueAnimator valueAnimator;
        in.swiggy.android.discovery.pageviewmodels.f0 f0Var;
        boolean z37;
        ObservableBoolean observableBoolean4;
        boolean z38;
        boolean z39;
        ObservableBoolean observableBoolean5;
        in.swiggy.android.discovery.usecases.t1 t1Var;
        ObservableBoolean observableBoolean6;
        in.swiggy.android.discovery.usecases.y yVar2;
        ObservableBoolean observableBoolean7;
        ObservableBoolean observableBoolean8;
        boolean z40;
        long j11;
        int i8;
        int i9;
        in.swiggy.android.discovery.usecases.y yVarS5;
        int i10;
        String str3;
        boolean z41;
        float f6;
        boolean z42;
        int i11;
        ObservableBoolean observableBoolean9;
        boolean z43;
        in.swiggy.android.dodineoutwidgets.viewmodels.h hVarQ4;
        boolean z44;
        boolean z45;
        boolean z46;
        long j12;
        p0 p0Var2;
        int i12;
        boolean z47;
        boolean z48;
        boolean z49;
        ObservableBoolean observableBoolean10;
        boolean z50;
        int i13;
        in.swiggy.android.discovery.backToTop.c cVarF4;
        Float f7;
        boolean z51;
        float fD;
        float f8;
        int iA;
        long j13;
        ObservableBoolean observableBoolean11;
        boolean z52;
        long j14;
        dagger.a aVarN4;
        in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c cVar3;
        ObservableBoolean observableBoolean12;
        boolean z53;
        ObservableBoolean observableBoolean13;
        ObservableInt observableInt;
        float fD2;
        ObservableBoolean observableBoolean14;
        ObservableField observableField;
        ObservableBoolean observableBooleanH5;
        ObservableBoolean observableBoolean15;
        ObservableBoolean observableBoolean16;
        boolean z54;
        boolean z55;
        int i14;
        boolean z56;
        p0 p0Var3;
        long j15;
        ObservableBoolean observableBoolean17;
        boolean z57;
        ObservableInt observableInt2;
        ObservableBoolean observableBoolean18;
        ObservableBoolean observableBoolean19;
        ObservableInt observableInt3;
        in.swiggy.android.discovery.usecases.t1 t1VarW5;
        in.swiggy.android.clusterwidget.themedrop.c cVarF5;
        long j16;
        ObservableInt observableInt4;
        ObservableBoolean observableBooleanC;
        boolean z58;
        long j17;
        ObservableInt observableIntF;
        ObservableInt observableInt5;
        ObservableField observableFieldH;
        int length;
        synchronized (this) {
            j2 = this.Q;
            this.Q = 0L;
        }
        in.swiggy.android.discovery.pageviewmodels.k kVar = this.N;
        if ((2144337915 & j2) != 0) {
            if ((j2 & 1905211873) != 0) {
                yVarS5 = kVar != null ? kVar.s4() : null;
                if ((j2 & 1619067137) != 0) {
                    j3 = 274877906944L;
                    observableBoolean9 = yVarS5 != null ? yVarS5.g1 : null;
                    R(0, observableBoolean9);
                    z43 = observableBoolean9 != null ? observableBoolean9.b : false;
                } else {
                    j3 = 274877906944L;
                    z43 = false;
                    observableBoolean9 = null;
                }
                if ((j2 & 1879048224) != 0) {
                    dagger.a aVarE4 = yVarS5 != null ? yVarS5.e4() : null;
                    in.swiggy.android.discovery.utils.s sVar = aVarE4 != null ? (in.swiggy.android.discovery.utils.s) aVarE4.get() : null;
                    j4 = 1610612752;
                    if ((j2 & 1610612768) == 0) {
                        z41 = false;
                    } else {
                        ObservableBoolean observableBoolean20 = sVar != null ? sVar.f43225d : null;
                        R(5, observableBoolean20);
                        if (observableBoolean20 != null) {
                            z41 = observableBoolean20.b;
                        } else {
                            z41 = false;
                        }
                    }
                    if ((j2 & 1879048192) != 0) {
                        ObservableFloat observableFloat = sVar != null ? sVar.f43231j : null;
                        R(28, observableFloat);
                        if (observableFloat != null) {
                            f6 = observableFloat.b;
                        }
                    }
                    if ((j2 & 1636710592) != 0) {
                        if (yVarS5 != null) {
                            cVarF5 = yVarS5.f4();
                        } else {
                            cVarF5 = null;
                        }
                        if ((j2 & 1610612800) != 0) {
                            if (cVarF5 != null) {
                                observableFieldH = cVarF5.h();
                            } else {
                                observableFieldH = null;
                            }
                            R(6, observableFieldH);
                            if (observableFieldH != null) {
                                str3 = (String) observableFieldH.e();
                            } else {
                                str3 = null;
                            }
                            if (str3 != null) {
                                length = str3.length();
                            } else {
                                length = 0;
                            }
                            z42 = length > 0;
                            if ((j2 & 1636176000) == 0) {
                                i8 = 0;
                            } else {
                                if (cVarF5 != null) {
                                    observableInt5 = cVarF5.s;
                                } else {
                                    observableInt5 = null;
                                }
                                R(7, observableInt5);
                                if (observableInt5 != null) {
                                    i8 = observableInt5.b;
                                } else {
                                    i8 = 0;
                                }
                            }
                            if ((j2 & 1610614784) == 0) {
                                i11 = 0;
                            } else {
                                if (cVarF5 != null) {
                                    observableIntF = cVarF5.f();
                                } else {
                                    observableIntF = null;
                                }
                                R(11, observableIntF);
                                if (observableIntF != null) {
                                    i11 = observableIntF.b;
                                } else {
                                    i11 = 0;
                                }
                            }
                            j16 = j2 & 1610620928;
                            if (j16 == 0) {
                                i9 = 0;
                            } else {
                                if (cVarF5 != null) {
                                    observableBooleanC = cVarF5.c();
                                } else {
                                    observableBooleanC = null;
                                }
                                R(13, observableBooleanC);
                                if (observableBooleanC != null) {
                                    z58 = observableBooleanC.b;
                                } else {
                                    z58 = false;
                                }
                                if (j16 != 0) {
                                    if (z58) {
                                        j17 = 68719476736L;
                                    } else {
                                        j17 = 34359738368L;
                                    }
                                    j2 |= j17;
                                }
                                if (z58) {
                                    i9 = 0;
                                } else {
                                    i9 = 8;
                                }
                            }
                            if ((j2 & 1611137024) == 0) {
                                i10 = 0;
                            } else {
                                if (cVarF5 != null) {
                                    observableInt4 = (ObservableInt) cVarF5.p.getF87262a();
                                } else {
                                    observableInt4 = null;
                                }
                                R(19, observableInt4);
                                if (observableInt4 != null) {
                                    i10 = observableInt4.b;
                                } else {
                                    i10 = 0;
                                }
                            }
                        } else {
                            str3 = null;
                        }
                        if ((j2 & 1636176000) == 0) {
                            i8 = 0;
                        } else {
                            if (cVarF5 != null) {
                                observableInt5 = cVarF5.s;
                            } else {
                                observableInt5 = null;
                            }
                            R(7, observableInt5);
                            if (observableInt5 != null) {
                                i8 = observableInt5.b;
                            } else {
                                i8 = 0;
                            }
                        }
                        if ((j2 & 1610614784) == 0) {
                            i11 = 0;
                        } else {
                            if (cVarF5 != null) {
                                observableIntF = cVarF5.f();
                            } else {
                                observableIntF = null;
                            }
                            R(11, observableIntF);
                            if (observableIntF != null) {
                                i11 = observableIntF.b;
                            } else {
                                i11 = 0;
                            }
                        }
                        j16 = j2 & 1610620928;
                        if (j16 == 0) {
                            i9 = 0;
                        } else {
                            if (cVarF5 != null) {
                                observableBooleanC = cVarF5.c();
                            } else {
                                observableBooleanC = null;
                            }
                            R(13, observableBooleanC);
                            if (observableBooleanC != null) {
                                z58 = observableBooleanC.b;
                            } else {
                                z58 = false;
                            }
                            if (j16 != 0) {
                                if (z58) {
                                    j17 = 68719476736L;
                                } else {
                                    j17 = 34359738368L;
                                }
                                j2 |= j17;
                            }
                            if (z58) {
                                i9 = 0;
                            } else {
                                i9 = 8;
                            }
                        }
                        if ((j2 & 1611137024) == 0) {
                            i10 = 0;
                        } else {
                            if (cVarF5 != null) {
                                observableInt4 = (ObservableInt) cVarF5.p.getF87262a();
                            } else {
                                observableInt4 = null;
                            }
                            R(19, observableInt4);
                            if (observableInt4 != null) {
                                i10 = observableInt4.b;
                            } else {
                                i10 = 0;
                            }
                        }
                    } else {
                        i8 = 0;
                        i9 = 0;
                        i10 = 0;
                        str3 = null;
                        z42 = false;
                        i11 = 0;
                    }
                } else {
                    j4 = 1610612752;
                    z41 = false;
                }
                f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if ((j2 & 1636710592) != 0) {
                    if (yVarS5 != null) {
                        cVarF5 = yVarS5.f4();
                    } else {
                        cVarF5 = null;
                    }
                    if ((j2 & 1610612800) != 0) {
                        if (cVarF5 != null) {
                            observableFieldH = cVarF5.h();
                        } else {
                            observableFieldH = null;
                        }
                        R(6, observableFieldH);
                        if (observableFieldH != null) {
                            str3 = (String) observableFieldH.e();
                        } else {
                            str3 = null;
                        }
                        if (str3 != null) {
                            length = str3.length();
                        } else {
                            length = 0;
                        }
                        if (length > 0) {
                        }
                        if ((j2 & 1636176000) == 0) {
                            i8 = 0;
                        } else {
                            if (cVarF5 != null) {
                                observableInt5 = cVarF5.s;
                            } else {
                                observableInt5 = null;
                            }
                            R(7, observableInt5);
                            if (observableInt5 != null) {
                                i8 = observableInt5.b;
                            } else {
                                i8 = 0;
                            }
                        }
                        if ((j2 & 1610614784) == 0) {
                            i11 = 0;
                        } else {
                            if (cVarF5 != null) {
                                observableIntF = cVarF5.f();
                            } else {
                                observableIntF = null;
                            }
                            R(11, observableIntF);
                            if (observableIntF != null) {
                                i11 = observableIntF.b;
                            } else {
                                i11 = 0;
                            }
                        }
                        j16 = j2 & 1610620928;
                        if (j16 == 0) {
                            i9 = 0;
                        } else {
                            if (cVarF5 != null) {
                                observableBooleanC = cVarF5.c();
                            } else {
                                observableBooleanC = null;
                            }
                            R(13, observableBooleanC);
                            if (observableBooleanC != null) {
                                z58 = observableBooleanC.b;
                            } else {
                                z58 = false;
                            }
                            if (j16 != 0) {
                                if (z58) {
                                    j17 = 68719476736L;
                                } else {
                                    j17 = 34359738368L;
                                }
                                j2 |= j17;
                            }
                            if (z58) {
                                i9 = 0;
                            } else {
                                i9 = 8;
                            }
                        }
                        if ((j2 & 1611137024) == 0) {
                            i10 = 0;
                        } else {
                            if (cVarF5 != null) {
                                observableInt4 = (ObservableInt) cVarF5.p.getF87262a();
                            } else {
                                observableInt4 = null;
                            }
                            R(19, observableInt4);
                            if (observableInt4 != null) {
                                i10 = observableInt4.b;
                            } else {
                                i10 = 0;
                            }
                        }
                    } else {
                        str3 = null;
                    }
                    if ((j2 & 1636176000) == 0) {
                        i8 = 0;
                    } else {
                        if (cVarF5 != null) {
                            observableInt5 = cVarF5.s;
                        } else {
                            observableInt5 = null;
                        }
                        R(7, observableInt5);
                        if (observableInt5 != null) {
                            i8 = observableInt5.b;
                        } else {
                            i8 = 0;
                        }
                    }
                    if ((j2 & 1610614784) == 0) {
                        i11 = 0;
                    } else {
                        if (cVarF5 != null) {
                            observableIntF = cVarF5.f();
                        } else {
                            observableIntF = null;
                        }
                        R(11, observableIntF);
                        if (observableIntF != null) {
                            i11 = observableIntF.b;
                        } else {
                            i11 = 0;
                        }
                    }
                    j16 = j2 & 1610620928;
                    if (j16 == 0) {
                        i9 = 0;
                    } else {
                        if (cVarF5 != null) {
                            observableBooleanC = cVarF5.c();
                        } else {
                            observableBooleanC = null;
                        }
                        R(13, observableBooleanC);
                        if (observableBooleanC != null) {
                            z58 = observableBooleanC.b;
                        } else {
                            z58 = false;
                        }
                        if (j16 != 0) {
                            if (z58) {
                                j17 = 68719476736L;
                            } else {
                                j17 = 34359738368L;
                            }
                            j2 |= j17;
                        }
                        if (z58) {
                            i9 = 0;
                        } else {
                            i9 = 8;
                        }
                    }
                    if ((j2 & 1611137024) == 0) {
                        i10 = 0;
                    } else {
                        if (cVarF5 != null) {
                            observableInt4 = (ObservableInt) cVarF5.p.getF87262a();
                        } else {
                            observableInt4 = null;
                        }
                        R(19, observableInt4);
                        if (observableInt4 != null) {
                            i10 = observableInt4.b;
                        } else {
                            i10 = 0;
                        }
                    }
                } else {
                    i8 = 0;
                    i9 = 0;
                    i10 = 0;
                    str3 = null;
                    z42 = false;
                    i11 = 0;
                }
            } else {
                j3 = 274877906944L;
                j4 = 1610612752;
                i8 = 0;
                i9 = 0;
                yVarS5 = null;
                i10 = 0;
                str3 = null;
                z41 = false;
                f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                z42 = false;
                i11 = 0;
                observableBoolean9 = null;
                z43 = false;
            }
            long j18 = j2 & 1610694664;
            long j19 = j2;
            if (j18 != 0) {
                ObservableBoolean observableBoolean21 = kVar != null ? kVar.V3 : null;
                R(3, observableBoolean21);
                z9 = observableBoolean21 != null ? observableBoolean21.b : false;
                if (j18 != 0) {
                    j19 = z9 ? j19 | 70368744177664L : j19 | 35184372088832L;
                }
            } else {
                z9 = false;
            }
            if ((j19 & 1610612736) != 0) {
                if (kVar != null) {
                    z45 = (kVar.f42242d.F() || kVar.X3) ? false : true;
                    hVarQ4 = kVar.Q4();
                } else {
                    hVarQ4 = null;
                    z45 = false;
                }
                z44 = hVarQ4 != null ? hVarQ4.q : false;
                z46 = !z44;
            } else {
                hVarQ4 = null;
                z44 = false;
                z45 = false;
                z46 = false;
            }
            if ((j19 & 1640437633) != 0) {
                o0VarT4 = kVar != null ? kVar.t4() : null;
                if ((j19 & 1619067137) != 0) {
                    if (o0VarT4 != null) {
                        t1VarW5 = o0VarT4.w4();
                        observableBooleanH5 = o0VarT4.h4();
                    } else {
                        t1VarW5 = null;
                        observableBooleanH5 = null;
                    }
                    R(16, observableBooleanH5);
                    observableBoolean15 = t1VarW5 != null ? t1VarW5.B : null;
                    in.swiggy.android.discovery.usecases.t1 t1Var2 = t1VarW5;
                    R(8, observableBoolean15);
                    boolean z59 = observableBooleanH5 != null ? observableBooleanH5.b : false;
                    if ((j19 & 1610678272) != 0) {
                        j19 = z59 ? j19 | FileUtils.ONE_PB : j19 | 562949953421312L;
                    }
                    z12 = z59;
                    boolean z60 = observableBoolean15 != null ? observableBoolean15.b : false;
                    long j20 = j19 & 1619001601;
                    if (j20 != 0) {
                        z14 = !z60;
                        if (j20 != 0) {
                            j19 = !z60 ? j19 | 4294967296L : j19 | 2147483648L;
                        }
                        j12 = j19;
                    } else {
                        j12 = j19;
                        z14 = false;
                    }
                    z48 = z60;
                    t1VarW4 = t1Var2;
                } else {
                    z44 = z44;
                    i8 = i8;
                    j12 = j19;
                    t1VarW4 = null;
                    observableBooleanH5 = null;
                    observableBoolean15 = null;
                    z48 = false;
                    z12 = false;
                    z14 = false;
                }
                if ((j12 & 1636241793) != 0) {
                    in.swiggy.android.discovery.usecases.f fVarB4 = o0VarT4 != null ? o0VarT4.b4() : null;
                    if ((j12 & 1636176000) != 0) {
                        observableBoolean16 = observableBooleanH5;
                        if (fVarB4 != null) {
                            ObservableBoolean observableBoolean22 = fVarB4.f42823i;
                            ObservableBoolean observableBoolean23 = observableBoolean15;
                            observableInt3 = fVarB4.f42819e;
                            observableBoolean19 = observableBoolean22;
                            observableBoolean10 = observableBoolean23;
                        } else {
                            observableBoolean10 = observableBoolean15;
                            observableBoolean19 = null;
                            observableInt3 = null;
                        }
                        yVarS4 = yVarS5;
                        R(17, observableBoolean19);
                        R(18, observableInt3);
                        z55 = observableBoolean19 != null ? observableBoolean19.b : false;
                        i14 = observableInt3 != null ? observableInt3.b : 0;
                        if (fVarB4 != null) {
                            observableBoolean18 = fVarB4.f42822h;
                        } else {
                            observableBoolean18 = null;
                        }
                        R(23, observableBoolean18);
                        if (observableBoolean18 != null) {
                            z54 = observableBoolean18.b;
                        } else {
                            z54 = false;
                        }
                        if ((j12 & 1619067137) == 0 && kVar != null && z43 && !z48 && (!z54 || z12)) {
                            z56 = true;
                        }
                        if ((j12 & 1610613760) != 0) {
                            z15 = z54;
                            if (o0VarT4 != null) {
                                observableInt2 = o0VarT4.T3;
                            } else {
                                observableInt2 = null;
                            }
                            z50 = z55;
                            R(10, observableInt2);
                            i13 = observableInt2 != null ? observableInt2.b : 0;
                            if ((j12 & 1610612736) != 0 || o0VarT4 == null) {
                                i13 = i13;
                                p0Var3 = null;
                            } else {
                                p0Var3 = this.P;
                                if (p0Var3 == null) {
                                    p0Var3 = new p0(3);
                                    this.P = p0Var3;
                                }
                                p0Var3.b = o0VarT4;
                            }
                            j15 = j12 & 1614807552;
                            if (j15 != 0) {
                                if (o0VarT4 != null) {
                                    observableBoolean17 = o0VarT4.g3;
                                } else {
                                    observableBoolean17 = null;
                                }
                                in.swiggy.android.discovery.usecases.o0 o0Var = o0VarT4;
                                R(22, observableBoolean17);
                                if (observableBoolean17 != null) {
                                    z57 = observableBoolean17.b;
                                } else {
                                    z57 = false;
                                }
                                if (j15 != 0) {
                                    if (z57) {
                                        j12 |= 18014398509481984L;
                                    } else {
                                        j12 |= 9007199254740992L;
                                    }
                                }
                                z47 = z57;
                                o0VarT4 = o0Var;
                            } else {
                                z47 = false;
                            }
                            z49 = z56;
                            i12 = i14;
                            p0Var2 = p0Var3;
                            observableBooleanH4 = observableBoolean16;
                        } else {
                            z15 = z54;
                            z50 = z55;
                        }
                        if ((j12 & 1610612736) != 0) {
                            i13 = i13;
                            p0Var3 = null;
                        } else {
                            i13 = i13;
                            p0Var3 = null;
                        }
                        j15 = j12 & 1614807552;
                        if (j15 != 0) {
                            if (o0VarT4 != null) {
                                observableBoolean17 = o0VarT4.g3;
                            } else {
                                observableBoolean17 = null;
                            }
                            in.swiggy.android.discovery.usecases.o0 o0Var2 = o0VarT4;
                            R(22, observableBoolean17);
                            if (observableBoolean17 != null) {
                                z57 = observableBoolean17.b;
                            } else {
                                z57 = false;
                            }
                            if (j15 != 0) {
                                if (z57) {
                                    j12 |= 18014398509481984L;
                                } else {
                                    j12 |= 9007199254740992L;
                                }
                            }
                            z47 = z57;
                            o0VarT4 = o0Var2;
                        } else {
                            z47 = false;
                        }
                        z49 = z56;
                        i12 = i14;
                        p0Var2 = p0Var3;
                        observableBooleanH4 = observableBoolean16;
                    } else {
                        observableBoolean16 = observableBooleanH5;
                        observableBoolean10 = observableBoolean15;
                        yVarS4 = yVarS5;
                        z55 = false;
                    }
                    if (fVarB4 != null) {
                        observableBoolean18 = fVarB4.f42822h;
                    } else {
                        observableBoolean18 = null;
                    }
                    R(23, observableBoolean18);
                    if (observableBoolean18 != null) {
                        z54 = observableBoolean18.b;
                    } else {
                        z54 = false;
                    }
                    if ((j12 & 1619067137) == 0) {
                    }
                    if ((j12 & 1610613760) != 0) {
                        z15 = z54;
                        if (o0VarT4 != null) {
                            observableInt2 = o0VarT4.T3;
                        } else {
                            observableInt2 = null;
                        }
                        z50 = z55;
                        R(10, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j12 & 1610612736) != 0) {
                            i13 = i13;
                            p0Var3 = null;
                        } else {
                            i13 = i13;
                            p0Var3 = null;
                        }
                        j15 = j12 & 1614807552;
                        if (j15 != 0) {
                            if (o0VarT4 != null) {
                                observableBoolean17 = o0VarT4.g3;
                            } else {
                                observableBoolean17 = null;
                            }
                            in.swiggy.android.discovery.usecases.o0 o0Var3 = o0VarT4;
                            R(22, observableBoolean17);
                            if (observableBoolean17 != null) {
                                z57 = observableBoolean17.b;
                            } else {
                                z57 = false;
                            }
                            if (j15 != 0) {
                                if (z57) {
                                    j12 |= 18014398509481984L;
                                } else {
                                    j12 |= 9007199254740992L;
                                }
                            }
                            z47 = z57;
                            o0VarT4 = o0Var3;
                        } else {
                            z47 = false;
                        }
                        z49 = z56;
                        i12 = i14;
                        p0Var2 = p0Var3;
                        observableBooleanH4 = observableBoolean16;
                    } else {
                        z15 = z54;
                        z50 = z55;
                    }
                    if ((j12 & 1610612736) != 0) {
                        i13 = i13;
                        p0Var3 = null;
                    } else {
                        i13 = i13;
                        p0Var3 = null;
                    }
                    j15 = j12 & 1614807552;
                    if (j15 != 0) {
                        if (o0VarT4 != null) {
                            observableBoolean17 = o0VarT4.g3;
                        } else {
                            observableBoolean17 = null;
                        }
                        in.swiggy.android.discovery.usecases.o0 o0Var4 = o0VarT4;
                        R(22, observableBoolean17);
                        if (observableBoolean17 != null) {
                            z57 = observableBoolean17.b;
                        } else {
                            z57 = false;
                        }
                        if (j15 != 0) {
                            if (z57) {
                                j12 |= 18014398509481984L;
                            } else {
                                j12 |= 9007199254740992L;
                            }
                        }
                        z47 = z57;
                        o0VarT4 = o0Var4;
                    } else {
                        z47 = false;
                    }
                    z49 = z56;
                    i12 = i14;
                    p0Var2 = p0Var3;
                    observableBooleanH4 = observableBoolean16;
                } else {
                    t1VarW4 = t1VarW4;
                    observableBoolean16 = observableBooleanH5;
                    observableBoolean10 = observableBoolean15;
                    yVarS4 = yVarS5;
                    z54 = false;
                    z55 = false;
                    i14 = 0;
                }
                z56 = false;
                if ((j12 & 1610613760) != 0) {
                    z15 = z54;
                    if (o0VarT4 != null) {
                        observableInt2 = o0VarT4.T3;
                    } else {
                        observableInt2 = null;
                    }
                    z50 = z55;
                    R(10, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j12 & 1610612736) != 0) {
                        i13 = i13;
                        p0Var3 = null;
                    } else {
                        i13 = i13;
                        p0Var3 = null;
                    }
                    j15 = j12 & 1614807552;
                    if (j15 != 0) {
                        if (o0VarT4 != null) {
                            observableBoolean17 = o0VarT4.g3;
                        } else {
                            observableBoolean17 = null;
                        }
                        in.swiggy.android.discovery.usecases.o0 o0Var5 = o0VarT4;
                        R(22, observableBoolean17);
                        if (observableBoolean17 != null) {
                            z57 = observableBoolean17.b;
                        } else {
                            z57 = false;
                        }
                        if (j15 != 0) {
                            if (z57) {
                                j12 |= 18014398509481984L;
                            } else {
                                j12 |= 9007199254740992L;
                            }
                        }
                        z47 = z57;
                        o0VarT4 = o0Var5;
                    } else {
                        z47 = false;
                    }
                    z49 = z56;
                    i12 = i14;
                    p0Var2 = p0Var3;
                    observableBooleanH4 = observableBoolean16;
                } else {
                    z15 = z54;
                    z50 = z55;
                }
                if ((j12 & 1610612736) != 0) {
                    i13 = i13;
                    p0Var3 = null;
                } else {
                    i13 = i13;
                    p0Var3 = null;
                }
                j15 = j12 & 1614807552;
                if (j15 != 0) {
                    if (o0VarT4 != null) {
                        observableBoolean17 = o0VarT4.g3;
                    } else {
                        observableBoolean17 = null;
                    }
                    in.swiggy.android.discovery.usecases.o0 o0Var6 = o0VarT4;
                    R(22, observableBoolean17);
                    if (observableBoolean17 != null) {
                        z57 = observableBoolean17.b;
                    } else {
                        z57 = false;
                    }
                    if (j15 != 0) {
                        if (z57) {
                            j12 |= 18014398509481984L;
                        } else {
                            j12 |= 9007199254740992L;
                        }
                    }
                    z47 = z57;
                    o0VarT4 = o0Var6;
                } else {
                    z47 = false;
                }
                z49 = z56;
                i12 = i14;
                p0Var2 = p0Var3;
                observableBooleanH4 = observableBoolean16;
            } else {
                hVarQ4 = hVarQ4;
                z44 = z44;
                i8 = i8;
                i9 = i9;
                yVarS4 = yVarS5;
                j12 = j19;
                o0VarT4 = null;
                t1VarW4 = null;
                observableBooleanH4 = null;
                p0Var2 = null;
                i12 = 0;
                z47 = false;
                z48 = false;
                z49 = false;
                z12 = false;
                observableBoolean10 = null;
                z14 = false;
                z15 = false;
                z50 = false;
                i13 = 0;
            }
            if ((j12 & 1845493776) != 0) {
                cVarF4 = kVar != null ? kVar.f4() : null;
                if ((j12 & j4) != 0) {
                    ObservableField observableField2 = cVarF4 != null ? cVarF4.f41655m : null;
                    R(4, observableField2);
                    fD2 = androidx.databinding.z.D(observableField2 != null ? (Float) observableField2.e() : null);
                } else {
                    fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                long j21 = j12 & 1845493760;
                if (j21 != 0) {
                    f8 = fD2;
                    if (cVarF4 != null) {
                        ObservableField observableField3 = cVarF4.f41651i;
                        observableBoolean14 = cVarF4.n;
                        observableField = observableField3;
                    } else {
                        observableBoolean14 = null;
                        observableField = null;
                    }
                    R(25, observableField);
                    R(26, observableBoolean14);
                    f7 = observableField != null ? (Float) observableField.e() : null;
                    boolean z61 = observableBoolean14 != null ? observableBoolean14.b : false;
                    if (j21 != 0) {
                        j12 = z61 ? j12 | j3 : j12 | 137438953472L;
                    }
                    fD = androidx.databinding.z.D(f7);
                    z51 = z61;
                    cVarF4 = cVarF4;
                } else {
                    f8 = fD2;
                    f7 = null;
                    z51 = false;
                    fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
            } else {
                o0VarT4 = o0VarT4;
                t1VarW4 = t1VarW4;
                observableBooleanH4 = observableBooleanH4;
                cVarF4 = null;
                f7 = null;
                z51 = false;
                fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            if ((j12 & 1636176000) != 0) {
                in.swiggy.android.clusterwidget.masthead.i iVarL4 = kVar != null ? kVar.L4() : null;
                f5 = f7;
                if (iVarL4 != null) {
                    observableInt = iVarL4.K;
                    observableBoolean13 = iVarL4.w;
                } else {
                    observableBoolean13 = null;
                    observableInt = null;
                }
                z16 = z51;
                R(12, observableInt);
                R(24, observableBoolean13);
                iA = observableInt != null ? observableInt.b : 0;
                boolean z62 = observableBoolean13 != null ? observableBoolean13.b : false;
                if (kVar != null) {
                    if (z15) {
                        iA = (!z50 || i12 == 0) ? ((in.swiggy.android.mvvm.services.k) kVar.S4().get()).a(in.swiggy.android.commonapp.e.cluster_card_sticky_bg) : in.swiggy.android.mvvm.bindingadapters.d.a(0.3f, i12);
                    } else if (!z62) {
                        iA = i8;
                    }
                }
                j13 = j12 & 1610694912;
                if (j13 != 0) {
                    if (kVar != null) {
                        observableBoolean11 = kVar.W3;
                    } else {
                        observableBoolean11 = null;
                    }
                    R(14, observableBoolean11);
                    if (observableBoolean11 != null) {
                        z52 = observableBoolean11.b;
                    } else {
                        z52 = false;
                    }
                    if (j13 != 0) {
                        if (z52) {
                            j12 |= 17592186044416L;
                        } else {
                            j12 |= 8796093022208L;
                        }
                    }
                } else {
                    observableBoolean11 = null;
                    z52 = false;
                }
                j14 = j12 & 1610645506;
                if (j14 != 0) {
                    if (kVar != null) {
                        aVarN4 = kVar.n4();
                    } else {
                        aVarN4 = null;
                    }
                    if (aVarN4 != null) {
                        cVar3 = (in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c) aVarN4.get();
                    } else {
                        cVar3 = null;
                    }
                    int i15 = iA;
                    if (cVar3 != null) {
                        observableBoolean12 = cVar3.f41772m;
                    } else {
                        observableBoolean12 = null;
                    }
                    in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c cVar4 = cVar3;
                    R(1, observableBoolean12);
                    if (observableBoolean12 != null) {
                        z53 = observableBoolean12.b;
                    } else {
                        z53 = false;
                    }
                    if (j14 != 0) {
                        if (z53) {
                            j12 |= 72057594037927936L;
                        } else {
                            j12 |= 36028797018963968L;
                        }
                    }
                    boolean z63 = z48;
                    z7 = z53;
                    z = z44;
                    j5 = j12;
                    i5 = i10;
                    z3 = z49;
                    z8 = z47;
                    z6 = z52;
                    hVar = hVarQ4;
                    z11 = z63;
                    z2 = z46;
                    i4 = i15;
                    i6 = i13;
                    f4 = f6;
                    z10 = z43;
                    observableBoolean3 = observableBoolean10;
                    f2 = f8;
                    str = str3;
                    z13 = z41;
                    z4 = z45;
                    p0Var = p0Var2;
                    z5 = z42;
                    f3 = fD;
                    cVar2 = cVarF4;
                    observableBoolean = observableBoolean9;
                    i3 = i11;
                    i2 = i9;
                    observableBoolean2 = observableBoolean11;
                    cVar = cVar4;
                } else {
                    int i16 = iA;
                    z2 = z46;
                    z = z44;
                    j5 = j12;
                    i4 = i16;
                    i6 = i13;
                    i5 = i10;
                    f4 = f6;
                    z10 = z43;
                    z3 = z49;
                    observableBoolean3 = observableBoolean10;
                    f2 = f8;
                    str = str3;
                    z13 = z41;
                    z4 = z45;
                    z8 = z47;
                    p0Var = p0Var2;
                    z6 = z52;
                    z5 = z42;
                    f3 = fD;
                    hVar = hVarQ4;
                    cVar2 = cVarF4;
                    observableBoolean = observableBoolean9;
                    z11 = z48;
                    z7 = false;
                    i3 = i11;
                    i2 = i9;
                    observableBoolean2 = observableBoolean11;
                    cVar = null;
                }
            } else {
                cVarF4 = cVarF4;
                f5 = f7;
                z16 = z51;
            }
            iA = 0;
            j13 = j12 & 1610694912;
            if (j13 != 0) {
                if (kVar != null) {
                    observableBoolean11 = kVar.W3;
                } else {
                    observableBoolean11 = null;
                }
                R(14, observableBoolean11);
                if (observableBoolean11 != null) {
                    z52 = observableBoolean11.b;
                } else {
                    z52 = false;
                }
                if (j13 != 0) {
                    if (z52) {
                        j12 |= 17592186044416L;
                    } else {
                        j12 |= 8796093022208L;
                    }
                }
            } else {
                observableBoolean11 = null;
                z52 = false;
            }
            j14 = j12 & 1610645506;
            if (j14 != 0) {
                if (kVar != null) {
                    aVarN4 = kVar.n4();
                } else {
                    aVarN4 = null;
                }
                if (aVarN4 != null) {
                    cVar3 = (in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c) aVarN4.get();
                } else {
                    cVar3 = null;
                }
                int i17 = iA;
                if (cVar3 != null) {
                    observableBoolean12 = cVar3.f41772m;
                } else {
                    observableBoolean12 = null;
                }
                in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c cVar5 = cVar3;
                R(1, observableBoolean12);
                if (observableBoolean12 != null) {
                    z53 = observableBoolean12.b;
                } else {
                    z53 = false;
                }
                if (j14 != 0) {
                    if (z53) {
                        j12 |= 72057594037927936L;
                    } else {
                        j12 |= 36028797018963968L;
                    }
                }
                boolean z64 = z48;
                z7 = z53;
                z = z44;
                j5 = j12;
                i5 = i10;
                z3 = z49;
                z8 = z47;
                z6 = z52;
                hVar = hVarQ4;
                z11 = z64;
                z2 = z46;
                i4 = i17;
                i6 = i13;
                f4 = f6;
                z10 = z43;
                observableBoolean3 = observableBoolean10;
                f2 = f8;
                str = str3;
                z13 = z41;
                z4 = z45;
                p0Var = p0Var2;
                z5 = z42;
                f3 = fD;
                cVar2 = cVarF4;
                observableBoolean = observableBoolean9;
                i3 = i11;
                i2 = i9;
                observableBoolean2 = observableBoolean11;
                cVar = cVar5;
            } else {
                int i18 = iA;
                z2 = z46;
                z = z44;
                j5 = j12;
                i4 = i18;
                i6 = i13;
                i5 = i10;
                f4 = f6;
                z10 = z43;
                z3 = z49;
                observableBoolean3 = observableBoolean10;
                f2 = f8;
                str = str3;
                z13 = z41;
                z4 = z45;
                z8 = z47;
                p0Var = p0Var2;
                z6 = z52;
                z5 = z42;
                f3 = fD;
                hVar = hVarQ4;
                cVar2 = cVarF4;
                observableBoolean = observableBoolean9;
                z11 = z48;
                z7 = false;
                i3 = i11;
                i2 = i9;
                observableBoolean2 = observableBoolean11;
                cVar = null;
            }
        } else {
            j3 = 274877906944L;
            j4 = 1610612752;
            j5 = j2;
            z = false;
            z2 = false;
            cVar = null;
            cVar2 = null;
            hVar = null;
            z3 = false;
            z4 = false;
            p0Var = null;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            i2 = 0;
            i3 = 0;
            str = null;
            z5 = false;
            observableBoolean = null;
            z6 = false;
            z7 = false;
            z8 = false;
            z9 = false;
            z10 = false;
            z11 = false;
            observableBoolean2 = null;
            o0VarT4 = null;
            z12 = false;
            z13 = false;
            z14 = false;
            i4 = 0;
            i5 = 0;
            yVarS4 = null;
            z15 = false;
            f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            observableBoolean3 = null;
            t1VarW4 = null;
            observableBooleanH4 = null;
            f5 = null;
            z16 = false;
            i6 = 0;
        }
        if ((j5 & 18085042131566592L) != 0) {
            if ((j5 & j3) != 0) {
                if (kVar != null) {
                    o0VarT4 = kVar.t4();
                }
                in.swiggy.android.discovery.usecases.o0 o0Var7 = o0VarT4;
                ObservableBoolean observableBoolean24 = o0Var7 != null ? o0Var7.x4 : null;
                o0VarT4 = o0Var7;
                R(27, observableBoolean24);
                z18 = !(observableBoolean24 != null ? observableBoolean24.b : false);
            } else {
                z18 = false;
            }
            if ((j5 & 18014398509481984L) != 0) {
                ObservableBoolean observableBoolean25 = kVar != null ? kVar.n2 : null;
                R(9, observableBoolean25);
                z17 = true;
                z40 = !(observableBoolean25 != null ? observableBoolean25.b : false);
            } else {
                z17 = true;
                z40 = false;
            }
            if ((j5 & 70368744177664L) != 0) {
                ObservableBoolean observableBoolean26 = kVar != null ? kVar.W3 : observableBoolean2;
                z19 = z40;
                R(14, observableBoolean26);
                if (observableBoolean26 != null) {
                    z6 = observableBoolean26.b;
                }
                if ((j5 & 1610694912) != 0) {
                    j11 = z6 ? j5 | 17592186044416L : j5 | 8796093022208L;
                } else {
                    j11 = j5;
                }
                z20 = !z6;
                j5 = j11;
            } else {
                z19 = z40;
            }
            if ((j5 & 72057594037927936L) == 0) {
                z21 = false;
            } else {
                if (cVar != null) {
                    observableBoolean8 = cVar.f41771l;
                } else {
                    observableBoolean8 = null;
                }
                R(15, observableBoolean8);
                if (observableBoolean8 != null) {
                    z21 = observableBoolean8.b;
                } else {
                    z21 = false;
                }
            }
            j6 = j5 & 4294967296L;
            if (j6 != 0) {
                z22 = !z15;
                if (j6 != 0) {
                    if (z15) {
                        j5 |= 2251799813685248L;
                    } else {
                        j5 |= 4503599627370496L;
                    }
                }
            } else {
                z22 = false;
            }
            if ((j5 & 1845493760) != 0) {
                if (!z16) {
                    z18 = false;
                }
                z23 = z18;
            } else {
                z23 = false;
            }
            j7 = j5 & 1610694664;
            if (j7 != 0) {
                if (!z9) {
                    z20 = false;
                }
                if (j7 != 0) {
                    if (z20) {
                        j5 |= 282574488338432L;
                    } else {
                        j5 |= 141287244169216L;
                    }
                }
            } else {
                z20 = false;
            }
            if ((j5 & 1614807552) != 0) {
                if (!z8) {
                    z19 = false;
                }
                z24 = z19;
            } else {
                z24 = false;
            }
            if ((j5 & 1610645506) != 0) {
                if (!z7) {
                    z21 = false;
                }
                z25 = z21;
            } else {
                z25 = false;
            }
            if ((j5 & 2543170395045888L) != 0) {
                if ((j5 & 2251799813685248L) == 0) {
                    if (kVar != null) {
                        yVarS4 = kVar.s4();
                    }
                    yVar2 = yVarS4;
                    if (yVar2 != null) {
                        observableBoolean7 = yVar2.g1;
                    } else {
                        observableBoolean7 = observableBoolean;
                    }
                    R(0, observableBoolean7);
                    if (observableBoolean7 != null) {
                        z10 = observableBoolean7.b;
                    }
                    yVarS4 = yVar2;
                }
                if ((j5 & 291370581360640L) == 0) {
                    if (kVar != null) {
                        o0VarT4 = kVar.t4();
                    }
                    if ((j5 & 8796093022208L) != 0) {
                        if (o0VarT4 != null) {
                            t1VarW4 = o0VarT4.w4();
                        }
                        t1Var = t1VarW4;
                        if (t1Var != null) {
                            observableBoolean6 = t1Var.B;
                        } else {
                            observableBoolean6 = observableBoolean3;
                        }
                        R(8, observableBoolean6);
                        if (observableBoolean6 != null) {
                            z11 = observableBoolean6.b;
                        }
                    }
                    if ((j5 & 282574488338432L) == 0) {
                        if (o0VarT4 != null) {
                            observableBooleanH4 = o0VarT4.h4();
                        }
                        observableBoolean5 = observableBooleanH4;
                        R(16, observableBoolean5);
                        if (observableBoolean5 != null) {
                            z12 = observableBoolean5.b;
                        }
                        if ((j5 & 1610678272) != 0) {
                            if (z12) {
                                j5 |= FileUtils.ONE_PB;
                            } else {
                                j5 |= 562949953421312L;
                            }
                        }
                        if ((j5 & FileUtils.ONE_TB) != 0) {
                            z26 = !z12;
                            observableBooleanH4 = observableBoolean5;
                            yVar = yVarS4;
                        } else {
                            observableBooleanH4 = observableBoolean5;
                        }
                    }
                }
                if ((j5 & 1610694664) != 0) {
                    if (z20) {
                        z38 = z26;
                    } else {
                        z38 = false;
                    }
                    if (z20) {
                        z39 = z12;
                    } else {
                        z39 = false;
                    }
                    z27 = z38;
                    z28 = z39;
                } else {
                    z27 = false;
                    z28 = false;
                }
                j8 = j5 & 1610694912;
                if (j8 != 0) {
                    if (z6) {
                        z11 = z17;
                    }
                    if (j8 != 0) {
                        if (z11) {
                            j5 |= 4415226380288L;
                        } else {
                            j5 |= 2207613190144L;
                        }
                    }
                } else {
                    z11 = false;
                }
                if ((j5 & 4294967296L) != 0) {
                    z10 = false;
                } else if (z22) {
                    z10 = z17;
                }
                if ((j5 & 1619001601) != 0) {
                    if (!z14) {
                        z10 = false;
                    }
                    z29 = z10;
                } else {
                    z29 = false;
                }
                if ((j5 & 4415226380288L) != 0) {
                    if (kVar != null) {
                        o0VarT4 = kVar.t4();
                    }
                    if (o0VarT4 != null) {
                        observableBooleanH4 = o0VarT4.h4();
                    }
                    str2 = str;
                    z30 = z5;
                    observableBoolean4 = observableBooleanH4;
                    R(16, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z12 = observableBoolean4.b;
                    }
                    if ((j5 & 1610678272) != 0) {
                        if (z12) {
                            j5 |= FileUtils.ONE_PB;
                        } else {
                            j5 |= 562949953421312L;
                        }
                    }
                    if ((j5 & 17179869184L) != 0) {
                        z26 = !z12;
                    }
                } else {
                    str2 = str;
                    z30 = z5;
                }
                j9 = j5 & 1610694912;
                if (j9 != 0) {
                    if (!z11) {
                        z26 = false;
                    }
                    if (z11) {
                        z37 = z12;
                    } else {
                        z37 = false;
                    }
                    z31 = z37;
                    z32 = z26;
                } else {
                    z31 = false;
                    z32 = false;
                }
                if ((j5 & FileUtils.ONE_PB) != 0) {
                    z33 = z31;
                    if (kVar != null) {
                        f0Var = kVar.f42250l;
                    } else {
                        f0Var = null;
                    }
                    if (f0Var != null) {
                        int iG = f0Var.g();
                        Integer numZ = ((in.swiggy.android.commons.utils.contextservice.b) f0Var.f42208c).u().z();
                        numZ.getClass();
                        iIntValue = numZ.intValue() + iG;
                    }
                    j10 = j5 & 1610678272;
                    if (j10 != 0 || !z12) {
                        iIntValue = 0;
                    }
                    if ((j5 & 1610612736) != 0) {
                        z34 = z32;
                        com.facebook.appevents.c.o0(this.w.f10142e, p0Var);
                        this.w.Z(cVar2);
                        if (this.x.m()) {
                            ((androidx.databinding.z) this.x.b).N(225, kVar);
                        }
                        if (this.y.m()) {
                            ((androidx.databinding.z) this.y.b).N(225, kVar);
                        }
                        if (this.z.m()) {
                            ((androidx.databinding.z) this.z.b).N(225, kVar);
                        }
                        if (this.A.m()) {
                            ((androidx.databinding.z) this.A.b).N(225, kVar);
                        }
                        com.facebook.appevents.c.z0(this.B.f10142e, z);
                        this.B.Z(hVar);
                        if (this.E.m()) {
                            ((androidx.databinding.z) this.E.b).N(225, yVar);
                        }
                        if (this.G.m()) {
                            ((androidx.databinding.z) this.G.b).N(225, kVar);
                        }
                        if (this.H.m()) {
                            ((androidx.databinding.z) this.H.b).N(225, kVar);
                        }
                        com.facebook.appevents.c.z0(this.I.f10142e, z2);
                        this.I.Z(hVar);
                        com.facebook.appevents.c.z0(this.J, z4);
                        if (this.M.m()) {
                            ((androidx.databinding.z) this.M.b).N(225, kVar);
                        }
                    } else {
                        z34 = z32;
                    }
                    if ((j5 & 1619067137) != 0 && !this.x.m()) {
                        com.facebook.appevents.c.z0((ViewStub) this.x.f6552a, z3);
                    }
                    if ((j5 & 1610645506) != 0 && !this.y.m()) {
                        com.facebook.appevents.c.z0((ViewStub) this.y.f6552a, z25);
                    }
                    if ((j5 & 1610694664) != 0) {
                        if (!this.z.m()) {
                            com.facebook.appevents.c.z0((ViewStub) this.z.f6552a, z27);
                        }
                        if (this.z.m()) {
                            ((androidx.databinding.z) this.z.b).N(96, Boolean.valueOf(z27));
                        }
                        if (!this.A.m()) {
                            com.facebook.appevents.c.z0((ViewStub) this.A.f6552a, z28);
                        }
                        if (this.A.m()) {
                            ((androidx.databinding.z) this.A.b).N(96, Boolean.valueOf(z28));
                        }
                    }
                    if ((j5 & 1610614784) != 0 && androidx.databinding.z.p >= 11) {
                        this.C.setTranslationY(i3);
                    }
                    if ((j5 & 1610612800) != 0) {
                        com.facebook.appevents.c.z0(this.C, z30);
                        com.facebook.appevents.c.F(this.C, str2, BucketKey$BucketKeyValue.MODERATE_LOW);
                    }
                    if (j10 != 0) {
                        kotlin.jvm.internal.m.j0(this.D, iIntValue);
                    }
                    if ((j5 & 1614807552) != 0) {
                        com.facebook.appevents.c.z0(this.D, z24);
                    }
                    if ((j5 & 1610620928) != 0 && !this.E.m()) {
                        kotlin.jvm.internal.m.d((ViewStub) this.E.f6552a, i2);
                    }
                    if ((j5 & 1644167168) != 0) {
                        frameLayout = this.O;
                        frameLayout.getClass();
                        if (f5 != null) {
                            layoutParams = frameLayout.getLayoutParams();
                            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                            } else {
                                marginLayoutParams = null;
                            }
                            if (marginLayoutParams != null && (i7 = marginLayoutParams.bottomMargin) != (iFloatValue = (int) f5.floatValue())) {
                                tag = frameLayout.getTag(in.swiggy.android.commonapp.h.animated_layout_margin_bottom_animator);
                                if (tag instanceof ValueAnimator) {
                                    valueAnimator = (ValueAnimator) tag;
                                } else {
                                    valueAnimator = null;
                                }
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                }
                                frameLayout.setTag(in.swiggy.android.commonapp.h.animated_layout_margin_bottom_animator, null);
                                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i7, iFloatValue);
                                valueAnimatorOfInt.setDuration(500L);
                                valueAnimatorOfInt.setInterpolator(new PathInterpolator(0.16f, 1.0f, 0.3f, 1.0f));
                                valueAnimatorOfInt.addUpdateListener(new in.swiggy.android.commonapp.bindingadapters.a(marginLayoutParams, frameLayout, 0));
                                frameLayout.setTag(in.swiggy.android.commonapp.h.animated_layout_margin_bottom_animator, valueAnimatorOfInt);
                                valueAnimatorOfInt.start();
                            }
                        }
                    }
                    if ((j5 & j4) != 0 && androidx.databinding.z.p >= 11) {
                        this.O.setTranslationY(f2);
                    }
                    if ((j5 & 1845493760) != 0) {
                        in.swiggy.android.commonsui.bindingadapters.g.w0(this.O, z23, f3, false);
                    }
                    if ((j5 & 1879048192) != 0 && androidx.databinding.z.p >= 11) {
                        this.F.setTranslationY(f4);
                    }
                    if ((j5 & 1611137024) != 0) {
                        this.F.setBackgroundColor(i5);
                    }
                    if (j9 != 0) {
                        if (this.G.m()) {
                            z35 = z34;
                        } else {
                            z35 = z34;
                            com.facebook.appevents.c.z0((ViewStub) this.G.f6552a, z35);
                        }
                        if (this.G.m()) {
                            ((androidx.databinding.z) this.G.b).N(96, Boolean.valueOf(z35));
                        }
                        if (this.H.m()) {
                            z36 = z33;
                        } else {
                            z36 = z33;
                            com.facebook.appevents.c.z0((ViewStub) this.H.f6552a, z36);
                        }
                        if (this.H.m()) {
                            ((androidx.databinding.z) this.H.b).N(96, Boolean.valueOf(z36));
                        }
                    }
                    if ((j5 & 1610613760) != 0) {
                        com.facebook.appevents.c.k0(this.L, i6);
                    }
                    if ((j5 & 1636176000) != 0 && androidx.databinding.z.p >= 16) {
                        this.L.setBackground(new ColorDrawable(i4));
                    }
                    if ((j5 & 1619001601) != 0) {
                        com.facebook.appevents.c.z0(this.L, z29);
                    }
                    if ((j5 & 1610612768) != 0 && !this.M.m()) {
                        com.facebook.appevents.c.z0((ViewStub) this.M.f6552a, z13);
                    }
                    this.I.h();
                    this.B.h();
                    this.w.h();
                    zVar = (androidx.databinding.z) this.x.b;
                    if (zVar != null) {
                        zVar.h();
                    }
                    zVar2 = (androidx.databinding.z) this.y.b;
                    if (zVar2 != null) {
                        zVar2.h();
                    }
                    zVar3 = (androidx.databinding.z) this.z.b;
                    if (zVar3 != null) {
                        zVar3.h();
                    }
                    zVar4 = (androidx.databinding.z) this.A.b;
                    if (zVar4 != null) {
                        zVar4.h();
                    }
                    zVar5 = (androidx.databinding.z) this.E.b;
                    if (zVar5 != null) {
                        zVar5.h();
                    }
                    zVar6 = (androidx.databinding.z) this.G.b;
                    if (zVar6 != null) {
                        zVar6.h();
                    }
                    zVar7 = (androidx.databinding.z) this.H.b;
                    if (zVar7 != null) {
                        zVar7.h();
                    }
                    zVar8 = (androidx.databinding.z) this.M.b;
                    if (zVar8 != null) {
                        zVar8.h();
                    }
                }
                z33 = z31;
                iIntValue = 0;
                j10 = j5 & 1610678272;
                if (j10 != 0) {
                    iIntValue = 0;
                } else {
                    iIntValue = 0;
                }
                if ((j5 & 1610612736) != 0) {
                    z34 = z32;
                    com.facebook.appevents.c.o0(this.w.f10142e, p0Var);
                    this.w.Z(cVar2);
                    if (this.x.m()) {
                        ((androidx.databinding.z) this.x.b).N(225, kVar);
                    }
                    if (this.y.m()) {
                        ((androidx.databinding.z) this.y.b).N(225, kVar);
                    }
                    if (this.z.m()) {
                        ((androidx.databinding.z) this.z.b).N(225, kVar);
                    }
                    if (this.A.m()) {
                        ((androidx.databinding.z) this.A.b).N(225, kVar);
                    }
                    com.facebook.appevents.c.z0(this.B.f10142e, z);
                    this.B.Z(hVar);
                    if (this.E.m()) {
                        ((androidx.databinding.z) this.E.b).N(225, yVar);
                    }
                    if (this.G.m()) {
                        ((androidx.databinding.z) this.G.b).N(225, kVar);
                    }
                    if (this.H.m()) {
                        ((androidx.databinding.z) this.H.b).N(225, kVar);
                    }
                    com.facebook.appevents.c.z0(this.I.f10142e, z2);
                    this.I.Z(hVar);
                    com.facebook.appevents.c.z0(this.J, z4);
                    if (this.M.m()) {
                        ((androidx.databinding.z) this.M.b).N(225, kVar);
                    }
                } else {
                    z34 = z32;
                }
                if ((j5 & 1619067137) != 0) {
                    com.facebook.appevents.c.z0((ViewStub) this.x.f6552a, z3);
                }
                if ((j5 & 1610645506) != 0) {
                    com.facebook.appevents.c.z0((ViewStub) this.y.f6552a, z25);
                }
                if ((j5 & 1610694664) != 0) {
                    if (!this.z.m()) {
                        com.facebook.appevents.c.z0((ViewStub) this.z.f6552a, z27);
                    }
                    if (this.z.m()) {
                        ((androidx.databinding.z) this.z.b).N(96, Boolean.valueOf(z27));
                    }
                    if (!this.A.m()) {
                        com.facebook.appevents.c.z0((ViewStub) this.A.f6552a, z28);
                    }
                    if (this.A.m()) {
                        ((androidx.databinding.z) this.A.b).N(96, Boolean.valueOf(z28));
                    }
                }
                if ((j5 & 1610614784) != 0) {
                    this.C.setTranslationY(i3);
                }
                if ((j5 & 1610612800) != 0) {
                    com.facebook.appevents.c.z0(this.C, z30);
                    com.facebook.appevents.c.F(this.C, str2, BucketKey$BucketKeyValue.MODERATE_LOW);
                }
                if (j10 != 0) {
                    kotlin.jvm.internal.m.j0(this.D, iIntValue);
                }
                if ((j5 & 1614807552) != 0) {
                    com.facebook.appevents.c.z0(this.D, z24);
                }
                if ((j5 & 1610620928) != 0) {
                    kotlin.jvm.internal.m.d((ViewStub) this.E.f6552a, i2);
                }
                if ((j5 & 1644167168) != 0) {
                    frameLayout = this.O;
                    frameLayout.getClass();
                    if (f5 != null) {
                        layoutParams = frameLayout.getLayoutParams();
                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        } else {
                            marginLayoutParams = null;
                        }
                        if (marginLayoutParams != null) {
                            tag = frameLayout.getTag(in.swiggy.android.commonapp.h.animated_layout_margin_bottom_animator);
                            if (tag instanceof ValueAnimator) {
                                valueAnimator = (ValueAnimator) tag;
                            } else {
                                valueAnimator = null;
                            }
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            frameLayout.setTag(in.swiggy.android.commonapp.h.animated_layout_margin_bottom_animator, null);
                            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(i7, iFloatValue);
                            valueAnimatorOfInt2.setDuration(500L);
                            valueAnimatorOfInt2.setInterpolator(new PathInterpolator(0.16f, 1.0f, 0.3f, 1.0f));
                            valueAnimatorOfInt2.addUpdateListener(new in.swiggy.android.commonapp.bindingadapters.a(marginLayoutParams, frameLayout, 0));
                            frameLayout.setTag(in.swiggy.android.commonapp.h.animated_layout_margin_bottom_animator, valueAnimatorOfInt2);
                            valueAnimatorOfInt2.start();
                        }
                    }
                }
                if ((j5 & j4) != 0) {
                    this.O.setTranslationY(f2);
                }
                if ((j5 & 1845493760) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.g.w0(this.O, z23, f3, false);
                }
                if ((j5 & 1879048192) != 0) {
                    this.F.setTranslationY(f4);
                }
                if ((j5 & 1611137024) != 0) {
                    this.F.setBackgroundColor(i5);
                }
                if (j9 != 0) {
                    if (this.G.m()) {
                        z35 = z34;
                        com.facebook.appevents.c.z0((ViewStub) this.G.f6552a, z35);
                    } else {
                        z35 = z34;
                    }
                    if (this.G.m()) {
                        ((androidx.databinding.z) this.G.b).N(96, Boolean.valueOf(z35));
                    }
                    if (this.H.m()) {
                        z36 = z33;
                        com.facebook.appevents.c.z0((ViewStub) this.H.f6552a, z36);
                    } else {
                        z36 = z33;
                    }
                    if (this.H.m()) {
                        ((androidx.databinding.z) this.H.b).N(96, Boolean.valueOf(z36));
                    }
                }
                if ((j5 & 1610613760) != 0) {
                    com.facebook.appevents.c.k0(this.L, i6);
                }
                if ((j5 & 1636176000) != 0) {
                    this.L.setBackground(new ColorDrawable(i4));
                }
                if ((j5 & 1619001601) != 0) {
                    com.facebook.appevents.c.z0(this.L, z29);
                }
                if ((j5 & 1610612768) != 0) {
                    com.facebook.appevents.c.z0((ViewStub) this.M.f6552a, z13);
                }
                this.I.h();
                this.B.h();
                this.w.h();
                zVar = (androidx.databinding.z) this.x.b;
                if (zVar != null) {
                    zVar.h();
                }
                zVar2 = (androidx.databinding.z) this.y.b;
                if (zVar2 != null) {
                    zVar2.h();
                }
                zVar3 = (androidx.databinding.z) this.z.b;
                if (zVar3 != null) {
                    zVar3.h();
                }
                zVar4 = (androidx.databinding.z) this.A.b;
                if (zVar4 != null) {
                    zVar4.h();
                }
                zVar5 = (androidx.databinding.z) this.E.b;
                if (zVar5 != null) {
                    zVar5.h();
                }
                zVar6 = (androidx.databinding.z) this.G.b;
                if (zVar6 != null) {
                    zVar6.h();
                }
                zVar7 = (androidx.databinding.z) this.H.b;
                if (zVar7 != null) {
                    zVar7.h();
                }
                zVar8 = (androidx.databinding.z) this.M.b;
                if (zVar8 != null) {
                    zVar8.h();
                }
            }
            z23 = z23;
            i2 = i2;
            yVar = yVarS4;
            z26 = false;
            if ((j5 & 1610694664) != 0) {
                if (z20) {
                    z38 = z26;
                } else {
                    z38 = false;
                }
                if (z20) {
                    z39 = z12;
                } else {
                    z39 = false;
                }
                z27 = z38;
                z28 = z39;
            } else {
                z27 = false;
                z28 = false;
            }
            j8 = j5 & 1610694912;
            if (j8 != 0) {
                if (z6) {
                    z11 = z17;
                }
                if (j8 != 0) {
                    if (z11) {
                        j5 |= 4415226380288L;
                    } else {
                        j5 |= 2207613190144L;
                    }
                }
            } else {
                z11 = false;
            }
            if ((j5 & 4294967296L) != 0) {
                z10 = false;
            } else if (z22) {
                z10 = z17;
            }
            if ((j5 & 1619001601) != 0) {
                if (!z14) {
                    z10 = false;
                }
                z29 = z10;
            } else {
                z29 = false;
            }
            if ((j5 & 4415226380288L) != 0) {
                if (kVar != null) {
                    o0VarT4 = kVar.t4();
                }
                if (o0VarT4 != null) {
                    observableBooleanH4 = o0VarT4.h4();
                }
                str2 = str;
                z30 = z5;
                observableBoolean4 = observableBooleanH4;
                R(16, observableBoolean4);
                if (observableBoolean4 != null) {
                    z12 = observableBoolean4.b;
                }
                if ((j5 & 1610678272) != 0) {
                    if (z12) {
                        j5 |= FileUtils.ONE_PB;
                    } else {
                        j5 |= 562949953421312L;
                    }
                }
                if ((j5 & 17179869184L) != 0) {
                    z26 = !z12;
                }
            } else {
                str2 = str;
                z30 = z5;
            }
            j9 = j5 & 1610694912;
            if (j9 != 0) {
                if (!z11) {
                    z26 = false;
                }
                if (z11) {
                    z37 = z12;
                } else {
                    z37 = false;
                }
                z31 = z37;
                z32 = z26;
            } else {
                z31 = false;
                z32 = false;
            }
            if ((j5 & FileUtils.ONE_PB) != 0) {
                z33 = z31;
                if (kVar != null) {
                    f0Var = kVar.f42250l;
                } else {
                    f0Var = null;
                }
                if (f0Var != null) {
                    int iG2 = f0Var.g();
                    Integer numZ2 = ((in.swiggy.android.commons.utils.contextservice.b) f0Var.f42208c).u().z();
                    numZ2.getClass();
                    iIntValue = numZ2.intValue() + iG2;
                }
                j10 = j5 & 1610678272;
                if (j10 != 0) {
                    iIntValue = 0;
                } else {
                    iIntValue = 0;
                }
                if ((j5 & 1610612736) != 0) {
                    z34 = z32;
                    com.facebook.appevents.c.o0(this.w.f10142e, p0Var);
                    this.w.Z(cVar2);
                    if (this.x.m()) {
                        ((androidx.databinding.z) this.x.b).N(225, kVar);
                    }
                    if (this.y.m()) {
                        ((androidx.databinding.z) this.y.b).N(225, kVar);
                    }
                    if (this.z.m()) {
                        ((androidx.databinding.z) this.z.b).N(225, kVar);
                    }
                    if (this.A.m()) {
                        ((androidx.databinding.z) this.A.b).N(225, kVar);
                    }
                    com.facebook.appevents.c.z0(this.B.f10142e, z);
                    this.B.Z(hVar);
                    if (this.E.m()) {
                        ((androidx.databinding.z) this.E.b).N(225, yVar);
                    }
                    if (this.G.m()) {
                        ((androidx.databinding.z) this.G.b).N(225, kVar);
                    }
                    if (this.H.m()) {
                        ((androidx.databinding.z) this.H.b).N(225, kVar);
                    }
                    com.facebook.appevents.c.z0(this.I.f10142e, z2);
                    this.I.Z(hVar);
                    com.facebook.appevents.c.z0(this.J, z4);
                    if (this.M.m()) {
                        ((androidx.databinding.z) this.M.b).N(225, kVar);
                    }
                } else {
                    z34 = z32;
                }
                if ((j5 & 1619067137) != 0) {
                    com.facebook.appevents.c.z0((ViewStub) this.x.f6552a, z3);
                }
                if ((j5 & 1610645506) != 0) {
                    com.facebook.appevents.c.z0((ViewStub) this.y.f6552a, z25);
                }
                if ((j5 & 1610694664) != 0) {
                    if (!this.z.m()) {
                        com.facebook.appevents.c.z0((ViewStub) this.z.f6552a, z27);
                    }
                    if (this.z.m()) {
                        ((androidx.databinding.z) this.z.b).N(96, Boolean.valueOf(z27));
                    }
                    if (!this.A.m()) {
                        com.facebook.appevents.c.z0((ViewStub) this.A.f6552a, z28);
                    }
                    if (this.A.m()) {
                        ((androidx.databinding.z) this.A.b).N(96, Boolean.valueOf(z28));
                    }
                }
                if ((j5 & 1610614784) != 0) {
                    this.C.setTranslationY(i3);
                }
                if ((j5 & 1610612800) != 0) {
                    com.facebook.appevents.c.z0(this.C, z30);
                    com.facebook.appevents.c.F(this.C, str2, BucketKey$BucketKeyValue.MODERATE_LOW);
                }
                if (j10 != 0) {
                    kotlin.jvm.internal.m.j0(this.D, iIntValue);
                }
                if ((j5 & 1614807552) != 0) {
                    com.facebook.appevents.c.z0(this.D, z24);
                }
                if ((j5 & 1610620928) != 0) {
                    kotlin.jvm.internal.m.d((ViewStub) this.E.f6552a, i2);
                }
                if ((j5 & 1644167168) != 0) {
                    frameLayout = this.O;
                    frameLayout.getClass();
                    if (f5 != null) {
                        layoutParams = frameLayout.getLayoutParams();
                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        } else {
                            marginLayoutParams = null;
                        }
                        if (marginLayoutParams != null) {
                            tag = frameLayout.getTag(in.swiggy.android.commonapp.h.animated_layout_margin_bottom_animator);
                            if (tag instanceof ValueAnimator) {
                                valueAnimator = (ValueAnimator) tag;
                            } else {
                                valueAnimator = null;
                            }
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            frameLayout.setTag(in.swiggy.android.commonapp.h.animated_layout_margin_bottom_animator, null);
                            ValueAnimator valueAnimatorOfInt3 = ValueAnimator.ofInt(i7, iFloatValue);
                            valueAnimatorOfInt3.setDuration(500L);
                            valueAnimatorOfInt3.setInterpolator(new PathInterpolator(0.16f, 1.0f, 0.3f, 1.0f));
                            valueAnimatorOfInt3.addUpdateListener(new in.swiggy.android.commonapp.bindingadapters.a(marginLayoutParams, frameLayout, 0));
                            frameLayout.setTag(in.swiggy.android.commonapp.h.animated_layout_margin_bottom_animator, valueAnimatorOfInt3);
                            valueAnimatorOfInt3.start();
                        }
                    }
                }
                if ((j5 & j4) != 0) {
                    this.O.setTranslationY(f2);
                }
                if ((j5 & 1845493760) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.g.w0(this.O, z23, f3, false);
                }
                if ((j5 & 1879048192) != 0) {
                    this.F.setTranslationY(f4);
                }
                if ((j5 & 1611137024) != 0) {
                    this.F.setBackgroundColor(i5);
                }
                if (j9 != 0) {
                    if (this.G.m()) {
                        z35 = z34;
                        com.facebook.appevents.c.z0((ViewStub) this.G.f6552a, z35);
                    } else {
                        z35 = z34;
                    }
                    if (this.G.m()) {
                        ((androidx.databinding.z) this.G.b).N(96, Boolean.valueOf(z35));
                    }
                    if (this.H.m()) {
                        z36 = z33;
                        com.facebook.appevents.c.z0((ViewStub) this.H.f6552a, z36);
                    } else {
                        z36 = z33;
                    }
                    if (this.H.m()) {
                        ((androidx.databinding.z) this.H.b).N(96, Boolean.valueOf(z36));
                    }
                }
                if ((j5 & 1610613760) != 0) {
                    com.facebook.appevents.c.k0(this.L, i6);
                }
                if ((j5 & 1636176000) != 0) {
                    this.L.setBackground(new ColorDrawable(i4));
                }
                if ((j5 & 1619001601) != 0) {
                    com.facebook.appevents.c.z0(this.L, z29);
                }
                if ((j5 & 1610612768) != 0) {
                    com.facebook.appevents.c.z0((ViewStub) this.M.f6552a, z13);
                }
                this.I.h();
                this.B.h();
                this.w.h();
                zVar = (androidx.databinding.z) this.x.b;
                if (zVar != null) {
                    zVar.h();
                }
                zVar2 = (androidx.databinding.z) this.y.b;
                if (zVar2 != null) {
                    zVar2.h();
                }
                zVar3 = (androidx.databinding.z) this.z.b;
                if (zVar3 != null) {
                    zVar3.h();
                }
                zVar4 = (androidx.databinding.z) this.A.b;
                if (zVar4 != null) {
                    zVar4.h();
                }
                zVar5 = (androidx.databinding.z) this.E.b;
                if (zVar5 != null) {
                    zVar5.h();
                }
                zVar6 = (androidx.databinding.z) this.G.b;
                if (zVar6 != null) {
                    zVar6.h();
                }
                zVar7 = (androidx.databinding.z) this.H.b;
                if (zVar7 != null) {
                    zVar7.h();
                }
                zVar8 = (androidx.databinding.z) this.M.b;
                if (zVar8 != null) {
                    zVar8.h();
                }
            }
            z33 = z31;
            iIntValue = 0;
            j10 = j5 & 1610678272;
            if (j10 != 0) {
                iIntValue = 0;
            } else {
                iIntValue = 0;
            }
            if ((j5 & 1610612736) != 0) {
                z34 = z32;
                com.facebook.appevents.c.o0(this.w.f10142e, p0Var);
                this.w.Z(cVar2);
                if (this.x.m()) {
                    ((androidx.databinding.z) this.x.b).N(225, kVar);
                }
                if (this.y.m()) {
                    ((androidx.databinding.z) this.y.b).N(225, kVar);
                }
                if (this.z.m()) {
                    ((androidx.databinding.z) this.z.b).N(225, kVar);
                }
                if (this.A.m()) {
                    ((androidx.databinding.z) this.A.b).N(225, kVar);
                }
                com.facebook.appevents.c.z0(this.B.f10142e, z);
                this.B.Z(hVar);
                if (this.E.m()) {
                    ((androidx.databinding.z) this.E.b).N(225, yVar);
                }
                if (this.G.m()) {
                    ((androidx.databinding.z) this.G.b).N(225, kVar);
                }
                if (this.H.m()) {
                    ((androidx.databinding.z) this.H.b).N(225, kVar);
                }
                com.facebook.appevents.c.z0(this.I.f10142e, z2);
                this.I.Z(hVar);
                com.facebook.appevents.c.z0(this.J, z4);
                if (this.M.m()) {
                    ((androidx.databinding.z) this.M.b).N(225, kVar);
                }
            } else {
                z34 = z32;
            }
            if ((j5 & 1619067137) != 0) {
                com.facebook.appevents.c.z0((ViewStub) this.x.f6552a, z3);
            }
            if ((j5 & 1610645506) != 0) {
                com.facebook.appevents.c.z0((ViewStub) this.y.f6552a, z25);
            }
            if ((j5 & 1610694664) != 0) {
                if (!this.z.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.z.f6552a, z27);
                }
                if (this.z.m()) {
                    ((androidx.databinding.z) this.z.b).N(96, Boolean.valueOf(z27));
                }
                if (!this.A.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.A.f6552a, z28);
                }
                if (this.A.m()) {
                    ((androidx.databinding.z) this.A.b).N(96, Boolean.valueOf(z28));
                }
            }
            if ((j5 & 1610614784) != 0) {
                this.C.setTranslationY(i3);
            }
            if ((j5 & 1610612800) != 0) {
                com.facebook.appevents.c.z0(this.C, z30);
                com.facebook.appevents.c.F(this.C, str2, BucketKey$BucketKeyValue.MODERATE_LOW);
            }
            if (j10 != 0) {
                kotlin.jvm.internal.m.j0(this.D, iIntValue);
            }
            if ((j5 & 1614807552) != 0) {
                com.facebook.appevents.c.z0(this.D, z24);
            }
            if ((j5 & 1610620928) != 0) {
                kotlin.jvm.internal.m.d((ViewStub) this.E.f6552a, i2);
            }
            if ((j5 & 1644167168) != 0) {
                frameLayout = this.O;
                frameLayout.getClass();
                if (f5 != null) {
                    layoutParams = frameLayout.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    } else {
                        marginLayoutParams = null;
                    }
                    if (marginLayoutParams != null) {
                        tag = frameLayout.getTag(in.swiggy.android.commonapp.h.animated_layout_margin_bottom_animator);
                        if (tag instanceof ValueAnimator) {
                            valueAnimator = (ValueAnimator) tag;
                        } else {
                            valueAnimator = null;
                        }
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        frameLayout.setTag(in.swiggy.android.commonapp.h.animated_layout_margin_bottom_animator, null);
                        ValueAnimator valueAnimatorOfInt4 = ValueAnimator.ofInt(i7, iFloatValue);
                        valueAnimatorOfInt4.setDuration(500L);
                        valueAnimatorOfInt4.setInterpolator(new PathInterpolator(0.16f, 1.0f, 0.3f, 1.0f));
                        valueAnimatorOfInt4.addUpdateListener(new in.swiggy.android.commonapp.bindingadapters.a(marginLayoutParams, frameLayout, 0));
                        frameLayout.setTag(in.swiggy.android.commonapp.h.animated_layout_margin_bottom_animator, valueAnimatorOfInt4);
                        valueAnimatorOfInt4.start();
                    }
                }
            }
            if ((j5 & j4) != 0) {
                this.O.setTranslationY(f2);
            }
            if ((j5 & 1845493760) != 0) {
                in.swiggy.android.commonsui.bindingadapters.g.w0(this.O, z23, f3, false);
            }
            if ((j5 & 1879048192) != 0) {
                this.F.setTranslationY(f4);
            }
            if ((j5 & 1611137024) != 0) {
                this.F.setBackgroundColor(i5);
            }
            if (j9 != 0) {
                if (this.G.m()) {
                    z35 = z34;
                    com.facebook.appevents.c.z0((ViewStub) this.G.f6552a, z35);
                } else {
                    z35 = z34;
                }
                if (this.G.m()) {
                    ((androidx.databinding.z) this.G.b).N(96, Boolean.valueOf(z35));
                }
                if (this.H.m()) {
                    z36 = z33;
                    com.facebook.appevents.c.z0((ViewStub) this.H.f6552a, z36);
                } else {
                    z36 = z33;
                }
                if (this.H.m()) {
                    ((androidx.databinding.z) this.H.b).N(96, Boolean.valueOf(z36));
                }
            }
            if ((j5 & 1610613760) != 0) {
                com.facebook.appevents.c.k0(this.L, i6);
            }
            if ((j5 & 1636176000) != 0) {
                this.L.setBackground(new ColorDrawable(i4));
            }
            if ((j5 & 1619001601) != 0) {
                com.facebook.appevents.c.z0(this.L, z29);
            }
            if ((j5 & 1610612768) != 0) {
                com.facebook.appevents.c.z0((ViewStub) this.M.f6552a, z13);
            }
            this.I.h();
            this.B.h();
            this.w.h();
            zVar = (androidx.databinding.z) this.x.b;
            if (zVar != null) {
                zVar.h();
            }
            zVar2 = (androidx.databinding.z) this.y.b;
            if (zVar2 != null) {
                zVar2.h();
            }
            zVar3 = (androidx.databinding.z) this.z.b;
            if (zVar3 != null) {
                zVar3.h();
            }
            zVar4 = (androidx.databinding.z) this.A.b;
            if (zVar4 != null) {
                zVar4.h();
            }
            zVar5 = (androidx.databinding.z) this.E.b;
            if (zVar5 != null) {
                zVar5.h();
            }
            zVar6 = (androidx.databinding.z) this.G.b;
            if (zVar6 != null) {
                zVar6.h();
            }
            zVar7 = (androidx.databinding.z) this.H.b;
            if (zVar7 != null) {
                zVar7.h();
            }
            zVar8 = (androidx.databinding.z) this.M.b;
            if (zVar8 != null) {
                zVar8.h();
            }
        }
        f2 = f2;
        f3 = f3;
        z17 = true;
        z18 = false;
        z19 = false;
        z20 = false;
        if ((j5 & 72057594037927936L) == 0) {
            z21 = false;
        } else {
            if (cVar != null) {
                observableBoolean8 = cVar.f41771l;
            } else {
                observableBoolean8 = null;
            }
            R(15, observableBoolean8);
            if (observableBoolean8 != null) {
                z21 = observableBoolean8.b;
            } else {
                z21 = false;
            }
        }
        j6 = j5 & 4294967296L;
        if (j6 != 0) {
            z22 = !z15;
            if (j6 != 0) {
                if (z15) {
                    j5 |= 4503599627370496L;
                } else {
                    j5 |= 2251799813685248L;
                }
            }
        } else {
            z22 = false;
        }
        if ((j5 & 1845493760) != 0) {
            if (!z16) {
                z18 = false;
            }
            z23 = z18;
        } else {
            z23 = false;
        }
        j7 = j5 & 1610694664;
        if (j7 != 0) {
            if (!z9) {
                z20 = false;
            }
            if (j7 != 0) {
                if (z20) {
                    j5 |= 282574488338432L;
                } else {
                    j5 |= 141287244169216L;
                }
            }
        } else {
            z20 = false;
        }
        if ((j5 & 1614807552) != 0) {
            if (!z8) {
                z19 = false;
            }
            z24 = z19;
        } else {
            z24 = false;
        }
        if ((j5 & 1610645506) != 0) {
            if (!z7) {
                z21 = false;
            }
            z25 = z21;
        } else {
            z25 = false;
        }
        if ((j5 & 2543170395045888L) != 0) {
            if ((j5 & 2251799813685248L) == 0) {
                if (kVar != null) {
                    yVarS4 = kVar.s4();
                }
                yVar2 = yVarS4;
                if (yVar2 != null) {
                    observableBoolean7 = yVar2.g1;
                } else {
                    observableBoolean7 = observableBoolean;
                }
                R(0, observableBoolean7);
                if (observableBoolean7 != null) {
                    z10 = observableBoolean7.b;
                }
                yVarS4 = yVar2;
            }
            if ((j5 & 291370581360640L) == 0) {
                if (kVar != null) {
                    o0VarT4 = kVar.t4();
                }
                if ((j5 & 8796093022208L) != 0) {
                    if (o0VarT4 != null) {
                        t1VarW4 = o0VarT4.w4();
                    }
                    t1Var = t1VarW4;
                    if (t1Var != null) {
                        observableBoolean6 = t1Var.B;
                    } else {
                        observableBoolean6 = observableBoolean3;
                    }
                    R(8, observableBoolean6);
                    if (observableBoolean6 != null) {
                        z11 = observableBoolean6.b;
                    }
                }
                if ((j5 & 282574488338432L) == 0) {
                    if (o0VarT4 != null) {
                        observableBooleanH4 = o0VarT4.h4();
                    }
                    observableBoolean5 = observableBooleanH4;
                    R(16, observableBoolean5);
                    if (observableBoolean5 != null) {
                        z12 = observableBoolean5.b;
                    }
                    if ((j5 & 1610678272) != 0) {
                        if (z12) {
                            j5 |= FileUtils.ONE_PB;
                        } else {
                            j5 |= 562949953421312L;
                        }
                    }
                    if ((j5 & FileUtils.ONE_TB) != 0) {
                        z26 = !z12;
                        observableBooleanH4 = observableBoolean5;
                        yVar = yVarS4;
                    } else {
                        observableBooleanH4 = observableBoolean5;
                    }
                }
            }
            if ((j5 & 1610694664) != 0) {
                if (z20) {
                    z38 = z26;
                } else {
                    z38 = false;
                }
                if (z20) {
                    z39 = z12;
                } else {
                    z39 = false;
                }
                z27 = z38;
                z28 = z39;
            } else {
                z27 = false;
                z28 = false;
            }
            j8 = j5 & 1610694912;
            if (j8 != 0) {
                if (z6) {
                    z11 = z17;
                }
                if (j8 != 0) {
                    if (z11) {
                        j5 |= 4415226380288L;
                    } else {
                        j5 |= 2207613190144L;
                    }
                }
            } else {
                z11 = false;
            }
            if ((j5 & 4294967296L) != 0) {
                z10 = false;
            } else if (z22) {
                z10 = z17;
            }
            if ((j5 & 1619001601) != 0) {
                if (!z14) {
                    z10 = false;
                }
                z29 = z10;
            } else {
                z29 = false;
            }
            if ((j5 & 4415226380288L) != 0) {
                if (kVar != null) {
                    o0VarT4 = kVar.t4();
                }
                if (o0VarT4 != null) {
                    observableBooleanH4 = o0VarT4.h4();
                }
                str2 = str;
                z30 = z5;
                observableBoolean4 = observableBooleanH4;
                R(16, observableBoolean4);
                if (observableBoolean4 != null) {
                    z12 = observableBoolean4.b;
                }
                if ((j5 & 1610678272) != 0) {
                    if (z12) {
                        j5 |= FileUtils.ONE_PB;
                    } else {
                        j5 |= 562949953421312L;
                    }
                }
                if ((j5 & 17179869184L) != 0) {
                    z26 = !z12;
                }
            } else {
                str2 = str;
                z30 = z5;
            }
            j9 = j5 & 1610694912;
            if (j9 != 0) {
                if (!z11) {
                    z26 = false;
                }
                if (z11) {
                    z37 = z12;
                } else {
                    z37 = false;
                }
                z31 = z37;
                z32 = z26;
            } else {
                z31 = false;
                z32 = false;
            }
            if ((j5 & FileUtils.ONE_PB) != 0) {
                z33 = z31;
                if (kVar != null) {
                    f0Var = kVar.f42250l;
                } else {
                    f0Var = null;
                }
                if (f0Var != null) {
                    int iG3 = f0Var.g();
                    Integer numZ3 = ((in.swiggy.android.commons.utils.contextservice.b) f0Var.f42208c).u().z();
                    numZ3.getClass();
                    iIntValue = numZ3.intValue() + iG3;
                }
                j10 = j5 & 1610678272;
                if (j10 != 0) {
                    iIntValue = 0;
                } else {
                    iIntValue = 0;
                }
                if ((j5 & 1610612736) != 0) {
                    z34 = z32;
                    com.facebook.appevents.c.o0(this.w.f10142e, p0Var);
                    this.w.Z(cVar2);
                    if (this.x.m()) {
                        ((androidx.databinding.z) this.x.b).N(225, kVar);
                    }
                    if (this.y.m()) {
                        ((androidx.databinding.z) this.y.b).N(225, kVar);
                    }
                    if (this.z.m()) {
                        ((androidx.databinding.z) this.z.b).N(225, kVar);
                    }
                    if (this.A.m()) {
                        ((androidx.databinding.z) this.A.b).N(225, kVar);
                    }
                    com.facebook.appevents.c.z0(this.B.f10142e, z);
                    this.B.Z(hVar);
                    if (this.E.m()) {
                        ((androidx.databinding.z) this.E.b).N(225, yVar);
                    }
                    if (this.G.m()) {
                        ((androidx.databinding.z) this.G.b).N(225, kVar);
                    }
                    if (this.H.m()) {
                        ((androidx.databinding.z) this.H.b).N(225, kVar);
                    }
                    com.facebook.appevents.c.z0(this.I.f10142e, z2);
                    this.I.Z(hVar);
                    com.facebook.appevents.c.z0(this.J, z4);
                    if (this.M.m()) {
                        ((androidx.databinding.z) this.M.b).N(225, kVar);
                    }
                } else {
                    z34 = z32;
                }
                if ((j5 & 1619067137) != 0) {
                    com.facebook.appevents.c.z0((ViewStub) this.x.f6552a, z3);
                }
                if ((j5 & 1610645506) != 0) {
                    com.facebook.appevents.c.z0((ViewStub) this.y.f6552a, z25);
                }
                if ((j5 & 1610694664) != 0) {
                    if (!this.z.m()) {
                        com.facebook.appevents.c.z0((ViewStub) this.z.f6552a, z27);
                    }
                    if (this.z.m()) {
                        ((androidx.databinding.z) this.z.b).N(96, Boolean.valueOf(z27));
                    }
                    if (!this.A.m()) {
                        com.facebook.appevents.c.z0((ViewStub) this.A.f6552a, z28);
                    }
                    if (this.A.m()) {
                        ((androidx.databinding.z) this.A.b).N(96, Boolean.valueOf(z28));
                    }
                }
                if ((j5 & 1610614784) != 0) {
                    this.C.setTranslationY(i3);
                }
                if ((j5 & 1610612800) != 0) {
                    com.facebook.appevents.c.z0(this.C, z30);
                    com.facebook.appevents.c.F(this.C, str2, BucketKey$BucketKeyValue.MODERATE_LOW);
                }
                if (j10 != 0) {
                    kotlin.jvm.internal.m.j0(this.D, iIntValue);
                }
                if ((j5 & 1614807552) != 0) {
                    com.facebook.appevents.c.z0(this.D, z24);
                }
                if ((j5 & 1610620928) != 0) {
                    kotlin.jvm.internal.m.d((ViewStub) this.E.f6552a, i2);
                }
                if ((j5 & 1644167168) != 0) {
                    frameLayout = this.O;
                    frameLayout.getClass();
                    if (f5 != null) {
                        layoutParams = frameLayout.getLayoutParams();
                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        } else {
                            marginLayoutParams = null;
                        }
                        if (marginLayoutParams != null) {
                            tag = frameLayout.getTag(in.swiggy.android.commonapp.h.animated_layout_margin_bottom_animator);
                            if (tag instanceof ValueAnimator) {
                                valueAnimator = (ValueAnimator) tag;
                            } else {
                                valueAnimator = null;
                            }
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            frameLayout.setTag(in.swiggy.android.commonapp.h.animated_layout_margin_bottom_animator, null);
                            ValueAnimator valueAnimatorOfInt5 = ValueAnimator.ofInt(i7, iFloatValue);
                            valueAnimatorOfInt5.setDuration(500L);
                            valueAnimatorOfInt5.setInterpolator(new PathInterpolator(0.16f, 1.0f, 0.3f, 1.0f));
                            valueAnimatorOfInt5.addUpdateListener(new in.swiggy.android.commonapp.bindingadapters.a(marginLayoutParams, frameLayout, 0));
                            frameLayout.setTag(in.swiggy.android.commonapp.h.animated_layout_margin_bottom_animator, valueAnimatorOfInt5);
                            valueAnimatorOfInt5.start();
                        }
                    }
                }
                if ((j5 & j4) != 0) {
                    this.O.setTranslationY(f2);
                }
                if ((j5 & 1845493760) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.g.w0(this.O, z23, f3, false);
                }
                if ((j5 & 1879048192) != 0) {
                    this.F.setTranslationY(f4);
                }
                if ((j5 & 1611137024) != 0) {
                    this.F.setBackgroundColor(i5);
                }
                if (j9 != 0) {
                    if (this.G.m()) {
                        z35 = z34;
                        com.facebook.appevents.c.z0((ViewStub) this.G.f6552a, z35);
                    } else {
                        z35 = z34;
                    }
                    if (this.G.m()) {
                        ((androidx.databinding.z) this.G.b).N(96, Boolean.valueOf(z35));
                    }
                    if (this.H.m()) {
                        z36 = z33;
                        com.facebook.appevents.c.z0((ViewStub) this.H.f6552a, z36);
                    } else {
                        z36 = z33;
                    }
                    if (this.H.m()) {
                        ((androidx.databinding.z) this.H.b).N(96, Boolean.valueOf(z36));
                    }
                }
                if ((j5 & 1610613760) != 0) {
                    com.facebook.appevents.c.k0(this.L, i6);
                }
                if ((j5 & 1636176000) != 0) {
                    this.L.setBackground(new ColorDrawable(i4));
                }
                if ((j5 & 1619001601) != 0) {
                    com.facebook.appevents.c.z0(this.L, z29);
                }
                if ((j5 & 1610612768) != 0) {
                    com.facebook.appevents.c.z0((ViewStub) this.M.f6552a, z13);
                }
                this.I.h();
                this.B.h();
                this.w.h();
                zVar = (androidx.databinding.z) this.x.b;
                if (zVar != null) {
                    zVar.h();
                }
                zVar2 = (androidx.databinding.z) this.y.b;
                if (zVar2 != null) {
                    zVar2.h();
                }
                zVar3 = (androidx.databinding.z) this.z.b;
                if (zVar3 != null) {
                    zVar3.h();
                }
                zVar4 = (androidx.databinding.z) this.A.b;
                if (zVar4 != null) {
                    zVar4.h();
                }
                zVar5 = (androidx.databinding.z) this.E.b;
                if (zVar5 != null) {
                    zVar5.h();
                }
                zVar6 = (androidx.databinding.z) this.G.b;
                if (zVar6 != null) {
                    zVar6.h();
                }
                zVar7 = (androidx.databinding.z) this.H.b;
                if (zVar7 != null) {
                    zVar7.h();
                }
                zVar8 = (androidx.databinding.z) this.M.b;
                if (zVar8 != null) {
                    zVar8.h();
                }
            }
            z33 = z31;
            iIntValue = 0;
            j10 = j5 & 1610678272;
            if (j10 != 0) {
                iIntValue = 0;
            } else {
                iIntValue = 0;
            }
            if ((j5 & 1610612736) != 0) {
                z34 = z32;
                com.facebook.appevents.c.o0(this.w.f10142e, p0Var);
                this.w.Z(cVar2);
                if (this.x.m()) {
                    ((androidx.databinding.z) this.x.b).N(225, kVar);
                }
                if (this.y.m()) {
                    ((androidx.databinding.z) this.y.b).N(225, kVar);
                }
                if (this.z.m()) {
                    ((androidx.databinding.z) this.z.b).N(225, kVar);
                }
                if (this.A.m()) {
                    ((androidx.databinding.z) this.A.b).N(225, kVar);
                }
                com.facebook.appevents.c.z0(this.B.f10142e, z);
                this.B.Z(hVar);
                if (this.E.m()) {
                    ((androidx.databinding.z) this.E.b).N(225, yVar);
                }
                if (this.G.m()) {
                    ((androidx.databinding.z) this.G.b).N(225, kVar);
                }
                if (this.H.m()) {
                    ((androidx.databinding.z) this.H.b).N(225, kVar);
                }
                com.facebook.appevents.c.z0(this.I.f10142e, z2);
                this.I.Z(hVar);
                com.facebook.appevents.c.z0(this.J, z4);
                if (this.M.m()) {
                    ((androidx.databinding.z) this.M.b).N(225, kVar);
                }
            } else {
                z34 = z32;
            }
            if ((j5 & 1619067137) != 0) {
                com.facebook.appevents.c.z0((ViewStub) this.x.f6552a, z3);
            }
            if ((j5 & 1610645506) != 0) {
                com.facebook.appevents.c.z0((ViewStub) this.y.f6552a, z25);
            }
            if ((j5 & 1610694664) != 0) {
                if (!this.z.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.z.f6552a, z27);
                }
                if (this.z.m()) {
                    ((androidx.databinding.z) this.z.b).N(96, Boolean.valueOf(z27));
                }
                if (!this.A.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.A.f6552a, z28);
                }
                if (this.A.m()) {
                    ((androidx.databinding.z) this.A.b).N(96, Boolean.valueOf(z28));
                }
            }
            if ((j5 & 1610614784) != 0) {
                this.C.setTranslationY(i3);
            }
            if ((j5 & 1610612800) != 0) {
                com.facebook.appevents.c.z0(this.C, z30);
                com.facebook.appevents.c.F(this.C, str2, BucketKey$BucketKeyValue.MODERATE_LOW);
            }
            if (j10 != 0) {
                kotlin.jvm.internal.m.j0(this.D, iIntValue);
            }
            if ((j5 & 1614807552) != 0) {
                com.facebook.appevents.c.z0(this.D, z24);
            }
            if ((j5 & 1610620928) != 0) {
                kotlin.jvm.internal.m.d((ViewStub) this.E.f6552a, i2);
            }
            if ((j5 & 1644167168) != 0) {
                frameLayout = this.O;
                frameLayout.getClass();
                if (f5 != null) {
                    layoutParams = frameLayout.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    } else {
                        marginLayoutParams = null;
                    }
                    if (marginLayoutParams != null) {
                        tag = frameLayout.getTag(in.swiggy.android.commonapp.h.animated_layout_margin_bottom_animator);
                        if (tag instanceof ValueAnimator) {
                            valueAnimator = (ValueAnimator) tag;
                        } else {
                            valueAnimator = null;
                        }
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        frameLayout.setTag(in.swiggy.android.commonapp.h.animated_layout_margin_bottom_animator, null);
                        ValueAnimator valueAnimatorOfInt6 = ValueAnimator.ofInt(i7, iFloatValue);
                        valueAnimatorOfInt6.setDuration(500L);
                        valueAnimatorOfInt6.setInterpolator(new PathInterpolator(0.16f, 1.0f, 0.3f, 1.0f));
                        valueAnimatorOfInt6.addUpdateListener(new in.swiggy.android.commonapp.bindingadapters.a(marginLayoutParams, frameLayout, 0));
                        frameLayout.setTag(in.swiggy.android.commonapp.h.animated_layout_margin_bottom_animator, valueAnimatorOfInt6);
                        valueAnimatorOfInt6.start();
                    }
                }
            }
            if ((j5 & j4) != 0) {
                this.O.setTranslationY(f2);
            }
            if ((j5 & 1845493760) != 0) {
                in.swiggy.android.commonsui.bindingadapters.g.w0(this.O, z23, f3, false);
            }
            if ((j5 & 1879048192) != 0) {
                this.F.setTranslationY(f4);
            }
            if ((j5 & 1611137024) != 0) {
                this.F.setBackgroundColor(i5);
            }
            if (j9 != 0) {
                if (this.G.m()) {
                    z35 = z34;
                    com.facebook.appevents.c.z0((ViewStub) this.G.f6552a, z35);
                } else {
                    z35 = z34;
                }
                if (this.G.m()) {
                    ((androidx.databinding.z) this.G.b).N(96, Boolean.valueOf(z35));
                }
                if (this.H.m()) {
                    z36 = z33;
                    com.facebook.appevents.c.z0((ViewStub) this.H.f6552a, z36);
                } else {
                    z36 = z33;
                }
                if (this.H.m()) {
                    ((androidx.databinding.z) this.H.b).N(96, Boolean.valueOf(z36));
                }
            }
            if ((j5 & 1610613760) != 0) {
                com.facebook.appevents.c.k0(this.L, i6);
            }
            if ((j5 & 1636176000) != 0) {
                this.L.setBackground(new ColorDrawable(i4));
            }
            if ((j5 & 1619001601) != 0) {
                com.facebook.appevents.c.z0(this.L, z29);
            }
            if ((j5 & 1610612768) != 0) {
                com.facebook.appevents.c.z0((ViewStub) this.M.f6552a, z13);
            }
            this.I.h();
            this.B.h();
            this.w.h();
            zVar = (androidx.databinding.z) this.x.b;
            if (zVar != null) {
                zVar.h();
            }
            zVar2 = (androidx.databinding.z) this.y.b;
            if (zVar2 != null) {
                zVar2.h();
            }
            zVar3 = (androidx.databinding.z) this.z.b;
            if (zVar3 != null) {
                zVar3.h();
            }
            zVar4 = (androidx.databinding.z) this.A.b;
            if (zVar4 != null) {
                zVar4.h();
            }
            zVar5 = (androidx.databinding.z) this.E.b;
            if (zVar5 != null) {
                zVar5.h();
            }
            zVar6 = (androidx.databinding.z) this.G.b;
            if (zVar6 != null) {
                zVar6.h();
            }
            zVar7 = (androidx.databinding.z) this.H.b;
            if (zVar7 != null) {
                zVar7.h();
            }
            zVar8 = (androidx.databinding.z) this.M.b;
            if (zVar8 != null) {
                zVar8.h();
            }
        }
        z23 = z23;
        i2 = i2;
        yVar = yVarS4;
        z26 = false;
        if ((j5 & 1610694664) != 0) {
            if (z20) {
                z38 = z26;
            } else {
                z38 = false;
            }
            if (z20) {
                z39 = z12;
            } else {
                z39 = false;
            }
            z27 = z38;
            z28 = z39;
        } else {
            z27 = false;
            z28 = false;
        }
        j8 = j5 & 1610694912;
        if (j8 != 0) {
            if (z6) {
                z11 = z17;
            }
            if (j8 != 0) {
                if (z11) {
                    j5 |= 4415226380288L;
                } else {
                    j5 |= 2207613190144L;
                }
            }
        } else {
            z11 = false;
        }
        if ((j5 & 4294967296L) != 0) {
            z10 = false;
        } else if (z22) {
            z10 = z17;
        }
        if ((j5 & 1619001601) != 0) {
            if (!z14) {
                z10 = false;
            }
            z29 = z10;
        } else {
            z29 = false;
        }
        if ((j5 & 4415226380288L) != 0) {
            if (kVar != null) {
                o0VarT4 = kVar.t4();
            }
            if (o0VarT4 != null) {
                observableBooleanH4 = o0VarT4.h4();
            }
            str2 = str;
            z30 = z5;
            observableBoolean4 = observableBooleanH4;
            R(16, observableBoolean4);
            if (observableBoolean4 != null) {
                z12 = observableBoolean4.b;
            }
            if ((j5 & 1610678272) != 0) {
                if (z12) {
                    j5 |= FileUtils.ONE_PB;
                } else {
                    j5 |= 562949953421312L;
                }
            }
            if ((j5 & 17179869184L) != 0) {
                z26 = !z12;
            }
        } else {
            str2 = str;
            z30 = z5;
        }
        j9 = j5 & 1610694912;
        if (j9 != 0) {
            if (!z11) {
                z26 = false;
            }
            if (z11) {
                z37 = z12;
            } else {
                z37 = false;
            }
            z31 = z37;
            z32 = z26;
        } else {
            z31 = false;
            z32 = false;
        }
        if ((j5 & FileUtils.ONE_PB) != 0) {
            z33 = z31;
            if (kVar != null) {
                f0Var = kVar.f42250l;
            } else {
                f0Var = null;
            }
            if (f0Var != null) {
                int iG4 = f0Var.g();
                Integer numZ4 = ((in.swiggy.android.commons.utils.contextservice.b) f0Var.f42208c).u().z();
                numZ4.getClass();
                iIntValue = numZ4.intValue() + iG4;
            }
            j10 = j5 & 1610678272;
            if (j10 != 0) {
                iIntValue = 0;
            } else {
                iIntValue = 0;
            }
            if ((j5 & 1610612736) != 0) {
                z34 = z32;
                com.facebook.appevents.c.o0(this.w.f10142e, p0Var);
                this.w.Z(cVar2);
                if (this.x.m()) {
                    ((androidx.databinding.z) this.x.b).N(225, kVar);
                }
                if (this.y.m()) {
                    ((androidx.databinding.z) this.y.b).N(225, kVar);
                }
                if (this.z.m()) {
                    ((androidx.databinding.z) this.z.b).N(225, kVar);
                }
                if (this.A.m()) {
                    ((androidx.databinding.z) this.A.b).N(225, kVar);
                }
                com.facebook.appevents.c.z0(this.B.f10142e, z);
                this.B.Z(hVar);
                if (this.E.m()) {
                    ((androidx.databinding.z) this.E.b).N(225, yVar);
                }
                if (this.G.m()) {
                    ((androidx.databinding.z) this.G.b).N(225, kVar);
                }
                if (this.H.m()) {
                    ((androidx.databinding.z) this.H.b).N(225, kVar);
                }
                com.facebook.appevents.c.z0(this.I.f10142e, z2);
                this.I.Z(hVar);
                com.facebook.appevents.c.z0(this.J, z4);
                if (this.M.m()) {
                    ((androidx.databinding.z) this.M.b).N(225, kVar);
                }
            } else {
                z34 = z32;
            }
            if ((j5 & 1619067137) != 0) {
                com.facebook.appevents.c.z0((ViewStub) this.x.f6552a, z3);
            }
            if ((j5 & 1610645506) != 0) {
                com.facebook.appevents.c.z0((ViewStub) this.y.f6552a, z25);
            }
            if ((j5 & 1610694664) != 0) {
                if (!this.z.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.z.f6552a, z27);
                }
                if (this.z.m()) {
                    ((androidx.databinding.z) this.z.b).N(96, Boolean.valueOf(z27));
                }
                if (!this.A.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.A.f6552a, z28);
                }
                if (this.A.m()) {
                    ((androidx.databinding.z) this.A.b).N(96, Boolean.valueOf(z28));
                }
            }
            if ((j5 & 1610614784) != 0) {
                this.C.setTranslationY(i3);
            }
            if ((j5 & 1610612800) != 0) {
                com.facebook.appevents.c.z0(this.C, z30);
                com.facebook.appevents.c.F(this.C, str2, BucketKey$BucketKeyValue.MODERATE_LOW);
            }
            if (j10 != 0) {
                kotlin.jvm.internal.m.j0(this.D, iIntValue);
            }
            if ((j5 & 1614807552) != 0) {
                com.facebook.appevents.c.z0(this.D, z24);
            }
            if ((j5 & 1610620928) != 0) {
                kotlin.jvm.internal.m.d((ViewStub) this.E.f6552a, i2);
            }
            if ((j5 & 1644167168) != 0) {
                frameLayout = this.O;
                frameLayout.getClass();
                if (f5 != null) {
                    layoutParams = frameLayout.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    } else {
                        marginLayoutParams = null;
                    }
                    if (marginLayoutParams != null) {
                        tag = frameLayout.getTag(in.swiggy.android.commonapp.h.animated_layout_margin_bottom_animator);
                        if (tag instanceof ValueAnimator) {
                            valueAnimator = (ValueAnimator) tag;
                        } else {
                            valueAnimator = null;
                        }
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        frameLayout.setTag(in.swiggy.android.commonapp.h.animated_layout_margin_bottom_animator, null);
                        ValueAnimator valueAnimatorOfInt7 = ValueAnimator.ofInt(i7, iFloatValue);
                        valueAnimatorOfInt7.setDuration(500L);
                        valueAnimatorOfInt7.setInterpolator(new PathInterpolator(0.16f, 1.0f, 0.3f, 1.0f));
                        valueAnimatorOfInt7.addUpdateListener(new in.swiggy.android.commonapp.bindingadapters.a(marginLayoutParams, frameLayout, 0));
                        frameLayout.setTag(in.swiggy.android.commonapp.h.animated_layout_margin_bottom_animator, valueAnimatorOfInt7);
                        valueAnimatorOfInt7.start();
                    }
                }
            }
            if ((j5 & j4) != 0) {
                this.O.setTranslationY(f2);
            }
            if ((j5 & 1845493760) != 0) {
                in.swiggy.android.commonsui.bindingadapters.g.w0(this.O, z23, f3, false);
            }
            if ((j5 & 1879048192) != 0) {
                this.F.setTranslationY(f4);
            }
            if ((j5 & 1611137024) != 0) {
                this.F.setBackgroundColor(i5);
            }
            if (j9 != 0) {
                if (this.G.m()) {
                    z35 = z34;
                    com.facebook.appevents.c.z0((ViewStub) this.G.f6552a, z35);
                } else {
                    z35 = z34;
                }
                if (this.G.m()) {
                    ((androidx.databinding.z) this.G.b).N(96, Boolean.valueOf(z35));
                }
                if (this.H.m()) {
                    z36 = z33;
                    com.facebook.appevents.c.z0((ViewStub) this.H.f6552a, z36);
                } else {
                    z36 = z33;
                }
                if (this.H.m()) {
                    ((androidx.databinding.z) this.H.b).N(96, Boolean.valueOf(z36));
                }
            }
            if ((j5 & 1610613760) != 0) {
                com.facebook.appevents.c.k0(this.L, i6);
            }
            if ((j5 & 1636176000) != 0) {
                this.L.setBackground(new ColorDrawable(i4));
            }
            if ((j5 & 1619001601) != 0) {
                com.facebook.appevents.c.z0(this.L, z29);
            }
            if ((j5 & 1610612768) != 0) {
                com.facebook.appevents.c.z0((ViewStub) this.M.f6552a, z13);
            }
            this.I.h();
            this.B.h();
            this.w.h();
            zVar = (androidx.databinding.z) this.x.b;
            if (zVar != null) {
                zVar.h();
            }
            zVar2 = (androidx.databinding.z) this.y.b;
            if (zVar2 != null) {
                zVar2.h();
            }
            zVar3 = (androidx.databinding.z) this.z.b;
            if (zVar3 != null) {
                zVar3.h();
            }
            zVar4 = (androidx.databinding.z) this.A.b;
            if (zVar4 != null) {
                zVar4.h();
            }
            zVar5 = (androidx.databinding.z) this.E.b;
            if (zVar5 != null) {
                zVar5.h();
            }
            zVar6 = (androidx.databinding.z) this.G.b;
            if (zVar6 != null) {
                zVar6.h();
            }
            zVar7 = (androidx.databinding.z) this.H.b;
            if (zVar7 != null) {
                zVar7.h();
            }
            zVar8 = (androidx.databinding.z) this.M.b;
            if (zVar8 != null) {
                zVar8.h();
            }
        }
        z33 = z31;
        iIntValue = 0;
        j10 = j5 & 1610678272;
        if (j10 != 0) {
            iIntValue = 0;
        } else {
            iIntValue = 0;
        }
        if ((j5 & 1610612736) != 0) {
            z34 = z32;
            com.facebook.appevents.c.o0(this.w.f10142e, p0Var);
            this.w.Z(cVar2);
            if (this.x.m()) {
                ((androidx.databinding.z) this.x.b).N(225, kVar);
            }
            if (this.y.m()) {
                ((androidx.databinding.z) this.y.b).N(225, kVar);
            }
            if (this.z.m()) {
                ((androidx.databinding.z) this.z.b).N(225, kVar);
            }
            if (this.A.m()) {
                ((androidx.databinding.z) this.A.b).N(225, kVar);
            }
            com.facebook.appevents.c.z0(this.B.f10142e, z);
            this.B.Z(hVar);
            if (this.E.m()) {
                ((androidx.databinding.z) this.E.b).N(225, yVar);
            }
            if (this.G.m()) {
                ((androidx.databinding.z) this.G.b).N(225, kVar);
            }
            if (this.H.m()) {
                ((androidx.databinding.z) this.H.b).N(225, kVar);
            }
            com.facebook.appevents.c.z0(this.I.f10142e, z2);
            this.I.Z(hVar);
            com.facebook.appevents.c.z0(this.J, z4);
            if (this.M.m()) {
                ((androidx.databinding.z) this.M.b).N(225, kVar);
            }
        } else {
            z34 = z32;
        }
        if ((j5 & 1619067137) != 0) {
            com.facebook.appevents.c.z0((ViewStub) this.x.f6552a, z3);
        }
        if ((j5 & 1610645506) != 0) {
            com.facebook.appevents.c.z0((ViewStub) this.y.f6552a, z25);
        }
        if ((j5 & 1610694664) != 0) {
            if (!this.z.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.z.f6552a, z27);
            }
            if (this.z.m()) {
                ((androidx.databinding.z) this.z.b).N(96, Boolean.valueOf(z27));
            }
            if (!this.A.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.A.f6552a, z28);
            }
            if (this.A.m()) {
                ((androidx.databinding.z) this.A.b).N(96, Boolean.valueOf(z28));
            }
        }
        if ((j5 & 1610614784) != 0) {
            this.C.setTranslationY(i3);
        }
        if ((j5 & 1610612800) != 0) {
            com.facebook.appevents.c.z0(this.C, z30);
            com.facebook.appevents.c.F(this.C, str2, BucketKey$BucketKeyValue.MODERATE_LOW);
        }
        if (j10 != 0) {
            kotlin.jvm.internal.m.j0(this.D, iIntValue);
        }
        if ((j5 & 1614807552) != 0) {
            com.facebook.appevents.c.z0(this.D, z24);
        }
        if ((j5 & 1610620928) != 0) {
            kotlin.jvm.internal.m.d((ViewStub) this.E.f6552a, i2);
        }
        if ((j5 & 1644167168) != 0) {
            frameLayout = this.O;
            frameLayout.getClass();
            if (f5 != null) {
                layoutParams = frameLayout.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                } else {
                    marginLayoutParams = null;
                }
                if (marginLayoutParams != null) {
                    tag = frameLayout.getTag(in.swiggy.android.commonapp.h.animated_layout_margin_bottom_animator);
                    if (tag instanceof ValueAnimator) {
                        valueAnimator = (ValueAnimator) tag;
                    } else {
                        valueAnimator = null;
                    }
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    frameLayout.setTag(in.swiggy.android.commonapp.h.animated_layout_margin_bottom_animator, null);
                    ValueAnimator valueAnimatorOfInt8 = ValueAnimator.ofInt(i7, iFloatValue);
                    valueAnimatorOfInt8.setDuration(500L);
                    valueAnimatorOfInt8.setInterpolator(new PathInterpolator(0.16f, 1.0f, 0.3f, 1.0f));
                    valueAnimatorOfInt8.addUpdateListener(new in.swiggy.android.commonapp.bindingadapters.a(marginLayoutParams, frameLayout, 0));
                    frameLayout.setTag(in.swiggy.android.commonapp.h.animated_layout_margin_bottom_animator, valueAnimatorOfInt8);
                    valueAnimatorOfInt8.start();
                }
            }
        }
        if ((j5 & j4) != 0) {
            this.O.setTranslationY(f2);
        }
        if ((j5 & 1845493760) != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.w0(this.O, z23, f3, false);
        }
        if ((j5 & 1879048192) != 0) {
            this.F.setTranslationY(f4);
        }
        if ((j5 & 1611137024) != 0) {
            this.F.setBackgroundColor(i5);
        }
        if (j9 != 0) {
            if (this.G.m()) {
                z35 = z34;
                com.facebook.appevents.c.z0((ViewStub) this.G.f6552a, z35);
            } else {
                z35 = z34;
            }
            if (this.G.m()) {
                ((androidx.databinding.z) this.G.b).N(96, Boolean.valueOf(z35));
            }
            if (this.H.m()) {
                z36 = z33;
                com.facebook.appevents.c.z0((ViewStub) this.H.f6552a, z36);
            } else {
                z36 = z33;
            }
            if (this.H.m()) {
                ((androidx.databinding.z) this.H.b).N(96, Boolean.valueOf(z36));
            }
        }
        if ((j5 & 1610613760) != 0) {
            com.facebook.appevents.c.k0(this.L, i6);
        }
        if ((j5 & 1636176000) != 0) {
            this.L.setBackground(new ColorDrawable(i4));
        }
        if ((j5 & 1619001601) != 0) {
            com.facebook.appevents.c.z0(this.L, z29);
        }
        if ((j5 & 1610612768) != 0) {
            com.facebook.appevents.c.z0((ViewStub) this.M.f6552a, z13);
        }
        this.I.h();
        this.B.h();
        this.w.h();
        zVar = (androidx.databinding.z) this.x.b;
        if (zVar != null) {
            zVar.h();
        }
        zVar2 = (androidx.databinding.z) this.y.b;
        if (zVar2 != null) {
            zVar2.h();
        }
        zVar3 = (androidx.databinding.z) this.z.b;
        if (zVar3 != null) {
            zVar3.h();
        }
        zVar4 = (androidx.databinding.z) this.A.b;
        if (zVar4 != null) {
            zVar4.h();
        }
        zVar5 = (androidx.databinding.z) this.E.b;
        if (zVar5 != null) {
            zVar5.h();
        }
        zVar6 = (androidx.databinding.z) this.G.b;
        if (zVar6 != null) {
            zVar6.h();
        }
        zVar7 = (androidx.databinding.z) this.H.b;
        if (zVar7 != null) {
            zVar7.h();
        }
        zVar8 = (androidx.databinding.z) this.M.b;
        if (zVar8 != null) {
            zVar8.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.Q != 0) {
                    return true;
                }
                return this.I.p() || this.B.p() || this.w.p();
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
        this.I.t();
        this.B.t();
        this.w.t();
        C();
    }
}
