package in.swiggy.android.food.databinding;

import android.graphics.drawable.ColorDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commonsui.view.IconTextView;
import in.swiggy.android.commonsui.view.TouchConsumerConstraintLayout;
import in.swiggy.android.dish.databinding.w0;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.food.pageviewmodels.y;
import in.swiggy.android.supertooltips.ToolTipRelativeLayout;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends z {
    public static final androidx.work.impl.model.z U;
    public static final SparseIntArray V;
    public final FrameLayout A;
    public final IconTextView B;
    public final ImageView C;
    public final DlsTextView D;
    public final DlsTextView E;
    public final ConstraintLayout F;
    public final androidx.compose.runtime.internal.b G;
    public final androidx.compose.runtime.internal.b H;
    public final TouchConsumerConstraintLayout I;
    public final ToolTipRelativeLayout J;
    public final androidx.compose.runtime.internal.b K;
    public final androidx.compose.runtime.internal.b L;
    public final androidx.compose.runtime.internal.b M;
    public final androidx.compose.runtime.internal.b N;
    public final View O;
    public final View P;
    public y Q;
    public final FrameLayout R;
    public w0 S;
    public long T;
    public final in.swiggy.android.foodcommons.databinding.a w;
    public final FrameLayout x;
    public final androidx.compose.runtime.internal.b y;
    public final androidx.compose.runtime.internal.b z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(22);
        U = zVar;
        zVar.Q(12, new String[]{"back_to_top"}, new int[]{15}, new int[]{in.swiggy.android.foodcommons.f.back_to_top});
        SparseIntArray sparseIntArray = new SparseIntArray();
        V = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.food.d.shimmer_layout, 1);
        sparseIntArray.put(in.swiggy.android.food.d.shimmer_layout_v2, 2);
        sparseIntArray.put(in.swiggy.android.food.d.food_text_loader_viewstub, 3);
        sparseIntArray.put(in.swiggy.android.food.d.food_disc_toolbar_container_viewstub_v2, 4);
        sparseIntArray.put(in.swiggy.android.food.d.food_disc_toolbar_container_viewstub_v3, 5);
        sparseIntArray.put(in.swiggy.android.food.d.match_hour_floaty_view_stub, 13);
        sparseIntArray.put(in.swiggy.android.food.d.view1, 16);
        sparseIntArray.put(in.swiggy.android.food.d.food_image_view_holder, 17);
        sparseIntArray.put(in.swiggy.android.food.d.food_page_tooltipframelayout, 18);
        sparseIntArray.put(in.swiggy.android.food.d.contextual_trigger_stub, 19);
        sparseIntArray.put(in.swiggy.android.food.d.edlp_ftue_parent, 20);
        sparseIntArray.put(in.swiggy.android.food.d.edlp_ftue_overlay_stub, 21);
    }

    public k(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 22, U, V);
        in.swiggy.android.foodcommons.databinding.a aVar = (in.swiggy.android.foodcommons.databinding.a) objArrX[15];
        FrameLayout frameLayout = (FrameLayout) objArrX[11];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[19]);
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[21]);
        FrameLayout frameLayout2 = (FrameLayout) objArrX[20];
        IconTextView iconTextView = (IconTextView) objArrX[10];
        ImageView imageView = (ImageView) objArrX[7];
        DlsTextView dlsTextView = (DlsTextView) objArrX[9];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[8];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[6];
        androidx.compose.runtime.internal.b bVar3 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[4]);
        androidx.compose.runtime.internal.b bVar4 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[5]);
        TouchConsumerConstraintLayout touchConsumerConstraintLayout = (TouchConsumerConstraintLayout) objArrX[0];
        ToolTipRelativeLayout toolTipRelativeLayout = (ToolTipRelativeLayout) objArrX[18];
        androidx.compose.runtime.internal.b bVar5 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[3]);
        androidx.compose.runtime.internal.b bVar6 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[13]);
        androidx.compose.runtime.internal.b bVar7 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[1]);
        androidx.compose.runtime.internal.b bVar8 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[2]);
        View view2 = (View) objArrX[14];
        View view3 = (View) objArrX[16];
        super(20, view, gVar);
        this.w = aVar;
        this.x = frameLayout;
        this.y = bVar;
        this.z = bVar2;
        this.A = frameLayout2;
        this.B = iconTextView;
        this.C = imageView;
        this.D = dlsTextView;
        this.E = dlsTextView2;
        this.F = constraintLayout;
        this.G = bVar3;
        this.H = bVar4;
        this.I = touchConsumerConstraintLayout;
        this.J = toolTipRelativeLayout;
        this.K = bVar5;
        this.L = bVar6;
        this.M = bVar7;
        this.N = bVar8;
        this.O = view2;
        this.P = view3;
        this.T = -1L;
        if (aVar != null) {
            aVar.f10148k = this;
        }
        frameLayout.setTag(null);
        bVar.f6555e = this;
        bVar2.f6555e = this;
        iconTextView.setTag(null);
        imageView.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        constraintLayout.setTag(null);
        bVar3.f6555e = this;
        bVar4.f6555e = this;
        touchConsumerConstraintLayout.setTag(null);
        bVar5.f6555e = this;
        bVar6.f6555e = this;
        FrameLayout frameLayout3 = (FrameLayout) objArrX[12];
        this.R = frameLayout3;
        frameLayout3.setTag(null);
        bVar7.f6555e = this;
        bVar8.f6555e = this;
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
                    this.T |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 131072;
                    break;
                }
                return true;
            case 18:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 262144;
                    break;
                }
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 524288;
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
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.Q = (y) obj;
        synchronized (this) {
            this.T |= FileUtils.ONE_MB;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x017f  */
    /* JADX WARN: Code duplicated, block: B:103:0x018a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x018c  */
    /* JADX WARN: Code duplicated, block: B:106:0x0191  */
    /* JADX WARN: Code duplicated, block: B:109:0x019b  */
    /* JADX WARN: Code duplicated, block: B:110:0x019e  */
    /* JADX WARN: Code duplicated, block: B:114:0x01a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:116:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:119:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:120:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:123:0x01c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:125:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:127:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:129:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:132:0x01df  */
    /* JADX WARN: Code duplicated, block: B:133:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:137:0x01ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:139:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:142:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:144:0x0201  */
    /* JADX WARN: Code duplicated, block: B:146:0x0206  */
    /* JADX WARN: Code duplicated, block: B:149:0x020f  */
    /* JADX WARN: Code duplicated, block: B:150:0x0216  */
    /* JADX WARN: Code duplicated, block: B:152:0x021d  */
    /* JADX WARN: Code duplicated, block: B:155:0x0229 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:156:0x022b  */
    /* JADX WARN: Code duplicated, block: B:158:0x0236  */
    /* JADX WARN: Code duplicated, block: B:161:0x0246  */
    /* JADX WARN: Code duplicated, block: B:162:0x0249  */
    /* JADX WARN: Code duplicated, block: B:164:0x024c  */
    /* JADX WARN: Code duplicated, block: B:165:0x0253  */
    /* JADX WARN: Code duplicated, block: B:167:0x025e  */
    /* JADX WARN: Code duplicated, block: B:169:0x0268  */
    /* JADX WARN: Code duplicated, block: B:172:0x0279 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:173:0x027b  */
    /* JADX WARN: Code duplicated, block: B:175:0x0280  */
    /* JADX WARN: Code duplicated, block: B:178:0x028a  */
    /* JADX WARN: Code duplicated, block: B:179:0x028d  */
    /* JADX WARN: Code duplicated, block: B:183:0x0298 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:184:0x029a  */
    /* JADX WARN: Code duplicated, block: B:186:0x029f  */
    /* JADX WARN: Code duplicated, block: B:189:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:190:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:192:0x02af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:193:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:195:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:196:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:197:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:200:0x02ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:201:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:202:0x02db  */
    /* JADX WARN: Code duplicated, block: B:204:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:205:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:208:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:209:0x0316  */
    /* JADX WARN: Code duplicated, block: B:21:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0072  */
    /* JADX WARN: Code duplicated, block: B:23:0x0075  */
    /* JADX WARN: Code duplicated, block: B:241:0x03c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:243:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:246:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:248:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:251:0x03da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:253:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:255:0x03e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:256:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:258:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:259:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:262:0x03fe A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:263:0x0400  */
    /* JADX WARN: Code duplicated, block: B:264:0x040b  */
    /* JADX WARN: Code duplicated, block: B:267:0x0418  */
    /* JADX WARN: Code duplicated, block: B:269:0x041e  */
    /* JADX WARN: Code duplicated, block: B:26:0x007c  */
    /* JADX WARN: Code duplicated, block: B:272:0x042e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:273:0x0430  */
    /* JADX WARN: Code duplicated, block: B:275:0x0437  */
    /* JADX WARN: Code duplicated, block: B:278:0x043f  */
    /* JADX WARN: Code duplicated, block: B:279:0x0445  */
    /* JADX WARN: Code duplicated, block: B:27:0x0083  */
    /* JADX WARN: Code duplicated, block: B:281:0x0449  */
    /* JADX WARN: Code duplicated, block: B:284:0x0452 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:286:0x0455  */
    /* JADX WARN: Code duplicated, block: B:289:0x045a  */
    /* JADX WARN: Code duplicated, block: B:291:0x045e  */
    /* JADX WARN: Code duplicated, block: B:292:0x0461  */
    /* JADX WARN: Code duplicated, block: B:294:0x0465 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:295:0x0467  */
    /* JADX WARN: Code duplicated, block: B:297:0x046d  */
    /* JADX WARN: Code duplicated, block: B:300:0x0477 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:301:0x0479  */
    /* JADX WARN: Code duplicated, block: B:304:0x0481  */
    /* JADX WARN: Code duplicated, block: B:305:0x0485  */
    /* JADX WARN: Code duplicated, block: B:308:0x0493  */
    /* JADX WARN: Code duplicated, block: B:30:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:310:0x0497  */
    /* JADX WARN: Code duplicated, block: B:312:0x049e  */
    /* JADX WARN: Code duplicated, block: B:315:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:317:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:319:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:31:0x0090  */
    /* JADX WARN: Code duplicated, block: B:322:0x04ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:323:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:324:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:327:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:329:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:32:0x0093  */
    /* JADX WARN: Code duplicated, block: B:332:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:334:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:337:0x0509  */
    /* JADX WARN: Code duplicated, block: B:340:0x051c  */
    /* JADX WARN: Code duplicated, block: B:343:0x052d  */
    /* JADX WARN: Code duplicated, block: B:344:0x0537  */
    /* JADX WARN: Code duplicated, block: B:347:0x053f  */
    /* JADX WARN: Code duplicated, block: B:350:0x054a  */
    /* JADX WARN: Code duplicated, block: B:355:0x055b  */
    /* JADX WARN: Code duplicated, block: B:357:0x0560  */
    /* JADX WARN: Code duplicated, block: B:35:0x009b  */
    /* JADX WARN: Code duplicated, block: B:361:0x0570  */
    /* JADX WARN: Code duplicated, block: B:364:0x057d  */
    /* JADX WARN: Code duplicated, block: B:367:0x0588  */
    /* JADX WARN: Code duplicated, block: B:36:0x009e  */
    /* JADX WARN: Code duplicated, block: B:370:0x0594  */
    /* JADX WARN: Code duplicated, block: B:373:0x059f  */
    /* JADX WARN: Code duplicated, block: B:375:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:378:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:381:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:383:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:385:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:388:0x0601  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:390:0x0609  */
    /* JADX WARN: Code duplicated, block: B:391:0x0615  */
    /* JADX WARN: Code duplicated, block: B:394:0x061f  */
    /* JADX WARN: Code duplicated, block: B:397:0x0634  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:400:0x0645  */
    /* JADX WARN: Code duplicated, block: B:403:0x0656  */
    /* JADX WARN: Code duplicated, block: B:405:0x065e  */
    /* JADX WARN: Code duplicated, block: B:406:0x066a  */
    /* JADX WARN: Code duplicated, block: B:409:0x0674  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:412:0x068a  */
    /* JADX WARN: Code duplicated, block: B:413:0x0692  */
    /* JADX WARN: Code duplicated, block: B:416:0x069a  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:421:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:424:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:429:0x06d3  */
    /* JADX WARN: Code duplicated, block: B:432:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:435:0x06f2  */
    /* JADX WARN: Code duplicated, block: B:438:0x06fd  */
    /* JADX WARN: Code duplicated, block: B:441:0x0708  */
    /* JADX WARN: Code duplicated, block: B:444:0x0713  */
    /* JADX WARN: Code duplicated, block: B:447:0x071e  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:450:0x0729  */
    /* JADX WARN: Code duplicated, block: B:453:0x0734  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:460:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00db  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:67:0x0105  */
    /* JADX WARN: Code duplicated, block: B:70:0x0110 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x0112  */
    /* JADX WARN: Code duplicated, block: B:72:0x0117  */
    /* JADX WARN: Code duplicated, block: B:75:0x0120  */
    /* JADX WARN: Code duplicated, block: B:76:0x0127  */
    /* JADX WARN: Code duplicated, block: B:78:0x012e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0131  */
    /* JADX WARN: Code duplicated, block: B:82:0x013d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x013f  */
    /* JADX WARN: Code duplicated, block: B:84:0x0142  */
    /* JADX WARN: Code duplicated, block: B:87:0x014b  */
    /* JADX WARN: Code duplicated, block: B:88:0x014e  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        float f2;
        float f3;
        float f4;
        float f5;
        String str;
        String str2;
        String str3;
        in.swiggy.matchhours.ui.margin.a aVar;
        in.swiggy.android.discovery.backToTop.c cVar;
        in.swiggy.android.food.pageviewmodels.m mVar;
        w0 w0Var;
        in.swiggy.android.food.pageviewmodels.m mVar2;
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i3;
        int i4;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        long j7;
        boolean zT;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        long j8;
        boolean z15;
        boolean z16;
        long j9;
        boolean z17;
        boolean z18;
        float f6;
        z zVar;
        z zVar2;
        z zVar3;
        z zVar4;
        z zVar5;
        z zVar6;
        z zVar7;
        z zVar8;
        boolean z19;
        boolean z20;
        TouchConsumerConstraintLayout touchConsumerConstraintLayout;
        Object tag;
        Boolean bool;
        boolean z21;
        boolean z22;
        ObservableBoolean observableBoolean;
        boolean z23;
        boolean z24;
        long j10;
        long j11;
        ObservableBoolean observableBoolean2;
        long j12;
        boolean z25;
        String str4;
        long j13;
        boolean z26;
        String str5;
        float fD;
        float fD2;
        int i5;
        w0 w0Var2;
        in.swiggy.android.food.pageviewmodels.m mVar3;
        in.swiggy.matchhours.ui.margin.a aVar2;
        in.swiggy.android.food.pageviewmodels.m mVar4;
        long j14;
        boolean z27;
        String str6;
        boolean z28;
        boolean z29;
        in.swiggy.android.discovery.backToTop.c cVarN4;
        boolean z30;
        float f7;
        long j15;
        int i6;
        boolean z31;
        long j16;
        boolean z32;
        long j17;
        in.swiggy.android.clusterwidget.masthead.i iVarS4;
        ObservableInt observableInt;
        ObservableBoolean observableBoolean3;
        boolean z33;
        long j18;
        ObservableInt observableInt2;
        float fD3;
        ObservableField observableField;
        ObservableBoolean observableBoolean4;
        Float f8;
        ObservableField observableField2;
        Float f9;
        in.swiggy.matchhours.viewmodel.b bVarT4;
        ObservableBoolean observableBoolean5;
        ObservableField observableField3;
        ObservableBoolean observableBoolean6;
        ObservableInt observableInt3;
        in.swiggy.android.contextualtriggerkit.interfaces.a aVarV4;
        ObservableField observableFieldN;
        Float f10;
        ObservableField observableFieldH;
        Float f11;
        ObservableField observableField4;
        ObservableBoolean observableBoolean7;
        ObservableField observableField5;
        synchronized (this) {
            j2 = this.T;
            this.T = 0L;
        }
        y yVar = this.Q;
        long j19 = 4194047 & j2;
        float fD4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        ObservableBoolean observableBoolean8 = null;
        if (j19 != 0) {
            if ((j2 & 3145732) != 0) {
                ObservableBoolean observableBoolean9 = yVar != null ? yVar.y5 : null;
                j3 = 536870912;
                R(2, observableBoolean9);
                z25 = observableBoolean9 != null ? observableBoolean9.b : false;
                if ((j2 & 3145744) == 0) {
                    str4 = null;
                } else {
                    if (yVar != null) {
                        observableField5 = yVar.L5;
                    } else {
                        observableField5 = null;
                    }
                    R(4, observableField5);
                    if (observableField5 != null) {
                        str4 = (String) observableField5.e();
                    } else {
                        str4 = null;
                    }
                }
                j13 = j2 & 3145800;
                j4 = 3276800;
                if (j13 != 0) {
                    if (yVar != null) {
                        observableBoolean7 = yVar.R3;
                    } else {
                        observableBoolean7 = null;
                    }
                    R(6, observableBoolean7);
                    if (observableBoolean7 != null) {
                        z26 = observableBoolean7.b;
                    } else {
                        z26 = false;
                    }
                    if (j13 != 0) {
                        if (z26) {
                            j2 |= 34368126976L;
                        } else {
                            j2 |= 17184063488L;
                        }
                    }
                } else {
                    z26 = false;
                }
                if ((j2 & 3145856) == 0) {
                    str5 = null;
                } else {
                    if (yVar != null) {
                        observableField4 = yVar.N5;
                    } else {
                        observableField4 = null;
                    }
                    R(7, observableField4);
                    if (observableField4 != null) {
                        str5 = (String) observableField4.e();
                    } else {
                        str5 = null;
                    }
                }
                if ((j2 & 3151872) != 0) {
                    if (yVar != null) {
                        aVarV4 = yVar.v4();
                    } else {
                        aVarV4 = null;
                    }
                    if ((j2 & 3147776) != 0) {
                        if (aVarV4 != null) {
                            observableFieldH = aVarV4.h();
                        } else {
                            observableFieldH = null;
                        }
                        j5 = 3244032;
                        R(11, observableFieldH);
                        if (observableFieldH != null) {
                            f11 = (Float) observableFieldH.e();
                        } else {
                            f11 = null;
                        }
                        fD2 = z.D(f11);
                    } else {
                        j5 = 3244032;
                        fD2 = 0.0f;
                    }
                    if ((j2 & 3149824) != 0) {
                        if (aVarV4 != null) {
                            observableFieldN = aVarV4.n();
                        } else {
                            observableFieldN = null;
                        }
                        R(12, observableFieldN);
                        if (observableFieldN != null) {
                            f10 = (Float) observableFieldN.e();
                        } else {
                            f10 = null;
                        }
                        fD = z.D(f10);
                    } else {
                        fD = 0.0f;
                    }
                } else {
                    j5 = 3244032;
                    fD = 0.0f;
                    fD2 = 0.0f;
                }
                if ((j2 & 3146240) == 0) {
                    i5 = 0;
                } else {
                    if (yVar != null) {
                        observableInt3 = yVar.y4;
                    } else {
                        observableInt3 = null;
                    }
                    R(9, observableInt3);
                    if (observableInt3 != null) {
                        i5 = observableInt3.b;
                    } else {
                        i5 = 0;
                    }
                }
                int i7 = 15;
                if ((j2 & 3145728) != 0 || yVar == null) {
                    w0Var2 = null;
                    mVar3 = null;
                    aVar2 = null;
                    mVar4 = null;
                } else {
                    mVar4 = new in.swiggy.android.food.pageviewmodels.m(yVar, 21);
                    mVar3 = new in.swiggy.android.food.pageviewmodels.m(yVar, 22);
                    aVar2 = yVar.n3;
                    if (aVar2 == null) {
                        Intrinsics.l("floatyMarginManager");
                        throw null;
                    }
                    w0Var2 = this.S;
                    if (w0Var2 == null) {
                        w0Var2 = new w0(i7);
                        this.S = w0Var2;
                    }
                    w0Var2.b = yVar;
                }
                if ((j2 & 3153920) != 0) {
                    if (yVar != null) {
                        observableBoolean6 = yVar.K5;
                    } else {
                        observableBoolean6 = null;
                    }
                    j14 = j2;
                    R(13, observableBoolean6);
                    z27 = observableBoolean6 != null ? observableBoolean6.b : false;
                    if ((j14 & 3162112) == 0) {
                        str6 = null;
                    } else {
                        if (yVar != null) {
                            observableField3 = yVar.M5;
                        } else {
                            observableField3 = null;
                        }
                        R(14, observableField3);
                        if (observableField3 != null) {
                            str6 = (String) observableField3.e();
                        } else {
                            str6 = null;
                        }
                    }
                    if ((j14 & 3145730) != 0) {
                        if (yVar != null) {
                            bVarT4 = yVar.T4();
                        } else {
                            bVarT4 = null;
                        }
                        if (bVarT4 != null) {
                            observableBoolean5 = bVarT4.f85332a.f85095a;
                        } else {
                            observableBoolean5 = null;
                        }
                        z28 = z27;
                        R(1, observableBoolean5);
                        z29 = observableBoolean5 != null ? observableBoolean5.b : false;
                        if ((j14 & 3244064) != 0) {
                            if (yVar != null) {
                                cVarN4 = yVar.n4();
                            } else {
                                cVarN4 = null;
                            }
                            if ((j14 & 3145760) != 0) {
                                if (cVarN4 != null) {
                                    observableField2 = cVarN4.f41654l;
                                } else {
                                    observableField2 = null;
                                }
                                R(5, observableField2);
                                if (observableField2 != null) {
                                    f9 = (Float) observableField2.e();
                                } else {
                                    f9 = null;
                                }
                                fD3 = z.D(f9);
                            } else {
                                fD3 = 0.0f;
                            }
                            if ((j14 & j5) != 0) {
                                if (cVarN4 != null) {
                                    observableBoolean4 = cVarN4.n;
                                    observableField = cVarN4.f41650h;
                                } else {
                                    observableField = null;
                                    observableBoolean4 = null;
                                }
                                i5 = i5;
                                R(15, observableBoolean4);
                                R(16, observableField);
                                if (observableBoolean4 != null) {
                                    z30 = observableBoolean4.b;
                                } else {
                                    z30 = false;
                                }
                                if (observableField != null) {
                                    f8 = (Float) observableField.e();
                                } else {
                                    f8 = null;
                                }
                                fD4 = z.D(f8);
                                fD4 = fD3;
                            } else {
                                fD4 = fD3;
                            }
                            if ((j14 & 3276800) != 0) {
                                if (yVar != null) {
                                    observableInt2 = yVar.W3;
                                } else {
                                    observableInt2 = null;
                                }
                                f7 = fD4;
                                R(17, observableInt2);
                                int i8 = observableInt2 != null ? observableInt2.b : 0;
                                j15 = j14 & 3932161;
                                i6 = i8;
                                if (j15 != 0) {
                                    if (yVar != null) {
                                        observableBoolean3 = yVar.S3;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    z31 = z30;
                                    R(19, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z33 = observableBoolean3.b;
                                    } else {
                                        z33 = false;
                                    }
                                    if (j15 != 0) {
                                        if (z33) {
                                            j18 = j14 | j3;
                                        } else {
                                            j18 = j14 | 268435456;
                                        }
                                        z32 = z33;
                                        j16 = j18;
                                    } else {
                                        z32 = z33;
                                        j16 = j14;
                                    }
                                } else {
                                    z31 = z30;
                                    j16 = j14;
                                    z32 = false;
                                }
                                if ((j16 & 3146752) != 0) {
                                    if (yVar != null) {
                                        long j20 = j16;
                                        iVarS4 = yVar.S4();
                                        j17 = j20;
                                    } else {
                                        j17 = j16;
                                        iVarS4 = null;
                                    }
                                    if (iVarS4 != null) {
                                        observableInt = iVarS4.L;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(10, observableInt);
                                    if (observableInt != null) {
                                        z4 = z32;
                                        i2 = i6;
                                        f5 = fD4;
                                        z3 = z26;
                                        f4 = fD2;
                                        w0Var = w0Var2;
                                        f2 = fD;
                                        cVar = cVarN4;
                                        z = z28;
                                        z5 = z25;
                                        z2 = z29;
                                        i3 = i5;
                                        j6 = j17;
                                        str2 = str5;
                                        aVar = aVar2;
                                        mVar = mVar4;
                                        mVar2 = mVar3;
                                        str3 = str6;
                                        i4 = observableInt.b;
                                        str = str4;
                                        f3 = f7;
                                        z6 = z31;
                                    }
                                } else {
                                    j17 = j16;
                                }
                                z4 = z32;
                                i2 = i6;
                                f5 = fD4;
                                z3 = z26;
                                f4 = fD2;
                                w0Var = w0Var2;
                                f2 = fD;
                                cVar = cVarN4;
                                z = z28;
                                z5 = z25;
                                z2 = z29;
                                i3 = i5;
                                j6 = j17;
                                str = str4;
                                str2 = str5;
                                aVar = aVar2;
                                mVar = mVar4;
                                f3 = f7;
                                z6 = z31;
                                mVar2 = mVar3;
                                str3 = str6;
                                i4 = 0;
                            } else {
                                f7 = fD4;
                            }
                            j15 = j14 & 3932161;
                            i6 = i8;
                            if (j15 != 0) {
                                if (yVar != null) {
                                    observableBoolean3 = yVar.S3;
                                } else {
                                    observableBoolean3 = null;
                                }
                                z31 = z30;
                                R(19, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z33 = observableBoolean3.b;
                                } else {
                                    z33 = false;
                                }
                                if (j15 != 0) {
                                    if (z33) {
                                        j18 = j14 | j3;
                                    } else {
                                        j18 = j14 | 268435456;
                                    }
                                    z32 = z33;
                                    j16 = j18;
                                } else {
                                    z32 = z33;
                                    j16 = j14;
                                }
                            } else {
                                z31 = z30;
                                j16 = j14;
                                z32 = false;
                            }
                            if ((j16 & 3146752) != 0) {
                                if (yVar != null) {
                                    long j21 = j16;
                                    iVarS4 = yVar.S4();
                                    j17 = j21;
                                } else {
                                    j17 = j16;
                                    iVarS4 = null;
                                }
                                if (iVarS4 != null) {
                                    observableInt = iVarS4.L;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    z4 = z32;
                                    i2 = i6;
                                    f5 = fD4;
                                    z3 = z26;
                                    f4 = fD2;
                                    w0Var = w0Var2;
                                    f2 = fD;
                                    cVar = cVarN4;
                                    z = z28;
                                    z5 = z25;
                                    z2 = z29;
                                    i3 = i5;
                                    j6 = j17;
                                    str2 = str5;
                                    aVar = aVar2;
                                    mVar = mVar4;
                                    mVar2 = mVar3;
                                    str3 = str6;
                                    i4 = observableInt.b;
                                    str = str4;
                                    f3 = f7;
                                    z6 = z31;
                                }
                            } else {
                                j17 = j16;
                            }
                            z4 = z32;
                            i2 = i6;
                            f5 = fD4;
                            z3 = z26;
                            f4 = fD2;
                            w0Var = w0Var2;
                            f2 = fD;
                            cVar = cVarN4;
                            z = z28;
                            z5 = z25;
                            z2 = z29;
                            i3 = i5;
                            j6 = j17;
                            str = str4;
                            str2 = str5;
                            aVar = aVar2;
                            mVar = mVar4;
                            f3 = f7;
                            z6 = z31;
                            mVar2 = mVar3;
                            str3 = str6;
                            i4 = 0;
                        } else {
                            z29 = z29;
                            str6 = str6;
                            cVarN4 = null;
                        }
                        z30 = false;
                        if ((j14 & 3276800) != 0) {
                            if (yVar != null) {
                                observableInt2 = yVar.W3;
                            } else {
                                observableInt2 = null;
                            }
                            f7 = fD4;
                            R(17, observableInt2);
                            if (observableInt2 != null) {
                            }
                            j15 = j14 & 3932161;
                            i6 = i8;
                            if (j15 != 0) {
                                if (yVar != null) {
                                    observableBoolean3 = yVar.S3;
                                } else {
                                    observableBoolean3 = null;
                                }
                                z31 = z30;
                                R(19, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z33 = observableBoolean3.b;
                                } else {
                                    z33 = false;
                                }
                                if (j15 != 0) {
                                    if (z33) {
                                        j18 = j14 | j3;
                                    } else {
                                        j18 = j14 | 268435456;
                                    }
                                    z32 = z33;
                                    j16 = j18;
                                } else {
                                    z32 = z33;
                                    j16 = j14;
                                }
                            } else {
                                z31 = z30;
                                j16 = j14;
                                z32 = false;
                            }
                            if ((j16 & 3146752) != 0) {
                                if (yVar != null) {
                                    long j22 = j16;
                                    iVarS4 = yVar.S4();
                                    j17 = j22;
                                } else {
                                    j17 = j16;
                                    iVarS4 = null;
                                }
                                if (iVarS4 != null) {
                                    observableInt = iVarS4.L;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    z4 = z32;
                                    i2 = i6;
                                    f5 = fD4;
                                    z3 = z26;
                                    f4 = fD2;
                                    w0Var = w0Var2;
                                    f2 = fD;
                                    cVar = cVarN4;
                                    z = z28;
                                    z5 = z25;
                                    z2 = z29;
                                    i3 = i5;
                                    j6 = j17;
                                    str2 = str5;
                                    aVar = aVar2;
                                    mVar = mVar4;
                                    mVar2 = mVar3;
                                    str3 = str6;
                                    i4 = observableInt.b;
                                    str = str4;
                                    f3 = f7;
                                    z6 = z31;
                                }
                            } else {
                                j17 = j16;
                            }
                            z4 = z32;
                            i2 = i6;
                            f5 = fD4;
                            z3 = z26;
                            f4 = fD2;
                            w0Var = w0Var2;
                            f2 = fD;
                            cVar = cVarN4;
                            z = z28;
                            z5 = z25;
                            z2 = z29;
                            i3 = i5;
                            j6 = j17;
                            str = str4;
                            str2 = str5;
                            aVar = aVar2;
                            mVar = mVar4;
                            f3 = f7;
                            z6 = z31;
                            mVar2 = mVar3;
                            str3 = str6;
                            i4 = 0;
                        } else {
                            f7 = fD4;
                        }
                        j15 = j14 & 3932161;
                        i6 = i8;
                        if (j15 != 0) {
                            if (yVar != null) {
                                observableBoolean3 = yVar.S3;
                            } else {
                                observableBoolean3 = null;
                            }
                            z31 = z30;
                            R(19, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z33 = observableBoolean3.b;
                            } else {
                                z33 = false;
                            }
                            if (j15 != 0) {
                                if (z33) {
                                    j18 = j14 | j3;
                                } else {
                                    j18 = j14 | 268435456;
                                }
                                z32 = z33;
                                j16 = j18;
                            } else {
                                z32 = z33;
                                j16 = j14;
                            }
                        } else {
                            z31 = z30;
                            j16 = j14;
                            z32 = false;
                        }
                        if ((j16 & 3146752) != 0) {
                            if (yVar != null) {
                                long j23 = j16;
                                iVarS4 = yVar.S4();
                                j17 = j23;
                            } else {
                                j17 = j16;
                                iVarS4 = null;
                            }
                            if (iVarS4 != null) {
                                observableInt = iVarS4.L;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                z4 = z32;
                                i2 = i6;
                                f5 = fD4;
                                z3 = z26;
                                f4 = fD2;
                                w0Var = w0Var2;
                                f2 = fD;
                                cVar = cVarN4;
                                z = z28;
                                z5 = z25;
                                z2 = z29;
                                i3 = i5;
                                j6 = j17;
                                str2 = str5;
                                aVar = aVar2;
                                mVar = mVar4;
                                mVar2 = mVar3;
                                str3 = str6;
                                i4 = observableInt.b;
                                str = str4;
                                f3 = f7;
                                z6 = z31;
                            }
                        } else {
                            j17 = j16;
                        }
                        z4 = z32;
                        i2 = i6;
                        f5 = fD4;
                        z3 = z26;
                        f4 = fD2;
                        w0Var = w0Var2;
                        f2 = fD;
                        cVar = cVarN4;
                        z = z28;
                        z5 = z25;
                        z2 = z29;
                        i3 = i5;
                        j6 = j17;
                        str = str4;
                        str2 = str5;
                        aVar = aVar2;
                        mVar = mVar4;
                        f3 = f7;
                        z6 = z31;
                        mVar2 = mVar3;
                        str3 = str6;
                        i4 = 0;
                    } else {
                        z28 = z27;
                    }
                    if ((j14 & 3244064) != 0) {
                        if (yVar != null) {
                            cVarN4 = yVar.n4();
                        } else {
                            cVarN4 = null;
                        }
                        if ((j14 & 3145760) != 0) {
                            if (cVarN4 != null) {
                                observableField2 = cVarN4.f41654l;
                            } else {
                                observableField2 = null;
                            }
                            R(5, observableField2);
                            if (observableField2 != null) {
                                f9 = (Float) observableField2.e();
                            } else {
                                f9 = null;
                            }
                            fD3 = z.D(f9);
                        } else {
                            fD3 = 0.0f;
                        }
                        if ((j14 & j5) != 0) {
                            if (cVarN4 != null) {
                                observableBoolean4 = cVarN4.n;
                                observableField = cVarN4.f41650h;
                            } else {
                                observableField = null;
                                observableBoolean4 = null;
                            }
                            i5 = i5;
                            R(15, observableBoolean4);
                            R(16, observableField);
                            if (observableBoolean4 != null) {
                                z30 = observableBoolean4.b;
                            } else {
                                z30 = false;
                            }
                            if (observableField != null) {
                                f8 = (Float) observableField.e();
                            } else {
                                f8 = null;
                            }
                            fD4 = z.D(f8);
                            fD4 = fD3;
                        } else {
                            fD4 = fD3;
                        }
                        if ((j14 & 3276800) != 0) {
                            if (yVar != null) {
                                observableInt2 = yVar.W3;
                            } else {
                                observableInt2 = null;
                            }
                            f7 = fD4;
                            R(17, observableInt2);
                            if (observableInt2 != null) {
                            }
                            j15 = j14 & 3932161;
                            i6 = i8;
                            if (j15 != 0) {
                                if (yVar != null) {
                                    observableBoolean3 = yVar.S3;
                                } else {
                                    observableBoolean3 = null;
                                }
                                z31 = z30;
                                R(19, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z33 = observableBoolean3.b;
                                } else {
                                    z33 = false;
                                }
                                if (j15 != 0) {
                                    if (z33) {
                                        j18 = j14 | j3;
                                    } else {
                                        j18 = j14 | 268435456;
                                    }
                                    z32 = z33;
                                    j16 = j18;
                                } else {
                                    z32 = z33;
                                    j16 = j14;
                                }
                            } else {
                                z31 = z30;
                                j16 = j14;
                                z32 = false;
                            }
                            if ((j16 & 3146752) != 0) {
                                if (yVar != null) {
                                    long j24 = j16;
                                    iVarS4 = yVar.S4();
                                    j17 = j24;
                                } else {
                                    j17 = j16;
                                    iVarS4 = null;
                                }
                                if (iVarS4 != null) {
                                    observableInt = iVarS4.L;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    z4 = z32;
                                    i2 = i6;
                                    f5 = fD4;
                                    z3 = z26;
                                    f4 = fD2;
                                    w0Var = w0Var2;
                                    f2 = fD;
                                    cVar = cVarN4;
                                    z = z28;
                                    z5 = z25;
                                    z2 = z29;
                                    i3 = i5;
                                    j6 = j17;
                                    str2 = str5;
                                    aVar = aVar2;
                                    mVar = mVar4;
                                    mVar2 = mVar3;
                                    str3 = str6;
                                    i4 = observableInt.b;
                                    str = str4;
                                    f3 = f7;
                                    z6 = z31;
                                }
                            } else {
                                j17 = j16;
                            }
                            z4 = z32;
                            i2 = i6;
                            f5 = fD4;
                            z3 = z26;
                            f4 = fD2;
                            w0Var = w0Var2;
                            f2 = fD;
                            cVar = cVarN4;
                            z = z28;
                            z5 = z25;
                            z2 = z29;
                            i3 = i5;
                            j6 = j17;
                            str = str4;
                            str2 = str5;
                            aVar = aVar2;
                            mVar = mVar4;
                            f3 = f7;
                            z6 = z31;
                            mVar2 = mVar3;
                            str3 = str6;
                            i4 = 0;
                        } else {
                            f7 = fD4;
                        }
                        j15 = j14 & 3932161;
                        i6 = i8;
                        if (j15 != 0) {
                            if (yVar != null) {
                                observableBoolean3 = yVar.S3;
                            } else {
                                observableBoolean3 = null;
                            }
                            z31 = z30;
                            R(19, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z33 = observableBoolean3.b;
                            } else {
                                z33 = false;
                            }
                            if (j15 != 0) {
                                if (z33) {
                                    j18 = j14 | j3;
                                } else {
                                    j18 = j14 | 268435456;
                                }
                                z32 = z33;
                                j16 = j18;
                            } else {
                                z32 = z33;
                                j16 = j14;
                            }
                        } else {
                            z31 = z30;
                            j16 = j14;
                            z32 = false;
                        }
                        if ((j16 & 3146752) != 0) {
                            if (yVar != null) {
                                long j25 = j16;
                                iVarS4 = yVar.S4();
                                j17 = j25;
                            } else {
                                j17 = j16;
                                iVarS4 = null;
                            }
                            if (iVarS4 != null) {
                                observableInt = iVarS4.L;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                z4 = z32;
                                i2 = i6;
                                f5 = fD4;
                                z3 = z26;
                                f4 = fD2;
                                w0Var = w0Var2;
                                f2 = fD;
                                cVar = cVarN4;
                                z = z28;
                                z5 = z25;
                                z2 = z29;
                                i3 = i5;
                                j6 = j17;
                                str2 = str5;
                                aVar = aVar2;
                                mVar = mVar4;
                                mVar2 = mVar3;
                                str3 = str6;
                                i4 = observableInt.b;
                                str = str4;
                                f3 = f7;
                                z6 = z31;
                            }
                        } else {
                            j17 = j16;
                        }
                        z4 = z32;
                        i2 = i6;
                        f5 = fD4;
                        z3 = z26;
                        f4 = fD2;
                        w0Var = w0Var2;
                        f2 = fD;
                        cVar = cVarN4;
                        z = z28;
                        z5 = z25;
                        z2 = z29;
                        i3 = i5;
                        j6 = j17;
                        str = str4;
                        str2 = str5;
                        aVar = aVar2;
                        mVar = mVar4;
                        f3 = f7;
                        z6 = z31;
                        mVar2 = mVar3;
                        str3 = str6;
                        i4 = 0;
                    } else {
                        z29 = z29;
                        str6 = str6;
                        cVarN4 = null;
                    }
                    z30 = false;
                    if ((j14 & 3276800) != 0) {
                        if (yVar != null) {
                            observableInt2 = yVar.W3;
                        } else {
                            observableInt2 = null;
                        }
                        f7 = fD4;
                        R(17, observableInt2);
                        if (observableInt2 != null) {
                        }
                        j15 = j14 & 3932161;
                        i6 = i8;
                        if (j15 != 0) {
                            if (yVar != null) {
                                observableBoolean3 = yVar.S3;
                            } else {
                                observableBoolean3 = null;
                            }
                            z31 = z30;
                            R(19, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z33 = observableBoolean3.b;
                            } else {
                                z33 = false;
                            }
                            if (j15 != 0) {
                                if (z33) {
                                    j18 = j14 | j3;
                                } else {
                                    j18 = j14 | 268435456;
                                }
                                z32 = z33;
                                j16 = j18;
                            } else {
                                z32 = z33;
                                j16 = j14;
                            }
                        } else {
                            z31 = z30;
                            j16 = j14;
                            z32 = false;
                        }
                        if ((j16 & 3146752) != 0) {
                            if (yVar != null) {
                                long j26 = j16;
                                iVarS4 = yVar.S4();
                                j17 = j26;
                            } else {
                                j17 = j16;
                                iVarS4 = null;
                            }
                            if (iVarS4 != null) {
                                observableInt = iVarS4.L;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                z4 = z32;
                                i2 = i6;
                                f5 = fD4;
                                z3 = z26;
                                f4 = fD2;
                                w0Var = w0Var2;
                                f2 = fD;
                                cVar = cVarN4;
                                z = z28;
                                z5 = z25;
                                z2 = z29;
                                i3 = i5;
                                j6 = j17;
                                str2 = str5;
                                aVar = aVar2;
                                mVar = mVar4;
                                mVar2 = mVar3;
                                str3 = str6;
                                i4 = observableInt.b;
                                str = str4;
                                f3 = f7;
                                z6 = z31;
                            }
                        } else {
                            j17 = j16;
                        }
                        z4 = z32;
                        i2 = i6;
                        f5 = fD4;
                        z3 = z26;
                        f4 = fD2;
                        w0Var = w0Var2;
                        f2 = fD;
                        cVar = cVarN4;
                        z = z28;
                        z5 = z25;
                        z2 = z29;
                        i3 = i5;
                        j6 = j17;
                        str = str4;
                        str2 = str5;
                        aVar = aVar2;
                        mVar = mVar4;
                        f3 = f7;
                        z6 = z31;
                        mVar2 = mVar3;
                        str3 = str6;
                        i4 = 0;
                    } else {
                        f7 = fD4;
                    }
                    j15 = j14 & 3932161;
                    i6 = i8;
                    if (j15 != 0) {
                        if (yVar != null) {
                            observableBoolean3 = yVar.S3;
                        } else {
                            observableBoolean3 = null;
                        }
                        z31 = z30;
                        R(19, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z33 = observableBoolean3.b;
                        } else {
                            z33 = false;
                        }
                        if (j15 != 0) {
                            if (z33) {
                                j18 = j14 | j3;
                            } else {
                                j18 = j14 | 268435456;
                            }
                            z32 = z33;
                            j16 = j18;
                        } else {
                            z32 = z33;
                            j16 = j14;
                        }
                    } else {
                        z31 = z30;
                        j16 = j14;
                        z32 = false;
                    }
                    if ((j16 & 3146752) != 0) {
                        if (yVar != null) {
                            long j27 = j16;
                            iVarS4 = yVar.S4();
                            j17 = j27;
                        } else {
                            j17 = j16;
                            iVarS4 = null;
                        }
                        if (iVarS4 != null) {
                            observableInt = iVarS4.L;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            z4 = z32;
                            i2 = i6;
                            f5 = fD4;
                            z3 = z26;
                            f4 = fD2;
                            w0Var = w0Var2;
                            f2 = fD;
                            cVar = cVarN4;
                            z = z28;
                            z5 = z25;
                            z2 = z29;
                            i3 = i5;
                            j6 = j17;
                            str2 = str5;
                            aVar = aVar2;
                            mVar = mVar4;
                            mVar2 = mVar3;
                            str3 = str6;
                            i4 = observableInt.b;
                            str = str4;
                            f3 = f7;
                            z6 = z31;
                        }
                    } else {
                        j17 = j16;
                    }
                    z4 = z32;
                    i2 = i6;
                    f5 = fD4;
                    z3 = z26;
                    f4 = fD2;
                    w0Var = w0Var2;
                    f2 = fD;
                    cVar = cVarN4;
                    z = z28;
                    z5 = z25;
                    z2 = z29;
                    i3 = i5;
                    j6 = j17;
                    str = str4;
                    str2 = str5;
                    aVar = aVar2;
                    mVar = mVar4;
                    f3 = f7;
                    z6 = z31;
                    mVar2 = mVar3;
                    str3 = str6;
                    i4 = 0;
                } else {
                    j14 = j2;
                }
                if ((j14 & 3162112) == 0) {
                    str6 = null;
                } else {
                    if (yVar != null) {
                        observableField3 = yVar.M5;
                    } else {
                        observableField3 = null;
                    }
                    R(14, observableField3);
                    if (observableField3 != null) {
                        str6 = (String) observableField3.e();
                    } else {
                        str6 = null;
                    }
                }
                if ((j14 & 3145730) != 0) {
                    if (yVar != null) {
                        bVarT4 = yVar.T4();
                    } else {
                        bVarT4 = null;
                    }
                    if (bVarT4 != null) {
                        observableBoolean5 = bVarT4.f85332a.f85095a;
                    } else {
                        observableBoolean5 = null;
                    }
                    z28 = z27;
                    R(1, observableBoolean5);
                    if (observableBoolean5 != null) {
                    }
                    if ((j14 & 3244064) != 0) {
                        if (yVar != null) {
                            cVarN4 = yVar.n4();
                        } else {
                            cVarN4 = null;
                        }
                        if ((j14 & 3145760) != 0) {
                            if (cVarN4 != null) {
                                observableField2 = cVarN4.f41654l;
                            } else {
                                observableField2 = null;
                            }
                            R(5, observableField2);
                            if (observableField2 != null) {
                                f9 = (Float) observableField2.e();
                            } else {
                                f9 = null;
                            }
                            fD3 = z.D(f9);
                        } else {
                            fD3 = 0.0f;
                        }
                        if ((j14 & j5) != 0) {
                            if (cVarN4 != null) {
                                observableBoolean4 = cVarN4.n;
                                observableField = cVarN4.f41650h;
                            } else {
                                observableField = null;
                                observableBoolean4 = null;
                            }
                            i5 = i5;
                            R(15, observableBoolean4);
                            R(16, observableField);
                            if (observableBoolean4 != null) {
                                z30 = observableBoolean4.b;
                            } else {
                                z30 = false;
                            }
                            if (observableField != null) {
                                f8 = (Float) observableField.e();
                            } else {
                                f8 = null;
                            }
                            fD4 = z.D(f8);
                            fD4 = fD3;
                        } else {
                            fD4 = fD3;
                        }
                        if ((j14 & 3276800) != 0) {
                            if (yVar != null) {
                                observableInt2 = yVar.W3;
                            } else {
                                observableInt2 = null;
                            }
                            f7 = fD4;
                            R(17, observableInt2);
                            if (observableInt2 != null) {
                            }
                            j15 = j14 & 3932161;
                            i6 = i8;
                            if (j15 != 0) {
                                if (yVar != null) {
                                    observableBoolean3 = yVar.S3;
                                } else {
                                    observableBoolean3 = null;
                                }
                                z31 = z30;
                                R(19, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z33 = observableBoolean3.b;
                                } else {
                                    z33 = false;
                                }
                                if (j15 != 0) {
                                    if (z33) {
                                        j18 = j14 | j3;
                                    } else {
                                        j18 = j14 | 268435456;
                                    }
                                    z32 = z33;
                                    j16 = j18;
                                } else {
                                    z32 = z33;
                                    j16 = j14;
                                }
                            } else {
                                z31 = z30;
                                j16 = j14;
                                z32 = false;
                            }
                            if ((j16 & 3146752) != 0) {
                                if (yVar != null) {
                                    long j28 = j16;
                                    iVarS4 = yVar.S4();
                                    j17 = j28;
                                } else {
                                    j17 = j16;
                                    iVarS4 = null;
                                }
                                if (iVarS4 != null) {
                                    observableInt = iVarS4.L;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    z4 = z32;
                                    i2 = i6;
                                    f5 = fD4;
                                    z3 = z26;
                                    f4 = fD2;
                                    w0Var = w0Var2;
                                    f2 = fD;
                                    cVar = cVarN4;
                                    z = z28;
                                    z5 = z25;
                                    z2 = z29;
                                    i3 = i5;
                                    j6 = j17;
                                    str2 = str5;
                                    aVar = aVar2;
                                    mVar = mVar4;
                                    mVar2 = mVar3;
                                    str3 = str6;
                                    i4 = observableInt.b;
                                    str = str4;
                                    f3 = f7;
                                    z6 = z31;
                                }
                            } else {
                                j17 = j16;
                            }
                            z4 = z32;
                            i2 = i6;
                            f5 = fD4;
                            z3 = z26;
                            f4 = fD2;
                            w0Var = w0Var2;
                            f2 = fD;
                            cVar = cVarN4;
                            z = z28;
                            z5 = z25;
                            z2 = z29;
                            i3 = i5;
                            j6 = j17;
                            str = str4;
                            str2 = str5;
                            aVar = aVar2;
                            mVar = mVar4;
                            f3 = f7;
                            z6 = z31;
                            mVar2 = mVar3;
                            str3 = str6;
                            i4 = 0;
                        } else {
                            f7 = fD4;
                        }
                        j15 = j14 & 3932161;
                        i6 = i8;
                        if (j15 != 0) {
                            if (yVar != null) {
                                observableBoolean3 = yVar.S3;
                            } else {
                                observableBoolean3 = null;
                            }
                            z31 = z30;
                            R(19, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z33 = observableBoolean3.b;
                            } else {
                                z33 = false;
                            }
                            if (j15 != 0) {
                                if (z33) {
                                    j18 = j14 | j3;
                                } else {
                                    j18 = j14 | 268435456;
                                }
                                z32 = z33;
                                j16 = j18;
                            } else {
                                z32 = z33;
                                j16 = j14;
                            }
                        } else {
                            z31 = z30;
                            j16 = j14;
                            z32 = false;
                        }
                        if ((j16 & 3146752) != 0) {
                            if (yVar != null) {
                                long j29 = j16;
                                iVarS4 = yVar.S4();
                                j17 = j29;
                            } else {
                                j17 = j16;
                                iVarS4 = null;
                            }
                            if (iVarS4 != null) {
                                observableInt = iVarS4.L;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                z4 = z32;
                                i2 = i6;
                                f5 = fD4;
                                z3 = z26;
                                f4 = fD2;
                                w0Var = w0Var2;
                                f2 = fD;
                                cVar = cVarN4;
                                z = z28;
                                z5 = z25;
                                z2 = z29;
                                i3 = i5;
                                j6 = j17;
                                str2 = str5;
                                aVar = aVar2;
                                mVar = mVar4;
                                mVar2 = mVar3;
                                str3 = str6;
                                i4 = observableInt.b;
                                str = str4;
                                f3 = f7;
                                z6 = z31;
                            }
                        } else {
                            j17 = j16;
                        }
                        z4 = z32;
                        i2 = i6;
                        f5 = fD4;
                        z3 = z26;
                        f4 = fD2;
                        w0Var = w0Var2;
                        f2 = fD;
                        cVar = cVarN4;
                        z = z28;
                        z5 = z25;
                        z2 = z29;
                        i3 = i5;
                        j6 = j17;
                        str = str4;
                        str2 = str5;
                        aVar = aVar2;
                        mVar = mVar4;
                        f3 = f7;
                        z6 = z31;
                        mVar2 = mVar3;
                        str3 = str6;
                        i4 = 0;
                    } else {
                        z29 = z29;
                        str6 = str6;
                        cVarN4 = null;
                    }
                    z30 = false;
                    if ((j14 & 3276800) != 0) {
                        if (yVar != null) {
                            observableInt2 = yVar.W3;
                        } else {
                            observableInt2 = null;
                        }
                        f7 = fD4;
                        R(17, observableInt2);
                        if (observableInt2 != null) {
                        }
                        j15 = j14 & 3932161;
                        i6 = i8;
                        if (j15 != 0) {
                            if (yVar != null) {
                                observableBoolean3 = yVar.S3;
                            } else {
                                observableBoolean3 = null;
                            }
                            z31 = z30;
                            R(19, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z33 = observableBoolean3.b;
                            } else {
                                z33 = false;
                            }
                            if (j15 != 0) {
                                if (z33) {
                                    j18 = j14 | j3;
                                } else {
                                    j18 = j14 | 268435456;
                                }
                                z32 = z33;
                                j16 = j18;
                            } else {
                                z32 = z33;
                                j16 = j14;
                            }
                        } else {
                            z31 = z30;
                            j16 = j14;
                            z32 = false;
                        }
                        if ((j16 & 3146752) != 0) {
                            if (yVar != null) {
                                long j210 = j16;
                                iVarS4 = yVar.S4();
                                j17 = j210;
                            } else {
                                j17 = j16;
                                iVarS4 = null;
                            }
                            if (iVarS4 != null) {
                                observableInt = iVarS4.L;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                z4 = z32;
                                i2 = i6;
                                f5 = fD4;
                                z3 = z26;
                                f4 = fD2;
                                w0Var = w0Var2;
                                f2 = fD;
                                cVar = cVarN4;
                                z = z28;
                                z5 = z25;
                                z2 = z29;
                                i3 = i5;
                                j6 = j17;
                                str2 = str5;
                                aVar = aVar2;
                                mVar = mVar4;
                                mVar2 = mVar3;
                                str3 = str6;
                                i4 = observableInt.b;
                                str = str4;
                                f3 = f7;
                                z6 = z31;
                            }
                        } else {
                            j17 = j16;
                        }
                        z4 = z32;
                        i2 = i6;
                        f5 = fD4;
                        z3 = z26;
                        f4 = fD2;
                        w0Var = w0Var2;
                        f2 = fD;
                        cVar = cVarN4;
                        z = z28;
                        z5 = z25;
                        z2 = z29;
                        i3 = i5;
                        j6 = j17;
                        str = str4;
                        str2 = str5;
                        aVar = aVar2;
                        mVar = mVar4;
                        f3 = f7;
                        z6 = z31;
                        mVar2 = mVar3;
                        str3 = str6;
                        i4 = 0;
                    } else {
                        f7 = fD4;
                    }
                    j15 = j14 & 3932161;
                    i6 = i8;
                    if (j15 != 0) {
                        if (yVar != null) {
                            observableBoolean3 = yVar.S3;
                        } else {
                            observableBoolean3 = null;
                        }
                        z31 = z30;
                        R(19, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z33 = observableBoolean3.b;
                        } else {
                            z33 = false;
                        }
                        if (j15 != 0) {
                            if (z33) {
                                j18 = j14 | j3;
                            } else {
                                j18 = j14 | 268435456;
                            }
                            z32 = z33;
                            j16 = j18;
                        } else {
                            z32 = z33;
                            j16 = j14;
                        }
                    } else {
                        z31 = z30;
                        j16 = j14;
                        z32 = false;
                    }
                    if ((j16 & 3146752) != 0) {
                        if (yVar != null) {
                            long j211 = j16;
                            iVarS4 = yVar.S4();
                            j17 = j211;
                        } else {
                            j17 = j16;
                            iVarS4 = null;
                        }
                        if (iVarS4 != null) {
                            observableInt = iVarS4.L;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            z4 = z32;
                            i2 = i6;
                            f5 = fD4;
                            z3 = z26;
                            f4 = fD2;
                            w0Var = w0Var2;
                            f2 = fD;
                            cVar = cVarN4;
                            z = z28;
                            z5 = z25;
                            z2 = z29;
                            i3 = i5;
                            j6 = j17;
                            str2 = str5;
                            aVar = aVar2;
                            mVar = mVar4;
                            mVar2 = mVar3;
                            str3 = str6;
                            i4 = observableInt.b;
                            str = str4;
                            f3 = f7;
                            z6 = z31;
                        }
                    } else {
                        j17 = j16;
                    }
                    z4 = z32;
                    i2 = i6;
                    f5 = fD4;
                    z3 = z26;
                    f4 = fD2;
                    w0Var = w0Var2;
                    f2 = fD;
                    cVar = cVarN4;
                    z = z28;
                    z5 = z25;
                    z2 = z29;
                    i3 = i5;
                    j6 = j17;
                    str = str4;
                    str2 = str5;
                    aVar = aVar2;
                    mVar = mVar4;
                    f3 = f7;
                    z6 = z31;
                    mVar2 = mVar3;
                    str3 = str6;
                    i4 = 0;
                } else {
                    z28 = z27;
                }
                if ((j14 & 3244064) != 0) {
                    if (yVar != null) {
                        cVarN4 = yVar.n4();
                    } else {
                        cVarN4 = null;
                    }
                    if ((j14 & 3145760) != 0) {
                        if (cVarN4 != null) {
                            observableField2 = cVarN4.f41654l;
                        } else {
                            observableField2 = null;
                        }
                        R(5, observableField2);
                        if (observableField2 != null) {
                            f9 = (Float) observableField2.e();
                        } else {
                            f9 = null;
                        }
                        fD3 = z.D(f9);
                    } else {
                        fD3 = 0.0f;
                    }
                    if ((j14 & j5) != 0) {
                        if (cVarN4 != null) {
                            observableBoolean4 = cVarN4.n;
                            observableField = cVarN4.f41650h;
                        } else {
                            observableField = null;
                            observableBoolean4 = null;
                        }
                        i5 = i5;
                        R(15, observableBoolean4);
                        R(16, observableField);
                        if (observableBoolean4 != null) {
                            z30 = observableBoolean4.b;
                        } else {
                            z30 = false;
                        }
                        if (observableField != null) {
                            f8 = (Float) observableField.e();
                        } else {
                            f8 = null;
                        }
                        fD4 = z.D(f8);
                        fD4 = fD3;
                    } else {
                        fD4 = fD3;
                    }
                    if ((j14 & 3276800) != 0) {
                        if (yVar != null) {
                            observableInt2 = yVar.W3;
                        } else {
                            observableInt2 = null;
                        }
                        f7 = fD4;
                        R(17, observableInt2);
                        if (observableInt2 != null) {
                        }
                        j15 = j14 & 3932161;
                        i6 = i8;
                        if (j15 != 0) {
                            if (yVar != null) {
                                observableBoolean3 = yVar.S3;
                            } else {
                                observableBoolean3 = null;
                            }
                            z31 = z30;
                            R(19, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z33 = observableBoolean3.b;
                            } else {
                                z33 = false;
                            }
                            if (j15 != 0) {
                                if (z33) {
                                    j18 = j14 | j3;
                                } else {
                                    j18 = j14 | 268435456;
                                }
                                z32 = z33;
                                j16 = j18;
                            } else {
                                z32 = z33;
                                j16 = j14;
                            }
                        } else {
                            z31 = z30;
                            j16 = j14;
                            z32 = false;
                        }
                        if ((j16 & 3146752) != 0) {
                            if (yVar != null) {
                                long j212 = j16;
                                iVarS4 = yVar.S4();
                                j17 = j212;
                            } else {
                                j17 = j16;
                                iVarS4 = null;
                            }
                            if (iVarS4 != null) {
                                observableInt = iVarS4.L;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                z4 = z32;
                                i2 = i6;
                                f5 = fD4;
                                z3 = z26;
                                f4 = fD2;
                                w0Var = w0Var2;
                                f2 = fD;
                                cVar = cVarN4;
                                z = z28;
                                z5 = z25;
                                z2 = z29;
                                i3 = i5;
                                j6 = j17;
                                str2 = str5;
                                aVar = aVar2;
                                mVar = mVar4;
                                mVar2 = mVar3;
                                str3 = str6;
                                i4 = observableInt.b;
                                str = str4;
                                f3 = f7;
                                z6 = z31;
                            }
                        } else {
                            j17 = j16;
                        }
                        z4 = z32;
                        i2 = i6;
                        f5 = fD4;
                        z3 = z26;
                        f4 = fD2;
                        w0Var = w0Var2;
                        f2 = fD;
                        cVar = cVarN4;
                        z = z28;
                        z5 = z25;
                        z2 = z29;
                        i3 = i5;
                        j6 = j17;
                        str = str4;
                        str2 = str5;
                        aVar = aVar2;
                        mVar = mVar4;
                        f3 = f7;
                        z6 = z31;
                        mVar2 = mVar3;
                        str3 = str6;
                        i4 = 0;
                    } else {
                        f7 = fD4;
                    }
                    j15 = j14 & 3932161;
                    i6 = i8;
                    if (j15 != 0) {
                        if (yVar != null) {
                            observableBoolean3 = yVar.S3;
                        } else {
                            observableBoolean3 = null;
                        }
                        z31 = z30;
                        R(19, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z33 = observableBoolean3.b;
                        } else {
                            z33 = false;
                        }
                        if (j15 != 0) {
                            if (z33) {
                                j18 = j14 | j3;
                            } else {
                                j18 = j14 | 268435456;
                            }
                            z32 = z33;
                            j16 = j18;
                        } else {
                            z32 = z33;
                            j16 = j14;
                        }
                    } else {
                        z31 = z30;
                        j16 = j14;
                        z32 = false;
                    }
                    if ((j16 & 3146752) != 0) {
                        if (yVar != null) {
                            long j213 = j16;
                            iVarS4 = yVar.S4();
                            j17 = j213;
                        } else {
                            j17 = j16;
                            iVarS4 = null;
                        }
                        if (iVarS4 != null) {
                            observableInt = iVarS4.L;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            z4 = z32;
                            i2 = i6;
                            f5 = fD4;
                            z3 = z26;
                            f4 = fD2;
                            w0Var = w0Var2;
                            f2 = fD;
                            cVar = cVarN4;
                            z = z28;
                            z5 = z25;
                            z2 = z29;
                            i3 = i5;
                            j6 = j17;
                            str2 = str5;
                            aVar = aVar2;
                            mVar = mVar4;
                            mVar2 = mVar3;
                            str3 = str6;
                            i4 = observableInt.b;
                            str = str4;
                            f3 = f7;
                            z6 = z31;
                        }
                    } else {
                        j17 = j16;
                    }
                    z4 = z32;
                    i2 = i6;
                    f5 = fD4;
                    z3 = z26;
                    f4 = fD2;
                    w0Var = w0Var2;
                    f2 = fD;
                    cVar = cVarN4;
                    z = z28;
                    z5 = z25;
                    z2 = z29;
                    i3 = i5;
                    j6 = j17;
                    str = str4;
                    str2 = str5;
                    aVar = aVar2;
                    mVar = mVar4;
                    f3 = f7;
                    z6 = z31;
                    mVar2 = mVar3;
                    str3 = str6;
                    i4 = 0;
                } else {
                    z29 = z29;
                    str6 = str6;
                    cVarN4 = null;
                }
                z30 = false;
                if ((j14 & 3276800) != 0) {
                    if (yVar != null) {
                        observableInt2 = yVar.W3;
                    } else {
                        observableInt2 = null;
                    }
                    f7 = fD4;
                    R(17, observableInt2);
                    if (observableInt2 != null) {
                    }
                    j15 = j14 & 3932161;
                    i6 = i8;
                    if (j15 != 0) {
                        if (yVar != null) {
                            observableBoolean3 = yVar.S3;
                        } else {
                            observableBoolean3 = null;
                        }
                        z31 = z30;
                        R(19, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z33 = observableBoolean3.b;
                        } else {
                            z33 = false;
                        }
                        if (j15 != 0) {
                            if (z33) {
                                j18 = j14 | j3;
                            } else {
                                j18 = j14 | 268435456;
                            }
                            z32 = z33;
                            j16 = j18;
                        } else {
                            z32 = z33;
                            j16 = j14;
                        }
                    } else {
                        z31 = z30;
                        j16 = j14;
                        z32 = false;
                    }
                    if ((j16 & 3146752) != 0) {
                        if (yVar != null) {
                            long j214 = j16;
                            iVarS4 = yVar.S4();
                            j17 = j214;
                        } else {
                            j17 = j16;
                            iVarS4 = null;
                        }
                        if (iVarS4 != null) {
                            observableInt = iVarS4.L;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            z4 = z32;
                            i2 = i6;
                            f5 = fD4;
                            z3 = z26;
                            f4 = fD2;
                            w0Var = w0Var2;
                            f2 = fD;
                            cVar = cVarN4;
                            z = z28;
                            z5 = z25;
                            z2 = z29;
                            i3 = i5;
                            j6 = j17;
                            str2 = str5;
                            aVar = aVar2;
                            mVar = mVar4;
                            mVar2 = mVar3;
                            str3 = str6;
                            i4 = observableInt.b;
                            str = str4;
                            f3 = f7;
                            z6 = z31;
                        }
                    } else {
                        j17 = j16;
                    }
                    z4 = z32;
                    i2 = i6;
                    f5 = fD4;
                    z3 = z26;
                    f4 = fD2;
                    w0Var = w0Var2;
                    f2 = fD;
                    cVar = cVarN4;
                    z = z28;
                    z5 = z25;
                    z2 = z29;
                    i3 = i5;
                    j6 = j17;
                    str = str4;
                    str2 = str5;
                    aVar = aVar2;
                    mVar = mVar4;
                    f3 = f7;
                    z6 = z31;
                    mVar2 = mVar3;
                    str3 = str6;
                    i4 = 0;
                } else {
                    f7 = fD4;
                }
                j15 = j14 & 3932161;
                i6 = i8;
                if (j15 != 0) {
                    if (yVar != null) {
                        observableBoolean3 = yVar.S3;
                    } else {
                        observableBoolean3 = null;
                    }
                    z31 = z30;
                    R(19, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z33 = observableBoolean3.b;
                    } else {
                        z33 = false;
                    }
                    if (j15 != 0) {
                        if (z33) {
                            j18 = j14 | j3;
                        } else {
                            j18 = j14 | 268435456;
                        }
                        z32 = z33;
                        j16 = j18;
                    } else {
                        z32 = z33;
                        j16 = j14;
                    }
                } else {
                    z31 = z30;
                    j16 = j14;
                    z32 = false;
                }
                if ((j16 & 3146752) != 0) {
                    if (yVar != null) {
                        long j215 = j16;
                        iVarS4 = yVar.S4();
                        j17 = j215;
                    } else {
                        j17 = j16;
                        iVarS4 = null;
                    }
                    if (iVarS4 != null) {
                        observableInt = iVarS4.L;
                    } else {
                        observableInt = null;
                    }
                    R(10, observableInt);
                    if (observableInt != null) {
                        z4 = z32;
                        i2 = i6;
                        f5 = fD4;
                        z3 = z26;
                        f4 = fD2;
                        w0Var = w0Var2;
                        f2 = fD;
                        cVar = cVarN4;
                        z = z28;
                        z5 = z25;
                        z2 = z29;
                        i3 = i5;
                        j6 = j17;
                        str2 = str5;
                        aVar = aVar2;
                        mVar = mVar4;
                        mVar2 = mVar3;
                        str3 = str6;
                        i4 = observableInt.b;
                        str = str4;
                        f3 = f7;
                        z6 = z31;
                    }
                } else {
                    j17 = j16;
                }
                z4 = z32;
                i2 = i6;
                f5 = fD4;
                z3 = z26;
                f4 = fD2;
                w0Var = w0Var2;
                f2 = fD;
                cVar = cVarN4;
                z = z28;
                z5 = z25;
                z2 = z29;
                i3 = i5;
                j6 = j17;
                str = str4;
                str2 = str5;
                aVar = aVar2;
                mVar = mVar4;
                f3 = f7;
                z6 = z31;
                mVar2 = mVar3;
                str3 = str6;
                i4 = 0;
            } else {
                j3 = 536870912;
            }
            if ((j2 & 3145744) == 0) {
                str4 = null;
            } else {
                if (yVar != null) {
                    observableField5 = yVar.L5;
                } else {
                    observableField5 = null;
                }
                R(4, observableField5);
                if (observableField5 != null) {
                    str4 = (String) observableField5.e();
                } else {
                    str4 = null;
                }
            }
            j13 = j2 & 3145800;
            j4 = 3276800;
            if (j13 != 0) {
                if (yVar != null) {
                    observableBoolean7 = yVar.R3;
                } else {
                    observableBoolean7 = null;
                }
                R(6, observableBoolean7);
                if (observableBoolean7 != null) {
                    z26 = observableBoolean7.b;
                } else {
                    z26 = false;
                }
                if (j13 != 0) {
                    if (z26) {
                        j2 |= 34368126976L;
                    } else {
                        j2 |= 17184063488L;
                    }
                }
            } else {
                z26 = false;
            }
            if ((j2 & 3145856) == 0) {
                str5 = null;
            } else {
                if (yVar != null) {
                    observableField4 = yVar.N5;
                } else {
                    observableField4 = null;
                }
                R(7, observableField4);
                if (observableField4 != null) {
                    str5 = (String) observableField4.e();
                } else {
                    str5 = null;
                }
            }
            if ((j2 & 3151872) != 0) {
                if (yVar != null) {
                    aVarV4 = yVar.v4();
                } else {
                    aVarV4 = null;
                }
                if ((j2 & 3147776) != 0) {
                    if (aVarV4 != null) {
                        observableFieldH = aVarV4.h();
                    } else {
                        observableFieldH = null;
                    }
                    j5 = 3244032;
                    R(11, observableFieldH);
                    if (observableFieldH != null) {
                        f11 = (Float) observableFieldH.e();
                    } else {
                        f11 = null;
                    }
                    fD2 = z.D(f11);
                } else {
                    j5 = 3244032;
                    fD2 = 0.0f;
                }
                if ((j2 & 3149824) != 0) {
                    if (aVarV4 != null) {
                        observableFieldN = aVarV4.n();
                    } else {
                        observableFieldN = null;
                    }
                    R(12, observableFieldN);
                    if (observableFieldN != null) {
                        f10 = (Float) observableFieldN.e();
                    } else {
                        f10 = null;
                    }
                    fD = z.D(f10);
                } else {
                    fD = 0.0f;
                }
            } else {
                j5 = 3244032;
                fD = 0.0f;
                fD2 = 0.0f;
            }
            if ((j2 & 3146240) == 0) {
                i5 = 0;
            } else {
                if (yVar != null) {
                    observableInt3 = yVar.y4;
                } else {
                    observableInt3 = null;
                }
                R(9, observableInt3);
                if (observableInt3 != null) {
                    i5 = observableInt3.b;
                } else {
                    i5 = 0;
                }
            }
            int i9 = 15;
            if ((j2 & 3145728) != 0) {
                w0Var2 = null;
                mVar3 = null;
                aVar2 = null;
                mVar4 = null;
            } else {
                w0Var2 = null;
                mVar3 = null;
                aVar2 = null;
                mVar4 = null;
            }
            if ((j2 & 3153920) != 0) {
                if (yVar != null) {
                    observableBoolean6 = yVar.K5;
                } else {
                    observableBoolean6 = null;
                }
                j14 = j2;
                R(13, observableBoolean6);
                if (observableBoolean6 != null) {
                }
                if ((j14 & 3162112) == 0) {
                    str6 = null;
                } else {
                    if (yVar != null) {
                        observableField3 = yVar.M5;
                    } else {
                        observableField3 = null;
                    }
                    R(14, observableField3);
                    if (observableField3 != null) {
                        str6 = (String) observableField3.e();
                    } else {
                        str6 = null;
                    }
                }
                if ((j14 & 3145730) != 0) {
                    if (yVar != null) {
                        bVarT4 = yVar.T4();
                    } else {
                        bVarT4 = null;
                    }
                    if (bVarT4 != null) {
                        observableBoolean5 = bVarT4.f85332a.f85095a;
                    } else {
                        observableBoolean5 = null;
                    }
                    z28 = z27;
                    R(1, observableBoolean5);
                    if (observableBoolean5 != null) {
                    }
                    if ((j14 & 3244064) != 0) {
                        if (yVar != null) {
                            cVarN4 = yVar.n4();
                        } else {
                            cVarN4 = null;
                        }
                        if ((j14 & 3145760) != 0) {
                            if (cVarN4 != null) {
                                observableField2 = cVarN4.f41654l;
                            } else {
                                observableField2 = null;
                            }
                            R(5, observableField2);
                            if (observableField2 != null) {
                                f9 = (Float) observableField2.e();
                            } else {
                                f9 = null;
                            }
                            fD3 = z.D(f9);
                        } else {
                            fD3 = 0.0f;
                        }
                        if ((j14 & j5) != 0) {
                            if (cVarN4 != null) {
                                observableBoolean4 = cVarN4.n;
                                observableField = cVarN4.f41650h;
                            } else {
                                observableField = null;
                                observableBoolean4 = null;
                            }
                            i5 = i5;
                            R(15, observableBoolean4);
                            R(16, observableField);
                            if (observableBoolean4 != null) {
                                z30 = observableBoolean4.b;
                            } else {
                                z30 = false;
                            }
                            if (observableField != null) {
                                f8 = (Float) observableField.e();
                            } else {
                                f8 = null;
                            }
                            fD4 = z.D(f8);
                            fD4 = fD3;
                        } else {
                            fD4 = fD3;
                        }
                        if ((j14 & 3276800) != 0) {
                            if (yVar != null) {
                                observableInt2 = yVar.W3;
                            } else {
                                observableInt2 = null;
                            }
                            f7 = fD4;
                            R(17, observableInt2);
                            if (observableInt2 != null) {
                            }
                            j15 = j14 & 3932161;
                            i6 = i8;
                            if (j15 != 0) {
                                if (yVar != null) {
                                    observableBoolean3 = yVar.S3;
                                } else {
                                    observableBoolean3 = null;
                                }
                                z31 = z30;
                                R(19, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z33 = observableBoolean3.b;
                                } else {
                                    z33 = false;
                                }
                                if (j15 != 0) {
                                    if (z33) {
                                        j18 = j14 | j3;
                                    } else {
                                        j18 = j14 | 268435456;
                                    }
                                    z32 = z33;
                                    j16 = j18;
                                } else {
                                    z32 = z33;
                                    j16 = j14;
                                }
                            } else {
                                z31 = z30;
                                j16 = j14;
                                z32 = false;
                            }
                            if ((j16 & 3146752) != 0) {
                                if (yVar != null) {
                                    long j216 = j16;
                                    iVarS4 = yVar.S4();
                                    j17 = j216;
                                } else {
                                    j17 = j16;
                                    iVarS4 = null;
                                }
                                if (iVarS4 != null) {
                                    observableInt = iVarS4.L;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    z4 = z32;
                                    i2 = i6;
                                    f5 = fD4;
                                    z3 = z26;
                                    f4 = fD2;
                                    w0Var = w0Var2;
                                    f2 = fD;
                                    cVar = cVarN4;
                                    z = z28;
                                    z5 = z25;
                                    z2 = z29;
                                    i3 = i5;
                                    j6 = j17;
                                    str2 = str5;
                                    aVar = aVar2;
                                    mVar = mVar4;
                                    mVar2 = mVar3;
                                    str3 = str6;
                                    i4 = observableInt.b;
                                    str = str4;
                                    f3 = f7;
                                    z6 = z31;
                                }
                            } else {
                                j17 = j16;
                            }
                            z4 = z32;
                            i2 = i6;
                            f5 = fD4;
                            z3 = z26;
                            f4 = fD2;
                            w0Var = w0Var2;
                            f2 = fD;
                            cVar = cVarN4;
                            z = z28;
                            z5 = z25;
                            z2 = z29;
                            i3 = i5;
                            j6 = j17;
                            str = str4;
                            str2 = str5;
                            aVar = aVar2;
                            mVar = mVar4;
                            f3 = f7;
                            z6 = z31;
                            mVar2 = mVar3;
                            str3 = str6;
                            i4 = 0;
                        } else {
                            f7 = fD4;
                        }
                        j15 = j14 & 3932161;
                        i6 = i8;
                        if (j15 != 0) {
                            if (yVar != null) {
                                observableBoolean3 = yVar.S3;
                            } else {
                                observableBoolean3 = null;
                            }
                            z31 = z30;
                            R(19, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z33 = observableBoolean3.b;
                            } else {
                                z33 = false;
                            }
                            if (j15 != 0) {
                                if (z33) {
                                    j18 = j14 | j3;
                                } else {
                                    j18 = j14 | 268435456;
                                }
                                z32 = z33;
                                j16 = j18;
                            } else {
                                z32 = z33;
                                j16 = j14;
                            }
                        } else {
                            z31 = z30;
                            j16 = j14;
                            z32 = false;
                        }
                        if ((j16 & 3146752) != 0) {
                            if (yVar != null) {
                                long j217 = j16;
                                iVarS4 = yVar.S4();
                                j17 = j217;
                            } else {
                                j17 = j16;
                                iVarS4 = null;
                            }
                            if (iVarS4 != null) {
                                observableInt = iVarS4.L;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                z4 = z32;
                                i2 = i6;
                                f5 = fD4;
                                z3 = z26;
                                f4 = fD2;
                                w0Var = w0Var2;
                                f2 = fD;
                                cVar = cVarN4;
                                z = z28;
                                z5 = z25;
                                z2 = z29;
                                i3 = i5;
                                j6 = j17;
                                str2 = str5;
                                aVar = aVar2;
                                mVar = mVar4;
                                mVar2 = mVar3;
                                str3 = str6;
                                i4 = observableInt.b;
                                str = str4;
                                f3 = f7;
                                z6 = z31;
                            }
                        } else {
                            j17 = j16;
                        }
                        z4 = z32;
                        i2 = i6;
                        f5 = fD4;
                        z3 = z26;
                        f4 = fD2;
                        w0Var = w0Var2;
                        f2 = fD;
                        cVar = cVarN4;
                        z = z28;
                        z5 = z25;
                        z2 = z29;
                        i3 = i5;
                        j6 = j17;
                        str = str4;
                        str2 = str5;
                        aVar = aVar2;
                        mVar = mVar4;
                        f3 = f7;
                        z6 = z31;
                        mVar2 = mVar3;
                        str3 = str6;
                        i4 = 0;
                    } else {
                        z29 = z29;
                        str6 = str6;
                        cVarN4 = null;
                    }
                    z30 = false;
                    if ((j14 & 3276800) != 0) {
                        if (yVar != null) {
                            observableInt2 = yVar.W3;
                        } else {
                            observableInt2 = null;
                        }
                        f7 = fD4;
                        R(17, observableInt2);
                        if (observableInt2 != null) {
                        }
                        j15 = j14 & 3932161;
                        i6 = i8;
                        if (j15 != 0) {
                            if (yVar != null) {
                                observableBoolean3 = yVar.S3;
                            } else {
                                observableBoolean3 = null;
                            }
                            z31 = z30;
                            R(19, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z33 = observableBoolean3.b;
                            } else {
                                z33 = false;
                            }
                            if (j15 != 0) {
                                if (z33) {
                                    j18 = j14 | j3;
                                } else {
                                    j18 = j14 | 268435456;
                                }
                                z32 = z33;
                                j16 = j18;
                            } else {
                                z32 = z33;
                                j16 = j14;
                            }
                        } else {
                            z31 = z30;
                            j16 = j14;
                            z32 = false;
                        }
                        if ((j16 & 3146752) != 0) {
                            if (yVar != null) {
                                long j218 = j16;
                                iVarS4 = yVar.S4();
                                j17 = j218;
                            } else {
                                j17 = j16;
                                iVarS4 = null;
                            }
                            if (iVarS4 != null) {
                                observableInt = iVarS4.L;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                z4 = z32;
                                i2 = i6;
                                f5 = fD4;
                                z3 = z26;
                                f4 = fD2;
                                w0Var = w0Var2;
                                f2 = fD;
                                cVar = cVarN4;
                                z = z28;
                                z5 = z25;
                                z2 = z29;
                                i3 = i5;
                                j6 = j17;
                                str2 = str5;
                                aVar = aVar2;
                                mVar = mVar4;
                                mVar2 = mVar3;
                                str3 = str6;
                                i4 = observableInt.b;
                                str = str4;
                                f3 = f7;
                                z6 = z31;
                            }
                        } else {
                            j17 = j16;
                        }
                        z4 = z32;
                        i2 = i6;
                        f5 = fD4;
                        z3 = z26;
                        f4 = fD2;
                        w0Var = w0Var2;
                        f2 = fD;
                        cVar = cVarN4;
                        z = z28;
                        z5 = z25;
                        z2 = z29;
                        i3 = i5;
                        j6 = j17;
                        str = str4;
                        str2 = str5;
                        aVar = aVar2;
                        mVar = mVar4;
                        f3 = f7;
                        z6 = z31;
                        mVar2 = mVar3;
                        str3 = str6;
                        i4 = 0;
                    } else {
                        f7 = fD4;
                    }
                    j15 = j14 & 3932161;
                    i6 = i8;
                    if (j15 != 0) {
                        if (yVar != null) {
                            observableBoolean3 = yVar.S3;
                        } else {
                            observableBoolean3 = null;
                        }
                        z31 = z30;
                        R(19, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z33 = observableBoolean3.b;
                        } else {
                            z33 = false;
                        }
                        if (j15 != 0) {
                            if (z33) {
                                j18 = j14 | j3;
                            } else {
                                j18 = j14 | 268435456;
                            }
                            z32 = z33;
                            j16 = j18;
                        } else {
                            z32 = z33;
                            j16 = j14;
                        }
                    } else {
                        z31 = z30;
                        j16 = j14;
                        z32 = false;
                    }
                    if ((j16 & 3146752) != 0) {
                        if (yVar != null) {
                            long j219 = j16;
                            iVarS4 = yVar.S4();
                            j17 = j219;
                        } else {
                            j17 = j16;
                            iVarS4 = null;
                        }
                        if (iVarS4 != null) {
                            observableInt = iVarS4.L;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            z4 = z32;
                            i2 = i6;
                            f5 = fD4;
                            z3 = z26;
                            f4 = fD2;
                            w0Var = w0Var2;
                            f2 = fD;
                            cVar = cVarN4;
                            z = z28;
                            z5 = z25;
                            z2 = z29;
                            i3 = i5;
                            j6 = j17;
                            str2 = str5;
                            aVar = aVar2;
                            mVar = mVar4;
                            mVar2 = mVar3;
                            str3 = str6;
                            i4 = observableInt.b;
                            str = str4;
                            f3 = f7;
                            z6 = z31;
                        }
                    } else {
                        j17 = j16;
                    }
                    z4 = z32;
                    i2 = i6;
                    f5 = fD4;
                    z3 = z26;
                    f4 = fD2;
                    w0Var = w0Var2;
                    f2 = fD;
                    cVar = cVarN4;
                    z = z28;
                    z5 = z25;
                    z2 = z29;
                    i3 = i5;
                    j6 = j17;
                    str = str4;
                    str2 = str5;
                    aVar = aVar2;
                    mVar = mVar4;
                    f3 = f7;
                    z6 = z31;
                    mVar2 = mVar3;
                    str3 = str6;
                    i4 = 0;
                } else {
                    z28 = z27;
                }
                if ((j14 & 3244064) != 0) {
                    if (yVar != null) {
                        cVarN4 = yVar.n4();
                    } else {
                        cVarN4 = null;
                    }
                    if ((j14 & 3145760) != 0) {
                        if (cVarN4 != null) {
                            observableField2 = cVarN4.f41654l;
                        } else {
                            observableField2 = null;
                        }
                        R(5, observableField2);
                        if (observableField2 != null) {
                            f9 = (Float) observableField2.e();
                        } else {
                            f9 = null;
                        }
                        fD3 = z.D(f9);
                    } else {
                        fD3 = 0.0f;
                    }
                    if ((j14 & j5) != 0) {
                        if (cVarN4 != null) {
                            observableBoolean4 = cVarN4.n;
                            observableField = cVarN4.f41650h;
                        } else {
                            observableField = null;
                            observableBoolean4 = null;
                        }
                        i5 = i5;
                        R(15, observableBoolean4);
                        R(16, observableField);
                        if (observableBoolean4 != null) {
                            z30 = observableBoolean4.b;
                        } else {
                            z30 = false;
                        }
                        if (observableField != null) {
                            f8 = (Float) observableField.e();
                        } else {
                            f8 = null;
                        }
                        fD4 = z.D(f8);
                        fD4 = fD3;
                    } else {
                        fD4 = fD3;
                    }
                    if ((j14 & 3276800) != 0) {
                        if (yVar != null) {
                            observableInt2 = yVar.W3;
                        } else {
                            observableInt2 = null;
                        }
                        f7 = fD4;
                        R(17, observableInt2);
                        if (observableInt2 != null) {
                        }
                        j15 = j14 & 3932161;
                        i6 = i8;
                        if (j15 != 0) {
                            if (yVar != null) {
                                observableBoolean3 = yVar.S3;
                            } else {
                                observableBoolean3 = null;
                            }
                            z31 = z30;
                            R(19, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z33 = observableBoolean3.b;
                            } else {
                                z33 = false;
                            }
                            if (j15 != 0) {
                                if (z33) {
                                    j18 = j14 | j3;
                                } else {
                                    j18 = j14 | 268435456;
                                }
                                z32 = z33;
                                j16 = j18;
                            } else {
                                z32 = z33;
                                j16 = j14;
                            }
                        } else {
                            z31 = z30;
                            j16 = j14;
                            z32 = false;
                        }
                        if ((j16 & 3146752) != 0) {
                            if (yVar != null) {
                                long j2110 = j16;
                                iVarS4 = yVar.S4();
                                j17 = j2110;
                            } else {
                                j17 = j16;
                                iVarS4 = null;
                            }
                            if (iVarS4 != null) {
                                observableInt = iVarS4.L;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                z4 = z32;
                                i2 = i6;
                                f5 = fD4;
                                z3 = z26;
                                f4 = fD2;
                                w0Var = w0Var2;
                                f2 = fD;
                                cVar = cVarN4;
                                z = z28;
                                z5 = z25;
                                z2 = z29;
                                i3 = i5;
                                j6 = j17;
                                str2 = str5;
                                aVar = aVar2;
                                mVar = mVar4;
                                mVar2 = mVar3;
                                str3 = str6;
                                i4 = observableInt.b;
                                str = str4;
                                f3 = f7;
                                z6 = z31;
                            }
                        } else {
                            j17 = j16;
                        }
                        z4 = z32;
                        i2 = i6;
                        f5 = fD4;
                        z3 = z26;
                        f4 = fD2;
                        w0Var = w0Var2;
                        f2 = fD;
                        cVar = cVarN4;
                        z = z28;
                        z5 = z25;
                        z2 = z29;
                        i3 = i5;
                        j6 = j17;
                        str = str4;
                        str2 = str5;
                        aVar = aVar2;
                        mVar = mVar4;
                        f3 = f7;
                        z6 = z31;
                        mVar2 = mVar3;
                        str3 = str6;
                        i4 = 0;
                    } else {
                        f7 = fD4;
                    }
                    j15 = j14 & 3932161;
                    i6 = i8;
                    if (j15 != 0) {
                        if (yVar != null) {
                            observableBoolean3 = yVar.S3;
                        } else {
                            observableBoolean3 = null;
                        }
                        z31 = z30;
                        R(19, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z33 = observableBoolean3.b;
                        } else {
                            z33 = false;
                        }
                        if (j15 != 0) {
                            if (z33) {
                                j18 = j14 | j3;
                            } else {
                                j18 = j14 | 268435456;
                            }
                            z32 = z33;
                            j16 = j18;
                        } else {
                            z32 = z33;
                            j16 = j14;
                        }
                    } else {
                        z31 = z30;
                        j16 = j14;
                        z32 = false;
                    }
                    if ((j16 & 3146752) != 0) {
                        if (yVar != null) {
                            long j2111 = j16;
                            iVarS4 = yVar.S4();
                            j17 = j2111;
                        } else {
                            j17 = j16;
                            iVarS4 = null;
                        }
                        if (iVarS4 != null) {
                            observableInt = iVarS4.L;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            z4 = z32;
                            i2 = i6;
                            f5 = fD4;
                            z3 = z26;
                            f4 = fD2;
                            w0Var = w0Var2;
                            f2 = fD;
                            cVar = cVarN4;
                            z = z28;
                            z5 = z25;
                            z2 = z29;
                            i3 = i5;
                            j6 = j17;
                            str2 = str5;
                            aVar = aVar2;
                            mVar = mVar4;
                            mVar2 = mVar3;
                            str3 = str6;
                            i4 = observableInt.b;
                            str = str4;
                            f3 = f7;
                            z6 = z31;
                        }
                    } else {
                        j17 = j16;
                    }
                    z4 = z32;
                    i2 = i6;
                    f5 = fD4;
                    z3 = z26;
                    f4 = fD2;
                    w0Var = w0Var2;
                    f2 = fD;
                    cVar = cVarN4;
                    z = z28;
                    z5 = z25;
                    z2 = z29;
                    i3 = i5;
                    j6 = j17;
                    str = str4;
                    str2 = str5;
                    aVar = aVar2;
                    mVar = mVar4;
                    f3 = f7;
                    z6 = z31;
                    mVar2 = mVar3;
                    str3 = str6;
                    i4 = 0;
                } else {
                    z29 = z29;
                    str6 = str6;
                    cVarN4 = null;
                }
                z30 = false;
                if ((j14 & 3276800) != 0) {
                    if (yVar != null) {
                        observableInt2 = yVar.W3;
                    } else {
                        observableInt2 = null;
                    }
                    f7 = fD4;
                    R(17, observableInt2);
                    if (observableInt2 != null) {
                    }
                    j15 = j14 & 3932161;
                    i6 = i8;
                    if (j15 != 0) {
                        if (yVar != null) {
                            observableBoolean3 = yVar.S3;
                        } else {
                            observableBoolean3 = null;
                        }
                        z31 = z30;
                        R(19, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z33 = observableBoolean3.b;
                        } else {
                            z33 = false;
                        }
                        if (j15 != 0) {
                            if (z33) {
                                j18 = j14 | j3;
                            } else {
                                j18 = j14 | 268435456;
                            }
                            z32 = z33;
                            j16 = j18;
                        } else {
                            z32 = z33;
                            j16 = j14;
                        }
                    } else {
                        z31 = z30;
                        j16 = j14;
                        z32 = false;
                    }
                    if ((j16 & 3146752) != 0) {
                        if (yVar != null) {
                            long j2112 = j16;
                            iVarS4 = yVar.S4();
                            j17 = j2112;
                        } else {
                            j17 = j16;
                            iVarS4 = null;
                        }
                        if (iVarS4 != null) {
                            observableInt = iVarS4.L;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            z4 = z32;
                            i2 = i6;
                            f5 = fD4;
                            z3 = z26;
                            f4 = fD2;
                            w0Var = w0Var2;
                            f2 = fD;
                            cVar = cVarN4;
                            z = z28;
                            z5 = z25;
                            z2 = z29;
                            i3 = i5;
                            j6 = j17;
                            str2 = str5;
                            aVar = aVar2;
                            mVar = mVar4;
                            mVar2 = mVar3;
                            str3 = str6;
                            i4 = observableInt.b;
                            str = str4;
                            f3 = f7;
                            z6 = z31;
                        }
                    } else {
                        j17 = j16;
                    }
                    z4 = z32;
                    i2 = i6;
                    f5 = fD4;
                    z3 = z26;
                    f4 = fD2;
                    w0Var = w0Var2;
                    f2 = fD;
                    cVar = cVarN4;
                    z = z28;
                    z5 = z25;
                    z2 = z29;
                    i3 = i5;
                    j6 = j17;
                    str = str4;
                    str2 = str5;
                    aVar = aVar2;
                    mVar = mVar4;
                    f3 = f7;
                    z6 = z31;
                    mVar2 = mVar3;
                    str3 = str6;
                    i4 = 0;
                } else {
                    f7 = fD4;
                }
                j15 = j14 & 3932161;
                i6 = i8;
                if (j15 != 0) {
                    if (yVar != null) {
                        observableBoolean3 = yVar.S3;
                    } else {
                        observableBoolean3 = null;
                    }
                    z31 = z30;
                    R(19, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z33 = observableBoolean3.b;
                    } else {
                        z33 = false;
                    }
                    if (j15 != 0) {
                        if (z33) {
                            j18 = j14 | j3;
                        } else {
                            j18 = j14 | 268435456;
                        }
                        z32 = z33;
                        j16 = j18;
                    } else {
                        z32 = z33;
                        j16 = j14;
                    }
                } else {
                    z31 = z30;
                    j16 = j14;
                    z32 = false;
                }
                if ((j16 & 3146752) != 0) {
                    if (yVar != null) {
                        long j2113 = j16;
                        iVarS4 = yVar.S4();
                        j17 = j2113;
                    } else {
                        j17 = j16;
                        iVarS4 = null;
                    }
                    if (iVarS4 != null) {
                        observableInt = iVarS4.L;
                    } else {
                        observableInt = null;
                    }
                    R(10, observableInt);
                    if (observableInt != null) {
                        z4 = z32;
                        i2 = i6;
                        f5 = fD4;
                        z3 = z26;
                        f4 = fD2;
                        w0Var = w0Var2;
                        f2 = fD;
                        cVar = cVarN4;
                        z = z28;
                        z5 = z25;
                        z2 = z29;
                        i3 = i5;
                        j6 = j17;
                        str2 = str5;
                        aVar = aVar2;
                        mVar = mVar4;
                        mVar2 = mVar3;
                        str3 = str6;
                        i4 = observableInt.b;
                        str = str4;
                        f3 = f7;
                        z6 = z31;
                    }
                } else {
                    j17 = j16;
                }
                z4 = z32;
                i2 = i6;
                f5 = fD4;
                z3 = z26;
                f4 = fD2;
                w0Var = w0Var2;
                f2 = fD;
                cVar = cVarN4;
                z = z28;
                z5 = z25;
                z2 = z29;
                i3 = i5;
                j6 = j17;
                str = str4;
                str2 = str5;
                aVar = aVar2;
                mVar = mVar4;
                f3 = f7;
                z6 = z31;
                mVar2 = mVar3;
                str3 = str6;
                i4 = 0;
            } else {
                j14 = j2;
            }
            if ((j14 & 3162112) == 0) {
                str6 = null;
            } else {
                if (yVar != null) {
                    observableField3 = yVar.M5;
                } else {
                    observableField3 = null;
                }
                R(14, observableField3);
                if (observableField3 != null) {
                    str6 = (String) observableField3.e();
                } else {
                    str6 = null;
                }
            }
            if ((j14 & 3145730) != 0) {
                if (yVar != null) {
                    bVarT4 = yVar.T4();
                } else {
                    bVarT4 = null;
                }
                if (bVarT4 != null) {
                    observableBoolean5 = bVarT4.f85332a.f85095a;
                } else {
                    observableBoolean5 = null;
                }
                z28 = z27;
                R(1, observableBoolean5);
                if (observableBoolean5 != null) {
                }
                if ((j14 & 3244064) != 0) {
                    if (yVar != null) {
                        cVarN4 = yVar.n4();
                    } else {
                        cVarN4 = null;
                    }
                    if ((j14 & 3145760) != 0) {
                        if (cVarN4 != null) {
                            observableField2 = cVarN4.f41654l;
                        } else {
                            observableField2 = null;
                        }
                        R(5, observableField2);
                        if (observableField2 != null) {
                            f9 = (Float) observableField2.e();
                        } else {
                            f9 = null;
                        }
                        fD3 = z.D(f9);
                    } else {
                        fD3 = 0.0f;
                    }
                    if ((j14 & j5) != 0) {
                        if (cVarN4 != null) {
                            observableBoolean4 = cVarN4.n;
                            observableField = cVarN4.f41650h;
                        } else {
                            observableField = null;
                            observableBoolean4 = null;
                        }
                        i5 = i5;
                        R(15, observableBoolean4);
                        R(16, observableField);
                        if (observableBoolean4 != null) {
                            z30 = observableBoolean4.b;
                        } else {
                            z30 = false;
                        }
                        if (observableField != null) {
                            f8 = (Float) observableField.e();
                        } else {
                            f8 = null;
                        }
                        fD4 = z.D(f8);
                        fD4 = fD3;
                    } else {
                        fD4 = fD3;
                    }
                    if ((j14 & 3276800) != 0) {
                        if (yVar != null) {
                            observableInt2 = yVar.W3;
                        } else {
                            observableInt2 = null;
                        }
                        f7 = fD4;
                        R(17, observableInt2);
                        if (observableInt2 != null) {
                        }
                        j15 = j14 & 3932161;
                        i6 = i8;
                        if (j15 != 0) {
                            if (yVar != null) {
                                observableBoolean3 = yVar.S3;
                            } else {
                                observableBoolean3 = null;
                            }
                            z31 = z30;
                            R(19, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z33 = observableBoolean3.b;
                            } else {
                                z33 = false;
                            }
                            if (j15 != 0) {
                                if (z33) {
                                    j18 = j14 | j3;
                                } else {
                                    j18 = j14 | 268435456;
                                }
                                z32 = z33;
                                j16 = j18;
                            } else {
                                z32 = z33;
                                j16 = j14;
                            }
                        } else {
                            z31 = z30;
                            j16 = j14;
                            z32 = false;
                        }
                        if ((j16 & 3146752) != 0) {
                            if (yVar != null) {
                                long j2114 = j16;
                                iVarS4 = yVar.S4();
                                j17 = j2114;
                            } else {
                                j17 = j16;
                                iVarS4 = null;
                            }
                            if (iVarS4 != null) {
                                observableInt = iVarS4.L;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                z4 = z32;
                                i2 = i6;
                                f5 = fD4;
                                z3 = z26;
                                f4 = fD2;
                                w0Var = w0Var2;
                                f2 = fD;
                                cVar = cVarN4;
                                z = z28;
                                z5 = z25;
                                z2 = z29;
                                i3 = i5;
                                j6 = j17;
                                str2 = str5;
                                aVar = aVar2;
                                mVar = mVar4;
                                mVar2 = mVar3;
                                str3 = str6;
                                i4 = observableInt.b;
                                str = str4;
                                f3 = f7;
                                z6 = z31;
                            }
                        } else {
                            j17 = j16;
                        }
                        z4 = z32;
                        i2 = i6;
                        f5 = fD4;
                        z3 = z26;
                        f4 = fD2;
                        w0Var = w0Var2;
                        f2 = fD;
                        cVar = cVarN4;
                        z = z28;
                        z5 = z25;
                        z2 = z29;
                        i3 = i5;
                        j6 = j17;
                        str = str4;
                        str2 = str5;
                        aVar = aVar2;
                        mVar = mVar4;
                        f3 = f7;
                        z6 = z31;
                        mVar2 = mVar3;
                        str3 = str6;
                        i4 = 0;
                    } else {
                        f7 = fD4;
                    }
                    j15 = j14 & 3932161;
                    i6 = i8;
                    if (j15 != 0) {
                        if (yVar != null) {
                            observableBoolean3 = yVar.S3;
                        } else {
                            observableBoolean3 = null;
                        }
                        z31 = z30;
                        R(19, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z33 = observableBoolean3.b;
                        } else {
                            z33 = false;
                        }
                        if (j15 != 0) {
                            if (z33) {
                                j18 = j14 | j3;
                            } else {
                                j18 = j14 | 268435456;
                            }
                            z32 = z33;
                            j16 = j18;
                        } else {
                            z32 = z33;
                            j16 = j14;
                        }
                    } else {
                        z31 = z30;
                        j16 = j14;
                        z32 = false;
                    }
                    if ((j16 & 3146752) != 0) {
                        if (yVar != null) {
                            long j2115 = j16;
                            iVarS4 = yVar.S4();
                            j17 = j2115;
                        } else {
                            j17 = j16;
                            iVarS4 = null;
                        }
                        if (iVarS4 != null) {
                            observableInt = iVarS4.L;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            z4 = z32;
                            i2 = i6;
                            f5 = fD4;
                            z3 = z26;
                            f4 = fD2;
                            w0Var = w0Var2;
                            f2 = fD;
                            cVar = cVarN4;
                            z = z28;
                            z5 = z25;
                            z2 = z29;
                            i3 = i5;
                            j6 = j17;
                            str2 = str5;
                            aVar = aVar2;
                            mVar = mVar4;
                            mVar2 = mVar3;
                            str3 = str6;
                            i4 = observableInt.b;
                            str = str4;
                            f3 = f7;
                            z6 = z31;
                        }
                    } else {
                        j17 = j16;
                    }
                    z4 = z32;
                    i2 = i6;
                    f5 = fD4;
                    z3 = z26;
                    f4 = fD2;
                    w0Var = w0Var2;
                    f2 = fD;
                    cVar = cVarN4;
                    z = z28;
                    z5 = z25;
                    z2 = z29;
                    i3 = i5;
                    j6 = j17;
                    str = str4;
                    str2 = str5;
                    aVar = aVar2;
                    mVar = mVar4;
                    f3 = f7;
                    z6 = z31;
                    mVar2 = mVar3;
                    str3 = str6;
                    i4 = 0;
                } else {
                    z29 = z29;
                    str6 = str6;
                    cVarN4 = null;
                }
                z30 = false;
                if ((j14 & 3276800) != 0) {
                    if (yVar != null) {
                        observableInt2 = yVar.W3;
                    } else {
                        observableInt2 = null;
                    }
                    f7 = fD4;
                    R(17, observableInt2);
                    if (observableInt2 != null) {
                    }
                    j15 = j14 & 3932161;
                    i6 = i8;
                    if (j15 != 0) {
                        if (yVar != null) {
                            observableBoolean3 = yVar.S3;
                        } else {
                            observableBoolean3 = null;
                        }
                        z31 = z30;
                        R(19, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z33 = observableBoolean3.b;
                        } else {
                            z33 = false;
                        }
                        if (j15 != 0) {
                            if (z33) {
                                j18 = j14 | j3;
                            } else {
                                j18 = j14 | 268435456;
                            }
                            z32 = z33;
                            j16 = j18;
                        } else {
                            z32 = z33;
                            j16 = j14;
                        }
                    } else {
                        z31 = z30;
                        j16 = j14;
                        z32 = false;
                    }
                    if ((j16 & 3146752) != 0) {
                        if (yVar != null) {
                            long j2116 = j16;
                            iVarS4 = yVar.S4();
                            j17 = j2116;
                        } else {
                            j17 = j16;
                            iVarS4 = null;
                        }
                        if (iVarS4 != null) {
                            observableInt = iVarS4.L;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            z4 = z32;
                            i2 = i6;
                            f5 = fD4;
                            z3 = z26;
                            f4 = fD2;
                            w0Var = w0Var2;
                            f2 = fD;
                            cVar = cVarN4;
                            z = z28;
                            z5 = z25;
                            z2 = z29;
                            i3 = i5;
                            j6 = j17;
                            str2 = str5;
                            aVar = aVar2;
                            mVar = mVar4;
                            mVar2 = mVar3;
                            str3 = str6;
                            i4 = observableInt.b;
                            str = str4;
                            f3 = f7;
                            z6 = z31;
                        }
                    } else {
                        j17 = j16;
                    }
                    z4 = z32;
                    i2 = i6;
                    f5 = fD4;
                    z3 = z26;
                    f4 = fD2;
                    w0Var = w0Var2;
                    f2 = fD;
                    cVar = cVarN4;
                    z = z28;
                    z5 = z25;
                    z2 = z29;
                    i3 = i5;
                    j6 = j17;
                    str = str4;
                    str2 = str5;
                    aVar = aVar2;
                    mVar = mVar4;
                    f3 = f7;
                    z6 = z31;
                    mVar2 = mVar3;
                    str3 = str6;
                    i4 = 0;
                } else {
                    f7 = fD4;
                }
                j15 = j14 & 3932161;
                i6 = i8;
                if (j15 != 0) {
                    if (yVar != null) {
                        observableBoolean3 = yVar.S3;
                    } else {
                        observableBoolean3 = null;
                    }
                    z31 = z30;
                    R(19, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z33 = observableBoolean3.b;
                    } else {
                        z33 = false;
                    }
                    if (j15 != 0) {
                        if (z33) {
                            j18 = j14 | j3;
                        } else {
                            j18 = j14 | 268435456;
                        }
                        z32 = z33;
                        j16 = j18;
                    } else {
                        z32 = z33;
                        j16 = j14;
                    }
                } else {
                    z31 = z30;
                    j16 = j14;
                    z32 = false;
                }
                if ((j16 & 3146752) != 0) {
                    if (yVar != null) {
                        long j2117 = j16;
                        iVarS4 = yVar.S4();
                        j17 = j2117;
                    } else {
                        j17 = j16;
                        iVarS4 = null;
                    }
                    if (iVarS4 != null) {
                        observableInt = iVarS4.L;
                    } else {
                        observableInt = null;
                    }
                    R(10, observableInt);
                    if (observableInt != null) {
                        z4 = z32;
                        i2 = i6;
                        f5 = fD4;
                        z3 = z26;
                        f4 = fD2;
                        w0Var = w0Var2;
                        f2 = fD;
                        cVar = cVarN4;
                        z = z28;
                        z5 = z25;
                        z2 = z29;
                        i3 = i5;
                        j6 = j17;
                        str2 = str5;
                        aVar = aVar2;
                        mVar = mVar4;
                        mVar2 = mVar3;
                        str3 = str6;
                        i4 = observableInt.b;
                        str = str4;
                        f3 = f7;
                        z6 = z31;
                    }
                } else {
                    j17 = j16;
                }
                z4 = z32;
                i2 = i6;
                f5 = fD4;
                z3 = z26;
                f4 = fD2;
                w0Var = w0Var2;
                f2 = fD;
                cVar = cVarN4;
                z = z28;
                z5 = z25;
                z2 = z29;
                i3 = i5;
                j6 = j17;
                str = str4;
                str2 = str5;
                aVar = aVar2;
                mVar = mVar4;
                f3 = f7;
                z6 = z31;
                mVar2 = mVar3;
                str3 = str6;
                i4 = 0;
            } else {
                z28 = z27;
            }
            if ((j14 & 3244064) != 0) {
                if (yVar != null) {
                    cVarN4 = yVar.n4();
                } else {
                    cVarN4 = null;
                }
                if ((j14 & 3145760) != 0) {
                    if (cVarN4 != null) {
                        observableField2 = cVarN4.f41654l;
                    } else {
                        observableField2 = null;
                    }
                    R(5, observableField2);
                    if (observableField2 != null) {
                        f9 = (Float) observableField2.e();
                    } else {
                        f9 = null;
                    }
                    fD3 = z.D(f9);
                } else {
                    fD3 = 0.0f;
                }
                if ((j14 & j5) != 0) {
                    if (cVarN4 != null) {
                        observableBoolean4 = cVarN4.n;
                        observableField = cVarN4.f41650h;
                    } else {
                        observableField = null;
                        observableBoolean4 = null;
                    }
                    i5 = i5;
                    R(15, observableBoolean4);
                    R(16, observableField);
                    if (observableBoolean4 != null) {
                        z30 = observableBoolean4.b;
                    } else {
                        z30 = false;
                    }
                    if (observableField != null) {
                        f8 = (Float) observableField.e();
                    } else {
                        f8 = null;
                    }
                    fD4 = z.D(f8);
                    fD4 = fD3;
                } else {
                    fD4 = fD3;
                }
                if ((j14 & 3276800) != 0) {
                    if (yVar != null) {
                        observableInt2 = yVar.W3;
                    } else {
                        observableInt2 = null;
                    }
                    f7 = fD4;
                    R(17, observableInt2);
                    if (observableInt2 != null) {
                    }
                    j15 = j14 & 3932161;
                    i6 = i8;
                    if (j15 != 0) {
                        if (yVar != null) {
                            observableBoolean3 = yVar.S3;
                        } else {
                            observableBoolean3 = null;
                        }
                        z31 = z30;
                        R(19, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z33 = observableBoolean3.b;
                        } else {
                            z33 = false;
                        }
                        if (j15 != 0) {
                            if (z33) {
                                j18 = j14 | j3;
                            } else {
                                j18 = j14 | 268435456;
                            }
                            z32 = z33;
                            j16 = j18;
                        } else {
                            z32 = z33;
                            j16 = j14;
                        }
                    } else {
                        z31 = z30;
                        j16 = j14;
                        z32 = false;
                    }
                    if ((j16 & 3146752) != 0) {
                        if (yVar != null) {
                            long j2118 = j16;
                            iVarS4 = yVar.S4();
                            j17 = j2118;
                        } else {
                            j17 = j16;
                            iVarS4 = null;
                        }
                        if (iVarS4 != null) {
                            observableInt = iVarS4.L;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            z4 = z32;
                            i2 = i6;
                            f5 = fD4;
                            z3 = z26;
                            f4 = fD2;
                            w0Var = w0Var2;
                            f2 = fD;
                            cVar = cVarN4;
                            z = z28;
                            z5 = z25;
                            z2 = z29;
                            i3 = i5;
                            j6 = j17;
                            str2 = str5;
                            aVar = aVar2;
                            mVar = mVar4;
                            mVar2 = mVar3;
                            str3 = str6;
                            i4 = observableInt.b;
                            str = str4;
                            f3 = f7;
                            z6 = z31;
                        }
                    } else {
                        j17 = j16;
                    }
                    z4 = z32;
                    i2 = i6;
                    f5 = fD4;
                    z3 = z26;
                    f4 = fD2;
                    w0Var = w0Var2;
                    f2 = fD;
                    cVar = cVarN4;
                    z = z28;
                    z5 = z25;
                    z2 = z29;
                    i3 = i5;
                    j6 = j17;
                    str = str4;
                    str2 = str5;
                    aVar = aVar2;
                    mVar = mVar4;
                    f3 = f7;
                    z6 = z31;
                    mVar2 = mVar3;
                    str3 = str6;
                    i4 = 0;
                } else {
                    f7 = fD4;
                }
                j15 = j14 & 3932161;
                i6 = i8;
                if (j15 != 0) {
                    if (yVar != null) {
                        observableBoolean3 = yVar.S3;
                    } else {
                        observableBoolean3 = null;
                    }
                    z31 = z30;
                    R(19, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z33 = observableBoolean3.b;
                    } else {
                        z33 = false;
                    }
                    if (j15 != 0) {
                        if (z33) {
                            j18 = j14 | j3;
                        } else {
                            j18 = j14 | 268435456;
                        }
                        z32 = z33;
                        j16 = j18;
                    } else {
                        z32 = z33;
                        j16 = j14;
                    }
                } else {
                    z31 = z30;
                    j16 = j14;
                    z32 = false;
                }
                if ((j16 & 3146752) != 0) {
                    if (yVar != null) {
                        long j2119 = j16;
                        iVarS4 = yVar.S4();
                        j17 = j2119;
                    } else {
                        j17 = j16;
                        iVarS4 = null;
                    }
                    if (iVarS4 != null) {
                        observableInt = iVarS4.L;
                    } else {
                        observableInt = null;
                    }
                    R(10, observableInt);
                    if (observableInt != null) {
                        z4 = z32;
                        i2 = i6;
                        f5 = fD4;
                        z3 = z26;
                        f4 = fD2;
                        w0Var = w0Var2;
                        f2 = fD;
                        cVar = cVarN4;
                        z = z28;
                        z5 = z25;
                        z2 = z29;
                        i3 = i5;
                        j6 = j17;
                        str2 = str5;
                        aVar = aVar2;
                        mVar = mVar4;
                        mVar2 = mVar3;
                        str3 = str6;
                        i4 = observableInt.b;
                        str = str4;
                        f3 = f7;
                        z6 = z31;
                    }
                } else {
                    j17 = j16;
                }
                z4 = z32;
                i2 = i6;
                f5 = fD4;
                z3 = z26;
                f4 = fD2;
                w0Var = w0Var2;
                f2 = fD;
                cVar = cVarN4;
                z = z28;
                z5 = z25;
                z2 = z29;
                i3 = i5;
                j6 = j17;
                str = str4;
                str2 = str5;
                aVar = aVar2;
                mVar = mVar4;
                f3 = f7;
                z6 = z31;
                mVar2 = mVar3;
                str3 = str6;
                i4 = 0;
            } else {
                z29 = z29;
                str6 = str6;
                cVarN4 = null;
            }
            z30 = false;
            if ((j14 & 3276800) != 0) {
                if (yVar != null) {
                    observableInt2 = yVar.W3;
                } else {
                    observableInt2 = null;
                }
                f7 = fD4;
                R(17, observableInt2);
                if (observableInt2 != null) {
                }
                j15 = j14 & 3932161;
                i6 = i8;
                if (j15 != 0) {
                    if (yVar != null) {
                        observableBoolean3 = yVar.S3;
                    } else {
                        observableBoolean3 = null;
                    }
                    z31 = z30;
                    R(19, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z33 = observableBoolean3.b;
                    } else {
                        z33 = false;
                    }
                    if (j15 != 0) {
                        if (z33) {
                            j18 = j14 | j3;
                        } else {
                            j18 = j14 | 268435456;
                        }
                        z32 = z33;
                        j16 = j18;
                    } else {
                        z32 = z33;
                        j16 = j14;
                    }
                } else {
                    z31 = z30;
                    j16 = j14;
                    z32 = false;
                }
                if ((j16 & 3146752) != 0) {
                    if (yVar != null) {
                        long j21110 = j16;
                        iVarS4 = yVar.S4();
                        j17 = j21110;
                    } else {
                        j17 = j16;
                        iVarS4 = null;
                    }
                    if (iVarS4 != null) {
                        observableInt = iVarS4.L;
                    } else {
                        observableInt = null;
                    }
                    R(10, observableInt);
                    if (observableInt != null) {
                        z4 = z32;
                        i2 = i6;
                        f5 = fD4;
                        z3 = z26;
                        f4 = fD2;
                        w0Var = w0Var2;
                        f2 = fD;
                        cVar = cVarN4;
                        z = z28;
                        z5 = z25;
                        z2 = z29;
                        i3 = i5;
                        j6 = j17;
                        str2 = str5;
                        aVar = aVar2;
                        mVar = mVar4;
                        mVar2 = mVar3;
                        str3 = str6;
                        i4 = observableInt.b;
                        str = str4;
                        f3 = f7;
                        z6 = z31;
                    }
                } else {
                    j17 = j16;
                }
                z4 = z32;
                i2 = i6;
                f5 = fD4;
                z3 = z26;
                f4 = fD2;
                w0Var = w0Var2;
                f2 = fD;
                cVar = cVarN4;
                z = z28;
                z5 = z25;
                z2 = z29;
                i3 = i5;
                j6 = j17;
                str = str4;
                str2 = str5;
                aVar = aVar2;
                mVar = mVar4;
                f3 = f7;
                z6 = z31;
                mVar2 = mVar3;
                str3 = str6;
                i4 = 0;
            } else {
                f7 = fD4;
            }
            j15 = j14 & 3932161;
            i6 = i8;
            if (j15 != 0) {
                if (yVar != null) {
                    observableBoolean3 = yVar.S3;
                } else {
                    observableBoolean3 = null;
                }
                z31 = z30;
                R(19, observableBoolean3);
                if (observableBoolean3 != null) {
                    z33 = observableBoolean3.b;
                } else {
                    z33 = false;
                }
                if (j15 != 0) {
                    if (z33) {
                        j18 = j14 | j3;
                    } else {
                        j18 = j14 | 268435456;
                    }
                    z32 = z33;
                    j16 = j18;
                } else {
                    z32 = z33;
                    j16 = j14;
                }
            } else {
                z31 = z30;
                j16 = j14;
                z32 = false;
            }
            if ((j16 & 3146752) != 0) {
                if (yVar != null) {
                    long j21111 = j16;
                    iVarS4 = yVar.S4();
                    j17 = j21111;
                } else {
                    j17 = j16;
                    iVarS4 = null;
                }
                if (iVarS4 != null) {
                    observableInt = iVarS4.L;
                } else {
                    observableInt = null;
                }
                R(10, observableInt);
                if (observableInt != null) {
                    z4 = z32;
                    i2 = i6;
                    f5 = fD4;
                    z3 = z26;
                    f4 = fD2;
                    w0Var = w0Var2;
                    f2 = fD;
                    cVar = cVarN4;
                    z = z28;
                    z5 = z25;
                    z2 = z29;
                    i3 = i5;
                    j6 = j17;
                    str2 = str5;
                    aVar = aVar2;
                    mVar = mVar4;
                    mVar2 = mVar3;
                    str3 = str6;
                    i4 = observableInt.b;
                    str = str4;
                    f3 = f7;
                    z6 = z31;
                }
            } else {
                j17 = j16;
            }
            z4 = z32;
            i2 = i6;
            f5 = fD4;
            z3 = z26;
            f4 = fD2;
            w0Var = w0Var2;
            f2 = fD;
            cVar = cVarN4;
            z = z28;
            z5 = z25;
            z2 = z29;
            i3 = i5;
            j6 = j17;
            str = str4;
            str2 = str5;
            aVar = aVar2;
            mVar = mVar4;
            f3 = f7;
            z6 = z31;
            mVar2 = mVar3;
            str3 = str6;
            i4 = 0;
        } else {
            j3 = 536870912;
            j4 = 3276800;
            j5 = 3244032;
            j6 = j2;
            f2 = 0.0f;
            f3 = 0.0f;
            f4 = 0.0f;
            f5 = 0.0f;
            str = null;
            str2 = null;
            str3 = null;
            aVar = null;
            cVar = null;
            mVar = null;
            w0Var = null;
            mVar2 = null;
            i2 = 0;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            i3 = 0;
            i4 = 0;
            z6 = false;
        }
        if ((j6 & j3) != 0) {
            ObservableField observableField6 = yVar != null ? yVar.K : null;
            R(0, observableField6);
            z7 = !z.G(observableField6 != null ? (Boolean) observableField6.e() : null);
        } else {
            z7 = false;
        }
        boolean z34 = z7;
        if ((j6 & 34368126976L) != 0) {
            ObservableBoolean observableBoolean10 = yVar != null ? yVar.I : null;
            R(3, observableBoolean10);
            z8 = observableBoolean10 != null ? observableBoolean10.b : false;
            z9 = (j6 & 8388608) != 0 ? !z8 : false;
            if ((j6 & 3145800) != 0) {
                if (!z3) {
                    z9 = false;
                }
                if (!z3) {
                    z8 = false;
                }
                z10 = z9;
            } else {
                z10 = false;
                z8 = false;
            }
            j7 = j6 & 3932161;
            if (j7 != 0) {
                if (!z4) {
                    z34 = false;
                }
                if (j7 != 0) {
                    if (z34) {
                        j12 = 148176371712L;
                    } else {
                        j12 = 74088185856L;
                    }
                    j6 |= j12;
                }
            } else {
                z34 = false;
            }
            if ((j6 & 10737418240L) != 0) {
                if (yVar != null) {
                    zT = ((in.swiggy.android.discovery.datamanager.c) yVar.Y4()).t();
                } else {
                    zT = false;
                }
                z11 = (j6 & 2147483648L) != 0 ? !zT : false;
                z12 = z10;
                if ((j6 & 137438953472L) != 0) {
                    if (yVar != null) {
                        observableBoolean2 = yVar.T3;
                    } else {
                        observableBoolean2 = null;
                    }
                    z13 = z8;
                    R(18, observableBoolean2);
                    if (observableBoolean2 != null) {
                        observableBoolean8 = observableBoolean2;
                        z14 = observableBoolean2.b;
                    } else {
                        observableBoolean8 = observableBoolean2;
                    }
                    j8 = j6 & 3932161;
                    if (j8 != 0) {
                        if (!z34) {
                            z11 = false;
                        }
                        if (!z34) {
                            zT = false;
                        }
                        if (z34) {
                            z24 = z14;
                        } else {
                            z24 = false;
                        }
                        if (j8 != 0) {
                            if (z11) {
                                j11 = 134217728;
                            } else {
                                j11 = 67108864;
                            }
                            j6 |= j11;
                        }
                        if ((j6 & 3932161) != 0) {
                            if (zT) {
                                j10 = 33554432;
                            } else {
                                j10 = 16777216;
                            }
                            j6 |= j10;
                        }
                        z15 = z24;
                    } else {
                        z15 = false;
                        zT = false;
                        z11 = false;
                    }
                    if ((j6 & 167772160) != 0) {
                        z22 = z14;
                        if (yVar != null) {
                            observableBoolean = yVar.T3;
                        } else {
                            observableBoolean = observableBoolean8;
                        }
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            z23 = observableBoolean.b;
                        } else {
                            z23 = z22;
                        }
                        z16 = !z23;
                    } else {
                        z16 = false;
                    }
                    j9 = j6 & 3932161;
                    if (j9 != 0) {
                        if (zT) {
                            z21 = z16;
                        } else {
                            z21 = false;
                        }
                        if (!z11) {
                            z16 = false;
                        }
                        z17 = z21;
                    } else {
                        z16 = false;
                        z17 = false;
                    }
                    if ((j6 & 3145728) != 0) {
                        z18 = z17;
                        com.facebook.appevents.c.o0(this.w.f10142e, w0Var);
                        this.w.Z(cVar);
                        com.facebook.appevents.c.o0(this.B, mVar2);
                        com.facebook.appevents.c.o0(this.F, mVar);
                        if (this.K.m()) {
                            ((z) this.K.b).N(225, yVar);
                        }
                        if (this.L.m()) {
                            ((z) this.L.b).N(63, aVar);
                        }
                        if (this.M.m()) {
                            ((z) this.M.b).N(225, yVar);
                        }
                        if (this.N.m()) {
                            ((z) this.N.b).N(225, yVar);
                        }
                    } else {
                        z18 = z17;
                    }
                    if ((j6 & 3147776) != 0) {
                        kotlin.jvm.internal.m.e0(this.x, f4);
                    }
                    if ((j6 & 3149824) != 0 && z.p >= 11) {
                        this.x.setTranslationY(f2);
                    }
                    if ((j6 & 3145744) != 0) {
                        if (z.p >= 4) {
                            this.C.setContentDescription(str);
                        }
                        com.bumptech.glide.d.y0(this.E, str);
                    }
                    if ((j6 & 3145856) != 0) {
                        com.google.android.play.core.splitinstall.l.K(this.C, str2, BucketKey$BucketKeyValue.AGGRESSIVE);
                    }
                    if ((j6 & 3162112) != 0) {
                        com.bumptech.glide.d.y0(this.D, str3);
                    }
                    if ((j6 & j4) != 0) {
                        kotlin.jvm.internal.m.e0(this.F, i2);
                    }
                    if ((j6 & 3153920) != 0) {
                        com.facebook.appevents.c.z0(this.F, z);
                    }
                    if ((j6 & 3145800) != 0) {
                        if (!this.G.m()) {
                            com.facebook.appevents.c.z0((ViewStub) this.G.f6552a, z13);
                        }
                        if (!this.H.m()) {
                            com.facebook.appevents.c.z0((ViewStub) this.H.f6552a, z12);
                        }
                    }
                    if ((j6 & 3145732) != 0) {
                        touchConsumerConstraintLayout = this.I;
                        WeakHashMap weakHashMap = in.swiggy.android.food.utils.f.f51088a;
                        touchConsumerConstraintLayout.getClass();
                        if (z5) {
                            tag = touchConsumerConstraintLayout.getTag(in.swiggy.android.food.f.already_animated);
                            bool = Boolean.TRUE;
                            if (!Intrinsics.e(tag, bool)) {
                                touchConsumerConstraintLayout.setTag(in.swiggy.android.food.f.already_animated, bool);
                                Animation animationLoadAnimation = AnimationUtils.loadAnimation(touchConsumerConstraintLayout.getContext(), in.swiggy.android.commonsui.ui.b.slide_up_in_from_bottom);
                                animationLoadAnimation.setAnimationListener(new in.swiggy.android.adapters.c(touchConsumerConstraintLayout, 3));
                                touchConsumerConstraintLayout.startAnimation(animationLoadAnimation);
                            }
                        }
                    }
                    if (j9 != 0) {
                        if (this.K.m()) {
                            z20 = z15;
                        } else {
                            z20 = z15;
                            com.facebook.appevents.c.z0((ViewStub) this.K.f6552a, z20);
                        }
                        if (this.K.m()) {
                            ((z) this.K.b).N(96, Boolean.valueOf(z20));
                        }
                        if (!this.M.m()) {
                            com.facebook.appevents.c.z0((ViewStub) this.M.f6552a, z16);
                        }
                        if (!this.N.m()) {
                            com.facebook.appevents.c.z0((ViewStub) this.N.f6552a, z18);
                        }
                    }
                    if ((j6 & 3145730) != 0) {
                        if (this.L.m()) {
                            z19 = z2;
                        } else {
                            z19 = z2;
                            com.facebook.appevents.c.z0((ViewStub) this.L.f6552a, z19);
                        }
                        if (this.L.m()) {
                            ((z) this.L.b).N(96, Boolean.valueOf(z19));
                        }
                    }
                    if ((j6 & 3211264) != 0) {
                        f6 = f3;
                        kotlin.jvm.internal.m.e0(this.R, f6);
                    } else {
                        f6 = f3;
                    }
                    if ((j6 & 3145760) != 0 && z.p >= 11) {
                        this.R.setTranslationY(f5);
                    }
                    if ((j6 & j5) != 0) {
                        in.swiggy.android.commonsui.bindingadapters.g.w0(this.R, z6, f6, false);
                    }
                    if ((j6 & 3146752) != 0 && z.p >= 16) {
                        this.O.setBackground(new ColorDrawable(i4));
                    }
                    if ((j6 & 3146240) != 0) {
                        com.facebook.appevents.c.k0(this.O, i3);
                    }
                    this.w.h();
                    zVar = (z) this.y.b;
                    if (zVar != null) {
                        zVar.h();
                    }
                    zVar2 = (z) this.z.b;
                    if (zVar2 != null) {
                        zVar2.h();
                    }
                    zVar3 = (z) this.G.b;
                    if (zVar3 != null) {
                        zVar3.h();
                    }
                    zVar4 = (z) this.H.b;
                    if (zVar4 != null) {
                        zVar4.h();
                    }
                    zVar5 = (z) this.K.b;
                    if (zVar5 != null) {
                        zVar5.h();
                    }
                    zVar6 = (z) this.L.b;
                    if (zVar6 != null) {
                        zVar6.h();
                    }
                    zVar7 = (z) this.M.b;
                    if (zVar7 != null) {
                        zVar7.h();
                    }
                    zVar8 = (z) this.N.b;
                    if (zVar8 != null) {
                        zVar8.h();
                    }
                }
                z13 = z8;
                z14 = false;
                j8 = j6 & 3932161;
                if (j8 != 0) {
                    if (!z34) {
                        z11 = false;
                    }
                    if (!z34) {
                        zT = false;
                    }
                    if (z34) {
                        z24 = z14;
                    } else {
                        z24 = false;
                    }
                    if (j8 != 0) {
                        if (z11) {
                            j11 = 134217728;
                        } else {
                            j11 = 67108864;
                        }
                        j6 |= j11;
                    }
                    if ((j6 & 3932161) != 0) {
                        if (zT) {
                            j10 = 33554432;
                        } else {
                            j10 = 16777216;
                        }
                        j6 |= j10;
                    }
                    z15 = z24;
                } else {
                    z15 = false;
                    zT = false;
                    z11 = false;
                }
                if ((j6 & 167772160) != 0) {
                    z22 = z14;
                    if (yVar != null) {
                        observableBoolean = yVar.T3;
                    } else {
                        observableBoolean = observableBoolean8;
                    }
                    R(18, observableBoolean);
                    if (observableBoolean != null) {
                        z23 = observableBoolean.b;
                    } else {
                        z23 = z22;
                    }
                    z16 = !z23;
                } else {
                    z16 = false;
                }
                j9 = j6 & 3932161;
                if (j9 != 0) {
                    if (zT) {
                        z21 = z16;
                    } else {
                        z21 = false;
                    }
                    if (!z11) {
                        z16 = false;
                    }
                    z17 = z21;
                } else {
                    z16 = false;
                    z17 = false;
                }
                if ((j6 & 3145728) != 0) {
                    z18 = z17;
                    com.facebook.appevents.c.o0(this.w.f10142e, w0Var);
                    this.w.Z(cVar);
                    com.facebook.appevents.c.o0(this.B, mVar2);
                    com.facebook.appevents.c.o0(this.F, mVar);
                    if (this.K.m()) {
                        ((z) this.K.b).N(225, yVar);
                    }
                    if (this.L.m()) {
                        ((z) this.L.b).N(63, aVar);
                    }
                    if (this.M.m()) {
                        ((z) this.M.b).N(225, yVar);
                    }
                    if (this.N.m()) {
                        ((z) this.N.b).N(225, yVar);
                    }
                } else {
                    z18 = z17;
                }
                if ((j6 & 3147776) != 0) {
                    kotlin.jvm.internal.m.e0(this.x, f4);
                }
                if ((j6 & 3149824) != 0) {
                    this.x.setTranslationY(f2);
                }
                if ((j6 & 3145744) != 0) {
                    if (z.p >= 4) {
                        this.C.setContentDescription(str);
                    }
                    com.bumptech.glide.d.y0(this.E, str);
                }
                if ((j6 & 3145856) != 0) {
                    com.google.android.play.core.splitinstall.l.K(this.C, str2, BucketKey$BucketKeyValue.AGGRESSIVE);
                }
                if ((j6 & 3162112) != 0) {
                    com.bumptech.glide.d.y0(this.D, str3);
                }
                if ((j6 & j4) != 0) {
                    kotlin.jvm.internal.m.e0(this.F, i2);
                }
                if ((j6 & 3153920) != 0) {
                    com.facebook.appevents.c.z0(this.F, z);
                }
                if ((j6 & 3145800) != 0) {
                    if (!this.G.m()) {
                        com.facebook.appevents.c.z0((ViewStub) this.G.f6552a, z13);
                    }
                    if (!this.H.m()) {
                        com.facebook.appevents.c.z0((ViewStub) this.H.f6552a, z12);
                    }
                }
                if ((j6 & 3145732) != 0) {
                    touchConsumerConstraintLayout = this.I;
                    WeakHashMap weakHashMap2 = in.swiggy.android.food.utils.f.f51088a;
                    touchConsumerConstraintLayout.getClass();
                    if (z5) {
                        tag = touchConsumerConstraintLayout.getTag(in.swiggy.android.food.f.already_animated);
                        bool = Boolean.TRUE;
                        if (!Intrinsics.e(tag, bool)) {
                            touchConsumerConstraintLayout.setTag(in.swiggy.android.food.f.already_animated, bool);
                            Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(touchConsumerConstraintLayout.getContext(), in.swiggy.android.commonsui.ui.b.slide_up_in_from_bottom);
                            animationLoadAnimation2.setAnimationListener(new in.swiggy.android.adapters.c(touchConsumerConstraintLayout, 3));
                            touchConsumerConstraintLayout.startAnimation(animationLoadAnimation2);
                        }
                    }
                }
                if (j9 != 0) {
                    if (this.K.m()) {
                        z20 = z15;
                        com.facebook.appevents.c.z0((ViewStub) this.K.f6552a, z20);
                    } else {
                        z20 = z15;
                    }
                    if (this.K.m()) {
                        ((z) this.K.b).N(96, Boolean.valueOf(z20));
                    }
                    if (!this.M.m()) {
                        com.facebook.appevents.c.z0((ViewStub) this.M.f6552a, z16);
                    }
                    if (!this.N.m()) {
                        com.facebook.appevents.c.z0((ViewStub) this.N.f6552a, z18);
                    }
                }
                if ((j6 & 3145730) != 0) {
                    if (this.L.m()) {
                        z19 = z2;
                        com.facebook.appevents.c.z0((ViewStub) this.L.f6552a, z19);
                    } else {
                        z19 = z2;
                    }
                    if (this.L.m()) {
                        ((z) this.L.b).N(96, Boolean.valueOf(z19));
                    }
                }
                if ((j6 & 3211264) != 0) {
                    f6 = f3;
                    kotlin.jvm.internal.m.e0(this.R, f6);
                } else {
                    f6 = f3;
                }
                if ((j6 & 3145760) != 0) {
                    this.R.setTranslationY(f5);
                }
                if ((j6 & j5) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.g.w0(this.R, z6, f6, false);
                }
                if ((j6 & 3146752) != 0) {
                    this.O.setBackground(new ColorDrawable(i4));
                }
                if ((j6 & 3146240) != 0) {
                    com.facebook.appevents.c.k0(this.O, i3);
                }
                this.w.h();
                zVar = (z) this.y.b;
                if (zVar != null) {
                    zVar.h();
                }
                zVar2 = (z) this.z.b;
                if (zVar2 != null) {
                    zVar2.h();
                }
                zVar3 = (z) this.G.b;
                if (zVar3 != null) {
                    zVar3.h();
                }
                zVar4 = (z) this.H.b;
                if (zVar4 != null) {
                    zVar4.h();
                }
                zVar5 = (z) this.K.b;
                if (zVar5 != null) {
                    zVar5.h();
                }
                zVar6 = (z) this.L.b;
                if (zVar6 != null) {
                    zVar6.h();
                }
                zVar7 = (z) this.M.b;
                if (zVar7 != null) {
                    zVar7.h();
                }
                zVar8 = (z) this.N.b;
                if (zVar8 != null) {
                    zVar8.h();
                }
            }
            zT = false;
            z12 = z10;
            if ((j6 & 137438953472L) != 0) {
                if (yVar != null) {
                    observableBoolean2 = yVar.T3;
                } else {
                    observableBoolean2 = null;
                }
                z13 = z8;
                R(18, observableBoolean2);
                if (observableBoolean2 != null) {
                    observableBoolean8 = observableBoolean2;
                    z14 = observableBoolean2.b;
                } else {
                    observableBoolean8 = observableBoolean2;
                }
                j8 = j6 & 3932161;
                if (j8 != 0) {
                    if (!z34) {
                        z11 = false;
                    }
                    if (!z34) {
                        zT = false;
                    }
                    if (z34) {
                        z24 = z14;
                    } else {
                        z24 = false;
                    }
                    if (j8 != 0) {
                        if (z11) {
                            j11 = 134217728;
                        } else {
                            j11 = 67108864;
                        }
                        j6 |= j11;
                    }
                    if ((j6 & 3932161) != 0) {
                        if (zT) {
                            j10 = 33554432;
                        } else {
                            j10 = 16777216;
                        }
                        j6 |= j10;
                    }
                    z15 = z24;
                } else {
                    z15 = false;
                    zT = false;
                    z11 = false;
                }
                if ((j6 & 167772160) != 0) {
                    z22 = z14;
                    if (yVar != null) {
                        observableBoolean = yVar.T3;
                    } else {
                        observableBoolean = observableBoolean8;
                    }
                    R(18, observableBoolean);
                    if (observableBoolean != null) {
                        z23 = observableBoolean.b;
                    } else {
                        z23 = z22;
                    }
                    z16 = !z23;
                } else {
                    z16 = false;
                }
                j9 = j6 & 3932161;
                if (j9 != 0) {
                    if (zT) {
                        z21 = z16;
                    } else {
                        z21 = false;
                    }
                    if (!z11) {
                        z16 = false;
                    }
                    z17 = z21;
                } else {
                    z16 = false;
                    z17 = false;
                }
                if ((j6 & 3145728) != 0) {
                    z18 = z17;
                    com.facebook.appevents.c.o0(this.w.f10142e, w0Var);
                    this.w.Z(cVar);
                    com.facebook.appevents.c.o0(this.B, mVar2);
                    com.facebook.appevents.c.o0(this.F, mVar);
                    if (this.K.m()) {
                        ((z) this.K.b).N(225, yVar);
                    }
                    if (this.L.m()) {
                        ((z) this.L.b).N(63, aVar);
                    }
                    if (this.M.m()) {
                        ((z) this.M.b).N(225, yVar);
                    }
                    if (this.N.m()) {
                        ((z) this.N.b).N(225, yVar);
                    }
                } else {
                    z18 = z17;
                }
                if ((j6 & 3147776) != 0) {
                    kotlin.jvm.internal.m.e0(this.x, f4);
                }
                if ((j6 & 3149824) != 0) {
                    this.x.setTranslationY(f2);
                }
                if ((j6 & 3145744) != 0) {
                    if (z.p >= 4) {
                        this.C.setContentDescription(str);
                    }
                    com.bumptech.glide.d.y0(this.E, str);
                }
                if ((j6 & 3145856) != 0) {
                    com.google.android.play.core.splitinstall.l.K(this.C, str2, BucketKey$BucketKeyValue.AGGRESSIVE);
                }
                if ((j6 & 3162112) != 0) {
                    com.bumptech.glide.d.y0(this.D, str3);
                }
                if ((j6 & j4) != 0) {
                    kotlin.jvm.internal.m.e0(this.F, i2);
                }
                if ((j6 & 3153920) != 0) {
                    com.facebook.appevents.c.z0(this.F, z);
                }
                if ((j6 & 3145800) != 0) {
                    if (!this.G.m()) {
                        com.facebook.appevents.c.z0((ViewStub) this.G.f6552a, z13);
                    }
                    if (!this.H.m()) {
                        com.facebook.appevents.c.z0((ViewStub) this.H.f6552a, z12);
                    }
                }
                if ((j6 & 3145732) != 0) {
                    touchConsumerConstraintLayout = this.I;
                    WeakHashMap weakHashMap3 = in.swiggy.android.food.utils.f.f51088a;
                    touchConsumerConstraintLayout.getClass();
                    if (z5) {
                        tag = touchConsumerConstraintLayout.getTag(in.swiggy.android.food.f.already_animated);
                        bool = Boolean.TRUE;
                        if (!Intrinsics.e(tag, bool)) {
                            touchConsumerConstraintLayout.setTag(in.swiggy.android.food.f.already_animated, bool);
                            Animation animationLoadAnimation3 = AnimationUtils.loadAnimation(touchConsumerConstraintLayout.getContext(), in.swiggy.android.commonsui.ui.b.slide_up_in_from_bottom);
                            animationLoadAnimation3.setAnimationListener(new in.swiggy.android.adapters.c(touchConsumerConstraintLayout, 3));
                            touchConsumerConstraintLayout.startAnimation(animationLoadAnimation3);
                        }
                    }
                }
                if (j9 != 0) {
                    if (this.K.m()) {
                        z20 = z15;
                        com.facebook.appevents.c.z0((ViewStub) this.K.f6552a, z20);
                    } else {
                        z20 = z15;
                    }
                    if (this.K.m()) {
                        ((z) this.K.b).N(96, Boolean.valueOf(z20));
                    }
                    if (!this.M.m()) {
                        com.facebook.appevents.c.z0((ViewStub) this.M.f6552a, z16);
                    }
                    if (!this.N.m()) {
                        com.facebook.appevents.c.z0((ViewStub) this.N.f6552a, z18);
                    }
                }
                if ((j6 & 3145730) != 0) {
                    if (this.L.m()) {
                        z19 = z2;
                        com.facebook.appevents.c.z0((ViewStub) this.L.f6552a, z19);
                    } else {
                        z19 = z2;
                    }
                    if (this.L.m()) {
                        ((z) this.L.b).N(96, Boolean.valueOf(z19));
                    }
                }
                if ((j6 & 3211264) != 0) {
                    f6 = f3;
                    kotlin.jvm.internal.m.e0(this.R, f6);
                } else {
                    f6 = f3;
                }
                if ((j6 & 3145760) != 0) {
                    this.R.setTranslationY(f5);
                }
                if ((j6 & j5) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.g.w0(this.R, z6, f6, false);
                }
                if ((j6 & 3146752) != 0) {
                    this.O.setBackground(new ColorDrawable(i4));
                }
                if ((j6 & 3146240) != 0) {
                    com.facebook.appevents.c.k0(this.O, i3);
                }
                this.w.h();
                zVar = (z) this.y.b;
                if (zVar != null) {
                    zVar.h();
                }
                zVar2 = (z) this.z.b;
                if (zVar2 != null) {
                    zVar2.h();
                }
                zVar3 = (z) this.G.b;
                if (zVar3 != null) {
                    zVar3.h();
                }
                zVar4 = (z) this.H.b;
                if (zVar4 != null) {
                    zVar4.h();
                }
                zVar5 = (z) this.K.b;
                if (zVar5 != null) {
                    zVar5.h();
                }
                zVar6 = (z) this.L.b;
                if (zVar6 != null) {
                    zVar6.h();
                }
                zVar7 = (z) this.M.b;
                if (zVar7 != null) {
                    zVar7.h();
                }
                zVar8 = (z) this.N.b;
                if (zVar8 != null) {
                    zVar8.h();
                }
            }
            z13 = z8;
            z14 = false;
            j8 = j6 & 3932161;
            if (j8 != 0) {
                if (!z34) {
                    z11 = false;
                }
                if (!z34) {
                    zT = false;
                }
                if (z34) {
                    z24 = z14;
                } else {
                    z24 = false;
                }
                if (j8 != 0) {
                    if (z11) {
                        j11 = 134217728;
                    } else {
                        j11 = 67108864;
                    }
                    j6 |= j11;
                }
                if ((j6 & 3932161) != 0) {
                    if (zT) {
                        j10 = 33554432;
                    } else {
                        j10 = 16777216;
                    }
                    j6 |= j10;
                }
                z15 = z24;
            } else {
                z15 = false;
                zT = false;
                z11 = false;
            }
            if ((j6 & 167772160) != 0) {
                z22 = z14;
                if (yVar != null) {
                    observableBoolean = yVar.T3;
                } else {
                    observableBoolean = observableBoolean8;
                }
                R(18, observableBoolean);
                if (observableBoolean != null) {
                    z23 = observableBoolean.b;
                } else {
                    z23 = z22;
                }
                z16 = !z23;
            } else {
                z16 = false;
            }
            j9 = j6 & 3932161;
            if (j9 != 0) {
                if (zT) {
                    z21 = z16;
                } else {
                    z21 = false;
                }
                if (!z11) {
                    z16 = false;
                }
                z17 = z21;
            } else {
                z16 = false;
                z17 = false;
            }
            if ((j6 & 3145728) != 0) {
                z18 = z17;
                com.facebook.appevents.c.o0(this.w.f10142e, w0Var);
                this.w.Z(cVar);
                com.facebook.appevents.c.o0(this.B, mVar2);
                com.facebook.appevents.c.o0(this.F, mVar);
                if (this.K.m()) {
                    ((z) this.K.b).N(225, yVar);
                }
                if (this.L.m()) {
                    ((z) this.L.b).N(63, aVar);
                }
                if (this.M.m()) {
                    ((z) this.M.b).N(225, yVar);
                }
                if (this.N.m()) {
                    ((z) this.N.b).N(225, yVar);
                }
            } else {
                z18 = z17;
            }
            if ((j6 & 3147776) != 0) {
                kotlin.jvm.internal.m.e0(this.x, f4);
            }
            if ((j6 & 3149824) != 0) {
                this.x.setTranslationY(f2);
            }
            if ((j6 & 3145744) != 0) {
                if (z.p >= 4) {
                    this.C.setContentDescription(str);
                }
                com.bumptech.glide.d.y0(this.E, str);
            }
            if ((j6 & 3145856) != 0) {
                com.google.android.play.core.splitinstall.l.K(this.C, str2, BucketKey$BucketKeyValue.AGGRESSIVE);
            }
            if ((j6 & 3162112) != 0) {
                com.bumptech.glide.d.y0(this.D, str3);
            }
            if ((j6 & j4) != 0) {
                kotlin.jvm.internal.m.e0(this.F, i2);
            }
            if ((j6 & 3153920) != 0) {
                com.facebook.appevents.c.z0(this.F, z);
            }
            if ((j6 & 3145800) != 0) {
                if (!this.G.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.G.f6552a, z13);
                }
                if (!this.H.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.H.f6552a, z12);
                }
            }
            if ((j6 & 3145732) != 0) {
                touchConsumerConstraintLayout = this.I;
                WeakHashMap weakHashMap4 = in.swiggy.android.food.utils.f.f51088a;
                touchConsumerConstraintLayout.getClass();
                if (z5) {
                    tag = touchConsumerConstraintLayout.getTag(in.swiggy.android.food.f.already_animated);
                    bool = Boolean.TRUE;
                    if (!Intrinsics.e(tag, bool)) {
                        touchConsumerConstraintLayout.setTag(in.swiggy.android.food.f.already_animated, bool);
                        Animation animationLoadAnimation4 = AnimationUtils.loadAnimation(touchConsumerConstraintLayout.getContext(), in.swiggy.android.commonsui.ui.b.slide_up_in_from_bottom);
                        animationLoadAnimation4.setAnimationListener(new in.swiggy.android.adapters.c(touchConsumerConstraintLayout, 3));
                        touchConsumerConstraintLayout.startAnimation(animationLoadAnimation4);
                    }
                }
            }
            if (j9 != 0) {
                if (this.K.m()) {
                    z20 = z15;
                    com.facebook.appevents.c.z0((ViewStub) this.K.f6552a, z20);
                } else {
                    z20 = z15;
                }
                if (this.K.m()) {
                    ((z) this.K.b).N(96, Boolean.valueOf(z20));
                }
                if (!this.M.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.M.f6552a, z16);
                }
                if (!this.N.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.N.f6552a, z18);
                }
            }
            if ((j6 & 3145730) != 0) {
                if (this.L.m()) {
                    z19 = z2;
                    com.facebook.appevents.c.z0((ViewStub) this.L.f6552a, z19);
                } else {
                    z19 = z2;
                }
                if (this.L.m()) {
                    ((z) this.L.b).N(96, Boolean.valueOf(z19));
                }
            }
            if ((j6 & 3211264) != 0) {
                f6 = f3;
                kotlin.jvm.internal.m.e0(this.R, f6);
            } else {
                f6 = f3;
            }
            if ((j6 & 3145760) != 0) {
                this.R.setTranslationY(f5);
            }
            if ((j6 & j5) != 0) {
                in.swiggy.android.commonsui.bindingadapters.g.w0(this.R, z6, f6, false);
            }
            if ((j6 & 3146752) != 0) {
                this.O.setBackground(new ColorDrawable(i4));
            }
            if ((j6 & 3146240) != 0) {
                com.facebook.appevents.c.k0(this.O, i3);
            }
            this.w.h();
            zVar = (z) this.y.b;
            if (zVar != null) {
                zVar.h();
            }
            zVar2 = (z) this.z.b;
            if (zVar2 != null) {
                zVar2.h();
            }
            zVar3 = (z) this.G.b;
            if (zVar3 != null) {
                zVar3.h();
            }
            zVar4 = (z) this.H.b;
            if (zVar4 != null) {
                zVar4.h();
            }
            zVar5 = (z) this.K.b;
            if (zVar5 != null) {
                zVar5.h();
            }
            zVar6 = (z) this.L.b;
            if (zVar6 != null) {
                zVar6.h();
            }
            zVar7 = (z) this.M.b;
            if (zVar7 != null) {
                zVar7.h();
            }
            zVar8 = (z) this.N.b;
            if (zVar8 != null) {
                zVar8.h();
            }
        }
        z8 = false;
        if ((j6 & 3145800) != 0) {
            if (!z3) {
                z9 = false;
            }
            if (!z3) {
                z8 = false;
            }
            z10 = z9;
        } else {
            z10 = false;
            z8 = false;
        }
        j7 = j6 & 3932161;
        if (j7 != 0) {
            if (!z4) {
                z34 = false;
            }
            if (j7 != 0) {
                if (z34) {
                    j12 = 148176371712L;
                } else {
                    j12 = 74088185856L;
                }
                j6 |= j12;
            }
        } else {
            z34 = false;
        }
        if ((j6 & 10737418240L) != 0) {
            if (yVar != null) {
                zT = ((in.swiggy.android.discovery.datamanager.c) yVar.Y4()).t();
            } else {
                zT = false;
            }
            if ((j6 & 2147483648L) != 0) {
            }
            z12 = z10;
            if ((j6 & 137438953472L) != 0) {
                if (yVar != null) {
                    observableBoolean2 = yVar.T3;
                } else {
                    observableBoolean2 = null;
                }
                z13 = z8;
                R(18, observableBoolean2);
                if (observableBoolean2 != null) {
                    observableBoolean8 = observableBoolean2;
                    z14 = observableBoolean2.b;
                } else {
                    observableBoolean8 = observableBoolean2;
                }
                j8 = j6 & 3932161;
                if (j8 != 0) {
                    if (!z34) {
                        z11 = false;
                    }
                    if (!z34) {
                        zT = false;
                    }
                    if (z34) {
                        z24 = z14;
                    } else {
                        z24 = false;
                    }
                    if (j8 != 0) {
                        if (z11) {
                            j11 = 134217728;
                        } else {
                            j11 = 67108864;
                        }
                        j6 |= j11;
                    }
                    if ((j6 & 3932161) != 0) {
                        if (zT) {
                            j10 = 33554432;
                        } else {
                            j10 = 16777216;
                        }
                        j6 |= j10;
                    }
                    z15 = z24;
                } else {
                    z15 = false;
                    zT = false;
                    z11 = false;
                }
                if ((j6 & 167772160) != 0) {
                    z22 = z14;
                    if (yVar != null) {
                        observableBoolean = yVar.T3;
                    } else {
                        observableBoolean = observableBoolean8;
                    }
                    R(18, observableBoolean);
                    if (observableBoolean != null) {
                        z23 = observableBoolean.b;
                    } else {
                        z23 = z22;
                    }
                    z16 = !z23;
                } else {
                    z16 = false;
                }
                j9 = j6 & 3932161;
                if (j9 != 0) {
                    if (zT) {
                        z21 = z16;
                    } else {
                        z21 = false;
                    }
                    if (!z11) {
                        z16 = false;
                    }
                    z17 = z21;
                } else {
                    z16 = false;
                    z17 = false;
                }
                if ((j6 & 3145728) != 0) {
                    z18 = z17;
                    com.facebook.appevents.c.o0(this.w.f10142e, w0Var);
                    this.w.Z(cVar);
                    com.facebook.appevents.c.o0(this.B, mVar2);
                    com.facebook.appevents.c.o0(this.F, mVar);
                    if (this.K.m()) {
                        ((z) this.K.b).N(225, yVar);
                    }
                    if (this.L.m()) {
                        ((z) this.L.b).N(63, aVar);
                    }
                    if (this.M.m()) {
                        ((z) this.M.b).N(225, yVar);
                    }
                    if (this.N.m()) {
                        ((z) this.N.b).N(225, yVar);
                    }
                } else {
                    z18 = z17;
                }
                if ((j6 & 3147776) != 0) {
                    kotlin.jvm.internal.m.e0(this.x, f4);
                }
                if ((j6 & 3149824) != 0) {
                    this.x.setTranslationY(f2);
                }
                if ((j6 & 3145744) != 0) {
                    if (z.p >= 4) {
                        this.C.setContentDescription(str);
                    }
                    com.bumptech.glide.d.y0(this.E, str);
                }
                if ((j6 & 3145856) != 0) {
                    com.google.android.play.core.splitinstall.l.K(this.C, str2, BucketKey$BucketKeyValue.AGGRESSIVE);
                }
                if ((j6 & 3162112) != 0) {
                    com.bumptech.glide.d.y0(this.D, str3);
                }
                if ((j6 & j4) != 0) {
                    kotlin.jvm.internal.m.e0(this.F, i2);
                }
                if ((j6 & 3153920) != 0) {
                    com.facebook.appevents.c.z0(this.F, z);
                }
                if ((j6 & 3145800) != 0) {
                    if (!this.G.m()) {
                        com.facebook.appevents.c.z0((ViewStub) this.G.f6552a, z13);
                    }
                    if (!this.H.m()) {
                        com.facebook.appevents.c.z0((ViewStub) this.H.f6552a, z12);
                    }
                }
                if ((j6 & 3145732) != 0) {
                    touchConsumerConstraintLayout = this.I;
                    WeakHashMap weakHashMap5 = in.swiggy.android.food.utils.f.f51088a;
                    touchConsumerConstraintLayout.getClass();
                    if (z5) {
                        tag = touchConsumerConstraintLayout.getTag(in.swiggy.android.food.f.already_animated);
                        bool = Boolean.TRUE;
                        if (!Intrinsics.e(tag, bool)) {
                            touchConsumerConstraintLayout.setTag(in.swiggy.android.food.f.already_animated, bool);
                            Animation animationLoadAnimation5 = AnimationUtils.loadAnimation(touchConsumerConstraintLayout.getContext(), in.swiggy.android.commonsui.ui.b.slide_up_in_from_bottom);
                            animationLoadAnimation5.setAnimationListener(new in.swiggy.android.adapters.c(touchConsumerConstraintLayout, 3));
                            touchConsumerConstraintLayout.startAnimation(animationLoadAnimation5);
                        }
                    }
                }
                if (j9 != 0) {
                    if (this.K.m()) {
                        z20 = z15;
                        com.facebook.appevents.c.z0((ViewStub) this.K.f6552a, z20);
                    } else {
                        z20 = z15;
                    }
                    if (this.K.m()) {
                        ((z) this.K.b).N(96, Boolean.valueOf(z20));
                    }
                    if (!this.M.m()) {
                        com.facebook.appevents.c.z0((ViewStub) this.M.f6552a, z16);
                    }
                    if (!this.N.m()) {
                        com.facebook.appevents.c.z0((ViewStub) this.N.f6552a, z18);
                    }
                }
                if ((j6 & 3145730) != 0) {
                    if (this.L.m()) {
                        z19 = z2;
                        com.facebook.appevents.c.z0((ViewStub) this.L.f6552a, z19);
                    } else {
                        z19 = z2;
                    }
                    if (this.L.m()) {
                        ((z) this.L.b).N(96, Boolean.valueOf(z19));
                    }
                }
                if ((j6 & 3211264) != 0) {
                    f6 = f3;
                    kotlin.jvm.internal.m.e0(this.R, f6);
                } else {
                    f6 = f3;
                }
                if ((j6 & 3145760) != 0) {
                    this.R.setTranslationY(f5);
                }
                if ((j6 & j5) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.g.w0(this.R, z6, f6, false);
                }
                if ((j6 & 3146752) != 0) {
                    this.O.setBackground(new ColorDrawable(i4));
                }
                if ((j6 & 3146240) != 0) {
                    com.facebook.appevents.c.k0(this.O, i3);
                }
                this.w.h();
                zVar = (z) this.y.b;
                if (zVar != null) {
                    zVar.h();
                }
                zVar2 = (z) this.z.b;
                if (zVar2 != null) {
                    zVar2.h();
                }
                zVar3 = (z) this.G.b;
                if (zVar3 != null) {
                    zVar3.h();
                }
                zVar4 = (z) this.H.b;
                if (zVar4 != null) {
                    zVar4.h();
                }
                zVar5 = (z) this.K.b;
                if (zVar5 != null) {
                    zVar5.h();
                }
                zVar6 = (z) this.L.b;
                if (zVar6 != null) {
                    zVar6.h();
                }
                zVar7 = (z) this.M.b;
                if (zVar7 != null) {
                    zVar7.h();
                }
                zVar8 = (z) this.N.b;
                if (zVar8 != null) {
                    zVar8.h();
                }
            }
            z13 = z8;
            z14 = false;
            j8 = j6 & 3932161;
            if (j8 != 0) {
                if (!z34) {
                    z11 = false;
                }
                if (!z34) {
                    zT = false;
                }
                if (z34) {
                    z24 = z14;
                } else {
                    z24 = false;
                }
                if (j8 != 0) {
                    if (z11) {
                        j11 = 134217728;
                    } else {
                        j11 = 67108864;
                    }
                    j6 |= j11;
                }
                if ((j6 & 3932161) != 0) {
                    if (zT) {
                        j10 = 33554432;
                    } else {
                        j10 = 16777216;
                    }
                    j6 |= j10;
                }
                z15 = z24;
            } else {
                z15 = false;
                zT = false;
                z11 = false;
            }
            if ((j6 & 167772160) != 0) {
                z22 = z14;
                if (yVar != null) {
                    observableBoolean = yVar.T3;
                } else {
                    observableBoolean = observableBoolean8;
                }
                R(18, observableBoolean);
                if (observableBoolean != null) {
                    z23 = observableBoolean.b;
                } else {
                    z23 = z22;
                }
                z16 = !z23;
            } else {
                z16 = false;
            }
            j9 = j6 & 3932161;
            if (j9 != 0) {
                if (zT) {
                    z21 = z16;
                } else {
                    z21 = false;
                }
                if (!z11) {
                    z16 = false;
                }
                z17 = z21;
            } else {
                z16 = false;
                z17 = false;
            }
            if ((j6 & 3145728) != 0) {
                z18 = z17;
                com.facebook.appevents.c.o0(this.w.f10142e, w0Var);
                this.w.Z(cVar);
                com.facebook.appevents.c.o0(this.B, mVar2);
                com.facebook.appevents.c.o0(this.F, mVar);
                if (this.K.m()) {
                    ((z) this.K.b).N(225, yVar);
                }
                if (this.L.m()) {
                    ((z) this.L.b).N(63, aVar);
                }
                if (this.M.m()) {
                    ((z) this.M.b).N(225, yVar);
                }
                if (this.N.m()) {
                    ((z) this.N.b).N(225, yVar);
                }
            } else {
                z18 = z17;
            }
            if ((j6 & 3147776) != 0) {
                kotlin.jvm.internal.m.e0(this.x, f4);
            }
            if ((j6 & 3149824) != 0) {
                this.x.setTranslationY(f2);
            }
            if ((j6 & 3145744) != 0) {
                if (z.p >= 4) {
                    this.C.setContentDescription(str);
                }
                com.bumptech.glide.d.y0(this.E, str);
            }
            if ((j6 & 3145856) != 0) {
                com.google.android.play.core.splitinstall.l.K(this.C, str2, BucketKey$BucketKeyValue.AGGRESSIVE);
            }
            if ((j6 & 3162112) != 0) {
                com.bumptech.glide.d.y0(this.D, str3);
            }
            if ((j6 & j4) != 0) {
                kotlin.jvm.internal.m.e0(this.F, i2);
            }
            if ((j6 & 3153920) != 0) {
                com.facebook.appevents.c.z0(this.F, z);
            }
            if ((j6 & 3145800) != 0) {
                if (!this.G.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.G.f6552a, z13);
                }
                if (!this.H.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.H.f6552a, z12);
                }
            }
            if ((j6 & 3145732) != 0) {
                touchConsumerConstraintLayout = this.I;
                WeakHashMap weakHashMap6 = in.swiggy.android.food.utils.f.f51088a;
                touchConsumerConstraintLayout.getClass();
                if (z5) {
                    tag = touchConsumerConstraintLayout.getTag(in.swiggy.android.food.f.already_animated);
                    bool = Boolean.TRUE;
                    if (!Intrinsics.e(tag, bool)) {
                        touchConsumerConstraintLayout.setTag(in.swiggy.android.food.f.already_animated, bool);
                        Animation animationLoadAnimation6 = AnimationUtils.loadAnimation(touchConsumerConstraintLayout.getContext(), in.swiggy.android.commonsui.ui.b.slide_up_in_from_bottom);
                        animationLoadAnimation6.setAnimationListener(new in.swiggy.android.adapters.c(touchConsumerConstraintLayout, 3));
                        touchConsumerConstraintLayout.startAnimation(animationLoadAnimation6);
                    }
                }
            }
            if (j9 != 0) {
                if (this.K.m()) {
                    z20 = z15;
                    com.facebook.appevents.c.z0((ViewStub) this.K.f6552a, z20);
                } else {
                    z20 = z15;
                }
                if (this.K.m()) {
                    ((z) this.K.b).N(96, Boolean.valueOf(z20));
                }
                if (!this.M.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.M.f6552a, z16);
                }
                if (!this.N.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.N.f6552a, z18);
                }
            }
            if ((j6 & 3145730) != 0) {
                if (this.L.m()) {
                    z19 = z2;
                    com.facebook.appevents.c.z0((ViewStub) this.L.f6552a, z19);
                } else {
                    z19 = z2;
                }
                if (this.L.m()) {
                    ((z) this.L.b).N(96, Boolean.valueOf(z19));
                }
            }
            if ((j6 & 3211264) != 0) {
                f6 = f3;
                kotlin.jvm.internal.m.e0(this.R, f6);
            } else {
                f6 = f3;
            }
            if ((j6 & 3145760) != 0) {
                this.R.setTranslationY(f5);
            }
            if ((j6 & j5) != 0) {
                in.swiggy.android.commonsui.bindingadapters.g.w0(this.R, z6, f6, false);
            }
            if ((j6 & 3146752) != 0) {
                this.O.setBackground(new ColorDrawable(i4));
            }
            if ((j6 & 3146240) != 0) {
                com.facebook.appevents.c.k0(this.O, i3);
            }
            this.w.h();
            zVar = (z) this.y.b;
            if (zVar != null) {
                zVar.h();
            }
            zVar2 = (z) this.z.b;
            if (zVar2 != null) {
                zVar2.h();
            }
            zVar3 = (z) this.G.b;
            if (zVar3 != null) {
                zVar3.h();
            }
            zVar4 = (z) this.H.b;
            if (zVar4 != null) {
                zVar4.h();
            }
            zVar5 = (z) this.K.b;
            if (zVar5 != null) {
                zVar5.h();
            }
            zVar6 = (z) this.L.b;
            if (zVar6 != null) {
                zVar6.h();
            }
            zVar7 = (z) this.M.b;
            if (zVar7 != null) {
                zVar7.h();
            }
            zVar8 = (z) this.N.b;
            if (zVar8 != null) {
                zVar8.h();
            }
        }
        zT = false;
        z12 = z10;
        if ((j6 & 137438953472L) != 0) {
            if (yVar != null) {
                observableBoolean2 = yVar.T3;
            } else {
                observableBoolean2 = null;
            }
            z13 = z8;
            R(18, observableBoolean2);
            if (observableBoolean2 != null) {
                observableBoolean8 = observableBoolean2;
                z14 = observableBoolean2.b;
            } else {
                observableBoolean8 = observableBoolean2;
            }
            j8 = j6 & 3932161;
            if (j8 != 0) {
                if (!z34) {
                    z11 = false;
                }
                if (!z34) {
                    zT = false;
                }
                if (z34) {
                    z24 = z14;
                } else {
                    z24 = false;
                }
                if (j8 != 0) {
                    if (z11) {
                        j11 = 134217728;
                    } else {
                        j11 = 67108864;
                    }
                    j6 |= j11;
                }
                if ((j6 & 3932161) != 0) {
                    if (zT) {
                        j10 = 33554432;
                    } else {
                        j10 = 16777216;
                    }
                    j6 |= j10;
                }
                z15 = z24;
            } else {
                z15 = false;
                zT = false;
                z11 = false;
            }
            if ((j6 & 167772160) != 0) {
                z22 = z14;
                if (yVar != null) {
                    observableBoolean = yVar.T3;
                } else {
                    observableBoolean = observableBoolean8;
                }
                R(18, observableBoolean);
                if (observableBoolean != null) {
                    z23 = observableBoolean.b;
                } else {
                    z23 = z22;
                }
                z16 = !z23;
            } else {
                z16 = false;
            }
            j9 = j6 & 3932161;
            if (j9 != 0) {
                if (zT) {
                    z21 = z16;
                } else {
                    z21 = false;
                }
                if (!z11) {
                    z16 = false;
                }
                z17 = z21;
            } else {
                z16 = false;
                z17 = false;
            }
            if ((j6 & 3145728) != 0) {
                z18 = z17;
                com.facebook.appevents.c.o0(this.w.f10142e, w0Var);
                this.w.Z(cVar);
                com.facebook.appevents.c.o0(this.B, mVar2);
                com.facebook.appevents.c.o0(this.F, mVar);
                if (this.K.m()) {
                    ((z) this.K.b).N(225, yVar);
                }
                if (this.L.m()) {
                    ((z) this.L.b).N(63, aVar);
                }
                if (this.M.m()) {
                    ((z) this.M.b).N(225, yVar);
                }
                if (this.N.m()) {
                    ((z) this.N.b).N(225, yVar);
                }
            } else {
                z18 = z17;
            }
            if ((j6 & 3147776) != 0) {
                kotlin.jvm.internal.m.e0(this.x, f4);
            }
            if ((j6 & 3149824) != 0) {
                this.x.setTranslationY(f2);
            }
            if ((j6 & 3145744) != 0) {
                if (z.p >= 4) {
                    this.C.setContentDescription(str);
                }
                com.bumptech.glide.d.y0(this.E, str);
            }
            if ((j6 & 3145856) != 0) {
                com.google.android.play.core.splitinstall.l.K(this.C, str2, BucketKey$BucketKeyValue.AGGRESSIVE);
            }
            if ((j6 & 3162112) != 0) {
                com.bumptech.glide.d.y0(this.D, str3);
            }
            if ((j6 & j4) != 0) {
                kotlin.jvm.internal.m.e0(this.F, i2);
            }
            if ((j6 & 3153920) != 0) {
                com.facebook.appevents.c.z0(this.F, z);
            }
            if ((j6 & 3145800) != 0) {
                if (!this.G.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.G.f6552a, z13);
                }
                if (!this.H.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.H.f6552a, z12);
                }
            }
            if ((j6 & 3145732) != 0) {
                touchConsumerConstraintLayout = this.I;
                WeakHashMap weakHashMap7 = in.swiggy.android.food.utils.f.f51088a;
                touchConsumerConstraintLayout.getClass();
                if (z5) {
                    tag = touchConsumerConstraintLayout.getTag(in.swiggy.android.food.f.already_animated);
                    bool = Boolean.TRUE;
                    if (!Intrinsics.e(tag, bool)) {
                        touchConsumerConstraintLayout.setTag(in.swiggy.android.food.f.already_animated, bool);
                        Animation animationLoadAnimation7 = AnimationUtils.loadAnimation(touchConsumerConstraintLayout.getContext(), in.swiggy.android.commonsui.ui.b.slide_up_in_from_bottom);
                        animationLoadAnimation7.setAnimationListener(new in.swiggy.android.adapters.c(touchConsumerConstraintLayout, 3));
                        touchConsumerConstraintLayout.startAnimation(animationLoadAnimation7);
                    }
                }
            }
            if (j9 != 0) {
                if (this.K.m()) {
                    z20 = z15;
                    com.facebook.appevents.c.z0((ViewStub) this.K.f6552a, z20);
                } else {
                    z20 = z15;
                }
                if (this.K.m()) {
                    ((z) this.K.b).N(96, Boolean.valueOf(z20));
                }
                if (!this.M.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.M.f6552a, z16);
                }
                if (!this.N.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.N.f6552a, z18);
                }
            }
            if ((j6 & 3145730) != 0) {
                if (this.L.m()) {
                    z19 = z2;
                    com.facebook.appevents.c.z0((ViewStub) this.L.f6552a, z19);
                } else {
                    z19 = z2;
                }
                if (this.L.m()) {
                    ((z) this.L.b).N(96, Boolean.valueOf(z19));
                }
            }
            if ((j6 & 3211264) != 0) {
                f6 = f3;
                kotlin.jvm.internal.m.e0(this.R, f6);
            } else {
                f6 = f3;
            }
            if ((j6 & 3145760) != 0) {
                this.R.setTranslationY(f5);
            }
            if ((j6 & j5) != 0) {
                in.swiggy.android.commonsui.bindingadapters.g.w0(this.R, z6, f6, false);
            }
            if ((j6 & 3146752) != 0) {
                this.O.setBackground(new ColorDrawable(i4));
            }
            if ((j6 & 3146240) != 0) {
                com.facebook.appevents.c.k0(this.O, i3);
            }
            this.w.h();
            zVar = (z) this.y.b;
            if (zVar != null) {
                zVar.h();
            }
            zVar2 = (z) this.z.b;
            if (zVar2 != null) {
                zVar2.h();
            }
            zVar3 = (z) this.G.b;
            if (zVar3 != null) {
                zVar3.h();
            }
            zVar4 = (z) this.H.b;
            if (zVar4 != null) {
                zVar4.h();
            }
            zVar5 = (z) this.K.b;
            if (zVar5 != null) {
                zVar5.h();
            }
            zVar6 = (z) this.L.b;
            if (zVar6 != null) {
                zVar6.h();
            }
            zVar7 = (z) this.M.b;
            if (zVar7 != null) {
                zVar7.h();
            }
            zVar8 = (z) this.N.b;
            if (zVar8 != null) {
                zVar8.h();
            }
        }
        z13 = z8;
        z14 = false;
        j8 = j6 & 3932161;
        if (j8 != 0) {
            if (!z34) {
                z11 = false;
            }
            if (!z34) {
                zT = false;
            }
            if (z34) {
                z24 = z14;
            } else {
                z24 = false;
            }
            if (j8 != 0) {
                if (z11) {
                    j11 = 134217728;
                } else {
                    j11 = 67108864;
                }
                j6 |= j11;
            }
            if ((j6 & 3932161) != 0) {
                if (zT) {
                    j10 = 33554432;
                } else {
                    j10 = 16777216;
                }
                j6 |= j10;
            }
            z15 = z24;
        } else {
            z15 = false;
            zT = false;
            z11 = false;
        }
        if ((j6 & 167772160) != 0) {
            z22 = z14;
            if (yVar != null) {
                observableBoolean = yVar.T3;
            } else {
                observableBoolean = observableBoolean8;
            }
            R(18, observableBoolean);
            if (observableBoolean != null) {
                z23 = observableBoolean.b;
            } else {
                z23 = z22;
            }
            z16 = !z23;
        } else {
            z16 = false;
        }
        j9 = j6 & 3932161;
        if (j9 != 0) {
            if (zT) {
                z21 = z16;
            } else {
                z21 = false;
            }
            if (!z11) {
                z16 = false;
            }
            z17 = z21;
        } else {
            z16 = false;
            z17 = false;
        }
        if ((j6 & 3145728) != 0) {
            z18 = z17;
            com.facebook.appevents.c.o0(this.w.f10142e, w0Var);
            this.w.Z(cVar);
            com.facebook.appevents.c.o0(this.B, mVar2);
            com.facebook.appevents.c.o0(this.F, mVar);
            if (this.K.m()) {
                ((z) this.K.b).N(225, yVar);
            }
            if (this.L.m()) {
                ((z) this.L.b).N(63, aVar);
            }
            if (this.M.m()) {
                ((z) this.M.b).N(225, yVar);
            }
            if (this.N.m()) {
                ((z) this.N.b).N(225, yVar);
            }
        } else {
            z18 = z17;
        }
        if ((j6 & 3147776) != 0) {
            kotlin.jvm.internal.m.e0(this.x, f4);
        }
        if ((j6 & 3149824) != 0) {
            this.x.setTranslationY(f2);
        }
        if ((j6 & 3145744) != 0) {
            if (z.p >= 4) {
                this.C.setContentDescription(str);
            }
            com.bumptech.glide.d.y0(this.E, str);
        }
        if ((j6 & 3145856) != 0) {
            com.google.android.play.core.splitinstall.l.K(this.C, str2, BucketKey$BucketKeyValue.AGGRESSIVE);
        }
        if ((j6 & 3162112) != 0) {
            com.bumptech.glide.d.y0(this.D, str3);
        }
        if ((j6 & j4) != 0) {
            kotlin.jvm.internal.m.e0(this.F, i2);
        }
        if ((j6 & 3153920) != 0) {
            com.facebook.appevents.c.z0(this.F, z);
        }
        if ((j6 & 3145800) != 0) {
            if (!this.G.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.G.f6552a, z13);
            }
            if (!this.H.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.H.f6552a, z12);
            }
        }
        if ((j6 & 3145732) != 0) {
            touchConsumerConstraintLayout = this.I;
            WeakHashMap weakHashMap8 = in.swiggy.android.food.utils.f.f51088a;
            touchConsumerConstraintLayout.getClass();
            if (z5) {
                tag = touchConsumerConstraintLayout.getTag(in.swiggy.android.food.f.already_animated);
                bool = Boolean.TRUE;
                if (!Intrinsics.e(tag, bool)) {
                    touchConsumerConstraintLayout.setTag(in.swiggy.android.food.f.already_animated, bool);
                    Animation animationLoadAnimation8 = AnimationUtils.loadAnimation(touchConsumerConstraintLayout.getContext(), in.swiggy.android.commonsui.ui.b.slide_up_in_from_bottom);
                    animationLoadAnimation8.setAnimationListener(new in.swiggy.android.adapters.c(touchConsumerConstraintLayout, 3));
                    touchConsumerConstraintLayout.startAnimation(animationLoadAnimation8);
                }
            }
        }
        if (j9 != 0) {
            if (this.K.m()) {
                z20 = z15;
                com.facebook.appevents.c.z0((ViewStub) this.K.f6552a, z20);
            } else {
                z20 = z15;
            }
            if (this.K.m()) {
                ((z) this.K.b).N(96, Boolean.valueOf(z20));
            }
            if (!this.M.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.M.f6552a, z16);
            }
            if (!this.N.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.N.f6552a, z18);
            }
        }
        if ((j6 & 3145730) != 0) {
            if (this.L.m()) {
                z19 = z2;
                com.facebook.appevents.c.z0((ViewStub) this.L.f6552a, z19);
            } else {
                z19 = z2;
            }
            if (this.L.m()) {
                ((z) this.L.b).N(96, Boolean.valueOf(z19));
            }
        }
        if ((j6 & 3211264) != 0) {
            f6 = f3;
            kotlin.jvm.internal.m.e0(this.R, f6);
        } else {
            f6 = f3;
        }
        if ((j6 & 3145760) != 0) {
            this.R.setTranslationY(f5);
        }
        if ((j6 & j5) != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.w0(this.R, z6, f6, false);
        }
        if ((j6 & 3146752) != 0) {
            this.O.setBackground(new ColorDrawable(i4));
        }
        if ((j6 & 3146240) != 0) {
            com.facebook.appevents.c.k0(this.O, i3);
        }
        this.w.h();
        zVar = (z) this.y.b;
        if (zVar != null) {
            zVar.h();
        }
        zVar2 = (z) this.z.b;
        if (zVar2 != null) {
            zVar2.h();
        }
        zVar3 = (z) this.G.b;
        if (zVar3 != null) {
            zVar3.h();
        }
        zVar4 = (z) this.H.b;
        if (zVar4 != null) {
            zVar4.h();
        }
        zVar5 = (z) this.K.b;
        if (zVar5 != null) {
            zVar5.h();
        }
        zVar6 = (z) this.L.b;
        if (zVar6 != null) {
            zVar6.h();
        }
        zVar7 = (z) this.M.b;
        if (zVar7 != null) {
            zVar7.h();
        }
        zVar8 = (z) this.N.b;
        if (zVar8 != null) {
            zVar8.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.T != 0) {
                    return true;
                }
                return this.w.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.T = 2097152L;
        }
        this.w.t();
        C();
    }
}
