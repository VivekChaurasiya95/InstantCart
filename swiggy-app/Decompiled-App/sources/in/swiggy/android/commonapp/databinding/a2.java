package in.swiggy.android.commonapp.databinding;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import in.swiggy.android.dls.DLSLottieAnimationView;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class a2 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z Q;
    public static final SparseIntArray R;
    public final in.swiggy.android.foodcartcommons.databinding.a A;
    public final FrameLayout B;
    public final androidx.compose.runtime.internal.b C;
    public final c4 D;
    public final l4 E;
    public final a6 F;
    public final androidx.compose.runtime.internal.b G;
    public final View H;
    public final androidx.compose.runtime.internal.b I;
    public final h3 J;
    public final l4 K;
    public in.swiggy.android.feature.collection.s0 L;
    public final FrameLayout M;
    public final DLSLottieAnimationView N;
    public final LinearLayout O;
    public long P;
    public final AppBarLayout w;
    public final FrameLayout x;
    public final CollapsingToolbarLayout y;
    public final ViewPager2 z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(22);
        Q = zVar;
        zVar.Q(3, new String[]{"item_collection_pager_tabs", "item_search_bar_discovery"}, new int[]{14, 15}, new int[]{in.swiggy.android.commonapp.i.item_collection_pager_tabs, in.swiggy.android.commonapp.i.item_search_bar_discovery});
        zVar.Q(4, new String[]{"item_toolbar_with_title_and_image_support"}, new int[]{13}, new int[]{in.swiggy.android.commonapp.i.item_toolbar_with_title_and_image_support});
        zVar.Q(6, new String[]{"item_toolbar_with_title_and_image_support"}, new int[]{16}, new int[]{in.swiggy.android.commonapp.i.item_toolbar_with_title_and_image_support});
        zVar.Q(9, new String[]{"quicks_shimmer_layout"}, new int[]{17}, new int[]{in.swiggy.android.commonapp.i.quicks_shimmer_layout});
        zVar.Q(12, new String[]{"food_cart_crouton_wrapper"}, new int[]{18}, new int[]{in.swiggy.android.foodcartcommons.d.food_cart_crouton_wrapper});
        SparseIntArray sparseIntArray = new SparseIntArray();
        R = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.im_native_cart_layout, 11);
        sparseIntArray.put(in.swiggy.android.commonapp.h.fragment_collection_pager, 19);
        sparseIntArray.put(in.swiggy.android.commonapp.h.tabsComponentLayoutV2, 20);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_layout_offer_zone, 21);
    }

    public a2(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 22, Q, R);
        AppBarLayout appBarLayout = (AppBarLayout) objArrX[1];
        FrameLayout frameLayout = (FrameLayout) objArrX[12];
        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) objArrX[2];
        ViewPager2 viewPager2 = (ViewPager2) objArrX[8];
        in.swiggy.android.foodcartcommons.databinding.a aVar = (in.swiggy.android.foodcartcommons.databinding.a) objArrX[18];
        FrameLayout frameLayout2 = (FrameLayout) objArrX[10];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[11]);
        c4 c4Var = (c4) objArrX[15];
        l4 l4Var = (l4) objArrX[16];
        FrameLayout frameLayout3 = (FrameLayout) objArrX[9];
        a6 a6Var = (a6) objArrX[17];
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[21]);
        View view2 = (View) objArrX[7];
        androidx.compose.runtime.internal.b bVar3 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[20]);
        h3 h3Var = (h3) objArrX[14];
        l4 l4Var2 = (l4) objArrX[13];
        LinearLayout linearLayout = (LinearLayout) objArrX[3];
        super(19, view, gVar);
        this.w = appBarLayout;
        this.x = frameLayout;
        this.y = collapsingToolbarLayout;
        this.z = viewPager2;
        this.A = aVar;
        this.B = frameLayout2;
        this.C = bVar;
        this.D = c4Var;
        this.E = l4Var;
        this.F = a6Var;
        this.G = bVar2;
        this.H = view2;
        this.I = bVar3;
        this.J = h3Var;
        this.K = l4Var2;
        this.P = -1L;
        appBarLayout.setTag(null);
        frameLayout.setTag(null);
        collapsingToolbarLayout.setTag(null);
        viewPager2.setTag(null);
        if (aVar != null) {
            aVar.f10148k = this;
        }
        frameLayout2.setTag(null);
        bVar.f6555e = this;
        if (c4Var != null) {
            c4Var.f10148k = this;
        }
        FrameLayout frameLayout4 = (FrameLayout) objArrX[0];
        this.M = frameLayout4;
        frameLayout4.setTag(null);
        ((FrameLayout) objArrX[4]).setTag(null);
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[5];
        this.N = dLSLottieAnimationView;
        dLSLottieAnimationView.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArrX[6];
        this.O = linearLayout2;
        linearLayout2.setTag(null);
        if (l4Var != null) {
            l4Var.f10148k = this;
        }
        frameLayout3.setTag(null);
        if (a6Var != null) {
            a6Var.f10148k = this;
        }
        bVar2.f6555e = this;
        view2.setTag(null);
        bVar3.f6555e = this;
        if (h3Var != null) {
            h3Var.f10148k = this;
        }
        if (l4Var2 != null) {
            l4Var2.f10148k = this;
        }
        linearLayout.setTag(null);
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
                    this.P |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 131072;
                    break;
                }
                return true;
            case 18:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 262144;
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
        this.K.J(lifecycleOwner);
        this.J.J(lifecycleOwner);
        this.D.J(lifecycleOwner);
        this.E.J(lifecycleOwner);
        this.F.J(lifecycleOwner);
        this.A.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.L = (in.swiggy.android.feature.collection.s0) obj;
        synchronized (this) {
            this.P |= 524288;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x015e  */
    /* JADX WARN: Code duplicated, block: B:101:0x0161  */
    /* JADX WARN: Code duplicated, block: B:104:0x016a  */
    /* JADX WARN: Code duplicated, block: B:105:0x016d  */
    /* JADX WARN: Code duplicated, block: B:107:0x0170 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x0172  */
    /* JADX WARN: Code duplicated, block: B:109:0x0178  */
    /* JADX WARN: Code duplicated, block: B:110:0x017b  */
    /* JADX WARN: Code duplicated, block: B:113:0x0185 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x0187  */
    /* JADX WARN: Code duplicated, block: B:115:0x018c  */
    /* JADX WARN: Code duplicated, block: B:118:0x0194 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x0196  */
    /* JADX WARN: Code duplicated, block: B:121:0x019c  */
    /* JADX WARN: Code duplicated, block: B:124:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:125:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:129:0x01b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:130:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:132:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:135:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:137:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:140:0x01d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:143:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:146:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:148:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:151:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:153:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:154:0x020c  */
    /* JADX WARN: Code duplicated, block: B:157:0x0216  */
    /* JADX WARN: Code duplicated, block: B:158:0x0222  */
    /* JADX WARN: Code duplicated, block: B:160:0x022a  */
    /* JADX WARN: Code duplicated, block: B:163:0x023d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:164:0x023f  */
    /* JADX WARN: Code duplicated, block: B:165:0x024a  */
    /* JADX WARN: Code duplicated, block: B:168:0x0254  */
    /* JADX WARN: Code duplicated, block: B:170:0x0258  */
    /* JADX WARN: Code duplicated, block: B:172:0x025d  */
    /* JADX WARN: Code duplicated, block: B:175:0x0266  */
    /* JADX WARN: Code duplicated, block: B:176:0x0269  */
    /* JADX WARN: Code duplicated, block: B:180:0x0274  */
    /* JADX WARN: Code duplicated, block: B:182:0x0278  */
    /* JADX WARN: Code duplicated, block: B:184:0x027d  */
    /* JADX WARN: Code duplicated, block: B:187:0x0287  */
    /* JADX WARN: Code duplicated, block: B:188:0x028a  */
    /* JADX WARN: Code duplicated, block: B:190:0x028d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:191:0x028f  */
    /* JADX WARN: Code duplicated, block: B:193:0x0295  */
    /* JADX WARN: Code duplicated, block: B:194:0x0299  */
    /* JADX WARN: Code duplicated, block: B:196:0x029d  */
    /* JADX WARN: Code duplicated, block: B:197:0x029f  */
    /* JADX WARN: Code duplicated, block: B:199:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:200:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:203:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:205:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:206:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:209:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:210:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:214:0x02dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:215:0x02df  */
    /* JADX WARN: Code duplicated, block: B:216:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:219:0x02ea A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:221:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:223:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:225:0x0302  */
    /* JADX WARN: Code duplicated, block: B:228:0x030c  */
    /* JADX WARN: Code duplicated, block: B:229:0x033c  */
    /* JADX WARN: Code duplicated, block: B:231:0x036a  */
    /* JADX WARN: Code duplicated, block: B:247:0x03eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:248:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:249:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:252:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:253:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:256:0x0403 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:257:0x0405  */
    /* JADX WARN: Code duplicated, block: B:258:0x0408  */
    /* JADX WARN: Code duplicated, block: B:260:0x0411  */
    /* JADX WARN: Code duplicated, block: B:263:0x041a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:265:0x041d  */
    /* JADX WARN: Code duplicated, block: B:267:0x0426  */
    /* JADX WARN: Code duplicated, block: B:270:0x042f  */
    /* JADX WARN: Code duplicated, block: B:272:0x0439  */
    /* JADX WARN: Code duplicated, block: B:273:0x043f  */
    /* JADX WARN: Code duplicated, block: B:276:0x0449  */
    /* JADX WARN: Code duplicated, block: B:278:0x045e  */
    /* JADX WARN: Code duplicated, block: B:282:0x0488  */
    /* JADX WARN: Code duplicated, block: B:285:0x0493  */
    /* JADX WARN: Code duplicated, block: B:287:0x049a  */
    /* JADX WARN: Code duplicated, block: B:290:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:293:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:295:0x04db  */
    /* JADX WARN: Code duplicated, block: B:298:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:301:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:303:0x050a  */
    /* JADX WARN: Code duplicated, block: B:306:0x0519  */
    /* JADX WARN: Code duplicated, block: B:309:0x0528  */
    /* JADX WARN: Code duplicated, block: B:312:0x053a  */
    /* JADX WARN: Code duplicated, block: B:315:0x0548  */
    /* JADX WARN: Code duplicated, block: B:318:0x0573  */
    /* JADX WARN: Code duplicated, block: B:321:0x0589  */
    /* JADX WARN: Code duplicated, block: B:323:0x0592  */
    /* JADX WARN: Code duplicated, block: B:326:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:329:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:332:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:339:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00de  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:70:0x0108 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x010a  */
    /* JADX WARN: Code duplicated, block: B:72:0x010d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0115  */
    /* JADX WARN: Code duplicated, block: B:76:0x0118  */
    /* JADX WARN: Code duplicated, block: B:79:0x011f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0121  */
    /* JADX WARN: Code duplicated, block: B:81:0x0124  */
    /* JADX WARN: Code duplicated, block: B:84:0x012c  */
    /* JADX WARN: Code duplicated, block: B:85:0x012f  */
    /* JADX WARN: Code duplicated, block: B:87:0x0132 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0134  */
    /* JADX WARN: Code duplicated, block: B:90:0x013c  */
    /* JADX WARN: Code duplicated, block: B:93:0x014a  */
    /* JADX WARN: Code duplicated, block: B:95:0x0152  */
    /* JADX WARN: Code duplicated, block: B:96:0x0155  */
    /* JADX WARN: Code duplicated, block: B:99:0x015c A[DONT_INVERT] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        in.swiggy.android.imCart.crouton.f fVar;
        in.swiggy.android.feature.collection.q0 q0Var;
        in.swiggy.android.discovery.g gVar;
        in.swiggy.android.discovery.viewmodels.o oVar;
        in.swiggy.android.feature.landing.viewmodel.k0 k0Var;
        in.swiggy.android.feature.collection.n0 n0Var;
        ObservableInt observableInt;
        String str;
        boolean z;
        boolean z2;
        boolean z3;
        int i2;
        int i3;
        boolean z4;
        boolean z5;
        float dimension;
        boolean z6;
        boolean z7;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z8;
        int i9;
        int i10;
        boolean z9;
        boolean z10;
        int i11;
        int i12;
        long j7;
        int i13;
        long j8;
        int i14;
        int i15;
        int i16;
        androidx.databinding.z zVar;
        androidx.databinding.z zVar2;
        androidx.databinding.z zVar3;
        boolean z11;
        int i17;
        ObservableInt observableInt2;
        boolean z12;
        long j9;
        int i18;
        boolean z13;
        long j10;
        long j11;
        long j12;
        in.swiggy.android.feature.collection.n0 n0VarS3;
        boolean z14;
        int i19;
        int i20;
        in.swiggy.android.discovery.viewmodels.o oVar2;
        long j13;
        boolean z15;
        in.swiggy.android.discovery.reorder.n nVar;
        in.swiggy.android.discovery.g gVar2;
        ObservableBoolean observableBoolean;
        in.swiggy.android.discovery.g gVar3;
        ObservableBoolean observableBoolean2;
        in.swiggy.android.feature.landing.viewmodel.k0 k0VarX3;
        boolean z16;
        long j14;
        ObservableBoolean observableBoolean3;
        boolean z17;
        long j15;
        int i21;
        long j16;
        ObservableBoolean observableBoolean4;
        in.swiggy.android.discovery.viewmodels.o oVar3;
        in.swiggy.android.imCart.crouton.f fVar2;
        in.swiggy.android.feature.collection.q0 q0Var2;
        ObservableInt observableInt3;
        ObservableBoolean observableBoolean5;
        ObservableBoolean observableBoolean6;
        ObservableBoolean observableBoolean7;
        boolean z18;
        int i22;
        long j17;
        ObservableBoolean observableBoolean8;
        ObservableField observableField;
        in.swiggy.android.mndutils.model.i iVar;
        boolean zIsEmpty;
        long j18;
        synchronized (this) {
            j2 = this.P;
            this.P = 0L;
        }
        in.swiggy.android.feature.collection.s0 s0Var = this.L;
        if ((1940958 & j2) != 0) {
            if ((j2 & 1638404) != 0) {
                ObservableBoolean observableBoolean9 = s0Var != null ? s0Var.z : null;
                j3 = 1605632;
                R(2, observableBoolean9);
                z12 = observableBoolean9 != null ? observableBoolean9.b : false;
                if ((j2 & 1572868) != 0) {
                    j2 |= z12 ? 16777216L : 8388608L;
                }
                if ((j2 & 1638404) != 0) {
                    j2 = z12 ? j2 | 268435456 : j2 | 134217728;
                }
                long j19 = j2 & 1572868;
                if (j19 != 0) {
                    i10 = z12 ? 0 : 8;
                    if (j19 != 0) {
                        j2 |= !z12 ? 4294967296L : 2147483648L;
                    }
                    i9 = !z12 ? 0 : 8;
                }
                j9 = j2 & 1572880;
                j4 = 1576960;
                if (j9 != 0) {
                    if (s0Var != null) {
                        observableField = s0Var.w;
                    } else {
                        observableField = null;
                    }
                    R(4, observableField);
                    if (observableField != null) {
                        iVar = (in.swiggy.android.mndutils.model.i) observableField.e();
                    } else {
                        iVar = null;
                    }
                    if (iVar != null) {
                        i6 = iVar.f57213f;
                        j5 = 1572872;
                        str = iVar.f57209a;
                        i8 = iVar.b;
                        i5 = iVar.f57212e;
                    } else {
                        j5 = 1572872;
                        str = null;
                        i5 = 0;
                        i6 = 0;
                        i8 = 0;
                    }
                    if (str != null) {
                        zIsEmpty = str.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    if (j9 != 0) {
                        if (zIsEmpty) {
                            j18 = FileUtils.ONE_GB;
                        } else {
                            j18 = 536870912;
                        }
                        j2 |= j18;
                    }
                    i18 = zIsEmpty ? 8 : 0;
                    if ((j2 & 1572928) == 0) {
                        z13 = false;
                    } else {
                        if (s0Var != null) {
                            observableBoolean8 = s0Var.r;
                        } else {
                            observableBoolean8 = null;
                        }
                        R(6, observableBoolean8);
                        if (observableBoolean8 != null) {
                            z13 = observableBoolean8.b;
                        } else {
                            z13 = false;
                        }
                    }
                    j10 = j2 & 1572992;
                    if (j10 != 0) {
                        if (s0Var != null) {
                            observableBoolean7 = s0Var.C;
                        } else {
                            observableBoolean7 = null;
                        }
                        R(7, observableBoolean7);
                        if (observableBoolean7 != null) {
                            z18 = observableBoolean7.b;
                        } else {
                            z18 = false;
                        }
                        if (j10 != 0) {
                            if (z18) {
                                j17 = 17179869184L;
                            } else {
                                j17 = 8589934592L;
                            }
                            j2 |= j17;
                        }
                        Resources resources = this.w.getResources();
                        if (z18) {
                            i22 = in.swiggy.android.searchresults.h.dimen_4dp;
                        } else {
                            i22 = in.swiggy.android.commonapp.f.dimen_0dp;
                        }
                        dimension = resources.getDimension(i22);
                    } else {
                        dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    j11 = j2 & 1575936;
                    if (j11 != 0) {
                        if (s0Var != null) {
                            observableBoolean6 = s0Var.A;
                        } else {
                            observableBoolean6 = null;
                        }
                        R(10, observableBoolean6);
                        if (observableBoolean6 != null) {
                            z8 = observableBoolean6.b;
                        } else {
                            z8 = false;
                        }
                        if (j11 != 0) {
                            if (z8) {
                                j2 |= 4194304;
                            } else {
                                j2 |= 2097152;
                            }
                        }
                    } else {
                        z8 = false;
                    }
                    if ((j2 & 1573122) != 0) {
                        if (s0Var != null) {
                            n0VarS3 = s0Var.S3();
                        } else {
                            n0VarS3 = null;
                        }
                        if ((j2 & 1572866) != 0) {
                            if (n0VarS3 != null) {
                                observableBoolean5 = n0VarS3.f48080e;
                            } else {
                                observableBoolean5 = null;
                            }
                            j12 = j2;
                            R(1, observableBoolean5);
                            z14 = observableBoolean5 != null ? observableBoolean5.b : false;
                            if ((j12 & 1573120) == 0) {
                                if (n0VarS3 != null) {
                                    observableInt3 = n0VarS3.v;
                                } else {
                                    observableInt3 = null;
                                }
                                R(8, observableInt3);
                                i19 = observableInt3 != null ? observableInt3.b : 0;
                            }
                            if ((j12 & 1574912) != 0) {
                                if (s0Var != null) {
                                    observableInt = s0Var.y;
                                } else {
                                    observableInt = null;
                                }
                                z6 = z14;
                                R(11, observableInt);
                                i20 = observableInt != null ? observableInt.b : 0;
                                if ((j12 & 1572864) != 0) {
                                    i4 = i20;
                                    if (s0Var != null) {
                                        in.swiggy.android.feature.collection.q0 q0Var3 = s0Var.F;
                                        in.swiggy.android.discovery.viewmodels.o oVarA4 = s0Var.a4();
                                        q0Var2 = q0Var3;
                                        fVar2 = (in.swiggy.android.imCart.crouton.f) s0Var.n.getF87262a();
                                        oVar3 = oVarA4;
                                    } else {
                                        oVar3 = null;
                                        fVar2 = null;
                                        q0Var2 = null;
                                    }
                                    i2 = i19;
                                    if (oVar3 != null) {
                                        boolean z19 = oVar3.f43282g;
                                        oVar2 = oVar3;
                                        q0Var = q0Var2;
                                        fVar = fVar2;
                                        z = z19;
                                    } else {
                                        oVar2 = oVar3;
                                        q0Var = q0Var2;
                                        fVar = fVar2;
                                    }
                                    if ((j12 & 1576968) != 0) {
                                        if (s0Var != null) {
                                            k0VarX3 = s0Var.X3();
                                        } else {
                                            k0VarX3 = null;
                                        }
                                        if ((j12 & j5) != 0) {
                                            oVar = oVar2;
                                            if (k0VarX3 != null) {
                                                observableBoolean4 = k0VarX3.k2;
                                            } else {
                                                observableBoolean4 = null;
                                            }
                                            z4 = z13;
                                            R(3, observableBoolean4);
                                            z16 = observableBoolean4 != null ? observableBoolean4.b : false;
                                            j14 = j12 & 1576960;
                                            if (j14 != 0) {
                                                z5 = z16;
                                                if (k0VarX3 != null) {
                                                    observableBoolean3 = k0VarX3.L;
                                                } else {
                                                    observableBoolean3 = null;
                                                }
                                                k0Var = k0VarX3;
                                                R(12, observableBoolean3);
                                                if (observableBoolean3 != null) {
                                                    z17 = observableBoolean3.b;
                                                } else {
                                                    z17 = false;
                                                }
                                                if (j14 != 0) {
                                                    if (z17) {
                                                        j16 = 67108864;
                                                    } else {
                                                        j16 = 33554432;
                                                    }
                                                    j15 = j12 | j16;
                                                } else {
                                                    j15 = j12;
                                                }
                                                if (z17) {
                                                    i21 = -1;
                                                } else {
                                                    i21 = -2;
                                                }
                                                i3 = i21;
                                                j13 = j15;
                                            } else {
                                                k0Var = k0VarX3;
                                                z5 = z16;
                                                j13 = j12;
                                                i3 = 0;
                                            }
                                        } else {
                                            oVar = oVar2;
                                            z4 = z13;
                                        }
                                        j14 = j12 & 1576960;
                                        if (j14 != 0) {
                                            z5 = z16;
                                            if (k0VarX3 != null) {
                                                observableBoolean3 = k0VarX3.L;
                                            } else {
                                                observableBoolean3 = null;
                                            }
                                            k0Var = k0VarX3;
                                            R(12, observableBoolean3);
                                            if (observableBoolean3 != null) {
                                                z17 = observableBoolean3.b;
                                            } else {
                                                z17 = false;
                                            }
                                            if (j14 != 0) {
                                                if (z17) {
                                                    j16 = 67108864;
                                                } else {
                                                    j16 = 33554432;
                                                }
                                                j15 = j12 | j16;
                                            } else {
                                                j15 = j12;
                                            }
                                            if (z17) {
                                                i21 = -1;
                                            } else {
                                                i21 = -2;
                                            }
                                            i3 = i21;
                                            j13 = j15;
                                        } else {
                                            k0Var = k0VarX3;
                                            z5 = z16;
                                            j13 = j12;
                                            i3 = 0;
                                        }
                                    } else {
                                        q0Var = q0Var;
                                        oVar = oVar2;
                                        z4 = z13;
                                        k0Var = null;
                                        j13 = j12;
                                        i3 = 0;
                                        z5 = false;
                                    }
                                    if ((j13 & j3) != 0) {
                                        j6 = j13;
                                        if (s0Var != null) {
                                            observableBoolean2 = s0Var.q;
                                        } else {
                                            observableBoolean2 = null;
                                        }
                                        R(15, observableBoolean2);
                                        z15 = observableBoolean2 != null ? observableBoolean2.b : false;
                                        if ((j6 & 1835008) != 0) {
                                            if (s0Var != null) {
                                                nVar = s0Var.f48155f;
                                            } else {
                                                nVar = null;
                                            }
                                            if ((j6 & 1572864) != 0 || nVar == null) {
                                                gVar2 = null;
                                            } else {
                                                gVar2 = (in.swiggy.android.discovery.g) nVar.f42345i.getF87262a();
                                            }
                                            if (nVar != null) {
                                                observableBoolean = nVar.f42341e;
                                            } else {
                                                observableBoolean = null;
                                            }
                                            gVar3 = gVar2;
                                            R(18, observableBoolean);
                                            if (observableBoolean != null) {
                                                boolean z20 = observableBoolean.b;
                                                i9 = i9;
                                                i10 = i10;
                                                z = z;
                                                i2 = i2;
                                                i3 = i3;
                                                i5 = i5;
                                                observableInt = observableInt;
                                                q0Var = q0Var;
                                                z4 = z4;
                                                dimension = dimension;
                                                i6 = i6;
                                                i8 = i8;
                                                oVar = oVar;
                                                k0Var = k0Var;
                                                n0Var = n0VarS3;
                                                i7 = i18;
                                                z3 = z20;
                                                z7 = z12;
                                                fVar = fVar;
                                                z2 = z15;
                                                str = str;
                                                z5 = z5;
                                                z8 = z8;
                                                gVar = gVar3;
                                            } else {
                                                gVar = gVar3;
                                            }
                                        } else {
                                            z15 = z15;
                                            gVar = null;
                                        }
                                        n0Var = n0VarS3;
                                        i7 = i18;
                                        z3 = false;
                                        z7 = z12;
                                        z2 = z15;
                                    } else {
                                        j6 = j13;
                                    }
                                    if ((j6 & 1835008) != 0) {
                                        if (s0Var != null) {
                                            nVar = s0Var.f48155f;
                                        } else {
                                            nVar = null;
                                        }
                                        if ((j6 & 1572864) != 0) {
                                            gVar2 = null;
                                        } else {
                                            gVar2 = null;
                                        }
                                        if (nVar != null) {
                                            observableBoolean = nVar.f42341e;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        gVar3 = gVar2;
                                        R(18, observableBoolean);
                                        if (observableBoolean != null) {
                                            boolean z21 = observableBoolean.b;
                                            i9 = i9;
                                            i10 = i10;
                                            z = z;
                                            i2 = i2;
                                            i3 = i3;
                                            i5 = i5;
                                            observableInt = observableInt;
                                            q0Var = q0Var;
                                            z4 = z4;
                                            dimension = dimension;
                                            i6 = i6;
                                            i8 = i8;
                                            oVar = oVar;
                                            k0Var = k0Var;
                                            n0Var = n0VarS3;
                                            i7 = i18;
                                            z3 = z21;
                                            z7 = z12;
                                            fVar = fVar;
                                            z2 = z15;
                                            str = str;
                                            z5 = z5;
                                            z8 = z8;
                                            gVar = gVar3;
                                        } else {
                                            gVar = gVar3;
                                        }
                                    } else {
                                        z15 = z15;
                                        gVar = null;
                                    }
                                    n0Var = n0VarS3;
                                    i7 = i18;
                                    z3 = false;
                                    z7 = z12;
                                    z2 = z15;
                                } else {
                                    i4 = i20;
                                    i2 = i19;
                                    q0Var = null;
                                    oVar2 = null;
                                    fVar = null;
                                }
                                z = false;
                                if ((j12 & 1576968) != 0) {
                                    if (s0Var != null) {
                                        k0VarX3 = s0Var.X3();
                                    } else {
                                        k0VarX3 = null;
                                    }
                                    if ((j12 & j5) != 0) {
                                        oVar = oVar2;
                                        if (k0VarX3 != null) {
                                            observableBoolean4 = k0VarX3.k2;
                                        } else {
                                            observableBoolean4 = null;
                                        }
                                        z4 = z13;
                                        R(3, observableBoolean4);
                                        if (observableBoolean4 != null) {
                                        }
                                        j14 = j12 & 1576960;
                                        if (j14 != 0) {
                                            z5 = z16;
                                            if (k0VarX3 != null) {
                                                observableBoolean3 = k0VarX3.L;
                                            } else {
                                                observableBoolean3 = null;
                                            }
                                            k0Var = k0VarX3;
                                            R(12, observableBoolean3);
                                            if (observableBoolean3 != null) {
                                                z17 = observableBoolean3.b;
                                            } else {
                                                z17 = false;
                                            }
                                            if (j14 != 0) {
                                                if (z17) {
                                                    j16 = 67108864;
                                                } else {
                                                    j16 = 33554432;
                                                }
                                                j15 = j12 | j16;
                                            } else {
                                                j15 = j12;
                                            }
                                            if (z17) {
                                                i21 = -1;
                                            } else {
                                                i21 = -2;
                                            }
                                            i3 = i21;
                                            j13 = j15;
                                        } else {
                                            k0Var = k0VarX3;
                                            z5 = z16;
                                            j13 = j12;
                                            i3 = 0;
                                        }
                                    } else {
                                        oVar = oVar2;
                                        z4 = z13;
                                    }
                                    j14 = j12 & 1576960;
                                    if (j14 != 0) {
                                        z5 = z16;
                                        if (k0VarX3 != null) {
                                            observableBoolean3 = k0VarX3.L;
                                        } else {
                                            observableBoolean3 = null;
                                        }
                                        k0Var = k0VarX3;
                                        R(12, observableBoolean3);
                                        if (observableBoolean3 != null) {
                                            z17 = observableBoolean3.b;
                                        } else {
                                            z17 = false;
                                        }
                                        if (j14 != 0) {
                                            if (z17) {
                                                j16 = 67108864;
                                            } else {
                                                j16 = 33554432;
                                            }
                                            j15 = j12 | j16;
                                        } else {
                                            j15 = j12;
                                        }
                                        if (z17) {
                                            i21 = -1;
                                        } else {
                                            i21 = -2;
                                        }
                                        i3 = i21;
                                        j13 = j15;
                                    } else {
                                        k0Var = k0VarX3;
                                        z5 = z16;
                                        j13 = j12;
                                        i3 = 0;
                                    }
                                } else {
                                    q0Var = q0Var;
                                    oVar = oVar2;
                                    z4 = z13;
                                    k0Var = null;
                                    j13 = j12;
                                    i3 = 0;
                                    z5 = false;
                                }
                                if ((j13 & j3) != 0) {
                                    j6 = j13;
                                    if (s0Var != null) {
                                        observableBoolean2 = s0Var.q;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    R(15, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                    }
                                    if ((j6 & 1835008) != 0) {
                                        if (s0Var != null) {
                                            nVar = s0Var.f48155f;
                                        } else {
                                            nVar = null;
                                        }
                                        if ((j6 & 1572864) != 0) {
                                            gVar2 = null;
                                        } else {
                                            gVar2 = null;
                                        }
                                        if (nVar != null) {
                                            observableBoolean = nVar.f42341e;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        gVar3 = gVar2;
                                        R(18, observableBoolean);
                                        if (observableBoolean != null) {
                                            boolean z22 = observableBoolean.b;
                                            i9 = i9;
                                            i10 = i10;
                                            z = z;
                                            i2 = i2;
                                            i3 = i3;
                                            i5 = i5;
                                            observableInt = observableInt;
                                            q0Var = q0Var;
                                            z4 = z4;
                                            dimension = dimension;
                                            i6 = i6;
                                            i8 = i8;
                                            oVar = oVar;
                                            k0Var = k0Var;
                                            n0Var = n0VarS3;
                                            i7 = i18;
                                            z3 = z22;
                                            z7 = z12;
                                            fVar = fVar;
                                            z2 = z15;
                                            str = str;
                                            z5 = z5;
                                            z8 = z8;
                                            gVar = gVar3;
                                        } else {
                                            gVar = gVar3;
                                        }
                                    } else {
                                        z15 = z15;
                                        gVar = null;
                                    }
                                    n0Var = n0VarS3;
                                    i7 = i18;
                                    z3 = false;
                                    z7 = z12;
                                    z2 = z15;
                                } else {
                                    j6 = j13;
                                }
                                if ((j6 & 1835008) != 0) {
                                    if (s0Var != null) {
                                        nVar = s0Var.f48155f;
                                    } else {
                                        nVar = null;
                                    }
                                    if ((j6 & 1572864) != 0) {
                                        gVar2 = null;
                                    } else {
                                        gVar2 = null;
                                    }
                                    if (nVar != null) {
                                        observableBoolean = nVar.f42341e;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    gVar3 = gVar2;
                                    R(18, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z23 = observableBoolean.b;
                                        i9 = i9;
                                        i10 = i10;
                                        z = z;
                                        i2 = i2;
                                        i3 = i3;
                                        i5 = i5;
                                        observableInt = observableInt;
                                        q0Var = q0Var;
                                        z4 = z4;
                                        dimension = dimension;
                                        i6 = i6;
                                        i8 = i8;
                                        oVar = oVar;
                                        k0Var = k0Var;
                                        n0Var = n0VarS3;
                                        i7 = i18;
                                        z3 = z23;
                                        z7 = z12;
                                        fVar = fVar;
                                        z2 = z15;
                                        str = str;
                                        z5 = z5;
                                        z8 = z8;
                                        gVar = gVar3;
                                    } else {
                                        gVar = gVar3;
                                    }
                                } else {
                                    z15 = z15;
                                    gVar = null;
                                }
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = false;
                                z7 = z12;
                                z2 = z15;
                            } else {
                                z6 = z14;
                                observableInt = null;
                            }
                            if ((j12 & 1572864) != 0) {
                                i4 = i20;
                                if (s0Var != null) {
                                    in.swiggy.android.feature.collection.q0 q0Var4 = s0Var.F;
                                    in.swiggy.android.discovery.viewmodels.o oVarA5 = s0Var.a4();
                                    q0Var2 = q0Var4;
                                    fVar2 = (in.swiggy.android.imCart.crouton.f) s0Var.n.getF87262a();
                                    oVar3 = oVarA5;
                                } else {
                                    oVar3 = null;
                                    fVar2 = null;
                                    q0Var2 = null;
                                }
                                i2 = i19;
                                if (oVar3 != null) {
                                    boolean z110 = oVar3.f43282g;
                                    oVar2 = oVar3;
                                    q0Var = q0Var2;
                                    fVar = fVar2;
                                    z = z110;
                                } else {
                                    oVar2 = oVar3;
                                    q0Var = q0Var2;
                                    fVar = fVar2;
                                }
                                if ((j12 & 1576968) != 0) {
                                    if (s0Var != null) {
                                        k0VarX3 = s0Var.X3();
                                    } else {
                                        k0VarX3 = null;
                                    }
                                    if ((j12 & j5) != 0) {
                                        oVar = oVar2;
                                        if (k0VarX3 != null) {
                                            observableBoolean4 = k0VarX3.k2;
                                        } else {
                                            observableBoolean4 = null;
                                        }
                                        z4 = z13;
                                        R(3, observableBoolean4);
                                        if (observableBoolean4 != null) {
                                        }
                                        j14 = j12 & 1576960;
                                        if (j14 != 0) {
                                            z5 = z16;
                                            if (k0VarX3 != null) {
                                                observableBoolean3 = k0VarX3.L;
                                            } else {
                                                observableBoolean3 = null;
                                            }
                                            k0Var = k0VarX3;
                                            R(12, observableBoolean3);
                                            if (observableBoolean3 != null) {
                                                z17 = observableBoolean3.b;
                                            } else {
                                                z17 = false;
                                            }
                                            if (j14 != 0) {
                                                if (z17) {
                                                    j16 = 67108864;
                                                } else {
                                                    j16 = 33554432;
                                                }
                                                j15 = j12 | j16;
                                            } else {
                                                j15 = j12;
                                            }
                                            if (z17) {
                                                i21 = -1;
                                            } else {
                                                i21 = -2;
                                            }
                                            i3 = i21;
                                            j13 = j15;
                                        } else {
                                            k0Var = k0VarX3;
                                            z5 = z16;
                                            j13 = j12;
                                            i3 = 0;
                                        }
                                    } else {
                                        oVar = oVar2;
                                        z4 = z13;
                                    }
                                    j14 = j12 & 1576960;
                                    if (j14 != 0) {
                                        z5 = z16;
                                        if (k0VarX3 != null) {
                                            observableBoolean3 = k0VarX3.L;
                                        } else {
                                            observableBoolean3 = null;
                                        }
                                        k0Var = k0VarX3;
                                        R(12, observableBoolean3);
                                        if (observableBoolean3 != null) {
                                            z17 = observableBoolean3.b;
                                        } else {
                                            z17 = false;
                                        }
                                        if (j14 != 0) {
                                            if (z17) {
                                                j16 = 67108864;
                                            } else {
                                                j16 = 33554432;
                                            }
                                            j15 = j12 | j16;
                                        } else {
                                            j15 = j12;
                                        }
                                        if (z17) {
                                            i21 = -1;
                                        } else {
                                            i21 = -2;
                                        }
                                        i3 = i21;
                                        j13 = j15;
                                    } else {
                                        k0Var = k0VarX3;
                                        z5 = z16;
                                        j13 = j12;
                                        i3 = 0;
                                    }
                                } else {
                                    q0Var = q0Var;
                                    oVar = oVar2;
                                    z4 = z13;
                                    k0Var = null;
                                    j13 = j12;
                                    i3 = 0;
                                    z5 = false;
                                }
                                if ((j13 & j3) != 0) {
                                    j6 = j13;
                                    if (s0Var != null) {
                                        observableBoolean2 = s0Var.q;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    R(15, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                    }
                                    if ((j6 & 1835008) != 0) {
                                        if (s0Var != null) {
                                            nVar = s0Var.f48155f;
                                        } else {
                                            nVar = null;
                                        }
                                        if ((j6 & 1572864) != 0) {
                                            gVar2 = null;
                                        } else {
                                            gVar2 = null;
                                        }
                                        if (nVar != null) {
                                            observableBoolean = nVar.f42341e;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        gVar3 = gVar2;
                                        R(18, observableBoolean);
                                        if (observableBoolean != null) {
                                            boolean z24 = observableBoolean.b;
                                            i9 = i9;
                                            i10 = i10;
                                            z = z;
                                            i2 = i2;
                                            i3 = i3;
                                            i5 = i5;
                                            observableInt = observableInt;
                                            q0Var = q0Var;
                                            z4 = z4;
                                            dimension = dimension;
                                            i6 = i6;
                                            i8 = i8;
                                            oVar = oVar;
                                            k0Var = k0Var;
                                            n0Var = n0VarS3;
                                            i7 = i18;
                                            z3 = z24;
                                            z7 = z12;
                                            fVar = fVar;
                                            z2 = z15;
                                            str = str;
                                            z5 = z5;
                                            z8 = z8;
                                            gVar = gVar3;
                                        } else {
                                            gVar = gVar3;
                                        }
                                    } else {
                                        z15 = z15;
                                        gVar = null;
                                    }
                                    n0Var = n0VarS3;
                                    i7 = i18;
                                    z3 = false;
                                    z7 = z12;
                                    z2 = z15;
                                } else {
                                    j6 = j13;
                                }
                                if ((j6 & 1835008) != 0) {
                                    if (s0Var != null) {
                                        nVar = s0Var.f48155f;
                                    } else {
                                        nVar = null;
                                    }
                                    if ((j6 & 1572864) != 0) {
                                        gVar2 = null;
                                    } else {
                                        gVar2 = null;
                                    }
                                    if (nVar != null) {
                                        observableBoolean = nVar.f42341e;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    gVar3 = gVar2;
                                    R(18, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z25 = observableBoolean.b;
                                        i9 = i9;
                                        i10 = i10;
                                        z = z;
                                        i2 = i2;
                                        i3 = i3;
                                        i5 = i5;
                                        observableInt = observableInt;
                                        q0Var = q0Var;
                                        z4 = z4;
                                        dimension = dimension;
                                        i6 = i6;
                                        i8 = i8;
                                        oVar = oVar;
                                        k0Var = k0Var;
                                        n0Var = n0VarS3;
                                        i7 = i18;
                                        z3 = z25;
                                        z7 = z12;
                                        fVar = fVar;
                                        z2 = z15;
                                        str = str;
                                        z5 = z5;
                                        z8 = z8;
                                        gVar = gVar3;
                                    } else {
                                        gVar = gVar3;
                                    }
                                } else {
                                    z15 = z15;
                                    gVar = null;
                                }
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = false;
                                z7 = z12;
                                z2 = z15;
                            } else {
                                i4 = i20;
                                i2 = i19;
                                q0Var = null;
                                oVar2 = null;
                                fVar = null;
                            }
                            z = false;
                            if ((j12 & 1576968) != 0) {
                                if (s0Var != null) {
                                    k0VarX3 = s0Var.X3();
                                } else {
                                    k0VarX3 = null;
                                }
                                if ((j12 & j5) != 0) {
                                    oVar = oVar2;
                                    if (k0VarX3 != null) {
                                        observableBoolean4 = k0VarX3.k2;
                                    } else {
                                        observableBoolean4 = null;
                                    }
                                    z4 = z13;
                                    R(3, observableBoolean4);
                                    if (observableBoolean4 != null) {
                                    }
                                    j14 = j12 & 1576960;
                                    if (j14 != 0) {
                                        z5 = z16;
                                        if (k0VarX3 != null) {
                                            observableBoolean3 = k0VarX3.L;
                                        } else {
                                            observableBoolean3 = null;
                                        }
                                        k0Var = k0VarX3;
                                        R(12, observableBoolean3);
                                        if (observableBoolean3 != null) {
                                            z17 = observableBoolean3.b;
                                        } else {
                                            z17 = false;
                                        }
                                        if (j14 != 0) {
                                            if (z17) {
                                                j16 = 67108864;
                                            } else {
                                                j16 = 33554432;
                                            }
                                            j15 = j12 | j16;
                                        } else {
                                            j15 = j12;
                                        }
                                        if (z17) {
                                            i21 = -1;
                                        } else {
                                            i21 = -2;
                                        }
                                        i3 = i21;
                                        j13 = j15;
                                    } else {
                                        k0Var = k0VarX3;
                                        z5 = z16;
                                        j13 = j12;
                                        i3 = 0;
                                    }
                                } else {
                                    oVar = oVar2;
                                    z4 = z13;
                                }
                                j14 = j12 & 1576960;
                                if (j14 != 0) {
                                    z5 = z16;
                                    if (k0VarX3 != null) {
                                        observableBoolean3 = k0VarX3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    k0Var = k0VarX3;
                                    R(12, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z17 = observableBoolean3.b;
                                    } else {
                                        z17 = false;
                                    }
                                    if (j14 != 0) {
                                        if (z17) {
                                            j16 = 67108864;
                                        } else {
                                            j16 = 33554432;
                                        }
                                        j15 = j12 | j16;
                                    } else {
                                        j15 = j12;
                                    }
                                    if (z17) {
                                        i21 = -1;
                                    } else {
                                        i21 = -2;
                                    }
                                    i3 = i21;
                                    j13 = j15;
                                } else {
                                    k0Var = k0VarX3;
                                    z5 = z16;
                                    j13 = j12;
                                    i3 = 0;
                                }
                            } else {
                                q0Var = q0Var;
                                oVar = oVar2;
                                z4 = z13;
                                k0Var = null;
                                j13 = j12;
                                i3 = 0;
                                z5 = false;
                            }
                            if ((j13 & j3) != 0) {
                                j6 = j13;
                                if (s0Var != null) {
                                    observableBoolean2 = s0Var.q;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(15, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j6 & 1835008) != 0) {
                                    if (s0Var != null) {
                                        nVar = s0Var.f48155f;
                                    } else {
                                        nVar = null;
                                    }
                                    if ((j6 & 1572864) != 0) {
                                        gVar2 = null;
                                    } else {
                                        gVar2 = null;
                                    }
                                    if (nVar != null) {
                                        observableBoolean = nVar.f42341e;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    gVar3 = gVar2;
                                    R(18, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z26 = observableBoolean.b;
                                        i9 = i9;
                                        i10 = i10;
                                        z = z;
                                        i2 = i2;
                                        i3 = i3;
                                        i5 = i5;
                                        observableInt = observableInt;
                                        q0Var = q0Var;
                                        z4 = z4;
                                        dimension = dimension;
                                        i6 = i6;
                                        i8 = i8;
                                        oVar = oVar;
                                        k0Var = k0Var;
                                        n0Var = n0VarS3;
                                        i7 = i18;
                                        z3 = z26;
                                        z7 = z12;
                                        fVar = fVar;
                                        z2 = z15;
                                        str = str;
                                        z5 = z5;
                                        z8 = z8;
                                        gVar = gVar3;
                                    } else {
                                        gVar = gVar3;
                                    }
                                } else {
                                    z15 = z15;
                                    gVar = null;
                                }
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = false;
                                z7 = z12;
                                z2 = z15;
                            } else {
                                j6 = j13;
                            }
                            if ((j6 & 1835008) != 0) {
                                if (s0Var != null) {
                                    nVar = s0Var.f48155f;
                                } else {
                                    nVar = null;
                                }
                                if ((j6 & 1572864) != 0) {
                                    gVar2 = null;
                                } else {
                                    gVar2 = null;
                                }
                                if (nVar != null) {
                                    observableBoolean = nVar.f42341e;
                                } else {
                                    observableBoolean = null;
                                }
                                gVar3 = gVar2;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z27 = observableBoolean.b;
                                    i9 = i9;
                                    i10 = i10;
                                    z = z;
                                    i2 = i2;
                                    i3 = i3;
                                    i5 = i5;
                                    observableInt = observableInt;
                                    q0Var = q0Var;
                                    z4 = z4;
                                    dimension = dimension;
                                    i6 = i6;
                                    i8 = i8;
                                    oVar = oVar;
                                    k0Var = k0Var;
                                    n0Var = n0VarS3;
                                    i7 = i18;
                                    z3 = z27;
                                    z7 = z12;
                                    fVar = fVar;
                                    z2 = z15;
                                    str = str;
                                    z5 = z5;
                                    z8 = z8;
                                    gVar = gVar3;
                                } else {
                                    gVar = gVar3;
                                }
                            } else {
                                z15 = z15;
                                gVar = null;
                            }
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = false;
                            z7 = z12;
                            z2 = z15;
                        } else {
                            j12 = j2;
                        }
                        if ((j12 & 1573120) == 0) {
                            if (n0VarS3 != null) {
                                observableInt3 = n0VarS3.v;
                            } else {
                                observableInt3 = null;
                            }
                            R(8, observableInt3);
                            if (observableInt3 != null) {
                            }
                        }
                        if ((j12 & 1574912) != 0) {
                            if (s0Var != null) {
                                observableInt = s0Var.y;
                            } else {
                                observableInt = null;
                            }
                            z6 = z14;
                            R(11, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j12 & 1572864) != 0) {
                                i4 = i20;
                                if (s0Var != null) {
                                    in.swiggy.android.feature.collection.q0 q0Var5 = s0Var.F;
                                    in.swiggy.android.discovery.viewmodels.o oVarA6 = s0Var.a4();
                                    q0Var2 = q0Var5;
                                    fVar2 = (in.swiggy.android.imCart.crouton.f) s0Var.n.getF87262a();
                                    oVar3 = oVarA6;
                                } else {
                                    oVar3 = null;
                                    fVar2 = null;
                                    q0Var2 = null;
                                }
                                i2 = i19;
                                if (oVar3 != null) {
                                    boolean z111 = oVar3.f43282g;
                                    oVar2 = oVar3;
                                    q0Var = q0Var2;
                                    fVar = fVar2;
                                    z = z111;
                                } else {
                                    oVar2 = oVar3;
                                    q0Var = q0Var2;
                                    fVar = fVar2;
                                }
                                if ((j12 & 1576968) != 0) {
                                    if (s0Var != null) {
                                        k0VarX3 = s0Var.X3();
                                    } else {
                                        k0VarX3 = null;
                                    }
                                    if ((j12 & j5) != 0) {
                                        oVar = oVar2;
                                        if (k0VarX3 != null) {
                                            observableBoolean4 = k0VarX3.k2;
                                        } else {
                                            observableBoolean4 = null;
                                        }
                                        z4 = z13;
                                        R(3, observableBoolean4);
                                        if (observableBoolean4 != null) {
                                        }
                                        j14 = j12 & 1576960;
                                        if (j14 != 0) {
                                            z5 = z16;
                                            if (k0VarX3 != null) {
                                                observableBoolean3 = k0VarX3.L;
                                            } else {
                                                observableBoolean3 = null;
                                            }
                                            k0Var = k0VarX3;
                                            R(12, observableBoolean3);
                                            if (observableBoolean3 != null) {
                                                z17 = observableBoolean3.b;
                                            } else {
                                                z17 = false;
                                            }
                                            if (j14 != 0) {
                                                if (z17) {
                                                    j16 = 67108864;
                                                } else {
                                                    j16 = 33554432;
                                                }
                                                j15 = j12 | j16;
                                            } else {
                                                j15 = j12;
                                            }
                                            if (z17) {
                                                i21 = -1;
                                            } else {
                                                i21 = -2;
                                            }
                                            i3 = i21;
                                            j13 = j15;
                                        } else {
                                            k0Var = k0VarX3;
                                            z5 = z16;
                                            j13 = j12;
                                            i3 = 0;
                                        }
                                    } else {
                                        oVar = oVar2;
                                        z4 = z13;
                                    }
                                    j14 = j12 & 1576960;
                                    if (j14 != 0) {
                                        z5 = z16;
                                        if (k0VarX3 != null) {
                                            observableBoolean3 = k0VarX3.L;
                                        } else {
                                            observableBoolean3 = null;
                                        }
                                        k0Var = k0VarX3;
                                        R(12, observableBoolean3);
                                        if (observableBoolean3 != null) {
                                            z17 = observableBoolean3.b;
                                        } else {
                                            z17 = false;
                                        }
                                        if (j14 != 0) {
                                            if (z17) {
                                                j16 = 67108864;
                                            } else {
                                                j16 = 33554432;
                                            }
                                            j15 = j12 | j16;
                                        } else {
                                            j15 = j12;
                                        }
                                        if (z17) {
                                            i21 = -1;
                                        } else {
                                            i21 = -2;
                                        }
                                        i3 = i21;
                                        j13 = j15;
                                    } else {
                                        k0Var = k0VarX3;
                                        z5 = z16;
                                        j13 = j12;
                                        i3 = 0;
                                    }
                                } else {
                                    q0Var = q0Var;
                                    oVar = oVar2;
                                    z4 = z13;
                                    k0Var = null;
                                    j13 = j12;
                                    i3 = 0;
                                    z5 = false;
                                }
                                if ((j13 & j3) != 0) {
                                    j6 = j13;
                                    if (s0Var != null) {
                                        observableBoolean2 = s0Var.q;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    R(15, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                    }
                                    if ((j6 & 1835008) != 0) {
                                        if (s0Var != null) {
                                            nVar = s0Var.f48155f;
                                        } else {
                                            nVar = null;
                                        }
                                        if ((j6 & 1572864) != 0) {
                                            gVar2 = null;
                                        } else {
                                            gVar2 = null;
                                        }
                                        if (nVar != null) {
                                            observableBoolean = nVar.f42341e;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        gVar3 = gVar2;
                                        R(18, observableBoolean);
                                        if (observableBoolean != null) {
                                            boolean z28 = observableBoolean.b;
                                            i9 = i9;
                                            i10 = i10;
                                            z = z;
                                            i2 = i2;
                                            i3 = i3;
                                            i5 = i5;
                                            observableInt = observableInt;
                                            q0Var = q0Var;
                                            z4 = z4;
                                            dimension = dimension;
                                            i6 = i6;
                                            i8 = i8;
                                            oVar = oVar;
                                            k0Var = k0Var;
                                            n0Var = n0VarS3;
                                            i7 = i18;
                                            z3 = z28;
                                            z7 = z12;
                                            fVar = fVar;
                                            z2 = z15;
                                            str = str;
                                            z5 = z5;
                                            z8 = z8;
                                            gVar = gVar3;
                                        } else {
                                            gVar = gVar3;
                                        }
                                    } else {
                                        z15 = z15;
                                        gVar = null;
                                    }
                                    n0Var = n0VarS3;
                                    i7 = i18;
                                    z3 = false;
                                    z7 = z12;
                                    z2 = z15;
                                } else {
                                    j6 = j13;
                                }
                                if ((j6 & 1835008) != 0) {
                                    if (s0Var != null) {
                                        nVar = s0Var.f48155f;
                                    } else {
                                        nVar = null;
                                    }
                                    if ((j6 & 1572864) != 0) {
                                        gVar2 = null;
                                    } else {
                                        gVar2 = null;
                                    }
                                    if (nVar != null) {
                                        observableBoolean = nVar.f42341e;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    gVar3 = gVar2;
                                    R(18, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z29 = observableBoolean.b;
                                        i9 = i9;
                                        i10 = i10;
                                        z = z;
                                        i2 = i2;
                                        i3 = i3;
                                        i5 = i5;
                                        observableInt = observableInt;
                                        q0Var = q0Var;
                                        z4 = z4;
                                        dimension = dimension;
                                        i6 = i6;
                                        i8 = i8;
                                        oVar = oVar;
                                        k0Var = k0Var;
                                        n0Var = n0VarS3;
                                        i7 = i18;
                                        z3 = z29;
                                        z7 = z12;
                                        fVar = fVar;
                                        z2 = z15;
                                        str = str;
                                        z5 = z5;
                                        z8 = z8;
                                        gVar = gVar3;
                                    } else {
                                        gVar = gVar3;
                                    }
                                } else {
                                    z15 = z15;
                                    gVar = null;
                                }
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = false;
                                z7 = z12;
                                z2 = z15;
                            } else {
                                i4 = i20;
                                i2 = i19;
                                q0Var = null;
                                oVar2 = null;
                                fVar = null;
                            }
                            z = false;
                            if ((j12 & 1576968) != 0) {
                                if (s0Var != null) {
                                    k0VarX3 = s0Var.X3();
                                } else {
                                    k0VarX3 = null;
                                }
                                if ((j12 & j5) != 0) {
                                    oVar = oVar2;
                                    if (k0VarX3 != null) {
                                        observableBoolean4 = k0VarX3.k2;
                                    } else {
                                        observableBoolean4 = null;
                                    }
                                    z4 = z13;
                                    R(3, observableBoolean4);
                                    if (observableBoolean4 != null) {
                                    }
                                    j14 = j12 & 1576960;
                                    if (j14 != 0) {
                                        z5 = z16;
                                        if (k0VarX3 != null) {
                                            observableBoolean3 = k0VarX3.L;
                                        } else {
                                            observableBoolean3 = null;
                                        }
                                        k0Var = k0VarX3;
                                        R(12, observableBoolean3);
                                        if (observableBoolean3 != null) {
                                            z17 = observableBoolean3.b;
                                        } else {
                                            z17 = false;
                                        }
                                        if (j14 != 0) {
                                            if (z17) {
                                                j16 = 67108864;
                                            } else {
                                                j16 = 33554432;
                                            }
                                            j15 = j12 | j16;
                                        } else {
                                            j15 = j12;
                                        }
                                        if (z17) {
                                            i21 = -1;
                                        } else {
                                            i21 = -2;
                                        }
                                        i3 = i21;
                                        j13 = j15;
                                    } else {
                                        k0Var = k0VarX3;
                                        z5 = z16;
                                        j13 = j12;
                                        i3 = 0;
                                    }
                                } else {
                                    oVar = oVar2;
                                    z4 = z13;
                                }
                                j14 = j12 & 1576960;
                                if (j14 != 0) {
                                    z5 = z16;
                                    if (k0VarX3 != null) {
                                        observableBoolean3 = k0VarX3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    k0Var = k0VarX3;
                                    R(12, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z17 = observableBoolean3.b;
                                    } else {
                                        z17 = false;
                                    }
                                    if (j14 != 0) {
                                        if (z17) {
                                            j16 = 67108864;
                                        } else {
                                            j16 = 33554432;
                                        }
                                        j15 = j12 | j16;
                                    } else {
                                        j15 = j12;
                                    }
                                    if (z17) {
                                        i21 = -1;
                                    } else {
                                        i21 = -2;
                                    }
                                    i3 = i21;
                                    j13 = j15;
                                } else {
                                    k0Var = k0VarX3;
                                    z5 = z16;
                                    j13 = j12;
                                    i3 = 0;
                                }
                            } else {
                                q0Var = q0Var;
                                oVar = oVar2;
                                z4 = z13;
                                k0Var = null;
                                j13 = j12;
                                i3 = 0;
                                z5 = false;
                            }
                            if ((j13 & j3) != 0) {
                                j6 = j13;
                                if (s0Var != null) {
                                    observableBoolean2 = s0Var.q;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(15, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j6 & 1835008) != 0) {
                                    if (s0Var != null) {
                                        nVar = s0Var.f48155f;
                                    } else {
                                        nVar = null;
                                    }
                                    if ((j6 & 1572864) != 0) {
                                        gVar2 = null;
                                    } else {
                                        gVar2 = null;
                                    }
                                    if (nVar != null) {
                                        observableBoolean = nVar.f42341e;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    gVar3 = gVar2;
                                    R(18, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z210 = observableBoolean.b;
                                        i9 = i9;
                                        i10 = i10;
                                        z = z;
                                        i2 = i2;
                                        i3 = i3;
                                        i5 = i5;
                                        observableInt = observableInt;
                                        q0Var = q0Var;
                                        z4 = z4;
                                        dimension = dimension;
                                        i6 = i6;
                                        i8 = i8;
                                        oVar = oVar;
                                        k0Var = k0Var;
                                        n0Var = n0VarS3;
                                        i7 = i18;
                                        z3 = z210;
                                        z7 = z12;
                                        fVar = fVar;
                                        z2 = z15;
                                        str = str;
                                        z5 = z5;
                                        z8 = z8;
                                        gVar = gVar3;
                                    } else {
                                        gVar = gVar3;
                                    }
                                } else {
                                    z15 = z15;
                                    gVar = null;
                                }
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = false;
                                z7 = z12;
                                z2 = z15;
                            } else {
                                j6 = j13;
                            }
                            if ((j6 & 1835008) != 0) {
                                if (s0Var != null) {
                                    nVar = s0Var.f48155f;
                                } else {
                                    nVar = null;
                                }
                                if ((j6 & 1572864) != 0) {
                                    gVar2 = null;
                                } else {
                                    gVar2 = null;
                                }
                                if (nVar != null) {
                                    observableBoolean = nVar.f42341e;
                                } else {
                                    observableBoolean = null;
                                }
                                gVar3 = gVar2;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z211 = observableBoolean.b;
                                    i9 = i9;
                                    i10 = i10;
                                    z = z;
                                    i2 = i2;
                                    i3 = i3;
                                    i5 = i5;
                                    observableInt = observableInt;
                                    q0Var = q0Var;
                                    z4 = z4;
                                    dimension = dimension;
                                    i6 = i6;
                                    i8 = i8;
                                    oVar = oVar;
                                    k0Var = k0Var;
                                    n0Var = n0VarS3;
                                    i7 = i18;
                                    z3 = z211;
                                    z7 = z12;
                                    fVar = fVar;
                                    z2 = z15;
                                    str = str;
                                    z5 = z5;
                                    z8 = z8;
                                    gVar = gVar3;
                                } else {
                                    gVar = gVar3;
                                }
                            } else {
                                z15 = z15;
                                gVar = null;
                            }
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = false;
                            z7 = z12;
                            z2 = z15;
                        } else {
                            z6 = z14;
                            observableInt = null;
                        }
                        if ((j12 & 1572864) != 0) {
                            i4 = i20;
                            if (s0Var != null) {
                                in.swiggy.android.feature.collection.q0 q0Var6 = s0Var.F;
                                in.swiggy.android.discovery.viewmodels.o oVarA7 = s0Var.a4();
                                q0Var2 = q0Var6;
                                fVar2 = (in.swiggy.android.imCart.crouton.f) s0Var.n.getF87262a();
                                oVar3 = oVarA7;
                            } else {
                                oVar3 = null;
                                fVar2 = null;
                                q0Var2 = null;
                            }
                            i2 = i19;
                            if (oVar3 != null) {
                                boolean z112 = oVar3.f43282g;
                                oVar2 = oVar3;
                                q0Var = q0Var2;
                                fVar = fVar2;
                                z = z112;
                            } else {
                                oVar2 = oVar3;
                                q0Var = q0Var2;
                                fVar = fVar2;
                            }
                            if ((j12 & 1576968) != 0) {
                                if (s0Var != null) {
                                    k0VarX3 = s0Var.X3();
                                } else {
                                    k0VarX3 = null;
                                }
                                if ((j12 & j5) != 0) {
                                    oVar = oVar2;
                                    if (k0VarX3 != null) {
                                        observableBoolean4 = k0VarX3.k2;
                                    } else {
                                        observableBoolean4 = null;
                                    }
                                    z4 = z13;
                                    R(3, observableBoolean4);
                                    if (observableBoolean4 != null) {
                                    }
                                    j14 = j12 & 1576960;
                                    if (j14 != 0) {
                                        z5 = z16;
                                        if (k0VarX3 != null) {
                                            observableBoolean3 = k0VarX3.L;
                                        } else {
                                            observableBoolean3 = null;
                                        }
                                        k0Var = k0VarX3;
                                        R(12, observableBoolean3);
                                        if (observableBoolean3 != null) {
                                            z17 = observableBoolean3.b;
                                        } else {
                                            z17 = false;
                                        }
                                        if (j14 != 0) {
                                            if (z17) {
                                                j16 = 67108864;
                                            } else {
                                                j16 = 33554432;
                                            }
                                            j15 = j12 | j16;
                                        } else {
                                            j15 = j12;
                                        }
                                        if (z17) {
                                            i21 = -1;
                                        } else {
                                            i21 = -2;
                                        }
                                        i3 = i21;
                                        j13 = j15;
                                    } else {
                                        k0Var = k0VarX3;
                                        z5 = z16;
                                        j13 = j12;
                                        i3 = 0;
                                    }
                                } else {
                                    oVar = oVar2;
                                    z4 = z13;
                                }
                                j14 = j12 & 1576960;
                                if (j14 != 0) {
                                    z5 = z16;
                                    if (k0VarX3 != null) {
                                        observableBoolean3 = k0VarX3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    k0Var = k0VarX3;
                                    R(12, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z17 = observableBoolean3.b;
                                    } else {
                                        z17 = false;
                                    }
                                    if (j14 != 0) {
                                        if (z17) {
                                            j16 = 67108864;
                                        } else {
                                            j16 = 33554432;
                                        }
                                        j15 = j12 | j16;
                                    } else {
                                        j15 = j12;
                                    }
                                    if (z17) {
                                        i21 = -1;
                                    } else {
                                        i21 = -2;
                                    }
                                    i3 = i21;
                                    j13 = j15;
                                } else {
                                    k0Var = k0VarX3;
                                    z5 = z16;
                                    j13 = j12;
                                    i3 = 0;
                                }
                            } else {
                                q0Var = q0Var;
                                oVar = oVar2;
                                z4 = z13;
                                k0Var = null;
                                j13 = j12;
                                i3 = 0;
                                z5 = false;
                            }
                            if ((j13 & j3) != 0) {
                                j6 = j13;
                                if (s0Var != null) {
                                    observableBoolean2 = s0Var.q;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(15, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j6 & 1835008) != 0) {
                                    if (s0Var != null) {
                                        nVar = s0Var.f48155f;
                                    } else {
                                        nVar = null;
                                    }
                                    if ((j6 & 1572864) != 0) {
                                        gVar2 = null;
                                    } else {
                                        gVar2 = null;
                                    }
                                    if (nVar != null) {
                                        observableBoolean = nVar.f42341e;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    gVar3 = gVar2;
                                    R(18, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z212 = observableBoolean.b;
                                        i9 = i9;
                                        i10 = i10;
                                        z = z;
                                        i2 = i2;
                                        i3 = i3;
                                        i5 = i5;
                                        observableInt = observableInt;
                                        q0Var = q0Var;
                                        z4 = z4;
                                        dimension = dimension;
                                        i6 = i6;
                                        i8 = i8;
                                        oVar = oVar;
                                        k0Var = k0Var;
                                        n0Var = n0VarS3;
                                        i7 = i18;
                                        z3 = z212;
                                        z7 = z12;
                                        fVar = fVar;
                                        z2 = z15;
                                        str = str;
                                        z5 = z5;
                                        z8 = z8;
                                        gVar = gVar3;
                                    } else {
                                        gVar = gVar3;
                                    }
                                } else {
                                    z15 = z15;
                                    gVar = null;
                                }
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = false;
                                z7 = z12;
                                z2 = z15;
                            } else {
                                j6 = j13;
                            }
                            if ((j6 & 1835008) != 0) {
                                if (s0Var != null) {
                                    nVar = s0Var.f48155f;
                                } else {
                                    nVar = null;
                                }
                                if ((j6 & 1572864) != 0) {
                                    gVar2 = null;
                                } else {
                                    gVar2 = null;
                                }
                                if (nVar != null) {
                                    observableBoolean = nVar.f42341e;
                                } else {
                                    observableBoolean = null;
                                }
                                gVar3 = gVar2;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z213 = observableBoolean.b;
                                    i9 = i9;
                                    i10 = i10;
                                    z = z;
                                    i2 = i2;
                                    i3 = i3;
                                    i5 = i5;
                                    observableInt = observableInt;
                                    q0Var = q0Var;
                                    z4 = z4;
                                    dimension = dimension;
                                    i6 = i6;
                                    i8 = i8;
                                    oVar = oVar;
                                    k0Var = k0Var;
                                    n0Var = n0VarS3;
                                    i7 = i18;
                                    z3 = z213;
                                    z7 = z12;
                                    fVar = fVar;
                                    z2 = z15;
                                    str = str;
                                    z5 = z5;
                                    z8 = z8;
                                    gVar = gVar3;
                                } else {
                                    gVar = gVar3;
                                }
                            } else {
                                z15 = z15;
                                gVar = null;
                            }
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = false;
                            z7 = z12;
                            z2 = z15;
                        } else {
                            i4 = i20;
                            i2 = i19;
                            q0Var = null;
                            oVar2 = null;
                            fVar = null;
                        }
                        z = false;
                        if ((j12 & 1576968) != 0) {
                            if (s0Var != null) {
                                k0VarX3 = s0Var.X3();
                            } else {
                                k0VarX3 = null;
                            }
                            if ((j12 & j5) != 0) {
                                oVar = oVar2;
                                if (k0VarX3 != null) {
                                    observableBoolean4 = k0VarX3.k2;
                                } else {
                                    observableBoolean4 = null;
                                }
                                z4 = z13;
                                R(3, observableBoolean4);
                                if (observableBoolean4 != null) {
                                }
                                j14 = j12 & 1576960;
                                if (j14 != 0) {
                                    z5 = z16;
                                    if (k0VarX3 != null) {
                                        observableBoolean3 = k0VarX3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    k0Var = k0VarX3;
                                    R(12, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z17 = observableBoolean3.b;
                                    } else {
                                        z17 = false;
                                    }
                                    if (j14 != 0) {
                                        if (z17) {
                                            j16 = 67108864;
                                        } else {
                                            j16 = 33554432;
                                        }
                                        j15 = j12 | j16;
                                    } else {
                                        j15 = j12;
                                    }
                                    if (z17) {
                                        i21 = -1;
                                    } else {
                                        i21 = -2;
                                    }
                                    i3 = i21;
                                    j13 = j15;
                                } else {
                                    k0Var = k0VarX3;
                                    z5 = z16;
                                    j13 = j12;
                                    i3 = 0;
                                }
                            } else {
                                oVar = oVar2;
                                z4 = z13;
                            }
                            j14 = j12 & 1576960;
                            if (j14 != 0) {
                                z5 = z16;
                                if (k0VarX3 != null) {
                                    observableBoolean3 = k0VarX3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                k0Var = k0VarX3;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z17 = observableBoolean3.b;
                                } else {
                                    z17 = false;
                                }
                                if (j14 != 0) {
                                    if (z17) {
                                        j16 = 67108864;
                                    } else {
                                        j16 = 33554432;
                                    }
                                    j15 = j12 | j16;
                                } else {
                                    j15 = j12;
                                }
                                if (z17) {
                                    i21 = -1;
                                } else {
                                    i21 = -2;
                                }
                                i3 = i21;
                                j13 = j15;
                            } else {
                                k0Var = k0VarX3;
                                z5 = z16;
                                j13 = j12;
                                i3 = 0;
                            }
                        } else {
                            q0Var = q0Var;
                            oVar = oVar2;
                            z4 = z13;
                            k0Var = null;
                            j13 = j12;
                            i3 = 0;
                            z5 = false;
                        }
                        if ((j13 & j3) != 0) {
                            j6 = j13;
                            if (s0Var != null) {
                                observableBoolean2 = s0Var.q;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j6 & 1835008) != 0) {
                                if (s0Var != null) {
                                    nVar = s0Var.f48155f;
                                } else {
                                    nVar = null;
                                }
                                if ((j6 & 1572864) != 0) {
                                    gVar2 = null;
                                } else {
                                    gVar2 = null;
                                }
                                if (nVar != null) {
                                    observableBoolean = nVar.f42341e;
                                } else {
                                    observableBoolean = null;
                                }
                                gVar3 = gVar2;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z214 = observableBoolean.b;
                                    i9 = i9;
                                    i10 = i10;
                                    z = z;
                                    i2 = i2;
                                    i3 = i3;
                                    i5 = i5;
                                    observableInt = observableInt;
                                    q0Var = q0Var;
                                    z4 = z4;
                                    dimension = dimension;
                                    i6 = i6;
                                    i8 = i8;
                                    oVar = oVar;
                                    k0Var = k0Var;
                                    n0Var = n0VarS3;
                                    i7 = i18;
                                    z3 = z214;
                                    z7 = z12;
                                    fVar = fVar;
                                    z2 = z15;
                                    str = str;
                                    z5 = z5;
                                    z8 = z8;
                                    gVar = gVar3;
                                } else {
                                    gVar = gVar3;
                                }
                            } else {
                                z15 = z15;
                                gVar = null;
                            }
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = false;
                            z7 = z12;
                            z2 = z15;
                        } else {
                            j6 = j13;
                        }
                        if ((j6 & 1835008) != 0) {
                            if (s0Var != null) {
                                nVar = s0Var.f48155f;
                            } else {
                                nVar = null;
                            }
                            if ((j6 & 1572864) != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = null;
                            }
                            if (nVar != null) {
                                observableBoolean = nVar.f42341e;
                            } else {
                                observableBoolean = null;
                            }
                            gVar3 = gVar2;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z215 = observableBoolean.b;
                                i9 = i9;
                                i10 = i10;
                                z = z;
                                i2 = i2;
                                i3 = i3;
                                i5 = i5;
                                observableInt = observableInt;
                                q0Var = q0Var;
                                z4 = z4;
                                dimension = dimension;
                                i6 = i6;
                                i8 = i8;
                                oVar = oVar;
                                k0Var = k0Var;
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = z215;
                                z7 = z12;
                                fVar = fVar;
                                z2 = z15;
                                str = str;
                                z5 = z5;
                                z8 = z8;
                                gVar = gVar3;
                            } else {
                                gVar = gVar3;
                            }
                        } else {
                            z15 = z15;
                            gVar = null;
                        }
                        n0Var = n0VarS3;
                        i7 = i18;
                        z3 = false;
                        z7 = z12;
                        z2 = z15;
                    } else {
                        j12 = j2;
                        n0VarS3 = null;
                        z14 = false;
                    }
                    if ((j12 & 1574912) != 0) {
                        if (s0Var != null) {
                            observableInt = s0Var.y;
                        } else {
                            observableInt = null;
                        }
                        z6 = z14;
                        R(11, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j12 & 1572864) != 0) {
                            i4 = i20;
                            if (s0Var != null) {
                                in.swiggy.android.feature.collection.q0 q0Var7 = s0Var.F;
                                in.swiggy.android.discovery.viewmodels.o oVarA8 = s0Var.a4();
                                q0Var2 = q0Var7;
                                fVar2 = (in.swiggy.android.imCart.crouton.f) s0Var.n.getF87262a();
                                oVar3 = oVarA8;
                            } else {
                                oVar3 = null;
                                fVar2 = null;
                                q0Var2 = null;
                            }
                            i2 = i19;
                            if (oVar3 != null) {
                                boolean z113 = oVar3.f43282g;
                                oVar2 = oVar3;
                                q0Var = q0Var2;
                                fVar = fVar2;
                                z = z113;
                            } else {
                                oVar2 = oVar3;
                                q0Var = q0Var2;
                                fVar = fVar2;
                            }
                            if ((j12 & 1576968) != 0) {
                                if (s0Var != null) {
                                    k0VarX3 = s0Var.X3();
                                } else {
                                    k0VarX3 = null;
                                }
                                if ((j12 & j5) != 0) {
                                    oVar = oVar2;
                                    if (k0VarX3 != null) {
                                        observableBoolean4 = k0VarX3.k2;
                                    } else {
                                        observableBoolean4 = null;
                                    }
                                    z4 = z13;
                                    R(3, observableBoolean4);
                                    if (observableBoolean4 != null) {
                                    }
                                    j14 = j12 & 1576960;
                                    if (j14 != 0) {
                                        z5 = z16;
                                        if (k0VarX3 != null) {
                                            observableBoolean3 = k0VarX3.L;
                                        } else {
                                            observableBoolean3 = null;
                                        }
                                        k0Var = k0VarX3;
                                        R(12, observableBoolean3);
                                        if (observableBoolean3 != null) {
                                            z17 = observableBoolean3.b;
                                        } else {
                                            z17 = false;
                                        }
                                        if (j14 != 0) {
                                            if (z17) {
                                                j16 = 67108864;
                                            } else {
                                                j16 = 33554432;
                                            }
                                            j15 = j12 | j16;
                                        } else {
                                            j15 = j12;
                                        }
                                        if (z17) {
                                            i21 = -1;
                                        } else {
                                            i21 = -2;
                                        }
                                        i3 = i21;
                                        j13 = j15;
                                    } else {
                                        k0Var = k0VarX3;
                                        z5 = z16;
                                        j13 = j12;
                                        i3 = 0;
                                    }
                                } else {
                                    oVar = oVar2;
                                    z4 = z13;
                                }
                                j14 = j12 & 1576960;
                                if (j14 != 0) {
                                    z5 = z16;
                                    if (k0VarX3 != null) {
                                        observableBoolean3 = k0VarX3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    k0Var = k0VarX3;
                                    R(12, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z17 = observableBoolean3.b;
                                    } else {
                                        z17 = false;
                                    }
                                    if (j14 != 0) {
                                        if (z17) {
                                            j16 = 67108864;
                                        } else {
                                            j16 = 33554432;
                                        }
                                        j15 = j12 | j16;
                                    } else {
                                        j15 = j12;
                                    }
                                    if (z17) {
                                        i21 = -1;
                                    } else {
                                        i21 = -2;
                                    }
                                    i3 = i21;
                                    j13 = j15;
                                } else {
                                    k0Var = k0VarX3;
                                    z5 = z16;
                                    j13 = j12;
                                    i3 = 0;
                                }
                            } else {
                                q0Var = q0Var;
                                oVar = oVar2;
                                z4 = z13;
                                k0Var = null;
                                j13 = j12;
                                i3 = 0;
                                z5 = false;
                            }
                            if ((j13 & j3) != 0) {
                                j6 = j13;
                                if (s0Var != null) {
                                    observableBoolean2 = s0Var.q;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(15, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j6 & 1835008) != 0) {
                                    if (s0Var != null) {
                                        nVar = s0Var.f48155f;
                                    } else {
                                        nVar = null;
                                    }
                                    if ((j6 & 1572864) != 0) {
                                        gVar2 = null;
                                    } else {
                                        gVar2 = null;
                                    }
                                    if (nVar != null) {
                                        observableBoolean = nVar.f42341e;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    gVar3 = gVar2;
                                    R(18, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z216 = observableBoolean.b;
                                        i9 = i9;
                                        i10 = i10;
                                        z = z;
                                        i2 = i2;
                                        i3 = i3;
                                        i5 = i5;
                                        observableInt = observableInt;
                                        q0Var = q0Var;
                                        z4 = z4;
                                        dimension = dimension;
                                        i6 = i6;
                                        i8 = i8;
                                        oVar = oVar;
                                        k0Var = k0Var;
                                        n0Var = n0VarS3;
                                        i7 = i18;
                                        z3 = z216;
                                        z7 = z12;
                                        fVar = fVar;
                                        z2 = z15;
                                        str = str;
                                        z5 = z5;
                                        z8 = z8;
                                        gVar = gVar3;
                                    } else {
                                        gVar = gVar3;
                                    }
                                } else {
                                    z15 = z15;
                                    gVar = null;
                                }
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = false;
                                z7 = z12;
                                z2 = z15;
                            } else {
                                j6 = j13;
                            }
                            if ((j6 & 1835008) != 0) {
                                if (s0Var != null) {
                                    nVar = s0Var.f48155f;
                                } else {
                                    nVar = null;
                                }
                                if ((j6 & 1572864) != 0) {
                                    gVar2 = null;
                                } else {
                                    gVar2 = null;
                                }
                                if (nVar != null) {
                                    observableBoolean = nVar.f42341e;
                                } else {
                                    observableBoolean = null;
                                }
                                gVar3 = gVar2;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z217 = observableBoolean.b;
                                    i9 = i9;
                                    i10 = i10;
                                    z = z;
                                    i2 = i2;
                                    i3 = i3;
                                    i5 = i5;
                                    observableInt = observableInt;
                                    q0Var = q0Var;
                                    z4 = z4;
                                    dimension = dimension;
                                    i6 = i6;
                                    i8 = i8;
                                    oVar = oVar;
                                    k0Var = k0Var;
                                    n0Var = n0VarS3;
                                    i7 = i18;
                                    z3 = z217;
                                    z7 = z12;
                                    fVar = fVar;
                                    z2 = z15;
                                    str = str;
                                    z5 = z5;
                                    z8 = z8;
                                    gVar = gVar3;
                                } else {
                                    gVar = gVar3;
                                }
                            } else {
                                z15 = z15;
                                gVar = null;
                            }
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = false;
                            z7 = z12;
                            z2 = z15;
                        } else {
                            i4 = i20;
                            i2 = i19;
                            q0Var = null;
                            oVar2 = null;
                            fVar = null;
                        }
                        z = false;
                        if ((j12 & 1576968) != 0) {
                            if (s0Var != null) {
                                k0VarX3 = s0Var.X3();
                            } else {
                                k0VarX3 = null;
                            }
                            if ((j12 & j5) != 0) {
                                oVar = oVar2;
                                if (k0VarX3 != null) {
                                    observableBoolean4 = k0VarX3.k2;
                                } else {
                                    observableBoolean4 = null;
                                }
                                z4 = z13;
                                R(3, observableBoolean4);
                                if (observableBoolean4 != null) {
                                }
                                j14 = j12 & 1576960;
                                if (j14 != 0) {
                                    z5 = z16;
                                    if (k0VarX3 != null) {
                                        observableBoolean3 = k0VarX3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    k0Var = k0VarX3;
                                    R(12, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z17 = observableBoolean3.b;
                                    } else {
                                        z17 = false;
                                    }
                                    if (j14 != 0) {
                                        if (z17) {
                                            j16 = 67108864;
                                        } else {
                                            j16 = 33554432;
                                        }
                                        j15 = j12 | j16;
                                    } else {
                                        j15 = j12;
                                    }
                                    if (z17) {
                                        i21 = -1;
                                    } else {
                                        i21 = -2;
                                    }
                                    i3 = i21;
                                    j13 = j15;
                                } else {
                                    k0Var = k0VarX3;
                                    z5 = z16;
                                    j13 = j12;
                                    i3 = 0;
                                }
                            } else {
                                oVar = oVar2;
                                z4 = z13;
                            }
                            j14 = j12 & 1576960;
                            if (j14 != 0) {
                                z5 = z16;
                                if (k0VarX3 != null) {
                                    observableBoolean3 = k0VarX3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                k0Var = k0VarX3;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z17 = observableBoolean3.b;
                                } else {
                                    z17 = false;
                                }
                                if (j14 != 0) {
                                    if (z17) {
                                        j16 = 67108864;
                                    } else {
                                        j16 = 33554432;
                                    }
                                    j15 = j12 | j16;
                                } else {
                                    j15 = j12;
                                }
                                if (z17) {
                                    i21 = -1;
                                } else {
                                    i21 = -2;
                                }
                                i3 = i21;
                                j13 = j15;
                            } else {
                                k0Var = k0VarX3;
                                z5 = z16;
                                j13 = j12;
                                i3 = 0;
                            }
                        } else {
                            q0Var = q0Var;
                            oVar = oVar2;
                            z4 = z13;
                            k0Var = null;
                            j13 = j12;
                            i3 = 0;
                            z5 = false;
                        }
                        if ((j13 & j3) != 0) {
                            j6 = j13;
                            if (s0Var != null) {
                                observableBoolean2 = s0Var.q;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j6 & 1835008) != 0) {
                                if (s0Var != null) {
                                    nVar = s0Var.f48155f;
                                } else {
                                    nVar = null;
                                }
                                if ((j6 & 1572864) != 0) {
                                    gVar2 = null;
                                } else {
                                    gVar2 = null;
                                }
                                if (nVar != null) {
                                    observableBoolean = nVar.f42341e;
                                } else {
                                    observableBoolean = null;
                                }
                                gVar3 = gVar2;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z218 = observableBoolean.b;
                                    i9 = i9;
                                    i10 = i10;
                                    z = z;
                                    i2 = i2;
                                    i3 = i3;
                                    i5 = i5;
                                    observableInt = observableInt;
                                    q0Var = q0Var;
                                    z4 = z4;
                                    dimension = dimension;
                                    i6 = i6;
                                    i8 = i8;
                                    oVar = oVar;
                                    k0Var = k0Var;
                                    n0Var = n0VarS3;
                                    i7 = i18;
                                    z3 = z218;
                                    z7 = z12;
                                    fVar = fVar;
                                    z2 = z15;
                                    str = str;
                                    z5 = z5;
                                    z8 = z8;
                                    gVar = gVar3;
                                } else {
                                    gVar = gVar3;
                                }
                            } else {
                                z15 = z15;
                                gVar = null;
                            }
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = false;
                            z7 = z12;
                            z2 = z15;
                        } else {
                            j6 = j13;
                        }
                        if ((j6 & 1835008) != 0) {
                            if (s0Var != null) {
                                nVar = s0Var.f48155f;
                            } else {
                                nVar = null;
                            }
                            if ((j6 & 1572864) != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = null;
                            }
                            if (nVar != null) {
                                observableBoolean = nVar.f42341e;
                            } else {
                                observableBoolean = null;
                            }
                            gVar3 = gVar2;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z219 = observableBoolean.b;
                                i9 = i9;
                                i10 = i10;
                                z = z;
                                i2 = i2;
                                i3 = i3;
                                i5 = i5;
                                observableInt = observableInt;
                                q0Var = q0Var;
                                z4 = z4;
                                dimension = dimension;
                                i6 = i6;
                                i8 = i8;
                                oVar = oVar;
                                k0Var = k0Var;
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = z219;
                                z7 = z12;
                                fVar = fVar;
                                z2 = z15;
                                str = str;
                                z5 = z5;
                                z8 = z8;
                                gVar = gVar3;
                            } else {
                                gVar = gVar3;
                            }
                        } else {
                            z15 = z15;
                            gVar = null;
                        }
                        n0Var = n0VarS3;
                        i7 = i18;
                        z3 = false;
                        z7 = z12;
                        z2 = z15;
                    } else {
                        z6 = z14;
                        observableInt = null;
                    }
                    if ((j12 & 1572864) != 0) {
                        i4 = i20;
                        if (s0Var != null) {
                            in.swiggy.android.feature.collection.q0 q0Var8 = s0Var.F;
                            in.swiggy.android.discovery.viewmodels.o oVarA9 = s0Var.a4();
                            q0Var2 = q0Var8;
                            fVar2 = (in.swiggy.android.imCart.crouton.f) s0Var.n.getF87262a();
                            oVar3 = oVarA9;
                        } else {
                            oVar3 = null;
                            fVar2 = null;
                            q0Var2 = null;
                        }
                        i2 = i19;
                        if (oVar3 != null) {
                            boolean z114 = oVar3.f43282g;
                            oVar2 = oVar3;
                            q0Var = q0Var2;
                            fVar = fVar2;
                            z = z114;
                        } else {
                            oVar2 = oVar3;
                            q0Var = q0Var2;
                            fVar = fVar2;
                        }
                        if ((j12 & 1576968) != 0) {
                            if (s0Var != null) {
                                k0VarX3 = s0Var.X3();
                            } else {
                                k0VarX3 = null;
                            }
                            if ((j12 & j5) != 0) {
                                oVar = oVar2;
                                if (k0VarX3 != null) {
                                    observableBoolean4 = k0VarX3.k2;
                                } else {
                                    observableBoolean4 = null;
                                }
                                z4 = z13;
                                R(3, observableBoolean4);
                                if (observableBoolean4 != null) {
                                }
                                j14 = j12 & 1576960;
                                if (j14 != 0) {
                                    z5 = z16;
                                    if (k0VarX3 != null) {
                                        observableBoolean3 = k0VarX3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    k0Var = k0VarX3;
                                    R(12, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z17 = observableBoolean3.b;
                                    } else {
                                        z17 = false;
                                    }
                                    if (j14 != 0) {
                                        if (z17) {
                                            j16 = 67108864;
                                        } else {
                                            j16 = 33554432;
                                        }
                                        j15 = j12 | j16;
                                    } else {
                                        j15 = j12;
                                    }
                                    if (z17) {
                                        i21 = -1;
                                    } else {
                                        i21 = -2;
                                    }
                                    i3 = i21;
                                    j13 = j15;
                                } else {
                                    k0Var = k0VarX3;
                                    z5 = z16;
                                    j13 = j12;
                                    i3 = 0;
                                }
                            } else {
                                oVar = oVar2;
                                z4 = z13;
                            }
                            j14 = j12 & 1576960;
                            if (j14 != 0) {
                                z5 = z16;
                                if (k0VarX3 != null) {
                                    observableBoolean3 = k0VarX3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                k0Var = k0VarX3;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z17 = observableBoolean3.b;
                                } else {
                                    z17 = false;
                                }
                                if (j14 != 0) {
                                    if (z17) {
                                        j16 = 67108864;
                                    } else {
                                        j16 = 33554432;
                                    }
                                    j15 = j12 | j16;
                                } else {
                                    j15 = j12;
                                }
                                if (z17) {
                                    i21 = -1;
                                } else {
                                    i21 = -2;
                                }
                                i3 = i21;
                                j13 = j15;
                            } else {
                                k0Var = k0VarX3;
                                z5 = z16;
                                j13 = j12;
                                i3 = 0;
                            }
                        } else {
                            q0Var = q0Var;
                            oVar = oVar2;
                            z4 = z13;
                            k0Var = null;
                            j13 = j12;
                            i3 = 0;
                            z5 = false;
                        }
                        if ((j13 & j3) != 0) {
                            j6 = j13;
                            if (s0Var != null) {
                                observableBoolean2 = s0Var.q;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j6 & 1835008) != 0) {
                                if (s0Var != null) {
                                    nVar = s0Var.f48155f;
                                } else {
                                    nVar = null;
                                }
                                if ((j6 & 1572864) != 0) {
                                    gVar2 = null;
                                } else {
                                    gVar2 = null;
                                }
                                if (nVar != null) {
                                    observableBoolean = nVar.f42341e;
                                } else {
                                    observableBoolean = null;
                                }
                                gVar3 = gVar2;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z2110 = observableBoolean.b;
                                    i9 = i9;
                                    i10 = i10;
                                    z = z;
                                    i2 = i2;
                                    i3 = i3;
                                    i5 = i5;
                                    observableInt = observableInt;
                                    q0Var = q0Var;
                                    z4 = z4;
                                    dimension = dimension;
                                    i6 = i6;
                                    i8 = i8;
                                    oVar = oVar;
                                    k0Var = k0Var;
                                    n0Var = n0VarS3;
                                    i7 = i18;
                                    z3 = z2110;
                                    z7 = z12;
                                    fVar = fVar;
                                    z2 = z15;
                                    str = str;
                                    z5 = z5;
                                    z8 = z8;
                                    gVar = gVar3;
                                } else {
                                    gVar = gVar3;
                                }
                            } else {
                                z15 = z15;
                                gVar = null;
                            }
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = false;
                            z7 = z12;
                            z2 = z15;
                        } else {
                            j6 = j13;
                        }
                        if ((j6 & 1835008) != 0) {
                            if (s0Var != null) {
                                nVar = s0Var.f48155f;
                            } else {
                                nVar = null;
                            }
                            if ((j6 & 1572864) != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = null;
                            }
                            if (nVar != null) {
                                observableBoolean = nVar.f42341e;
                            } else {
                                observableBoolean = null;
                            }
                            gVar3 = gVar2;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z2111 = observableBoolean.b;
                                i9 = i9;
                                i10 = i10;
                                z = z;
                                i2 = i2;
                                i3 = i3;
                                i5 = i5;
                                observableInt = observableInt;
                                q0Var = q0Var;
                                z4 = z4;
                                dimension = dimension;
                                i6 = i6;
                                i8 = i8;
                                oVar = oVar;
                                k0Var = k0Var;
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = z2111;
                                z7 = z12;
                                fVar = fVar;
                                z2 = z15;
                                str = str;
                                z5 = z5;
                                z8 = z8;
                                gVar = gVar3;
                            } else {
                                gVar = gVar3;
                            }
                        } else {
                            z15 = z15;
                            gVar = null;
                        }
                        n0Var = n0VarS3;
                        i7 = i18;
                        z3 = false;
                        z7 = z12;
                        z2 = z15;
                    } else {
                        i4 = i20;
                        i2 = i19;
                        q0Var = null;
                        oVar2 = null;
                        fVar = null;
                    }
                    z = false;
                    if ((j12 & 1576968) != 0) {
                        if (s0Var != null) {
                            k0VarX3 = s0Var.X3();
                        } else {
                            k0VarX3 = null;
                        }
                        if ((j12 & j5) != 0) {
                            oVar = oVar2;
                            if (k0VarX3 != null) {
                                observableBoolean4 = k0VarX3.k2;
                            } else {
                                observableBoolean4 = null;
                            }
                            z4 = z13;
                            R(3, observableBoolean4);
                            if (observableBoolean4 != null) {
                            }
                            j14 = j12 & 1576960;
                            if (j14 != 0) {
                                z5 = z16;
                                if (k0VarX3 != null) {
                                    observableBoolean3 = k0VarX3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                k0Var = k0VarX3;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z17 = observableBoolean3.b;
                                } else {
                                    z17 = false;
                                }
                                if (j14 != 0) {
                                    if (z17) {
                                        j16 = 67108864;
                                    } else {
                                        j16 = 33554432;
                                    }
                                    j15 = j12 | j16;
                                } else {
                                    j15 = j12;
                                }
                                if (z17) {
                                    i21 = -1;
                                } else {
                                    i21 = -2;
                                }
                                i3 = i21;
                                j13 = j15;
                            } else {
                                k0Var = k0VarX3;
                                z5 = z16;
                                j13 = j12;
                                i3 = 0;
                            }
                        } else {
                            oVar = oVar2;
                            z4 = z13;
                        }
                        j14 = j12 & 1576960;
                        if (j14 != 0) {
                            z5 = z16;
                            if (k0VarX3 != null) {
                                observableBoolean3 = k0VarX3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            k0Var = k0VarX3;
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z17 = observableBoolean3.b;
                            } else {
                                z17 = false;
                            }
                            if (j14 != 0) {
                                if (z17) {
                                    j16 = 67108864;
                                } else {
                                    j16 = 33554432;
                                }
                                j15 = j12 | j16;
                            } else {
                                j15 = j12;
                            }
                            if (z17) {
                                i21 = -1;
                            } else {
                                i21 = -2;
                            }
                            i3 = i21;
                            j13 = j15;
                        } else {
                            k0Var = k0VarX3;
                            z5 = z16;
                            j13 = j12;
                            i3 = 0;
                        }
                    } else {
                        q0Var = q0Var;
                        oVar = oVar2;
                        z4 = z13;
                        k0Var = null;
                        j13 = j12;
                        i3 = 0;
                        z5 = false;
                    }
                    if ((j13 & j3) != 0) {
                        j6 = j13;
                        if (s0Var != null) {
                            observableBoolean2 = s0Var.q;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(15, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j6 & 1835008) != 0) {
                            if (s0Var != null) {
                                nVar = s0Var.f48155f;
                            } else {
                                nVar = null;
                            }
                            if ((j6 & 1572864) != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = null;
                            }
                            if (nVar != null) {
                                observableBoolean = nVar.f42341e;
                            } else {
                                observableBoolean = null;
                            }
                            gVar3 = gVar2;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z2112 = observableBoolean.b;
                                i9 = i9;
                                i10 = i10;
                                z = z;
                                i2 = i2;
                                i3 = i3;
                                i5 = i5;
                                observableInt = observableInt;
                                q0Var = q0Var;
                                z4 = z4;
                                dimension = dimension;
                                i6 = i6;
                                i8 = i8;
                                oVar = oVar;
                                k0Var = k0Var;
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = z2112;
                                z7 = z12;
                                fVar = fVar;
                                z2 = z15;
                                str = str;
                                z5 = z5;
                                z8 = z8;
                                gVar = gVar3;
                            } else {
                                gVar = gVar3;
                            }
                        } else {
                            z15 = z15;
                            gVar = null;
                        }
                        n0Var = n0VarS3;
                        i7 = i18;
                        z3 = false;
                        z7 = z12;
                        z2 = z15;
                    } else {
                        j6 = j13;
                    }
                    if ((j6 & 1835008) != 0) {
                        if (s0Var != null) {
                            nVar = s0Var.f48155f;
                        } else {
                            nVar = null;
                        }
                        if ((j6 & 1572864) != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = null;
                        }
                        if (nVar != null) {
                            observableBoolean = nVar.f42341e;
                        } else {
                            observableBoolean = null;
                        }
                        gVar3 = gVar2;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z2113 = observableBoolean.b;
                            i9 = i9;
                            i10 = i10;
                            z = z;
                            i2 = i2;
                            i3 = i3;
                            i5 = i5;
                            observableInt = observableInt;
                            q0Var = q0Var;
                            z4 = z4;
                            dimension = dimension;
                            i6 = i6;
                            i8 = i8;
                            oVar = oVar;
                            k0Var = k0Var;
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = z2113;
                            z7 = z12;
                            fVar = fVar;
                            z2 = z15;
                            str = str;
                            z5 = z5;
                            z8 = z8;
                            gVar = gVar3;
                        } else {
                            gVar = gVar3;
                        }
                    } else {
                        z15 = z15;
                        gVar = null;
                    }
                    n0Var = n0VarS3;
                    i7 = i18;
                    z3 = false;
                    z7 = z12;
                    z2 = z15;
                } else {
                    j5 = 1572872;
                    str = null;
                    i5 = 0;
                    i6 = 0;
                    i8 = 0;
                }
                if ((j2 & 1572928) == 0) {
                    z13 = false;
                } else {
                    if (s0Var != null) {
                        observableBoolean8 = s0Var.r;
                    } else {
                        observableBoolean8 = null;
                    }
                    R(6, observableBoolean8);
                    if (observableBoolean8 != null) {
                        z13 = observableBoolean8.b;
                    } else {
                        z13 = false;
                    }
                }
                j10 = j2 & 1572992;
                if (j10 != 0) {
                    if (s0Var != null) {
                        observableBoolean7 = s0Var.C;
                    } else {
                        observableBoolean7 = null;
                    }
                    R(7, observableBoolean7);
                    if (observableBoolean7 != null) {
                        z18 = observableBoolean7.b;
                    } else {
                        z18 = false;
                    }
                    if (j10 != 0) {
                        if (z18) {
                            j17 = 17179869184L;
                        } else {
                            j17 = 8589934592L;
                        }
                        j2 |= j17;
                    }
                    Resources resources2 = this.w.getResources();
                    if (z18) {
                        i22 = in.swiggy.android.searchresults.h.dimen_4dp;
                    } else {
                        i22 = in.swiggy.android.commonapp.f.dimen_0dp;
                    }
                    dimension = resources2.getDimension(i22);
                } else {
                    dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                j11 = j2 & 1575936;
                if (j11 != 0) {
                    if (s0Var != null) {
                        observableBoolean6 = s0Var.A;
                    } else {
                        observableBoolean6 = null;
                    }
                    R(10, observableBoolean6);
                    if (observableBoolean6 != null) {
                        z8 = observableBoolean6.b;
                    } else {
                        z8 = false;
                    }
                    if (j11 != 0) {
                        if (z8) {
                            j2 |= 4194304;
                        } else {
                            j2 |= 2097152;
                        }
                    }
                } else {
                    z8 = false;
                }
                if ((j2 & 1573122) != 0) {
                    if (s0Var != null) {
                        n0VarS3 = s0Var.S3();
                    } else {
                        n0VarS3 = null;
                    }
                    if ((j2 & 1572866) != 0) {
                        if (n0VarS3 != null) {
                            observableBoolean5 = n0VarS3.f48080e;
                        } else {
                            observableBoolean5 = null;
                        }
                        j12 = j2;
                        R(1, observableBoolean5);
                        if (observableBoolean5 != null) {
                        }
                        if ((j12 & 1573120) == 0) {
                            if (n0VarS3 != null) {
                                observableInt3 = n0VarS3.v;
                            } else {
                                observableInt3 = null;
                            }
                            R(8, observableInt3);
                            if (observableInt3 != null) {
                            }
                        }
                        if ((j12 & 1574912) != 0) {
                            if (s0Var != null) {
                                observableInt = s0Var.y;
                            } else {
                                observableInt = null;
                            }
                            z6 = z14;
                            R(11, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j12 & 1572864) != 0) {
                                i4 = i20;
                                if (s0Var != null) {
                                    in.swiggy.android.feature.collection.q0 q0Var9 = s0Var.F;
                                    in.swiggy.android.discovery.viewmodels.o oVarA10 = s0Var.a4();
                                    q0Var2 = q0Var9;
                                    fVar2 = (in.swiggy.android.imCart.crouton.f) s0Var.n.getF87262a();
                                    oVar3 = oVarA10;
                                } else {
                                    oVar3 = null;
                                    fVar2 = null;
                                    q0Var2 = null;
                                }
                                i2 = i19;
                                if (oVar3 != null) {
                                    boolean z115 = oVar3.f43282g;
                                    oVar2 = oVar3;
                                    q0Var = q0Var2;
                                    fVar = fVar2;
                                    z = z115;
                                } else {
                                    oVar2 = oVar3;
                                    q0Var = q0Var2;
                                    fVar = fVar2;
                                }
                                if ((j12 & 1576968) != 0) {
                                    if (s0Var != null) {
                                        k0VarX3 = s0Var.X3();
                                    } else {
                                        k0VarX3 = null;
                                    }
                                    if ((j12 & j5) != 0) {
                                        oVar = oVar2;
                                        if (k0VarX3 != null) {
                                            observableBoolean4 = k0VarX3.k2;
                                        } else {
                                            observableBoolean4 = null;
                                        }
                                        z4 = z13;
                                        R(3, observableBoolean4);
                                        if (observableBoolean4 != null) {
                                        }
                                        j14 = j12 & 1576960;
                                        if (j14 != 0) {
                                            z5 = z16;
                                            if (k0VarX3 != null) {
                                                observableBoolean3 = k0VarX3.L;
                                            } else {
                                                observableBoolean3 = null;
                                            }
                                            k0Var = k0VarX3;
                                            R(12, observableBoolean3);
                                            if (observableBoolean3 != null) {
                                                z17 = observableBoolean3.b;
                                            } else {
                                                z17 = false;
                                            }
                                            if (j14 != 0) {
                                                if (z17) {
                                                    j16 = 67108864;
                                                } else {
                                                    j16 = 33554432;
                                                }
                                                j15 = j12 | j16;
                                            } else {
                                                j15 = j12;
                                            }
                                            if (z17) {
                                                i21 = -1;
                                            } else {
                                                i21 = -2;
                                            }
                                            i3 = i21;
                                            j13 = j15;
                                        } else {
                                            k0Var = k0VarX3;
                                            z5 = z16;
                                            j13 = j12;
                                            i3 = 0;
                                        }
                                    } else {
                                        oVar = oVar2;
                                        z4 = z13;
                                    }
                                    j14 = j12 & 1576960;
                                    if (j14 != 0) {
                                        z5 = z16;
                                        if (k0VarX3 != null) {
                                            observableBoolean3 = k0VarX3.L;
                                        } else {
                                            observableBoolean3 = null;
                                        }
                                        k0Var = k0VarX3;
                                        R(12, observableBoolean3);
                                        if (observableBoolean3 != null) {
                                            z17 = observableBoolean3.b;
                                        } else {
                                            z17 = false;
                                        }
                                        if (j14 != 0) {
                                            if (z17) {
                                                j16 = 67108864;
                                            } else {
                                                j16 = 33554432;
                                            }
                                            j15 = j12 | j16;
                                        } else {
                                            j15 = j12;
                                        }
                                        if (z17) {
                                            i21 = -1;
                                        } else {
                                            i21 = -2;
                                        }
                                        i3 = i21;
                                        j13 = j15;
                                    } else {
                                        k0Var = k0VarX3;
                                        z5 = z16;
                                        j13 = j12;
                                        i3 = 0;
                                    }
                                } else {
                                    q0Var = q0Var;
                                    oVar = oVar2;
                                    z4 = z13;
                                    k0Var = null;
                                    j13 = j12;
                                    i3 = 0;
                                    z5 = false;
                                }
                                if ((j13 & j3) != 0) {
                                    j6 = j13;
                                    if (s0Var != null) {
                                        observableBoolean2 = s0Var.q;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    R(15, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                    }
                                    if ((j6 & 1835008) != 0) {
                                        if (s0Var != null) {
                                            nVar = s0Var.f48155f;
                                        } else {
                                            nVar = null;
                                        }
                                        if ((j6 & 1572864) != 0) {
                                            gVar2 = null;
                                        } else {
                                            gVar2 = null;
                                        }
                                        if (nVar != null) {
                                            observableBoolean = nVar.f42341e;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        gVar3 = gVar2;
                                        R(18, observableBoolean);
                                        if (observableBoolean != null) {
                                            boolean z2114 = observableBoolean.b;
                                            i9 = i9;
                                            i10 = i10;
                                            z = z;
                                            i2 = i2;
                                            i3 = i3;
                                            i5 = i5;
                                            observableInt = observableInt;
                                            q0Var = q0Var;
                                            z4 = z4;
                                            dimension = dimension;
                                            i6 = i6;
                                            i8 = i8;
                                            oVar = oVar;
                                            k0Var = k0Var;
                                            n0Var = n0VarS3;
                                            i7 = i18;
                                            z3 = z2114;
                                            z7 = z12;
                                            fVar = fVar;
                                            z2 = z15;
                                            str = str;
                                            z5 = z5;
                                            z8 = z8;
                                            gVar = gVar3;
                                        } else {
                                            gVar = gVar3;
                                        }
                                    } else {
                                        z15 = z15;
                                        gVar = null;
                                    }
                                    n0Var = n0VarS3;
                                    i7 = i18;
                                    z3 = false;
                                    z7 = z12;
                                    z2 = z15;
                                } else {
                                    j6 = j13;
                                }
                                if ((j6 & 1835008) != 0) {
                                    if (s0Var != null) {
                                        nVar = s0Var.f48155f;
                                    } else {
                                        nVar = null;
                                    }
                                    if ((j6 & 1572864) != 0) {
                                        gVar2 = null;
                                    } else {
                                        gVar2 = null;
                                    }
                                    if (nVar != null) {
                                        observableBoolean = nVar.f42341e;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    gVar3 = gVar2;
                                    R(18, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z2115 = observableBoolean.b;
                                        i9 = i9;
                                        i10 = i10;
                                        z = z;
                                        i2 = i2;
                                        i3 = i3;
                                        i5 = i5;
                                        observableInt = observableInt;
                                        q0Var = q0Var;
                                        z4 = z4;
                                        dimension = dimension;
                                        i6 = i6;
                                        i8 = i8;
                                        oVar = oVar;
                                        k0Var = k0Var;
                                        n0Var = n0VarS3;
                                        i7 = i18;
                                        z3 = z2115;
                                        z7 = z12;
                                        fVar = fVar;
                                        z2 = z15;
                                        str = str;
                                        z5 = z5;
                                        z8 = z8;
                                        gVar = gVar3;
                                    } else {
                                        gVar = gVar3;
                                    }
                                } else {
                                    z15 = z15;
                                    gVar = null;
                                }
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = false;
                                z7 = z12;
                                z2 = z15;
                            } else {
                                i4 = i20;
                                i2 = i19;
                                q0Var = null;
                                oVar2 = null;
                                fVar = null;
                            }
                            z = false;
                            if ((j12 & 1576968) != 0) {
                                if (s0Var != null) {
                                    k0VarX3 = s0Var.X3();
                                } else {
                                    k0VarX3 = null;
                                }
                                if ((j12 & j5) != 0) {
                                    oVar = oVar2;
                                    if (k0VarX3 != null) {
                                        observableBoolean4 = k0VarX3.k2;
                                    } else {
                                        observableBoolean4 = null;
                                    }
                                    z4 = z13;
                                    R(3, observableBoolean4);
                                    if (observableBoolean4 != null) {
                                    }
                                    j14 = j12 & 1576960;
                                    if (j14 != 0) {
                                        z5 = z16;
                                        if (k0VarX3 != null) {
                                            observableBoolean3 = k0VarX3.L;
                                        } else {
                                            observableBoolean3 = null;
                                        }
                                        k0Var = k0VarX3;
                                        R(12, observableBoolean3);
                                        if (observableBoolean3 != null) {
                                            z17 = observableBoolean3.b;
                                        } else {
                                            z17 = false;
                                        }
                                        if (j14 != 0) {
                                            if (z17) {
                                                j16 = 67108864;
                                            } else {
                                                j16 = 33554432;
                                            }
                                            j15 = j12 | j16;
                                        } else {
                                            j15 = j12;
                                        }
                                        if (z17) {
                                            i21 = -1;
                                        } else {
                                            i21 = -2;
                                        }
                                        i3 = i21;
                                        j13 = j15;
                                    } else {
                                        k0Var = k0VarX3;
                                        z5 = z16;
                                        j13 = j12;
                                        i3 = 0;
                                    }
                                } else {
                                    oVar = oVar2;
                                    z4 = z13;
                                }
                                j14 = j12 & 1576960;
                                if (j14 != 0) {
                                    z5 = z16;
                                    if (k0VarX3 != null) {
                                        observableBoolean3 = k0VarX3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    k0Var = k0VarX3;
                                    R(12, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z17 = observableBoolean3.b;
                                    } else {
                                        z17 = false;
                                    }
                                    if (j14 != 0) {
                                        if (z17) {
                                            j16 = 67108864;
                                        } else {
                                            j16 = 33554432;
                                        }
                                        j15 = j12 | j16;
                                    } else {
                                        j15 = j12;
                                    }
                                    if (z17) {
                                        i21 = -1;
                                    } else {
                                        i21 = -2;
                                    }
                                    i3 = i21;
                                    j13 = j15;
                                } else {
                                    k0Var = k0VarX3;
                                    z5 = z16;
                                    j13 = j12;
                                    i3 = 0;
                                }
                            } else {
                                q0Var = q0Var;
                                oVar = oVar2;
                                z4 = z13;
                                k0Var = null;
                                j13 = j12;
                                i3 = 0;
                                z5 = false;
                            }
                            if ((j13 & j3) != 0) {
                                j6 = j13;
                                if (s0Var != null) {
                                    observableBoolean2 = s0Var.q;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(15, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j6 & 1835008) != 0) {
                                    if (s0Var != null) {
                                        nVar = s0Var.f48155f;
                                    } else {
                                        nVar = null;
                                    }
                                    if ((j6 & 1572864) != 0) {
                                        gVar2 = null;
                                    } else {
                                        gVar2 = null;
                                    }
                                    if (nVar != null) {
                                        observableBoolean = nVar.f42341e;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    gVar3 = gVar2;
                                    R(18, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z2116 = observableBoolean.b;
                                        i9 = i9;
                                        i10 = i10;
                                        z = z;
                                        i2 = i2;
                                        i3 = i3;
                                        i5 = i5;
                                        observableInt = observableInt;
                                        q0Var = q0Var;
                                        z4 = z4;
                                        dimension = dimension;
                                        i6 = i6;
                                        i8 = i8;
                                        oVar = oVar;
                                        k0Var = k0Var;
                                        n0Var = n0VarS3;
                                        i7 = i18;
                                        z3 = z2116;
                                        z7 = z12;
                                        fVar = fVar;
                                        z2 = z15;
                                        str = str;
                                        z5 = z5;
                                        z8 = z8;
                                        gVar = gVar3;
                                    } else {
                                        gVar = gVar3;
                                    }
                                } else {
                                    z15 = z15;
                                    gVar = null;
                                }
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = false;
                                z7 = z12;
                                z2 = z15;
                            } else {
                                j6 = j13;
                            }
                            if ((j6 & 1835008) != 0) {
                                if (s0Var != null) {
                                    nVar = s0Var.f48155f;
                                } else {
                                    nVar = null;
                                }
                                if ((j6 & 1572864) != 0) {
                                    gVar2 = null;
                                } else {
                                    gVar2 = null;
                                }
                                if (nVar != null) {
                                    observableBoolean = nVar.f42341e;
                                } else {
                                    observableBoolean = null;
                                }
                                gVar3 = gVar2;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z2117 = observableBoolean.b;
                                    i9 = i9;
                                    i10 = i10;
                                    z = z;
                                    i2 = i2;
                                    i3 = i3;
                                    i5 = i5;
                                    observableInt = observableInt;
                                    q0Var = q0Var;
                                    z4 = z4;
                                    dimension = dimension;
                                    i6 = i6;
                                    i8 = i8;
                                    oVar = oVar;
                                    k0Var = k0Var;
                                    n0Var = n0VarS3;
                                    i7 = i18;
                                    z3 = z2117;
                                    z7 = z12;
                                    fVar = fVar;
                                    z2 = z15;
                                    str = str;
                                    z5 = z5;
                                    z8 = z8;
                                    gVar = gVar3;
                                } else {
                                    gVar = gVar3;
                                }
                            } else {
                                z15 = z15;
                                gVar = null;
                            }
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = false;
                            z7 = z12;
                            z2 = z15;
                        } else {
                            z6 = z14;
                            observableInt = null;
                        }
                        if ((j12 & 1572864) != 0) {
                            i4 = i20;
                            if (s0Var != null) {
                                in.swiggy.android.feature.collection.q0 q0Var10 = s0Var.F;
                                in.swiggy.android.discovery.viewmodels.o oVarA11 = s0Var.a4();
                                q0Var2 = q0Var10;
                                fVar2 = (in.swiggy.android.imCart.crouton.f) s0Var.n.getF87262a();
                                oVar3 = oVarA11;
                            } else {
                                oVar3 = null;
                                fVar2 = null;
                                q0Var2 = null;
                            }
                            i2 = i19;
                            if (oVar3 != null) {
                                boolean z116 = oVar3.f43282g;
                                oVar2 = oVar3;
                                q0Var = q0Var2;
                                fVar = fVar2;
                                z = z116;
                            } else {
                                oVar2 = oVar3;
                                q0Var = q0Var2;
                                fVar = fVar2;
                            }
                            if ((j12 & 1576968) != 0) {
                                if (s0Var != null) {
                                    k0VarX3 = s0Var.X3();
                                } else {
                                    k0VarX3 = null;
                                }
                                if ((j12 & j5) != 0) {
                                    oVar = oVar2;
                                    if (k0VarX3 != null) {
                                        observableBoolean4 = k0VarX3.k2;
                                    } else {
                                        observableBoolean4 = null;
                                    }
                                    z4 = z13;
                                    R(3, observableBoolean4);
                                    if (observableBoolean4 != null) {
                                    }
                                    j14 = j12 & 1576960;
                                    if (j14 != 0) {
                                        z5 = z16;
                                        if (k0VarX3 != null) {
                                            observableBoolean3 = k0VarX3.L;
                                        } else {
                                            observableBoolean3 = null;
                                        }
                                        k0Var = k0VarX3;
                                        R(12, observableBoolean3);
                                        if (observableBoolean3 != null) {
                                            z17 = observableBoolean3.b;
                                        } else {
                                            z17 = false;
                                        }
                                        if (j14 != 0) {
                                            if (z17) {
                                                j16 = 67108864;
                                            } else {
                                                j16 = 33554432;
                                            }
                                            j15 = j12 | j16;
                                        } else {
                                            j15 = j12;
                                        }
                                        if (z17) {
                                            i21 = -1;
                                        } else {
                                            i21 = -2;
                                        }
                                        i3 = i21;
                                        j13 = j15;
                                    } else {
                                        k0Var = k0VarX3;
                                        z5 = z16;
                                        j13 = j12;
                                        i3 = 0;
                                    }
                                } else {
                                    oVar = oVar2;
                                    z4 = z13;
                                }
                                j14 = j12 & 1576960;
                                if (j14 != 0) {
                                    z5 = z16;
                                    if (k0VarX3 != null) {
                                        observableBoolean3 = k0VarX3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    k0Var = k0VarX3;
                                    R(12, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z17 = observableBoolean3.b;
                                    } else {
                                        z17 = false;
                                    }
                                    if (j14 != 0) {
                                        if (z17) {
                                            j16 = 67108864;
                                        } else {
                                            j16 = 33554432;
                                        }
                                        j15 = j12 | j16;
                                    } else {
                                        j15 = j12;
                                    }
                                    if (z17) {
                                        i21 = -1;
                                    } else {
                                        i21 = -2;
                                    }
                                    i3 = i21;
                                    j13 = j15;
                                } else {
                                    k0Var = k0VarX3;
                                    z5 = z16;
                                    j13 = j12;
                                    i3 = 0;
                                }
                            } else {
                                q0Var = q0Var;
                                oVar = oVar2;
                                z4 = z13;
                                k0Var = null;
                                j13 = j12;
                                i3 = 0;
                                z5 = false;
                            }
                            if ((j13 & j3) != 0) {
                                j6 = j13;
                                if (s0Var != null) {
                                    observableBoolean2 = s0Var.q;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(15, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j6 & 1835008) != 0) {
                                    if (s0Var != null) {
                                        nVar = s0Var.f48155f;
                                    } else {
                                        nVar = null;
                                    }
                                    if ((j6 & 1572864) != 0) {
                                        gVar2 = null;
                                    } else {
                                        gVar2 = null;
                                    }
                                    if (nVar != null) {
                                        observableBoolean = nVar.f42341e;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    gVar3 = gVar2;
                                    R(18, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z2118 = observableBoolean.b;
                                        i9 = i9;
                                        i10 = i10;
                                        z = z;
                                        i2 = i2;
                                        i3 = i3;
                                        i5 = i5;
                                        observableInt = observableInt;
                                        q0Var = q0Var;
                                        z4 = z4;
                                        dimension = dimension;
                                        i6 = i6;
                                        i8 = i8;
                                        oVar = oVar;
                                        k0Var = k0Var;
                                        n0Var = n0VarS3;
                                        i7 = i18;
                                        z3 = z2118;
                                        z7 = z12;
                                        fVar = fVar;
                                        z2 = z15;
                                        str = str;
                                        z5 = z5;
                                        z8 = z8;
                                        gVar = gVar3;
                                    } else {
                                        gVar = gVar3;
                                    }
                                } else {
                                    z15 = z15;
                                    gVar = null;
                                }
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = false;
                                z7 = z12;
                                z2 = z15;
                            } else {
                                j6 = j13;
                            }
                            if ((j6 & 1835008) != 0) {
                                if (s0Var != null) {
                                    nVar = s0Var.f48155f;
                                } else {
                                    nVar = null;
                                }
                                if ((j6 & 1572864) != 0) {
                                    gVar2 = null;
                                } else {
                                    gVar2 = null;
                                }
                                if (nVar != null) {
                                    observableBoolean = nVar.f42341e;
                                } else {
                                    observableBoolean = null;
                                }
                                gVar3 = gVar2;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z2119 = observableBoolean.b;
                                    i9 = i9;
                                    i10 = i10;
                                    z = z;
                                    i2 = i2;
                                    i3 = i3;
                                    i5 = i5;
                                    observableInt = observableInt;
                                    q0Var = q0Var;
                                    z4 = z4;
                                    dimension = dimension;
                                    i6 = i6;
                                    i8 = i8;
                                    oVar = oVar;
                                    k0Var = k0Var;
                                    n0Var = n0VarS3;
                                    i7 = i18;
                                    z3 = z2119;
                                    z7 = z12;
                                    fVar = fVar;
                                    z2 = z15;
                                    str = str;
                                    z5 = z5;
                                    z8 = z8;
                                    gVar = gVar3;
                                } else {
                                    gVar = gVar3;
                                }
                            } else {
                                z15 = z15;
                                gVar = null;
                            }
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = false;
                            z7 = z12;
                            z2 = z15;
                        } else {
                            i4 = i20;
                            i2 = i19;
                            q0Var = null;
                            oVar2 = null;
                            fVar = null;
                        }
                        z = false;
                        if ((j12 & 1576968) != 0) {
                            if (s0Var != null) {
                                k0VarX3 = s0Var.X3();
                            } else {
                                k0VarX3 = null;
                            }
                            if ((j12 & j5) != 0) {
                                oVar = oVar2;
                                if (k0VarX3 != null) {
                                    observableBoolean4 = k0VarX3.k2;
                                } else {
                                    observableBoolean4 = null;
                                }
                                z4 = z13;
                                R(3, observableBoolean4);
                                if (observableBoolean4 != null) {
                                }
                                j14 = j12 & 1576960;
                                if (j14 != 0) {
                                    z5 = z16;
                                    if (k0VarX3 != null) {
                                        observableBoolean3 = k0VarX3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    k0Var = k0VarX3;
                                    R(12, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z17 = observableBoolean3.b;
                                    } else {
                                        z17 = false;
                                    }
                                    if (j14 != 0) {
                                        if (z17) {
                                            j16 = 67108864;
                                        } else {
                                            j16 = 33554432;
                                        }
                                        j15 = j12 | j16;
                                    } else {
                                        j15 = j12;
                                    }
                                    if (z17) {
                                        i21 = -1;
                                    } else {
                                        i21 = -2;
                                    }
                                    i3 = i21;
                                    j13 = j15;
                                } else {
                                    k0Var = k0VarX3;
                                    z5 = z16;
                                    j13 = j12;
                                    i3 = 0;
                                }
                            } else {
                                oVar = oVar2;
                                z4 = z13;
                            }
                            j14 = j12 & 1576960;
                            if (j14 != 0) {
                                z5 = z16;
                                if (k0VarX3 != null) {
                                    observableBoolean3 = k0VarX3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                k0Var = k0VarX3;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z17 = observableBoolean3.b;
                                } else {
                                    z17 = false;
                                }
                                if (j14 != 0) {
                                    if (z17) {
                                        j16 = 67108864;
                                    } else {
                                        j16 = 33554432;
                                    }
                                    j15 = j12 | j16;
                                } else {
                                    j15 = j12;
                                }
                                if (z17) {
                                    i21 = -1;
                                } else {
                                    i21 = -2;
                                }
                                i3 = i21;
                                j13 = j15;
                            } else {
                                k0Var = k0VarX3;
                                z5 = z16;
                                j13 = j12;
                                i3 = 0;
                            }
                        } else {
                            q0Var = q0Var;
                            oVar = oVar2;
                            z4 = z13;
                            k0Var = null;
                            j13 = j12;
                            i3 = 0;
                            z5 = false;
                        }
                        if ((j13 & j3) != 0) {
                            j6 = j13;
                            if (s0Var != null) {
                                observableBoolean2 = s0Var.q;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j6 & 1835008) != 0) {
                                if (s0Var != null) {
                                    nVar = s0Var.f48155f;
                                } else {
                                    nVar = null;
                                }
                                if ((j6 & 1572864) != 0) {
                                    gVar2 = null;
                                } else {
                                    gVar2 = null;
                                }
                                if (nVar != null) {
                                    observableBoolean = nVar.f42341e;
                                } else {
                                    observableBoolean = null;
                                }
                                gVar3 = gVar2;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z21110 = observableBoolean.b;
                                    i9 = i9;
                                    i10 = i10;
                                    z = z;
                                    i2 = i2;
                                    i3 = i3;
                                    i5 = i5;
                                    observableInt = observableInt;
                                    q0Var = q0Var;
                                    z4 = z4;
                                    dimension = dimension;
                                    i6 = i6;
                                    i8 = i8;
                                    oVar = oVar;
                                    k0Var = k0Var;
                                    n0Var = n0VarS3;
                                    i7 = i18;
                                    z3 = z21110;
                                    z7 = z12;
                                    fVar = fVar;
                                    z2 = z15;
                                    str = str;
                                    z5 = z5;
                                    z8 = z8;
                                    gVar = gVar3;
                                } else {
                                    gVar = gVar3;
                                }
                            } else {
                                z15 = z15;
                                gVar = null;
                            }
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = false;
                            z7 = z12;
                            z2 = z15;
                        } else {
                            j6 = j13;
                        }
                        if ((j6 & 1835008) != 0) {
                            if (s0Var != null) {
                                nVar = s0Var.f48155f;
                            } else {
                                nVar = null;
                            }
                            if ((j6 & 1572864) != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = null;
                            }
                            if (nVar != null) {
                                observableBoolean = nVar.f42341e;
                            } else {
                                observableBoolean = null;
                            }
                            gVar3 = gVar2;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z21111 = observableBoolean.b;
                                i9 = i9;
                                i10 = i10;
                                z = z;
                                i2 = i2;
                                i3 = i3;
                                i5 = i5;
                                observableInt = observableInt;
                                q0Var = q0Var;
                                z4 = z4;
                                dimension = dimension;
                                i6 = i6;
                                i8 = i8;
                                oVar = oVar;
                                k0Var = k0Var;
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = z21111;
                                z7 = z12;
                                fVar = fVar;
                                z2 = z15;
                                str = str;
                                z5 = z5;
                                z8 = z8;
                                gVar = gVar3;
                            } else {
                                gVar = gVar3;
                            }
                        } else {
                            z15 = z15;
                            gVar = null;
                        }
                        n0Var = n0VarS3;
                        i7 = i18;
                        z3 = false;
                        z7 = z12;
                        z2 = z15;
                    } else {
                        j12 = j2;
                    }
                    if ((j12 & 1573120) == 0) {
                        if (n0VarS3 != null) {
                            observableInt3 = n0VarS3.v;
                        } else {
                            observableInt3 = null;
                        }
                        R(8, observableInt3);
                        if (observableInt3 != null) {
                        }
                    }
                    if ((j12 & 1574912) != 0) {
                        if (s0Var != null) {
                            observableInt = s0Var.y;
                        } else {
                            observableInt = null;
                        }
                        z6 = z14;
                        R(11, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j12 & 1572864) != 0) {
                            i4 = i20;
                            if (s0Var != null) {
                                in.swiggy.android.feature.collection.q0 q0Var11 = s0Var.F;
                                in.swiggy.android.discovery.viewmodels.o oVarA12 = s0Var.a4();
                                q0Var2 = q0Var11;
                                fVar2 = (in.swiggy.android.imCart.crouton.f) s0Var.n.getF87262a();
                                oVar3 = oVarA12;
                            } else {
                                oVar3 = null;
                                fVar2 = null;
                                q0Var2 = null;
                            }
                            i2 = i19;
                            if (oVar3 != null) {
                                boolean z117 = oVar3.f43282g;
                                oVar2 = oVar3;
                                q0Var = q0Var2;
                                fVar = fVar2;
                                z = z117;
                            } else {
                                oVar2 = oVar3;
                                q0Var = q0Var2;
                                fVar = fVar2;
                            }
                            if ((j12 & 1576968) != 0) {
                                if (s0Var != null) {
                                    k0VarX3 = s0Var.X3();
                                } else {
                                    k0VarX3 = null;
                                }
                                if ((j12 & j5) != 0) {
                                    oVar = oVar2;
                                    if (k0VarX3 != null) {
                                        observableBoolean4 = k0VarX3.k2;
                                    } else {
                                        observableBoolean4 = null;
                                    }
                                    z4 = z13;
                                    R(3, observableBoolean4);
                                    if (observableBoolean4 != null) {
                                    }
                                    j14 = j12 & 1576960;
                                    if (j14 != 0) {
                                        z5 = z16;
                                        if (k0VarX3 != null) {
                                            observableBoolean3 = k0VarX3.L;
                                        } else {
                                            observableBoolean3 = null;
                                        }
                                        k0Var = k0VarX3;
                                        R(12, observableBoolean3);
                                        if (observableBoolean3 != null) {
                                            z17 = observableBoolean3.b;
                                        } else {
                                            z17 = false;
                                        }
                                        if (j14 != 0) {
                                            if (z17) {
                                                j16 = 67108864;
                                            } else {
                                                j16 = 33554432;
                                            }
                                            j15 = j12 | j16;
                                        } else {
                                            j15 = j12;
                                        }
                                        if (z17) {
                                            i21 = -1;
                                        } else {
                                            i21 = -2;
                                        }
                                        i3 = i21;
                                        j13 = j15;
                                    } else {
                                        k0Var = k0VarX3;
                                        z5 = z16;
                                        j13 = j12;
                                        i3 = 0;
                                    }
                                } else {
                                    oVar = oVar2;
                                    z4 = z13;
                                }
                                j14 = j12 & 1576960;
                                if (j14 != 0) {
                                    z5 = z16;
                                    if (k0VarX3 != null) {
                                        observableBoolean3 = k0VarX3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    k0Var = k0VarX3;
                                    R(12, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z17 = observableBoolean3.b;
                                    } else {
                                        z17 = false;
                                    }
                                    if (j14 != 0) {
                                        if (z17) {
                                            j16 = 67108864;
                                        } else {
                                            j16 = 33554432;
                                        }
                                        j15 = j12 | j16;
                                    } else {
                                        j15 = j12;
                                    }
                                    if (z17) {
                                        i21 = -1;
                                    } else {
                                        i21 = -2;
                                    }
                                    i3 = i21;
                                    j13 = j15;
                                } else {
                                    k0Var = k0VarX3;
                                    z5 = z16;
                                    j13 = j12;
                                    i3 = 0;
                                }
                            } else {
                                q0Var = q0Var;
                                oVar = oVar2;
                                z4 = z13;
                                k0Var = null;
                                j13 = j12;
                                i3 = 0;
                                z5 = false;
                            }
                            if ((j13 & j3) != 0) {
                                j6 = j13;
                                if (s0Var != null) {
                                    observableBoolean2 = s0Var.q;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(15, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j6 & 1835008) != 0) {
                                    if (s0Var != null) {
                                        nVar = s0Var.f48155f;
                                    } else {
                                        nVar = null;
                                    }
                                    if ((j6 & 1572864) != 0) {
                                        gVar2 = null;
                                    } else {
                                        gVar2 = null;
                                    }
                                    if (nVar != null) {
                                        observableBoolean = nVar.f42341e;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    gVar3 = gVar2;
                                    R(18, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z21112 = observableBoolean.b;
                                        i9 = i9;
                                        i10 = i10;
                                        z = z;
                                        i2 = i2;
                                        i3 = i3;
                                        i5 = i5;
                                        observableInt = observableInt;
                                        q0Var = q0Var;
                                        z4 = z4;
                                        dimension = dimension;
                                        i6 = i6;
                                        i8 = i8;
                                        oVar = oVar;
                                        k0Var = k0Var;
                                        n0Var = n0VarS3;
                                        i7 = i18;
                                        z3 = z21112;
                                        z7 = z12;
                                        fVar = fVar;
                                        z2 = z15;
                                        str = str;
                                        z5 = z5;
                                        z8 = z8;
                                        gVar = gVar3;
                                    } else {
                                        gVar = gVar3;
                                    }
                                } else {
                                    z15 = z15;
                                    gVar = null;
                                }
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = false;
                                z7 = z12;
                                z2 = z15;
                            } else {
                                j6 = j13;
                            }
                            if ((j6 & 1835008) != 0) {
                                if (s0Var != null) {
                                    nVar = s0Var.f48155f;
                                } else {
                                    nVar = null;
                                }
                                if ((j6 & 1572864) != 0) {
                                    gVar2 = null;
                                } else {
                                    gVar2 = null;
                                }
                                if (nVar != null) {
                                    observableBoolean = nVar.f42341e;
                                } else {
                                    observableBoolean = null;
                                }
                                gVar3 = gVar2;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z21113 = observableBoolean.b;
                                    i9 = i9;
                                    i10 = i10;
                                    z = z;
                                    i2 = i2;
                                    i3 = i3;
                                    i5 = i5;
                                    observableInt = observableInt;
                                    q0Var = q0Var;
                                    z4 = z4;
                                    dimension = dimension;
                                    i6 = i6;
                                    i8 = i8;
                                    oVar = oVar;
                                    k0Var = k0Var;
                                    n0Var = n0VarS3;
                                    i7 = i18;
                                    z3 = z21113;
                                    z7 = z12;
                                    fVar = fVar;
                                    z2 = z15;
                                    str = str;
                                    z5 = z5;
                                    z8 = z8;
                                    gVar = gVar3;
                                } else {
                                    gVar = gVar3;
                                }
                            } else {
                                z15 = z15;
                                gVar = null;
                            }
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = false;
                            z7 = z12;
                            z2 = z15;
                        } else {
                            i4 = i20;
                            i2 = i19;
                            q0Var = null;
                            oVar2 = null;
                            fVar = null;
                        }
                        z = false;
                        if ((j12 & 1576968) != 0) {
                            if (s0Var != null) {
                                k0VarX3 = s0Var.X3();
                            } else {
                                k0VarX3 = null;
                            }
                            if ((j12 & j5) != 0) {
                                oVar = oVar2;
                                if (k0VarX3 != null) {
                                    observableBoolean4 = k0VarX3.k2;
                                } else {
                                    observableBoolean4 = null;
                                }
                                z4 = z13;
                                R(3, observableBoolean4);
                                if (observableBoolean4 != null) {
                                }
                                j14 = j12 & 1576960;
                                if (j14 != 0) {
                                    z5 = z16;
                                    if (k0VarX3 != null) {
                                        observableBoolean3 = k0VarX3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    k0Var = k0VarX3;
                                    R(12, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z17 = observableBoolean3.b;
                                    } else {
                                        z17 = false;
                                    }
                                    if (j14 != 0) {
                                        if (z17) {
                                            j16 = 67108864;
                                        } else {
                                            j16 = 33554432;
                                        }
                                        j15 = j12 | j16;
                                    } else {
                                        j15 = j12;
                                    }
                                    if (z17) {
                                        i21 = -1;
                                    } else {
                                        i21 = -2;
                                    }
                                    i3 = i21;
                                    j13 = j15;
                                } else {
                                    k0Var = k0VarX3;
                                    z5 = z16;
                                    j13 = j12;
                                    i3 = 0;
                                }
                            } else {
                                oVar = oVar2;
                                z4 = z13;
                            }
                            j14 = j12 & 1576960;
                            if (j14 != 0) {
                                z5 = z16;
                                if (k0VarX3 != null) {
                                    observableBoolean3 = k0VarX3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                k0Var = k0VarX3;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z17 = observableBoolean3.b;
                                } else {
                                    z17 = false;
                                }
                                if (j14 != 0) {
                                    if (z17) {
                                        j16 = 67108864;
                                    } else {
                                        j16 = 33554432;
                                    }
                                    j15 = j12 | j16;
                                } else {
                                    j15 = j12;
                                }
                                if (z17) {
                                    i21 = -1;
                                } else {
                                    i21 = -2;
                                }
                                i3 = i21;
                                j13 = j15;
                            } else {
                                k0Var = k0VarX3;
                                z5 = z16;
                                j13 = j12;
                                i3 = 0;
                            }
                        } else {
                            q0Var = q0Var;
                            oVar = oVar2;
                            z4 = z13;
                            k0Var = null;
                            j13 = j12;
                            i3 = 0;
                            z5 = false;
                        }
                        if ((j13 & j3) != 0) {
                            j6 = j13;
                            if (s0Var != null) {
                                observableBoolean2 = s0Var.q;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j6 & 1835008) != 0) {
                                if (s0Var != null) {
                                    nVar = s0Var.f48155f;
                                } else {
                                    nVar = null;
                                }
                                if ((j6 & 1572864) != 0) {
                                    gVar2 = null;
                                } else {
                                    gVar2 = null;
                                }
                                if (nVar != null) {
                                    observableBoolean = nVar.f42341e;
                                } else {
                                    observableBoolean = null;
                                }
                                gVar3 = gVar2;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z21114 = observableBoolean.b;
                                    i9 = i9;
                                    i10 = i10;
                                    z = z;
                                    i2 = i2;
                                    i3 = i3;
                                    i5 = i5;
                                    observableInt = observableInt;
                                    q0Var = q0Var;
                                    z4 = z4;
                                    dimension = dimension;
                                    i6 = i6;
                                    i8 = i8;
                                    oVar = oVar;
                                    k0Var = k0Var;
                                    n0Var = n0VarS3;
                                    i7 = i18;
                                    z3 = z21114;
                                    z7 = z12;
                                    fVar = fVar;
                                    z2 = z15;
                                    str = str;
                                    z5 = z5;
                                    z8 = z8;
                                    gVar = gVar3;
                                } else {
                                    gVar = gVar3;
                                }
                            } else {
                                z15 = z15;
                                gVar = null;
                            }
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = false;
                            z7 = z12;
                            z2 = z15;
                        } else {
                            j6 = j13;
                        }
                        if ((j6 & 1835008) != 0) {
                            if (s0Var != null) {
                                nVar = s0Var.f48155f;
                            } else {
                                nVar = null;
                            }
                            if ((j6 & 1572864) != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = null;
                            }
                            if (nVar != null) {
                                observableBoolean = nVar.f42341e;
                            } else {
                                observableBoolean = null;
                            }
                            gVar3 = gVar2;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z21115 = observableBoolean.b;
                                i9 = i9;
                                i10 = i10;
                                z = z;
                                i2 = i2;
                                i3 = i3;
                                i5 = i5;
                                observableInt = observableInt;
                                q0Var = q0Var;
                                z4 = z4;
                                dimension = dimension;
                                i6 = i6;
                                i8 = i8;
                                oVar = oVar;
                                k0Var = k0Var;
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = z21115;
                                z7 = z12;
                                fVar = fVar;
                                z2 = z15;
                                str = str;
                                z5 = z5;
                                z8 = z8;
                                gVar = gVar3;
                            } else {
                                gVar = gVar3;
                            }
                        } else {
                            z15 = z15;
                            gVar = null;
                        }
                        n0Var = n0VarS3;
                        i7 = i18;
                        z3 = false;
                        z7 = z12;
                        z2 = z15;
                    } else {
                        z6 = z14;
                        observableInt = null;
                    }
                    if ((j12 & 1572864) != 0) {
                        i4 = i20;
                        if (s0Var != null) {
                            in.swiggy.android.feature.collection.q0 q0Var12 = s0Var.F;
                            in.swiggy.android.discovery.viewmodels.o oVarA13 = s0Var.a4();
                            q0Var2 = q0Var12;
                            fVar2 = (in.swiggy.android.imCart.crouton.f) s0Var.n.getF87262a();
                            oVar3 = oVarA13;
                        } else {
                            oVar3 = null;
                            fVar2 = null;
                            q0Var2 = null;
                        }
                        i2 = i19;
                        if (oVar3 != null) {
                            boolean z118 = oVar3.f43282g;
                            oVar2 = oVar3;
                            q0Var = q0Var2;
                            fVar = fVar2;
                            z = z118;
                        } else {
                            oVar2 = oVar3;
                            q0Var = q0Var2;
                            fVar = fVar2;
                        }
                        if ((j12 & 1576968) != 0) {
                            if (s0Var != null) {
                                k0VarX3 = s0Var.X3();
                            } else {
                                k0VarX3 = null;
                            }
                            if ((j12 & j5) != 0) {
                                oVar = oVar2;
                                if (k0VarX3 != null) {
                                    observableBoolean4 = k0VarX3.k2;
                                } else {
                                    observableBoolean4 = null;
                                }
                                z4 = z13;
                                R(3, observableBoolean4);
                                if (observableBoolean4 != null) {
                                }
                                j14 = j12 & 1576960;
                                if (j14 != 0) {
                                    z5 = z16;
                                    if (k0VarX3 != null) {
                                        observableBoolean3 = k0VarX3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    k0Var = k0VarX3;
                                    R(12, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z17 = observableBoolean3.b;
                                    } else {
                                        z17 = false;
                                    }
                                    if (j14 != 0) {
                                        if (z17) {
                                            j16 = 67108864;
                                        } else {
                                            j16 = 33554432;
                                        }
                                        j15 = j12 | j16;
                                    } else {
                                        j15 = j12;
                                    }
                                    if (z17) {
                                        i21 = -1;
                                    } else {
                                        i21 = -2;
                                    }
                                    i3 = i21;
                                    j13 = j15;
                                } else {
                                    k0Var = k0VarX3;
                                    z5 = z16;
                                    j13 = j12;
                                    i3 = 0;
                                }
                            } else {
                                oVar = oVar2;
                                z4 = z13;
                            }
                            j14 = j12 & 1576960;
                            if (j14 != 0) {
                                z5 = z16;
                                if (k0VarX3 != null) {
                                    observableBoolean3 = k0VarX3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                k0Var = k0VarX3;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z17 = observableBoolean3.b;
                                } else {
                                    z17 = false;
                                }
                                if (j14 != 0) {
                                    if (z17) {
                                        j16 = 67108864;
                                    } else {
                                        j16 = 33554432;
                                    }
                                    j15 = j12 | j16;
                                } else {
                                    j15 = j12;
                                }
                                if (z17) {
                                    i21 = -1;
                                } else {
                                    i21 = -2;
                                }
                                i3 = i21;
                                j13 = j15;
                            } else {
                                k0Var = k0VarX3;
                                z5 = z16;
                                j13 = j12;
                                i3 = 0;
                            }
                        } else {
                            q0Var = q0Var;
                            oVar = oVar2;
                            z4 = z13;
                            k0Var = null;
                            j13 = j12;
                            i3 = 0;
                            z5 = false;
                        }
                        if ((j13 & j3) != 0) {
                            j6 = j13;
                            if (s0Var != null) {
                                observableBoolean2 = s0Var.q;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j6 & 1835008) != 0) {
                                if (s0Var != null) {
                                    nVar = s0Var.f48155f;
                                } else {
                                    nVar = null;
                                }
                                if ((j6 & 1572864) != 0) {
                                    gVar2 = null;
                                } else {
                                    gVar2 = null;
                                }
                                if (nVar != null) {
                                    observableBoolean = nVar.f42341e;
                                } else {
                                    observableBoolean = null;
                                }
                                gVar3 = gVar2;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z21116 = observableBoolean.b;
                                    i9 = i9;
                                    i10 = i10;
                                    z = z;
                                    i2 = i2;
                                    i3 = i3;
                                    i5 = i5;
                                    observableInt = observableInt;
                                    q0Var = q0Var;
                                    z4 = z4;
                                    dimension = dimension;
                                    i6 = i6;
                                    i8 = i8;
                                    oVar = oVar;
                                    k0Var = k0Var;
                                    n0Var = n0VarS3;
                                    i7 = i18;
                                    z3 = z21116;
                                    z7 = z12;
                                    fVar = fVar;
                                    z2 = z15;
                                    str = str;
                                    z5 = z5;
                                    z8 = z8;
                                    gVar = gVar3;
                                } else {
                                    gVar = gVar3;
                                }
                            } else {
                                z15 = z15;
                                gVar = null;
                            }
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = false;
                            z7 = z12;
                            z2 = z15;
                        } else {
                            j6 = j13;
                        }
                        if ((j6 & 1835008) != 0) {
                            if (s0Var != null) {
                                nVar = s0Var.f48155f;
                            } else {
                                nVar = null;
                            }
                            if ((j6 & 1572864) != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = null;
                            }
                            if (nVar != null) {
                                observableBoolean = nVar.f42341e;
                            } else {
                                observableBoolean = null;
                            }
                            gVar3 = gVar2;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z21117 = observableBoolean.b;
                                i9 = i9;
                                i10 = i10;
                                z = z;
                                i2 = i2;
                                i3 = i3;
                                i5 = i5;
                                observableInt = observableInt;
                                q0Var = q0Var;
                                z4 = z4;
                                dimension = dimension;
                                i6 = i6;
                                i8 = i8;
                                oVar = oVar;
                                k0Var = k0Var;
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = z21117;
                                z7 = z12;
                                fVar = fVar;
                                z2 = z15;
                                str = str;
                                z5 = z5;
                                z8 = z8;
                                gVar = gVar3;
                            } else {
                                gVar = gVar3;
                            }
                        } else {
                            z15 = z15;
                            gVar = null;
                        }
                        n0Var = n0VarS3;
                        i7 = i18;
                        z3 = false;
                        z7 = z12;
                        z2 = z15;
                    } else {
                        i4 = i20;
                        i2 = i19;
                        q0Var = null;
                        oVar2 = null;
                        fVar = null;
                    }
                    z = false;
                    if ((j12 & 1576968) != 0) {
                        if (s0Var != null) {
                            k0VarX3 = s0Var.X3();
                        } else {
                            k0VarX3 = null;
                        }
                        if ((j12 & j5) != 0) {
                            oVar = oVar2;
                            if (k0VarX3 != null) {
                                observableBoolean4 = k0VarX3.k2;
                            } else {
                                observableBoolean4 = null;
                            }
                            z4 = z13;
                            R(3, observableBoolean4);
                            if (observableBoolean4 != null) {
                            }
                            j14 = j12 & 1576960;
                            if (j14 != 0) {
                                z5 = z16;
                                if (k0VarX3 != null) {
                                    observableBoolean3 = k0VarX3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                k0Var = k0VarX3;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z17 = observableBoolean3.b;
                                } else {
                                    z17 = false;
                                }
                                if (j14 != 0) {
                                    if (z17) {
                                        j16 = 67108864;
                                    } else {
                                        j16 = 33554432;
                                    }
                                    j15 = j12 | j16;
                                } else {
                                    j15 = j12;
                                }
                                if (z17) {
                                    i21 = -1;
                                } else {
                                    i21 = -2;
                                }
                                i3 = i21;
                                j13 = j15;
                            } else {
                                k0Var = k0VarX3;
                                z5 = z16;
                                j13 = j12;
                                i3 = 0;
                            }
                        } else {
                            oVar = oVar2;
                            z4 = z13;
                        }
                        j14 = j12 & 1576960;
                        if (j14 != 0) {
                            z5 = z16;
                            if (k0VarX3 != null) {
                                observableBoolean3 = k0VarX3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            k0Var = k0VarX3;
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z17 = observableBoolean3.b;
                            } else {
                                z17 = false;
                            }
                            if (j14 != 0) {
                                if (z17) {
                                    j16 = 67108864;
                                } else {
                                    j16 = 33554432;
                                }
                                j15 = j12 | j16;
                            } else {
                                j15 = j12;
                            }
                            if (z17) {
                                i21 = -1;
                            } else {
                                i21 = -2;
                            }
                            i3 = i21;
                            j13 = j15;
                        } else {
                            k0Var = k0VarX3;
                            z5 = z16;
                            j13 = j12;
                            i3 = 0;
                        }
                    } else {
                        q0Var = q0Var;
                        oVar = oVar2;
                        z4 = z13;
                        k0Var = null;
                        j13 = j12;
                        i3 = 0;
                        z5 = false;
                    }
                    if ((j13 & j3) != 0) {
                        j6 = j13;
                        if (s0Var != null) {
                            observableBoolean2 = s0Var.q;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(15, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j6 & 1835008) != 0) {
                            if (s0Var != null) {
                                nVar = s0Var.f48155f;
                            } else {
                                nVar = null;
                            }
                            if ((j6 & 1572864) != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = null;
                            }
                            if (nVar != null) {
                                observableBoolean = nVar.f42341e;
                            } else {
                                observableBoolean = null;
                            }
                            gVar3 = gVar2;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z21118 = observableBoolean.b;
                                i9 = i9;
                                i10 = i10;
                                z = z;
                                i2 = i2;
                                i3 = i3;
                                i5 = i5;
                                observableInt = observableInt;
                                q0Var = q0Var;
                                z4 = z4;
                                dimension = dimension;
                                i6 = i6;
                                i8 = i8;
                                oVar = oVar;
                                k0Var = k0Var;
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = z21118;
                                z7 = z12;
                                fVar = fVar;
                                z2 = z15;
                                str = str;
                                z5 = z5;
                                z8 = z8;
                                gVar = gVar3;
                            } else {
                                gVar = gVar3;
                            }
                        } else {
                            z15 = z15;
                            gVar = null;
                        }
                        n0Var = n0VarS3;
                        i7 = i18;
                        z3 = false;
                        z7 = z12;
                        z2 = z15;
                    } else {
                        j6 = j13;
                    }
                    if ((j6 & 1835008) != 0) {
                        if (s0Var != null) {
                            nVar = s0Var.f48155f;
                        } else {
                            nVar = null;
                        }
                        if ((j6 & 1572864) != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = null;
                        }
                        if (nVar != null) {
                            observableBoolean = nVar.f42341e;
                        } else {
                            observableBoolean = null;
                        }
                        gVar3 = gVar2;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z21119 = observableBoolean.b;
                            i9 = i9;
                            i10 = i10;
                            z = z;
                            i2 = i2;
                            i3 = i3;
                            i5 = i5;
                            observableInt = observableInt;
                            q0Var = q0Var;
                            z4 = z4;
                            dimension = dimension;
                            i6 = i6;
                            i8 = i8;
                            oVar = oVar;
                            k0Var = k0Var;
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = z21119;
                            z7 = z12;
                            fVar = fVar;
                            z2 = z15;
                            str = str;
                            z5 = z5;
                            z8 = z8;
                            gVar = gVar3;
                        } else {
                            gVar = gVar3;
                        }
                    } else {
                        z15 = z15;
                        gVar = null;
                    }
                    n0Var = n0VarS3;
                    i7 = i18;
                    z3 = false;
                    z7 = z12;
                    z2 = z15;
                } else {
                    j12 = j2;
                    n0VarS3 = null;
                    z14 = false;
                }
                if ((j12 & 1574912) != 0) {
                    if (s0Var != null) {
                        observableInt = s0Var.y;
                    } else {
                        observableInt = null;
                    }
                    z6 = z14;
                    R(11, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j12 & 1572864) != 0) {
                        i4 = i20;
                        if (s0Var != null) {
                            in.swiggy.android.feature.collection.q0 q0Var13 = s0Var.F;
                            in.swiggy.android.discovery.viewmodels.o oVarA14 = s0Var.a4();
                            q0Var2 = q0Var13;
                            fVar2 = (in.swiggy.android.imCart.crouton.f) s0Var.n.getF87262a();
                            oVar3 = oVarA14;
                        } else {
                            oVar3 = null;
                            fVar2 = null;
                            q0Var2 = null;
                        }
                        i2 = i19;
                        if (oVar3 != null) {
                            boolean z119 = oVar3.f43282g;
                            oVar2 = oVar3;
                            q0Var = q0Var2;
                            fVar = fVar2;
                            z = z119;
                        } else {
                            oVar2 = oVar3;
                            q0Var = q0Var2;
                            fVar = fVar2;
                        }
                        if ((j12 & 1576968) != 0) {
                            if (s0Var != null) {
                                k0VarX3 = s0Var.X3();
                            } else {
                                k0VarX3 = null;
                            }
                            if ((j12 & j5) != 0) {
                                oVar = oVar2;
                                if (k0VarX3 != null) {
                                    observableBoolean4 = k0VarX3.k2;
                                } else {
                                    observableBoolean4 = null;
                                }
                                z4 = z13;
                                R(3, observableBoolean4);
                                if (observableBoolean4 != null) {
                                }
                                j14 = j12 & 1576960;
                                if (j14 != 0) {
                                    z5 = z16;
                                    if (k0VarX3 != null) {
                                        observableBoolean3 = k0VarX3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    k0Var = k0VarX3;
                                    R(12, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z17 = observableBoolean3.b;
                                    } else {
                                        z17 = false;
                                    }
                                    if (j14 != 0) {
                                        if (z17) {
                                            j16 = 67108864;
                                        } else {
                                            j16 = 33554432;
                                        }
                                        j15 = j12 | j16;
                                    } else {
                                        j15 = j12;
                                    }
                                    if (z17) {
                                        i21 = -1;
                                    } else {
                                        i21 = -2;
                                    }
                                    i3 = i21;
                                    j13 = j15;
                                } else {
                                    k0Var = k0VarX3;
                                    z5 = z16;
                                    j13 = j12;
                                    i3 = 0;
                                }
                            } else {
                                oVar = oVar2;
                                z4 = z13;
                            }
                            j14 = j12 & 1576960;
                            if (j14 != 0) {
                                z5 = z16;
                                if (k0VarX3 != null) {
                                    observableBoolean3 = k0VarX3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                k0Var = k0VarX3;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z17 = observableBoolean3.b;
                                } else {
                                    z17 = false;
                                }
                                if (j14 != 0) {
                                    if (z17) {
                                        j16 = 67108864;
                                    } else {
                                        j16 = 33554432;
                                    }
                                    j15 = j12 | j16;
                                } else {
                                    j15 = j12;
                                }
                                if (z17) {
                                    i21 = -1;
                                } else {
                                    i21 = -2;
                                }
                                i3 = i21;
                                j13 = j15;
                            } else {
                                k0Var = k0VarX3;
                                z5 = z16;
                                j13 = j12;
                                i3 = 0;
                            }
                        } else {
                            q0Var = q0Var;
                            oVar = oVar2;
                            z4 = z13;
                            k0Var = null;
                            j13 = j12;
                            i3 = 0;
                            z5 = false;
                        }
                        if ((j13 & j3) != 0) {
                            j6 = j13;
                            if (s0Var != null) {
                                observableBoolean2 = s0Var.q;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j6 & 1835008) != 0) {
                                if (s0Var != null) {
                                    nVar = s0Var.f48155f;
                                } else {
                                    nVar = null;
                                }
                                if ((j6 & 1572864) != 0) {
                                    gVar2 = null;
                                } else {
                                    gVar2 = null;
                                }
                                if (nVar != null) {
                                    observableBoolean = nVar.f42341e;
                                } else {
                                    observableBoolean = null;
                                }
                                gVar3 = gVar2;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z211110 = observableBoolean.b;
                                    i9 = i9;
                                    i10 = i10;
                                    z = z;
                                    i2 = i2;
                                    i3 = i3;
                                    i5 = i5;
                                    observableInt = observableInt;
                                    q0Var = q0Var;
                                    z4 = z4;
                                    dimension = dimension;
                                    i6 = i6;
                                    i8 = i8;
                                    oVar = oVar;
                                    k0Var = k0Var;
                                    n0Var = n0VarS3;
                                    i7 = i18;
                                    z3 = z211110;
                                    z7 = z12;
                                    fVar = fVar;
                                    z2 = z15;
                                    str = str;
                                    z5 = z5;
                                    z8 = z8;
                                    gVar = gVar3;
                                } else {
                                    gVar = gVar3;
                                }
                            } else {
                                z15 = z15;
                                gVar = null;
                            }
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = false;
                            z7 = z12;
                            z2 = z15;
                        } else {
                            j6 = j13;
                        }
                        if ((j6 & 1835008) != 0) {
                            if (s0Var != null) {
                                nVar = s0Var.f48155f;
                            } else {
                                nVar = null;
                            }
                            if ((j6 & 1572864) != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = null;
                            }
                            if (nVar != null) {
                                observableBoolean = nVar.f42341e;
                            } else {
                                observableBoolean = null;
                            }
                            gVar3 = gVar2;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z211111 = observableBoolean.b;
                                i9 = i9;
                                i10 = i10;
                                z = z;
                                i2 = i2;
                                i3 = i3;
                                i5 = i5;
                                observableInt = observableInt;
                                q0Var = q0Var;
                                z4 = z4;
                                dimension = dimension;
                                i6 = i6;
                                i8 = i8;
                                oVar = oVar;
                                k0Var = k0Var;
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = z211111;
                                z7 = z12;
                                fVar = fVar;
                                z2 = z15;
                                str = str;
                                z5 = z5;
                                z8 = z8;
                                gVar = gVar3;
                            } else {
                                gVar = gVar3;
                            }
                        } else {
                            z15 = z15;
                            gVar = null;
                        }
                        n0Var = n0VarS3;
                        i7 = i18;
                        z3 = false;
                        z7 = z12;
                        z2 = z15;
                    } else {
                        i4 = i20;
                        i2 = i19;
                        q0Var = null;
                        oVar2 = null;
                        fVar = null;
                    }
                    z = false;
                    if ((j12 & 1576968) != 0) {
                        if (s0Var != null) {
                            k0VarX3 = s0Var.X3();
                        } else {
                            k0VarX3 = null;
                        }
                        if ((j12 & j5) != 0) {
                            oVar = oVar2;
                            if (k0VarX3 != null) {
                                observableBoolean4 = k0VarX3.k2;
                            } else {
                                observableBoolean4 = null;
                            }
                            z4 = z13;
                            R(3, observableBoolean4);
                            if (observableBoolean4 != null) {
                            }
                            j14 = j12 & 1576960;
                            if (j14 != 0) {
                                z5 = z16;
                                if (k0VarX3 != null) {
                                    observableBoolean3 = k0VarX3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                k0Var = k0VarX3;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z17 = observableBoolean3.b;
                                } else {
                                    z17 = false;
                                }
                                if (j14 != 0) {
                                    if (z17) {
                                        j16 = 67108864;
                                    } else {
                                        j16 = 33554432;
                                    }
                                    j15 = j12 | j16;
                                } else {
                                    j15 = j12;
                                }
                                if (z17) {
                                    i21 = -1;
                                } else {
                                    i21 = -2;
                                }
                                i3 = i21;
                                j13 = j15;
                            } else {
                                k0Var = k0VarX3;
                                z5 = z16;
                                j13 = j12;
                                i3 = 0;
                            }
                        } else {
                            oVar = oVar2;
                            z4 = z13;
                        }
                        j14 = j12 & 1576960;
                        if (j14 != 0) {
                            z5 = z16;
                            if (k0VarX3 != null) {
                                observableBoolean3 = k0VarX3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            k0Var = k0VarX3;
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z17 = observableBoolean3.b;
                            } else {
                                z17 = false;
                            }
                            if (j14 != 0) {
                                if (z17) {
                                    j16 = 67108864;
                                } else {
                                    j16 = 33554432;
                                }
                                j15 = j12 | j16;
                            } else {
                                j15 = j12;
                            }
                            if (z17) {
                                i21 = -1;
                            } else {
                                i21 = -2;
                            }
                            i3 = i21;
                            j13 = j15;
                        } else {
                            k0Var = k0VarX3;
                            z5 = z16;
                            j13 = j12;
                            i3 = 0;
                        }
                    } else {
                        q0Var = q0Var;
                        oVar = oVar2;
                        z4 = z13;
                        k0Var = null;
                        j13 = j12;
                        i3 = 0;
                        z5 = false;
                    }
                    if ((j13 & j3) != 0) {
                        j6 = j13;
                        if (s0Var != null) {
                            observableBoolean2 = s0Var.q;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(15, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j6 & 1835008) != 0) {
                            if (s0Var != null) {
                                nVar = s0Var.f48155f;
                            } else {
                                nVar = null;
                            }
                            if ((j6 & 1572864) != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = null;
                            }
                            if (nVar != null) {
                                observableBoolean = nVar.f42341e;
                            } else {
                                observableBoolean = null;
                            }
                            gVar3 = gVar2;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z211112 = observableBoolean.b;
                                i9 = i9;
                                i10 = i10;
                                z = z;
                                i2 = i2;
                                i3 = i3;
                                i5 = i5;
                                observableInt = observableInt;
                                q0Var = q0Var;
                                z4 = z4;
                                dimension = dimension;
                                i6 = i6;
                                i8 = i8;
                                oVar = oVar;
                                k0Var = k0Var;
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = z211112;
                                z7 = z12;
                                fVar = fVar;
                                z2 = z15;
                                str = str;
                                z5 = z5;
                                z8 = z8;
                                gVar = gVar3;
                            } else {
                                gVar = gVar3;
                            }
                        } else {
                            z15 = z15;
                            gVar = null;
                        }
                        n0Var = n0VarS3;
                        i7 = i18;
                        z3 = false;
                        z7 = z12;
                        z2 = z15;
                    } else {
                        j6 = j13;
                    }
                    if ((j6 & 1835008) != 0) {
                        if (s0Var != null) {
                            nVar = s0Var.f48155f;
                        } else {
                            nVar = null;
                        }
                        if ((j6 & 1572864) != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = null;
                        }
                        if (nVar != null) {
                            observableBoolean = nVar.f42341e;
                        } else {
                            observableBoolean = null;
                        }
                        gVar3 = gVar2;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z211113 = observableBoolean.b;
                            i9 = i9;
                            i10 = i10;
                            z = z;
                            i2 = i2;
                            i3 = i3;
                            i5 = i5;
                            observableInt = observableInt;
                            q0Var = q0Var;
                            z4 = z4;
                            dimension = dimension;
                            i6 = i6;
                            i8 = i8;
                            oVar = oVar;
                            k0Var = k0Var;
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = z211113;
                            z7 = z12;
                            fVar = fVar;
                            z2 = z15;
                            str = str;
                            z5 = z5;
                            z8 = z8;
                            gVar = gVar3;
                        } else {
                            gVar = gVar3;
                        }
                    } else {
                        z15 = z15;
                        gVar = null;
                    }
                    n0Var = n0VarS3;
                    i7 = i18;
                    z3 = false;
                    z7 = z12;
                    z2 = z15;
                } else {
                    z6 = z14;
                    observableInt = null;
                }
                if ((j12 & 1572864) != 0) {
                    i4 = i20;
                    if (s0Var != null) {
                        in.swiggy.android.feature.collection.q0 q0Var14 = s0Var.F;
                        in.swiggy.android.discovery.viewmodels.o oVarA15 = s0Var.a4();
                        q0Var2 = q0Var14;
                        fVar2 = (in.swiggy.android.imCart.crouton.f) s0Var.n.getF87262a();
                        oVar3 = oVarA15;
                    } else {
                        oVar3 = null;
                        fVar2 = null;
                        q0Var2 = null;
                    }
                    i2 = i19;
                    if (oVar3 != null) {
                        boolean z1110 = oVar3.f43282g;
                        oVar2 = oVar3;
                        q0Var = q0Var2;
                        fVar = fVar2;
                        z = z1110;
                    } else {
                        oVar2 = oVar3;
                        q0Var = q0Var2;
                        fVar = fVar2;
                    }
                    if ((j12 & 1576968) != 0) {
                        if (s0Var != null) {
                            k0VarX3 = s0Var.X3();
                        } else {
                            k0VarX3 = null;
                        }
                        if ((j12 & j5) != 0) {
                            oVar = oVar2;
                            if (k0VarX3 != null) {
                                observableBoolean4 = k0VarX3.k2;
                            } else {
                                observableBoolean4 = null;
                            }
                            z4 = z13;
                            R(3, observableBoolean4);
                            if (observableBoolean4 != null) {
                            }
                            j14 = j12 & 1576960;
                            if (j14 != 0) {
                                z5 = z16;
                                if (k0VarX3 != null) {
                                    observableBoolean3 = k0VarX3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                k0Var = k0VarX3;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z17 = observableBoolean3.b;
                                } else {
                                    z17 = false;
                                }
                                if (j14 != 0) {
                                    if (z17) {
                                        j16 = 67108864;
                                    } else {
                                        j16 = 33554432;
                                    }
                                    j15 = j12 | j16;
                                } else {
                                    j15 = j12;
                                }
                                if (z17) {
                                    i21 = -1;
                                } else {
                                    i21 = -2;
                                }
                                i3 = i21;
                                j13 = j15;
                            } else {
                                k0Var = k0VarX3;
                                z5 = z16;
                                j13 = j12;
                                i3 = 0;
                            }
                        } else {
                            oVar = oVar2;
                            z4 = z13;
                        }
                        j14 = j12 & 1576960;
                        if (j14 != 0) {
                            z5 = z16;
                            if (k0VarX3 != null) {
                                observableBoolean3 = k0VarX3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            k0Var = k0VarX3;
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z17 = observableBoolean3.b;
                            } else {
                                z17 = false;
                            }
                            if (j14 != 0) {
                                if (z17) {
                                    j16 = 67108864;
                                } else {
                                    j16 = 33554432;
                                }
                                j15 = j12 | j16;
                            } else {
                                j15 = j12;
                            }
                            if (z17) {
                                i21 = -1;
                            } else {
                                i21 = -2;
                            }
                            i3 = i21;
                            j13 = j15;
                        } else {
                            k0Var = k0VarX3;
                            z5 = z16;
                            j13 = j12;
                            i3 = 0;
                        }
                    } else {
                        q0Var = q0Var;
                        oVar = oVar2;
                        z4 = z13;
                        k0Var = null;
                        j13 = j12;
                        i3 = 0;
                        z5 = false;
                    }
                    if ((j13 & j3) != 0) {
                        j6 = j13;
                        if (s0Var != null) {
                            observableBoolean2 = s0Var.q;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(15, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j6 & 1835008) != 0) {
                            if (s0Var != null) {
                                nVar = s0Var.f48155f;
                            } else {
                                nVar = null;
                            }
                            if ((j6 & 1572864) != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = null;
                            }
                            if (nVar != null) {
                                observableBoolean = nVar.f42341e;
                            } else {
                                observableBoolean = null;
                            }
                            gVar3 = gVar2;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z211114 = observableBoolean.b;
                                i9 = i9;
                                i10 = i10;
                                z = z;
                                i2 = i2;
                                i3 = i3;
                                i5 = i5;
                                observableInt = observableInt;
                                q0Var = q0Var;
                                z4 = z4;
                                dimension = dimension;
                                i6 = i6;
                                i8 = i8;
                                oVar = oVar;
                                k0Var = k0Var;
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = z211114;
                                z7 = z12;
                                fVar = fVar;
                                z2 = z15;
                                str = str;
                                z5 = z5;
                                z8 = z8;
                                gVar = gVar3;
                            } else {
                                gVar = gVar3;
                            }
                        } else {
                            z15 = z15;
                            gVar = null;
                        }
                        n0Var = n0VarS3;
                        i7 = i18;
                        z3 = false;
                        z7 = z12;
                        z2 = z15;
                    } else {
                        j6 = j13;
                    }
                    if ((j6 & 1835008) != 0) {
                        if (s0Var != null) {
                            nVar = s0Var.f48155f;
                        } else {
                            nVar = null;
                        }
                        if ((j6 & 1572864) != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = null;
                        }
                        if (nVar != null) {
                            observableBoolean = nVar.f42341e;
                        } else {
                            observableBoolean = null;
                        }
                        gVar3 = gVar2;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z211115 = observableBoolean.b;
                            i9 = i9;
                            i10 = i10;
                            z = z;
                            i2 = i2;
                            i3 = i3;
                            i5 = i5;
                            observableInt = observableInt;
                            q0Var = q0Var;
                            z4 = z4;
                            dimension = dimension;
                            i6 = i6;
                            i8 = i8;
                            oVar = oVar;
                            k0Var = k0Var;
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = z211115;
                            z7 = z12;
                            fVar = fVar;
                            z2 = z15;
                            str = str;
                            z5 = z5;
                            z8 = z8;
                            gVar = gVar3;
                        } else {
                            gVar = gVar3;
                        }
                    } else {
                        z15 = z15;
                        gVar = null;
                    }
                    n0Var = n0VarS3;
                    i7 = i18;
                    z3 = false;
                    z7 = z12;
                    z2 = z15;
                } else {
                    i4 = i20;
                    i2 = i19;
                    q0Var = null;
                    oVar2 = null;
                    fVar = null;
                }
                z = false;
                if ((j12 & 1576968) != 0) {
                    if (s0Var != null) {
                        k0VarX3 = s0Var.X3();
                    } else {
                        k0VarX3 = null;
                    }
                    if ((j12 & j5) != 0) {
                        oVar = oVar2;
                        if (k0VarX3 != null) {
                            observableBoolean4 = k0VarX3.k2;
                        } else {
                            observableBoolean4 = null;
                        }
                        z4 = z13;
                        R(3, observableBoolean4);
                        if (observableBoolean4 != null) {
                        }
                        j14 = j12 & 1576960;
                        if (j14 != 0) {
                            z5 = z16;
                            if (k0VarX3 != null) {
                                observableBoolean3 = k0VarX3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            k0Var = k0VarX3;
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z17 = observableBoolean3.b;
                            } else {
                                z17 = false;
                            }
                            if (j14 != 0) {
                                if (z17) {
                                    j16 = 67108864;
                                } else {
                                    j16 = 33554432;
                                }
                                j15 = j12 | j16;
                            } else {
                                j15 = j12;
                            }
                            if (z17) {
                                i21 = -1;
                            } else {
                                i21 = -2;
                            }
                            i3 = i21;
                            j13 = j15;
                        } else {
                            k0Var = k0VarX3;
                            z5 = z16;
                            j13 = j12;
                            i3 = 0;
                        }
                    } else {
                        oVar = oVar2;
                        z4 = z13;
                    }
                    j14 = j12 & 1576960;
                    if (j14 != 0) {
                        z5 = z16;
                        if (k0VarX3 != null) {
                            observableBoolean3 = k0VarX3.L;
                        } else {
                            observableBoolean3 = null;
                        }
                        k0Var = k0VarX3;
                        R(12, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z17 = observableBoolean3.b;
                        } else {
                            z17 = false;
                        }
                        if (j14 != 0) {
                            if (z17) {
                                j16 = 67108864;
                            } else {
                                j16 = 33554432;
                            }
                            j15 = j12 | j16;
                        } else {
                            j15 = j12;
                        }
                        if (z17) {
                            i21 = -1;
                        } else {
                            i21 = -2;
                        }
                        i3 = i21;
                        j13 = j15;
                    } else {
                        k0Var = k0VarX3;
                        z5 = z16;
                        j13 = j12;
                        i3 = 0;
                    }
                } else {
                    q0Var = q0Var;
                    oVar = oVar2;
                    z4 = z13;
                    k0Var = null;
                    j13 = j12;
                    i3 = 0;
                    z5 = false;
                }
                if ((j13 & j3) != 0) {
                    j6 = j13;
                    if (s0Var != null) {
                        observableBoolean2 = s0Var.q;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(15, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j6 & 1835008) != 0) {
                        if (s0Var != null) {
                            nVar = s0Var.f48155f;
                        } else {
                            nVar = null;
                        }
                        if ((j6 & 1572864) != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = null;
                        }
                        if (nVar != null) {
                            observableBoolean = nVar.f42341e;
                        } else {
                            observableBoolean = null;
                        }
                        gVar3 = gVar2;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z211116 = observableBoolean.b;
                            i9 = i9;
                            i10 = i10;
                            z = z;
                            i2 = i2;
                            i3 = i3;
                            i5 = i5;
                            observableInt = observableInt;
                            q0Var = q0Var;
                            z4 = z4;
                            dimension = dimension;
                            i6 = i6;
                            i8 = i8;
                            oVar = oVar;
                            k0Var = k0Var;
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = z211116;
                            z7 = z12;
                            fVar = fVar;
                            z2 = z15;
                            str = str;
                            z5 = z5;
                            z8 = z8;
                            gVar = gVar3;
                        } else {
                            gVar = gVar3;
                        }
                    } else {
                        z15 = z15;
                        gVar = null;
                    }
                    n0Var = n0VarS3;
                    i7 = i18;
                    z3 = false;
                    z7 = z12;
                    z2 = z15;
                } else {
                    j6 = j13;
                }
                if ((j6 & 1835008) != 0) {
                    if (s0Var != null) {
                        nVar = s0Var.f48155f;
                    } else {
                        nVar = null;
                    }
                    if ((j6 & 1572864) != 0) {
                        gVar2 = null;
                    } else {
                        gVar2 = null;
                    }
                    if (nVar != null) {
                        observableBoolean = nVar.f42341e;
                    } else {
                        observableBoolean = null;
                    }
                    gVar3 = gVar2;
                    R(18, observableBoolean);
                    if (observableBoolean != null) {
                        boolean z211117 = observableBoolean.b;
                        i9 = i9;
                        i10 = i10;
                        z = z;
                        i2 = i2;
                        i3 = i3;
                        i5 = i5;
                        observableInt = observableInt;
                        q0Var = q0Var;
                        z4 = z4;
                        dimension = dimension;
                        i6 = i6;
                        i8 = i8;
                        oVar = oVar;
                        k0Var = k0Var;
                        n0Var = n0VarS3;
                        i7 = i18;
                        z3 = z211117;
                        z7 = z12;
                        fVar = fVar;
                        z2 = z15;
                        str = str;
                        z5 = z5;
                        z8 = z8;
                        gVar = gVar3;
                    } else {
                        gVar = gVar3;
                    }
                } else {
                    z15 = z15;
                    gVar = null;
                }
                n0Var = n0VarS3;
                i7 = i18;
                z3 = false;
                z7 = z12;
                z2 = z15;
            } else {
                j3 = 1605632;
                z12 = false;
            }
            i9 = 0;
            i10 = 0;
            j9 = j2 & 1572880;
            j4 = 1576960;
            if (j9 != 0) {
                if (s0Var != null) {
                    observableField = s0Var.w;
                } else {
                    observableField = null;
                }
                R(4, observableField);
                if (observableField != null) {
                    iVar = (in.swiggy.android.mndutils.model.i) observableField.e();
                } else {
                    iVar = null;
                }
                if (iVar != null) {
                    i6 = iVar.f57213f;
                    j5 = 1572872;
                    str = iVar.f57209a;
                    i8 = iVar.b;
                    i5 = iVar.f57212e;
                } else {
                    j5 = 1572872;
                    str = null;
                    i5 = 0;
                    i6 = 0;
                    i8 = 0;
                }
                if (str != null) {
                    zIsEmpty = str.isEmpty();
                } else {
                    zIsEmpty = false;
                }
                if (j9 != 0) {
                    if (zIsEmpty) {
                        j18 = FileUtils.ONE_GB;
                    } else {
                        j18 = 536870912;
                    }
                    j2 |= j18;
                }
                if (zIsEmpty) {
                }
                if ((j2 & 1572928) == 0) {
                    z13 = false;
                } else {
                    if (s0Var != null) {
                        observableBoolean8 = s0Var.r;
                    } else {
                        observableBoolean8 = null;
                    }
                    R(6, observableBoolean8);
                    if (observableBoolean8 != null) {
                        z13 = observableBoolean8.b;
                    } else {
                        z13 = false;
                    }
                }
                j10 = j2 & 1572992;
                if (j10 != 0) {
                    if (s0Var != null) {
                        observableBoolean7 = s0Var.C;
                    } else {
                        observableBoolean7 = null;
                    }
                    R(7, observableBoolean7);
                    if (observableBoolean7 != null) {
                        z18 = observableBoolean7.b;
                    } else {
                        z18 = false;
                    }
                    if (j10 != 0) {
                        if (z18) {
                            j17 = 17179869184L;
                        } else {
                            j17 = 8589934592L;
                        }
                        j2 |= j17;
                    }
                    Resources resources3 = this.w.getResources();
                    if (z18) {
                        i22 = in.swiggy.android.searchresults.h.dimen_4dp;
                    } else {
                        i22 = in.swiggy.android.commonapp.f.dimen_0dp;
                    }
                    dimension = resources3.getDimension(i22);
                } else {
                    dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                j11 = j2 & 1575936;
                if (j11 != 0) {
                    if (s0Var != null) {
                        observableBoolean6 = s0Var.A;
                    } else {
                        observableBoolean6 = null;
                    }
                    R(10, observableBoolean6);
                    if (observableBoolean6 != null) {
                        z8 = observableBoolean6.b;
                    } else {
                        z8 = false;
                    }
                    if (j11 != 0) {
                        if (z8) {
                            j2 |= 4194304;
                        } else {
                            j2 |= 2097152;
                        }
                    }
                } else {
                    z8 = false;
                }
                if ((j2 & 1573122) != 0) {
                    if (s0Var != null) {
                        n0VarS3 = s0Var.S3();
                    } else {
                        n0VarS3 = null;
                    }
                    if ((j2 & 1572866) != 0) {
                        if (n0VarS3 != null) {
                            observableBoolean5 = n0VarS3.f48080e;
                        } else {
                            observableBoolean5 = null;
                        }
                        j12 = j2;
                        R(1, observableBoolean5);
                        if (observableBoolean5 != null) {
                        }
                        if ((j12 & 1573120) == 0) {
                            if (n0VarS3 != null) {
                                observableInt3 = n0VarS3.v;
                            } else {
                                observableInt3 = null;
                            }
                            R(8, observableInt3);
                            if (observableInt3 != null) {
                            }
                        }
                        if ((j12 & 1574912) != 0) {
                            if (s0Var != null) {
                                observableInt = s0Var.y;
                            } else {
                                observableInt = null;
                            }
                            z6 = z14;
                            R(11, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j12 & 1572864) != 0) {
                                i4 = i20;
                                if (s0Var != null) {
                                    in.swiggy.android.feature.collection.q0 q0Var15 = s0Var.F;
                                    in.swiggy.android.discovery.viewmodels.o oVarA16 = s0Var.a4();
                                    q0Var2 = q0Var15;
                                    fVar2 = (in.swiggy.android.imCart.crouton.f) s0Var.n.getF87262a();
                                    oVar3 = oVarA16;
                                } else {
                                    oVar3 = null;
                                    fVar2 = null;
                                    q0Var2 = null;
                                }
                                i2 = i19;
                                if (oVar3 != null) {
                                    boolean z1111 = oVar3.f43282g;
                                    oVar2 = oVar3;
                                    q0Var = q0Var2;
                                    fVar = fVar2;
                                    z = z1111;
                                } else {
                                    oVar2 = oVar3;
                                    q0Var = q0Var2;
                                    fVar = fVar2;
                                }
                                if ((j12 & 1576968) != 0) {
                                    if (s0Var != null) {
                                        k0VarX3 = s0Var.X3();
                                    } else {
                                        k0VarX3 = null;
                                    }
                                    if ((j12 & j5) != 0) {
                                        oVar = oVar2;
                                        if (k0VarX3 != null) {
                                            observableBoolean4 = k0VarX3.k2;
                                        } else {
                                            observableBoolean4 = null;
                                        }
                                        z4 = z13;
                                        R(3, observableBoolean4);
                                        if (observableBoolean4 != null) {
                                        }
                                        j14 = j12 & 1576960;
                                        if (j14 != 0) {
                                            z5 = z16;
                                            if (k0VarX3 != null) {
                                                observableBoolean3 = k0VarX3.L;
                                            } else {
                                                observableBoolean3 = null;
                                            }
                                            k0Var = k0VarX3;
                                            R(12, observableBoolean3);
                                            if (observableBoolean3 != null) {
                                                z17 = observableBoolean3.b;
                                            } else {
                                                z17 = false;
                                            }
                                            if (j14 != 0) {
                                                if (z17) {
                                                    j16 = 67108864;
                                                } else {
                                                    j16 = 33554432;
                                                }
                                                j15 = j12 | j16;
                                            } else {
                                                j15 = j12;
                                            }
                                            if (z17) {
                                                i21 = -1;
                                            } else {
                                                i21 = -2;
                                            }
                                            i3 = i21;
                                            j13 = j15;
                                        } else {
                                            k0Var = k0VarX3;
                                            z5 = z16;
                                            j13 = j12;
                                            i3 = 0;
                                        }
                                    } else {
                                        oVar = oVar2;
                                        z4 = z13;
                                    }
                                    j14 = j12 & 1576960;
                                    if (j14 != 0) {
                                        z5 = z16;
                                        if (k0VarX3 != null) {
                                            observableBoolean3 = k0VarX3.L;
                                        } else {
                                            observableBoolean3 = null;
                                        }
                                        k0Var = k0VarX3;
                                        R(12, observableBoolean3);
                                        if (observableBoolean3 != null) {
                                            z17 = observableBoolean3.b;
                                        } else {
                                            z17 = false;
                                        }
                                        if (j14 != 0) {
                                            if (z17) {
                                                j16 = 67108864;
                                            } else {
                                                j16 = 33554432;
                                            }
                                            j15 = j12 | j16;
                                        } else {
                                            j15 = j12;
                                        }
                                        if (z17) {
                                            i21 = -1;
                                        } else {
                                            i21 = -2;
                                        }
                                        i3 = i21;
                                        j13 = j15;
                                    } else {
                                        k0Var = k0VarX3;
                                        z5 = z16;
                                        j13 = j12;
                                        i3 = 0;
                                    }
                                } else {
                                    q0Var = q0Var;
                                    oVar = oVar2;
                                    z4 = z13;
                                    k0Var = null;
                                    j13 = j12;
                                    i3 = 0;
                                    z5 = false;
                                }
                                if ((j13 & j3) != 0) {
                                    j6 = j13;
                                    if (s0Var != null) {
                                        observableBoolean2 = s0Var.q;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    R(15, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                    }
                                    if ((j6 & 1835008) != 0) {
                                        if (s0Var != null) {
                                            nVar = s0Var.f48155f;
                                        } else {
                                            nVar = null;
                                        }
                                        if ((j6 & 1572864) != 0) {
                                            gVar2 = null;
                                        } else {
                                            gVar2 = null;
                                        }
                                        if (nVar != null) {
                                            observableBoolean = nVar.f42341e;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        gVar3 = gVar2;
                                        R(18, observableBoolean);
                                        if (observableBoolean != null) {
                                            boolean z211118 = observableBoolean.b;
                                            i9 = i9;
                                            i10 = i10;
                                            z = z;
                                            i2 = i2;
                                            i3 = i3;
                                            i5 = i5;
                                            observableInt = observableInt;
                                            q0Var = q0Var;
                                            z4 = z4;
                                            dimension = dimension;
                                            i6 = i6;
                                            i8 = i8;
                                            oVar = oVar;
                                            k0Var = k0Var;
                                            n0Var = n0VarS3;
                                            i7 = i18;
                                            z3 = z211118;
                                            z7 = z12;
                                            fVar = fVar;
                                            z2 = z15;
                                            str = str;
                                            z5 = z5;
                                            z8 = z8;
                                            gVar = gVar3;
                                        } else {
                                            gVar = gVar3;
                                        }
                                    } else {
                                        z15 = z15;
                                        gVar = null;
                                    }
                                    n0Var = n0VarS3;
                                    i7 = i18;
                                    z3 = false;
                                    z7 = z12;
                                    z2 = z15;
                                } else {
                                    j6 = j13;
                                }
                                if ((j6 & 1835008) != 0) {
                                    if (s0Var != null) {
                                        nVar = s0Var.f48155f;
                                    } else {
                                        nVar = null;
                                    }
                                    if ((j6 & 1572864) != 0) {
                                        gVar2 = null;
                                    } else {
                                        gVar2 = null;
                                    }
                                    if (nVar != null) {
                                        observableBoolean = nVar.f42341e;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    gVar3 = gVar2;
                                    R(18, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z211119 = observableBoolean.b;
                                        i9 = i9;
                                        i10 = i10;
                                        z = z;
                                        i2 = i2;
                                        i3 = i3;
                                        i5 = i5;
                                        observableInt = observableInt;
                                        q0Var = q0Var;
                                        z4 = z4;
                                        dimension = dimension;
                                        i6 = i6;
                                        i8 = i8;
                                        oVar = oVar;
                                        k0Var = k0Var;
                                        n0Var = n0VarS3;
                                        i7 = i18;
                                        z3 = z211119;
                                        z7 = z12;
                                        fVar = fVar;
                                        z2 = z15;
                                        str = str;
                                        z5 = z5;
                                        z8 = z8;
                                        gVar = gVar3;
                                    } else {
                                        gVar = gVar3;
                                    }
                                } else {
                                    z15 = z15;
                                    gVar = null;
                                }
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = false;
                                z7 = z12;
                                z2 = z15;
                            } else {
                                i4 = i20;
                                i2 = i19;
                                q0Var = null;
                                oVar2 = null;
                                fVar = null;
                            }
                            z = false;
                            if ((j12 & 1576968) != 0) {
                                if (s0Var != null) {
                                    k0VarX3 = s0Var.X3();
                                } else {
                                    k0VarX3 = null;
                                }
                                if ((j12 & j5) != 0) {
                                    oVar = oVar2;
                                    if (k0VarX3 != null) {
                                        observableBoolean4 = k0VarX3.k2;
                                    } else {
                                        observableBoolean4 = null;
                                    }
                                    z4 = z13;
                                    R(3, observableBoolean4);
                                    if (observableBoolean4 != null) {
                                    }
                                    j14 = j12 & 1576960;
                                    if (j14 != 0) {
                                        z5 = z16;
                                        if (k0VarX3 != null) {
                                            observableBoolean3 = k0VarX3.L;
                                        } else {
                                            observableBoolean3 = null;
                                        }
                                        k0Var = k0VarX3;
                                        R(12, observableBoolean3);
                                        if (observableBoolean3 != null) {
                                            z17 = observableBoolean3.b;
                                        } else {
                                            z17 = false;
                                        }
                                        if (j14 != 0) {
                                            if (z17) {
                                                j16 = 67108864;
                                            } else {
                                                j16 = 33554432;
                                            }
                                            j15 = j12 | j16;
                                        } else {
                                            j15 = j12;
                                        }
                                        if (z17) {
                                            i21 = -1;
                                        } else {
                                            i21 = -2;
                                        }
                                        i3 = i21;
                                        j13 = j15;
                                    } else {
                                        k0Var = k0VarX3;
                                        z5 = z16;
                                        j13 = j12;
                                        i3 = 0;
                                    }
                                } else {
                                    oVar = oVar2;
                                    z4 = z13;
                                }
                                j14 = j12 & 1576960;
                                if (j14 != 0) {
                                    z5 = z16;
                                    if (k0VarX3 != null) {
                                        observableBoolean3 = k0VarX3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    k0Var = k0VarX3;
                                    R(12, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z17 = observableBoolean3.b;
                                    } else {
                                        z17 = false;
                                    }
                                    if (j14 != 0) {
                                        if (z17) {
                                            j16 = 67108864;
                                        } else {
                                            j16 = 33554432;
                                        }
                                        j15 = j12 | j16;
                                    } else {
                                        j15 = j12;
                                    }
                                    if (z17) {
                                        i21 = -1;
                                    } else {
                                        i21 = -2;
                                    }
                                    i3 = i21;
                                    j13 = j15;
                                } else {
                                    k0Var = k0VarX3;
                                    z5 = z16;
                                    j13 = j12;
                                    i3 = 0;
                                }
                            } else {
                                q0Var = q0Var;
                                oVar = oVar2;
                                z4 = z13;
                                k0Var = null;
                                j13 = j12;
                                i3 = 0;
                                z5 = false;
                            }
                            if ((j13 & j3) != 0) {
                                j6 = j13;
                                if (s0Var != null) {
                                    observableBoolean2 = s0Var.q;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(15, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j6 & 1835008) != 0) {
                                    if (s0Var != null) {
                                        nVar = s0Var.f48155f;
                                    } else {
                                        nVar = null;
                                    }
                                    if ((j6 & 1572864) != 0) {
                                        gVar2 = null;
                                    } else {
                                        gVar2 = null;
                                    }
                                    if (nVar != null) {
                                        observableBoolean = nVar.f42341e;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    gVar3 = gVar2;
                                    R(18, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z2111110 = observableBoolean.b;
                                        i9 = i9;
                                        i10 = i10;
                                        z = z;
                                        i2 = i2;
                                        i3 = i3;
                                        i5 = i5;
                                        observableInt = observableInt;
                                        q0Var = q0Var;
                                        z4 = z4;
                                        dimension = dimension;
                                        i6 = i6;
                                        i8 = i8;
                                        oVar = oVar;
                                        k0Var = k0Var;
                                        n0Var = n0VarS3;
                                        i7 = i18;
                                        z3 = z2111110;
                                        z7 = z12;
                                        fVar = fVar;
                                        z2 = z15;
                                        str = str;
                                        z5 = z5;
                                        z8 = z8;
                                        gVar = gVar3;
                                    } else {
                                        gVar = gVar3;
                                    }
                                } else {
                                    z15 = z15;
                                    gVar = null;
                                }
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = false;
                                z7 = z12;
                                z2 = z15;
                            } else {
                                j6 = j13;
                            }
                            if ((j6 & 1835008) != 0) {
                                if (s0Var != null) {
                                    nVar = s0Var.f48155f;
                                } else {
                                    nVar = null;
                                }
                                if ((j6 & 1572864) != 0) {
                                    gVar2 = null;
                                } else {
                                    gVar2 = null;
                                }
                                if (nVar != null) {
                                    observableBoolean = nVar.f42341e;
                                } else {
                                    observableBoolean = null;
                                }
                                gVar3 = gVar2;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z2111111 = observableBoolean.b;
                                    i9 = i9;
                                    i10 = i10;
                                    z = z;
                                    i2 = i2;
                                    i3 = i3;
                                    i5 = i5;
                                    observableInt = observableInt;
                                    q0Var = q0Var;
                                    z4 = z4;
                                    dimension = dimension;
                                    i6 = i6;
                                    i8 = i8;
                                    oVar = oVar;
                                    k0Var = k0Var;
                                    n0Var = n0VarS3;
                                    i7 = i18;
                                    z3 = z2111111;
                                    z7 = z12;
                                    fVar = fVar;
                                    z2 = z15;
                                    str = str;
                                    z5 = z5;
                                    z8 = z8;
                                    gVar = gVar3;
                                } else {
                                    gVar = gVar3;
                                }
                            } else {
                                z15 = z15;
                                gVar = null;
                            }
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = false;
                            z7 = z12;
                            z2 = z15;
                        } else {
                            z6 = z14;
                            observableInt = null;
                        }
                        if ((j12 & 1572864) != 0) {
                            i4 = i20;
                            if (s0Var != null) {
                                in.swiggy.android.feature.collection.q0 q0Var16 = s0Var.F;
                                in.swiggy.android.discovery.viewmodels.o oVarA17 = s0Var.a4();
                                q0Var2 = q0Var16;
                                fVar2 = (in.swiggy.android.imCart.crouton.f) s0Var.n.getF87262a();
                                oVar3 = oVarA17;
                            } else {
                                oVar3 = null;
                                fVar2 = null;
                                q0Var2 = null;
                            }
                            i2 = i19;
                            if (oVar3 != null) {
                                boolean z1112 = oVar3.f43282g;
                                oVar2 = oVar3;
                                q0Var = q0Var2;
                                fVar = fVar2;
                                z = z1112;
                            } else {
                                oVar2 = oVar3;
                                q0Var = q0Var2;
                                fVar = fVar2;
                            }
                            if ((j12 & 1576968) != 0) {
                                if (s0Var != null) {
                                    k0VarX3 = s0Var.X3();
                                } else {
                                    k0VarX3 = null;
                                }
                                if ((j12 & j5) != 0) {
                                    oVar = oVar2;
                                    if (k0VarX3 != null) {
                                        observableBoolean4 = k0VarX3.k2;
                                    } else {
                                        observableBoolean4 = null;
                                    }
                                    z4 = z13;
                                    R(3, observableBoolean4);
                                    if (observableBoolean4 != null) {
                                    }
                                    j14 = j12 & 1576960;
                                    if (j14 != 0) {
                                        z5 = z16;
                                        if (k0VarX3 != null) {
                                            observableBoolean3 = k0VarX3.L;
                                        } else {
                                            observableBoolean3 = null;
                                        }
                                        k0Var = k0VarX3;
                                        R(12, observableBoolean3);
                                        if (observableBoolean3 != null) {
                                            z17 = observableBoolean3.b;
                                        } else {
                                            z17 = false;
                                        }
                                        if (j14 != 0) {
                                            if (z17) {
                                                j16 = 67108864;
                                            } else {
                                                j16 = 33554432;
                                            }
                                            j15 = j12 | j16;
                                        } else {
                                            j15 = j12;
                                        }
                                        if (z17) {
                                            i21 = -1;
                                        } else {
                                            i21 = -2;
                                        }
                                        i3 = i21;
                                        j13 = j15;
                                    } else {
                                        k0Var = k0VarX3;
                                        z5 = z16;
                                        j13 = j12;
                                        i3 = 0;
                                    }
                                } else {
                                    oVar = oVar2;
                                    z4 = z13;
                                }
                                j14 = j12 & 1576960;
                                if (j14 != 0) {
                                    z5 = z16;
                                    if (k0VarX3 != null) {
                                        observableBoolean3 = k0VarX3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    k0Var = k0VarX3;
                                    R(12, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z17 = observableBoolean3.b;
                                    } else {
                                        z17 = false;
                                    }
                                    if (j14 != 0) {
                                        if (z17) {
                                            j16 = 67108864;
                                        } else {
                                            j16 = 33554432;
                                        }
                                        j15 = j12 | j16;
                                    } else {
                                        j15 = j12;
                                    }
                                    if (z17) {
                                        i21 = -1;
                                    } else {
                                        i21 = -2;
                                    }
                                    i3 = i21;
                                    j13 = j15;
                                } else {
                                    k0Var = k0VarX3;
                                    z5 = z16;
                                    j13 = j12;
                                    i3 = 0;
                                }
                            } else {
                                q0Var = q0Var;
                                oVar = oVar2;
                                z4 = z13;
                                k0Var = null;
                                j13 = j12;
                                i3 = 0;
                                z5 = false;
                            }
                            if ((j13 & j3) != 0) {
                                j6 = j13;
                                if (s0Var != null) {
                                    observableBoolean2 = s0Var.q;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(15, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j6 & 1835008) != 0) {
                                    if (s0Var != null) {
                                        nVar = s0Var.f48155f;
                                    } else {
                                        nVar = null;
                                    }
                                    if ((j6 & 1572864) != 0) {
                                        gVar2 = null;
                                    } else {
                                        gVar2 = null;
                                    }
                                    if (nVar != null) {
                                        observableBoolean = nVar.f42341e;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    gVar3 = gVar2;
                                    R(18, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z2111112 = observableBoolean.b;
                                        i9 = i9;
                                        i10 = i10;
                                        z = z;
                                        i2 = i2;
                                        i3 = i3;
                                        i5 = i5;
                                        observableInt = observableInt;
                                        q0Var = q0Var;
                                        z4 = z4;
                                        dimension = dimension;
                                        i6 = i6;
                                        i8 = i8;
                                        oVar = oVar;
                                        k0Var = k0Var;
                                        n0Var = n0VarS3;
                                        i7 = i18;
                                        z3 = z2111112;
                                        z7 = z12;
                                        fVar = fVar;
                                        z2 = z15;
                                        str = str;
                                        z5 = z5;
                                        z8 = z8;
                                        gVar = gVar3;
                                    } else {
                                        gVar = gVar3;
                                    }
                                } else {
                                    z15 = z15;
                                    gVar = null;
                                }
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = false;
                                z7 = z12;
                                z2 = z15;
                            } else {
                                j6 = j13;
                            }
                            if ((j6 & 1835008) != 0) {
                                if (s0Var != null) {
                                    nVar = s0Var.f48155f;
                                } else {
                                    nVar = null;
                                }
                                if ((j6 & 1572864) != 0) {
                                    gVar2 = null;
                                } else {
                                    gVar2 = null;
                                }
                                if (nVar != null) {
                                    observableBoolean = nVar.f42341e;
                                } else {
                                    observableBoolean = null;
                                }
                                gVar3 = gVar2;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z2111113 = observableBoolean.b;
                                    i9 = i9;
                                    i10 = i10;
                                    z = z;
                                    i2 = i2;
                                    i3 = i3;
                                    i5 = i5;
                                    observableInt = observableInt;
                                    q0Var = q0Var;
                                    z4 = z4;
                                    dimension = dimension;
                                    i6 = i6;
                                    i8 = i8;
                                    oVar = oVar;
                                    k0Var = k0Var;
                                    n0Var = n0VarS3;
                                    i7 = i18;
                                    z3 = z2111113;
                                    z7 = z12;
                                    fVar = fVar;
                                    z2 = z15;
                                    str = str;
                                    z5 = z5;
                                    z8 = z8;
                                    gVar = gVar3;
                                } else {
                                    gVar = gVar3;
                                }
                            } else {
                                z15 = z15;
                                gVar = null;
                            }
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = false;
                            z7 = z12;
                            z2 = z15;
                        } else {
                            i4 = i20;
                            i2 = i19;
                            q0Var = null;
                            oVar2 = null;
                            fVar = null;
                        }
                        z = false;
                        if ((j12 & 1576968) != 0) {
                            if (s0Var != null) {
                                k0VarX3 = s0Var.X3();
                            } else {
                                k0VarX3 = null;
                            }
                            if ((j12 & j5) != 0) {
                                oVar = oVar2;
                                if (k0VarX3 != null) {
                                    observableBoolean4 = k0VarX3.k2;
                                } else {
                                    observableBoolean4 = null;
                                }
                                z4 = z13;
                                R(3, observableBoolean4);
                                if (observableBoolean4 != null) {
                                }
                                j14 = j12 & 1576960;
                                if (j14 != 0) {
                                    z5 = z16;
                                    if (k0VarX3 != null) {
                                        observableBoolean3 = k0VarX3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    k0Var = k0VarX3;
                                    R(12, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z17 = observableBoolean3.b;
                                    } else {
                                        z17 = false;
                                    }
                                    if (j14 != 0) {
                                        if (z17) {
                                            j16 = 67108864;
                                        } else {
                                            j16 = 33554432;
                                        }
                                        j15 = j12 | j16;
                                    } else {
                                        j15 = j12;
                                    }
                                    if (z17) {
                                        i21 = -1;
                                    } else {
                                        i21 = -2;
                                    }
                                    i3 = i21;
                                    j13 = j15;
                                } else {
                                    k0Var = k0VarX3;
                                    z5 = z16;
                                    j13 = j12;
                                    i3 = 0;
                                }
                            } else {
                                oVar = oVar2;
                                z4 = z13;
                            }
                            j14 = j12 & 1576960;
                            if (j14 != 0) {
                                z5 = z16;
                                if (k0VarX3 != null) {
                                    observableBoolean3 = k0VarX3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                k0Var = k0VarX3;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z17 = observableBoolean3.b;
                                } else {
                                    z17 = false;
                                }
                                if (j14 != 0) {
                                    if (z17) {
                                        j16 = 67108864;
                                    } else {
                                        j16 = 33554432;
                                    }
                                    j15 = j12 | j16;
                                } else {
                                    j15 = j12;
                                }
                                if (z17) {
                                    i21 = -1;
                                } else {
                                    i21 = -2;
                                }
                                i3 = i21;
                                j13 = j15;
                            } else {
                                k0Var = k0VarX3;
                                z5 = z16;
                                j13 = j12;
                                i3 = 0;
                            }
                        } else {
                            q0Var = q0Var;
                            oVar = oVar2;
                            z4 = z13;
                            k0Var = null;
                            j13 = j12;
                            i3 = 0;
                            z5 = false;
                        }
                        if ((j13 & j3) != 0) {
                            j6 = j13;
                            if (s0Var != null) {
                                observableBoolean2 = s0Var.q;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j6 & 1835008) != 0) {
                                if (s0Var != null) {
                                    nVar = s0Var.f48155f;
                                } else {
                                    nVar = null;
                                }
                                if ((j6 & 1572864) != 0) {
                                    gVar2 = null;
                                } else {
                                    gVar2 = null;
                                }
                                if (nVar != null) {
                                    observableBoolean = nVar.f42341e;
                                } else {
                                    observableBoolean = null;
                                }
                                gVar3 = gVar2;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z2111114 = observableBoolean.b;
                                    i9 = i9;
                                    i10 = i10;
                                    z = z;
                                    i2 = i2;
                                    i3 = i3;
                                    i5 = i5;
                                    observableInt = observableInt;
                                    q0Var = q0Var;
                                    z4 = z4;
                                    dimension = dimension;
                                    i6 = i6;
                                    i8 = i8;
                                    oVar = oVar;
                                    k0Var = k0Var;
                                    n0Var = n0VarS3;
                                    i7 = i18;
                                    z3 = z2111114;
                                    z7 = z12;
                                    fVar = fVar;
                                    z2 = z15;
                                    str = str;
                                    z5 = z5;
                                    z8 = z8;
                                    gVar = gVar3;
                                } else {
                                    gVar = gVar3;
                                }
                            } else {
                                z15 = z15;
                                gVar = null;
                            }
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = false;
                            z7 = z12;
                            z2 = z15;
                        } else {
                            j6 = j13;
                        }
                        if ((j6 & 1835008) != 0) {
                            if (s0Var != null) {
                                nVar = s0Var.f48155f;
                            } else {
                                nVar = null;
                            }
                            if ((j6 & 1572864) != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = null;
                            }
                            if (nVar != null) {
                                observableBoolean = nVar.f42341e;
                            } else {
                                observableBoolean = null;
                            }
                            gVar3 = gVar2;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z2111115 = observableBoolean.b;
                                i9 = i9;
                                i10 = i10;
                                z = z;
                                i2 = i2;
                                i3 = i3;
                                i5 = i5;
                                observableInt = observableInt;
                                q0Var = q0Var;
                                z4 = z4;
                                dimension = dimension;
                                i6 = i6;
                                i8 = i8;
                                oVar = oVar;
                                k0Var = k0Var;
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = z2111115;
                                z7 = z12;
                                fVar = fVar;
                                z2 = z15;
                                str = str;
                                z5 = z5;
                                z8 = z8;
                                gVar = gVar3;
                            } else {
                                gVar = gVar3;
                            }
                        } else {
                            z15 = z15;
                            gVar = null;
                        }
                        n0Var = n0VarS3;
                        i7 = i18;
                        z3 = false;
                        z7 = z12;
                        z2 = z15;
                    } else {
                        j12 = j2;
                    }
                    if ((j12 & 1573120) == 0) {
                        if (n0VarS3 != null) {
                            observableInt3 = n0VarS3.v;
                        } else {
                            observableInt3 = null;
                        }
                        R(8, observableInt3);
                        if (observableInt3 != null) {
                        }
                    }
                    if ((j12 & 1574912) != 0) {
                        if (s0Var != null) {
                            observableInt = s0Var.y;
                        } else {
                            observableInt = null;
                        }
                        z6 = z14;
                        R(11, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j12 & 1572864) != 0) {
                            i4 = i20;
                            if (s0Var != null) {
                                in.swiggy.android.feature.collection.q0 q0Var17 = s0Var.F;
                                in.swiggy.android.discovery.viewmodels.o oVarA18 = s0Var.a4();
                                q0Var2 = q0Var17;
                                fVar2 = (in.swiggy.android.imCart.crouton.f) s0Var.n.getF87262a();
                                oVar3 = oVarA18;
                            } else {
                                oVar3 = null;
                                fVar2 = null;
                                q0Var2 = null;
                            }
                            i2 = i19;
                            if (oVar3 != null) {
                                boolean z1113 = oVar3.f43282g;
                                oVar2 = oVar3;
                                q0Var = q0Var2;
                                fVar = fVar2;
                                z = z1113;
                            } else {
                                oVar2 = oVar3;
                                q0Var = q0Var2;
                                fVar = fVar2;
                            }
                            if ((j12 & 1576968) != 0) {
                                if (s0Var != null) {
                                    k0VarX3 = s0Var.X3();
                                } else {
                                    k0VarX3 = null;
                                }
                                if ((j12 & j5) != 0) {
                                    oVar = oVar2;
                                    if (k0VarX3 != null) {
                                        observableBoolean4 = k0VarX3.k2;
                                    } else {
                                        observableBoolean4 = null;
                                    }
                                    z4 = z13;
                                    R(3, observableBoolean4);
                                    if (observableBoolean4 != null) {
                                    }
                                    j14 = j12 & 1576960;
                                    if (j14 != 0) {
                                        z5 = z16;
                                        if (k0VarX3 != null) {
                                            observableBoolean3 = k0VarX3.L;
                                        } else {
                                            observableBoolean3 = null;
                                        }
                                        k0Var = k0VarX3;
                                        R(12, observableBoolean3);
                                        if (observableBoolean3 != null) {
                                            z17 = observableBoolean3.b;
                                        } else {
                                            z17 = false;
                                        }
                                        if (j14 != 0) {
                                            if (z17) {
                                                j16 = 67108864;
                                            } else {
                                                j16 = 33554432;
                                            }
                                            j15 = j12 | j16;
                                        } else {
                                            j15 = j12;
                                        }
                                        if (z17) {
                                            i21 = -1;
                                        } else {
                                            i21 = -2;
                                        }
                                        i3 = i21;
                                        j13 = j15;
                                    } else {
                                        k0Var = k0VarX3;
                                        z5 = z16;
                                        j13 = j12;
                                        i3 = 0;
                                    }
                                } else {
                                    oVar = oVar2;
                                    z4 = z13;
                                }
                                j14 = j12 & 1576960;
                                if (j14 != 0) {
                                    z5 = z16;
                                    if (k0VarX3 != null) {
                                        observableBoolean3 = k0VarX3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    k0Var = k0VarX3;
                                    R(12, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z17 = observableBoolean3.b;
                                    } else {
                                        z17 = false;
                                    }
                                    if (j14 != 0) {
                                        if (z17) {
                                            j16 = 67108864;
                                        } else {
                                            j16 = 33554432;
                                        }
                                        j15 = j12 | j16;
                                    } else {
                                        j15 = j12;
                                    }
                                    if (z17) {
                                        i21 = -1;
                                    } else {
                                        i21 = -2;
                                    }
                                    i3 = i21;
                                    j13 = j15;
                                } else {
                                    k0Var = k0VarX3;
                                    z5 = z16;
                                    j13 = j12;
                                    i3 = 0;
                                }
                            } else {
                                q0Var = q0Var;
                                oVar = oVar2;
                                z4 = z13;
                                k0Var = null;
                                j13 = j12;
                                i3 = 0;
                                z5 = false;
                            }
                            if ((j13 & j3) != 0) {
                                j6 = j13;
                                if (s0Var != null) {
                                    observableBoolean2 = s0Var.q;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(15, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j6 & 1835008) != 0) {
                                    if (s0Var != null) {
                                        nVar = s0Var.f48155f;
                                    } else {
                                        nVar = null;
                                    }
                                    if ((j6 & 1572864) != 0) {
                                        gVar2 = null;
                                    } else {
                                        gVar2 = null;
                                    }
                                    if (nVar != null) {
                                        observableBoolean = nVar.f42341e;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    gVar3 = gVar2;
                                    R(18, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z2111116 = observableBoolean.b;
                                        i9 = i9;
                                        i10 = i10;
                                        z = z;
                                        i2 = i2;
                                        i3 = i3;
                                        i5 = i5;
                                        observableInt = observableInt;
                                        q0Var = q0Var;
                                        z4 = z4;
                                        dimension = dimension;
                                        i6 = i6;
                                        i8 = i8;
                                        oVar = oVar;
                                        k0Var = k0Var;
                                        n0Var = n0VarS3;
                                        i7 = i18;
                                        z3 = z2111116;
                                        z7 = z12;
                                        fVar = fVar;
                                        z2 = z15;
                                        str = str;
                                        z5 = z5;
                                        z8 = z8;
                                        gVar = gVar3;
                                    } else {
                                        gVar = gVar3;
                                    }
                                } else {
                                    z15 = z15;
                                    gVar = null;
                                }
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = false;
                                z7 = z12;
                                z2 = z15;
                            } else {
                                j6 = j13;
                            }
                            if ((j6 & 1835008) != 0) {
                                if (s0Var != null) {
                                    nVar = s0Var.f48155f;
                                } else {
                                    nVar = null;
                                }
                                if ((j6 & 1572864) != 0) {
                                    gVar2 = null;
                                } else {
                                    gVar2 = null;
                                }
                                if (nVar != null) {
                                    observableBoolean = nVar.f42341e;
                                } else {
                                    observableBoolean = null;
                                }
                                gVar3 = gVar2;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z2111117 = observableBoolean.b;
                                    i9 = i9;
                                    i10 = i10;
                                    z = z;
                                    i2 = i2;
                                    i3 = i3;
                                    i5 = i5;
                                    observableInt = observableInt;
                                    q0Var = q0Var;
                                    z4 = z4;
                                    dimension = dimension;
                                    i6 = i6;
                                    i8 = i8;
                                    oVar = oVar;
                                    k0Var = k0Var;
                                    n0Var = n0VarS3;
                                    i7 = i18;
                                    z3 = z2111117;
                                    z7 = z12;
                                    fVar = fVar;
                                    z2 = z15;
                                    str = str;
                                    z5 = z5;
                                    z8 = z8;
                                    gVar = gVar3;
                                } else {
                                    gVar = gVar3;
                                }
                            } else {
                                z15 = z15;
                                gVar = null;
                            }
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = false;
                            z7 = z12;
                            z2 = z15;
                        } else {
                            i4 = i20;
                            i2 = i19;
                            q0Var = null;
                            oVar2 = null;
                            fVar = null;
                        }
                        z = false;
                        if ((j12 & 1576968) != 0) {
                            if (s0Var != null) {
                                k0VarX3 = s0Var.X3();
                            } else {
                                k0VarX3 = null;
                            }
                            if ((j12 & j5) != 0) {
                                oVar = oVar2;
                                if (k0VarX3 != null) {
                                    observableBoolean4 = k0VarX3.k2;
                                } else {
                                    observableBoolean4 = null;
                                }
                                z4 = z13;
                                R(3, observableBoolean4);
                                if (observableBoolean4 != null) {
                                }
                                j14 = j12 & 1576960;
                                if (j14 != 0) {
                                    z5 = z16;
                                    if (k0VarX3 != null) {
                                        observableBoolean3 = k0VarX3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    k0Var = k0VarX3;
                                    R(12, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z17 = observableBoolean3.b;
                                    } else {
                                        z17 = false;
                                    }
                                    if (j14 != 0) {
                                        if (z17) {
                                            j16 = 67108864;
                                        } else {
                                            j16 = 33554432;
                                        }
                                        j15 = j12 | j16;
                                    } else {
                                        j15 = j12;
                                    }
                                    if (z17) {
                                        i21 = -1;
                                    } else {
                                        i21 = -2;
                                    }
                                    i3 = i21;
                                    j13 = j15;
                                } else {
                                    k0Var = k0VarX3;
                                    z5 = z16;
                                    j13 = j12;
                                    i3 = 0;
                                }
                            } else {
                                oVar = oVar2;
                                z4 = z13;
                            }
                            j14 = j12 & 1576960;
                            if (j14 != 0) {
                                z5 = z16;
                                if (k0VarX3 != null) {
                                    observableBoolean3 = k0VarX3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                k0Var = k0VarX3;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z17 = observableBoolean3.b;
                                } else {
                                    z17 = false;
                                }
                                if (j14 != 0) {
                                    if (z17) {
                                        j16 = 67108864;
                                    } else {
                                        j16 = 33554432;
                                    }
                                    j15 = j12 | j16;
                                } else {
                                    j15 = j12;
                                }
                                if (z17) {
                                    i21 = -1;
                                } else {
                                    i21 = -2;
                                }
                                i3 = i21;
                                j13 = j15;
                            } else {
                                k0Var = k0VarX3;
                                z5 = z16;
                                j13 = j12;
                                i3 = 0;
                            }
                        } else {
                            q0Var = q0Var;
                            oVar = oVar2;
                            z4 = z13;
                            k0Var = null;
                            j13 = j12;
                            i3 = 0;
                            z5 = false;
                        }
                        if ((j13 & j3) != 0) {
                            j6 = j13;
                            if (s0Var != null) {
                                observableBoolean2 = s0Var.q;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j6 & 1835008) != 0) {
                                if (s0Var != null) {
                                    nVar = s0Var.f48155f;
                                } else {
                                    nVar = null;
                                }
                                if ((j6 & 1572864) != 0) {
                                    gVar2 = null;
                                } else {
                                    gVar2 = null;
                                }
                                if (nVar != null) {
                                    observableBoolean = nVar.f42341e;
                                } else {
                                    observableBoolean = null;
                                }
                                gVar3 = gVar2;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z2111118 = observableBoolean.b;
                                    i9 = i9;
                                    i10 = i10;
                                    z = z;
                                    i2 = i2;
                                    i3 = i3;
                                    i5 = i5;
                                    observableInt = observableInt;
                                    q0Var = q0Var;
                                    z4 = z4;
                                    dimension = dimension;
                                    i6 = i6;
                                    i8 = i8;
                                    oVar = oVar;
                                    k0Var = k0Var;
                                    n0Var = n0VarS3;
                                    i7 = i18;
                                    z3 = z2111118;
                                    z7 = z12;
                                    fVar = fVar;
                                    z2 = z15;
                                    str = str;
                                    z5 = z5;
                                    z8 = z8;
                                    gVar = gVar3;
                                } else {
                                    gVar = gVar3;
                                }
                            } else {
                                z15 = z15;
                                gVar = null;
                            }
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = false;
                            z7 = z12;
                            z2 = z15;
                        } else {
                            j6 = j13;
                        }
                        if ((j6 & 1835008) != 0) {
                            if (s0Var != null) {
                                nVar = s0Var.f48155f;
                            } else {
                                nVar = null;
                            }
                            if ((j6 & 1572864) != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = null;
                            }
                            if (nVar != null) {
                                observableBoolean = nVar.f42341e;
                            } else {
                                observableBoolean = null;
                            }
                            gVar3 = gVar2;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z2111119 = observableBoolean.b;
                                i9 = i9;
                                i10 = i10;
                                z = z;
                                i2 = i2;
                                i3 = i3;
                                i5 = i5;
                                observableInt = observableInt;
                                q0Var = q0Var;
                                z4 = z4;
                                dimension = dimension;
                                i6 = i6;
                                i8 = i8;
                                oVar = oVar;
                                k0Var = k0Var;
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = z2111119;
                                z7 = z12;
                                fVar = fVar;
                                z2 = z15;
                                str = str;
                                z5 = z5;
                                z8 = z8;
                                gVar = gVar3;
                            } else {
                                gVar = gVar3;
                            }
                        } else {
                            z15 = z15;
                            gVar = null;
                        }
                        n0Var = n0VarS3;
                        i7 = i18;
                        z3 = false;
                        z7 = z12;
                        z2 = z15;
                    } else {
                        z6 = z14;
                        observableInt = null;
                    }
                    if ((j12 & 1572864) != 0) {
                        i4 = i20;
                        if (s0Var != null) {
                            in.swiggy.android.feature.collection.q0 q0Var18 = s0Var.F;
                            in.swiggy.android.discovery.viewmodels.o oVarA19 = s0Var.a4();
                            q0Var2 = q0Var18;
                            fVar2 = (in.swiggy.android.imCart.crouton.f) s0Var.n.getF87262a();
                            oVar3 = oVarA19;
                        } else {
                            oVar3 = null;
                            fVar2 = null;
                            q0Var2 = null;
                        }
                        i2 = i19;
                        if (oVar3 != null) {
                            boolean z1114 = oVar3.f43282g;
                            oVar2 = oVar3;
                            q0Var = q0Var2;
                            fVar = fVar2;
                            z = z1114;
                        } else {
                            oVar2 = oVar3;
                            q0Var = q0Var2;
                            fVar = fVar2;
                        }
                        if ((j12 & 1576968) != 0) {
                            if (s0Var != null) {
                                k0VarX3 = s0Var.X3();
                            } else {
                                k0VarX3 = null;
                            }
                            if ((j12 & j5) != 0) {
                                oVar = oVar2;
                                if (k0VarX3 != null) {
                                    observableBoolean4 = k0VarX3.k2;
                                } else {
                                    observableBoolean4 = null;
                                }
                                z4 = z13;
                                R(3, observableBoolean4);
                                if (observableBoolean4 != null) {
                                }
                                j14 = j12 & 1576960;
                                if (j14 != 0) {
                                    z5 = z16;
                                    if (k0VarX3 != null) {
                                        observableBoolean3 = k0VarX3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    k0Var = k0VarX3;
                                    R(12, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z17 = observableBoolean3.b;
                                    } else {
                                        z17 = false;
                                    }
                                    if (j14 != 0) {
                                        if (z17) {
                                            j16 = 67108864;
                                        } else {
                                            j16 = 33554432;
                                        }
                                        j15 = j12 | j16;
                                    } else {
                                        j15 = j12;
                                    }
                                    if (z17) {
                                        i21 = -1;
                                    } else {
                                        i21 = -2;
                                    }
                                    i3 = i21;
                                    j13 = j15;
                                } else {
                                    k0Var = k0VarX3;
                                    z5 = z16;
                                    j13 = j12;
                                    i3 = 0;
                                }
                            } else {
                                oVar = oVar2;
                                z4 = z13;
                            }
                            j14 = j12 & 1576960;
                            if (j14 != 0) {
                                z5 = z16;
                                if (k0VarX3 != null) {
                                    observableBoolean3 = k0VarX3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                k0Var = k0VarX3;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z17 = observableBoolean3.b;
                                } else {
                                    z17 = false;
                                }
                                if (j14 != 0) {
                                    if (z17) {
                                        j16 = 67108864;
                                    } else {
                                        j16 = 33554432;
                                    }
                                    j15 = j12 | j16;
                                } else {
                                    j15 = j12;
                                }
                                if (z17) {
                                    i21 = -1;
                                } else {
                                    i21 = -2;
                                }
                                i3 = i21;
                                j13 = j15;
                            } else {
                                k0Var = k0VarX3;
                                z5 = z16;
                                j13 = j12;
                                i3 = 0;
                            }
                        } else {
                            q0Var = q0Var;
                            oVar = oVar2;
                            z4 = z13;
                            k0Var = null;
                            j13 = j12;
                            i3 = 0;
                            z5 = false;
                        }
                        if ((j13 & j3) != 0) {
                            j6 = j13;
                            if (s0Var != null) {
                                observableBoolean2 = s0Var.q;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j6 & 1835008) != 0) {
                                if (s0Var != null) {
                                    nVar = s0Var.f48155f;
                                } else {
                                    nVar = null;
                                }
                                if ((j6 & 1572864) != 0) {
                                    gVar2 = null;
                                } else {
                                    gVar2 = null;
                                }
                                if (nVar != null) {
                                    observableBoolean = nVar.f42341e;
                                } else {
                                    observableBoolean = null;
                                }
                                gVar3 = gVar2;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z21111110 = observableBoolean.b;
                                    i9 = i9;
                                    i10 = i10;
                                    z = z;
                                    i2 = i2;
                                    i3 = i3;
                                    i5 = i5;
                                    observableInt = observableInt;
                                    q0Var = q0Var;
                                    z4 = z4;
                                    dimension = dimension;
                                    i6 = i6;
                                    i8 = i8;
                                    oVar = oVar;
                                    k0Var = k0Var;
                                    n0Var = n0VarS3;
                                    i7 = i18;
                                    z3 = z21111110;
                                    z7 = z12;
                                    fVar = fVar;
                                    z2 = z15;
                                    str = str;
                                    z5 = z5;
                                    z8 = z8;
                                    gVar = gVar3;
                                } else {
                                    gVar = gVar3;
                                }
                            } else {
                                z15 = z15;
                                gVar = null;
                            }
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = false;
                            z7 = z12;
                            z2 = z15;
                        } else {
                            j6 = j13;
                        }
                        if ((j6 & 1835008) != 0) {
                            if (s0Var != null) {
                                nVar = s0Var.f48155f;
                            } else {
                                nVar = null;
                            }
                            if ((j6 & 1572864) != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = null;
                            }
                            if (nVar != null) {
                                observableBoolean = nVar.f42341e;
                            } else {
                                observableBoolean = null;
                            }
                            gVar3 = gVar2;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z21111111 = observableBoolean.b;
                                i9 = i9;
                                i10 = i10;
                                z = z;
                                i2 = i2;
                                i3 = i3;
                                i5 = i5;
                                observableInt = observableInt;
                                q0Var = q0Var;
                                z4 = z4;
                                dimension = dimension;
                                i6 = i6;
                                i8 = i8;
                                oVar = oVar;
                                k0Var = k0Var;
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = z21111111;
                                z7 = z12;
                                fVar = fVar;
                                z2 = z15;
                                str = str;
                                z5 = z5;
                                z8 = z8;
                                gVar = gVar3;
                            } else {
                                gVar = gVar3;
                            }
                        } else {
                            z15 = z15;
                            gVar = null;
                        }
                        n0Var = n0VarS3;
                        i7 = i18;
                        z3 = false;
                        z7 = z12;
                        z2 = z15;
                    } else {
                        i4 = i20;
                        i2 = i19;
                        q0Var = null;
                        oVar2 = null;
                        fVar = null;
                    }
                    z = false;
                    if ((j12 & 1576968) != 0) {
                        if (s0Var != null) {
                            k0VarX3 = s0Var.X3();
                        } else {
                            k0VarX3 = null;
                        }
                        if ((j12 & j5) != 0) {
                            oVar = oVar2;
                            if (k0VarX3 != null) {
                                observableBoolean4 = k0VarX3.k2;
                            } else {
                                observableBoolean4 = null;
                            }
                            z4 = z13;
                            R(3, observableBoolean4);
                            if (observableBoolean4 != null) {
                            }
                            j14 = j12 & 1576960;
                            if (j14 != 0) {
                                z5 = z16;
                                if (k0VarX3 != null) {
                                    observableBoolean3 = k0VarX3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                k0Var = k0VarX3;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z17 = observableBoolean3.b;
                                } else {
                                    z17 = false;
                                }
                                if (j14 != 0) {
                                    if (z17) {
                                        j16 = 67108864;
                                    } else {
                                        j16 = 33554432;
                                    }
                                    j15 = j12 | j16;
                                } else {
                                    j15 = j12;
                                }
                                if (z17) {
                                    i21 = -1;
                                } else {
                                    i21 = -2;
                                }
                                i3 = i21;
                                j13 = j15;
                            } else {
                                k0Var = k0VarX3;
                                z5 = z16;
                                j13 = j12;
                                i3 = 0;
                            }
                        } else {
                            oVar = oVar2;
                            z4 = z13;
                        }
                        j14 = j12 & 1576960;
                        if (j14 != 0) {
                            z5 = z16;
                            if (k0VarX3 != null) {
                                observableBoolean3 = k0VarX3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            k0Var = k0VarX3;
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z17 = observableBoolean3.b;
                            } else {
                                z17 = false;
                            }
                            if (j14 != 0) {
                                if (z17) {
                                    j16 = 67108864;
                                } else {
                                    j16 = 33554432;
                                }
                                j15 = j12 | j16;
                            } else {
                                j15 = j12;
                            }
                            if (z17) {
                                i21 = -1;
                            } else {
                                i21 = -2;
                            }
                            i3 = i21;
                            j13 = j15;
                        } else {
                            k0Var = k0VarX3;
                            z5 = z16;
                            j13 = j12;
                            i3 = 0;
                        }
                    } else {
                        q0Var = q0Var;
                        oVar = oVar2;
                        z4 = z13;
                        k0Var = null;
                        j13 = j12;
                        i3 = 0;
                        z5 = false;
                    }
                    if ((j13 & j3) != 0) {
                        j6 = j13;
                        if (s0Var != null) {
                            observableBoolean2 = s0Var.q;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(15, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j6 & 1835008) != 0) {
                            if (s0Var != null) {
                                nVar = s0Var.f48155f;
                            } else {
                                nVar = null;
                            }
                            if ((j6 & 1572864) != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = null;
                            }
                            if (nVar != null) {
                                observableBoolean = nVar.f42341e;
                            } else {
                                observableBoolean = null;
                            }
                            gVar3 = gVar2;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z21111112 = observableBoolean.b;
                                i9 = i9;
                                i10 = i10;
                                z = z;
                                i2 = i2;
                                i3 = i3;
                                i5 = i5;
                                observableInt = observableInt;
                                q0Var = q0Var;
                                z4 = z4;
                                dimension = dimension;
                                i6 = i6;
                                i8 = i8;
                                oVar = oVar;
                                k0Var = k0Var;
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = z21111112;
                                z7 = z12;
                                fVar = fVar;
                                z2 = z15;
                                str = str;
                                z5 = z5;
                                z8 = z8;
                                gVar = gVar3;
                            } else {
                                gVar = gVar3;
                            }
                        } else {
                            z15 = z15;
                            gVar = null;
                        }
                        n0Var = n0VarS3;
                        i7 = i18;
                        z3 = false;
                        z7 = z12;
                        z2 = z15;
                    } else {
                        j6 = j13;
                    }
                    if ((j6 & 1835008) != 0) {
                        if (s0Var != null) {
                            nVar = s0Var.f48155f;
                        } else {
                            nVar = null;
                        }
                        if ((j6 & 1572864) != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = null;
                        }
                        if (nVar != null) {
                            observableBoolean = nVar.f42341e;
                        } else {
                            observableBoolean = null;
                        }
                        gVar3 = gVar2;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z21111113 = observableBoolean.b;
                            i9 = i9;
                            i10 = i10;
                            z = z;
                            i2 = i2;
                            i3 = i3;
                            i5 = i5;
                            observableInt = observableInt;
                            q0Var = q0Var;
                            z4 = z4;
                            dimension = dimension;
                            i6 = i6;
                            i8 = i8;
                            oVar = oVar;
                            k0Var = k0Var;
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = z21111113;
                            z7 = z12;
                            fVar = fVar;
                            z2 = z15;
                            str = str;
                            z5 = z5;
                            z8 = z8;
                            gVar = gVar3;
                        } else {
                            gVar = gVar3;
                        }
                    } else {
                        z15 = z15;
                        gVar = null;
                    }
                    n0Var = n0VarS3;
                    i7 = i18;
                    z3 = false;
                    z7 = z12;
                    z2 = z15;
                } else {
                    j12 = j2;
                    n0VarS3 = null;
                    z14 = false;
                }
                if ((j12 & 1574912) != 0) {
                    if (s0Var != null) {
                        observableInt = s0Var.y;
                    } else {
                        observableInt = null;
                    }
                    z6 = z14;
                    R(11, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j12 & 1572864) != 0) {
                        i4 = i20;
                        if (s0Var != null) {
                            in.swiggy.android.feature.collection.q0 q0Var19 = s0Var.F;
                            in.swiggy.android.discovery.viewmodels.o oVarA110 = s0Var.a4();
                            q0Var2 = q0Var19;
                            fVar2 = (in.swiggy.android.imCart.crouton.f) s0Var.n.getF87262a();
                            oVar3 = oVarA110;
                        } else {
                            oVar3 = null;
                            fVar2 = null;
                            q0Var2 = null;
                        }
                        i2 = i19;
                        if (oVar3 != null) {
                            boolean z1115 = oVar3.f43282g;
                            oVar2 = oVar3;
                            q0Var = q0Var2;
                            fVar = fVar2;
                            z = z1115;
                        } else {
                            oVar2 = oVar3;
                            q0Var = q0Var2;
                            fVar = fVar2;
                        }
                        if ((j12 & 1576968) != 0) {
                            if (s0Var != null) {
                                k0VarX3 = s0Var.X3();
                            } else {
                                k0VarX3 = null;
                            }
                            if ((j12 & j5) != 0) {
                                oVar = oVar2;
                                if (k0VarX3 != null) {
                                    observableBoolean4 = k0VarX3.k2;
                                } else {
                                    observableBoolean4 = null;
                                }
                                z4 = z13;
                                R(3, observableBoolean4);
                                if (observableBoolean4 != null) {
                                }
                                j14 = j12 & 1576960;
                                if (j14 != 0) {
                                    z5 = z16;
                                    if (k0VarX3 != null) {
                                        observableBoolean3 = k0VarX3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    k0Var = k0VarX3;
                                    R(12, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z17 = observableBoolean3.b;
                                    } else {
                                        z17 = false;
                                    }
                                    if (j14 != 0) {
                                        if (z17) {
                                            j16 = 67108864;
                                        } else {
                                            j16 = 33554432;
                                        }
                                        j15 = j12 | j16;
                                    } else {
                                        j15 = j12;
                                    }
                                    if (z17) {
                                        i21 = -1;
                                    } else {
                                        i21 = -2;
                                    }
                                    i3 = i21;
                                    j13 = j15;
                                } else {
                                    k0Var = k0VarX3;
                                    z5 = z16;
                                    j13 = j12;
                                    i3 = 0;
                                }
                            } else {
                                oVar = oVar2;
                                z4 = z13;
                            }
                            j14 = j12 & 1576960;
                            if (j14 != 0) {
                                z5 = z16;
                                if (k0VarX3 != null) {
                                    observableBoolean3 = k0VarX3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                k0Var = k0VarX3;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z17 = observableBoolean3.b;
                                } else {
                                    z17 = false;
                                }
                                if (j14 != 0) {
                                    if (z17) {
                                        j16 = 67108864;
                                    } else {
                                        j16 = 33554432;
                                    }
                                    j15 = j12 | j16;
                                } else {
                                    j15 = j12;
                                }
                                if (z17) {
                                    i21 = -1;
                                } else {
                                    i21 = -2;
                                }
                                i3 = i21;
                                j13 = j15;
                            } else {
                                k0Var = k0VarX3;
                                z5 = z16;
                                j13 = j12;
                                i3 = 0;
                            }
                        } else {
                            q0Var = q0Var;
                            oVar = oVar2;
                            z4 = z13;
                            k0Var = null;
                            j13 = j12;
                            i3 = 0;
                            z5 = false;
                        }
                        if ((j13 & j3) != 0) {
                            j6 = j13;
                            if (s0Var != null) {
                                observableBoolean2 = s0Var.q;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j6 & 1835008) != 0) {
                                if (s0Var != null) {
                                    nVar = s0Var.f48155f;
                                } else {
                                    nVar = null;
                                }
                                if ((j6 & 1572864) != 0) {
                                    gVar2 = null;
                                } else {
                                    gVar2 = null;
                                }
                                if (nVar != null) {
                                    observableBoolean = nVar.f42341e;
                                } else {
                                    observableBoolean = null;
                                }
                                gVar3 = gVar2;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z21111114 = observableBoolean.b;
                                    i9 = i9;
                                    i10 = i10;
                                    z = z;
                                    i2 = i2;
                                    i3 = i3;
                                    i5 = i5;
                                    observableInt = observableInt;
                                    q0Var = q0Var;
                                    z4 = z4;
                                    dimension = dimension;
                                    i6 = i6;
                                    i8 = i8;
                                    oVar = oVar;
                                    k0Var = k0Var;
                                    n0Var = n0VarS3;
                                    i7 = i18;
                                    z3 = z21111114;
                                    z7 = z12;
                                    fVar = fVar;
                                    z2 = z15;
                                    str = str;
                                    z5 = z5;
                                    z8 = z8;
                                    gVar = gVar3;
                                } else {
                                    gVar = gVar3;
                                }
                            } else {
                                z15 = z15;
                                gVar = null;
                            }
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = false;
                            z7 = z12;
                            z2 = z15;
                        } else {
                            j6 = j13;
                        }
                        if ((j6 & 1835008) != 0) {
                            if (s0Var != null) {
                                nVar = s0Var.f48155f;
                            } else {
                                nVar = null;
                            }
                            if ((j6 & 1572864) != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = null;
                            }
                            if (nVar != null) {
                                observableBoolean = nVar.f42341e;
                            } else {
                                observableBoolean = null;
                            }
                            gVar3 = gVar2;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z21111115 = observableBoolean.b;
                                i9 = i9;
                                i10 = i10;
                                z = z;
                                i2 = i2;
                                i3 = i3;
                                i5 = i5;
                                observableInt = observableInt;
                                q0Var = q0Var;
                                z4 = z4;
                                dimension = dimension;
                                i6 = i6;
                                i8 = i8;
                                oVar = oVar;
                                k0Var = k0Var;
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = z21111115;
                                z7 = z12;
                                fVar = fVar;
                                z2 = z15;
                                str = str;
                                z5 = z5;
                                z8 = z8;
                                gVar = gVar3;
                            } else {
                                gVar = gVar3;
                            }
                        } else {
                            z15 = z15;
                            gVar = null;
                        }
                        n0Var = n0VarS3;
                        i7 = i18;
                        z3 = false;
                        z7 = z12;
                        z2 = z15;
                    } else {
                        i4 = i20;
                        i2 = i19;
                        q0Var = null;
                        oVar2 = null;
                        fVar = null;
                    }
                    z = false;
                    if ((j12 & 1576968) != 0) {
                        if (s0Var != null) {
                            k0VarX3 = s0Var.X3();
                        } else {
                            k0VarX3 = null;
                        }
                        if ((j12 & j5) != 0) {
                            oVar = oVar2;
                            if (k0VarX3 != null) {
                                observableBoolean4 = k0VarX3.k2;
                            } else {
                                observableBoolean4 = null;
                            }
                            z4 = z13;
                            R(3, observableBoolean4);
                            if (observableBoolean4 != null) {
                            }
                            j14 = j12 & 1576960;
                            if (j14 != 0) {
                                z5 = z16;
                                if (k0VarX3 != null) {
                                    observableBoolean3 = k0VarX3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                k0Var = k0VarX3;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z17 = observableBoolean3.b;
                                } else {
                                    z17 = false;
                                }
                                if (j14 != 0) {
                                    if (z17) {
                                        j16 = 67108864;
                                    } else {
                                        j16 = 33554432;
                                    }
                                    j15 = j12 | j16;
                                } else {
                                    j15 = j12;
                                }
                                if (z17) {
                                    i21 = -1;
                                } else {
                                    i21 = -2;
                                }
                                i3 = i21;
                                j13 = j15;
                            } else {
                                k0Var = k0VarX3;
                                z5 = z16;
                                j13 = j12;
                                i3 = 0;
                            }
                        } else {
                            oVar = oVar2;
                            z4 = z13;
                        }
                        j14 = j12 & 1576960;
                        if (j14 != 0) {
                            z5 = z16;
                            if (k0VarX3 != null) {
                                observableBoolean3 = k0VarX3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            k0Var = k0VarX3;
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z17 = observableBoolean3.b;
                            } else {
                                z17 = false;
                            }
                            if (j14 != 0) {
                                if (z17) {
                                    j16 = 67108864;
                                } else {
                                    j16 = 33554432;
                                }
                                j15 = j12 | j16;
                            } else {
                                j15 = j12;
                            }
                            if (z17) {
                                i21 = -1;
                            } else {
                                i21 = -2;
                            }
                            i3 = i21;
                            j13 = j15;
                        } else {
                            k0Var = k0VarX3;
                            z5 = z16;
                            j13 = j12;
                            i3 = 0;
                        }
                    } else {
                        q0Var = q0Var;
                        oVar = oVar2;
                        z4 = z13;
                        k0Var = null;
                        j13 = j12;
                        i3 = 0;
                        z5 = false;
                    }
                    if ((j13 & j3) != 0) {
                        j6 = j13;
                        if (s0Var != null) {
                            observableBoolean2 = s0Var.q;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(15, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j6 & 1835008) != 0) {
                            if (s0Var != null) {
                                nVar = s0Var.f48155f;
                            } else {
                                nVar = null;
                            }
                            if ((j6 & 1572864) != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = null;
                            }
                            if (nVar != null) {
                                observableBoolean = nVar.f42341e;
                            } else {
                                observableBoolean = null;
                            }
                            gVar3 = gVar2;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z21111116 = observableBoolean.b;
                                i9 = i9;
                                i10 = i10;
                                z = z;
                                i2 = i2;
                                i3 = i3;
                                i5 = i5;
                                observableInt = observableInt;
                                q0Var = q0Var;
                                z4 = z4;
                                dimension = dimension;
                                i6 = i6;
                                i8 = i8;
                                oVar = oVar;
                                k0Var = k0Var;
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = z21111116;
                                z7 = z12;
                                fVar = fVar;
                                z2 = z15;
                                str = str;
                                z5 = z5;
                                z8 = z8;
                                gVar = gVar3;
                            } else {
                                gVar = gVar3;
                            }
                        } else {
                            z15 = z15;
                            gVar = null;
                        }
                        n0Var = n0VarS3;
                        i7 = i18;
                        z3 = false;
                        z7 = z12;
                        z2 = z15;
                    } else {
                        j6 = j13;
                    }
                    if ((j6 & 1835008) != 0) {
                        if (s0Var != null) {
                            nVar = s0Var.f48155f;
                        } else {
                            nVar = null;
                        }
                        if ((j6 & 1572864) != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = null;
                        }
                        if (nVar != null) {
                            observableBoolean = nVar.f42341e;
                        } else {
                            observableBoolean = null;
                        }
                        gVar3 = gVar2;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z21111117 = observableBoolean.b;
                            i9 = i9;
                            i10 = i10;
                            z = z;
                            i2 = i2;
                            i3 = i3;
                            i5 = i5;
                            observableInt = observableInt;
                            q0Var = q0Var;
                            z4 = z4;
                            dimension = dimension;
                            i6 = i6;
                            i8 = i8;
                            oVar = oVar;
                            k0Var = k0Var;
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = z21111117;
                            z7 = z12;
                            fVar = fVar;
                            z2 = z15;
                            str = str;
                            z5 = z5;
                            z8 = z8;
                            gVar = gVar3;
                        } else {
                            gVar = gVar3;
                        }
                    } else {
                        z15 = z15;
                        gVar = null;
                    }
                    n0Var = n0VarS3;
                    i7 = i18;
                    z3 = false;
                    z7 = z12;
                    z2 = z15;
                } else {
                    z6 = z14;
                    observableInt = null;
                }
                if ((j12 & 1572864) != 0) {
                    i4 = i20;
                    if (s0Var != null) {
                        in.swiggy.android.feature.collection.q0 q0Var110 = s0Var.F;
                        in.swiggy.android.discovery.viewmodels.o oVarA111 = s0Var.a4();
                        q0Var2 = q0Var110;
                        fVar2 = (in.swiggy.android.imCart.crouton.f) s0Var.n.getF87262a();
                        oVar3 = oVarA111;
                    } else {
                        oVar3 = null;
                        fVar2 = null;
                        q0Var2 = null;
                    }
                    i2 = i19;
                    if (oVar3 != null) {
                        boolean z1116 = oVar3.f43282g;
                        oVar2 = oVar3;
                        q0Var = q0Var2;
                        fVar = fVar2;
                        z = z1116;
                    } else {
                        oVar2 = oVar3;
                        q0Var = q0Var2;
                        fVar = fVar2;
                    }
                    if ((j12 & 1576968) != 0) {
                        if (s0Var != null) {
                            k0VarX3 = s0Var.X3();
                        } else {
                            k0VarX3 = null;
                        }
                        if ((j12 & j5) != 0) {
                            oVar = oVar2;
                            if (k0VarX3 != null) {
                                observableBoolean4 = k0VarX3.k2;
                            } else {
                                observableBoolean4 = null;
                            }
                            z4 = z13;
                            R(3, observableBoolean4);
                            if (observableBoolean4 != null) {
                            }
                            j14 = j12 & 1576960;
                            if (j14 != 0) {
                                z5 = z16;
                                if (k0VarX3 != null) {
                                    observableBoolean3 = k0VarX3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                k0Var = k0VarX3;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z17 = observableBoolean3.b;
                                } else {
                                    z17 = false;
                                }
                                if (j14 != 0) {
                                    if (z17) {
                                        j16 = 67108864;
                                    } else {
                                        j16 = 33554432;
                                    }
                                    j15 = j12 | j16;
                                } else {
                                    j15 = j12;
                                }
                                if (z17) {
                                    i21 = -1;
                                } else {
                                    i21 = -2;
                                }
                                i3 = i21;
                                j13 = j15;
                            } else {
                                k0Var = k0VarX3;
                                z5 = z16;
                                j13 = j12;
                                i3 = 0;
                            }
                        } else {
                            oVar = oVar2;
                            z4 = z13;
                        }
                        j14 = j12 & 1576960;
                        if (j14 != 0) {
                            z5 = z16;
                            if (k0VarX3 != null) {
                                observableBoolean3 = k0VarX3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            k0Var = k0VarX3;
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z17 = observableBoolean3.b;
                            } else {
                                z17 = false;
                            }
                            if (j14 != 0) {
                                if (z17) {
                                    j16 = 67108864;
                                } else {
                                    j16 = 33554432;
                                }
                                j15 = j12 | j16;
                            } else {
                                j15 = j12;
                            }
                            if (z17) {
                                i21 = -1;
                            } else {
                                i21 = -2;
                            }
                            i3 = i21;
                            j13 = j15;
                        } else {
                            k0Var = k0VarX3;
                            z5 = z16;
                            j13 = j12;
                            i3 = 0;
                        }
                    } else {
                        q0Var = q0Var;
                        oVar = oVar2;
                        z4 = z13;
                        k0Var = null;
                        j13 = j12;
                        i3 = 0;
                        z5 = false;
                    }
                    if ((j13 & j3) != 0) {
                        j6 = j13;
                        if (s0Var != null) {
                            observableBoolean2 = s0Var.q;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(15, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j6 & 1835008) != 0) {
                            if (s0Var != null) {
                                nVar = s0Var.f48155f;
                            } else {
                                nVar = null;
                            }
                            if ((j6 & 1572864) != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = null;
                            }
                            if (nVar != null) {
                                observableBoolean = nVar.f42341e;
                            } else {
                                observableBoolean = null;
                            }
                            gVar3 = gVar2;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z21111118 = observableBoolean.b;
                                i9 = i9;
                                i10 = i10;
                                z = z;
                                i2 = i2;
                                i3 = i3;
                                i5 = i5;
                                observableInt = observableInt;
                                q0Var = q0Var;
                                z4 = z4;
                                dimension = dimension;
                                i6 = i6;
                                i8 = i8;
                                oVar = oVar;
                                k0Var = k0Var;
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = z21111118;
                                z7 = z12;
                                fVar = fVar;
                                z2 = z15;
                                str = str;
                                z5 = z5;
                                z8 = z8;
                                gVar = gVar3;
                            } else {
                                gVar = gVar3;
                            }
                        } else {
                            z15 = z15;
                            gVar = null;
                        }
                        n0Var = n0VarS3;
                        i7 = i18;
                        z3 = false;
                        z7 = z12;
                        z2 = z15;
                    } else {
                        j6 = j13;
                    }
                    if ((j6 & 1835008) != 0) {
                        if (s0Var != null) {
                            nVar = s0Var.f48155f;
                        } else {
                            nVar = null;
                        }
                        if ((j6 & 1572864) != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = null;
                        }
                        if (nVar != null) {
                            observableBoolean = nVar.f42341e;
                        } else {
                            observableBoolean = null;
                        }
                        gVar3 = gVar2;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z21111119 = observableBoolean.b;
                            i9 = i9;
                            i10 = i10;
                            z = z;
                            i2 = i2;
                            i3 = i3;
                            i5 = i5;
                            observableInt = observableInt;
                            q0Var = q0Var;
                            z4 = z4;
                            dimension = dimension;
                            i6 = i6;
                            i8 = i8;
                            oVar = oVar;
                            k0Var = k0Var;
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = z21111119;
                            z7 = z12;
                            fVar = fVar;
                            z2 = z15;
                            str = str;
                            z5 = z5;
                            z8 = z8;
                            gVar = gVar3;
                        } else {
                            gVar = gVar3;
                        }
                    } else {
                        z15 = z15;
                        gVar = null;
                    }
                    n0Var = n0VarS3;
                    i7 = i18;
                    z3 = false;
                    z7 = z12;
                    z2 = z15;
                } else {
                    i4 = i20;
                    i2 = i19;
                    q0Var = null;
                    oVar2 = null;
                    fVar = null;
                }
                z = false;
                if ((j12 & 1576968) != 0) {
                    if (s0Var != null) {
                        k0VarX3 = s0Var.X3();
                    } else {
                        k0VarX3 = null;
                    }
                    if ((j12 & j5) != 0) {
                        oVar = oVar2;
                        if (k0VarX3 != null) {
                            observableBoolean4 = k0VarX3.k2;
                        } else {
                            observableBoolean4 = null;
                        }
                        z4 = z13;
                        R(3, observableBoolean4);
                        if (observableBoolean4 != null) {
                        }
                        j14 = j12 & 1576960;
                        if (j14 != 0) {
                            z5 = z16;
                            if (k0VarX3 != null) {
                                observableBoolean3 = k0VarX3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            k0Var = k0VarX3;
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z17 = observableBoolean3.b;
                            } else {
                                z17 = false;
                            }
                            if (j14 != 0) {
                                if (z17) {
                                    j16 = 67108864;
                                } else {
                                    j16 = 33554432;
                                }
                                j15 = j12 | j16;
                            } else {
                                j15 = j12;
                            }
                            if (z17) {
                                i21 = -1;
                            } else {
                                i21 = -2;
                            }
                            i3 = i21;
                            j13 = j15;
                        } else {
                            k0Var = k0VarX3;
                            z5 = z16;
                            j13 = j12;
                            i3 = 0;
                        }
                    } else {
                        oVar = oVar2;
                        z4 = z13;
                    }
                    j14 = j12 & 1576960;
                    if (j14 != 0) {
                        z5 = z16;
                        if (k0VarX3 != null) {
                            observableBoolean3 = k0VarX3.L;
                        } else {
                            observableBoolean3 = null;
                        }
                        k0Var = k0VarX3;
                        R(12, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z17 = observableBoolean3.b;
                        } else {
                            z17 = false;
                        }
                        if (j14 != 0) {
                            if (z17) {
                                j16 = 67108864;
                            } else {
                                j16 = 33554432;
                            }
                            j15 = j12 | j16;
                        } else {
                            j15 = j12;
                        }
                        if (z17) {
                            i21 = -1;
                        } else {
                            i21 = -2;
                        }
                        i3 = i21;
                        j13 = j15;
                    } else {
                        k0Var = k0VarX3;
                        z5 = z16;
                        j13 = j12;
                        i3 = 0;
                    }
                } else {
                    q0Var = q0Var;
                    oVar = oVar2;
                    z4 = z13;
                    k0Var = null;
                    j13 = j12;
                    i3 = 0;
                    z5 = false;
                }
                if ((j13 & j3) != 0) {
                    j6 = j13;
                    if (s0Var != null) {
                        observableBoolean2 = s0Var.q;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(15, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j6 & 1835008) != 0) {
                        if (s0Var != null) {
                            nVar = s0Var.f48155f;
                        } else {
                            nVar = null;
                        }
                        if ((j6 & 1572864) != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = null;
                        }
                        if (nVar != null) {
                            observableBoolean = nVar.f42341e;
                        } else {
                            observableBoolean = null;
                        }
                        gVar3 = gVar2;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z211111110 = observableBoolean.b;
                            i9 = i9;
                            i10 = i10;
                            z = z;
                            i2 = i2;
                            i3 = i3;
                            i5 = i5;
                            observableInt = observableInt;
                            q0Var = q0Var;
                            z4 = z4;
                            dimension = dimension;
                            i6 = i6;
                            i8 = i8;
                            oVar = oVar;
                            k0Var = k0Var;
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = z211111110;
                            z7 = z12;
                            fVar = fVar;
                            z2 = z15;
                            str = str;
                            z5 = z5;
                            z8 = z8;
                            gVar = gVar3;
                        } else {
                            gVar = gVar3;
                        }
                    } else {
                        z15 = z15;
                        gVar = null;
                    }
                    n0Var = n0VarS3;
                    i7 = i18;
                    z3 = false;
                    z7 = z12;
                    z2 = z15;
                } else {
                    j6 = j13;
                }
                if ((j6 & 1835008) != 0) {
                    if (s0Var != null) {
                        nVar = s0Var.f48155f;
                    } else {
                        nVar = null;
                    }
                    if ((j6 & 1572864) != 0) {
                        gVar2 = null;
                    } else {
                        gVar2 = null;
                    }
                    if (nVar != null) {
                        observableBoolean = nVar.f42341e;
                    } else {
                        observableBoolean = null;
                    }
                    gVar3 = gVar2;
                    R(18, observableBoolean);
                    if (observableBoolean != null) {
                        boolean z211111111 = observableBoolean.b;
                        i9 = i9;
                        i10 = i10;
                        z = z;
                        i2 = i2;
                        i3 = i3;
                        i5 = i5;
                        observableInt = observableInt;
                        q0Var = q0Var;
                        z4 = z4;
                        dimension = dimension;
                        i6 = i6;
                        i8 = i8;
                        oVar = oVar;
                        k0Var = k0Var;
                        n0Var = n0VarS3;
                        i7 = i18;
                        z3 = z211111111;
                        z7 = z12;
                        fVar = fVar;
                        z2 = z15;
                        str = str;
                        z5 = z5;
                        z8 = z8;
                        gVar = gVar3;
                    } else {
                        gVar = gVar3;
                    }
                } else {
                    z15 = z15;
                    gVar = null;
                }
                n0Var = n0VarS3;
                i7 = i18;
                z3 = false;
                z7 = z12;
                z2 = z15;
            } else {
                j5 = 1572872;
                str = null;
                i5 = 0;
                i6 = 0;
                i8 = 0;
            }
            if ((j2 & 1572928) == 0) {
                z13 = false;
            } else {
                if (s0Var != null) {
                    observableBoolean8 = s0Var.r;
                } else {
                    observableBoolean8 = null;
                }
                R(6, observableBoolean8);
                if (observableBoolean8 != null) {
                    z13 = observableBoolean8.b;
                } else {
                    z13 = false;
                }
            }
            j10 = j2 & 1572992;
            if (j10 != 0) {
                if (s0Var != null) {
                    observableBoolean7 = s0Var.C;
                } else {
                    observableBoolean7 = null;
                }
                R(7, observableBoolean7);
                if (observableBoolean7 != null) {
                    z18 = observableBoolean7.b;
                } else {
                    z18 = false;
                }
                if (j10 != 0) {
                    if (z18) {
                        j17 = 17179869184L;
                    } else {
                        j17 = 8589934592L;
                    }
                    j2 |= j17;
                }
                Resources resources4 = this.w.getResources();
                if (z18) {
                    i22 = in.swiggy.android.searchresults.h.dimen_4dp;
                } else {
                    i22 = in.swiggy.android.commonapp.f.dimen_0dp;
                }
                dimension = resources4.getDimension(i22);
            } else {
                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            j11 = j2 & 1575936;
            if (j11 != 0) {
                if (s0Var != null) {
                    observableBoolean6 = s0Var.A;
                } else {
                    observableBoolean6 = null;
                }
                R(10, observableBoolean6);
                if (observableBoolean6 != null) {
                    z8 = observableBoolean6.b;
                } else {
                    z8 = false;
                }
                if (j11 != 0) {
                    if (z8) {
                        j2 |= 4194304;
                    } else {
                        j2 |= 2097152;
                    }
                }
            } else {
                z8 = false;
            }
            if ((j2 & 1573122) != 0) {
                if (s0Var != null) {
                    n0VarS3 = s0Var.S3();
                } else {
                    n0VarS3 = null;
                }
                if ((j2 & 1572866) != 0) {
                    if (n0VarS3 != null) {
                        observableBoolean5 = n0VarS3.f48080e;
                    } else {
                        observableBoolean5 = null;
                    }
                    j12 = j2;
                    R(1, observableBoolean5);
                    if (observableBoolean5 != null) {
                    }
                    if ((j12 & 1573120) == 0) {
                        if (n0VarS3 != null) {
                            observableInt3 = n0VarS3.v;
                        } else {
                            observableInt3 = null;
                        }
                        R(8, observableInt3);
                        if (observableInt3 != null) {
                        }
                    }
                    if ((j12 & 1574912) != 0) {
                        if (s0Var != null) {
                            observableInt = s0Var.y;
                        } else {
                            observableInt = null;
                        }
                        z6 = z14;
                        R(11, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j12 & 1572864) != 0) {
                            i4 = i20;
                            if (s0Var != null) {
                                in.swiggy.android.feature.collection.q0 q0Var111 = s0Var.F;
                                in.swiggy.android.discovery.viewmodels.o oVarA112 = s0Var.a4();
                                q0Var2 = q0Var111;
                                fVar2 = (in.swiggy.android.imCart.crouton.f) s0Var.n.getF87262a();
                                oVar3 = oVarA112;
                            } else {
                                oVar3 = null;
                                fVar2 = null;
                                q0Var2 = null;
                            }
                            i2 = i19;
                            if (oVar3 != null) {
                                boolean z1117 = oVar3.f43282g;
                                oVar2 = oVar3;
                                q0Var = q0Var2;
                                fVar = fVar2;
                                z = z1117;
                            } else {
                                oVar2 = oVar3;
                                q0Var = q0Var2;
                                fVar = fVar2;
                            }
                            if ((j12 & 1576968) != 0) {
                                if (s0Var != null) {
                                    k0VarX3 = s0Var.X3();
                                } else {
                                    k0VarX3 = null;
                                }
                                if ((j12 & j5) != 0) {
                                    oVar = oVar2;
                                    if (k0VarX3 != null) {
                                        observableBoolean4 = k0VarX3.k2;
                                    } else {
                                        observableBoolean4 = null;
                                    }
                                    z4 = z13;
                                    R(3, observableBoolean4);
                                    if (observableBoolean4 != null) {
                                    }
                                    j14 = j12 & 1576960;
                                    if (j14 != 0) {
                                        z5 = z16;
                                        if (k0VarX3 != null) {
                                            observableBoolean3 = k0VarX3.L;
                                        } else {
                                            observableBoolean3 = null;
                                        }
                                        k0Var = k0VarX3;
                                        R(12, observableBoolean3);
                                        if (observableBoolean3 != null) {
                                            z17 = observableBoolean3.b;
                                        } else {
                                            z17 = false;
                                        }
                                        if (j14 != 0) {
                                            if (z17) {
                                                j16 = 67108864;
                                            } else {
                                                j16 = 33554432;
                                            }
                                            j15 = j12 | j16;
                                        } else {
                                            j15 = j12;
                                        }
                                        if (z17) {
                                            i21 = -1;
                                        } else {
                                            i21 = -2;
                                        }
                                        i3 = i21;
                                        j13 = j15;
                                    } else {
                                        k0Var = k0VarX3;
                                        z5 = z16;
                                        j13 = j12;
                                        i3 = 0;
                                    }
                                } else {
                                    oVar = oVar2;
                                    z4 = z13;
                                }
                                j14 = j12 & 1576960;
                                if (j14 != 0) {
                                    z5 = z16;
                                    if (k0VarX3 != null) {
                                        observableBoolean3 = k0VarX3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    k0Var = k0VarX3;
                                    R(12, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z17 = observableBoolean3.b;
                                    } else {
                                        z17 = false;
                                    }
                                    if (j14 != 0) {
                                        if (z17) {
                                            j16 = 67108864;
                                        } else {
                                            j16 = 33554432;
                                        }
                                        j15 = j12 | j16;
                                    } else {
                                        j15 = j12;
                                    }
                                    if (z17) {
                                        i21 = -1;
                                    } else {
                                        i21 = -2;
                                    }
                                    i3 = i21;
                                    j13 = j15;
                                } else {
                                    k0Var = k0VarX3;
                                    z5 = z16;
                                    j13 = j12;
                                    i3 = 0;
                                }
                            } else {
                                q0Var = q0Var;
                                oVar = oVar2;
                                z4 = z13;
                                k0Var = null;
                                j13 = j12;
                                i3 = 0;
                                z5 = false;
                            }
                            if ((j13 & j3) != 0) {
                                j6 = j13;
                                if (s0Var != null) {
                                    observableBoolean2 = s0Var.q;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(15, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j6 & 1835008) != 0) {
                                    if (s0Var != null) {
                                        nVar = s0Var.f48155f;
                                    } else {
                                        nVar = null;
                                    }
                                    if ((j6 & 1572864) != 0) {
                                        gVar2 = null;
                                    } else {
                                        gVar2 = null;
                                    }
                                    if (nVar != null) {
                                        observableBoolean = nVar.f42341e;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    gVar3 = gVar2;
                                    R(18, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z211111112 = observableBoolean.b;
                                        i9 = i9;
                                        i10 = i10;
                                        z = z;
                                        i2 = i2;
                                        i3 = i3;
                                        i5 = i5;
                                        observableInt = observableInt;
                                        q0Var = q0Var;
                                        z4 = z4;
                                        dimension = dimension;
                                        i6 = i6;
                                        i8 = i8;
                                        oVar = oVar;
                                        k0Var = k0Var;
                                        n0Var = n0VarS3;
                                        i7 = i18;
                                        z3 = z211111112;
                                        z7 = z12;
                                        fVar = fVar;
                                        z2 = z15;
                                        str = str;
                                        z5 = z5;
                                        z8 = z8;
                                        gVar = gVar3;
                                    } else {
                                        gVar = gVar3;
                                    }
                                } else {
                                    z15 = z15;
                                    gVar = null;
                                }
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = false;
                                z7 = z12;
                                z2 = z15;
                            } else {
                                j6 = j13;
                            }
                            if ((j6 & 1835008) != 0) {
                                if (s0Var != null) {
                                    nVar = s0Var.f48155f;
                                } else {
                                    nVar = null;
                                }
                                if ((j6 & 1572864) != 0) {
                                    gVar2 = null;
                                } else {
                                    gVar2 = null;
                                }
                                if (nVar != null) {
                                    observableBoolean = nVar.f42341e;
                                } else {
                                    observableBoolean = null;
                                }
                                gVar3 = gVar2;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z211111113 = observableBoolean.b;
                                    i9 = i9;
                                    i10 = i10;
                                    z = z;
                                    i2 = i2;
                                    i3 = i3;
                                    i5 = i5;
                                    observableInt = observableInt;
                                    q0Var = q0Var;
                                    z4 = z4;
                                    dimension = dimension;
                                    i6 = i6;
                                    i8 = i8;
                                    oVar = oVar;
                                    k0Var = k0Var;
                                    n0Var = n0VarS3;
                                    i7 = i18;
                                    z3 = z211111113;
                                    z7 = z12;
                                    fVar = fVar;
                                    z2 = z15;
                                    str = str;
                                    z5 = z5;
                                    z8 = z8;
                                    gVar = gVar3;
                                } else {
                                    gVar = gVar3;
                                }
                            } else {
                                z15 = z15;
                                gVar = null;
                            }
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = false;
                            z7 = z12;
                            z2 = z15;
                        } else {
                            i4 = i20;
                            i2 = i19;
                            q0Var = null;
                            oVar2 = null;
                            fVar = null;
                        }
                        z = false;
                        if ((j12 & 1576968) != 0) {
                            if (s0Var != null) {
                                k0VarX3 = s0Var.X3();
                            } else {
                                k0VarX3 = null;
                            }
                            if ((j12 & j5) != 0) {
                                oVar = oVar2;
                                if (k0VarX3 != null) {
                                    observableBoolean4 = k0VarX3.k2;
                                } else {
                                    observableBoolean4 = null;
                                }
                                z4 = z13;
                                R(3, observableBoolean4);
                                if (observableBoolean4 != null) {
                                }
                                j14 = j12 & 1576960;
                                if (j14 != 0) {
                                    z5 = z16;
                                    if (k0VarX3 != null) {
                                        observableBoolean3 = k0VarX3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    k0Var = k0VarX3;
                                    R(12, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z17 = observableBoolean3.b;
                                    } else {
                                        z17 = false;
                                    }
                                    if (j14 != 0) {
                                        if (z17) {
                                            j16 = 67108864;
                                        } else {
                                            j16 = 33554432;
                                        }
                                        j15 = j12 | j16;
                                    } else {
                                        j15 = j12;
                                    }
                                    if (z17) {
                                        i21 = -1;
                                    } else {
                                        i21 = -2;
                                    }
                                    i3 = i21;
                                    j13 = j15;
                                } else {
                                    k0Var = k0VarX3;
                                    z5 = z16;
                                    j13 = j12;
                                    i3 = 0;
                                }
                            } else {
                                oVar = oVar2;
                                z4 = z13;
                            }
                            j14 = j12 & 1576960;
                            if (j14 != 0) {
                                z5 = z16;
                                if (k0VarX3 != null) {
                                    observableBoolean3 = k0VarX3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                k0Var = k0VarX3;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z17 = observableBoolean3.b;
                                } else {
                                    z17 = false;
                                }
                                if (j14 != 0) {
                                    if (z17) {
                                        j16 = 67108864;
                                    } else {
                                        j16 = 33554432;
                                    }
                                    j15 = j12 | j16;
                                } else {
                                    j15 = j12;
                                }
                                if (z17) {
                                    i21 = -1;
                                } else {
                                    i21 = -2;
                                }
                                i3 = i21;
                                j13 = j15;
                            } else {
                                k0Var = k0VarX3;
                                z5 = z16;
                                j13 = j12;
                                i3 = 0;
                            }
                        } else {
                            q0Var = q0Var;
                            oVar = oVar2;
                            z4 = z13;
                            k0Var = null;
                            j13 = j12;
                            i3 = 0;
                            z5 = false;
                        }
                        if ((j13 & j3) != 0) {
                            j6 = j13;
                            if (s0Var != null) {
                                observableBoolean2 = s0Var.q;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j6 & 1835008) != 0) {
                                if (s0Var != null) {
                                    nVar = s0Var.f48155f;
                                } else {
                                    nVar = null;
                                }
                                if ((j6 & 1572864) != 0) {
                                    gVar2 = null;
                                } else {
                                    gVar2 = null;
                                }
                                if (nVar != null) {
                                    observableBoolean = nVar.f42341e;
                                } else {
                                    observableBoolean = null;
                                }
                                gVar3 = gVar2;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z211111114 = observableBoolean.b;
                                    i9 = i9;
                                    i10 = i10;
                                    z = z;
                                    i2 = i2;
                                    i3 = i3;
                                    i5 = i5;
                                    observableInt = observableInt;
                                    q0Var = q0Var;
                                    z4 = z4;
                                    dimension = dimension;
                                    i6 = i6;
                                    i8 = i8;
                                    oVar = oVar;
                                    k0Var = k0Var;
                                    n0Var = n0VarS3;
                                    i7 = i18;
                                    z3 = z211111114;
                                    z7 = z12;
                                    fVar = fVar;
                                    z2 = z15;
                                    str = str;
                                    z5 = z5;
                                    z8 = z8;
                                    gVar = gVar3;
                                } else {
                                    gVar = gVar3;
                                }
                            } else {
                                z15 = z15;
                                gVar = null;
                            }
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = false;
                            z7 = z12;
                            z2 = z15;
                        } else {
                            j6 = j13;
                        }
                        if ((j6 & 1835008) != 0) {
                            if (s0Var != null) {
                                nVar = s0Var.f48155f;
                            } else {
                                nVar = null;
                            }
                            if ((j6 & 1572864) != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = null;
                            }
                            if (nVar != null) {
                                observableBoolean = nVar.f42341e;
                            } else {
                                observableBoolean = null;
                            }
                            gVar3 = gVar2;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z211111115 = observableBoolean.b;
                                i9 = i9;
                                i10 = i10;
                                z = z;
                                i2 = i2;
                                i3 = i3;
                                i5 = i5;
                                observableInt = observableInt;
                                q0Var = q0Var;
                                z4 = z4;
                                dimension = dimension;
                                i6 = i6;
                                i8 = i8;
                                oVar = oVar;
                                k0Var = k0Var;
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = z211111115;
                                z7 = z12;
                                fVar = fVar;
                                z2 = z15;
                                str = str;
                                z5 = z5;
                                z8 = z8;
                                gVar = gVar3;
                            } else {
                                gVar = gVar3;
                            }
                        } else {
                            z15 = z15;
                            gVar = null;
                        }
                        n0Var = n0VarS3;
                        i7 = i18;
                        z3 = false;
                        z7 = z12;
                        z2 = z15;
                    } else {
                        z6 = z14;
                        observableInt = null;
                    }
                    if ((j12 & 1572864) != 0) {
                        i4 = i20;
                        if (s0Var != null) {
                            in.swiggy.android.feature.collection.q0 q0Var112 = s0Var.F;
                            in.swiggy.android.discovery.viewmodels.o oVarA113 = s0Var.a4();
                            q0Var2 = q0Var112;
                            fVar2 = (in.swiggy.android.imCart.crouton.f) s0Var.n.getF87262a();
                            oVar3 = oVarA113;
                        } else {
                            oVar3 = null;
                            fVar2 = null;
                            q0Var2 = null;
                        }
                        i2 = i19;
                        if (oVar3 != null) {
                            boolean z1118 = oVar3.f43282g;
                            oVar2 = oVar3;
                            q0Var = q0Var2;
                            fVar = fVar2;
                            z = z1118;
                        } else {
                            oVar2 = oVar3;
                            q0Var = q0Var2;
                            fVar = fVar2;
                        }
                        if ((j12 & 1576968) != 0) {
                            if (s0Var != null) {
                                k0VarX3 = s0Var.X3();
                            } else {
                                k0VarX3 = null;
                            }
                            if ((j12 & j5) != 0) {
                                oVar = oVar2;
                                if (k0VarX3 != null) {
                                    observableBoolean4 = k0VarX3.k2;
                                } else {
                                    observableBoolean4 = null;
                                }
                                z4 = z13;
                                R(3, observableBoolean4);
                                if (observableBoolean4 != null) {
                                }
                                j14 = j12 & 1576960;
                                if (j14 != 0) {
                                    z5 = z16;
                                    if (k0VarX3 != null) {
                                        observableBoolean3 = k0VarX3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    k0Var = k0VarX3;
                                    R(12, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z17 = observableBoolean3.b;
                                    } else {
                                        z17 = false;
                                    }
                                    if (j14 != 0) {
                                        if (z17) {
                                            j16 = 67108864;
                                        } else {
                                            j16 = 33554432;
                                        }
                                        j15 = j12 | j16;
                                    } else {
                                        j15 = j12;
                                    }
                                    if (z17) {
                                        i21 = -1;
                                    } else {
                                        i21 = -2;
                                    }
                                    i3 = i21;
                                    j13 = j15;
                                } else {
                                    k0Var = k0VarX3;
                                    z5 = z16;
                                    j13 = j12;
                                    i3 = 0;
                                }
                            } else {
                                oVar = oVar2;
                                z4 = z13;
                            }
                            j14 = j12 & 1576960;
                            if (j14 != 0) {
                                z5 = z16;
                                if (k0VarX3 != null) {
                                    observableBoolean3 = k0VarX3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                k0Var = k0VarX3;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z17 = observableBoolean3.b;
                                } else {
                                    z17 = false;
                                }
                                if (j14 != 0) {
                                    if (z17) {
                                        j16 = 67108864;
                                    } else {
                                        j16 = 33554432;
                                    }
                                    j15 = j12 | j16;
                                } else {
                                    j15 = j12;
                                }
                                if (z17) {
                                    i21 = -1;
                                } else {
                                    i21 = -2;
                                }
                                i3 = i21;
                                j13 = j15;
                            } else {
                                k0Var = k0VarX3;
                                z5 = z16;
                                j13 = j12;
                                i3 = 0;
                            }
                        } else {
                            q0Var = q0Var;
                            oVar = oVar2;
                            z4 = z13;
                            k0Var = null;
                            j13 = j12;
                            i3 = 0;
                            z5 = false;
                        }
                        if ((j13 & j3) != 0) {
                            j6 = j13;
                            if (s0Var != null) {
                                observableBoolean2 = s0Var.q;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j6 & 1835008) != 0) {
                                if (s0Var != null) {
                                    nVar = s0Var.f48155f;
                                } else {
                                    nVar = null;
                                }
                                if ((j6 & 1572864) != 0) {
                                    gVar2 = null;
                                } else {
                                    gVar2 = null;
                                }
                                if (nVar != null) {
                                    observableBoolean = nVar.f42341e;
                                } else {
                                    observableBoolean = null;
                                }
                                gVar3 = gVar2;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z211111116 = observableBoolean.b;
                                    i9 = i9;
                                    i10 = i10;
                                    z = z;
                                    i2 = i2;
                                    i3 = i3;
                                    i5 = i5;
                                    observableInt = observableInt;
                                    q0Var = q0Var;
                                    z4 = z4;
                                    dimension = dimension;
                                    i6 = i6;
                                    i8 = i8;
                                    oVar = oVar;
                                    k0Var = k0Var;
                                    n0Var = n0VarS3;
                                    i7 = i18;
                                    z3 = z211111116;
                                    z7 = z12;
                                    fVar = fVar;
                                    z2 = z15;
                                    str = str;
                                    z5 = z5;
                                    z8 = z8;
                                    gVar = gVar3;
                                } else {
                                    gVar = gVar3;
                                }
                            } else {
                                z15 = z15;
                                gVar = null;
                            }
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = false;
                            z7 = z12;
                            z2 = z15;
                        } else {
                            j6 = j13;
                        }
                        if ((j6 & 1835008) != 0) {
                            if (s0Var != null) {
                                nVar = s0Var.f48155f;
                            } else {
                                nVar = null;
                            }
                            if ((j6 & 1572864) != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = null;
                            }
                            if (nVar != null) {
                                observableBoolean = nVar.f42341e;
                            } else {
                                observableBoolean = null;
                            }
                            gVar3 = gVar2;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z211111117 = observableBoolean.b;
                                i9 = i9;
                                i10 = i10;
                                z = z;
                                i2 = i2;
                                i3 = i3;
                                i5 = i5;
                                observableInt = observableInt;
                                q0Var = q0Var;
                                z4 = z4;
                                dimension = dimension;
                                i6 = i6;
                                i8 = i8;
                                oVar = oVar;
                                k0Var = k0Var;
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = z211111117;
                                z7 = z12;
                                fVar = fVar;
                                z2 = z15;
                                str = str;
                                z5 = z5;
                                z8 = z8;
                                gVar = gVar3;
                            } else {
                                gVar = gVar3;
                            }
                        } else {
                            z15 = z15;
                            gVar = null;
                        }
                        n0Var = n0VarS3;
                        i7 = i18;
                        z3 = false;
                        z7 = z12;
                        z2 = z15;
                    } else {
                        i4 = i20;
                        i2 = i19;
                        q0Var = null;
                        oVar2 = null;
                        fVar = null;
                    }
                    z = false;
                    if ((j12 & 1576968) != 0) {
                        if (s0Var != null) {
                            k0VarX3 = s0Var.X3();
                        } else {
                            k0VarX3 = null;
                        }
                        if ((j12 & j5) != 0) {
                            oVar = oVar2;
                            if (k0VarX3 != null) {
                                observableBoolean4 = k0VarX3.k2;
                            } else {
                                observableBoolean4 = null;
                            }
                            z4 = z13;
                            R(3, observableBoolean4);
                            if (observableBoolean4 != null) {
                            }
                            j14 = j12 & 1576960;
                            if (j14 != 0) {
                                z5 = z16;
                                if (k0VarX3 != null) {
                                    observableBoolean3 = k0VarX3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                k0Var = k0VarX3;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z17 = observableBoolean3.b;
                                } else {
                                    z17 = false;
                                }
                                if (j14 != 0) {
                                    if (z17) {
                                        j16 = 67108864;
                                    } else {
                                        j16 = 33554432;
                                    }
                                    j15 = j12 | j16;
                                } else {
                                    j15 = j12;
                                }
                                if (z17) {
                                    i21 = -1;
                                } else {
                                    i21 = -2;
                                }
                                i3 = i21;
                                j13 = j15;
                            } else {
                                k0Var = k0VarX3;
                                z5 = z16;
                                j13 = j12;
                                i3 = 0;
                            }
                        } else {
                            oVar = oVar2;
                            z4 = z13;
                        }
                        j14 = j12 & 1576960;
                        if (j14 != 0) {
                            z5 = z16;
                            if (k0VarX3 != null) {
                                observableBoolean3 = k0VarX3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            k0Var = k0VarX3;
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z17 = observableBoolean3.b;
                            } else {
                                z17 = false;
                            }
                            if (j14 != 0) {
                                if (z17) {
                                    j16 = 67108864;
                                } else {
                                    j16 = 33554432;
                                }
                                j15 = j12 | j16;
                            } else {
                                j15 = j12;
                            }
                            if (z17) {
                                i21 = -1;
                            } else {
                                i21 = -2;
                            }
                            i3 = i21;
                            j13 = j15;
                        } else {
                            k0Var = k0VarX3;
                            z5 = z16;
                            j13 = j12;
                            i3 = 0;
                        }
                    } else {
                        q0Var = q0Var;
                        oVar = oVar2;
                        z4 = z13;
                        k0Var = null;
                        j13 = j12;
                        i3 = 0;
                        z5 = false;
                    }
                    if ((j13 & j3) != 0) {
                        j6 = j13;
                        if (s0Var != null) {
                            observableBoolean2 = s0Var.q;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(15, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j6 & 1835008) != 0) {
                            if (s0Var != null) {
                                nVar = s0Var.f48155f;
                            } else {
                                nVar = null;
                            }
                            if ((j6 & 1572864) != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = null;
                            }
                            if (nVar != null) {
                                observableBoolean = nVar.f42341e;
                            } else {
                                observableBoolean = null;
                            }
                            gVar3 = gVar2;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z211111118 = observableBoolean.b;
                                i9 = i9;
                                i10 = i10;
                                z = z;
                                i2 = i2;
                                i3 = i3;
                                i5 = i5;
                                observableInt = observableInt;
                                q0Var = q0Var;
                                z4 = z4;
                                dimension = dimension;
                                i6 = i6;
                                i8 = i8;
                                oVar = oVar;
                                k0Var = k0Var;
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = z211111118;
                                z7 = z12;
                                fVar = fVar;
                                z2 = z15;
                                str = str;
                                z5 = z5;
                                z8 = z8;
                                gVar = gVar3;
                            } else {
                                gVar = gVar3;
                            }
                        } else {
                            z15 = z15;
                            gVar = null;
                        }
                        n0Var = n0VarS3;
                        i7 = i18;
                        z3 = false;
                        z7 = z12;
                        z2 = z15;
                    } else {
                        j6 = j13;
                    }
                    if ((j6 & 1835008) != 0) {
                        if (s0Var != null) {
                            nVar = s0Var.f48155f;
                        } else {
                            nVar = null;
                        }
                        if ((j6 & 1572864) != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = null;
                        }
                        if (nVar != null) {
                            observableBoolean = nVar.f42341e;
                        } else {
                            observableBoolean = null;
                        }
                        gVar3 = gVar2;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z211111119 = observableBoolean.b;
                            i9 = i9;
                            i10 = i10;
                            z = z;
                            i2 = i2;
                            i3 = i3;
                            i5 = i5;
                            observableInt = observableInt;
                            q0Var = q0Var;
                            z4 = z4;
                            dimension = dimension;
                            i6 = i6;
                            i8 = i8;
                            oVar = oVar;
                            k0Var = k0Var;
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = z211111119;
                            z7 = z12;
                            fVar = fVar;
                            z2 = z15;
                            str = str;
                            z5 = z5;
                            z8 = z8;
                            gVar = gVar3;
                        } else {
                            gVar = gVar3;
                        }
                    } else {
                        z15 = z15;
                        gVar = null;
                    }
                    n0Var = n0VarS3;
                    i7 = i18;
                    z3 = false;
                    z7 = z12;
                    z2 = z15;
                } else {
                    j12 = j2;
                }
                if ((j12 & 1573120) == 0) {
                    if (n0VarS3 != null) {
                        observableInt3 = n0VarS3.v;
                    } else {
                        observableInt3 = null;
                    }
                    R(8, observableInt3);
                    if (observableInt3 != null) {
                    }
                }
                if ((j12 & 1574912) != 0) {
                    if (s0Var != null) {
                        observableInt = s0Var.y;
                    } else {
                        observableInt = null;
                    }
                    z6 = z14;
                    R(11, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j12 & 1572864) != 0) {
                        i4 = i20;
                        if (s0Var != null) {
                            in.swiggy.android.feature.collection.q0 q0Var113 = s0Var.F;
                            in.swiggy.android.discovery.viewmodels.o oVarA114 = s0Var.a4();
                            q0Var2 = q0Var113;
                            fVar2 = (in.swiggy.android.imCart.crouton.f) s0Var.n.getF87262a();
                            oVar3 = oVarA114;
                        } else {
                            oVar3 = null;
                            fVar2 = null;
                            q0Var2 = null;
                        }
                        i2 = i19;
                        if (oVar3 != null) {
                            boolean z1119 = oVar3.f43282g;
                            oVar2 = oVar3;
                            q0Var = q0Var2;
                            fVar = fVar2;
                            z = z1119;
                        } else {
                            oVar2 = oVar3;
                            q0Var = q0Var2;
                            fVar = fVar2;
                        }
                        if ((j12 & 1576968) != 0) {
                            if (s0Var != null) {
                                k0VarX3 = s0Var.X3();
                            } else {
                                k0VarX3 = null;
                            }
                            if ((j12 & j5) != 0) {
                                oVar = oVar2;
                                if (k0VarX3 != null) {
                                    observableBoolean4 = k0VarX3.k2;
                                } else {
                                    observableBoolean4 = null;
                                }
                                z4 = z13;
                                R(3, observableBoolean4);
                                if (observableBoolean4 != null) {
                                }
                                j14 = j12 & 1576960;
                                if (j14 != 0) {
                                    z5 = z16;
                                    if (k0VarX3 != null) {
                                        observableBoolean3 = k0VarX3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    k0Var = k0VarX3;
                                    R(12, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z17 = observableBoolean3.b;
                                    } else {
                                        z17 = false;
                                    }
                                    if (j14 != 0) {
                                        if (z17) {
                                            j16 = 67108864;
                                        } else {
                                            j16 = 33554432;
                                        }
                                        j15 = j12 | j16;
                                    } else {
                                        j15 = j12;
                                    }
                                    if (z17) {
                                        i21 = -1;
                                    } else {
                                        i21 = -2;
                                    }
                                    i3 = i21;
                                    j13 = j15;
                                } else {
                                    k0Var = k0VarX3;
                                    z5 = z16;
                                    j13 = j12;
                                    i3 = 0;
                                }
                            } else {
                                oVar = oVar2;
                                z4 = z13;
                            }
                            j14 = j12 & 1576960;
                            if (j14 != 0) {
                                z5 = z16;
                                if (k0VarX3 != null) {
                                    observableBoolean3 = k0VarX3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                k0Var = k0VarX3;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z17 = observableBoolean3.b;
                                } else {
                                    z17 = false;
                                }
                                if (j14 != 0) {
                                    if (z17) {
                                        j16 = 67108864;
                                    } else {
                                        j16 = 33554432;
                                    }
                                    j15 = j12 | j16;
                                } else {
                                    j15 = j12;
                                }
                                if (z17) {
                                    i21 = -1;
                                } else {
                                    i21 = -2;
                                }
                                i3 = i21;
                                j13 = j15;
                            } else {
                                k0Var = k0VarX3;
                                z5 = z16;
                                j13 = j12;
                                i3 = 0;
                            }
                        } else {
                            q0Var = q0Var;
                            oVar = oVar2;
                            z4 = z13;
                            k0Var = null;
                            j13 = j12;
                            i3 = 0;
                            z5 = false;
                        }
                        if ((j13 & j3) != 0) {
                            j6 = j13;
                            if (s0Var != null) {
                                observableBoolean2 = s0Var.q;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j6 & 1835008) != 0) {
                                if (s0Var != null) {
                                    nVar = s0Var.f48155f;
                                } else {
                                    nVar = null;
                                }
                                if ((j6 & 1572864) != 0) {
                                    gVar2 = null;
                                } else {
                                    gVar2 = null;
                                }
                                if (nVar != null) {
                                    observableBoolean = nVar.f42341e;
                                } else {
                                    observableBoolean = null;
                                }
                                gVar3 = gVar2;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z2111111110 = observableBoolean.b;
                                    i9 = i9;
                                    i10 = i10;
                                    z = z;
                                    i2 = i2;
                                    i3 = i3;
                                    i5 = i5;
                                    observableInt = observableInt;
                                    q0Var = q0Var;
                                    z4 = z4;
                                    dimension = dimension;
                                    i6 = i6;
                                    i8 = i8;
                                    oVar = oVar;
                                    k0Var = k0Var;
                                    n0Var = n0VarS3;
                                    i7 = i18;
                                    z3 = z2111111110;
                                    z7 = z12;
                                    fVar = fVar;
                                    z2 = z15;
                                    str = str;
                                    z5 = z5;
                                    z8 = z8;
                                    gVar = gVar3;
                                } else {
                                    gVar = gVar3;
                                }
                            } else {
                                z15 = z15;
                                gVar = null;
                            }
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = false;
                            z7 = z12;
                            z2 = z15;
                        } else {
                            j6 = j13;
                        }
                        if ((j6 & 1835008) != 0) {
                            if (s0Var != null) {
                                nVar = s0Var.f48155f;
                            } else {
                                nVar = null;
                            }
                            if ((j6 & 1572864) != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = null;
                            }
                            if (nVar != null) {
                                observableBoolean = nVar.f42341e;
                            } else {
                                observableBoolean = null;
                            }
                            gVar3 = gVar2;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z2111111111 = observableBoolean.b;
                                i9 = i9;
                                i10 = i10;
                                z = z;
                                i2 = i2;
                                i3 = i3;
                                i5 = i5;
                                observableInt = observableInt;
                                q0Var = q0Var;
                                z4 = z4;
                                dimension = dimension;
                                i6 = i6;
                                i8 = i8;
                                oVar = oVar;
                                k0Var = k0Var;
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = z2111111111;
                                z7 = z12;
                                fVar = fVar;
                                z2 = z15;
                                str = str;
                                z5 = z5;
                                z8 = z8;
                                gVar = gVar3;
                            } else {
                                gVar = gVar3;
                            }
                        } else {
                            z15 = z15;
                            gVar = null;
                        }
                        n0Var = n0VarS3;
                        i7 = i18;
                        z3 = false;
                        z7 = z12;
                        z2 = z15;
                    } else {
                        i4 = i20;
                        i2 = i19;
                        q0Var = null;
                        oVar2 = null;
                        fVar = null;
                    }
                    z = false;
                    if ((j12 & 1576968) != 0) {
                        if (s0Var != null) {
                            k0VarX3 = s0Var.X3();
                        } else {
                            k0VarX3 = null;
                        }
                        if ((j12 & j5) != 0) {
                            oVar = oVar2;
                            if (k0VarX3 != null) {
                                observableBoolean4 = k0VarX3.k2;
                            } else {
                                observableBoolean4 = null;
                            }
                            z4 = z13;
                            R(3, observableBoolean4);
                            if (observableBoolean4 != null) {
                            }
                            j14 = j12 & 1576960;
                            if (j14 != 0) {
                                z5 = z16;
                                if (k0VarX3 != null) {
                                    observableBoolean3 = k0VarX3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                k0Var = k0VarX3;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z17 = observableBoolean3.b;
                                } else {
                                    z17 = false;
                                }
                                if (j14 != 0) {
                                    if (z17) {
                                        j16 = 67108864;
                                    } else {
                                        j16 = 33554432;
                                    }
                                    j15 = j12 | j16;
                                } else {
                                    j15 = j12;
                                }
                                if (z17) {
                                    i21 = -1;
                                } else {
                                    i21 = -2;
                                }
                                i3 = i21;
                                j13 = j15;
                            } else {
                                k0Var = k0VarX3;
                                z5 = z16;
                                j13 = j12;
                                i3 = 0;
                            }
                        } else {
                            oVar = oVar2;
                            z4 = z13;
                        }
                        j14 = j12 & 1576960;
                        if (j14 != 0) {
                            z5 = z16;
                            if (k0VarX3 != null) {
                                observableBoolean3 = k0VarX3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            k0Var = k0VarX3;
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z17 = observableBoolean3.b;
                            } else {
                                z17 = false;
                            }
                            if (j14 != 0) {
                                if (z17) {
                                    j16 = 67108864;
                                } else {
                                    j16 = 33554432;
                                }
                                j15 = j12 | j16;
                            } else {
                                j15 = j12;
                            }
                            if (z17) {
                                i21 = -1;
                            } else {
                                i21 = -2;
                            }
                            i3 = i21;
                            j13 = j15;
                        } else {
                            k0Var = k0VarX3;
                            z5 = z16;
                            j13 = j12;
                            i3 = 0;
                        }
                    } else {
                        q0Var = q0Var;
                        oVar = oVar2;
                        z4 = z13;
                        k0Var = null;
                        j13 = j12;
                        i3 = 0;
                        z5 = false;
                    }
                    if ((j13 & j3) != 0) {
                        j6 = j13;
                        if (s0Var != null) {
                            observableBoolean2 = s0Var.q;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(15, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j6 & 1835008) != 0) {
                            if (s0Var != null) {
                                nVar = s0Var.f48155f;
                            } else {
                                nVar = null;
                            }
                            if ((j6 & 1572864) != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = null;
                            }
                            if (nVar != null) {
                                observableBoolean = nVar.f42341e;
                            } else {
                                observableBoolean = null;
                            }
                            gVar3 = gVar2;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z2111111112 = observableBoolean.b;
                                i9 = i9;
                                i10 = i10;
                                z = z;
                                i2 = i2;
                                i3 = i3;
                                i5 = i5;
                                observableInt = observableInt;
                                q0Var = q0Var;
                                z4 = z4;
                                dimension = dimension;
                                i6 = i6;
                                i8 = i8;
                                oVar = oVar;
                                k0Var = k0Var;
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = z2111111112;
                                z7 = z12;
                                fVar = fVar;
                                z2 = z15;
                                str = str;
                                z5 = z5;
                                z8 = z8;
                                gVar = gVar3;
                            } else {
                                gVar = gVar3;
                            }
                        } else {
                            z15 = z15;
                            gVar = null;
                        }
                        n0Var = n0VarS3;
                        i7 = i18;
                        z3 = false;
                        z7 = z12;
                        z2 = z15;
                    } else {
                        j6 = j13;
                    }
                    if ((j6 & 1835008) != 0) {
                        if (s0Var != null) {
                            nVar = s0Var.f48155f;
                        } else {
                            nVar = null;
                        }
                        if ((j6 & 1572864) != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = null;
                        }
                        if (nVar != null) {
                            observableBoolean = nVar.f42341e;
                        } else {
                            observableBoolean = null;
                        }
                        gVar3 = gVar2;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z2111111113 = observableBoolean.b;
                            i9 = i9;
                            i10 = i10;
                            z = z;
                            i2 = i2;
                            i3 = i3;
                            i5 = i5;
                            observableInt = observableInt;
                            q0Var = q0Var;
                            z4 = z4;
                            dimension = dimension;
                            i6 = i6;
                            i8 = i8;
                            oVar = oVar;
                            k0Var = k0Var;
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = z2111111113;
                            z7 = z12;
                            fVar = fVar;
                            z2 = z15;
                            str = str;
                            z5 = z5;
                            z8 = z8;
                            gVar = gVar3;
                        } else {
                            gVar = gVar3;
                        }
                    } else {
                        z15 = z15;
                        gVar = null;
                    }
                    n0Var = n0VarS3;
                    i7 = i18;
                    z3 = false;
                    z7 = z12;
                    z2 = z15;
                } else {
                    z6 = z14;
                    observableInt = null;
                }
                if ((j12 & 1572864) != 0) {
                    i4 = i20;
                    if (s0Var != null) {
                        in.swiggy.android.feature.collection.q0 q0Var114 = s0Var.F;
                        in.swiggy.android.discovery.viewmodels.o oVarA115 = s0Var.a4();
                        q0Var2 = q0Var114;
                        fVar2 = (in.swiggy.android.imCart.crouton.f) s0Var.n.getF87262a();
                        oVar3 = oVarA115;
                    } else {
                        oVar3 = null;
                        fVar2 = null;
                        q0Var2 = null;
                    }
                    i2 = i19;
                    if (oVar3 != null) {
                        boolean z11110 = oVar3.f43282g;
                        oVar2 = oVar3;
                        q0Var = q0Var2;
                        fVar = fVar2;
                        z = z11110;
                    } else {
                        oVar2 = oVar3;
                        q0Var = q0Var2;
                        fVar = fVar2;
                    }
                    if ((j12 & 1576968) != 0) {
                        if (s0Var != null) {
                            k0VarX3 = s0Var.X3();
                        } else {
                            k0VarX3 = null;
                        }
                        if ((j12 & j5) != 0) {
                            oVar = oVar2;
                            if (k0VarX3 != null) {
                                observableBoolean4 = k0VarX3.k2;
                            } else {
                                observableBoolean4 = null;
                            }
                            z4 = z13;
                            R(3, observableBoolean4);
                            if (observableBoolean4 != null) {
                            }
                            j14 = j12 & 1576960;
                            if (j14 != 0) {
                                z5 = z16;
                                if (k0VarX3 != null) {
                                    observableBoolean3 = k0VarX3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                k0Var = k0VarX3;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z17 = observableBoolean3.b;
                                } else {
                                    z17 = false;
                                }
                                if (j14 != 0) {
                                    if (z17) {
                                        j16 = 67108864;
                                    } else {
                                        j16 = 33554432;
                                    }
                                    j15 = j12 | j16;
                                } else {
                                    j15 = j12;
                                }
                                if (z17) {
                                    i21 = -1;
                                } else {
                                    i21 = -2;
                                }
                                i3 = i21;
                                j13 = j15;
                            } else {
                                k0Var = k0VarX3;
                                z5 = z16;
                                j13 = j12;
                                i3 = 0;
                            }
                        } else {
                            oVar = oVar2;
                            z4 = z13;
                        }
                        j14 = j12 & 1576960;
                        if (j14 != 0) {
                            z5 = z16;
                            if (k0VarX3 != null) {
                                observableBoolean3 = k0VarX3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            k0Var = k0VarX3;
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z17 = observableBoolean3.b;
                            } else {
                                z17 = false;
                            }
                            if (j14 != 0) {
                                if (z17) {
                                    j16 = 67108864;
                                } else {
                                    j16 = 33554432;
                                }
                                j15 = j12 | j16;
                            } else {
                                j15 = j12;
                            }
                            if (z17) {
                                i21 = -1;
                            } else {
                                i21 = -2;
                            }
                            i3 = i21;
                            j13 = j15;
                        } else {
                            k0Var = k0VarX3;
                            z5 = z16;
                            j13 = j12;
                            i3 = 0;
                        }
                    } else {
                        q0Var = q0Var;
                        oVar = oVar2;
                        z4 = z13;
                        k0Var = null;
                        j13 = j12;
                        i3 = 0;
                        z5 = false;
                    }
                    if ((j13 & j3) != 0) {
                        j6 = j13;
                        if (s0Var != null) {
                            observableBoolean2 = s0Var.q;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(15, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j6 & 1835008) != 0) {
                            if (s0Var != null) {
                                nVar = s0Var.f48155f;
                            } else {
                                nVar = null;
                            }
                            if ((j6 & 1572864) != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = null;
                            }
                            if (nVar != null) {
                                observableBoolean = nVar.f42341e;
                            } else {
                                observableBoolean = null;
                            }
                            gVar3 = gVar2;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z2111111114 = observableBoolean.b;
                                i9 = i9;
                                i10 = i10;
                                z = z;
                                i2 = i2;
                                i3 = i3;
                                i5 = i5;
                                observableInt = observableInt;
                                q0Var = q0Var;
                                z4 = z4;
                                dimension = dimension;
                                i6 = i6;
                                i8 = i8;
                                oVar = oVar;
                                k0Var = k0Var;
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = z2111111114;
                                z7 = z12;
                                fVar = fVar;
                                z2 = z15;
                                str = str;
                                z5 = z5;
                                z8 = z8;
                                gVar = gVar3;
                            } else {
                                gVar = gVar3;
                            }
                        } else {
                            z15 = z15;
                            gVar = null;
                        }
                        n0Var = n0VarS3;
                        i7 = i18;
                        z3 = false;
                        z7 = z12;
                        z2 = z15;
                    } else {
                        j6 = j13;
                    }
                    if ((j6 & 1835008) != 0) {
                        if (s0Var != null) {
                            nVar = s0Var.f48155f;
                        } else {
                            nVar = null;
                        }
                        if ((j6 & 1572864) != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = null;
                        }
                        if (nVar != null) {
                            observableBoolean = nVar.f42341e;
                        } else {
                            observableBoolean = null;
                        }
                        gVar3 = gVar2;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z2111111115 = observableBoolean.b;
                            i9 = i9;
                            i10 = i10;
                            z = z;
                            i2 = i2;
                            i3 = i3;
                            i5 = i5;
                            observableInt = observableInt;
                            q0Var = q0Var;
                            z4 = z4;
                            dimension = dimension;
                            i6 = i6;
                            i8 = i8;
                            oVar = oVar;
                            k0Var = k0Var;
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = z2111111115;
                            z7 = z12;
                            fVar = fVar;
                            z2 = z15;
                            str = str;
                            z5 = z5;
                            z8 = z8;
                            gVar = gVar3;
                        } else {
                            gVar = gVar3;
                        }
                    } else {
                        z15 = z15;
                        gVar = null;
                    }
                    n0Var = n0VarS3;
                    i7 = i18;
                    z3 = false;
                    z7 = z12;
                    z2 = z15;
                } else {
                    i4 = i20;
                    i2 = i19;
                    q0Var = null;
                    oVar2 = null;
                    fVar = null;
                }
                z = false;
                if ((j12 & 1576968) != 0) {
                    if (s0Var != null) {
                        k0VarX3 = s0Var.X3();
                    } else {
                        k0VarX3 = null;
                    }
                    if ((j12 & j5) != 0) {
                        oVar = oVar2;
                        if (k0VarX3 != null) {
                            observableBoolean4 = k0VarX3.k2;
                        } else {
                            observableBoolean4 = null;
                        }
                        z4 = z13;
                        R(3, observableBoolean4);
                        if (observableBoolean4 != null) {
                        }
                        j14 = j12 & 1576960;
                        if (j14 != 0) {
                            z5 = z16;
                            if (k0VarX3 != null) {
                                observableBoolean3 = k0VarX3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            k0Var = k0VarX3;
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z17 = observableBoolean3.b;
                            } else {
                                z17 = false;
                            }
                            if (j14 != 0) {
                                if (z17) {
                                    j16 = 67108864;
                                } else {
                                    j16 = 33554432;
                                }
                                j15 = j12 | j16;
                            } else {
                                j15 = j12;
                            }
                            if (z17) {
                                i21 = -1;
                            } else {
                                i21 = -2;
                            }
                            i3 = i21;
                            j13 = j15;
                        } else {
                            k0Var = k0VarX3;
                            z5 = z16;
                            j13 = j12;
                            i3 = 0;
                        }
                    } else {
                        oVar = oVar2;
                        z4 = z13;
                    }
                    j14 = j12 & 1576960;
                    if (j14 != 0) {
                        z5 = z16;
                        if (k0VarX3 != null) {
                            observableBoolean3 = k0VarX3.L;
                        } else {
                            observableBoolean3 = null;
                        }
                        k0Var = k0VarX3;
                        R(12, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z17 = observableBoolean3.b;
                        } else {
                            z17 = false;
                        }
                        if (j14 != 0) {
                            if (z17) {
                                j16 = 67108864;
                            } else {
                                j16 = 33554432;
                            }
                            j15 = j12 | j16;
                        } else {
                            j15 = j12;
                        }
                        if (z17) {
                            i21 = -1;
                        } else {
                            i21 = -2;
                        }
                        i3 = i21;
                        j13 = j15;
                    } else {
                        k0Var = k0VarX3;
                        z5 = z16;
                        j13 = j12;
                        i3 = 0;
                    }
                } else {
                    q0Var = q0Var;
                    oVar = oVar2;
                    z4 = z13;
                    k0Var = null;
                    j13 = j12;
                    i3 = 0;
                    z5 = false;
                }
                if ((j13 & j3) != 0) {
                    j6 = j13;
                    if (s0Var != null) {
                        observableBoolean2 = s0Var.q;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(15, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j6 & 1835008) != 0) {
                        if (s0Var != null) {
                            nVar = s0Var.f48155f;
                        } else {
                            nVar = null;
                        }
                        if ((j6 & 1572864) != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = null;
                        }
                        if (nVar != null) {
                            observableBoolean = nVar.f42341e;
                        } else {
                            observableBoolean = null;
                        }
                        gVar3 = gVar2;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z2111111116 = observableBoolean.b;
                            i9 = i9;
                            i10 = i10;
                            z = z;
                            i2 = i2;
                            i3 = i3;
                            i5 = i5;
                            observableInt = observableInt;
                            q0Var = q0Var;
                            z4 = z4;
                            dimension = dimension;
                            i6 = i6;
                            i8 = i8;
                            oVar = oVar;
                            k0Var = k0Var;
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = z2111111116;
                            z7 = z12;
                            fVar = fVar;
                            z2 = z15;
                            str = str;
                            z5 = z5;
                            z8 = z8;
                            gVar = gVar3;
                        } else {
                            gVar = gVar3;
                        }
                    } else {
                        z15 = z15;
                        gVar = null;
                    }
                    n0Var = n0VarS3;
                    i7 = i18;
                    z3 = false;
                    z7 = z12;
                    z2 = z15;
                } else {
                    j6 = j13;
                }
                if ((j6 & 1835008) != 0) {
                    if (s0Var != null) {
                        nVar = s0Var.f48155f;
                    } else {
                        nVar = null;
                    }
                    if ((j6 & 1572864) != 0) {
                        gVar2 = null;
                    } else {
                        gVar2 = null;
                    }
                    if (nVar != null) {
                        observableBoolean = nVar.f42341e;
                    } else {
                        observableBoolean = null;
                    }
                    gVar3 = gVar2;
                    R(18, observableBoolean);
                    if (observableBoolean != null) {
                        boolean z2111111117 = observableBoolean.b;
                        i9 = i9;
                        i10 = i10;
                        z = z;
                        i2 = i2;
                        i3 = i3;
                        i5 = i5;
                        observableInt = observableInt;
                        q0Var = q0Var;
                        z4 = z4;
                        dimension = dimension;
                        i6 = i6;
                        i8 = i8;
                        oVar = oVar;
                        k0Var = k0Var;
                        n0Var = n0VarS3;
                        i7 = i18;
                        z3 = z2111111117;
                        z7 = z12;
                        fVar = fVar;
                        z2 = z15;
                        str = str;
                        z5 = z5;
                        z8 = z8;
                        gVar = gVar3;
                    } else {
                        gVar = gVar3;
                    }
                } else {
                    z15 = z15;
                    gVar = null;
                }
                n0Var = n0VarS3;
                i7 = i18;
                z3 = false;
                z7 = z12;
                z2 = z15;
            } else {
                j12 = j2;
                n0VarS3 = null;
                z14 = false;
            }
            if ((j12 & 1574912) != 0) {
                if (s0Var != null) {
                    observableInt = s0Var.y;
                } else {
                    observableInt = null;
                }
                z6 = z14;
                R(11, observableInt);
                if (observableInt != null) {
                }
                if ((j12 & 1572864) != 0) {
                    i4 = i20;
                    if (s0Var != null) {
                        in.swiggy.android.feature.collection.q0 q0Var115 = s0Var.F;
                        in.swiggy.android.discovery.viewmodels.o oVarA116 = s0Var.a4();
                        q0Var2 = q0Var115;
                        fVar2 = (in.swiggy.android.imCart.crouton.f) s0Var.n.getF87262a();
                        oVar3 = oVarA116;
                    } else {
                        oVar3 = null;
                        fVar2 = null;
                        q0Var2 = null;
                    }
                    i2 = i19;
                    if (oVar3 != null) {
                        boolean z11111 = oVar3.f43282g;
                        oVar2 = oVar3;
                        q0Var = q0Var2;
                        fVar = fVar2;
                        z = z11111;
                    } else {
                        oVar2 = oVar3;
                        q0Var = q0Var2;
                        fVar = fVar2;
                    }
                    if ((j12 & 1576968) != 0) {
                        if (s0Var != null) {
                            k0VarX3 = s0Var.X3();
                        } else {
                            k0VarX3 = null;
                        }
                        if ((j12 & j5) != 0) {
                            oVar = oVar2;
                            if (k0VarX3 != null) {
                                observableBoolean4 = k0VarX3.k2;
                            } else {
                                observableBoolean4 = null;
                            }
                            z4 = z13;
                            R(3, observableBoolean4);
                            if (observableBoolean4 != null) {
                            }
                            j14 = j12 & 1576960;
                            if (j14 != 0) {
                                z5 = z16;
                                if (k0VarX3 != null) {
                                    observableBoolean3 = k0VarX3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                k0Var = k0VarX3;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z17 = observableBoolean3.b;
                                } else {
                                    z17 = false;
                                }
                                if (j14 != 0) {
                                    if (z17) {
                                        j16 = 67108864;
                                    } else {
                                        j16 = 33554432;
                                    }
                                    j15 = j12 | j16;
                                } else {
                                    j15 = j12;
                                }
                                if (z17) {
                                    i21 = -1;
                                } else {
                                    i21 = -2;
                                }
                                i3 = i21;
                                j13 = j15;
                            } else {
                                k0Var = k0VarX3;
                                z5 = z16;
                                j13 = j12;
                                i3 = 0;
                            }
                        } else {
                            oVar = oVar2;
                            z4 = z13;
                        }
                        j14 = j12 & 1576960;
                        if (j14 != 0) {
                            z5 = z16;
                            if (k0VarX3 != null) {
                                observableBoolean3 = k0VarX3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            k0Var = k0VarX3;
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z17 = observableBoolean3.b;
                            } else {
                                z17 = false;
                            }
                            if (j14 != 0) {
                                if (z17) {
                                    j16 = 67108864;
                                } else {
                                    j16 = 33554432;
                                }
                                j15 = j12 | j16;
                            } else {
                                j15 = j12;
                            }
                            if (z17) {
                                i21 = -1;
                            } else {
                                i21 = -2;
                            }
                            i3 = i21;
                            j13 = j15;
                        } else {
                            k0Var = k0VarX3;
                            z5 = z16;
                            j13 = j12;
                            i3 = 0;
                        }
                    } else {
                        q0Var = q0Var;
                        oVar = oVar2;
                        z4 = z13;
                        k0Var = null;
                        j13 = j12;
                        i3 = 0;
                        z5 = false;
                    }
                    if ((j13 & j3) != 0) {
                        j6 = j13;
                        if (s0Var != null) {
                            observableBoolean2 = s0Var.q;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(15, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j6 & 1835008) != 0) {
                            if (s0Var != null) {
                                nVar = s0Var.f48155f;
                            } else {
                                nVar = null;
                            }
                            if ((j6 & 1572864) != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = null;
                            }
                            if (nVar != null) {
                                observableBoolean = nVar.f42341e;
                            } else {
                                observableBoolean = null;
                            }
                            gVar3 = gVar2;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z2111111118 = observableBoolean.b;
                                i9 = i9;
                                i10 = i10;
                                z = z;
                                i2 = i2;
                                i3 = i3;
                                i5 = i5;
                                observableInt = observableInt;
                                q0Var = q0Var;
                                z4 = z4;
                                dimension = dimension;
                                i6 = i6;
                                i8 = i8;
                                oVar = oVar;
                                k0Var = k0Var;
                                n0Var = n0VarS3;
                                i7 = i18;
                                z3 = z2111111118;
                                z7 = z12;
                                fVar = fVar;
                                z2 = z15;
                                str = str;
                                z5 = z5;
                                z8 = z8;
                                gVar = gVar3;
                            } else {
                                gVar = gVar3;
                            }
                        } else {
                            z15 = z15;
                            gVar = null;
                        }
                        n0Var = n0VarS3;
                        i7 = i18;
                        z3 = false;
                        z7 = z12;
                        z2 = z15;
                    } else {
                        j6 = j13;
                    }
                    if ((j6 & 1835008) != 0) {
                        if (s0Var != null) {
                            nVar = s0Var.f48155f;
                        } else {
                            nVar = null;
                        }
                        if ((j6 & 1572864) != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = null;
                        }
                        if (nVar != null) {
                            observableBoolean = nVar.f42341e;
                        } else {
                            observableBoolean = null;
                        }
                        gVar3 = gVar2;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z2111111119 = observableBoolean.b;
                            i9 = i9;
                            i10 = i10;
                            z = z;
                            i2 = i2;
                            i3 = i3;
                            i5 = i5;
                            observableInt = observableInt;
                            q0Var = q0Var;
                            z4 = z4;
                            dimension = dimension;
                            i6 = i6;
                            i8 = i8;
                            oVar = oVar;
                            k0Var = k0Var;
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = z2111111119;
                            z7 = z12;
                            fVar = fVar;
                            z2 = z15;
                            str = str;
                            z5 = z5;
                            z8 = z8;
                            gVar = gVar3;
                        } else {
                            gVar = gVar3;
                        }
                    } else {
                        z15 = z15;
                        gVar = null;
                    }
                    n0Var = n0VarS3;
                    i7 = i18;
                    z3 = false;
                    z7 = z12;
                    z2 = z15;
                } else {
                    i4 = i20;
                    i2 = i19;
                    q0Var = null;
                    oVar2 = null;
                    fVar = null;
                }
                z = false;
                if ((j12 & 1576968) != 0) {
                    if (s0Var != null) {
                        k0VarX3 = s0Var.X3();
                    } else {
                        k0VarX3 = null;
                    }
                    if ((j12 & j5) != 0) {
                        oVar = oVar2;
                        if (k0VarX3 != null) {
                            observableBoolean4 = k0VarX3.k2;
                        } else {
                            observableBoolean4 = null;
                        }
                        z4 = z13;
                        R(3, observableBoolean4);
                        if (observableBoolean4 != null) {
                        }
                        j14 = j12 & 1576960;
                        if (j14 != 0) {
                            z5 = z16;
                            if (k0VarX3 != null) {
                                observableBoolean3 = k0VarX3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            k0Var = k0VarX3;
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z17 = observableBoolean3.b;
                            } else {
                                z17 = false;
                            }
                            if (j14 != 0) {
                                if (z17) {
                                    j16 = 67108864;
                                } else {
                                    j16 = 33554432;
                                }
                                j15 = j12 | j16;
                            } else {
                                j15 = j12;
                            }
                            if (z17) {
                                i21 = -1;
                            } else {
                                i21 = -2;
                            }
                            i3 = i21;
                            j13 = j15;
                        } else {
                            k0Var = k0VarX3;
                            z5 = z16;
                            j13 = j12;
                            i3 = 0;
                        }
                    } else {
                        oVar = oVar2;
                        z4 = z13;
                    }
                    j14 = j12 & 1576960;
                    if (j14 != 0) {
                        z5 = z16;
                        if (k0VarX3 != null) {
                            observableBoolean3 = k0VarX3.L;
                        } else {
                            observableBoolean3 = null;
                        }
                        k0Var = k0VarX3;
                        R(12, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z17 = observableBoolean3.b;
                        } else {
                            z17 = false;
                        }
                        if (j14 != 0) {
                            if (z17) {
                                j16 = 67108864;
                            } else {
                                j16 = 33554432;
                            }
                            j15 = j12 | j16;
                        } else {
                            j15 = j12;
                        }
                        if (z17) {
                            i21 = -1;
                        } else {
                            i21 = -2;
                        }
                        i3 = i21;
                        j13 = j15;
                    } else {
                        k0Var = k0VarX3;
                        z5 = z16;
                        j13 = j12;
                        i3 = 0;
                    }
                } else {
                    q0Var = q0Var;
                    oVar = oVar2;
                    z4 = z13;
                    k0Var = null;
                    j13 = j12;
                    i3 = 0;
                    z5 = false;
                }
                if ((j13 & j3) != 0) {
                    j6 = j13;
                    if (s0Var != null) {
                        observableBoolean2 = s0Var.q;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(15, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j6 & 1835008) != 0) {
                        if (s0Var != null) {
                            nVar = s0Var.f48155f;
                        } else {
                            nVar = null;
                        }
                        if ((j6 & 1572864) != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = null;
                        }
                        if (nVar != null) {
                            observableBoolean = nVar.f42341e;
                        } else {
                            observableBoolean = null;
                        }
                        gVar3 = gVar2;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z21111111110 = observableBoolean.b;
                            i9 = i9;
                            i10 = i10;
                            z = z;
                            i2 = i2;
                            i3 = i3;
                            i5 = i5;
                            observableInt = observableInt;
                            q0Var = q0Var;
                            z4 = z4;
                            dimension = dimension;
                            i6 = i6;
                            i8 = i8;
                            oVar = oVar;
                            k0Var = k0Var;
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = z21111111110;
                            z7 = z12;
                            fVar = fVar;
                            z2 = z15;
                            str = str;
                            z5 = z5;
                            z8 = z8;
                            gVar = gVar3;
                        } else {
                            gVar = gVar3;
                        }
                    } else {
                        z15 = z15;
                        gVar = null;
                    }
                    n0Var = n0VarS3;
                    i7 = i18;
                    z3 = false;
                    z7 = z12;
                    z2 = z15;
                } else {
                    j6 = j13;
                }
                if ((j6 & 1835008) != 0) {
                    if (s0Var != null) {
                        nVar = s0Var.f48155f;
                    } else {
                        nVar = null;
                    }
                    if ((j6 & 1572864) != 0) {
                        gVar2 = null;
                    } else {
                        gVar2 = null;
                    }
                    if (nVar != null) {
                        observableBoolean = nVar.f42341e;
                    } else {
                        observableBoolean = null;
                    }
                    gVar3 = gVar2;
                    R(18, observableBoolean);
                    if (observableBoolean != null) {
                        boolean z21111111111 = observableBoolean.b;
                        i9 = i9;
                        i10 = i10;
                        z = z;
                        i2 = i2;
                        i3 = i3;
                        i5 = i5;
                        observableInt = observableInt;
                        q0Var = q0Var;
                        z4 = z4;
                        dimension = dimension;
                        i6 = i6;
                        i8 = i8;
                        oVar = oVar;
                        k0Var = k0Var;
                        n0Var = n0VarS3;
                        i7 = i18;
                        z3 = z21111111111;
                        z7 = z12;
                        fVar = fVar;
                        z2 = z15;
                        str = str;
                        z5 = z5;
                        z8 = z8;
                        gVar = gVar3;
                    } else {
                        gVar = gVar3;
                    }
                } else {
                    z15 = z15;
                    gVar = null;
                }
                n0Var = n0VarS3;
                i7 = i18;
                z3 = false;
                z7 = z12;
                z2 = z15;
            } else {
                z6 = z14;
                observableInt = null;
            }
            if ((j12 & 1572864) != 0) {
                i4 = i20;
                if (s0Var != null) {
                    in.swiggy.android.feature.collection.q0 q0Var116 = s0Var.F;
                    in.swiggy.android.discovery.viewmodels.o oVarA117 = s0Var.a4();
                    q0Var2 = q0Var116;
                    fVar2 = (in.swiggy.android.imCart.crouton.f) s0Var.n.getF87262a();
                    oVar3 = oVarA117;
                } else {
                    oVar3 = null;
                    fVar2 = null;
                    q0Var2 = null;
                }
                i2 = i19;
                if (oVar3 != null) {
                    boolean z11112 = oVar3.f43282g;
                    oVar2 = oVar3;
                    q0Var = q0Var2;
                    fVar = fVar2;
                    z = z11112;
                } else {
                    oVar2 = oVar3;
                    q0Var = q0Var2;
                    fVar = fVar2;
                }
                if ((j12 & 1576968) != 0) {
                    if (s0Var != null) {
                        k0VarX3 = s0Var.X3();
                    } else {
                        k0VarX3 = null;
                    }
                    if ((j12 & j5) != 0) {
                        oVar = oVar2;
                        if (k0VarX3 != null) {
                            observableBoolean4 = k0VarX3.k2;
                        } else {
                            observableBoolean4 = null;
                        }
                        z4 = z13;
                        R(3, observableBoolean4);
                        if (observableBoolean4 != null) {
                        }
                        j14 = j12 & 1576960;
                        if (j14 != 0) {
                            z5 = z16;
                            if (k0VarX3 != null) {
                                observableBoolean3 = k0VarX3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            k0Var = k0VarX3;
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z17 = observableBoolean3.b;
                            } else {
                                z17 = false;
                            }
                            if (j14 != 0) {
                                if (z17) {
                                    j16 = 67108864;
                                } else {
                                    j16 = 33554432;
                                }
                                j15 = j12 | j16;
                            } else {
                                j15 = j12;
                            }
                            if (z17) {
                                i21 = -1;
                            } else {
                                i21 = -2;
                            }
                            i3 = i21;
                            j13 = j15;
                        } else {
                            k0Var = k0VarX3;
                            z5 = z16;
                            j13 = j12;
                            i3 = 0;
                        }
                    } else {
                        oVar = oVar2;
                        z4 = z13;
                    }
                    j14 = j12 & 1576960;
                    if (j14 != 0) {
                        z5 = z16;
                        if (k0VarX3 != null) {
                            observableBoolean3 = k0VarX3.L;
                        } else {
                            observableBoolean3 = null;
                        }
                        k0Var = k0VarX3;
                        R(12, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z17 = observableBoolean3.b;
                        } else {
                            z17 = false;
                        }
                        if (j14 != 0) {
                            if (z17) {
                                j16 = 67108864;
                            } else {
                                j16 = 33554432;
                            }
                            j15 = j12 | j16;
                        } else {
                            j15 = j12;
                        }
                        if (z17) {
                            i21 = -1;
                        } else {
                            i21 = -2;
                        }
                        i3 = i21;
                        j13 = j15;
                    } else {
                        k0Var = k0VarX3;
                        z5 = z16;
                        j13 = j12;
                        i3 = 0;
                    }
                } else {
                    q0Var = q0Var;
                    oVar = oVar2;
                    z4 = z13;
                    k0Var = null;
                    j13 = j12;
                    i3 = 0;
                    z5 = false;
                }
                if ((j13 & j3) != 0) {
                    j6 = j13;
                    if (s0Var != null) {
                        observableBoolean2 = s0Var.q;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(15, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j6 & 1835008) != 0) {
                        if (s0Var != null) {
                            nVar = s0Var.f48155f;
                        } else {
                            nVar = null;
                        }
                        if ((j6 & 1572864) != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = null;
                        }
                        if (nVar != null) {
                            observableBoolean = nVar.f42341e;
                        } else {
                            observableBoolean = null;
                        }
                        gVar3 = gVar2;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z21111111112 = observableBoolean.b;
                            i9 = i9;
                            i10 = i10;
                            z = z;
                            i2 = i2;
                            i3 = i3;
                            i5 = i5;
                            observableInt = observableInt;
                            q0Var = q0Var;
                            z4 = z4;
                            dimension = dimension;
                            i6 = i6;
                            i8 = i8;
                            oVar = oVar;
                            k0Var = k0Var;
                            n0Var = n0VarS3;
                            i7 = i18;
                            z3 = z21111111112;
                            z7 = z12;
                            fVar = fVar;
                            z2 = z15;
                            str = str;
                            z5 = z5;
                            z8 = z8;
                            gVar = gVar3;
                        } else {
                            gVar = gVar3;
                        }
                    } else {
                        z15 = z15;
                        gVar = null;
                    }
                    n0Var = n0VarS3;
                    i7 = i18;
                    z3 = false;
                    z7 = z12;
                    z2 = z15;
                } else {
                    j6 = j13;
                }
                if ((j6 & 1835008) != 0) {
                    if (s0Var != null) {
                        nVar = s0Var.f48155f;
                    } else {
                        nVar = null;
                    }
                    if ((j6 & 1572864) != 0) {
                        gVar2 = null;
                    } else {
                        gVar2 = null;
                    }
                    if (nVar != null) {
                        observableBoolean = nVar.f42341e;
                    } else {
                        observableBoolean = null;
                    }
                    gVar3 = gVar2;
                    R(18, observableBoolean);
                    if (observableBoolean != null) {
                        boolean z21111111113 = observableBoolean.b;
                        i9 = i9;
                        i10 = i10;
                        z = z;
                        i2 = i2;
                        i3 = i3;
                        i5 = i5;
                        observableInt = observableInt;
                        q0Var = q0Var;
                        z4 = z4;
                        dimension = dimension;
                        i6 = i6;
                        i8 = i8;
                        oVar = oVar;
                        k0Var = k0Var;
                        n0Var = n0VarS3;
                        i7 = i18;
                        z3 = z21111111113;
                        z7 = z12;
                        fVar = fVar;
                        z2 = z15;
                        str = str;
                        z5 = z5;
                        z8 = z8;
                        gVar = gVar3;
                    } else {
                        gVar = gVar3;
                    }
                } else {
                    z15 = z15;
                    gVar = null;
                }
                n0Var = n0VarS3;
                i7 = i18;
                z3 = false;
                z7 = z12;
                z2 = z15;
            } else {
                i4 = i20;
                i2 = i19;
                q0Var = null;
                oVar2 = null;
                fVar = null;
            }
            z = false;
            if ((j12 & 1576968) != 0) {
                if (s0Var != null) {
                    k0VarX3 = s0Var.X3();
                } else {
                    k0VarX3 = null;
                }
                if ((j12 & j5) != 0) {
                    oVar = oVar2;
                    if (k0VarX3 != null) {
                        observableBoolean4 = k0VarX3.k2;
                    } else {
                        observableBoolean4 = null;
                    }
                    z4 = z13;
                    R(3, observableBoolean4);
                    if (observableBoolean4 != null) {
                    }
                    j14 = j12 & 1576960;
                    if (j14 != 0) {
                        z5 = z16;
                        if (k0VarX3 != null) {
                            observableBoolean3 = k0VarX3.L;
                        } else {
                            observableBoolean3 = null;
                        }
                        k0Var = k0VarX3;
                        R(12, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z17 = observableBoolean3.b;
                        } else {
                            z17 = false;
                        }
                        if (j14 != 0) {
                            if (z17) {
                                j16 = 67108864;
                            } else {
                                j16 = 33554432;
                            }
                            j15 = j12 | j16;
                        } else {
                            j15 = j12;
                        }
                        if (z17) {
                            i21 = -1;
                        } else {
                            i21 = -2;
                        }
                        i3 = i21;
                        j13 = j15;
                    } else {
                        k0Var = k0VarX3;
                        z5 = z16;
                        j13 = j12;
                        i3 = 0;
                    }
                } else {
                    oVar = oVar2;
                    z4 = z13;
                }
                j14 = j12 & 1576960;
                if (j14 != 0) {
                    z5 = z16;
                    if (k0VarX3 != null) {
                        observableBoolean3 = k0VarX3.L;
                    } else {
                        observableBoolean3 = null;
                    }
                    k0Var = k0VarX3;
                    R(12, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z17 = observableBoolean3.b;
                    } else {
                        z17 = false;
                    }
                    if (j14 != 0) {
                        if (z17) {
                            j16 = 67108864;
                        } else {
                            j16 = 33554432;
                        }
                        j15 = j12 | j16;
                    } else {
                        j15 = j12;
                    }
                    if (z17) {
                        i21 = -1;
                    } else {
                        i21 = -2;
                    }
                    i3 = i21;
                    j13 = j15;
                } else {
                    k0Var = k0VarX3;
                    z5 = z16;
                    j13 = j12;
                    i3 = 0;
                }
            } else {
                q0Var = q0Var;
                oVar = oVar2;
                z4 = z13;
                k0Var = null;
                j13 = j12;
                i3 = 0;
                z5 = false;
            }
            if ((j13 & j3) != 0) {
                j6 = j13;
                if (s0Var != null) {
                    observableBoolean2 = s0Var.q;
                } else {
                    observableBoolean2 = null;
                }
                R(15, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                if ((j6 & 1835008) != 0) {
                    if (s0Var != null) {
                        nVar = s0Var.f48155f;
                    } else {
                        nVar = null;
                    }
                    if ((j6 & 1572864) != 0) {
                        gVar2 = null;
                    } else {
                        gVar2 = null;
                    }
                    if (nVar != null) {
                        observableBoolean = nVar.f42341e;
                    } else {
                        observableBoolean = null;
                    }
                    gVar3 = gVar2;
                    R(18, observableBoolean);
                    if (observableBoolean != null) {
                        boolean z21111111114 = observableBoolean.b;
                        i9 = i9;
                        i10 = i10;
                        z = z;
                        i2 = i2;
                        i3 = i3;
                        i5 = i5;
                        observableInt = observableInt;
                        q0Var = q0Var;
                        z4 = z4;
                        dimension = dimension;
                        i6 = i6;
                        i8 = i8;
                        oVar = oVar;
                        k0Var = k0Var;
                        n0Var = n0VarS3;
                        i7 = i18;
                        z3 = z21111111114;
                        z7 = z12;
                        fVar = fVar;
                        z2 = z15;
                        str = str;
                        z5 = z5;
                        z8 = z8;
                        gVar = gVar3;
                    } else {
                        gVar = gVar3;
                    }
                } else {
                    z15 = z15;
                    gVar = null;
                }
                n0Var = n0VarS3;
                i7 = i18;
                z3 = false;
                z7 = z12;
                z2 = z15;
            } else {
                j6 = j13;
            }
            if ((j6 & 1835008) != 0) {
                if (s0Var != null) {
                    nVar = s0Var.f48155f;
                } else {
                    nVar = null;
                }
                if ((j6 & 1572864) != 0) {
                    gVar2 = null;
                } else {
                    gVar2 = null;
                }
                if (nVar != null) {
                    observableBoolean = nVar.f42341e;
                } else {
                    observableBoolean = null;
                }
                gVar3 = gVar2;
                R(18, observableBoolean);
                if (observableBoolean != null) {
                    boolean z21111111115 = observableBoolean.b;
                    i9 = i9;
                    i10 = i10;
                    z = z;
                    i2 = i2;
                    i3 = i3;
                    i5 = i5;
                    observableInt = observableInt;
                    q0Var = q0Var;
                    z4 = z4;
                    dimension = dimension;
                    i6 = i6;
                    i8 = i8;
                    oVar = oVar;
                    k0Var = k0Var;
                    n0Var = n0VarS3;
                    i7 = i18;
                    z3 = z21111111115;
                    z7 = z12;
                    fVar = fVar;
                    z2 = z15;
                    str = str;
                    z5 = z5;
                    z8 = z8;
                    gVar = gVar3;
                } else {
                    gVar = gVar3;
                }
            } else {
                z15 = z15;
                gVar = null;
            }
            n0Var = n0VarS3;
            i7 = i18;
            z3 = false;
            z7 = z12;
            z2 = z15;
        } else {
            j3 = 1605632;
            j4 = 1576960;
            j5 = 1572872;
            j6 = j2;
            fVar = null;
            q0Var = null;
            gVar = null;
            oVar = null;
            k0Var = null;
            n0Var = null;
            observableInt = null;
            str = null;
            z = false;
            z2 = false;
            z3 = false;
            i2 = 0;
            i3 = 0;
            z4 = false;
            z5 = false;
            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            z6 = false;
            z7 = false;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            i8 = 0;
            z8 = false;
            i9 = 0;
            i10 = 0;
        }
        if ((j6 & 2097152) != 0) {
            z9 = z3;
            ObservableInt observableInt4 = s0Var != null ? s0Var.y : observableInt;
            z10 = z4;
            R(11, observableInt4);
            if (observableInt4 != null) {
                i11 = observableInt4.b;
            }
            if ((j6 & 268435456) == 0) {
                i12 = 0;
            } else {
                if (s0Var != null) {
                    observableInt2 = s0Var.B;
                } else {
                    observableInt2 = null;
                }
                R(16, observableInt2);
                if (observableInt2 != null) {
                    i12 = observableInt2.b;
                } else {
                    i12 = 0;
                }
            }
            j7 = j6 & 1575936;
            if (j7 != 0) {
                if (z8) {
                    i17 = 0;
                } else {
                    i17 = i11;
                }
                i13 = i17;
            } else {
                i13 = 0;
            }
            j8 = j6 & 1638404;
            if (j8 != 0) {
                if (!z7) {
                    i12 = 0;
                }
                i14 = i12;
            } else {
                i14 = 0;
            }
            if ((j6 & 1572992) != 0) {
                i15 = i13;
                i16 = i11;
                if (androidx.databinding.z.p >= 21) {
                    this.w.setElevation(dimension);
                }
            } else {
                i15 = i13;
                i16 = i11;
            }
            if ((j6 & 1572864) != 0) {
                AppBarLayout appBarLayout = this.w;
                appBarLayout.getClass();
                appBarLayout.a(q0Var);
                this.A.Z(k0Var);
                if (this.C.m()) {
                    ((androidx.databinding.z) this.C.b).N(89, fVar);
                }
                this.D.a0(gVar);
                this.E.Z(oVar);
                this.F.Z(z);
                this.J.Z(n0Var);
                this.K.Z(oVar);
            }
            if ((j6 & j4) != 0) {
                kotlin.jvm.internal.m.c0(i3, this.x);
            }
            if ((j6 & j3) != 0) {
                com.facebook.appevents.c.z0(this.x, z2);
            }
            if (j8 != 0) {
                com.facebook.appevents.c.m0(this.y, i14);
            }
            if ((j6 & 1573120) != 0) {
                CollapsingToolbarLayout collapsingToolbarLayout = this.y;
                collapsingToolbarLayout.getClass();
                ViewGroup.LayoutParams layoutParams = collapsingToolbarLayout.getLayoutParams();
                layoutParams.getClass();
                com.google.android.material.appbar.e eVar = (com.google.android.material.appbar.e) layoutParams;
                eVar.f21877a = i2;
                collapsingToolbarLayout.setLayoutParams(eVar);
            }
            if ((j6 & FileUtils.ONE_MB) != 0) {
                this.z.setUserInputEnabled(false);
                this.z.setOffscreenPageLimit(4);
                kotlin.jvm.internal.u.f(this.z, false, true);
                if (this.C.m()) {
                    ((androidx.databinding.z) this.C.b).N(170, Boolean.FALSE);
                }
            }
            if ((j6 & j5) != 0) {
                com.facebook.appevents.c.z0(this.A.f10142e, z5);
            }
            if ((j6 & 1572928) != 0) {
                z11 = z10;
                com.facebook.appevents.c.z0(this.B, z11);
                if (!this.C.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.C.f6552a, z11);
                }
            }
            if ((j6 & 1835008) != 0) {
                com.facebook.appevents.c.z0(this.D.f10142e, z9);
            }
            if ((j6 & 1572866) != 0) {
                this.D.Z(Boolean.valueOf(z6));
            }
            if ((j6 & 1573888) != 0) {
                kotlin.jvm.internal.u.f(this.M, z8, true);
            }
            if ((j6 & 1572880) != 0) {
                androidx.compose.foundation.text.contextmenu.internal.z.R(this.N, i8);
                kotlin.jvm.internal.m.d(this.N, i7);
                in.swiggy.android.commonsui.bindingadapters.u.v(this.N, str, i5, i6, null, null, null, null, null, null, null, null);
            }
            if ((j6 & 1572868) != 0) {
                kotlin.jvm.internal.m.d(this.O, i10);
                kotlin.jvm.internal.m.d(this.K.f10142e, i9);
            }
            if ((j6 & 1574912) != 0) {
                com.facebook.appevents.c.k0(this.H, i16);
            }
            if (j7 != 0) {
                in.swiggy.android.network.interceptors.v.F(this.K.f10142e, i15);
            }
            this.K.h();
            this.J.h();
            this.D.h();
            this.E.h();
            this.F.h();
            this.A.h();
            zVar = (androidx.databinding.z) this.C.b;
            if (zVar != null) {
                zVar.h();
            }
            zVar2 = (androidx.databinding.z) this.G.b;
            if (zVar2 != null) {
                zVar2.h();
            }
            zVar3 = (androidx.databinding.z) this.I.b;
            if (zVar3 != null) {
                zVar3.h();
            }
        }
        z9 = z3;
        z10 = z4;
        i11 = i4;
        if ((j6 & 268435456) == 0) {
            i12 = 0;
        } else {
            if (s0Var != null) {
                observableInt2 = s0Var.B;
            } else {
                observableInt2 = null;
            }
            R(16, observableInt2);
            if (observableInt2 != null) {
                i12 = observableInt2.b;
            } else {
                i12 = 0;
            }
        }
        j7 = j6 & 1575936;
        if (j7 != 0) {
            if (z8) {
                i17 = 0;
            } else {
                i17 = i11;
            }
            i13 = i17;
        } else {
            i13 = 0;
        }
        j8 = j6 & 1638404;
        if (j8 != 0) {
            if (!z7) {
                i12 = 0;
            }
            i14 = i12;
        } else {
            i14 = 0;
        }
        if ((j6 & 1572992) != 0) {
            i15 = i13;
            i16 = i11;
            if (androidx.databinding.z.p >= 21) {
                this.w.setElevation(dimension);
            }
        } else {
            i15 = i13;
            i16 = i11;
        }
        if ((j6 & 1572864) != 0) {
            AppBarLayout appBarLayout2 = this.w;
            appBarLayout2.getClass();
            appBarLayout2.a(q0Var);
            this.A.Z(k0Var);
            if (this.C.m()) {
                ((androidx.databinding.z) this.C.b).N(89, fVar);
            }
            this.D.a0(gVar);
            this.E.Z(oVar);
            this.F.Z(z);
            this.J.Z(n0Var);
            this.K.Z(oVar);
        }
        if ((j6 & j4) != 0) {
            kotlin.jvm.internal.m.c0(i3, this.x);
        }
        if ((j6 & j3) != 0) {
            com.facebook.appevents.c.z0(this.x, z2);
        }
        if (j8 != 0) {
            com.facebook.appevents.c.m0(this.y, i14);
        }
        if ((j6 & 1573120) != 0) {
            CollapsingToolbarLayout collapsingToolbarLayout2 = this.y;
            collapsingToolbarLayout2.getClass();
            ViewGroup.LayoutParams layoutParams2 = collapsingToolbarLayout2.getLayoutParams();
            layoutParams2.getClass();
            com.google.android.material.appbar.e eVar2 = (com.google.android.material.appbar.e) layoutParams2;
            eVar2.f21877a = i2;
            collapsingToolbarLayout2.setLayoutParams(eVar2);
        }
        if ((j6 & FileUtils.ONE_MB) != 0) {
            this.z.setUserInputEnabled(false);
            this.z.setOffscreenPageLimit(4);
            kotlin.jvm.internal.u.f(this.z, false, true);
            if (this.C.m()) {
                ((androidx.databinding.z) this.C.b).N(170, Boolean.FALSE);
            }
        }
        if ((j6 & j5) != 0) {
            com.facebook.appevents.c.z0(this.A.f10142e, z5);
        }
        if ((j6 & 1572928) != 0) {
            z11 = z10;
            com.facebook.appevents.c.z0(this.B, z11);
            if (!this.C.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.C.f6552a, z11);
            }
        }
        if ((j6 & 1835008) != 0) {
            com.facebook.appevents.c.z0(this.D.f10142e, z9);
        }
        if ((j6 & 1572866) != 0) {
            this.D.Z(Boolean.valueOf(z6));
        }
        if ((j6 & 1573888) != 0) {
            kotlin.jvm.internal.u.f(this.M, z8, true);
        }
        if ((j6 & 1572880) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.R(this.N, i8);
            kotlin.jvm.internal.m.d(this.N, i7);
            in.swiggy.android.commonsui.bindingadapters.u.v(this.N, str, i5, i6, null, null, null, null, null, null, null, null);
        }
        if ((j6 & 1572868) != 0) {
            kotlin.jvm.internal.m.d(this.O, i10);
            kotlin.jvm.internal.m.d(this.K.f10142e, i9);
        }
        if ((j6 & 1574912) != 0) {
            com.facebook.appevents.c.k0(this.H, i16);
        }
        if (j7 != 0) {
            in.swiggy.android.network.interceptors.v.F(this.K.f10142e, i15);
        }
        this.K.h();
        this.J.h();
        this.D.h();
        this.E.h();
        this.F.h();
        this.A.h();
        zVar = (androidx.databinding.z) this.C.b;
        if (zVar != null) {
            zVar.h();
        }
        zVar2 = (androidx.databinding.z) this.G.b;
        if (zVar2 != null) {
            zVar2.h();
        }
        zVar3 = (androidx.databinding.z) this.I.b;
        if (zVar3 != null) {
            zVar3.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.P != 0) {
                    return true;
                }
                return this.K.p() || this.J.p() || this.D.p() || this.E.p() || this.F.p() || this.A.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.P = FileUtils.ONE_MB;
        }
        this.K.t();
        this.J.t();
        this.D.t();
        this.E.t();
        this.F.t();
        this.A.t();
        C();
    }
}
