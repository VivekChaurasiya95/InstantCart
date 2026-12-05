package in.swiggy.android.menu.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final class r extends androidx.databinding.z {
    public static final androidx.work.impl.model.z W;
    public static final SparseIntArray X;
    public final h A;
    public final View B;
    public final ImageView C;
    public final androidx.compose.runtime.internal.b D;
    public final View E;
    public final View F;
    public final in.swiggy.android.menucommons.databinding.b G;
    public final LinearLayout H;
    public final DLSLottieAnimationView I;
    public final androidx.compose.runtime.internal.b J;
    public final ShapeableImageView K;
    public final CardView L;
    public final androidx.compose.runtime.internal.b M;
    public final ConstraintLayout N;
    public final j O;
    public final androidx.compose.runtime.internal.b P;
    public final androidx.compose.runtime.internal.b Q;
    public final androidx.compose.runtime.internal.b R;
    public final c0 S;
    public final View T;
    public in.swiggy.android.menu.header.h0 U;
    public long V;
    public final w w;
    public final View x;
    public final View y;
    public final DlsTextView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(27);
        W = zVar;
        zVar.Q(1, new String[]{"menu_header_toolbar_layout_v4", "menu_header_brand_pages_ftue", "calendar_help_card", "menu_header_pocket_hero_layout"}, new int[]{18, 19, 21, 22}, new int[]{in.swiggy.android.menu.f.menu_header_toolbar_layout_v4, in.swiggy.android.menu.f.menu_header_brand_pages_ftue, in.swiggy.android.menucommons.d.calendar_help_card, in.swiggy.android.menu.f.menu_header_pocket_hero_layout});
        zVar.Q(10, new String[]{"menu_header_card_default_layout"}, new int[]{20}, new int[]{in.swiggy.android.menu.f.menu_header_card_default_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        X = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menu.e.stub2, 11);
        sparseIntArray.put(in.swiggy.android.menu.e.stub3, 12);
        sparseIntArray.put(in.swiggy.android.menu.e.stub4, 13);
        sparseIntArray.put(in.swiggy.android.menu.e.rain_animation, 15);
        sparseIntArray.put(in.swiggy.android.menu.e.header_banner_layout, 16);
        sparseIntArray.put(in.swiggy.android.menu.e.reviews_summary_container, 17);
        sparseIntArray.put(in.swiggy.android.menu.e.barrier, 23);
        sparseIntArray.put(in.swiggy.android.menu.e.left_bottom_arc, 24);
        sparseIntArray.put(in.swiggy.android.menu.e.right_bottom_arc, 25);
        sparseIntArray.put(in.swiggy.android.menu.e.bottom_view, 26);
    }

    public r(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 27, W, X);
        w wVar = (w) objArrX[22];
        View view2 = (View) objArrX[26];
        View view3 = (View) objArrX[8];
        DlsTextView dlsTextView = (DlsTextView) objArrX[7];
        h hVar = (h) objArrX[19];
        View view4 = (View) objArrX[9];
        ImageView imageView = (ImageView) objArrX[6];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[16]);
        View view5 = (View) objArrX[4];
        View view6 = (View) objArrX[3];
        in.swiggy.android.menucommons.databinding.b bVar2 = (in.swiggy.android.menucommons.databinding.b) objArrX[21];
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[14];
        androidx.compose.runtime.internal.b bVar3 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[15]);
        ShapeableImageView shapeableImageView = (ShapeableImageView) objArrX[2];
        CardView cardView = (CardView) objArrX[10];
        androidx.compose.runtime.internal.b bVar4 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[17]);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        j jVar = (j) objArrX[20];
        androidx.compose.runtime.internal.b bVar5 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[11]);
        androidx.compose.runtime.internal.b bVar6 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[12]);
        androidx.compose.runtime.internal.b bVar7 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[13]);
        c0 c0Var = (c0) objArrX[18];
        View view7 = (View) objArrX[5];
        super(36, view, gVar);
        this.w = wVar;
        this.x = view2;
        this.y = view3;
        this.z = dlsTextView;
        this.A = hVar;
        this.B = view4;
        this.C = imageView;
        this.D = bVar;
        this.E = view5;
        this.F = view6;
        this.G = bVar2;
        this.H = linearLayout;
        this.I = dLSLottieAnimationView;
        this.J = bVar3;
        this.K = shapeableImageView;
        this.L = cardView;
        this.M = bVar4;
        this.N = constraintLayout;
        this.O = jVar;
        this.P = bVar5;
        this.Q = bVar6;
        this.R = bVar7;
        this.S = c0Var;
        this.T = view7;
        this.V = -1L;
        if (wVar != null) {
            wVar.f10148k = this;
        }
        view3.setTag(null);
        dlsTextView.setTag(null);
        if (hVar != null) {
            hVar.f10148k = this;
        }
        view4.setTag(null);
        imageView.setTag(null);
        bVar.f6555e = this;
        view5.setTag(null);
        view6.setTag(null);
        if (bVar2 != null) {
            bVar2.f10148k = this;
        }
        linearLayout.setTag(null);
        dLSLottieAnimationView.setTag(null);
        bVar3.f6555e = this;
        shapeableImageView.setTag(null);
        cardView.setTag(null);
        bVar4.f6555e = this;
        constraintLayout.setTag(null);
        if (jVar != null) {
            jVar.f10148k = this;
        }
        bVar5.f6555e = this;
        bVar6.f6555e = this;
        bVar7.f6555e = this;
        if (c0Var != null) {
            c0Var.f10148k = this;
        }
        view7.setTag(null);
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
                    this.V |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V |= 131072;
                    break;
                }
                return true;
            case 18:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V |= 262144;
                    break;
                }
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V |= 524288;
                    break;
                }
                return true;
            case 20:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V |= FileUtils.ONE_MB;
                    break;
                }
                return true;
            case 21:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V |= 2097152;
                    break;
                }
                return true;
            case 22:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V |= 4194304;
                    break;
                }
                return true;
            case 23:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V |= 8388608;
                    break;
                }
                return true;
            case 24:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V |= 16777216;
                    break;
                }
                return true;
            case 25:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V |= 33554432;
                    break;
                }
                return true;
            case 26:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V |= 67108864;
                    break;
                }
                return true;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V |= 134217728;
                    break;
                }
                return true;
            case 28:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V |= 268435456;
                    break;
                }
                return true;
            case 29:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V |= 536870912;
                    break;
                }
                return true;
            case 30:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V |= FileUtils.ONE_GB;
                    break;
                }
                return true;
            case 31:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V |= 2147483648L;
                    break;
                }
                return true;
            case 32:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V |= 4294967296L;
                    break;
                }
                return true;
            case 33:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V |= 8589934592L;
                    break;
                }
                return true;
            case 34:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V |= 17179869184L;
                    break;
                }
                return true;
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V |= 34359738368L;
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
        this.S.J(lifecycleOwner);
        this.A.J(lifecycleOwner);
        this.O.J(lifecycleOwner);
        this.G.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.U = (in.swiggy.android.menu.header.h0) obj;
        synchronized (this) {
            this.V |= 68719476736L;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x022a  */
    /* JADX WARN: Code duplicated, block: B:102:0x022d  */
    /* JADX WARN: Code duplicated, block: B:103:0x022f  */
    /* JADX WARN: Code duplicated, block: B:106:0x023c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x023e  */
    /* JADX WARN: Code duplicated, block: B:109:0x0243  */
    /* JADX WARN: Code duplicated, block: B:112:0x024c  */
    /* JADX WARN: Code duplicated, block: B:117:0x025c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x025e  */
    /* JADX WARN: Code duplicated, block: B:120:0x0265  */
    /* JADX WARN: Code duplicated, block: B:123:0x026c  */
    /* JADX WARN: Code duplicated, block: B:124:0x0273  */
    /* JADX WARN: Code duplicated, block: B:128:0x027c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x027e  */
    /* JADX WARN: Code duplicated, block: B:131:0x0287  */
    /* JADX WARN: Code duplicated, block: B:134:0x0298  */
    /* JADX WARN: Code duplicated, block: B:135:0x029f  */
    /* JADX WARN: Code duplicated, block: B:137:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:138:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:139:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:142:0x02b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:143:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:145:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:148:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:149:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:153:0x02d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:156:0x02da  */
    /* JADX WARN: Code duplicated, block: B:159:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:160:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:164:0x02ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:165:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:167:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:170:0x030b  */
    /* JADX WARN: Code duplicated, block: B:171:0x0312  */
    /* JADX WARN: Code duplicated, block: B:173:0x0315  */
    /* JADX WARN: Code duplicated, block: B:174:0x0318  */
    /* JADX WARN: Code duplicated, block: B:177:0x031f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:178:0x0321  */
    /* JADX WARN: Code duplicated, block: B:179:0x0326  */
    /* JADX WARN: Code duplicated, block: B:182:0x032c  */
    /* JADX WARN: Code duplicated, block: B:185:0x0339 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:186:0x033b  */
    /* JADX WARN: Code duplicated, block: B:187:0x0346  */
    /* JADX WARN: Code duplicated, block: B:190:0x034d  */
    /* JADX WARN: Code duplicated, block: B:192:0x0352  */
    /* JADX WARN: Code duplicated, block: B:195:0x035a  */
    /* JADX WARN: Code duplicated, block: B:196:0x0360  */
    /* JADX WARN: Code duplicated, block: B:198:0x0364  */
    /* JADX WARN: Code duplicated, block: B:201:0x0370  */
    /* JADX WARN: Code duplicated, block: B:203:0x0374  */
    /* JADX WARN: Code duplicated, block: B:205:0x0379  */
    /* JADX WARN: Code duplicated, block: B:208:0x0382  */
    /* JADX WARN: Code duplicated, block: B:209:0x0385  */
    /* JADX WARN: Code duplicated, block: B:213:0x0390 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:214:0x0392  */
    /* JADX WARN: Code duplicated, block: B:216:0x039b  */
    /* JADX WARN: Code duplicated, block: B:219:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:220:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:222:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:223:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:225:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:228:0x03cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:229:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:231:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:234:0x03df  */
    /* JADX WARN: Code duplicated, block: B:235:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:239:0x03eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:240:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:241:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:244:0x0402  */
    /* JADX WARN: Code duplicated, block: B:245:0x0408  */
    /* JADX WARN: Code duplicated, block: B:247:0x040c  */
    /* JADX WARN: Code duplicated, block: B:250:0x0418 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:251:0x041a  */
    /* JADX WARN: Code duplicated, block: B:253:0x041f  */
    /* JADX WARN: Code duplicated, block: B:256:0x0428  */
    /* JADX WARN: Code duplicated, block: B:257:0x042b  */
    /* JADX WARN: Code duplicated, block: B:259:0x042e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:260:0x0430  */
    /* JADX WARN: Code duplicated, block: B:262:0x0439  */
    /* JADX WARN: Code duplicated, block: B:263:0x043e  */
    /* JADX WARN: Code duplicated, block: B:266:0x044c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:267:0x044e  */
    /* JADX WARN: Code duplicated, block: B:268:0x0451  */
    /* JADX WARN: Code duplicated, block: B:271:0x0459  */
    /* JADX WARN: Code duplicated, block: B:272:0x045c  */
    /* JADX WARN: Code duplicated, block: B:275:0x0463 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:276:0x0465  */
    /* JADX WARN: Code duplicated, block: B:278:0x046a  */
    /* JADX WARN: Code duplicated, block: B:281:0x0473  */
    /* JADX WARN: Code duplicated, block: B:282:0x0476  */
    /* JADX WARN: Code duplicated, block: B:286:0x047f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:287:0x0481  */
    /* JADX WARN: Code duplicated, block: B:289:0x0486  */
    /* JADX WARN: Code duplicated, block: B:292:0x048f  */
    /* JADX WARN: Code duplicated, block: B:293:0x0492  */
    /* JADX WARN: Code duplicated, block: B:297:0x049b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:298:0x049d  */
    /* JADX WARN: Code duplicated, block: B:300:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:303:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:304:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:308:0x04b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:309:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:311:0x04be  */
    /* JADX WARN: Code duplicated, block: B:314:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:315:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:317:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:320:0x04de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:321:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:322:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:325:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:327:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:330:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:331:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:333:0x0509  */
    /* JADX WARN: Code duplicated, block: B:336:0x0512  */
    /* JADX WARN: Code duplicated, block: B:338:0x0516  */
    /* JADX WARN: Code duplicated, block: B:340:0x051d  */
    /* JADX WARN: Code duplicated, block: B:343:0x0524  */
    /* JADX WARN: Code duplicated, block: B:344:0x0527  */
    /* JADX WARN: Code duplicated, block: B:346:0x052a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:347:0x052c  */
    /* JADX WARN: Code duplicated, block: B:349:0x0586  */
    /* JADX WARN: Code duplicated, block: B:350:0x0589  */
    /* JADX WARN: Code duplicated, block: B:43:0x016a  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:74:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:77:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:83:0x01f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:86:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:89:0x0203  */
    /* JADX WARN: Code duplicated, block: B:90:0x0206  */
    /* JADX WARN: Code duplicated, block: B:91:0x0208  */
    /* JADX WARN: Code duplicated, block: B:94:0x0212  */
    /* JADX WARN: Code duplicated, block: B:96:0x0216  */
    /* JADX WARN: Code duplicated, block: B:98:0x021f  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:275:0x0463
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // androidx.databinding.z
    public final void g() {
        /*
            Method dump skipped, instruction units count: 2849
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.menu.databinding.r.g():void");
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.V != 0) {
                    return true;
                }
                return this.S.p() || this.A.p() || this.O.p() || this.G.p() || this.w.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.V = 137438953472L;
        }
        this.S.t();
        this.A.t();
        this.O.t();
        this.G.t();
        this.w.t();
        C();
    }
}
