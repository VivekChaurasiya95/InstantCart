package in.swiggy.android.menu.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.menu.header.o0;
import in.swiggy.android.menu.header.q0;
import in.swiggy.dls.componentkit.menuitem.HorizontalMenuItemRating;
import java.util.HashMap;
import kotlin.Lazy;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends androidx.databinding.z {
    public static final androidx.work.impl.model.z S;
    public final AppCompatImageView A;
    public final DlsTextView B;
    public final DlsTextView C;
    public final b D;
    public final DlsTextView E;
    public final e0 F;
    public final DlsTextView G;
    public final DlsTextView H;
    public final HorizontalMenuItemRating I;
    public final DlsTextView J;
    public final u K;
    public final DlsIcon L;
    public final DlsTextView M;
    public final View N;
    public final k0 O;
    public in.swiggy.android.menu.header.h0 P;
    public in.swiggy.android.menu.header.t Q;
    public long R;
    public final LinearLayout w;
    public final ConstraintLayout x;
    public final p y;
    public final DlsTextView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(19);
        S = zVar;
        zVar.Q(0, new String[]{"group_order_menu_layout", "menu_header_orderability_info_layout", "menu_header_closing_time_layout", "menu_nearest_outlet_banner", "restaurant_swiggy_one_v4"}, new int[]{14, 15, 16, 17, 18}, new int[]{in.swiggy.android.menu.f.group_order_menu_layout, in.swiggy.android.menu.f.menu_header_orderability_info_layout, in.swiggy.android.menu.f.menu_header_closing_time_layout, in.swiggy.android.menu.f.menu_nearest_outlet_banner, in.swiggy.android.menu.f.restaurant_swiggy_one_v4});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(androidx.databinding.g gVar, View view) {
        super(30, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 19, S, null);
        LinearLayout linearLayout = (LinearLayout) objArrX[3];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        p pVar = (p) objArrX[16];
        DlsTextView dlsTextView = (DlsTextView) objArrX[13];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[12];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[7];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[9];
        b bVar = (b) objArrX[14];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[8];
        e0 e0Var = (e0) objArrX[17];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[10];
        DlsTextView dlsTextView6 = (DlsTextView) objArrX[2];
        HorizontalMenuItemRating horizontalMenuItemRating = (HorizontalMenuItemRating) objArrX[1];
        DlsTextView dlsTextView7 = (DlsTextView) objArrX[4];
        u uVar = (u) objArrX[15];
        DlsIcon dlsIcon = (DlsIcon) objArrX[6];
        DlsTextView dlsTextView8 = (DlsTextView) objArrX[5];
        View view2 = (View) objArrX[11];
        k0 k0Var = (k0) objArrX[18];
        this.w = linearLayout;
        this.x = constraintLayout;
        this.y = pVar;
        this.z = dlsTextView;
        this.A = appCompatImageView;
        this.B = dlsTextView2;
        this.C = dlsTextView3;
        this.D = bVar;
        this.E = dlsTextView4;
        this.F = e0Var;
        this.G = dlsTextView5;
        this.H = dlsTextView6;
        this.I = horizontalMenuItemRating;
        this.J = dlsTextView7;
        this.K = uVar;
        this.L = dlsIcon;
        this.M = dlsTextView8;
        this.N = view2;
        this.O = k0Var;
        this.R = -1L;
        linearLayout.setTag(null);
        constraintLayout.setTag(null);
        if (pVar != null) {
            pVar.f10148k = this;
        }
        dlsTextView.setTag(null);
        appCompatImageView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        if (bVar != null) {
            bVar.f10148k = this;
        }
        dlsTextView4.setTag(null);
        if (e0Var != null) {
            e0Var.f10148k = this;
        }
        dlsTextView5.setTag(null);
        dlsTextView6.setTag(null);
        horizontalMenuItemRating.setTag(null);
        dlsTextView7.setTag(null);
        if (uVar != null) {
            uVar.f10148k = this;
        }
        dlsIcon.setTag(null);
        dlsTextView8.setTag(null);
        view2.setTag(null);
        if (k0Var != null) {
            k0Var.f10148k = this;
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
                    this.R |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 131072;
                    break;
                }
                return true;
            case 18:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 262144;
                    break;
                }
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 524288;
                    break;
                }
                return true;
            case 20:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= FileUtils.ONE_MB;
                    break;
                }
                return true;
            case 21:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 2097152;
                    break;
                }
                return true;
            case 22:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 4194304;
                    break;
                }
                return true;
            case 23:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 8388608;
                    break;
                }
                return true;
            case 24:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 16777216;
                    break;
                }
                return true;
            case 25:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 33554432;
                    break;
                }
                return true;
            case 26:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 67108864;
                    break;
                }
                return true;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 134217728;
                    break;
                }
                return true;
            case 28:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 268435456;
                    break;
                }
                return true;
            case 29:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 536870912;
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
        this.D.J(lifecycleOwner);
        this.K.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
        this.F.J(lifecycleOwner);
        this.O.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            this.P = (in.swiggy.android.menu.header.h0) obj;
            synchronized (this) {
                this.R |= FileUtils.ONE_GB;
            }
            c(225);
            C();
            return true;
        }
        if (226 != i2) {
            return false;
        }
        this.Q = (in.swiggy.android.menu.header.t) obj;
        synchronized (this) {
            this.R |= 2147483648L;
        }
        c(226);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01be  */
    /* JADX WARN: Code duplicated, block: B:101:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:103:0x01c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:106:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:107:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:110:0x01e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:112:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:115:0x01f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:118:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:121:0x0202  */
    /* JADX WARN: Code duplicated, block: B:122:0x021a  */
    /* JADX WARN: Code duplicated, block: B:124:0x022c  */
    /* JADX WARN: Code duplicated, block: B:127:0x0248 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x024a  */
    /* JADX WARN: Code duplicated, block: B:129:0x0253  */
    /* JADX WARN: Code duplicated, block: B:132:0x025d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:133:0x025f  */
    /* JADX WARN: Code duplicated, block: B:134:0x0264  */
    /* JADX WARN: Code duplicated, block: B:136:0x0268  */
    /* JADX WARN: Code duplicated, block: B:138:0x026d  */
    /* JADX WARN: Code duplicated, block: B:140:0x0276  */
    /* JADX WARN: Code duplicated, block: B:143:0x0280 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:144:0x0282  */
    /* JADX WARN: Code duplicated, block: B:146:0x0287  */
    /* JADX WARN: Code duplicated, block: B:149:0x0290  */
    /* JADX WARN: Code duplicated, block: B:150:0x0297  */
    /* JADX WARN: Code duplicated, block: B:154:0x02a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:155:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:157:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:160:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:161:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:165:0x02be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:166:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:168:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:171:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:172:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:174:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:177:0x02fb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:180:0x030c  */
    /* JADX WARN: Code duplicated, block: B:181:0x0311  */
    /* JADX WARN: Code duplicated, block: B:184:0x0328  */
    /* JADX WARN: Code duplicated, block: B:186:0x032c  */
    /* JADX WARN: Code duplicated, block: B:188:0x0333  */
    /* JADX WARN: Code duplicated, block: B:191:0x033b  */
    /* JADX WARN: Code duplicated, block: B:192:0x0342  */
    /* JADX WARN: Code duplicated, block: B:195:0x0348  */
    /* JADX WARN: Code duplicated, block: B:197:0x034e  */
    /* JADX WARN: Code duplicated, block: B:200:0x0356  */
    /* JADX WARN: Code duplicated, block: B:201:0x035f  */
    /* JADX WARN: Code duplicated, block: B:203:0x0366  */
    /* JADX WARN: Code duplicated, block: B:206:0x0374  */
    /* JADX WARN: Code duplicated, block: B:208:0x0378  */
    /* JADX WARN: Code duplicated, block: B:210:0x037d  */
    /* JADX WARN: Code duplicated, block: B:213:0x0387  */
    /* JADX WARN: Code duplicated, block: B:214:0x038a  */
    /* JADX WARN: Code duplicated, block: B:218:0x0395 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:219:0x0397  */
    /* JADX WARN: Code duplicated, block: B:221:0x039c  */
    /* JADX WARN: Code duplicated, block: B:224:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:225:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:228:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:23:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:266:0x04ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:267:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:269:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:26:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:272:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:273:0x0506  */
    /* JADX WARN: Code duplicated, block: B:275:0x050a  */
    /* JADX WARN: Code duplicated, block: B:276:0x050f  */
    /* JADX WARN: Code duplicated, block: B:279:0x0514 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:280:0x0516  */
    /* JADX WARN: Code duplicated, block: B:282:0x051e  */
    /* JADX WARN: Code duplicated, block: B:283:0x0524  */
    /* JADX WARN: Code duplicated, block: B:286:0x052e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:287:0x0530  */
    /* JADX WARN: Code duplicated, block: B:288:0x0539  */
    /* JADX WARN: Code duplicated, block: B:291:0x0546  */
    /* JADX WARN: Code duplicated, block: B:293:0x054b  */
    /* JADX WARN: Code duplicated, block: B:296:0x0556 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:297:0x0558  */
    /* JADX WARN: Code duplicated, block: B:299:0x055d  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:302:0x0567  */
    /* JADX WARN: Code duplicated, block: B:303:0x056a  */
    /* JADX WARN: Code duplicated, block: B:307:0x0575 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:308:0x0577  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:310:0x057c  */
    /* JADX WARN: Code duplicated, block: B:313:0x0586  */
    /* JADX WARN: Code duplicated, block: B:314:0x0589  */
    /* JADX WARN: Code duplicated, block: B:316:0x058c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:317:0x058e  */
    /* JADX WARN: Code duplicated, block: B:320:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:321:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:36:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:389:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:391:0x06d5  */
    /* JADX WARN: Code duplicated, block: B:393:0x06da  */
    /* JADX WARN: Code duplicated, block: B:396:0x06e4  */
    /* JADX WARN: Code duplicated, block: B:397:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:399:0x06eb  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:404:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:407:0x0702 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:409:0x0705  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:411:0x070e  */
    /* JADX WARN: Code duplicated, block: B:414:0x0717 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:415:0x0719  */
    /* JADX WARN: Code duplicated, block: B:416:0x071c  */
    /* JADX WARN: Code duplicated, block: B:418:0x0720 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:419:0x0722  */
    /* JADX WARN: Code duplicated, block: B:421:0x072a  */
    /* JADX WARN: Code duplicated, block: B:422:0x0730  */
    /* JADX WARN: Code duplicated, block: B:425:0x0738 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:426:0x073a  */
    /* JADX WARN: Code duplicated, block: B:428:0x073e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:429:0x0740  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:432:0x0747  */
    /* JADX WARN: Code duplicated, block: B:435:0x074e  */
    /* JADX WARN: Code duplicated, block: B:436:0x075b  */
    /* JADX WARN: Code duplicated, block: B:437:0x0768  */
    /* JADX WARN: Code duplicated, block: B:440:0x0778 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:442:0x077b  */
    /* JADX WARN: Code duplicated, block: B:444:0x077f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:445:0x0781  */
    /* JADX WARN: Code duplicated, block: B:446:0x0784  */
    /* JADX WARN: Code duplicated, block: B:447:0x078c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0104  */
    /* JADX WARN: Code duplicated, block: B:450:0x0799 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:451:0x079b  */
    /* JADX WARN: Code duplicated, block: B:453:0x07a2  */
    /* JADX WARN: Code duplicated, block: B:456:0x07aa  */
    /* JADX WARN: Code duplicated, block: B:458:0x07b4  */
    /* JADX WARN: Code duplicated, block: B:459:0x07b9  */
    /* JADX WARN: Code duplicated, block: B:45:0x0107  */
    /* JADX WARN: Code duplicated, block: B:462:0x07bf  */
    /* JADX WARN: Code duplicated, block: B:465:0x07c9  */
    /* JADX WARN: Code duplicated, block: B:467:0x07cd  */
    /* JADX WARN: Code duplicated, block: B:469:0x07d2  */
    /* JADX WARN: Code duplicated, block: B:472:0x07dc  */
    /* JADX WARN: Code duplicated, block: B:473:0x07df  */
    /* JADX WARN: Code duplicated, block: B:475:0x07e3  */
    /* JADX WARN: Code duplicated, block: B:47:0x010b  */
    /* JADX WARN: Code duplicated, block: B:480:0x07f1  */
    /* JADX WARN: Code duplicated, block: B:483:0x07f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:484:0x07fa  */
    /* JADX WARN: Code duplicated, block: B:485:0x07fd  */
    /* JADX WARN: Code duplicated, block: B:488:0x0802  */
    /* JADX WARN: Code duplicated, block: B:48:0x0110  */
    /* JADX WARN: Code duplicated, block: B:490:0x0806 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:491:0x0808  */
    /* JADX WARN: Code duplicated, block: B:494:0x0812  */
    /* JADX WARN: Code duplicated, block: B:495:0x0818  */
    /* JADX WARN: Code duplicated, block: B:498:0x0821 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:500:0x0824  */
    /* JADX WARN: Code duplicated, block: B:502:0x082b  */
    /* JADX WARN: Code duplicated, block: B:505:0x0834  */
    /* JADX WARN: Code duplicated, block: B:506:0x083c  */
    /* JADX WARN: Code duplicated, block: B:509:0x0844  */
    /* JADX WARN: Code duplicated, block: B:512:0x0854  */
    /* JADX WARN: Code duplicated, block: B:515:0x0886  */
    /* JADX WARN: Code duplicated, block: B:518:0x0892  */
    /* JADX WARN: Code duplicated, block: B:51:0x0115 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:521:0x08a2  */
    /* JADX WARN: Code duplicated, block: B:524:0x08ad  */
    /* JADX WARN: Code duplicated, block: B:527:0x08bb  */
    /* JADX WARN: Code duplicated, block: B:529:0x08bf  */
    /* JADX WARN: Code duplicated, block: B:52:0x0117  */
    /* JADX WARN: Code duplicated, block: B:533:0x08cf  */
    /* JADX WARN: Code duplicated, block: B:536:0x08da  */
    /* JADX WARN: Code duplicated, block: B:538:0x08e3  */
    /* JADX WARN: Code duplicated, block: B:53:0x011f  */
    /* JADX WARN: Code duplicated, block: B:541:0x08f3  */
    /* JADX WARN: Code duplicated, block: B:544:0x092f  */
    /* JADX WARN: Code duplicated, block: B:547:0x0943  */
    /* JADX WARN: Code duplicated, block: B:54:0x0122  */
    /* JADX WARN: Code duplicated, block: B:550:0x0952  */
    /* JADX WARN: Code duplicated, block: B:553:0x096d  */
    /* JADX WARN: Code duplicated, block: B:561:0x098b  */
    /* JADX WARN: Code duplicated, block: B:564:0x0999  */
    /* JADX WARN: Code duplicated, block: B:567:0x09a6  */
    /* JADX WARN: Code duplicated, block: B:570:0x09b3  */
    /* JADX WARN: Code duplicated, block: B:573:0x09c5  */
    /* JADX WARN: Code duplicated, block: B:576:0x09d2  */
    /* JADX WARN: Code duplicated, block: B:579:0x09df  */
    /* JADX WARN: Code duplicated, block: B:57:0x0136 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:582:0x09ef  */
    /* JADX WARN: Code duplicated, block: B:585:0x09fe  */
    /* JADX WARN: Code duplicated, block: B:58:0x0138  */
    /* JADX WARN: Code duplicated, block: B:59:0x013b  */
    /* JADX WARN: Code duplicated, block: B:61:0x013f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0148  */
    /* JADX WARN: Code duplicated, block: B:65:0x0150 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x0152  */
    /* JADX WARN: Code duplicated, block: B:67:0x0155  */
    /* JADX WARN: Code duplicated, block: B:70:0x015c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0163  */
    /* JADX WARN: Code duplicated, block: B:72:0x0166  */
    /* JADX WARN: Code duplicated, block: B:75:0x0170 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x0172  */
    /* JADX WARN: Code duplicated, block: B:77:0x0175  */
    /* JADX WARN: Code duplicated, block: B:79:0x0178 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x017a  */
    /* JADX WARN: Code duplicated, block: B:81:0x017d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0185  */
    /* JADX WARN: Code duplicated, block: B:85:0x018e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x0190  */
    /* JADX WARN: Code duplicated, block: B:87:0x0193  */
    /* JADX WARN: Code duplicated, block: B:90:0x019c  */
    /* JADX WARN: Code duplicated, block: B:91:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x01af  */
    /* JADX WARN: Code duplicated, block: B:97:0x01b6  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        long j3;
        long j4;
        long j5;
        in.swiggy.android.menu.header.f0 f0Var;
        in.swiggy.dls.componentkit.menuitem.z zVar;
        ObservableArrayList observableArrayList;
        in.swiggy.android.menu.header.v vVar;
        String string;
        String str;
        String str2;
        in.swiggy.android.menu.header.r rVar;
        Lazy lazy;
        String str3;
        in.swiggy.android.menu.header.t tVar;
        String str4;
        ObservableBoolean observableBoolean;
        q0 q0Var;
        o0 o0VarW3;
        ObservableField observableField;
        ObservableField observableField2;
        in.swiggy.android.menu.header.j jVar;
        String str5;
        String str6;
        boolean z2;
        int iF;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        int i2;
        in.swiggy.dls.componentkit.menuitem.z zVar2;
        String str7;
        String str8;
        TextColor textColor;
        IconColor iconColor;
        androidx.swiperefreshlayout.widget.i iVar;
        in.swiggy.android.menu.header.r rVar2;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        in.swiggy.android.menu.header.t tVar2;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        long j6;
        boolean z21;
        long j7;
        boolean z22;
        float dimension;
        long j8;
        boolean z23;
        String str9;
        boolean z24;
        long j9;
        boolean z25;
        long j10;
        boolean z26;
        boolean z27;
        long j11;
        ObservableBoolean observableBoolean2;
        boolean z28;
        ObservableField observableField3;
        boolean zIsEmpty;
        LinearLayout linearLayout;
        long j12;
        long j13;
        ObservableBoolean observableBoolean3;
        boolean z29;
        boolean z30;
        TextColor textColor2;
        IconColor iconColor2;
        TextColor textColor3;
        IconColor iconColor3;
        androidx.swiperefreshlayout.widget.i iVar2;
        long j14;
        boolean z31;
        String str10;
        boolean z32;
        in.swiggy.android.menu.header.r rVar3;
        boolean z33;
        boolean z34;
        long j15;
        boolean z35;
        ObservableBoolean observableBoolean4;
        boolean z36;
        long j16;
        ObservableBoolean observableBoolean5;
        ObservableBoolean observableBoolean6;
        ObservableField observableField4;
        boolean zIsEmpty2;
        long j17;
        ObservableBoolean observableBoolean7;
        in.swiggy.android.menu.header.v vVar2;
        long j18;
        Lazy lazy2;
        boolean z37;
        in.swiggy.dls.componentkit.menuitem.z zVar3;
        ObservableArrayList observableArrayList2;
        String str11;
        ObservableArrayList observableArrayList3;
        ObservableField observableField5;
        in.swiggy.android.menu.header.j jVar2;
        boolean z38;
        ObservableField observableField6;
        Integer num;
        ObservableBoolean observableBoolean8;
        ObservableField observableField7;
        in.swiggy.android.menu.header.j jVar3;
        ObservableField observableField8;
        ObservableBoolean observableBoolean9;
        in.swiggy.android.menu.header.j jVar4;
        in.swiggy.android.menu.header.a0 a0VarV3;
        ObservableArrayList observableArrayList4;
        ObservableArrayList observableArrayList5;
        String str12;
        ObservableField observableField9;
        String str13;
        ObservableInt observableInt;
        ObservableField observableField10;
        in.swiggy.android.menu.header.m mVarA;
        Lazy lazy3;
        in.swiggy.android.menu.header.t tVar3;
        ObservableField observableField11;
        String str14;
        long j19;
        boolean z39;
        long j20;
        String str15;
        long j21;
        long j22;
        boolean z40;
        ObservableBoolean observableBoolean10;
        in.swiggy.android.menu.header.r rVar4;
        ObservableField observableField12;
        ObservableBoolean observableBoolean11;
        boolean z41;
        ObservableField observableField13;
        String str16;
        boolean zIsEmpty3;
        ObservableBoolean observableBoolean12;
        ObservableBoolean observableBoolean13;
        ObservableBoolean observableBoolean14;
        synchronized (this) {
            j2 = this.R;
            this.R = 0L;
        }
        in.swiggy.android.menu.header.h0 h0Var = this.P;
        in.swiggy.android.menu.header.t tVar4 = this.Q;
        if ((7966735179L & j2) != 0) {
            if ((j2 & 5368713218L) != 0) {
                if (h0Var != null) {
                    observableBoolean13 = h0Var.X;
                    j3 = 5377097728L;
                    observableBoolean14 = h0Var.A0;
                    f0Var = h0Var.H2;
                } else {
                    j3 = 5377097728L;
                    observableBoolean13 = null;
                    observableBoolean14 = null;
                    f0Var = null;
                }
                R(1, observableBoolean13);
                z = true;
                R(12, observableBoolean14);
                z4 = observableBoolean13 != null ? observableBoolean13.b : false;
                boolean z42 = observableBoolean14 != null ? observableBoolean14.b : false;
                if ((j2 & 5368709128L) != 0) {
                    if (h0Var != null) {
                        observableBoolean12 = h0Var.A1;
                    } else {
                        observableBoolean12 = null;
                    }
                    j4 = 5372903425L;
                    R(3, observableBoolean12);
                    z2 = observableBoolean12 != null ? observableBoolean12.b : false;
                    if ((j2 & 5368709120L) != 0 || h0Var == null) {
                        q0Var = null;
                        vVar2 = null;
                    } else {
                        q0Var = (q0) h0Var.D2.getF87262a();
                        vVar2 = (in.swiggy.android.menu.header.v) h0Var.v2.getF87262a();
                    }
                    j18 = j2 & 5406457856L;
                    if (j18 != 0) {
                        if (h0Var != null) {
                            o0VarW3 = h0Var.W3();
                        } else {
                            o0VarW3 = null;
                        }
                        j5 = 5369757696L;
                        if (o0VarW3 != null) {
                            str16 = o0VarW3.f55962h;
                        } else {
                            str16 = null;
                        }
                        if (str16 != null) {
                            zIsEmpty3 = str16.isEmpty();
                        } else {
                            zIsEmpty3 = false;
                        }
                        z8 = !zIsEmpty3;
                        if (j18 != 0) {
                            if (zIsEmpty3) {
                                j2 |= 35184372088832L;
                            } else {
                                j2 |= 70368744177664L;
                            }
                        }
                    } else {
                        j5 = 5369757696L;
                        o0VarW3 = null;
                        z8 = false;
                    }
                    if ((j2 & 7785318656L) != 0) {
                        if (h0Var != null) {
                            lazy3 = h0Var.A2;
                        } else {
                            lazy3 = null;
                        }
                        if (lazy3 != null) {
                            tVar3 = (in.swiggy.android.menu.header.t) lazy3.getF87262a();
                        } else {
                            tVar3 = null;
                        }
                        if ((j2 & 5368709376L) != 0) {
                            if (tVar3 != null) {
                                observableField11 = tVar3.f56004k;
                            } else {
                                observableField11 = null;
                            }
                            R(8, observableField11);
                            if (observableField11 != null) {
                                str14 = (String) observableField11.e();
                            } else {
                                str14 = null;
                            }
                        } else {
                            observableField11 = null;
                            str14 = null;
                        }
                        j19 = j2 & 5368741888L;
                        if (j19 != 0) {
                            if (tVar3 != null) {
                                z39 = tVar3.o;
                            } else {
                                z39 = false;
                            }
                            if (j19 != 0) {
                                if (z39) {
                                    j2 |= 274877906944L;
                                } else {
                                    j2 |= 137438953472L;
                                }
                            }
                        } else {
                            z39 = false;
                        }
                        j20 = j2;
                        if ((j2 & 5368711168L) == 0) {
                            str15 = null;
                        } else {
                            if (tVar3 != null) {
                                observableField13 = tVar3.x;
                            } else {
                                observableField13 = null;
                            }
                            R(11, observableField13);
                            if (observableField13 != null) {
                                str15 = (String) observableField13.e();
                            } else {
                                str15 = null;
                            }
                        }
                        j21 = j20 & 7516848384L;
                        str5 = str15;
                        if (j21 != 0) {
                            if (tVar3 != null) {
                                observableBoolean11 = tVar3.v;
                            } else {
                                observableBoolean11 = null;
                            }
                            R(19, observableBoolean11);
                            if (observableBoolean11 != null) {
                                z41 = observableBoolean11.b;
                            } else {
                                z41 = false;
                            }
                            if (j21 != 0) {
                                if (z41) {
                                    j20 |= FileUtils.ONE_PB;
                                } else {
                                    j20 |= 562949953421312L;
                                }
                            }
                            long j23 = j20;
                            observableBoolean10 = observableBoolean11;
                            z40 = z41;
                            j22 = j23;
                        } else {
                            j22 = j20;
                            z40 = false;
                            observableBoolean10 = null;
                        }
                        if ((j22 & 5368709120L) != 0 || tVar3 == null) {
                            rVar4 = null;
                        } else {
                            rVar4 = tVar3.m2;
                        }
                        if ((j22 & 5637144576L) != 0) {
                            if (tVar3 != null) {
                                observableField12 = tVar3.f56003j;
                            } else {
                                observableField12 = null;
                            }
                            rVar = rVar4;
                            R(28, observableField12);
                            if (observableField12 != null) {
                                ObservableField observableField14 = observableField11;
                                str3 = (String) observableField12.e();
                                j2 = j22;
                                z9 = z40;
                                observableBoolean = observableBoolean10;
                                str4 = str14;
                                tVar = tVar3;
                                lazy2 = lazy3;
                                z37 = z39;
                                observableField = observableField14;
                            }
                        } else {
                            rVar = rVar4;
                        }
                        j2 = j22;
                        z9 = z40;
                        observableBoolean = observableBoolean10;
                        str4 = str14;
                        tVar = tVar3;
                        lazy2 = lazy3;
                        z37 = z39;
                        observableField = observableField11;
                        str3 = null;
                    } else {
                        str3 = null;
                        observableField = null;
                        lazy2 = null;
                        tVar = null;
                        str5 = null;
                        str4 = null;
                        observableBoolean = null;
                        rVar = null;
                        z37 = false;
                        z9 = false;
                    }
                    if ((j2 & 5369766464L) != 0) {
                        if (h0Var != null) {
                            a0VarV3 = h0Var.V3();
                        } else {
                            a0VarV3 = null;
                        }
                        if ((j2 & 5368709632L) != 0) {
                            if (a0VarV3 != null) {
                                mVarA = a0VarV3.a();
                            } else {
                                mVarA = null;
                            }
                            if (mVarA != null) {
                                observableArrayList4 = mVarA.f55930i;
                            } else {
                                observableArrayList4 = null;
                            }
                            T(9, observableArrayList4);
                        } else {
                            observableArrayList4 = null;
                        }
                        if ((j2 & 5368709184L) != 0) {
                            if (a0VarV3 != null) {
                                observableField10 = a0VarV3.f55831m;
                            } else {
                                observableField10 = null;
                            }
                            observableArrayList5 = observableArrayList4;
                            R(6, observableField10);
                            if (observableField10 != null) {
                                str12 = (String) observableField10.e();
                            }
                            if ((j2 & 5368717312L) != 0) {
                                if (a0VarV3 != null) {
                                    observableInt = a0VarV3.n;
                                } else {
                                    observableInt = null;
                                }
                                str6 = str12;
                                R(13, observableInt);
                                i2 = observableInt != null ? observableInt.b : 0;
                                if ((j2 & j5) != 0) {
                                    if (a0VarV3 != null) {
                                        observableField9 = a0VarV3.p;
                                    } else {
                                        observableField9 = null;
                                    }
                                    R(20, observableField9);
                                    if (observableField9 != null) {
                                        str13 = (String) observableField9.e();
                                    } else {
                                        str13 = null;
                                    }
                                    str = str13;
                                    string = this.z.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str);
                                } else {
                                    string = null;
                                    str = null;
                                }
                                if ((j2 & 5368709120L) != 0 || a0VarV3 == null) {
                                    zVar3 = null;
                                    str11 = null;
                                } else {
                                    String str17 = a0VarV3.I;
                                    zVar3 = (in.swiggy.dls.componentkit.menuitem.z) a0VarV3.Y.getF87262a();
                                    str11 = str17;
                                }
                                observableArrayList2 = observableArrayList5;
                            } else {
                                str6 = str12;
                            }
                            if ((j2 & j5) != 0) {
                                if (a0VarV3 != null) {
                                    observableField9 = a0VarV3.p;
                                } else {
                                    observableField9 = null;
                                }
                                R(20, observableField9);
                                if (observableField9 != null) {
                                    str13 = (String) observableField9.e();
                                } else {
                                    str13 = null;
                                }
                                str = str13;
                                string = this.z.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str);
                            } else {
                                string = null;
                                str = null;
                            }
                            if ((j2 & 5368709120L) != 0) {
                                zVar3 = null;
                                str11 = null;
                            } else {
                                zVar3 = null;
                                str11 = null;
                            }
                            observableArrayList2 = observableArrayList5;
                        } else {
                            observableArrayList5 = observableArrayList4;
                        }
                        str12 = null;
                        if ((j2 & 5368717312L) != 0) {
                            if (a0VarV3 != null) {
                                observableInt = a0VarV3.n;
                            } else {
                                observableInt = null;
                            }
                            str6 = str12;
                            R(13, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j2 & j5) != 0) {
                                if (a0VarV3 != null) {
                                    observableField9 = a0VarV3.p;
                                } else {
                                    observableField9 = null;
                                }
                                R(20, observableField9);
                                if (observableField9 != null) {
                                    str13 = (String) observableField9.e();
                                } else {
                                    str13 = null;
                                }
                                str = str13;
                                string = this.z.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str);
                            } else {
                                string = null;
                                str = null;
                            }
                            if ((j2 & 5368709120L) != 0) {
                                zVar3 = null;
                                str11 = null;
                            } else {
                                zVar3 = null;
                                str11 = null;
                            }
                            observableArrayList2 = observableArrayList5;
                        } else {
                            str6 = str12;
                        }
                        if ((j2 & j5) != 0) {
                            if (a0VarV3 != null) {
                                observableField9 = a0VarV3.p;
                            } else {
                                observableField9 = null;
                            }
                            R(20, observableField9);
                            if (observableField9 != null) {
                                str13 = (String) observableField9.e();
                            } else {
                                str13 = null;
                            }
                            str = str13;
                            string = this.z.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str);
                        } else {
                            string = null;
                            str = null;
                        }
                        if ((j2 & 5368709120L) != 0) {
                            zVar3 = null;
                            str11 = null;
                        } else {
                            zVar3 = null;
                            str11 = null;
                        }
                        observableArrayList2 = observableArrayList5;
                    } else {
                        j2 = j2;
                        str3 = str3;
                        observableField = observableField;
                        zVar3 = null;
                        observableArrayList2 = null;
                        string = null;
                        str11 = null;
                        str6 = null;
                        str = null;
                        i2 = 0;
                    }
                    if ((j2 & j4) != 0) {
                        zVar = zVar3;
                        if (h0Var != null) {
                            observableField7 = h0Var.a2;
                        } else {
                            observableField7 = null;
                        }
                        observableArrayList3 = observableArrayList2;
                        R(22, observableField7);
                        if (observableField7 != null) {
                            jVar3 = (in.swiggy.android.menu.header.j) observableField7.e();
                        } else {
                            jVar3 = null;
                        }
                        observableField8 = observableField7;
                        if (jVar3 != null) {
                            observableBoolean9 = jVar3.H;
                        } else {
                            observableBoolean9 = null;
                        }
                        jVar4 = jVar3;
                        R(0, observableBoolean9);
                        if (observableBoolean9 != null) {
                            boolean z43 = observableBoolean9.b;
                            observableField5 = observableField8;
                            z38 = z43;
                            jVar2 = jVar4;
                        } else {
                            observableField5 = observableField8;
                            jVar2 = jVar4;
                        }
                        if ((j2 & j3) != 0) {
                            observableField2 = observableField5;
                            if (h0Var != null) {
                                observableBoolean8 = h0Var.K;
                            } else {
                                observableBoolean8 = null;
                            }
                            jVar = jVar2;
                            R(23, observableBoolean8);
                            boolean z44 = observableBoolean8 != null ? observableBoolean8.b : false;
                            if ((j2 & 5502926848L) != 0) {
                                if (h0Var != null) {
                                    observableField6 = h0Var.J;
                                } else {
                                    observableField6 = null;
                                }
                                R(27, observableField6);
                                if (observableField6 != null) {
                                    num = (Integer) observableField6.e();
                                } else {
                                    num = null;
                                }
                                iF = androidx.databinding.z.F(num);
                            } else {
                                iF = 0;
                            }
                            z7 = z44;
                            z6 = z37;
                            lazy = lazy2;
                            vVar = vVar2;
                            str2 = str11;
                            z5 = z42;
                            observableArrayList = observableArrayList3;
                            z3 = z38;
                        } else {
                            observableField2 = observableField5;
                            jVar = jVar2;
                        }
                        if ((j2 & 5502926848L) != 0) {
                            if (h0Var != null) {
                                observableField6 = h0Var.J;
                            } else {
                                observableField6 = null;
                            }
                            R(27, observableField6);
                            if (observableField6 != null) {
                                num = (Integer) observableField6.e();
                            } else {
                                num = null;
                            }
                            iF = androidx.databinding.z.F(num);
                        } else {
                            iF = 0;
                        }
                        z7 = z44;
                        z6 = z37;
                        lazy = lazy2;
                        vVar = vVar2;
                        str2 = str11;
                        z5 = z42;
                        observableArrayList = observableArrayList3;
                        z3 = z38;
                    } else {
                        zVar = zVar3;
                        observableArrayList3 = observableArrayList2;
                        observableField5 = null;
                        jVar2 = null;
                    }
                    z38 = false;
                    if ((j2 & j3) != 0) {
                        observableField2 = observableField5;
                        if (h0Var != null) {
                            observableBoolean8 = h0Var.K;
                        } else {
                            observableBoolean8 = null;
                        }
                        jVar = jVar2;
                        R(23, observableBoolean8);
                        if (observableBoolean8 != null) {
                        }
                        if ((j2 & 5502926848L) != 0) {
                            if (h0Var != null) {
                                observableField6 = h0Var.J;
                            } else {
                                observableField6 = null;
                            }
                            R(27, observableField6);
                            if (observableField6 != null) {
                                num = (Integer) observableField6.e();
                            } else {
                                num = null;
                            }
                            iF = androidx.databinding.z.F(num);
                        } else {
                            iF = 0;
                        }
                        z7 = z44;
                        z6 = z37;
                        lazy = lazy2;
                        vVar = vVar2;
                        str2 = str11;
                        z5 = z42;
                        observableArrayList = observableArrayList3;
                        z3 = z38;
                    } else {
                        observableField2 = observableField5;
                        jVar = jVar2;
                    }
                    if ((j2 & 5502926848L) != 0) {
                        if (h0Var != null) {
                            observableField6 = h0Var.J;
                        } else {
                            observableField6 = null;
                        }
                        R(27, observableField6);
                        if (observableField6 != null) {
                            num = (Integer) observableField6.e();
                        } else {
                            num = null;
                        }
                        iF = androidx.databinding.z.F(num);
                    } else {
                        iF = 0;
                    }
                    z7 = z44;
                    z6 = z37;
                    lazy = lazy2;
                    vVar = vVar2;
                    str2 = str11;
                    z5 = z42;
                    observableArrayList = observableArrayList3;
                    z3 = z38;
                } else {
                    j4 = 5372903425L;
                }
                if ((j2 & 5368709120L) != 0) {
                    q0Var = null;
                    vVar2 = null;
                } else {
                    q0Var = null;
                    vVar2 = null;
                }
                j18 = j2 & 5406457856L;
                if (j18 != 0) {
                    if (h0Var != null) {
                        o0VarW3 = h0Var.W3();
                    } else {
                        o0VarW3 = null;
                    }
                    j5 = 5369757696L;
                    if (o0VarW3 != null) {
                        str16 = o0VarW3.f55962h;
                    } else {
                        str16 = null;
                    }
                    if (str16 != null) {
                        zIsEmpty3 = str16.isEmpty();
                    } else {
                        zIsEmpty3 = false;
                    }
                    z8 = !zIsEmpty3;
                    if (j18 != 0) {
                        if (zIsEmpty3) {
                            j2 |= 70368744177664L;
                        } else {
                            j2 |= 35184372088832L;
                        }
                    }
                } else {
                    j5 = 5369757696L;
                    o0VarW3 = null;
                    z8 = false;
                }
                if ((j2 & 7785318656L) != 0) {
                    if (h0Var != null) {
                        lazy3 = h0Var.A2;
                    } else {
                        lazy3 = null;
                    }
                    if (lazy3 != null) {
                        tVar3 = (in.swiggy.android.menu.header.t) lazy3.getF87262a();
                    } else {
                        tVar3 = null;
                    }
                    if ((j2 & 5368709376L) != 0) {
                        if (tVar3 != null) {
                            observableField11 = tVar3.f56004k;
                        } else {
                            observableField11 = null;
                        }
                        R(8, observableField11);
                        if (observableField11 != null) {
                            str14 = (String) observableField11.e();
                        } else {
                            str14 = null;
                        }
                    } else {
                        observableField11 = null;
                        str14 = null;
                    }
                    j19 = j2 & 5368741888L;
                    if (j19 != 0) {
                        if (tVar3 != null) {
                            z39 = tVar3.o;
                        } else {
                            z39 = false;
                        }
                        if (j19 != 0) {
                            if (z39) {
                                j2 |= 274877906944L;
                            } else {
                                j2 |= 137438953472L;
                            }
                        }
                    } else {
                        z39 = false;
                    }
                    j20 = j2;
                    if ((j2 & 5368711168L) == 0) {
                        str15 = null;
                    } else {
                        if (tVar3 != null) {
                            observableField13 = tVar3.x;
                        } else {
                            observableField13 = null;
                        }
                        R(11, observableField13);
                        if (observableField13 != null) {
                            str15 = (String) observableField13.e();
                        } else {
                            str15 = null;
                        }
                    }
                    j21 = j20 & 7516848384L;
                    str5 = str15;
                    if (j21 != 0) {
                        if (tVar3 != null) {
                            observableBoolean11 = tVar3.v;
                        } else {
                            observableBoolean11 = null;
                        }
                        R(19, observableBoolean11);
                        if (observableBoolean11 != null) {
                            z41 = observableBoolean11.b;
                        } else {
                            z41 = false;
                        }
                        if (j21 != 0) {
                            if (z41) {
                                j20 |= FileUtils.ONE_PB;
                            } else {
                                j20 |= 562949953421312L;
                            }
                        }
                        long j24 = j20;
                        observableBoolean10 = observableBoolean11;
                        z40 = z41;
                        j22 = j24;
                    } else {
                        j22 = j20;
                        z40 = false;
                        observableBoolean10 = null;
                    }
                    if ((j22 & 5368709120L) != 0) {
                        rVar4 = null;
                    } else {
                        rVar4 = null;
                    }
                    if ((j22 & 5637144576L) != 0) {
                        if (tVar3 != null) {
                            observableField12 = tVar3.f56003j;
                        } else {
                            observableField12 = null;
                        }
                        rVar = rVar4;
                        R(28, observableField12);
                        if (observableField12 != null) {
                            ObservableField observableField15 = observableField11;
                            str3 = (String) observableField12.e();
                            j2 = j22;
                            z9 = z40;
                            observableBoolean = observableBoolean10;
                            str4 = str14;
                            tVar = tVar3;
                            lazy2 = lazy3;
                            z37 = z39;
                            observableField = observableField15;
                        }
                    } else {
                        rVar = rVar4;
                    }
                    j2 = j22;
                    z9 = z40;
                    observableBoolean = observableBoolean10;
                    str4 = str14;
                    tVar = tVar3;
                    lazy2 = lazy3;
                    z37 = z39;
                    observableField = observableField11;
                    str3 = null;
                } else {
                    str3 = null;
                    observableField = null;
                    lazy2 = null;
                    tVar = null;
                    str5 = null;
                    str4 = null;
                    observableBoolean = null;
                    rVar = null;
                    z37 = false;
                    z9 = false;
                }
                if ((j2 & 5369766464L) != 0) {
                    if (h0Var != null) {
                        a0VarV3 = h0Var.V3();
                    } else {
                        a0VarV3 = null;
                    }
                    if ((j2 & 5368709632L) != 0) {
                        if (a0VarV3 != null) {
                            mVarA = a0VarV3.a();
                        } else {
                            mVarA = null;
                        }
                        if (mVarA != null) {
                            observableArrayList4 = mVarA.f55930i;
                        } else {
                            observableArrayList4 = null;
                        }
                        T(9, observableArrayList4);
                    } else {
                        observableArrayList4 = null;
                    }
                    if ((j2 & 5368709184L) != 0) {
                        if (a0VarV3 != null) {
                            observableField10 = a0VarV3.f55831m;
                        } else {
                            observableField10 = null;
                        }
                        observableArrayList5 = observableArrayList4;
                        R(6, observableField10);
                        if (observableField10 != null) {
                            str12 = (String) observableField10.e();
                        }
                        if ((j2 & 5368717312L) != 0) {
                            if (a0VarV3 != null) {
                                observableInt = a0VarV3.n;
                            } else {
                                observableInt = null;
                            }
                            str6 = str12;
                            R(13, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j2 & j5) != 0) {
                                if (a0VarV3 != null) {
                                    observableField9 = a0VarV3.p;
                                } else {
                                    observableField9 = null;
                                }
                                R(20, observableField9);
                                if (observableField9 != null) {
                                    str13 = (String) observableField9.e();
                                } else {
                                    str13 = null;
                                }
                                str = str13;
                                string = this.z.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str);
                            } else {
                                string = null;
                                str = null;
                            }
                            if ((j2 & 5368709120L) != 0) {
                                zVar3 = null;
                                str11 = null;
                            } else {
                                zVar3 = null;
                                str11 = null;
                            }
                            observableArrayList2 = observableArrayList5;
                        } else {
                            str6 = str12;
                        }
                        if ((j2 & j5) != 0) {
                            if (a0VarV3 != null) {
                                observableField9 = a0VarV3.p;
                            } else {
                                observableField9 = null;
                            }
                            R(20, observableField9);
                            if (observableField9 != null) {
                                str13 = (String) observableField9.e();
                            } else {
                                str13 = null;
                            }
                            str = str13;
                            string = this.z.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str);
                        } else {
                            string = null;
                            str = null;
                        }
                        if ((j2 & 5368709120L) != 0) {
                            zVar3 = null;
                            str11 = null;
                        } else {
                            zVar3 = null;
                            str11 = null;
                        }
                        observableArrayList2 = observableArrayList5;
                    } else {
                        observableArrayList5 = observableArrayList4;
                    }
                    str12 = null;
                    if ((j2 & 5368717312L) != 0) {
                        if (a0VarV3 != null) {
                            observableInt = a0VarV3.n;
                        } else {
                            observableInt = null;
                        }
                        str6 = str12;
                        R(13, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (a0VarV3 != null) {
                                observableField9 = a0VarV3.p;
                            } else {
                                observableField9 = null;
                            }
                            R(20, observableField9);
                            if (observableField9 != null) {
                                str13 = (String) observableField9.e();
                            } else {
                                str13 = null;
                            }
                            str = str13;
                            string = this.z.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str);
                        } else {
                            string = null;
                            str = null;
                        }
                        if ((j2 & 5368709120L) != 0) {
                            zVar3 = null;
                            str11 = null;
                        } else {
                            zVar3 = null;
                            str11 = null;
                        }
                        observableArrayList2 = observableArrayList5;
                    } else {
                        str6 = str12;
                    }
                    if ((j2 & j5) != 0) {
                        if (a0VarV3 != null) {
                            observableField9 = a0VarV3.p;
                        } else {
                            observableField9 = null;
                        }
                        R(20, observableField9);
                        if (observableField9 != null) {
                            str13 = (String) observableField9.e();
                        } else {
                            str13 = null;
                        }
                        str = str13;
                        string = this.z.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str);
                    } else {
                        string = null;
                        str = null;
                    }
                    if ((j2 & 5368709120L) != 0) {
                        zVar3 = null;
                        str11 = null;
                    } else {
                        zVar3 = null;
                        str11 = null;
                    }
                    observableArrayList2 = observableArrayList5;
                } else {
                    j2 = j2;
                    str3 = str3;
                    observableField = observableField;
                    zVar3 = null;
                    observableArrayList2 = null;
                    string = null;
                    str11 = null;
                    str6 = null;
                    str = null;
                    i2 = 0;
                }
                if ((j2 & j4) != 0) {
                    zVar = zVar3;
                    if (h0Var != null) {
                        observableField7 = h0Var.a2;
                    } else {
                        observableField7 = null;
                    }
                    observableArrayList3 = observableArrayList2;
                    R(22, observableField7);
                    if (observableField7 != null) {
                        jVar3 = (in.swiggy.android.menu.header.j) observableField7.e();
                    } else {
                        jVar3 = null;
                    }
                    observableField8 = observableField7;
                    if (jVar3 != null) {
                        observableBoolean9 = jVar3.H;
                    } else {
                        observableBoolean9 = null;
                    }
                    jVar4 = jVar3;
                    R(0, observableBoolean9);
                    if (observableBoolean9 != null) {
                        boolean z45 = observableBoolean9.b;
                        observableField5 = observableField8;
                        z38 = z45;
                        jVar2 = jVar4;
                    } else {
                        observableField5 = observableField8;
                        jVar2 = jVar4;
                    }
                    if ((j2 & j3) != 0) {
                        observableField2 = observableField5;
                        if (h0Var != null) {
                            observableBoolean8 = h0Var.K;
                        } else {
                            observableBoolean8 = null;
                        }
                        jVar = jVar2;
                        R(23, observableBoolean8);
                        if (observableBoolean8 != null) {
                        }
                        if ((j2 & 5502926848L) != 0) {
                            if (h0Var != null) {
                                observableField6 = h0Var.J;
                            } else {
                                observableField6 = null;
                            }
                            R(27, observableField6);
                            if (observableField6 != null) {
                                num = (Integer) observableField6.e();
                            } else {
                                num = null;
                            }
                            iF = androidx.databinding.z.F(num);
                        } else {
                            iF = 0;
                        }
                        z7 = z44;
                        z6 = z37;
                        lazy = lazy2;
                        vVar = vVar2;
                        str2 = str11;
                        z5 = z42;
                        observableArrayList = observableArrayList3;
                        z3 = z38;
                    } else {
                        observableField2 = observableField5;
                        jVar = jVar2;
                    }
                    if ((j2 & 5502926848L) != 0) {
                        if (h0Var != null) {
                            observableField6 = h0Var.J;
                        } else {
                            observableField6 = null;
                        }
                        R(27, observableField6);
                        if (observableField6 != null) {
                            num = (Integer) observableField6.e();
                        } else {
                            num = null;
                        }
                        iF = androidx.databinding.z.F(num);
                    } else {
                        iF = 0;
                    }
                    z7 = z44;
                    z6 = z37;
                    lazy = lazy2;
                    vVar = vVar2;
                    str2 = str11;
                    z5 = z42;
                    observableArrayList = observableArrayList3;
                    z3 = z38;
                } else {
                    zVar = zVar3;
                    observableArrayList3 = observableArrayList2;
                    observableField5 = null;
                    jVar2 = null;
                }
                z38 = false;
                if ((j2 & j3) != 0) {
                    observableField2 = observableField5;
                    if (h0Var != null) {
                        observableBoolean8 = h0Var.K;
                    } else {
                        observableBoolean8 = null;
                    }
                    jVar = jVar2;
                    R(23, observableBoolean8);
                    if (observableBoolean8 != null) {
                    }
                    if ((j2 & 5502926848L) != 0) {
                        if (h0Var != null) {
                            observableField6 = h0Var.J;
                        } else {
                            observableField6 = null;
                        }
                        R(27, observableField6);
                        if (observableField6 != null) {
                            num = (Integer) observableField6.e();
                        } else {
                            num = null;
                        }
                        iF = androidx.databinding.z.F(num);
                    } else {
                        iF = 0;
                    }
                    z7 = z44;
                    z6 = z37;
                    lazy = lazy2;
                    vVar = vVar2;
                    str2 = str11;
                    z5 = z42;
                    observableArrayList = observableArrayList3;
                    z3 = z38;
                } else {
                    observableField2 = observableField5;
                    jVar = jVar2;
                }
                if ((j2 & 5502926848L) != 0) {
                    if (h0Var != null) {
                        observableField6 = h0Var.J;
                    } else {
                        observableField6 = null;
                    }
                    R(27, observableField6);
                    if (observableField6 != null) {
                        num = (Integer) observableField6.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                } else {
                    iF = 0;
                }
                z7 = z44;
                z6 = z37;
                lazy = lazy2;
                vVar = vVar2;
                str2 = str11;
                z5 = z42;
                observableArrayList = observableArrayList3;
                z3 = z38;
            } else {
                z = true;
                j3 = 5377097728L;
                f0Var = null;
                z4 = false;
            }
            if ((j2 & 5368709128L) != 0) {
                if (h0Var != null) {
                    observableBoolean12 = h0Var.A1;
                } else {
                    observableBoolean12 = null;
                }
                j4 = 5372903425L;
                R(3, observableBoolean12);
                if (observableBoolean12 != null) {
                }
                if ((j2 & 5368709120L) != 0) {
                    q0Var = null;
                    vVar2 = null;
                } else {
                    q0Var = null;
                    vVar2 = null;
                }
                j18 = j2 & 5406457856L;
                if (j18 != 0) {
                    if (h0Var != null) {
                        o0VarW3 = h0Var.W3();
                    } else {
                        o0VarW3 = null;
                    }
                    j5 = 5369757696L;
                    if (o0VarW3 != null) {
                        str16 = o0VarW3.f55962h;
                    } else {
                        str16 = null;
                    }
                    if (str16 != null) {
                        zIsEmpty3 = str16.isEmpty();
                    } else {
                        zIsEmpty3 = false;
                    }
                    z8 = !zIsEmpty3;
                    if (j18 != 0) {
                        if (zIsEmpty3) {
                            j2 |= 70368744177664L;
                        } else {
                            j2 |= 35184372088832L;
                        }
                    }
                } else {
                    j5 = 5369757696L;
                    o0VarW3 = null;
                    z8 = false;
                }
                if ((j2 & 7785318656L) != 0) {
                    if (h0Var != null) {
                        lazy3 = h0Var.A2;
                    } else {
                        lazy3 = null;
                    }
                    if (lazy3 != null) {
                        tVar3 = (in.swiggy.android.menu.header.t) lazy3.getF87262a();
                    } else {
                        tVar3 = null;
                    }
                    if ((j2 & 5368709376L) != 0) {
                        if (tVar3 != null) {
                            observableField11 = tVar3.f56004k;
                        } else {
                            observableField11 = null;
                        }
                        R(8, observableField11);
                        if (observableField11 != null) {
                            str14 = (String) observableField11.e();
                        } else {
                            str14 = null;
                        }
                    } else {
                        observableField11 = null;
                        str14 = null;
                    }
                    j19 = j2 & 5368741888L;
                    if (j19 != 0) {
                        if (tVar3 != null) {
                            z39 = tVar3.o;
                        } else {
                            z39 = false;
                        }
                        if (j19 != 0) {
                            if (z39) {
                                j2 |= 274877906944L;
                            } else {
                                j2 |= 137438953472L;
                            }
                        }
                    } else {
                        z39 = false;
                    }
                    j20 = j2;
                    if ((j2 & 5368711168L) == 0) {
                        str15 = null;
                    } else {
                        if (tVar3 != null) {
                            observableField13 = tVar3.x;
                        } else {
                            observableField13 = null;
                        }
                        R(11, observableField13);
                        if (observableField13 != null) {
                            str15 = (String) observableField13.e();
                        } else {
                            str15 = null;
                        }
                    }
                    j21 = j20 & 7516848384L;
                    str5 = str15;
                    if (j21 != 0) {
                        if (tVar3 != null) {
                            observableBoolean11 = tVar3.v;
                        } else {
                            observableBoolean11 = null;
                        }
                        R(19, observableBoolean11);
                        if (observableBoolean11 != null) {
                            z41 = observableBoolean11.b;
                        } else {
                            z41 = false;
                        }
                        if (j21 != 0) {
                            if (z41) {
                                j20 |= FileUtils.ONE_PB;
                            } else {
                                j20 |= 562949953421312L;
                            }
                        }
                        long j25 = j20;
                        observableBoolean10 = observableBoolean11;
                        z40 = z41;
                        j22 = j25;
                    } else {
                        j22 = j20;
                        z40 = false;
                        observableBoolean10 = null;
                    }
                    if ((j22 & 5368709120L) != 0) {
                        rVar4 = null;
                    } else {
                        rVar4 = null;
                    }
                    if ((j22 & 5637144576L) != 0) {
                        if (tVar3 != null) {
                            observableField12 = tVar3.f56003j;
                        } else {
                            observableField12 = null;
                        }
                        rVar = rVar4;
                        R(28, observableField12);
                        if (observableField12 != null) {
                            ObservableField observableField16 = observableField11;
                            str3 = (String) observableField12.e();
                            j2 = j22;
                            z9 = z40;
                            observableBoolean = observableBoolean10;
                            str4 = str14;
                            tVar = tVar3;
                            lazy2 = lazy3;
                            z37 = z39;
                            observableField = observableField16;
                        }
                    } else {
                        rVar = rVar4;
                    }
                    j2 = j22;
                    z9 = z40;
                    observableBoolean = observableBoolean10;
                    str4 = str14;
                    tVar = tVar3;
                    lazy2 = lazy3;
                    z37 = z39;
                    observableField = observableField11;
                    str3 = null;
                } else {
                    str3 = null;
                    observableField = null;
                    lazy2 = null;
                    tVar = null;
                    str5 = null;
                    str4 = null;
                    observableBoolean = null;
                    rVar = null;
                    z37 = false;
                    z9 = false;
                }
                if ((j2 & 5369766464L) != 0) {
                    if (h0Var != null) {
                        a0VarV3 = h0Var.V3();
                    } else {
                        a0VarV3 = null;
                    }
                    if ((j2 & 5368709632L) != 0) {
                        if (a0VarV3 != null) {
                            mVarA = a0VarV3.a();
                        } else {
                            mVarA = null;
                        }
                        if (mVarA != null) {
                            observableArrayList4 = mVarA.f55930i;
                        } else {
                            observableArrayList4 = null;
                        }
                        T(9, observableArrayList4);
                    } else {
                        observableArrayList4 = null;
                    }
                    if ((j2 & 5368709184L) != 0) {
                        if (a0VarV3 != null) {
                            observableField10 = a0VarV3.f55831m;
                        } else {
                            observableField10 = null;
                        }
                        observableArrayList5 = observableArrayList4;
                        R(6, observableField10);
                        if (observableField10 != null) {
                            str12 = (String) observableField10.e();
                        }
                        if ((j2 & 5368717312L) != 0) {
                            if (a0VarV3 != null) {
                                observableInt = a0VarV3.n;
                            } else {
                                observableInt = null;
                            }
                            str6 = str12;
                            R(13, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j2 & j5) != 0) {
                                if (a0VarV3 != null) {
                                    observableField9 = a0VarV3.p;
                                } else {
                                    observableField9 = null;
                                }
                                R(20, observableField9);
                                if (observableField9 != null) {
                                    str13 = (String) observableField9.e();
                                } else {
                                    str13 = null;
                                }
                                str = str13;
                                string = this.z.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str);
                            } else {
                                string = null;
                                str = null;
                            }
                            if ((j2 & 5368709120L) != 0) {
                                zVar3 = null;
                                str11 = null;
                            } else {
                                zVar3 = null;
                                str11 = null;
                            }
                            observableArrayList2 = observableArrayList5;
                        } else {
                            str6 = str12;
                        }
                        if ((j2 & j5) != 0) {
                            if (a0VarV3 != null) {
                                observableField9 = a0VarV3.p;
                            } else {
                                observableField9 = null;
                            }
                            R(20, observableField9);
                            if (observableField9 != null) {
                                str13 = (String) observableField9.e();
                            } else {
                                str13 = null;
                            }
                            str = str13;
                            string = this.z.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str);
                        } else {
                            string = null;
                            str = null;
                        }
                        if ((j2 & 5368709120L) != 0) {
                            zVar3 = null;
                            str11 = null;
                        } else {
                            zVar3 = null;
                            str11 = null;
                        }
                        observableArrayList2 = observableArrayList5;
                    } else {
                        observableArrayList5 = observableArrayList4;
                    }
                    str12 = null;
                    if ((j2 & 5368717312L) != 0) {
                        if (a0VarV3 != null) {
                            observableInt = a0VarV3.n;
                        } else {
                            observableInt = null;
                        }
                        str6 = str12;
                        R(13, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (a0VarV3 != null) {
                                observableField9 = a0VarV3.p;
                            } else {
                                observableField9 = null;
                            }
                            R(20, observableField9);
                            if (observableField9 != null) {
                                str13 = (String) observableField9.e();
                            } else {
                                str13 = null;
                            }
                            str = str13;
                            string = this.z.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str);
                        } else {
                            string = null;
                            str = null;
                        }
                        if ((j2 & 5368709120L) != 0) {
                            zVar3 = null;
                            str11 = null;
                        } else {
                            zVar3 = null;
                            str11 = null;
                        }
                        observableArrayList2 = observableArrayList5;
                    } else {
                        str6 = str12;
                    }
                    if ((j2 & j5) != 0) {
                        if (a0VarV3 != null) {
                            observableField9 = a0VarV3.p;
                        } else {
                            observableField9 = null;
                        }
                        R(20, observableField9);
                        if (observableField9 != null) {
                            str13 = (String) observableField9.e();
                        } else {
                            str13 = null;
                        }
                        str = str13;
                        string = this.z.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str);
                    } else {
                        string = null;
                        str = null;
                    }
                    if ((j2 & 5368709120L) != 0) {
                        zVar3 = null;
                        str11 = null;
                    } else {
                        zVar3 = null;
                        str11 = null;
                    }
                    observableArrayList2 = observableArrayList5;
                } else {
                    j2 = j2;
                    str3 = str3;
                    observableField = observableField;
                    zVar3 = null;
                    observableArrayList2 = null;
                    string = null;
                    str11 = null;
                    str6 = null;
                    str = null;
                    i2 = 0;
                }
                if ((j2 & j4) != 0) {
                    zVar = zVar3;
                    if (h0Var != null) {
                        observableField7 = h0Var.a2;
                    } else {
                        observableField7 = null;
                    }
                    observableArrayList3 = observableArrayList2;
                    R(22, observableField7);
                    if (observableField7 != null) {
                        jVar3 = (in.swiggy.android.menu.header.j) observableField7.e();
                    } else {
                        jVar3 = null;
                    }
                    observableField8 = observableField7;
                    if (jVar3 != null) {
                        observableBoolean9 = jVar3.H;
                    } else {
                        observableBoolean9 = null;
                    }
                    jVar4 = jVar3;
                    R(0, observableBoolean9);
                    if (observableBoolean9 != null) {
                        boolean z46 = observableBoolean9.b;
                        observableField5 = observableField8;
                        z38 = z46;
                        jVar2 = jVar4;
                    } else {
                        observableField5 = observableField8;
                        jVar2 = jVar4;
                    }
                    if ((j2 & j3) != 0) {
                        observableField2 = observableField5;
                        if (h0Var != null) {
                            observableBoolean8 = h0Var.K;
                        } else {
                            observableBoolean8 = null;
                        }
                        jVar = jVar2;
                        R(23, observableBoolean8);
                        if (observableBoolean8 != null) {
                        }
                        if ((j2 & 5502926848L) != 0) {
                            if (h0Var != null) {
                                observableField6 = h0Var.J;
                            } else {
                                observableField6 = null;
                            }
                            R(27, observableField6);
                            if (observableField6 != null) {
                                num = (Integer) observableField6.e();
                            } else {
                                num = null;
                            }
                            iF = androidx.databinding.z.F(num);
                        } else {
                            iF = 0;
                        }
                        z7 = z44;
                        z6 = z37;
                        lazy = lazy2;
                        vVar = vVar2;
                        str2 = str11;
                        z5 = z42;
                        observableArrayList = observableArrayList3;
                        z3 = z38;
                    } else {
                        observableField2 = observableField5;
                        jVar = jVar2;
                    }
                    if ((j2 & 5502926848L) != 0) {
                        if (h0Var != null) {
                            observableField6 = h0Var.J;
                        } else {
                            observableField6 = null;
                        }
                        R(27, observableField6);
                        if (observableField6 != null) {
                            num = (Integer) observableField6.e();
                        } else {
                            num = null;
                        }
                        iF = androidx.databinding.z.F(num);
                    } else {
                        iF = 0;
                    }
                    z7 = z44;
                    z6 = z37;
                    lazy = lazy2;
                    vVar = vVar2;
                    str2 = str11;
                    z5 = z42;
                    observableArrayList = observableArrayList3;
                    z3 = z38;
                } else {
                    zVar = zVar3;
                    observableArrayList3 = observableArrayList2;
                    observableField5 = null;
                    jVar2 = null;
                }
                z38 = false;
                if ((j2 & j3) != 0) {
                    observableField2 = observableField5;
                    if (h0Var != null) {
                        observableBoolean8 = h0Var.K;
                    } else {
                        observableBoolean8 = null;
                    }
                    jVar = jVar2;
                    R(23, observableBoolean8);
                    if (observableBoolean8 != null) {
                    }
                    if ((j2 & 5502926848L) != 0) {
                        if (h0Var != null) {
                            observableField6 = h0Var.J;
                        } else {
                            observableField6 = null;
                        }
                        R(27, observableField6);
                        if (observableField6 != null) {
                            num = (Integer) observableField6.e();
                        } else {
                            num = null;
                        }
                        iF = androidx.databinding.z.F(num);
                    } else {
                        iF = 0;
                    }
                    z7 = z44;
                    z6 = z37;
                    lazy = lazy2;
                    vVar = vVar2;
                    str2 = str11;
                    z5 = z42;
                    observableArrayList = observableArrayList3;
                    z3 = z38;
                } else {
                    observableField2 = observableField5;
                    jVar = jVar2;
                }
                if ((j2 & 5502926848L) != 0) {
                    if (h0Var != null) {
                        observableField6 = h0Var.J;
                    } else {
                        observableField6 = null;
                    }
                    R(27, observableField6);
                    if (observableField6 != null) {
                        num = (Integer) observableField6.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                } else {
                    iF = 0;
                }
                z7 = z44;
                z6 = z37;
                lazy = lazy2;
                vVar = vVar2;
                str2 = str11;
                z5 = z42;
                observableArrayList = observableArrayList3;
                z3 = z38;
            } else {
                j4 = 5372903425L;
            }
            if ((j2 & 5368709120L) != 0) {
                q0Var = null;
                vVar2 = null;
            } else {
                q0Var = null;
                vVar2 = null;
            }
            j18 = j2 & 5406457856L;
            if (j18 != 0) {
                if (h0Var != null) {
                    o0VarW3 = h0Var.W3();
                } else {
                    o0VarW3 = null;
                }
                j5 = 5369757696L;
                if (o0VarW3 != null) {
                    str16 = o0VarW3.f55962h;
                } else {
                    str16 = null;
                }
                if (str16 != null) {
                    zIsEmpty3 = str16.isEmpty();
                } else {
                    zIsEmpty3 = false;
                }
                z8 = !zIsEmpty3;
                if (j18 != 0) {
                    if (zIsEmpty3) {
                        j2 |= 70368744177664L;
                    } else {
                        j2 |= 35184372088832L;
                    }
                }
            } else {
                j5 = 5369757696L;
                o0VarW3 = null;
                z8 = false;
            }
            if ((j2 & 7785318656L) != 0) {
                if (h0Var != null) {
                    lazy3 = h0Var.A2;
                } else {
                    lazy3 = null;
                }
                if (lazy3 != null) {
                    tVar3 = (in.swiggy.android.menu.header.t) lazy3.getF87262a();
                } else {
                    tVar3 = null;
                }
                if ((j2 & 5368709376L) != 0) {
                    if (tVar3 != null) {
                        observableField11 = tVar3.f56004k;
                    } else {
                        observableField11 = null;
                    }
                    R(8, observableField11);
                    if (observableField11 != null) {
                        str14 = (String) observableField11.e();
                    } else {
                        str14 = null;
                    }
                } else {
                    observableField11 = null;
                    str14 = null;
                }
                j19 = j2 & 5368741888L;
                if (j19 != 0) {
                    if (tVar3 != null) {
                        z39 = tVar3.o;
                    } else {
                        z39 = false;
                    }
                    if (j19 != 0) {
                        if (z39) {
                            j2 |= 274877906944L;
                        } else {
                            j2 |= 137438953472L;
                        }
                    }
                } else {
                    z39 = false;
                }
                j20 = j2;
                if ((j2 & 5368711168L) == 0) {
                    str15 = null;
                } else {
                    if (tVar3 != null) {
                        observableField13 = tVar3.x;
                    } else {
                        observableField13 = null;
                    }
                    R(11, observableField13);
                    if (observableField13 != null) {
                        str15 = (String) observableField13.e();
                    } else {
                        str15 = null;
                    }
                }
                j21 = j20 & 7516848384L;
                str5 = str15;
                if (j21 != 0) {
                    if (tVar3 != null) {
                        observableBoolean11 = tVar3.v;
                    } else {
                        observableBoolean11 = null;
                    }
                    R(19, observableBoolean11);
                    if (observableBoolean11 != null) {
                        z41 = observableBoolean11.b;
                    } else {
                        z41 = false;
                    }
                    if (j21 != 0) {
                        if (z41) {
                            j20 |= FileUtils.ONE_PB;
                        } else {
                            j20 |= 562949953421312L;
                        }
                    }
                    long j26 = j20;
                    observableBoolean10 = observableBoolean11;
                    z40 = z41;
                    j22 = j26;
                } else {
                    j22 = j20;
                    z40 = false;
                    observableBoolean10 = null;
                }
                if ((j22 & 5368709120L) != 0) {
                    rVar4 = null;
                } else {
                    rVar4 = null;
                }
                if ((j22 & 5637144576L) != 0) {
                    if (tVar3 != null) {
                        observableField12 = tVar3.f56003j;
                    } else {
                        observableField12 = null;
                    }
                    rVar = rVar4;
                    R(28, observableField12);
                    if (observableField12 != null) {
                        ObservableField observableField17 = observableField11;
                        str3 = (String) observableField12.e();
                        j2 = j22;
                        z9 = z40;
                        observableBoolean = observableBoolean10;
                        str4 = str14;
                        tVar = tVar3;
                        lazy2 = lazy3;
                        z37 = z39;
                        observableField = observableField17;
                    }
                } else {
                    rVar = rVar4;
                }
                j2 = j22;
                z9 = z40;
                observableBoolean = observableBoolean10;
                str4 = str14;
                tVar = tVar3;
                lazy2 = lazy3;
                z37 = z39;
                observableField = observableField11;
                str3 = null;
            } else {
                str3 = null;
                observableField = null;
                lazy2 = null;
                tVar = null;
                str5 = null;
                str4 = null;
                observableBoolean = null;
                rVar = null;
                z37 = false;
                z9 = false;
            }
            if ((j2 & 5369766464L) != 0) {
                if (h0Var != null) {
                    a0VarV3 = h0Var.V3();
                } else {
                    a0VarV3 = null;
                }
                if ((j2 & 5368709632L) != 0) {
                    if (a0VarV3 != null) {
                        mVarA = a0VarV3.a();
                    } else {
                        mVarA = null;
                    }
                    if (mVarA != null) {
                        observableArrayList4 = mVarA.f55930i;
                    } else {
                        observableArrayList4 = null;
                    }
                    T(9, observableArrayList4);
                } else {
                    observableArrayList4 = null;
                }
                if ((j2 & 5368709184L) != 0) {
                    if (a0VarV3 != null) {
                        observableField10 = a0VarV3.f55831m;
                    } else {
                        observableField10 = null;
                    }
                    observableArrayList5 = observableArrayList4;
                    R(6, observableField10);
                    if (observableField10 != null) {
                        str12 = (String) observableField10.e();
                    }
                    if ((j2 & 5368717312L) != 0) {
                        if (a0VarV3 != null) {
                            observableInt = a0VarV3.n;
                        } else {
                            observableInt = null;
                        }
                        str6 = str12;
                        R(13, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (a0VarV3 != null) {
                                observableField9 = a0VarV3.p;
                            } else {
                                observableField9 = null;
                            }
                            R(20, observableField9);
                            if (observableField9 != null) {
                                str13 = (String) observableField9.e();
                            } else {
                                str13 = null;
                            }
                            str = str13;
                            string = this.z.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str);
                        } else {
                            string = null;
                            str = null;
                        }
                        if ((j2 & 5368709120L) != 0) {
                            zVar3 = null;
                            str11 = null;
                        } else {
                            zVar3 = null;
                            str11 = null;
                        }
                        observableArrayList2 = observableArrayList5;
                    } else {
                        str6 = str12;
                    }
                    if ((j2 & j5) != 0) {
                        if (a0VarV3 != null) {
                            observableField9 = a0VarV3.p;
                        } else {
                            observableField9 = null;
                        }
                        R(20, observableField9);
                        if (observableField9 != null) {
                            str13 = (String) observableField9.e();
                        } else {
                            str13 = null;
                        }
                        str = str13;
                        string = this.z.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str);
                    } else {
                        string = null;
                        str = null;
                    }
                    if ((j2 & 5368709120L) != 0) {
                        zVar3 = null;
                        str11 = null;
                    } else {
                        zVar3 = null;
                        str11 = null;
                    }
                    observableArrayList2 = observableArrayList5;
                } else {
                    observableArrayList5 = observableArrayList4;
                }
                str12 = null;
                if ((j2 & 5368717312L) != 0) {
                    if (a0VarV3 != null) {
                        observableInt = a0VarV3.n;
                    } else {
                        observableInt = null;
                    }
                    str6 = str12;
                    R(13, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j2 & j5) != 0) {
                        if (a0VarV3 != null) {
                            observableField9 = a0VarV3.p;
                        } else {
                            observableField9 = null;
                        }
                        R(20, observableField9);
                        if (observableField9 != null) {
                            str13 = (String) observableField9.e();
                        } else {
                            str13 = null;
                        }
                        str = str13;
                        string = this.z.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str);
                    } else {
                        string = null;
                        str = null;
                    }
                    if ((j2 & 5368709120L) != 0) {
                        zVar3 = null;
                        str11 = null;
                    } else {
                        zVar3 = null;
                        str11 = null;
                    }
                    observableArrayList2 = observableArrayList5;
                } else {
                    str6 = str12;
                }
                if ((j2 & j5) != 0) {
                    if (a0VarV3 != null) {
                        observableField9 = a0VarV3.p;
                    } else {
                        observableField9 = null;
                    }
                    R(20, observableField9);
                    if (observableField9 != null) {
                        str13 = (String) observableField9.e();
                    } else {
                        str13 = null;
                    }
                    str = str13;
                    string = this.z.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str);
                } else {
                    string = null;
                    str = null;
                }
                if ((j2 & 5368709120L) != 0) {
                    zVar3 = null;
                    str11 = null;
                } else {
                    zVar3 = null;
                    str11 = null;
                }
                observableArrayList2 = observableArrayList5;
            } else {
                j2 = j2;
                str3 = str3;
                observableField = observableField;
                zVar3 = null;
                observableArrayList2 = null;
                string = null;
                str11 = null;
                str6 = null;
                str = null;
                i2 = 0;
            }
            if ((j2 & j4) != 0) {
                zVar = zVar3;
                if (h0Var != null) {
                    observableField7 = h0Var.a2;
                } else {
                    observableField7 = null;
                }
                observableArrayList3 = observableArrayList2;
                R(22, observableField7);
                if (observableField7 != null) {
                    jVar3 = (in.swiggy.android.menu.header.j) observableField7.e();
                } else {
                    jVar3 = null;
                }
                observableField8 = observableField7;
                if (jVar3 != null) {
                    observableBoolean9 = jVar3.H;
                } else {
                    observableBoolean9 = null;
                }
                jVar4 = jVar3;
                R(0, observableBoolean9);
                if (observableBoolean9 != null) {
                    boolean z47 = observableBoolean9.b;
                    observableField5 = observableField8;
                    z38 = z47;
                    jVar2 = jVar4;
                } else {
                    observableField5 = observableField8;
                    jVar2 = jVar4;
                }
                if ((j2 & j3) != 0) {
                    observableField2 = observableField5;
                    if (h0Var != null) {
                        observableBoolean8 = h0Var.K;
                    } else {
                        observableBoolean8 = null;
                    }
                    jVar = jVar2;
                    R(23, observableBoolean8);
                    if (observableBoolean8 != null) {
                    }
                    if ((j2 & 5502926848L) != 0) {
                        if (h0Var != null) {
                            observableField6 = h0Var.J;
                        } else {
                            observableField6 = null;
                        }
                        R(27, observableField6);
                        if (observableField6 != null) {
                            num = (Integer) observableField6.e();
                        } else {
                            num = null;
                        }
                        iF = androidx.databinding.z.F(num);
                    } else {
                        iF = 0;
                    }
                    z7 = z44;
                    z6 = z37;
                    lazy = lazy2;
                    vVar = vVar2;
                    str2 = str11;
                    z5 = z42;
                    observableArrayList = observableArrayList3;
                    z3 = z38;
                } else {
                    observableField2 = observableField5;
                    jVar = jVar2;
                }
                if ((j2 & 5502926848L) != 0) {
                    if (h0Var != null) {
                        observableField6 = h0Var.J;
                    } else {
                        observableField6 = null;
                    }
                    R(27, observableField6);
                    if (observableField6 != null) {
                        num = (Integer) observableField6.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                } else {
                    iF = 0;
                }
                z7 = z44;
                z6 = z37;
                lazy = lazy2;
                vVar = vVar2;
                str2 = str11;
                z5 = z42;
                observableArrayList = observableArrayList3;
                z3 = z38;
            } else {
                zVar = zVar3;
                observableArrayList3 = observableArrayList2;
                observableField5 = null;
                jVar2 = null;
            }
            z38 = false;
            if ((j2 & j3) != 0) {
                observableField2 = observableField5;
                if (h0Var != null) {
                    observableBoolean8 = h0Var.K;
                } else {
                    observableBoolean8 = null;
                }
                jVar = jVar2;
                R(23, observableBoolean8);
                if (observableBoolean8 != null) {
                }
                if ((j2 & 5502926848L) != 0) {
                    if (h0Var != null) {
                        observableField6 = h0Var.J;
                    } else {
                        observableField6 = null;
                    }
                    R(27, observableField6);
                    if (observableField6 != null) {
                        num = (Integer) observableField6.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                } else {
                    iF = 0;
                }
                z7 = z44;
                z6 = z37;
                lazy = lazy2;
                vVar = vVar2;
                str2 = str11;
                z5 = z42;
                observableArrayList = observableArrayList3;
                z3 = z38;
            } else {
                observableField2 = observableField5;
                jVar = jVar2;
            }
            if ((j2 & 5502926848L) != 0) {
                if (h0Var != null) {
                    observableField6 = h0Var.J;
                } else {
                    observableField6 = null;
                }
                R(27, observableField6);
                if (observableField6 != null) {
                    num = (Integer) observableField6.e();
                } else {
                    num = null;
                }
                iF = androidx.databinding.z.F(num);
            } else {
                iF = 0;
            }
            z7 = z44;
            z6 = z37;
            lazy = lazy2;
            vVar = vVar2;
            str2 = str11;
            z5 = z42;
            observableArrayList = observableArrayList3;
            z3 = z38;
        } else {
            z = true;
            j3 = 5377097728L;
            j4 = 5372903425L;
            j5 = 5369757696L;
            j2 = j2;
            f0Var = null;
            zVar = null;
            observableArrayList = null;
            vVar = null;
            string = null;
            str = null;
            str2 = null;
            rVar = null;
            lazy = null;
            str3 = null;
            tVar = null;
            str4 = null;
            observableBoolean = null;
            q0Var = null;
            o0VarW3 = null;
            observableField = null;
            observableField2 = null;
            jVar = null;
            str5 = null;
            str6 = null;
            z2 = false;
            iF = 0;
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
            z7 = false;
            z8 = false;
            z9 = false;
            i2 = 0;
        }
        if ((j2 & 8139965700L) != 0) {
            long j27 = j2 & 6459490308L;
            zVar2 = zVar;
            if (j27 != 0) {
                ObservableBoolean observableBoolean15 = tVar4 != null ? tVar4.I : null;
                str7 = str2;
                R(2, observableBoolean15);
                z11 = observableBoolean15 != null ? observableBoolean15.b : false;
                if (j27 != 0) {
                    j2 = z11 ? j2 | 281474976710656L : j2 | 140737488355328L;
                }
            } else {
                str7 = str2;
                z11 = false;
            }
            if ((j2 & 6442450944L) == 0 || tVar4 == null) {
                textColor2 = null;
                iconColor2 = null;
            } else {
                iconColor2 = tVar4.j2;
                textColor2 = tVar4.k2;
            }
            if ((j2 & 6442451968L) != 0) {
                textColor3 = textColor2;
                if (tVar4 != null) {
                    iVar2 = tVar4.v2;
                    observableBoolean7 = tVar4.N;
                } else {
                    observableBoolean7 = null;
                    iVar2 = null;
                }
                iconColor3 = iconColor2;
                R(10, observableBoolean7);
                boolean z48 = observableBoolean7 != null ? observableBoolean7.b : false;
                j14 = j2 & 7516848384L;
                z31 = z48;
                if (j14 != 0) {
                    if (tVar4 != null) {
                        observableField4 = tVar4.q;
                    } else {
                        observableField4 = null;
                    }
                    R(17, observableField4);
                    if (observableField4 != null) {
                        str10 = (String) observableField4.e();
                    } else {
                        str10 = null;
                    }
                    if (str10 != null) {
                        zIsEmpty2 = str10.isEmpty();
                    } else {
                        zIsEmpty2 = false;
                    }
                    z32 = !zIsEmpty2;
                    if (j14 != 0) {
                        if (zIsEmpty2) {
                            j17 = 549755813888L;
                        } else {
                            j17 = FileUtils.ONE_TB;
                        }
                        j2 |= j17;
                    }
                } else {
                    str10 = null;
                    z32 = false;
                }
                if ((j2 & 6444548096L) != 0) {
                    if (tVar4 != null) {
                        observableBoolean6 = tVar4.O;
                        rVar3 = tVar4.u2;
                    } else {
                        observableBoolean6 = null;
                        rVar3 = null;
                    }
                    R(21, observableBoolean6);
                    z33 = observableBoolean6 != null ? observableBoolean6.b : false;
                    if ((j2 & 6509559808L) != 0) {
                        if (tVar4 != null) {
                            observableBoolean5 = tVar4.D;
                        } else {
                            observableBoolean5 = null;
                        }
                        z34 = z33;
                        R(26, observableBoolean5);
                        boolean z49 = observableBoolean5 != null ? observableBoolean5.b : false;
                        j15 = j2 & 8053587968L;
                        z35 = z49;
                        if (j15 != 0) {
                            if (tVar4 != null) {
                                observableBoolean4 = tVar4.T1;
                            } else {
                                observableBoolean4 = null;
                            }
                            R(29, observableBoolean4);
                            if (observableBoolean4 != null) {
                                z36 = observableBoolean4.b;
                            } else {
                                z36 = false;
                            }
                            if (j15 != 0) {
                                if (z36) {
                                    j16 = 68719476736L;
                                } else {
                                    j16 = 34359738368L;
                                }
                                j2 |= j16;
                            }
                            textColor = textColor3;
                            iVar = iVar2;
                            iconColor = iconColor3;
                            z14 = z31;
                            str8 = str10;
                            rVar2 = rVar3;
                            z15 = z34;
                            z13 = z35;
                            z12 = z36;
                            z10 = z32;
                        } else {
                            textColor = textColor3;
                            iVar = iVar2;
                            iconColor = iconColor3;
                            z14 = z31;
                            str8 = str10;
                            z10 = z32;
                            rVar2 = rVar3;
                            z15 = z34;
                            z13 = z35;
                            z12 = false;
                        }
                    } else {
                        z34 = z33;
                    }
                    j15 = j2 & 8053587968L;
                    z35 = z49;
                    if (j15 != 0) {
                        if (tVar4 != null) {
                            observableBoolean4 = tVar4.T1;
                        } else {
                            observableBoolean4 = null;
                        }
                        R(29, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z36 = observableBoolean4.b;
                        } else {
                            z36 = false;
                        }
                        if (j15 != 0) {
                            if (z36) {
                                j16 = 68719476736L;
                            } else {
                                j16 = 34359738368L;
                            }
                            j2 |= j16;
                        }
                        textColor = textColor3;
                        iVar = iVar2;
                        iconColor = iconColor3;
                        z14 = z31;
                        str8 = str10;
                        rVar2 = rVar3;
                        z15 = z34;
                        z13 = z35;
                        z12 = z36;
                        z10 = z32;
                    } else {
                        textColor = textColor3;
                        iVar = iVar2;
                        iconColor = iconColor3;
                        z14 = z31;
                        str8 = str10;
                        z10 = z32;
                        rVar2 = rVar3;
                        z15 = z34;
                        z13 = z35;
                        z12 = false;
                    }
                } else {
                    str10 = str10;
                    rVar3 = null;
                }
                if ((j2 & 6509559808L) != 0) {
                    if (tVar4 != null) {
                        observableBoolean5 = tVar4.D;
                    } else {
                        observableBoolean5 = null;
                    }
                    z34 = z33;
                    R(26, observableBoolean5);
                    if (observableBoolean5 != null) {
                    }
                    j15 = j2 & 8053587968L;
                    z35 = z49;
                    if (j15 != 0) {
                        if (tVar4 != null) {
                            observableBoolean4 = tVar4.T1;
                        } else {
                            observableBoolean4 = null;
                        }
                        R(29, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z36 = observableBoolean4.b;
                        } else {
                            z36 = false;
                        }
                        if (j15 != 0) {
                            if (z36) {
                                j16 = 68719476736L;
                            } else {
                                j16 = 34359738368L;
                            }
                            j2 |= j16;
                        }
                        textColor = textColor3;
                        iVar = iVar2;
                        iconColor = iconColor3;
                        z14 = z31;
                        str8 = str10;
                        rVar2 = rVar3;
                        z15 = z34;
                        z13 = z35;
                        z12 = z36;
                        z10 = z32;
                    } else {
                        textColor = textColor3;
                        iVar = iVar2;
                        iconColor = iconColor3;
                        z14 = z31;
                        str8 = str10;
                        z10 = z32;
                        rVar2 = rVar3;
                        z15 = z34;
                        z13 = z35;
                        z12 = false;
                    }
                } else {
                    z34 = z33;
                }
                j15 = j2 & 8053587968L;
                z35 = z49;
                if (j15 != 0) {
                    if (tVar4 != null) {
                        observableBoolean4 = tVar4.T1;
                    } else {
                        observableBoolean4 = null;
                    }
                    R(29, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z36 = observableBoolean4.b;
                    } else {
                        z36 = false;
                    }
                    if (j15 != 0) {
                        if (z36) {
                            j16 = 68719476736L;
                        } else {
                            j16 = 34359738368L;
                        }
                        j2 |= j16;
                    }
                    textColor = textColor3;
                    iVar = iVar2;
                    iconColor = iconColor3;
                    z14 = z31;
                    str8 = str10;
                    rVar2 = rVar3;
                    z15 = z34;
                    z13 = z35;
                    z12 = z36;
                    z10 = z32;
                } else {
                    textColor = textColor3;
                    iVar = iVar2;
                    iconColor = iconColor3;
                    z14 = z31;
                    str8 = str10;
                    z10 = z32;
                    rVar2 = rVar3;
                    z15 = z34;
                    z13 = z35;
                    z12 = false;
                }
            } else {
                textColor3 = textColor2;
                iconColor3 = iconColor2;
                iVar2 = null;
            }
            j14 = j2 & 7516848384L;
            z31 = z48;
            if (j14 != 0) {
                if (tVar4 != null) {
                    observableField4 = tVar4.q;
                } else {
                    observableField4 = null;
                }
                R(17, observableField4);
                if (observableField4 != null) {
                    str10 = (String) observableField4.e();
                } else {
                    str10 = null;
                }
                if (str10 != null) {
                    zIsEmpty2 = str10.isEmpty();
                } else {
                    zIsEmpty2 = false;
                }
                z32 = !zIsEmpty2;
                if (j14 != 0) {
                    if (zIsEmpty2) {
                        j17 = FileUtils.ONE_TB;
                    } else {
                        j17 = 549755813888L;
                    }
                    j2 |= j17;
                }
            } else {
                str10 = null;
                z32 = false;
            }
            if ((j2 & 6444548096L) != 0) {
                if (tVar4 != null) {
                    observableBoolean6 = tVar4.O;
                    rVar3 = tVar4.u2;
                } else {
                    observableBoolean6 = null;
                    rVar3 = null;
                }
                R(21, observableBoolean6);
                if (observableBoolean6 != null) {
                }
                if ((j2 & 6509559808L) != 0) {
                    if (tVar4 != null) {
                        observableBoolean5 = tVar4.D;
                    } else {
                        observableBoolean5 = null;
                    }
                    z34 = z33;
                    R(26, observableBoolean5);
                    if (observableBoolean5 != null) {
                    }
                    j15 = j2 & 8053587968L;
                    z35 = z49;
                    if (j15 != 0) {
                        if (tVar4 != null) {
                            observableBoolean4 = tVar4.T1;
                        } else {
                            observableBoolean4 = null;
                        }
                        R(29, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z36 = observableBoolean4.b;
                        } else {
                            z36 = false;
                        }
                        if (j15 != 0) {
                            if (z36) {
                                j16 = 68719476736L;
                            } else {
                                j16 = 34359738368L;
                            }
                            j2 |= j16;
                        }
                        textColor = textColor3;
                        iVar = iVar2;
                        iconColor = iconColor3;
                        z14 = z31;
                        str8 = str10;
                        rVar2 = rVar3;
                        z15 = z34;
                        z13 = z35;
                        z12 = z36;
                        z10 = z32;
                    } else {
                        textColor = textColor3;
                        iVar = iVar2;
                        iconColor = iconColor3;
                        z14 = z31;
                        str8 = str10;
                        z10 = z32;
                        rVar2 = rVar3;
                        z15 = z34;
                        z13 = z35;
                        z12 = false;
                    }
                } else {
                    z34 = z33;
                }
                j15 = j2 & 8053587968L;
                z35 = z49;
                if (j15 != 0) {
                    if (tVar4 != null) {
                        observableBoolean4 = tVar4.T1;
                    } else {
                        observableBoolean4 = null;
                    }
                    R(29, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z36 = observableBoolean4.b;
                    } else {
                        z36 = false;
                    }
                    if (j15 != 0) {
                        if (z36) {
                            j16 = 68719476736L;
                        } else {
                            j16 = 34359738368L;
                        }
                        j2 |= j16;
                    }
                    textColor = textColor3;
                    iVar = iVar2;
                    iconColor = iconColor3;
                    z14 = z31;
                    str8 = str10;
                    rVar2 = rVar3;
                    z15 = z34;
                    z13 = z35;
                    z12 = z36;
                    z10 = z32;
                } else {
                    textColor = textColor3;
                    iVar = iVar2;
                    iconColor = iconColor3;
                    z14 = z31;
                    str8 = str10;
                    z10 = z32;
                    rVar2 = rVar3;
                    z15 = z34;
                    z13 = z35;
                    z12 = false;
                }
            } else {
                str10 = str10;
                rVar3 = null;
            }
            if ((j2 & 6509559808L) != 0) {
                if (tVar4 != null) {
                    observableBoolean5 = tVar4.D;
                } else {
                    observableBoolean5 = null;
                }
                z34 = z33;
                R(26, observableBoolean5);
                if (observableBoolean5 != null) {
                }
                j15 = j2 & 8053587968L;
                z35 = z49;
                if (j15 != 0) {
                    if (tVar4 != null) {
                        observableBoolean4 = tVar4.T1;
                    } else {
                        observableBoolean4 = null;
                    }
                    R(29, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z36 = observableBoolean4.b;
                    } else {
                        z36 = false;
                    }
                    if (j15 != 0) {
                        if (z36) {
                            j16 = 68719476736L;
                        } else {
                            j16 = 34359738368L;
                        }
                        j2 |= j16;
                    }
                    textColor = textColor3;
                    iVar = iVar2;
                    iconColor = iconColor3;
                    z14 = z31;
                    str8 = str10;
                    rVar2 = rVar3;
                    z15 = z34;
                    z13 = z35;
                    z12 = z36;
                    z10 = z32;
                } else {
                    textColor = textColor3;
                    iVar = iVar2;
                    iconColor = iconColor3;
                    z14 = z31;
                    str8 = str10;
                    z10 = z32;
                    rVar2 = rVar3;
                    z15 = z34;
                    z13 = z35;
                    z12 = false;
                }
            } else {
                z34 = z33;
            }
            j15 = j2 & 8053587968L;
            z35 = z49;
            if (j15 != 0) {
                if (tVar4 != null) {
                    observableBoolean4 = tVar4.T1;
                } else {
                    observableBoolean4 = null;
                }
                R(29, observableBoolean4);
                if (observableBoolean4 != null) {
                    z36 = observableBoolean4.b;
                } else {
                    z36 = false;
                }
                if (j15 != 0) {
                    if (z36) {
                        j16 = 68719476736L;
                    } else {
                        j16 = 34359738368L;
                    }
                    j2 |= j16;
                }
                textColor = textColor3;
                iVar = iVar2;
                iconColor = iconColor3;
                z14 = z31;
                str8 = str10;
                rVar2 = rVar3;
                z15 = z34;
                z13 = z35;
                z12 = z36;
                z10 = z32;
            } else {
                textColor = textColor3;
                iVar = iVar2;
                iconColor = iconColor3;
                z14 = z31;
                str8 = str10;
                z10 = z32;
                rVar2 = rVar3;
                z15 = z34;
                z13 = z35;
                z12 = false;
            }
        } else {
            zVar2 = zVar;
            str7 = str2;
            str8 = null;
            textColor = null;
            iconColor = null;
            iVar = null;
            rVar2 = null;
            z10 = false;
            z11 = false;
            z12 = false;
            z13 = false;
            z14 = false;
            z15 = false;
        }
        HashMap map = (j2 & 5368709632L) != 0 ? (HashMap) in.swiggy.android.menu.viewprovider.a.f56035a.getF87262a() : null;
        if ((j2 & 36627481100288L) != 0) {
            if ((j2 & 1168231104512L) != 0) {
                if (h0Var != null) {
                    lazy = h0Var.A2;
                }
                if (lazy != null) {
                    tVar = (in.swiggy.android.menu.header.t) lazy.getF87262a();
                }
                in.swiggy.android.menu.header.t tVar5 = tVar;
                ObservableBoolean observableBoolean16 = tVar5 != null ? tVar5.v : observableBoolean;
                R(19, observableBoolean16);
                if (observableBoolean16 != null) {
                    z9 = observableBoolean16.b;
                }
                if ((j2 & 7516848384L) != 0) {
                    j2 = z9 ? j2 | FileUtils.ONE_PB : j2 | 562949953421312L;
                }
                tVar = tVar5;
            }
            if ((j2 & 274877906944L) != 0) {
                in.swiggy.grouporder.a aVar = h0Var != null ? h0Var.f55881i : null;
                ObservableBoolean observableBoolean17 = aVar != null ? aVar.b : null;
                R(15, observableBoolean17);
                z30 = !(observableBoolean17 != null ? observableBoolean17.b : false);
            } else {
                z30 = false;
            }
            if ((j2 & 35184372088832L) != 0) {
                ObservableField observableField18 = h0Var != null ? h0Var.a2 : observableField2;
                R(22, observableField18);
                if (observableField18 != null) {
                    jVar = (in.swiggy.android.menu.header.j) observableField18.e();
                }
                in.swiggy.android.menu.header.j jVar5 = jVar;
                ObservableBoolean observableBoolean18 = jVar5 != null ? jVar5.G : null;
                jVar = jVar5;
                R(25, observableBoolean18);
                z17 = observableBoolean18 != null ? observableBoolean18.b : false;
                z16 = z30;
                tVar2 = tVar;
            } else {
                z16 = z30;
                tVar2 = tVar;
                z9 = z9;
            }
            if ((j2 & 281474976710656L) != 0) {
                if (tVar4 != null) {
                    observableBoolean3 = tVar4.C;
                } else {
                    observableBoolean3 = null;
                }
                R(24, observableBoolean3);
                if (observableBoolean3 != null) {
                    z29 = observableBoolean3.b;
                } else {
                    z29 = false;
                }
                z18 = !z29;
            } else {
                z18 = false;
            }
            if ((j2 & 8053587968L) == 0 && z12) {
                z19 = z9;
            } else {
                z19 = false;
            }
            if ((j2 & 5368741888L) != 0) {
                if (!z6) {
                    z16 = false;
                }
                z20 = z16;
            } else {
                z20 = false;
            }
            j6 = j2 & 7516848384L;
            if (j6 != 0) {
                if (z10) {
                    z21 = z9;
                } else {
                    z21 = false;
                }
                if (j6 != 0) {
                    if (z21) {
                        j13 = 17592186044416L;
                    } else {
                        j13 = 8796093022208L;
                    }
                    j2 |= j13;
                }
            } else {
                z21 = false;
            }
            j7 = j2 & 5406457856L;
            if (j7 != 0) {
                if (z8) {
                    z17 = z;
                }
                if (j7 != 0) {
                    if (z17) {
                        j12 = 4503599627370496L;
                    } else {
                        j12 = 2251799813685248L;
                    }
                    j2 |= j12;
                }
                z22 = z19;
                linearLayout = this.w;
                if (z17) {
                    dimension = linearLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_14dp);
                } else {
                    dimension = linearLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_20dp);
                }
            } else {
                z22 = z19;
                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            j8 = j2 & 6459490308L;
            if (j8 != 0) {
                if (!z11) {
                    z18 = false;
                }
                if (j8 != 0) {
                    if (z18) {
                        j2 |= 4398046511104L;
                    } else {
                        j2 |= 2199023255552L;
                    }
                }
            } else {
                z18 = false;
            }
            if ((j2 & 1143492092887040L) != 0) {
                if (tVar2 != null) {
                    observableField3 = tVar2.f56004k;
                } else {
                    observableField3 = observableField;
                }
                R(8, observableField3);
                if (observableField3 != null) {
                    str4 = (String) observableField3.e();
                }
                if (str4 != null) {
                    zIsEmpty = str4.isEmpty();
                } else {
                    zIsEmpty = false;
                }
                z23 = !zIsEmpty;
            } else {
                z23 = false;
            }
            str9 = str4;
            if ((j2 & 4398046511104L) != 0) {
                if (tVar4 != null) {
                    observableBoolean2 = tVar4.W;
                } else {
                    observableBoolean2 = null;
                }
                R(18, observableBoolean2);
                if (observableBoolean2 != null) {
                    z28 = observableBoolean2.b;
                } else {
                    z28 = false;
                }
                z24 = !z28;
            } else {
                z24 = false;
            }
            if ((j2 & 6459490308L) != 0 || !z18) {
                z24 = false;
            }
            j9 = j2 & 7516848384L;
            if (j9 != 0) {
                if (z21) {
                    z27 = z23;
                } else {
                    z27 = false;
                }
                if (z9 == 0) {
                    z23 = false;
                }
                if (j9 != 0) {
                    if (z23) {
                        j11 = 17179869184L;
                    } else {
                        j11 = 8589934592L;
                    }
                    j2 |= j11;
                }
                z25 = z27;
            } else {
                z25 = false;
                z23 = false;
            }
            j10 = j2 & 7516848384L;
            if (j10 != 0) {
                if (!z23) {
                    z = z10;
                }
                z26 = z;
            } else {
                z26 = false;
            }
            if ((j2 & 5406457856L) != 0) {
                kotlin.jvm.internal.m.j0(this.w, dimension);
            }
            if ((j2 & 5368709632L) != 0) {
                in.swiggy.android.menu.adapter.h.a(this.w, map, observableArrayList);
            }
            if ((j2 & 4294967296L) != 0) {
                com.facebook.appevents.c.R(this.x);
                this.F.Z(Boolean.TRUE);
                this.F.a0(Boolean.FALSE);
                DlsTextView dlsTextView = this.G;
                com.facebook.appevents.c.W(dlsTextView, dlsTextView.getResources().getString(in.swiggy.android.menu.h.action_change_content_description), null, null, null, null);
            }
            if ((j2 & 5502926848L) != 0) {
                in.swiggy.android.network.interceptors.v.A(this.x, iF);
            }
            if ((j2 & 5368713218L) != 0) {
                in.swiggy.android.menu.adapter.h.b(this.x, f0Var, z4, z5);
            }
            if ((j2 & 5372903424L) != 0) {
                this.y.Z(jVar);
            }
            if ((j2 & j4) != 0) {
                com.facebook.appevents.c.z0(this.y.f10142e, z3);
            }
            if ((j2 & j5) != 0) {
                if (androidx.databinding.z.p >= 4) {
                    this.z.setContentDescription(string);
                }
                com.bumptech.glide.d.y0(this.z, str);
            }
            if ((j2 & 5368709128L) != 0) {
                com.facebook.appevents.c.z0(this.z, z2);
            }
            if ((j2 & 5368741888L) != 0) {
                com.facebook.appevents.c.z0(this.A, z20);
            }
            if (j10 != 0) {
                com.facebook.appevents.c.z0(this.B, z25);
                com.facebook.appevents.c.z0(this.C, z26);
            }
            if ((j2 & 5368709120L) != 0) {
                this.D.Z(vVar);
                com.facebook.appevents.c.o0(this.G, rVar);
                com.bumptech.glide.d.y0(this.H, str7);
                this.I.setDataModel(zVar2);
                this.K.a0(o0VarW3);
                this.K.Z(tVar2);
                this.O.Z(q0Var);
            }
            if ((j2 & 6442582016L) != 0) {
                com.bumptech.glide.d.y0(this.E, str8);
                com.facebook.appevents.c.z0(this.E, z10);
            }
            if ((j2 & 6459490308L) != 0) {
                com.facebook.appevents.c.z0(this.F.f10142e, z24);
            }
            if ((j2 & 6442450944L) != 0) {
                this.F.c0(tVar4);
                com.facebook.appevents.c.d0(this.L, iconColor);
                this.M.setTextColor(textColor);
            }
            if ((j2 & 5637144576L) != 0) {
                com.bumptech.glide.d.y0(this.G, str3);
            }
            if ((j2 & 5368711168L) != 0 && androidx.databinding.z.p >= 4) {
                this.G.setContentDescription(str5);
            }
            if ((j2 & 5368717312L) != 0) {
                kotlin.jvm.internal.m.j0(this.J, i2);
            }
            if ((j2 & 5368709184L) != 0) {
                com.bumptech.glide.d.y0(this.J, str6);
            }
            if ((j2 & 8053587968L) != 0) {
                com.facebook.appevents.c.z0(this.L, z22);
            }
            if ((j2 & 5368709376L) != 0) {
                com.bumptech.glide.d.y0(this.M, str9);
            }
            if ((j2 & 5369233408L) != 0) {
                com.facebook.appevents.c.z0(this.M, z9);
            }
            if ((j2 & 6509559808L) != 0) {
                com.facebook.appevents.c.z0(this.N, z13);
            }
            if ((j2 & 6442451968L) != 0) {
                in.swiggy.android.menu.adapter.h.d(this.N, z14, false, iVar);
            }
            if ((j2 & 6444548096L) != 0) {
                in.swiggy.android.menu.adapter.h.e(this.N, z15, rVar2);
            }
            if ((j2 & j3) != 0) {
                com.facebook.appevents.c.z0(this.O.f10142e, z7);
            }
            this.D.h();
            this.K.h();
            this.y.h();
            this.F.h();
            this.O.h();
        }
        str8 = str8;
        rVar = rVar;
        tVar2 = tVar;
        z9 = z9;
        z16 = false;
        z17 = false;
        if ((j2 & 281474976710656L) != 0) {
            if (tVar4 != null) {
                observableBoolean3 = tVar4.C;
            } else {
                observableBoolean3 = null;
            }
            R(24, observableBoolean3);
            if (observableBoolean3 != null) {
                z29 = observableBoolean3.b;
            } else {
                z29 = false;
            }
            z18 = !z29;
        } else {
            z18 = false;
        }
        if ((j2 & 8053587968L) == 0) {
            z19 = false;
        } else {
            z19 = false;
        }
        if ((j2 & 5368741888L) != 0) {
            if (!z6) {
                z16 = false;
            }
            z20 = z16;
        } else {
            z20 = false;
        }
        j6 = j2 & 7516848384L;
        if (j6 != 0) {
            if (z10) {
                z21 = z9;
            } else {
                z21 = false;
            }
            if (j6 != 0) {
                if (z21) {
                    j13 = 17592186044416L;
                } else {
                    j13 = 8796093022208L;
                }
                j2 |= j13;
            }
        } else {
            z21 = false;
        }
        j7 = j2 & 5406457856L;
        if (j7 != 0) {
            if (z8) {
                z17 = z;
            }
            if (j7 != 0) {
                if (z17) {
                    j12 = 4503599627370496L;
                } else {
                    j12 = 2251799813685248L;
                }
                j2 |= j12;
            }
            z22 = z19;
            linearLayout = this.w;
            if (z17) {
                dimension = linearLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_14dp);
            } else {
                dimension = linearLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_20dp);
            }
        } else {
            z22 = z19;
            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        j8 = j2 & 6459490308L;
        if (j8 != 0) {
            if (!z11) {
                z18 = false;
            }
            if (j8 != 0) {
                if (z18) {
                    j2 |= 4398046511104L;
                } else {
                    j2 |= 2199023255552L;
                }
            }
        } else {
            z18 = false;
        }
        if ((j2 & 1143492092887040L) != 0) {
            if (tVar2 != null) {
                observableField3 = tVar2.f56004k;
            } else {
                observableField3 = observableField;
            }
            R(8, observableField3);
            if (observableField3 != null) {
                str4 = (String) observableField3.e();
            }
            if (str4 != null) {
                zIsEmpty = str4.isEmpty();
            } else {
                zIsEmpty = false;
            }
            z23 = !zIsEmpty;
        } else {
            z23 = false;
        }
        str9 = str4;
        if ((j2 & 4398046511104L) != 0) {
            if (tVar4 != null) {
                observableBoolean2 = tVar4.W;
            } else {
                observableBoolean2 = null;
            }
            R(18, observableBoolean2);
            if (observableBoolean2 != null) {
                z28 = observableBoolean2.b;
            } else {
                z28 = false;
            }
            z24 = !z28;
        } else {
            z24 = false;
        }
        if ((j2 & 6459490308L) != 0) {
            z24 = false;
        } else {
            z24 = false;
        }
        j9 = j2 & 7516848384L;
        if (j9 != 0) {
            if (z21) {
                z27 = z23;
            } else {
                z27 = false;
            }
            if (z9 == 0) {
                z23 = false;
            }
            if (j9 != 0) {
                if (z23) {
                    j11 = 17179869184L;
                } else {
                    j11 = 8589934592L;
                }
                j2 |= j11;
            }
            z25 = z27;
        } else {
            z25 = false;
            z23 = false;
        }
        j10 = j2 & 7516848384L;
        if (j10 != 0) {
            if (!z23) {
                z = z10;
            }
            z26 = z;
        } else {
            z26 = false;
        }
        if ((j2 & 5406457856L) != 0) {
            kotlin.jvm.internal.m.j0(this.w, dimension);
        }
        if ((j2 & 5368709632L) != 0) {
            in.swiggy.android.menu.adapter.h.a(this.w, map, observableArrayList);
        }
        if ((j2 & 4294967296L) != 0) {
            com.facebook.appevents.c.R(this.x);
            this.F.Z(Boolean.TRUE);
            this.F.a0(Boolean.FALSE);
            DlsTextView dlsTextView2 = this.G;
            com.facebook.appevents.c.W(dlsTextView2, dlsTextView2.getResources().getString(in.swiggy.android.menu.h.action_change_content_description), null, null, null, null);
        }
        if ((j2 & 5502926848L) != 0) {
            in.swiggy.android.network.interceptors.v.A(this.x, iF);
        }
        if ((j2 & 5368713218L) != 0) {
            in.swiggy.android.menu.adapter.h.b(this.x, f0Var, z4, z5);
        }
        if ((j2 & 5372903424L) != 0) {
            this.y.Z(jVar);
        }
        if ((j2 & j4) != 0) {
            com.facebook.appevents.c.z0(this.y.f10142e, z3);
        }
        if ((j2 & j5) != 0) {
            if (androidx.databinding.z.p >= 4) {
                this.z.setContentDescription(string);
            }
            com.bumptech.glide.d.y0(this.z, str);
        }
        if ((j2 & 5368709128L) != 0) {
            com.facebook.appevents.c.z0(this.z, z2);
        }
        if ((j2 & 5368741888L) != 0) {
            com.facebook.appevents.c.z0(this.A, z20);
        }
        if (j10 != 0) {
            com.facebook.appevents.c.z0(this.B, z25);
            com.facebook.appevents.c.z0(this.C, z26);
        }
        if ((j2 & 5368709120L) != 0) {
            this.D.Z(vVar);
            com.facebook.appevents.c.o0(this.G, rVar);
            com.bumptech.glide.d.y0(this.H, str7);
            this.I.setDataModel(zVar2);
            this.K.a0(o0VarW3);
            this.K.Z(tVar2);
            this.O.Z(q0Var);
        }
        if ((j2 & 6442582016L) != 0) {
            com.bumptech.glide.d.y0(this.E, str8);
            com.facebook.appevents.c.z0(this.E, z10);
        }
        if ((j2 & 6459490308L) != 0) {
            com.facebook.appevents.c.z0(this.F.f10142e, z24);
        }
        if ((j2 & 6442450944L) != 0) {
            this.F.c0(tVar4);
            com.facebook.appevents.c.d0(this.L, iconColor);
            this.M.setTextColor(textColor);
        }
        if ((j2 & 5637144576L) != 0) {
            com.bumptech.glide.d.y0(this.G, str3);
        }
        if ((j2 & 5368711168L) != 0) {
            this.G.setContentDescription(str5);
        }
        if ((j2 & 5368717312L) != 0) {
            kotlin.jvm.internal.m.j0(this.J, i2);
        }
        if ((j2 & 5368709184L) != 0) {
            com.bumptech.glide.d.y0(this.J, str6);
        }
        if ((j2 & 8053587968L) != 0) {
            com.facebook.appevents.c.z0(this.L, z22);
        }
        if ((j2 & 5368709376L) != 0) {
            com.bumptech.glide.d.y0(this.M, str9);
        }
        if ((j2 & 5369233408L) != 0) {
            com.facebook.appevents.c.z0(this.M, z9);
        }
        if ((j2 & 6509559808L) != 0) {
            com.facebook.appevents.c.z0(this.N, z13);
        }
        if ((j2 & 6442451968L) != 0) {
            in.swiggy.android.menu.adapter.h.d(this.N, z14, false, iVar);
        }
        if ((j2 & 6444548096L) != 0) {
            in.swiggy.android.menu.adapter.h.e(this.N, z15, rVar2);
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.z0(this.O.f10142e, z7);
        }
        this.D.h();
        this.K.h();
        this.y.h();
        this.F.h();
        this.O.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.R != 0) {
                    return true;
                }
                return this.D.p() || this.K.p() || this.y.p() || this.F.p() || this.O.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.R = 4294967296L;
        }
        this.D.t();
        this.K.t();
        this.y.t();
        this.F.t();
        this.O.t();
        C();
    }
}
