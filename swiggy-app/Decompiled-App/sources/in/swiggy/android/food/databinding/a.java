package in.swiggy.android.food.databinding;

import android.R;
import android.animation.ValueAnimator;
import android.graphics.drawable.ColorDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.e1;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.discovery.pageviewmodels.f0;
import in.swiggy.android.discovery.pageviewmodels.i0;
import in.swiggy.android.dish.databinding.w0;
import in.swiggy.android.food.pageviewmodels.y;
import in.swiggy.android.network.interceptors.v;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends z implements in.swiggy.android.food.generated.callback.a {
    public static final androidx.work.impl.model.z M;
    public static final SparseIntArray N;
    public final androidx.compose.runtime.internal.b A;
    public final q B;
    public final g C;
    public final LinearLayout D;
    public final FrameLayout E;
    public final View F;
    public final AppCompatImageView G;
    public final FrameLayout H;
    public y I;
    public final Space J;
    public final w0 K;
    public long L;
    public final in.swiggy.android.blpathways.databinding.a w;
    public final FrameLayout x;
    public final l y;
    public final androidx.compose.runtime.internal.b z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(13);
        M = zVar;
        zVar.Q(0, new String[]{"fragment_food_listing_container"}, new int[]{7}, new int[]{in.swiggy.android.food.e.fragment_food_listing_container});
        zVar.Q(4, new String[]{"food_search_bar_layout", "layout_bl_pathways", "layout_food_sticky_container_item"}, new int[]{8, 9, 10}, new int[]{in.swiggy.android.food.e.food_search_bar_layout, in.swiggy.android.blpathways.k.layout_bl_pathways, in.swiggy.android.food.e.layout_food_sticky_container_item});
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.food.d.food_gourmet_theme_search_bar_layout, 6);
        sparseIntArray.put(in.swiggy.android.food.d.food_gourmet_theme_sticky_container, 11);
        sparseIntArray.put(in.swiggy.android.food.d.pathways_tooltip_overlay, 12);
    }

    public a(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 13, M, N);
        in.swiggy.android.blpathways.databinding.a aVar = (in.swiggy.android.blpathways.databinding.a) objArrX[9];
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        l lVar = (l) objArrX[7];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[6]);
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[11]);
        q qVar = (q) objArrX[10];
        g gVar2 = (g) objArrX[8];
        LinearLayout linearLayout = (LinearLayout) objArrX[4];
        FrameLayout frameLayout2 = (FrameLayout) objArrX[12];
        View view2 = (View) objArrX[1];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[3];
        FrameLayout frameLayout3 = (FrameLayout) objArrX[2];
        super(22, view, gVar);
        this.w = aVar;
        this.x = frameLayout;
        this.y = lVar;
        this.z = bVar;
        this.A = bVar2;
        this.B = qVar;
        this.C = gVar2;
        this.D = linearLayout;
        this.E = frameLayout2;
        this.F = view2;
        this.G = appCompatImageView;
        this.H = frameLayout3;
        this.L = -1L;
        if (aVar != null) {
            aVar.f10148k = this;
        }
        frameLayout.setTag(null);
        if (lVar != null) {
            lVar.f10148k = this;
        }
        bVar.f6555e = this;
        bVar2.f6555e = this;
        if (qVar != null) {
            qVar.f10148k = this;
        }
        if (gVar2 != null) {
            gVar2.f10148k = this;
        }
        linearLayout.setTag(null);
        Space space = (Space) objArrX[5];
        this.J = space;
        space.setTag(null);
        view2.setTag(null);
        appCompatImageView.setTag(null);
        frameLayout3.setTag(null);
        K(view);
        this.K = new w0(this, 16);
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
                    this.L |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 131072;
                    break;
                }
                return true;
            case 18:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 262144;
                    break;
                }
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 524288;
                    break;
                }
                return true;
            case 20:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= FileUtils.ONE_MB;
                    break;
                }
                return true;
            case 21:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 2097152;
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
        this.y.J(lifecycleOwner);
        this.C.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
        this.B.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.I = (y) obj;
        synchronized (this) {
            this.L |= 4194304;
        }
        c(225);
        C();
        return true;
    }

    @Override // in.swiggy.android.food.generated.callback.a
    public final Unit a() {
        in.swiggy.android.smart_filters.j jVarI5;
        in.swiggy.android.smart_filters.i iVar;
        y yVar = this.I;
        if (yVar == null || (jVarI5 = yVar.i5()) == null || (iVar = jVarI5.f64476m) == null) {
            return null;
        }
        iVar.a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0189  */
    /* JADX WARN: Code duplicated, block: B:103:0x0193  */
    /* JADX WARN: Code duplicated, block: B:105:0x0197  */
    /* JADX WARN: Code duplicated, block: B:106:0x019a  */
    /* JADX WARN: Code duplicated, block: B:109:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:110:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:111:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:114:0x01b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:116:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:119:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:120:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:123:0x01cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:126:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:128:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:129:0x01df  */
    /* JADX WARN: Code duplicated, block: B:131:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:132:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:133:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:136:0x01f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:138:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:141:0x01ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:142:0x0201  */
    /* JADX WARN: Code duplicated, block: B:143:0x0204  */
    /* JADX WARN: Code duplicated, block: B:146:0x020a  */
    /* JADX WARN: Code duplicated, block: B:147:0x020d  */
    /* JADX WARN: Code duplicated, block: B:150:0x0214 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:151:0x0216  */
    /* JADX WARN: Code duplicated, block: B:153:0x021d  */
    /* JADX WARN: Code duplicated, block: B:156:0x0224  */
    /* JADX WARN: Code duplicated, block: B:157:0x0227  */
    /* JADX WARN: Code duplicated, block: B:159:0x022b  */
    /* JADX WARN: Code duplicated, block: B:162:0x0236 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:163:0x0238  */
    /* JADX WARN: Code duplicated, block: B:165:0x023d  */
    /* JADX WARN: Code duplicated, block: B:168:0x0246  */
    /* JADX WARN: Code duplicated, block: B:169:0x0249  */
    /* JADX WARN: Code duplicated, block: B:171:0x024c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:172:0x024e  */
    /* JADX WARN: Code duplicated, block: B:175:0x025d  */
    /* JADX WARN: Code duplicated, block: B:176:0x0263  */
    /* JADX WARN: Code duplicated, block: B:192:0x02a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:193:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:195:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:197:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:200:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:201:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:203:0x02bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:204:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:206:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:208:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:209:0x02de  */
    /* JADX WARN: Code duplicated, block: B:212:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:215:0x02f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:216:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:217:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:21:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:220:0x02fe A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:221:0x0300  */
    /* JADX WARN: Code duplicated, block: B:223:0x0305  */
    /* JADX WARN: Code duplicated, block: B:226:0x030d  */
    /* JADX WARN: Code duplicated, block: B:227:0x0314  */
    /* JADX WARN: Code duplicated, block: B:22:0x008d  */
    /* JADX WARN: Code duplicated, block: B:231:0x031d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:232:0x031f  */
    /* JADX WARN: Code duplicated, block: B:234:0x0324  */
    /* JADX WARN: Code duplicated, block: B:237:0x032d  */
    /* JADX WARN: Code duplicated, block: B:238:0x0330  */
    /* JADX WARN: Code duplicated, block: B:23:0x0090  */
    /* JADX WARN: Code duplicated, block: B:242:0x0339 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:243:0x033b  */
    /* JADX WARN: Code duplicated, block: B:245:0x0342  */
    /* JADX WARN: Code duplicated, block: B:248:0x0349  */
    /* JADX WARN: Code duplicated, block: B:249:0x034c  */
    /* JADX WARN: Code duplicated, block: B:253:0x0355 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:254:0x0357  */
    /* JADX WARN: Code duplicated, block: B:256:0x035c  */
    /* JADX WARN: Code duplicated, block: B:259:0x0365  */
    /* JADX WARN: Code duplicated, block: B:260:0x0368  */
    /* JADX WARN: Code duplicated, block: B:264:0x0371 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:265:0x0373  */
    /* JADX WARN: Code duplicated, block: B:267:0x0378  */
    /* JADX WARN: Code duplicated, block: B:26:0x0098  */
    /* JADX WARN: Code duplicated, block: B:270:0x0381  */
    /* JADX WARN: Code duplicated, block: B:271:0x0384  */
    /* JADX WARN: Code duplicated, block: B:275:0x038d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:276:0x038f  */
    /* JADX WARN: Code duplicated, block: B:278:0x0396  */
    /* JADX WARN: Code duplicated, block: B:27:0x009b  */
    /* JADX WARN: Code duplicated, block: B:281:0x039d  */
    /* JADX WARN: Code duplicated, block: B:282:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:286:0x03a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:287:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:289:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:292:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:293:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:295:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:298:0x03eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:300:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:303:0x03f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:304:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:306:0x0401  */
    /* JADX WARN: Code duplicated, block: B:307:0x0407  */
    /* JADX WARN: Code duplicated, block: B:308:0x040c  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:311:0x0415 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:313:0x0418  */
    /* JADX WARN: Code duplicated, block: B:315:0x041f  */
    /* JADX WARN: Code duplicated, block: B:318:0x0428 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:320:0x042b  */
    /* JADX WARN: Code duplicated, block: B:322:0x0434  */
    /* JADX WARN: Code duplicated, block: B:325:0x043d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:327:0x0440  */
    /* JADX WARN: Code duplicated, block: B:329:0x0449  */
    /* JADX WARN: Code duplicated, block: B:332:0x0452 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:334:0x0455  */
    /* JADX WARN: Code duplicated, block: B:336:0x045e  */
    /* JADX WARN: Code duplicated, block: B:339:0x0467 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:341:0x046a  */
    /* JADX WARN: Code duplicated, block: B:343:0x0473  */
    /* JADX WARN: Code duplicated, block: B:346:0x047c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:348:0x047f  */
    /* JADX WARN: Code duplicated, block: B:350:0x0488  */
    /* JADX WARN: Code duplicated, block: B:353:0x0496 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:355:0x0499  */
    /* JADX WARN: Code duplicated, block: B:357:0x049d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:358:0x049f  */
    /* JADX WARN: Code duplicated, block: B:359:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:360:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:363:0x04b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:364:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:365:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:366:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:369:0x04d9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:370:0x04db  */
    /* JADX WARN: Code duplicated, block: B:371:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:373:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:375:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:378:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:379:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:383:0x04ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:384:0x0501  */
    /* JADX WARN: Code duplicated, block: B:385:0x0504  */
    /* JADX WARN: Code duplicated, block: B:387:0x0508  */
    /* JADX WARN: Code duplicated, block: B:388:0x050b  */
    /* JADX WARN: Code duplicated, block: B:391:0x0512 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:393:0x0515  */
    /* JADX WARN: Code duplicated, block: B:396:0x051c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:397:0x051e  */
    /* JADX WARN: Code duplicated, block: B:398:0x052a  */
    /* JADX WARN: Code duplicated, block: B:399:0x052d  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:402:0x0536  */
    /* JADX WARN: Code duplicated, block: B:405:0x0543  */
    /* JADX WARN: Code duplicated, block: B:407:0x055c  */
    /* JADX WARN: Code duplicated, block: B:408:0x055f  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:411:0x056a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:412:0x056c  */
    /* JADX WARN: Code duplicated, block: B:414:0x0576  */
    /* JADX WARN: Code duplicated, block: B:415:0x0579  */
    /* JADX WARN: Code duplicated, block: B:417:0x057c  */
    /* JADX WARN: Code duplicated, block: B:420:0x0583  */
    /* JADX WARN: Code duplicated, block: B:422:0x0586  */
    /* JADX WARN: Code duplicated, block: B:423:0x058b  */
    /* JADX WARN: Code duplicated, block: B:426:0x0596  */
    /* JADX WARN: Code duplicated, block: B:429:0x059e  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:432:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:437:0x05be  */
    /* JADX WARN: Code duplicated, block: B:439:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:440:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:444:0x05e0 A[PHI: r27
  0x05e0: PHI (r27v9 boolean) = (r27v7 boolean), (r27v10 boolean) binds: [B:472:0x0635, B:443:0x05de] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:445:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:447:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:448:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:450:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:452:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:454:0x0606  */
    /* JADX WARN: Code duplicated, block: B:455:0x0609  */
    /* JADX WARN: Code duplicated, block: B:457:0x060c  */
    /* JADX WARN: Code duplicated, block: B:45:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:460:0x0613  */
    /* JADX WARN: Code duplicated, block: B:464:0x061f  */
    /* JADX WARN: Code duplicated, block: B:466:0x0622  */
    /* JADX WARN: Code duplicated, block: B:469:0x062d  */
    /* JADX WARN: Code duplicated, block: B:471:0x0630  */
    /* JADX WARN: Code duplicated, block: B:472:0x0635 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:473:0x0637  */
    /* JADX WARN: Code duplicated, block: B:475:0x063d  */
    /* JADX WARN: Code duplicated, block: B:476:0x0644  */
    /* JADX WARN: Code duplicated, block: B:478:0x0648  */
    /* JADX WARN: Code duplicated, block: B:481:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:483:0x06af  */
    /* JADX WARN: Code duplicated, block: B:484:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:486:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:489:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:492:0x06c6  */
    /* JADX WARN: Code duplicated, block: B:494:0x06d5  */
    /* JADX WARN: Code duplicated, block: B:495:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:497:0x06e0  */
    /* JADX WARN: Code duplicated, block: B:499:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:500:0x0733  */
    /* JADX WARN: Code duplicated, block: B:502:0x0737  */
    /* JADX WARN: Code duplicated, block: B:505:0x0745  */
    /* JADX WARN: Code duplicated, block: B:507:0x0757  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:511:0x0777  */
    /* JADX WARN: Code duplicated, block: B:514:0x0785  */
    /* JADX WARN: Code duplicated, block: B:516:0x0794  */
    /* JADX WARN: Code duplicated, block: B:519:0x07a9  */
    /* JADX WARN: Code duplicated, block: B:523:0x07d1  */
    /* JADX WARN: Code duplicated, block: B:525:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:529:0x07ef  */
    /* JADX WARN: Code duplicated, block: B:534:0x0801  */
    /* JADX WARN: Code duplicated, block: B:536:0x0809  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:540:0x081b  */
    /* JADX WARN: Code duplicated, block: B:545:0x082e  */
    /* JADX WARN: Code duplicated, block: B:548:0x083b  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:551:0x0848  */
    /* JADX WARN: Code duplicated, block: B:554:0x0855  */
    /* JADX WARN: Code duplicated, block: B:557:0x0862  */
    /* JADX WARN: Code duplicated, block: B:559:0x086d  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:561:0x0874  */
    /* JADX WARN: Code duplicated, block: B:562:0x0881  */
    /* JADX WARN: Code duplicated, block: B:565:0x08a1  */
    /* JADX WARN: Code duplicated, block: B:568:0x08ac  */
    /* JADX WARN: Code duplicated, block: B:575:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:61:0x0101 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x0103  */
    /* JADX WARN: Code duplicated, block: B:63:0x0106  */
    /* JADX WARN: Code duplicated, block: B:66:0x0111 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x0113  */
    /* JADX WARN: Code duplicated, block: B:68:0x0116  */
    /* JADX WARN: Code duplicated, block: B:71:0x0123 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0125  */
    /* JADX WARN: Code duplicated, block: B:73:0x0128  */
    /* JADX WARN: Code duplicated, block: B:76:0x0135 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0137  */
    /* JADX WARN: Code duplicated, block: B:78:0x013a  */
    /* JADX WARN: Code duplicated, block: B:81:0x0147 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x0149  */
    /* JADX WARN: Code duplicated, block: B:83:0x014c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0159 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x015b  */
    /* JADX WARN: Code duplicated, block: B:88:0x015e  */
    /* JADX WARN: Code duplicated, block: B:91:0x016b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x016d  */
    /* JADX WARN: Code duplicated, block: B:93:0x0170  */
    /* JADX WARN: Code duplicated, block: B:94:0x0175  */
    /* JADX WARN: Code duplicated, block: B:97:0x017e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x0180  */
    /* JADX WARN: Code duplicated, block: B:99:0x0185  */
    /* JADX WARN: Code restructure failed: missing block: B:433:0x05aa, code lost:
    
        if (r14 != null) goto L428;
     */
    @Override // androidx.databinding.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        int i2;
        f0 f0Var;
        int i3;
        boolean z;
        int i4;
        boolean z2;
        int i5;
        int i6;
        String str;
        boolean z3;
        in.swiggy.android.smart_filters.j jVarI5;
        in.swiggy.android.blpathways.viewmodel.f fVarE;
        boolean z4;
        boolean z5;
        long j6;
        long j7;
        boolean z6;
        float f2;
        long j8;
        long j9;
        float f3;
        in.swiggy.android.smart_filters.i iVar;
        String str2;
        boolean z7;
        int i7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        int i8;
        boolean z15;
        String str3;
        boolean z16;
        long j10;
        long j11;
        float dimension;
        int i9;
        int iN;
        in.swiggy.android.imOverlay.ui.b bVar;
        long j12;
        long j13;
        boolean z17;
        int i10;
        float f4;
        in.swiggy.android.imOverlay.ui.b bVar2;
        z zVar;
        z zVar2;
        FrameLayout frameLayout;
        Boolean bool;
        final View view;
        Object tag;
        Boolean bool2;
        Object tag2;
        ValueAnimator valueAnimator;
        int i11;
        Object tag3;
        Integer num;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Object tag4;
        Integer num2;
        int height;
        Integer numValueOf;
        int iIntValue;
        final int iIntValue2;
        int measuredHeight;
        Object tag5;
        Integer num3;
        int height2;
        Integer numValueOf2;
        int measuredHeight2;
        int iIntValue3;
        ViewGroup.LayoutParams layoutParams3;
        in.swiggy.android.smart_filters.i iVar2;
        in.swiggy.android.clusterwidget.masthead.i iVarS4;
        ObservableInt observableInt;
        long j14;
        in.swiggy.android.smart_filters.i iVar3;
        String str4;
        String str5;
        boolean z18;
        int i12;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        in.swiggy.android.smart_filters.i iVar4;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        ObservableBoolean observableBoolean3;
        ObservableBoolean observableBoolean4;
        ObservableInt observableInt2;
        ObservableBoolean observableBoolean5;
        ObservableField observableField;
        ObservableBoolean observableBoolean6;
        boolean z23;
        float dimension2;
        long j15;
        long j16;
        long j17;
        long j18;
        int i13;
        f0 f0Var2;
        int i14;
        long j19;
        ObservableBoolean observableBoolean7;
        boolean z24;
        ObservableInt observableInt3;
        ObservableInt observableInt4;
        ObservableField observableField2;
        Boolean bool3;
        boolean zG;
        long j20;
        in.swiggy.android.blpathways.e eVarQ4;
        ObservableBoolean observableBoolean8;
        i0 i0VarN5;
        ObservableBoolean observableBoolean9;
        ObservableInt observableInt5;
        synchronized (this) {
            j2 = this.L;
            this.L = 0L;
        }
        y yVar = this.I;
        if ((16772982 & j2) != 0) {
            if ((j2 & 12582928) != 0) {
                ObservableBoolean observableBoolean10 = yVar != null ? yVar.o5().f51115l : null;
                j3 = 12583168;
                R(4, observableBoolean10);
                boolean z25 = observableBoolean10 != null ? observableBoolean10.b : false;
                if ((j2 & 12583936) == 0) {
                    i6 = 0;
                } else {
                    if (yVar != null) {
                        observableInt5 = yVar.y4;
                    } else {
                        observableInt5 = null;
                    }
                    R(10, observableInt5);
                    if (observableInt5 != null) {
                        i6 = observableInt5.b;
                    } else {
                        i6 = 0;
                    }
                }
                j16 = j2 & 12910592;
                if (j16 != 0) {
                    if (yVar != null) {
                        i0VarN5 = yVar.n5();
                    } else {
                        i0VarN5 = null;
                    }
                    j4 = 12582916;
                    if (i0VarN5 != null) {
                        observableBoolean9 = i0VarN5.q;
                    } else {
                        observableBoolean9 = null;
                    }
                    R(18, observableBoolean9);
                    if (observableBoolean9 != null) {
                        z3 = observableBoolean9.b;
                    } else {
                        z3 = false;
                    }
                    if (j16 != 0) {
                        if (z3) {
                            j2 |= 2251799813685248L;
                        } else {
                            j2 |= FileUtils.ONE_PB;
                        }
                    }
                } else {
                    j4 = 12582916;
                    z3 = false;
                }
                if ((j2 & 12582912) != 0 || yVar == null) {
                    str = null;
                } else {
                    str = (String) yVar.p5.getF87262a();
                }
                if ((j2 & 14871104) != 0) {
                    if (yVar != null) {
                        jVarI5 = yVar.i5();
                    } else {
                        jVarI5 = null;
                    }
                    if (jVarI5 != null) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if ((j2 & 12632576) != 0) {
                        if (z4) {
                            j2 |= 536870912;
                        } else {
                            j2 |= 268435456;
                        }
                    }
                    if ((j2 & 12599808) != 0) {
                        if (z4) {
                            j2 |= 34359738368L;
                        } else {
                            j2 |= 17179869184L;
                        }
                    }
                    if ((j2 & 12584960) != 0) {
                        if (z4) {
                            j2 |= 549755813888L;
                        } else {
                            j2 |= 274877906944L;
                        }
                    }
                    if ((j2 & 12616192) != 0) {
                        if (z4) {
                            j2 |= 2199023255552L;
                        } else {
                            j2 |= FileUtils.ONE_TB;
                        }
                    }
                    if ((j2 & 12582976) != 0) {
                        if (z4) {
                            j2 |= 35184372088832L;
                        } else {
                            j2 |= 17592186044416L;
                        }
                    }
                    if ((j2 & 12713984) != 0) {
                        if (z4) {
                            j2 |= 140737488355328L;
                        } else {
                            j2 |= 70368744177664L;
                        }
                    }
                    if ((j2 & 14688256) != 0) {
                        if (z4) {
                            j2 |= 562949953421312L;
                        } else {
                            j2 |= 281474976710656L;
                        }
                    }
                } else {
                    jVarI5 = null;
                    z4 = false;
                }
                if ((j2 & 12582944) != 0) {
                    if (yVar != null) {
                        eVarQ4 = yVar.q4();
                    } else {
                        eVarQ4 = null;
                    }
                    if (eVarQ4 != null) {
                        fVarE = eVarQ4.e();
                    } else {
                        fVarE = null;
                    }
                    j5 = 13107200;
                    if (fVarE != null) {
                        observableBoolean8 = fVarE.w;
                    } else {
                        observableBoolean8 = null;
                    }
                    R(5, observableBoolean8);
                    if (observableBoolean8 != null) {
                        z2 = observableBoolean8.b;
                    } else {
                        z2 = false;
                    }
                } else {
                    j5 = 13107200;
                    z2 = false;
                    fVarE = null;
                }
                j17 = j2 & j5;
                if (j17 != 0) {
                    if (yVar != null) {
                        observableField2 = yVar.U5;
                    } else {
                        observableField2 = null;
                    }
                    R(19, observableField2);
                    if (observableField2 != null) {
                        bool3 = (Boolean) observableField2.e();
                    } else {
                        bool3 = null;
                    }
                    zG = z.G(bool3);
                    if (j17 != 0) {
                        if (zG) {
                            j20 = 8796126576640L;
                        } else {
                            j20 = 4398063288320L;
                        }
                        j2 |= j20;
                    }
                    if (zG) {
                        i5 = 0;
                    } else {
                        i5 = 8;
                    }
                    if (zG) {
                        i4 = 8;
                    } else {
                        i4 = 0;
                    }
                } else {
                    i4 = 0;
                    i5 = 0;
                }
                if ((j2 & 12583172) != 0) {
                    if (yVar != null) {
                        f0Var2 = yVar.f50974m;
                    } else {
                        f0Var2 = null;
                    }
                    if ((j2 & j4) == 0) {
                        i14 = 0;
                    } else {
                        if (f0Var2 != null) {
                            observableInt4 = f0Var2.n;
                        } else {
                            observableInt4 = null;
                        }
                        R(2, observableInt4);
                        if (observableInt4 != null) {
                            i14 = observableInt4.b;
                        } else {
                            i14 = 0;
                        }
                    }
                    if ((j2 & j3) != 0) {
                        if (f0Var2 != null) {
                            observableInt3 = f0Var2.o;
                        } else {
                            observableInt3 = null;
                        }
                        j18 = j2;
                        R(8, observableInt3);
                        if (observableInt3 != null) {
                            i13 = observableInt3.b;
                        }
                    } else {
                        j18 = j2;
                    }
                    i13 = 0;
                } else {
                    j18 = j2;
                    i13 = 0;
                    f0Var2 = null;
                    i14 = 0;
                }
                j19 = j18 & 13631490;
                if (j19 != 0) {
                    if (yVar != null) {
                        observableBoolean7 = yVar.P3;
                    } else {
                        observableBoolean7 = null;
                    }
                    R(20, observableBoolean7);
                    if (observableBoolean7 != null) {
                        z24 = observableBoolean7.b;
                    } else {
                        z24 = false;
                    }
                    if (j19 != 0) {
                        if (z24) {
                            j18 |= 2147483648L;
                        } else {
                            j18 |= FileUtils.ONE_GB;
                        }
                    }
                    long j21 = j18;
                    z5 = z24;
                    j2 = j21;
                } else {
                    j2 = j18;
                    z5 = false;
                }
                z = z25;
                i3 = i14;
                f0Var = f0Var2;
                i2 = i13;
            } else {
                j3 = 12583168;
            }
            if ((j2 & 12583936) == 0) {
                i6 = 0;
            } else {
                if (yVar != null) {
                    observableInt5 = yVar.y4;
                } else {
                    observableInt5 = null;
                }
                R(10, observableInt5);
                if (observableInt5 != null) {
                    i6 = observableInt5.b;
                } else {
                    i6 = 0;
                }
            }
            j16 = j2 & 12910592;
            if (j16 != 0) {
                if (yVar != null) {
                    i0VarN5 = yVar.n5();
                } else {
                    i0VarN5 = null;
                }
                j4 = 12582916;
                if (i0VarN5 != null) {
                    observableBoolean9 = i0VarN5.q;
                } else {
                    observableBoolean9 = null;
                }
                R(18, observableBoolean9);
                if (observableBoolean9 != null) {
                    z3 = observableBoolean9.b;
                } else {
                    z3 = false;
                }
                if (j16 != 0) {
                    if (z3) {
                        j2 |= 2251799813685248L;
                    } else {
                        j2 |= FileUtils.ONE_PB;
                    }
                }
            } else {
                j4 = 12582916;
                z3 = false;
            }
            if ((j2 & 12582912) != 0) {
                str = null;
            } else {
                str = null;
            }
            if ((j2 & 14871104) != 0) {
                if (yVar != null) {
                    jVarI5 = yVar.i5();
                } else {
                    jVarI5 = null;
                }
                if (jVarI5 != null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if ((j2 & 12632576) != 0) {
                    if (z4) {
                        j2 |= 536870912;
                    } else {
                        j2 |= 268435456;
                    }
                }
                if ((j2 & 12599808) != 0) {
                    if (z4) {
                        j2 |= 34359738368L;
                    } else {
                        j2 |= 17179869184L;
                    }
                }
                if ((j2 & 12584960) != 0) {
                    if (z4) {
                        j2 |= 549755813888L;
                    } else {
                        j2 |= 274877906944L;
                    }
                }
                if ((j2 & 12616192) != 0) {
                    if (z4) {
                        j2 |= 2199023255552L;
                    } else {
                        j2 |= FileUtils.ONE_TB;
                    }
                }
                if ((j2 & 12582976) != 0) {
                    if (z4) {
                        j2 |= 35184372088832L;
                    } else {
                        j2 |= 17592186044416L;
                    }
                }
                if ((j2 & 12713984) != 0) {
                    if (z4) {
                        j2 |= 140737488355328L;
                    } else {
                        j2 |= 70368744177664L;
                    }
                }
                if ((j2 & 14688256) != 0) {
                    if (z4) {
                        j2 |= 562949953421312L;
                    } else {
                        j2 |= 281474976710656L;
                    }
                }
            } else {
                jVarI5 = null;
                z4 = false;
            }
            if ((j2 & 12582944) != 0) {
                if (yVar != null) {
                    eVarQ4 = yVar.q4();
                } else {
                    eVarQ4 = null;
                }
                if (eVarQ4 != null) {
                    fVarE = eVarQ4.e();
                } else {
                    fVarE = null;
                }
                j5 = 13107200;
                if (fVarE != null) {
                    observableBoolean8 = fVarE.w;
                } else {
                    observableBoolean8 = null;
                }
                R(5, observableBoolean8);
                if (observableBoolean8 != null) {
                    z2 = observableBoolean8.b;
                } else {
                    z2 = false;
                }
            } else {
                j5 = 13107200;
                z2 = false;
                fVarE = null;
            }
            j17 = j2 & j5;
            if (j17 != 0) {
                if (yVar != null) {
                    observableField2 = yVar.U5;
                } else {
                    observableField2 = null;
                }
                R(19, observableField2);
                if (observableField2 != null) {
                    bool3 = (Boolean) observableField2.e();
                } else {
                    bool3 = null;
                }
                zG = z.G(bool3);
                if (j17 != 0) {
                    if (zG) {
                        j20 = 8796126576640L;
                    } else {
                        j20 = 4398063288320L;
                    }
                    j2 |= j20;
                }
                if (zG) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                if (zG) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
            } else {
                i4 = 0;
                i5 = 0;
            }
            if ((j2 & 12583172) != 0) {
                if (yVar != null) {
                    f0Var2 = yVar.f50974m;
                } else {
                    f0Var2 = null;
                }
                if ((j2 & j4) == 0) {
                    i14 = 0;
                } else {
                    if (f0Var2 != null) {
                        observableInt4 = f0Var2.n;
                    } else {
                        observableInt4 = null;
                    }
                    R(2, observableInt4);
                    if (observableInt4 != null) {
                        i14 = observableInt4.b;
                    } else {
                        i14 = 0;
                    }
                }
                if ((j2 & j3) != 0) {
                    if (f0Var2 != null) {
                        observableInt3 = f0Var2.o;
                    } else {
                        observableInt3 = null;
                    }
                    j18 = j2;
                    R(8, observableInt3);
                    if (observableInt3 != null) {
                        i13 = observableInt3.b;
                    }
                } else {
                    j18 = j2;
                }
                i13 = 0;
            } else {
                j18 = j2;
                i13 = 0;
                f0Var2 = null;
                i14 = 0;
            }
            j19 = j18 & 13631490;
            if (j19 != 0) {
                if (yVar != null) {
                    observableBoolean7 = yVar.P3;
                } else {
                    observableBoolean7 = null;
                }
                R(20, observableBoolean7);
                if (observableBoolean7 != null) {
                    z24 = observableBoolean7.b;
                } else {
                    z24 = false;
                }
                if (j19 != 0) {
                    if (z24) {
                        j18 |= 2147483648L;
                    } else {
                        j18 |= FileUtils.ONE_GB;
                    }
                }
                long j22 = j18;
                z5 = z24;
                j2 = j22;
            } else {
                j2 = j18;
                z5 = false;
            }
            z = z25;
            i3 = i14;
            f0Var = f0Var2;
            i2 = i13;
        } else {
            j3 = 12583168;
            j4 = 12582916;
            j5 = 13107200;
            i2 = 0;
            f0Var = null;
            i3 = 0;
            z = false;
            i4 = 0;
            z2 = false;
            i5 = 0;
            i6 = 0;
            str = null;
            z3 = false;
            jVarI5 = null;
            fVarE = null;
            z4 = false;
            z5 = false;
        }
        if ((j2 & 2147483648L) != 0) {
            j6 = j2;
            ObservableBoolean observableBoolean11 = yVar != null ? yVar.I : null;
            R(1, observableBoolean11);
            boolean z26 = observableBoolean11 != null ? observableBoolean11.b : false;
            j7 = j6 & FileUtils.ONE_PB;
            z6 = z26;
            if (j7 != 0) {
                if (yVar != null) {
                    f0Var = yVar.f50974m;
                }
                if (f0Var != null) {
                    observableBoolean6 = f0Var.v;
                } else {
                    observableBoolean6 = null;
                }
                R(16, observableBoolean6);
                if (observableBoolean6 != null) {
                    z23 = observableBoolean6.b;
                } else {
                    z23 = false;
                }
                if (j7 != 0) {
                    if (z23) {
                        j15 = 137438953472L;
                    } else {
                        j15 = 68719476736L;
                    }
                    j6 |= j15;
                }
                if (z23) {
                    dimension2 = this.D.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_8dp);
                } else {
                    dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                f2 = dimension2;
            } else {
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            j8 = j6;
            j9 = j8;
            if ((j8 & 741655489544192L) != 0) {
                if (jVarI5 != null) {
                    iVar3 = jVarI5.f64476m;
                } else {
                    iVar3 = null;
                }
                if ((j9 & 35184372088832L) != 0) {
                    if (iVar3 != null) {
                        observableField = iVar3.f64460i;
                    } else {
                        observableField = null;
                    }
                    f3 = f2;
                    R(6, observableField);
                    str4 = observableField != null ? (String) observableField.e() : null;
                    if ((j9 & 536870912) != 0) {
                        if (iVar3 != null) {
                            observableBoolean5 = iVar3.f64459h;
                        } else {
                            observableBoolean5 = null;
                        }
                        str5 = str4;
                        R(9, observableBoolean5);
                        z18 = observableBoolean5 != null ? observableBoolean5.b : false;
                        if ((j9 & 549755813888L) != 0) {
                            if (iVar3 != null) {
                                observableInt2 = iVar3.f64461j;
                            } else {
                                observableInt2 = null;
                            }
                            z11 = z18;
                            R(11, observableInt2);
                            i12 = observableInt2 != null ? observableInt2.b : 0;
                            if ((j9 & 562949953421312L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean4 = iVar3.p;
                                } else {
                                    observableBoolean4 = null;
                                }
                                i7 = i12;
                                R(13, observableBoolean4);
                                z19 = observableBoolean4 != null ? observableBoolean4.b : false;
                                if ((j9 & 34359738368L) != 0) {
                                    if (iVar3 != null) {
                                        observableBoolean3 = iVar3.t;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    z20 = z19;
                                    R(14, observableBoolean3);
                                    z21 = observableBoolean3 != null ? observableBoolean3.b : false;
                                    if ((j9 & 2199023255552L) != 0) {
                                        if (iVar3 != null) {
                                            observableBoolean2 = iVar3.o;
                                        } else {
                                            observableBoolean2 = null;
                                        }
                                        z10 = z21;
                                        R(15, observableBoolean2);
                                        z22 = observableBoolean2 != null ? observableBoolean2.b : false;
                                        if ((j9 & 140737488355328L) != 0) {
                                            if (iVar3 != null) {
                                                observableBoolean = iVar3.f64464m;
                                            } else {
                                                observableBoolean = null;
                                            }
                                            iVar4 = iVar3;
                                            R(17, observableBoolean);
                                            if (observableBoolean != null) {
                                                boolean z27 = observableBoolean.b;
                                                boolean z28 = z20;
                                                z8 = z27;
                                                iVar = iVar4;
                                                z9 = z28;
                                                z7 = z22;
                                                str2 = str5;
                                            }
                                        } else {
                                            iVar4 = iVar3;
                                        }
                                        z7 = z22;
                                        iVar = iVar4;
                                        str2 = str5;
                                        z9 = z20;
                                        z8 = false;
                                    } else {
                                        z10 = z21;
                                    }
                                    if ((j9 & 140737488355328L) != 0) {
                                        if (iVar3 != null) {
                                            observableBoolean = iVar3.f64464m;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        iVar4 = iVar3;
                                        R(17, observableBoolean);
                                        if (observableBoolean != null) {
                                            boolean z29 = observableBoolean.b;
                                            boolean z210 = z20;
                                            z8 = z29;
                                            iVar = iVar4;
                                            z9 = z210;
                                            z7 = z22;
                                            str2 = str5;
                                        }
                                    } else {
                                        iVar4 = iVar3;
                                    }
                                    z7 = z22;
                                    iVar = iVar4;
                                    str2 = str5;
                                    z9 = z20;
                                    z8 = false;
                                } else {
                                    z20 = z19;
                                }
                                if ((j9 & 2199023255552L) != 0) {
                                    if (iVar3 != null) {
                                        observableBoolean2 = iVar3.o;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    z10 = z21;
                                    R(15, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                    }
                                    if ((j9 & 140737488355328L) != 0) {
                                        if (iVar3 != null) {
                                            observableBoolean = iVar3.f64464m;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        iVar4 = iVar3;
                                        R(17, observableBoolean);
                                        if (observableBoolean != null) {
                                            boolean z211 = observableBoolean.b;
                                            boolean z212 = z20;
                                            z8 = z211;
                                            iVar = iVar4;
                                            z9 = z212;
                                            z7 = z22;
                                            str2 = str5;
                                        }
                                    } else {
                                        iVar4 = iVar3;
                                    }
                                    z7 = z22;
                                    iVar = iVar4;
                                    str2 = str5;
                                    z9 = z20;
                                    z8 = false;
                                } else {
                                    z10 = z21;
                                }
                                if ((j9 & 140737488355328L) != 0) {
                                    if (iVar3 != null) {
                                        observableBoolean = iVar3.f64464m;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    iVar4 = iVar3;
                                    R(17, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z213 = observableBoolean.b;
                                        boolean z214 = z20;
                                        z8 = z213;
                                        iVar = iVar4;
                                        z9 = z214;
                                        z7 = z22;
                                        str2 = str5;
                                    }
                                } else {
                                    iVar4 = iVar3;
                                }
                                z7 = z22;
                                iVar = iVar4;
                                str2 = str5;
                                z9 = z20;
                                z8 = false;
                            } else {
                                i7 = i12;
                            }
                            if ((j9 & 34359738368L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean3 = iVar3.t;
                                } else {
                                    observableBoolean3 = null;
                                }
                                z20 = z19;
                                R(14, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j9 & 2199023255552L) != 0) {
                                    if (iVar3 != null) {
                                        observableBoolean2 = iVar3.o;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    z10 = z21;
                                    R(15, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                    }
                                    if ((j9 & 140737488355328L) != 0) {
                                        if (iVar3 != null) {
                                            observableBoolean = iVar3.f64464m;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        iVar4 = iVar3;
                                        R(17, observableBoolean);
                                        if (observableBoolean != null) {
                                            boolean z215 = observableBoolean.b;
                                            boolean z216 = z20;
                                            z8 = z215;
                                            iVar = iVar4;
                                            z9 = z216;
                                            z7 = z22;
                                            str2 = str5;
                                        }
                                    } else {
                                        iVar4 = iVar3;
                                    }
                                    z7 = z22;
                                    iVar = iVar4;
                                    str2 = str5;
                                    z9 = z20;
                                    z8 = false;
                                } else {
                                    z10 = z21;
                                }
                                if ((j9 & 140737488355328L) != 0) {
                                    if (iVar3 != null) {
                                        observableBoolean = iVar3.f64464m;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    iVar4 = iVar3;
                                    R(17, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z217 = observableBoolean.b;
                                        boolean z218 = z20;
                                        z8 = z217;
                                        iVar = iVar4;
                                        z9 = z218;
                                        z7 = z22;
                                        str2 = str5;
                                    }
                                } else {
                                    iVar4 = iVar3;
                                }
                                z7 = z22;
                                iVar = iVar4;
                                str2 = str5;
                                z9 = z20;
                                z8 = false;
                            } else {
                                z20 = z19;
                            }
                            if ((j9 & 2199023255552L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean2 = iVar3.o;
                                } else {
                                    observableBoolean2 = null;
                                }
                                z10 = z21;
                                R(15, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j9 & 140737488355328L) != 0) {
                                    if (iVar3 != null) {
                                        observableBoolean = iVar3.f64464m;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    iVar4 = iVar3;
                                    R(17, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z219 = observableBoolean.b;
                                        boolean z2110 = z20;
                                        z8 = z219;
                                        iVar = iVar4;
                                        z9 = z2110;
                                        z7 = z22;
                                        str2 = str5;
                                    }
                                } else {
                                    iVar4 = iVar3;
                                }
                                z7 = z22;
                                iVar = iVar4;
                                str2 = str5;
                                z9 = z20;
                                z8 = false;
                            } else {
                                z10 = z21;
                            }
                            if ((j9 & 140737488355328L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean = iVar3.f64464m;
                                } else {
                                    observableBoolean = null;
                                }
                                iVar4 = iVar3;
                                R(17, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z2111 = observableBoolean.b;
                                    boolean z2112 = z20;
                                    z8 = z2111;
                                    iVar = iVar4;
                                    z9 = z2112;
                                    z7 = z22;
                                    str2 = str5;
                                }
                            } else {
                                iVar4 = iVar3;
                            }
                            z7 = z22;
                            iVar = iVar4;
                            str2 = str5;
                            z9 = z20;
                            z8 = false;
                        } else {
                            z11 = z18;
                        }
                        if ((j9 & 562949953421312L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean4 = iVar3.p;
                            } else {
                                observableBoolean4 = null;
                            }
                            i7 = i12;
                            R(13, observableBoolean4);
                            if (observableBoolean4 != null) {
                            }
                            if ((j9 & 34359738368L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean3 = iVar3.t;
                                } else {
                                    observableBoolean3 = null;
                                }
                                z20 = z19;
                                R(14, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j9 & 2199023255552L) != 0) {
                                    if (iVar3 != null) {
                                        observableBoolean2 = iVar3.o;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    z10 = z21;
                                    R(15, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                    }
                                    if ((j9 & 140737488355328L) != 0) {
                                        if (iVar3 != null) {
                                            observableBoolean = iVar3.f64464m;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        iVar4 = iVar3;
                                        R(17, observableBoolean);
                                        if (observableBoolean != null) {
                                            boolean z2113 = observableBoolean.b;
                                            boolean z2114 = z20;
                                            z8 = z2113;
                                            iVar = iVar4;
                                            z9 = z2114;
                                            z7 = z22;
                                            str2 = str5;
                                        }
                                    } else {
                                        iVar4 = iVar3;
                                    }
                                    z7 = z22;
                                    iVar = iVar4;
                                    str2 = str5;
                                    z9 = z20;
                                    z8 = false;
                                } else {
                                    z10 = z21;
                                }
                                if ((j9 & 140737488355328L) != 0) {
                                    if (iVar3 != null) {
                                        observableBoolean = iVar3.f64464m;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    iVar4 = iVar3;
                                    R(17, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z2115 = observableBoolean.b;
                                        boolean z2116 = z20;
                                        z8 = z2115;
                                        iVar = iVar4;
                                        z9 = z2116;
                                        z7 = z22;
                                        str2 = str5;
                                    }
                                } else {
                                    iVar4 = iVar3;
                                }
                                z7 = z22;
                                iVar = iVar4;
                                str2 = str5;
                                z9 = z20;
                                z8 = false;
                            } else {
                                z20 = z19;
                            }
                            if ((j9 & 2199023255552L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean2 = iVar3.o;
                                } else {
                                    observableBoolean2 = null;
                                }
                                z10 = z21;
                                R(15, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j9 & 140737488355328L) != 0) {
                                    if (iVar3 != null) {
                                        observableBoolean = iVar3.f64464m;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    iVar4 = iVar3;
                                    R(17, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z2117 = observableBoolean.b;
                                        boolean z2118 = z20;
                                        z8 = z2117;
                                        iVar = iVar4;
                                        z9 = z2118;
                                        z7 = z22;
                                        str2 = str5;
                                    }
                                } else {
                                    iVar4 = iVar3;
                                }
                                z7 = z22;
                                iVar = iVar4;
                                str2 = str5;
                                z9 = z20;
                                z8 = false;
                            } else {
                                z10 = z21;
                            }
                            if ((j9 & 140737488355328L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean = iVar3.f64464m;
                                } else {
                                    observableBoolean = null;
                                }
                                iVar4 = iVar3;
                                R(17, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z2119 = observableBoolean.b;
                                    boolean z21110 = z20;
                                    z8 = z2119;
                                    iVar = iVar4;
                                    z9 = z21110;
                                    z7 = z22;
                                    str2 = str5;
                                }
                            } else {
                                iVar4 = iVar3;
                            }
                            z7 = z22;
                            iVar = iVar4;
                            str2 = str5;
                            z9 = z20;
                            z8 = false;
                        } else {
                            i7 = i12;
                        }
                        if ((j9 & 34359738368L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean3 = iVar3.t;
                            } else {
                                observableBoolean3 = null;
                            }
                            z20 = z19;
                            R(14, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j9 & 2199023255552L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean2 = iVar3.o;
                                } else {
                                    observableBoolean2 = null;
                                }
                                z10 = z21;
                                R(15, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j9 & 140737488355328L) != 0) {
                                    if (iVar3 != null) {
                                        observableBoolean = iVar3.f64464m;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    iVar4 = iVar3;
                                    R(17, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z21111 = observableBoolean.b;
                                        boolean z21112 = z20;
                                        z8 = z21111;
                                        iVar = iVar4;
                                        z9 = z21112;
                                        z7 = z22;
                                        str2 = str5;
                                    }
                                } else {
                                    iVar4 = iVar3;
                                }
                                z7 = z22;
                                iVar = iVar4;
                                str2 = str5;
                                z9 = z20;
                                z8 = false;
                            } else {
                                z10 = z21;
                            }
                            if ((j9 & 140737488355328L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean = iVar3.f64464m;
                                } else {
                                    observableBoolean = null;
                                }
                                iVar4 = iVar3;
                                R(17, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z21113 = observableBoolean.b;
                                    boolean z21114 = z20;
                                    z8 = z21113;
                                    iVar = iVar4;
                                    z9 = z21114;
                                    z7 = z22;
                                    str2 = str5;
                                }
                            } else {
                                iVar4 = iVar3;
                            }
                            z7 = z22;
                            iVar = iVar4;
                            str2 = str5;
                            z9 = z20;
                            z8 = false;
                        } else {
                            z20 = z19;
                        }
                        if ((j9 & 2199023255552L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean2 = iVar3.o;
                            } else {
                                observableBoolean2 = null;
                            }
                            z10 = z21;
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j9 & 140737488355328L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean = iVar3.f64464m;
                                } else {
                                    observableBoolean = null;
                                }
                                iVar4 = iVar3;
                                R(17, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z21115 = observableBoolean.b;
                                    boolean z21116 = z20;
                                    z8 = z21115;
                                    iVar = iVar4;
                                    z9 = z21116;
                                    z7 = z22;
                                    str2 = str5;
                                }
                            } else {
                                iVar4 = iVar3;
                            }
                            z7 = z22;
                            iVar = iVar4;
                            str2 = str5;
                            z9 = z20;
                            z8 = false;
                        } else {
                            z10 = z21;
                        }
                        if ((j9 & 140737488355328L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean = iVar3.f64464m;
                            } else {
                                observableBoolean = null;
                            }
                            iVar4 = iVar3;
                            R(17, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z21117 = observableBoolean.b;
                                boolean z21118 = z20;
                                z8 = z21117;
                                iVar = iVar4;
                                z9 = z21118;
                                z7 = z22;
                                str2 = str5;
                            }
                        } else {
                            iVar4 = iVar3;
                        }
                        z7 = z22;
                        iVar = iVar4;
                        str2 = str5;
                        z9 = z20;
                        z8 = false;
                    } else {
                        str5 = str4;
                    }
                    if ((j9 & 549755813888L) != 0) {
                        if (iVar3 != null) {
                            observableInt2 = iVar3.f64461j;
                        } else {
                            observableInt2 = null;
                        }
                        z11 = z18;
                        R(11, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j9 & 562949953421312L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean4 = iVar3.p;
                            } else {
                                observableBoolean4 = null;
                            }
                            i7 = i12;
                            R(13, observableBoolean4);
                            if (observableBoolean4 != null) {
                            }
                            if ((j9 & 34359738368L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean3 = iVar3.t;
                                } else {
                                    observableBoolean3 = null;
                                }
                                z20 = z19;
                                R(14, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j9 & 2199023255552L) != 0) {
                                    if (iVar3 != null) {
                                        observableBoolean2 = iVar3.o;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    z10 = z21;
                                    R(15, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                    }
                                    if ((j9 & 140737488355328L) != 0) {
                                        if (iVar3 != null) {
                                            observableBoolean = iVar3.f64464m;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        iVar4 = iVar3;
                                        R(17, observableBoolean);
                                        if (observableBoolean != null) {
                                            boolean z21119 = observableBoolean.b;
                                            boolean z211110 = z20;
                                            z8 = z21119;
                                            iVar = iVar4;
                                            z9 = z211110;
                                            z7 = z22;
                                            str2 = str5;
                                        }
                                    } else {
                                        iVar4 = iVar3;
                                    }
                                    z7 = z22;
                                    iVar = iVar4;
                                    str2 = str5;
                                    z9 = z20;
                                    z8 = false;
                                } else {
                                    z10 = z21;
                                }
                                if ((j9 & 140737488355328L) != 0) {
                                    if (iVar3 != null) {
                                        observableBoolean = iVar3.f64464m;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    iVar4 = iVar3;
                                    R(17, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z211111 = observableBoolean.b;
                                        boolean z211112 = z20;
                                        z8 = z211111;
                                        iVar = iVar4;
                                        z9 = z211112;
                                        z7 = z22;
                                        str2 = str5;
                                    }
                                } else {
                                    iVar4 = iVar3;
                                }
                                z7 = z22;
                                iVar = iVar4;
                                str2 = str5;
                                z9 = z20;
                                z8 = false;
                            } else {
                                z20 = z19;
                            }
                            if ((j9 & 2199023255552L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean2 = iVar3.o;
                                } else {
                                    observableBoolean2 = null;
                                }
                                z10 = z21;
                                R(15, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j9 & 140737488355328L) != 0) {
                                    if (iVar3 != null) {
                                        observableBoolean = iVar3.f64464m;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    iVar4 = iVar3;
                                    R(17, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z211113 = observableBoolean.b;
                                        boolean z211114 = z20;
                                        z8 = z211113;
                                        iVar = iVar4;
                                        z9 = z211114;
                                        z7 = z22;
                                        str2 = str5;
                                    }
                                } else {
                                    iVar4 = iVar3;
                                }
                                z7 = z22;
                                iVar = iVar4;
                                str2 = str5;
                                z9 = z20;
                                z8 = false;
                            } else {
                                z10 = z21;
                            }
                            if ((j9 & 140737488355328L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean = iVar3.f64464m;
                                } else {
                                    observableBoolean = null;
                                }
                                iVar4 = iVar3;
                                R(17, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z211115 = observableBoolean.b;
                                    boolean z211116 = z20;
                                    z8 = z211115;
                                    iVar = iVar4;
                                    z9 = z211116;
                                    z7 = z22;
                                    str2 = str5;
                                }
                            } else {
                                iVar4 = iVar3;
                            }
                            z7 = z22;
                            iVar = iVar4;
                            str2 = str5;
                            z9 = z20;
                            z8 = false;
                        } else {
                            i7 = i12;
                        }
                        if ((j9 & 34359738368L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean3 = iVar3.t;
                            } else {
                                observableBoolean3 = null;
                            }
                            z20 = z19;
                            R(14, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j9 & 2199023255552L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean2 = iVar3.o;
                                } else {
                                    observableBoolean2 = null;
                                }
                                z10 = z21;
                                R(15, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j9 & 140737488355328L) != 0) {
                                    if (iVar3 != null) {
                                        observableBoolean = iVar3.f64464m;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    iVar4 = iVar3;
                                    R(17, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z211117 = observableBoolean.b;
                                        boolean z211118 = z20;
                                        z8 = z211117;
                                        iVar = iVar4;
                                        z9 = z211118;
                                        z7 = z22;
                                        str2 = str5;
                                    }
                                } else {
                                    iVar4 = iVar3;
                                }
                                z7 = z22;
                                iVar = iVar4;
                                str2 = str5;
                                z9 = z20;
                                z8 = false;
                            } else {
                                z10 = z21;
                            }
                            if ((j9 & 140737488355328L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean = iVar3.f64464m;
                                } else {
                                    observableBoolean = null;
                                }
                                iVar4 = iVar3;
                                R(17, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z211119 = observableBoolean.b;
                                    boolean z2111110 = z20;
                                    z8 = z211119;
                                    iVar = iVar4;
                                    z9 = z2111110;
                                    z7 = z22;
                                    str2 = str5;
                                }
                            } else {
                                iVar4 = iVar3;
                            }
                            z7 = z22;
                            iVar = iVar4;
                            str2 = str5;
                            z9 = z20;
                            z8 = false;
                        } else {
                            z20 = z19;
                        }
                        if ((j9 & 2199023255552L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean2 = iVar3.o;
                            } else {
                                observableBoolean2 = null;
                            }
                            z10 = z21;
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j9 & 140737488355328L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean = iVar3.f64464m;
                                } else {
                                    observableBoolean = null;
                                }
                                iVar4 = iVar3;
                                R(17, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z2111111 = observableBoolean.b;
                                    boolean z2111112 = z20;
                                    z8 = z2111111;
                                    iVar = iVar4;
                                    z9 = z2111112;
                                    z7 = z22;
                                    str2 = str5;
                                }
                            } else {
                                iVar4 = iVar3;
                            }
                            z7 = z22;
                            iVar = iVar4;
                            str2 = str5;
                            z9 = z20;
                            z8 = false;
                        } else {
                            z10 = z21;
                        }
                        if ((j9 & 140737488355328L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean = iVar3.f64464m;
                            } else {
                                observableBoolean = null;
                            }
                            iVar4 = iVar3;
                            R(17, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z2111113 = observableBoolean.b;
                                boolean z2111114 = z20;
                                z8 = z2111113;
                                iVar = iVar4;
                                z9 = z2111114;
                                z7 = z22;
                                str2 = str5;
                            }
                        } else {
                            iVar4 = iVar3;
                        }
                        z7 = z22;
                        iVar = iVar4;
                        str2 = str5;
                        z9 = z20;
                        z8 = false;
                    } else {
                        z11 = z18;
                    }
                    if ((j9 & 562949953421312L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean4 = iVar3.p;
                        } else {
                            observableBoolean4 = null;
                        }
                        i7 = i12;
                        R(13, observableBoolean4);
                        if (observableBoolean4 != null) {
                        }
                        if ((j9 & 34359738368L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean3 = iVar3.t;
                            } else {
                                observableBoolean3 = null;
                            }
                            z20 = z19;
                            R(14, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j9 & 2199023255552L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean2 = iVar3.o;
                                } else {
                                    observableBoolean2 = null;
                                }
                                z10 = z21;
                                R(15, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j9 & 140737488355328L) != 0) {
                                    if (iVar3 != null) {
                                        observableBoolean = iVar3.f64464m;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    iVar4 = iVar3;
                                    R(17, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z2111115 = observableBoolean.b;
                                        boolean z2111116 = z20;
                                        z8 = z2111115;
                                        iVar = iVar4;
                                        z9 = z2111116;
                                        z7 = z22;
                                        str2 = str5;
                                    }
                                } else {
                                    iVar4 = iVar3;
                                }
                                z7 = z22;
                                iVar = iVar4;
                                str2 = str5;
                                z9 = z20;
                                z8 = false;
                            } else {
                                z10 = z21;
                            }
                            if ((j9 & 140737488355328L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean = iVar3.f64464m;
                                } else {
                                    observableBoolean = null;
                                }
                                iVar4 = iVar3;
                                R(17, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z2111117 = observableBoolean.b;
                                    boolean z2111118 = z20;
                                    z8 = z2111117;
                                    iVar = iVar4;
                                    z9 = z2111118;
                                    z7 = z22;
                                    str2 = str5;
                                }
                            } else {
                                iVar4 = iVar3;
                            }
                            z7 = z22;
                            iVar = iVar4;
                            str2 = str5;
                            z9 = z20;
                            z8 = false;
                        } else {
                            z20 = z19;
                        }
                        if ((j9 & 2199023255552L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean2 = iVar3.o;
                            } else {
                                observableBoolean2 = null;
                            }
                            z10 = z21;
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j9 & 140737488355328L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean = iVar3.f64464m;
                                } else {
                                    observableBoolean = null;
                                }
                                iVar4 = iVar3;
                                R(17, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z2111119 = observableBoolean.b;
                                    boolean z21111110 = z20;
                                    z8 = z2111119;
                                    iVar = iVar4;
                                    z9 = z21111110;
                                    z7 = z22;
                                    str2 = str5;
                                }
                            } else {
                                iVar4 = iVar3;
                            }
                            z7 = z22;
                            iVar = iVar4;
                            str2 = str5;
                            z9 = z20;
                            z8 = false;
                        } else {
                            z10 = z21;
                        }
                        if ((j9 & 140737488355328L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean = iVar3.f64464m;
                            } else {
                                observableBoolean = null;
                            }
                            iVar4 = iVar3;
                            R(17, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z21111111 = observableBoolean.b;
                                boolean z21111112 = z20;
                                z8 = z21111111;
                                iVar = iVar4;
                                z9 = z21111112;
                                z7 = z22;
                                str2 = str5;
                            }
                        } else {
                            iVar4 = iVar3;
                        }
                        z7 = z22;
                        iVar = iVar4;
                        str2 = str5;
                        z9 = z20;
                        z8 = false;
                    } else {
                        i7 = i12;
                    }
                    if ((j9 & 34359738368L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean3 = iVar3.t;
                        } else {
                            observableBoolean3 = null;
                        }
                        z20 = z19;
                        R(14, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j9 & 2199023255552L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean2 = iVar3.o;
                            } else {
                                observableBoolean2 = null;
                            }
                            z10 = z21;
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j9 & 140737488355328L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean = iVar3.f64464m;
                                } else {
                                    observableBoolean = null;
                                }
                                iVar4 = iVar3;
                                R(17, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z21111113 = observableBoolean.b;
                                    boolean z21111114 = z20;
                                    z8 = z21111113;
                                    iVar = iVar4;
                                    z9 = z21111114;
                                    z7 = z22;
                                    str2 = str5;
                                }
                            } else {
                                iVar4 = iVar3;
                            }
                            z7 = z22;
                            iVar = iVar4;
                            str2 = str5;
                            z9 = z20;
                            z8 = false;
                        } else {
                            z10 = z21;
                        }
                        if ((j9 & 140737488355328L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean = iVar3.f64464m;
                            } else {
                                observableBoolean = null;
                            }
                            iVar4 = iVar3;
                            R(17, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z21111115 = observableBoolean.b;
                                boolean z21111116 = z20;
                                z8 = z21111115;
                                iVar = iVar4;
                                z9 = z21111116;
                                z7 = z22;
                                str2 = str5;
                            }
                        } else {
                            iVar4 = iVar3;
                        }
                        z7 = z22;
                        iVar = iVar4;
                        str2 = str5;
                        z9 = z20;
                        z8 = false;
                    } else {
                        z20 = z19;
                    }
                    if ((j9 & 2199023255552L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean2 = iVar3.o;
                        } else {
                            observableBoolean2 = null;
                        }
                        z10 = z21;
                        R(15, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j9 & 140737488355328L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean = iVar3.f64464m;
                            } else {
                                observableBoolean = null;
                            }
                            iVar4 = iVar3;
                            R(17, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z21111117 = observableBoolean.b;
                                boolean z21111118 = z20;
                                z8 = z21111117;
                                iVar = iVar4;
                                z9 = z21111118;
                                z7 = z22;
                                str2 = str5;
                            }
                        } else {
                            iVar4 = iVar3;
                        }
                        z7 = z22;
                        iVar = iVar4;
                        str2 = str5;
                        z9 = z20;
                        z8 = false;
                    } else {
                        z10 = z21;
                    }
                    if ((j9 & 140737488355328L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean = iVar3.f64464m;
                        } else {
                            observableBoolean = null;
                        }
                        iVar4 = iVar3;
                        R(17, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z21111119 = observableBoolean.b;
                            boolean z211111110 = z20;
                            z8 = z21111119;
                            iVar = iVar4;
                            z9 = z211111110;
                            z7 = z22;
                            str2 = str5;
                        }
                    } else {
                        iVar4 = iVar3;
                    }
                    z7 = z22;
                    iVar = iVar4;
                    str2 = str5;
                    z9 = z20;
                    z8 = false;
                } else {
                    f3 = f2;
                }
                if ((j9 & 536870912) != 0) {
                    if (iVar3 != null) {
                        observableBoolean5 = iVar3.f64459h;
                    } else {
                        observableBoolean5 = null;
                    }
                    str5 = str4;
                    R(9, observableBoolean5);
                    if (observableBoolean5 != null) {
                    }
                    if ((j9 & 549755813888L) != 0) {
                        if (iVar3 != null) {
                            observableInt2 = iVar3.f64461j;
                        } else {
                            observableInt2 = null;
                        }
                        z11 = z18;
                        R(11, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j9 & 562949953421312L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean4 = iVar3.p;
                            } else {
                                observableBoolean4 = null;
                            }
                            i7 = i12;
                            R(13, observableBoolean4);
                            if (observableBoolean4 != null) {
                            }
                            if ((j9 & 34359738368L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean3 = iVar3.t;
                                } else {
                                    observableBoolean3 = null;
                                }
                                z20 = z19;
                                R(14, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j9 & 2199023255552L) != 0) {
                                    if (iVar3 != null) {
                                        observableBoolean2 = iVar3.o;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    z10 = z21;
                                    R(15, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                    }
                                    if ((j9 & 140737488355328L) != 0) {
                                        if (iVar3 != null) {
                                            observableBoolean = iVar3.f64464m;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        iVar4 = iVar3;
                                        R(17, observableBoolean);
                                        if (observableBoolean != null) {
                                            boolean z211111111 = observableBoolean.b;
                                            boolean z211111112 = z20;
                                            z8 = z211111111;
                                            iVar = iVar4;
                                            z9 = z211111112;
                                            z7 = z22;
                                            str2 = str5;
                                        }
                                    } else {
                                        iVar4 = iVar3;
                                    }
                                    z7 = z22;
                                    iVar = iVar4;
                                    str2 = str5;
                                    z9 = z20;
                                    z8 = false;
                                } else {
                                    z10 = z21;
                                }
                                if ((j9 & 140737488355328L) != 0) {
                                    if (iVar3 != null) {
                                        observableBoolean = iVar3.f64464m;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    iVar4 = iVar3;
                                    R(17, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z211111113 = observableBoolean.b;
                                        boolean z211111114 = z20;
                                        z8 = z211111113;
                                        iVar = iVar4;
                                        z9 = z211111114;
                                        z7 = z22;
                                        str2 = str5;
                                    }
                                } else {
                                    iVar4 = iVar3;
                                }
                                z7 = z22;
                                iVar = iVar4;
                                str2 = str5;
                                z9 = z20;
                                z8 = false;
                            } else {
                                z20 = z19;
                            }
                            if ((j9 & 2199023255552L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean2 = iVar3.o;
                                } else {
                                    observableBoolean2 = null;
                                }
                                z10 = z21;
                                R(15, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j9 & 140737488355328L) != 0) {
                                    if (iVar3 != null) {
                                        observableBoolean = iVar3.f64464m;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    iVar4 = iVar3;
                                    R(17, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z211111115 = observableBoolean.b;
                                        boolean z211111116 = z20;
                                        z8 = z211111115;
                                        iVar = iVar4;
                                        z9 = z211111116;
                                        z7 = z22;
                                        str2 = str5;
                                    }
                                } else {
                                    iVar4 = iVar3;
                                }
                                z7 = z22;
                                iVar = iVar4;
                                str2 = str5;
                                z9 = z20;
                                z8 = false;
                            } else {
                                z10 = z21;
                            }
                            if ((j9 & 140737488355328L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean = iVar3.f64464m;
                                } else {
                                    observableBoolean = null;
                                }
                                iVar4 = iVar3;
                                R(17, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z211111117 = observableBoolean.b;
                                    boolean z211111118 = z20;
                                    z8 = z211111117;
                                    iVar = iVar4;
                                    z9 = z211111118;
                                    z7 = z22;
                                    str2 = str5;
                                }
                            } else {
                                iVar4 = iVar3;
                            }
                            z7 = z22;
                            iVar = iVar4;
                            str2 = str5;
                            z9 = z20;
                            z8 = false;
                        } else {
                            i7 = i12;
                        }
                        if ((j9 & 34359738368L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean3 = iVar3.t;
                            } else {
                                observableBoolean3 = null;
                            }
                            z20 = z19;
                            R(14, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j9 & 2199023255552L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean2 = iVar3.o;
                                } else {
                                    observableBoolean2 = null;
                                }
                                z10 = z21;
                                R(15, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j9 & 140737488355328L) != 0) {
                                    if (iVar3 != null) {
                                        observableBoolean = iVar3.f64464m;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    iVar4 = iVar3;
                                    R(17, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z211111119 = observableBoolean.b;
                                        boolean z2111111110 = z20;
                                        z8 = z211111119;
                                        iVar = iVar4;
                                        z9 = z2111111110;
                                        z7 = z22;
                                        str2 = str5;
                                    }
                                } else {
                                    iVar4 = iVar3;
                                }
                                z7 = z22;
                                iVar = iVar4;
                                str2 = str5;
                                z9 = z20;
                                z8 = false;
                            } else {
                                z10 = z21;
                            }
                            if ((j9 & 140737488355328L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean = iVar3.f64464m;
                                } else {
                                    observableBoolean = null;
                                }
                                iVar4 = iVar3;
                                R(17, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z2111111111 = observableBoolean.b;
                                    boolean z2111111112 = z20;
                                    z8 = z2111111111;
                                    iVar = iVar4;
                                    z9 = z2111111112;
                                    z7 = z22;
                                    str2 = str5;
                                }
                            } else {
                                iVar4 = iVar3;
                            }
                            z7 = z22;
                            iVar = iVar4;
                            str2 = str5;
                            z9 = z20;
                            z8 = false;
                        } else {
                            z20 = z19;
                        }
                        if ((j9 & 2199023255552L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean2 = iVar3.o;
                            } else {
                                observableBoolean2 = null;
                            }
                            z10 = z21;
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j9 & 140737488355328L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean = iVar3.f64464m;
                                } else {
                                    observableBoolean = null;
                                }
                                iVar4 = iVar3;
                                R(17, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z2111111113 = observableBoolean.b;
                                    boolean z2111111114 = z20;
                                    z8 = z2111111113;
                                    iVar = iVar4;
                                    z9 = z2111111114;
                                    z7 = z22;
                                    str2 = str5;
                                }
                            } else {
                                iVar4 = iVar3;
                            }
                            z7 = z22;
                            iVar = iVar4;
                            str2 = str5;
                            z9 = z20;
                            z8 = false;
                        } else {
                            z10 = z21;
                        }
                        if ((j9 & 140737488355328L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean = iVar3.f64464m;
                            } else {
                                observableBoolean = null;
                            }
                            iVar4 = iVar3;
                            R(17, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z2111111115 = observableBoolean.b;
                                boolean z2111111116 = z20;
                                z8 = z2111111115;
                                iVar = iVar4;
                                z9 = z2111111116;
                                z7 = z22;
                                str2 = str5;
                            }
                        } else {
                            iVar4 = iVar3;
                        }
                        z7 = z22;
                        iVar = iVar4;
                        str2 = str5;
                        z9 = z20;
                        z8 = false;
                    } else {
                        z11 = z18;
                    }
                    if ((j9 & 562949953421312L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean4 = iVar3.p;
                        } else {
                            observableBoolean4 = null;
                        }
                        i7 = i12;
                        R(13, observableBoolean4);
                        if (observableBoolean4 != null) {
                        }
                        if ((j9 & 34359738368L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean3 = iVar3.t;
                            } else {
                                observableBoolean3 = null;
                            }
                            z20 = z19;
                            R(14, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j9 & 2199023255552L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean2 = iVar3.o;
                                } else {
                                    observableBoolean2 = null;
                                }
                                z10 = z21;
                                R(15, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j9 & 140737488355328L) != 0) {
                                    if (iVar3 != null) {
                                        observableBoolean = iVar3.f64464m;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    iVar4 = iVar3;
                                    R(17, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z2111111117 = observableBoolean.b;
                                        boolean z2111111118 = z20;
                                        z8 = z2111111117;
                                        iVar = iVar4;
                                        z9 = z2111111118;
                                        z7 = z22;
                                        str2 = str5;
                                    }
                                } else {
                                    iVar4 = iVar3;
                                }
                                z7 = z22;
                                iVar = iVar4;
                                str2 = str5;
                                z9 = z20;
                                z8 = false;
                            } else {
                                z10 = z21;
                            }
                            if ((j9 & 140737488355328L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean = iVar3.f64464m;
                                } else {
                                    observableBoolean = null;
                                }
                                iVar4 = iVar3;
                                R(17, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z2111111119 = observableBoolean.b;
                                    boolean z21111111110 = z20;
                                    z8 = z2111111119;
                                    iVar = iVar4;
                                    z9 = z21111111110;
                                    z7 = z22;
                                    str2 = str5;
                                }
                            } else {
                                iVar4 = iVar3;
                            }
                            z7 = z22;
                            iVar = iVar4;
                            str2 = str5;
                            z9 = z20;
                            z8 = false;
                        } else {
                            z20 = z19;
                        }
                        if ((j9 & 2199023255552L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean2 = iVar3.o;
                            } else {
                                observableBoolean2 = null;
                            }
                            z10 = z21;
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j9 & 140737488355328L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean = iVar3.f64464m;
                                } else {
                                    observableBoolean = null;
                                }
                                iVar4 = iVar3;
                                R(17, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z21111111111 = observableBoolean.b;
                                    boolean z21111111112 = z20;
                                    z8 = z21111111111;
                                    iVar = iVar4;
                                    z9 = z21111111112;
                                    z7 = z22;
                                    str2 = str5;
                                }
                            } else {
                                iVar4 = iVar3;
                            }
                            z7 = z22;
                            iVar = iVar4;
                            str2 = str5;
                            z9 = z20;
                            z8 = false;
                        } else {
                            z10 = z21;
                        }
                        if ((j9 & 140737488355328L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean = iVar3.f64464m;
                            } else {
                                observableBoolean = null;
                            }
                            iVar4 = iVar3;
                            R(17, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z21111111113 = observableBoolean.b;
                                boolean z21111111114 = z20;
                                z8 = z21111111113;
                                iVar = iVar4;
                                z9 = z21111111114;
                                z7 = z22;
                                str2 = str5;
                            }
                        } else {
                            iVar4 = iVar3;
                        }
                        z7 = z22;
                        iVar = iVar4;
                        str2 = str5;
                        z9 = z20;
                        z8 = false;
                    } else {
                        i7 = i12;
                    }
                    if ((j9 & 34359738368L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean3 = iVar3.t;
                        } else {
                            observableBoolean3 = null;
                        }
                        z20 = z19;
                        R(14, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j9 & 2199023255552L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean2 = iVar3.o;
                            } else {
                                observableBoolean2 = null;
                            }
                            z10 = z21;
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j9 & 140737488355328L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean = iVar3.f64464m;
                                } else {
                                    observableBoolean = null;
                                }
                                iVar4 = iVar3;
                                R(17, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z21111111115 = observableBoolean.b;
                                    boolean z21111111116 = z20;
                                    z8 = z21111111115;
                                    iVar = iVar4;
                                    z9 = z21111111116;
                                    z7 = z22;
                                    str2 = str5;
                                }
                            } else {
                                iVar4 = iVar3;
                            }
                            z7 = z22;
                            iVar = iVar4;
                            str2 = str5;
                            z9 = z20;
                            z8 = false;
                        } else {
                            z10 = z21;
                        }
                        if ((j9 & 140737488355328L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean = iVar3.f64464m;
                            } else {
                                observableBoolean = null;
                            }
                            iVar4 = iVar3;
                            R(17, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z21111111117 = observableBoolean.b;
                                boolean z21111111118 = z20;
                                z8 = z21111111117;
                                iVar = iVar4;
                                z9 = z21111111118;
                                z7 = z22;
                                str2 = str5;
                            }
                        } else {
                            iVar4 = iVar3;
                        }
                        z7 = z22;
                        iVar = iVar4;
                        str2 = str5;
                        z9 = z20;
                        z8 = false;
                    } else {
                        z20 = z19;
                    }
                    if ((j9 & 2199023255552L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean2 = iVar3.o;
                        } else {
                            observableBoolean2 = null;
                        }
                        z10 = z21;
                        R(15, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j9 & 140737488355328L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean = iVar3.f64464m;
                            } else {
                                observableBoolean = null;
                            }
                            iVar4 = iVar3;
                            R(17, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z21111111119 = observableBoolean.b;
                                boolean z211111111110 = z20;
                                z8 = z21111111119;
                                iVar = iVar4;
                                z9 = z211111111110;
                                z7 = z22;
                                str2 = str5;
                            }
                        } else {
                            iVar4 = iVar3;
                        }
                        z7 = z22;
                        iVar = iVar4;
                        str2 = str5;
                        z9 = z20;
                        z8 = false;
                    } else {
                        z10 = z21;
                    }
                    if ((j9 & 140737488355328L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean = iVar3.f64464m;
                        } else {
                            observableBoolean = null;
                        }
                        iVar4 = iVar3;
                        R(17, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z211111111111 = observableBoolean.b;
                            boolean z211111111112 = z20;
                            z8 = z211111111111;
                            iVar = iVar4;
                            z9 = z211111111112;
                            z7 = z22;
                            str2 = str5;
                        }
                    } else {
                        iVar4 = iVar3;
                    }
                    z7 = z22;
                    iVar = iVar4;
                    str2 = str5;
                    z9 = z20;
                    z8 = false;
                } else {
                    str5 = str4;
                }
                if ((j9 & 549755813888L) != 0) {
                    if (iVar3 != null) {
                        observableInt2 = iVar3.f64461j;
                    } else {
                        observableInt2 = null;
                    }
                    z11 = z18;
                    R(11, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j9 & 562949953421312L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean4 = iVar3.p;
                        } else {
                            observableBoolean4 = null;
                        }
                        i7 = i12;
                        R(13, observableBoolean4);
                        if (observableBoolean4 != null) {
                        }
                        if ((j9 & 34359738368L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean3 = iVar3.t;
                            } else {
                                observableBoolean3 = null;
                            }
                            z20 = z19;
                            R(14, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j9 & 2199023255552L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean2 = iVar3.o;
                                } else {
                                    observableBoolean2 = null;
                                }
                                z10 = z21;
                                R(15, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j9 & 140737488355328L) != 0) {
                                    if (iVar3 != null) {
                                        observableBoolean = iVar3.f64464m;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    iVar4 = iVar3;
                                    R(17, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z211111111113 = observableBoolean.b;
                                        boolean z211111111114 = z20;
                                        z8 = z211111111113;
                                        iVar = iVar4;
                                        z9 = z211111111114;
                                        z7 = z22;
                                        str2 = str5;
                                    }
                                } else {
                                    iVar4 = iVar3;
                                }
                                z7 = z22;
                                iVar = iVar4;
                                str2 = str5;
                                z9 = z20;
                                z8 = false;
                            } else {
                                z10 = z21;
                            }
                            if ((j9 & 140737488355328L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean = iVar3.f64464m;
                                } else {
                                    observableBoolean = null;
                                }
                                iVar4 = iVar3;
                                R(17, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z211111111115 = observableBoolean.b;
                                    boolean z211111111116 = z20;
                                    z8 = z211111111115;
                                    iVar = iVar4;
                                    z9 = z211111111116;
                                    z7 = z22;
                                    str2 = str5;
                                }
                            } else {
                                iVar4 = iVar3;
                            }
                            z7 = z22;
                            iVar = iVar4;
                            str2 = str5;
                            z9 = z20;
                            z8 = false;
                        } else {
                            z20 = z19;
                        }
                        if ((j9 & 2199023255552L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean2 = iVar3.o;
                            } else {
                                observableBoolean2 = null;
                            }
                            z10 = z21;
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j9 & 140737488355328L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean = iVar3.f64464m;
                                } else {
                                    observableBoolean = null;
                                }
                                iVar4 = iVar3;
                                R(17, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z211111111117 = observableBoolean.b;
                                    boolean z211111111118 = z20;
                                    z8 = z211111111117;
                                    iVar = iVar4;
                                    z9 = z211111111118;
                                    z7 = z22;
                                    str2 = str5;
                                }
                            } else {
                                iVar4 = iVar3;
                            }
                            z7 = z22;
                            iVar = iVar4;
                            str2 = str5;
                            z9 = z20;
                            z8 = false;
                        } else {
                            z10 = z21;
                        }
                        if ((j9 & 140737488355328L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean = iVar3.f64464m;
                            } else {
                                observableBoolean = null;
                            }
                            iVar4 = iVar3;
                            R(17, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z211111111119 = observableBoolean.b;
                                boolean z2111111111110 = z20;
                                z8 = z211111111119;
                                iVar = iVar4;
                                z9 = z2111111111110;
                                z7 = z22;
                                str2 = str5;
                            }
                        } else {
                            iVar4 = iVar3;
                        }
                        z7 = z22;
                        iVar = iVar4;
                        str2 = str5;
                        z9 = z20;
                        z8 = false;
                    } else {
                        i7 = i12;
                    }
                    if ((j9 & 34359738368L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean3 = iVar3.t;
                        } else {
                            observableBoolean3 = null;
                        }
                        z20 = z19;
                        R(14, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j9 & 2199023255552L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean2 = iVar3.o;
                            } else {
                                observableBoolean2 = null;
                            }
                            z10 = z21;
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j9 & 140737488355328L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean = iVar3.f64464m;
                                } else {
                                    observableBoolean = null;
                                }
                                iVar4 = iVar3;
                                R(17, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z2111111111111 = observableBoolean.b;
                                    boolean z2111111111112 = z20;
                                    z8 = z2111111111111;
                                    iVar = iVar4;
                                    z9 = z2111111111112;
                                    z7 = z22;
                                    str2 = str5;
                                }
                            } else {
                                iVar4 = iVar3;
                            }
                            z7 = z22;
                            iVar = iVar4;
                            str2 = str5;
                            z9 = z20;
                            z8 = false;
                        } else {
                            z10 = z21;
                        }
                        if ((j9 & 140737488355328L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean = iVar3.f64464m;
                            } else {
                                observableBoolean = null;
                            }
                            iVar4 = iVar3;
                            R(17, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z2111111111113 = observableBoolean.b;
                                boolean z2111111111114 = z20;
                                z8 = z2111111111113;
                                iVar = iVar4;
                                z9 = z2111111111114;
                                z7 = z22;
                                str2 = str5;
                            }
                        } else {
                            iVar4 = iVar3;
                        }
                        z7 = z22;
                        iVar = iVar4;
                        str2 = str5;
                        z9 = z20;
                        z8 = false;
                    } else {
                        z20 = z19;
                    }
                    if ((j9 & 2199023255552L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean2 = iVar3.o;
                        } else {
                            observableBoolean2 = null;
                        }
                        z10 = z21;
                        R(15, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j9 & 140737488355328L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean = iVar3.f64464m;
                            } else {
                                observableBoolean = null;
                            }
                            iVar4 = iVar3;
                            R(17, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z2111111111115 = observableBoolean.b;
                                boolean z2111111111116 = z20;
                                z8 = z2111111111115;
                                iVar = iVar4;
                                z9 = z2111111111116;
                                z7 = z22;
                                str2 = str5;
                            }
                        } else {
                            iVar4 = iVar3;
                        }
                        z7 = z22;
                        iVar = iVar4;
                        str2 = str5;
                        z9 = z20;
                        z8 = false;
                    } else {
                        z10 = z21;
                    }
                    if ((j9 & 140737488355328L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean = iVar3.f64464m;
                        } else {
                            observableBoolean = null;
                        }
                        iVar4 = iVar3;
                        R(17, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z2111111111117 = observableBoolean.b;
                            boolean z2111111111118 = z20;
                            z8 = z2111111111117;
                            iVar = iVar4;
                            z9 = z2111111111118;
                            z7 = z22;
                            str2 = str5;
                        }
                    } else {
                        iVar4 = iVar3;
                    }
                    z7 = z22;
                    iVar = iVar4;
                    str2 = str5;
                    z9 = z20;
                    z8 = false;
                } else {
                    z11 = z18;
                }
                if ((j9 & 562949953421312L) != 0) {
                    if (iVar3 != null) {
                        observableBoolean4 = iVar3.p;
                    } else {
                        observableBoolean4 = null;
                    }
                    i7 = i12;
                    R(13, observableBoolean4);
                    if (observableBoolean4 != null) {
                    }
                    if ((j9 & 34359738368L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean3 = iVar3.t;
                        } else {
                            observableBoolean3 = null;
                        }
                        z20 = z19;
                        R(14, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j9 & 2199023255552L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean2 = iVar3.o;
                            } else {
                                observableBoolean2 = null;
                            }
                            z10 = z21;
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j9 & 140737488355328L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean = iVar3.f64464m;
                                } else {
                                    observableBoolean = null;
                                }
                                iVar4 = iVar3;
                                R(17, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z2111111111119 = observableBoolean.b;
                                    boolean z21111111111110 = z20;
                                    z8 = z2111111111119;
                                    iVar = iVar4;
                                    z9 = z21111111111110;
                                    z7 = z22;
                                    str2 = str5;
                                }
                            } else {
                                iVar4 = iVar3;
                            }
                            z7 = z22;
                            iVar = iVar4;
                            str2 = str5;
                            z9 = z20;
                            z8 = false;
                        } else {
                            z10 = z21;
                        }
                        if ((j9 & 140737488355328L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean = iVar3.f64464m;
                            } else {
                                observableBoolean = null;
                            }
                            iVar4 = iVar3;
                            R(17, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z21111111111111 = observableBoolean.b;
                                boolean z21111111111112 = z20;
                                z8 = z21111111111111;
                                iVar = iVar4;
                                z9 = z21111111111112;
                                z7 = z22;
                                str2 = str5;
                            }
                        } else {
                            iVar4 = iVar3;
                        }
                        z7 = z22;
                        iVar = iVar4;
                        str2 = str5;
                        z9 = z20;
                        z8 = false;
                    } else {
                        z20 = z19;
                    }
                    if ((j9 & 2199023255552L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean2 = iVar3.o;
                        } else {
                            observableBoolean2 = null;
                        }
                        z10 = z21;
                        R(15, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j9 & 140737488355328L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean = iVar3.f64464m;
                            } else {
                                observableBoolean = null;
                            }
                            iVar4 = iVar3;
                            R(17, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z21111111111113 = observableBoolean.b;
                                boolean z21111111111114 = z20;
                                z8 = z21111111111113;
                                iVar = iVar4;
                                z9 = z21111111111114;
                                z7 = z22;
                                str2 = str5;
                            }
                        } else {
                            iVar4 = iVar3;
                        }
                        z7 = z22;
                        iVar = iVar4;
                        str2 = str5;
                        z9 = z20;
                        z8 = false;
                    } else {
                        z10 = z21;
                    }
                    if ((j9 & 140737488355328L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean = iVar3.f64464m;
                        } else {
                            observableBoolean = null;
                        }
                        iVar4 = iVar3;
                        R(17, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z21111111111115 = observableBoolean.b;
                            boolean z21111111111116 = z20;
                            z8 = z21111111111115;
                            iVar = iVar4;
                            z9 = z21111111111116;
                            z7 = z22;
                            str2 = str5;
                        }
                    } else {
                        iVar4 = iVar3;
                    }
                    z7 = z22;
                    iVar = iVar4;
                    str2 = str5;
                    z9 = z20;
                    z8 = false;
                } else {
                    i7 = i12;
                }
                if ((j9 & 34359738368L) != 0) {
                    if (iVar3 != null) {
                        observableBoolean3 = iVar3.t;
                    } else {
                        observableBoolean3 = null;
                    }
                    z20 = z19;
                    R(14, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j9 & 2199023255552L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean2 = iVar3.o;
                        } else {
                            observableBoolean2 = null;
                        }
                        z10 = z21;
                        R(15, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j9 & 140737488355328L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean = iVar3.f64464m;
                            } else {
                                observableBoolean = null;
                            }
                            iVar4 = iVar3;
                            R(17, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z21111111111117 = observableBoolean.b;
                                boolean z21111111111118 = z20;
                                z8 = z21111111111117;
                                iVar = iVar4;
                                z9 = z21111111111118;
                                z7 = z22;
                                str2 = str5;
                            }
                        } else {
                            iVar4 = iVar3;
                        }
                        z7 = z22;
                        iVar = iVar4;
                        str2 = str5;
                        z9 = z20;
                        z8 = false;
                    } else {
                        z10 = z21;
                    }
                    if ((j9 & 140737488355328L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean = iVar3.f64464m;
                        } else {
                            observableBoolean = null;
                        }
                        iVar4 = iVar3;
                        R(17, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z21111111111119 = observableBoolean.b;
                            boolean z211111111111110 = z20;
                            z8 = z21111111111119;
                            iVar = iVar4;
                            z9 = z211111111111110;
                            z7 = z22;
                            str2 = str5;
                        }
                    } else {
                        iVar4 = iVar3;
                    }
                    z7 = z22;
                    iVar = iVar4;
                    str2 = str5;
                    z9 = z20;
                    z8 = false;
                } else {
                    z20 = z19;
                }
                if ((j9 & 2199023255552L) != 0) {
                    if (iVar3 != null) {
                        observableBoolean2 = iVar3.o;
                    } else {
                        observableBoolean2 = null;
                    }
                    z10 = z21;
                    R(15, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j9 & 140737488355328L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean = iVar3.f64464m;
                        } else {
                            observableBoolean = null;
                        }
                        iVar4 = iVar3;
                        R(17, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z211111111111111 = observableBoolean.b;
                            boolean z211111111111112 = z20;
                            z8 = z211111111111111;
                            iVar = iVar4;
                            z9 = z211111111111112;
                            z7 = z22;
                            str2 = str5;
                        }
                    } else {
                        iVar4 = iVar3;
                    }
                    z7 = z22;
                    iVar = iVar4;
                    str2 = str5;
                    z9 = z20;
                    z8 = false;
                } else {
                    z10 = z21;
                }
                if ((j9 & 140737488355328L) != 0) {
                    if (iVar3 != null) {
                        observableBoolean = iVar3.f64464m;
                    } else {
                        observableBoolean = null;
                    }
                    iVar4 = iVar3;
                    R(17, observableBoolean);
                    if (observableBoolean != null) {
                        boolean z211111111111113 = observableBoolean.b;
                        boolean z211111111111114 = z20;
                        z8 = z211111111111113;
                        iVar = iVar4;
                        z9 = z211111111111114;
                        z7 = z22;
                        str2 = str5;
                    }
                } else {
                    iVar4 = iVar3;
                }
                z7 = z22;
                iVar = iVar4;
                str2 = str5;
                z9 = z20;
                z8 = false;
            } else {
                f3 = f2;
                iVar = null;
                str2 = null;
                z7 = false;
                i7 = 0;
                z8 = false;
                z9 = false;
                z10 = false;
                z11 = false;
            }
            if ((j9 & 12632576) != 0) {
                if (!z4) {
                    z11 = false;
                }
                if ((j9 & 12599808) != 0) {
                    if (z11) {
                        j14 = j9 | 134217728;
                    } else {
                        j14 = j9 | 67108864;
                    }
                    z12 = z11;
                    j9 = j14;
                } else {
                    z12 = z11;
                }
            } else {
                z12 = false;
            }
            if ((j9 & 13631490) != 0) {
                if (!z5) {
                    z6 = false;
                }
                z13 = z6;
            } else {
                z13 = false;
            }
            if ((j9 & 12599808) != 0) {
                if (!z4) {
                    z10 = false;
                }
                z14 = z10;
            } else {
                z14 = false;
            }
            if ((j9 & 12584960) != 0) {
                if (!z4) {
                    i7 = 0;
                }
                i8 = i7;
            } else {
                i8 = 0;
            }
            if ((j9 & 12616192) != 0) {
                if (!z4) {
                    z7 = false;
                }
                z15 = z7;
            } else {
                z15 = false;
            }
            if ((j9 & 12582976) != 0) {
                if (!z4) {
                    str2 = "";
                }
                str3 = str2;
            } else {
                str3 = null;
            }
            if ((j9 & 12713984) != 0) {
                if (!z4) {
                    z8 = false;
                }
                z16 = z8;
            } else {
                z16 = false;
            }
            j10 = j9 & 14688256;
            if (j10 != 0) {
                if (!z4) {
                    z9 = false;
                }
                if (j10 != 0) {
                    if (z9) {
                        j9 |= 8589934592L;
                    } else {
                        j9 |= 4294967296L;
                    }
                }
            } else {
                z9 = false;
            }
            j11 = j9 & 12910592;
            if (j11 != 0) {
                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            } else if (z3) {
                dimension = this.D.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_6dp);
            } else {
                dimension = f3;
            }
            if ((j9 & 4294967296L) != 0) {
                if (yVar != null) {
                    iVarS4 = yVar.S4();
                } else {
                    iVarS4 = null;
                }
                if (iVarS4 != null) {
                    observableInt = iVarS4.K;
                } else {
                    observableInt = null;
                }
                i9 = i8;
                R(21, observableInt);
                iN = observableInt != null ? observableInt.b : 0;
                if ((j9 & 134217728) == 0) {
                    bVar = null;
                } else {
                    if (jVarI5 != null) {
                        iVar2 = jVarI5.f64476m;
                    } else {
                        iVar2 = iVar;
                    }
                    if (iVar2 != null) {
                        bVar = iVar2.n;
                    } else {
                        bVar = null;
                    }
                }
                j12 = j9 & 12599808;
                if (j12 != 0 || !z12) {
                    bVar = null;
                }
                j13 = j9 & 14688256;
                if (j13 != 0) {
                    iN = 0;
                } else if (z9) {
                    iN = z.n(this.D, R.color.transparent);
                }
                if ((j9 & 12582944) != 0) {
                    com.facebook.appevents.c.z0(this.w.f10142e, z2);
                }
                if ((j9 & 12582928) != 0) {
                    view = this.w.f10142e;
                    WeakHashMap weakHashMap = in.swiggy.android.food.utils.f.f51088a;
                    view.getClass();
                    tag = view.getTag(in.swiggy.android.food.d.tag_bl_pathways_collapse_state);
                    bVar2 = bVar;
                    if (tag instanceof Boolean) {
                        bool2 = (Boolean) tag;
                    } else {
                        bool2 = null;
                    }
                    if (Intrinsics.e(bool2, Boolean.valueOf(z))) {
                        if (z) {
                            tag5 = view.getTag(in.swiggy.android.food.d.tag_bl_pathways_expanded_height);
                            if (tag5 instanceof Integer) {
                                num3 = (Integer) tag5;
                            } else {
                                num3 = null;
                            }
                            if (num3 == null) {
                                height2 = view.getHeight();
                                numValueOf2 = Integer.valueOf(height2);
                                if (height2 <= 0) {
                                    numValueOf2 = null;
                                }
                                if (numValueOf2 == null) {
                                    measuredHeight2 = view.getMeasuredHeight();
                                    numValueOf2 = Integer.valueOf(measuredHeight2);
                                    if (measuredHeight2 <= 0) {
                                        numValueOf2 = null;
                                    }
                                }
                                iIntValue3 = numValueOf2.intValue();
                            } else {
                                if (num3.intValue() <= 0) {
                                    num3 = null;
                                }
                                if (num3 != null) {
                                    iIntValue3 = num3.intValue();
                                } else {
                                    height2 = view.getHeight();
                                    numValueOf2 = Integer.valueOf(height2);
                                    if (height2 <= 0) {
                                        numValueOf2 = null;
                                    }
                                    if (numValueOf2 == null) {
                                        measuredHeight2 = view.getMeasuredHeight();
                                        numValueOf2 = Integer.valueOf(measuredHeight2);
                                        if (measuredHeight2 <= 0) {
                                            numValueOf2 = null;
                                        }
                                    }
                                    iIntValue3 = numValueOf2.intValue();
                                }
                            }
                            z17 = z16;
                            view.setTag(in.swiggy.android.food.d.tag_bl_pathways_expanded_height, Integer.valueOf(iIntValue3));
                            if (view.getHeight() != 0) {
                                layoutParams3 = view.getLayoutParams();
                                if (layoutParams3 != null) {
                                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                    return;
                                } else {
                                    layoutParams3.height = 0;
                                    view.setLayoutParams(layoutParams3);
                                }
                            }
                            view.setTranslationY(-iIntValue3);
                            view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            i10 = i2;
                            f4 = dimension;
                        }
                        z17 = z16;
                        i11 = i2;
                        f4 = dimension;
                        i10 = i11;
                    } else {
                        z17 = z16;
                        tag2 = view.getTag(in.swiggy.android.food.d.tag_bl_pathways_collapse_animator);
                        if (tag2 instanceof ValueAnimator) {
                            valueAnimator = (ValueAnimator) tag2;
                        } else {
                            valueAnimator = null;
                        }
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        if (z != 0) {
                            tag4 = view.getTag(in.swiggy.android.food.d.tag_bl_pathways_expanded_height);
                            if (tag4 instanceof Integer) {
                                num2 = (Integer) tag4;
                            } else {
                                num2 = null;
                            }
                            if (num2 != null || num2.intValue() <= 0) {
                                num2 = null;
                            }
                            height = view.getHeight();
                            numValueOf = Integer.valueOf(height);
                            if (height <= 0) {
                                numValueOf = null;
                            }
                            if (numValueOf == null) {
                                measuredHeight = view.getMeasuredHeight();
                                numValueOf = Integer.valueOf(measuredHeight);
                                if (measuredHeight <= 0) {
                                    numValueOf = null;
                                }
                            }
                            if (num2 != null) {
                                iIntValue = num2.intValue();
                            } else if (numValueOf != null) {
                                iIntValue = numValueOf.intValue();
                            } else {
                                i11 = i2;
                                f4 = dimension;
                            }
                            if (numValueOf != null) {
                                iIntValue2 = numValueOf.intValue();
                            } else {
                                iIntValue2 = iIntValue;
                            }
                            if (num2 == null) {
                                view.setTag(in.swiggy.android.food.d.tag_bl_pathways_expanded_height, Integer.valueOf(iIntValue));
                            }
                            view.setTag(in.swiggy.android.food.d.tag_bl_pathways_collapse_state, Boolean.TRUE);
                            final float translationY = view.getTranslationY();
                            final float f5 = -iIntValue;
                            final float alpha = view.getAlpha();
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                            i11 = i2;
                            f4 = dimension;
                            valueAnimatorOfFloat.setDuration(300L);
                            valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
                            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.swiggy.android.food.utils.b
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                    valueAnimator2.getClass();
                                    float animatedFraction = valueAnimator2.getAnimatedFraction();
                                    int i15 = iIntValue2;
                                    int i16 = (int) (((0 - i15) * animatedFraction) + i15);
                                    View view2 = view;
                                    ViewGroup.LayoutParams layoutParams4 = view2.getLayoutParams();
                                    if (layoutParams4 == null) {
                                        com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                        return;
                                    }
                                    layoutParams4.height = i16;
                                    view2.setLayoutParams(layoutParams4);
                                    float f6 = f5;
                                    float f7 = translationY;
                                    view2.setTranslationY(((f6 - f7) * animatedFraction) + f7);
                                    float f8 = alpha;
                                    view2.setAlpha(((in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO - f8) * animatedFraction) + f8);
                                }
                            });
                            valueAnimatorOfFloat.addListener(new in.swiggy.android.food.utils.c(view, 0));
                            view.setTag(in.swiggy.android.food.d.tag_bl_pathways_collapse_animator, valueAnimatorOfFloat);
                            valueAnimatorOfFloat.start();
                        } else {
                            i11 = i2;
                            f4 = dimension;
                            tag3 = view.getTag(in.swiggy.android.food.d.tag_bl_pathways_expanded_height);
                            if (tag3 instanceof Integer) {
                                num = (Integer) tag3;
                            } else {
                                num = null;
                            }
                            if (num != null || num.intValue() <= 0) {
                                num = null;
                            }
                            view.setTag(in.swiggy.android.food.d.tag_bl_pathways_collapse_state, Boolean.FALSE);
                            if (num == null) {
                                view.setAlpha(1.0f);
                                view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                layoutParams2 = view.getLayoutParams();
                                if (layoutParams2 != null) {
                                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                    return;
                                } else {
                                    layoutParams2.height = -2;
                                    view.setLayoutParams(layoutParams2);
                                }
                            } else {
                                view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                layoutParams = view.getLayoutParams();
                                if (layoutParams != null) {
                                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                    return;
                                }
                                layoutParams.height = num.intValue();
                                view.setLayoutParams(layoutParams);
                                in.swiggy.android.food.utils.a aVar = new in.swiggy.android.food.utils.a(view, 0);
                                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                                valueAnimatorOfFloat2.setDuration(200L);
                                valueAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
                                valueAnimatorOfFloat2.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(view, 8));
                                i10 = i11;
                                valueAnimatorOfFloat2.addListener(new e1(view, aVar, false, 5));
                                view.setTag(in.swiggy.android.food.d.tag_bl_pathways_collapse_animator, valueAnimatorOfFloat2);
                                valueAnimatorOfFloat2.start();
                            }
                        }
                        i10 = i11;
                    }
                } else {
                    z17 = z16;
                    i10 = i2;
                    f4 = dimension;
                    bVar2 = bVar;
                }
                if ((j9 & 12582912) != 0) {
                    this.w.Z(fVarE);
                    this.y.a0(yVar);
                    if (this.z.m()) {
                        ((z) this.z.b).N(225, yVar);
                    }
                    this.B.a0(str);
                    this.B.c0(yVar);
                    this.C.c0(yVar);
                }
                if ((j9 & 13631490) != 0) {
                    com.facebook.appevents.c.z0(this.x, z13);
                }
                if ((j9 & 8388608) != 0) {
                    l lVar = this.y;
                    bool = Boolean.TRUE;
                    lVar.Z(bool);
                    if (this.z.m()) {
                        ((z) this.z.b).N(15, Boolean.FALSE);
                    }
                    if (this.z.m()) {
                        ((z) this.z.b).N(99, bool);
                    }
                    this.B.Z(false);
                    this.C.Z(false);
                    this.C.a0(false);
                    com.facebook.appevents.c.o0(this.G, this.K);
                }
                if ((j9 & j5) != 0) {
                    if (!this.z.m()) {
                        kotlin.jvm.internal.m.d((ViewStub) this.z.f6552a, i5);
                    }
                    kotlin.jvm.internal.m.d(this.C.f10142e, i4);
                }
                if ((j9 & j4) != 0 && z.p >= 11) {
                    this.D.setTranslationY(i3);
                }
                if ((j9 & 12583936) != 0) {
                    v.F(this.D, i6);
                }
                if (j13 != 0 && z.p >= 16) {
                    this.D.setBackground(new ColorDrawable(iN));
                }
                if (j11 != 0 && z.p >= 21) {
                    this.D.setElevation(f4);
                }
                if ((j9 & j3) != 0) {
                    com.facebook.appevents.c.k0(this.J, i10);
                }
                if ((j9 & 12713984) != 0) {
                    com.facebook.appevents.c.z0(this.F, z17);
                }
                if ((j9 & 12584960) != 0) {
                    com.facebook.appevents.c.k0(this.G, i9);
                }
                if ((j9 & 12582976) != 0) {
                    androidx.compose.foundation.text.contextmenu.internal.z.D(this.G, str3);
                }
                if ((j9 & 12616192) != 0) {
                    com.facebook.appevents.ml.g.y(this.H, z12, z15);
                }
                if (j12 != 0) {
                    frameLayout = this.H;
                    frameLayout.getClass();
                    if (bVar2 != null) {
                        frameLayout.setOnTouchListener(new in.swiggy.android.searchcommons.d(z14, bVar2, frameLayout));
                    } else {
                        frameLayout.setOnTouchListener(null);
                    }
                }
                this.y.h();
                this.C.h();
                this.w.h();
                this.B.h();
                zVar = (z) this.z.b;
                if (zVar != null) {
                    zVar.h();
                }
                zVar2 = (z) this.A.b;
                if (zVar2 != null) {
                    zVar2.h();
                }
            }
            i9 = i8;
            if ((j9 & 134217728) == 0) {
                bVar = null;
            } else {
                if (jVarI5 != null) {
                    iVar2 = jVarI5.f64476m;
                } else {
                    iVar2 = iVar;
                }
                if (iVar2 != null) {
                    bVar = iVar2.n;
                } else {
                    bVar = null;
                }
            }
            j12 = j9 & 12599808;
            if (j12 != 0) {
                bVar = null;
            } else {
                bVar = null;
            }
            j13 = j9 & 14688256;
            if (j13 != 0) {
                iN = 0;
            } else if (z9) {
                iN = z.n(this.D, R.color.transparent);
            }
            if ((j9 & 12582944) != 0) {
                com.facebook.appevents.c.z0(this.w.f10142e, z2);
            }
            if ((j9 & 12582928) != 0) {
                view = this.w.f10142e;
                WeakHashMap weakHashMap2 = in.swiggy.android.food.utils.f.f51088a;
                view.getClass();
                tag = view.getTag(in.swiggy.android.food.d.tag_bl_pathways_collapse_state);
                bVar2 = bVar;
                if (tag instanceof Boolean) {
                    bool2 = (Boolean) tag;
                } else {
                    bool2 = null;
                }
                if (Intrinsics.e(bool2, Boolean.valueOf(z))) {
                    if (z) {
                        tag5 = view.getTag(in.swiggy.android.food.d.tag_bl_pathways_expanded_height);
                        if (tag5 instanceof Integer) {
                            num3 = (Integer) tag5;
                        } else {
                            num3 = null;
                        }
                        if (num3 == null) {
                            height2 = view.getHeight();
                            numValueOf2 = Integer.valueOf(height2);
                            if (height2 <= 0) {
                                numValueOf2 = null;
                            }
                            if (numValueOf2 == null) {
                                measuredHeight2 = view.getMeasuredHeight();
                                numValueOf2 = Integer.valueOf(measuredHeight2);
                                if (measuredHeight2 <= 0) {
                                    numValueOf2 = null;
                                }
                            }
                            iIntValue3 = numValueOf2.intValue();
                        } else {
                            if (num3.intValue() <= 0) {
                                num3 = null;
                            }
                            if (num3 != null) {
                                iIntValue3 = num3.intValue();
                            } else {
                                height2 = view.getHeight();
                                numValueOf2 = Integer.valueOf(height2);
                                if (height2 <= 0) {
                                    numValueOf2 = null;
                                }
                                if (numValueOf2 == null) {
                                    measuredHeight2 = view.getMeasuredHeight();
                                    numValueOf2 = Integer.valueOf(measuredHeight2);
                                    if (measuredHeight2 <= 0) {
                                        numValueOf2 = null;
                                    }
                                }
                                iIntValue3 = numValueOf2.intValue();
                            }
                        }
                        z17 = z16;
                        view.setTag(in.swiggy.android.food.d.tag_bl_pathways_expanded_height, Integer.valueOf(iIntValue3));
                        if (view.getHeight() != 0) {
                            layoutParams3 = view.getLayoutParams();
                            if (layoutParams3 != null) {
                                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                return;
                            } else {
                                layoutParams3.height = 0;
                                view.setLayoutParams(layoutParams3);
                            }
                        }
                        view.setTranslationY(-iIntValue3);
                        view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        i10 = i2;
                        f4 = dimension;
                    }
                    z17 = z16;
                    i11 = i2;
                    f4 = dimension;
                    i10 = i11;
                } else {
                    z17 = z16;
                    tag2 = view.getTag(in.swiggy.android.food.d.tag_bl_pathways_collapse_animator);
                    if (tag2 instanceof ValueAnimator) {
                        valueAnimator = (ValueAnimator) tag2;
                    } else {
                        valueAnimator = null;
                    }
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (z != 0) {
                        tag4 = view.getTag(in.swiggy.android.food.d.tag_bl_pathways_expanded_height);
                        if (tag4 instanceof Integer) {
                            num2 = (Integer) tag4;
                        } else {
                            num2 = null;
                        }
                        if (num2 != null) {
                            num2 = null;
                        } else {
                            num2 = null;
                        }
                        height = view.getHeight();
                        numValueOf = Integer.valueOf(height);
                        if (height <= 0) {
                            numValueOf = null;
                        }
                        if (numValueOf == null) {
                            measuredHeight = view.getMeasuredHeight();
                            numValueOf = Integer.valueOf(measuredHeight);
                            if (measuredHeight <= 0) {
                                numValueOf = null;
                            }
                        }
                        if (num2 != null) {
                            iIntValue = num2.intValue();
                        } else if (numValueOf != null) {
                            iIntValue = numValueOf.intValue();
                        } else {
                            i11 = i2;
                            f4 = dimension;
                        }
                        if (numValueOf != null) {
                            iIntValue2 = numValueOf.intValue();
                        } else {
                            iIntValue2 = iIntValue;
                        }
                        if (num2 == null) {
                            view.setTag(in.swiggy.android.food.d.tag_bl_pathways_expanded_height, Integer.valueOf(iIntValue));
                        }
                        view.setTag(in.swiggy.android.food.d.tag_bl_pathways_collapse_state, Boolean.TRUE);
                        final float translationY2 = view.getTranslationY();
                        final float f6 = -iIntValue;
                        final float alpha2 = view.getAlpha();
                        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                        i11 = i2;
                        f4 = dimension;
                        valueAnimatorOfFloat3.setDuration(300L);
                        valueAnimatorOfFloat3.setInterpolator(new DecelerateInterpolator());
                        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.swiggy.android.food.utils.b
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                valueAnimator2.getClass();
                                float animatedFraction = valueAnimator2.getAnimatedFraction();
                                int i15 = iIntValue2;
                                int i16 = (int) (((0 - i15) * animatedFraction) + i15);
                                View view2 = view;
                                ViewGroup.LayoutParams layoutParams4 = view2.getLayoutParams();
                                if (layoutParams4 == null) {
                                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                    return;
                                }
                                layoutParams4.height = i16;
                                view2.setLayoutParams(layoutParams4);
                                float f7 = f6;
                                float f8 = translationY2;
                                view2.setTranslationY(((f7 - f8) * animatedFraction) + f8);
                                float f9 = alpha2;
                                view2.setAlpha(((in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO - f9) * animatedFraction) + f9);
                            }
                        });
                        valueAnimatorOfFloat3.addListener(new in.swiggy.android.food.utils.c(view, 0));
                        view.setTag(in.swiggy.android.food.d.tag_bl_pathways_collapse_animator, valueAnimatorOfFloat3);
                        valueAnimatorOfFloat3.start();
                    } else {
                        i11 = i2;
                        f4 = dimension;
                        tag3 = view.getTag(in.swiggy.android.food.d.tag_bl_pathways_expanded_height);
                        if (tag3 instanceof Integer) {
                            num = (Integer) tag3;
                        } else {
                            num = null;
                        }
                        if (num != null) {
                            num = null;
                        } else {
                            num = null;
                        }
                        view.setTag(in.swiggy.android.food.d.tag_bl_pathways_collapse_state, Boolean.FALSE);
                        if (num == null) {
                            view.setAlpha(1.0f);
                            view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            layoutParams2 = view.getLayoutParams();
                            if (layoutParams2 != null) {
                                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                return;
                            } else {
                                layoutParams2.height = -2;
                                view.setLayoutParams(layoutParams2);
                            }
                        } else {
                            view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            layoutParams = view.getLayoutParams();
                            if (layoutParams != null) {
                                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                return;
                            }
                            layoutParams.height = num.intValue();
                            view.setLayoutParams(layoutParams);
                            in.swiggy.android.food.utils.a aVar2 = new in.swiggy.android.food.utils.a(view, 0);
                            ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                            valueAnimatorOfFloat4.setDuration(200L);
                            valueAnimatorOfFloat4.setInterpolator(new DecelerateInterpolator());
                            valueAnimatorOfFloat4.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(view, 8));
                            i10 = i11;
                            valueAnimatorOfFloat4.addListener(new e1(view, aVar2, false, 5));
                            view.setTag(in.swiggy.android.food.d.tag_bl_pathways_collapse_animator, valueAnimatorOfFloat4);
                            valueAnimatorOfFloat4.start();
                        }
                    }
                    i10 = i11;
                }
            } else {
                z17 = z16;
                i10 = i2;
                f4 = dimension;
                bVar2 = bVar;
            }
            if ((j9 & 12582912) != 0) {
                this.w.Z(fVarE);
                this.y.a0(yVar);
                if (this.z.m()) {
                    ((z) this.z.b).N(225, yVar);
                }
                this.B.a0(str);
                this.B.c0(yVar);
                this.C.c0(yVar);
            }
            if ((j9 & 13631490) != 0) {
                com.facebook.appevents.c.z0(this.x, z13);
            }
            if ((j9 & 8388608) != 0) {
                l lVar2 = this.y;
                bool = Boolean.TRUE;
                lVar2.Z(bool);
                if (this.z.m()) {
                    ((z) this.z.b).N(15, Boolean.FALSE);
                }
                if (this.z.m()) {
                    ((z) this.z.b).N(99, bool);
                }
                this.B.Z(false);
                this.C.Z(false);
                this.C.a0(false);
                com.facebook.appevents.c.o0(this.G, this.K);
            }
            if ((j9 & j5) != 0) {
                if (!this.z.m()) {
                    kotlin.jvm.internal.m.d((ViewStub) this.z.f6552a, i5);
                }
                kotlin.jvm.internal.m.d(this.C.f10142e, i4);
            }
            if ((j9 & j4) != 0) {
                this.D.setTranslationY(i3);
            }
            if ((j9 & 12583936) != 0) {
                v.F(this.D, i6);
            }
            if (j13 != 0) {
                this.D.setBackground(new ColorDrawable(iN));
            }
            if (j11 != 0) {
                this.D.setElevation(f4);
            }
            if ((j9 & j3) != 0) {
                com.facebook.appevents.c.k0(this.J, i10);
            }
            if ((j9 & 12713984) != 0) {
                com.facebook.appevents.c.z0(this.F, z17);
            }
            if ((j9 & 12584960) != 0) {
                com.facebook.appevents.c.k0(this.G, i9);
            }
            if ((j9 & 12582976) != 0) {
                androidx.compose.foundation.text.contextmenu.internal.z.D(this.G, str3);
            }
            if ((j9 & 12616192) != 0) {
                com.facebook.appevents.ml.g.y(this.H, z12, z15);
            }
            if (j12 != 0) {
                frameLayout = this.H;
                frameLayout.getClass();
                if (bVar2 != null) {
                    frameLayout.setOnTouchListener(new in.swiggy.android.searchcommons.d(z14, bVar2, frameLayout));
                } else {
                    frameLayout.setOnTouchListener(null);
                }
            }
            this.y.h();
            this.C.h();
            this.w.h();
            this.B.h();
            zVar = (z) this.z.b;
            if (zVar != null) {
                zVar.h();
            }
            zVar2 = (z) this.A.b;
            if (zVar2 != null) {
                zVar2.h();
            }
        }
        j6 = j2;
        j7 = j6 & FileUtils.ONE_PB;
        z6 = z26;
        if (j7 != 0) {
            if (yVar != null) {
                f0Var = yVar.f50974m;
            }
            if (f0Var != null) {
                observableBoolean6 = f0Var.v;
            } else {
                observableBoolean6 = null;
            }
            R(16, observableBoolean6);
            if (observableBoolean6 != null) {
                z23 = observableBoolean6.b;
            } else {
                z23 = false;
            }
            if (j7 != 0) {
                if (z23) {
                    j15 = 137438953472L;
                } else {
                    j15 = 68719476736L;
                }
                j6 |= j15;
            }
            if (z23) {
                dimension2 = this.D.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_8dp);
            } else {
                dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            f2 = dimension2;
        } else {
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        j8 = j6;
        j9 = j8;
        if ((j8 & 741655489544192L) != 0) {
            if (jVarI5 != null) {
                iVar3 = jVarI5.f64476m;
            } else {
                iVar3 = null;
            }
            if ((j9 & 35184372088832L) != 0) {
                if (iVar3 != null) {
                    observableField = iVar3.f64460i;
                } else {
                    observableField = null;
                }
                f3 = f2;
                R(6, observableField);
                if (observableField != null) {
                }
                if ((j9 & 536870912) != 0) {
                    if (iVar3 != null) {
                        observableBoolean5 = iVar3.f64459h;
                    } else {
                        observableBoolean5 = null;
                    }
                    str5 = str4;
                    R(9, observableBoolean5);
                    if (observableBoolean5 != null) {
                    }
                    if ((j9 & 549755813888L) != 0) {
                        if (iVar3 != null) {
                            observableInt2 = iVar3.f64461j;
                        } else {
                            observableInt2 = null;
                        }
                        z11 = z18;
                        R(11, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j9 & 562949953421312L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean4 = iVar3.p;
                            } else {
                                observableBoolean4 = null;
                            }
                            i7 = i12;
                            R(13, observableBoolean4);
                            if (observableBoolean4 != null) {
                            }
                            if ((j9 & 34359738368L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean3 = iVar3.t;
                                } else {
                                    observableBoolean3 = null;
                                }
                                z20 = z19;
                                R(14, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j9 & 2199023255552L) != 0) {
                                    if (iVar3 != null) {
                                        observableBoolean2 = iVar3.o;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    z10 = z21;
                                    R(15, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                    }
                                    if ((j9 & 140737488355328L) != 0) {
                                        if (iVar3 != null) {
                                            observableBoolean = iVar3.f64464m;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        iVar4 = iVar3;
                                        R(17, observableBoolean);
                                        if (observableBoolean != null) {
                                            boolean z211111111111115 = observableBoolean.b;
                                            boolean z211111111111116 = z20;
                                            z8 = z211111111111115;
                                            iVar = iVar4;
                                            z9 = z211111111111116;
                                            z7 = z22;
                                            str2 = str5;
                                        }
                                    } else {
                                        iVar4 = iVar3;
                                    }
                                    z7 = z22;
                                    iVar = iVar4;
                                    str2 = str5;
                                    z9 = z20;
                                    z8 = false;
                                } else {
                                    z10 = z21;
                                }
                                if ((j9 & 140737488355328L) != 0) {
                                    if (iVar3 != null) {
                                        observableBoolean = iVar3.f64464m;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    iVar4 = iVar3;
                                    R(17, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z211111111111117 = observableBoolean.b;
                                        boolean z211111111111118 = z20;
                                        z8 = z211111111111117;
                                        iVar = iVar4;
                                        z9 = z211111111111118;
                                        z7 = z22;
                                        str2 = str5;
                                    }
                                } else {
                                    iVar4 = iVar3;
                                }
                                z7 = z22;
                                iVar = iVar4;
                                str2 = str5;
                                z9 = z20;
                                z8 = false;
                            } else {
                                z20 = z19;
                            }
                            if ((j9 & 2199023255552L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean2 = iVar3.o;
                                } else {
                                    observableBoolean2 = null;
                                }
                                z10 = z21;
                                R(15, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j9 & 140737488355328L) != 0) {
                                    if (iVar3 != null) {
                                        observableBoolean = iVar3.f64464m;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    iVar4 = iVar3;
                                    R(17, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z211111111111119 = observableBoolean.b;
                                        boolean z2111111111111110 = z20;
                                        z8 = z211111111111119;
                                        iVar = iVar4;
                                        z9 = z2111111111111110;
                                        z7 = z22;
                                        str2 = str5;
                                    }
                                } else {
                                    iVar4 = iVar3;
                                }
                                z7 = z22;
                                iVar = iVar4;
                                str2 = str5;
                                z9 = z20;
                                z8 = false;
                            } else {
                                z10 = z21;
                            }
                            if ((j9 & 140737488355328L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean = iVar3.f64464m;
                                } else {
                                    observableBoolean = null;
                                }
                                iVar4 = iVar3;
                                R(17, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z2111111111111111 = observableBoolean.b;
                                    boolean z2111111111111112 = z20;
                                    z8 = z2111111111111111;
                                    iVar = iVar4;
                                    z9 = z2111111111111112;
                                    z7 = z22;
                                    str2 = str5;
                                }
                            } else {
                                iVar4 = iVar3;
                            }
                            z7 = z22;
                            iVar = iVar4;
                            str2 = str5;
                            z9 = z20;
                            z8 = false;
                        } else {
                            i7 = i12;
                        }
                        if ((j9 & 34359738368L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean3 = iVar3.t;
                            } else {
                                observableBoolean3 = null;
                            }
                            z20 = z19;
                            R(14, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j9 & 2199023255552L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean2 = iVar3.o;
                                } else {
                                    observableBoolean2 = null;
                                }
                                z10 = z21;
                                R(15, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j9 & 140737488355328L) != 0) {
                                    if (iVar3 != null) {
                                        observableBoolean = iVar3.f64464m;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    iVar4 = iVar3;
                                    R(17, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z2111111111111113 = observableBoolean.b;
                                        boolean z2111111111111114 = z20;
                                        z8 = z2111111111111113;
                                        iVar = iVar4;
                                        z9 = z2111111111111114;
                                        z7 = z22;
                                        str2 = str5;
                                    }
                                } else {
                                    iVar4 = iVar3;
                                }
                                z7 = z22;
                                iVar = iVar4;
                                str2 = str5;
                                z9 = z20;
                                z8 = false;
                            } else {
                                z10 = z21;
                            }
                            if ((j9 & 140737488355328L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean = iVar3.f64464m;
                                } else {
                                    observableBoolean = null;
                                }
                                iVar4 = iVar3;
                                R(17, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z2111111111111115 = observableBoolean.b;
                                    boolean z2111111111111116 = z20;
                                    z8 = z2111111111111115;
                                    iVar = iVar4;
                                    z9 = z2111111111111116;
                                    z7 = z22;
                                    str2 = str5;
                                }
                            } else {
                                iVar4 = iVar3;
                            }
                            z7 = z22;
                            iVar = iVar4;
                            str2 = str5;
                            z9 = z20;
                            z8 = false;
                        } else {
                            z20 = z19;
                        }
                        if ((j9 & 2199023255552L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean2 = iVar3.o;
                            } else {
                                observableBoolean2 = null;
                            }
                            z10 = z21;
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j9 & 140737488355328L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean = iVar3.f64464m;
                                } else {
                                    observableBoolean = null;
                                }
                                iVar4 = iVar3;
                                R(17, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z2111111111111117 = observableBoolean.b;
                                    boolean z2111111111111118 = z20;
                                    z8 = z2111111111111117;
                                    iVar = iVar4;
                                    z9 = z2111111111111118;
                                    z7 = z22;
                                    str2 = str5;
                                }
                            } else {
                                iVar4 = iVar3;
                            }
                            z7 = z22;
                            iVar = iVar4;
                            str2 = str5;
                            z9 = z20;
                            z8 = false;
                        } else {
                            z10 = z21;
                        }
                        if ((j9 & 140737488355328L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean = iVar3.f64464m;
                            } else {
                                observableBoolean = null;
                            }
                            iVar4 = iVar3;
                            R(17, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z2111111111111119 = observableBoolean.b;
                                boolean z21111111111111110 = z20;
                                z8 = z2111111111111119;
                                iVar = iVar4;
                                z9 = z21111111111111110;
                                z7 = z22;
                                str2 = str5;
                            }
                        } else {
                            iVar4 = iVar3;
                        }
                        z7 = z22;
                        iVar = iVar4;
                        str2 = str5;
                        z9 = z20;
                        z8 = false;
                    } else {
                        z11 = z18;
                    }
                    if ((j9 & 562949953421312L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean4 = iVar3.p;
                        } else {
                            observableBoolean4 = null;
                        }
                        i7 = i12;
                        R(13, observableBoolean4);
                        if (observableBoolean4 != null) {
                        }
                        if ((j9 & 34359738368L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean3 = iVar3.t;
                            } else {
                                observableBoolean3 = null;
                            }
                            z20 = z19;
                            R(14, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j9 & 2199023255552L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean2 = iVar3.o;
                                } else {
                                    observableBoolean2 = null;
                                }
                                z10 = z21;
                                R(15, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j9 & 140737488355328L) != 0) {
                                    if (iVar3 != null) {
                                        observableBoolean = iVar3.f64464m;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    iVar4 = iVar3;
                                    R(17, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z21111111111111111 = observableBoolean.b;
                                        boolean z21111111111111112 = z20;
                                        z8 = z21111111111111111;
                                        iVar = iVar4;
                                        z9 = z21111111111111112;
                                        z7 = z22;
                                        str2 = str5;
                                    }
                                } else {
                                    iVar4 = iVar3;
                                }
                                z7 = z22;
                                iVar = iVar4;
                                str2 = str5;
                                z9 = z20;
                                z8 = false;
                            } else {
                                z10 = z21;
                            }
                            if ((j9 & 140737488355328L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean = iVar3.f64464m;
                                } else {
                                    observableBoolean = null;
                                }
                                iVar4 = iVar3;
                                R(17, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z21111111111111113 = observableBoolean.b;
                                    boolean z21111111111111114 = z20;
                                    z8 = z21111111111111113;
                                    iVar = iVar4;
                                    z9 = z21111111111111114;
                                    z7 = z22;
                                    str2 = str5;
                                }
                            } else {
                                iVar4 = iVar3;
                            }
                            z7 = z22;
                            iVar = iVar4;
                            str2 = str5;
                            z9 = z20;
                            z8 = false;
                        } else {
                            z20 = z19;
                        }
                        if ((j9 & 2199023255552L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean2 = iVar3.o;
                            } else {
                                observableBoolean2 = null;
                            }
                            z10 = z21;
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j9 & 140737488355328L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean = iVar3.f64464m;
                                } else {
                                    observableBoolean = null;
                                }
                                iVar4 = iVar3;
                                R(17, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z21111111111111115 = observableBoolean.b;
                                    boolean z21111111111111116 = z20;
                                    z8 = z21111111111111115;
                                    iVar = iVar4;
                                    z9 = z21111111111111116;
                                    z7 = z22;
                                    str2 = str5;
                                }
                            } else {
                                iVar4 = iVar3;
                            }
                            z7 = z22;
                            iVar = iVar4;
                            str2 = str5;
                            z9 = z20;
                            z8 = false;
                        } else {
                            z10 = z21;
                        }
                        if ((j9 & 140737488355328L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean = iVar3.f64464m;
                            } else {
                                observableBoolean = null;
                            }
                            iVar4 = iVar3;
                            R(17, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z21111111111111117 = observableBoolean.b;
                                boolean z21111111111111118 = z20;
                                z8 = z21111111111111117;
                                iVar = iVar4;
                                z9 = z21111111111111118;
                                z7 = z22;
                                str2 = str5;
                            }
                        } else {
                            iVar4 = iVar3;
                        }
                        z7 = z22;
                        iVar = iVar4;
                        str2 = str5;
                        z9 = z20;
                        z8 = false;
                    } else {
                        i7 = i12;
                    }
                    if ((j9 & 34359738368L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean3 = iVar3.t;
                        } else {
                            observableBoolean3 = null;
                        }
                        z20 = z19;
                        R(14, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j9 & 2199023255552L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean2 = iVar3.o;
                            } else {
                                observableBoolean2 = null;
                            }
                            z10 = z21;
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j9 & 140737488355328L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean = iVar3.f64464m;
                                } else {
                                    observableBoolean = null;
                                }
                                iVar4 = iVar3;
                                R(17, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z21111111111111119 = observableBoolean.b;
                                    boolean z211111111111111110 = z20;
                                    z8 = z21111111111111119;
                                    iVar = iVar4;
                                    z9 = z211111111111111110;
                                    z7 = z22;
                                    str2 = str5;
                                }
                            } else {
                                iVar4 = iVar3;
                            }
                            z7 = z22;
                            iVar = iVar4;
                            str2 = str5;
                            z9 = z20;
                            z8 = false;
                        } else {
                            z10 = z21;
                        }
                        if ((j9 & 140737488355328L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean = iVar3.f64464m;
                            } else {
                                observableBoolean = null;
                            }
                            iVar4 = iVar3;
                            R(17, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z211111111111111111 = observableBoolean.b;
                                boolean z211111111111111112 = z20;
                                z8 = z211111111111111111;
                                iVar = iVar4;
                                z9 = z211111111111111112;
                                z7 = z22;
                                str2 = str5;
                            }
                        } else {
                            iVar4 = iVar3;
                        }
                        z7 = z22;
                        iVar = iVar4;
                        str2 = str5;
                        z9 = z20;
                        z8 = false;
                    } else {
                        z20 = z19;
                    }
                    if ((j9 & 2199023255552L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean2 = iVar3.o;
                        } else {
                            observableBoolean2 = null;
                        }
                        z10 = z21;
                        R(15, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j9 & 140737488355328L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean = iVar3.f64464m;
                            } else {
                                observableBoolean = null;
                            }
                            iVar4 = iVar3;
                            R(17, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z211111111111111113 = observableBoolean.b;
                                boolean z211111111111111114 = z20;
                                z8 = z211111111111111113;
                                iVar = iVar4;
                                z9 = z211111111111111114;
                                z7 = z22;
                                str2 = str5;
                            }
                        } else {
                            iVar4 = iVar3;
                        }
                        z7 = z22;
                        iVar = iVar4;
                        str2 = str5;
                        z9 = z20;
                        z8 = false;
                    } else {
                        z10 = z21;
                    }
                    if ((j9 & 140737488355328L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean = iVar3.f64464m;
                        } else {
                            observableBoolean = null;
                        }
                        iVar4 = iVar3;
                        R(17, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z211111111111111115 = observableBoolean.b;
                            boolean z211111111111111116 = z20;
                            z8 = z211111111111111115;
                            iVar = iVar4;
                            z9 = z211111111111111116;
                            z7 = z22;
                            str2 = str5;
                        }
                    } else {
                        iVar4 = iVar3;
                    }
                    z7 = z22;
                    iVar = iVar4;
                    str2 = str5;
                    z9 = z20;
                    z8 = false;
                } else {
                    str5 = str4;
                }
                if ((j9 & 549755813888L) != 0) {
                    if (iVar3 != null) {
                        observableInt2 = iVar3.f64461j;
                    } else {
                        observableInt2 = null;
                    }
                    z11 = z18;
                    R(11, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j9 & 562949953421312L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean4 = iVar3.p;
                        } else {
                            observableBoolean4 = null;
                        }
                        i7 = i12;
                        R(13, observableBoolean4);
                        if (observableBoolean4 != null) {
                        }
                        if ((j9 & 34359738368L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean3 = iVar3.t;
                            } else {
                                observableBoolean3 = null;
                            }
                            z20 = z19;
                            R(14, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j9 & 2199023255552L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean2 = iVar3.o;
                                } else {
                                    observableBoolean2 = null;
                                }
                                z10 = z21;
                                R(15, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j9 & 140737488355328L) != 0) {
                                    if (iVar3 != null) {
                                        observableBoolean = iVar3.f64464m;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    iVar4 = iVar3;
                                    R(17, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z211111111111111117 = observableBoolean.b;
                                        boolean z211111111111111118 = z20;
                                        z8 = z211111111111111117;
                                        iVar = iVar4;
                                        z9 = z211111111111111118;
                                        z7 = z22;
                                        str2 = str5;
                                    }
                                } else {
                                    iVar4 = iVar3;
                                }
                                z7 = z22;
                                iVar = iVar4;
                                str2 = str5;
                                z9 = z20;
                                z8 = false;
                            } else {
                                z10 = z21;
                            }
                            if ((j9 & 140737488355328L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean = iVar3.f64464m;
                                } else {
                                    observableBoolean = null;
                                }
                                iVar4 = iVar3;
                                R(17, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z211111111111111119 = observableBoolean.b;
                                    boolean z2111111111111111110 = z20;
                                    z8 = z211111111111111119;
                                    iVar = iVar4;
                                    z9 = z2111111111111111110;
                                    z7 = z22;
                                    str2 = str5;
                                }
                            } else {
                                iVar4 = iVar3;
                            }
                            z7 = z22;
                            iVar = iVar4;
                            str2 = str5;
                            z9 = z20;
                            z8 = false;
                        } else {
                            z20 = z19;
                        }
                        if ((j9 & 2199023255552L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean2 = iVar3.o;
                            } else {
                                observableBoolean2 = null;
                            }
                            z10 = z21;
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j9 & 140737488355328L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean = iVar3.f64464m;
                                } else {
                                    observableBoolean = null;
                                }
                                iVar4 = iVar3;
                                R(17, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z2111111111111111111 = observableBoolean.b;
                                    boolean z2111111111111111112 = z20;
                                    z8 = z2111111111111111111;
                                    iVar = iVar4;
                                    z9 = z2111111111111111112;
                                    z7 = z22;
                                    str2 = str5;
                                }
                            } else {
                                iVar4 = iVar3;
                            }
                            z7 = z22;
                            iVar = iVar4;
                            str2 = str5;
                            z9 = z20;
                            z8 = false;
                        } else {
                            z10 = z21;
                        }
                        if ((j9 & 140737488355328L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean = iVar3.f64464m;
                            } else {
                                observableBoolean = null;
                            }
                            iVar4 = iVar3;
                            R(17, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z2111111111111111113 = observableBoolean.b;
                                boolean z2111111111111111114 = z20;
                                z8 = z2111111111111111113;
                                iVar = iVar4;
                                z9 = z2111111111111111114;
                                z7 = z22;
                                str2 = str5;
                            }
                        } else {
                            iVar4 = iVar3;
                        }
                        z7 = z22;
                        iVar = iVar4;
                        str2 = str5;
                        z9 = z20;
                        z8 = false;
                    } else {
                        i7 = i12;
                    }
                    if ((j9 & 34359738368L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean3 = iVar3.t;
                        } else {
                            observableBoolean3 = null;
                        }
                        z20 = z19;
                        R(14, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j9 & 2199023255552L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean2 = iVar3.o;
                            } else {
                                observableBoolean2 = null;
                            }
                            z10 = z21;
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j9 & 140737488355328L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean = iVar3.f64464m;
                                } else {
                                    observableBoolean = null;
                                }
                                iVar4 = iVar3;
                                R(17, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z2111111111111111115 = observableBoolean.b;
                                    boolean z2111111111111111116 = z20;
                                    z8 = z2111111111111111115;
                                    iVar = iVar4;
                                    z9 = z2111111111111111116;
                                    z7 = z22;
                                    str2 = str5;
                                }
                            } else {
                                iVar4 = iVar3;
                            }
                            z7 = z22;
                            iVar = iVar4;
                            str2 = str5;
                            z9 = z20;
                            z8 = false;
                        } else {
                            z10 = z21;
                        }
                        if ((j9 & 140737488355328L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean = iVar3.f64464m;
                            } else {
                                observableBoolean = null;
                            }
                            iVar4 = iVar3;
                            R(17, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z2111111111111111117 = observableBoolean.b;
                                boolean z2111111111111111118 = z20;
                                z8 = z2111111111111111117;
                                iVar = iVar4;
                                z9 = z2111111111111111118;
                                z7 = z22;
                                str2 = str5;
                            }
                        } else {
                            iVar4 = iVar3;
                        }
                        z7 = z22;
                        iVar = iVar4;
                        str2 = str5;
                        z9 = z20;
                        z8 = false;
                    } else {
                        z20 = z19;
                    }
                    if ((j9 & 2199023255552L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean2 = iVar3.o;
                        } else {
                            observableBoolean2 = null;
                        }
                        z10 = z21;
                        R(15, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j9 & 140737488355328L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean = iVar3.f64464m;
                            } else {
                                observableBoolean = null;
                            }
                            iVar4 = iVar3;
                            R(17, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z2111111111111111119 = observableBoolean.b;
                                boolean z21111111111111111110 = z20;
                                z8 = z2111111111111111119;
                                iVar = iVar4;
                                z9 = z21111111111111111110;
                                z7 = z22;
                                str2 = str5;
                            }
                        } else {
                            iVar4 = iVar3;
                        }
                        z7 = z22;
                        iVar = iVar4;
                        str2 = str5;
                        z9 = z20;
                        z8 = false;
                    } else {
                        z10 = z21;
                    }
                    if ((j9 & 140737488355328L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean = iVar3.f64464m;
                        } else {
                            observableBoolean = null;
                        }
                        iVar4 = iVar3;
                        R(17, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z21111111111111111111 = observableBoolean.b;
                            boolean z21111111111111111112 = z20;
                            z8 = z21111111111111111111;
                            iVar = iVar4;
                            z9 = z21111111111111111112;
                            z7 = z22;
                            str2 = str5;
                        }
                    } else {
                        iVar4 = iVar3;
                    }
                    z7 = z22;
                    iVar = iVar4;
                    str2 = str5;
                    z9 = z20;
                    z8 = false;
                } else {
                    z11 = z18;
                }
                if ((j9 & 562949953421312L) != 0) {
                    if (iVar3 != null) {
                        observableBoolean4 = iVar3.p;
                    } else {
                        observableBoolean4 = null;
                    }
                    i7 = i12;
                    R(13, observableBoolean4);
                    if (observableBoolean4 != null) {
                    }
                    if ((j9 & 34359738368L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean3 = iVar3.t;
                        } else {
                            observableBoolean3 = null;
                        }
                        z20 = z19;
                        R(14, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j9 & 2199023255552L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean2 = iVar3.o;
                            } else {
                                observableBoolean2 = null;
                            }
                            z10 = z21;
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j9 & 140737488355328L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean = iVar3.f64464m;
                                } else {
                                    observableBoolean = null;
                                }
                                iVar4 = iVar3;
                                R(17, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z21111111111111111113 = observableBoolean.b;
                                    boolean z21111111111111111114 = z20;
                                    z8 = z21111111111111111113;
                                    iVar = iVar4;
                                    z9 = z21111111111111111114;
                                    z7 = z22;
                                    str2 = str5;
                                }
                            } else {
                                iVar4 = iVar3;
                            }
                            z7 = z22;
                            iVar = iVar4;
                            str2 = str5;
                            z9 = z20;
                            z8 = false;
                        } else {
                            z10 = z21;
                        }
                        if ((j9 & 140737488355328L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean = iVar3.f64464m;
                            } else {
                                observableBoolean = null;
                            }
                            iVar4 = iVar3;
                            R(17, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z21111111111111111115 = observableBoolean.b;
                                boolean z21111111111111111116 = z20;
                                z8 = z21111111111111111115;
                                iVar = iVar4;
                                z9 = z21111111111111111116;
                                z7 = z22;
                                str2 = str5;
                            }
                        } else {
                            iVar4 = iVar3;
                        }
                        z7 = z22;
                        iVar = iVar4;
                        str2 = str5;
                        z9 = z20;
                        z8 = false;
                    } else {
                        z20 = z19;
                    }
                    if ((j9 & 2199023255552L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean2 = iVar3.o;
                        } else {
                            observableBoolean2 = null;
                        }
                        z10 = z21;
                        R(15, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j9 & 140737488355328L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean = iVar3.f64464m;
                            } else {
                                observableBoolean = null;
                            }
                            iVar4 = iVar3;
                            R(17, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z21111111111111111117 = observableBoolean.b;
                                boolean z21111111111111111118 = z20;
                                z8 = z21111111111111111117;
                                iVar = iVar4;
                                z9 = z21111111111111111118;
                                z7 = z22;
                                str2 = str5;
                            }
                        } else {
                            iVar4 = iVar3;
                        }
                        z7 = z22;
                        iVar = iVar4;
                        str2 = str5;
                        z9 = z20;
                        z8 = false;
                    } else {
                        z10 = z21;
                    }
                    if ((j9 & 140737488355328L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean = iVar3.f64464m;
                        } else {
                            observableBoolean = null;
                        }
                        iVar4 = iVar3;
                        R(17, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z21111111111111111119 = observableBoolean.b;
                            boolean z211111111111111111110 = z20;
                            z8 = z21111111111111111119;
                            iVar = iVar4;
                            z9 = z211111111111111111110;
                            z7 = z22;
                            str2 = str5;
                        }
                    } else {
                        iVar4 = iVar3;
                    }
                    z7 = z22;
                    iVar = iVar4;
                    str2 = str5;
                    z9 = z20;
                    z8 = false;
                } else {
                    i7 = i12;
                }
                if ((j9 & 34359738368L) != 0) {
                    if (iVar3 != null) {
                        observableBoolean3 = iVar3.t;
                    } else {
                        observableBoolean3 = null;
                    }
                    z20 = z19;
                    R(14, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j9 & 2199023255552L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean2 = iVar3.o;
                        } else {
                            observableBoolean2 = null;
                        }
                        z10 = z21;
                        R(15, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j9 & 140737488355328L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean = iVar3.f64464m;
                            } else {
                                observableBoolean = null;
                            }
                            iVar4 = iVar3;
                            R(17, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z211111111111111111111 = observableBoolean.b;
                                boolean z211111111111111111112 = z20;
                                z8 = z211111111111111111111;
                                iVar = iVar4;
                                z9 = z211111111111111111112;
                                z7 = z22;
                                str2 = str5;
                            }
                        } else {
                            iVar4 = iVar3;
                        }
                        z7 = z22;
                        iVar = iVar4;
                        str2 = str5;
                        z9 = z20;
                        z8 = false;
                    } else {
                        z10 = z21;
                    }
                    if ((j9 & 140737488355328L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean = iVar3.f64464m;
                        } else {
                            observableBoolean = null;
                        }
                        iVar4 = iVar3;
                        R(17, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z211111111111111111113 = observableBoolean.b;
                            boolean z211111111111111111114 = z20;
                            z8 = z211111111111111111113;
                            iVar = iVar4;
                            z9 = z211111111111111111114;
                            z7 = z22;
                            str2 = str5;
                        }
                    } else {
                        iVar4 = iVar3;
                    }
                    z7 = z22;
                    iVar = iVar4;
                    str2 = str5;
                    z9 = z20;
                    z8 = false;
                } else {
                    z20 = z19;
                }
                if ((j9 & 2199023255552L) != 0) {
                    if (iVar3 != null) {
                        observableBoolean2 = iVar3.o;
                    } else {
                        observableBoolean2 = null;
                    }
                    z10 = z21;
                    R(15, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j9 & 140737488355328L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean = iVar3.f64464m;
                        } else {
                            observableBoolean = null;
                        }
                        iVar4 = iVar3;
                        R(17, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z211111111111111111115 = observableBoolean.b;
                            boolean z211111111111111111116 = z20;
                            z8 = z211111111111111111115;
                            iVar = iVar4;
                            z9 = z211111111111111111116;
                            z7 = z22;
                            str2 = str5;
                        }
                    } else {
                        iVar4 = iVar3;
                    }
                    z7 = z22;
                    iVar = iVar4;
                    str2 = str5;
                    z9 = z20;
                    z8 = false;
                } else {
                    z10 = z21;
                }
                if ((j9 & 140737488355328L) != 0) {
                    if (iVar3 != null) {
                        observableBoolean = iVar3.f64464m;
                    } else {
                        observableBoolean = null;
                    }
                    iVar4 = iVar3;
                    R(17, observableBoolean);
                    if (observableBoolean != null) {
                        boolean z211111111111111111117 = observableBoolean.b;
                        boolean z211111111111111111118 = z20;
                        z8 = z211111111111111111117;
                        iVar = iVar4;
                        z9 = z211111111111111111118;
                        z7 = z22;
                        str2 = str5;
                    }
                } else {
                    iVar4 = iVar3;
                }
                z7 = z22;
                iVar = iVar4;
                str2 = str5;
                z9 = z20;
                z8 = false;
            } else {
                f3 = f2;
            }
            if ((j9 & 536870912) != 0) {
                if (iVar3 != null) {
                    observableBoolean5 = iVar3.f64459h;
                } else {
                    observableBoolean5 = null;
                }
                str5 = str4;
                R(9, observableBoolean5);
                if (observableBoolean5 != null) {
                }
                if ((j9 & 549755813888L) != 0) {
                    if (iVar3 != null) {
                        observableInt2 = iVar3.f64461j;
                    } else {
                        observableInt2 = null;
                    }
                    z11 = z18;
                    R(11, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j9 & 562949953421312L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean4 = iVar3.p;
                        } else {
                            observableBoolean4 = null;
                        }
                        i7 = i12;
                        R(13, observableBoolean4);
                        if (observableBoolean4 != null) {
                        }
                        if ((j9 & 34359738368L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean3 = iVar3.t;
                            } else {
                                observableBoolean3 = null;
                            }
                            z20 = z19;
                            R(14, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j9 & 2199023255552L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean2 = iVar3.o;
                                } else {
                                    observableBoolean2 = null;
                                }
                                z10 = z21;
                                R(15, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j9 & 140737488355328L) != 0) {
                                    if (iVar3 != null) {
                                        observableBoolean = iVar3.f64464m;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    iVar4 = iVar3;
                                    R(17, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z211111111111111111119 = observableBoolean.b;
                                        boolean z2111111111111111111110 = z20;
                                        z8 = z211111111111111111119;
                                        iVar = iVar4;
                                        z9 = z2111111111111111111110;
                                        z7 = z22;
                                        str2 = str5;
                                    }
                                } else {
                                    iVar4 = iVar3;
                                }
                                z7 = z22;
                                iVar = iVar4;
                                str2 = str5;
                                z9 = z20;
                                z8 = false;
                            } else {
                                z10 = z21;
                            }
                            if ((j9 & 140737488355328L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean = iVar3.f64464m;
                                } else {
                                    observableBoolean = null;
                                }
                                iVar4 = iVar3;
                                R(17, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z2111111111111111111111 = observableBoolean.b;
                                    boolean z2111111111111111111112 = z20;
                                    z8 = z2111111111111111111111;
                                    iVar = iVar4;
                                    z9 = z2111111111111111111112;
                                    z7 = z22;
                                    str2 = str5;
                                }
                            } else {
                                iVar4 = iVar3;
                            }
                            z7 = z22;
                            iVar = iVar4;
                            str2 = str5;
                            z9 = z20;
                            z8 = false;
                        } else {
                            z20 = z19;
                        }
                        if ((j9 & 2199023255552L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean2 = iVar3.o;
                            } else {
                                observableBoolean2 = null;
                            }
                            z10 = z21;
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j9 & 140737488355328L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean = iVar3.f64464m;
                                } else {
                                    observableBoolean = null;
                                }
                                iVar4 = iVar3;
                                R(17, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z2111111111111111111113 = observableBoolean.b;
                                    boolean z2111111111111111111114 = z20;
                                    z8 = z2111111111111111111113;
                                    iVar = iVar4;
                                    z9 = z2111111111111111111114;
                                    z7 = z22;
                                    str2 = str5;
                                }
                            } else {
                                iVar4 = iVar3;
                            }
                            z7 = z22;
                            iVar = iVar4;
                            str2 = str5;
                            z9 = z20;
                            z8 = false;
                        } else {
                            z10 = z21;
                        }
                        if ((j9 & 140737488355328L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean = iVar3.f64464m;
                            } else {
                                observableBoolean = null;
                            }
                            iVar4 = iVar3;
                            R(17, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z2111111111111111111115 = observableBoolean.b;
                                boolean z2111111111111111111116 = z20;
                                z8 = z2111111111111111111115;
                                iVar = iVar4;
                                z9 = z2111111111111111111116;
                                z7 = z22;
                                str2 = str5;
                            }
                        } else {
                            iVar4 = iVar3;
                        }
                        z7 = z22;
                        iVar = iVar4;
                        str2 = str5;
                        z9 = z20;
                        z8 = false;
                    } else {
                        i7 = i12;
                    }
                    if ((j9 & 34359738368L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean3 = iVar3.t;
                        } else {
                            observableBoolean3 = null;
                        }
                        z20 = z19;
                        R(14, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j9 & 2199023255552L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean2 = iVar3.o;
                            } else {
                                observableBoolean2 = null;
                            }
                            z10 = z21;
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j9 & 140737488355328L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean = iVar3.f64464m;
                                } else {
                                    observableBoolean = null;
                                }
                                iVar4 = iVar3;
                                R(17, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z2111111111111111111117 = observableBoolean.b;
                                    boolean z2111111111111111111118 = z20;
                                    z8 = z2111111111111111111117;
                                    iVar = iVar4;
                                    z9 = z2111111111111111111118;
                                    z7 = z22;
                                    str2 = str5;
                                }
                            } else {
                                iVar4 = iVar3;
                            }
                            z7 = z22;
                            iVar = iVar4;
                            str2 = str5;
                            z9 = z20;
                            z8 = false;
                        } else {
                            z10 = z21;
                        }
                        if ((j9 & 140737488355328L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean = iVar3.f64464m;
                            } else {
                                observableBoolean = null;
                            }
                            iVar4 = iVar3;
                            R(17, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z2111111111111111111119 = observableBoolean.b;
                                boolean z21111111111111111111110 = z20;
                                z8 = z2111111111111111111119;
                                iVar = iVar4;
                                z9 = z21111111111111111111110;
                                z7 = z22;
                                str2 = str5;
                            }
                        } else {
                            iVar4 = iVar3;
                        }
                        z7 = z22;
                        iVar = iVar4;
                        str2 = str5;
                        z9 = z20;
                        z8 = false;
                    } else {
                        z20 = z19;
                    }
                    if ((j9 & 2199023255552L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean2 = iVar3.o;
                        } else {
                            observableBoolean2 = null;
                        }
                        z10 = z21;
                        R(15, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j9 & 140737488355328L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean = iVar3.f64464m;
                            } else {
                                observableBoolean = null;
                            }
                            iVar4 = iVar3;
                            R(17, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z21111111111111111111111 = observableBoolean.b;
                                boolean z21111111111111111111112 = z20;
                                z8 = z21111111111111111111111;
                                iVar = iVar4;
                                z9 = z21111111111111111111112;
                                z7 = z22;
                                str2 = str5;
                            }
                        } else {
                            iVar4 = iVar3;
                        }
                        z7 = z22;
                        iVar = iVar4;
                        str2 = str5;
                        z9 = z20;
                        z8 = false;
                    } else {
                        z10 = z21;
                    }
                    if ((j9 & 140737488355328L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean = iVar3.f64464m;
                        } else {
                            observableBoolean = null;
                        }
                        iVar4 = iVar3;
                        R(17, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z21111111111111111111113 = observableBoolean.b;
                            boolean z21111111111111111111114 = z20;
                            z8 = z21111111111111111111113;
                            iVar = iVar4;
                            z9 = z21111111111111111111114;
                            z7 = z22;
                            str2 = str5;
                        }
                    } else {
                        iVar4 = iVar3;
                    }
                    z7 = z22;
                    iVar = iVar4;
                    str2 = str5;
                    z9 = z20;
                    z8 = false;
                } else {
                    z11 = z18;
                }
                if ((j9 & 562949953421312L) != 0) {
                    if (iVar3 != null) {
                        observableBoolean4 = iVar3.p;
                    } else {
                        observableBoolean4 = null;
                    }
                    i7 = i12;
                    R(13, observableBoolean4);
                    if (observableBoolean4 != null) {
                    }
                    if ((j9 & 34359738368L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean3 = iVar3.t;
                        } else {
                            observableBoolean3 = null;
                        }
                        z20 = z19;
                        R(14, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j9 & 2199023255552L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean2 = iVar3.o;
                            } else {
                                observableBoolean2 = null;
                            }
                            z10 = z21;
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j9 & 140737488355328L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean = iVar3.f64464m;
                                } else {
                                    observableBoolean = null;
                                }
                                iVar4 = iVar3;
                                R(17, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z21111111111111111111115 = observableBoolean.b;
                                    boolean z21111111111111111111116 = z20;
                                    z8 = z21111111111111111111115;
                                    iVar = iVar4;
                                    z9 = z21111111111111111111116;
                                    z7 = z22;
                                    str2 = str5;
                                }
                            } else {
                                iVar4 = iVar3;
                            }
                            z7 = z22;
                            iVar = iVar4;
                            str2 = str5;
                            z9 = z20;
                            z8 = false;
                        } else {
                            z10 = z21;
                        }
                        if ((j9 & 140737488355328L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean = iVar3.f64464m;
                            } else {
                                observableBoolean = null;
                            }
                            iVar4 = iVar3;
                            R(17, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z21111111111111111111117 = observableBoolean.b;
                                boolean z21111111111111111111118 = z20;
                                z8 = z21111111111111111111117;
                                iVar = iVar4;
                                z9 = z21111111111111111111118;
                                z7 = z22;
                                str2 = str5;
                            }
                        } else {
                            iVar4 = iVar3;
                        }
                        z7 = z22;
                        iVar = iVar4;
                        str2 = str5;
                        z9 = z20;
                        z8 = false;
                    } else {
                        z20 = z19;
                    }
                    if ((j9 & 2199023255552L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean2 = iVar3.o;
                        } else {
                            observableBoolean2 = null;
                        }
                        z10 = z21;
                        R(15, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j9 & 140737488355328L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean = iVar3.f64464m;
                            } else {
                                observableBoolean = null;
                            }
                            iVar4 = iVar3;
                            R(17, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z21111111111111111111119 = observableBoolean.b;
                                boolean z211111111111111111111110 = z20;
                                z8 = z21111111111111111111119;
                                iVar = iVar4;
                                z9 = z211111111111111111111110;
                                z7 = z22;
                                str2 = str5;
                            }
                        } else {
                            iVar4 = iVar3;
                        }
                        z7 = z22;
                        iVar = iVar4;
                        str2 = str5;
                        z9 = z20;
                        z8 = false;
                    } else {
                        z10 = z21;
                    }
                    if ((j9 & 140737488355328L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean = iVar3.f64464m;
                        } else {
                            observableBoolean = null;
                        }
                        iVar4 = iVar3;
                        R(17, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z211111111111111111111111 = observableBoolean.b;
                            boolean z211111111111111111111112 = z20;
                            z8 = z211111111111111111111111;
                            iVar = iVar4;
                            z9 = z211111111111111111111112;
                            z7 = z22;
                            str2 = str5;
                        }
                    } else {
                        iVar4 = iVar3;
                    }
                    z7 = z22;
                    iVar = iVar4;
                    str2 = str5;
                    z9 = z20;
                    z8 = false;
                } else {
                    i7 = i12;
                }
                if ((j9 & 34359738368L) != 0) {
                    if (iVar3 != null) {
                        observableBoolean3 = iVar3.t;
                    } else {
                        observableBoolean3 = null;
                    }
                    z20 = z19;
                    R(14, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j9 & 2199023255552L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean2 = iVar3.o;
                        } else {
                            observableBoolean2 = null;
                        }
                        z10 = z21;
                        R(15, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j9 & 140737488355328L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean = iVar3.f64464m;
                            } else {
                                observableBoolean = null;
                            }
                            iVar4 = iVar3;
                            R(17, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z211111111111111111111113 = observableBoolean.b;
                                boolean z211111111111111111111114 = z20;
                                z8 = z211111111111111111111113;
                                iVar = iVar4;
                                z9 = z211111111111111111111114;
                                z7 = z22;
                                str2 = str5;
                            }
                        } else {
                            iVar4 = iVar3;
                        }
                        z7 = z22;
                        iVar = iVar4;
                        str2 = str5;
                        z9 = z20;
                        z8 = false;
                    } else {
                        z10 = z21;
                    }
                    if ((j9 & 140737488355328L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean = iVar3.f64464m;
                        } else {
                            observableBoolean = null;
                        }
                        iVar4 = iVar3;
                        R(17, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z211111111111111111111115 = observableBoolean.b;
                            boolean z211111111111111111111116 = z20;
                            z8 = z211111111111111111111115;
                            iVar = iVar4;
                            z9 = z211111111111111111111116;
                            z7 = z22;
                            str2 = str5;
                        }
                    } else {
                        iVar4 = iVar3;
                    }
                    z7 = z22;
                    iVar = iVar4;
                    str2 = str5;
                    z9 = z20;
                    z8 = false;
                } else {
                    z20 = z19;
                }
                if ((j9 & 2199023255552L) != 0) {
                    if (iVar3 != null) {
                        observableBoolean2 = iVar3.o;
                    } else {
                        observableBoolean2 = null;
                    }
                    z10 = z21;
                    R(15, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j9 & 140737488355328L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean = iVar3.f64464m;
                        } else {
                            observableBoolean = null;
                        }
                        iVar4 = iVar3;
                        R(17, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z211111111111111111111117 = observableBoolean.b;
                            boolean z211111111111111111111118 = z20;
                            z8 = z211111111111111111111117;
                            iVar = iVar4;
                            z9 = z211111111111111111111118;
                            z7 = z22;
                            str2 = str5;
                        }
                    } else {
                        iVar4 = iVar3;
                    }
                    z7 = z22;
                    iVar = iVar4;
                    str2 = str5;
                    z9 = z20;
                    z8 = false;
                } else {
                    z10 = z21;
                }
                if ((j9 & 140737488355328L) != 0) {
                    if (iVar3 != null) {
                        observableBoolean = iVar3.f64464m;
                    } else {
                        observableBoolean = null;
                    }
                    iVar4 = iVar3;
                    R(17, observableBoolean);
                    if (observableBoolean != null) {
                        boolean z211111111111111111111119 = observableBoolean.b;
                        boolean z2111111111111111111111110 = z20;
                        z8 = z211111111111111111111119;
                        iVar = iVar4;
                        z9 = z2111111111111111111111110;
                        z7 = z22;
                        str2 = str5;
                    }
                } else {
                    iVar4 = iVar3;
                }
                z7 = z22;
                iVar = iVar4;
                str2 = str5;
                z9 = z20;
                z8 = false;
            } else {
                str5 = str4;
            }
            if ((j9 & 549755813888L) != 0) {
                if (iVar3 != null) {
                    observableInt2 = iVar3.f64461j;
                } else {
                    observableInt2 = null;
                }
                z11 = z18;
                R(11, observableInt2);
                if (observableInt2 != null) {
                }
                if ((j9 & 562949953421312L) != 0) {
                    if (iVar3 != null) {
                        observableBoolean4 = iVar3.p;
                    } else {
                        observableBoolean4 = null;
                    }
                    i7 = i12;
                    R(13, observableBoolean4);
                    if (observableBoolean4 != null) {
                    }
                    if ((j9 & 34359738368L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean3 = iVar3.t;
                        } else {
                            observableBoolean3 = null;
                        }
                        z20 = z19;
                        R(14, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j9 & 2199023255552L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean2 = iVar3.o;
                            } else {
                                observableBoolean2 = null;
                            }
                            z10 = z21;
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j9 & 140737488355328L) != 0) {
                                if (iVar3 != null) {
                                    observableBoolean = iVar3.f64464m;
                                } else {
                                    observableBoolean = null;
                                }
                                iVar4 = iVar3;
                                R(17, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z2111111111111111111111111 = observableBoolean.b;
                                    boolean z2111111111111111111111112 = z20;
                                    z8 = z2111111111111111111111111;
                                    iVar = iVar4;
                                    z9 = z2111111111111111111111112;
                                    z7 = z22;
                                    str2 = str5;
                                }
                            } else {
                                iVar4 = iVar3;
                            }
                            z7 = z22;
                            iVar = iVar4;
                            str2 = str5;
                            z9 = z20;
                            z8 = false;
                        } else {
                            z10 = z21;
                        }
                        if ((j9 & 140737488355328L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean = iVar3.f64464m;
                            } else {
                                observableBoolean = null;
                            }
                            iVar4 = iVar3;
                            R(17, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z2111111111111111111111113 = observableBoolean.b;
                                boolean z2111111111111111111111114 = z20;
                                z8 = z2111111111111111111111113;
                                iVar = iVar4;
                                z9 = z2111111111111111111111114;
                                z7 = z22;
                                str2 = str5;
                            }
                        } else {
                            iVar4 = iVar3;
                        }
                        z7 = z22;
                        iVar = iVar4;
                        str2 = str5;
                        z9 = z20;
                        z8 = false;
                    } else {
                        z20 = z19;
                    }
                    if ((j9 & 2199023255552L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean2 = iVar3.o;
                        } else {
                            observableBoolean2 = null;
                        }
                        z10 = z21;
                        R(15, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j9 & 140737488355328L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean = iVar3.f64464m;
                            } else {
                                observableBoolean = null;
                            }
                            iVar4 = iVar3;
                            R(17, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z2111111111111111111111115 = observableBoolean.b;
                                boolean z2111111111111111111111116 = z20;
                                z8 = z2111111111111111111111115;
                                iVar = iVar4;
                                z9 = z2111111111111111111111116;
                                z7 = z22;
                                str2 = str5;
                            }
                        } else {
                            iVar4 = iVar3;
                        }
                        z7 = z22;
                        iVar = iVar4;
                        str2 = str5;
                        z9 = z20;
                        z8 = false;
                    } else {
                        z10 = z21;
                    }
                    if ((j9 & 140737488355328L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean = iVar3.f64464m;
                        } else {
                            observableBoolean = null;
                        }
                        iVar4 = iVar3;
                        R(17, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z2111111111111111111111117 = observableBoolean.b;
                            boolean z2111111111111111111111118 = z20;
                            z8 = z2111111111111111111111117;
                            iVar = iVar4;
                            z9 = z2111111111111111111111118;
                            z7 = z22;
                            str2 = str5;
                        }
                    } else {
                        iVar4 = iVar3;
                    }
                    z7 = z22;
                    iVar = iVar4;
                    str2 = str5;
                    z9 = z20;
                    z8 = false;
                } else {
                    i7 = i12;
                }
                if ((j9 & 34359738368L) != 0) {
                    if (iVar3 != null) {
                        observableBoolean3 = iVar3.t;
                    } else {
                        observableBoolean3 = null;
                    }
                    z20 = z19;
                    R(14, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j9 & 2199023255552L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean2 = iVar3.o;
                        } else {
                            observableBoolean2 = null;
                        }
                        z10 = z21;
                        R(15, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j9 & 140737488355328L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean = iVar3.f64464m;
                            } else {
                                observableBoolean = null;
                            }
                            iVar4 = iVar3;
                            R(17, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z2111111111111111111111119 = observableBoolean.b;
                                boolean z21111111111111111111111110 = z20;
                                z8 = z2111111111111111111111119;
                                iVar = iVar4;
                                z9 = z21111111111111111111111110;
                                z7 = z22;
                                str2 = str5;
                            }
                        } else {
                            iVar4 = iVar3;
                        }
                        z7 = z22;
                        iVar = iVar4;
                        str2 = str5;
                        z9 = z20;
                        z8 = false;
                    } else {
                        z10 = z21;
                    }
                    if ((j9 & 140737488355328L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean = iVar3.f64464m;
                        } else {
                            observableBoolean = null;
                        }
                        iVar4 = iVar3;
                        R(17, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z21111111111111111111111111 = observableBoolean.b;
                            boolean z21111111111111111111111112 = z20;
                            z8 = z21111111111111111111111111;
                            iVar = iVar4;
                            z9 = z21111111111111111111111112;
                            z7 = z22;
                            str2 = str5;
                        }
                    } else {
                        iVar4 = iVar3;
                    }
                    z7 = z22;
                    iVar = iVar4;
                    str2 = str5;
                    z9 = z20;
                    z8 = false;
                } else {
                    z20 = z19;
                }
                if ((j9 & 2199023255552L) != 0) {
                    if (iVar3 != null) {
                        observableBoolean2 = iVar3.o;
                    } else {
                        observableBoolean2 = null;
                    }
                    z10 = z21;
                    R(15, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j9 & 140737488355328L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean = iVar3.f64464m;
                        } else {
                            observableBoolean = null;
                        }
                        iVar4 = iVar3;
                        R(17, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z21111111111111111111111113 = observableBoolean.b;
                            boolean z21111111111111111111111114 = z20;
                            z8 = z21111111111111111111111113;
                            iVar = iVar4;
                            z9 = z21111111111111111111111114;
                            z7 = z22;
                            str2 = str5;
                        }
                    } else {
                        iVar4 = iVar3;
                    }
                    z7 = z22;
                    iVar = iVar4;
                    str2 = str5;
                    z9 = z20;
                    z8 = false;
                } else {
                    z10 = z21;
                }
                if ((j9 & 140737488355328L) != 0) {
                    if (iVar3 != null) {
                        observableBoolean = iVar3.f64464m;
                    } else {
                        observableBoolean = null;
                    }
                    iVar4 = iVar3;
                    R(17, observableBoolean);
                    if (observableBoolean != null) {
                        boolean z21111111111111111111111115 = observableBoolean.b;
                        boolean z21111111111111111111111116 = z20;
                        z8 = z21111111111111111111111115;
                        iVar = iVar4;
                        z9 = z21111111111111111111111116;
                        z7 = z22;
                        str2 = str5;
                    }
                } else {
                    iVar4 = iVar3;
                }
                z7 = z22;
                iVar = iVar4;
                str2 = str5;
                z9 = z20;
                z8 = false;
            } else {
                z11 = z18;
            }
            if ((j9 & 562949953421312L) != 0) {
                if (iVar3 != null) {
                    observableBoolean4 = iVar3.p;
                } else {
                    observableBoolean4 = null;
                }
                i7 = i12;
                R(13, observableBoolean4);
                if (observableBoolean4 != null) {
                }
                if ((j9 & 34359738368L) != 0) {
                    if (iVar3 != null) {
                        observableBoolean3 = iVar3.t;
                    } else {
                        observableBoolean3 = null;
                    }
                    z20 = z19;
                    R(14, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j9 & 2199023255552L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean2 = iVar3.o;
                        } else {
                            observableBoolean2 = null;
                        }
                        z10 = z21;
                        R(15, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j9 & 140737488355328L) != 0) {
                            if (iVar3 != null) {
                                observableBoolean = iVar3.f64464m;
                            } else {
                                observableBoolean = null;
                            }
                            iVar4 = iVar3;
                            R(17, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z21111111111111111111111117 = observableBoolean.b;
                                boolean z21111111111111111111111118 = z20;
                                z8 = z21111111111111111111111117;
                                iVar = iVar4;
                                z9 = z21111111111111111111111118;
                                z7 = z22;
                                str2 = str5;
                            }
                        } else {
                            iVar4 = iVar3;
                        }
                        z7 = z22;
                        iVar = iVar4;
                        str2 = str5;
                        z9 = z20;
                        z8 = false;
                    } else {
                        z10 = z21;
                    }
                    if ((j9 & 140737488355328L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean = iVar3.f64464m;
                        } else {
                            observableBoolean = null;
                        }
                        iVar4 = iVar3;
                        R(17, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z21111111111111111111111119 = observableBoolean.b;
                            boolean z211111111111111111111111110 = z20;
                            z8 = z21111111111111111111111119;
                            iVar = iVar4;
                            z9 = z211111111111111111111111110;
                            z7 = z22;
                            str2 = str5;
                        }
                    } else {
                        iVar4 = iVar3;
                    }
                    z7 = z22;
                    iVar = iVar4;
                    str2 = str5;
                    z9 = z20;
                    z8 = false;
                } else {
                    z20 = z19;
                }
                if ((j9 & 2199023255552L) != 0) {
                    if (iVar3 != null) {
                        observableBoolean2 = iVar3.o;
                    } else {
                        observableBoolean2 = null;
                    }
                    z10 = z21;
                    R(15, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j9 & 140737488355328L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean = iVar3.f64464m;
                        } else {
                            observableBoolean = null;
                        }
                        iVar4 = iVar3;
                        R(17, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z211111111111111111111111111 = observableBoolean.b;
                            boolean z211111111111111111111111112 = z20;
                            z8 = z211111111111111111111111111;
                            iVar = iVar4;
                            z9 = z211111111111111111111111112;
                            z7 = z22;
                            str2 = str5;
                        }
                    } else {
                        iVar4 = iVar3;
                    }
                    z7 = z22;
                    iVar = iVar4;
                    str2 = str5;
                    z9 = z20;
                    z8 = false;
                } else {
                    z10 = z21;
                }
                if ((j9 & 140737488355328L) != 0) {
                    if (iVar3 != null) {
                        observableBoolean = iVar3.f64464m;
                    } else {
                        observableBoolean = null;
                    }
                    iVar4 = iVar3;
                    R(17, observableBoolean);
                    if (observableBoolean != null) {
                        boolean z211111111111111111111111113 = observableBoolean.b;
                        boolean z211111111111111111111111114 = z20;
                        z8 = z211111111111111111111111113;
                        iVar = iVar4;
                        z9 = z211111111111111111111111114;
                        z7 = z22;
                        str2 = str5;
                    }
                } else {
                    iVar4 = iVar3;
                }
                z7 = z22;
                iVar = iVar4;
                str2 = str5;
                z9 = z20;
                z8 = false;
            } else {
                i7 = i12;
            }
            if ((j9 & 34359738368L) != 0) {
                if (iVar3 != null) {
                    observableBoolean3 = iVar3.t;
                } else {
                    observableBoolean3 = null;
                }
                z20 = z19;
                R(14, observableBoolean3);
                if (observableBoolean3 != null) {
                }
                if ((j9 & 2199023255552L) != 0) {
                    if (iVar3 != null) {
                        observableBoolean2 = iVar3.o;
                    } else {
                        observableBoolean2 = null;
                    }
                    z10 = z21;
                    R(15, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j9 & 140737488355328L) != 0) {
                        if (iVar3 != null) {
                            observableBoolean = iVar3.f64464m;
                        } else {
                            observableBoolean = null;
                        }
                        iVar4 = iVar3;
                        R(17, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z211111111111111111111111115 = observableBoolean.b;
                            boolean z211111111111111111111111116 = z20;
                            z8 = z211111111111111111111111115;
                            iVar = iVar4;
                            z9 = z211111111111111111111111116;
                            z7 = z22;
                            str2 = str5;
                        }
                    } else {
                        iVar4 = iVar3;
                    }
                    z7 = z22;
                    iVar = iVar4;
                    str2 = str5;
                    z9 = z20;
                    z8 = false;
                } else {
                    z10 = z21;
                }
                if ((j9 & 140737488355328L) != 0) {
                    if (iVar3 != null) {
                        observableBoolean = iVar3.f64464m;
                    } else {
                        observableBoolean = null;
                    }
                    iVar4 = iVar3;
                    R(17, observableBoolean);
                    if (observableBoolean != null) {
                        boolean z211111111111111111111111117 = observableBoolean.b;
                        boolean z211111111111111111111111118 = z20;
                        z8 = z211111111111111111111111117;
                        iVar = iVar4;
                        z9 = z211111111111111111111111118;
                        z7 = z22;
                        str2 = str5;
                    }
                } else {
                    iVar4 = iVar3;
                }
                z7 = z22;
                iVar = iVar4;
                str2 = str5;
                z9 = z20;
                z8 = false;
            } else {
                z20 = z19;
            }
            if ((j9 & 2199023255552L) != 0) {
                if (iVar3 != null) {
                    observableBoolean2 = iVar3.o;
                } else {
                    observableBoolean2 = null;
                }
                z10 = z21;
                R(15, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                if ((j9 & 140737488355328L) != 0) {
                    if (iVar3 != null) {
                        observableBoolean = iVar3.f64464m;
                    } else {
                        observableBoolean = null;
                    }
                    iVar4 = iVar3;
                    R(17, observableBoolean);
                    if (observableBoolean != null) {
                        boolean z211111111111111111111111119 = observableBoolean.b;
                        boolean z2111111111111111111111111110 = z20;
                        z8 = z211111111111111111111111119;
                        iVar = iVar4;
                        z9 = z2111111111111111111111111110;
                        z7 = z22;
                        str2 = str5;
                    }
                } else {
                    iVar4 = iVar3;
                }
                z7 = z22;
                iVar = iVar4;
                str2 = str5;
                z9 = z20;
                z8 = false;
            } else {
                z10 = z21;
            }
            if ((j9 & 140737488355328L) != 0) {
                if (iVar3 != null) {
                    observableBoolean = iVar3.f64464m;
                } else {
                    observableBoolean = null;
                }
                iVar4 = iVar3;
                R(17, observableBoolean);
                if (observableBoolean != null) {
                    boolean z2111111111111111111111111111 = observableBoolean.b;
                    boolean z2111111111111111111111111112 = z20;
                    z8 = z2111111111111111111111111111;
                    iVar = iVar4;
                    z9 = z2111111111111111111111111112;
                    z7 = z22;
                    str2 = str5;
                }
            } else {
                iVar4 = iVar3;
            }
            z7 = z22;
            iVar = iVar4;
            str2 = str5;
            z9 = z20;
            z8 = false;
        } else {
            f3 = f2;
            iVar = null;
            str2 = null;
            z7 = false;
            i7 = 0;
            z8 = false;
            z9 = false;
            z10 = false;
            z11 = false;
        }
        if ((j9 & 12632576) != 0) {
            if (!z4) {
                z11 = false;
            }
            if ((j9 & 12599808) != 0) {
                if (z11) {
                    j14 = j9 | 134217728;
                } else {
                    j14 = j9 | 67108864;
                }
                z12 = z11;
                j9 = j14;
            } else {
                z12 = z11;
            }
        } else {
            z12 = false;
        }
        if ((j9 & 13631490) != 0) {
            if (!z5) {
                z6 = false;
            }
            z13 = z6;
        } else {
            z13 = false;
        }
        if ((j9 & 12599808) != 0) {
            if (!z4) {
                z10 = false;
            }
            z14 = z10;
        } else {
            z14 = false;
        }
        if ((j9 & 12584960) != 0) {
            if (!z4) {
                i7 = 0;
            }
            i8 = i7;
        } else {
            i8 = 0;
        }
        if ((j9 & 12616192) != 0) {
            if (!z4) {
                z7 = false;
            }
            z15 = z7;
        } else {
            z15 = false;
        }
        if ((j9 & 12582976) != 0) {
            if (!z4) {
                str2 = "";
            }
            str3 = str2;
        } else {
            str3 = null;
        }
        if ((j9 & 12713984) != 0) {
            if (!z4) {
                z8 = false;
            }
            z16 = z8;
        } else {
            z16 = false;
        }
        j10 = j9 & 14688256;
        if (j10 != 0) {
            if (!z4) {
                z9 = false;
            }
            if (j10 != 0) {
                if (z9) {
                    j9 |= 8589934592L;
                } else {
                    j9 |= 4294967296L;
                }
            }
        } else {
            z9 = false;
        }
        j11 = j9 & 12910592;
        if (j11 != 0) {
            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else if (z3) {
            dimension = this.D.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_6dp);
        } else {
            dimension = f3;
        }
        if ((j9 & 4294967296L) != 0) {
            if (yVar != null) {
                iVarS4 = yVar.S4();
            } else {
                iVarS4 = null;
            }
            if (iVarS4 != null) {
                observableInt = iVarS4.K;
            } else {
                observableInt = null;
            }
            i9 = i8;
            R(21, observableInt);
            if (observableInt != null) {
            }
            if ((j9 & 134217728) == 0) {
                bVar = null;
            } else {
                if (jVarI5 != null) {
                    iVar2 = jVarI5.f64476m;
                } else {
                    iVar2 = iVar;
                }
                if (iVar2 != null) {
                    bVar = iVar2.n;
                } else {
                    bVar = null;
                }
            }
            j12 = j9 & 12599808;
            if (j12 != 0) {
                bVar = null;
            } else {
                bVar = null;
            }
            j13 = j9 & 14688256;
            if (j13 != 0) {
                iN = 0;
            } else if (z9) {
                iN = z.n(this.D, R.color.transparent);
            }
            if ((j9 & 12582944) != 0) {
                com.facebook.appevents.c.z0(this.w.f10142e, z2);
            }
            if ((j9 & 12582928) != 0) {
                view = this.w.f10142e;
                WeakHashMap weakHashMap3 = in.swiggy.android.food.utils.f.f51088a;
                view.getClass();
                tag = view.getTag(in.swiggy.android.food.d.tag_bl_pathways_collapse_state);
                bVar2 = bVar;
                if (tag instanceof Boolean) {
                    bool2 = (Boolean) tag;
                } else {
                    bool2 = null;
                }
                if (Intrinsics.e(bool2, Boolean.valueOf(z))) {
                    if (z) {
                        tag5 = view.getTag(in.swiggy.android.food.d.tag_bl_pathways_expanded_height);
                        if (tag5 instanceof Integer) {
                            num3 = (Integer) tag5;
                        } else {
                            num3 = null;
                        }
                        if (num3 == null) {
                            height2 = view.getHeight();
                            numValueOf2 = Integer.valueOf(height2);
                            if (height2 <= 0) {
                                numValueOf2 = null;
                            }
                            if (numValueOf2 == null) {
                                measuredHeight2 = view.getMeasuredHeight();
                                numValueOf2 = Integer.valueOf(measuredHeight2);
                                if (measuredHeight2 <= 0) {
                                    numValueOf2 = null;
                                }
                            }
                            iIntValue3 = numValueOf2.intValue();
                        } else {
                            if (num3.intValue() <= 0) {
                                num3 = null;
                            }
                            if (num3 != null) {
                                iIntValue3 = num3.intValue();
                            } else {
                                height2 = view.getHeight();
                                numValueOf2 = Integer.valueOf(height2);
                                if (height2 <= 0) {
                                    numValueOf2 = null;
                                }
                                if (numValueOf2 == null) {
                                    measuredHeight2 = view.getMeasuredHeight();
                                    numValueOf2 = Integer.valueOf(measuredHeight2);
                                    if (measuredHeight2 <= 0) {
                                        numValueOf2 = null;
                                    }
                                }
                                iIntValue3 = numValueOf2.intValue();
                            }
                        }
                        z17 = z16;
                        view.setTag(in.swiggy.android.food.d.tag_bl_pathways_expanded_height, Integer.valueOf(iIntValue3));
                        if (view.getHeight() != 0) {
                            layoutParams3 = view.getLayoutParams();
                            if (layoutParams3 != null) {
                                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                return;
                            } else {
                                layoutParams3.height = 0;
                                view.setLayoutParams(layoutParams3);
                            }
                        }
                        view.setTranslationY(-iIntValue3);
                        view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        i10 = i2;
                        f4 = dimension;
                    }
                    z17 = z16;
                    i11 = i2;
                    f4 = dimension;
                    i10 = i11;
                } else {
                    z17 = z16;
                    tag2 = view.getTag(in.swiggy.android.food.d.tag_bl_pathways_collapse_animator);
                    if (tag2 instanceof ValueAnimator) {
                        valueAnimator = (ValueAnimator) tag2;
                    } else {
                        valueAnimator = null;
                    }
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (z != 0) {
                        tag4 = view.getTag(in.swiggy.android.food.d.tag_bl_pathways_expanded_height);
                        if (tag4 instanceof Integer) {
                            num2 = (Integer) tag4;
                        } else {
                            num2 = null;
                        }
                        if (num2 != null) {
                            num2 = null;
                        } else {
                            num2 = null;
                        }
                        height = view.getHeight();
                        numValueOf = Integer.valueOf(height);
                        if (height <= 0) {
                            numValueOf = null;
                        }
                        if (numValueOf == null) {
                            measuredHeight = view.getMeasuredHeight();
                            numValueOf = Integer.valueOf(measuredHeight);
                            if (measuredHeight <= 0) {
                                numValueOf = null;
                            }
                        }
                        if (num2 != null) {
                            iIntValue = num2.intValue();
                        } else if (numValueOf != null) {
                            iIntValue = numValueOf.intValue();
                        } else {
                            i11 = i2;
                            f4 = dimension;
                        }
                        if (numValueOf != null) {
                            iIntValue2 = numValueOf.intValue();
                        } else {
                            iIntValue2 = iIntValue;
                        }
                        if (num2 == null) {
                            view.setTag(in.swiggy.android.food.d.tag_bl_pathways_expanded_height, Integer.valueOf(iIntValue));
                        }
                        view.setTag(in.swiggy.android.food.d.tag_bl_pathways_collapse_state, Boolean.TRUE);
                        final float translationY3 = view.getTranslationY();
                        final float f7 = -iIntValue;
                        final float alpha3 = view.getAlpha();
                        ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                        i11 = i2;
                        f4 = dimension;
                        valueAnimatorOfFloat5.setDuration(300L);
                        valueAnimatorOfFloat5.setInterpolator(new DecelerateInterpolator());
                        valueAnimatorOfFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.swiggy.android.food.utils.b
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                valueAnimator2.getClass();
                                float animatedFraction = valueAnimator2.getAnimatedFraction();
                                int i15 = iIntValue2;
                                int i16 = (int) (((0 - i15) * animatedFraction) + i15);
                                View view2 = view;
                                ViewGroup.LayoutParams layoutParams4 = view2.getLayoutParams();
                                if (layoutParams4 == null) {
                                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                    return;
                                }
                                layoutParams4.height = i16;
                                view2.setLayoutParams(layoutParams4);
                                float f8 = f7;
                                float f9 = translationY3;
                                view2.setTranslationY(((f8 - f9) * animatedFraction) + f9);
                                float f10 = alpha3;
                                view2.setAlpha(((in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO - f10) * animatedFraction) + f10);
                            }
                        });
                        valueAnimatorOfFloat5.addListener(new in.swiggy.android.food.utils.c(view, 0));
                        view.setTag(in.swiggy.android.food.d.tag_bl_pathways_collapse_animator, valueAnimatorOfFloat5);
                        valueAnimatorOfFloat5.start();
                    } else {
                        i11 = i2;
                        f4 = dimension;
                        tag3 = view.getTag(in.swiggy.android.food.d.tag_bl_pathways_expanded_height);
                        if (tag3 instanceof Integer) {
                            num = (Integer) tag3;
                        } else {
                            num = null;
                        }
                        if (num != null) {
                            num = null;
                        } else {
                            num = null;
                        }
                        view.setTag(in.swiggy.android.food.d.tag_bl_pathways_collapse_state, Boolean.FALSE);
                        if (num == null) {
                            view.setAlpha(1.0f);
                            view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            layoutParams2 = view.getLayoutParams();
                            if (layoutParams2 != null) {
                                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                return;
                            } else {
                                layoutParams2.height = -2;
                                view.setLayoutParams(layoutParams2);
                            }
                        } else {
                            view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            layoutParams = view.getLayoutParams();
                            if (layoutParams != null) {
                                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                return;
                            }
                            layoutParams.height = num.intValue();
                            view.setLayoutParams(layoutParams);
                            in.swiggy.android.food.utils.a aVar3 = new in.swiggy.android.food.utils.a(view, 0);
                            ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                            valueAnimatorOfFloat6.setDuration(200L);
                            valueAnimatorOfFloat6.setInterpolator(new DecelerateInterpolator());
                            valueAnimatorOfFloat6.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(view, 8));
                            i10 = i11;
                            valueAnimatorOfFloat6.addListener(new e1(view, aVar3, false, 5));
                            view.setTag(in.swiggy.android.food.d.tag_bl_pathways_collapse_animator, valueAnimatorOfFloat6);
                            valueAnimatorOfFloat6.start();
                        }
                    }
                    i10 = i11;
                }
            } else {
                z17 = z16;
                i10 = i2;
                f4 = dimension;
                bVar2 = bVar;
            }
            if ((j9 & 12582912) != 0) {
                this.w.Z(fVarE);
                this.y.a0(yVar);
                if (this.z.m()) {
                    ((z) this.z.b).N(225, yVar);
                }
                this.B.a0(str);
                this.B.c0(yVar);
                this.C.c0(yVar);
            }
            if ((j9 & 13631490) != 0) {
                com.facebook.appevents.c.z0(this.x, z13);
            }
            if ((j9 & 8388608) != 0) {
                l lVar3 = this.y;
                bool = Boolean.TRUE;
                lVar3.Z(bool);
                if (this.z.m()) {
                    ((z) this.z.b).N(15, Boolean.FALSE);
                }
                if (this.z.m()) {
                    ((z) this.z.b).N(99, bool);
                }
                this.B.Z(false);
                this.C.Z(false);
                this.C.a0(false);
                com.facebook.appevents.c.o0(this.G, this.K);
            }
            if ((j9 & j5) != 0) {
                if (!this.z.m()) {
                    kotlin.jvm.internal.m.d((ViewStub) this.z.f6552a, i5);
                }
                kotlin.jvm.internal.m.d(this.C.f10142e, i4);
            }
            if ((j9 & j4) != 0) {
                this.D.setTranslationY(i3);
            }
            if ((j9 & 12583936) != 0) {
                v.F(this.D, i6);
            }
            if (j13 != 0) {
                this.D.setBackground(new ColorDrawable(iN));
            }
            if (j11 != 0) {
                this.D.setElevation(f4);
            }
            if ((j9 & j3) != 0) {
                com.facebook.appevents.c.k0(this.J, i10);
            }
            if ((j9 & 12713984) != 0) {
                com.facebook.appevents.c.z0(this.F, z17);
            }
            if ((j9 & 12584960) != 0) {
                com.facebook.appevents.c.k0(this.G, i9);
            }
            if ((j9 & 12582976) != 0) {
                androidx.compose.foundation.text.contextmenu.internal.z.D(this.G, str3);
            }
            if ((j9 & 12616192) != 0) {
                com.facebook.appevents.ml.g.y(this.H, z12, z15);
            }
            if (j12 != 0) {
                frameLayout = this.H;
                frameLayout.getClass();
                if (bVar2 != null) {
                    frameLayout.setOnTouchListener(new in.swiggy.android.searchcommons.d(z14, bVar2, frameLayout));
                } else {
                    frameLayout.setOnTouchListener(null);
                }
            }
            this.y.h();
            this.C.h();
            this.w.h();
            this.B.h();
            zVar = (z) this.z.b;
            if (zVar != null) {
                zVar.h();
            }
            zVar2 = (z) this.A.b;
            if (zVar2 != null) {
                zVar2.h();
            }
        }
        i9 = i8;
        if ((j9 & 134217728) == 0) {
            bVar = null;
        } else {
            if (jVarI5 != null) {
                iVar2 = jVarI5.f64476m;
            } else {
                iVar2 = iVar;
            }
            if (iVar2 != null) {
                bVar = iVar2.n;
            } else {
                bVar = null;
            }
        }
        j12 = j9 & 12599808;
        if (j12 != 0) {
            bVar = null;
        } else {
            bVar = null;
        }
        j13 = j9 & 14688256;
        if (j13 != 0) {
            iN = 0;
        } else if (z9) {
            iN = z.n(this.D, R.color.transparent);
        }
        if ((j9 & 12582944) != 0) {
            com.facebook.appevents.c.z0(this.w.f10142e, z2);
        }
        if ((j9 & 12582928) != 0) {
            view = this.w.f10142e;
            WeakHashMap weakHashMap4 = in.swiggy.android.food.utils.f.f51088a;
            view.getClass();
            tag = view.getTag(in.swiggy.android.food.d.tag_bl_pathways_collapse_state);
            bVar2 = bVar;
            if (tag instanceof Boolean) {
                bool2 = (Boolean) tag;
            } else {
                bool2 = null;
            }
            if (Intrinsics.e(bool2, Boolean.valueOf(z))) {
                if (z) {
                    tag5 = view.getTag(in.swiggy.android.food.d.tag_bl_pathways_expanded_height);
                    if (tag5 instanceof Integer) {
                        num3 = (Integer) tag5;
                    } else {
                        num3 = null;
                    }
                    if (num3 == null) {
                        height2 = view.getHeight();
                        numValueOf2 = Integer.valueOf(height2);
                        if (height2 <= 0) {
                            numValueOf2 = null;
                        }
                        if (numValueOf2 == null) {
                            measuredHeight2 = view.getMeasuredHeight();
                            numValueOf2 = Integer.valueOf(measuredHeight2);
                            if (measuredHeight2 <= 0) {
                                numValueOf2 = null;
                            }
                        }
                        iIntValue3 = numValueOf2.intValue();
                    } else {
                        if (num3.intValue() <= 0) {
                            num3 = null;
                        }
                        if (num3 != null) {
                            iIntValue3 = num3.intValue();
                        } else {
                            height2 = view.getHeight();
                            numValueOf2 = Integer.valueOf(height2);
                            if (height2 <= 0) {
                                numValueOf2 = null;
                            }
                            if (numValueOf2 == null) {
                                measuredHeight2 = view.getMeasuredHeight();
                                numValueOf2 = Integer.valueOf(measuredHeight2);
                                if (measuredHeight2 <= 0) {
                                    numValueOf2 = null;
                                }
                            }
                            iIntValue3 = numValueOf2.intValue();
                        }
                    }
                    z17 = z16;
                    view.setTag(in.swiggy.android.food.d.tag_bl_pathways_expanded_height, Integer.valueOf(iIntValue3));
                    if (view.getHeight() != 0) {
                        layoutParams3 = view.getLayoutParams();
                        if (layoutParams3 != null) {
                            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                            return;
                        } else {
                            layoutParams3.height = 0;
                            view.setLayoutParams(layoutParams3);
                        }
                    }
                    view.setTranslationY(-iIntValue3);
                    view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    i10 = i2;
                    f4 = dimension;
                }
                z17 = z16;
                i11 = i2;
                f4 = dimension;
                i10 = i11;
            } else {
                z17 = z16;
                tag2 = view.getTag(in.swiggy.android.food.d.tag_bl_pathways_collapse_animator);
                if (tag2 instanceof ValueAnimator) {
                    valueAnimator = (ValueAnimator) tag2;
                } else {
                    valueAnimator = null;
                }
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                if (z != 0) {
                    tag4 = view.getTag(in.swiggy.android.food.d.tag_bl_pathways_expanded_height);
                    if (tag4 instanceof Integer) {
                        num2 = (Integer) tag4;
                    } else {
                        num2 = null;
                    }
                    if (num2 != null) {
                        num2 = null;
                    } else {
                        num2 = null;
                    }
                    height = view.getHeight();
                    numValueOf = Integer.valueOf(height);
                    if (height <= 0) {
                        numValueOf = null;
                    }
                    if (numValueOf == null) {
                        measuredHeight = view.getMeasuredHeight();
                        numValueOf = Integer.valueOf(measuredHeight);
                        if (measuredHeight <= 0) {
                            numValueOf = null;
                        }
                    }
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else if (numValueOf != null) {
                        iIntValue = numValueOf.intValue();
                    } else {
                        i11 = i2;
                        f4 = dimension;
                    }
                    if (numValueOf != null) {
                        iIntValue2 = numValueOf.intValue();
                    } else {
                        iIntValue2 = iIntValue;
                    }
                    if (num2 == null) {
                        view.setTag(in.swiggy.android.food.d.tag_bl_pathways_expanded_height, Integer.valueOf(iIntValue));
                    }
                    view.setTag(in.swiggy.android.food.d.tag_bl_pathways_collapse_state, Boolean.TRUE);
                    final float translationY4 = view.getTranslationY();
                    final float f8 = -iIntValue;
                    final float alpha4 = view.getAlpha();
                    ValueAnimator valueAnimatorOfFloat7 = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                    i11 = i2;
                    f4 = dimension;
                    valueAnimatorOfFloat7.setDuration(300L);
                    valueAnimatorOfFloat7.setInterpolator(new DecelerateInterpolator());
                    valueAnimatorOfFloat7.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.swiggy.android.food.utils.b
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                            valueAnimator2.getClass();
                            float animatedFraction = valueAnimator2.getAnimatedFraction();
                            int i15 = iIntValue2;
                            int i16 = (int) (((0 - i15) * animatedFraction) + i15);
                            View view2 = view;
                            ViewGroup.LayoutParams layoutParams4 = view2.getLayoutParams();
                            if (layoutParams4 == null) {
                                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                return;
                            }
                            layoutParams4.height = i16;
                            view2.setLayoutParams(layoutParams4);
                            float f9 = f8;
                            float f10 = translationY4;
                            view2.setTranslationY(((f9 - f10) * animatedFraction) + f10);
                            float f11 = alpha4;
                            view2.setAlpha(((in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO - f11) * animatedFraction) + f11);
                        }
                    });
                    valueAnimatorOfFloat7.addListener(new in.swiggy.android.food.utils.c(view, 0));
                    view.setTag(in.swiggy.android.food.d.tag_bl_pathways_collapse_animator, valueAnimatorOfFloat7);
                    valueAnimatorOfFloat7.start();
                } else {
                    i11 = i2;
                    f4 = dimension;
                    tag3 = view.getTag(in.swiggy.android.food.d.tag_bl_pathways_expanded_height);
                    if (tag3 instanceof Integer) {
                        num = (Integer) tag3;
                    } else {
                        num = null;
                    }
                    if (num != null) {
                        num = null;
                    } else {
                        num = null;
                    }
                    view.setTag(in.swiggy.android.food.d.tag_bl_pathways_collapse_state, Boolean.FALSE);
                    if (num == null) {
                        view.setAlpha(1.0f);
                        view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        layoutParams2 = view.getLayoutParams();
                        if (layoutParams2 != null) {
                            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                            return;
                        } else {
                            layoutParams2.height = -2;
                            view.setLayoutParams(layoutParams2);
                        }
                    } else {
                        view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        layoutParams = view.getLayoutParams();
                        if (layoutParams != null) {
                            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                            return;
                        }
                        layoutParams.height = num.intValue();
                        view.setLayoutParams(layoutParams);
                        in.swiggy.android.food.utils.a aVar4 = new in.swiggy.android.food.utils.a(view, 0);
                        ValueAnimator valueAnimatorOfFloat8 = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                        valueAnimatorOfFloat8.setDuration(200L);
                        valueAnimatorOfFloat8.setInterpolator(new DecelerateInterpolator());
                        valueAnimatorOfFloat8.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(view, 8));
                        i10 = i11;
                        valueAnimatorOfFloat8.addListener(new e1(view, aVar4, false, 5));
                        view.setTag(in.swiggy.android.food.d.tag_bl_pathways_collapse_animator, valueAnimatorOfFloat8);
                        valueAnimatorOfFloat8.start();
                    }
                }
                i10 = i11;
            }
        } else {
            z17 = z16;
            i10 = i2;
            f4 = dimension;
            bVar2 = bVar;
        }
        if ((j9 & 12582912) != 0) {
            this.w.Z(fVarE);
            this.y.a0(yVar);
            if (this.z.m()) {
                ((z) this.z.b).N(225, yVar);
            }
            this.B.a0(str);
            this.B.c0(yVar);
            this.C.c0(yVar);
        }
        if ((j9 & 13631490) != 0) {
            com.facebook.appevents.c.z0(this.x, z13);
        }
        if ((j9 & 8388608) != 0) {
            l lVar4 = this.y;
            bool = Boolean.TRUE;
            lVar4.Z(bool);
            if (this.z.m()) {
                ((z) this.z.b).N(15, Boolean.FALSE);
            }
            if (this.z.m()) {
                ((z) this.z.b).N(99, bool);
            }
            this.B.Z(false);
            this.C.Z(false);
            this.C.a0(false);
            com.facebook.appevents.c.o0(this.G, this.K);
        }
        if ((j9 & j5) != 0) {
            if (!this.z.m()) {
                kotlin.jvm.internal.m.d((ViewStub) this.z.f6552a, i5);
            }
            kotlin.jvm.internal.m.d(this.C.f10142e, i4);
        }
        if ((j9 & j4) != 0) {
            this.D.setTranslationY(i3);
        }
        if ((j9 & 12583936) != 0) {
            v.F(this.D, i6);
        }
        if (j13 != 0) {
            this.D.setBackground(new ColorDrawable(iN));
        }
        if (j11 != 0) {
            this.D.setElevation(f4);
        }
        if ((j9 & j3) != 0) {
            com.facebook.appevents.c.k0(this.J, i10);
        }
        if ((j9 & 12713984) != 0) {
            com.facebook.appevents.c.z0(this.F, z17);
        }
        if ((j9 & 12584960) != 0) {
            com.facebook.appevents.c.k0(this.G, i9);
        }
        if ((j9 & 12582976) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.G, str3);
        }
        if ((j9 & 12616192) != 0) {
            com.facebook.appevents.ml.g.y(this.H, z12, z15);
        }
        if (j12 != 0) {
            frameLayout = this.H;
            frameLayout.getClass();
            if (bVar2 != null) {
                frameLayout.setOnTouchListener(new in.swiggy.android.searchcommons.d(z14, bVar2, frameLayout));
            } else {
                frameLayout.setOnTouchListener(null);
            }
        }
        this.y.h();
        this.C.h();
        this.w.h();
        this.B.h();
        zVar = (z) this.z.b;
        if (zVar != null) {
            zVar.h();
        }
        zVar2 = (z) this.A.b;
        if (zVar2 != null) {
            zVar2.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.L != 0) {
                    return true;
                }
                return this.y.p() || this.C.p() || this.w.p() || this.B.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.L = 8388608L;
        }
        this.y.t();
        this.C.t();
        this.w.t();
        this.B.t();
        C();
    }
}
