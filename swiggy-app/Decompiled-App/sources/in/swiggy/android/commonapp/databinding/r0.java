package in.swiggy.android.commonapp.databinding;

import android.content.res.Resources;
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
import com.google.mlkit.vision.common.InputImage;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class r0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z Q;
    public static final SparseIntArray R;
    public final c1 A;
    public final FrameLayout B;
    public final androidx.compose.runtime.internal.b C;
    public final in.swiggy.android.mndutils.databinding.b D;
    public final androidx.compose.runtime.internal.b E;
    public final androidx.compose.runtime.internal.b F;
    public final e1 G;
    public final d1 H;
    public final LinearLayout I;
    public final s7 J;
    public in.swiggy.android.discovery.pageviewmodels.k K;
    public final View L;
    public final LinearLayout M;
    public final androidx.appcompat.app.c N;
    public long O;
    public long P;
    public final FrameLayout w;
    public final in.swiggy.android.foodcommons.databinding.a x;
    public final ConstraintLayout y;
    public final ConstraintLayout z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(17);
        Q = zVar;
        zVar.Q(1, new String[]{"discovery_listing_container", "dineout_no_internet_error_layout"}, new int[]{11, 12}, new int[]{in.swiggy.android.commonapp.i.discovery_listing_container, in.swiggy.android.mndutils.k.dineout_no_internet_error_layout});
        zVar.Q(4, new String[]{"back_to_top"}, new int[]{13}, new int[]{in.swiggy.android.foodcommons.f.back_to_top});
        zVar.Q(7, new String[]{"discovery_search_bar_layout", "wish_list_bookmark_box"}, new int[]{14, 15}, new int[]{in.swiggy.android.commonapp.i.discovery_search_bar_layout, in.swiggy.android.commonapp.i.wish_list_bookmark_box});
        zVar.Q(8, new String[]{"discovery_sort_facets_view"}, new int[]{16}, new int[]{in.swiggy.android.commonapp.i.discovery_sort_facets_view});
        SparseIntArray sparseIntArray = new SparseIntArray();
        R = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.include_dineout_error_layout, 2);
        sparseIntArray.put(in.swiggy.android.commonapp.h.include_instamart_error_layout, 3);
        sparseIntArray.put(in.swiggy.android.commonapp.h.include_food_error_layout, 10);
    }

    public r0(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 17, Q, R);
        FrameLayout frameLayout = (FrameLayout) objArrX[4];
        in.swiggy.android.foodcommons.databinding.a aVar = (in.swiggy.android.foodcommons.databinding.a) objArrX[13];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[0];
        c1 c1Var = (c1) objArrX[11];
        FrameLayout frameLayout2 = (FrameLayout) objArrX[9];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[2]);
        in.swiggy.android.mndutils.databinding.b bVar2 = (in.swiggy.android.mndutils.databinding.b) objArrX[12];
        androidx.compose.runtime.internal.b bVar3 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[10]);
        androidx.compose.runtime.internal.b bVar4 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[3]);
        e1 e1Var = (e1) objArrX[16];
        d1 d1Var = (d1) objArrX[14];
        LinearLayout linearLayout = (LinearLayout) objArrX[5];
        s7 s7Var = (s7) objArrX[15];
        super(38, view, gVar);
        this.w = frameLayout;
        this.x = aVar;
        this.y = constraintLayout;
        this.z = constraintLayout2;
        this.A = c1Var;
        this.B = frameLayout2;
        this.C = bVar;
        this.D = bVar2;
        this.E = bVar3;
        this.F = bVar4;
        this.G = e1Var;
        this.H = d1Var;
        this.I = linearLayout;
        this.J = s7Var;
        this.O = -1L;
        this.P = -1L;
        frameLayout.setTag(null);
        if (aVar != null) {
            aVar.f10148k = this;
        }
        constraintLayout.setTag(null);
        constraintLayout2.setTag(null);
        if (c1Var != null) {
            c1Var.f10148k = this;
        }
        frameLayout2.setTag(null);
        bVar.f6555e = this;
        if (bVar2 != null) {
            bVar2.f10148k = this;
        }
        bVar3.f6555e = this;
        bVar4.f6555e = this;
        View view2 = (View) objArrX[6];
        this.L = view2;
        view2.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArrX[7];
        this.M = linearLayout2;
        linearLayout2.setTag(null);
        ((FrameLayout) objArrX[8]).setTag(null);
        if (e1Var != null) {
            e1Var.f10148k = this;
        }
        if (d1Var != null) {
            d1Var.f10148k = this;
        }
        linearLayout.setTag(null);
        if (s7Var != null) {
            s7Var.f10148k = this;
        }
        K(view);
        this.N = new androidx.appcompat.app.c(this, 6);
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
            case 20:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= FileUtils.ONE_MB;
                    break;
                }
                return true;
            case 21:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 2097152;
                    break;
                }
                return true;
            case 22:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 4194304;
                    break;
                }
                return true;
            case 23:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 8388608;
                    break;
                }
                return true;
            case 24:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 16777216;
                    break;
                }
                return true;
            case 25:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 33554432;
                    break;
                }
                return true;
            case 26:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 67108864;
                    break;
                }
                return true;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 134217728;
                    break;
                }
                return true;
            case 28:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 268435456;
                    break;
                }
                return true;
            case 29:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 536870912;
                    break;
                }
                return true;
            case 30:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= FileUtils.ONE_GB;
                    break;
                }
                return true;
            case 31:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 2147483648L;
                    break;
                }
                return true;
            case 32:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 4294967296L;
                    break;
                }
                return true;
            case 33:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 8589934592L;
                    break;
                }
                return true;
            case 34:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 17179869184L;
                    break;
                }
                return true;
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 34359738368L;
                    break;
                }
                return true;
            case 36:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 68719476736L;
                    break;
                }
                return true;
            case 37:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 137438953472L;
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
        this.D.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
        this.H.J(lifecycleOwner);
        this.J.J(lifecycleOwner);
        this.G.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            if (224 != i2) {
                return false;
            }
            ((Integer) obj).intValue();
            return true;
        }
        this.K = (in.swiggy.android.discovery.pageviewmodels.k) obj;
        synchronized (this) {
            this.O |= 274877906944L;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:101:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:103:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:105:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:108:0x0201  */
    /* JADX WARN: Code duplicated, block: B:109:0x0206  */
    /* JADX WARN: Code duplicated, block: B:111:0x0209  */
    /* JADX WARN: Code duplicated, block: B:112:0x020e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0215 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x0217  */
    /* JADX WARN: Code duplicated, block: B:118:0x021c  */
    /* JADX WARN: Code duplicated, block: B:121:0x0224  */
    /* JADX WARN: Code duplicated, block: B:122:0x0229  */
    /* JADX WARN: Code duplicated, block: B:125:0x0231  */
    /* JADX WARN: Code duplicated, block: B:126:0x0234 A[PHI: r0 r10 r11 r12 r13 r108 r112 r113
  0x0234: PHI (r0v89 boolean) = (r0v88 boolean), (r0v129 boolean) binds: [B:128:0x023b, B:124:0x022f] A[DONT_GENERATE, DONT_INLINE]
  0x0234: PHI (r10v13 in.swiggy.android.discovery.usecases.f) = (r10v12 in.swiggy.android.discovery.usecases.f), (r10v16 in.swiggy.android.discovery.usecases.f) binds: [B:128:0x023b, B:124:0x022f] A[DONT_GENERATE, DONT_INLINE]
  0x0234: PHI (r11v39 boolean) = (r11v38 boolean), (r11v45 boolean) binds: [B:128:0x023b, B:124:0x022f] A[DONT_GENERATE, DONT_INLINE]
  0x0234: PHI (r12v17 int) = (r12v16 int), (r12v22 int) binds: [B:128:0x023b, B:124:0x022f] A[DONT_GENERATE, DONT_INLINE]
  0x0234: PHI (r13v8 androidx.databinding.ObservableBoolean) = (r13v7 androidx.databinding.ObservableBoolean), (r13v17 androidx.databinding.ObservableBoolean) binds: [B:128:0x023b, B:124:0x022f] A[DONT_GENERATE, DONT_INLINE]
  0x0234: PHI (r108v15 long) = (r108v14 long), (r108v18 long) binds: [B:128:0x023b, B:124:0x022f] A[DONT_GENERATE, DONT_INLINE]
  0x0234: PHI (r112v15 androidx.recyclerview.widget.i1) = (r112v14 androidx.recyclerview.widget.i1), (r112v17 androidx.recyclerview.widget.i1) binds: [B:128:0x023b, B:124:0x022f] A[DONT_GENERATE, DONT_INLINE]
  0x0234: PHI (r113v7 boolean) = (r113v6 boolean), (r113v13 boolean) binds: [B:128:0x023b, B:124:0x022f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:127:0x0237  */
    /* JADX WARN: Code duplicated, block: B:129:0x023e  */
    /* JADX WARN: Code duplicated, block: B:132:0x0256 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:133:0x0258  */
    /* JADX WARN: Code duplicated, block: B:135:0x0263  */
    /* JADX WARN: Code duplicated, block: B:138:0x026b  */
    /* JADX WARN: Code duplicated, block: B:139:0x0270  */
    /* JADX WARN: Code duplicated, block: B:142:0x0278 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:143:0x027a  */
    /* JADX WARN: Code duplicated, block: B:144:0x027d  */
    /* JADX WARN: Code duplicated, block: B:147:0x0285 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:148:0x0287  */
    /* JADX WARN: Code duplicated, block: B:149:0x028a  */
    /* JADX WARN: Code duplicated, block: B:152:0x0292 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:153:0x0294  */
    /* JADX WARN: Code duplicated, block: B:154:0x0297  */
    /* JADX WARN: Code duplicated, block: B:157:0x029f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:158:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:159:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:160:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:163:0x02b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:164:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:166:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:169:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:170:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:173:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:174:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:176:0x02da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:177:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:179:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:180:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:183:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:185:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:187:0x0307  */
    /* JADX WARN: Code duplicated, block: B:190:0x0313 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:191:0x0315  */
    /* JADX WARN: Code duplicated, block: B:193:0x031a  */
    /* JADX WARN: Code duplicated, block: B:196:0x0324  */
    /* JADX WARN: Code duplicated, block: B:197:0x0329  */
    /* JADX WARN: Code duplicated, block: B:199:0x032c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:200:0x032e  */
    /* JADX WARN: Code duplicated, block: B:201:0x0332  */
    /* JADX WARN: Code duplicated, block: B:202:0x0335  */
    /* JADX WARN: Code duplicated, block: B:205:0x033e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:206:0x0340  */
    /* JADX WARN: Code duplicated, block: B:207:0x0345  */
    /* JADX WARN: Code duplicated, block: B:209:0x034d  */
    /* JADX WARN: Code duplicated, block: B:212:0x035a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:213:0x035c  */
    /* JADX WARN: Code duplicated, block: B:215:0x0365  */
    /* JADX WARN: Code duplicated, block: B:218:0x036d  */
    /* JADX WARN: Code duplicated, block: B:219:0x0372  */
    /* JADX WARN: Code duplicated, block: B:222:0x037a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:223:0x037c  */
    /* JADX WARN: Code duplicated, block: B:224:0x037f  */
    /* JADX WARN: Code duplicated, block: B:227:0x0387 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:228:0x0389  */
    /* JADX WARN: Code duplicated, block: B:229:0x038c  */
    /* JADX WARN: Code duplicated, block: B:230:0x038f  */
    /* JADX WARN: Code duplicated, block: B:233:0x039d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:234:0x039f  */
    /* JADX WARN: Code duplicated, block: B:236:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:239:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:240:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:242:0x03bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:243:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:245:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:246:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:247:0x0410  */
    /* JADX WARN: Code duplicated, block: B:250:0x0440 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:251:0x0442  */
    /* JADX WARN: Code duplicated, block: B:252:0x0449  */
    /* JADX WARN: Code duplicated, block: B:255:0x044f  */
    /* JADX WARN: Code duplicated, block: B:257:0x045f  */
    /* JADX WARN: Code duplicated, block: B:260:0x0471  */
    /* JADX WARN: Code duplicated, block: B:261:0x0476  */
    /* JADX WARN: Code duplicated, block: B:263:0x0479 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:264:0x047b  */
    /* JADX WARN: Code duplicated, block: B:265:0x047e  */
    /* JADX WARN: Code duplicated, block: B:267:0x0484  */
    /* JADX WARN: Code duplicated, block: B:268:0x048b  */
    /* JADX WARN: Code duplicated, block: B:270:0x0492  */
    /* JADX WARN: Code duplicated, block: B:273:0x04ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:274:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:275:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:278:0x04ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:279:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:281:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:284:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:285:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:287:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:288:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:290:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:293:0x04f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:294:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:296:0x0502  */
    /* JADX WARN: Code duplicated, block: B:299:0x050c  */
    /* JADX WARN: Code duplicated, block: B:300:0x0511  */
    /* JADX WARN: Code duplicated, block: B:303:0x0518 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:304:0x051a  */
    /* JADX WARN: Code duplicated, block: B:305:0x051d  */
    /* JADX WARN: Code duplicated, block: B:306:0x0522  */
    /* JADX WARN: Code duplicated, block: B:309:0x052b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:313:0x0554  */
    /* JADX WARN: Code duplicated, block: B:316:0x0562 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:317:0x0564  */
    /* JADX WARN: Code duplicated, block: B:319:0x056b  */
    /* JADX WARN: Code duplicated, block: B:322:0x0573  */
    /* JADX WARN: Code duplicated, block: B:323:0x057a  */
    /* JADX WARN: Code duplicated, block: B:327:0x0586 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:328:0x0588  */
    /* JADX WARN: Code duplicated, block: B:329:0x058d  */
    /* JADX WARN: Code duplicated, block: B:332:0x0595 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:333:0x0597  */
    /* JADX WARN: Code duplicated, block: B:335:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:338:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:339:0x05af  */
    /* JADX WARN: Code duplicated, block: B:342:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:344:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:347:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:348:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:351:0x05cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:352:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:354:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:356:0x05db A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:357:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:358:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:360:0x0602  */
    /* JADX WARN: Code duplicated, block: B:362:0x0637  */
    /* JADX WARN: Code duplicated, block: B:364:0x0671  */
    /* JADX WARN: Code duplicated, block: B:378:0x071c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:379:0x071e  */
    /* JADX WARN: Code duplicated, block: B:380:0x0723  */
    /* JADX WARN: Code duplicated, block: B:383:0x072b  */
    /* JADX WARN: Code duplicated, block: B:385:0x072f  */
    /* JADX WARN: Code duplicated, block: B:387:0x0734  */
    /* JADX WARN: Code duplicated, block: B:390:0x073e  */
    /* JADX WARN: Code duplicated, block: B:391:0x0743  */
    /* JADX WARN: Code duplicated, block: B:395:0x074e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:396:0x0750  */
    /* JADX WARN: Code duplicated, block: B:398:0x0756  */
    /* JADX WARN: Code duplicated, block: B:400:0x075d  */
    /* JADX WARN: Code duplicated, block: B:403:0x0767  */
    /* JADX WARN: Code duplicated, block: B:404:0x076c  */
    /* JADX WARN: Code duplicated, block: B:406:0x0770  */
    /* JADX WARN: Code duplicated, block: B:409:0x077f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:410:0x0781  */
    /* JADX WARN: Code duplicated, block: B:413:0x078d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:414:0x078f  */
    /* JADX WARN: Code duplicated, block: B:416:0x079c  */
    /* JADX WARN: Code duplicated, block: B:419:0x07a7  */
    /* JADX WARN: Code duplicated, block: B:420:0x07ac  */
    /* JADX WARN: Code duplicated, block: B:424:0x07b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:425:0x07b9  */
    /* JADX WARN: Code duplicated, block: B:426:0x07bc  */
    /* JADX WARN: Code duplicated, block: B:429:0x07c5  */
    /* JADX WARN: Code duplicated, block: B:432:0x07d1  */
    /* JADX WARN: Code duplicated, block: B:49:0x0132 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0134  */
    /* JADX WARN: Code duplicated, block: B:51:0x0139  */
    /* JADX WARN: Code duplicated, block: B:53:0x013d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0140  */
    /* JADX WARN: Code duplicated, block: B:553:0x096a A[PHI: r42 r115 r120 r135
  0x096a: PHI (r42v3 androidx.databinding.ObservableBoolean) = (r42v1 androidx.databinding.ObservableBoolean), (r42v4 androidx.databinding.ObservableBoolean) binds: [B:571:0x09a1, B:552:0x0968] A[DONT_GENERATE, DONT_INLINE]
  0x096a: PHI (r115v5 boolean) = (r115v2 boolean), (r115v1 boolean) binds: [B:571:0x09a1, B:552:0x0968] A[DONT_GENERATE, DONT_INLINE]
  0x096a: PHI (r120v12 long) = (r120v5 long), (r120v4 long) binds: [B:571:0x09a1, B:552:0x0968] A[DONT_GENERATE, DONT_INLINE]
  0x096a: PHI (r135v8 long) = (r135v4 long), (r135v3 long) binds: [B:571:0x09a1, B:552:0x0968] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:554:0x096c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:555:0x096e  */
    /* JADX WARN: Code duplicated, block: B:557:0x0979  */
    /* JADX WARN: Code duplicated, block: B:560:0x0981  */
    /* JADX WARN: Code duplicated, block: B:562:0x0989 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:563:0x098b  */
    /* JADX WARN: Code duplicated, block: B:564:0x098e  */
    /* JADX WARN: Code duplicated, block: B:567:0x0996 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:568:0x0998  */
    /* JADX WARN: Code duplicated, block: B:569:0x099b  */
    /* JADX WARN: Code duplicated, block: B:572:0x09a3  */
    /* JADX WARN: Code duplicated, block: B:575:0x09ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:576:0x09ad  */
    /* JADX WARN: Code duplicated, block: B:578:0x09b6  */
    /* JADX WARN: Code duplicated, block: B:57:0x0149  */
    /* JADX WARN: Code duplicated, block: B:581:0x09be  */
    /* JADX WARN: Code duplicated, block: B:583:0x09c5  */
    /* JADX WARN: Code duplicated, block: B:586:0x09d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:587:0x09d2  */
    /* JADX WARN: Code duplicated, block: B:58:0x014e  */
    /* JADX WARN: Code duplicated, block: B:590:0x09e3  */
    /* JADX WARN: Code duplicated, block: B:593:0x09ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:594:0x09ef  */
    /* JADX WARN: Code duplicated, block: B:596:0x09f8  */
    /* JADX WARN: Code duplicated, block: B:597:0x09fb  */
    /* JADX WARN: Code duplicated, block: B:60:0x0151 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x0153  */
    /* JADX WARN: Code duplicated, block: B:63:0x015a  */
    /* JADX WARN: Code duplicated, block: B:64:0x015f  */
    /* JADX WARN: Code duplicated, block: B:664:0x0acc  */
    /* JADX WARN: Code duplicated, block: B:666:0x0ad0  */
    /* JADX WARN: Code duplicated, block: B:668:0x0ad5  */
    /* JADX WARN: Code duplicated, block: B:671:0x0ade  */
    /* JADX WARN: Code duplicated, block: B:672:0x0ae5  */
    /* JADX WARN: Code duplicated, block: B:676:0x0af1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:677:0x0af3  */
    /* JADX WARN: Code duplicated, block: B:678:0x0af6  */
    /* JADX WARN: Code duplicated, block: B:67:0x0169 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:681:0x0b00 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:683:0x0b03  */
    /* JADX WARN: Code duplicated, block: B:685:0x0b07 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:686:0x0b09  */
    /* JADX WARN: Code duplicated, block: B:687:0x0b0c  */
    /* JADX WARN: Code duplicated, block: B:688:0x0b11  */
    /* JADX WARN: Code duplicated, block: B:68:0x016b  */
    /* JADX WARN: Code duplicated, block: B:691:0x0b1c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:693:0x0b1f  */
    /* JADX WARN: Code duplicated, block: B:695:0x0b23 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:696:0x0b25  */
    /* JADX WARN: Code duplicated, block: B:697:0x0b28  */
    /* JADX WARN: Code duplicated, block: B:698:0x0b2e  */
    /* JADX WARN: Code duplicated, block: B:69:0x016e  */
    /* JADX WARN: Code duplicated, block: B:701:0x0b36 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:702:0x0b38  */
    /* JADX WARN: Code duplicated, block: B:703:0x0b3d  */
    /* JADX WARN: Code duplicated, block: B:705:0x0b43  */
    /* JADX WARN: Code duplicated, block: B:708:0x0b4d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:710:0x0b50  */
    /* JADX WARN: Code duplicated, block: B:712:0x0b54 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:713:0x0b56  */
    /* JADX WARN: Code duplicated, block: B:714:0x0b59  */
    /* JADX WARN: Code duplicated, block: B:715:0x0b5e  */
    /* JADX WARN: Code duplicated, block: B:718:0x0b66 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:719:0x0b68  */
    /* JADX WARN: Code duplicated, block: B:721:0x0b6e  */
    /* JADX WARN: Code duplicated, block: B:723:0x0b77  */
    /* JADX WARN: Code duplicated, block: B:726:0x0b7f  */
    /* JADX WARN: Code duplicated, block: B:729:0x0b8a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0176  */
    /* JADX WARN: Code duplicated, block: B:732:0x0b94 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:733:0x0b96  */
    /* JADX WARN: Code duplicated, block: B:736:0x0ba7  */
    /* JADX WARN: Code duplicated, block: B:737:0x0bac  */
    /* JADX WARN: Code duplicated, block: B:73:0x017d  */
    /* JADX WARN: Code duplicated, block: B:741:0x0bb7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:742:0x0bb9  */
    /* JADX WARN: Code duplicated, block: B:745:0x0bc8  */
    /* JADX WARN: Code duplicated, block: B:747:0x0bd1  */
    /* JADX WARN: Code duplicated, block: B:750:0x0bda A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:752:0x0bdd  */
    /* JADX WARN: Code duplicated, block: B:754:0x0be4  */
    /* JADX WARN: Code duplicated, block: B:757:0x0bed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:759:0x0bf0  */
    /* JADX WARN: Code duplicated, block: B:761:0x0bf9  */
    /* JADX WARN: Code duplicated, block: B:764:0x0c02 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:766:0x0c05  */
    /* JADX WARN: Code duplicated, block: B:768:0x0c0e  */
    /* JADX WARN: Code duplicated, block: B:76:0x018e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:771:0x0c1c  */
    /* JADX WARN: Code duplicated, block: B:773:0x0c28  */
    /* JADX WARN: Code duplicated, block: B:774:0x0c34  */
    /* JADX WARN: Code duplicated, block: B:777:0x0c3e  */
    /* JADX WARN: Code duplicated, block: B:77:0x0190  */
    /* JADX WARN: Code duplicated, block: B:780:0x0c4a  */
    /* JADX WARN: Code duplicated, block: B:783:0x0c59  */
    /* JADX WARN: Code duplicated, block: B:785:0x0c75  */
    /* JADX WARN: Code duplicated, block: B:788:0x0c8c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0195  */
    /* JADX WARN: Code duplicated, block: B:792:0x0caa  */
    /* JADX WARN: Code duplicated, block: B:794:0x0cb1  */
    /* JADX WARN: Code duplicated, block: B:797:0x0cba  */
    /* JADX WARN: Code duplicated, block: B:799:0x0cc9  */
    /* JADX WARN: Code duplicated, block: B:802:0x0cda  */
    /* JADX WARN: Code duplicated, block: B:805:0x0ced  */
    /* JADX WARN: Code duplicated, block: B:807:0x0cf6  */
    /* JADX WARN: Code duplicated, block: B:809:0x0cfe  */
    /* JADX WARN: Code duplicated, block: B:810:0x0d0a  */
    /* JADX WARN: Code duplicated, block: B:813:0x0d14  */
    /* JADX WARN: Code duplicated, block: B:816:0x0d27  */
    /* JADX WARN: Code duplicated, block: B:818:0x0d2f  */
    /* JADX WARN: Code duplicated, block: B:819:0x0d3b  */
    /* JADX WARN: Code duplicated, block: B:81:0x019d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:822:0x0d45  */
    /* JADX WARN: Code duplicated, block: B:825:0x0d54  */
    /* JADX WARN: Code duplicated, block: B:828:0x0d65  */
    /* JADX WARN: Code duplicated, block: B:82:0x019f  */
    /* JADX WARN: Code duplicated, block: B:833:0x0d82  */
    /* JADX WARN: Code duplicated, block: B:835:0x0d8a  */
    /* JADX WARN: Code duplicated, block: B:836:0x0d96  */
    /* JADX WARN: Code duplicated, block: B:839:0x0da0  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:842:0x0db3  */
    /* JADX WARN: Code duplicated, block: B:845:0x0dc0  */
    /* JADX WARN: Code duplicated, block: B:850:0x0ddc  */
    /* JADX WARN: Code duplicated, block: B:853:0x0dea  */
    /* JADX WARN: Code duplicated, block: B:856:0x0e02  */
    /* JADX WARN: Code duplicated, block: B:859:0x0e0e  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:862:0x0e19  */
    /* JADX WARN: Code duplicated, block: B:867:0x0e2e  */
    /* JADX WARN: Code duplicated, block: B:86:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:872:0x0e45  */
    /* JADX WARN: Code duplicated, block: B:875:0x0e76  */
    /* JADX WARN: Code duplicated, block: B:878:0x0e87  */
    /* JADX WARN: Code duplicated, block: B:87:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:881:0x0e98  */
    /* JADX WARN: Code duplicated, block: B:888:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x01c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:92:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:95:0x01d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:97:0x01dc  */
    /* JADX WARN: Instruction removed from duplicated block: B:553:0x096a, please report this as an issue */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        boolean z;
        long j4;
        long j5;
        float f2;
        float f3;
        in.swiggy.android.discovery.usecases.b2 b2Var;
        androidx.recyclerview.widget.i1 i1Var;
        in.swiggy.android.discovery.usecases.f fVar;
        in.swiggy.android.viewmodelfactoryutils.d dVar;
        in.swiggy.android.discovery.backToTop.c cVar;
        in.swiggy.android.clusterwidget.masthead.i iVarL4;
        in.swiggy.android.clusterwidget.themedrop.c cVarF4;
        in.swiggy.android.discovery.usecases.y yVar;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        in.swiggy.android.discovery.usecases.o0 o0VarT4;
        ObservableBoolean observableBooleanI4;
        in.swiggy.android.doutils.viewmodels.b bVarE4;
        ObservableBoolean observableBooleanP4;
        androidx.databinding.n nVar;
        int i2;
        int i3;
        int iE;
        boolean z2;
        boolean z3;
        int i4;
        boolean z4;
        boolean zE;
        boolean z5;
        boolean z6;
        int iP4;
        int iIntValue;
        int iE2;
        boolean z7;
        boolean zE2;
        boolean zE3;
        boolean zE4;
        boolean zE5;
        boolean z8;
        boolean z9;
        int i5;
        boolean z10;
        in.swiggy.android.discovery.usecases.y yVar2;
        int iE3;
        boolean zE6;
        boolean z11;
        int iE4;
        boolean z12;
        int i6;
        boolean z13;
        boolean z14;
        int i7;
        boolean z15;
        ObservableBoolean observableBooleanS3;
        boolean zE7;
        long j6;
        ObservableBoolean observableBooleanZ4;
        ObservableBoolean observableBoolean3;
        boolean z16;
        boolean z17;
        ObservableBoolean observableBooleanD5;
        boolean zE8;
        boolean zE9;
        ObservableBoolean observableBooleanD6;
        ObservableBoolean observableBoolean4;
        in.swiggy.android.discovery.usecases.o0 o0Var;
        boolean z18;
        ObservableBoolean observableBoolean5;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean zE10;
        boolean z23;
        boolean z24;
        boolean z25;
        Integer num;
        long j7;
        long j8;
        Integer numValueOf;
        long j9;
        boolean z26;
        in.swiggy.android.doutils.viewmodels.b bVar;
        boolean z27;
        boolean z28;
        boolean zE11;
        boolean z29;
        long j10;
        boolean z30;
        long j11;
        boolean z31;
        long j12;
        boolean z32;
        boolean z33;
        float f4;
        boolean z34;
        androidx.databinding.n nVar2;
        boolean z35;
        boolean z36;
        ObservableBoolean observableBoolean6;
        ObservableBoolean observableBooleanS4;
        int iIntValue2;
        ObservableField observableField;
        boolean z37;
        in.swiggy.android.clusterwidget.masthead.i iVar;
        ObservableBoolean observableBoolean7;
        ObservableInt observableIntH;
        in.swiggy.android.discovery.usecases.y yVarS4;
        boolean zE12;
        ObservableInt observableIntG;
        ObservableBoolean observableBoolean8;
        in.swiggy.android.discovery.usecases.y yVarS5;
        int iE5;
        long j13;
        long j14;
        boolean z38;
        int iE6;
        long j15;
        long j16;
        float fD;
        in.swiggy.android.discovery.backToTop.c cVar2;
        boolean z39;
        boolean z40;
        in.swiggy.android.clusterwidget.masthead.i iVarL5;
        long j17;
        int i8;
        ObservableBoolean observableBoolean9;
        int i9;
        boolean zE13;
        int i10;
        boolean z41;
        int iW4;
        ObservableInt observableIntE;
        ObservableInt observableInt;
        in.swiggy.android.discovery.pageviewmodels.f0 f0VarC4;
        int i11;
        int iE7;
        int i12;
        boolean zE14;
        ObservableBoolean observableBooleanK;
        ObservableInt observableInt2;
        ObservableInt observableIntH2;
        int iE8;
        in.swiggy.android.discovery.backToTop.c cVarF5;
        ObservableBoolean observableBoolean10;
        ObservableField observableField2;
        Float f5;
        in.swiggy.android.discovery.usecases.o0 o0VarT5;
        in.swiggy.android.viewmodelfactoryutils.d dVarC;
        in.swiggy.android.doutils.viewmodels.b bVarE5;
        in.swiggy.android.discovery.usecases.f fVarB4;
        ObservableBoolean observableBoolean11;
        boolean zE15;
        boolean zE16;
        boolean zE17;
        boolean z42;
        boolean z43;
        ObservableBoolean observableBooleanI5;
        boolean zE18;
        long j18;
        float dimension;
        long j19;
        boolean zE19;
        androidx.databinding.n nVarM4;
        boolean z44;
        ObservableBoolean observableBooleanZ5;
        boolean zE20;
        long j20;
        ObservableBoolean observableBooleanP5;
        ObservableBoolean observableBoolean12;
        ObservableField observableField3;
        long j21;
        Integer num2;
        boolean z45;
        long j22;
        FrameLayout frameLayout;
        Resources resources;
        int i13;
        long j23;
        ObservableBoolean observableBoolean13;
        ObservableInt observableInt3;
        ObservableBoolean observableBoolean14;
        in.swiggy.android.viewmodelfactoryutils.error.j jVarN4;
        ObservableInt observableInt4;
        in.swiggy.android.discovery.usecases.b2 b2VarY4;
        ObservableBoolean observableBoolean15;
        boolean zE21;
        synchronized (this) {
            j2 = this.O;
            this.O = 0L;
            j3 = this.P;
            this.P = 0L;
        }
        in.swiggy.android.discovery.pageviewmodels.k kVar = this.K;
        long j24 = 1631923978239L & j2;
        float dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j24 != 0) {
            androidx.recyclerview.widget.i1 i1VarB5 = ((j2 & 1374389534720L) == 0 || kVar == null) ? null : kVar.B5();
            if ((j2 & 1378420002849L) != 0) {
                yVarS5 = kVar != null ? kVar.s4() : null;
                long j25 = j2 & 1374390059008L;
                if (j25 != 0) {
                    ObservableBoolean observableBoolean16 = yVarS5 != null ? yVarS5.Y1 : null;
                    R(19, observableBoolean16);
                    boolean zE22 = observableBoolean16 != null ? observableBoolean16.e() : false;
                    if (j25 != 0) {
                        j2 |= zE22 ? 72057594037927936L : 36028797018963968L;
                    }
                }
                if ((j2 & 1378419478561L) != 0) {
                    in.swiggy.android.clusterwidget.themedrop.c cVarF6 = yVarS5 != null ? yVarS5.f4() : null;
                    ObservableInt observableInt5 = cVarF6 != null ? cVarF6.s : null;
                    R(5, observableInt5);
                    if (observableInt5 != null) {
                        iE5 = observableInt5.e();
                        cVarF4 = cVarF6;
                    } else {
                        cVarF4 = cVarF6;
                    }
                    j13 = j2 & 1443109013248L;
                    if (j13 != 0) {
                        if (kVar != null) {
                            b2VarY4 = kVar.Y4();
                        } else {
                            b2VarY4 = null;
                        }
                        if (b2VarY4 != null) {
                            observableBoolean15 = b2VarY4.f42791l;
                        } else {
                            observableBoolean15 = null;
                        }
                        R(8, observableBoolean15);
                        if (observableBoolean15 != null) {
                            zE21 = observableBoolean15.e();
                        } else {
                            zE21 = false;
                        }
                        if (j13 != 0) {
                            if (zE21) {
                                j3 |= FileUtils.ONE_KB;
                            } else {
                                j3 |= 512;
                            }
                        }
                        z6 = zE21;
                        b2Var = b2VarY4;
                    } else {
                        b2Var = null;
                        z6 = false;
                    }
                    if ((j2 & 1374389534728L) == 0) {
                        iE = 0;
                    } else {
                        if (kVar != null) {
                            observableInt4 = kVar.Y3;
                        } else {
                            observableInt4 = null;
                        }
                        R(3, observableInt4);
                        if (observableInt4 != null) {
                            iE = observableInt4.e();
                        } else {
                            iE = 0;
                        }
                    }
                    if ((1619038549239L & j2) != 0) {
                        if (kVar != null) {
                            o0VarT5 = kVar.t4();
                        } else {
                            o0VarT5 = null;
                        }
                        if ((j2 & 1374389534720L) != 0) {
                            if (o0VarT5 != null) {
                                jVarN4 = o0VarT5.n4();
                                bVarE5 = o0VarT5.e4();
                            } else {
                                jVarN4 = null;
                                bVarE5 = null;
                            }
                            if (jVarN4 != null) {
                                dVarC = jVarN4.c();
                            } else {
                                dVarC = null;
                            }
                        } else {
                            dVarC = null;
                            bVarE5 = null;
                        }
                        if ((j2 & 1378419478625L) != 0) {
                            if (o0VarT5 != null) {
                                fVarB4 = o0VarT5.b4();
                                j14 = 1378419478625L;
                            } else {
                                j14 = 1378419478625L;
                                fVarB4 = null;
                            }
                            if ((j2 & 1375197200448L) == 0) {
                                zE16 = false;
                            } else {
                                if (fVarB4 != null) {
                                    observableBoolean14 = fVarB4.f42821g;
                                } else {
                                    observableBoolean14 = null;
                                }
                                R(6, observableBoolean14);
                                if (observableBoolean14 != null) {
                                    zE16 = observableBoolean14.e();
                                } else {
                                    zE16 = false;
                                }
                            }
                            if (fVarB4 != null) {
                                observableBoolean13 = fVarB4.f42823i;
                                observableInt3 = fVarB4.f42819e;
                            } else {
                                observableBoolean13 = null;
                                observableInt3 = null;
                            }
                            i1Var = i1VarB5;
                            R(18, observableBoolean13);
                            R(21, observableInt3);
                            if (observableBoolean13 != null) {
                                zE15 = observableBoolean13.e();
                            } else {
                                zE15 = false;
                            }
                            if (observableInt3 != null) {
                                iE6 = observableInt3.e();
                            } else {
                                iE6 = 0;
                            }
                            if ((j2 & 1378419478561L) != 0) {
                                if (fVarB4 != null) {
                                    observableBoolean11 = fVarB4.f42822h;
                                } else {
                                    observableBoolean11 = null;
                                }
                                R(28, observableBoolean11);
                                if (observableBoolean11 != null) {
                                    zE17 = observableBoolean11.e();
                                } else {
                                    zE17 = false;
                                }
                                if ((j2 & 1374657970176L) != 0) {
                                    z42 = !zE17;
                                } else {
                                    z42 = false;
                                }
                            } else {
                                observableBoolean11 = null;
                            }
                            if ((j2 & 1409823081474L) != 0) {
                                if (o0VarT5 != null) {
                                    observableBooleanI5 = o0VarT5.i4();
                                } else {
                                    observableBooleanI5 = null;
                                }
                                z43 = zE15;
                                R(10, observableBooleanI5);
                                if (observableBooleanI5 != null) {
                                    zE18 = observableBooleanI5.e();
                                } else {
                                    zE18 = false;
                                }
                                if ((j2 & 1408749274112L) != 0) {
                                    if (zE18) {
                                        j2 |= 4398046511104L;
                                    } else {
                                        j2 |= 2199023255552L;
                                    }
                                }
                                if ((j2 & 1375463343106L) != 0) {
                                    if (zE18) {
                                        j2 |= 4503599627370496L;
                                    } else {
                                        j2 |= 2251799813685248L;
                                    }
                                }
                                if ((j2 & 1409823015938L) != 0) {
                                    if (zE18) {
                                        j3 |= 1;
                                    } else {
                                        j2 |= Long.MIN_VALUE;
                                    }
                                }
                                if ((j2 & 1374389601280L) != 0) {
                                    if (zE18) {
                                        j3 |= 262144;
                                    } else {
                                        j3 |= 131072;
                                    }
                                }
                            } else {
                                z43 = zE15;
                                observableBooleanI5 = null;
                                zE18 = false;
                            }
                            j18 = j2 & 1374389542912L;
                            if (j18 != 0) {
                                if (o0VarT5 != null) {
                                    observableField3 = o0VarT5.s4;
                                } else {
                                    observableField3 = null;
                                }
                                j21 = j2;
                                R(13, observableField3);
                                if (observableField3 != null) {
                                    num2 = (Integer) observableField3.e();
                                } else {
                                    num2 = null;
                                }
                                if (androidx.databinding.z.F(num2) == 0) {
                                    z45 = true;
                                } else {
                                    z45 = false;
                                }
                                if (j18 != 0) {
                                    if (z45) {
                                        j23 = 18014398509481984L;
                                    } else {
                                        j23 = 9007199254740992L;
                                    }
                                    j22 = j21 | j23;
                                } else {
                                    j22 = j21;
                                }
                                frameLayout = this.B;
                                if (z45) {
                                    resources = frameLayout.getResources();
                                    i13 = in.swiggy.android.commonsui.ui.g.dimen_56dp;
                                } else {
                                    resources = frameLayout.getResources();
                                    i13 = in.swiggy.android.commonapp.f.dimen_0dp;
                                }
                                dimension = resources.getDimension(i13);
                                j2 = j22;
                            } else {
                                dimension = 0.0f;
                            }
                            j19 = j2 & 1511862042624L;
                            f3 = dimension;
                            if (j19 != 0) {
                                if (o0VarT5 != null) {
                                    observableBoolean12 = o0VarT5.O3;
                                } else {
                                    observableBoolean12 = null;
                                }
                                j4 = j2;
                                R(25, observableBoolean12);
                                if (observableBoolean12 != null) {
                                    zE19 = observableBoolean12.e();
                                } else {
                                    zE19 = false;
                                }
                                if (j19 != 0) {
                                    if (zE19) {
                                        j3 |= 64;
                                    } else {
                                        j3 |= 32;
                                    }
                                }
                            } else {
                                j4 = j2;
                                zE19 = false;
                            }
                            if ((j4 & 1374456643584L) != 0) {
                                if (o0VarT5 != null) {
                                    nVarM4 = o0VarT5.m4();
                                } else {
                                    nVarM4 = null;
                                }
                                R(26, nVarM4);
                            } else {
                                nVarM4 = null;
                            }
                            if ((j4 & 1378419511349L) != 0) {
                                if (o0VarT5 != null) {
                                    observableBooleanZ5 = o0VarT5.Z4();
                                } else {
                                    observableBooleanZ5 = null;
                                }
                                z44 = zE19;
                                R(30, observableBooleanZ5);
                                if (observableBooleanZ5 != null) {
                                    zE20 = observableBooleanZ5.e();
                                } else {
                                    zE20 = false;
                                }
                                if ((j4 & 4503599627370496L) != 0) {
                                    if (zE20) {
                                        j4 |= 281474976710656L;
                                    } else {
                                        j4 |= 140737488355328L;
                                    }
                                }
                                if ((j4 & 1375463276548L) != 0) {
                                    if (zE20) {
                                        j3 |= 16384;
                                    } else {
                                        j3 |= 8192;
                                    }
                                }
                            } else {
                                z44 = zE19;
                                observableBooleanZ5 = null;
                                zE20 = false;
                            }
                            j20 = j4 & 1443109142656L;
                            if (j20 != 0) {
                                if (o0VarT5 != null) {
                                    observableBooleanP5 = o0VarT5.p4();
                                } else {
                                    observableBooleanP5 = null;
                                }
                                nVar = nVarM4;
                                R(36, observableBooleanP5);
                                if (observableBooleanP5 != null) {
                                    zE4 = observableBooleanP5.e();
                                } else {
                                    zE4 = false;
                                }
                                if (j20 != 0) {
                                    if (zE4) {
                                        j4 |= 288230376151711744L;
                                    } else {
                                        j4 |= 144115188075855872L;
                                    }
                                }
                                boolean z46 = z43;
                                observableBoolean2 = observableBoolean11;
                                zE = zE17;
                                observableBooleanI4 = observableBooleanI5;
                                z8 = z46;
                                zE3 = zE18;
                                bVarE4 = bVarE5;
                                z2 = zE16;
                                z38 = zE20;
                                z3 = z42;
                                dVar = dVarC;
                                ObservableBoolean observableBoolean17 = observableBooleanZ5;
                                observableBooleanP4 = observableBooleanP5;
                                z5 = z44;
                                fVar = fVarB4;
                                long j26 = j3;
                                observableBoolean = observableBoolean17;
                                o0VarT4 = o0VarT5;
                                j15 = j26;
                            } else {
                                nVar = nVarM4;
                                boolean z47 = z43;
                                observableBoolean2 = observableBoolean11;
                                zE = zE17;
                                observableBooleanI4 = observableBooleanI5;
                                z8 = z47;
                                z5 = z44;
                                zE3 = zE18;
                                zE4 = false;
                                fVar = fVarB4;
                                bVarE4 = bVarE5;
                                z2 = zE16;
                                z38 = zE20;
                                z3 = z42;
                                dVar = dVarC;
                                long j27 = j3;
                                observableBoolean = observableBooleanZ5;
                                o0VarT4 = o0VarT5;
                                observableBooleanP4 = null;
                                j15 = j27;
                            }
                        } else {
                            i1Var = i1VarB5;
                            j14 = 1378419478625L;
                            fVarB4 = null;
                            observableBoolean11 = null;
                            zE15 = false;
                            zE16 = false;
                            iE6 = 0;
                        }
                        zE17 = false;
                        z42 = false;
                        if ((j2 & 1409823081474L) != 0) {
                            if (o0VarT5 != null) {
                                observableBooleanI5 = o0VarT5.i4();
                            } else {
                                observableBooleanI5 = null;
                            }
                            z43 = zE15;
                            R(10, observableBooleanI5);
                            if (observableBooleanI5 != null) {
                                zE18 = observableBooleanI5.e();
                            } else {
                                zE18 = false;
                            }
                            if ((j2 & 1408749274112L) != 0) {
                                if (zE18) {
                                    j2 |= 4398046511104L;
                                } else {
                                    j2 |= 2199023255552L;
                                }
                            }
                            if ((j2 & 1375463343106L) != 0) {
                                if (zE18) {
                                    j2 |= 4503599627370496L;
                                } else {
                                    j2 |= 2251799813685248L;
                                }
                            }
                            if ((j2 & 1409823015938L) != 0) {
                                if (zE18) {
                                    j3 |= 1;
                                } else {
                                    j2 |= Long.MIN_VALUE;
                                }
                            }
                            if ((j2 & 1374389601280L) != 0) {
                                if (zE18) {
                                    j3 |= 262144;
                                } else {
                                    j3 |= 131072;
                                }
                            }
                        } else {
                            z43 = zE15;
                            observableBooleanI5 = null;
                            zE18 = false;
                        }
                        j18 = j2 & 1374389542912L;
                        if (j18 != 0) {
                            if (o0VarT5 != null) {
                                observableField3 = o0VarT5.s4;
                            } else {
                                observableField3 = null;
                            }
                            j21 = j2;
                            R(13, observableField3);
                            if (observableField3 != null) {
                                num2 = (Integer) observableField3.e();
                            } else {
                                num2 = null;
                            }
                            if (androidx.databinding.z.F(num2) == 0) {
                                z45 = true;
                            } else {
                                z45 = false;
                            }
                            if (j18 != 0) {
                                if (z45) {
                                    j23 = 18014398509481984L;
                                } else {
                                    j23 = 9007199254740992L;
                                }
                                j22 = j21 | j23;
                            } else {
                                j22 = j21;
                            }
                            frameLayout = this.B;
                            if (z45) {
                                resources = frameLayout.getResources();
                                i13 = in.swiggy.android.commonsui.ui.g.dimen_56dp;
                            } else {
                                resources = frameLayout.getResources();
                                i13 = in.swiggy.android.commonapp.f.dimen_0dp;
                            }
                            dimension = resources.getDimension(i13);
                            j2 = j22;
                        } else {
                            dimension = 0.0f;
                        }
                        j19 = j2 & 1511862042624L;
                        f3 = dimension;
                        if (j19 != 0) {
                            if (o0VarT5 != null) {
                                observableBoolean12 = o0VarT5.O3;
                            } else {
                                observableBoolean12 = null;
                            }
                            j4 = j2;
                            R(25, observableBoolean12);
                            if (observableBoolean12 != null) {
                                zE19 = observableBoolean12.e();
                            } else {
                                zE19 = false;
                            }
                            if (j19 != 0) {
                                if (zE19) {
                                    j3 |= 64;
                                } else {
                                    j3 |= 32;
                                }
                            }
                        } else {
                            j4 = j2;
                            zE19 = false;
                        }
                        if ((j4 & 1374456643584L) != 0) {
                            if (o0VarT5 != null) {
                                nVarM4 = o0VarT5.m4();
                            } else {
                                nVarM4 = null;
                            }
                            R(26, nVarM4);
                        } else {
                            nVarM4 = null;
                        }
                        if ((j4 & 1378419511349L) != 0) {
                            if (o0VarT5 != null) {
                                observableBooleanZ5 = o0VarT5.Z4();
                            } else {
                                observableBooleanZ5 = null;
                            }
                            z44 = zE19;
                            R(30, observableBooleanZ5);
                            if (observableBooleanZ5 != null) {
                                zE20 = observableBooleanZ5.e();
                            } else {
                                zE20 = false;
                            }
                            if ((j4 & 4503599627370496L) != 0) {
                                if (zE20) {
                                    j4 |= 281474976710656L;
                                } else {
                                    j4 |= 140737488355328L;
                                }
                            }
                            if ((j4 & 1375463276548L) != 0) {
                                if (zE20) {
                                    j3 |= 16384;
                                } else {
                                    j3 |= 8192;
                                }
                            }
                        } else {
                            z44 = zE19;
                            observableBooleanZ5 = null;
                            zE20 = false;
                        }
                        j20 = j4 & 1443109142656L;
                        if (j20 != 0) {
                            if (o0VarT5 != null) {
                                observableBooleanP5 = o0VarT5.p4();
                            } else {
                                observableBooleanP5 = null;
                            }
                            nVar = nVarM4;
                            R(36, observableBooleanP5);
                            if (observableBooleanP5 != null) {
                                zE4 = observableBooleanP5.e();
                            } else {
                                zE4 = false;
                            }
                            if (j20 != 0) {
                                if (zE4) {
                                    j4 |= 288230376151711744L;
                                } else {
                                    j4 |= 144115188075855872L;
                                }
                            }
                            boolean z48 = z43;
                            observableBoolean2 = observableBoolean11;
                            zE = zE17;
                            observableBooleanI4 = observableBooleanI5;
                            z8 = z48;
                            zE3 = zE18;
                            bVarE4 = bVarE5;
                            z2 = zE16;
                            z38 = zE20;
                            z3 = z42;
                            dVar = dVarC;
                            ObservableBoolean observableBoolean18 = observableBooleanZ5;
                            observableBooleanP4 = observableBooleanP5;
                            z5 = z44;
                            fVar = fVarB4;
                            long j28 = j3;
                            observableBoolean = observableBoolean18;
                            o0VarT4 = o0VarT5;
                            j15 = j28;
                        } else {
                            nVar = nVarM4;
                            boolean z49 = z43;
                            observableBoolean2 = observableBoolean11;
                            zE = zE17;
                            observableBooleanI4 = observableBooleanI5;
                            z8 = z49;
                            z5 = z44;
                            zE3 = zE18;
                            zE4 = false;
                            fVar = fVarB4;
                            bVarE4 = bVarE5;
                            z2 = zE16;
                            z38 = zE20;
                            z3 = z42;
                            dVar = dVarC;
                            long j29 = j3;
                            observableBoolean = observableBooleanZ5;
                            o0VarT4 = o0VarT5;
                            observableBooleanP4 = null;
                            j15 = j29;
                        }
                    } else {
                        i1Var = i1VarB5;
                        j14 = 1378419478625L;
                        j4 = j2;
                        f3 = 0.0f;
                        observableBooleanP4 = null;
                        nVar = null;
                        fVar = null;
                        observableBoolean2 = null;
                        observableBooleanI4 = null;
                        dVar = null;
                        bVarE4 = null;
                        z5 = false;
                        z38 = false;
                        iE6 = 0;
                        zE = false;
                        z8 = false;
                        z2 = false;
                        z3 = false;
                        zE3 = false;
                        zE4 = false;
                        j15 = j3;
                        observableBoolean = null;
                        o0VarT4 = null;
                    }
                    j16 = j4 & 1387274436608L;
                    if (j16 != 0) {
                        if (kVar != null) {
                            cVarF5 = kVar.f4();
                        } else {
                            cVarF5 = null;
                        }
                        if (cVarF5 != null) {
                            ObservableBoolean observableBoolean19 = cVarF5.n;
                            in.swiggy.android.discovery.backToTop.c cVar3 = cVarF5;
                            observableField2 = cVarF5.f41651i;
                            observableBoolean10 = observableBoolean19;
                            cVar2 = cVar3;
                        } else {
                            cVar2 = cVarF5;
                            observableBoolean10 = null;
                            observableField2 = null;
                        }
                        R(32, observableBoolean10);
                        R(33, observableField2);
                        if (observableBoolean10 != null) {
                            zE5 = observableBoolean10.e();
                        } else {
                            zE5 = false;
                        }
                        if (j16 != 0) {
                            if (zE5) {
                                j15 |= 16;
                            } else {
                                j15 |= 8;
                            }
                        }
                        if (observableField2 != null) {
                            f5 = (Float) observableField2.e();
                        } else {
                            f5 = null;
                        }
                        fD = androidx.databinding.z.D(f5);
                    } else {
                        fD = 0.0f;
                        cVar2 = null;
                        zE5 = false;
                    }
                    if ((j4 & 1378419511409L) != 0) {
                        if (kVar != null) {
                            f0VarC4 = kVar.C4();
                        } else {
                            f0VarC4 = null;
                        }
                        if ((j4 & 1378419511345L) != 0) {
                            if (f0VarC4 != null) {
                                observableIntH2 = f0VarC4.h();
                                observableInt2 = f0VarC4.o;
                            } else {
                                observableInt2 = null;
                                observableIntH2 = null;
                            }
                            f2 = fD;
                            R(0, observableIntH2);
                            R(20, observableInt2);
                            if (observableIntH2 != null) {
                                iE8 = observableIntH2.e();
                            } else {
                                iE8 = 0;
                            }
                            if (observableInt2 != null) {
                                int i14 = iE8;
                                iE7 = observableInt2.e();
                                i11 = i14;
                            } else {
                                i11 = iE8;
                            }
                            if ((j4 & j14) != 0) {
                                if (f0VarC4 != null) {
                                    observableBooleanK = f0VarC4.k();
                                } else {
                                    observableBooleanK = null;
                                }
                                i12 = i11;
                                R(29, observableBooleanK);
                                if (observableBooleanK != null) {
                                    zE14 = observableBooleanK.e();
                                } else {
                                    zE14 = false;
                                }
                                if ((j4 & 1375197200448L) != 0) {
                                    if (zE14) {
                                        j15 |= 256;
                                    } else {
                                        j15 |= 128;
                                    }
                                }
                            } else {
                                i12 = i11;
                                zE14 = false;
                            }
                            if ((j4 & 1374389534720L) != 0 || f0VarC4 == null) {
                                int i15 = iE7;
                                z39 = zE14;
                                i3 = i15;
                                i2 = i12;
                            } else {
                                int i16 = iE7;
                                z39 = zE14;
                                i3 = i16;
                                int i17 = i12;
                                iIntValue = ((Number) f0VarC4.t.getF87262a()).intValue() + f0VarC4.f42209d.a();
                                i2 = i17;
                            }
                            if ((j4 & 1374389536768L) != 0) {
                                if (kVar != null) {
                                    observableInt = kVar.S2;
                                } else {
                                    observableInt = null;
                                }
                                z40 = z39;
                                R(11, observableInt);
                                iE2 = observableInt != null ? observableInt.e() : 0;
                                if ((j4 & 1378419511345L) != 0) {
                                    if (kVar != null) {
                                        iVarL5 = kVar.L4();
                                    } else {
                                        iVarL5 = null;
                                    }
                                    j17 = j4 & 1378419478561L;
                                    if (j17 != 0) {
                                        if (iVarL5 != null) {
                                            observableIntE = iVarL5.e();
                                        } else {
                                            observableIntE = null;
                                        }
                                        i8 = iE5;
                                        R(12, observableIntE);
                                        int iE9 = observableIntE != null ? observableIntE.e() : 0;
                                        if (iVarL5 != null) {
                                            observableBoolean9 = iVarL5.w;
                                        } else {
                                            observableBoolean9 = null;
                                        }
                                        i9 = iE9;
                                        R(31, observableBoolean9);
                                        if (observableBoolean9 != null) {
                                            zE13 = observableBoolean9.e();
                                        } else {
                                            zE13 = false;
                                        }
                                        if ((j4 & 1377611841553L) != 0) {
                                            if (zE13) {
                                                j15 |= 4096;
                                            } else {
                                                j15 |= 2048;
                                            }
                                        }
                                        j5 = j15;
                                        if (j17 != 0) {
                                            if (kVar != null) {
                                                int i18 = iE6;
                                                z41 = z40;
                                                z = true;
                                                z4 = zE13;
                                                iW4 = kVar.W4(i18, i9, i8, z41, zE, z8, z4);
                                                i10 = i18;
                                            } else {
                                                z4 = zE13;
                                                i10 = iE6;
                                                z41 = z40;
                                                z = true;
                                                iW4 = 0;
                                            }
                                            if (kVar != 0) {
                                                yVar = yVarS5;
                                                zE2 = z38;
                                                i4 = i10;
                                                iP4 = kVar.p4(i3, i2, iW4, z38);
                                                iVarL4 = iVarL5;
                                                z7 = z41;
                                            }
                                            cVar = cVar2;
                                        } else {
                                            iVarL5 = iVarL5;
                                            z4 = zE13;
                                            z38 = z38;
                                            kVar = kVar;
                                            i10 = iE6;
                                            z41 = z40;
                                            z = true;
                                        }
                                        yVar = yVarS5;
                                        zE2 = z38;
                                        i4 = i10;
                                        z7 = z41;
                                        iP4 = 0;
                                        iVarL4 = iVarL5;
                                        cVar = cVar2;
                                    } else {
                                        i8 = iE5;
                                    }
                                    if (iVarL5 != null) {
                                        observableBoolean9 = iVarL5.w;
                                    } else {
                                        observableBoolean9 = null;
                                    }
                                    i9 = iE9;
                                    R(31, observableBoolean9);
                                    if (observableBoolean9 != null) {
                                        zE13 = observableBoolean9.e();
                                    } else {
                                        zE13 = false;
                                    }
                                    if ((j4 & 1377611841553L) != 0) {
                                        if (zE13) {
                                            j15 |= 4096;
                                        } else {
                                            j15 |= 2048;
                                        }
                                    }
                                    j5 = j15;
                                    if (j17 != 0) {
                                        if (kVar != null) {
                                            int i19 = iE6;
                                            z41 = z40;
                                            z = true;
                                            z4 = zE13;
                                            iW4 = kVar.W4(i19, i9, i8, z41, zE, z8, z4);
                                            i10 = i19;
                                        } else {
                                            z4 = zE13;
                                            i10 = iE6;
                                            z41 = z40;
                                            z = true;
                                            iW4 = 0;
                                        }
                                        if (kVar != 0) {
                                            yVar = yVarS5;
                                            zE2 = z38;
                                            i4 = i10;
                                            iP4 = kVar.p4(i3, i2, iW4, z38);
                                            iVarL4 = iVarL5;
                                            z7 = z41;
                                        }
                                        cVar = cVar2;
                                    } else {
                                        iVarL5 = iVarL5;
                                        z4 = zE13;
                                        z38 = z38;
                                        kVar = kVar;
                                        i10 = iE6;
                                        z41 = z40;
                                        z = true;
                                    }
                                    yVar = yVarS5;
                                    zE2 = z38;
                                    i4 = i10;
                                    z7 = z41;
                                    iP4 = 0;
                                    iVarL4 = iVarL5;
                                    cVar = cVar2;
                                } else {
                                    boolean z50 = z38;
                                    kVar = kVar;
                                    int i20 = iE6;
                                    boolean z51 = z40;
                                    z = true;
                                    in.swiggy.android.discovery.usecases.y yVar3 = yVarS5;
                                    i3 = i3;
                                    b2Var = b2Var;
                                    yVar = yVar3;
                                    zE2 = z50;
                                    j5 = j15;
                                    zE = zE;
                                    z8 = z8;
                                    nVar = nVar;
                                    fVar = fVar;
                                    i1Var = i1Var;
                                    dVar = dVar;
                                    z3 = z3;
                                    z5 = z5;
                                    cVar = cVar2;
                                    z4 = false;
                                    o0VarT4 = o0VarT4;
                                    i4 = i20;
                                    z7 = z51;
                                    cVarF4 = cVarF4;
                                    iE = iE;
                                    z2 = z2;
                                    f3 = f3;
                                    iP4 = 0;
                                    observableBoolean = observableBoolean;
                                    iVarL4 = null;
                                    f2 = f2;
                                }
                            } else {
                                z40 = z39;
                            }
                            if ((j4 & 1378419511345L) != 0) {
                                if (kVar != null) {
                                    iVarL5 = kVar.L4();
                                } else {
                                    iVarL5 = null;
                                }
                                j17 = j4 & 1378419478561L;
                                if (j17 != 0) {
                                    if (iVarL5 != null) {
                                        observableIntE = iVarL5.e();
                                    } else {
                                        observableIntE = null;
                                    }
                                    i8 = iE5;
                                    R(12, observableIntE);
                                    if (observableIntE != null) {
                                    }
                                    if (iVarL5 != null) {
                                        observableBoolean9 = iVarL5.w;
                                    } else {
                                        observableBoolean9 = null;
                                    }
                                    i9 = iE9;
                                    R(31, observableBoolean9);
                                    if (observableBoolean9 != null) {
                                        zE13 = observableBoolean9.e();
                                    } else {
                                        zE13 = false;
                                    }
                                    if ((j4 & 1377611841553L) != 0) {
                                        if (zE13) {
                                            j15 |= 4096;
                                        } else {
                                            j15 |= 2048;
                                        }
                                    }
                                    j5 = j15;
                                    if (j17 != 0) {
                                        if (kVar != null) {
                                            int i110 = iE6;
                                            z41 = z40;
                                            z = true;
                                            z4 = zE13;
                                            iW4 = kVar.W4(i110, i9, i8, z41, zE, z8, z4);
                                            i10 = i110;
                                        } else {
                                            z4 = zE13;
                                            i10 = iE6;
                                            z41 = z40;
                                            z = true;
                                            iW4 = 0;
                                        }
                                        if (kVar != 0) {
                                            yVar = yVarS5;
                                            zE2 = z38;
                                            i4 = i10;
                                            iP4 = kVar.p4(i3, i2, iW4, z38);
                                            iVarL4 = iVarL5;
                                            z7 = z41;
                                        }
                                        cVar = cVar2;
                                    } else {
                                        iVarL5 = iVarL5;
                                        z4 = zE13;
                                        z38 = z38;
                                        kVar = kVar;
                                        i10 = iE6;
                                        z41 = z40;
                                        z = true;
                                    }
                                    yVar = yVarS5;
                                    zE2 = z38;
                                    i4 = i10;
                                    z7 = z41;
                                    iP4 = 0;
                                    iVarL4 = iVarL5;
                                    cVar = cVar2;
                                } else {
                                    i8 = iE5;
                                }
                                if (iVarL5 != null) {
                                    observableBoolean9 = iVarL5.w;
                                } else {
                                    observableBoolean9 = null;
                                }
                                i9 = iE9;
                                R(31, observableBoolean9);
                                if (observableBoolean9 != null) {
                                    zE13 = observableBoolean9.e();
                                } else {
                                    zE13 = false;
                                }
                                if ((j4 & 1377611841553L) != 0) {
                                    if (zE13) {
                                        j15 |= 4096;
                                    } else {
                                        j15 |= 2048;
                                    }
                                }
                                j5 = j15;
                                if (j17 != 0) {
                                    if (kVar != null) {
                                        int i111 = iE6;
                                        z41 = z40;
                                        z = true;
                                        z4 = zE13;
                                        iW4 = kVar.W4(i111, i9, i8, z41, zE, z8, z4);
                                        i10 = i111;
                                    } else {
                                        z4 = zE13;
                                        i10 = iE6;
                                        z41 = z40;
                                        z = true;
                                        iW4 = 0;
                                    }
                                    if (kVar != 0) {
                                        yVar = yVarS5;
                                        zE2 = z38;
                                        i4 = i10;
                                        iP4 = kVar.p4(i3, i2, iW4, z38);
                                        iVarL4 = iVarL5;
                                        z7 = z41;
                                    }
                                    cVar = cVar2;
                                } else {
                                    iVarL5 = iVarL5;
                                    z4 = zE13;
                                    z38 = z38;
                                    kVar = kVar;
                                    i10 = iE6;
                                    z41 = z40;
                                    z = true;
                                }
                                yVar = yVarS5;
                                zE2 = z38;
                                i4 = i10;
                                z7 = z41;
                                iP4 = 0;
                                iVarL4 = iVarL5;
                                cVar = cVar2;
                            } else {
                                boolean z52 = z38;
                                kVar = kVar;
                                int i21 = iE6;
                                boolean z53 = z40;
                                z = true;
                                in.swiggy.android.discovery.usecases.y yVar4 = yVarS5;
                                i3 = i3;
                                b2Var = b2Var;
                                yVar = yVar4;
                                zE2 = z52;
                                j5 = j15;
                                zE = zE;
                                z8 = z8;
                                nVar = nVar;
                                fVar = fVar;
                                i1Var = i1Var;
                                dVar = dVar;
                                z3 = z3;
                                z5 = z5;
                                cVar = cVar2;
                                z4 = false;
                                o0VarT4 = o0VarT4;
                                i4 = i21;
                                z7 = z53;
                                cVarF4 = cVarF4;
                                iE = iE;
                                z2 = z2;
                                f3 = f3;
                                iP4 = 0;
                                observableBoolean = observableBoolean;
                                iVarL4 = null;
                                f2 = f2;
                            }
                        } else {
                            zE5 = zE5;
                            f2 = fD;
                            i11 = 0;
                        }
                        iE7 = 0;
                        if ((j4 & j14) != 0) {
                            if (f0VarC4 != null) {
                                observableBooleanK = f0VarC4.k();
                            } else {
                                observableBooleanK = null;
                            }
                            i12 = i11;
                            R(29, observableBooleanK);
                            if (observableBooleanK != null) {
                                zE14 = observableBooleanK.e();
                            } else {
                                zE14 = false;
                            }
                            if ((j4 & 1375197200448L) != 0) {
                                if (zE14) {
                                    j15 |= 256;
                                } else {
                                    j15 |= 128;
                                }
                            }
                        } else {
                            i12 = i11;
                            zE14 = false;
                        }
                        if ((j4 & 1374389534720L) != 0) {
                        }
                        int i112 = iE7;
                        z39 = zE14;
                        i3 = i112;
                        i2 = i12;
                    } else {
                        zE5 = zE5;
                        f2 = fD;
                        i3 = 0;
                        z39 = false;
                        i2 = 0;
                    }
                    iIntValue = 0;
                    if ((j4 & 1374389536768L) != 0) {
                        if (kVar != null) {
                            observableInt = kVar.S2;
                        } else {
                            observableInt = null;
                        }
                        z40 = z39;
                        R(11, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j4 & 1378419511345L) != 0) {
                            if (kVar != null) {
                                iVarL5 = kVar.L4();
                            } else {
                                iVarL5 = null;
                            }
                            j17 = j4 & 1378419478561L;
                            if (j17 != 0) {
                                if (iVarL5 != null) {
                                    observableIntE = iVarL5.e();
                                } else {
                                    observableIntE = null;
                                }
                                i8 = iE5;
                                R(12, observableIntE);
                                if (observableIntE != null) {
                                }
                                if (iVarL5 != null) {
                                    observableBoolean9 = iVarL5.w;
                                } else {
                                    observableBoolean9 = null;
                                }
                                i9 = iE9;
                                R(31, observableBoolean9);
                                if (observableBoolean9 != null) {
                                    zE13 = observableBoolean9.e();
                                } else {
                                    zE13 = false;
                                }
                                if ((j4 & 1377611841553L) != 0) {
                                    if (zE13) {
                                        j15 |= 4096;
                                    } else {
                                        j15 |= 2048;
                                    }
                                }
                                j5 = j15;
                                if (j17 != 0) {
                                    if (kVar != null) {
                                        int i113 = iE6;
                                        z41 = z40;
                                        z = true;
                                        z4 = zE13;
                                        iW4 = kVar.W4(i113, i9, i8, z41, zE, z8, z4);
                                        i10 = i113;
                                    } else {
                                        z4 = zE13;
                                        i10 = iE6;
                                        z41 = z40;
                                        z = true;
                                        iW4 = 0;
                                    }
                                    if (kVar != 0) {
                                        yVar = yVarS5;
                                        zE2 = z38;
                                        i4 = i10;
                                        iP4 = kVar.p4(i3, i2, iW4, z38);
                                        iVarL4 = iVarL5;
                                        z7 = z41;
                                    }
                                    cVar = cVar2;
                                } else {
                                    iVarL5 = iVarL5;
                                    z4 = zE13;
                                    z38 = z38;
                                    kVar = kVar;
                                    i10 = iE6;
                                    z41 = z40;
                                    z = true;
                                }
                                yVar = yVarS5;
                                zE2 = z38;
                                i4 = i10;
                                z7 = z41;
                                iP4 = 0;
                                iVarL4 = iVarL5;
                                cVar = cVar2;
                            } else {
                                i8 = iE5;
                            }
                            if (iVarL5 != null) {
                                observableBoolean9 = iVarL5.w;
                            } else {
                                observableBoolean9 = null;
                            }
                            i9 = iE9;
                            R(31, observableBoolean9);
                            if (observableBoolean9 != null) {
                                zE13 = observableBoolean9.e();
                            } else {
                                zE13 = false;
                            }
                            if ((j4 & 1377611841553L) != 0) {
                                if (zE13) {
                                    j15 |= 4096;
                                } else {
                                    j15 |= 2048;
                                }
                            }
                            j5 = j15;
                            if (j17 != 0) {
                                if (kVar != null) {
                                    int i114 = iE6;
                                    z41 = z40;
                                    z = true;
                                    z4 = zE13;
                                    iW4 = kVar.W4(i114, i9, i8, z41, zE, z8, z4);
                                    i10 = i114;
                                } else {
                                    z4 = zE13;
                                    i10 = iE6;
                                    z41 = z40;
                                    z = true;
                                    iW4 = 0;
                                }
                                if (kVar != 0) {
                                    yVar = yVarS5;
                                    zE2 = z38;
                                    i4 = i10;
                                    iP4 = kVar.p4(i3, i2, iW4, z38);
                                    iVarL4 = iVarL5;
                                    z7 = z41;
                                }
                                cVar = cVar2;
                            } else {
                                iVarL5 = iVarL5;
                                z4 = zE13;
                                z38 = z38;
                                kVar = kVar;
                                i10 = iE6;
                                z41 = z40;
                                z = true;
                            }
                            yVar = yVarS5;
                            zE2 = z38;
                            i4 = i10;
                            z7 = z41;
                            iP4 = 0;
                            iVarL4 = iVarL5;
                            cVar = cVar2;
                        } else {
                            boolean z54 = z38;
                            kVar = kVar;
                            int i22 = iE6;
                            boolean z55 = z40;
                            z = true;
                            in.swiggy.android.discovery.usecases.y yVar5 = yVarS5;
                            i3 = i3;
                            b2Var = b2Var;
                            yVar = yVar5;
                            zE2 = z54;
                            j5 = j15;
                            zE = zE;
                            z8 = z8;
                            nVar = nVar;
                            fVar = fVar;
                            i1Var = i1Var;
                            dVar = dVar;
                            z3 = z3;
                            z5 = z5;
                            cVar = cVar2;
                            z4 = false;
                            o0VarT4 = o0VarT4;
                            i4 = i22;
                            z7 = z55;
                            cVarF4 = cVarF4;
                            iE = iE;
                            z2 = z2;
                            f3 = f3;
                            iP4 = 0;
                            observableBoolean = observableBoolean;
                            iVarL4 = null;
                            f2 = f2;
                        }
                    } else {
                        z40 = z39;
                    }
                    if ((j4 & 1378419511345L) != 0) {
                        if (kVar != null) {
                            iVarL5 = kVar.L4();
                        } else {
                            iVarL5 = null;
                        }
                        j17 = j4 & 1378419478561L;
                        if (j17 != 0) {
                            if (iVarL5 != null) {
                                observableIntE = iVarL5.e();
                            } else {
                                observableIntE = null;
                            }
                            i8 = iE5;
                            R(12, observableIntE);
                            if (observableIntE != null) {
                            }
                            if (iVarL5 != null) {
                                observableBoolean9 = iVarL5.w;
                            } else {
                                observableBoolean9 = null;
                            }
                            i9 = iE9;
                            R(31, observableBoolean9);
                            if (observableBoolean9 != null) {
                                zE13 = observableBoolean9.e();
                            } else {
                                zE13 = false;
                            }
                            if ((j4 & 1377611841553L) != 0) {
                                if (zE13) {
                                    j15 |= 4096;
                                } else {
                                    j15 |= 2048;
                                }
                            }
                            j5 = j15;
                            if (j17 != 0) {
                                if (kVar != null) {
                                    int i115 = iE6;
                                    z41 = z40;
                                    z = true;
                                    z4 = zE13;
                                    iW4 = kVar.W4(i115, i9, i8, z41, zE, z8, z4);
                                    i10 = i115;
                                } else {
                                    z4 = zE13;
                                    i10 = iE6;
                                    z41 = z40;
                                    z = true;
                                    iW4 = 0;
                                }
                                if (kVar != 0) {
                                    yVar = yVarS5;
                                    zE2 = z38;
                                    i4 = i10;
                                    iP4 = kVar.p4(i3, i2, iW4, z38);
                                    iVarL4 = iVarL5;
                                    z7 = z41;
                                }
                                cVar = cVar2;
                            } else {
                                iVarL5 = iVarL5;
                                z4 = zE13;
                                z38 = z38;
                                kVar = kVar;
                                i10 = iE6;
                                z41 = z40;
                                z = true;
                            }
                            yVar = yVarS5;
                            zE2 = z38;
                            i4 = i10;
                            z7 = z41;
                            iP4 = 0;
                            iVarL4 = iVarL5;
                            cVar = cVar2;
                        } else {
                            i8 = iE5;
                        }
                        if (iVarL5 != null) {
                            observableBoolean9 = iVarL5.w;
                        } else {
                            observableBoolean9 = null;
                        }
                        i9 = iE9;
                        R(31, observableBoolean9);
                        if (observableBoolean9 != null) {
                            zE13 = observableBoolean9.e();
                        } else {
                            zE13 = false;
                        }
                        if ((j4 & 1377611841553L) != 0) {
                            if (zE13) {
                                j15 |= 4096;
                            } else {
                                j15 |= 2048;
                            }
                        }
                        j5 = j15;
                        if (j17 != 0) {
                            if (kVar != null) {
                                int i116 = iE6;
                                z41 = z40;
                                z = true;
                                z4 = zE13;
                                iW4 = kVar.W4(i116, i9, i8, z41, zE, z8, z4);
                                i10 = i116;
                            } else {
                                z4 = zE13;
                                i10 = iE6;
                                z41 = z40;
                                z = true;
                                iW4 = 0;
                            }
                            if (kVar != 0) {
                                yVar = yVarS5;
                                zE2 = z38;
                                i4 = i10;
                                iP4 = kVar.p4(i3, i2, iW4, z38);
                                iVarL4 = iVarL5;
                                z7 = z41;
                            }
                            cVar = cVar2;
                        } else {
                            iVarL5 = iVarL5;
                            z4 = zE13;
                            z38 = z38;
                            kVar = kVar;
                            i10 = iE6;
                            z41 = z40;
                            z = true;
                        }
                        yVar = yVarS5;
                        zE2 = z38;
                        i4 = i10;
                        z7 = z41;
                        iP4 = 0;
                        iVarL4 = iVarL5;
                        cVar = cVar2;
                    } else {
                        boolean z56 = z38;
                        kVar = kVar;
                        int i23 = iE6;
                        boolean z57 = z40;
                        z = true;
                        in.swiggy.android.discovery.usecases.y yVar6 = yVarS5;
                        i3 = i3;
                        b2Var = b2Var;
                        yVar = yVar6;
                        zE2 = z56;
                        j5 = j15;
                        zE = zE;
                        z8 = z8;
                        nVar = nVar;
                        fVar = fVar;
                        i1Var = i1Var;
                        dVar = dVar;
                        z3 = z3;
                        z5 = z5;
                        cVar = cVar2;
                        z4 = false;
                        o0VarT4 = o0VarT4;
                        i4 = i23;
                        z7 = z57;
                        cVarF4 = cVarF4;
                        iE = iE;
                        z2 = z2;
                        f3 = f3;
                        iP4 = 0;
                        observableBoolean = observableBoolean;
                        iVarL4 = null;
                        f2 = f2;
                    }
                } else {
                    cVarF4 = null;
                }
            } else {
                yVarS5 = null;
                cVarF4 = null;
            }
            iE5 = 0;
            j13 = j2 & 1443109013248L;
            if (j13 != 0) {
                if (kVar != null) {
                    b2VarY4 = kVar.Y4();
                } else {
                    b2VarY4 = null;
                }
                if (b2VarY4 != null) {
                    observableBoolean15 = b2VarY4.f42791l;
                } else {
                    observableBoolean15 = null;
                }
                R(8, observableBoolean15);
                if (observableBoolean15 != null) {
                    zE21 = observableBoolean15.e();
                } else {
                    zE21 = false;
                }
                if (j13 != 0) {
                    if (zE21) {
                        j3 |= FileUtils.ONE_KB;
                    } else {
                        j3 |= 512;
                    }
                }
                z6 = zE21;
                b2Var = b2VarY4;
            } else {
                b2Var = null;
                z6 = false;
            }
            if ((j2 & 1374389534728L) == 0) {
                iE = 0;
            } else {
                if (kVar != null) {
                    observableInt4 = kVar.Y3;
                } else {
                    observableInt4 = null;
                }
                R(3, observableInt4);
                if (observableInt4 != null) {
                    iE = observableInt4.e();
                } else {
                    iE = 0;
                }
            }
            if ((1619038549239L & j2) != 0) {
                if (kVar != null) {
                    o0VarT5 = kVar.t4();
                } else {
                    o0VarT5 = null;
                }
                if ((j2 & 1374389534720L) != 0) {
                    if (o0VarT5 != null) {
                        jVarN4 = o0VarT5.n4();
                        bVarE5 = o0VarT5.e4();
                    } else {
                        jVarN4 = null;
                        bVarE5 = null;
                    }
                    if (jVarN4 != null) {
                        dVarC = jVarN4.c();
                    } else {
                        dVarC = null;
                    }
                } else {
                    dVarC = null;
                    bVarE5 = null;
                }
                if ((j2 & 1378419478625L) != 0) {
                    if (o0VarT5 != null) {
                        fVarB4 = o0VarT5.b4();
                        j14 = 1378419478625L;
                    } else {
                        j14 = 1378419478625L;
                        fVarB4 = null;
                    }
                    if ((j2 & 1375197200448L) == 0) {
                        zE16 = false;
                    } else {
                        if (fVarB4 != null) {
                            observableBoolean14 = fVarB4.f42821g;
                        } else {
                            observableBoolean14 = null;
                        }
                        R(6, observableBoolean14);
                        if (observableBoolean14 != null) {
                            zE16 = observableBoolean14.e();
                        } else {
                            zE16 = false;
                        }
                    }
                    if (fVarB4 != null) {
                        observableBoolean13 = fVarB4.f42823i;
                        observableInt3 = fVarB4.f42819e;
                    } else {
                        observableBoolean13 = null;
                        observableInt3 = null;
                    }
                    i1Var = i1VarB5;
                    R(18, observableBoolean13);
                    R(21, observableInt3);
                    if (observableBoolean13 != null) {
                        zE15 = observableBoolean13.e();
                    } else {
                        zE15 = false;
                    }
                    if (observableInt3 != null) {
                        iE6 = observableInt3.e();
                    } else {
                        iE6 = 0;
                    }
                    if ((j2 & 1378419478561L) != 0) {
                        if (fVarB4 != null) {
                            observableBoolean11 = fVarB4.f42822h;
                        } else {
                            observableBoolean11 = null;
                        }
                        R(28, observableBoolean11);
                        if (observableBoolean11 != null) {
                            zE17 = observableBoolean11.e();
                        } else {
                            zE17 = false;
                        }
                        if ((j2 & 1374657970176L) != 0) {
                            z42 = !zE17;
                        } else {
                            z42 = false;
                        }
                    } else {
                        observableBoolean11 = null;
                    }
                    if ((j2 & 1409823081474L) != 0) {
                        if (o0VarT5 != null) {
                            observableBooleanI5 = o0VarT5.i4();
                        } else {
                            observableBooleanI5 = null;
                        }
                        z43 = zE15;
                        R(10, observableBooleanI5);
                        if (observableBooleanI5 != null) {
                            zE18 = observableBooleanI5.e();
                        } else {
                            zE18 = false;
                        }
                        if ((j2 & 1408749274112L) != 0) {
                            if (zE18) {
                                j2 |= 4398046511104L;
                            } else {
                                j2 |= 2199023255552L;
                            }
                        }
                        if ((j2 & 1375463343106L) != 0) {
                            if (zE18) {
                                j2 |= 4503599627370496L;
                            } else {
                                j2 |= 2251799813685248L;
                            }
                        }
                        if ((j2 & 1409823015938L) != 0) {
                            if (zE18) {
                                j3 |= 1;
                            } else {
                                j2 |= Long.MIN_VALUE;
                            }
                        }
                        if ((j2 & 1374389601280L) != 0) {
                            if (zE18) {
                                j3 |= 262144;
                            } else {
                                j3 |= 131072;
                            }
                        }
                    } else {
                        z43 = zE15;
                        observableBooleanI5 = null;
                        zE18 = false;
                    }
                    j18 = j2 & 1374389542912L;
                    if (j18 != 0) {
                        if (o0VarT5 != null) {
                            observableField3 = o0VarT5.s4;
                        } else {
                            observableField3 = null;
                        }
                        j21 = j2;
                        R(13, observableField3);
                        if (observableField3 != null) {
                            num2 = (Integer) observableField3.e();
                        } else {
                            num2 = null;
                        }
                        if (androidx.databinding.z.F(num2) == 0) {
                            z45 = true;
                        } else {
                            z45 = false;
                        }
                        if (j18 != 0) {
                            if (z45) {
                                j23 = 18014398509481984L;
                            } else {
                                j23 = 9007199254740992L;
                            }
                            j22 = j21 | j23;
                        } else {
                            j22 = j21;
                        }
                        frameLayout = this.B;
                        if (z45) {
                            resources = frameLayout.getResources();
                            i13 = in.swiggy.android.commonsui.ui.g.dimen_56dp;
                        } else {
                            resources = frameLayout.getResources();
                            i13 = in.swiggy.android.commonapp.f.dimen_0dp;
                        }
                        dimension = resources.getDimension(i13);
                        j2 = j22;
                    } else {
                        dimension = 0.0f;
                    }
                    j19 = j2 & 1511862042624L;
                    f3 = dimension;
                    if (j19 != 0) {
                        if (o0VarT5 != null) {
                            observableBoolean12 = o0VarT5.O3;
                        } else {
                            observableBoolean12 = null;
                        }
                        j4 = j2;
                        R(25, observableBoolean12);
                        if (observableBoolean12 != null) {
                            zE19 = observableBoolean12.e();
                        } else {
                            zE19 = false;
                        }
                        if (j19 != 0) {
                            if (zE19) {
                                j3 |= 64;
                            } else {
                                j3 |= 32;
                            }
                        }
                    } else {
                        j4 = j2;
                        zE19 = false;
                    }
                    if ((j4 & 1374456643584L) != 0) {
                        if (o0VarT5 != null) {
                            nVarM4 = o0VarT5.m4();
                        } else {
                            nVarM4 = null;
                        }
                        R(26, nVarM4);
                    } else {
                        nVarM4 = null;
                    }
                    if ((j4 & 1378419511349L) != 0) {
                        if (o0VarT5 != null) {
                            observableBooleanZ5 = o0VarT5.Z4();
                        } else {
                            observableBooleanZ5 = null;
                        }
                        z44 = zE19;
                        R(30, observableBooleanZ5);
                        if (observableBooleanZ5 != null) {
                            zE20 = observableBooleanZ5.e();
                        } else {
                            zE20 = false;
                        }
                        if ((j4 & 4503599627370496L) != 0) {
                            if (zE20) {
                                j4 |= 281474976710656L;
                            } else {
                                j4 |= 140737488355328L;
                            }
                        }
                        if ((j4 & 1375463276548L) != 0) {
                            if (zE20) {
                                j3 |= 16384;
                            } else {
                                j3 |= 8192;
                            }
                        }
                    } else {
                        z44 = zE19;
                        observableBooleanZ5 = null;
                        zE20 = false;
                    }
                    j20 = j4 & 1443109142656L;
                    if (j20 != 0) {
                        if (o0VarT5 != null) {
                            observableBooleanP5 = o0VarT5.p4();
                        } else {
                            observableBooleanP5 = null;
                        }
                        nVar = nVarM4;
                        R(36, observableBooleanP5);
                        if (observableBooleanP5 != null) {
                            zE4 = observableBooleanP5.e();
                        } else {
                            zE4 = false;
                        }
                        if (j20 != 0) {
                            if (zE4) {
                                j4 |= 288230376151711744L;
                            } else {
                                j4 |= 144115188075855872L;
                            }
                        }
                        boolean z410 = z43;
                        observableBoolean2 = observableBoolean11;
                        zE = zE17;
                        observableBooleanI4 = observableBooleanI5;
                        z8 = z410;
                        zE3 = zE18;
                        bVarE4 = bVarE5;
                        z2 = zE16;
                        z38 = zE20;
                        z3 = z42;
                        dVar = dVarC;
                        ObservableBoolean observableBoolean110 = observableBooleanZ5;
                        observableBooleanP4 = observableBooleanP5;
                        z5 = z44;
                        fVar = fVarB4;
                        long j210 = j3;
                        observableBoolean = observableBoolean110;
                        o0VarT4 = o0VarT5;
                        j15 = j210;
                    } else {
                        nVar = nVarM4;
                        boolean z411 = z43;
                        observableBoolean2 = observableBoolean11;
                        zE = zE17;
                        observableBooleanI4 = observableBooleanI5;
                        z8 = z411;
                        z5 = z44;
                        zE3 = zE18;
                        zE4 = false;
                        fVar = fVarB4;
                        bVarE4 = bVarE5;
                        z2 = zE16;
                        z38 = zE20;
                        z3 = z42;
                        dVar = dVarC;
                        long j211 = j3;
                        observableBoolean = observableBooleanZ5;
                        o0VarT4 = o0VarT5;
                        observableBooleanP4 = null;
                        j15 = j211;
                    }
                } else {
                    i1Var = i1VarB5;
                    j14 = 1378419478625L;
                    fVarB4 = null;
                    observableBoolean11 = null;
                    zE15 = false;
                    zE16 = false;
                    iE6 = 0;
                }
                zE17 = false;
                z42 = false;
                if ((j2 & 1409823081474L) != 0) {
                    if (o0VarT5 != null) {
                        observableBooleanI5 = o0VarT5.i4();
                    } else {
                        observableBooleanI5 = null;
                    }
                    z43 = zE15;
                    R(10, observableBooleanI5);
                    if (observableBooleanI5 != null) {
                        zE18 = observableBooleanI5.e();
                    } else {
                        zE18 = false;
                    }
                    if ((j2 & 1408749274112L) != 0) {
                        if (zE18) {
                            j2 |= 4398046511104L;
                        } else {
                            j2 |= 2199023255552L;
                        }
                    }
                    if ((j2 & 1375463343106L) != 0) {
                        if (zE18) {
                            j2 |= 4503599627370496L;
                        } else {
                            j2 |= 2251799813685248L;
                        }
                    }
                    if ((j2 & 1409823015938L) != 0) {
                        if (zE18) {
                            j3 |= 1;
                        } else {
                            j2 |= Long.MIN_VALUE;
                        }
                    }
                    if ((j2 & 1374389601280L) != 0) {
                        if (zE18) {
                            j3 |= 262144;
                        } else {
                            j3 |= 131072;
                        }
                    }
                } else {
                    z43 = zE15;
                    observableBooleanI5 = null;
                    zE18 = false;
                }
                j18 = j2 & 1374389542912L;
                if (j18 != 0) {
                    if (o0VarT5 != null) {
                        observableField3 = o0VarT5.s4;
                    } else {
                        observableField3 = null;
                    }
                    j21 = j2;
                    R(13, observableField3);
                    if (observableField3 != null) {
                        num2 = (Integer) observableField3.e();
                    } else {
                        num2 = null;
                    }
                    if (androidx.databinding.z.F(num2) == 0) {
                        z45 = true;
                    } else {
                        z45 = false;
                    }
                    if (j18 != 0) {
                        if (z45) {
                            j23 = 18014398509481984L;
                        } else {
                            j23 = 9007199254740992L;
                        }
                        j22 = j21 | j23;
                    } else {
                        j22 = j21;
                    }
                    frameLayout = this.B;
                    if (z45) {
                        resources = frameLayout.getResources();
                        i13 = in.swiggy.android.commonsui.ui.g.dimen_56dp;
                    } else {
                        resources = frameLayout.getResources();
                        i13 = in.swiggy.android.commonapp.f.dimen_0dp;
                    }
                    dimension = resources.getDimension(i13);
                    j2 = j22;
                } else {
                    dimension = 0.0f;
                }
                j19 = j2 & 1511862042624L;
                f3 = dimension;
                if (j19 != 0) {
                    if (o0VarT5 != null) {
                        observableBoolean12 = o0VarT5.O3;
                    } else {
                        observableBoolean12 = null;
                    }
                    j4 = j2;
                    R(25, observableBoolean12);
                    if (observableBoolean12 != null) {
                        zE19 = observableBoolean12.e();
                    } else {
                        zE19 = false;
                    }
                    if (j19 != 0) {
                        if (zE19) {
                            j3 |= 64;
                        } else {
                            j3 |= 32;
                        }
                    }
                } else {
                    j4 = j2;
                    zE19 = false;
                }
                if ((j4 & 1374456643584L) != 0) {
                    if (o0VarT5 != null) {
                        nVarM4 = o0VarT5.m4();
                    } else {
                        nVarM4 = null;
                    }
                    R(26, nVarM4);
                } else {
                    nVarM4 = null;
                }
                if ((j4 & 1378419511349L) != 0) {
                    if (o0VarT5 != null) {
                        observableBooleanZ5 = o0VarT5.Z4();
                    } else {
                        observableBooleanZ5 = null;
                    }
                    z44 = zE19;
                    R(30, observableBooleanZ5);
                    if (observableBooleanZ5 != null) {
                        zE20 = observableBooleanZ5.e();
                    } else {
                        zE20 = false;
                    }
                    if ((j4 & 4503599627370496L) != 0) {
                        if (zE20) {
                            j4 |= 281474976710656L;
                        } else {
                            j4 |= 140737488355328L;
                        }
                    }
                    if ((j4 & 1375463276548L) != 0) {
                        if (zE20) {
                            j3 |= 16384;
                        } else {
                            j3 |= 8192;
                        }
                    }
                } else {
                    z44 = zE19;
                    observableBooleanZ5 = null;
                    zE20 = false;
                }
                j20 = j4 & 1443109142656L;
                if (j20 != 0) {
                    if (o0VarT5 != null) {
                        observableBooleanP5 = o0VarT5.p4();
                    } else {
                        observableBooleanP5 = null;
                    }
                    nVar = nVarM4;
                    R(36, observableBooleanP5);
                    if (observableBooleanP5 != null) {
                        zE4 = observableBooleanP5.e();
                    } else {
                        zE4 = false;
                    }
                    if (j20 != 0) {
                        if (zE4) {
                            j4 |= 288230376151711744L;
                        } else {
                            j4 |= 144115188075855872L;
                        }
                    }
                    boolean z412 = z43;
                    observableBoolean2 = observableBoolean11;
                    zE = zE17;
                    observableBooleanI4 = observableBooleanI5;
                    z8 = z412;
                    zE3 = zE18;
                    bVarE4 = bVarE5;
                    z2 = zE16;
                    z38 = zE20;
                    z3 = z42;
                    dVar = dVarC;
                    ObservableBoolean observableBoolean111 = observableBooleanZ5;
                    observableBooleanP4 = observableBooleanP5;
                    z5 = z44;
                    fVar = fVarB4;
                    long j212 = j3;
                    observableBoolean = observableBoolean111;
                    o0VarT4 = o0VarT5;
                    j15 = j212;
                } else {
                    nVar = nVarM4;
                    boolean z413 = z43;
                    observableBoolean2 = observableBoolean11;
                    zE = zE17;
                    observableBooleanI4 = observableBooleanI5;
                    z8 = z413;
                    z5 = z44;
                    zE3 = zE18;
                    zE4 = false;
                    fVar = fVarB4;
                    bVarE4 = bVarE5;
                    z2 = zE16;
                    z38 = zE20;
                    z3 = z42;
                    dVar = dVarC;
                    long j213 = j3;
                    observableBoolean = observableBooleanZ5;
                    o0VarT4 = o0VarT5;
                    observableBooleanP4 = null;
                    j15 = j213;
                }
            } else {
                i1Var = i1VarB5;
                j14 = 1378419478625L;
                j4 = j2;
                f3 = 0.0f;
                observableBooleanP4 = null;
                nVar = null;
                fVar = null;
                observableBoolean2 = null;
                observableBooleanI4 = null;
                dVar = null;
                bVarE4 = null;
                z5 = false;
                z38 = false;
                iE6 = 0;
                zE = false;
                z8 = false;
                z2 = false;
                z3 = false;
                zE3 = false;
                zE4 = false;
                j15 = j3;
                observableBoolean = null;
                o0VarT4 = null;
            }
            j16 = j4 & 1387274436608L;
            if (j16 != 0) {
                if (kVar != null) {
                    cVarF5 = kVar.f4();
                } else {
                    cVarF5 = null;
                }
                if (cVarF5 != null) {
                    ObservableBoolean observableBoolean112 = cVarF5.n;
                    in.swiggy.android.discovery.backToTop.c cVar4 = cVarF5;
                    observableField2 = cVarF5.f41651i;
                    observableBoolean10 = observableBoolean112;
                    cVar2 = cVar4;
                } else {
                    cVar2 = cVarF5;
                    observableBoolean10 = null;
                    observableField2 = null;
                }
                R(32, observableBoolean10);
                R(33, observableField2);
                if (observableBoolean10 != null) {
                    zE5 = observableBoolean10.e();
                } else {
                    zE5 = false;
                }
                if (j16 != 0) {
                    if (zE5) {
                        j15 |= 16;
                    } else {
                        j15 |= 8;
                    }
                }
                if (observableField2 != null) {
                    f5 = (Float) observableField2.e();
                } else {
                    f5 = null;
                }
                fD = androidx.databinding.z.D(f5);
            } else {
                fD = 0.0f;
                cVar2 = null;
                zE5 = false;
            }
            if ((j4 & 1378419511409L) != 0) {
                if (kVar != null) {
                    f0VarC4 = kVar.C4();
                } else {
                    f0VarC4 = null;
                }
                if ((j4 & 1378419511345L) != 0) {
                    if (f0VarC4 != null) {
                        observableIntH2 = f0VarC4.h();
                        observableInt2 = f0VarC4.o;
                    } else {
                        observableInt2 = null;
                        observableIntH2 = null;
                    }
                    f2 = fD;
                    R(0, observableIntH2);
                    R(20, observableInt2);
                    if (observableIntH2 != null) {
                        iE8 = observableIntH2.e();
                    } else {
                        iE8 = 0;
                    }
                    if (observableInt2 != null) {
                        int i117 = iE8;
                        iE7 = observableInt2.e();
                        i11 = i117;
                    } else {
                        i11 = iE8;
                    }
                    if ((j4 & j14) != 0) {
                        if (f0VarC4 != null) {
                            observableBooleanK = f0VarC4.k();
                        } else {
                            observableBooleanK = null;
                        }
                        i12 = i11;
                        R(29, observableBooleanK);
                        if (observableBooleanK != null) {
                            zE14 = observableBooleanK.e();
                        } else {
                            zE14 = false;
                        }
                        if ((j4 & 1375197200448L) != 0) {
                            if (zE14) {
                                j15 |= 256;
                            } else {
                                j15 |= 128;
                            }
                        }
                    } else {
                        i12 = i11;
                        zE14 = false;
                    }
                    if ((j4 & 1374389534720L) != 0) {
                    }
                    int i118 = iE7;
                    z39 = zE14;
                    i3 = i118;
                    i2 = i12;
                } else {
                    zE5 = zE5;
                    f2 = fD;
                    i11 = 0;
                }
                iE7 = 0;
                if ((j4 & j14) != 0) {
                    if (f0VarC4 != null) {
                        observableBooleanK = f0VarC4.k();
                    } else {
                        observableBooleanK = null;
                    }
                    i12 = i11;
                    R(29, observableBooleanK);
                    if (observableBooleanK != null) {
                        zE14 = observableBooleanK.e();
                    } else {
                        zE14 = false;
                    }
                    if ((j4 & 1375197200448L) != 0) {
                        if (zE14) {
                            j15 |= 256;
                        } else {
                            j15 |= 128;
                        }
                    }
                } else {
                    i12 = i11;
                    zE14 = false;
                }
                if ((j4 & 1374389534720L) != 0) {
                }
                int i119 = iE7;
                z39 = zE14;
                i3 = i119;
                i2 = i12;
            } else {
                zE5 = zE5;
                f2 = fD;
                i3 = 0;
                z39 = false;
                i2 = 0;
            }
            iIntValue = 0;
            if ((j4 & 1374389536768L) != 0) {
                if (kVar != null) {
                    observableInt = kVar.S2;
                } else {
                    observableInt = null;
                }
                z40 = z39;
                R(11, observableInt);
                if (observableInt != null) {
                }
                if ((j4 & 1378419511345L) != 0) {
                    if (kVar != null) {
                        iVarL5 = kVar.L4();
                    } else {
                        iVarL5 = null;
                    }
                    j17 = j4 & 1378419478561L;
                    if (j17 != 0) {
                        if (iVarL5 != null) {
                            observableIntE = iVarL5.e();
                        } else {
                            observableIntE = null;
                        }
                        i8 = iE5;
                        R(12, observableIntE);
                        if (observableIntE != null) {
                        }
                        if (iVarL5 != null) {
                            observableBoolean9 = iVarL5.w;
                        } else {
                            observableBoolean9 = null;
                        }
                        i9 = iE9;
                        R(31, observableBoolean9);
                        if (observableBoolean9 != null) {
                            zE13 = observableBoolean9.e();
                        } else {
                            zE13 = false;
                        }
                        if ((j4 & 1377611841553L) != 0) {
                            if (zE13) {
                                j15 |= 4096;
                            } else {
                                j15 |= 2048;
                            }
                        }
                        j5 = j15;
                        if (j17 != 0) {
                            if (kVar != null) {
                                int i1110 = iE6;
                                z41 = z40;
                                z = true;
                                z4 = zE13;
                                iW4 = kVar.W4(i1110, i9, i8, z41, zE, z8, z4);
                                i10 = i1110;
                            } else {
                                z4 = zE13;
                                i10 = iE6;
                                z41 = z40;
                                z = true;
                                iW4 = 0;
                            }
                            if (kVar != 0) {
                                yVar = yVarS5;
                                zE2 = z38;
                                i4 = i10;
                                iP4 = kVar.p4(i3, i2, iW4, z38);
                                iVarL4 = iVarL5;
                                z7 = z41;
                            }
                            cVar = cVar2;
                        } else {
                            iVarL5 = iVarL5;
                            z4 = zE13;
                            z38 = z38;
                            kVar = kVar;
                            i10 = iE6;
                            z41 = z40;
                            z = true;
                        }
                        yVar = yVarS5;
                        zE2 = z38;
                        i4 = i10;
                        z7 = z41;
                        iP4 = 0;
                        iVarL4 = iVarL5;
                        cVar = cVar2;
                    } else {
                        i8 = iE5;
                    }
                    if (iVarL5 != null) {
                        observableBoolean9 = iVarL5.w;
                    } else {
                        observableBoolean9 = null;
                    }
                    i9 = iE9;
                    R(31, observableBoolean9);
                    if (observableBoolean9 != null) {
                        zE13 = observableBoolean9.e();
                    } else {
                        zE13 = false;
                    }
                    if ((j4 & 1377611841553L) != 0) {
                        if (zE13) {
                            j15 |= 4096;
                        } else {
                            j15 |= 2048;
                        }
                    }
                    j5 = j15;
                    if (j17 != 0) {
                        if (kVar != null) {
                            int i1111 = iE6;
                            z41 = z40;
                            z = true;
                            z4 = zE13;
                            iW4 = kVar.W4(i1111, i9, i8, z41, zE, z8, z4);
                            i10 = i1111;
                        } else {
                            z4 = zE13;
                            i10 = iE6;
                            z41 = z40;
                            z = true;
                            iW4 = 0;
                        }
                        if (kVar != 0) {
                            yVar = yVarS5;
                            zE2 = z38;
                            i4 = i10;
                            iP4 = kVar.p4(i3, i2, iW4, z38);
                            iVarL4 = iVarL5;
                            z7 = z41;
                        }
                        cVar = cVar2;
                    } else {
                        iVarL5 = iVarL5;
                        z4 = zE13;
                        z38 = z38;
                        kVar = kVar;
                        i10 = iE6;
                        z41 = z40;
                        z = true;
                    }
                    yVar = yVarS5;
                    zE2 = z38;
                    i4 = i10;
                    z7 = z41;
                    iP4 = 0;
                    iVarL4 = iVarL5;
                    cVar = cVar2;
                } else {
                    boolean z58 = z38;
                    kVar = kVar;
                    int i24 = iE6;
                    boolean z59 = z40;
                    z = true;
                    in.swiggy.android.discovery.usecases.y yVar7 = yVarS5;
                    i3 = i3;
                    b2Var = b2Var;
                    yVar = yVar7;
                    zE2 = z58;
                    j5 = j15;
                    zE = zE;
                    z8 = z8;
                    nVar = nVar;
                    fVar = fVar;
                    i1Var = i1Var;
                    dVar = dVar;
                    z3 = z3;
                    z5 = z5;
                    cVar = cVar2;
                    z4 = false;
                    o0VarT4 = o0VarT4;
                    i4 = i24;
                    z7 = z59;
                    cVarF4 = cVarF4;
                    iE = iE;
                    z2 = z2;
                    f3 = f3;
                    iP4 = 0;
                    observableBoolean = observableBoolean;
                    iVarL4 = null;
                    f2 = f2;
                }
            } else {
                z40 = z39;
            }
            if ((j4 & 1378419511345L) != 0) {
                if (kVar != null) {
                    iVarL5 = kVar.L4();
                } else {
                    iVarL5 = null;
                }
                j17 = j4 & 1378419478561L;
                if (j17 != 0) {
                    if (iVarL5 != null) {
                        observableIntE = iVarL5.e();
                    } else {
                        observableIntE = null;
                    }
                    i8 = iE5;
                    R(12, observableIntE);
                    if (observableIntE != null) {
                    }
                    if (iVarL5 != null) {
                        observableBoolean9 = iVarL5.w;
                    } else {
                        observableBoolean9 = null;
                    }
                    i9 = iE9;
                    R(31, observableBoolean9);
                    if (observableBoolean9 != null) {
                        zE13 = observableBoolean9.e();
                    } else {
                        zE13 = false;
                    }
                    if ((j4 & 1377611841553L) != 0) {
                        if (zE13) {
                            j15 |= 4096;
                        } else {
                            j15 |= 2048;
                        }
                    }
                    j5 = j15;
                    if (j17 != 0) {
                        if (kVar != null) {
                            int i1112 = iE6;
                            z41 = z40;
                            z = true;
                            z4 = zE13;
                            iW4 = kVar.W4(i1112, i9, i8, z41, zE, z8, z4);
                            i10 = i1112;
                        } else {
                            z4 = zE13;
                            i10 = iE6;
                            z41 = z40;
                            z = true;
                            iW4 = 0;
                        }
                        if (kVar != 0) {
                            yVar = yVarS5;
                            zE2 = z38;
                            i4 = i10;
                            iP4 = kVar.p4(i3, i2, iW4, z38);
                            iVarL4 = iVarL5;
                            z7 = z41;
                        }
                        cVar = cVar2;
                    } else {
                        iVarL5 = iVarL5;
                        z4 = zE13;
                        z38 = z38;
                        kVar = kVar;
                        i10 = iE6;
                        z41 = z40;
                        z = true;
                    }
                    yVar = yVarS5;
                    zE2 = z38;
                    i4 = i10;
                    z7 = z41;
                    iP4 = 0;
                    iVarL4 = iVarL5;
                    cVar = cVar2;
                } else {
                    i8 = iE5;
                }
                if (iVarL5 != null) {
                    observableBoolean9 = iVarL5.w;
                } else {
                    observableBoolean9 = null;
                }
                i9 = iE9;
                R(31, observableBoolean9);
                if (observableBoolean9 != null) {
                    zE13 = observableBoolean9.e();
                } else {
                    zE13 = false;
                }
                if ((j4 & 1377611841553L) != 0) {
                    if (zE13) {
                        j15 |= 4096;
                    } else {
                        j15 |= 2048;
                    }
                }
                j5 = j15;
                if (j17 != 0) {
                    if (kVar != null) {
                        int i1113 = iE6;
                        z41 = z40;
                        z = true;
                        z4 = zE13;
                        iW4 = kVar.W4(i1113, i9, i8, z41, zE, z8, z4);
                        i10 = i1113;
                    } else {
                        z4 = zE13;
                        i10 = iE6;
                        z41 = z40;
                        z = true;
                        iW4 = 0;
                    }
                    if (kVar != 0) {
                        yVar = yVarS5;
                        zE2 = z38;
                        i4 = i10;
                        iP4 = kVar.p4(i3, i2, iW4, z38);
                        iVarL4 = iVarL5;
                        z7 = z41;
                    }
                    cVar = cVar2;
                } else {
                    iVarL5 = iVarL5;
                    z4 = zE13;
                    z38 = z38;
                    kVar = kVar;
                    i10 = iE6;
                    z41 = z40;
                    z = true;
                }
                yVar = yVarS5;
                zE2 = z38;
                i4 = i10;
                z7 = z41;
                iP4 = 0;
                iVarL4 = iVarL5;
                cVar = cVar2;
            } else {
                boolean z510 = z38;
                kVar = kVar;
                int i25 = iE6;
                boolean z511 = z40;
                z = true;
                in.swiggy.android.discovery.usecases.y yVar8 = yVarS5;
                i3 = i3;
                b2Var = b2Var;
                yVar = yVar8;
                zE2 = z510;
                j5 = j15;
                zE = zE;
                z8 = z8;
                nVar = nVar;
                fVar = fVar;
                i1Var = i1Var;
                dVar = dVar;
                z3 = z3;
                z5 = z5;
                cVar = cVar2;
                z4 = false;
                o0VarT4 = o0VarT4;
                i4 = i25;
                z7 = z511;
                cVarF4 = cVarF4;
                iE = iE;
                z2 = z2;
                f3 = f3;
                iP4 = 0;
                observableBoolean = observableBoolean;
                iVarL4 = null;
                f2 = f2;
            }
        } else {
            kVar = kVar;
            z = true;
            j4 = j2;
            j5 = j3;
            f2 = 0.0f;
            f3 = 0.0f;
            b2Var = null;
            i1Var = null;
            fVar = null;
            dVar = null;
            cVar = null;
            iVarL4 = null;
            cVarF4 = null;
            yVar = null;
            observableBoolean = null;
            observableBoolean2 = null;
            o0VarT4 = null;
            observableBooleanI4 = null;
            bVarE4 = null;
            observableBooleanP4 = null;
            nVar = null;
            i2 = 0;
            i3 = 0;
            iE = 0;
            z2 = false;
            z3 = false;
            i4 = 0;
            z4 = false;
            zE = false;
            z5 = false;
            z6 = false;
            iP4 = 0;
            iIntValue = 0;
            iE2 = 0;
            z7 = false;
            zE2 = false;
            zE3 = false;
            zE4 = false;
            zE5 = false;
            z8 = false;
        }
        if ((j5 & 7216) != 0) {
            if ((j5 & 16) == 0 || kVar == null) {
                z9 = z2;
                z10 = z4;
            } else {
                z10 = z4;
                z9 = z2;
                z37 = kVar.f42242d.c() == BusinessLine.Instamart ? z : false;
                if ((j5 & 3072) != 0) {
                    if (kVar != null) {
                        yVarS4 = kVar.s4();
                    } else {
                        yVarS4 = yVar;
                    }
                    if ((j5 & FileUtils.ONE_KB) != 0) {
                        z12 = z37;
                        if (yVarS4 != null) {
                            observableBoolean8 = yVarS4.y1;
                        } else {
                            observableBoolean8 = null;
                        }
                        yVar2 = yVarS4;
                        R(9, observableBoolean8);
                        zE12 = observableBoolean8 != null ? observableBoolean8.e() : false;
                        if ((j5 & 2048) != 0) {
                            if (yVar2 != null) {
                                cVarF4 = yVar2.f4();
                            }
                            if (cVarF4 != null) {
                                observableIntG = cVarF4.g();
                            } else {
                                observableIntG = null;
                            }
                            z11 = zE12;
                            R(15, observableIntG);
                            if (observableIntG != null) {
                                iE4 = observableIntG.e();
                            }
                        } else {
                            z11 = zE12;
                        }
                        iE4 = 0;
                    } else {
                        yVar2 = yVarS4;
                        z12 = z37;
                    }
                    if ((j5 & 2048) != 0) {
                        if (yVar2 != null) {
                            cVarF4 = yVar2.f4();
                        }
                        if (cVarF4 != null) {
                            observableIntG = cVarF4.g();
                        } else {
                            observableIntG = null;
                        }
                        z11 = zE12;
                        R(15, observableIntG);
                        if (observableIntG != null) {
                            iE4 = observableIntG.e();
                        }
                    } else {
                        z11 = zE12;
                    }
                    iE4 = 0;
                } else {
                    z12 = z37;
                    yVar2 = yVar;
                    iE4 = 0;
                    z11 = false;
                }
                if ((j5 & 4128) != 0) {
                    if (kVar != null) {
                        iVarL4 = kVar.L4();
                    }
                    iVar = iVarL4;
                    if ((j5 & 4096) != 0) {
                        if (iVar != null) {
                            observableIntH = iVar.h();
                        } else {
                            observableIntH = null;
                        }
                        i5 = i4;
                        R(4, observableIntH);
                        iE3 = observableIntH != null ? observableIntH.e() : 0;
                        if ((j5 & 32) != 0) {
                            if (iVar != null) {
                                observableBoolean7 = iVar.x;
                            } else {
                                observableBoolean7 = null;
                            }
                            R(37, observableBoolean7);
                            if (observableBoolean7 != null) {
                                zE6 = observableBoolean7.e();
                                yVar2 = yVar2;
                            }
                        }
                    } else {
                        iE4 = iE4;
                        i5 = i4;
                    }
                    if ((j5 & 32) != 0) {
                        if (iVar != null) {
                            observableBoolean7 = iVar.x;
                        } else {
                            observableBoolean7 = null;
                        }
                        R(37, observableBoolean7);
                        if (observableBoolean7 != null) {
                            zE6 = observableBoolean7.e();
                            yVar2 = yVar2;
                        }
                    }
                } else {
                    iE4 = iE4;
                    i5 = i4;
                    iE3 = 0;
                }
                zE6 = false;
            }
            if ((j5 & 3072) != 0) {
                if (kVar != null) {
                    yVarS4 = kVar.s4();
                } else {
                    yVarS4 = yVar;
                }
                if ((j5 & FileUtils.ONE_KB) != 0) {
                    z12 = z37;
                    if (yVarS4 != null) {
                        observableBoolean8 = yVarS4.y1;
                    } else {
                        observableBoolean8 = null;
                    }
                    yVar2 = yVarS4;
                    R(9, observableBoolean8);
                    if (observableBoolean8 != null) {
                    }
                    if ((j5 & 2048) != 0) {
                        if (yVar2 != null) {
                            cVarF4 = yVar2.f4();
                        }
                        if (cVarF4 != null) {
                            observableIntG = cVarF4.g();
                        } else {
                            observableIntG = null;
                        }
                        z11 = zE12;
                        R(15, observableIntG);
                        if (observableIntG != null) {
                            iE4 = observableIntG.e();
                        }
                    } else {
                        z11 = zE12;
                    }
                    iE4 = 0;
                } else {
                    yVar2 = yVarS4;
                    z12 = z37;
                }
                if ((j5 & 2048) != 0) {
                    if (yVar2 != null) {
                        cVarF4 = yVar2.f4();
                    }
                    if (cVarF4 != null) {
                        observableIntG = cVarF4.g();
                    } else {
                        observableIntG = null;
                    }
                    z11 = zE12;
                    R(15, observableIntG);
                    if (observableIntG != null) {
                        iE4 = observableIntG.e();
                    }
                } else {
                    z11 = zE12;
                }
                iE4 = 0;
            } else {
                z12 = z37;
                yVar2 = yVar;
                iE4 = 0;
                z11 = false;
            }
            if ((j5 & 4128) != 0) {
                if (kVar != null) {
                    iVarL4 = kVar.L4();
                }
                iVar = iVarL4;
                if ((j5 & 4096) != 0) {
                    if (iVar != null) {
                        observableIntH = iVar.h();
                    } else {
                        observableIntH = null;
                    }
                    i5 = i4;
                    R(4, observableIntH);
                    if (observableIntH != null) {
                    }
                    if ((j5 & 32) != 0) {
                        if (iVar != null) {
                            observableBoolean7 = iVar.x;
                        } else {
                            observableBoolean7 = null;
                        }
                        R(37, observableBoolean7);
                        if (observableBoolean7 != null) {
                            zE6 = observableBoolean7.e();
                            yVar2 = yVar2;
                        }
                    }
                } else {
                    iE4 = iE4;
                    i5 = i4;
                }
                if ((j5 & 32) != 0) {
                    if (iVar != null) {
                        observableBoolean7 = iVar.x;
                    } else {
                        observableBoolean7 = null;
                    }
                    R(37, observableBoolean7);
                    if (observableBoolean7 != null) {
                        zE6 = observableBoolean7.e();
                        yVar2 = yVar2;
                    }
                }
            } else {
                iE4 = iE4;
                i5 = i4;
                iE3 = 0;
            }
            zE6 = false;
        } else {
            z9 = z2;
            i5 = i4;
            z10 = z4;
            yVar2 = yVar;
            iE3 = 0;
            zE6 = false;
            z11 = false;
            iE4 = 0;
            z12 = false;
        }
        if ((j5 & 256) != 0) {
            ObservableBoolean observableBoolean20 = fVar != null ? fVar.f42822h : observableBoolean2;
            i6 = iE3;
            R(28, observableBoolean20);
            if (observableBoolean20 != null) {
                zE = observableBoolean20.e();
            }
        } else {
            i6 = iE3;
        }
        if ((j4 & 1387274436608L) != 0) {
            if (!zE5) {
                z12 = false;
            }
            z13 = z12;
        } else {
            z13 = false;
        }
        long j30 = j4 & 1511862042624L;
        if (j30 != 0) {
            if (z5) {
                zE6 = z;
            }
            if (j30 != 0) {
                j5 |= zE6 ? 4L : 2L;
            }
            if (zE6) {
                dimension2 = this.I.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_6dp);
            }
        }
        float f6 = dimension2;
        if ((j4 & 1375197200448L) != 0) {
            if (!z7) {
                zE = false;
            }
            z14 = zE;
        } else {
            z14 = false;
        }
        long j31 = j4 & 1443109013248L;
        if (j31 != 0) {
            if (!z6) {
                z11 = false;
            }
            if (j31 != 0) {
                j4 = z11 ? j4 | 70368744177664L : j4 | 35184372088832L;
            }
        } else {
            z11 = false;
        }
        if ((j4 & 1377611841553L) != 0) {
            if (z10) {
                iE4 = i6;
            }
            i7 = iE4;
        } else {
            i7 = 0;
        }
        if ((j4 & 70368744177664L) != 0) {
            if (kVar != null) {
                o0VarT4 = kVar.t4();
            }
            if (o0VarT4 != null) {
                observableBooleanI4 = o0VarT4.i4();
            }
            ObservableBoolean observableBoolean21 = observableBooleanI4;
            R(10, observableBoolean21);
            if (observableBoolean21 != null) {
                zE3 = observableBoolean21.e();
            }
            if ((j4 & 1408749274112L) != 0) {
                j4 = zE3 ? j4 | 4398046511104L : j4 | 2199023255552L;
            }
            if ((j4 & 1375463343106L) != 0) {
                j4 = zE3 ? j4 | 4503599627370496L : j4 | 2251799813685248L;
            }
            if ((j4 & 1409823015938L) != 0) {
                if (zE3) {
                    j5 |= 1;
                } else {
                    j4 |= Long.MIN_VALUE;
                }
            }
            if ((j4 & 1374389601280L) != 0) {
                j5 = zE3 ? j5 | 262144 : j5 | 131072;
            }
            z15 = !zE3;
        } else {
            z15 = false;
        }
        long j32 = j4 & 1443109013248L;
        if (j32 != 0) {
            if (!z11) {
                z15 = false;
            }
            if (j32 != 0) {
                j4 = z15 ? j4 | 17592186044416L : j4 | 8796093022208L;
            }
        } else {
            z15 = false;
        }
        boolean z60 = z15;
        if ((j4 & 4525589859926016L) == 0 && (j5 & 262145) == 0) {
            observableBooleanD6 = null;
            observableBoolean4 = null;
            o0Var = o0VarT4;
            z18 = zE2;
            zE9 = false;
            z17 = false;
            zE7 = false;
        } else {
            if (kVar != null) {
                o0VarT4 = kVar.t4();
            }
            if ((j5 & 262144) != 0) {
                if (o0VarT4 != null) {
                    bVarE4 = o0VarT4.e4();
                }
                observableBooleanS3 = bVarE4 != null ? bVarE4.S3() : null;
                R(16, observableBooleanS3);
                zE7 = observableBooleanS3 != null ? observableBooleanS3.e() : false;
                j6 = j4 & 4503599627370496L;
                if (j6 == 0 || (j5 & 1) != 0) {
                    if (o0VarT4 != null) {
                        observableBooleanZ4 = o0VarT4.Z4();
                    } else {
                        observableBooleanZ4 = observableBoolean;
                    }
                    observableBoolean3 = observableBooleanS3;
                    R(30, observableBooleanZ4);
                    if (observableBooleanZ4 != null) {
                        zE2 = observableBooleanZ4.e();
                    }
                    if (j6 != 0) {
                        if (zE2) {
                            j4 |= 281474976710656L;
                        } else {
                            j4 |= 140737488355328L;
                        }
                    }
                    if ((j4 & 1375463276548L) != 0) {
                        if (zE2) {
                            j5 |= 16384;
                        } else {
                            j5 |= 8192;
                        }
                    }
                    z16 = (j5 & 1) != 0 ? !zE2 : false;
                    if ((j4 & 4398046511104L) != 0) {
                        if (o0VarT4 != null) {
                            observableBooleanD5 = o0VarT4.d5();
                        } else {
                            observableBooleanD5 = null;
                        }
                        z17 = z16;
                        R(35, observableBooleanD5);
                        zE8 = observableBooleanD5 != null ? observableBooleanD5.e() : false;
                        if ((j4 & 17592186044416L) != 0) {
                            if (o0VarT4 != null) {
                                observableBooleanP4 = o0VarT4.p4();
                            }
                            zE9 = zE8;
                            observableBooleanD6 = observableBooleanD5;
                            observableBoolean5 = observableBooleanP4;
                            R(36, observableBoolean5);
                            if (observableBoolean5 != null) {
                                zE4 = observableBoolean5.e();
                            }
                            if ((j4 & 1443109142656L) != 0) {
                                if (zE4) {
                                    j4 |= 288230376151711744L;
                                } else {
                                    j4 |= 144115188075855872L;
                                }
                            }
                        } else {
                            zE9 = zE8;
                            observableBooleanD6 = observableBooleanD5;
                        }
                        observableBoolean4 = observableBoolean3;
                        o0Var = o0VarT4;
                        z18 = zE2;
                    } else {
                        z17 = z16;
                        observableBooleanD5 = null;
                    }
                    if ((j4 & 17592186044416L) != 0) {
                        if (o0VarT4 != null) {
                            observableBooleanP4 = o0VarT4.p4();
                        }
                        zE9 = zE8;
                        observableBooleanD6 = observableBooleanD5;
                        observableBoolean5 = observableBooleanP4;
                        R(36, observableBoolean5);
                        if (observableBoolean5 != null) {
                            zE4 = observableBoolean5.e();
                        }
                        if ((j4 & 1443109142656L) != 0) {
                            if (zE4) {
                                j4 |= 288230376151711744L;
                            } else {
                                j4 |= 144115188075855872L;
                            }
                        }
                    } else {
                        zE9 = zE8;
                        observableBooleanD6 = observableBooleanD5;
                    }
                    observableBoolean4 = observableBoolean3;
                    o0Var = o0VarT4;
                    z18 = zE2;
                } else {
                    observableBoolean3 = observableBooleanS3;
                }
                if ((j4 & 4398046511104L) != 0) {
                    if (o0VarT4 != null) {
                        observableBooleanD5 = o0VarT4.d5();
                    } else {
                        observableBooleanD5 = null;
                    }
                    z17 = z16;
                    R(35, observableBooleanD5);
                    if (observableBooleanD5 != null) {
                    }
                    if ((j4 & 17592186044416L) != 0) {
                        if (o0VarT4 != null) {
                            observableBooleanP4 = o0VarT4.p4();
                        }
                        zE9 = zE8;
                        observableBooleanD6 = observableBooleanD5;
                        observableBoolean5 = observableBooleanP4;
                        R(36, observableBoolean5);
                        if (observableBoolean5 != null) {
                            zE4 = observableBoolean5.e();
                        }
                        if ((j4 & 1443109142656L) != 0) {
                            if (zE4) {
                                j4 |= 288230376151711744L;
                            } else {
                                j4 |= 144115188075855872L;
                            }
                        }
                    } else {
                        zE9 = zE8;
                        observableBooleanD6 = observableBooleanD5;
                    }
                    observableBoolean4 = observableBoolean3;
                    o0Var = o0VarT4;
                    z18 = zE2;
                } else {
                    z17 = z16;
                    observableBooleanD5 = null;
                }
                if ((j4 & 17592186044416L) != 0) {
                    if (o0VarT4 != null) {
                        observableBooleanP4 = o0VarT4.p4();
                    }
                    zE9 = zE8;
                    observableBooleanD6 = observableBooleanD5;
                    observableBoolean5 = observableBooleanP4;
                    R(36, observableBoolean5);
                    if (observableBoolean5 != null) {
                        zE4 = observableBoolean5.e();
                    }
                    if ((j4 & 1443109142656L) != 0) {
                        if (zE4) {
                            j4 |= 288230376151711744L;
                        } else {
                            j4 |= 144115188075855872L;
                        }
                    }
                } else {
                    zE9 = zE8;
                    observableBooleanD6 = observableBooleanD5;
                }
                observableBoolean4 = observableBoolean3;
                o0Var = o0VarT4;
                z18 = zE2;
            } else {
                observableBooleanS3 = null;
            }
            j6 = j4 & 4503599627370496L;
            if (j6 == 0) {
                if (o0VarT4 != null) {
                    observableBooleanZ4 = o0VarT4.Z4();
                } else {
                    observableBooleanZ4 = observableBoolean;
                }
                observableBoolean3 = observableBooleanS3;
                R(30, observableBooleanZ4);
                if (observableBooleanZ4 != null) {
                    zE2 = observableBooleanZ4.e();
                }
                if (j6 != 0) {
                    if (zE2) {
                        j4 |= 281474976710656L;
                    } else {
                        j4 |= 140737488355328L;
                    }
                }
                if ((j4 & 1375463276548L) != 0) {
                    if (zE2) {
                        j5 |= 16384;
                    } else {
                        j5 |= 8192;
                    }
                }
                if ((j5 & 1) != 0) {
                }
            } else {
                if (o0VarT4 != null) {
                    observableBooleanZ4 = o0VarT4.Z4();
                } else {
                    observableBooleanZ4 = observableBoolean;
                }
                observableBoolean3 = observableBooleanS3;
                R(30, observableBooleanZ4);
                if (observableBooleanZ4 != null) {
                    zE2 = observableBooleanZ4.e();
                }
                if (j6 != 0) {
                    if (zE2) {
                        j4 |= 281474976710656L;
                    } else {
                        j4 |= 140737488355328L;
                    }
                }
                if ((j4 & 1375463276548L) != 0) {
                    if (zE2) {
                        j5 |= 16384;
                    } else {
                        j5 |= 8192;
                    }
                }
                if ((j5 & 1) != 0) {
                }
            }
            if ((j4 & 4398046511104L) != 0) {
                if (o0VarT4 != null) {
                    observableBooleanD5 = o0VarT4.d5();
                } else {
                    observableBooleanD5 = null;
                }
                z17 = z16;
                R(35, observableBooleanD5);
                if (observableBooleanD5 != null) {
                }
                if ((j4 & 17592186044416L) != 0) {
                    if (o0VarT4 != null) {
                        observableBooleanP4 = o0VarT4.p4();
                    }
                    zE9 = zE8;
                    observableBooleanD6 = observableBooleanD5;
                    observableBoolean5 = observableBooleanP4;
                    R(36, observableBoolean5);
                    if (observableBoolean5 != null) {
                        zE4 = observableBoolean5.e();
                    }
                    if ((j4 & 1443109142656L) != 0) {
                        if (zE4) {
                            j4 |= 288230376151711744L;
                        } else {
                            j4 |= 144115188075855872L;
                        }
                    }
                } else {
                    zE9 = zE8;
                    observableBooleanD6 = observableBooleanD5;
                }
                observableBoolean4 = observableBoolean3;
                o0Var = o0VarT4;
                z18 = zE2;
            } else {
                z17 = z16;
                observableBooleanD5 = null;
            }
            if ((j4 & 17592186044416L) != 0) {
                if (o0VarT4 != null) {
                    observableBooleanP4 = o0VarT4.p4();
                }
                zE9 = zE8;
                observableBooleanD6 = observableBooleanD5;
                observableBoolean5 = observableBooleanP4;
                R(36, observableBoolean5);
                if (observableBoolean5 != null) {
                    zE4 = observableBoolean5.e();
                }
                if ((j4 & 1443109142656L) != 0) {
                    if (zE4) {
                        j4 |= 288230376151711744L;
                    } else {
                        j4 |= 144115188075855872L;
                    }
                }
            } else {
                zE9 = zE8;
                observableBooleanD6 = observableBooleanD5;
            }
            observableBoolean4 = observableBoolean3;
            o0Var = o0VarT4;
            z18 = zE2;
        }
        if ((j4 & 1408749274112L) != 0) {
            z19 = zE3 ? zE9 : false;
        } else {
            z19 = false;
        }
        int iP5 = ((j4 & 1377611841553L) == 0 || kVar == null) ? 0 : kVar.p4(i3, i2, i7, z18);
        boolean z61 = ((j4 & 1443109013248L) == 0 || !z60) ? false : zE4;
        long j33 = j4 & 1409823015938L;
        if (j33 != 0) {
            if (!zE3) {
                z17 = false;
            }
            if (j33 != 0) {
                j4 = z17 ? j4 | FileUtils.ONE_EB : j4 | 576460752303423488L;
            }
        } else {
            z17 = false;
        }
        if ((j4 & 1374389601280L) != 0) {
            z20 = zE3 ? zE7 : false;
        } else {
            z20 = false;
        }
        if ((j4 & 288230376151711744L) != 0) {
            in.swiggy.android.discovery.usecases.t1 t1VarW4 = o0Var != null ? o0Var.w4() : null;
            ObservableBoolean observableBooleanY3 = t1VarW4 != null ? t1VarW4.Y3() : null;
            R(7, observableBooleanY3);
            z21 = !(observableBooleanY3 != null ? observableBooleanY3.e() : false);
        } else {
            iP5 = iP5;
            z21 = false;
        }
        if ((j4 & 1153062242095202304L) != 0) {
            ObservableBoolean observableBoolean22 = o0Var != null ? o0Var.r4 : null;
            z22 = z21;
            R(z ? 1 : 0, observableBoolean22);
            zE10 = observableBoolean22 != null ? observableBoolean22.e() : false;
            z23 = (j4 & FileUtils.ONE_EB) != 0 ? !zE10 : false;
            if ((j5 & 16384) != 0) {
                z24 = zE10;
                if (o0Var != null) {
                    observableField = o0Var.Y3;
                } else {
                    observableField = null;
                }
                z25 = z23;
                R(2, observableField);
                if (observableField != null) {
                    num = (Integer) observableField.e();
                }
                if ((j4 & 4503599627370496L) != 0) {
                    z24 = false;
                } else if (z18) {
                    z24 = true;
                }
                j7 = j4 & 1443109142656L;
                if (j7 != 0) {
                    if (!zE4) {
                        z22 = false;
                    }
                    if (j7 != 0) {
                        if (z22) {
                            j4 |= FileUtils.ONE_PB;
                        } else {
                            j4 |= 562949953421312L;
                        }
                    }
                } else {
                    z22 = false;
                }
                j8 = j4 & 1409823015938L;
                if (j8 != 0) {
                    if (!z17) {
                        z25 = false;
                    }
                    if (j8 != 0) {
                        if (z25) {
                            j5 |= 65536;
                        } else {
                            j5 |= 32768;
                        }
                    }
                } else {
                    z25 = false;
                }
                if ((j4 & 1375463276548L) != 0) {
                    if (z18 != 0) {
                        iIntValue2 = num.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    numValueOf = Integer.valueOf(iIntValue2);
                } else {
                    numValueOf = null;
                }
                j9 = j4 & 1375463343106L;
                if (j9 != 0) {
                    if (!zE3) {
                        z24 = false;
                    }
                    if (j9 != 0) {
                        if (z24) {
                            j4 |= 4611686018427387904L;
                        } else {
                            j4 |= 2305843009213693952L;
                        }
                    }
                } else {
                    z24 = false;
                }
                if ((j4 & 4611686018427387904L) != 0) {
                    if (o0Var != null) {
                        bVarE4 = o0Var.e4();
                    }
                    if (bVarE4 != null) {
                        observableBooleanS4 = bVarE4.S3();
                    } else {
                        observableBooleanS4 = observableBoolean4;
                    }
                    R(16, observableBooleanS4);
                    if (observableBooleanS4 != null) {
                        zE7 = observableBooleanS4.e();
                    }
                    z26 = !zE7;
                } else {
                    z26 = false;
                }
                bVar = bVarE4;
                if ((j4 & FileUtils.ONE_PB) != 0) {
                    z27 = z26;
                    z28 = z20;
                    ObservableBoolean observableBooleanH4 = o0Var != null ? o0Var.h4() : null;
                    R(17, observableBooleanH4);
                    zE11 = observableBooleanH4 != null ? observableBooleanH4.e() : false;
                    if ((j5 & 65536) != 0) {
                        if (o0Var != null) {
                            observableBooleanD6 = o0Var.d5();
                        }
                        observableBoolean6 = observableBooleanD6;
                        R(35, observableBoolean6);
                        if (observableBoolean6 != null) {
                            zE9 = observableBoolean6.e();
                        }
                        z29 = !zE9;
                    } else {
                        z29 = false;
                    }
                    j10 = j4 & 1443109142656L;
                    if (j10 != 0) {
                        if (!z22) {
                            zE11 = false;
                        }
                        z30 = zE11;
                    } else {
                        z30 = false;
                    }
                    j11 = j4 & 1375463343106L;
                    if (j11 != 0) {
                        if (!z24) {
                            z27 = false;
                        }
                        z31 = z27;
                    } else {
                        z31 = false;
                    }
                    j12 = j4 & 1409823015938L;
                    if (j12 != 0) {
                        if (!z25) {
                            z29 = false;
                        }
                        z32 = z29;
                    } else {
                        z32 = false;
                    }
                    if ((j4 & 1374389534721L) != 0) {
                        f4 = f3;
                        z33 = z32;
                        if (androidx.databinding.z.m() >= 11) {
                            float f7 = i2;
                            this.w.setTranslationY(f7);
                            this.I.setTranslationY(f7);
                        }
                    } else {
                        z33 = z32;
                        f4 = f3;
                    }
                    if ((j4 & 1387274436608L) != 0) {
                        in.swiggy.android.commonsui.bindingadapters.g.w0(this.w, z13, f2, true);
                    }
                    if ((j4 & 1374657970176L) != 0) {
                        k.a.r(this.w, this.N, z3);
                    }
                    if ((j4 & 1374389534720L) != 0) {
                        this.x.Z(cVar);
                        this.A.a0(o0Var);
                        this.A.Z(i1Var);
                        this.D.Z(bVar);
                        if (this.F.m()) {
                            this.F.g().N(143, Integer.valueOf(iIntValue));
                        }
                        if (this.F.m()) {
                            this.F.g().N(225, dVar);
                        }
                        this.G.a0(o0Var);
                        this.H.a0(yVar2);
                        this.J.Z(b2Var);
                    }
                    if ((j4 & 1375463276548L) != 0) {
                        in.swiggy.android.widget.rxcards.viewmodels.rig.o.R(this.y, numValueOf);
                    }
                    if (j10 != 0) {
                        com.facebook.appevents.c.z0(this.z, z30);
                    }
                    if (j12 != 0) {
                        z36 = z33;
                        com.facebook.appevents.c.z0(this.B, z36);
                        if (!this.E.m()) {
                            com.facebook.appevents.c.z0(this.E.l(), z36);
                        }
                        if (this.E.m()) {
                            this.E.g().N(96, Boolean.valueOf(z36));
                        }
                    }
                    if ((j4 & 1374389542912L) != 0) {
                        kotlin.jvm.internal.m.e0(this.B, f4);
                    }
                    if (j11 != 0) {
                        if (this.C.m()) {
                            z35 = z31;
                        } else {
                            z35 = z31;
                            com.facebook.appevents.c.z0(this.C.l(), z35);
                        }
                        if (this.C.m()) {
                            this.C.g().N(96, Boolean.valueOf(z35));
                        }
                    }
                    if ((j4 & 1374456643584L) != 0) {
                        if (this.C.m()) {
                            nVar2 = nVar;
                            this.C.g().N(225, nVar2);
                        } else {
                            nVar2 = nVar;
                        }
                        if (this.E.m()) {
                            this.E.g().N(225, nVar2);
                        }
                    }
                    if ((j4 & 1374389601280L) != 0) {
                        com.facebook.appevents.c.z0(this.D.getRoot(), z28);
                    }
                    if ((j4 & 1374389536768L) != 0 && this.F.m()) {
                        this.F.g().N(23, Integer.valueOf(iE2));
                    }
                    if ((j4 & 1408749274112L) != 0) {
                        if (this.F.m()) {
                            z34 = z19;
                        } else {
                            z34 = z19;
                            com.facebook.appevents.c.z0(this.F.l(), z34);
                        }
                        if (this.F.m()) {
                            this.F.g().N(96, Boolean.valueOf(z34));
                        }
                    }
                    if ((j4 & 1374389534728L) != 0) {
                        com.facebook.appevents.c.k0(this.L, iE);
                    }
                    if ((j4 & 1377611841553L) != 0 && androidx.databinding.z.m() >= 16) {
                        this.L.setBackground(com.google.android.gms.dynamite.f.U(iP5));
                    }
                    if ((j4 & 1374390583296L) != 0) {
                        kotlin.jvm.internal.m.j0(this.M, i3);
                    }
                    if ((j4 & 1375197200448L) != 0) {
                        in.swiggy.android.mvvm.bindingadapters.d.f(this.M, i5, z9, z14, z8);
                    }
                    if ((j4 & FileUtils.ONE_TB) != 0) {
                        this.G.Z(0);
                    }
                    if ((j4 & 1374390059008L) != 0) {
                        this.G.getClass();
                    }
                    if ((j4 & 1511862042624L) != 0 && androidx.databinding.z.m() >= 21) {
                        this.I.setElevation(f6);
                    }
                    if ((j4 & 1378419478561L) != 0 && androidx.databinding.z.m() >= 16) {
                        this.I.setBackground(com.google.android.gms.dynamite.f.U(iP4));
                    }
                    if ((j4 & 1443109013248L) != 0) {
                        com.facebook.appevents.c.z0(this.J.getRoot(), z61);
                    }
                    androidx.databinding.z.i(this.A);
                    androidx.databinding.z.i(this.D);
                    androidx.databinding.z.i(this.x);
                    androidx.databinding.z.i(this.H);
                    androidx.databinding.z.i(this.J);
                    androidx.databinding.z.i(this.G);
                    if (this.C.g() != null) {
                        androidx.databinding.z.i(this.C.g());
                    }
                    if (this.E.g() != null) {
                        androidx.databinding.z.i(this.E.g());
                    }
                    if (this.F.g() != null) {
                        androidx.databinding.z.i(this.F.g());
                    }
                }
                z27 = z26;
                z28 = z20;
                if ((j5 & 65536) != 0) {
                    if (o0Var != null) {
                        observableBooleanD6 = o0Var.d5();
                    }
                    observableBoolean6 = observableBooleanD6;
                    R(35, observableBoolean6);
                    if (observableBoolean6 != null) {
                        zE9 = observableBoolean6.e();
                    }
                    z29 = !zE9;
                } else {
                    z29 = false;
                }
                j10 = j4 & 1443109142656L;
                if (j10 != 0) {
                    if (!z22) {
                        zE11 = false;
                    }
                    z30 = zE11;
                } else {
                    z30 = false;
                }
                j11 = j4 & 1375463343106L;
                if (j11 != 0) {
                    if (!z24) {
                        z27 = false;
                    }
                    z31 = z27;
                } else {
                    z31 = false;
                }
                j12 = j4 & 1409823015938L;
                if (j12 != 0) {
                    if (!z25) {
                        z29 = false;
                    }
                    z32 = z29;
                } else {
                    z32 = false;
                }
                if ((j4 & 1374389534721L) != 0) {
                    f4 = f3;
                    z33 = z32;
                    if (androidx.databinding.z.m() >= 11) {
                        float f8 = i2;
                        this.w.setTranslationY(f8);
                        this.I.setTranslationY(f8);
                    }
                } else {
                    z33 = z32;
                    f4 = f3;
                }
                if ((j4 & 1387274436608L) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.g.w0(this.w, z13, f2, true);
                }
                if ((j4 & 1374657970176L) != 0) {
                    k.a.r(this.w, this.N, z3);
                }
                if ((j4 & 1374389534720L) != 0) {
                    this.x.Z(cVar);
                    this.A.a0(o0Var);
                    this.A.Z(i1Var);
                    this.D.Z(bVar);
                    if (this.F.m()) {
                        this.F.g().N(143, Integer.valueOf(iIntValue));
                    }
                    if (this.F.m()) {
                        this.F.g().N(225, dVar);
                    }
                    this.G.a0(o0Var);
                    this.H.a0(yVar2);
                    this.J.Z(b2Var);
                }
                if ((j4 & 1375463276548L) != 0) {
                    in.swiggy.android.widget.rxcards.viewmodels.rig.o.R(this.y, numValueOf);
                }
                if (j10 != 0) {
                    com.facebook.appevents.c.z0(this.z, z30);
                }
                if (j12 != 0) {
                    z36 = z33;
                    com.facebook.appevents.c.z0(this.B, z36);
                    if (!this.E.m()) {
                        com.facebook.appevents.c.z0(this.E.l(), z36);
                    }
                    if (this.E.m()) {
                        this.E.g().N(96, Boolean.valueOf(z36));
                    }
                }
                if ((j4 & 1374389542912L) != 0) {
                    kotlin.jvm.internal.m.e0(this.B, f4);
                }
                if (j11 != 0) {
                    if (this.C.m()) {
                        z35 = z31;
                        com.facebook.appevents.c.z0(this.C.l(), z35);
                    } else {
                        z35 = z31;
                    }
                    if (this.C.m()) {
                        this.C.g().N(96, Boolean.valueOf(z35));
                    }
                }
                if ((j4 & 1374456643584L) != 0) {
                    if (this.C.m()) {
                        nVar2 = nVar;
                        this.C.g().N(225, nVar2);
                    } else {
                        nVar2 = nVar;
                    }
                    if (this.E.m()) {
                        this.E.g().N(225, nVar2);
                    }
                }
                if ((j4 & 1374389601280L) != 0) {
                    com.facebook.appevents.c.z0(this.D.getRoot(), z28);
                }
                if ((j4 & 1374389536768L) != 0) {
                    this.F.g().N(23, Integer.valueOf(iE2));
                }
                if ((j4 & 1408749274112L) != 0) {
                    if (this.F.m()) {
                        z34 = z19;
                        com.facebook.appevents.c.z0(this.F.l(), z34);
                    } else {
                        z34 = z19;
                    }
                    if (this.F.m()) {
                        this.F.g().N(96, Boolean.valueOf(z34));
                    }
                }
                if ((j4 & 1374389534728L) != 0) {
                    com.facebook.appevents.c.k0(this.L, iE);
                }
                if ((j4 & 1377611841553L) != 0) {
                    this.L.setBackground(com.google.android.gms.dynamite.f.U(iP5));
                }
                if ((j4 & 1374390583296L) != 0) {
                    kotlin.jvm.internal.m.j0(this.M, i3);
                }
                if ((j4 & 1375197200448L) != 0) {
                    in.swiggy.android.mvvm.bindingadapters.d.f(this.M, i5, z9, z14, z8);
                }
                if ((j4 & FileUtils.ONE_TB) != 0) {
                    this.G.Z(0);
                }
                if ((j4 & 1374390059008L) != 0) {
                    this.G.getClass();
                }
                if ((j4 & 1511862042624L) != 0) {
                    this.I.setElevation(f6);
                }
                if ((j4 & 1378419478561L) != 0) {
                    this.I.setBackground(com.google.android.gms.dynamite.f.U(iP4));
                }
                if ((j4 & 1443109013248L) != 0) {
                    com.facebook.appevents.c.z0(this.J.getRoot(), z61);
                }
                androidx.databinding.z.i(this.A);
                androidx.databinding.z.i(this.D);
                androidx.databinding.z.i(this.x);
                androidx.databinding.z.i(this.H);
                androidx.databinding.z.i(this.J);
                androidx.databinding.z.i(this.G);
                if (this.C.g() != null) {
                    androidx.databinding.z.i(this.C.g());
                }
                if (this.E.g() != null) {
                    androidx.databinding.z.i(this.E.g());
                }
                if (this.F.g() != null) {
                    androidx.databinding.z.i(this.F.g());
                }
            }
            z24 = zE10;
            z25 = z23;
            num = null;
            if ((j4 & 4503599627370496L) != 0) {
                z24 = false;
            } else if (z18) {
                z24 = true;
            }
            j7 = j4 & 1443109142656L;
            if (j7 != 0) {
                if (!zE4) {
                    z22 = false;
                }
                if (j7 != 0) {
                    if (z22) {
                        j4 |= FileUtils.ONE_PB;
                    } else {
                        j4 |= 562949953421312L;
                    }
                }
            } else {
                z22 = false;
            }
            j8 = j4 & 1409823015938L;
            if (j8 != 0) {
                if (!z17) {
                    z25 = false;
                }
                if (j8 != 0) {
                    if (z25) {
                        j5 |= 65536;
                    } else {
                        j5 |= 32768;
                    }
                }
            } else {
                z25 = false;
            }
            if ((j4 & 1375463276548L) != 0) {
                if (z18 != 0) {
                    iIntValue2 = num.intValue();
                } else {
                    iIntValue2 = 0;
                }
                numValueOf = Integer.valueOf(iIntValue2);
            } else {
                numValueOf = null;
            }
            j9 = j4 & 1375463343106L;
            if (j9 != 0) {
                if (!zE3) {
                    z24 = false;
                }
                if (j9 != 0) {
                    if (z24) {
                        j4 |= 4611686018427387904L;
                    } else {
                        j4 |= 2305843009213693952L;
                    }
                }
            } else {
                z24 = false;
            }
            if ((j4 & 4611686018427387904L) != 0) {
                if (o0Var != null) {
                    bVarE4 = o0Var.e4();
                }
                if (bVarE4 != null) {
                    observableBooleanS4 = bVarE4.S3();
                } else {
                    observableBooleanS4 = observableBoolean4;
                }
                R(16, observableBooleanS4);
                if (observableBooleanS4 != null) {
                    zE7 = observableBooleanS4.e();
                }
                z26 = !zE7;
            } else {
                z26 = false;
            }
            bVar = bVarE4;
            if ((j4 & FileUtils.ONE_PB) != 0) {
                z27 = z26;
                z28 = z20;
                ObservableBoolean observableBooleanH5 = o0Var != null ? o0Var.h4() : null;
                R(17, observableBooleanH5);
                if (observableBooleanH5 != null) {
                }
                if ((j5 & 65536) != 0) {
                    if (o0Var != null) {
                        observableBooleanD6 = o0Var.d5();
                    }
                    observableBoolean6 = observableBooleanD6;
                    R(35, observableBoolean6);
                    if (observableBoolean6 != null) {
                        zE9 = observableBoolean6.e();
                    }
                    z29 = !zE9;
                } else {
                    z29 = false;
                }
                j10 = j4 & 1443109142656L;
                if (j10 != 0) {
                    if (!z22) {
                        zE11 = false;
                    }
                    z30 = zE11;
                } else {
                    z30 = false;
                }
                j11 = j4 & 1375463343106L;
                if (j11 != 0) {
                    if (!z24) {
                        z27 = false;
                    }
                    z31 = z27;
                } else {
                    z31 = false;
                }
                j12 = j4 & 1409823015938L;
                if (j12 != 0) {
                    if (!z25) {
                        z29 = false;
                    }
                    z32 = z29;
                } else {
                    z32 = false;
                }
                if ((j4 & 1374389534721L) != 0) {
                    f4 = f3;
                    z33 = z32;
                    if (androidx.databinding.z.m() >= 11) {
                        float f9 = i2;
                        this.w.setTranslationY(f9);
                        this.I.setTranslationY(f9);
                    }
                } else {
                    z33 = z32;
                    f4 = f3;
                }
                if ((j4 & 1387274436608L) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.g.w0(this.w, z13, f2, true);
                }
                if ((j4 & 1374657970176L) != 0) {
                    k.a.r(this.w, this.N, z3);
                }
                if ((j4 & 1374389534720L) != 0) {
                    this.x.Z(cVar);
                    this.A.a0(o0Var);
                    this.A.Z(i1Var);
                    this.D.Z(bVar);
                    if (this.F.m()) {
                        this.F.g().N(143, Integer.valueOf(iIntValue));
                    }
                    if (this.F.m()) {
                        this.F.g().N(225, dVar);
                    }
                    this.G.a0(o0Var);
                    this.H.a0(yVar2);
                    this.J.Z(b2Var);
                }
                if ((j4 & 1375463276548L) != 0) {
                    in.swiggy.android.widget.rxcards.viewmodels.rig.o.R(this.y, numValueOf);
                }
                if (j10 != 0) {
                    com.facebook.appevents.c.z0(this.z, z30);
                }
                if (j12 != 0) {
                    z36 = z33;
                    com.facebook.appevents.c.z0(this.B, z36);
                    if (!this.E.m()) {
                        com.facebook.appevents.c.z0(this.E.l(), z36);
                    }
                    if (this.E.m()) {
                        this.E.g().N(96, Boolean.valueOf(z36));
                    }
                }
                if ((j4 & 1374389542912L) != 0) {
                    kotlin.jvm.internal.m.e0(this.B, f4);
                }
                if (j11 != 0) {
                    if (this.C.m()) {
                        z35 = z31;
                        com.facebook.appevents.c.z0(this.C.l(), z35);
                    } else {
                        z35 = z31;
                    }
                    if (this.C.m()) {
                        this.C.g().N(96, Boolean.valueOf(z35));
                    }
                }
                if ((j4 & 1374456643584L) != 0) {
                    if (this.C.m()) {
                        nVar2 = nVar;
                        this.C.g().N(225, nVar2);
                    } else {
                        nVar2 = nVar;
                    }
                    if (this.E.m()) {
                        this.E.g().N(225, nVar2);
                    }
                }
                if ((j4 & 1374389601280L) != 0) {
                    com.facebook.appevents.c.z0(this.D.getRoot(), z28);
                }
                if ((j4 & 1374389536768L) != 0) {
                    this.F.g().N(23, Integer.valueOf(iE2));
                }
                if ((j4 & 1408749274112L) != 0) {
                    if (this.F.m()) {
                        z34 = z19;
                        com.facebook.appevents.c.z0(this.F.l(), z34);
                    } else {
                        z34 = z19;
                    }
                    if (this.F.m()) {
                        this.F.g().N(96, Boolean.valueOf(z34));
                    }
                }
                if ((j4 & 1374389534728L) != 0) {
                    com.facebook.appevents.c.k0(this.L, iE);
                }
                if ((j4 & 1377611841553L) != 0) {
                    this.L.setBackground(com.google.android.gms.dynamite.f.U(iP5));
                }
                if ((j4 & 1374390583296L) != 0) {
                    kotlin.jvm.internal.m.j0(this.M, i3);
                }
                if ((j4 & 1375197200448L) != 0) {
                    in.swiggy.android.mvvm.bindingadapters.d.f(this.M, i5, z9, z14, z8);
                }
                if ((j4 & FileUtils.ONE_TB) != 0) {
                    this.G.Z(0);
                }
                if ((j4 & 1374390059008L) != 0) {
                    this.G.getClass();
                }
                if ((j4 & 1511862042624L) != 0) {
                    this.I.setElevation(f6);
                }
                if ((j4 & 1378419478561L) != 0) {
                    this.I.setBackground(com.google.android.gms.dynamite.f.U(iP4));
                }
                if ((j4 & 1443109013248L) != 0) {
                    com.facebook.appevents.c.z0(this.J.getRoot(), z61);
                }
                androidx.databinding.z.i(this.A);
                androidx.databinding.z.i(this.D);
                androidx.databinding.z.i(this.x);
                androidx.databinding.z.i(this.H);
                androidx.databinding.z.i(this.J);
                androidx.databinding.z.i(this.G);
                if (this.C.g() != null) {
                    androidx.databinding.z.i(this.C.g());
                }
                if (this.E.g() != null) {
                    androidx.databinding.z.i(this.E.g());
                }
                if (this.F.g() != null) {
                    androidx.databinding.z.i(this.F.g());
                }
            }
            z27 = z26;
            z28 = z20;
            if ((j5 & 65536) != 0) {
                if (o0Var != null) {
                    observableBooleanD6 = o0Var.d5();
                }
                observableBoolean6 = observableBooleanD6;
                R(35, observableBoolean6);
                if (observableBoolean6 != null) {
                    zE9 = observableBoolean6.e();
                }
                z29 = !zE9;
            } else {
                z29 = false;
            }
            j10 = j4 & 1443109142656L;
            if (j10 != 0) {
                if (!z22) {
                    zE11 = false;
                }
                z30 = zE11;
            } else {
                z30 = false;
            }
            j11 = j4 & 1375463343106L;
            if (j11 != 0) {
                if (!z24) {
                    z27 = false;
                }
                z31 = z27;
            } else {
                z31 = false;
            }
            j12 = j4 & 1409823015938L;
            if (j12 != 0) {
                if (!z25) {
                    z29 = false;
                }
                z32 = z29;
            } else {
                z32 = false;
            }
            if ((j4 & 1374389534721L) != 0) {
                f4 = f3;
                z33 = z32;
                if (androidx.databinding.z.m() >= 11) {
                    float f10 = i2;
                    this.w.setTranslationY(f10);
                    this.I.setTranslationY(f10);
                }
            } else {
                z33 = z32;
                f4 = f3;
            }
            if ((j4 & 1387274436608L) != 0) {
                in.swiggy.android.commonsui.bindingadapters.g.w0(this.w, z13, f2, true);
            }
            if ((j4 & 1374657970176L) != 0) {
                k.a.r(this.w, this.N, z3);
            }
            if ((j4 & 1374389534720L) != 0) {
                this.x.Z(cVar);
                this.A.a0(o0Var);
                this.A.Z(i1Var);
                this.D.Z(bVar);
                if (this.F.m()) {
                    this.F.g().N(143, Integer.valueOf(iIntValue));
                }
                if (this.F.m()) {
                    this.F.g().N(225, dVar);
                }
                this.G.a0(o0Var);
                this.H.a0(yVar2);
                this.J.Z(b2Var);
            }
            if ((j4 & 1375463276548L) != 0) {
                in.swiggy.android.widget.rxcards.viewmodels.rig.o.R(this.y, numValueOf);
            }
            if (j10 != 0) {
                com.facebook.appevents.c.z0(this.z, z30);
            }
            if (j12 != 0) {
                z36 = z33;
                com.facebook.appevents.c.z0(this.B, z36);
                if (!this.E.m()) {
                    com.facebook.appevents.c.z0(this.E.l(), z36);
                }
                if (this.E.m()) {
                    this.E.g().N(96, Boolean.valueOf(z36));
                }
            }
            if ((j4 & 1374389542912L) != 0) {
                kotlin.jvm.internal.m.e0(this.B, f4);
            }
            if (j11 != 0) {
                if (this.C.m()) {
                    z35 = z31;
                    com.facebook.appevents.c.z0(this.C.l(), z35);
                } else {
                    z35 = z31;
                }
                if (this.C.m()) {
                    this.C.g().N(96, Boolean.valueOf(z35));
                }
            }
            if ((j4 & 1374456643584L) != 0) {
                if (this.C.m()) {
                    nVar2 = nVar;
                    this.C.g().N(225, nVar2);
                } else {
                    nVar2 = nVar;
                }
                if (this.E.m()) {
                    this.E.g().N(225, nVar2);
                }
            }
            if ((j4 & 1374389601280L) != 0) {
                com.facebook.appevents.c.z0(this.D.getRoot(), z28);
            }
            if ((j4 & 1374389536768L) != 0) {
                this.F.g().N(23, Integer.valueOf(iE2));
            }
            if ((j4 & 1408749274112L) != 0) {
                if (this.F.m()) {
                    z34 = z19;
                    com.facebook.appevents.c.z0(this.F.l(), z34);
                } else {
                    z34 = z19;
                }
                if (this.F.m()) {
                    this.F.g().N(96, Boolean.valueOf(z34));
                }
            }
            if ((j4 & 1374389534728L) != 0) {
                com.facebook.appevents.c.k0(this.L, iE);
            }
            if ((j4 & 1377611841553L) != 0) {
                this.L.setBackground(com.google.android.gms.dynamite.f.U(iP5));
            }
            if ((j4 & 1374390583296L) != 0) {
                kotlin.jvm.internal.m.j0(this.M, i3);
            }
            if ((j4 & 1375197200448L) != 0) {
                in.swiggy.android.mvvm.bindingadapters.d.f(this.M, i5, z9, z14, z8);
            }
            if ((j4 & FileUtils.ONE_TB) != 0) {
                this.G.Z(0);
            }
            if ((j4 & 1374390059008L) != 0) {
                this.G.getClass();
            }
            if ((j4 & 1511862042624L) != 0) {
                this.I.setElevation(f6);
            }
            if ((j4 & 1378419478561L) != 0) {
                this.I.setBackground(com.google.android.gms.dynamite.f.U(iP4));
            }
            if ((j4 & 1443109013248L) != 0) {
                com.facebook.appevents.c.z0(this.J.getRoot(), z61);
            }
            androidx.databinding.z.i(this.A);
            androidx.databinding.z.i(this.D);
            androidx.databinding.z.i(this.x);
            androidx.databinding.z.i(this.H);
            androidx.databinding.z.i(this.J);
            androidx.databinding.z.i(this.G);
            if (this.C.g() != null) {
                androidx.databinding.z.i(this.C.g());
            }
            if (this.E.g() != null) {
                androidx.databinding.z.i(this.E.g());
            }
            if (this.F.g() != null) {
                androidx.databinding.z.i(this.F.g());
            }
        }
        z22 = z21;
        zE10 = false;
        if ((j5 & 16384) != 0) {
            z24 = zE10;
            if (o0Var != null) {
                observableField = o0Var.Y3;
            } else {
                observableField = null;
            }
            z25 = z23;
            R(2, observableField);
            if (observableField != null) {
                num = (Integer) observableField.e();
            }
            if ((j4 & 4503599627370496L) != 0) {
                z24 = false;
            } else if (z18) {
                z24 = true;
            }
            j7 = j4 & 1443109142656L;
            if (j7 != 0) {
                if (!zE4) {
                    z22 = false;
                }
                if (j7 != 0) {
                    if (z22) {
                        j4 |= FileUtils.ONE_PB;
                    } else {
                        j4 |= 562949953421312L;
                    }
                }
            } else {
                z22 = false;
            }
            j8 = j4 & 1409823015938L;
            if (j8 != 0) {
                if (!z17) {
                    z25 = false;
                }
                if (j8 != 0) {
                    if (z25) {
                        j5 |= 65536;
                    } else {
                        j5 |= 32768;
                    }
                }
            } else {
                z25 = false;
            }
            if ((j4 & 1375463276548L) != 0) {
                if (z18 != 0) {
                    iIntValue2 = num.intValue();
                } else {
                    iIntValue2 = 0;
                }
                numValueOf = Integer.valueOf(iIntValue2);
            } else {
                numValueOf = null;
            }
            j9 = j4 & 1375463343106L;
            if (j9 != 0) {
                if (!zE3) {
                    z24 = false;
                }
                if (j9 != 0) {
                    if (z24) {
                        j4 |= 4611686018427387904L;
                    } else {
                        j4 |= 2305843009213693952L;
                    }
                }
            } else {
                z24 = false;
            }
            if ((j4 & 4611686018427387904L) != 0) {
                if (o0Var != null) {
                    bVarE4 = o0Var.e4();
                }
                if (bVarE4 != null) {
                    observableBooleanS4 = bVarE4.S3();
                } else {
                    observableBooleanS4 = observableBoolean4;
                }
                R(16, observableBooleanS4);
                if (observableBooleanS4 != null) {
                    zE7 = observableBooleanS4.e();
                }
                z26 = !zE7;
            } else {
                z26 = false;
            }
            bVar = bVarE4;
            if ((j4 & FileUtils.ONE_PB) != 0) {
                z27 = z26;
                z28 = z20;
                ObservableBoolean observableBooleanH6 = o0Var != null ? o0Var.h4() : null;
                R(17, observableBooleanH6);
                if (observableBooleanH6 != null) {
                }
                if ((j5 & 65536) != 0) {
                    if (o0Var != null) {
                        observableBooleanD6 = o0Var.d5();
                    }
                    observableBoolean6 = observableBooleanD6;
                    R(35, observableBoolean6);
                    if (observableBoolean6 != null) {
                        zE9 = observableBoolean6.e();
                    }
                    z29 = !zE9;
                } else {
                    z29 = false;
                }
                j10 = j4 & 1443109142656L;
                if (j10 != 0) {
                    if (!z22) {
                        zE11 = false;
                    }
                    z30 = zE11;
                } else {
                    z30 = false;
                }
                j11 = j4 & 1375463343106L;
                if (j11 != 0) {
                    if (!z24) {
                        z27 = false;
                    }
                    z31 = z27;
                } else {
                    z31 = false;
                }
                j12 = j4 & 1409823015938L;
                if (j12 != 0) {
                    if (!z25) {
                        z29 = false;
                    }
                    z32 = z29;
                } else {
                    z32 = false;
                }
                if ((j4 & 1374389534721L) != 0) {
                    f4 = f3;
                    z33 = z32;
                    if (androidx.databinding.z.m() >= 11) {
                        float f11 = i2;
                        this.w.setTranslationY(f11);
                        this.I.setTranslationY(f11);
                    }
                } else {
                    z33 = z32;
                    f4 = f3;
                }
                if ((j4 & 1387274436608L) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.g.w0(this.w, z13, f2, true);
                }
                if ((j4 & 1374657970176L) != 0) {
                    k.a.r(this.w, this.N, z3);
                }
                if ((j4 & 1374389534720L) != 0) {
                    this.x.Z(cVar);
                    this.A.a0(o0Var);
                    this.A.Z(i1Var);
                    this.D.Z(bVar);
                    if (this.F.m()) {
                        this.F.g().N(143, Integer.valueOf(iIntValue));
                    }
                    if (this.F.m()) {
                        this.F.g().N(225, dVar);
                    }
                    this.G.a0(o0Var);
                    this.H.a0(yVar2);
                    this.J.Z(b2Var);
                }
                if ((j4 & 1375463276548L) != 0) {
                    in.swiggy.android.widget.rxcards.viewmodels.rig.o.R(this.y, numValueOf);
                }
                if (j10 != 0) {
                    com.facebook.appevents.c.z0(this.z, z30);
                }
                if (j12 != 0) {
                    z36 = z33;
                    com.facebook.appevents.c.z0(this.B, z36);
                    if (!this.E.m()) {
                        com.facebook.appevents.c.z0(this.E.l(), z36);
                    }
                    if (this.E.m()) {
                        this.E.g().N(96, Boolean.valueOf(z36));
                    }
                }
                if ((j4 & 1374389542912L) != 0) {
                    kotlin.jvm.internal.m.e0(this.B, f4);
                }
                if (j11 != 0) {
                    if (this.C.m()) {
                        z35 = z31;
                        com.facebook.appevents.c.z0(this.C.l(), z35);
                    } else {
                        z35 = z31;
                    }
                    if (this.C.m()) {
                        this.C.g().N(96, Boolean.valueOf(z35));
                    }
                }
                if ((j4 & 1374456643584L) != 0) {
                    if (this.C.m()) {
                        nVar2 = nVar;
                        this.C.g().N(225, nVar2);
                    } else {
                        nVar2 = nVar;
                    }
                    if (this.E.m()) {
                        this.E.g().N(225, nVar2);
                    }
                }
                if ((j4 & 1374389601280L) != 0) {
                    com.facebook.appevents.c.z0(this.D.getRoot(), z28);
                }
                if ((j4 & 1374389536768L) != 0) {
                    this.F.g().N(23, Integer.valueOf(iE2));
                }
                if ((j4 & 1408749274112L) != 0) {
                    if (this.F.m()) {
                        z34 = z19;
                        com.facebook.appevents.c.z0(this.F.l(), z34);
                    } else {
                        z34 = z19;
                    }
                    if (this.F.m()) {
                        this.F.g().N(96, Boolean.valueOf(z34));
                    }
                }
                if ((j4 & 1374389534728L) != 0) {
                    com.facebook.appevents.c.k0(this.L, iE);
                }
                if ((j4 & 1377611841553L) != 0) {
                    this.L.setBackground(com.google.android.gms.dynamite.f.U(iP5));
                }
                if ((j4 & 1374390583296L) != 0) {
                    kotlin.jvm.internal.m.j0(this.M, i3);
                }
                if ((j4 & 1375197200448L) != 0) {
                    in.swiggy.android.mvvm.bindingadapters.d.f(this.M, i5, z9, z14, z8);
                }
                if ((j4 & FileUtils.ONE_TB) != 0) {
                    this.G.Z(0);
                }
                if ((j4 & 1374390059008L) != 0) {
                    this.G.getClass();
                }
                if ((j4 & 1511862042624L) != 0) {
                    this.I.setElevation(f6);
                }
                if ((j4 & 1378419478561L) != 0) {
                    this.I.setBackground(com.google.android.gms.dynamite.f.U(iP4));
                }
                if ((j4 & 1443109013248L) != 0) {
                    com.facebook.appevents.c.z0(this.J.getRoot(), z61);
                }
                androidx.databinding.z.i(this.A);
                androidx.databinding.z.i(this.D);
                androidx.databinding.z.i(this.x);
                androidx.databinding.z.i(this.H);
                androidx.databinding.z.i(this.J);
                androidx.databinding.z.i(this.G);
                if (this.C.g() != null) {
                    androidx.databinding.z.i(this.C.g());
                }
                if (this.E.g() != null) {
                    androidx.databinding.z.i(this.E.g());
                }
                if (this.F.g() != null) {
                    androidx.databinding.z.i(this.F.g());
                }
            }
            z27 = z26;
            z28 = z20;
            if ((j5 & 65536) != 0) {
                if (o0Var != null) {
                    observableBooleanD6 = o0Var.d5();
                }
                observableBoolean6 = observableBooleanD6;
                R(35, observableBoolean6);
                if (observableBoolean6 != null) {
                    zE9 = observableBoolean6.e();
                }
                z29 = !zE9;
            } else {
                z29 = false;
            }
            j10 = j4 & 1443109142656L;
            if (j10 != 0) {
                if (!z22) {
                    zE11 = false;
                }
                z30 = zE11;
            } else {
                z30 = false;
            }
            j11 = j4 & 1375463343106L;
            if (j11 != 0) {
                if (!z24) {
                    z27 = false;
                }
                z31 = z27;
            } else {
                z31 = false;
            }
            j12 = j4 & 1409823015938L;
            if (j12 != 0) {
                if (!z25) {
                    z29 = false;
                }
                z32 = z29;
            } else {
                z32 = false;
            }
            if ((j4 & 1374389534721L) != 0) {
                f4 = f3;
                z33 = z32;
                if (androidx.databinding.z.m() >= 11) {
                    float f12 = i2;
                    this.w.setTranslationY(f12);
                    this.I.setTranslationY(f12);
                }
            } else {
                z33 = z32;
                f4 = f3;
            }
            if ((j4 & 1387274436608L) != 0) {
                in.swiggy.android.commonsui.bindingadapters.g.w0(this.w, z13, f2, true);
            }
            if ((j4 & 1374657970176L) != 0) {
                k.a.r(this.w, this.N, z3);
            }
            if ((j4 & 1374389534720L) != 0) {
                this.x.Z(cVar);
                this.A.a0(o0Var);
                this.A.Z(i1Var);
                this.D.Z(bVar);
                if (this.F.m()) {
                    this.F.g().N(143, Integer.valueOf(iIntValue));
                }
                if (this.F.m()) {
                    this.F.g().N(225, dVar);
                }
                this.G.a0(o0Var);
                this.H.a0(yVar2);
                this.J.Z(b2Var);
            }
            if ((j4 & 1375463276548L) != 0) {
                in.swiggy.android.widget.rxcards.viewmodels.rig.o.R(this.y, numValueOf);
            }
            if (j10 != 0) {
                com.facebook.appevents.c.z0(this.z, z30);
            }
            if (j12 != 0) {
                z36 = z33;
                com.facebook.appevents.c.z0(this.B, z36);
                if (!this.E.m()) {
                    com.facebook.appevents.c.z0(this.E.l(), z36);
                }
                if (this.E.m()) {
                    this.E.g().N(96, Boolean.valueOf(z36));
                }
            }
            if ((j4 & 1374389542912L) != 0) {
                kotlin.jvm.internal.m.e0(this.B, f4);
            }
            if (j11 != 0) {
                if (this.C.m()) {
                    z35 = z31;
                    com.facebook.appevents.c.z0(this.C.l(), z35);
                } else {
                    z35 = z31;
                }
                if (this.C.m()) {
                    this.C.g().N(96, Boolean.valueOf(z35));
                }
            }
            if ((j4 & 1374456643584L) != 0) {
                if (this.C.m()) {
                    nVar2 = nVar;
                    this.C.g().N(225, nVar2);
                } else {
                    nVar2 = nVar;
                }
                if (this.E.m()) {
                    this.E.g().N(225, nVar2);
                }
            }
            if ((j4 & 1374389601280L) != 0) {
                com.facebook.appevents.c.z0(this.D.getRoot(), z28);
            }
            if ((j4 & 1374389536768L) != 0) {
                this.F.g().N(23, Integer.valueOf(iE2));
            }
            if ((j4 & 1408749274112L) != 0) {
                if (this.F.m()) {
                    z34 = z19;
                    com.facebook.appevents.c.z0(this.F.l(), z34);
                } else {
                    z34 = z19;
                }
                if (this.F.m()) {
                    this.F.g().N(96, Boolean.valueOf(z34));
                }
            }
            if ((j4 & 1374389534728L) != 0) {
                com.facebook.appevents.c.k0(this.L, iE);
            }
            if ((j4 & 1377611841553L) != 0) {
                this.L.setBackground(com.google.android.gms.dynamite.f.U(iP5));
            }
            if ((j4 & 1374390583296L) != 0) {
                kotlin.jvm.internal.m.j0(this.M, i3);
            }
            if ((j4 & 1375197200448L) != 0) {
                in.swiggy.android.mvvm.bindingadapters.d.f(this.M, i5, z9, z14, z8);
            }
            if ((j4 & FileUtils.ONE_TB) != 0) {
                this.G.Z(0);
            }
            if ((j4 & 1374390059008L) != 0) {
                this.G.getClass();
            }
            if ((j4 & 1511862042624L) != 0) {
                this.I.setElevation(f6);
            }
            if ((j4 & 1378419478561L) != 0) {
                this.I.setBackground(com.google.android.gms.dynamite.f.U(iP4));
            }
            if ((j4 & 1443109013248L) != 0) {
                com.facebook.appevents.c.z0(this.J.getRoot(), z61);
            }
            androidx.databinding.z.i(this.A);
            androidx.databinding.z.i(this.D);
            androidx.databinding.z.i(this.x);
            androidx.databinding.z.i(this.H);
            androidx.databinding.z.i(this.J);
            androidx.databinding.z.i(this.G);
            if (this.C.g() != null) {
                androidx.databinding.z.i(this.C.g());
            }
            if (this.E.g() != null) {
                androidx.databinding.z.i(this.E.g());
            }
            if (this.F.g() != null) {
                androidx.databinding.z.i(this.F.g());
            }
        }
        z24 = zE10;
        z25 = z23;
        num = null;
        if ((j4 & 4503599627370496L) != 0) {
            z24 = false;
        } else if (z18) {
            z24 = true;
        }
        j7 = j4 & 1443109142656L;
        if (j7 != 0) {
            if (!zE4) {
                z22 = false;
            }
            if (j7 != 0) {
                if (z22) {
                    j4 |= FileUtils.ONE_PB;
                } else {
                    j4 |= 562949953421312L;
                }
            }
        } else {
            z22 = false;
        }
        j8 = j4 & 1409823015938L;
        if (j8 != 0) {
            if (!z17) {
                z25 = false;
            }
            if (j8 != 0) {
                if (z25) {
                    j5 |= 65536;
                } else {
                    j5 |= 32768;
                }
            }
        } else {
            z25 = false;
        }
        if ((j4 & 1375463276548L) != 0) {
            if (z18 != 0) {
                iIntValue2 = num.intValue();
            } else {
                iIntValue2 = 0;
            }
            numValueOf = Integer.valueOf(iIntValue2);
        } else {
            numValueOf = null;
        }
        j9 = j4 & 1375463343106L;
        if (j9 != 0) {
            if (!zE3) {
                z24 = false;
            }
            if (j9 != 0) {
                if (z24) {
                    j4 |= 4611686018427387904L;
                } else {
                    j4 |= 2305843009213693952L;
                }
            }
        } else {
            z24 = false;
        }
        if ((j4 & 4611686018427387904L) != 0) {
            if (o0Var != null) {
                bVarE4 = o0Var.e4();
            }
            if (bVarE4 != null) {
                observableBooleanS4 = bVarE4.S3();
            } else {
                observableBooleanS4 = observableBoolean4;
            }
            R(16, observableBooleanS4);
            if (observableBooleanS4 != null) {
                zE7 = observableBooleanS4.e();
            }
            z26 = !zE7;
        } else {
            z26 = false;
        }
        bVar = bVarE4;
        if ((j4 & FileUtils.ONE_PB) != 0) {
            z27 = z26;
            z28 = z20;
            ObservableBoolean observableBooleanH7 = o0Var != null ? o0Var.h4() : null;
            R(17, observableBooleanH7);
            if (observableBooleanH7 != null) {
            }
            if ((j5 & 65536) != 0) {
                if (o0Var != null) {
                    observableBooleanD6 = o0Var.d5();
                }
                observableBoolean6 = observableBooleanD6;
                R(35, observableBoolean6);
                if (observableBoolean6 != null) {
                    zE9 = observableBoolean6.e();
                }
                z29 = !zE9;
            } else {
                z29 = false;
            }
            j10 = j4 & 1443109142656L;
            if (j10 != 0) {
                if (!z22) {
                    zE11 = false;
                }
                z30 = zE11;
            } else {
                z30 = false;
            }
            j11 = j4 & 1375463343106L;
            if (j11 != 0) {
                if (!z24) {
                    z27 = false;
                }
                z31 = z27;
            } else {
                z31 = false;
            }
            j12 = j4 & 1409823015938L;
            if (j12 != 0) {
                if (!z25) {
                    z29 = false;
                }
                z32 = z29;
            } else {
                z32 = false;
            }
            if ((j4 & 1374389534721L) != 0) {
                f4 = f3;
                z33 = z32;
                if (androidx.databinding.z.m() >= 11) {
                    float f13 = i2;
                    this.w.setTranslationY(f13);
                    this.I.setTranslationY(f13);
                }
            } else {
                z33 = z32;
                f4 = f3;
            }
            if ((j4 & 1387274436608L) != 0) {
                in.swiggy.android.commonsui.bindingadapters.g.w0(this.w, z13, f2, true);
            }
            if ((j4 & 1374657970176L) != 0) {
                k.a.r(this.w, this.N, z3);
            }
            if ((j4 & 1374389534720L) != 0) {
                this.x.Z(cVar);
                this.A.a0(o0Var);
                this.A.Z(i1Var);
                this.D.Z(bVar);
                if (this.F.m()) {
                    this.F.g().N(143, Integer.valueOf(iIntValue));
                }
                if (this.F.m()) {
                    this.F.g().N(225, dVar);
                }
                this.G.a0(o0Var);
                this.H.a0(yVar2);
                this.J.Z(b2Var);
            }
            if ((j4 & 1375463276548L) != 0) {
                in.swiggy.android.widget.rxcards.viewmodels.rig.o.R(this.y, numValueOf);
            }
            if (j10 != 0) {
                com.facebook.appevents.c.z0(this.z, z30);
            }
            if (j12 != 0) {
                z36 = z33;
                com.facebook.appevents.c.z0(this.B, z36);
                if (!this.E.m()) {
                    com.facebook.appevents.c.z0(this.E.l(), z36);
                }
                if (this.E.m()) {
                    this.E.g().N(96, Boolean.valueOf(z36));
                }
            }
            if ((j4 & 1374389542912L) != 0) {
                kotlin.jvm.internal.m.e0(this.B, f4);
            }
            if (j11 != 0) {
                if (this.C.m()) {
                    z35 = z31;
                    com.facebook.appevents.c.z0(this.C.l(), z35);
                } else {
                    z35 = z31;
                }
                if (this.C.m()) {
                    this.C.g().N(96, Boolean.valueOf(z35));
                }
            }
            if ((j4 & 1374456643584L) != 0) {
                if (this.C.m()) {
                    nVar2 = nVar;
                    this.C.g().N(225, nVar2);
                } else {
                    nVar2 = nVar;
                }
                if (this.E.m()) {
                    this.E.g().N(225, nVar2);
                }
            }
            if ((j4 & 1374389601280L) != 0) {
                com.facebook.appevents.c.z0(this.D.getRoot(), z28);
            }
            if ((j4 & 1374389536768L) != 0) {
                this.F.g().N(23, Integer.valueOf(iE2));
            }
            if ((j4 & 1408749274112L) != 0) {
                if (this.F.m()) {
                    z34 = z19;
                    com.facebook.appevents.c.z0(this.F.l(), z34);
                } else {
                    z34 = z19;
                }
                if (this.F.m()) {
                    this.F.g().N(96, Boolean.valueOf(z34));
                }
            }
            if ((j4 & 1374389534728L) != 0) {
                com.facebook.appevents.c.k0(this.L, iE);
            }
            if ((j4 & 1377611841553L) != 0) {
                this.L.setBackground(com.google.android.gms.dynamite.f.U(iP5));
            }
            if ((j4 & 1374390583296L) != 0) {
                kotlin.jvm.internal.m.j0(this.M, i3);
            }
            if ((j4 & 1375197200448L) != 0) {
                in.swiggy.android.mvvm.bindingadapters.d.f(this.M, i5, z9, z14, z8);
            }
            if ((j4 & FileUtils.ONE_TB) != 0) {
                this.G.Z(0);
            }
            if ((j4 & 1374390059008L) != 0) {
                this.G.getClass();
            }
            if ((j4 & 1511862042624L) != 0) {
                this.I.setElevation(f6);
            }
            if ((j4 & 1378419478561L) != 0) {
                this.I.setBackground(com.google.android.gms.dynamite.f.U(iP4));
            }
            if ((j4 & 1443109013248L) != 0) {
                com.facebook.appevents.c.z0(this.J.getRoot(), z61);
            }
            androidx.databinding.z.i(this.A);
            androidx.databinding.z.i(this.D);
            androidx.databinding.z.i(this.x);
            androidx.databinding.z.i(this.H);
            androidx.databinding.z.i(this.J);
            androidx.databinding.z.i(this.G);
            if (this.C.g() != null) {
                androidx.databinding.z.i(this.C.g());
            }
            if (this.E.g() != null) {
                androidx.databinding.z.i(this.E.g());
            }
            if (this.F.g() != null) {
                androidx.databinding.z.i(this.F.g());
            }
        }
        z27 = z26;
        z28 = z20;
        if ((j5 & 65536) != 0) {
            if (o0Var != null) {
                observableBooleanD6 = o0Var.d5();
            }
            observableBoolean6 = observableBooleanD6;
            R(35, observableBoolean6);
            if (observableBoolean6 != null) {
                zE9 = observableBoolean6.e();
            }
            z29 = !zE9;
        } else {
            z29 = false;
        }
        j10 = j4 & 1443109142656L;
        if (j10 != 0) {
            if (!z22) {
                zE11 = false;
            }
            z30 = zE11;
        } else {
            z30 = false;
        }
        j11 = j4 & 1375463343106L;
        if (j11 != 0) {
            if (!z24) {
                z27 = false;
            }
            z31 = z27;
        } else {
            z31 = false;
        }
        j12 = j4 & 1409823015938L;
        if (j12 != 0) {
            if (!z25) {
                z29 = false;
            }
            z32 = z29;
        } else {
            z32 = false;
        }
        if ((j4 & 1374389534721L) != 0) {
            f4 = f3;
            z33 = z32;
            if (androidx.databinding.z.m() >= 11) {
                float f14 = i2;
                this.w.setTranslationY(f14);
                this.I.setTranslationY(f14);
            }
        } else {
            z33 = z32;
            f4 = f3;
        }
        if ((j4 & 1387274436608L) != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.w0(this.w, z13, f2, true);
        }
        if ((j4 & 1374657970176L) != 0) {
            k.a.r(this.w, this.N, z3);
        }
        if ((j4 & 1374389534720L) != 0) {
            this.x.Z(cVar);
            this.A.a0(o0Var);
            this.A.Z(i1Var);
            this.D.Z(bVar);
            if (this.F.m()) {
                this.F.g().N(143, Integer.valueOf(iIntValue));
            }
            if (this.F.m()) {
                this.F.g().N(225, dVar);
            }
            this.G.a0(o0Var);
            this.H.a0(yVar2);
            this.J.Z(b2Var);
        }
        if ((j4 & 1375463276548L) != 0) {
            in.swiggy.android.widget.rxcards.viewmodels.rig.o.R(this.y, numValueOf);
        }
        if (j10 != 0) {
            com.facebook.appevents.c.z0(this.z, z30);
        }
        if (j12 != 0) {
            z36 = z33;
            com.facebook.appevents.c.z0(this.B, z36);
            if (!this.E.m()) {
                com.facebook.appevents.c.z0(this.E.l(), z36);
            }
            if (this.E.m()) {
                this.E.g().N(96, Boolean.valueOf(z36));
            }
        }
        if ((j4 & 1374389542912L) != 0) {
            kotlin.jvm.internal.m.e0(this.B, f4);
        }
        if (j11 != 0) {
            if (this.C.m()) {
                z35 = z31;
                com.facebook.appevents.c.z0(this.C.l(), z35);
            } else {
                z35 = z31;
            }
            if (this.C.m()) {
                this.C.g().N(96, Boolean.valueOf(z35));
            }
        }
        if ((j4 & 1374456643584L) != 0) {
            if (this.C.m()) {
                nVar2 = nVar;
                this.C.g().N(225, nVar2);
            } else {
                nVar2 = nVar;
            }
            if (this.E.m()) {
                this.E.g().N(225, nVar2);
            }
        }
        if ((j4 & 1374389601280L) != 0) {
            com.facebook.appevents.c.z0(this.D.getRoot(), z28);
        }
        if ((j4 & 1374389536768L) != 0) {
            this.F.g().N(23, Integer.valueOf(iE2));
        }
        if ((j4 & 1408749274112L) != 0) {
            if (this.F.m()) {
                z34 = z19;
                com.facebook.appevents.c.z0(this.F.l(), z34);
            } else {
                z34 = z19;
            }
            if (this.F.m()) {
                this.F.g().N(96, Boolean.valueOf(z34));
            }
        }
        if ((j4 & 1374389534728L) != 0) {
            com.facebook.appevents.c.k0(this.L, iE);
        }
        if ((j4 & 1377611841553L) != 0) {
            this.L.setBackground(com.google.android.gms.dynamite.f.U(iP5));
        }
        if ((j4 & 1374390583296L) != 0) {
            kotlin.jvm.internal.m.j0(this.M, i3);
        }
        if ((j4 & 1375197200448L) != 0) {
            in.swiggy.android.mvvm.bindingadapters.d.f(this.M, i5, z9, z14, z8);
        }
        if ((j4 & FileUtils.ONE_TB) != 0) {
            this.G.Z(0);
        }
        if ((j4 & 1374390059008L) != 0) {
            this.G.getClass();
        }
        if ((j4 & 1511862042624L) != 0) {
            this.I.setElevation(f6);
        }
        if ((j4 & 1378419478561L) != 0) {
            this.I.setBackground(com.google.android.gms.dynamite.f.U(iP4));
        }
        if ((j4 & 1443109013248L) != 0) {
            com.facebook.appevents.c.z0(this.J.getRoot(), z61);
        }
        androidx.databinding.z.i(this.A);
        androidx.databinding.z.i(this.D);
        androidx.databinding.z.i(this.x);
        androidx.databinding.z.i(this.H);
        androidx.databinding.z.i(this.J);
        androidx.databinding.z.i(this.G);
        if (this.C.g() != null) {
            androidx.databinding.z.i(this.C.g());
        }
        if (this.E.g() != null) {
            androidx.databinding.z.i(this.E.g());
        }
        if (this.F.g() != null) {
            androidx.databinding.z.i(this.F.g());
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            if (this.O == 0 && this.P == 0) {
                return this.A.p() || this.D.p() || this.x.p() || this.H.p() || this.J.p() || this.G.p();
            }
            return true;
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.O = FileUtils.ONE_TB;
            this.P = 0L;
        }
        this.A.t();
        this.D.t();
        this.x.t();
        this.H.t();
        this.J.t();
        this.G.t();
        C();
    }
}
