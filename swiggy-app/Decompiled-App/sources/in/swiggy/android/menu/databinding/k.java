package in.swiggy.android.menu.databinding;

import android.text.Spanned;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.menu.header.o0;
import in.swiggy.android.menu.header.q0;
import in.swiggy.dls.componentkit.menuitem.HorizontalMenuItemRating;
import java.util.HashMap;
import kotlin.Lazy;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends androidx.databinding.z {
    public static final androidx.work.impl.model.z U;
    public static final SparseIntArray V;
    public final AppCompatImageView A;
    public final DlsTextView B;
    public final ImageView C;
    public final ImageView D;
    public final View E;
    public final DlsTextView F;
    public final b G;
    public final d0 H;
    public final e0 I;
    public final DlsTextView J;
    public final DlsTextView K;
    public final HorizontalMenuItemRating L;
    public final DlsTextView M;
    public final u N;
    public final DlsTextView O;
    public final View P;
    public final k0 Q;
    public in.swiggy.android.menu.header.h0 R;
    public in.swiggy.android.menu.header.t S;
    public long T;
    public final LinearLayout w;
    public final ConstraintLayout x;
    public final p y;
    public final DlsTextView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(22);
        U = zVar;
        zVar.Q(0, new String[]{"group_order_menu_layout", "menu_header_orderability_info_layout", "menu_header_closing_time_layout", "menu_nearest_outlet_banner", "menu_header_train_delivery_info_layout", "restaurant_swiggy_one_v4"}, new int[]{15, 16, 17, 18, 19, 20}, new int[]{in.swiggy.android.menu.f.group_order_menu_layout, in.swiggy.android.menu.f.menu_header_orderability_info_layout, in.swiggy.android.menu.f.menu_header_closing_time_layout, in.swiggy.android.menu.f.menu_nearest_outlet_banner, in.swiggy.android.menu.f.menu_header_train_delivery_info_layout, in.swiggy.android.menu.f.restaurant_swiggy_one_v4});
        SparseIntArray sparseIntArray = new SparseIntArray();
        V = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menu.e.delivery_info_guideline, 21);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(androidx.databinding.g gVar, View view) {
        super(33, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 22, U, V);
        LinearLayout linearLayout = (LinearLayout) objArrX[3];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        p pVar = (p) objArrX[17];
        DlsTextView dlsTextView = (DlsTextView) objArrX[10];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[9];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[13];
        ImageView imageView = (ImageView) objArrX[14];
        ImageView imageView2 = (ImageView) objArrX[12];
        View view2 = (View) objArrX[11];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[6];
        b bVar = (b) objArrX[15];
        d0 d0Var = (d0) objArrX[19];
        e0 e0Var = (e0) objArrX[18];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[7];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[2];
        HorizontalMenuItemRating horizontalMenuItemRating = (HorizontalMenuItemRating) objArrX[1];
        DlsTextView dlsTextView6 = (DlsTextView) objArrX[4];
        u uVar = (u) objArrX[16];
        DlsTextView dlsTextView7 = (DlsTextView) objArrX[5];
        View view3 = (View) objArrX[8];
        k0 k0Var = (k0) objArrX[20];
        this.w = linearLayout;
        this.x = constraintLayout;
        this.y = pVar;
        this.z = dlsTextView;
        this.A = appCompatImageView;
        this.B = dlsTextView2;
        this.C = imageView;
        this.D = imageView2;
        this.E = view2;
        this.F = dlsTextView3;
        this.G = bVar;
        this.H = d0Var;
        this.I = e0Var;
        this.J = dlsTextView4;
        this.K = dlsTextView5;
        this.L = horizontalMenuItemRating;
        this.M = dlsTextView6;
        this.N = uVar;
        this.O = dlsTextView7;
        this.P = view3;
        this.Q = k0Var;
        this.T = -1L;
        linearLayout.setTag(null);
        constraintLayout.setTag(null);
        if (pVar != null) {
            pVar.f10148k = this;
        }
        dlsTextView.setTag(null);
        appCompatImageView.setTag(null);
        dlsTextView2.setTag(null);
        imageView.setTag(null);
        imageView2.setTag(null);
        view2.setTag(null);
        dlsTextView3.setTag(null);
        if (bVar != null) {
            bVar.f10148k = this;
        }
        if (d0Var != null) {
            d0Var.f10148k = this;
        }
        if (e0Var != null) {
            e0Var.f10148k = this;
        }
        dlsTextView4.setTag(null);
        dlsTextView5.setTag(null);
        horizontalMenuItemRating.setTag(null);
        dlsTextView6.setTag(null);
        if (uVar != null) {
            uVar.f10148k = this;
        }
        dlsTextView7.setTag(null);
        view3.setTag(null);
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
            case 20:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= FileUtils.ONE_MB;
                    break;
                }
                return true;
            case 21:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 2097152;
                    break;
                }
                return true;
            case 22:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 4194304;
                    break;
                }
                return true;
            case 23:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 8388608;
                    break;
                }
                return true;
            case 24:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 16777216;
                    break;
                }
                return true;
            case 25:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 33554432;
                    break;
                }
                return true;
            case 26:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 67108864;
                    break;
                }
                return true;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 134217728;
                    break;
                }
                return true;
            case 28:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 268435456;
                    break;
                }
                return true;
            case 29:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 536870912;
                    break;
                }
                return true;
            case 30:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= FileUtils.ONE_GB;
                    break;
                }
                return true;
            case 31:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 2147483648L;
                    break;
                }
                return true;
            case 32:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 4294967296L;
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
        this.G.J(lifecycleOwner);
        this.N.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
        this.I.J(lifecycleOwner);
        this.H.J(lifecycleOwner);
        this.Q.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            this.R = (in.swiggy.android.menu.header.h0) obj;
            synchronized (this) {
                this.T |= 8589934592L;
            }
            c(225);
            C();
            return true;
        }
        if (226 != i2) {
            return false;
        }
        this.S = (in.swiggy.android.menu.header.t) obj;
        synchronized (this) {
            this.T |= 17179869184L;
        }
        c(226);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:101:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:104:0x01c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:107:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:110:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:111:0x01da  */
    /* JADX WARN: Code duplicated, block: B:115:0x01e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:118:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:121:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:122:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:126:0x0205 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:127:0x0207  */
    /* JADX WARN: Code duplicated, block: B:129:0x020c  */
    /* JADX WARN: Code duplicated, block: B:132:0x0215  */
    /* JADX WARN: Code duplicated, block: B:133:0x0218  */
    /* JADX WARN: Code duplicated, block: B:135:0x021b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x021d  */
    /* JADX WARN: Code duplicated, block: B:138:0x0226  */
    /* JADX WARN: Code duplicated, block: B:139:0x022b  */
    /* JADX WARN: Code duplicated, block: B:142:0x0235 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:144:0x023e  */
    /* JADX WARN: Code duplicated, block: B:147:0x0248  */
    /* JADX WARN: Code duplicated, block: B:149:0x024c  */
    /* JADX WARN: Code duplicated, block: B:151:0x0251  */
    /* JADX WARN: Code duplicated, block: B:154:0x025a  */
    /* JADX WARN: Code duplicated, block: B:155:0x0261  */
    /* JADX WARN: Code duplicated, block: B:159:0x026c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:160:0x026e  */
    /* JADX WARN: Code duplicated, block: B:162:0x0273  */
    /* JADX WARN: Code duplicated, block: B:165:0x027c  */
    /* JADX WARN: Code duplicated, block: B:166:0x0292  */
    /* JADX WARN: Code duplicated, block: B:168:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:171:0x02c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:172:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:173:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:176:0x02d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:177:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:178:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:180:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:182:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:184:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:187:0x02f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:188:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:190:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:193:0x0305  */
    /* JADX WARN: Code duplicated, block: B:194:0x030c  */
    /* JADX WARN: Code duplicated, block: B:198:0x0315 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:199:0x0317  */
    /* JADX WARN: Code duplicated, block: B:201:0x031c  */
    /* JADX WARN: Code duplicated, block: B:204:0x0325  */
    /* JADX WARN: Code duplicated, block: B:205:0x0328  */
    /* JADX WARN: Code duplicated, block: B:209:0x0331 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:210:0x0333  */
    /* JADX WARN: Code duplicated, block: B:212:0x0338  */
    /* JADX WARN: Code duplicated, block: B:215:0x0341  */
    /* JADX WARN: Code duplicated, block: B:216:0x0348  */
    /* JADX WARN: Code duplicated, block: B:218:0x035e  */
    /* JADX WARN: Code duplicated, block: B:221:0x036b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:223:0x037c  */
    /* JADX WARN: Code duplicated, block: B:224:0x0382  */
    /* JADX WARN: Code duplicated, block: B:227:0x0398  */
    /* JADX WARN: Code duplicated, block: B:229:0x039c  */
    /* JADX WARN: Code duplicated, block: B:231:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:234:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:236:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:239:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:241:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:243:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:246:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:247:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:251:0x03df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:252:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:254:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:257:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:258:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:260:0x0438  */
    /* JADX WARN: Code duplicated, block: B:315:0x0591 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:316:0x0593  */
    /* JADX WARN: Code duplicated, block: B:318:0x0598  */
    /* JADX WARN: Code duplicated, block: B:321:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:322:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:324:0x05a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:325:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:328:0x05be  */
    /* JADX WARN: Code duplicated, block: B:329:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:42:0x0107  */
    /* JADX WARN: Code duplicated, block: B:44:0x010b  */
    /* JADX WARN: Code duplicated, block: B:45:0x010e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0111  */
    /* JADX WARN: Code duplicated, block: B:48:0x0116  */
    /* JADX WARN: Code duplicated, block: B:51:0x011b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x011d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0125  */
    /* JADX WARN: Code duplicated, block: B:54:0x0128  */
    /* JADX WARN: Code duplicated, block: B:57:0x013b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x013d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0140  */
    /* JADX WARN: Code duplicated, block: B:61:0x0143  */
    /* JADX WARN: Code duplicated, block: B:62:0x014a  */
    /* JADX WARN: Code duplicated, block: B:65:0x0151 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x0153  */
    /* JADX WARN: Code duplicated, block: B:67:0x0156  */
    /* JADX WARN: Code duplicated, block: B:70:0x015c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0163  */
    /* JADX WARN: Code duplicated, block: B:74:0x016a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x016c  */
    /* JADX WARN: Code duplicated, block: B:76:0x016f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0175  */
    /* JADX WARN: Code duplicated, block: B:81:0x017f  */
    /* JADX WARN: Code duplicated, block: B:84:0x0187 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x0189  */
    /* JADX WARN: Code duplicated, block: B:86:0x018c  */
    /* JADX WARN: Code duplicated, block: B:88:0x018f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0191  */
    /* JADX WARN: Code duplicated, block: B:91:0x0199  */
    /* JADX WARN: Code duplicated, block: B:92:0x019f  */
    /* JADX WARN: Code duplicated, block: B:95:0x01a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ad  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        long j3;
        long j4;
        long j5;
        long j6;
        in.swiggy.android.menu.header.f0 f0Var;
        String str;
        int iF;
        Spanned spanned;
        in.swiggy.android.menu.header.t tVar;
        ObservableArrayList observableArrayList;
        String str2;
        in.swiggy.android.menu.header.r rVar;
        boolean z2;
        Boolean bool;
        boolean z3;
        String str3;
        boolean z4;
        ObservableField observableField;
        boolean z5;
        boolean z6;
        String str4;
        boolean z7;
        q0 q0Var;
        String str5;
        o0 o0Var;
        in.swiggy.dls.componentkit.menuitem.z zVar;
        String str6;
        in.swiggy.android.menu.header.r rVar2;
        boolean z8;
        in.swiggy.android.menu.header.v vVar;
        ObservableField observableField2;
        in.swiggy.android.menu.header.j jVar;
        String str7;
        String str8;
        String str9;
        int i2;
        String str10;
        in.swiggy.android.menu.header.r rVar3;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        androidx.swiperefreshlayout.widget.i iVar;
        in.swiggy.android.menu.header.r rVar4;
        in.swiggy.android.menu.header.j jVar2;
        boolean z14;
        boolean z15;
        in.swiggy.grouporder.a aVar;
        ObservableBoolean observableBoolean;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        float dimension;
        boolean z20;
        boolean z21;
        boolean z22;
        in.swiggy.grouporder.a aVar2;
        boolean z23;
        androidx.swiperefreshlayout.widget.i iVar2;
        boolean z24;
        androidx.swiperefreshlayout.widget.i iVar3;
        boolean z25;
        in.swiggy.android.menu.header.r rVar5;
        boolean z26;
        long j7;
        boolean z27;
        ObservableBoolean observableBoolean2;
        boolean z28;
        long j8;
        ObservableBoolean observableBoolean3;
        ObservableBoolean observableBoolean4;
        androidx.swiperefreshlayout.widget.i iVar4;
        boolean z29;
        boolean z30;
        in.swiggy.android.menu.header.f0 f0Var2;
        boolean z31;
        q0 q0Var2;
        in.swiggy.android.menu.header.v vVar2;
        long j9;
        boolean z32;
        o0 o0VarW3;
        String str11;
        boolean z33;
        ObservableField observableField3;
        in.swiggy.android.menu.header.t tVar2;
        String str12;
        String str13;
        String str14;
        in.swiggy.android.menu.header.r rVar6;
        Spanned spanned2;
        Boolean bool2;
        boolean z34;
        in.swiggy.android.menu.header.r rVar7;
        String str15;
        in.swiggy.dls.componentkit.menuitem.z zVar2;
        ObservableArrayList observableArrayList2;
        String str16;
        String str17;
        String str18;
        int i3;
        String str19;
        in.swiggy.dls.componentkit.menuitem.z zVar3;
        ObservableArrayList observableArrayList3;
        ObservableField observableField4;
        in.swiggy.android.menu.header.j jVar3;
        boolean z35;
        ObservableField observableField5;
        Integer num;
        ObservableBoolean observableBoolean5;
        in.swiggy.android.menu.header.a0 a0VarV3;
        ObservableArrayList observableArrayList4;
        ObservableArrayList observableArrayList5;
        String str20;
        String string;
        ObservableField observableField6;
        String str21;
        ObservableInt observableInt;
        ObservableField observableField7;
        in.swiggy.android.menu.header.m mVarA;
        Lazy lazy;
        in.swiggy.android.menu.header.t tVar3;
        String str22;
        ObservableField observableField8;
        String str23;
        long j10;
        boolean z36;
        long j11;
        String str24;
        Spanned spanned3;
        long j12;
        long j13;
        boolean z37;
        in.swiggy.android.menu.header.r rVar8;
        in.swiggy.android.menu.header.r rVar9;
        String str25;
        ObservableField observableField9;
        ObservableField observableField10;
        ObservableBoolean observableBoolean6;
        boolean z38;
        ObservableField observableField11;
        ObservableField observableField12;
        ObservableField observableField13;
        long j14;
        ObservableField observableField14;
        String str26;
        boolean zIsEmpty;
        ObservableBoolean observableBoolean7;
        ObservableBoolean observableBoolean8;
        synchronized (this) {
            j2 = this.T;
            this.T = 0L;
        }
        in.swiggy.android.menu.header.h0 h0Var = this.R;
        in.swiggy.android.menu.header.t tVar4 = this.S;
        if ((50091752267L & j2) != 0) {
            if ((j2 & 42949681154L) != 0) {
                if (h0Var != null) {
                    observableBoolean7 = h0Var.X;
                    observableBoolean8 = h0Var.A0;
                    j3 = 42966450176L;
                    f0Var2 = h0Var.H2;
                } else {
                    j3 = 42966450176L;
                    observableBoolean7 = null;
                    observableBoolean8 = null;
                    f0Var2 = null;
                }
                R(1, observableBoolean7);
                R(13, observableBoolean8);
                z29 = observableBoolean7 != null ? observableBoolean7.b : false;
                z30 = observableBoolean8 != null ? observableBoolean8.b : false;
            } else {
                j3 = 42966450176L;
                z29 = false;
                z30 = false;
                f0Var2 = null;
            }
            if ((j2 & 42949672968L) != 0) {
                ObservableBoolean observableBoolean9 = h0Var != null ? h0Var.A1 : null;
                z = true;
                R(3, observableBoolean9);
                if (observableBoolean9 != null) {
                    z31 = observableBoolean9.b;
                }
                if ((j2 & 42949672960L) != 0 || h0Var == null) {
                    j4 = 42958061568L;
                    q0Var2 = null;
                    vVar2 = null;
                } else {
                    q0Var2 = (q0) h0Var.D2.getF87262a();
                    j4 = 42958061568L;
                    vVar2 = (in.swiggy.android.menu.header.v) h0Var.v2.getF87262a();
                }
                j9 = j2 & 43092279296L;
                if (j9 != 0) {
                    if (h0Var != null) {
                        o0VarW3 = h0Var.W3();
                    } else {
                        o0VarW3 = null;
                    }
                    j5 = 42951770112L;
                    if (o0VarW3 != null) {
                        str26 = o0VarW3.f55962h;
                    } else {
                        str26 = null;
                    }
                    if (str26 != null) {
                        zIsEmpty = str26.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    z32 = !zIsEmpty;
                    if (j9 != 0) {
                        if (zIsEmpty) {
                            j2 |= 4398046511104L;
                        } else {
                            j2 |= 8796093022208L;
                        }
                    }
                } else {
                    j5 = 42951770112L;
                    z32 = false;
                    o0VarW3 = null;
                }
                if ((j2 & 47782762753L) != 0) {
                    if (h0Var != null) {
                        lazy = h0Var.A2;
                    } else {
                        lazy = null;
                    }
                    if (lazy != null) {
                        tVar3 = (in.swiggy.android.menu.header.t) lazy.getF87262a();
                    } else {
                        tVar3 = null;
                    }
                    if ((j2 & 42949672961L) == 0) {
                        str22 = null;
                    } else {
                        if (tVar3 != null) {
                            observableField14 = tVar3.t;
                        } else {
                            observableField14 = null;
                        }
                        R(0, observableField14);
                        if (observableField14 != null) {
                            str22 = (String) observableField14.e();
                        } else {
                            str22 = null;
                        }
                    }
                    if ((j2 & 42949673216L) != 0) {
                        if (tVar3 != null) {
                            observableField8 = tVar3.f56004k;
                        } else {
                            observableField8 = null;
                        }
                        R(8, observableField8);
                        str23 = observableField8 != null ? (String) observableField8.e() : null;
                        j10 = j2 & 42949804032L;
                        if (j10 != 0) {
                            if (tVar3 != null) {
                                z36 = tVar3.o;
                            } else {
                                z36 = false;
                            }
                            if (j10 != 0) {
                                if (z36) {
                                    j14 = 137438953472L;
                                } else {
                                    j14 = 68719476736L;
                                }
                                j2 |= j14;
                            }
                        } else {
                            z36 = false;
                        }
                        j11 = j2;
                        if ((j2 & 42949675008L) == 0) {
                            str24 = null;
                        } else {
                            if (tVar3 != null) {
                                observableField13 = tVar3.x;
                            } else {
                                observableField13 = null;
                            }
                            R(11, observableField13);
                            if (observableField13 != null) {
                                str24 = (String) observableField13.e();
                            } else {
                                str24 = null;
                            }
                        }
                        if ((j11 & 42949677056L) != 0) {
                            if (tVar3 != null) {
                                observableField12 = tVar3.p;
                            } else {
                                observableField12 = null;
                            }
                            str13 = str24;
                            R(12, observableField12);
                            spanned3 = observableField12 != null ? (Spanned) observableField12.e() : null;
                            if ((j11 & 42949738496L) != 0) {
                                if (tVar3 != null) {
                                    observableField11 = tVar3.r;
                                } else {
                                    observableField11 = null;
                                }
                                spanned2 = spanned3;
                                R(16, observableField11);
                                Boolean bool3 = observableField11 != null ? (Boolean) observableField11.e() : null;
                                j12 = j11 & 42950721792L;
                                bool2 = bool3;
                                if (j12 != 0) {
                                    if (tVar3 != null) {
                                        observableBoolean6 = tVar3.v;
                                    } else {
                                        observableBoolean6 = null;
                                    }
                                    R(20, observableBoolean6);
                                    if (observableBoolean6 != null) {
                                        z38 = observableBoolean6.b;
                                    } else {
                                        z38 = false;
                                    }
                                    if (j12 != 0) {
                                        if (z38) {
                                            j11 |= 562949953421312L;
                                        } else {
                                            j11 |= 281474976710656L;
                                        }
                                    }
                                    long j15 = j11;
                                    z37 = z38;
                                    j13 = j15;
                                } else {
                                    j13 = j11;
                                    z37 = false;
                                }
                                if ((j13 & 42949672960L) != 0 || tVar3 == null) {
                                    rVar8 = null;
                                    rVar9 = null;
                                } else {
                                    rVar8 = tVar3.m2;
                                    rVar9 = tVar3.p2;
                                }
                                if ((j13 & 43486543872L) != 0) {
                                    rVar6 = rVar8;
                                    if (tVar3 != null) {
                                        observableField10 = tVar3.s;
                                    } else {
                                        observableField10 = null;
                                    }
                                    rVar7 = rVar9;
                                    R(29, observableField10);
                                    str25 = observableField10 != null ? (String) observableField10.e() : null;
                                    if ((j13 & 47244640256L) != 0) {
                                        if (tVar3 != null) {
                                            observableField9 = tVar3.f56003j;
                                        } else {
                                            observableField9 = null;
                                        }
                                        str15 = str25;
                                        R(32, observableField9);
                                        if (observableField9 != null) {
                                            boolean z39 = z36;
                                            str11 = (String) observableField9.e();
                                            j2 = j13;
                                            z34 = z37;
                                            str14 = str23;
                                            str12 = str22;
                                            tVar2 = tVar3;
                                            observableField3 = observableField8;
                                            z33 = z39;
                                        }
                                    } else {
                                        str15 = str25;
                                    }
                                    j2 = j13;
                                    z34 = z37;
                                    str14 = str23;
                                    str12 = str22;
                                    tVar2 = tVar3;
                                    observableField3 = observableField8;
                                    z33 = z36;
                                    str11 = null;
                                } else {
                                    rVar6 = rVar8;
                                    rVar7 = rVar9;
                                }
                                if ((j13 & 47244640256L) != 0) {
                                    if (tVar3 != null) {
                                        observableField9 = tVar3.f56003j;
                                    } else {
                                        observableField9 = null;
                                    }
                                    str15 = str25;
                                    R(32, observableField9);
                                    if (observableField9 != null) {
                                        boolean z310 = z36;
                                        str11 = (String) observableField9.e();
                                        j2 = j13;
                                        z34 = z37;
                                        str14 = str23;
                                        str12 = str22;
                                        tVar2 = tVar3;
                                        observableField3 = observableField8;
                                        z33 = z310;
                                    }
                                } else {
                                    str15 = str25;
                                }
                                j2 = j13;
                                z34 = z37;
                                str14 = str23;
                                str12 = str22;
                                tVar2 = tVar3;
                                observableField3 = observableField8;
                                z33 = z36;
                                str11 = null;
                            } else {
                                spanned2 = spanned3;
                            }
                            j12 = j11 & 42950721792L;
                            bool2 = bool3;
                            if (j12 != 0) {
                                if (tVar3 != null) {
                                    observableBoolean6 = tVar3.v;
                                } else {
                                    observableBoolean6 = null;
                                }
                                R(20, observableBoolean6);
                                if (observableBoolean6 != null) {
                                    z38 = observableBoolean6.b;
                                } else {
                                    z38 = false;
                                }
                                if (j12 != 0) {
                                    if (z38) {
                                        j11 |= 562949953421312L;
                                    } else {
                                        j11 |= 281474976710656L;
                                    }
                                }
                                long j16 = j11;
                                z37 = z38;
                                j13 = j16;
                            } else {
                                j13 = j11;
                                z37 = false;
                            }
                            if ((j13 & 42949672960L) != 0) {
                                rVar8 = null;
                                rVar9 = null;
                            } else {
                                rVar8 = null;
                                rVar9 = null;
                            }
                            if ((j13 & 43486543872L) != 0) {
                                rVar6 = rVar8;
                                if (tVar3 != null) {
                                    observableField10 = tVar3.s;
                                } else {
                                    observableField10 = null;
                                }
                                rVar7 = rVar9;
                                R(29, observableField10);
                                if (observableField10 != null) {
                                }
                                if ((j13 & 47244640256L) != 0) {
                                    if (tVar3 != null) {
                                        observableField9 = tVar3.f56003j;
                                    } else {
                                        observableField9 = null;
                                    }
                                    str15 = str25;
                                    R(32, observableField9);
                                    if (observableField9 != null) {
                                        boolean z311 = z36;
                                        str11 = (String) observableField9.e();
                                        j2 = j13;
                                        z34 = z37;
                                        str14 = str23;
                                        str12 = str22;
                                        tVar2 = tVar3;
                                        observableField3 = observableField8;
                                        z33 = z311;
                                    }
                                } else {
                                    str15 = str25;
                                }
                                j2 = j13;
                                z34 = z37;
                                str14 = str23;
                                str12 = str22;
                                tVar2 = tVar3;
                                observableField3 = observableField8;
                                z33 = z36;
                                str11 = null;
                            } else {
                                rVar6 = rVar8;
                                rVar7 = rVar9;
                            }
                            if ((j13 & 47244640256L) != 0) {
                                if (tVar3 != null) {
                                    observableField9 = tVar3.f56003j;
                                } else {
                                    observableField9 = null;
                                }
                                str15 = str25;
                                R(32, observableField9);
                                if (observableField9 != null) {
                                    boolean z312 = z36;
                                    str11 = (String) observableField9.e();
                                    j2 = j13;
                                    z34 = z37;
                                    str14 = str23;
                                    str12 = str22;
                                    tVar2 = tVar3;
                                    observableField3 = observableField8;
                                    z33 = z312;
                                }
                            } else {
                                str15 = str25;
                            }
                            j2 = j13;
                            z34 = z37;
                            str14 = str23;
                            str12 = str22;
                            tVar2 = tVar3;
                            observableField3 = observableField8;
                            z33 = z36;
                            str11 = null;
                        } else {
                            str13 = str24;
                        }
                        if ((j11 & 42949738496L) != 0) {
                            if (tVar3 != null) {
                                observableField11 = tVar3.r;
                            } else {
                                observableField11 = null;
                            }
                            spanned2 = spanned3;
                            R(16, observableField11);
                            if (observableField11 != null) {
                            }
                            j12 = j11 & 42950721792L;
                            bool2 = bool3;
                            if (j12 != 0) {
                                if (tVar3 != null) {
                                    observableBoolean6 = tVar3.v;
                                } else {
                                    observableBoolean6 = null;
                                }
                                R(20, observableBoolean6);
                                if (observableBoolean6 != null) {
                                    z38 = observableBoolean6.b;
                                } else {
                                    z38 = false;
                                }
                                if (j12 != 0) {
                                    if (z38) {
                                        j11 |= 562949953421312L;
                                    } else {
                                        j11 |= 281474976710656L;
                                    }
                                }
                                long j17 = j11;
                                z37 = z38;
                                j13 = j17;
                            } else {
                                j13 = j11;
                                z37 = false;
                            }
                            if ((j13 & 42949672960L) != 0) {
                                rVar8 = null;
                                rVar9 = null;
                            } else {
                                rVar8 = null;
                                rVar9 = null;
                            }
                            if ((j13 & 43486543872L) != 0) {
                                rVar6 = rVar8;
                                if (tVar3 != null) {
                                    observableField10 = tVar3.s;
                                } else {
                                    observableField10 = null;
                                }
                                rVar7 = rVar9;
                                R(29, observableField10);
                                if (observableField10 != null) {
                                }
                                if ((j13 & 47244640256L) != 0) {
                                    if (tVar3 != null) {
                                        observableField9 = tVar3.f56003j;
                                    } else {
                                        observableField9 = null;
                                    }
                                    str15 = str25;
                                    R(32, observableField9);
                                    if (observableField9 != null) {
                                        boolean z313 = z36;
                                        str11 = (String) observableField9.e();
                                        j2 = j13;
                                        z34 = z37;
                                        str14 = str23;
                                        str12 = str22;
                                        tVar2 = tVar3;
                                        observableField3 = observableField8;
                                        z33 = z313;
                                    }
                                } else {
                                    str15 = str25;
                                }
                                j2 = j13;
                                z34 = z37;
                                str14 = str23;
                                str12 = str22;
                                tVar2 = tVar3;
                                observableField3 = observableField8;
                                z33 = z36;
                                str11 = null;
                            } else {
                                rVar6 = rVar8;
                                rVar7 = rVar9;
                            }
                            if ((j13 & 47244640256L) != 0) {
                                if (tVar3 != null) {
                                    observableField9 = tVar3.f56003j;
                                } else {
                                    observableField9 = null;
                                }
                                str15 = str25;
                                R(32, observableField9);
                                if (observableField9 != null) {
                                    boolean z314 = z36;
                                    str11 = (String) observableField9.e();
                                    j2 = j13;
                                    z34 = z37;
                                    str14 = str23;
                                    str12 = str22;
                                    tVar2 = tVar3;
                                    observableField3 = observableField8;
                                    z33 = z314;
                                }
                            } else {
                                str15 = str25;
                            }
                            j2 = j13;
                            z34 = z37;
                            str14 = str23;
                            str12 = str22;
                            tVar2 = tVar3;
                            observableField3 = observableField8;
                            z33 = z36;
                            str11 = null;
                        } else {
                            spanned2 = spanned3;
                        }
                        j12 = j11 & 42950721792L;
                        bool2 = bool3;
                        if (j12 != 0) {
                            if (tVar3 != null) {
                                observableBoolean6 = tVar3.v;
                            } else {
                                observableBoolean6 = null;
                            }
                            R(20, observableBoolean6);
                            if (observableBoolean6 != null) {
                                z38 = observableBoolean6.b;
                            } else {
                                z38 = false;
                            }
                            if (j12 != 0) {
                                if (z38) {
                                    j11 |= 562949953421312L;
                                } else {
                                    j11 |= 281474976710656L;
                                }
                            }
                            long j18 = j11;
                            z37 = z38;
                            j13 = j18;
                        } else {
                            j13 = j11;
                            z37 = false;
                        }
                        if ((j13 & 42949672960L) != 0) {
                            rVar8 = null;
                            rVar9 = null;
                        } else {
                            rVar8 = null;
                            rVar9 = null;
                        }
                        if ((j13 & 43486543872L) != 0) {
                            rVar6 = rVar8;
                            if (tVar3 != null) {
                                observableField10 = tVar3.s;
                            } else {
                                observableField10 = null;
                            }
                            rVar7 = rVar9;
                            R(29, observableField10);
                            if (observableField10 != null) {
                            }
                            if ((j13 & 47244640256L) != 0) {
                                if (tVar3 != null) {
                                    observableField9 = tVar3.f56003j;
                                } else {
                                    observableField9 = null;
                                }
                                str15 = str25;
                                R(32, observableField9);
                                if (observableField9 != null) {
                                    boolean z315 = z36;
                                    str11 = (String) observableField9.e();
                                    j2 = j13;
                                    z34 = z37;
                                    str14 = str23;
                                    str12 = str22;
                                    tVar2 = tVar3;
                                    observableField3 = observableField8;
                                    z33 = z315;
                                }
                            } else {
                                str15 = str25;
                            }
                            j2 = j13;
                            z34 = z37;
                            str14 = str23;
                            str12 = str22;
                            tVar2 = tVar3;
                            observableField3 = observableField8;
                            z33 = z36;
                            str11 = null;
                        } else {
                            rVar6 = rVar8;
                            rVar7 = rVar9;
                        }
                        if ((j13 & 47244640256L) != 0) {
                            if (tVar3 != null) {
                                observableField9 = tVar3.f56003j;
                            } else {
                                observableField9 = null;
                            }
                            str15 = str25;
                            R(32, observableField9);
                            if (observableField9 != null) {
                                boolean z316 = z36;
                                str11 = (String) observableField9.e();
                                j2 = j13;
                                z34 = z37;
                                str14 = str23;
                                str12 = str22;
                                tVar2 = tVar3;
                                observableField3 = observableField8;
                                z33 = z316;
                            }
                        } else {
                            str15 = str25;
                        }
                        j2 = j13;
                        z34 = z37;
                        str14 = str23;
                        str12 = str22;
                        tVar2 = tVar3;
                        observableField3 = observableField8;
                        z33 = z36;
                        str11 = null;
                    } else {
                        observableField8 = null;
                    }
                    j10 = j2 & 42949804032L;
                    if (j10 != 0) {
                        if (tVar3 != null) {
                            z36 = tVar3.o;
                        } else {
                            z36 = false;
                        }
                        if (j10 != 0) {
                            if (z36) {
                                j14 = 137438953472L;
                            } else {
                                j14 = 68719476736L;
                            }
                            j2 |= j14;
                        }
                    } else {
                        z36 = false;
                    }
                    j11 = j2;
                    if ((j2 & 42949675008L) == 0) {
                        str24 = null;
                    } else {
                        if (tVar3 != null) {
                            observableField13 = tVar3.x;
                        } else {
                            observableField13 = null;
                        }
                        R(11, observableField13);
                        if (observableField13 != null) {
                            str24 = (String) observableField13.e();
                        } else {
                            str24 = null;
                        }
                    }
                    if ((j11 & 42949677056L) != 0) {
                        if (tVar3 != null) {
                            observableField12 = tVar3.p;
                        } else {
                            observableField12 = null;
                        }
                        str13 = str24;
                        R(12, observableField12);
                        if (observableField12 != null) {
                        }
                        if ((j11 & 42949738496L) != 0) {
                            if (tVar3 != null) {
                                observableField11 = tVar3.r;
                            } else {
                                observableField11 = null;
                            }
                            spanned2 = spanned3;
                            R(16, observableField11);
                            if (observableField11 != null) {
                            }
                            j12 = j11 & 42950721792L;
                            bool2 = bool3;
                            if (j12 != 0) {
                                if (tVar3 != null) {
                                    observableBoolean6 = tVar3.v;
                                } else {
                                    observableBoolean6 = null;
                                }
                                R(20, observableBoolean6);
                                if (observableBoolean6 != null) {
                                    z38 = observableBoolean6.b;
                                } else {
                                    z38 = false;
                                }
                                if (j12 != 0) {
                                    if (z38) {
                                        j11 |= 562949953421312L;
                                    } else {
                                        j11 |= 281474976710656L;
                                    }
                                }
                                long j19 = j11;
                                z37 = z38;
                                j13 = j19;
                            } else {
                                j13 = j11;
                                z37 = false;
                            }
                            if ((j13 & 42949672960L) != 0) {
                                rVar8 = null;
                                rVar9 = null;
                            } else {
                                rVar8 = null;
                                rVar9 = null;
                            }
                            if ((j13 & 43486543872L) != 0) {
                                rVar6 = rVar8;
                                if (tVar3 != null) {
                                    observableField10 = tVar3.s;
                                } else {
                                    observableField10 = null;
                                }
                                rVar7 = rVar9;
                                R(29, observableField10);
                                if (observableField10 != null) {
                                }
                                if ((j13 & 47244640256L) != 0) {
                                    if (tVar3 != null) {
                                        observableField9 = tVar3.f56003j;
                                    } else {
                                        observableField9 = null;
                                    }
                                    str15 = str25;
                                    R(32, observableField9);
                                    if (observableField9 != null) {
                                        boolean z317 = z36;
                                        str11 = (String) observableField9.e();
                                        j2 = j13;
                                        z34 = z37;
                                        str14 = str23;
                                        str12 = str22;
                                        tVar2 = tVar3;
                                        observableField3 = observableField8;
                                        z33 = z317;
                                    }
                                } else {
                                    str15 = str25;
                                }
                                j2 = j13;
                                z34 = z37;
                                str14 = str23;
                                str12 = str22;
                                tVar2 = tVar3;
                                observableField3 = observableField8;
                                z33 = z36;
                                str11 = null;
                            } else {
                                rVar6 = rVar8;
                                rVar7 = rVar9;
                            }
                            if ((j13 & 47244640256L) != 0) {
                                if (tVar3 != null) {
                                    observableField9 = tVar3.f56003j;
                                } else {
                                    observableField9 = null;
                                }
                                str15 = str25;
                                R(32, observableField9);
                                if (observableField9 != null) {
                                    boolean z318 = z36;
                                    str11 = (String) observableField9.e();
                                    j2 = j13;
                                    z34 = z37;
                                    str14 = str23;
                                    str12 = str22;
                                    tVar2 = tVar3;
                                    observableField3 = observableField8;
                                    z33 = z318;
                                }
                            } else {
                                str15 = str25;
                            }
                            j2 = j13;
                            z34 = z37;
                            str14 = str23;
                            str12 = str22;
                            tVar2 = tVar3;
                            observableField3 = observableField8;
                            z33 = z36;
                            str11 = null;
                        } else {
                            spanned2 = spanned3;
                        }
                        j12 = j11 & 42950721792L;
                        bool2 = bool3;
                        if (j12 != 0) {
                            if (tVar3 != null) {
                                observableBoolean6 = tVar3.v;
                            } else {
                                observableBoolean6 = null;
                            }
                            R(20, observableBoolean6);
                            if (observableBoolean6 != null) {
                                z38 = observableBoolean6.b;
                            } else {
                                z38 = false;
                            }
                            if (j12 != 0) {
                                if (z38) {
                                    j11 |= 562949953421312L;
                                } else {
                                    j11 |= 281474976710656L;
                                }
                            }
                            long j110 = j11;
                            z37 = z38;
                            j13 = j110;
                        } else {
                            j13 = j11;
                            z37 = false;
                        }
                        if ((j13 & 42949672960L) != 0) {
                            rVar8 = null;
                            rVar9 = null;
                        } else {
                            rVar8 = null;
                            rVar9 = null;
                        }
                        if ((j13 & 43486543872L) != 0) {
                            rVar6 = rVar8;
                            if (tVar3 != null) {
                                observableField10 = tVar3.s;
                            } else {
                                observableField10 = null;
                            }
                            rVar7 = rVar9;
                            R(29, observableField10);
                            if (observableField10 != null) {
                            }
                            if ((j13 & 47244640256L) != 0) {
                                if (tVar3 != null) {
                                    observableField9 = tVar3.f56003j;
                                } else {
                                    observableField9 = null;
                                }
                                str15 = str25;
                                R(32, observableField9);
                                if (observableField9 != null) {
                                    boolean z319 = z36;
                                    str11 = (String) observableField9.e();
                                    j2 = j13;
                                    z34 = z37;
                                    str14 = str23;
                                    str12 = str22;
                                    tVar2 = tVar3;
                                    observableField3 = observableField8;
                                    z33 = z319;
                                }
                            } else {
                                str15 = str25;
                            }
                            j2 = j13;
                            z34 = z37;
                            str14 = str23;
                            str12 = str22;
                            tVar2 = tVar3;
                            observableField3 = observableField8;
                            z33 = z36;
                            str11 = null;
                        } else {
                            rVar6 = rVar8;
                            rVar7 = rVar9;
                        }
                        if ((j13 & 47244640256L) != 0) {
                            if (tVar3 != null) {
                                observableField9 = tVar3.f56003j;
                            } else {
                                observableField9 = null;
                            }
                            str15 = str25;
                            R(32, observableField9);
                            if (observableField9 != null) {
                                boolean z3110 = z36;
                                str11 = (String) observableField9.e();
                                j2 = j13;
                                z34 = z37;
                                str14 = str23;
                                str12 = str22;
                                tVar2 = tVar3;
                                observableField3 = observableField8;
                                z33 = z3110;
                            }
                        } else {
                            str15 = str25;
                        }
                        j2 = j13;
                        z34 = z37;
                        str14 = str23;
                        str12 = str22;
                        tVar2 = tVar3;
                        observableField3 = observableField8;
                        z33 = z36;
                        str11 = null;
                    } else {
                        str13 = str24;
                    }
                    if ((j11 & 42949738496L) != 0) {
                        if (tVar3 != null) {
                            observableField11 = tVar3.r;
                        } else {
                            observableField11 = null;
                        }
                        spanned2 = spanned3;
                        R(16, observableField11);
                        if (observableField11 != null) {
                        }
                        j12 = j11 & 42950721792L;
                        bool2 = bool3;
                        if (j12 != 0) {
                            if (tVar3 != null) {
                                observableBoolean6 = tVar3.v;
                            } else {
                                observableBoolean6 = null;
                            }
                            R(20, observableBoolean6);
                            if (observableBoolean6 != null) {
                                z38 = observableBoolean6.b;
                            } else {
                                z38 = false;
                            }
                            if (j12 != 0) {
                                if (z38) {
                                    j11 |= 562949953421312L;
                                } else {
                                    j11 |= 281474976710656L;
                                }
                            }
                            long j111 = j11;
                            z37 = z38;
                            j13 = j111;
                        } else {
                            j13 = j11;
                            z37 = false;
                        }
                        if ((j13 & 42949672960L) != 0) {
                            rVar8 = null;
                            rVar9 = null;
                        } else {
                            rVar8 = null;
                            rVar9 = null;
                        }
                        if ((j13 & 43486543872L) != 0) {
                            rVar6 = rVar8;
                            if (tVar3 != null) {
                                observableField10 = tVar3.s;
                            } else {
                                observableField10 = null;
                            }
                            rVar7 = rVar9;
                            R(29, observableField10);
                            if (observableField10 != null) {
                            }
                            if ((j13 & 47244640256L) != 0) {
                                if (tVar3 != null) {
                                    observableField9 = tVar3.f56003j;
                                } else {
                                    observableField9 = null;
                                }
                                str15 = str25;
                                R(32, observableField9);
                                if (observableField9 != null) {
                                    boolean z3111 = z36;
                                    str11 = (String) observableField9.e();
                                    j2 = j13;
                                    z34 = z37;
                                    str14 = str23;
                                    str12 = str22;
                                    tVar2 = tVar3;
                                    observableField3 = observableField8;
                                    z33 = z3111;
                                }
                            } else {
                                str15 = str25;
                            }
                            j2 = j13;
                            z34 = z37;
                            str14 = str23;
                            str12 = str22;
                            tVar2 = tVar3;
                            observableField3 = observableField8;
                            z33 = z36;
                            str11 = null;
                        } else {
                            rVar6 = rVar8;
                            rVar7 = rVar9;
                        }
                        if ((j13 & 47244640256L) != 0) {
                            if (tVar3 != null) {
                                observableField9 = tVar3.f56003j;
                            } else {
                                observableField9 = null;
                            }
                            str15 = str25;
                            R(32, observableField9);
                            if (observableField9 != null) {
                                boolean z3112 = z36;
                                str11 = (String) observableField9.e();
                                j2 = j13;
                                z34 = z37;
                                str14 = str23;
                                str12 = str22;
                                tVar2 = tVar3;
                                observableField3 = observableField8;
                                z33 = z3112;
                            }
                        } else {
                            str15 = str25;
                        }
                        j2 = j13;
                        z34 = z37;
                        str14 = str23;
                        str12 = str22;
                        tVar2 = tVar3;
                        observableField3 = observableField8;
                        z33 = z36;
                        str11 = null;
                    } else {
                        spanned2 = spanned3;
                    }
                    j12 = j11 & 42950721792L;
                    bool2 = bool3;
                    if (j12 != 0) {
                        if (tVar3 != null) {
                            observableBoolean6 = tVar3.v;
                        } else {
                            observableBoolean6 = null;
                        }
                        R(20, observableBoolean6);
                        if (observableBoolean6 != null) {
                            z38 = observableBoolean6.b;
                        } else {
                            z38 = false;
                        }
                        if (j12 != 0) {
                            if (z38) {
                                j11 |= 562949953421312L;
                            } else {
                                j11 |= 281474976710656L;
                            }
                        }
                        long j112 = j11;
                        z37 = z38;
                        j13 = j112;
                    } else {
                        j13 = j11;
                        z37 = false;
                    }
                    if ((j13 & 42949672960L) != 0) {
                        rVar8 = null;
                        rVar9 = null;
                    } else {
                        rVar8 = null;
                        rVar9 = null;
                    }
                    if ((j13 & 43486543872L) != 0) {
                        rVar6 = rVar8;
                        if (tVar3 != null) {
                            observableField10 = tVar3.s;
                        } else {
                            observableField10 = null;
                        }
                        rVar7 = rVar9;
                        R(29, observableField10);
                        if (observableField10 != null) {
                        }
                        if ((j13 & 47244640256L) != 0) {
                            if (tVar3 != null) {
                                observableField9 = tVar3.f56003j;
                            } else {
                                observableField9 = null;
                            }
                            str15 = str25;
                            R(32, observableField9);
                            if (observableField9 != null) {
                                boolean z3113 = z36;
                                str11 = (String) observableField9.e();
                                j2 = j13;
                                z34 = z37;
                                str14 = str23;
                                str12 = str22;
                                tVar2 = tVar3;
                                observableField3 = observableField8;
                                z33 = z3113;
                            }
                        } else {
                            str15 = str25;
                        }
                        j2 = j13;
                        z34 = z37;
                        str14 = str23;
                        str12 = str22;
                        tVar2 = tVar3;
                        observableField3 = observableField8;
                        z33 = z36;
                        str11 = null;
                    } else {
                        rVar6 = rVar8;
                        rVar7 = rVar9;
                    }
                    if ((j13 & 47244640256L) != 0) {
                        if (tVar3 != null) {
                            observableField9 = tVar3.f56003j;
                        } else {
                            observableField9 = null;
                        }
                        str15 = str25;
                        R(32, observableField9);
                        if (observableField9 != null) {
                            boolean z3114 = z36;
                            str11 = (String) observableField9.e();
                            j2 = j13;
                            z34 = z37;
                            str14 = str23;
                            str12 = str22;
                            tVar2 = tVar3;
                            observableField3 = observableField8;
                            z33 = z3114;
                        }
                    } else {
                        str15 = str25;
                    }
                    j2 = j13;
                    z34 = z37;
                    str14 = str23;
                    str12 = str22;
                    tVar2 = tVar3;
                    observableField3 = observableField8;
                    z33 = z36;
                    str11 = null;
                } else {
                    str11 = null;
                    z33 = false;
                    observableField3 = null;
                    tVar2 = null;
                    str12 = null;
                    str13 = null;
                    str14 = null;
                    rVar6 = null;
                    spanned2 = null;
                    bool2 = null;
                    z34 = false;
                    rVar7 = null;
                    str15 = null;
                }
                if ((j2 & 42951787072L) != 0) {
                    if (h0Var != null) {
                        a0VarV3 = h0Var.V3();
                    } else {
                        a0VarV3 = null;
                    }
                    if ((j2 & 42949673472L) != 0) {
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
                    if ((j2 & 42949673024L) != 0) {
                        if (a0VarV3 != null) {
                            observableField7 = a0VarV3.f55831m;
                        } else {
                            observableField7 = null;
                        }
                        observableArrayList5 = observableArrayList4;
                        R(6, observableField7);
                        str20 = observableField7 != null ? (String) observableField7.e() : null;
                        if ((j2 & 42949689344L) != 0) {
                            if (a0VarV3 != null) {
                                observableInt = a0VarV3.n;
                            } else {
                                observableInt = null;
                            }
                            str18 = str20;
                            R(14, observableInt);
                            i3 = observableInt != null ? observableInt.b : 0;
                            if ((j2 & j5) != 0) {
                                if (a0VarV3 != null) {
                                    observableField6 = a0VarV3.p;
                                } else {
                                    observableField6 = null;
                                }
                                R(21, observableField6);
                                if (observableField6 != null) {
                                    str21 = (String) observableField6.e();
                                } else {
                                    str21 = null;
                                }
                                str19 = str21;
                                string = this.z.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str19);
                            } else {
                                string = null;
                                str19 = null;
                            }
                            if ((j2 & 42949672960L) != 0 || a0VarV3 == null) {
                                str16 = string;
                                observableArrayList2 = observableArrayList5;
                                zVar2 = null;
                                str17 = null;
                            } else {
                                String str27 = a0VarV3.I;
                                zVar2 = (in.swiggy.dls.componentkit.menuitem.z) a0VarV3.Y.getF87262a();
                                str17 = str27;
                                str16 = string;
                                observableArrayList2 = observableArrayList5;
                            }
                        } else {
                            str18 = str20;
                        }
                        if ((j2 & j5) != 0) {
                            if (a0VarV3 != null) {
                                observableField6 = a0VarV3.p;
                            } else {
                                observableField6 = null;
                            }
                            R(21, observableField6);
                            if (observableField6 != null) {
                                str21 = (String) observableField6.e();
                            } else {
                                str21 = null;
                            }
                            str19 = str21;
                            string = this.z.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str19);
                        } else {
                            string = null;
                            str19 = null;
                        }
                        if ((j2 & 42949672960L) != 0) {
                            str16 = string;
                            observableArrayList2 = observableArrayList5;
                            zVar2 = null;
                            str17 = null;
                        } else {
                            str16 = string;
                            observableArrayList2 = observableArrayList5;
                            zVar2 = null;
                            str17 = null;
                        }
                    } else {
                        observableArrayList5 = observableArrayList4;
                    }
                    if ((j2 & 42949689344L) != 0) {
                        if (a0VarV3 != null) {
                            observableInt = a0VarV3.n;
                        } else {
                            observableInt = null;
                        }
                        str18 = str20;
                        R(14, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (a0VarV3 != null) {
                                observableField6 = a0VarV3.p;
                            } else {
                                observableField6 = null;
                            }
                            R(21, observableField6);
                            if (observableField6 != null) {
                                str21 = (String) observableField6.e();
                            } else {
                                str21 = null;
                            }
                            str19 = str21;
                            string = this.z.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str19);
                        } else {
                            string = null;
                            str19 = null;
                        }
                        if ((j2 & 42949672960L) != 0) {
                            str16 = string;
                            observableArrayList2 = observableArrayList5;
                            zVar2 = null;
                            str17 = null;
                        } else {
                            str16 = string;
                            observableArrayList2 = observableArrayList5;
                            zVar2 = null;
                            str17 = null;
                        }
                    } else {
                        str18 = str20;
                    }
                    if ((j2 & j5) != 0) {
                        if (a0VarV3 != null) {
                            observableField6 = a0VarV3.p;
                        } else {
                            observableField6 = null;
                        }
                        R(21, observableField6);
                        if (observableField6 != null) {
                            str21 = (String) observableField6.e();
                        } else {
                            str21 = null;
                        }
                        str19 = str21;
                        string = this.z.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str19);
                    } else {
                        string = null;
                        str19 = null;
                    }
                    if ((j2 & 42949672960L) != 0) {
                        str16 = string;
                        observableArrayList2 = observableArrayList5;
                        zVar2 = null;
                        str17 = null;
                    } else {
                        str16 = string;
                        observableArrayList2 = observableArrayList5;
                        zVar2 = null;
                        str17 = null;
                    }
                } else {
                    j2 = j2;
                    str11 = str11;
                    z31 = z31;
                    zVar2 = null;
                    observableArrayList2 = null;
                    str16 = null;
                    str17 = null;
                    str18 = null;
                    i3 = 0;
                    str19 = null;
                }
                if ((j2 & j4) != 0) {
                    zVar3 = zVar2;
                    if (h0Var != null) {
                        observableField4 = h0Var.a2;
                    } else {
                        observableField4 = null;
                    }
                    observableArrayList3 = observableArrayList2;
                    R(23, observableField4);
                    jVar3 = observableField4 != null ? (in.swiggy.android.menu.header.j) observableField4.e() : null;
                    if ((j2 & j3) != 0) {
                        observableField2 = observableField4;
                        if (h0Var != null) {
                            observableBoolean5 = h0Var.K;
                        } else {
                            observableBoolean5 = null;
                        }
                        jVar = jVar3;
                        R(24, observableBoolean5);
                        z35 = observableBoolean5 != null ? observableBoolean5.b : false;
                        if ((j2 & 45097156608L) != 0) {
                            if (h0Var != null) {
                                observableField5 = h0Var.J;
                            } else {
                                observableField5 = null;
                            }
                            boolean z40 = z35;
                            R(31, observableField5);
                            if (observableField5 != null) {
                                num = (Integer) observableField5.e();
                            } else {
                                num = null;
                            }
                            String str28 = str16;
                            iF = androidx.databinding.z.F(num);
                            f0Var = f0Var2;
                            rVar = rVar7;
                            o0Var = o0VarW3;
                            z4 = z30;
                            str2 = str28;
                            boolean z41 = z32;
                            observableField = observableField3;
                            bool = bool2;
                            z7 = z41;
                            str = str12;
                            str7 = str13;
                            str8 = str15;
                            j6 = j2;
                            zVar = zVar3;
                            str9 = str18;
                            i2 = i3;
                            str6 = str17;
                            vVar = vVar2;
                            rVar2 = rVar6;
                            spanned = spanned2;
                            z8 = z34;
                            str4 = str11;
                            z6 = z40;
                            z3 = z29;
                            q0Var = q0Var2;
                            tVar = tVar2;
                            str5 = str14;
                            str3 = str19;
                            z2 = z31;
                            z5 = z33;
                            observableArrayList = observableArrayList3;
                        } else {
                            boolean z42 = z35;
                            boolean z43 = z32;
                            observableField = observableField3;
                            bool = bool2;
                            z7 = z43;
                            f0Var = f0Var2;
                            str = str12;
                            str7 = str13;
                            rVar = rVar7;
                            str8 = str15;
                            j6 = j2;
                            zVar = zVar3;
                            str9 = str18;
                            i2 = i3;
                            str6 = str17;
                            vVar = vVar2;
                            o0Var = o0VarW3;
                            rVar2 = rVar6;
                            spanned = spanned2;
                            z8 = z34;
                            str4 = str11;
                            z6 = z42;
                            z3 = z29;
                            z4 = z30;
                            q0Var = q0Var2;
                            tVar = tVar2;
                            str5 = str14;
                            str3 = str19;
                            z2 = z31;
                            str2 = str16;
                            z5 = z33;
                            observableArrayList = observableArrayList3;
                            iF = 0;
                        }
                    } else {
                        observableField2 = observableField4;
                        jVar = jVar3;
                    }
                    if ((j2 & 45097156608L) != 0) {
                        if (h0Var != null) {
                            observableField5 = h0Var.J;
                        } else {
                            observableField5 = null;
                        }
                        boolean z44 = z35;
                        R(31, observableField5);
                        if (observableField5 != null) {
                            num = (Integer) observableField5.e();
                        } else {
                            num = null;
                        }
                        String str29 = str16;
                        iF = androidx.databinding.z.F(num);
                        f0Var = f0Var2;
                        rVar = rVar7;
                        o0Var = o0VarW3;
                        z4 = z30;
                        str2 = str29;
                        boolean z45 = z32;
                        observableField = observableField3;
                        bool = bool2;
                        z7 = z45;
                        str = str12;
                        str7 = str13;
                        str8 = str15;
                        j6 = j2;
                        zVar = zVar3;
                        str9 = str18;
                        i2 = i3;
                        str6 = str17;
                        vVar = vVar2;
                        rVar2 = rVar6;
                        spanned = spanned2;
                        z8 = z34;
                        str4 = str11;
                        z6 = z44;
                        z3 = z29;
                        q0Var = q0Var2;
                        tVar = tVar2;
                        str5 = str14;
                        str3 = str19;
                        z2 = z31;
                        z5 = z33;
                        observableArrayList = observableArrayList3;
                    } else {
                        boolean z46 = z35;
                        boolean z47 = z32;
                        observableField = observableField3;
                        bool = bool2;
                        z7 = z47;
                        f0Var = f0Var2;
                        str = str12;
                        str7 = str13;
                        rVar = rVar7;
                        str8 = str15;
                        j6 = j2;
                        zVar = zVar3;
                        str9 = str18;
                        i2 = i3;
                        str6 = str17;
                        vVar = vVar2;
                        o0Var = o0VarW3;
                        rVar2 = rVar6;
                        spanned = spanned2;
                        z8 = z34;
                        str4 = str11;
                        z6 = z46;
                        z3 = z29;
                        z4 = z30;
                        q0Var = q0Var2;
                        tVar = tVar2;
                        str5 = str14;
                        str3 = str19;
                        z2 = z31;
                        str2 = str16;
                        z5 = z33;
                        observableArrayList = observableArrayList3;
                        iF = 0;
                    }
                } else {
                    zVar3 = zVar2;
                    observableArrayList3 = observableArrayList2;
                    observableField4 = null;
                }
                if ((j2 & j3) != 0) {
                    observableField2 = observableField4;
                    if (h0Var != null) {
                        observableBoolean5 = h0Var.K;
                    } else {
                        observableBoolean5 = null;
                    }
                    jVar = jVar3;
                    R(24, observableBoolean5);
                    if (observableBoolean5 != null) {
                    }
                    if ((j2 & 45097156608L) != 0) {
                        if (h0Var != null) {
                            observableField5 = h0Var.J;
                        } else {
                            observableField5 = null;
                        }
                        boolean z48 = z35;
                        R(31, observableField5);
                        if (observableField5 != null) {
                            num = (Integer) observableField5.e();
                        } else {
                            num = null;
                        }
                        String str210 = str16;
                        iF = androidx.databinding.z.F(num);
                        f0Var = f0Var2;
                        rVar = rVar7;
                        o0Var = o0VarW3;
                        z4 = z30;
                        str2 = str210;
                        boolean z49 = z32;
                        observableField = observableField3;
                        bool = bool2;
                        z7 = z49;
                        str = str12;
                        str7 = str13;
                        str8 = str15;
                        j6 = j2;
                        zVar = zVar3;
                        str9 = str18;
                        i2 = i3;
                        str6 = str17;
                        vVar = vVar2;
                        rVar2 = rVar6;
                        spanned = spanned2;
                        z8 = z34;
                        str4 = str11;
                        z6 = z48;
                        z3 = z29;
                        q0Var = q0Var2;
                        tVar = tVar2;
                        str5 = str14;
                        str3 = str19;
                        z2 = z31;
                        z5 = z33;
                        observableArrayList = observableArrayList3;
                    } else {
                        boolean z410 = z35;
                        boolean z411 = z32;
                        observableField = observableField3;
                        bool = bool2;
                        z7 = z411;
                        f0Var = f0Var2;
                        str = str12;
                        str7 = str13;
                        rVar = rVar7;
                        str8 = str15;
                        j6 = j2;
                        zVar = zVar3;
                        str9 = str18;
                        i2 = i3;
                        str6 = str17;
                        vVar = vVar2;
                        o0Var = o0VarW3;
                        rVar2 = rVar6;
                        spanned = spanned2;
                        z8 = z34;
                        str4 = str11;
                        z6 = z410;
                        z3 = z29;
                        z4 = z30;
                        q0Var = q0Var2;
                        tVar = tVar2;
                        str5 = str14;
                        str3 = str19;
                        z2 = z31;
                        str2 = str16;
                        z5 = z33;
                        observableArrayList = observableArrayList3;
                        iF = 0;
                    }
                } else {
                    observableField2 = observableField4;
                    jVar = jVar3;
                }
                if ((j2 & 45097156608L) != 0) {
                    if (h0Var != null) {
                        observableField5 = h0Var.J;
                    } else {
                        observableField5 = null;
                    }
                    boolean z412 = z35;
                    R(31, observableField5);
                    if (observableField5 != null) {
                        num = (Integer) observableField5.e();
                    } else {
                        num = null;
                    }
                    String str211 = str16;
                    iF = androidx.databinding.z.F(num);
                    f0Var = f0Var2;
                    rVar = rVar7;
                    o0Var = o0VarW3;
                    z4 = z30;
                    str2 = str211;
                    boolean z413 = z32;
                    observableField = observableField3;
                    bool = bool2;
                    z7 = z413;
                    str = str12;
                    str7 = str13;
                    str8 = str15;
                    j6 = j2;
                    zVar = zVar3;
                    str9 = str18;
                    i2 = i3;
                    str6 = str17;
                    vVar = vVar2;
                    rVar2 = rVar6;
                    spanned = spanned2;
                    z8 = z34;
                    str4 = str11;
                    z6 = z412;
                    z3 = z29;
                    q0Var = q0Var2;
                    tVar = tVar2;
                    str5 = str14;
                    str3 = str19;
                    z2 = z31;
                    z5 = z33;
                    observableArrayList = observableArrayList3;
                } else {
                    boolean z414 = z35;
                    boolean z415 = z32;
                    observableField = observableField3;
                    bool = bool2;
                    z7 = z415;
                    f0Var = f0Var2;
                    str = str12;
                    str7 = str13;
                    rVar = rVar7;
                    str8 = str15;
                    j6 = j2;
                    zVar = zVar3;
                    str9 = str18;
                    i2 = i3;
                    str6 = str17;
                    vVar = vVar2;
                    o0Var = o0VarW3;
                    rVar2 = rVar6;
                    spanned = spanned2;
                    z8 = z34;
                    str4 = str11;
                    z6 = z414;
                    z3 = z29;
                    z4 = z30;
                    q0Var = q0Var2;
                    tVar = tVar2;
                    str5 = str14;
                    str3 = str19;
                    z2 = z31;
                    str2 = str16;
                    z5 = z33;
                    observableArrayList = observableArrayList3;
                    iF = 0;
                }
            } else {
                z = true;
            }
            z31 = false;
            if ((j2 & 42949672960L) != 0) {
                j4 = 42958061568L;
                q0Var2 = null;
                vVar2 = null;
            } else {
                j4 = 42958061568L;
                q0Var2 = null;
                vVar2 = null;
            }
            j9 = j2 & 43092279296L;
            if (j9 != 0) {
                if (h0Var != null) {
                    o0VarW3 = h0Var.W3();
                } else {
                    o0VarW3 = null;
                }
                j5 = 42951770112L;
                if (o0VarW3 != null) {
                    str26 = o0VarW3.f55962h;
                } else {
                    str26 = null;
                }
                if (str26 != null) {
                    zIsEmpty = str26.isEmpty();
                } else {
                    zIsEmpty = false;
                }
                z32 = !zIsEmpty;
                if (j9 != 0) {
                    if (zIsEmpty) {
                        j2 |= 8796093022208L;
                    } else {
                        j2 |= 4398046511104L;
                    }
                }
            } else {
                j5 = 42951770112L;
                z32 = false;
                o0VarW3 = null;
            }
            if ((j2 & 47782762753L) != 0) {
                if (h0Var != null) {
                    lazy = h0Var.A2;
                } else {
                    lazy = null;
                }
                if (lazy != null) {
                    tVar3 = (in.swiggy.android.menu.header.t) lazy.getF87262a();
                } else {
                    tVar3 = null;
                }
                if ((j2 & 42949672961L) == 0) {
                    str22 = null;
                } else {
                    if (tVar3 != null) {
                        observableField14 = tVar3.t;
                    } else {
                        observableField14 = null;
                    }
                    R(0, observableField14);
                    if (observableField14 != null) {
                        str22 = (String) observableField14.e();
                    } else {
                        str22 = null;
                    }
                }
                if ((j2 & 42949673216L) != 0) {
                    if (tVar3 != null) {
                        observableField8 = tVar3.f56004k;
                    } else {
                        observableField8 = null;
                    }
                    R(8, observableField8);
                    if (observableField8 != null) {
                    }
                    j10 = j2 & 42949804032L;
                    if (j10 != 0) {
                        if (tVar3 != null) {
                            z36 = tVar3.o;
                        } else {
                            z36 = false;
                        }
                        if (j10 != 0) {
                            if (z36) {
                                j14 = 137438953472L;
                            } else {
                                j14 = 68719476736L;
                            }
                            j2 |= j14;
                        }
                    } else {
                        z36 = false;
                    }
                    j11 = j2;
                    if ((j2 & 42949675008L) == 0) {
                        str24 = null;
                    } else {
                        if (tVar3 != null) {
                            observableField13 = tVar3.x;
                        } else {
                            observableField13 = null;
                        }
                        R(11, observableField13);
                        if (observableField13 != null) {
                            str24 = (String) observableField13.e();
                        } else {
                            str24 = null;
                        }
                    }
                    if ((j11 & 42949677056L) != 0) {
                        if (tVar3 != null) {
                            observableField12 = tVar3.p;
                        } else {
                            observableField12 = null;
                        }
                        str13 = str24;
                        R(12, observableField12);
                        if (observableField12 != null) {
                        }
                        if ((j11 & 42949738496L) != 0) {
                            if (tVar3 != null) {
                                observableField11 = tVar3.r;
                            } else {
                                observableField11 = null;
                            }
                            spanned2 = spanned3;
                            R(16, observableField11);
                            if (observableField11 != null) {
                            }
                            j12 = j11 & 42950721792L;
                            bool2 = bool3;
                            if (j12 != 0) {
                                if (tVar3 != null) {
                                    observableBoolean6 = tVar3.v;
                                } else {
                                    observableBoolean6 = null;
                                }
                                R(20, observableBoolean6);
                                if (observableBoolean6 != null) {
                                    z38 = observableBoolean6.b;
                                } else {
                                    z38 = false;
                                }
                                if (j12 != 0) {
                                    if (z38) {
                                        j11 |= 562949953421312L;
                                    } else {
                                        j11 |= 281474976710656L;
                                    }
                                }
                                long j113 = j11;
                                z37 = z38;
                                j13 = j113;
                            } else {
                                j13 = j11;
                                z37 = false;
                            }
                            if ((j13 & 42949672960L) != 0) {
                                rVar8 = null;
                                rVar9 = null;
                            } else {
                                rVar8 = null;
                                rVar9 = null;
                            }
                            if ((j13 & 43486543872L) != 0) {
                                rVar6 = rVar8;
                                if (tVar3 != null) {
                                    observableField10 = tVar3.s;
                                } else {
                                    observableField10 = null;
                                }
                                rVar7 = rVar9;
                                R(29, observableField10);
                                if (observableField10 != null) {
                                }
                                if ((j13 & 47244640256L) != 0) {
                                    if (tVar3 != null) {
                                        observableField9 = tVar3.f56003j;
                                    } else {
                                        observableField9 = null;
                                    }
                                    str15 = str25;
                                    R(32, observableField9);
                                    if (observableField9 != null) {
                                        boolean z3115 = z36;
                                        str11 = (String) observableField9.e();
                                        j2 = j13;
                                        z34 = z37;
                                        str14 = str23;
                                        str12 = str22;
                                        tVar2 = tVar3;
                                        observableField3 = observableField8;
                                        z33 = z3115;
                                    }
                                } else {
                                    str15 = str25;
                                }
                                j2 = j13;
                                z34 = z37;
                                str14 = str23;
                                str12 = str22;
                                tVar2 = tVar3;
                                observableField3 = observableField8;
                                z33 = z36;
                                str11 = null;
                            } else {
                                rVar6 = rVar8;
                                rVar7 = rVar9;
                            }
                            if ((j13 & 47244640256L) != 0) {
                                if (tVar3 != null) {
                                    observableField9 = tVar3.f56003j;
                                } else {
                                    observableField9 = null;
                                }
                                str15 = str25;
                                R(32, observableField9);
                                if (observableField9 != null) {
                                    boolean z3116 = z36;
                                    str11 = (String) observableField9.e();
                                    j2 = j13;
                                    z34 = z37;
                                    str14 = str23;
                                    str12 = str22;
                                    tVar2 = tVar3;
                                    observableField3 = observableField8;
                                    z33 = z3116;
                                }
                            } else {
                                str15 = str25;
                            }
                            j2 = j13;
                            z34 = z37;
                            str14 = str23;
                            str12 = str22;
                            tVar2 = tVar3;
                            observableField3 = observableField8;
                            z33 = z36;
                            str11 = null;
                        } else {
                            spanned2 = spanned3;
                        }
                        j12 = j11 & 42950721792L;
                        bool2 = bool3;
                        if (j12 != 0) {
                            if (tVar3 != null) {
                                observableBoolean6 = tVar3.v;
                            } else {
                                observableBoolean6 = null;
                            }
                            R(20, observableBoolean6);
                            if (observableBoolean6 != null) {
                                z38 = observableBoolean6.b;
                            } else {
                                z38 = false;
                            }
                            if (j12 != 0) {
                                if (z38) {
                                    j11 |= 562949953421312L;
                                } else {
                                    j11 |= 281474976710656L;
                                }
                            }
                            long j114 = j11;
                            z37 = z38;
                            j13 = j114;
                        } else {
                            j13 = j11;
                            z37 = false;
                        }
                        if ((j13 & 42949672960L) != 0) {
                            rVar8 = null;
                            rVar9 = null;
                        } else {
                            rVar8 = null;
                            rVar9 = null;
                        }
                        if ((j13 & 43486543872L) != 0) {
                            rVar6 = rVar8;
                            if (tVar3 != null) {
                                observableField10 = tVar3.s;
                            } else {
                                observableField10 = null;
                            }
                            rVar7 = rVar9;
                            R(29, observableField10);
                            if (observableField10 != null) {
                            }
                            if ((j13 & 47244640256L) != 0) {
                                if (tVar3 != null) {
                                    observableField9 = tVar3.f56003j;
                                } else {
                                    observableField9 = null;
                                }
                                str15 = str25;
                                R(32, observableField9);
                                if (observableField9 != null) {
                                    boolean z3117 = z36;
                                    str11 = (String) observableField9.e();
                                    j2 = j13;
                                    z34 = z37;
                                    str14 = str23;
                                    str12 = str22;
                                    tVar2 = tVar3;
                                    observableField3 = observableField8;
                                    z33 = z3117;
                                }
                            } else {
                                str15 = str25;
                            }
                            j2 = j13;
                            z34 = z37;
                            str14 = str23;
                            str12 = str22;
                            tVar2 = tVar3;
                            observableField3 = observableField8;
                            z33 = z36;
                            str11 = null;
                        } else {
                            rVar6 = rVar8;
                            rVar7 = rVar9;
                        }
                        if ((j13 & 47244640256L) != 0) {
                            if (tVar3 != null) {
                                observableField9 = tVar3.f56003j;
                            } else {
                                observableField9 = null;
                            }
                            str15 = str25;
                            R(32, observableField9);
                            if (observableField9 != null) {
                                boolean z3118 = z36;
                                str11 = (String) observableField9.e();
                                j2 = j13;
                                z34 = z37;
                                str14 = str23;
                                str12 = str22;
                                tVar2 = tVar3;
                                observableField3 = observableField8;
                                z33 = z3118;
                            }
                        } else {
                            str15 = str25;
                        }
                        j2 = j13;
                        z34 = z37;
                        str14 = str23;
                        str12 = str22;
                        tVar2 = tVar3;
                        observableField3 = observableField8;
                        z33 = z36;
                        str11 = null;
                    } else {
                        str13 = str24;
                    }
                    if ((j11 & 42949738496L) != 0) {
                        if (tVar3 != null) {
                            observableField11 = tVar3.r;
                        } else {
                            observableField11 = null;
                        }
                        spanned2 = spanned3;
                        R(16, observableField11);
                        if (observableField11 != null) {
                        }
                        j12 = j11 & 42950721792L;
                        bool2 = bool3;
                        if (j12 != 0) {
                            if (tVar3 != null) {
                                observableBoolean6 = tVar3.v;
                            } else {
                                observableBoolean6 = null;
                            }
                            R(20, observableBoolean6);
                            if (observableBoolean6 != null) {
                                z38 = observableBoolean6.b;
                            } else {
                                z38 = false;
                            }
                            if (j12 != 0) {
                                if (z38) {
                                    j11 |= 562949953421312L;
                                } else {
                                    j11 |= 281474976710656L;
                                }
                            }
                            long j115 = j11;
                            z37 = z38;
                            j13 = j115;
                        } else {
                            j13 = j11;
                            z37 = false;
                        }
                        if ((j13 & 42949672960L) != 0) {
                            rVar8 = null;
                            rVar9 = null;
                        } else {
                            rVar8 = null;
                            rVar9 = null;
                        }
                        if ((j13 & 43486543872L) != 0) {
                            rVar6 = rVar8;
                            if (tVar3 != null) {
                                observableField10 = tVar3.s;
                            } else {
                                observableField10 = null;
                            }
                            rVar7 = rVar9;
                            R(29, observableField10);
                            if (observableField10 != null) {
                            }
                            if ((j13 & 47244640256L) != 0) {
                                if (tVar3 != null) {
                                    observableField9 = tVar3.f56003j;
                                } else {
                                    observableField9 = null;
                                }
                                str15 = str25;
                                R(32, observableField9);
                                if (observableField9 != null) {
                                    boolean z3119 = z36;
                                    str11 = (String) observableField9.e();
                                    j2 = j13;
                                    z34 = z37;
                                    str14 = str23;
                                    str12 = str22;
                                    tVar2 = tVar3;
                                    observableField3 = observableField8;
                                    z33 = z3119;
                                }
                            } else {
                                str15 = str25;
                            }
                            j2 = j13;
                            z34 = z37;
                            str14 = str23;
                            str12 = str22;
                            tVar2 = tVar3;
                            observableField3 = observableField8;
                            z33 = z36;
                            str11 = null;
                        } else {
                            rVar6 = rVar8;
                            rVar7 = rVar9;
                        }
                        if ((j13 & 47244640256L) != 0) {
                            if (tVar3 != null) {
                                observableField9 = tVar3.f56003j;
                            } else {
                                observableField9 = null;
                            }
                            str15 = str25;
                            R(32, observableField9);
                            if (observableField9 != null) {
                                boolean z31110 = z36;
                                str11 = (String) observableField9.e();
                                j2 = j13;
                                z34 = z37;
                                str14 = str23;
                                str12 = str22;
                                tVar2 = tVar3;
                                observableField3 = observableField8;
                                z33 = z31110;
                            }
                        } else {
                            str15 = str25;
                        }
                        j2 = j13;
                        z34 = z37;
                        str14 = str23;
                        str12 = str22;
                        tVar2 = tVar3;
                        observableField3 = observableField8;
                        z33 = z36;
                        str11 = null;
                    } else {
                        spanned2 = spanned3;
                    }
                    j12 = j11 & 42950721792L;
                    bool2 = bool3;
                    if (j12 != 0) {
                        if (tVar3 != null) {
                            observableBoolean6 = tVar3.v;
                        } else {
                            observableBoolean6 = null;
                        }
                        R(20, observableBoolean6);
                        if (observableBoolean6 != null) {
                            z38 = observableBoolean6.b;
                        } else {
                            z38 = false;
                        }
                        if (j12 != 0) {
                            if (z38) {
                                j11 |= 562949953421312L;
                            } else {
                                j11 |= 281474976710656L;
                            }
                        }
                        long j116 = j11;
                        z37 = z38;
                        j13 = j116;
                    } else {
                        j13 = j11;
                        z37 = false;
                    }
                    if ((j13 & 42949672960L) != 0) {
                        rVar8 = null;
                        rVar9 = null;
                    } else {
                        rVar8 = null;
                        rVar9 = null;
                    }
                    if ((j13 & 43486543872L) != 0) {
                        rVar6 = rVar8;
                        if (tVar3 != null) {
                            observableField10 = tVar3.s;
                        } else {
                            observableField10 = null;
                        }
                        rVar7 = rVar9;
                        R(29, observableField10);
                        if (observableField10 != null) {
                        }
                        if ((j13 & 47244640256L) != 0) {
                            if (tVar3 != null) {
                                observableField9 = tVar3.f56003j;
                            } else {
                                observableField9 = null;
                            }
                            str15 = str25;
                            R(32, observableField9);
                            if (observableField9 != null) {
                                boolean z31111 = z36;
                                str11 = (String) observableField9.e();
                                j2 = j13;
                                z34 = z37;
                                str14 = str23;
                                str12 = str22;
                                tVar2 = tVar3;
                                observableField3 = observableField8;
                                z33 = z31111;
                            }
                        } else {
                            str15 = str25;
                        }
                        j2 = j13;
                        z34 = z37;
                        str14 = str23;
                        str12 = str22;
                        tVar2 = tVar3;
                        observableField3 = observableField8;
                        z33 = z36;
                        str11 = null;
                    } else {
                        rVar6 = rVar8;
                        rVar7 = rVar9;
                    }
                    if ((j13 & 47244640256L) != 0) {
                        if (tVar3 != null) {
                            observableField9 = tVar3.f56003j;
                        } else {
                            observableField9 = null;
                        }
                        str15 = str25;
                        R(32, observableField9);
                        if (observableField9 != null) {
                            boolean z31112 = z36;
                            str11 = (String) observableField9.e();
                            j2 = j13;
                            z34 = z37;
                            str14 = str23;
                            str12 = str22;
                            tVar2 = tVar3;
                            observableField3 = observableField8;
                            z33 = z31112;
                        }
                    } else {
                        str15 = str25;
                    }
                    j2 = j13;
                    z34 = z37;
                    str14 = str23;
                    str12 = str22;
                    tVar2 = tVar3;
                    observableField3 = observableField8;
                    z33 = z36;
                    str11 = null;
                } else {
                    observableField8 = null;
                }
                j10 = j2 & 42949804032L;
                if (j10 != 0) {
                    if (tVar3 != null) {
                        z36 = tVar3.o;
                    } else {
                        z36 = false;
                    }
                    if (j10 != 0) {
                        if (z36) {
                            j14 = 137438953472L;
                        } else {
                            j14 = 68719476736L;
                        }
                        j2 |= j14;
                    }
                } else {
                    z36 = false;
                }
                j11 = j2;
                if ((j2 & 42949675008L) == 0) {
                    str24 = null;
                } else {
                    if (tVar3 != null) {
                        observableField13 = tVar3.x;
                    } else {
                        observableField13 = null;
                    }
                    R(11, observableField13);
                    if (observableField13 != null) {
                        str24 = (String) observableField13.e();
                    } else {
                        str24 = null;
                    }
                }
                if ((j11 & 42949677056L) != 0) {
                    if (tVar3 != null) {
                        observableField12 = tVar3.p;
                    } else {
                        observableField12 = null;
                    }
                    str13 = str24;
                    R(12, observableField12);
                    if (observableField12 != null) {
                    }
                    if ((j11 & 42949738496L) != 0) {
                        if (tVar3 != null) {
                            observableField11 = tVar3.r;
                        } else {
                            observableField11 = null;
                        }
                        spanned2 = spanned3;
                        R(16, observableField11);
                        if (observableField11 != null) {
                        }
                        j12 = j11 & 42950721792L;
                        bool2 = bool3;
                        if (j12 != 0) {
                            if (tVar3 != null) {
                                observableBoolean6 = tVar3.v;
                            } else {
                                observableBoolean6 = null;
                            }
                            R(20, observableBoolean6);
                            if (observableBoolean6 != null) {
                                z38 = observableBoolean6.b;
                            } else {
                                z38 = false;
                            }
                            if (j12 != 0) {
                                if (z38) {
                                    j11 |= 562949953421312L;
                                } else {
                                    j11 |= 281474976710656L;
                                }
                            }
                            long j117 = j11;
                            z37 = z38;
                            j13 = j117;
                        } else {
                            j13 = j11;
                            z37 = false;
                        }
                        if ((j13 & 42949672960L) != 0) {
                            rVar8 = null;
                            rVar9 = null;
                        } else {
                            rVar8 = null;
                            rVar9 = null;
                        }
                        if ((j13 & 43486543872L) != 0) {
                            rVar6 = rVar8;
                            if (tVar3 != null) {
                                observableField10 = tVar3.s;
                            } else {
                                observableField10 = null;
                            }
                            rVar7 = rVar9;
                            R(29, observableField10);
                            if (observableField10 != null) {
                            }
                            if ((j13 & 47244640256L) != 0) {
                                if (tVar3 != null) {
                                    observableField9 = tVar3.f56003j;
                                } else {
                                    observableField9 = null;
                                }
                                str15 = str25;
                                R(32, observableField9);
                                if (observableField9 != null) {
                                    boolean z31113 = z36;
                                    str11 = (String) observableField9.e();
                                    j2 = j13;
                                    z34 = z37;
                                    str14 = str23;
                                    str12 = str22;
                                    tVar2 = tVar3;
                                    observableField3 = observableField8;
                                    z33 = z31113;
                                }
                            } else {
                                str15 = str25;
                            }
                            j2 = j13;
                            z34 = z37;
                            str14 = str23;
                            str12 = str22;
                            tVar2 = tVar3;
                            observableField3 = observableField8;
                            z33 = z36;
                            str11 = null;
                        } else {
                            rVar6 = rVar8;
                            rVar7 = rVar9;
                        }
                        if ((j13 & 47244640256L) != 0) {
                            if (tVar3 != null) {
                                observableField9 = tVar3.f56003j;
                            } else {
                                observableField9 = null;
                            }
                            str15 = str25;
                            R(32, observableField9);
                            if (observableField9 != null) {
                                boolean z31114 = z36;
                                str11 = (String) observableField9.e();
                                j2 = j13;
                                z34 = z37;
                                str14 = str23;
                                str12 = str22;
                                tVar2 = tVar3;
                                observableField3 = observableField8;
                                z33 = z31114;
                            }
                        } else {
                            str15 = str25;
                        }
                        j2 = j13;
                        z34 = z37;
                        str14 = str23;
                        str12 = str22;
                        tVar2 = tVar3;
                        observableField3 = observableField8;
                        z33 = z36;
                        str11 = null;
                    } else {
                        spanned2 = spanned3;
                    }
                    j12 = j11 & 42950721792L;
                    bool2 = bool3;
                    if (j12 != 0) {
                        if (tVar3 != null) {
                            observableBoolean6 = tVar3.v;
                        } else {
                            observableBoolean6 = null;
                        }
                        R(20, observableBoolean6);
                        if (observableBoolean6 != null) {
                            z38 = observableBoolean6.b;
                        } else {
                            z38 = false;
                        }
                        if (j12 != 0) {
                            if (z38) {
                                j11 |= 562949953421312L;
                            } else {
                                j11 |= 281474976710656L;
                            }
                        }
                        long j118 = j11;
                        z37 = z38;
                        j13 = j118;
                    } else {
                        j13 = j11;
                        z37 = false;
                    }
                    if ((j13 & 42949672960L) != 0) {
                        rVar8 = null;
                        rVar9 = null;
                    } else {
                        rVar8 = null;
                        rVar9 = null;
                    }
                    if ((j13 & 43486543872L) != 0) {
                        rVar6 = rVar8;
                        if (tVar3 != null) {
                            observableField10 = tVar3.s;
                        } else {
                            observableField10 = null;
                        }
                        rVar7 = rVar9;
                        R(29, observableField10);
                        if (observableField10 != null) {
                        }
                        if ((j13 & 47244640256L) != 0) {
                            if (tVar3 != null) {
                                observableField9 = tVar3.f56003j;
                            } else {
                                observableField9 = null;
                            }
                            str15 = str25;
                            R(32, observableField9);
                            if (observableField9 != null) {
                                boolean z31115 = z36;
                                str11 = (String) observableField9.e();
                                j2 = j13;
                                z34 = z37;
                                str14 = str23;
                                str12 = str22;
                                tVar2 = tVar3;
                                observableField3 = observableField8;
                                z33 = z31115;
                            }
                        } else {
                            str15 = str25;
                        }
                        j2 = j13;
                        z34 = z37;
                        str14 = str23;
                        str12 = str22;
                        tVar2 = tVar3;
                        observableField3 = observableField8;
                        z33 = z36;
                        str11 = null;
                    } else {
                        rVar6 = rVar8;
                        rVar7 = rVar9;
                    }
                    if ((j13 & 47244640256L) != 0) {
                        if (tVar3 != null) {
                            observableField9 = tVar3.f56003j;
                        } else {
                            observableField9 = null;
                        }
                        str15 = str25;
                        R(32, observableField9);
                        if (observableField9 != null) {
                            boolean z31116 = z36;
                            str11 = (String) observableField9.e();
                            j2 = j13;
                            z34 = z37;
                            str14 = str23;
                            str12 = str22;
                            tVar2 = tVar3;
                            observableField3 = observableField8;
                            z33 = z31116;
                        }
                    } else {
                        str15 = str25;
                    }
                    j2 = j13;
                    z34 = z37;
                    str14 = str23;
                    str12 = str22;
                    tVar2 = tVar3;
                    observableField3 = observableField8;
                    z33 = z36;
                    str11 = null;
                } else {
                    str13 = str24;
                }
                if ((j11 & 42949738496L) != 0) {
                    if (tVar3 != null) {
                        observableField11 = tVar3.r;
                    } else {
                        observableField11 = null;
                    }
                    spanned2 = spanned3;
                    R(16, observableField11);
                    if (observableField11 != null) {
                    }
                    j12 = j11 & 42950721792L;
                    bool2 = bool3;
                    if (j12 != 0) {
                        if (tVar3 != null) {
                            observableBoolean6 = tVar3.v;
                        } else {
                            observableBoolean6 = null;
                        }
                        R(20, observableBoolean6);
                        if (observableBoolean6 != null) {
                            z38 = observableBoolean6.b;
                        } else {
                            z38 = false;
                        }
                        if (j12 != 0) {
                            if (z38) {
                                j11 |= 562949953421312L;
                            } else {
                                j11 |= 281474976710656L;
                            }
                        }
                        long j119 = j11;
                        z37 = z38;
                        j13 = j119;
                    } else {
                        j13 = j11;
                        z37 = false;
                    }
                    if ((j13 & 42949672960L) != 0) {
                        rVar8 = null;
                        rVar9 = null;
                    } else {
                        rVar8 = null;
                        rVar9 = null;
                    }
                    if ((j13 & 43486543872L) != 0) {
                        rVar6 = rVar8;
                        if (tVar3 != null) {
                            observableField10 = tVar3.s;
                        } else {
                            observableField10 = null;
                        }
                        rVar7 = rVar9;
                        R(29, observableField10);
                        if (observableField10 != null) {
                        }
                        if ((j13 & 47244640256L) != 0) {
                            if (tVar3 != null) {
                                observableField9 = tVar3.f56003j;
                            } else {
                                observableField9 = null;
                            }
                            str15 = str25;
                            R(32, observableField9);
                            if (observableField9 != null) {
                                boolean z31117 = z36;
                                str11 = (String) observableField9.e();
                                j2 = j13;
                                z34 = z37;
                                str14 = str23;
                                str12 = str22;
                                tVar2 = tVar3;
                                observableField3 = observableField8;
                                z33 = z31117;
                            }
                        } else {
                            str15 = str25;
                        }
                        j2 = j13;
                        z34 = z37;
                        str14 = str23;
                        str12 = str22;
                        tVar2 = tVar3;
                        observableField3 = observableField8;
                        z33 = z36;
                        str11 = null;
                    } else {
                        rVar6 = rVar8;
                        rVar7 = rVar9;
                    }
                    if ((j13 & 47244640256L) != 0) {
                        if (tVar3 != null) {
                            observableField9 = tVar3.f56003j;
                        } else {
                            observableField9 = null;
                        }
                        str15 = str25;
                        R(32, observableField9);
                        if (observableField9 != null) {
                            boolean z31118 = z36;
                            str11 = (String) observableField9.e();
                            j2 = j13;
                            z34 = z37;
                            str14 = str23;
                            str12 = str22;
                            tVar2 = tVar3;
                            observableField3 = observableField8;
                            z33 = z31118;
                        }
                    } else {
                        str15 = str25;
                    }
                    j2 = j13;
                    z34 = z37;
                    str14 = str23;
                    str12 = str22;
                    tVar2 = tVar3;
                    observableField3 = observableField8;
                    z33 = z36;
                    str11 = null;
                } else {
                    spanned2 = spanned3;
                }
                j12 = j11 & 42950721792L;
                bool2 = bool3;
                if (j12 != 0) {
                    if (tVar3 != null) {
                        observableBoolean6 = tVar3.v;
                    } else {
                        observableBoolean6 = null;
                    }
                    R(20, observableBoolean6);
                    if (observableBoolean6 != null) {
                        z38 = observableBoolean6.b;
                    } else {
                        z38 = false;
                    }
                    if (j12 != 0) {
                        if (z38) {
                            j11 |= 562949953421312L;
                        } else {
                            j11 |= 281474976710656L;
                        }
                    }
                    long j1110 = j11;
                    z37 = z38;
                    j13 = j1110;
                } else {
                    j13 = j11;
                    z37 = false;
                }
                if ((j13 & 42949672960L) != 0) {
                    rVar8 = null;
                    rVar9 = null;
                } else {
                    rVar8 = null;
                    rVar9 = null;
                }
                if ((j13 & 43486543872L) != 0) {
                    rVar6 = rVar8;
                    if (tVar3 != null) {
                        observableField10 = tVar3.s;
                    } else {
                        observableField10 = null;
                    }
                    rVar7 = rVar9;
                    R(29, observableField10);
                    if (observableField10 != null) {
                    }
                    if ((j13 & 47244640256L) != 0) {
                        if (tVar3 != null) {
                            observableField9 = tVar3.f56003j;
                        } else {
                            observableField9 = null;
                        }
                        str15 = str25;
                        R(32, observableField9);
                        if (observableField9 != null) {
                            boolean z31119 = z36;
                            str11 = (String) observableField9.e();
                            j2 = j13;
                            z34 = z37;
                            str14 = str23;
                            str12 = str22;
                            tVar2 = tVar3;
                            observableField3 = observableField8;
                            z33 = z31119;
                        }
                    } else {
                        str15 = str25;
                    }
                    j2 = j13;
                    z34 = z37;
                    str14 = str23;
                    str12 = str22;
                    tVar2 = tVar3;
                    observableField3 = observableField8;
                    z33 = z36;
                    str11 = null;
                } else {
                    rVar6 = rVar8;
                    rVar7 = rVar9;
                }
                if ((j13 & 47244640256L) != 0) {
                    if (tVar3 != null) {
                        observableField9 = tVar3.f56003j;
                    } else {
                        observableField9 = null;
                    }
                    str15 = str25;
                    R(32, observableField9);
                    if (observableField9 != null) {
                        boolean z311110 = z36;
                        str11 = (String) observableField9.e();
                        j2 = j13;
                        z34 = z37;
                        str14 = str23;
                        str12 = str22;
                        tVar2 = tVar3;
                        observableField3 = observableField8;
                        z33 = z311110;
                    }
                } else {
                    str15 = str25;
                }
                j2 = j13;
                z34 = z37;
                str14 = str23;
                str12 = str22;
                tVar2 = tVar3;
                observableField3 = observableField8;
                z33 = z36;
                str11 = null;
            } else {
                str11 = null;
                z33 = false;
                observableField3 = null;
                tVar2 = null;
                str12 = null;
                str13 = null;
                str14 = null;
                rVar6 = null;
                spanned2 = null;
                bool2 = null;
                z34 = false;
                rVar7 = null;
                str15 = null;
            }
            if ((j2 & 42951787072L) != 0) {
                if (h0Var != null) {
                    a0VarV3 = h0Var.V3();
                } else {
                    a0VarV3 = null;
                }
                if ((j2 & 42949673472L) != 0) {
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
                if ((j2 & 42949673024L) != 0) {
                    if (a0VarV3 != null) {
                        observableField7 = a0VarV3.f55831m;
                    } else {
                        observableField7 = null;
                    }
                    observableArrayList5 = observableArrayList4;
                    R(6, observableField7);
                    if (observableField7 != null) {
                    }
                    if ((j2 & 42949689344L) != 0) {
                        if (a0VarV3 != null) {
                            observableInt = a0VarV3.n;
                        } else {
                            observableInt = null;
                        }
                        str18 = str20;
                        R(14, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (a0VarV3 != null) {
                                observableField6 = a0VarV3.p;
                            } else {
                                observableField6 = null;
                            }
                            R(21, observableField6);
                            if (observableField6 != null) {
                                str21 = (String) observableField6.e();
                            } else {
                                str21 = null;
                            }
                            str19 = str21;
                            string = this.z.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str19);
                        } else {
                            string = null;
                            str19 = null;
                        }
                        if ((j2 & 42949672960L) != 0) {
                            str16 = string;
                            observableArrayList2 = observableArrayList5;
                            zVar2 = null;
                            str17 = null;
                        } else {
                            str16 = string;
                            observableArrayList2 = observableArrayList5;
                            zVar2 = null;
                            str17 = null;
                        }
                    } else {
                        str18 = str20;
                    }
                    if ((j2 & j5) != 0) {
                        if (a0VarV3 != null) {
                            observableField6 = a0VarV3.p;
                        } else {
                            observableField6 = null;
                        }
                        R(21, observableField6);
                        if (observableField6 != null) {
                            str21 = (String) observableField6.e();
                        } else {
                            str21 = null;
                        }
                        str19 = str21;
                        string = this.z.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str19);
                    } else {
                        string = null;
                        str19 = null;
                    }
                    if ((j2 & 42949672960L) != 0) {
                        str16 = string;
                        observableArrayList2 = observableArrayList5;
                        zVar2 = null;
                        str17 = null;
                    } else {
                        str16 = string;
                        observableArrayList2 = observableArrayList5;
                        zVar2 = null;
                        str17 = null;
                    }
                } else {
                    observableArrayList5 = observableArrayList4;
                }
                if ((j2 & 42949689344L) != 0) {
                    if (a0VarV3 != null) {
                        observableInt = a0VarV3.n;
                    } else {
                        observableInt = null;
                    }
                    str18 = str20;
                    R(14, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j2 & j5) != 0) {
                        if (a0VarV3 != null) {
                            observableField6 = a0VarV3.p;
                        } else {
                            observableField6 = null;
                        }
                        R(21, observableField6);
                        if (observableField6 != null) {
                            str21 = (String) observableField6.e();
                        } else {
                            str21 = null;
                        }
                        str19 = str21;
                        string = this.z.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str19);
                    } else {
                        string = null;
                        str19 = null;
                    }
                    if ((j2 & 42949672960L) != 0) {
                        str16 = string;
                        observableArrayList2 = observableArrayList5;
                        zVar2 = null;
                        str17 = null;
                    } else {
                        str16 = string;
                        observableArrayList2 = observableArrayList5;
                        zVar2 = null;
                        str17 = null;
                    }
                } else {
                    str18 = str20;
                }
                if ((j2 & j5) != 0) {
                    if (a0VarV3 != null) {
                        observableField6 = a0VarV3.p;
                    } else {
                        observableField6 = null;
                    }
                    R(21, observableField6);
                    if (observableField6 != null) {
                        str21 = (String) observableField6.e();
                    } else {
                        str21 = null;
                    }
                    str19 = str21;
                    string = this.z.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str19);
                } else {
                    string = null;
                    str19 = null;
                }
                if ((j2 & 42949672960L) != 0) {
                    str16 = string;
                    observableArrayList2 = observableArrayList5;
                    zVar2 = null;
                    str17 = null;
                } else {
                    str16 = string;
                    observableArrayList2 = observableArrayList5;
                    zVar2 = null;
                    str17 = null;
                }
            } else {
                j2 = j2;
                str11 = str11;
                z31 = z31;
                zVar2 = null;
                observableArrayList2 = null;
                str16 = null;
                str17 = null;
                str18 = null;
                i3 = 0;
                str19 = null;
            }
            if ((j2 & j4) != 0) {
                zVar3 = zVar2;
                if (h0Var != null) {
                    observableField4 = h0Var.a2;
                } else {
                    observableField4 = null;
                }
                observableArrayList3 = observableArrayList2;
                R(23, observableField4);
                if (observableField4 != null) {
                }
                if ((j2 & j3) != 0) {
                    observableField2 = observableField4;
                    if (h0Var != null) {
                        observableBoolean5 = h0Var.K;
                    } else {
                        observableBoolean5 = null;
                    }
                    jVar = jVar3;
                    R(24, observableBoolean5);
                    if (observableBoolean5 != null) {
                    }
                    if ((j2 & 45097156608L) != 0) {
                        if (h0Var != null) {
                            observableField5 = h0Var.J;
                        } else {
                            observableField5 = null;
                        }
                        boolean z416 = z35;
                        R(31, observableField5);
                        if (observableField5 != null) {
                            num = (Integer) observableField5.e();
                        } else {
                            num = null;
                        }
                        String str212 = str16;
                        iF = androidx.databinding.z.F(num);
                        f0Var = f0Var2;
                        rVar = rVar7;
                        o0Var = o0VarW3;
                        z4 = z30;
                        str2 = str212;
                        boolean z417 = z32;
                        observableField = observableField3;
                        bool = bool2;
                        z7 = z417;
                        str = str12;
                        str7 = str13;
                        str8 = str15;
                        j6 = j2;
                        zVar = zVar3;
                        str9 = str18;
                        i2 = i3;
                        str6 = str17;
                        vVar = vVar2;
                        rVar2 = rVar6;
                        spanned = spanned2;
                        z8 = z34;
                        str4 = str11;
                        z6 = z416;
                        z3 = z29;
                        q0Var = q0Var2;
                        tVar = tVar2;
                        str5 = str14;
                        str3 = str19;
                        z2 = z31;
                        z5 = z33;
                        observableArrayList = observableArrayList3;
                    } else {
                        boolean z418 = z35;
                        boolean z419 = z32;
                        observableField = observableField3;
                        bool = bool2;
                        z7 = z419;
                        f0Var = f0Var2;
                        str = str12;
                        str7 = str13;
                        rVar = rVar7;
                        str8 = str15;
                        j6 = j2;
                        zVar = zVar3;
                        str9 = str18;
                        i2 = i3;
                        str6 = str17;
                        vVar = vVar2;
                        o0Var = o0VarW3;
                        rVar2 = rVar6;
                        spanned = spanned2;
                        z8 = z34;
                        str4 = str11;
                        z6 = z418;
                        z3 = z29;
                        z4 = z30;
                        q0Var = q0Var2;
                        tVar = tVar2;
                        str5 = str14;
                        str3 = str19;
                        z2 = z31;
                        str2 = str16;
                        z5 = z33;
                        observableArrayList = observableArrayList3;
                        iF = 0;
                    }
                } else {
                    observableField2 = observableField4;
                    jVar = jVar3;
                }
                if ((j2 & 45097156608L) != 0) {
                    if (h0Var != null) {
                        observableField5 = h0Var.J;
                    } else {
                        observableField5 = null;
                    }
                    boolean z4110 = z35;
                    R(31, observableField5);
                    if (observableField5 != null) {
                        num = (Integer) observableField5.e();
                    } else {
                        num = null;
                    }
                    String str213 = str16;
                    iF = androidx.databinding.z.F(num);
                    f0Var = f0Var2;
                    rVar = rVar7;
                    o0Var = o0VarW3;
                    z4 = z30;
                    str2 = str213;
                    boolean z4111 = z32;
                    observableField = observableField3;
                    bool = bool2;
                    z7 = z4111;
                    str = str12;
                    str7 = str13;
                    str8 = str15;
                    j6 = j2;
                    zVar = zVar3;
                    str9 = str18;
                    i2 = i3;
                    str6 = str17;
                    vVar = vVar2;
                    rVar2 = rVar6;
                    spanned = spanned2;
                    z8 = z34;
                    str4 = str11;
                    z6 = z4110;
                    z3 = z29;
                    q0Var = q0Var2;
                    tVar = tVar2;
                    str5 = str14;
                    str3 = str19;
                    z2 = z31;
                    z5 = z33;
                    observableArrayList = observableArrayList3;
                } else {
                    boolean z4112 = z35;
                    boolean z4113 = z32;
                    observableField = observableField3;
                    bool = bool2;
                    z7 = z4113;
                    f0Var = f0Var2;
                    str = str12;
                    str7 = str13;
                    rVar = rVar7;
                    str8 = str15;
                    j6 = j2;
                    zVar = zVar3;
                    str9 = str18;
                    i2 = i3;
                    str6 = str17;
                    vVar = vVar2;
                    o0Var = o0VarW3;
                    rVar2 = rVar6;
                    spanned = spanned2;
                    z8 = z34;
                    str4 = str11;
                    z6 = z4112;
                    z3 = z29;
                    z4 = z30;
                    q0Var = q0Var2;
                    tVar = tVar2;
                    str5 = str14;
                    str3 = str19;
                    z2 = z31;
                    str2 = str16;
                    z5 = z33;
                    observableArrayList = observableArrayList3;
                    iF = 0;
                }
            } else {
                zVar3 = zVar2;
                observableArrayList3 = observableArrayList2;
                observableField4 = null;
            }
            if ((j2 & j3) != 0) {
                observableField2 = observableField4;
                if (h0Var != null) {
                    observableBoolean5 = h0Var.K;
                } else {
                    observableBoolean5 = null;
                }
                jVar = jVar3;
                R(24, observableBoolean5);
                if (observableBoolean5 != null) {
                }
                if ((j2 & 45097156608L) != 0) {
                    if (h0Var != null) {
                        observableField5 = h0Var.J;
                    } else {
                        observableField5 = null;
                    }
                    boolean z4114 = z35;
                    R(31, observableField5);
                    if (observableField5 != null) {
                        num = (Integer) observableField5.e();
                    } else {
                        num = null;
                    }
                    String str214 = str16;
                    iF = androidx.databinding.z.F(num);
                    f0Var = f0Var2;
                    rVar = rVar7;
                    o0Var = o0VarW3;
                    z4 = z30;
                    str2 = str214;
                    boolean z4115 = z32;
                    observableField = observableField3;
                    bool = bool2;
                    z7 = z4115;
                    str = str12;
                    str7 = str13;
                    str8 = str15;
                    j6 = j2;
                    zVar = zVar3;
                    str9 = str18;
                    i2 = i3;
                    str6 = str17;
                    vVar = vVar2;
                    rVar2 = rVar6;
                    spanned = spanned2;
                    z8 = z34;
                    str4 = str11;
                    z6 = z4114;
                    z3 = z29;
                    q0Var = q0Var2;
                    tVar = tVar2;
                    str5 = str14;
                    str3 = str19;
                    z2 = z31;
                    z5 = z33;
                    observableArrayList = observableArrayList3;
                } else {
                    boolean z4116 = z35;
                    boolean z4117 = z32;
                    observableField = observableField3;
                    bool = bool2;
                    z7 = z4117;
                    f0Var = f0Var2;
                    str = str12;
                    str7 = str13;
                    rVar = rVar7;
                    str8 = str15;
                    j6 = j2;
                    zVar = zVar3;
                    str9 = str18;
                    i2 = i3;
                    str6 = str17;
                    vVar = vVar2;
                    o0Var = o0VarW3;
                    rVar2 = rVar6;
                    spanned = spanned2;
                    z8 = z34;
                    str4 = str11;
                    z6 = z4116;
                    z3 = z29;
                    z4 = z30;
                    q0Var = q0Var2;
                    tVar = tVar2;
                    str5 = str14;
                    str3 = str19;
                    z2 = z31;
                    str2 = str16;
                    z5 = z33;
                    observableArrayList = observableArrayList3;
                    iF = 0;
                }
            } else {
                observableField2 = observableField4;
                jVar = jVar3;
            }
            if ((j2 & 45097156608L) != 0) {
                if (h0Var != null) {
                    observableField5 = h0Var.J;
                } else {
                    observableField5 = null;
                }
                boolean z4118 = z35;
                R(31, observableField5);
                if (observableField5 != null) {
                    num = (Integer) observableField5.e();
                } else {
                    num = null;
                }
                String str215 = str16;
                iF = androidx.databinding.z.F(num);
                f0Var = f0Var2;
                rVar = rVar7;
                o0Var = o0VarW3;
                z4 = z30;
                str2 = str215;
                boolean z4119 = z32;
                observableField = observableField3;
                bool = bool2;
                z7 = z4119;
                str = str12;
                str7 = str13;
                str8 = str15;
                j6 = j2;
                zVar = zVar3;
                str9 = str18;
                i2 = i3;
                str6 = str17;
                vVar = vVar2;
                rVar2 = rVar6;
                spanned = spanned2;
                z8 = z34;
                str4 = str11;
                z6 = z4118;
                z3 = z29;
                q0Var = q0Var2;
                tVar = tVar2;
                str5 = str14;
                str3 = str19;
                z2 = z31;
                z5 = z33;
                observableArrayList = observableArrayList3;
            } else {
                boolean z41110 = z35;
                boolean z41111 = z32;
                observableField = observableField3;
                bool = bool2;
                z7 = z41111;
                f0Var = f0Var2;
                str = str12;
                str7 = str13;
                rVar = rVar7;
                str8 = str15;
                j6 = j2;
                zVar = zVar3;
                str9 = str18;
                i2 = i3;
                str6 = str17;
                vVar = vVar2;
                o0Var = o0VarW3;
                rVar2 = rVar6;
                spanned = spanned2;
                z8 = z34;
                str4 = str11;
                z6 = z41110;
                z3 = z29;
                z4 = z30;
                q0Var = q0Var2;
                tVar = tVar2;
                str5 = str14;
                str3 = str19;
                z2 = z31;
                str2 = str16;
                z5 = z33;
                observableArrayList = observableArrayList3;
                iF = 0;
            }
        } else {
            z = true;
            j3 = 42966450176L;
            j4 = 42958061568L;
            j5 = 42951770112L;
            j6 = j2;
            f0Var = null;
            str = null;
            iF = 0;
            spanned = null;
            tVar = null;
            observableArrayList = null;
            str2 = null;
            rVar = null;
            z2 = false;
            bool = null;
            z3 = false;
            str3 = null;
            z4 = false;
            observableField = null;
            z5 = false;
            z6 = false;
            str4 = null;
            z7 = false;
            q0Var = null;
            str5 = null;
            o0Var = null;
            zVar = null;
            str6 = null;
            rVar2 = null;
            z8 = false;
            vVar = null;
            observableField2 = null;
            jVar = null;
            str7 = null;
            str8 = null;
            str9 = null;
            i2 = 0;
        }
        if ((j6 & 60503491588L) != 0) {
            long j20 = j6 & 60197306372L;
            if (j20 != 0) {
                rVar3 = rVar;
                ObservableBoolean observableBoolean10 = tVar4 != null ? tVar4.I : null;
                str10 = str;
                R(2, observableBoolean10);
                z11 = observableBoolean10 != null ? observableBoolean10.b : false;
                if (j20 != 0) {
                    j6 = z11 ? j6 | 35184372088832L : j6 | 17592186044416L;
                }
            } else {
                str10 = str;
                rVar3 = rVar;
                z11 = false;
            }
            if ((j6 & 51539608576L) != 0) {
                if (tVar4 != null) {
                    androidx.swiperefreshlayout.widget.i iVar5 = tVar4.v2;
                    observableBoolean4 = tVar4.N;
                    iVar4 = iVar5;
                } else {
                    observableBoolean4 = null;
                    iVar4 = null;
                }
                R(10, observableBoolean4);
                if (observableBoolean4 != null) {
                    z23 = observableBoolean4.b;
                    iVar2 = iVar4;
                } else {
                    iVar2 = iVar4;
                    z23 = false;
                }
            } else {
                z11 = z11;
                z23 = false;
                iVar2 = null;
            }
            if ((j6 & 51543801856L) != 0) {
                z24 = z23;
                if (tVar4 != null) {
                    ObservableBoolean observableBoolean11 = tVar4.O;
                    rVar5 = tVar4.u2;
                    observableBoolean3 = observableBoolean11;
                } else {
                    observableBoolean3 = null;
                    rVar5 = null;
                }
                iVar3 = iVar2;
                R(22, observableBoolean3);
                z25 = observableBoolean3 != null ? observableBoolean3.b : false;
            } else {
                z24 = z23;
                iVar3 = iVar2;
                z25 = false;
                rVar5 = null;
            }
            if ((j6 & 51573161984L) != 0) {
                ObservableBoolean observableBoolean12 = tVar4 != null ? tVar4.y1 : null;
                z26 = z25;
                R(25, observableBoolean12);
                boolean z50 = observableBoolean12 != null ? observableBoolean12.b : false;
                j7 = j6 & 60398108672L;
                z27 = z50;
                if (j7 != 0) {
                    if (tVar4 != null) {
                        observableBoolean2 = tVar4.D;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(28, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z28 = observableBoolean2.b;
                    } else {
                        z28 = false;
                    }
                    if (j7 != 0) {
                        if (z28) {
                            j8 = 140737488355328L;
                        } else {
                            j8 = 70368744177664L;
                        }
                        j6 |= j8;
                    }
                    boolean z51 = z24;
                    z12 = z28;
                    z9 = z51;
                    rVar4 = rVar5;
                    iVar = iVar3;
                    z13 = z26;
                    z10 = z27;
                } else {
                    z9 = z24;
                    rVar4 = rVar5;
                    iVar = iVar3;
                    z13 = z26;
                    z10 = z27;
                    z12 = false;
                }
            } else {
                z26 = z25;
            }
            j7 = j6 & 60398108672L;
            z27 = z50;
            if (j7 != 0) {
                if (tVar4 != null) {
                    observableBoolean2 = tVar4.D;
                } else {
                    observableBoolean2 = null;
                }
                R(28, observableBoolean2);
                if (observableBoolean2 != null) {
                    z28 = observableBoolean2.b;
                } else {
                    z28 = false;
                }
                if (j7 != 0) {
                    if (z28) {
                        j8 = 140737488355328L;
                    } else {
                        j8 = 70368744177664L;
                    }
                    j6 |= j8;
                }
                boolean z52 = z24;
                z12 = z28;
                z9 = z52;
                rVar4 = rVar5;
                iVar = iVar3;
                z13 = z26;
                z10 = z27;
            } else {
                z9 = z24;
                rVar4 = rVar5;
                iVar = iVar3;
                z13 = z26;
                z10 = z27;
                z12 = false;
            }
        } else {
            str10 = str;
            rVar3 = rVar;
            z9 = false;
            z10 = false;
            z11 = false;
            z12 = false;
            z13 = false;
            iVar = null;
            rVar4 = null;
        }
        HashMap map = (j6 & 42949673472L) != 0 ? (HashMap) in.swiggy.android.menu.viewprovider.a.f56035a.getF87262a() : null;
        boolean z53 = z10;
        if ((j6 & 145272973819904L) != 0) {
            if ((j6 & 140874927308800L) != 0) {
                in.swiggy.grouporder.a aVar3 = h0Var != null ? h0Var.f55881i : null;
                ObservableBoolean observableBoolean13 = aVar3 != null ? aVar3.b : null;
                in.swiggy.grouporder.a aVar4 = aVar3;
                R(17, observableBoolean13);
                boolean z54 = observableBoolean13 != null ? observableBoolean13.b : false;
                z16 = !z54;
                ObservableBoolean observableBoolean14 = observableBoolean13;
                z14 = z54;
                aVar2 = aVar4;
                observableBoolean = observableBoolean14;
            } else {
                aVar2 = null;
                z14 = false;
                observableBoolean = null;
                z16 = false;
            }
            if ((j6 & 4398046511104L) != 0) {
                aVar = aVar2;
                ObservableField observableField15 = h0Var != null ? h0Var.a2 : observableField2;
                boolean z55 = z14;
                R(23, observableField15);
                if (observableField15 != null) {
                    jVar = (in.swiggy.android.menu.header.j) observableField15.e();
                }
                in.swiggy.android.menu.header.j jVar4 = jVar;
                ObservableBoolean observableBoolean15 = jVar4 != null ? jVar4.G : null;
                R(27, observableBoolean15);
                if (observableBoolean15 != null) {
                    boolean z56 = observableBoolean15.b;
                    z14 = z55;
                    z15 = z56;
                    jVar2 = jVar4;
                } else {
                    z14 = z55;
                    jVar2 = jVar4;
                }
            } else {
                aVar = aVar2;
                jVar2 = jVar;
            }
            z15 = false;
        } else {
            bool = bool;
            jVar2 = jVar;
            z14 = false;
            z15 = false;
            aVar = null;
            observableBoolean = null;
            z16 = false;
        }
        if ((j6 & 562949953421312L) != 0) {
            ObservableField observableField16 = tVar != null ? tVar.f56004k : observableField;
            R(8, observableField16);
            if (observableField16 != null) {
                str5 = (String) observableField16.e();
            }
            z17 = !(str5 != null ? str5.isEmpty() : false);
        } else {
            z17 = false;
        }
        String str30 = str5;
        if ((j6 & 35184372088832L) != 0) {
            ObservableBoolean observableBoolean16 = tVar4 != null ? tVar4.C : null;
            R(26, observableBoolean16);
            z18 = !(observableBoolean16 != null ? observableBoolean16.b : false);
        } else {
            z18 = false;
        }
        boolean z57 = ((j6 & 42949804032L) == 0 || !z5) ? false : z16;
        long j21 = j6 & 43092279296L;
        if (j21 != 0) {
            if (z7) {
                z15 = z;
            }
            if (j21 != 0) {
                j6 |= z15 ? 2251799813685248L : FileUtils.ONE_PB;
            }
            z19 = z18;
            LinearLayout linearLayout = this.w;
            dimension = z15 ? linearLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_14dp) : linearLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_20dp);
        } else {
            z19 = z18;
            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        long j22 = j6 & 60197306372L;
        if (j22 != 0) {
            if (!z11) {
                z19 = false;
            }
            if (j22 != 0) {
                j6 = z19 ? j6 | 2199023255552L : j6 | FileUtils.ONE_TB;
            }
        } else {
            z19 = false;
        }
        boolean z58 = ((j6 & 60398108672L) == 0 || !z12) ? false : z16;
        if ((j6 & 42950721792L) != 0) {
            if (!z8) {
                z17 = false;
            }
            z20 = z17;
        } else {
            z20 = false;
        }
        if ((j6 & 2199023255552L) != 0) {
            ObservableBoolean observableBoolean17 = tVar4 != null ? tVar4.W : null;
            R(19, observableBoolean17);
            z21 = !(observableBoolean17 != null ? observableBoolean17.b : false);
        } else {
            z21 = false;
        }
        long j23 = j6 & 60197306372L;
        if (j23 != 0) {
            if (!z19) {
                z21 = false;
            }
            if (j23 != 0) {
                j6 = z21 ? j6 | 549755813888L : j6 | 274877906944L;
            }
        } else {
            z21 = false;
        }
        if ((j6 & 549755813888L) != 0) {
            in.swiggy.grouporder.a aVar5 = h0Var != null ? h0Var.f55881i : aVar;
            ObservableBoolean observableBoolean18 = aVar5 != null ? aVar5.b : observableBoolean;
            R(17, observableBoolean18);
            z16 = !(observableBoolean18 != null ? observableBoolean18.b : z14);
        }
        long j24 = j6 & 60197306372L;
        if (j24 != 0) {
            if (!z21) {
                z16 = false;
            }
            z22 = z16;
        } else {
            z22 = false;
        }
        if ((j6 & 43092279296L) != 0) {
            kotlin.jvm.internal.m.j0(this.w, dimension);
        }
        if ((j6 & 42949673472L) != 0) {
            in.swiggy.android.menu.adapter.h.a(this.w, map, observableArrayList);
        }
        if ((j6 & 34359738368L) != 0) {
            com.facebook.appevents.c.R(this.x);
            this.I.Z(Boolean.TRUE);
            this.I.a0(Boolean.FALSE);
            DlsTextView dlsTextView = this.J;
            com.facebook.appevents.c.W(dlsTextView, dlsTextView.getResources().getString(in.swiggy.android.menu.h.action_change_content_description), null, null, null, null);
        }
        if ((j6 & 45097156608L) != 0) {
            in.swiggy.android.network.interceptors.v.A(this.x, iF);
        }
        if ((j6 & 42949681154L) != 0) {
            in.swiggy.android.menu.adapter.h.b(this.x, f0Var, z3, z4);
        }
        if ((j6 & j4) != 0) {
            this.y.Z(jVar2);
        }
        if ((j6 & j5) != 0) {
            if (androidx.databinding.z.p >= 4) {
                this.z.setContentDescription(str2);
            }
            com.bumptech.glide.d.y0(this.z, str3);
        }
        if ((j6 & 42949672968L) != 0) {
            com.facebook.appevents.c.z0(this.z, z2);
        }
        if ((j6 & 42949804032L) != 0) {
            com.facebook.appevents.c.z0(this.A, z57);
        }
        if ((j6 & 42949677056L) != 0) {
            com.bumptech.glide.d.y0(this.B, spanned);
        }
        if ((j6 & 42949738496L) != 0) {
            Boolean bool4 = bool;
            kotlin.jvm.internal.m.e(this.B, bool4);
            kotlin.jvm.internal.m.e(this.C, bool4);
            kotlin.jvm.internal.m.e(this.D, bool4);
            kotlin.jvm.internal.m.e(this.E, bool4);
        }
        if ((j6 & 42949672961L) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.C, str10);
        }
        if ((j6 & 42949672960L) != 0) {
            com.facebook.appevents.c.o0(this.D, rVar3);
            this.G.Z(vVar);
            com.facebook.appevents.c.o0(this.J, rVar2);
            com.bumptech.glide.d.y0(this.K, str6);
            this.L.setDataModel(zVar);
            this.N.a0(o0Var);
            this.N.Z(tVar);
            this.Q.Z(q0Var);
        }
        if ((j6 & 43486543872L) != 0) {
            com.google.android.play.core.splitinstall.l.K(this.D, str8, BucketKey$BucketKeyValue.PASSIVE);
        }
        if ((j6 & 42950721792L) != 0) {
            com.facebook.appevents.c.z0(this.F, z20);
        }
        if ((j6 & 51573161984L) != 0) {
            com.facebook.appevents.c.z0(this.H.f10142e, z53);
        }
        if ((j6 & 51539607552L) != 0) {
            this.H.Z(tVar4);
            this.I.c0(tVar4);
        }
        if (j24 != 0) {
            com.facebook.appevents.c.z0(this.I.f10142e, z22);
        }
        if ((j6 & 47244640256L) != 0) {
            com.bumptech.glide.d.y0(this.J, str4);
        }
        if ((j6 & 42949675008L) != 0 && androidx.databinding.z.p >= 4) {
            this.J.setContentDescription(str7);
        }
        if ((j6 & 42949689344L) != 0) {
            kotlin.jvm.internal.m.j0(this.M, i2);
        }
        if ((j6 & 42949673024L) != 0) {
            com.bumptech.glide.d.y0(this.M, str9);
        }
        if ((j6 & 42949673216L) != 0) {
            com.bumptech.glide.d.y0(this.O, str30);
        }
        if ((j6 & 42950721536L) != 0) {
            com.facebook.appevents.c.z0(this.O, z8);
        }
        if ((j6 & 60398108672L) != 0) {
            com.facebook.appevents.c.z0(this.P, z58);
        }
        if ((j6 & 51539608576L) != 0) {
            in.swiggy.android.menu.adapter.h.d(this.P, z9, false, iVar);
        }
        if ((j6 & 51543801856L) != 0) {
            in.swiggy.android.menu.adapter.h.e(this.P, z13, rVar4);
        }
        if ((j6 & j3) != 0) {
            com.facebook.appevents.c.z0(this.Q.f10142e, z6);
        }
        this.G.h();
        this.N.h();
        this.y.h();
        this.I.h();
        this.H.h();
        this.Q.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.T != 0) {
                    return true;
                }
                return this.G.p() || this.N.p() || this.y.p() || this.I.p() || this.H.p() || this.Q.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.T = 34359738368L;
        }
        this.G.t();
        this.N.t();
        this.y.t();
        this.I.t();
        this.H.t();
        this.Q.t();
        C();
    }
}
